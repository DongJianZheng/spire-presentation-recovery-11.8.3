package com.spire.presentation.packages;

import com.spire.presentation.AppException;
import com.spire.presentation.ShapeAdjust;
import com.spire.presentation.TextShapeType;
import java.lang.reflect.InvocationTargetException;

public class sprieca {
   public ShapeAdjust[] spr_u2026_ = null;
   public static sprvqz spr_u203C_;
   private TextShapeType spr_u201D_ = TextShapeType.UN_DEFINED;
   public sprmy spr_u2031_;

   public void spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr sprhfr, String s, String s1) {
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s1)) == null) {
         this.spr_u2026_ = null;
         this.spr_u201D_ = TextShapeType.UN_DEFINED;
      } else {
         sprmy[] asprmy1 = new sprmy[1];
         boolean flag = true;
         asprmy1[0] = this.spr_u2031_;
         sprmy[] ax = asprmy1;
         this.spr_u2026_ = sprepr.spr_u2595__u253D_/* $VF was: spr▕┽ */(sprhfrx, null, ax);
         this.spr_u2031_ = ax[0];
         this.spr_u201D_ = TextShapeType.getTextShapeTypeFromValue(sprhfrx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u203C_, "prst", "", 0));
      }
   }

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
      spr_u203C_ = new sprvqz(astring);
   }

   public void spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      if (this.spr_u201D_ != TextShapeType.UN_DEFINED) {
         sprhfr sprhfrx = sprhfr.spr_u21AE__u253B_/* $VF was: spr↮┻ */(s, s, s1);
         if (this.spr_u2026_ != null && this.spr_u2026_.length > 0) {
            sprepr.spr_u2504__u253E_/* $VF was: spr┄┾ */(sprhfrx, this.spr_u2026_);
         }

         if (this.spr_u201D_ != TextShapeType.CUSTOM) {
            sprhfrx.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u203C_, "prst", "", this.spr_u201D_.getValue(), -1);
         } else {
            try {
               throw new AppException(sprznj.spr_u2156__u201C_/* $VF was: spr⅖“ */("Lh`yKey}}Ya}}#[xkyw`8dv-H\u007f}~}yLh`yKey}}#"));
            } catch (AppException appexception) {
               appexception.printStackTrace();
            }
         }
      }
   }

   public TextShapeType spr_u201D__u253C_/* $VF was: spr”┼ */() {
      return this.spr_u201D_;
   }

   public void spr_u251C__u2153_/* $VF was: spr├⅓ */(TextShapeType textshapetype) {
      this.spr_u201D_ = textshapetype;
   }

   public void spr_u258F__u2153_/* $VF was: spr▏⅓ */(sprieca sprieca) {
      if (sprieca.spr_u2026_ != null) {
         ShapeAdjust[] ashapeadjust1 = new ShapeAdjust[sprieca.spr_u2026_.length];
         boolean flag = true;
         this.spr_u2026_ = ashapeadjust1;

         int a;
         for (int k = a = 0; k < this.spr_u2026_.length; k = a) {
            ShapeAdjust[] ashapeadjust = this.spr_u2026_;
            int j = a;
            ShapeAdjust shapeadjust = new ShapeAdjust(sprieca.spr_u2026_[a]);
            a++;
            ashapeadjust[j] = shapeadjust;
         }
      } else {
         this.spr_u2026_ = null;
      }

      this.spr_u201D_ = sprieca.spr_u201D_;
   }
}
