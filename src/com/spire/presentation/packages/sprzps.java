package com.spire.presentation.packages;

import com.spire.presentation.TextShapeType;

public class sprzps {
   public static sprvqz spr_u2031_;

   static {
      String[] astring = new String[41];
      boolean flag = true;
      astring[0] = "textNoShape";
      astring[1] = "textPlain";
      astring[2] = "textStop";
      astring[3] = "textTriangle";
      astring[4] = "textTriangleInverted";
      astring[5] = "textChevron";
      astring[6] = "textChevronInverted";
      astring[7] = "textRingInside";
      astring[8] = "textRingOutside";
      astring[9] = "textArchUp";
      astring[10] = "textArchDown";
      astring[11] = "textCircle";
      astring[12] = "textButton";
      astring[13] = "textArchUpPour";
      astring[14] = "textArchDownPour";
      astring[15] = "textCirclePour";
      astring[16] = "textButtonPour";
      astring[17] = "textCurveUp";
      astring[18] = "textCurveDown";
      astring[19] = "textCanUp";
      astring[20] = "textCanDown";
      astring[21] = "textWave1";
      astring[22] = "textWave2";
      astring[23] = "textDoubleWave1";
      astring[24] = "textWave4";
      astring[25] = "textInflate";
      astring[26] = "textDeflate";
      astring[27] = "textInflateBottom";
      astring[28] = "textDeflateBottom";
      astring[29] = "textInflateTop";
      astring[30] = "textDeflateTop";
      astring[31] = "textDeflateInflate";
      astring[32] = "textDeflateInflateDeflate";
      astring[33] = "textFadeRight";
      astring[34] = "textFadeLeft";
      astring[35] = "textFadeUp";
      astring[36] = "textFadeDown";
      astring[37] = "textSlantUp";
      astring[38] = "textSlantDown";
      astring[39] = "textCascadeUp";
      astring[40] = "textCascadeDown";
      spr_u2031_ = new sprvqz(astring);
   }

   public static String spr_u2588__u2555_/* $VF was: spr█╕ */(TextShapeType textshapetype) {
      return spr_u2031_.spr_u2534_/* $VF was: spr┴ */(textshapetype.getValue());
   }

   public static TextShapeType spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return TextShapeType.getTextShapeTypeFromValue(spr_u2031_.spr_u251A_/* $VF was: spr┚ */(s));
   }
}
