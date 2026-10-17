package com.spire.presentation.packages;

import java.lang.reflect.Method;

public final class sprkeq extends sprlcq {
   public final java.lang.Object spr_u201D_;
   public final java.lang.reflect.Method spr_u2031_;

   public sprkeq(Method method, Object object) {
      this.spr_u2031_ = method;
      this.spr_u201D_ = object;
   }

   @Override
   public <T> T spr_u2446__u2532_/* $VF was: spr⑆┲ */(Class<T> oclass) throws Exception {
      spr_u3028__u2532_/* $VF was: spr〨┲ */(oclass);
      Method method = this.spr_u2031_;
      Object object = this.spr_u201D_;
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = oclass;
      return (T)method.invoke(object, aobject);
   }
}
