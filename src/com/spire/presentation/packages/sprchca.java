package com.spire.presentation.packages;

import com.spire.presentation.charts.DisplayBlanksAsType;
import java.lang.reflect.InvocationTargetException;

public class sprchca {
   public static String spr_u203C_ = "dispBlanksAs";
   public static sprvqz spr_u201D_;
   public DisplayBlanksAsType spr_u2031_ = DisplayBlanksAsType.ZERO;

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "gap";
      astring[1] = "span";
      astring[2] = sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\r\u001e\u0007");
      spr_u201D_ = new sprvqz(astring);
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u203C_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())
         .spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u201D_, "val", "", this.spr_u2031_.getValue(), DisplayBlanksAsType.ZERO.getValue());
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u203C_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u2031_ = DisplayBlanksAsType.getDisplayBlanksAsTypeFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u201D_, "val", "", DisplayBlanksAsType.ZERO.getValue()));
   }
}
