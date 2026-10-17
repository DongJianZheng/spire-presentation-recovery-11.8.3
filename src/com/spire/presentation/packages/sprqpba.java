package com.spire.presentation.packages;

import com.spire.presentation.charts.ChartMarkerType;
import java.lang.reflect.InvocationTargetException;

public class sprqpba {
   public static String spr_u203C_ = "symbol";
   public ChartMarkerType spr_u201D_ = ChartMarkerType.UN_DEFINED;
   public static sprvqz spr_u2031_;

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u203C_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u201D_ = ChartMarkerType.getChartMarkerTypeFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2031_, "val", "", -1));
   }

   static {
      String[] astring = new String[11];
      boolean flag = true;
      astring[0] = "circle";
      astring[1] = "dash";
      astring[2] = "diamond";
      astring[3] = "dot";
      astring[4] = "none";
      astring[5] = "picture";
      astring[6] = "plus";
      astring[7] = "square";
      astring[8] = sprzna.spr_u2156__u201C_/* $VF was: spr⅖“ */("x}j{");
      astring[9] = "triangle";
      astring[10] = "x";
      spr_u2031_ = new sprvqz(astring);
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (this.spr_u201D_ != ChartMarkerType.UN_DEFINED) {
         sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u203C_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()).spr_u25CD__u253B_/* $VF was: spr◍┻ */(spr_u2031_, "val", "", this.spr_u201D_.getValue());
      }
   }
}
