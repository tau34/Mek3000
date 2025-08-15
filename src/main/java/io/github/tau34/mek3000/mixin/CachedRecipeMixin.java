package io.github.tau34.mek3000.mixin;

import io.github.tau34.mek3000.Mek3000Config;
import mekanism.api.recipes.cache.CachedRecipe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import java.util.Random;

@Mixin(value = CachedRecipe.class, remap = false)
public abstract class CachedRecipeMixin {
    @Redirect(method = "process", at = @At(value = "INVOKE", target = "Lmekanism/api/recipes/cache/CachedRecipe;finishProcessing(I)V"))
    private void modifyProcess(CachedRecipe instance, int i) {
        int p = mek3000$getProcesses(i);
        if (p > 0) {
            ((CachedRecipeInvoker) instance).fp(p);
        }
    }

    @Unique
    private int mek3000$getProcesses(int n) {
        Random rand = new Random();

        double p = 1.0 / Mek3000Config.INSTANCE.chanceDivisor.getAsDouble();
        int count = 0;
        int i = 0;
        while (i < n) {
            int skip = (int)(Math.log(1 - rand.nextDouble()) / Math.log(1 - p));
            i += skip + 1;
            if (i <= n) count++;
        }
        
        return count;
    }
}
