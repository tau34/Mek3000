package io.github.tau34.mek3000;

import mekanism.common.config.BaseMekanismConfig;
import mekanism.common.config.MekanismConfigHelper;
import mekanism.common.config.value.CachedDoubleValue;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;

public class Mek3000Config extends BaseMekanismConfig {
    public static Mek3000Config INSTANCE = new Mek3000Config();

    public final CachedDoubleValue chanceDivisor;

    private final ForgeConfigSpec configSpec;

    Mek3000Config() {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

        chanceDivisor = CachedDoubleValue.wrap(this, builder.comment("Determines the probability that a Mekanism Recipe Machine processes an operation each tick. The chance is calculated as 1 / (this value). This value must be >= 1 and <= DOUBLE_MAX.")
                .defineInRange("chanceDivisor", 3000, 1, Double.MAX_VALUE));
        
        configSpec = builder.build();
    }

    @Override
    public String getFileName() {
        return "mek3000";
    }

    @Override
    public ForgeConfigSpec getConfigSpec() {
        return configSpec;
    }

    @Override
    public ModConfig.Type getConfigType() {
        return ModConfig.Type.SERVER;
    }

    public static void registerConfig(ModLoadingContext modLoadingContext) {
        ModContainer modContainer = modLoadingContext.getActiveContainer();
        MekanismConfigHelper.registerConfig(modContainer, INSTANCE);
    }
}
