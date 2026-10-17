package com.spire.presentation.packages;

import com.spire.presentation.charts.ChartDisplayUnitType;
import java.lang.reflect.InvocationTargetException;

public class sprkyba {
   public static String spr_u203C_ = "builtInUnit";
   public ChartDisplayUnitType spr_u201D_;
   private static sprvqz spr_u2031_;

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u203C_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u201D_ = ChartDisplayUnitType.getChartDisplayUnitTypeFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2031_, "val", "", 0));
   }

   static {
      String[] astring = new String[10];
      boolean flag = true;
      astring[0] = "";
      astring[1] = spronq.spr_u2156__u201C_/* $VF was: spr⅖“ */("s@uQiP\u007fF");
      astring[2] = "thousands";
      astring[3] = sprbtaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("<g&V m=q)l,q");
      astring[4] = spronq.spr_u2156__u201C_/* $VF was: spr⅖“ */("s@uQiP\u007fasZnFz[\u007fF");
      astring[5] = sprbtaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("%k$n!m&q");
      astring[6] = spronq.spr_u2156__u201C_/* $VF was: spr⅖“ */("A~[V\\wYrZuF");
      astring[7] = sprbtaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("j=l,p-f\u0005k$n!m&q");
      astring[8] = spronq.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\\wYrZuF");
      astring[9] = sprbtaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("v:k$n!m&q");
      spr_u2031_ = new sprvqz(astring);
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u203C_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()).spr_u25CD__u253B_/* $VF was: spr◍┻ */(spr_u2031_, "val", "", this.spr_u201D_.getValue());
   }
}
