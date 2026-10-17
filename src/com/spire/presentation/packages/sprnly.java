package com.spire.presentation.packages;

import com.spire.presentation.RelativeRectangle;
import com.spire.presentation.TileFlipMode;
import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.GradientFillFormat;
import com.spire.presentation.drawing.GradientShapeType;

@sprtea
public class sprnly {
   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @sprtea
   public static void spr_u2502__u258F_/* $VF was: spr│▏ */(GradientFillFormat gradientfillformat, spruny spruny, sprjoy sprjoy) throws Exception {
      sprfly a = spruny.spr_u25A5__u251F_/* $VF was: spr▥┟ */();
      a.spr_u258B__u2514_/* $VF was: spr▋└ */(384);
      a.spr_u258B__u2514_/* $VF was: spr▋└ */(395);
      if (gradientfillformat.getGradientShape() == GradientShapeType.NONE && gradientfillformat.getGradientStops().getCount() == 0) {
         gradientfillformat.setGradientShape(GradientShapeType.LINEAR);
         gradientfillformat.getLinearGradientFill().setAngle(0.0F);
      }

      sprfly sprflyx;
      switch (sprmjy.spr_u2031_[gradientfillformat.getGradientShape().ordinal()]) {
         case 1:

            a.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprnqy(384, 4L));
            if (gradientfillformat.getLinearGradientFill().getAngle() != 90.0F) {
               float ax;
               if ((ax = 90.0F - gradientfillformat.getLinearGradientFill().getAngle()) < 0.0F) {
                  ax += 360.0F;
               }

               if (ax != 0.0F) {
                  a.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprnqy(395, (long)(ax * 65536.0F)));
               }
            }
         case 3:
         case 5:
            sprflyx = a;
            break;
         case 2:
            sprflyx = a;
            a.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprnqy(384, 5L));
            break;
         case 4:
            sprflyx = a;
            a.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprnqy(384, 6L));
            break;
         default:
            throw new Exception();
      }

      sprflyx.spr_u258B__u2514_/* $VF was: spr▋└ */(385);
      a.spr_u258B__u2514_/* $VF was: spr▋└ */(386);
      a.spr_u258B__u2514_/* $VF was: spr▋└ */(387);
      a.spr_u258B__u2514_/* $VF was: spr▋└ */(388);
      a.spr_u258B__u2514_/* $VF was: spr▋└ */(407);
      int j1 = gradientfillformat.getGradientStops().getCount();
      int i = 0;
      int j = 0;
      if (j1 == 0) {
         gradientfillformat.getGradientStops().spr_u2508__u3020_/* $VF was: spr┈〠 */(0.0F, new ColorFormat(gradientfillformat, sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */()));
         gradientfillformat.getGradientStops().spr_u2508__u3020_/* $VF was: spr┈〠 */(1.0F, new ColorFormat(gradientfillformat, sprmqja.spr_u252C__u25A1_/* $VF was: spr┬□ */()));
         j1 = gradientfillformat.getGradientStops().getCount();
      }

      if (j1 > 0) {
         sprmny.spr_u253B__u258E_/* $VF was: spr┻▎ */(gradientfillformat.getGradientStops().get(0).getColor(), a, 385, 386, sprjoy);
         sprmny.spr_u253B__u258E_/* $VF was: spr┻▎ */(gradientfillformat.getGradientStops().get(j1 - 1).getColor(), a, 387, 388, sprjoy);
         i = gradientfillformat.getGradientStops().get(0).getPosition() == 0.0F ? 1 : 0;
         j = gradientfillformat.getGradientStops().get(j1 - 1).getPosition() == 1.0F ? 1 : 0;
      }

      if (i == 0 || j == 0 || j1 != 2) {
         int k = j != 0 ? 1 : 0;
         int l = 0;
         sprhly sprhly = new sprhly(407, j1 - k - l, 8);

         int ax;
         for (int k1 = ax = l; k1 < j1 - k; k1 = ax) {
            int l1 = ax - l;
            long i2 = sprmny.spr_u215E__u258D_/* $VF was: spr⅞▍ */(gradientfillformat.getGradientStops().get(ax - l).getColor(), sprjoy) & 4294967295L;
            long j2 = (long)(gradientfillformat.getGradientStops().get(ax - l).getPosition() * 65536.0F);
            ax++;
            sprhly.spr_u00AC__u224C_/* $VF was: spr¬≌ */(l1, i2 | j2 << 32);
         }

         a.spr_u2514__u258B_/* $VF was: spr└▋ */(sprhly);
      }

      a.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(396, 100L));
      a.spr_u258B__u2514_/* $VF was: spr▋└ */(397);
      a.spr_u258B__u2514_/* $VF was: spr▋└ */(398);
      a.spr_u258B__u2514_/* $VF was: spr▋└ */(399);
      a.spr_u258B__u2514_/* $VF was: spr▋└ */(400);
      if (gradientfillformat.getGradientShape() == GradientShapeType.RECTANGLE) {
         RelativeRectangle relativerectangle = gradientfillformat.getTileRectangle();
         a.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprnqy(397, (long)(relativerectangle.getX() * 65536.0F)));
         a.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprnqy(398, (long)(relativerectangle.getY() * 65536.0F)));
         a.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprnqy(399, (long)((relativerectangle.getX() + relativerectangle.getWidth()) * 65536.0F)));
         a.spr_u2514__u258B_/* $VF was: spr└▋ */(new sprnqy(400, (long)((relativerectangle.getY() + relativerectangle.getHeight()) * 65536.0F)));
      }

      if (gradientfillformat.getTileFlip() != TileFlipMode.NONE && gradientfillformat.getTileFlip() != TileFlipMode.UN_DEFINED) {
      }
   }
}
