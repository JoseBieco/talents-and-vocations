package com.josebieco.talentsvocations.client.ui;

import com.josebieco.talentsvocations.capability.PlayerSkillData;
import com.josebieco.talentsvocations.core.Activity;
import com.josebieco.talentsvocations.core.ActivityPerks;
import com.josebieco.talentsvocations.core.ActivityRules;
import com.josebieco.talentsvocations.core.TalentScreenModel;
import com.josebieco.talentsvocations.core.TwoStepConfirm;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Aba Atividades: grade com um bloco por atividade e, ao clicar, a barra da atividade no centro com as duas opções
 * de cada marco (10..50) acima e abaixo. Só desenha e interpreta cliques; quem envia pacotes é a TalentScreen.
 */
public final class ActivityView {

    /** Opção clicada duas vezes (escolha confirmada). */
    public record Pick(Activity activity, int milestone, int option) {}

    private static final int COLS = 3;
    private static final int GAP = 4;
    private static final int PAD = 5;
    private static final int FRAME = TreeView.FRAME;
    private static final int BAR_H = 5;
    private static final int BAR_MARGIN = 22;
    private static final int CONFIRM_WINDOW_TICKS = 60;
    private static final int COLOR_TITLE = 0xFF404040;
    private static final int COLOR_TEXT = 0xFFFFFFFF;
    private static final int COLOR_LEVEL = 0xFF80FF20;
    private static final int COLOR_HINT = 0xFFFFFF55;
    private static final int COLOR_LOCKED = 0x99000000;
    private static final int COLOR_AVAILABLE = 0xFF55FF55;
    private static final int COLOR_ARMED = 0xFFFFFF55;
    private static final int COLOR_EDGE = 0x66000000;
    private static final int COLOR_SHADE = 0x50000000;
    private static final int COLOR_BACKDROP = 0xB0000000;
    private static final int COLOR_PIP_CHOSEN = 0xFFFFAA00;
    private static final int COLOR_PIP_LOCKED = 0xFF373737;
    private static final int COLOR_TICK_LOCKED = 0xFF8B8B8B;
    private static final int EDGE = 12;
    private static final int BAND_H = FRAME + 6;
    private static final int PIP = 6;
    private static final int TITLE_BAND_H = 20;
    /** Altura fixa do bloco da grade; com mais linhas do que cabem, a grade rola. */
    private static final int CELL_H = 60;
    private static final int SCROLLBAR_W = 4;
    private static final Identifier GRID_BACKGROUND = Identifier.withDefaultNamespace("textures/block/stone.png");
    private static final Identifier BAR_BACKGROUND = Identifier.withDefaultNamespace("hud/experience_bar_background");
    private static final Identifier BAR_PROGRESS = Identifier.withDefaultNamespace("hud/experience_bar_progress");

    private final Map<String, ItemStack> icons = new HashMap<>();
    private final TwoStepConfirm pickConfirm = new TwoStepConfirm(CONFIRM_WINDOW_TICKS);
    private final TwoStepConfirm resetConfirm = new TwoStepConfirm(10, CONFIRM_WINDOW_TICKS);
    private int x, y, w, h;
    private @Nullable Activity open;
    private int armedMilestone, armedOption;
    private long ticks;
    /** Rolagem da grade (≤ 0). */
    private int gridScroll;

    public void setBounds(int x, int y, int w, int h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    public @Nullable Activity open() {
        return open;
    }

    public void close() {
        open = null;
        gridScroll = 0;
        pickConfirm.reset();
        resetConfirm.reset();
    }

    public void tick() {
        ticks++;
    }

    public boolean contains(double mx, double my) {
        return mx >= x && mx < x + w && my >= y && my < y + h;
    }

    /** Primeiro clique arma; devolve true no segundo (dentro da janela) para zerar a barra. */
    public boolean clickReset() {
        return resetConfirm.click(ticks);
    }

    public boolean resetArmed() {
        return resetConfirm.isArmed(ticks);
    }

    private ItemStack icon(String itemId) {
        return icons.computeIfAbsent(itemId, id -> {
            Identifier parsed = Identifier.tryParse(id);
            return new ItemStack(parsed == null ? Items.BARRIER : BuiltInRegistries.ITEM.getValue(parsed));
        });
    }

    // ---- Desenho -----------------------------------------------------------------------------------------------

    public void render(GuiGraphicsExtractor g, PlayerSkillData data, int mouseX, int mouseY) {
        Font font = Minecraft.getInstance().font;
        VanillaGui.insetPanel(g, x - 1, y - 1, w + 2, h + 2);
        drawBackground(g, open == null ? GRID_BACKGROUND : Identifier.withDefaultNamespace(open.background()), x, y, w, h);
        if (open == null) renderGrid(g, font, data, mouseX, mouseY);
        else renderDetail(g, font, data, open, mouseX, mouseY);
    }

    private static int rows() {
        return (Activity.values().length + COLS - 1) / COLS;
    }

    private int gridContentH() {
        return GAP + rows() * (CELL_H + GAP);
    }

    private boolean gridScrolls() {
        return gridContentH() > h;
    }

    private int cellW() {
        int usable = w - (gridScrolls() ? SCROLLBAR_W : 0);
        return (usable - GAP * (COLS + 1)) / COLS;
    }

    private int cellH() {
        return CELL_H;
    }

    private int cellX(int i) {
        return x + GAP + (i % COLS) * (cellW() + GAP);
    }

    private int cellY(int i) {
        return y + GAP + gridScroll + (i / COLS) * (CELL_H + GAP);
    }

    /** Roda do mouse sobre a grade; {@code wheel > 0} sobe. Devolve true se consumiu. */
    public boolean scroll(double wheel) {
        if (open != null || !gridScrolls()) return false;
        gridScroll = TalentScreenModel.wheelScroll(gridContentH(), h, gridScroll, wheel * 2);
        return true;
    }

    private @Nullable Activity cellAt(double mx, double my) {
        if (!contains(mx, my)) return null;
        Activity[] all = Activity.values();
        for (int i = 0; i < all.length; i++) {
            if (mx >= cellX(i) && mx < cellX(i) + cellW() && my >= cellY(i) && my < cellY(i) + cellH()) return all[i];
        }
        return null;
    }

    /** Fundo ladrilhado com sombra nas bordas de cima e de baixo, como as árvores de talentos. */
    private static void drawBackground(GuiGraphicsExtractor g, Identifier texture, int bx, int by, int bw, int bh) {
        VanillaGui.tiled(g, texture, bx, by, bw, bh, 0, 0);
        g.fillGradient(bx, by, bx + bw, by + EDGE, COLOR_EDGE, 0);
        g.fillGradient(bx, by + bh - EDGE, bx + bw, by + bh, 0, COLOR_EDGE);
    }

    /**
     * Bloco da grade: faixa com a textura da atividade (ícone, nome e nível), uma fileira de marcadores com o estado
     * dos 5 marcos e a barra de XP do nível atual no rodapé.
     */
    private void renderGrid(GuiGraphicsExtractor g, Font font, PlayerSkillData data, int mouseX, int mouseY) {
        gridScroll = TalentScreenModel.clampScroll(gridContentH(), h, gridScroll);
        Activity hovered = cellAt(mouseX, mouseY);
        Activity[] all = Activity.values();
        g.enableScissor(x, y, x + w, y + h);
        for (int i = 0; i < all.length; i++) {
            Activity a = all[i];
            int cx = cellX(i), cy = cellY(i), cw = cellW(), ch = cellH();
            if (cy + ch + 1 < y || cy - 1 > y + h) continue;
            int xp = data.getActivityXp(a.id());
            int level = ActivityRules.level(xp);

            VanillaGui.raisedPanel(g, cx, cy, cw, ch);
            int bandX = cx + 2, bandY = cy + 2, bandW = cw - 4;
            drawBackground(g, Identifier.withDefaultNamespace(a.background()), bandX, bandY, bandW, BAND_H);
            g.fill(bandX, bandY, bandX + bandW, bandY + BAND_H, COLOR_SHADE);

            int fx = bandX + 3, fy = bandY + 3;
            g.blitSprite(RenderPipelines.GUI_TEXTURED, VanillaGui.frameSprite(false, level >= ActivityRules.MAX_LEVEL), fx, fy, FRAME, FRAME);
            g.item(icon(a.icon()), fx + 5, fy + 5);
            int tx = fx + FRAME + 4;
            g.text(font, Component.translatable(a.nameKey()), tx, fy + 4, COLOR_TEXT, true);
            g.text(font, Component.translatable("gui.talentsvocations.activity.level", level), tx, fy + 15, COLOR_LEVEL, true);
            if (hasPendingChoice(data, a, level)) g.text(font, "!", bandX + bandW - 4 - font.width("!"), fy + 4, COLOR_HINT, true);

            // Sobra do bloco dividida em três vãos iguais: faixa / marcadores / barra / borda.
            int gap = Math.max(3, (ch - 2 - BAND_H - PIP - BAR_H - 2) / 3);
            int py = bandY + BAND_H + gap;
            for (int m = ActivityRules.MILESTONE_STEP, k = 0; m <= ActivityRules.MAX_LEVEL; m += ActivityRules.MILESTONE_STEP, k++) {
                drawPip(g, cx + PAD + k * (PIP + 3), py, pipColor(data, a, m, level));
            }
            if (level < ActivityRules.MAX_LEVEL) {
                String progress = (xp - ActivityRules.totalXpForLevel(level)) + "/" + ActivityRules.xpNeededForNextLevel(level);
                g.text(font, progress, cx + cw - PAD - font.width(progress), py - 1, COLOR_TITLE, false);
            }

            int barY = py + PIP + gap;
            drawBar(g, cx + PAD, barY, cw - 2 * PAD, ActivityRules.progress(xp));
            if (a == hovered) {
                g.outline(cx - 1, cy - 1, cw + 2, ch + 2, COLOR_TEXT);
            }
        }
        g.disableScissor();
        VanillaGui.scrollbar(g, x + w - SCROLLBAR_W + 1, y + 1, y + h - 1,
                TalentScreenModel.scrollThumb(gridContentH(), h, gridScroll, h - 2));
    }

    private static int pipColor(PlayerSkillData data, Activity a, int milestone, int level) {
        if (data.getActivityChoice(ActivityRules.choiceKey(a, milestone)) >= 0) return COLOR_PIP_CHOSEN;
        if (level < milestone) return COLOR_PIP_LOCKED;
        return COLOR_AVAILABLE;
    }

    private static void drawPip(GuiGraphicsExtractor g, int px, int py, int color) {
        g.fill(px - 1, py - 1, px + PIP + 1, py + PIP + 1, VanillaGui.COLOR_OUTLINE);
        g.fill(px, py, px + PIP, py + PIP, color);
    }

    /** Algum marco alcançado ainda sem escolha. */
    private static boolean hasPendingChoice(PlayerSkillData data, Activity a, int level) {
        for (int m = ActivityRules.MILESTONE_STEP; m <= Math.min(level, ActivityRules.MAX_LEVEL); m += ActivityRules.MILESTONE_STEP) {
            if (data.getActivityChoice(ActivityRules.choiceKey(a, m)) < 0) return true;
        }
        return false;
    }

    /** Barra de XP vanilla esticada para {@code width}, preenchida até {@code fraction}. */
    private static void drawBar(GuiGraphicsExtractor g, int bx, int by, int width, float fraction) {
        g.blitSprite(RenderPipelines.GUI_TEXTURED, BAR_BACKGROUND, bx, by, width, BAR_H);
        int filled = Math.round(Math.max(0f, Math.min(1f, fraction)) * width);
        if (filled <= 0) return;
        g.enableScissor(bx, by, bx + filled, by + BAR_H);
        g.blitSprite(RenderPipelines.GUI_TEXTURED, BAR_PROGRESS, bx, by, width, BAR_H);
        g.disableScissor();
    }

    private int barX() {
        return x + BAR_MARGIN;
    }

    private int barW() {
        return w - 2 * BAR_MARGIN;
    }

    private int barY() {
        return y + h / 2 - BAR_H / 2;
    }

    private int markerX(int milestone) {
        return barX() + barW() * milestone / ActivityRules.MAX_LEVEL;
    }

    /** Opção 0 acima da barra, opção 1 abaixo (depois do número do marco). */
    private int frameY(int option) {
        return option == 0 ? barY() - 4 - FRAME : barY() + BAR_H + 13;
    }

    private void renderDetail(GuiGraphicsExtractor g, Font font, PlayerSkillData data, Activity a, int mouseX, int mouseY) {
        int xp = data.getActivityXp(a.id());
        int level = ActivityRules.level(xp);
        g.fill(x, y, x + w, y + TITLE_BAND_H, COLOR_BACKDROP);
        g.item(icon(a.icon()), x + 2, y + 2);
        Component title = Component.translatable(a.nameKey());
        g.text(font, title, x + 2 + 16 + 4, y + 6, COLOR_TEXT, true);
        Component levelText = level >= ActivityRules.MAX_LEVEL
                ? Component.translatable("gui.talentsvocations.activity.level_max", level)
                : Component.translatable("gui.talentsvocations.activity.level_xp", level,
                        xp - ActivityRules.totalXpForLevel(level), ActivityRules.xpNeededForNextLevel(level));
        g.text(font, levelText, x + w - PAD - font.width(levelText), y + 6, COLOR_LEVEL, true);

        float overall = Math.min(1f, (level + ActivityRules.progress(xp)) / ActivityRules.MAX_LEVEL);
        if (level >= ActivityRules.MAX_LEVEL) overall = 1f;
        // Faixa escura atrás da barra e dos números dos marcos: legível sobre qualquer textura.
        g.fill(x, barY() - 3, x + w, barY() + BAR_H + 12, COLOR_SHADE);
        drawBar(g, barX(), barY(), barW(), overall);

        for (int m = ActivityRules.MILESTONE_STEP; m <= ActivityRules.MAX_LEVEL; m += ActivityRules.MILESTONE_STEP) {
            int mx = markerX(m);
            g.fill(mx, barY() - 2, mx + 1, barY() + BAR_H + 2, level >= m ? COLOR_TEXT : COLOR_TICK_LOCKED);
            String label = String.valueOf(m);
            g.text(font, label, mx - font.width(label) / 2 + 1, barY() + BAR_H + 3, level >= m ? COLOR_LEVEL : COLOR_TEXT, true);
            int chosen = data.getActivityChoice(ActivityRules.choiceKey(a, m));
            for (int option = 0; option <= 1; option++) drawOption(g, font, a, m, option, level, chosen, mouseX, mouseY);
        }

        Component hint = hint(data, a, level);
        if (hint != null) {
            int hy = y + h - PAD - font.lineHeight;
            int hw = font.width(hint) + 8;
            g.fill(x + (w - hw) / 2, hy - 3, x + (w + hw) / 2, hy + font.lineHeight + 1, COLOR_BACKDROP);
            g.centeredText(font, hint, x + w / 2, hy, COLOR_HINT);
        }
    }

    private @Nullable Component hint(PlayerSkillData data, Activity a, int level) {
        if (pickConfirm.isArmed(ticks)) {
            return Component.translatable("gui.talentsvocations.activity.confirm",
                    Component.translatable(perkName(a, armedMilestone, armedOption)));
        }
        if (hasPendingChoice(data, a, level)) return Component.translatable("gui.talentsvocations.activity.pending");
        return null;
    }

    private void drawOption(GuiGraphicsExtractor g, Font font, Activity a, int milestone, int option, int level, int chosen,
                            int mouseX, int mouseY) {
        int fx = markerX(milestone) - FRAME / 2, fy = frameY(option);
        boolean isChosen = chosen == option;
        g.blitSprite(RenderPipelines.GUI_TEXTURED, VanillaGui.frameSprite(milestone == ActivityRules.MAX_LEVEL, isChosen), fx, fy, FRAME, FRAME);
        g.item(icon(ActivityPerks.get(a, milestone, option).orElseThrow().icon()), fx + 5, fy + 5);

        boolean available = ActivityRules.canChoose(level, milestone, chosen >= 0, option);
        if (!isChosen && !available) g.fill(fx + 3, fy + 3, fx + FRAME - 3, fy + FRAME - 3, COLOR_LOCKED);
        if (pickConfirm.isArmed(ticks) && armedMilestone == milestone && armedOption == option) {
            g.outline(fx - 1, fy - 1, FRAME + 2, FRAME + 2, COLOR_ARMED);
            g.outline(fx - 2, fy - 2, FRAME + 4, FRAME + 4, COLOR_ARMED);
        } else if (available) {
            g.outline(fx, fy, FRAME, FRAME, COLOR_AVAILABLE);
        }
    }

    private static String perkName(Activity a, int milestone, int option) {
        return ActivityPerks.nameKey(ActivityPerks.get(a, milestone, option).orElseThrow());
    }

    private int @Nullable [] optionAt(double mx, double my) {
        for (int m = ActivityRules.MILESTONE_STEP; m <= ActivityRules.MAX_LEVEL; m += ActivityRules.MILESTONE_STEP) {
            int fx = markerX(m) - FRAME / 2;
            for (int option = 0; option <= 1; option++) {
                int fy = frameY(option);
                if (mx >= fx && mx < fx + FRAME && my >= fy && my < fy + FRAME) return new int[]{m, option};
            }
        }
        return null;
    }

    /** Tooltip do bloco (grade) ou da opção (detalhe); null se o mouse não está sobre nenhum. */
    public @Nullable List<FormattedCharSequence> tooltip(PlayerSkillData data, double mx, double my) {
        Font font = Minecraft.getInstance().font;
        List<FormattedCharSequence> lines = new ArrayList<>();
        if (open == null) {
            Activity a = cellAt(mx, my);
            if (a == null) return null;
            int xp = data.getActivityXp(a.id());
            lines.add(Component.translatable(a.nameKey()).getVisualOrderText());
            lines.add(Component.translatable("gui.talentsvocations.activity.xp_total", xp).withStyle(ChatFormatting.GRAY).getVisualOrderText());
            return lines;
        }
        int[] hit = optionAt(mx, my);
        if (hit == null) return null;
        int milestone = hit[0], option = hit[1];
        String key = perkName(open, milestone, option);
        lines.add(Component.translatable(key).withStyle(ChatFormatting.YELLOW).getVisualOrderText());
        lines.addAll(font.split(Component.translatable(key + ".desc").withStyle(ChatFormatting.GRAY), 200));
        int chosen = data.getActivityChoice(ActivityRules.choiceKey(open, milestone));
        int level = ActivityRules.level(data.getActivityXp(open.id()));
        String state = chosen == option ? "gui.talentsvocations.activity.chosen"
                : chosen >= 0 ? "gui.talentsvocations.activity.not_chosen"
                : level < milestone ? "gui.talentsvocations.activity.locked"
                : "gui.talentsvocations.activity.available";
        lines.add(Component.translatable(state, milestone).getVisualOrderText());
        return lines;
    }

    // ---- Cliques -----------------------------------------------------------------------------------------------

    /**
     * Na grade, abre a atividade clicada. No detalhe, o primeiro clique numa opção disponível arma e o segundo
     * devolve a escolha para a tela enviar ao servidor.
     */
    public @Nullable Pick click(PlayerSkillData data, double mx, double my) {
        if (open == null) {
            Activity a = cellAt(mx, my);
            if (a != null) {
                open = a;
                pickConfirm.reset();
                resetConfirm.reset();
            }
            return null;
        }
        int[] hit = optionAt(mx, my);
        if (hit == null) {
            pickConfirm.reset();
            return null;
        }
        int milestone = hit[0], option = hit[1];
        int level = ActivityRules.level(data.getActivityXp(open.id()));
        boolean chosen = data.getActivityChoice(ActivityRules.choiceKey(open, milestone)) >= 0;
        if (!ActivityRules.canChoose(level, milestone, chosen, option)) return null;
        boolean same = pickConfirm.isArmed(ticks) && armedMilestone == milestone && armedOption == option;
        if (!same) pickConfirm.reset();
        armedMilestone = milestone;
        armedOption = option;
        return pickConfirm.click(ticks) ? new Pick(open, milestone, option) : null;
    }
}
