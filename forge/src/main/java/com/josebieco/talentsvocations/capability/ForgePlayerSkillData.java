package com.josebieco.talentsvocations.capability;

import net.minecraftforge.common.capabilities.AutoRegisterCapability;

/** O Forge só registra capability pela anotação, que não pode ficar no PlayerSkillData comum. */
@AutoRegisterCapability
public class ForgePlayerSkillData extends PlayerSkillData {
}
