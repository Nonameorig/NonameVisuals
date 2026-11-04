package dev.noname.mixin;

import dev.noname.module.impl.world.ItemPhysicsModule;
import net.minecraft.client.renderer.entity.state.ItemEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;


@Mixin(ItemEntityRenderState.class)
public abstract class ItemEntityRenderStateMixin implements ItemPhysicsModule.State {
   @Unique
   private boolean noname$onGround;
   @Unique
   private int noname$id;
   @Unique
   private boolean noname$block;

   @Override
   public void noname$physics(boolean onGround, int id, boolean block) {
      this.noname$onGround = onGround;
      this.noname$id = id;
      this.noname$block = block;
   }

   @Override
   public boolean noname$onGround() {
      return this.noname$onGround;
   }

   @Override
   public int noname$id() {
      return this.noname$id;
   }

   @Override
   public boolean noname$block() {
      return this.noname$block;
   }
}
