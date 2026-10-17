package com.spire.presentation.packages;

import com.spire.presentation.charts.ChartDataLabelPosition;
import com.spire.presentation.collections.CommentList;
import java.lang.reflect.InvocationTargetException;

public class sprzbca {
   public ChartDataLabelPosition spr_u203C_;
   public static sprvqz spr_u201D_;
   public static String spr_u2031_ = "dLblPos";

   public void spr_u2590__u3020_/* $VF was: spr▐〠 */(sprhfr sprhfr) {
      if (this.spr_u203C_.getValue() != -1) {
         sprhfr.spr_u25CD__u253B_/* $VF was: spr◍┻ */(spr_u201D_, "pos", "", this.spr_u203C_.getValue());
      }
   }

   static {
      String[] astring = new String[9];
      boolean flag = true;
      astring[0] = "b";
      astring[1] = "bestFit";
      astring[2] = "ctr";
      astring[3] = CommentList.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b  /\u0011+");
      astring[4] = spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u001fj\u001fK");
      astring[5] = "l";
      astring[6] = CommentList.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r;\u0016\u000b\f*");
      astring[7] = "r";
      astring[8] = "t";
      spr_u201D_ = new sprvqz(astring);
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u203C_ = ChartDataLabelPosition.getChartDataLabelPositionFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u201D_, "val", "", 0));
   }

   public void spr_u233C__u3027_/* $VF was: spr⌼〧 */(sprhfr sprhfr) {
      this.spr_u203C_ = ChartDataLabelPosition.getChartDataLabelPositionFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u201D_, "pos", "", 0));
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()).spr_u25CD__u253B_/* $VF was: spr◍┻ */(spr_u201D_, "val", "", this.spr_u203C_.getValue());
   }
}
