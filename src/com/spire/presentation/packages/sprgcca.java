package com.spire.presentation.packages;

import com.spire.presentation.charts.AxisPositionType;
import java.lang.reflect.InvocationTargetException;

public class sprgcca {
   public AxisPositionType spr_u203C_;
   public static String spr_u201D_ = "axPos";
   public static sprvqz spr_u2031_;

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u203C_ = AxisPositionType.getAxisPositionTypeFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2031_, "val", "", 0));
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = AxisPositionType.BOTTOM;
      }

      sprhfr.spr_u25CD__u253B_/* $VF was: spr◍┻ */(spr_u2031_, "val", "", this.spr_u203C_.getValue());
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "b";
      astring[1] = "l";
      astring[2] = "r";
      astring[3] = "t";
      spr_u2031_ = new sprvqz(astring);
   }
}
