package com.spire.presentation.packages;

import java.security.PrivilegedAction;
import java.security.Security;

public final class sprmff implements PrivilegedAction {
   public final java.lang.String spr_u2031_;

   @Override
   public Object run() {
      return Security.getProperty(this.spr_u2031_);
   }

   public sprmff(String s) {
      this.spr_u2031_ = s;
   }
}
