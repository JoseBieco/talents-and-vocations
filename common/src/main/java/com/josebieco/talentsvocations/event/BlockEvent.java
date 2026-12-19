package com.josebieco.talentsvocations.event;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/** Evento comum (mesmos nomes do Forge); cada loader traduz o evento nativo e chama {@link ModEvents#post}. */
public final class BlockEvent {
    private BlockEvent() {}

    public static final class BreakEvent {
        private final Level level;
        private final BlockPos pos;
        private final BlockState state;
        private final Player player;
        private int expToDrop;
        private final Result result;

        public BreakEvent(Level level, BlockPos pos, BlockState state, Player player, int expToDrop, Result result) {
            this.level = level;
            this.pos = pos;
            this.state = state;
            this.player = player;
            this.expToDrop = expToDrop;
            this.result = result;
        }

        public Level getLevel() { return level; }

        public BlockPos getPos() { return pos; }

        public BlockState getState() { return state; }

        public Player getPlayer() { return player; }

        public int getExpToDrop() { return expToDrop; }
        public void setExpToDrop(int expToDrop) { this.expToDrop = expToDrop; }

        public Result getResult() { return result; }
    }

    public static final class EntityPlaceEvent {
        private final Entity entity;
        private final BlockState placedBlock;

        public EntityPlaceEvent(Entity entity, BlockState placedBlock) {
            this.entity = entity;
            this.placedBlock = placedBlock;
        }

        public Entity getEntity() { return entity; }

        public BlockState getPlacedBlock() { return placedBlock; }
    }

    public static final class EntityMultiPlaceEvent {
        private final Entity entity;
        private final BlockState placedBlock;

        public EntityMultiPlaceEvent(Entity entity, BlockState placedBlock) {
            this.entity = entity;
            this.placedBlock = placedBlock;
        }

        public Entity getEntity() { return entity; }

        public BlockState getPlacedBlock() { return placedBlock; }
    }

    public static final class FarmlandTrampleEvent {
        private final Entity entity;

        public FarmlandTrampleEvent(Entity entity) {
            this.entity = entity;
        }

        public Entity getEntity() { return entity; }
    }
}
