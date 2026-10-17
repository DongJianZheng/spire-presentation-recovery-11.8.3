package com.spire.presentation.packages;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumSet;

public class sprkzp<T> implements sprbda<T> {
   public final java.lang.reflect.Type spr_u201D_;
   public final sprjjq spr_u2031_;

   public T spr_u2523__u00AE_() {
      java.lang.reflect.Type recoveredValue0 = ((com.spire.presentation.packages.sprkzp)(this)).spr_u201D_;
      boolean recoveredValue1 = ((java.lang.Object)(recoveredValue0) instanceof java.lang.reflect.ParameterizedType);
      if (!((recoveredValue1 ? 1 : 0) == 0)) {
         java.lang.reflect.Type recoveredValue2 = ((com.spire.presentation.packages.sprkzp)(this)).spr_u201D_;
         java.lang.reflect.ParameterizedType recoveredValue3 = (java.lang.reflect.ParameterizedType)((java.lang.Object)(recoveredValue2));
         java.lang.reflect.Type[] recoveredValue4 = ((java.lang.reflect.ParameterizedType)(recoveredValue3)).getActualTypeArguments();
         java.lang.reflect.Type recoveredValue5 = recoveredValue4[0];
         java.lang.reflect.Type recoveredValue6 = recoveredValue5;
         boolean recoveredValue7 = ((java.lang.Object)(recoveredValue5) instanceof java.lang.Class);
         if (!((recoveredValue7 ? 1 : 0) == 0)) {
            java.lang.Class recoveredValue8 = (java.lang.Class)((java.lang.Object)(recoveredValue6));
            java.util.EnumSet recoveredValue9 = java.util.EnumSet.noneOf((java.lang.Class)(recoveredValue8));
            return (T)((java.lang.Object)(recoveredValue9));
         }
         com.spire.presentation.packages.sprfdq recoveredValue20 = new com.spire.presentation.packages.sprfdq((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprory.spr_u2156__u201C_((java.lang.String)(("iCVLLDD\reCU@sHT\rTTPH\u001a\r"))))))))).append((java.lang.String)((((java.lang.Object)((((com.spire.presentation.packages.sprkzp)(this)).spr_u201D_))).toString())))))).toString())));
         throw recoveredValue20;
      }
      com.spire.presentation.packages.sprfdq recoveredValue31 = new com.spire.presentation.packages.sprfdq((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhxr.spr_u2156__u201C_((java.lang.String)(("8\u000e\u0007\u0001\u001d\t\u0015@4\u000e\u0004\r\"\u0005\u0005@\u0005\u0019\u0001\u0005K@"))))))))).append((java.lang.String)((((java.lang.Object)((((com.spire.presentation.packages.sprkzp)(this)).spr_u201D_))).toString())))))).toString())));
      throw recoveredValue31;
   }

   public sprkzp(sprjjq sprjjq, Type type) {
      this.spr_u2031_ = sprjjq;
      this.spr_u201D_ = type;
   }
}
