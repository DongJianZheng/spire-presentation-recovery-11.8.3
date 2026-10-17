package com.spire.presentation.packages;

import java.security.PrivilegedAction;

public final class sprgji implements PrivilegedAction {
   public final java.lang.String spr_u2031_;

   public sprgji(String s) {
      this.spr_u2031_ = s;
   }

   @Override
   public Object run() {
      try {
         return Class.forName(this.spr_u2031_);
      } catch (Exception exception) {
         return null;
      }
   }
}
