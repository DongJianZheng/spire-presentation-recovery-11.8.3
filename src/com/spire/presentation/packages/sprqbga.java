package com.spire.presentation.packages;

import java.awt.Dimension;
import java.awt.GraphicsEnvironment;
import java.awt.Toolkit;
import java.awt.geom.AffineTransform;

public class sprqbga {
   private static float spr_u2026_ = 0.0F;
   private static int spr_u203C_;
   private static final double[] spr_u201D_;
   private static float spr_u2031_ = 0.0F;

   public static int spr_u322E__u20DE__u2046__uFEFF__u2014_/* $VF was: spr㈮⃞⁆﻿— */() {
      return 96;
   }

   public static float spr_u250E__u2046__uFEFF__u2014_/* $VF was: spr┎⁆﻿— */() {
      if (spr_u2026_ == 0.0F) {
         spr_u2031_ = 96.0F;
         spr_u2026_ = 96.0F;
      }

      return spr_u2026_;
   }

   static {
      double[] adouble = new double[7];
      boolean flag = true;
      adouble[0] = 1.0;
      adouble[1] = 1.0;
      adouble[2] = 1.0;
      adouble[3] = spr_u322E__u20DE__u2046__uFEFF__u2014_/* $VF was: spr㈮⃞⁆﻿— */() / 72.0;
      adouble[4] = spr_u322E__u20DE__u2046__uFEFF__u2014_/* $VF was: spr㈮⃞⁆﻿— */();
      adouble[5] = spr_u322E__u20DE__u2046__uFEFF__u2014_/* $VF was: spr㈮⃞⁆﻿— */() / 300.0;
      adouble[6] = spr_u322E__u20DE__u2046__uFEFF__u2014_/* $VF was: spr㈮⃞⁆﻿— */() / 25.4F;
      spr_u201D_ = adouble;
   }

   public static int spr_u2595__u2046__uFEFF__u2014_/* $VF was: spr▕⁆﻿— */(double d0, double d1) {
      return spr_u2159__u2046__uFEFF__u2014_/* $VF was: spr⅙⁆﻿— */(d0, d1, 0.005F);
   }

   public static float spr_u3020__u2046__uFEFF__u2014_/* $VF was: spr〠⁆﻿— */(float f, float f1, float f2) {
      return f * f2 / f1;
   }

   public static sprphja spr_u25A0__u2020__uFEFF__u2014_/* $VF was: spr■†﻿— */(sprphja sprphja, float f, float f1, float f2, float f3) {
      return new sprphja(
         spr_u3020__u2046__uFEFF__u2014_/* $VF was: spr〠⁆﻿— */(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), f, f2),
         spr_u3020__u2046__uFEFF__u2014_/* $VF was: spr〠⁆﻿— */(sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), f1, f3)
      );
   }

   public static boolean spr_u253B__u2046__uFEFF__u2014_/* $VF was: spr┻⁆﻿— */() {
      if (spr_u203C_ == 0) {
         boolean flag1;
         label30: {
            boolean flag;
            label29:
            if (!(flag = GraphicsEnvironment.isHeadless())) {
               try {
                  Toolkit.getDefaultToolkit();
               } catch (sprcqq sprcqq) {
                  flag = true;
                  break label29;
               }

               flag1 = flag;
               break label30;
            }

            flag1 = flag;
         }

         spr_u203C_ = flag1 ? 2 : 1;
      }

      return spr_u203C_ > 1;
   }

   public static int spr_u3028__u2046__uFEFF__u2014_/* $VF was: spr〨⁆﻿— */(float f, float f1) {
      return spr_u2159__u2046__uFEFF__u2014_/* $VF was: spr⅙⁆﻿— */(f, f1, 0.03F);
   }

   public static int spr_u2159__u2046__uFEFF__u2014_/* $VF was: spr⅙⁆﻿— */(double d0, double d1, float f) {
      double d2;
      return Math.abs(d2 = d0 - d1) < f ? 0 : (int)Math.signum(d2);
   }

   public static AffineTransform spr_u2155__u2020__uFEFF__u2014_/* $VF was: spr⅕†﻿— */(AffineTransform affinetransform, int i, float f) {
      AffineTransform affinetransform1 = null;
      double d0;
      if (i != 1 && Math.abs((d0 = f * spr_u201D_[i]) - 1.0) > Float.MIN_VALUE) {
         affinetransform1 = AffineTransform.getScaleInstance(d0, d0);
      }

      if (affinetransform1 != null) {
         affinetransform1.concatenate(affinetransform);
         return affinetransform1;
      } else {
         return affinetransform;
      }
   }

   public static float spr_u2535__u2046__uFEFF__u2014_/* $VF was: spr┵⁆﻿— */() {
      if (spr_u2031_ == 0.0F) {
         spr_u2031_ = 96.0F;
         spr_u2026_ = 96.0F;
      }

      return spr_u2031_;
   }

   public static float spr_u2449__u2046__uFEFF__u2014_/* $VF was: spr⑉⁆﻿— */(double d0) {
      return spr_u2586__u2020__uFEFF__u2014_/* $VF was: spr▆†﻿— */(d0, 8);
   }

   public static float spr_u2586__u2020__uFEFF__u2014_/* $VF was: spr▆†﻿— */(double d0, int i) {
      double d1 = d0;
      if (i > 0 && i <= 8 && Math.abs(d0) < 1.0E7) {
         double d2 = (long)Math.pow(10.0, i);
         d1 = Math.round(d1 * d2) / d2;
      }

      return (float)d1;
   }

   public static sprvkja spr_u258E__u2020__uFEFF__u2014_/* $VF was: spr▎†﻿— */(sprvkja sprvkja) {
      sprvkja sprvkjax = null;
      sprvkja sprvkjaxx;
      if (sprgmja.spr_u232C__u233A__uFEFF__u2014_/* $VF was: spr⌬⌺﻿— */(sprvkja.spr_u2582__u2517_/* $VF was: spr▂┗ */())) {
         sprfrja factory = sprfrja.spr_u222C__u2339__uFEFF__u2014_/* $VF was: spr∬⌹﻿— */(
            sprvkjax = new sprvkja(sprvkja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprvkja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), 2498570)
         );
         sprvkjaxx = sprvkja;
         factory.spr_u257E__u00A7_/* $VF was: spr╾§ */(sprvkja, new sprgvja(0, 0));
      } else {
         sprvkjax = (sprvkja)sprvkja.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
         sprvkjaxx = sprvkja;
      }

      int i = sprvkjaxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      int j = sprvkja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      int[][][] aint = new int[i][j][4];

      int k;
      int l;
      for (int i3 = k = 0; i3 < i; i3 = ++k) {
         for (int j3 = l = 0; j3 < j; j3 = l) {
            sprmqja sprmqja = sprvkja.spr_u2156__u251A_/* $VF was: spr⅖┚ */(k, l);
            aint[k][l][0] = sprmqja.spr_u2026__u00A9_/* $VF was: spr…© */() & 255;
            aint[k][l][1] = sprmqja.spr_u2557__uFE3C_/* $VF was: spr╗︼ */() & 255;
            aint[k][l][2] = sprmqja.spr_u2584__u2020_/* $VF was: spr▄† */() & 255;
            int[] aint1 = aint[k][l];
            int i5 = sprmqja.spr_u2512__u00AC_/* $VF was: spr┒¬ */() & 255;
            l++;
            aint1[3] = i5;
         }
      }

      for (int k3 = k = 0; k3 < i; k3 = ++k) {
         for (int l3 = l = 0; l3 < j; l3 = l) {
            int l2 = 0;
            int i1 = 0;
            int j1 = 0;
            int k1 = 0;
            l2 += aint[k][l][0];
            i1 += aint[k][l][1];
            j1 += aint[k][l][2];
            k1 += aint[k][l][3];
            int l1 = Math.max(0, k - 1);
            int i2 = Math.min(i - 1, k + 1);
            int j2 = Math.max(0, l - 1);
            int k2 = Math.min(j - 1, l + 1);
            l2 += aint[l1][l][0];
            i1 += aint[l1][l][1];
            j1 += aint[l1][l][2];
            k1 += aint[l1][l][3];
            l2 += aint[k][k2][0];
            i1 += aint[k][k2][1];
            j1 += aint[k][k2][2];
            k1 += aint[k][k2][3];
            l2 += aint[k][j2][0];
            i1 += aint[k][j2][1];
            j1 += aint[k][j2][2];
            k1 += aint[k][j2][3];
            l2 += aint[i2][l][0];
            i1 += aint[i2][l][1];
            j1 += aint[i2][l][2];
            k1 += aint[i2][l][3];
            int i4 = l2 / 5;
            int[][] aint2 = aint[k];
            int j4 = l;
            int k4 = (i4 + aint2[l][0]) / 2;
            int l4 = (i1 / 5 + aint[k][l][1]) / 2;
            int j5 = (j1 / 5 + aint[k][l][2]) / 2;
            int k5 = k1 / 5 + aint[k][l][3];
            l++;
            sprvkjax.spr_u2519__u233E__uFEFF__u2014_/* $VF was: spr┙⌾﻿— */(k, j4, sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(k4, l4, j5, k5 / 2));
         }
      }

      return sprvkjax;
   }

   public static float spr_u322B__u20E1__u2046__uFEFF__u2014_/* $VF was: spr㈫⃡⁆﻿— */(int i, int j, float f, float f1) {
      float f2 = f1;
      double d0 = 0.0;
      double d1 = f2;
      float f3 = spr_u250E__u2046__uFEFF__u2014_/* $VF was: spr┎⁆﻿— */();
      if (i != j || f == f3 || i == 1 && j == 2 || j == 1 && i == 2 || j == 2 && i == 2) {
         double d2;
         if (i != j && (i != 1 || j != 2) && (j != 1 || i != 2)) {
            int k;
            switch (i) {
               case 0:
               case 2:

                  d0 = f2 / f3;
                  k = j;
                  break;
               case 1:
                  d0 = f2 / f3;
                  k = j;
                  break;
               case 3:
                  d0 = f2 / 72.0F;
                  k = j;
                  break;
               case 4:
                  d0 = f2;
                  k = j;
                  break;
               case 5:
                  d0 = f2 / 300.0F;
                  k = j;
                  break;
               case 6:
                  d0 = f2 / 25.4F;
                  k = j;
                  break;
               default:
                  throw new sprquha(sprrgf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ao%`?h7!\u0014s2q;h0r\u0006o:u"));
            }

            switch (k) {
               case 0:
               case 2:

                  d2 = d1 = d0 * f;
                  break;
               case 1:
                  d2 = d1 = d0 * f;
                  break;
               case 3:
                  d2 = d1 = d0 * f;
                  break;
               case 4:
                  d2 = d1 = d0 * f;
                  break;
               case 5:
                  d2 = d1 = d0 * f;
                  break;
               case 6:
                  d2 = d1 = d0 * f;
                  break;
               default:
                  throw new sprquha(sprsrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fB M:E2\f\u0011^7\\>E5_\u0003B?X"));
            }
         } else {
            d2 = d1;
         }

         return (float)d2;
      } else {
         return f2 * f / f3;
      }
   }

   public static double[] spr_u2522__u2046__uFEFF__u2014_/* $VF was: spr┢⁆﻿— */() {
      return spr_u201D_;
   }

   public static float spr_u251A__u2046__uFEFF__u2014_/* $VF was: spr┚⁆﻿— */(int i, int j, float f) {
      double d0 = 0.0;
      double d1 = 0.0;
      int k;
      switch (i) {
         case 0:
         case 2:

            d0 = f / spr_u250E__u2046__uFEFF__u2014_/* $VF was: spr┎⁆﻿— */();
            k = j;
            break;
         case 1:
            d0 = f / spr_u250E__u2046__uFEFF__u2014_/* $VF was: spr┎⁆﻿— */();
            k = j;
            break;
         case 3:
            d0 = f / 72.0F;
            k = j;
            break;
         case 4:
            d0 = f;
            k = j;
            break;
         case 5:
            d0 = f / 300.0F;
            k = j;
            break;
         case 6:
            d0 = f / 25.4F;
            k = j;
            break;
         default:
            throw new sprquha(sprrgf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ao%`?h7!\u0014s2q;h0r\u0006o:u"));
      }

      double d2;
      switch (k) {
         case 0:
         case 2:

            d2 = d0 * spr_u250E__u2046__uFEFF__u2014_/* $VF was: spr┎⁆﻿— */();
            break;
         case 1:
            d2 = d0 * spr_u250E__u2046__uFEFF__u2014_/* $VF was: spr┎⁆﻿— */();
            break;
         case 3:
            d2 = d1 = d0 * 72.0;
            break;
         case 4:
            d2 = d0;
            break;
         case 5:
            d2 = d1 = d0 * 300.0;
            break;
         case 6:
            d2 = d1 = d0 * 25.4F;
            break;
         default:
            throw new sprquha(sprsrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fB M:E2\f\u0011^7\\>E5_\u0003B?X"));
      }

      return (float)d2;
   }

   public static Dimension spr_u2339__u2046__uFEFF__u2014_/* $VF was: spr⌹⁆﻿— */() {
      return spr_u253B__u2046__uFEFF__u2014_/* $VF was: spr┻⁆﻿— */() ? new Dimension(800, 600) : Toolkit.getDefaultToolkit().getScreenSize();
   }

   public static float spr_u25CF__u2046__uFEFF__u2014_/* $VF was: spr●⁆﻿— */(int i, int j, float f, float f1) {
      float f2 = f1;
      double d0 = 0.0;
      double d1 = f2;
      float f3 = spr_u250E__u2046__uFEFF__u2014_/* $VF was: spr┎⁆﻿— */();
      if (i != j || f == f3 || i == 1 && j == 2 || j == 1 && i == 2 || j == 2 && i == 2) {
         double d2;
         if (i != j && (i != 1 || j != 2) && (j != 1 || i != 2)) {
            int k;
            switch (i) {
               case 0:
               case 2:

                  d0 = f2 / f3;
                  k = j;
                  break;
               case 1:
                  d0 = f2 / f3;
                  k = j;
                  break;
               case 3:
                  d0 = f2 / 72.0F;
                  k = j;
                  break;
               case 4:
                  d0 = f2;
                  k = j;
                  break;
               case 5:
                  d0 = f2 / 300.0F;
                  k = j;
                  break;
               case 6:
                  d0 = f2 / 25.4F;
                  k = j;
                  break;
               default:
                  throw new sprquha(sprrgf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ao%`?h7!\u0014s2q;h0r\u0006o:u"));
            }

            switch (k) {
               case 0:
               case 2:

                  d2 = d1 = d0 * f;
                  break;
               case 1:
                  d2 = d1 = d0 * f;
                  break;
               case 3:
                  d2 = d1 = d0 * f;
                  break;
               case 4:
                  d2 = d1 = d0 * (f / f3);
                  break;
               case 5:
                  d2 = d0 * 300.0 * (f / f3);
                  break;
               case 6:
                  d2 = d0 * 25.4F * (f / f3);
                  break;
               default:
                  throw new sprquha(sprsrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fB M:E2\f\u0011^7\\>E5_\u0003B?X"));
            }
         } else {
            d2 = d1;
         }

         return (float)d2;
      } else {
         return f2 * f / f3;
      }
   }

   public static boolean spr_u2157__u2046__uFEFF__u2014_/* $VF was: spr⅗⁆﻿— */(int i) {
      return i == 1 || i == 2 || i == 0;
   }
}
