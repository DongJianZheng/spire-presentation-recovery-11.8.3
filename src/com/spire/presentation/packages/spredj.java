package com.spire.presentation.packages;

import java.lang.reflect.Method;
import java.security.PrivilegedAction;
import java.security.SecureRandom;

public final class spredj implements PrivilegedAction<SecureRandom> {
   public SecureRandom spr_u2515__u201C_/* $VF was: spr┕“ */() {
      try {
         String s = sprqtha.spr_u2156__u201C_/* $VF was: spr⅖“ */("3b N:t f:d1T u;i3");
         Class[] aclass = new Class[0];
         boolean flag = true;
         Method method = SecureRandom.class.getMethod(s, aclass);
         Object[] aobject = new Object[0];
         flag = true;
         return (SecureRandom)method.invoke(null, aobject);
      } catch (Exception exception) {
         return new sprzcj(sprvcj.spr_u2519__uFE3C_/* $VF was: spr┙︼ */());
      }
   }
   @Override
   public SecureRandom run() {
      return this.spr_u2515__u201C_();
   }
}
