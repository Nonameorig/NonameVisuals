package dev.noname.module.impl;

import dev.noname.module.Category;
import dev.noname.module.Module;


public final class KeysModule extends Module {
   public KeysModule() {
      super("keys", Category.INTERFACE, true);
   }

   @Override
   public int icon() {
      return 57988;
   }

   @Override
   public boolean isAlwaysOn() {
      return true;
   }
}
