package com.spire.presentation.packages;

import com.spire.presentation.charts.ChartShapeType;
import java.lang.reflect.InvocationTargetException;

public class sprkxba {
   public static String spr_u203C_ = "shape";
   public static sprvqz spr_u201D_;
   public ChartShapeType spr_u2031_ = ChartShapeType.BOX;

   static {
      String[] astring = new String[6];
      boolean flag = true;
      astring[0] = sprfvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\u0013U");
      astring[1] = sprdgha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001A\fK");
      astring[2] = sprfvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u0013C\u0019y\u0013`\u001dU");
      astring[3] = sprdgha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001W\u000eG\fJ\u0007\\");
      astring[4] = sprfvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u0005_\u001d@\u0015I");
      astring[5] = sprdgha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012W\u0010O\u000fG\u0006z\rc\u0003V");
      spr_u201D_ = new sprvqz(astring);
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u203C_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u2031_ = ChartShapeType.getChartShapeTypeFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u201D_, "val", "", ChartShapeType.BOX.getValue()));
   }

   public sprkxba() {
   }

   public sprkxba(ChartShapeType chartshapetype) {
      this.spr_u2031_ = chartshapetype;
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u203C_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()).spr_u25CD__u253B_/* $VF was: spr◍┻ */(spr_u201D_, "val", "", this.spr_u2031_.getValue());
   }
}
