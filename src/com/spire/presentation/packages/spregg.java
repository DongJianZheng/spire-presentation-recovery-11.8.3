package com.spire.presentation.packages;

import java.security.PrivilegedAction;

public final class spregg implements PrivilegedAction {
   public final java.lang.String spr_u2031_;

   @Override
   public Object run() {
      return System.getProperty(this.spr_u2031_);
   }

   public spregg(String s) {
      this.spr_u2031_ = s;
   }
}
