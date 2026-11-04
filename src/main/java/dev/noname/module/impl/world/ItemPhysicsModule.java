package dev.noname.module.impl.world;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.noname.module.Category;
import dev.noname.module.Module;
import dev.noname.setting.NumberSetting;


public final class ItemPhysicsModule extends Module {
   private final NumberSetting spin = this.add(new NumberSetting("spin", 100.0, 0.0, 200.0, 10.0, "noname.unit.percent"));

   public ItemPhysicsModule() {
      super("item_physics", Category.WORLD, false);
   }

   @Override
   public int icon() {
      return 58090;
   }

   public float lift(ItemPhysicsModule.State item, float rest) {
      return item.noname$onGround() && !item.noname$block() ? 0.02F : rest;
   }

   public void rotate(PoseStack pose, ItemPhysicsModule.State item, float ageInTicks) {
      boolean block = item.noname$block();
      float yaw = item.noname$id() * 37 % 360;
      if (item.noname$onGround()) {
         pose.mulPose(Axis.YP.rotationDegrees(yaw));
         if (!block) {
            pose.mulPose(Axis.XP.rotationDegrees(90.0F));
         }
      } else {
         float age = ageInTicks * this.spin.floatValue() / 100.0F;
         pose.mulPose(Axis.YP.rotationDegrees(yaw + age * 9.0F));
         pose.mulPose(Axis.XP.rotationDegrees(age * 14.0F));
      }
   }

   public interface State {
      void noname$physics(boolean var1, int var2, boolean var3);

      boolean noname$onGround();

      int noname$id();

      boolean noname$block();
   }
}
