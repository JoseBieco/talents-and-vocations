package com.josebieco.talentsvocations.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ActivityRulesTest {

    @Test
    void curveIsTripleVanilla() {
        assertEquals(3 * XpCostRules.totalXpForLevel(10), ActivityRules.totalXpForLevel(10));
        assertEquals(3 * XpCostRules.totalXpForLevel(30), ActivityRules.totalXpForLevel(30));
    }

    @Test
    void levelAndProgress() {
        int ten = ActivityRules.totalXpForLevel(10);
        assertEquals(0, ActivityRules.level(0));
        assertEquals(9, ActivityRules.level(ten - 1));
        assertEquals(10, ActivityRules.level(ten));
        assertEquals(0f, ActivityRules.progress(ten));
        assertEquals(0.5f, ActivityRules.progress(ten + ActivityRules.xpNeededForNextLevel(10) / 2), 0.01f);
        int max = ActivityRules.totalXpForLevel(ActivityRules.MAX_LEVEL);
        assertEquals(50, ActivityRules.level(max + 1000));
        assertEquals(1f, ActivityRules.progress(max));
    }

    @Test
    void addXpAppliesMultiplierAndCaps() {
        assertEquals(2, ActivityRules.addXp(0, 2, 1));
        assertEquals(3, ActivityRules.addXp(0, 2, 1.5));
        int max = ActivityRules.totalXpForLevel(ActivityRules.MAX_LEVEL);
        assertEquals(max, ActivityRules.addXp(max - 1, 10, 1));
        assertEquals(5, ActivityRules.addXp(5, -3, 1));
    }

    @Test
    void canChooseOnlyReachedUnchosenMilestones() {
        assertTrue(ActivityRules.canChoose(10, 10, false, 0));
        assertTrue(ActivityRules.canChoose(12, 10, false, 1));
        assertFalse(ActivityRules.canChoose(9, 10, false, 0));
        assertFalse(ActivityRules.canChoose(10, 10, true, 1));
        assertFalse(ActivityRules.canChoose(10, 10, false, 2));
        assertTrue(ActivityRules.canChoose(50, 50, false, 1));
        assertFalse(ActivityRules.canChoose(49, 50, false, 1));
        assertFalse(ActivityRules.canChoose(50, 15, false, 0));
    }

    @Test
    void ids() {
        for (Activity a : Activity.values()) assertEquals(a, Activity.byId(a.id()).orElseThrow());
        assertTrue(Activity.byId("nope").isEmpty());
        assertEquals("mining_10", ActivityRules.choiceKey(Activity.MINING, 10));
    }
}
