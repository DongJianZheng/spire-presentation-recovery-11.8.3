package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprhxba {
   public boolean spr_u203C_ = true;
   public sprbdca spr_u201D_;
   public String spr_u2031_;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprhxba(sprbdca sprbdca) {
      this.spr_u201D_ = sprbdca;
      switch (sprnaca.spr_u2031_[this.spr_u201D_.ordinal()]) {
         case 1:

            this.spr_u2031_ = "applyToEnd";
            return;
         case 2:
            this.spr_u2031_ = "applyToFront";
            return;
         case 3:
            this.spr_u2031_ = "applyToSides";
      }
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(this.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()).spr_u258B__u253A_/* $VF was: spr▋┺ */("val", "", this.spr_u203C_, true);
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(this.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u203C_ = sprhfr.spr_u00AE__u253C_/* $VF was: spr®┼ */("val", "", true);
   }
}
