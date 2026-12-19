package com.josebieco.talentsvocations;

import com.josebieco.talentsvocations.core.CostMode;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FabricConfigTest {

    @Test
    void keysFollowTheForgeNames() {
        assertEquals("costLevels", FabricConfig.key("COST_LEVELS"));
        assertEquals("veinRequiresSneak", FabricConfig.key("VEIN_REQUIRES_SNEAK"));
        assertEquals("maxClasses", FabricConfig.key("MAX_CLASSES"));
    }

    @Test
    void parsesByTheTypeOfTheDefault() {
        assertEquals(7, FabricConfig.parse("7", 5));
        assertEquals(0.25, FabricConfig.parse("0.25", 0.5));
        assertEquals(false, FabricConfig.parse("false", true));
        assertEquals(CostMode.POINTS, FabricConfig.parse("points", CostMode.LEVELS));
    }

    @Test
    void invalidValueFallsBackToTheDefault() {
        assertEquals(5, FabricConfig.parse("muitos", 5));
        assertEquals(CostMode.LEVELS, FabricConfig.parse("nenhum", CostMode.LEVELS));
    }
}
