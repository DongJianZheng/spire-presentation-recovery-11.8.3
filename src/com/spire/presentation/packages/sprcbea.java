package com.spire.presentation.packages;

import java.awt.geom.AffineTransform;

public final class sprcbea {
   public static sprjea spr_u2102__u2122_/* $VF was: sprℂ™ */(sprjea sprjea, AffineTransform affinetransform) {
      if (affinetransform == null) {
         return sprjea;
      } else {
         float f = (float)affinetransform.getScaleX();
         float f1 = (float)affinetransform.getShearX();
         float f2 = (float)affinetransform.getShearY();
         float f3 = (float)affinetransform.getScaleY();
         if (f1 != 0.0F || f2 != 0.0F) {
            return new sprlwda(sprjea, f, f1, f2, f3);
         } else {
            return f == 1.0F && f3 == 1.0F ? sprjea : new sprbtda(sprjea, f, f3);
         }
      }
   }

   public static sprjea spr_u215B__u2121_/* $VF was: spr⅛℡ */(sprjea sprjea, AffineTransform affinetransform) {
      if (affinetransform == null) {
         return sprjea;
      } else {
         float f = (float)affinetransform.getScaleX();
         float f1 = (float)affinetransform.getShearX();
         float f2 = (float)affinetransform.getShearY();
         float f3 = (float)affinetransform.getScaleY();
         if (f1 != 0.0F || f2 != 0.0F) {
            float f4 = f * f3 - f1 * f2;
            return new sprlwda(sprjea, f3 / f4, -f1 / f4, -f2 / f4, f / f4);
         } else {
            return f == 1.0F && f3 == 1.0F ? sprjea : new sprbtda(sprjea, 1.0F / f, 1.0F / f3);
         }
      }
   }

   public static sprjea spr_u250A__u2121_/* $VF was: spr┊℡ */(sprjea sprjea, AffineTransform affinetransform) {
      if (affinetransform == null) {
         return sprjea;
      }

      float f = (float)affinetransform.getScaleX();
      float f1 = (float)affinetransform.getShearX();
      float f2 = (float)affinetransform.getTranslateX();
      float f3 = (float)affinetransform.getShearY();
      float f4 = (float)affinetransform.getScaleY();
      float f5 = (float)affinetransform.getTranslateY();
      if (f1 == 0.0F && f3 == 0.0F) {
         if (f == 1.0F && f4 == 1.0F) {
            return f2 == 0.0F && f5 == 0.0F ? sprjea : new sprkzda(sprjea, f2, f5);
         } else {
            return f2 == 0.0F && f5 == 0.0F ? new sprbtda(sprjea, f, f4) : new sprrbea(sprjea, f, f4, f2, f5);
         }
      } else {
         return f2 == 0.0F && f5 == 0.0F ? new sprlwda(sprjea, f, f1, f3, f4) : new sprwaea(sprjea, f, f1, f2, f3, f4, f5);
      }
   }
}
