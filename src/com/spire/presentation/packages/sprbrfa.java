package com.spire.presentation.packages;

import java.awt.color.ColorSpace;

public final class sprbrfa extends ColorSpace {
   private static final double spr_u203C_ = 0.4166666666666667;
   private static ColorSpace spr_u201D_ = null;
   private ColorSpace spr_u2031_ ;

   public static final synchronized ColorSpace spr_u232C__u2527_/* $VF was: spr⌬┧ */() {
      if (spr_u201D_ == null) {
         spr_u201D_ = new sprbrfa();
      }

      return spr_u201D_;
   }

   @Override
   public boolean equals(Object object) {
      return object != null && object instanceof sprbrfa;
   }

   @Override
   public float[] toRGB(float[] afloat) {
      float f = afloat[0];
      float f1 = afloat[1];
      float f2 = afloat[2];
      float f3 = afloat[3];
      float f4 = 1.0F - f3;
      float[] afloat2 = new float[3];
      boolean flag = true;
      afloat2[0] = f4 * (1.0F - f);
      afloat2[1] = f4 * (1.0F - f1);
      afloat2[2] = f4 * (1.0F - f2);
      float[] afloat1 = afloat2;

      int i;
      for (int j = i = 0; j < 3; j = ++i) {
         float f5;
         if ((f5 = afloat1[i]) < 0.0F) {
            f5 = 0.0F;
         }

         if (f5 < 0.0031308F) {
            afloat1[i] = 12.92F * f5;
         } else {
            if (f5 > 1.0F) {
               f5 = 1.0F;
            }

            afloat1[i] = (float)(1.055 * Math.pow(f5, 0.4166666666666667) - 0.055);
         }
      }

      return afloat1;
   }

   @Override
   public int hashCode() {
      return spr_u201D_.hashCode();
   }

   @Override
   public float[] fromCIEXYZ(float[] afloat) {
      return this.fromRGB(this.spr_u2031_.fromCIEXYZ(afloat));
   }

   @Override
   public float[] fromRGB(float[] afloat) {
      int i;
      for (int j = i = 0; j < 3; j = ++i) {
         if (afloat[i] < 0.040449936F) {
            afloat[i] /= 12.92F;
         } else {
            afloat[i] = (float)Math.pow((afloat[i] + 0.055) / 1.055, 2.4);
         }
      }

      float f4 = 1.0F - afloat[0];
      float f = 1.0F - afloat[1];
      float f1 = 1.0F - afloat[2];
      float f2;
      float f5;
      if ((f2 = Math.min(f4, Math.min(f, f1))) != 1.0F) {
         float f3 = 1.0F - f2;
         f5 = (f4 - f2) / f3;
         f = (f - f2) / f3;
         f1 = (f1 - f2) / f3;
      } else {
         f1 = 0.0F;
         f = 0.0F;
         f5 = 0.0F;
      }

      float[] afloat1 = new float[4];
      boolean flag = true;
      afloat1[0] = f5;
      afloat1[1] = f;
      afloat1[2] = f1;
      afloat1[3] = f2;
      return afloat1;
   }

   @Override
   public float[] toCIEXYZ(float[] afloat) {
      return this.spr_u2031_.toCIEXYZ(this.toRGB(afloat));
   }


   private sprbrfa() {
      super((int)(9), (int)(4));
      java.awt.color.ColorSpace recoveredValue0 = java.awt.color.ColorSpace.getInstance((int)(1004));
      this.spr_u2031_ = recoveredValue0;
      return;
   }
}
