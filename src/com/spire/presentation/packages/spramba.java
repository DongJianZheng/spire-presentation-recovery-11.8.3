package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class spramba {
   public boolean spr_u201D_;
   public boolean spr_u2031_ = true;

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("protection", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u201D_) {
         sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("hidden", "1");
      }

      if (!this.spr_u2031_) {
         sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("locked", "0");
      }
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      this.spr_u2031_ = !"0".equals(sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("locked"));
      this.spr_u201D_ = !"0".equals(sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("hidden"));
   }

   public spramba() {
      this.spr_u201D_ = false;
   }
}
