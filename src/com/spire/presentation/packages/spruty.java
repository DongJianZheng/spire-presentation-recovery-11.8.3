package com.spire.presentation.packages;

import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.GradientStop;
import com.spire.presentation.drawing.LineFillFormat;
import java.util.Iterator;

@sprtea
public class spruty {
   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @sprtea
   public static void spr_u2518__u258E_/* $VF was: spr┘▎ */(LineFillFormat linefillformat, sprqiy sprqiy, sprjoy sprjoy) {
      sprfly a;
      sprysy ax;
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(
         (
               ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                  (a = sprqiy.spr_u2505__u258A_/* $VF was: spr┅▊ */().spr_u25A5__u251F_/* $VF was: spr▥┟ */()).spr_u258C__u258B_/* $VF was: spr▌▋ */(511), sprysy.class
               )
            )
            != null
      );
      a.spr_u258B__u2514_/* $VF was: spr▋└ */(513);
      a.spr_u258B__u2514_/* $VF was: spr▋└ */(448);
      a.spr_u258B__u2514_/* $VF was: spr▋└ */(449);
      switch (sprtry.spr_u2031_[linefillformat.getFillType().ordinal()]) {
         case 1:

            ax.spr_u233E__u258B_/* $VF was: spr⌾▋ */(false);
            return;
         case 2:
            ax.spr_u233E__u258B_/* $VF was: spr⌾▋ */(false);
            sprnqy sprnqy = new sprnqy(513, false, 134217730L);
            a.spr_u2514__u258B_/* $VF was: spr└▋ */(sprnqy);
            return;
         case 3:
            return;
         case 4:
            ax.spr_u233E__u258B_/* $VF was: spr⌾▋ */(true);
            sprmny.spr_u253B__u258E_/* $VF was: spr┻▎ */(linefillformat.getSolidFillColor(), a, 448, 449, sprjoy);
            return;
         case 5:
            if (linefillformat.getGradient() != null && linefillformat.getGradient().getGradientStops().getCount() > 0) {
               ColorFormat colorformat = null;
               Iterator iterator = linefillformat.getGradient().getGradientStops().iterator();

               ColorFormat colorformat1;
               while (true) {
                  if (iterator.hasNext()) {
                     GradientStop axx;
                     if ((axx = (GradientStop)iterator.next()).getColor().getColor().getAlpha() == 0) {
                        continue;
                     }

                     colorformat1 = colorformat = axx.getColor();
                     break;
                  }

                  colorformat1 = colorformat;
                  break;
               }

               if (colorformat1 == null) {
                  colorformat = linefillformat.getGradient().getGradientStops().get(0).getColor();
               }

               ax.spr_u233E__u258B_/* $VF was: spr⌾▋ */(true);
               sprmny.spr_u253B__u258E_/* $VF was: spr┻▎ */(colorformat, a, 448, 449, sprjoy);
               return;
            }

            return;
         default:
            throw new UnsupportedOperationException();
      }
   }
}
