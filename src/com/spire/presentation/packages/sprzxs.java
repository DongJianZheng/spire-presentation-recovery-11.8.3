package com.spire.presentation.packages;

import com.spire.presentation.SystemColorType;

public class sprzxs {
   private static sprvqz spr_u2031_;

   static {
      String[] astring = new String[30];
      boolean flag = true;
      astring[0] = "scrollBar";
      astring[1] = "background";
      astring[2] = "activeCaption";
      astring[3] = "inactiveCaption";
      astring[4] = "menu";
      astring[5] = "window";
      astring[6] = "windowFrame";
      astring[7] = "menuText";
      astring[8] = "windowText";
      astring[9] = "captionText";
      astring[10] = "activeBorder";
      astring[11] = "inactiveBorder";
      astring[12] = "appWorkspace";
      astring[13] = "highlight";
      astring[14] = "highlightText";
      astring[15] = "btnFace";
      astring[16] = "btnShadow";
      astring[17] = "grayText";
      astring[18] = "btnText";
      astring[19] = "inactiveCaptionText";
      astring[20] = "btnHighlight";
      astring[21] = "3dDkShadow";
      astring[22] = "3dLight";
      astring[23] = "infoText";
      astring[24] = "infoBk";
      astring[25] = "hotLight";
      astring[26] = "gradientActiveCaption";
      astring[27] = "gradientInactiveCaption";
      astring[28] = "menuHighlight";
      astring[29] = "menuBar";
      spr_u2031_ = new sprvqz(astring);
   }

   public static SystemColorType spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return SystemColorType.getSystemColorTypeFromValue(spr_u2031_.spr_u251A_/* $VF was: spr┚ */(s));
   }

   public static String spr_u2120__u2555_/* $VF was: spr℠╕ */(SystemColorType systemcolortype) {
      return spr_u2031_.spr_u2534_/* $VF was: spr┴ */(systemcolortype.getValue());
   }
}
