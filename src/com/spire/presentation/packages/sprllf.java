package com.spire.presentation.packages;

import java.security.PrivilegedAction;

public final class sprllf implements PrivilegedAction {
   public final java.lang.String spr_u2031_;

   @Override
   public Object run() {
      try {
         return Class.forName(this.spr_u2031_);
      } catch (Exception exception) {
         return null;
      }
   }

   public sprllf(String s) {
      this.spr_u2031_ = s;
   }
}
