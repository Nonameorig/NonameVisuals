package dev.noname.module.impl.world;

import dev.noname.module.Category;
import dev.noname.module.Module;
import dev.noname.setting.BoolSetting;
import dev.noname.setting.NumberSetting;
import java.util.concurrent.ThreadLocalRandom;


public final class ParticlesModule extends Module {
   private final NumberSetting density = this.add(new NumberSetting("density", 60.0, 5.0, 100.0, 5.0, "noname.unit.percent"));
   private final BoolSetting blockBreak = this.add(new BoolSetting("block_break", true));
   private final BoolSetting blockCrack = this.add(new BoolSetting("block_crack", true));

   public ParticlesModule() {
      super("particles", Category.WORLD, false);
   }

   @Override
   public int icon() {
      return 58494;
   }

   public boolean skip() {
      return this.isEnabled() && ThreadLocalRandom.current().nextFloat() * 100.0F >= this.density.floatValue();
   }

   public boolean hideBlockBreak() {
      return this.isEnabled() && !this.blockBreak.isOn();
   }

   public boolean hideBlockCrack() {
      return this.isEnabled() && !this.blockCrack.isOn();
   }
}
