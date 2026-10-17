package com.spire.presentation.packages;

import java.security.PrivilegedAction;

public final class spriff implements PrivilegedAction {
   public final java.lang.String spr_u2031_;

   public spriff(String s) {
      this.spr_u2031_ = s;
   }

   @Override
   public Object run() {
      return System.getProperty(this.spr_u2031_);
   }
}
