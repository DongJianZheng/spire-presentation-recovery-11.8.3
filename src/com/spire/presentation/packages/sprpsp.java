package com.spire.presentation.packages;

import java.io.IOException;
import java.lang.reflect.Method;

public final class sprpsp extends Exception {
   private static final Method spr_u201D_;
   private IOException spr_u2031_;

   static {
      Method method1;
      label13: {
         Method method;
         try {
            String s = sprzto.spr_u2156__u201C_/* $VF was: spr⅖“ */("F5C\u0002R!W#B\"T4C");
            Class[] aclass = new Class[1];
            boolean flag = true;
            aclass[0] = Throwable.class;
            method = Throwable.class.getDeclaredMethod(s, aclass);
         } catch (Exception exception) {
            method1 = method = null;
            break label13;
         }

         method1 = method;
      }

      spr_u201D_ = method1;
   }

   public void spr_u2503__u2536_(java.io.IOException arg0) {
      java.io.IOException recoveredValue0 = this.spr_u2031_;
      this.spr_u2590__u252B_((java.io.IOException)(arg0), (java.io.IOException)(recoveredValue0));
      this.spr_u2031_ = arg0;
      return;
   }

   public IOException spr_u25A7__u2536_/* $VF was: spr▧┶ */() {
      return this.spr_u2031_;
   }

   public sprpsp(IOException ioexception) {
      super(ioexception);
      this.spr_u2031_ = ioexception;
   }

   private void spr_u2590__u252B_(java.io.IOException arg0, java.io.IOException arg1) {
      java.lang.reflect.Method recoveredValue0 = com.spire.presentation.packages.sprpsp.spr_u201D_;
      if (recoveredValue0 == null) {
         return;
      } else {
         try {
            java.lang.reflect.Method recoveredValue1 = com.spire.presentation.packages.sprpsp.spr_u201D_;
            java.lang.Object[] recoveredValue2 = new java.lang.Object[1];
            ((java.lang.Object[])(recoveredValue2))[0] = arg1;
            java.lang.Object recoveredValue3 = ((java.lang.reflect.Method)(recoveredValue1)).invoke((java.lang.Object)(arg0), (java.lang.Object[])(recoveredValue2));
            return;
         } catch (java.lang.reflect.InvocationTargetException recoveredValue4) {
            return;
         } catch (java.lang.IllegalAccessException recoveredValue5) {
            return;
         }
      }
   }
}
