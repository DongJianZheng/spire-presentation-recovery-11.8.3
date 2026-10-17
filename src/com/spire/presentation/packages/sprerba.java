package com.spire.presentation.packages;

import com.spire.presentation.charts.ChartBaseUnitType;
import java.lang.reflect.InvocationTargetException;

public class sprerba {
   public static String spr_u203C_ = "majorTimeUnit";
   public ChartBaseUnitType spr_u201D_ = ChartBaseUnitType.DAYS;
   public static sprvqz spr_u2031_;

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u203C_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())
         .spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2031_, "val", "", this.spr_u201D_.getValue(), ChartBaseUnitType.DAYS.getValue());
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = sprsky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b`\u0015r");
      astring[1] = sprcaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u000eu\u0015s\u0012");
      astring[2] = sprsky.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\t`\u001er");
      spr_u2031_ = new sprvqz(astring);
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u203C_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u201D_ = ChartBaseUnitType.getChartBaseUnitTypeFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2031_, "val", "", ChartBaseUnitType.DAYS.getValue()));
   }
}
