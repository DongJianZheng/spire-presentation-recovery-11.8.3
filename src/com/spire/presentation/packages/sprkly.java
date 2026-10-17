package com.spire.presentation.packages;

import com.spire.presentation.drawing.OuterShadowEffect;

@sprtea
public class sprkly {
   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @sprtea
   public static void spr_u2158__u258E_/* $VF was: spr⅘▎ */(OuterShadowEffect outershadoweffect, spruny spruny, sprvpy sprvpy, sprjoy sprjoy) throws Exception {
      if (outershadoweffect != null) {
         sprfly sprfly = spruny.spr_u25A5__u251F_/* $VF was: spr▥┟ */();
         sprfly sprflyx = sprvpy.spr_u25A5__u251F_/* $VF was: spr▥┟ */();
         if (outershadoweffect.getBlurRadius() != 0.0) {
            sprflyx.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(540, (long)(outershadoweffect.getBlurRadius() * 12700.0 + 0.5)));
         }

         sprqqy.spr_u222B__u258E_/* $VF was: spr∫▎ */(new sprvly(outershadoweffect.getDistance(), outershadoweffect.getDirection()), spruny);
         sprmny.spr_u253B__u258E_/* $VF was: spr┻▎ */(outershadoweffect.getColorFormat(), sprfly, 513, 516, sprjoy);
         switch (spromy.spr_u2031_[outershadoweffect.getRectangleAlign().ordinal()]) {
            case 1:

               sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(528, 4294934528L));
               sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(529, 4294934528L));
               break;
            case 2:
               sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(529, 4294934528L));
               break;
            case 3:
               sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(528, 32768L));
               sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(529, 4294934528L));
               break;
            case 4:
               sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(528, 4294934528L));
            case 5:
               break;
            case 6:
               sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(528, 32768L));
               break;
            case 7:
               sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(528, 4294934528L));
               sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(529, 32768L));
               break;
            case 8:
            case 9:
               sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(529, 32768L));
               break;
            case 10:
               sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(528, 32768L));
               sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(529, 32768L));
               break;
            default:
               throw new Exception();
         }

         int i = 65536;
         int j = 65536;
         if (outershadoweffect.getHorizontalScalingFactor() != 100.0F) {
            sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(
               new sprnqy(
                  521,
                  i = (int)(
                     outershadoweffect.getHorizontalScalingFactor() * 65536.0 / 100.0
                        + sprrgga.spr_u250E__u2042__uFEFF__u2014_/* $VF was: spr┎⁂﻿— */(outershadoweffect.getHorizontalScalingFactor()) * 0.5
                  )
               )
            );
         }

         if (outershadoweffect.getVerticalScalingFactor() != 100.0F) {
            sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(
               new sprnqy(
                  524,
                  j = (int)(
                     outershadoweffect.getVerticalScalingFactor() * 65536.0 / 100.0
                        + sprrgga.spr_u250E__u2042__uFEFF__u2014_/* $VF was: spr┎⁂﻿— */(outershadoweffect.getVerticalScalingFactor()) * 0.5
                  )
               )
            );
         }

         if (outershadoweffect.getHorizontalSkew() != 0.0F) {
            sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(
               new sprnqy(
                  522,
                  (long)(
                     i * Math.tan(outershadoweffect.getHorizontalSkew() * Math.PI / 180.0)
                        + sprrgga.spr_u250E__u2042__uFEFF__u2014_/* $VF was: spr┎⁂﻿— */(outershadoweffect.getHorizontalSkew()) * 0.5
                  )
               )
            );
         }

         if (outershadoweffect.getVerticalSkew() != 0.0F) {
            sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(
               new sprnqy(
                  523,
                  (long)(
                     j * Math.tan(outershadoweffect.getVerticalSkew() * Math.PI / 180.0)
                        + sprrgga.spr_u250E__u2042__uFEFF__u2014_/* $VF was: spr┎⁂﻿— */(outershadoweffect.getVerticalSkew()) * 0.5
                  )
               )
            );
         }
      }
   }
}
