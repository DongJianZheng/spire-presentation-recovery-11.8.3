package com.spire.presentation.packages;

import com.spire.presentation.charts.ChartLegendPositionType;
import java.lang.reflect.InvocationTargetException;

public class spreaca {
   public static sprvqz spr_u203C_;
   public static String spr_u201D_ = "legendPos";
   public ChartLegendPositionType spr_u2031_ = ChartLegendPositionType.RIGHT;

   public void spr_u2590__u3020_/* $VF was: spr▐〠 */(sprhfr sprhfr) {
      sprhfr.spr_u25CD__u253B_/* $VF was: spr◍┻ */(spr_u203C_, "pos", "", this.spr_u2031_.getValue());
   }

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "b";
      astring[1] = "l";
      astring[2] = "r";
      astring[3] = "t";
      astring[4] = "tr";
      spr_u203C_ = new sprvqz(astring);
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()).spr_u25CD__u253B_/* $VF was: spr◍┻ */(spr_u203C_, "val", "", this.spr_u2031_.getValue());
   }

   public void spr_u233C__u3027_/* $VF was: spr⌼〧 */(sprhfr sprhfr) {
      this.spr_u2031_ = ChartLegendPositionType.getChartLegendPositionTypeFromValue(
         sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u203C_, "pos", "", ChartLegendPositionType.RIGHT.getValue())
      );
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u2031_ = ChartLegendPositionType.getChartLegendPositionTypeFromValue(
         sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u203C_, "val", "", ChartLegendPositionType.RIGHT.getValue())
      );
   }
}
