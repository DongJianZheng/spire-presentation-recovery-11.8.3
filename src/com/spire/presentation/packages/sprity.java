package com.spire.presentation.packages;

import com.spire.presentation.Cell;
import com.spire.presentation.TriState;
import com.spire.presentation.drawing.FillFormat;

@sprtea
public class sprity {
   @sprtea
   public static void spr_u3020__u258E_/* $VF was: spr〠▎ */(int i, sprvpy sprvpy) {
      if (i != TriState.NULL.getValue()) {
         sprqly a;
         if ((a = (sprqly)sprvpy.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u258C__u258B_/* $VF was: spr▌▋ */(447)) == null) {
            sprvpy.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2514__u258B_/* $VF was: spr└▋ */(a = new sprqly());
         }

         a.spr_u2514__u258D_/* $VF was: spr└▍ */(i == TriState.TRUE.getValue());
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @sprtea
   public static void spr_u254B__u258E_/* $VF was: spr╋▎ */(FillFormat fillformat, spruny spruny, sprvpy sprvpy, boolean i, sprjoy sprjoy) throws Exception {
      if (fillformat != null) {
         Object object = fillformat.spr_u222F__u2026_/* $VF was: spr∯… */();
         sprfly sprfly = spruny.spr_u25A5__u251F_/* $VF was: spr▥┟ */();
         sprqly a = new sprqly();
         sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(a);
         if (i) {
            a.spr_u203B__u258D_/* $VF was: spr※▍ */(true);
            sprfly.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprnqy(403, false, 9150350L));
            sprfly.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprnqy(404, false, 6864350L));
         }

         if (object instanceof sprenr && ((sprenr)object).getUseBackgroundFill()) {
            sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(384, 9L));
            a.spr_u2156__u258D_/* $VF was: spr⅖▍ */(true);
         } else {
            switch (sprvry.spr_u2031_[fillformat.getFillType().ordinal()]) {
               case 1:
               case 2:

                  sprqly sprqlyx;
                  if (object instanceof Cell) {
                     a.spr_uFE34__u258D_/* $VF was: spr︴▍ */(true);
                     sprqlyx = a;
                     a.spr_u25A7__u258C_/* $VF was: spr▧▌ */(false);
                  } else {
                     a.spr_uFE34__u258D_/* $VF was: spr︴▍ */(false);
                     sprqlyx = a;
                     a.spr_u25A7__u258C_/* $VF was: spr▧▌ */(true);
                  }

                  sprqlyx.spr_u2156__u258D_/* $VF was: spr⅖▍ */(false);
                  return;
               case 3:
                  a.spr_u2156__u258D_/* $VF was: spr⅖▍ */(true);
                  sprply.spr_u201C__u258F_/* $VF was: spr“▏ */(fillformat.getPattern(), spruny, sprjoy);
                  return;
               case 4:
                  a.spr_u2156__u258D_/* $VF was: spr⅖▍ */(true);
                  FillFormat fillformat1;
                  if (object instanceof Cell) {
                     a.spr_u25A7__u258C_/* $VF was: spr▧▌ */(false);
                     fillformat1 = fillformat;
                  } else {
                     a.spr_u25A7__u258C_/* $VF was: spr▧▌ */(true);
                     fillformat1 = fillformat;
                  }

                  sprmny.spr_u253B__u258E_/* $VF was: spr┻▎ */(fillformat1.getSolidColor(), sprfly, 385, 386, sprjoy);
                  return;
               case 5:
                  a.spr_u2156__u258D_/* $VF was: spr⅖▍ */(true);
                  sprnly.spr_u2502__u258F_/* $VF was: spr│▏ */(fillformat.getGradient(), spruny, sprjoy);
                  sprfly.spr_u258B__u2514_/* $VF was: spr▋└ */(447);
                  sprqly ax = new sprqly(1048592L);
                  if (fillformat.getRotateWithShape() == TriState.TRUE) {
                     ax.spr_u250E__u258D_/* $VF was: spr┎▍ */(true);
                     ax.spr_u2529__u258D_/* $VF was: spr┩▍ */(true);
                  }

                  sprfly.spr_u2514__u258B_/* $VF was: spr└▋ */(ax);
                  return;
               case 6:
                  a.spr_u2156__u258D_/* $VF was: spr⅖▍ */(true);
                  sprrmy.spr_uFE34__u258F_/* $VF was: spr︴▏ */(fillformat.getPictureFill(), spruny, sprjoy);
                  if (!i) {
                     spr_u3020__u258E_/* $VF was: spr〠▎ */(fillformat.getRotateWithShape().getValue(), sprvpy);
                     return;
                  }

                  return;
               default:
                  throw new IllegalArgumentException();
            }
         }
      }
   }
}
