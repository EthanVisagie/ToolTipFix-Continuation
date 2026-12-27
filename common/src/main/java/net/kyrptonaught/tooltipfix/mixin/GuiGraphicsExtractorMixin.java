package net.kyrptonaught.tooltipfix.mixin;

import java.util.List;
import net.kyrptonaught.tooltipfix.TooltipLayout;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(GuiGraphicsExtractor.class)
abstract class GuiGraphicsExtractorMixin {
    @Shadow public abstract int guiWidth();

    // The * matters: a bare name binds only the first overload, but NeoForge renders deferred
    // tooltips through its own ItemStack overload. All overloads share this argument prefix.
    // NeoForge's short overload calls the long one; wrapping wrapped lines again is a no-op.
    // Replace the list before vanilla measures it and invokes the tooltip positioner.
    @ModifyVariable(method = "tooltip*", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private List<ClientTooltipComponent> tooltipfix$wrap(List<ClientTooltipComponent> lines,
            Font font, List<ClientTooltipComponent> original, int x) {
        return TooltipLayout.wrap(lines, font, x, guiWidth());
    }
}
