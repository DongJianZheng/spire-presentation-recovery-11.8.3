package com.spire.presentation.packages;

import java.lang.reflect.Method;

public final class sprhcq extends sprlcq {
   public final java.lang.reflect.Method spr_u2031_;

   public sprhcq(Method method) {
      this.spr_u2031_ = method;
   }

   @Override
   public <T> T spr_u2446__u2532_/* $VF was: spr⑆┲ */(Class<T> oclass) throws Exception {
      spr_u3028__u2532_/* $VF was: spr〨┲ */(oclass);
      Method method = this.spr_u2031_;
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = oclass;
      aobject[1] = Object.class;
      return (T)method.invoke(null, aobject);
   }
}
