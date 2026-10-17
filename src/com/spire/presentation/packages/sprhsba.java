package com.spire.presentation.packages;

import com.spire.presentation.charts.ChartBaseUnitType;
import java.lang.reflect.InvocationTargetException;

public class sprhsba {
   public static sprvqz spr_u203C_;
   public static String spr_u201D_ = "minorTimeUnit";
   public ChartBaseUnitType spr_u2031_ = ChartBaseUnitType.DAYS;

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u2031_ = ChartBaseUnitType.getChartBaseUnitTypeFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u203C_, "val", "", ChartBaseUnitType.DAYS.getValue()));
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = sprjtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cm\u0001\u007f");
      astring[1] = sprabaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("nsmhko");
      astring[2] = sprjtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u001dm\n\u007f");
      spr_u203C_ = new sprvqz(astring);
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())
         .spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u203C_, "val", "", this.spr_u2031_.getValue(), ChartBaseUnitType.DAYS.getValue());
   }
}
