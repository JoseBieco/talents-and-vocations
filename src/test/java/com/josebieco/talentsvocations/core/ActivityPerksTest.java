package com.josebieco.talentsvocations.core;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ActivityPerksTest {

    @Test
    void everyMilestoneHasTwoOptionsAndLevel10HasFastXp() {
        assertEquals(Activity.values().length * 5 * 2, ActivityPerks.all().size());
        for (Activity a : Activity.values()) {
            for (int m = 10; m <= 50; m += 10) {
                for (int option = 0; option <= 1; option++) {
                    assertTrue(ActivityPerks.get(a, m, option).isPresent(), a + " " + m + " " + option);
                }
            }
            assertEquals("talentsvocations.perk.fast_xp", ActivityPerks.nameKey(ActivityPerks.get(a, 10, 0).orElseThrow()));
        }
    }

    @Test
    void statSumsOnlyChosenOptions() {
        // Lenhador: 10/1 (+0.2) e 30/0 (+0.2) dão tronco extra; 50/0 é atributo.
        Map<String, Integer> choices = Map.of("woodcutting_10", 1, "woodcutting_30", 0, "woodcutting_50", 0);
        assertEquals(0.4, ActivityPerks.stat(Activity.WOODCUTTING, ActivityPerk.Stat.DROP, k -> choices.getOrDefault(k, -1)), 1e-9);
        assertEquals(0, ActivityPerks.stat(Activity.MINING, ActivityPerk.Stat.DROP, k -> choices.getOrDefault(k, -1)), 1e-9);
        assertEquals(3, ActivityPerks.chosen(Activity.WOODCUTTING, k -> choices.getOrDefault(k, -1)).size());
    }
}
