package com.spire.presentation.packages;

import java.awt.color.ColorSpace;
import java.awt.image.ComponentColorModel;

public final class sprogea extends ComponentColorModel {
   public sprogea(ColorSpace colorspace, boolean i, boolean j) {
      super(colorspace, (boolean)i, (boolean)j, i ? 3 : 1, 3);
   }

   @Override
   public float[] getNormalizedComponents(Object object, float[] afloat, int i) {
      int j = this.getNumComponents();
      if (afloat == null) {
         float[] afloat1 = new float[j + i];
         boolean flag = true;
         afloat = afloat1;
      }

      int[] aint = (int[])object;
      int k = 0;
      int l = i;

      for (int j1 = k; j1 < j; j1 = k) {
         float f2 = (float)(aint[k] & 4294967295L) / (float)((1L << this.getComponentSize(k)) - 1L);
         k++;
         afloat[l] = f2;
         l++;
      }

      k = this.getNumColorComponents();
      float f1;
      if (this.hasAlpha() && this.isAlphaPremultiplied() && (f1 = afloat[k + i]) != 0.0F) {
         float f = 1.0F / f1;

         int i1;
         for (int k1 = i1 = i; k1 < k + i; k1 = i1) {
            int l1 = i1;
            float f3 = afloat[i1] * f;
            i1++;
            afloat[l1] = f3;
         }
      }

      return afloat;
   }
}
