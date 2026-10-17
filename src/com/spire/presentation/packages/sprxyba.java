package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprxyba {
   public sprtgca[] spr_u203C_;
   public sprxzba spr_u201D_;
   public static String spr_u2031_ = "chartData";

   public sprtgca spr_u21AE__u3020_/* $VF was: spr↮〠 */(String s) {
      sprtgca[] a = this.spr_u203C_;
      int i = this.spr_u203C_.length;

      int ax;
      for (int k = ax = 0; k < i; k = ++ax) {
         sprtgca axx;
         if ((axx = a[ax]).spr_u203C_.equals(s)) {
            return axx;
         }
      }

      return null;
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u203C_ != null) {
         sprtgca[] a = this.spr_u203C_;
         int i = this.spr_u203C_.length;

         int ax;
         for (int k = ax = 0; k < i; k = ++ax) {
            sprtgca axx;
            if ((axx = a[ax]) != null) {
               axx.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
            }
         }
      }
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprxzba.spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         if (this.spr_u201D_ == null) {
            this.spr_u201D_ = new sprxzba();
         }

         this.spr_u201D_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */(sprtgca.spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()).length > 0) {
         sprhfr[] asprhfr = sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */(sprtgca.spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
         if (this.spr_u203C_ == null) {
            sprtgca[] asprtgca = new sprtgca[asprhfr.length];
            boolean flag = true;
            this.spr_u203C_ = asprtgca;
         }

         int a;
         for (int j = a = 0; j < asprhfr.length; j = a) {
            this.spr_u203C_[a] = new sprtgca();
            this.spr_u203C_[a].spr_u2504__u2538_/* $VF was: spr┄┸ */(asprhfr[a++]);
         }
      }
   }
}
