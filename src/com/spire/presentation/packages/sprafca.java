package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprafca {
   public sprhfr spr_u2020_;
   public static String spr_u2026_ = "numDim";
   public String spr_u203C_;
   public static String spr_u201D_ = "strDim";
   public sprtcca[] spr_u2031_;

   public void spr_u25A5__u2539_/* $VF was: spr▥┹ */(sprhfr sprhfr, String s) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u203C_ = sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("type");
      this.spr_u2020_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("f", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */(sprtcca.spr_u2026_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()).length > 0) {
         sprhfr[] asprhfr = sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */(sprtcca.spr_u2026_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
         if (this.spr_u2031_ == null) {
            sprtcca[] asprtcca = new sprtcca[asprhfr.length];
            boolean flag = true;
            this.spr_u2031_ = asprtcca;
         }

         int a;
         for (int j = a = 0; j < asprhfr.length; j = a) {
            this.spr_u2031_[a] = new sprtcca();
            this.spr_u2031_[a].spr_u2504__u2538_/* $VF was: spr┄┸ */(asprhfr[a++]);
         }
      }
   }

   public void spr_u251C__u3020_/* $VF was: spr├〠 */(sprhfr sprhfr, String s) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (!this.spr_u203C_.equals("")) {
         sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("type", this.spr_u203C_);
      }

      if (this.spr_u2020_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2020_);
      }

      if (this.spr_u2031_ != null) {
         sprtcca[] a = this.spr_u2031_;
         int i = this.spr_u2031_.length;

         int ax;
         for (int k = ax = 0; k < i; k = ax) {
            a[ax++].spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
         }
      }
   }
}
