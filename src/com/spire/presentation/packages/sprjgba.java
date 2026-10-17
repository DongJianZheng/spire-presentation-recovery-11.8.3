package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdhba;
import com.spire.presentation.packages.sprwvn;
public class sprjgba {
   public static double[][] spr_u257B__u322F__u20E0_/* $VF was: spr╻㈯⃠ */(double[][] adouble) {
      int i = adouble[0].length;
      int j = adouble.length;
      double[][] adouble3 = new double[i][];
      boolean flag = true;
      double[][] adouble1 = adouble3;
      double[][] adouble2 = spr_u322D__u20DF__u322F__u20E0_/* $VF was: spr㈭⃟㈯⃠ */(adouble);

      int a;
      for (int i1 = a = 0; i1 < i; i1 = ++a) {
         int j1 = 0;
         double[] adouble4 = new double[i];
         boolean flag1 = true;
         adouble1[a] = adouble4;
         adouble1[a][a] = 1.0;

         for (int ax = 0; j1 < i; j1 = ++ax) {
            if (ax != a) {
               adouble1[a][ax] = spr_u2026__u322B__u20E1_/* $VF was: spr…㈫⃡ */(adouble2[a], adouble2[ax]);
            }
         }
      }

      return adouble1;
   }

   public static Object[][] spr_u2504__u322B__u20E1_/* $VF was: spr┄㈫⃡ */(double[] adouble, double[][] adouble1) {
      Object aobject3 = new Object[5][];
      boolean flag2 = true;
      Object[][] aobject = (Object[][])aobject3;
      int i = adouble.length;
      int j = adouble1[0].length;
      double d0 = 0.0;
      double d1 = 0.0;
      double d2 = 0.0;

      int a;
      for (int l4 = a = 0; l4 < 5; l4 = a) {
         int k10 = a;
         Object[] aobject2 = new Object[j + 1];
         boolean flag3 = true;
         a++;
         aobject[k10] = aobject2;
      }

      double[] adouble10 = new double[j];
      flag2 = true;
      double[] adouble4 = adouble10;

      int ax;
      for (int i5 = ax = 0; i5 < j; i5 = ax) {
         double d3 = 0.0;

         int axx;
         for (int j5 = axx = 0; j5 < i; j5 = axx) {
            double[] adouble15 = adouble1[axx];
            axx++;
            d3 += adouble15[ax];
         }

         int k9 = ax;
         double d15 = d3 / i;
         ax++;
         adouble4[k9] = d15;
      }

      for (int k5 = ax = 0; k5 < i; k5 = ax) {
         d2 += adouble[ax++];
      }

      d2 /= i;
      aobject3 = new double[j][];
      flag2 = true;
      double[][] adouble5 = (double[][])aobject3;

      int l3;
      for (int l5 = l3 = 0; l5 < j; l5 = ++l3) {
         int i6 = 0;
         double[] adouble19 = new double[j];
         boolean flag4 = true;
         adouble5[l3] = adouble19;

         for (int axx = 0; i6 < j; i6 = axx) {
            double d7 = 0.0;

            int axxx;
            for (int j6 = axxx = 0; j6 < i; j6 = axxx) {
               double d13 = adouble1[axxx][axx];
               double d16 = adouble1[axxx][l3];
               axxx++;
               d7 += d13 * d16;
            }

            adouble5[l3][axx++] = d7;
         }
      }

      double[] adouble11 = new double[j];
      flag2 = true;
      double[] adouble6 = adouble11;

      int i4;
      for (int k6 = i4 = 0; k6 < j; k6 = ++i4) {
         int l6 = 0;
         adouble6[i4] = 0.0;

         for (int j4 = 0; l6 < i; l6 = j4) {
            double d17 = adouble6[i4] + adouble[j4] * adouble1[j4][i4];
            j4++;
            adouble6[i4] = d17;
         }
      }

      aobject3 = new double[j][];
      flag2 = true;
      double[][] adouble7 = (double[][])aobject3;

      int k4;
      for (int i7 = k4 = 0; i7 < j; i7 = k4) {
         int j7 = 0;
         double[] adouble18 = new double[j + 1];
         boolean flag1 = true;
         adouble7[k4] = adouble18;

         for (int axx = 0; j7 < j; j7 = axx) {
            double[] adouble12 = adouble7[k4];
            double[] adouble16 = adouble5[k4];
            int l9 = axx;
            double d18 = adouble16[axx];
            axx++;
            adouble12[l9] = d18;
         }

         double[] adouble13 = adouble7[k4];
         double d19 = adouble6[k4];
         k4++;
         adouble13[j] = d19;
      }

      double[] adouble8 = spr_u2555__u322B__u20E1_/* $VF was: spr╕㈫⃡ */(adouble7);
      double d8 = 0.0;

      int axx;
      for (int k7 = axx = 0; k7 < j; k7 = axx) {
         Object[] aobject1 = aobject[0];
         int i10 = axx;
         Double d20 = adouble8[j - axx - 1];
         axx++;
         aobject1[i10] = d20;
      }

      aobject[0][j] = d8;
      double[] adouble14 = new double[i];
      flag2 = true;
      double[] adouble9 = adouble14;

      int axxx;
      for (int l7 = axxx = 0; l7 < i; l7 = axxx) {
         int i8 = 0;
         adouble9[axxx] = 0.0;

         for (int axxxx = 0; i8 < j; i8 = axxxx) {
            double d4 = (Double)aobject[0][j - axxxx - 1];
            double d21 = adouble9[axxx] + d4 * adouble1[axxx][axxxx];
            axxxx++;
            adouble9[axxx] = d21;
         }

         int j10 = axxx;
         double d22 = adouble9[axxx] + (Double)aobject[0][j];
         axxx++;
         adouble9[j10] = d22;
      }

      for (int j8 = axxx = 0; j8 < i; j8 = axxx) {
         d0 += (adouble[axxx] - adouble9[axxx]) * (adouble[axxx] - adouble9[axxx]);
         double d14 = d2 - adouble9[axxx];
         double d23 = d2 - adouble9[axxx];
         axxx++;
         d1 += d14 * d23;
      }

      double d9 = i - j - 1;
      double d10;
      double axxxx = Math.sqrt(d10 = d0 / d9);
      aobject[2][1] = axxxx;
      aobject3 = new double[adouble1.length][];
      flag2 = true;
      double[][] adouble2 = (double[][])aobject3;

      int axxxxx;
      for (int k8 = axxxxx = 0; k8 < adouble1.length; k8 = ++axxxxx) {
         double[] adouble17 = new double[adouble1[axxxxx].length + 1];
         boolean flag = true;
         adouble2[axxxxx] = adouble17;

         int axxxxxx;
         for (int l8 = axxxxxx = 0; l8 < adouble1[axxxxx].length + 1; l8 = ++axxxxxx) {
            if (axxxxxx == 0) {
               adouble2[axxxxx][axxxxxx] = 1.0;
            } else {
               adouble2[axxxxx][axxxxxx] = adouble1[axxxxx][axxxxxx - 1];
            }
         }
      }

      double[][] adouble3 = spr_u250B__u322B__u20E1_/* $VF was: spr┋㈫⃡ */(spr_u2531__u322B__u20E1_/* $VF was: spr┱㈫⃡ */(spr_u322D__u20DF__u322F__u20E0_/* $VF was: spr㈭⃟㈯⃠ */(adouble2), adouble2));

      int axxxxxx;
      int axxxxxxx;
      for (int i9 = axxxxxx = 0; i9 < adouble3.length; i9 = ++axxxxxx) {
         for (int j9 = axxxxxxx = 0; j9 < adouble3[axxxxxx].length; j9 = ++axxxxxxx) {
            if (axxxxxx == axxxxxxx) {
               double axxxxxxxx = Math.sqrt(adouble3[axxxxxx][axxxxxxx] * d10);
               aobject[1][adouble3.length - axxxxxx - 1] = axxxxxxxx;
            }
         }
      }

      double d11 = d1 / j / d10;
      aobject[3][0] = d11;
      aobject[3][1] = d9;
      aobject[4][0] = d1;
      aobject[4][1] = d0;
      double d12 = d1 / (d1 + d0);
      aobject[2][0] = d12;
      return aobject;
   }

   public static double[] spr_u2525__u322B__u20E1_/* $VF was: spr┥㈫⃡ */(double[] adouble, double[] adouble1, boolean i) {
      double[] adouble3 = new double[2];
      boolean flag = true;
      double[] adouble2 = adouble3;
      double d0 = 0.0;
      double d1 = 0.0;
      if (!i) {
         int k;
         for (int i1 = k = 0; i1 < adouble.length; i1 = k) {
            d0 += adouble[k] * adouble1[k];
            double d7 = adouble1[k];
            double d6 = adouble1[k];
            k++;
            d1 += d7 * d6;
         }

         adouble2[0] = d0 / d1;
         adouble2[1] = 0.0;
         return adouble2;
      } else {
         double d2 = 0.0;
         double d3 = 0.0;

         int a;
         for (int l = a = 0; l < adouble1.length; l = a) {
            d1 += adouble1[a] * adouble1[a];
            d0 += adouble1[a] * adouble[a];
            d2 += adouble[a];
            d3 += adouble1[a++];
         }

         double d5 = d2 / adouble.length;
         double d4 = d3 / adouble1.length;
         adouble2[0] = (d0 - adouble1.length * d4 * d5) / (d1 - adouble1.length * d4 * d4);
         adouble2[1] = d5 - adouble2[0] * d4;
         return adouble2;
      }
   }

   public static Object[][] spr_u2526__u322B__u20E1_/* $VF was: spr┦㈫⃡ */(double[] adouble, double[][] adouble1) {
      Object aobject4 = new Object[5][];
      boolean flag2 = true;
      Object[][] aobject = (Object[][])aobject4;
      int i = adouble.length;
      int j = adouble1[0].length;
      double d0 = 0.0;
      double d1 = 0.0;
      double d2 = 0.0;

      int a;
      for (int j5 = a = 0; j5 < 5; j5 = a) {
         int i12 = a;
         Object[] aobject3 = new Object[j + 1];
         boolean flag3 = true;
         a++;
         aobject[i12] = aobject3;
      }

      double[] adouble10 = new double[j];
      flag2 = true;
      double[] adouble4 = adouble10;

      int ax;
      for (int k5 = ax = 0; k5 < j; k5 = ax) {
         double d3 = 0.0;

         int axx;
         for (int l5 = axx = 0; l5 < i; l5 = axx) {
            double[] adouble15 = adouble1[axx];
            axx++;
            d3 += adouble15[ax];
         }

         int l10 = ax;
         double d16 = d3 / i;
         ax++;
         adouble4[l10] = d16;
      }

      for (int i6 = ax = 0; i6 < i; i6 = ax) {
         d2 += adouble[ax++];
      }

      d2 /= i;
      aobject4 = new double[j][];
      flag2 = true;
      double[][] adouble5 = (double[][])aobject4;

      int l3;
      for (int j6 = l3 = 0; j6 < j; j6 = ++l3) {
         int k6 = 0;
         double[] adouble19 = new double[j];
         boolean flag4 = true;
         adouble5[l3] = adouble19;

         for (int axx = 0; k6 < j; k6 = axx) {
            double d7 = 0.0;

            int axxx;
            for (int l6 = axxx = 0; l6 < i; l6 = axxx) {
               double d13 = adouble1[axxx][l3] - adouble4[l3];
               double d17 = adouble1[axxx][axx] - adouble4[axx];
               axxx++;
               d7 += d13 * d17;
            }

            adouble5[l3][axx++] = d7;
         }
      }

      double[] adouble11 = new double[j];
      flag2 = true;
      double[] adouble6 = adouble11;

      int i4;
      for (int i7 = i4 = 0; i7 < j; i7 = ++i4) {
         int j7 = 0;
         adouble6[i4] = 0.0;

         for (int j4 = 0; j7 < i; j7 = j4) {
            double d18 = adouble6[i4] + (adouble1[j4][i4] - adouble4[i4]) * (adouble[j4] - d2);
            j4++;
            adouble6[i4] = d18;
         }
      }

      aobject4 = new double[j][];
      flag2 = true;
      double[][] adouble7 = (double[][])aobject4;

      int k4;
      for (int k7 = k4 = 0; k7 < j; k7 = k4) {
         int l7 = 0;
         double[] adouble18 = new double[j + 1];
         boolean flag1 = true;
         adouble7[k4] = adouble18;

         for (int axx = 0; l7 < j; l7 = axx) {
            double[] adouble12 = adouble7[k4];
            double[] adouble16 = adouble5[k4];
            int i11 = axx;
            double d19 = adouble16[axx];
            axx++;
            adouble12[i11] = d19;
         }

         double[] adouble13 = adouble7[k4];
         double d20 = adouble6[k4];
         k4++;
         adouble13[j] = d20;
      }

      double[] adouble8 = spr_u2555__u322B__u20E1_/* $VF was: spr╕㈫⃡ */(adouble7);
      int l4 = 0;

      int i5;
      for (int i8 = i5 = adouble8.length - 1; i8 >= 0 && adouble8[i5] == 0.0; l4++) {
         i8 = --i5;
      }

      double d8 = d2;

      int axx;
      for (int j8 = axx = 0; j8 < adouble4.length; j8 = axx) {
         double d14 = adouble8[axx];
         double d21 = adouble4[axx];
         axx++;
         d8 -= d14 * d21;
      }

      for (int k8 = axx = 0; k8 < j; k8 = axx) {
         Object[] aobject1 = aobject[0];
         int j11 = axx;
         Double d22 = adouble8[j - axx - 1];
         axx++;
         aobject1[j11] = d22;
      }

      aobject[0][j] = d8;
      if (l4 == adouble8.length) {
         for (int k10 = axx = 0; k10 < j; k10 = axx) {
            Object[] aobject2 = aobject[1];
            int l11 = axx;
            Double d26 = 0.0;
            axx++;
            aobject2[l11] = d26;
         }

         aobject[2][0] = 1.0;
         aobject[2][1] = 0.0;
         aobject[3][0] = sprdhba.spr_u201D_;
         aobject[3][1] = (double)(i - j);
         aobject[4][0] = 0.0;
         aobject[4][1] = 0.0;
         return aobject;
      } else {
         double[] adouble14 = new double[i];
         flag2 = true;
         double[] adouble9 = adouble14;

         int axxx;
         for (int l8 = axxx = 0; l8 < i; l8 = axxx) {
            int i9 = 0;
            adouble9[axxx] = 0.0;

            for (int axxxx = 0; i9 < j; i9 = axxxx) {
               double d4 = (Double)aobject[0][j - axxxx - 1];
               double d23 = adouble9[axxx] + d4 * adouble1[axxx][axxxx];
               axxxx++;
               adouble9[axxx] = d23;
            }

            int k11 = axxx;
            double d24 = adouble9[axxx] + (Double)aobject[0][j];
            axxx++;
            adouble9[k11] = d24;
         }

         for (int j9 = axxx = 0; j9 < i; j9 = axxx) {
            d0 += (adouble[axxx] - adouble9[axxx]) * (adouble[axxx] - adouble9[axxx]);
            double d15 = d2 - adouble9[axxx];
            double d25 = d2 - adouble9[axxx];
            axxx++;
            d1 += d15 * d25;
         }

         double d9 = i - j - 1 + l4;
         double d10;
         double axxxx = Math.sqrt(d10 = d0 / d9);
         aobject[2][1] = axxxx;
         aobject4 = new double[adouble1.length][];
         flag2 = true;
         double[][] adouble2 = (double[][])aobject4;

         int axxxxx;
         for (int k9 = axxxxx = 0; k9 < adouble1.length; k9 = ++axxxxx) {
            double[] adouble17 = new double[adouble1[axxxxx].length + 1];
            boolean flag = true;
            adouble2[axxxxx] = adouble17;

            int axxxxxx;
            for (int l9 = axxxxxx = 0; l9 < adouble1[axxxxx].length + 1; l9 = ++axxxxxx) {
               if (axxxxxx == 0) {
                  adouble2[axxxxx][axxxxxx] = 1.0;
               } else {
                  adouble2[axxxxx][axxxxxx] = adouble1[axxxxx][axxxxxx - 1];
               }
            }
         }

         double[][] adouble3 = spr_u250B__u322B__u20E1_/* $VF was: spr┋㈫⃡ */(spr_u2531__u322B__u20E1_/* $VF was: spr┱㈫⃡ */(spr_u322D__u20DF__u322F__u20E0_/* $VF was: spr㈭⃟㈯⃠ */(adouble2), adouble2));

         int axxxxxx;
         int axxxxxxx;
         for (int i10 = axxxxxx = 0; i10 < adouble3.length; i10 = ++axxxxxx) {
            for (int j10 = axxxxxxx = 0; j10 < adouble3[axxxxxx].length; j10 = ++axxxxxxx) {
               if (axxxxxx == axxxxxxx) {
                  double axxxxxxxx = Math.sqrt(adouble3[axxxxxx][axxxxxxx] * d10);
                  aobject[1][adouble3.length - axxxxxx - 1] = axxxxxxxx;
               }
            }
         }

         double d11 = d1 / (j - l4) / d10;
         aobject[3][0] = d11;
         aobject[3][1] = d9;
         aobject[4][0] = d1;
         aobject[4][1] = d0;
         double d12 = d1 / (d1 + d0);
         aobject[2][0] = d12;
         return aobject;
      }
   }

      public static java.lang.Object spr_u2550__u322F__u20E0_(com.spire.presentation.packages.sprwvn arg0, com.spire.presentation.packages.sprwvn arg1) {
      double recoveredValue0 = 0.0D;
      double recoveredValue1 = 0.0D;
      double recoveredValue2 = 0.0D;
      int recoveredValue3 = 0;
      double recoveredValue4 = (double)(recoveredValue1);
      int recoveredValue5 = (int)(recoveredValue3);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
         if (recoveredValue6 >= recoveredValue8) {
            int recoveredValue9 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
            double recoveredValue10 = (double)(recoveredValue9);
            double recoveredValue11 = (recoveredValue4 / recoveredValue10);
            double recoveredValue12 = recoveredValue11;
            int recoveredValue13 = 0;
            double recoveredValue14 = (double)(recoveredValue2);
            int recoveredValue15 = (int)(recoveredValue13);
            int recoveredValue16 = (int)(0);
            looprecoveredValue17: while (true) {
               int recoveredValue18 = ((com.spire.presentation.packages.sprwvn)(arg1)).size();
               if (recoveredValue16 >= recoveredValue18) {
                  int recoveredValue19 = ((com.spire.presentation.packages.sprwvn)(arg1)).size();
                  double recoveredValue20 = (double)(recoveredValue19);
                  double recoveredValue21 = (recoveredValue14 / recoveredValue20);
                  double recoveredValue22 = recoveredValue21;
                  double recoveredValue23 = 0.0D;
                  double recoveredValue24 = 0.0D;
                  double recoveredValue25 = 0.0D;
                  int recoveredValue26 = 0;
                  double recoveredValue27 = (double)(recoveredValue23);
                  double recoveredValue28 = (double)(recoveredValue24);
                  double recoveredValue29 = (double)(recoveredValue25);
                  int recoveredValue30 = (int)(recoveredValue26);
                  int recoveredValue31 = (int)(0);
                  looprecoveredValue32: while (true) {
                     int recoveredValue33 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                     if (recoveredValue31 >= recoveredValue33) {
                        int recoveredValue34 = (recoveredValue28 > 0.0D ? 1 : recoveredValue28 == 0.0D ? 0 : -1);
                        if (recoveredValue34 == 0) {
                           int recoveredValue35 = com.spire.presentation.packages.sprdhba.spr_u00B6_;
                           java.lang.Integer recoveredValue36 = java.lang.Integer.valueOf((int)(recoveredValue35));
                           return (java.lang.Object)(recoveredValue36);
                        } else {
                           int recoveredValue37 = (recoveredValue29 > 0.0D ? 1 : recoveredValue29 == 0.0D ? 0 : -1);
                           if (!(recoveredValue37 != 0)) {
                              int recoveredValue38 = com.spire.presentation.packages.sprdhba.spr_u00B6_;
                              java.lang.Integer recoveredValue39 = java.lang.Integer.valueOf((int)(recoveredValue38));
                              return (java.lang.Object)(recoveredValue39);
                           }
                           int recoveredValue40 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                           double recoveredValue41 = (double)(recoveredValue40);
                           double recoveredValue42 = (recoveredValue27 / recoveredValue41);
                           double recoveredValue43 = recoveredValue42;
                           int recoveredValue44 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                           double recoveredValue45 = (double)(recoveredValue44);
                           double recoveredValue46 = (recoveredValue28 / recoveredValue45);
                           double recoveredValue47 = recoveredValue46;
                           int recoveredValue48 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                           double recoveredValue49 = (double)(recoveredValue48);
                           double recoveredValue50 = (recoveredValue29 / recoveredValue49);
                           double recoveredValue51 = recoveredValue50;
                           double recoveredValue52 = java.lang.Math.sqrt((double)(recoveredValue47));
                           double recoveredValue53 = recoveredValue52;
                           double recoveredValue54 = java.lang.Math.sqrt((double)(recoveredValue51));
                           double recoveredValue55 = recoveredValue54;
                           double recoveredValue56 = (recoveredValue43 / recoveredValue53);
                           double recoveredValue57 = (recoveredValue56 / recoveredValue55);
                           double recoveredValue58 = recoveredValue57;
                           java.lang.Double recoveredValue59 = java.lang.Double.valueOf((double)(recoveredValue57));
                           return (java.lang.Object)(recoveredValue59);
                        }
                     } else {
                        java.lang.Object recoveredValue60 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue30));
                        java.lang.Double recoveredValue61 = (java.lang.Double)((java.lang.Object)(recoveredValue60));
                        double recoveredValue62 = ((java.lang.Double)(recoveredValue61)).doubleValue();
                        double recoveredValue63 = (recoveredValue62 - recoveredValue12);
                        java.lang.Object recoveredValue64 = ((com.spire.presentation.packages.sprwvn)(arg1)).get((int)(recoveredValue30));
                        java.lang.Double recoveredValue65 = (java.lang.Double)((java.lang.Object)(recoveredValue64));
                        double recoveredValue66 = ((java.lang.Double)(recoveredValue65)).doubleValue();
                        double recoveredValue67 = (recoveredValue66 - recoveredValue22);
                        double recoveredValue68 = (recoveredValue63 * recoveredValue67);
                        double recoveredValue69 = (recoveredValue27 + recoveredValue68);
                        double recoveredValue70 = recoveredValue69;
                        java.lang.Object recoveredValue71 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue30));
                        java.lang.Double recoveredValue72 = (java.lang.Double)((java.lang.Object)(recoveredValue71));
                        double recoveredValue73 = ((java.lang.Double)(recoveredValue72)).doubleValue();
                        double recoveredValue74 = (recoveredValue73 - recoveredValue12);
                        java.lang.Object recoveredValue75 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue30));
                        java.lang.Double recoveredValue76 = (java.lang.Double)((java.lang.Object)(recoveredValue75));
                        double recoveredValue77 = ((java.lang.Double)(recoveredValue76)).doubleValue();
                        double recoveredValue78 = (recoveredValue77 - recoveredValue12);
                        double recoveredValue79 = (recoveredValue74 * recoveredValue78);
                        double recoveredValue80 = (recoveredValue28 + recoveredValue79);
                        double recoveredValue81 = recoveredValue80;
                        java.lang.Object recoveredValue82 = ((com.spire.presentation.packages.sprwvn)(arg1)).get((int)(recoveredValue30));
                        java.lang.Double recoveredValue83 = (java.lang.Double)((java.lang.Object)(recoveredValue82));
                        double recoveredValue84 = ((java.lang.Double)(recoveredValue83)).doubleValue();
                        double recoveredValue85 = (recoveredValue84 - recoveredValue22);
                        java.lang.Object recoveredValue86 = ((com.spire.presentation.packages.sprwvn)(arg1)).get((int)(recoveredValue30));
                        java.lang.Double recoveredValue87 = (java.lang.Double)((java.lang.Object)(recoveredValue86));
                        double recoveredValue88 = ((java.lang.Double)(recoveredValue87)).doubleValue();
                        double recoveredValue89 = (recoveredValue88 - recoveredValue22);
                        int recoveredValue90 = recoveredValue30 + (1);
                        double recoveredValue91 = (recoveredValue85 * recoveredValue89);
                        double recoveredValue92 = (recoveredValue29 + recoveredValue91);
                        double recoveredValue93 = recoveredValue92;
                        double recoveredValue94 = (double)(recoveredValue70);
                        double recoveredValue95 = (double)(recoveredValue81);
                        double recoveredValue96 = (double)(recoveredValue93);
                        int recoveredValue97 = (int)(recoveredValue90);
                        int recoveredValue98 = (int)(recoveredValue90);
                        recoveredValue27 = recoveredValue94;
                        recoveredValue28 = recoveredValue95;
                        recoveredValue29 = recoveredValue96;
                        recoveredValue30 = recoveredValue97;
                        recoveredValue31 = recoveredValue98;
                        continue looprecoveredValue32;
                     }
                  }
               } else {
                  java.lang.Object recoveredValue99 = ((com.spire.presentation.packages.sprwvn)(arg1)).get((int)(recoveredValue15));
                  java.lang.Double recoveredValue100 = (java.lang.Double)((java.lang.Object)(recoveredValue99));
                  int recoveredValue101 = recoveredValue15 + (1);
                  double recoveredValue102 = ((java.lang.Double)(recoveredValue100)).doubleValue();
                  double recoveredValue103 = (recoveredValue14 + recoveredValue102);
                  double recoveredValue104 = recoveredValue103;
                  double recoveredValue105 = (double)(recoveredValue104);
                  int recoveredValue106 = (int)(recoveredValue101);
                  int recoveredValue107 = (int)(recoveredValue101);
                  recoveredValue14 = recoveredValue105;
                  recoveredValue15 = recoveredValue106;
                  recoveredValue16 = recoveredValue107;
                  continue looprecoveredValue17;
               }
            }
         } else {
            java.lang.Object recoveredValue108 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue5));
            java.lang.Double recoveredValue109 = (java.lang.Double)((java.lang.Object)(recoveredValue108));
            int recoveredValue110 = recoveredValue5 + (1);
            double recoveredValue111 = ((java.lang.Double)(recoveredValue109)).doubleValue();
            double recoveredValue112 = (recoveredValue4 + recoveredValue111);
            double recoveredValue113 = recoveredValue112;
            double recoveredValue114 = (double)(recoveredValue113);
            int recoveredValue115 = (int)(recoveredValue110);
            int recoveredValue116 = (int)(recoveredValue110);
            recoveredValue4 = recoveredValue114;
            recoveredValue5 = recoveredValue115;
            recoveredValue6 = recoveredValue116;
            continue looprecoveredValue7;
         }
      }
   }


   public static double spr_u2542__u322B__u20E1_/* $VF was: spr╂㈫⃡ */(double[][] adouble) {
      double d0 = 1.0;
      double d1 = 0.0;
      int i = adouble[0].length;

      int ax;
      for (int l2 = ax = 0; l2 < adouble[0].length - 1; l2 = ++ax) {
         if (adouble[ax][ax] == 0.0) {
            int k = -1;
            int axx;
            l2 = axx = ax + 1;

            while (true) {
               if (l2 >= i) {
                  l2 = k;
                  break;
               }

               if (adouble[axx][ax] != 0.0) {
                  l2 = k = axx;
                  break;
               }

               l2 = ++axx;
            }

            if (l2 == -1) {
               return 0.0;
            }

            for (int k1 = axx = ax; k1 < adouble[0].length; k1 = axx) {
               double[] adouble1 = adouble[ax];
               double[] adouble4 = adouble[ax];
               int i3 = axx;
               double d2 = adouble4[axx] - adouble[k][axx];
               axx++;
               adouble1[i3] = d2;
            }
         }

         int i1;
         for (int l1 = i1 = ax + 1; l1 < adouble.length; l1 = ++i1) {
            d1 = adouble[i1][ax] / adouble[ax][ax];
            adouble[i1][ax] = 0.0;

            int j1;
            for (int i2 = j1 = ax + 1; i2 < adouble[0].length; i2 = j1) {
               double[] adouble2 = adouble[i1];
               double[] adouble3 = adouble[i1];
               int k2 = j1;
               double d3 = adouble3[j1] - d1 * adouble[ax][j1];
               j1++;
               adouble2[k2] = d3;
            }
         }
      }

      for (int j2 = ax = 0; j2 < adouble.length; j2 = ax) {
         d0 *= adouble[ax][ax++];
      }

      return d0;
   }

   public static double[][] spr_u2531__u322B__u20E1_/* $VF was: spr┱㈫⃡ */(double[][] adouble, double[][] adouble1) {
      if (adouble != null && adouble1 != null) {
         int i = adouble.length;
         int j = adouble[0].length;
         int k = adouble1[0].length;
         double[][] adouble5 = new double[i][];
         boolean flag = true;
         double[][] adouble2 = adouble5;

         int ax;
         for (int k1 = ax = 0; k1 < i; k1 = ax) {
            int k2 = ax;
            double[] adouble4 = new double[k];
            boolean flag1 = true;
            ax++;
            adouble2[k2] = adouble4;
         }

         int axx;
         for (int l1 = ax = 0; l1 < i; l1 = ++ax) {
            for (int i2 = axx = 0; i2 < k; i2 = ++axx) {
               int j2 = 0;
               adouble2[ax][axx] = 0.0;

               for (int axxx = 0; j2 < j; j2 = axxx) {
                  double[] adouble3 = adouble2[ax];
                  double d0 = adouble2[ax][axx] + adouble[ax][axxx] * adouble1[axxx][axx];
                  axxx++;
                  adouble3[axx] = d0;
               }
            }
         }

         return adouble2;
      } else {
         return (double[][])null;
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 3;
      int l1 = (2 ^ 5) << 4 ^ 4 << 1;
      int i2 = 3 << 3 ^ 5;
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

   public static double spr_u2543__u322F__u20E0_/* $VF was: spr╃㈯⃠ */(double[][]... adouble) {
      double d0 = 0.0;
      int i = adouble.length;
      int j = adouble[0].length;
      int k = adouble[0][0].length;

      int a;
      int ax;
      for (int i2 = a = 0; i2 < j; i2 = ++a) {
         for (int k1 = ax = 0; k1 < k; k1 = ax) {
            double d1 = 1.0;

            int axx;
            for (int l1 = axx = 0; l1 < adouble.length; l1 = axx) {
               double[] adouble1 = adouble[axx][a];
               axx++;
               d1 *= adouble1[ax];
            }

            ax++;
            d0 += d1;
         }
      }

      return d0;
   }

   public static double[][] spr_u250B__u322B__u20E1_/* $VF was: spr┋㈫⃡ */(double[][] adouble) {
      double[][] adouble9 = new double[adouble.length][];
      boolean flag = true;
      double[][] adouble1 = adouble9;

      int i;
      for (int i3 = i = 0; i3 < adouble1.length; i3 = ++i) {
         double[] adouble7 = new double[adouble[0].length + adouble[0].length];
         boolean flag1 = true;
         adouble1[i] = adouble7;

         int a;
         for (int j3 = a = 0; j3 < adouble1[i].length; j3 = ++a) {
            if (a < adouble[0].length) {
               adouble1[i][a] = adouble[i][a];
            } else if (a == i + adouble[0].length) {
               adouble1[i][a] = 1.0;
            }
         }
      }

      i = adouble1.length;
      int k1 = adouble1[0].length;
      int k = 1;

      do {
         double d0 = Math.abs(adouble1[k - 1][k - 1]);
         int l = k - 1;

         int a;
         for (int k3 = a = k - 1; k3 < i; k3 = ++a) {
            if (Math.abs(adouble1[a][k - 1]) > d0) {
               d0 = Math.abs(adouble1[a][k - 1]);
               l = a;
            }
         }

         if (l != k - 1) {
            for (int l3 = a = 0; l3 < k1; l3 = a) {
               double ax = adouble1[k - 1][a];
               adouble1[k - 1][a] = adouble1[l][a];
               adouble1[l][a++] = ax;
            }
         }

         for (int i4 = a = k; i4 < i; i4 = ++a) {
            if (adouble1[k - 1][k - 1] == 0.0) {
               return (double[][])null;
            }

            double d4 = adouble1[a][k - 1] / adouble1[k - 1][k - 1];

            int ax;
            for (int j4 = ax = 0; j4 < k1; j4 = ax) {
               double[] adouble3 = adouble1[a];
               int j6 = ax;
               double d5 = adouble3[ax] - d4 * adouble1[k - 1][ax];
               ax++;
               adouble3[j6] = d5;
            }
         }
      } while (++k <= adouble1.length);

      k = adouble1.length - 2;

      int l1;
      do {
         for (int k4 = l1 = k; k4 >= 0; k4 = --l1) {
            if (adouble1[k + 1][k + 1] == 0.0) {
               return (double[][])null;
            }

            double a = adouble1[l1][k + 1] / adouble1[k + 1][k + 1];
            if (Math.abs(adouble1[k + 1][k + 1]) < 5.0E-14) {
               a = 0.0;
            }

            int k2;
            for (int l4 = k2 = 0; l4 < k1; l4 = k2) {
               double[] adouble4 = adouble1[l1];
               int k6 = k2;
               double d6 = adouble4[k2] - a * adouble1[k + 1][k2];
               k2++;
               adouble4[k6] = d6;
            }
         }
      } while (--k >= 0);

      for (int i5 = l1 = 0; i5 < i; i5 = ++l1) {
         double d3;
         int l2;
         if (Math.abs(d3 = adouble1[l1][l1]) < 5.0E-14) {
            for (int k5 = l2 = 0; k5 < k1; k5 = l2) {
               adouble1[l1][l2++] = 0.0;
            }
         } else {
            for (int j5 = l2 = 0; j5 < k1; j5 = l2) {
               double[] adouble5 = adouble1[l1];
               int l6 = l2;
               double d7 = adouble5[l2] / d3;
               l2++;
               adouble5[l6] = d7;
            }
         }
      }

      adouble9 = new double[adouble.length][];
      flag = true;
      double[][] adouble2 = adouble9;

      int i2;
      for (int l5 = i2 = 0; l5 < i; l5 = ++i2) {
         int i6 = 0;
         double[] adouble10 = new double[i];
         boolean flag2 = true;
         adouble2[i2] = adouble10;

         for (int j2 = 0; i6 < i; i6 = j2) {
            double[] adouble6 = adouble2[i2];
            double[] adouble8 = adouble1[i2];
            int i7 = j2;
            double d8 = adouble8[j2 + i];
            j2++;
            adouble6[i7] = d8;
         }
      }

      return adouble2;
   }

   public static Object[][] spr_u253B__u322F__u20E0_/* $VF was: spr┻㈯⃠ */(Object[][] aobject) {
      if (aobject == null) {
         return (Object[][])null;
      }

      int i = aobject.length;
      int ax;
      Object[][] aobject4 = new Object[ax = aobject[0].length][];
      boolean flag = true;
      Object[][] aobject1 = aobject4;

      int axx;
      for (int i1 = axx = 0; i1 < ax; i1 = axx) {
         int i2 = axx;
         Object[] aobject3 = new Object[i];
         boolean flag1 = true;
         axx++;
         aobject1[i2] = aobject3;
      }

      int axxx;
      for (int j1 = axx = 0; j1 < ax; j1 = ++axx) {
         for (int k1 = axxx = 0; k1 < i; k1 = axxx) {
            Object[] aobject2 = aobject1[axx];
            int l1 = axxx;
            flag = (boolean)aobject[axxx][axx];
            axxx++;
            aobject2[l1] = flag;
         }
      }

      return aobject1;
   }

   public static double[][] spr_u322D__u20DF__u322F__u20E0_/* $VF was: spr㈭⃟㈯⃠ */(double[][] adouble) {
      if (adouble == null) {
         return (double[][])null;
      }

      int i = adouble.length;
      int ax;
      double[][] adouble4 = new double[ax = adouble[0].length][];
      boolean flag = true;
      double[][] adouble1 = adouble4;

      int axx;
      for (int i1 = axx = 0; i1 < ax; i1 = axx) {
         int i2 = axx;
         double[] adouble3 = new double[i];
         boolean flag1 = true;
         axx++;
         adouble1[i2] = adouble3;
      }

      int axxx;
      for (int j1 = axx = 0; j1 < ax; j1 = ++axx) {
         for (int k1 = axxx = 0; k1 < i; k1 = axxx) {
            double[] adouble2 = adouble1[axx];
            int l1 = axxx;
            double d0 = adouble[axxx][axx];
            axxx++;
            adouble2[l1] = d0;
         }
      }

      return adouble1;
   }

   public static Object spr_u257D__u322F__u20E0_/* $VF was: spr╽㈯⃠ */(double[] adouble, double[] adouble1) {
      int i = adouble.length;
      double d0 = 0.0;
      double d1 = 0.0;
      double d2 = 0.0;
      double d3 = 0.0;
      double d4 = 0.0;

      int a;
      for (int k = a = 0; k < i; k = a) {
         d0 += adouble[a];
         d1 += adouble1[a];
         d2 += adouble[a] * adouble1[a];
         d3 += adouble[a] * adouble[a];
         double d6 = adouble1[a];
         double d7 = adouble1[a];
         a++;
         d4 += d6 * d7;
      }

      double d5;
      return (d5 = Math.sqrt((i * d3 - d0 * d0) * (i * d4 - d1 * d1))) == 0.0 ? sprdhba.spr_u00B6_ : (i * d2 - d0 * d1) / d5;
   }

   public static double spr_u2026__u322B__u20E1_/* $VF was: spr…㈫⃡ */(double[] adouble, double[] adouble1) {
      double d0 = 0.0;
      double d1 = 0.0;
      double d2 = 0.0;

      int a;
      for (int i1 = a = 0; i1 < adouble.length; i1 = a) {
         d1 += adouble[a++];
      }

      d1 /= adouble.length;

      for (int k = a = 0; k < adouble1.length; k = a) {
         d2 += adouble1[a++];
      }

      d2 /= adouble1.length;
      double d5 = 0.0;
      double d3 = 0.0;
      double d4 = 0.0;

      int ax;
      for (int l = ax = 0; l < adouble.length; l = ax) {
         d5 += (adouble[ax] - d1) * (adouble1[ax] - d2);
         d3 += (adouble[ax] - d1) * (adouble[ax] - d1);
         double d8 = adouble1[ax] - d2;
         double d7 = adouble1[ax] - d2;
         ax++;
         d4 += d8 * d7;
      }

      double d6 = d5 / adouble.length;
      d3 /= adouble.length;
      d4 /= adouble.length;
      d3 = Math.sqrt(d3);
      d4 = Math.sqrt(d4);
      return d6 / d3 / d4;
   }

   private static double[] spr_u2555__u322B__u20E1_(double[][] arg0) {
      if (!(arg0 != null)) {
         return (double[])(null);
      }
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = recoveredValue0;
      double[] recoveredValue2 = arg0[0];
      int recoveredValue3 = recoveredValue2.length;
      int recoveredValue4 = recoveredValue3;
      double[] recoveredValue5 = new double[recoveredValue1];
      double[] recoveredValue6 = recoveredValue5;
      int recoveredValue7 = 0;
      int recoveredValue8 = 0;
      int recoveredValue9 = (int)(recoveredValue8);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         if (recoveredValue10 >= recoveredValue1) {
            int recoveredValue12 = (recoveredValue1 - 1);
            int recoveredValue13 = recoveredValue12;
            int recoveredValue14 = (int)(recoveredValue13);
            int recoveredValue15 = (int)(recoveredValue12);
            looprecoveredValue16: while (true) {
               if (recoveredValue15 < 0) {
                  return (double[])(recoveredValue6);
               } else {
                  int recoveredValue17 = (recoveredValue1 - 1);
                  if (recoveredValue14 != recoveredValue17) {
                     double[] recoveredValue18 = arg0[recoveredValue14];
                     double recoveredValue19 = recoveredValue18[recoveredValue14];
                     double recoveredValue20 = java.lang.Math.abs((double)(recoveredValue19));
                     int recoveredValue21 = (recoveredValue20 < 5e-14D ? -1 : recoveredValue20 == 5e-14D ? 0 : 1);
                     if (recoveredValue21 >= 0) {
                        double recoveredValue22 = 0.0D;
                        int recoveredValue23 = (recoveredValue14 + 1);
                        int recoveredValue24 = recoveredValue23;
                        double recoveredValue25 = (double)(recoveredValue22);
                        int recoveredValue26 = (int)(recoveredValue24);
                        int recoveredValue27 = (int)(recoveredValue23);
                        looprecoveredValue28: while (true) {
                           int recoveredValue29 = (recoveredValue4 - 1);
                           if (recoveredValue27 >= recoveredValue29) {
                              double[] recoveredValue30 = arg0[recoveredValue14];
                              int recoveredValue31 = (recoveredValue4 - 1);
                              double recoveredValue32 = recoveredValue30[recoveredValue31];
                              double recoveredValue33 = (recoveredValue32 - recoveredValue25);
                              double[] recoveredValue34 = arg0[recoveredValue14];
                              double recoveredValue35 = recoveredValue34[recoveredValue14];
                              double recoveredValue36 = (recoveredValue33 / recoveredValue35);
                              recoveredValue6[recoveredValue14] = recoveredValue36;
                              int recoveredValue37 = recoveredValue14 + (-1);
                              int recoveredValue38 = (int)(recoveredValue37);
                              int recoveredValue39 = (int)(recoveredValue37);
                              recoveredValue14 = recoveredValue38;
                              recoveredValue15 = recoveredValue39;
                              continue looprecoveredValue16;
                           } else {
                              double[] recoveredValue40 = arg0[recoveredValue14];
                              double recoveredValue41 = recoveredValue40[recoveredValue26];
                              double recoveredValue42 = recoveredValue6[recoveredValue26];
                              int recoveredValue43 = recoveredValue26 + (1);
                              double recoveredValue44 = (recoveredValue41 * recoveredValue42);
                              double recoveredValue45 = (recoveredValue25 + recoveredValue44);
                              double recoveredValue46 = recoveredValue45;
                              double recoveredValue47 = (double)(recoveredValue46);
                              int recoveredValue48 = (int)(recoveredValue43);
                              int recoveredValue49 = (int)(recoveredValue43);
                              recoveredValue25 = recoveredValue47;
                              recoveredValue26 = recoveredValue48;
                              recoveredValue27 = recoveredValue49;
                              continue looprecoveredValue28;
                           }
                        }
                     } else {
                        recoveredValue6[recoveredValue14] = 0.0D;
                        int recoveredValue50 = recoveredValue14 + (-1);
                        int recoveredValue51 = (int)(recoveredValue50);
                        int recoveredValue52 = (int)(recoveredValue50);
                        recoveredValue14 = recoveredValue51;
                        recoveredValue15 = recoveredValue52;
                        continue looprecoveredValue16;
                     }
                  } else {
                     double[] recoveredValue53 = arg0[recoveredValue14];
                     double recoveredValue54 = recoveredValue53[recoveredValue14];
                     double recoveredValue55 = java.lang.Math.abs((double)(recoveredValue54));
                     int recoveredValue56 = (recoveredValue55 < 5e-14D ? -1 : recoveredValue55 == 5e-14D ? 0 : 1);
                     if (recoveredValue56 >= 0) {
                        double[] recoveredValue57 = arg0[recoveredValue14];
                        int recoveredValue58 = (recoveredValue4 - 1);
                        double recoveredValue59 = recoveredValue57[recoveredValue58];
                        double[] recoveredValue60 = arg0[recoveredValue14];
                        double recoveredValue61 = recoveredValue60[recoveredValue14];
                        double recoveredValue62 = (recoveredValue59 / recoveredValue61);
                        recoveredValue6[recoveredValue14] = recoveredValue62;
                        int recoveredValue63 = recoveredValue14 + (-1);
                        int recoveredValue64 = (int)(recoveredValue63);
                        int recoveredValue65 = (int)(recoveredValue63);
                        recoveredValue14 = recoveredValue64;
                        recoveredValue15 = recoveredValue65;
                        continue looprecoveredValue16;
                     } else {
                        recoveredValue6[recoveredValue14] = 0.0D;
                        int recoveredValue66 = recoveredValue14 + (-1);
                        int recoveredValue67 = (int)(recoveredValue66);
                        int recoveredValue68 = (int)(recoveredValue66);
                        recoveredValue14 = recoveredValue67;
                        recoveredValue15 = recoveredValue68;
                        continue looprecoveredValue16;
                     }
                  }
               }
            }
         } else {
            int recoveredValue69 = recoveredValue9;
            double[] recoveredValue70 = arg0[recoveredValue9];
            double recoveredValue71 = recoveredValue70[recoveredValue9];
            double recoveredValue72 = recoveredValue71;
            int recoveredValue73 = (recoveredValue9 + 1);
            int recoveredValue74 = recoveredValue73;
            int recoveredValue75 = (int)(recoveredValue69);
            double recoveredValue76 = (double)(recoveredValue72);
            int recoveredValue77 = (int)(recoveredValue74);
            int recoveredValue78 = (int)(recoveredValue73);
            looprecoveredValue79: while (true) {
               if (recoveredValue78 >= recoveredValue1) {
                  if (recoveredValue9 == recoveredValue75) {
                     int recoveredValue80 = (recoveredValue9 + 1);
                     int recoveredValue81 = recoveredValue80;
                     int recoveredValue82 = (int)(recoveredValue81);
                     int recoveredValue83 = (int)(recoveredValue80);
                     looprecoveredValue84: while (true) {
                        if (recoveredValue83 >= recoveredValue1) {
                           int recoveredValue85 = recoveredValue9 + (1);
                           int recoveredValue86 = (int)(recoveredValue85);
                           int recoveredValue87 = (int)(recoveredValue85);
                           recoveredValue9 = recoveredValue86;
                           recoveredValue10 = recoveredValue87;
                           continue looprecoveredValue11;
                        } else {
                           double[] recoveredValue88 = arg0[recoveredValue82];
                           double recoveredValue89 = recoveredValue88[recoveredValue9];
                           int recoveredValue90 = (recoveredValue89 > 0.0D ? 1 : recoveredValue89 == 0.0D ? 0 : -1);
                           if (recoveredValue90 != 0) {
                              double[] recoveredValue91 = arg0[recoveredValue82];
                              double recoveredValue92 = recoveredValue91[recoveredValue9];
                              double recoveredValue93 = (recoveredValue92 / recoveredValue76);
                              double recoveredValue94 = -(recoveredValue93);
                              double recoveredValue95 = recoveredValue94;
                              int recoveredValue96 = recoveredValue9;
                              int recoveredValue97 = (int)(recoveredValue96);
                              int recoveredValue98 = (int)(recoveredValue9);
                              looprecoveredValue99: while (true) {
                                 if (recoveredValue98 >= recoveredValue4) {
                                    int recoveredValue100 = recoveredValue82 + (1);
                                    int recoveredValue101 = (int)(recoveredValue100);
                                    int recoveredValue102 = (int)(recoveredValue100);
                                    recoveredValue82 = recoveredValue101;
                                    recoveredValue83 = recoveredValue102;
                                    continue looprecoveredValue84;
                                 } else {
                                    double[] recoveredValue103 = arg0[recoveredValue82];
                                    double[] recoveredValue104 = arg0[recoveredValue82];
                                    double recoveredValue105 = recoveredValue104[recoveredValue97];
                                    double[] recoveredValue106 = arg0[recoveredValue9];
                                    double recoveredValue107 = recoveredValue106[recoveredValue97];
                                    double recoveredValue108 = (recoveredValue107 * recoveredValue95);
                                    double recoveredValue109 = (recoveredValue105 + recoveredValue108);
                                    recoveredValue103[recoveredValue97] = recoveredValue109;
                                    double[] recoveredValue110 = arg0[recoveredValue82];
                                    double recoveredValue111 = recoveredValue110[recoveredValue97];
                                    double recoveredValue112 = java.lang.Math.abs((double)(recoveredValue111));
                                    int recoveredValue113 = (recoveredValue112 < 5e-14D ? -1 : recoveredValue112 == 5e-14D ? 0 : 1);
                                    if (recoveredValue113 >= 0) {
                                       int recoveredValue114 = recoveredValue97 + (1);
                                       int recoveredValue115 = (int)(recoveredValue114);
                                       int recoveredValue116 = (int)(recoveredValue114);
                                       recoveredValue97 = recoveredValue115;
                                       recoveredValue98 = recoveredValue116;
                                       continue looprecoveredValue99;
                                    } else {
                                       double[] recoveredValue117 = arg0[recoveredValue82];
                                       recoveredValue117[recoveredValue97] = 0.0D;
                                       int recoveredValue118 = recoveredValue97 + (1);
                                       int recoveredValue119 = (int)(recoveredValue118);
                                       int recoveredValue120 = (int)(recoveredValue118);
                                       recoveredValue97 = recoveredValue119;
                                       recoveredValue98 = recoveredValue120;
                                       continue looprecoveredValue99;
                                    }
                                 }
                              }
                           } else {
                              int recoveredValue121 = recoveredValue82 + (1);
                              int recoveredValue122 = (int)(recoveredValue121);
                              int recoveredValue123 = (int)(recoveredValue121);
                              recoveredValue82 = recoveredValue122;
                              recoveredValue83 = recoveredValue123;
                              continue looprecoveredValue84;
                           }
                        }
                     }
                  } else {
                     int recoveredValue124 = 0;
                     int recoveredValue125 = (int)(recoveredValue124);
                     int recoveredValue126 = (int)(0);
                     looprecoveredValue127: while (true) {
                        if (recoveredValue126 >= recoveredValue4) {
                           int recoveredValue128 = (recoveredValue9 + 1);
                           int recoveredValue129 = recoveredValue128;
                           int recoveredValue130 = (int)(recoveredValue129);
                           int recoveredValue131 = (int)(recoveredValue128);
                           looprecoveredValue132: while (true) {
                              if (recoveredValue131 >= recoveredValue1) {
                                 int recoveredValue133 = recoveredValue9 + (1);
                                 int recoveredValue134 = (int)(recoveredValue133);
                                 int recoveredValue135 = (int)(recoveredValue133);
                                 recoveredValue9 = recoveredValue134;
                                 recoveredValue10 = recoveredValue135;
                                 continue looprecoveredValue11;
                              } else {
                                 double[] recoveredValue136 = arg0[recoveredValue130];
                                 double recoveredValue137 = recoveredValue136[recoveredValue9];
                                 int recoveredValue138 = (recoveredValue137 > 0.0D ? 1 : recoveredValue137 == 0.0D ? 0 : -1);
                                 if (recoveredValue138 != 0) {
                                    double[] recoveredValue139 = arg0[recoveredValue130];
                                    double recoveredValue140 = recoveredValue139[recoveredValue9];
                                    double recoveredValue141 = (recoveredValue140 / recoveredValue76);
                                    double recoveredValue142 = -(recoveredValue141);
                                    double recoveredValue143 = recoveredValue142;
                                    int recoveredValue144 = recoveredValue9;
                                    int recoveredValue145 = (int)(recoveredValue144);
                                    int recoveredValue146 = (int)(recoveredValue9);
                                    looprecoveredValue147: while (true) {
                                       if (recoveredValue146 >= recoveredValue4) {
                                          int recoveredValue148 = recoveredValue130 + (1);
                                          int recoveredValue149 = (int)(recoveredValue148);
                                          int recoveredValue150 = (int)(recoveredValue148);
                                          recoveredValue130 = recoveredValue149;
                                          recoveredValue131 = recoveredValue150;
                                          continue looprecoveredValue132;
                                       } else {
                                          double[] recoveredValue151 = arg0[recoveredValue130];
                                          double[] recoveredValue152 = arg0[recoveredValue130];
                                          double recoveredValue153 = recoveredValue152[recoveredValue145];
                                          double[] recoveredValue154 = arg0[recoveredValue9];
                                          double recoveredValue155 = recoveredValue154[recoveredValue145];
                                          double recoveredValue156 = (recoveredValue155 * recoveredValue143);
                                          double recoveredValue157 = (recoveredValue153 + recoveredValue156);
                                          recoveredValue151[recoveredValue145] = recoveredValue157;
                                          double[] recoveredValue158 = arg0[recoveredValue130];
                                          double recoveredValue159 = recoveredValue158[recoveredValue145];
                                          double recoveredValue160 = java.lang.Math.abs((double)(recoveredValue159));
                                          int recoveredValue161 = (recoveredValue160 < 5e-14D ? -1 : recoveredValue160 == 5e-14D ? 0 : 1);
                                          if (recoveredValue161 >= 0) {
                                             int recoveredValue162 = recoveredValue145 + (1);
                                             int recoveredValue163 = (int)(recoveredValue162);
                                             int recoveredValue164 = (int)(recoveredValue162);
                                             recoveredValue145 = recoveredValue163;
                                             recoveredValue146 = recoveredValue164;
                                             continue looprecoveredValue147;
                                          } else {
                                             double[] recoveredValue165 = arg0[recoveredValue130];
                                             recoveredValue165[recoveredValue145] = 0.0D;
                                             int recoveredValue166 = recoveredValue145 + (1);
                                             int recoveredValue167 = (int)(recoveredValue166);
                                             int recoveredValue168 = (int)(recoveredValue166);
                                             recoveredValue145 = recoveredValue167;
                                             recoveredValue146 = recoveredValue168;
                                             continue looprecoveredValue147;
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue169 = recoveredValue130 + (1);
                                    int recoveredValue170 = (int)(recoveredValue169);
                                    int recoveredValue171 = (int)(recoveredValue169);
                                    recoveredValue130 = recoveredValue170;
                                    recoveredValue131 = recoveredValue171;
                                    continue looprecoveredValue132;
                                 }
                              }
                           }
                        } else {
                           double[] recoveredValue172 = arg0[recoveredValue9];
                           double recoveredValue173 = recoveredValue172[recoveredValue125];
                           double recoveredValue174 = recoveredValue173;
                           double[] recoveredValue175 = arg0[recoveredValue9];
                           double[] recoveredValue176 = arg0[recoveredValue75];
                           double recoveredValue177 = recoveredValue176[recoveredValue125];
                           recoveredValue175[recoveredValue125] = recoveredValue177;
                           double[] recoveredValue178 = arg0[recoveredValue75];
                           int recoveredValue179 = recoveredValue125 + (1);
                           recoveredValue178[recoveredValue125] = recoveredValue174;
                           int recoveredValue180 = (int)(recoveredValue179);
                           int recoveredValue181 = (int)(recoveredValue179);
                           recoveredValue125 = recoveredValue180;
                           recoveredValue126 = recoveredValue181;
                           continue looprecoveredValue127;
                        }
                     }
                  }
               } else {
                  double recoveredValue182 = java.lang.Math.abs((double)(recoveredValue76));
                  double[] recoveredValue183 = arg0[recoveredValue77];
                  double recoveredValue184 = recoveredValue183[recoveredValue9];
                  double recoveredValue185 = java.lang.Math.abs((double)(recoveredValue184));
                  int recoveredValue186 = (recoveredValue182 < recoveredValue185 ? -1 : recoveredValue182 == recoveredValue185 ? 0 : 1);
                  if (recoveredValue186 >= 0) {
                     int recoveredValue187 = recoveredValue77 + (1);
                     int recoveredValue188 = (int)(recoveredValue75);
                     double recoveredValue189 = (double)(recoveredValue76);
                     int recoveredValue190 = (int)(recoveredValue187);
                     int recoveredValue191 = (int)(recoveredValue187);
                     recoveredValue75 = recoveredValue188;
                     recoveredValue76 = recoveredValue189;
                     recoveredValue77 = recoveredValue190;
                     recoveredValue78 = recoveredValue191;
                     continue looprecoveredValue79;
                  } else {
                     double[] recoveredValue192 = arg0[recoveredValue77];
                     double recoveredValue193 = recoveredValue192[recoveredValue9];
                     double recoveredValue194 = recoveredValue193;
                     int recoveredValue195 = recoveredValue77;
                     int recoveredValue196 = recoveredValue77 + (1);
                     int recoveredValue197 = (int)(recoveredValue195);
                     double recoveredValue198 = (double)(recoveredValue194);
                     int recoveredValue199 = (int)(recoveredValue196);
                     int recoveredValue200 = (int)(recoveredValue196);
                     recoveredValue75 = recoveredValue197;
                     recoveredValue76 = recoveredValue198;
                     recoveredValue77 = recoveredValue199;
                     recoveredValue78 = recoveredValue200;
                     continue looprecoveredValue79;
                  }
               }
            }
         }
      }
   }
}
