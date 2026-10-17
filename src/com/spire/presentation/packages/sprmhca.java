package com.spire.presentation.packages;

import com.spire.presentation.charts.ChartBaseUnitType;
import java.lang.reflect.InvocationTargetException;

public class sprmhca {
   public ChartBaseUnitType spr_u203C_ = ChartBaseUnitType.DAYS;
   public static String spr_u201D_ = "baseTimeUnit";
   public static sprvqz spr_u2031_;

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = sprtwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\u0001\u001f\u0013");
      astring[1] = sprnoq.spr_u2156__u201C_/* $VF was: spr⅖“ */("H/K4M3");
      astring[2] = sprtwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u0003\u0001\u0014\u0013");
      spr_u2031_ = new sprvqz(astring);
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u203C_ = ChartBaseUnitType.getChartBaseUnitTypeFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2031_, "val", "", ChartBaseUnitType.AUTO.getValue()));
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())
         .spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2031_, "val", "", this.spr_u203C_.getValue(), ChartBaseUnitType.DAYS.getValue());
   }
}
