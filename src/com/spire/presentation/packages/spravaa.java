package com.spire.presentation.packages;

import java.util.Collections;

public class spravaa {
   public static double[] spr_u250C__u25A4_/* $VF was: spr┌▤ */(double[] adouble) {
      int a;
      double[] adouble2 = new double[(a = spr_u2525__u25A5_/* $VF was: spr┥▥ */(adouble)) - 1];
      boolean flag = true;
      double[] adouble1 = adouble2;

      int ax;
      for (int k = ax = 1; k < a; k = ax) {
         int l = ax - 1;
         double d0 = adouble[ax] * ax;
         ax++;
         adouble1[l] = d0;
      }

      return adouble1;
   }

   public static double[] spr_u2242__u25A5_/* $VF was: spr≂▥ */(double[] adouble, double d0, double d1) {
      double[] adouble1 = null;
      double d2 = 1.0E-8;
      double d3 = 0.001;
      sprwvn sprwvn = new sprwvn();
      double[] adouble12 = adouble;

      while (spr_u322F__u20E0__u25A5_/* $VF was: spr㈯⃠▥ */(adouble12, d0) == 0.0) {
         double[][] adouble7 = new double[1][];
         boolean flag4 = true;
         adouble7[0] = adouble1;
         double[][] adouble2 = adouble7;
         double[] adouble13 = new double[2];
         boolean flag5 = true;
         adouble13[0] = -d0;
         adouble13[1] = 1.0;
         adouble = spr_u2519__u25A4_/* $VF was: spr┙▤ */(adouble, adouble13, adouble2);
         adouble1 = adouble2[0];
         adouble12 = adouble;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, d0);
      }

      adouble12 = adouble;

      while (spr_u322F__u20E0__u25A5_/* $VF was: spr㈯⃠▥ */(adouble12, d1) == 0.0) {
         double[][] adouble8 = new double[1][];
         boolean flag = true;
         adouble8[0] = adouble1;
         double[][] adouble5 = adouble8;
         double[] adouble10 = new double[2];
         boolean flag2 = true;
         adouble10[0] = -d1;
         adouble10[1] = 1.0;
         adouble = spr_u2519__u25A4_/* $VF was: spr┙▤ */(adouble, adouble10, adouble5);
         adouble1 = adouble5[0];
         adouble12 = adouble;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, d1);
      }

      double[][] adouble6 = spr_u2520__u25A5_/* $VF was: spr┠▥ */(adouble);
      double d4 = d0;
      double d5 = d1;

      for (int i = spr_u2500__u25A4_/* $VF was: spr─▤ */(adouble6, d4, d5); i > 0; i = spr_u2500__u25A4_/* $VF was: spr─▤ */(adouble6 = spr_u2520__u25A5_/* $VF was: spr┠▥ */(adouble), d4, d5)) {
         double[] adouble3 = adouble6[1];
         double d6 = (d4 + d5) / 2.0;
         double d7 = 1.0E300;
         double d8 = 0.0;

         do {
            d8 = d7;
            d7 = -spr_u322F__u20E0__u25A5_/* $VF was: spr㈯⃠▥ */(adouble, d6) / spr_u322F__u20E0__u25A5_/* $VF was: spr㈯⃠▥ */(adouble3, d6);
            d6 += d7;
         } while (Math.abs(d8) >= Math.abs(d7) && Math.abs(d7) >= d2);

         if (!(Math.abs(d7) < d2) || !(Math.abs(spr_u322F__u20E0__u25A5_/* $VF was: spr㈯⃠▥ */(adouble, d6)) < d3)) {
            break;
         }

         do {
            double[][] adouble9 = new double[1][];
            boolean flag1 = true;
            adouble9[0] = adouble1;
            double[][] adouble4 = adouble9;
            double[] adouble11 = new double[2];
            boolean flag3 = true;
            adouble11[0] = -d6;
            adouble11[1] = 1.0;
            adouble = spr_u2519__u25A4_/* $VF was: spr┙▤ */(adouble, adouble11, adouble4);
            adouble1 = adouble4[0];
            if (d0 <= d6 && d6 <= d1) {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, d6);
            }
         } while (Math.abs(spr_u322F__u20E0__u25A5_/* $VF was: spr㈯⃠▥ */(adouble, d6)) < d3);
      }

      Collections.sort(sprwvn);
      return (double[])sprvvja.spr_u3028__u2449__uFEFF__u2014_/* $VF was: spr〨⑉﻿— */(sprwvn.spr_u2527__u2510_/* $VF was: spr┧┐ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(double.class)));
   }

   public static double[] spr_u2519__u25A4_/* $VF was: spr┙▤ */(double[] adouble, double[] adouble1, double[][] adouble2) {
      double[] adouble3 = spr_u251F__u25A4_/* $VF was: spr┟▤ */(adouble);
      double[] adouble4 = spr_u201D__u25A4_/* $VF was: spr”▤ */(adouble1);
      int a;
      if ((a = adouble3.length - adouble4.length + 1) <= 0) {
         adouble2[0] = adouble3;
         double[] adouble6 = new double[0];
         boolean flag = true;
         return adouble6;
      }

      double[] adouble7 = new double[a];
      boolean flag1 = true;
      double[] adouble5 = adouble7;

      int ax;
      for (int l = ax = a - 1; l >= 0; l = ax) {
         adouble5[ax] = adouble3[ax + adouble4.length - 1] / adouble4[adouble4.length - 1];

         int axx;
         for (int i1 = axx = 0; i1 < adouble4.length; i1 = axx) {
            int k1 = ax + axx;
            double d0 = adouble3[ax + axx] - adouble4[axx] * adouble5[ax];
            axx++;
            adouble3[k1] = d0;
         }

         int j1 = ax + adouble4.length - 1;
         ax--;
         adouble3[j1] = 0.0;
      }

      adouble2[0] = spr_u201D__u25A4_/* $VF was: spr”▤ */(adouble3);
      return adouble5;
   }

   public static double spr_u322F__u20E0__u25A5_/* $VF was: spr㈯⃠▥ */(double[] adouble, double d0) {
      double d1 = 0.0;
      double d2 = 1.0;

      int a;
      for (int j = a = 0; j < adouble.length; j = a) {
         double d3 = adouble[a];
         a++;
         d1 += d3 * d2;
         d2 *= d0;
      }

      return d1;
   }

   public static int spr_u2500__u25A4_/* $VF was: spr─▤ */(double[][] adouble, double d0, double d1) {
      int i = 0;
      int j = 0;
      double d2 = 0.0;
      double[][] a = adouble;
      int k = adouble.length;

      int ax;
      for (int j1 = ax = 0; j1 < k; j1 = ++ax) {
         double[] axx;
         double axxx;
         if ((axxx = spr_u322F__u20E0__u25A5_/* $VF was: spr㈯⃠▥ */(axx = a[ax], d0)) * d2 < -1.0E-5) {
            i++;
            d2 = axxx;
         }

         if (d2 == 0.0) {
            d2 = axxx;
         }
      }

      d2 = 0.0;
      a = adouble;
      k = adouble.length;

      for (int i1 = ax = 0; i1 < k; i1 = ++ax) {
         double[] adouble3;
         double d4;
         if ((d4 = spr_u322F__u20E0__u25A5_/* $VF was: spr㈯⃠▥ */(adouble3 = a[ax], d1)) * d2 < -1.0E-5) {
            j++;
            d2 = d4;
         }

         if (d2 == 0.0) {
            d2 = d4;
         }
      }

      return i - j;
   }

   public static double[][] spr_u2520__u25A5_/* $VF was: spr┠▥ */(double[] adouble) {
      int a;
      if ((a = spr_u2525__u25A5_/* $VF was: spr┥▥ */(adouble)) < adouble.length) {
         double[] adouble1 = adouble;
         double[] adouble9 = new double[a];
         boolean flag1 = true;
         adouble = adouble9;

         int ax;
         for (int j1 = ax = 0; j1 < a; j1 = ax) {
            int l2 = ax;
            double d0 = adouble1[ax];
            ax++;
            adouble[l2] = d0;
         }
      }

      double[][] adouble5 = new double[a][];
      boolean flag = true;
      double[][] adouble3 = adouble5;
      adouble3[0] = adouble;
      if (a > 1) {
         adouble3[1] = spr_u250C__u25A4_/* $VF was: spr┌▤ */(adouble);
      }

      int l;
      for (int k1 = l = 1; k1 < adouble3.length - 1 && adouble3[l].length > 1; k1 = ++l) {
         adouble5 = new double[1][];
         flag = true;
         double[][] ax = adouble5;
         ax[0] = adouble3[l + 1];
         spr_u2519__u25A4_/* $VF was: spr┙▤ */(adouble3[l - 1], adouble3[l], ax);
         int axx = 0;

         for (int l1 = axx; l1 < adouble3[l + 1].length; l1 = axx) {
            double[] adouble6 = adouble3[l + 1];
            double[] adouble7 = adouble3[l + 1];
            int j2 = axx;
            double d1 = -adouble7[axx];
            axx++;
            adouble6[j2] = d1;
         }
      }

      if (l < adouble3.length && adouble3[l].length > 0) {
         l++;
      }

      if (l < adouble3.length) {
         double[][] adouble4 = adouble3;
         adouble5 = new double[l][];
         flag = true;
         adouble3 = adouble5;

         int i1;
         for (int i2 = i1 = 0; i2 < l; i2 = i1) {
            int k2 = i1;
            double[] adouble8 = adouble4[i1];
            i1++;
            adouble3[k2] = adouble8;
         }
      }

      return adouble3;
   }

   public static double[] spr_u251F__u25A4_/* $VF was: spr┟▤ */(double[] adouble) {
      int a;
      if ((a = spr_u2525__u25A5_/* $VF was: spr┥▥ */(adouble)) == adouble.length) {
         return (double[])adouble.clone();
      }

      double[] adouble2 = new double[a];
      boolean flag = true;
      double[] adouble1 = adouble2;

      int ax;
      for (int k = ax = 0; k < a; k = ax) {
         int l = ax;
         double d0 = adouble[ax];
         ax++;
         adouble1[l] = d0;
      }

      return adouble1;
   }

   public static double[] spr_u201D__u25A4_/* $VF was: spr”▤ */(double[] adouble) {
      int a;
      if ((a = spr_u2525__u25A5_/* $VF was: spr┥▥ */(adouble)) == adouble.length) {
         return adouble;
      }

      double[] adouble2 = new double[a];
      boolean flag = true;
      double[] adouble1 = adouble2;

      int ax;
      for (int k = ax = 0; k < a; k = ax) {
         int l = ax;
         double d0 = adouble[ax];
         ax++;
         adouble1[l] = d0;
      }

      return adouble1;
   }

   public static int spr_u2525__u25A5_/* $VF was: spr┥▥ */(double[] adouble) {
      int a;
      int j = a = adouble.length - 1;

      while (true) {
         if (j < 0) {
            j = a;
            break;
         }

         if (Math.abs(adouble[a]) > 0.0) {
            j = a;
            break;
         }

         j = --a;
      }

      return j + 1;
   }

   public static int spr_u222D__u25A4_/* $VF was: spr∭▤ */(double[][] adouble) {
      int i = 0;
      int j = 0;

      for (int l2 = i; l2 < adouble.length; l2 = ++i) {
         j = adouble[i].length - 1;
         if (adouble[i][j] < 0.0 || adouble[i][j] > 0.0) {
            break;
         }
      }

      int k = 0;
      int l = i;
      int i1 = j;
      int j1;
      if (i < adouble.length) {
         for (int j2 = j1 = l + 1; j2 < adouble.length; j2 = ++j1) {
            int k1 = adouble[j1].length - 1;
            if (adouble[j1][k1] != 0.0) {
               boolean flag;
               int i3;
               if (adouble[j1][k1] * adouble[l][i1] > 0.0) {
                  flag = true;
                  i3 = i1;
               } else {
                  flag = false;
                  i3 = i1;
               }

               if (flag == (((i3 ^ k1) & 1) == 1)) {
                  k++;
                  l = j1;
                  i1 = k1;
               }
            }
         }
      }

      j1 = 0;
      l = i;
      i1 = j;
      int i2;
      if (i < adouble.length) {
         for (int k2 = i2 = l + 1; k2 < adouble.length; k2 = ++i2) {
            int l1 = adouble[i2].length - 1;
            if (adouble[i2][l1] != 0.0 && adouble[i2][l1] * adouble[l][i1] < 0.0) {
               j1++;
               l = i2;
               i1 = l1;
            }
         }
      }

      return k - j1;
   }

   public static double spr_u2121__u25A5_/* $VF was: spr℡▥ */(double[][] adouble) {
      if (sprvvja.spr_u2583__u2447__uFEFF__u2014_/* $VF was: spr▃⑇﻿— */(adouble, 2).spr_u232E__u2447__uFEFF__u2014_/* $VF was: spr⌮⑇﻿— */(0)
            - sprvvja.spr_u2583__u2447__uFEFF__u2014_/* $VF was: spr▃⑇﻿— */(adouble, 2).spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0)
         != sprvvja.spr_u2583__u2447__uFEFF__u2014_/* $VF was: spr▃⑇﻿— */(adouble, 2).spr_u232E__u2447__uFEFF__u2014_/* $VF was: spr⌮⑇﻿— */(1)
            - sprvvja.spr_u2583__u2447__uFEFF__u2014_/* $VF was: spr▃⑇﻿— */(adouble, 2).spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(1)) {
         return 0.0;
      }

      double d0 = 0.001;
      double[][] a;
      double[][] adouble3 = a = (double[][])sprvvja.spr_u2583__u2447__uFEFF__u2014_/* $VF was: spr▃⑇﻿— */(adouble, 2).spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      int ax = sprvvja.spr_u2583__u2447__uFEFF__u2014_/* $VF was: spr▃⑇﻿— */(adouble3, 2).spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(0);
      int axx = sprvvja.spr_u2583__u2447__uFEFF__u2014_/* $VF was: spr▃⑇﻿— */(adouble3, 2).spr_u232E__u2447__uFEFF__u2014_/* $VF was: spr⌮⑇﻿— */(0);
      int axxx = sprvvja.spr_u2583__u2447__uFEFF__u2014_/* $VF was: spr▃⑇﻿— */(adouble3, 2).spr_u2440__u244A__uFEFF__u2014_/* $VF was: spr⑀⑊﻿— */(1);
      int l = sprvvja.spr_u2583__u2447__uFEFF__u2014_/* $VF was: spr▃⑇﻿— */(adouble3, 2).spr_u232E__u2447__uFEFF__u2014_/* $VF was: spr⌮⑇﻿— */(1);
      int i1 = axx - ax + 1;
      int j1 = l - axx + 1;
      double d1 = 1.0;

      int axxxx;
      for (int l2 = axxxx = 0; l2 < i1; l2 = axxxx) {
         int axxxxx;
         if (Math.abs(a[ax + axxxx][axxx + axxxx]) < d0) {
            for (int i3 = axxxxx = axxxx + 1; i3 < i1; i3 = ++axxxxx) {
               if (Math.abs(a[ax + axxxxx][axxx + axxxx]) >= d0) {
                  d1 = -d1;

                  int axxxxxx;
                  for (int j3 = axxxxxx = axxx; j3 <= l; j3 = axxxxxx) {
                     double axxxxxxx = a[ax + axxxx][axxxxxx];
                     a[ax + axxxx][axxxxxx] = a[ax + axxxxx][axxxxxx];
                     a[ax + axxxxx][axxxxxx++] = axxxxxxx;
                  }
                  break;
               }
            }
         }

         if (Math.abs(a[ax + axxxx][axxx + axxxx]) < d0) {
            return 0.0;
         }

         double d4 = a[ax + axxxx][axxx + axxxx];

         int k2;
         for (int k3 = k2 = 0; k3 < i1; k3 = ++k2) {
            if (axxxx != k2) {
               double d3 = a[ax + k2][axxx + axxxx] / d4;

               int axxxxxx;
               for (int l3 = axxxxxx = axxx; l3 <= l; l3 = axxxxxx) {
                  double[] adouble2 = a[ax + k2];
                  int i4 = axxxxxx;
                  double d5 = adouble2[axxxxxx] - a[ax + axxxx][axxxxxx] * d3;
                  axxxxxx++;
                  adouble2[i4] = d5;
               }
            }
         }

         axxxx++;
         d1 *= d4;
      }

      return d1;
   }
}
