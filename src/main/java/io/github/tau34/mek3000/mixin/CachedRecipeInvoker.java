package io.github.tau34.mek3000.mixin;

import mekanism.api.recipes.cache.CachedRecipe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value = CachedRecipe.class, remap = false)
public interface CachedRecipeInvoker {
    @Invoker("finishProcessing")
    void fp(int i);
}
