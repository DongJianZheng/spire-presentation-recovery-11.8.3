package com.spire.presentation.packages;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class sprsyp<T> implements sprbda<T> {
   public final java.lang.reflect.Constructor spr_u201D_;
   public final sprjjq spr_u2031_;

   public T spr_u2523__u00AE_() {
      try {
         java.lang.Object recoveredValue0 = null;
         java.lang.reflect.Constructor recoveredValue1 = ((com.spire.presentation.packages.sprsyp)(this)).spr_u201D_;
         java.lang.Object recoveredValue2 = ((java.lang.reflect.Constructor)(recoveredValue1)).newInstance((java.lang.Object[])((java.lang.Object[])(recoveredValue0)));
         return (T)((java.lang.Object)(recoveredValue2));
      } catch (java.lang.InstantiationException recoveredValue3) {
         java.lang.RuntimeException recoveredValue16 = new java.lang.RuntimeException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sproqo.spr_u2156__u201C_((java.lang.String)(("qi^dRl\u0017|X(^fAg\\m\u0017"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprsyp)(this)).spr_u201D_)))))).append((java.lang.String)((com.spire.presentation.packages.sprnhl.spr_u2156__u201C_((java.lang.String)(("8.q-pyv688j>k"))))))))).toString())), (java.lang.Throwable)(recoveredValue3));
         throw recoveredValue16;
      } catch (java.lang.reflect.InvocationTargetException recoveredValue17) {
         java.lang.RuntimeException recoveredValue31 = new java.lang.RuntimeException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sproqo.spr_u2156__u201C_((java.lang.String)(("qi^dRl\u0017|X(^fAg\\m\u0017"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprsyp)(this)).spr_u201D_)))))).append((java.lang.String)((com.spire.presentation.packages.sprnhl.spr_u2156__u201C_((java.lang.String)(("8.q-pyv688j>k"))))))))).toString())), (java.lang.Throwable)((((java.lang.reflect.InvocationTargetException)(recoveredValue17)).getTargetException())));
         throw recoveredValue31;
      } catch (java.lang.IllegalAccessException recoveredValue32) {
         java.lang.AssertionError recoveredValue34 = new java.lang.AssertionError((java.lang.Object)(recoveredValue32));
         throw recoveredValue34;
      }
   }

   public sprsyp(sprjjq sprjjq, Constructor constructor) {
      this.spr_u2031_ = sprjjq;
      this.spr_u201D_ = constructor;
   }
}
