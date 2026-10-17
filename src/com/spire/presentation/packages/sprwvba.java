package com.spire.presentation.packages;

import com.spire.presentation.charts.TickLabelPositionType;
import java.lang.reflect.InvocationTargetException;

public class sprwvba {
   public static String spr_u203C_ = "tickLblPos";
   public TickLabelPositionType spr_u201D_ = TickLabelPositionType.TICK_LABEL_POSITION_NEXT_TO_AXIS;
   public static sprvqz spr_u2031_;

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = sprbhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("k$d%");
      astring[1] = sprlrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011N\n");
      astring[2] = sprbhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("m({9W\"");
      astring[3] = "none";
      spr_u2031_ = new sprvqz(astring);
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u203C_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u201D_ = TickLabelPositionType.getTickLabelPositionTypeFromValue(
         sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2031_, "val", "", TickLabelPositionType.TICK_LABEL_POSITION_NEXT_TO_AXIS.getValue())
      );
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u203C_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()).spr_u25CD__u253B_/* $VF was: spr◍┻ */(spr_u2031_, "val", "", this.spr_u201D_.getValue());
   }
}
