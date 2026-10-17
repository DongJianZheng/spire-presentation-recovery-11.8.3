package com.spire.presentation.packages;

public final class sprfcs {
   private double spr_u201D_;
   private double spr_u2031_;

      public static com.spire.presentation.packages.sprubs spr_u244A__u2543_(com.spire.presentation.packages.sprfcs arg0, com.spire.presentation.packages.sprfcs arg1) {
      com.spire.presentation.packages.sprubs recoveredValue7 = new com.spire.presentation.packages.sprubs((double)((((((com.spire.presentation.packages.sprfcs)(arg0)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.sprfcs)(arg1)).spr_u2546__uFEFF__u2014_())))), (double)((((((com.spire.presentation.packages.sprfcs)(arg0)).spr_u3181_()) - (((com.spire.presentation.packages.sprfcs)(arg1)).spr_u3181_())))));
      return (com.spire.presentation.packages.sprubs)(recoveredValue7);
   }


   public boolean spr_u25A2__u2543_/* $VF was: spr▢╃ */(sprfcs sprfcs) {
      double d0 = 1.0E-6;
      return Math.abs(this.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprfcs.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) < d0 && Math.abs(this.spr_u3181_() - sprfcs.spr_u3181_()) < d0;
   }

      public static boolean spr_u2512__u2543_(com.spire.presentation.packages.sprfcs arg0, com.spire.presentation.packages.sprfcs arg1) {
      double recoveredValue0 = ((com.spire.presentation.packages.sprfcs)(arg0)).spr_u2546__uFEFF__u2014_();
      double recoveredValue1 = ((com.spire.presentation.packages.sprfcs)(arg1)).spr_u2546__uFEFF__u2014_();
      int recoveredValue2 = (recoveredValue0 > recoveredValue1 ? 1 : recoveredValue0 == recoveredValue1 ? 0 : -1);
      if (recoveredValue2 != 0) {
         return ((0 & 1) != 0);
      } else {
         double recoveredValue3 = ((com.spire.presentation.packages.sprfcs)(arg0)).spr_u3181_();
         double recoveredValue4 = ((com.spire.presentation.packages.sprfcs)(arg1)).spr_u3181_();
         int recoveredValue5 = (recoveredValue3 > recoveredValue4 ? 1 : recoveredValue3 == recoveredValue4 ? 0 : -1);
         if (!(recoveredValue5 != 0)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
   }


   public double spr_u3181_() {
      return this.spr_u201D_;
   }

      public static boolean spr_u2519__u2543_(com.spire.presentation.packages.sprfcs arg0, com.spire.presentation.packages.sprfcs arg1) {
      double recoveredValue0 = ((com.spire.presentation.packages.sprfcs)(arg0)).spr_u2546__uFEFF__u2014_();
      double recoveredValue1 = ((com.spire.presentation.packages.sprfcs)(arg1)).spr_u2546__uFEFF__u2014_();
      int recoveredValue2 = (recoveredValue0 > recoveredValue1 ? 1 : recoveredValue0 == recoveredValue1 ? 0 : -1);
      if (recoveredValue2 != 0) {
         return ((1 & 1) != 0);
      } else {
         double recoveredValue3 = ((com.spire.presentation.packages.sprfcs)(arg0)).spr_u3181_();
         double recoveredValue4 = ((com.spire.presentation.packages.sprfcs)(arg1)).spr_u3181_();
         int recoveredValue5 = (recoveredValue3 > recoveredValue4 ? 1 : recoveredValue3 == recoveredValue4 ? 0 : -1);
         if (!(recoveredValue5 == 0)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
   }


   public sprfcs(double d0, double d1) {
      if (Double.isNaN(d0)) {
         throw new IllegalArgumentException(sprldha.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u0002w\u0002h\u0006q\u0006wCk\u0002h\u0006?C}"));
      }

      if (Double.isNaN(d1)) {
         throw new IllegalArgumentException(sprywa.spr_u2156__u201C_/* $VF was: spr⅖“ */("G:e:z>c>e{y:z>-{n"));
      }

      this.spr_u2031_ = d0;
      this.spr_u201D_ = d1;
   }

   public sprfcs() {
   }

   public sprsuja spr_u2042__u2544_/* $VF was: spr⁂╄ */() {
      return new sprsuja((float)this.spr_u2031_, (float)this.spr_u201D_);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4;
      int l1 = (3 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int i2 = (3 ^ 5) << 4 ^ 2 << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public double spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      String s = sprldha.spr_u2156__u201C_/* $VF was: spr⅖“ */("]C8C~S?S+@xC\\C8C~R?S+@x");
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = this.spr_u2031_;
      aobject[1] = this.spr_u201D_;
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
   }
}
