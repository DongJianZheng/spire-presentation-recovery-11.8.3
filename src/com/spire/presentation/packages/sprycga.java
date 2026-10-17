package com.spire.presentation.packages;


import com.spire.presentation.packages.sprfqja;
import com.spire.presentation.packages.sprizfa;
import com.spire.presentation.packages.sprjfga;
import com.spire.presentation.packages.sprjsd;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprsfy;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.awt.geom.Point2D.Double;

public class sprycga {
   public static boolean spr_u2476__u2046__uFEFF__u2014_/* $VF was: spr⑶⁆﻿— */(double d0) {
      return d0 >= -1.0E-4F && d0 <= 1.0E-4F;
   }

   public static boolean spr_u252C__u2046__uFEFF__u2014_/* $VF was: spr┬⁆﻿— */(sprfqja sprfqja) {
      float[] afloat;
      return sprfqja == null
         ? true
         : spr_u2156__u2020__uFEFF__u2014_/* $VF was: spr⅖†﻿— */((afloat = sprfqja.spr_u2247__u00A9_/* $VF was: spr≇© */())[0])
            && spr_u2476__u2046__uFEFF__u2014_/* $VF was: spr⑶⁆﻿— */(afloat[1])
            && spr_u2476__u2046__uFEFF__u2014_/* $VF was: spr⑶⁆﻿— */(afloat[2])
            && spr_u2156__u2020__uFEFF__u2014_/* $VF was: spr⅖†﻿— */(afloat[3])
            && spr_u2476__u2046__uFEFF__u2014_/* $VF was: spr⑶⁆﻿— */(afloat[4])
            && spr_u2476__u2046__uFEFF__u2014_/* $VF was: spr⑶⁆﻿— */(afloat[5]);
   }

   public static sprjfga spr_u2589__u2046__uFEFF__u2014_/* $VF was: spr▉⁆﻿— */(sprfqja sprfqja) {
      float[] afloat = sprfqja.spr_u2247__u00A9_/* $VF was: spr≇© */();
      double[][] adouble3 = new double[3][];
      boolean flag = true;
      double[] adouble = new double[3];
      boolean flag1 = true;
      adouble[0] = afloat[0];
      adouble[1] = afloat[1];
      adouble[2] = 0.0;
      adouble3[0] = adouble;
      double[] adouble1 = new double[3];
      flag1 = true;
      adouble1[0] = afloat[2];
      adouble1[1] = afloat[3];
      adouble1[2] = 0.0;
      adouble3[1] = adouble1;
      double[] adouble2 = new double[3];
      flag1 = true;
      adouble2[0] = afloat[4];
      adouble2[1] = afloat[5];
      adouble2[2] = 1.0;
      adouble3[2] = adouble2;
      return new sprjfga(adouble3);
   }

   public static float spr_u2158__u2020__uFEFF__u2014_/* $VF was: spr⅘†﻿— */(sprfqja sprfqja) {
      float[] afloat = sprfqja.spr_u2247__u00A9_/* $VF was: spr≇© */();
      return (float)new sprizfa(spr_u2589__u2046__uFEFF__u2014_/* $VF was: spr▉⁆﻿— */(new sprfqja(afloat[0], afloat[1], afloat[2], afloat[3], 0.0F, 0.0F)))
         .spr_u00AE__u2046__uFEFF__u2014_/* $VF was: spr®⁆﻿— */()[2];
   }

   public static float[] spr_u2594__u2046__uFEFF__u2014_/* $VF was: spr▔⁆﻿— */(float[] afloat) {
      if (afloat[1] == 0.0F && afloat[2] == 0.0F) {
         float[] afloat3 = new float[2];
         boolean flag2 = true;
         afloat3[0] = afloat[0];
         afloat3[1] = afloat[3];
         return afloat3;
      }

      float f = (float)Math.sqrt(afloat[2] * afloat[2] + afloat[3] * afloat[3]);
      float f1 = (float)Math.sqrt(afloat[0] * afloat[0] + afloat[1] * afloat[1]);
      float f2 = Math.signum(afloat[0]);
      float f3 = Math.signum(afloat[3]);
      if (f2 != 0.0F && f3 != 0.0F && spr_u25A2__u2020__uFEFF__u2014_/* $VF was: spr▢†﻿— */(f1 * f2, f * f3, afloat)) {
         float[] afloat2 = new float[2];
         boolean flag1 = true;
         afloat2[0] = f1 * f2;
         afloat2[1] = f * f3;
         return afloat2;
      }

      if (!spr_u25A2__u2020__uFEFF__u2014_/* $VF was: spr▢†﻿— */(f1, f, afloat)) {
         if (spr_u25A2__u2020__uFEFF__u2014_/* $VF was: spr▢†﻿— */(-f1, f, afloat)) {
            f1 = -f1;
         } else if (spr_u25A2__u2020__uFEFF__u2014_/* $VF was: spr▢†﻿— */(f1, -f, afloat)) {
            f = -f;
         } else {
            if (!spr_u25A2__u2020__uFEFF__u2014_/* $VF was: spr▢†﻿— */(-f1, -f, afloat)) {
               f1 = afloat[0];
               f = afloat[3];
               float[] afloat1 = new float[3];
               boolean flag = true;
               afloat1[0] = f1;
               afloat1[1] = f;
               afloat1[2] = 0.0F;
               return afloat1;
            }

            f1 = -f1;
            f = -f;
         }
      }

      float[] afloat4 = new float[2];
      boolean flag3 = true;
      afloat4[0] = f1;
      afloat4[1] = f;
      return afloat4;
   }

   public static float[] spr_u2154__u2020__uFEFF__u2014_/* $VF was: spr⅔†﻿— */(sprfqja sprfqja) {
      float[] afloat = sprfqja.spr_u2247__u00A9_/* $VF was: spr≇© */();
      float[] afloat2 = new float[4];
      boolean flag = true;
      afloat2[0] = afloat[0];
      afloat2[1] = afloat[1];
      afloat2[2] = afloat[2];
      afloat2[3] = afloat[3];
      float[] afloat1;
      if ((afloat1 = spr_u2594__u2046__uFEFF__u2014_/* $VF was: spr▔⁆﻿— */(afloat2)).length == 2) {
         return afloat1;
      }

      afloat2 = new float[4];
      flag = true;
      afloat2[0] = afloat[0];
      afloat2[1] = afloat[2];
      afloat2[2] = afloat[1];
      afloat2[3] = afloat[3];
      return spr_u2594__u2046__uFEFF__u2014_/* $VF was: spr▔⁆﻿— */(afloat2);
   }

   public static sprfqja spr_u222F__u2046__uFEFF__u2014_/* $VF was: spr∯⁆﻿— */(sprjfga sprjfga) {
      double[][] adouble = sprjfga.spr_u2339__u224C_/* $VF was: spr⌹≌ */();
      return new sprfqja((float)adouble[0][0], (float)adouble[0][1], (float)adouble[1][0], (float)adouble[1][1], (float)adouble[2][0], (float)adouble[2][1]);
   }

   public static boolean spr_u2156__u2020__uFEFF__u2014_/* $VF was: spr⅖†﻿— */(double d0) {
      return d0 >= 0.9999F && d0 <= 1.0001F;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 5;
      int l1 = 5 << 4 ^ 5;
      int i2 = (2 ^ 5) << 3 ^ 4;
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

   public static void spr_u25A6__u2046__uFEFF__u2014_/* $VF was: spr▦⁆﻿— */(AffineTransform affinetransform, Point2D[] apoint2d) {
      if (apoint2d == null) {
         throw new sprkyja(sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("#&\u00192\u0010g\u001a!U`\u00053\u0006`U$\u0014)\u001b(\u0001g\u0017\"U)\u0000+\u0019"));
      }

      if (apoint2d.length < 1) {
         throw new sprquha(
            sprjsd.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u001e\u000f\u0019\u0005\t\u0006\u0018HK\u0018\u0018\u001bKH\u0005\u001bL\u0001\u0002\u001e\r\u0004\u0005\f")
         );
      }

      Double d0 = new Double();
      Point2D[] apoint2d1 = apoint2d;
      int i = apoint2d.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         Point2D point2d = apoint2d1[j];
         d0.setLocation(point2d.getX(), point2d.getY());
         affinetransform.transform(d0, d0);
         double d1 = d0.getX();
         j++;
         point2d.setLocation(d1, d0.getY());
      }
   }

   public static sprfqja spr_u251F__u2046__uFEFF__u2014_/* $VF was: spr┟⁆﻿— */(sprfqja sprfqja) {
      return spr_u222F__u2046__uFEFF__u2014_/* $VF was: spr∯⁆﻿— */(new sprizfa(spr_u2589__u2046__uFEFF__u2014_/* $VF was: spr▉⁆﻿— */(sprfqja)).spr_u2030__u2328_/* $VF was: spr‰⌨ */());
   }

   private static boolean spr_u25A2__u2020__uFEFF__u2014_(float arg0, float arg1, float[] arg2) {
      float var10000;
      float var10001;
      if (arg2[3] == 0.0F) {
         var10000 = 0.0F;
         var10001 = arg1;
      } else {
         var10000 = arg2[3];
         var10001 = arg1;
      }

      float var3 = var10000 / var10001;
      if (arg2[2] == 0.0F) {
         var10000 = 0.0F;
         var10001 = arg1;
      } else {
         var10000 = arg2[2];
         var10001 = arg1;
      }

      float var4 = var10000 / var10001;
      if (arg2[0] == 0.0F) {
         var10000 = 0.0F;
         var10001 = arg0;
      } else {
         var10000 = arg2[0];
         var10001 = arg0;
      }

      float var5 = var10000 / var10001;
      if (arg2[1] == 0.0F) {
         var10000 = 0.0F;
         var10001 = arg0;
      } else {
         var10000 = arg2[1];
         var10001 = arg0;
      }

      float var6 = var10000 / var10001;
      float var7 = 1.0E-4F;
      if (!spr_u257E__u2046__uFEFF__u2014_(var3, var5, var7)) {
         return false;
      } else {
         return spr_u257E__u2046__uFEFF__u2014_(var4, -var6, var7) && Math.signum(var4) - Math.signum(var6) != 0.0F;
      }
   }

   private static /* synthetic */ boolean spr_u257E__u2046__uFEFF__u2014_(float arg0, float arg1, float arg2) {
        return arg0 >= arg1 - arg2 && arg0 <= arg1 + arg2;
    }
}
