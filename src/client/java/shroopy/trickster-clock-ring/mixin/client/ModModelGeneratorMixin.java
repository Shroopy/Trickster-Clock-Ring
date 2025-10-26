package shroopy.tricksterclockring.mixin.client;

import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import dev.enjarai.trickster.datagen.ModModelGenerator;
import shroopy.tricksterclockring.TricksterClockRing;

import static org.spongepowered.asm.mixin.injection.callback.LocalCapture.*;

@Mixin(ModModelGenerator.class)
public class ModModelGeneratorMixin {
	@Inject(at = @At("TAIL"), method = "generateItemModels", remap = false)
	private void init(ItemModelGenerator itemModelGenerator, CallbackInfo info) {
		itemModelGenerator.register(TricksterClockRing.CLOCK_RING, Models.GENERATED);
	}
}