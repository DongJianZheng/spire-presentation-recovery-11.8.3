package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class sprkdq<T> {
   private final Class<?> spr_u203C_;
   private final Class[] spr_u201D_;
   private final String spr_u2031_;

   public Object spr_u2520__u2535_/* $VF was: spr┠┵ */(T object, Object... aobject) {
      try {
         return this.spr_u257C__u2535_/* $VF was: spr╼┵ */((T)object, aobject);
      } catch (InvocationTargetException invocationtargetexception) {
         Throwable throwable;
         if ((throwable = invocationtargetexception.getTargetException()) instanceof RuntimeException) {
            throw (RuntimeException)throwable;
         }

         AssertionError assertionerror = new AssertionError(sprugb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005`5v k3z5jpk(m5~$g?`"));
         assertionerror.initCause(throwable);
         throw assertionerror;
      }
   }

   public boolean spr_u2509__u2535_/* $VF was: spr┉┵ */(T object) {
      return this.spr_u2504__u2534_/* $VF was: spr┄┴ */(object.getClass()) != null;
   }

   public Object spr_u232C__u2534_/* $VF was: spr⌬┴ */(T object, Object... aobject) {
      try {
         return this.spr_u2522__u2535_/* $VF was: spr┢┵ */((T)object, aobject);
      } catch (InvocationTargetException invocationtargetexception) {
         Throwable throwable;
         if ((throwable = invocationtargetexception.getTargetException()) instanceof RuntimeException) {
            throw (RuntimeException)throwable;
         }

         AssertionError assertionerror = new AssertionError(sprbki.spr_u2156__u201C_/* $VF was: spr⅖“ */("V(f>s#`2f\"##{%f6w/l("));
         assertionerror.initCause(throwable);
         throw assertionerror;
      }
   }

   public Object spr_u2522__u2535_/* $VF was: spr┢┵ */(T object, Object... aobject) throws InvocationTargetException {
      Method method;
      if ((method = this.spr_u2504__u2534_/* $VF was: spr┄┴ */(object.getClass())) == null) {
         return null;
      }

      try {
         return method.invoke(object, aobject);
      } catch (IllegalAccessException illegalaccessexception) {
         return null;
      }
   }

   public sprkdq(Class<?> oclass, String s, Class... aclass) {
      this.spr_u203C_ = oclass;
      this.spr_u2031_ = s;
      this.spr_u201D_ = aclass;
   }

   public Object spr_u257C__u2535_/* $VF was: spr╼┵ */(T object, Object... aobject) throws InvocationTargetException {
      Method method;
      if ((method = this.spr_u2504__u2534_/* $VF was: spr┄┴ */(object.getClass())) == null) {
         throw new AssertionError(
            new StringBuilder()
               .insert(0, sprugb.spr_u2156__u201C_/* $VF was: spr⅖“ */("C5z8a4."))
               .append(this.spr_u2031_)
               .append(sprbki.spr_u2156__u201C_/* $VF was: spr⅖“ */("#(l2#5v6s)q2f\"# l4#)a,f%wf"))
               .append(object)
               .toString()
         );
      }

      try {
         return method.invoke(object, aobject);
      } catch (IllegalAccessException illegalaccessexception) {
         AssertionError assertionerror = new AssertionError(
            new StringBuilder().insert(0, sprugb.spr_u2156__u201C_/* $VF was: spr⅖“ */("[>k(~5m$k4b).3a%b4.>a$.3o<bj.")).append(method).toString()
         );
         assertionerror.initCause(illegalaccessexception);
         throw assertionerror;
      }
   }

   private java.lang.reflect.Method spr_u2504__u2534_(java.lang.Class<?> arg0) {
      java.lang.Object recoveredValue0 = null;
      java.lang.String recoveredValue1 = this.spr_u2031_;
      if (recoveredValue1 == null) {
         return (java.lang.reflect.Method)((java.lang.reflect.Method)(recoveredValue0));
      } else {
         java.lang.String recoveredValue2 = this.spr_u2031_;
         java.lang.Class[] recoveredValue3 = this.spr_u201D_;
         java.lang.reflect.Method recoveredValue4 = com.spire.presentation.packages.sprkdq.spr_u25CF__u2535_((java.lang.Class)(arg0), (java.lang.String)(recoveredValue2), (java.lang.Class[])(recoveredValue3));
         java.lang.reflect.Method recoveredValue5 = recoveredValue4;
         if (recoveredValue4 == null) {
            return (java.lang.reflect.Method)(recoveredValue5);
         } else {
            java.lang.Class recoveredValue6 = this.spr_u203C_;
            if (recoveredValue6 == null) {
               return (java.lang.reflect.Method)(recoveredValue5);
            } else {
               java.lang.Class recoveredValue7 = this.spr_u203C_;
               java.lang.Class recoveredValue8 = ((java.lang.reflect.Method)(recoveredValue5)).getReturnType();
               boolean recoveredValue9 = ((java.lang.Class)(recoveredValue7)).isAssignableFrom((java.lang.Class)(recoveredValue8));
               if ((recoveredValue9 ? 1 : 0) != 0) {
                  return (java.lang.reflect.Method)(recoveredValue5);
               } else {
                  java.lang.Object recoveredValue10 = null;
                  return (java.lang.reflect.Method)((java.lang.reflect.Method)(recoveredValue10));
               }
            }
         }
      }
   }

   private static java.lang.reflect.Method spr_u25CF__u2535_(java.lang.Class<?> arg0, java.lang.String arg1, java.lang.Class[] arg2) {
      java.lang.Object recoveredValue0 = null;
      java.lang.reflect.Method recoveredValue1 = (java.lang.reflect.Method)((java.lang.reflect.Method)(recoveredValue0));
      try {
         java.lang.reflect.Method recoveredValue2 = ((java.lang.Class)(arg0)).getMethod((java.lang.String)(arg1), (java.lang.Class[])(arg2));
         java.lang.reflect.Method recoveredValue3 = recoveredValue2;
         recoveredValue1 = (java.lang.reflect.Method)(recoveredValue3);
         int recoveredValue4 = ((java.lang.reflect.Method)(recoveredValue2)).getModifiers();
         int recoveredValue5 = (recoveredValue4 & 1);
         if (recoveredValue5 != 0) {
            return (java.lang.reflect.Method)(recoveredValue3);
         } else {
            java.lang.Object recoveredValue6 = null;
            recoveredValue1 = (java.lang.reflect.Method)((java.lang.reflect.Method)(recoveredValue6));
            return (java.lang.reflect.Method)((java.lang.reflect.Method)(recoveredValue6));
         }
      } catch (java.lang.NoSuchMethodException recoveredValue7) {
         java.lang.reflect.Method recoveredValue8 = recoveredValue1;
         return (java.lang.reflect.Method)(recoveredValue8);
      }
   }
}
