package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprtcca {
   public static String spr_u2026_ = "lvl";
   public sprhfr[] spr_u203C_;
   public String spr_u201D_;
   public String spr_u2031_;

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u2026_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (!this.spr_u2031_.equals("")) {
         sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("ptCount", this.spr_u2031_);
      }

      if (this.spr_u201D_ != null && !"".equals(this.spr_u201D_)) {
         sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("formatCode", this.spr_u201D_);
      }

      if (this.spr_u203C_ != null) {
         sprhfr[] a = this.spr_u203C_;
         int i = this.spr_u203C_.length;

         int ax;
         for (int k = ax = 0; k < i; k = ax) {
            sprhfr axx = a[ax];
            ax++;
            sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(axx);
         }
      }
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      this.spr_u2031_ = sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("ptCount");
      this.spr_u201D_ = sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("formatCode");
      this.spr_u203C_ = sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */("pt", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
   }
}
