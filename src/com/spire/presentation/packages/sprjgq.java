package com.spire.presentation.packages;

import java.lang.reflect.Method;

public final class sprjgq extends sprlcq {
   public final int spr_u201D_;
   public final java.lang.reflect.Method spr_u2031_;

   public sprjgq(Method method, int i) {
      this.spr_u2031_ = method;
      this.spr_u201D_ = i;
   }

   @Override
   public <T> T spr_u2446__u2532_/* $VF was: spr⑆┲ */(Class<T> oclass) throws Exception {
      spr_u3028__u2532_/* $VF was: spr〨┲ */(oclass);
      Method method = this.spr_u2031_;
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = oclass;
      aobject[1] = this.spr_u201D_;
      return (T)method.invoke(null, aobject);
   }
}
