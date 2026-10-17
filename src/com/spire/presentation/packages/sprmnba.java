package com.spire.presentation.packages;

import com.spire.presentation.charts.TickMarkType;
import java.lang.reflect.InvocationTargetException;

public class sprmnba {
   public static sprvqz spr_u2026_;
   public static String spr_u203C_ = "minorTickMarks";
   public TickMarkType spr_u201D_ = TickMarkType.TICK_MARK_CROSS;
   public static String spr_u2031_ = "minorTickMark";

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "none";
      astring[1] = "cross";
      astring[2] = "in";
      astring[3] = "out";
      spr_u2026_ = new sprvqz(astring);
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u201D_ = TickMarkType.getTickMarkTypeFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2026_, "val", "", TickMarkType.TICK_MARK_CROSS.getValue()));
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())
         .spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2026_, "val", "", this.spr_u201D_.getValue(), TickMarkType.TICK_MARK_CROSS.getValue());
   }

   public void spr_u2590__u3020_/* $VF was: spr▐〠 */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u203C_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())
         .spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2026_, "type", "", this.spr_u201D_.getValue(), TickMarkType.TICK_MARK_CROSS.getValue());
   }

   public void spr_u233C__u3027_/* $VF was: spr⌼〧 */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u203C_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u201D_ = TickMarkType.getTickMarkTypeFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2026_, "type", "", TickMarkType.TICK_MARK_CROSS.getValue()));
   }
}
