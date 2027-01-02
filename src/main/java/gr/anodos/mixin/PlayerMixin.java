package gr.anodos.mixin;

import gr.anodos.AnodosCapes;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.ClientAsset;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerSkin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractClientPlayer.class)
public class PlayerMixin {
    @Inject(method = "getSkin", at = @At("RETURN"), cancellable = true)
    private void anodos$cape(CallbackInfoReturnable<PlayerSkin> cir) {
        if (AnodosCapes.cape.isEmpty() || (Object) this != Minecraft.getInstance().player) return;
        PlayerSkin s = cir.getReturnValue();
        String id = AnodosCapes.cape;
        if (id.equals("glitch")) id += (System.currentTimeMillis() / 150) % 4;
        ClientAsset.Texture cape = new ClientAsset.ResourceTexture(
                Identifier.fromNamespaceAndPath("anodos", "capes/" + id));
        cir.setReturnValue(new PlayerSkin(s.body(), cape, s.elytra(), s.model(), s.secure()));
    }
}
