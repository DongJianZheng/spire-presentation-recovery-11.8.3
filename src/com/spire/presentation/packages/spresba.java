package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class spresba {
   public int spr_u201D_ = 0;
   public boolean spr_u2031_ = false;

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      String s;
      sprhfr sprhfrx;
      if (this.spr_u2031_) {
         s = "rotX";
         sprhfrx = sprhfr;
      } else {
         s = "rotY";
         sprhfrx = sprhfr;
      }

      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, sprhfrx.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u201D_ = sprhfr.spr_u251F__u253B_/* $VF was: spr┟┻ */("val", "", 0);
   }

   public spresba(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      String s;
      sprhfr sprhfrx;
      if (this.spr_u2031_) {
         s = "rotX";
         sprhfrx = sprhfr;
      } else {
         s = "rotY";
         sprhfrx = sprhfr;
      }

      sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, sprhfrx.spr_u25A0__u250E_/* $VF was: spr■┎ */()).spr_u2593__u253A_/* $VF was: spr▓┺ */("val", "", this.spr_u201D_, -1);
   }
}
