package com.spire.presentation.packages;

public class sprnefa {
   public static void spr_u2529__u2026__uFEFF__u2014_/* $VF was: spr┩…﻿— */(int[] aint, int i) {
      if (i < -255) {
         i = -255;
      }

      if (i > 255) {
         i = 255;
      }

      int j;
      for (int k2 = j = 0; k2 < aint.length; k2 = j) {
         int k;
         int l = (k = aint[j]) >> 24 & 0xFF;
         int i1 = k >> 16 & 0xFF;
         int j1 = k >> 8 & 0xFF;
         int k1 = k & 0xFF;
         int l1;
         if ((l1 = i1 + i) < 0) {
            l1 = 0;
         }

         if (l1 > 255) {
            l1 = 255;
         }

         int i2;
         if ((i2 = j1 + i) < 0) {
            i2 = 0;
         }

         if (i2 > 255) {
            i2 = 255;
         }

         int j2;
         if ((j2 = k1 + i) < 0) {
            j2 = 0;
         }

         if (j2 > 255) {
            j2 = 255;
         }

         int l2 = j;
         int i3 = l << 24 | l1 << 16 | i2 << 8 | j2;
         j++;
         aint[l2] = i3;
      }
   }

   public static void spr_u2120__u2026__uFEFF__u2014_/* $VF was: spr℠…﻿— */(int[] aint, float f) {
      if (f < -100.0F) {
         f = -100.0F;
      }

      if (f > 100.0F) {
         f = 100.0F;
      }

      f = (100.0F + f) / 100.0F * ((100.0F + f) / 100.0F);

      int i;
      for (int k1 = i = 0; k1 < aint.length; k1 = i) {
         int j;
         int k = (j = aint[i]) >> 24 & 0xFF;
         int l = j >> 16 & 0xFF;
         int i1 = j >> 8 & 0xFF;
         int j1 = j & 0xFF;
         float f1 = l / 255.0F;
         float f2 = i1 / 255.0F;
         float f3 = j1 / 255.0F;
         f1 = ((f1 - 0.5F) * f + 0.5F) * 255.0F;
         f2 = ((f2 - 0.5F) * f + 0.5F) * 255.0F;
         f3 = ((f3 - 0.5F) * f + 0.5F) * 255.0F;
         if (f1 < 0.0F) {
            f1 = 0.0F;
         }

         if (f1 > 255.0F) {
            f1 = 255.0F;
         }

         if (f2 < 0.0F) {
            f2 = 0.0F;
         }

         if (f2 > 255.0F) {
            f2 = 255.0F;
         }

         if (f3 < 0.0F) {
            f3 = 0.0F;
         }

         if (f3 > 255.0F) {
            f3 = 255.0F;
         }

         int l1 = i;
         int i2 = k << 24
            | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(f1, 13), 6) << 16
            | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(f2, 13), 6) << 8
            | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(f3, 13), 6);
         i++;
         aint[l1] = i2;
      }
   }

   public static byte spr_u2594__u2026__uFEFF__u2014_(int[] arg0) {
      int[] recoveredValue0 = new int[256];
      int[] recoveredValue1 = recoveredValue0;
      int[] recoveredValue2 = arg0;
      int recoveredValue3 = arg0.length;
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         if (recoveredValue7 >= recoveredValue4) {
            int recoveredValue9 = arg0.length;
            int recoveredValue10 = recoveredValue9;
            float recoveredValue11 = 0.0F;
            int recoveredValue12 = 0;
            float recoveredValue13 = (float)(recoveredValue11);
            int recoveredValue14 = (int)(recoveredValue12);
            int recoveredValue15 = (int)(0);
            looprecoveredValue16: while (true) {
               if (recoveredValue15 >= 256) {
                  float recoveredValue17 = 0.0F;
                  int recoveredValue18 = 0;
                  float recoveredValue19 = 0.0F;
                  int recoveredValue20 = 0;
                  int recoveredValue21 = 0;
                  float recoveredValue22 = (float)(recoveredValue17);
                  int recoveredValue23 = (int)(recoveredValue18);
                  float recoveredValue24 = (float)(recoveredValue19);
                  int recoveredValue25 = (int)(recoveredValue20);
                  int recoveredValue26 = (int)(recoveredValue21);
                  int recoveredValue27 = (int)(0);
                  looprecoveredValue28: while (true) {
                     if (recoveredValue27 >= 256) {
                        java.lang.Integer recoveredValue29 = java.lang.Integer.valueOf((int)(recoveredValue25));
                        byte recoveredValue30 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue29), (int)(9));
                        return (byte)(recoveredValue30);
                     } else {
                        int recoveredValue31 = recoveredValue1[recoveredValue26];
                        int recoveredValue32 = (recoveredValue23 + recoveredValue31);
                        int recoveredValue33 = recoveredValue32;
                        if (recoveredValue32 != 0) {
                           int recoveredValue34 = (recoveredValue10 - recoveredValue33);
                           int recoveredValue35 = recoveredValue34;
                           if (recoveredValue34 != 0) {
                              int recoveredValue36 = recoveredValue1[recoveredValue26];
                              int recoveredValue37 = (recoveredValue26 * recoveredValue36);
                              float recoveredValue38 = (float)(recoveredValue37);
                              float recoveredValue39 = (recoveredValue22 + recoveredValue38);
                              float recoveredValue40 = recoveredValue39;
                              float recoveredValue41 = (float)(recoveredValue33);
                              float recoveredValue42 = (recoveredValue39 / recoveredValue41);
                              float recoveredValue43 = recoveredValue42;
                              float recoveredValue44 = (recoveredValue13 - recoveredValue40);
                              float recoveredValue45 = (float)(recoveredValue35);
                              float recoveredValue46 = (recoveredValue44 / recoveredValue45);
                              float recoveredValue47 = recoveredValue46;
                              java.lang.Integer recoveredValue48 = java.lang.Integer.valueOf((int)(recoveredValue33));
                              float recoveredValue49 = com.spire.presentation.packages.spresca.spr_u25A9__u2157_((java.lang.Object)(recoveredValue48), (int)(9));
                              float recoveredValue50 = (float)(recoveredValue35);
                              float recoveredValue51 = (recoveredValue49 * recoveredValue50);
                              float recoveredValue52 = (recoveredValue43 - recoveredValue47);
                              float recoveredValue53 = (recoveredValue51 * recoveredValue52);
                              float recoveredValue54 = (recoveredValue43 - recoveredValue47);
                              float recoveredValue55 = (recoveredValue53 * recoveredValue54);
                              float recoveredValue56 = recoveredValue55;
                              int recoveredValue57 = (recoveredValue55 > recoveredValue24 ? 1 : recoveredValue55 == recoveredValue24 ? 0 : -1);
                              if (recoveredValue57 <= 0) {
                                 int recoveredValue58 = recoveredValue26 + (1);
                                 float recoveredValue59 = (float)(recoveredValue40);
                                 int recoveredValue60 = (int)(recoveredValue33);
                                 float recoveredValue61 = (float)(recoveredValue24);
                                 int recoveredValue62 = (int)(recoveredValue25);
                                 int recoveredValue63 = (int)(recoveredValue58);
                                 int recoveredValue64 = (int)(recoveredValue58);
                                 recoveredValue22 = recoveredValue59;
                                 recoveredValue23 = recoveredValue60;
                                 recoveredValue24 = recoveredValue61;
                                 recoveredValue25 = recoveredValue62;
                                 recoveredValue26 = recoveredValue63;
                                 recoveredValue27 = recoveredValue64;
                                 continue looprecoveredValue28;
                              } else {
                                 float recoveredValue65 = recoveredValue56;
                                 int recoveredValue66 = recoveredValue26;
                                 int recoveredValue67 = recoveredValue26 + (1);
                                 float recoveredValue68 = (float)(recoveredValue40);
                                 int recoveredValue69 = (int)(recoveredValue33);
                                 float recoveredValue70 = (float)(recoveredValue65);
                                 int recoveredValue71 = (int)(recoveredValue66);
                                 int recoveredValue72 = (int)(recoveredValue67);
                                 int recoveredValue73 = (int)(recoveredValue67);
                                 recoveredValue22 = recoveredValue68;
                                 recoveredValue23 = recoveredValue69;
                                 recoveredValue24 = recoveredValue70;
                                 recoveredValue25 = recoveredValue71;
                                 recoveredValue26 = recoveredValue72;
                                 recoveredValue27 = recoveredValue73;
                                 continue looprecoveredValue28;
                              }
                           } else {
                              java.lang.Integer recoveredValue74 = java.lang.Integer.valueOf((int)(recoveredValue25));
                              byte recoveredValue75 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue74), (int)(9));
                              return (byte)(recoveredValue75);
                           }
                        } else {
                           int recoveredValue76 = recoveredValue26 + (1);
                           float recoveredValue77 = (float)(recoveredValue22);
                           int recoveredValue78 = (int)(recoveredValue33);
                           float recoveredValue79 = (float)(recoveredValue24);
                           int recoveredValue80 = (int)(recoveredValue25);
                           int recoveredValue81 = (int)(recoveredValue76);
                           int recoveredValue82 = (int)(recoveredValue76);
                           recoveredValue22 = recoveredValue77;
                           recoveredValue23 = recoveredValue78;
                           recoveredValue24 = recoveredValue79;
                           recoveredValue25 = recoveredValue80;
                           recoveredValue26 = recoveredValue81;
                           recoveredValue27 = recoveredValue82;
                           continue looprecoveredValue28;
                        }
                     }
                  }
               } else {
                  int recoveredValue83 = recoveredValue1[recoveredValue14];
                  int recoveredValue84 = (recoveredValue14 * recoveredValue83);
                  int recoveredValue85 = recoveredValue14 + (1);
                  float recoveredValue86 = (float)(recoveredValue84);
                  float recoveredValue87 = (recoveredValue13 + recoveredValue86);
                  float recoveredValue88 = recoveredValue87;
                  float recoveredValue89 = (float)(recoveredValue88);
                  int recoveredValue90 = (int)(recoveredValue85);
                  int recoveredValue91 = (int)(recoveredValue85);
                  recoveredValue13 = recoveredValue89;
                  recoveredValue14 = recoveredValue90;
                  recoveredValue15 = recoveredValue91;
                  continue looprecoveredValue16;
               }
            }
         } else {
            int recoveredValue92 = recoveredValue2[recoveredValue6];
            int recoveredValue93 = recoveredValue92;
            int recoveredValue94 = (recoveredValue92 >> 16);
            int recoveredValue95 = (recoveredValue94 & 255);
            int recoveredValue96 = recoveredValue95;
            int recoveredValue97 = (recoveredValue93 >> 8);
            int recoveredValue98 = (recoveredValue97 & 255);
            int recoveredValue99 = recoveredValue98;
            int recoveredValue100 = (recoveredValue93 & 255);
            int recoveredValue101 = recoveredValue100;
            double recoveredValue102 = (double)(recoveredValue96);
            double recoveredValue103 = (0.2126D * recoveredValue102);
            double recoveredValue104 = (double)(recoveredValue99);
            double recoveredValue105 = (0.7152D * recoveredValue104);
            double recoveredValue106 = (recoveredValue103 + recoveredValue105);
            double recoveredValue107 = (double)(recoveredValue101);
            double recoveredValue108 = (0.0722D * recoveredValue107);
            double recoveredValue109 = (recoveredValue106 + recoveredValue108);
            java.lang.Double recoveredValue110 = java.lang.Double.valueOf((double)(recoveredValue109));
            int recoveredValue111 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue110), (int)(14));
            int recoveredValue112 = recoveredValue111;
            int recoveredValue113 = recoveredValue1[recoveredValue111];
            int recoveredValue114 = (recoveredValue113 + 1);
            int recoveredValue115 = recoveredValue6 + (1);
            recoveredValue1[recoveredValue111] = recoveredValue114;
            int recoveredValue116 = (int)(recoveredValue115);
            int recoveredValue117 = (int)(recoveredValue115);
            recoveredValue6 = recoveredValue116;
            recoveredValue7 = recoveredValue117;
            continue looprecoveredValue8;
         }
      }
   }

   public static void spr_u2447__u2026__uFEFF__u2014_(int[] arg0, float arg1, float arg2, float arg3) {
      byte[] recoveredValue0 = new byte[256];
      byte[] recoveredValue1 = recoveredValue0;
      byte[] recoveredValue2 = new byte[256];
      byte[] recoveredValue3 = recoveredValue2;
      byte[] recoveredValue4 = new byte[256];
      byte[] recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         if (recoveredValue8 >= 256) {
            int recoveredValue10 = 0;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(0);
            looprecoveredValue13: while (true) {
               int recoveredValue14 = arg0.length;
               if (recoveredValue12 >= recoveredValue14) {
                  return;
               } else {
                  int recoveredValue15 = arg0[recoveredValue11];
                  int recoveredValue16 = recoveredValue15;
                  int recoveredValue17 = (recoveredValue15 >> 24);
                  int recoveredValue18 = (recoveredValue17 & 255);
                  int recoveredValue19 = recoveredValue18;
                  int recoveredValue20 = (recoveredValue16 >> 16);
                  int recoveredValue21 = (recoveredValue20 & 255);
                  int recoveredValue22 = recoveredValue21;
                  int recoveredValue23 = (recoveredValue16 >> 8);
                  int recoveredValue24 = (recoveredValue23 & 255);
                  int recoveredValue25 = recoveredValue24;
                  int recoveredValue26 = (recoveredValue16 & 255);
                  int recoveredValue27 = recoveredValue26;
                  int recoveredValue28 = (recoveredValue19 << 24);
                  byte recoveredValue29 = recoveredValue1[recoveredValue22];
                  java.lang.Byte recoveredValue30 = java.lang.Byte.valueOf((byte)(recoveredValue29));
                  int recoveredValue31 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue30), (int)(6));
                  int recoveredValue32 = (recoveredValue31 << 16);
                  int recoveredValue33 = (recoveredValue28 | recoveredValue32);
                  byte recoveredValue34 = recoveredValue3[recoveredValue25];
                  java.lang.Byte recoveredValue35 = java.lang.Byte.valueOf((byte)(recoveredValue34));
                  int recoveredValue36 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue35), (int)(6));
                  int recoveredValue37 = (recoveredValue36 << 8);
                  int recoveredValue38 = (recoveredValue33 | recoveredValue37);
                  byte recoveredValue39 = recoveredValue5[recoveredValue27];
                  java.lang.Byte recoveredValue40 = java.lang.Byte.valueOf((byte)(recoveredValue39));
                  int recoveredValue41 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue40), (int)(6));
                  int recoveredValue42 = (recoveredValue38 | recoveredValue41);
                  int recoveredValue43 = recoveredValue11 + (1);
                  arg0[recoveredValue11] = recoveredValue42;
                  int recoveredValue44 = (int)(recoveredValue43);
                  int recoveredValue45 = (int)(recoveredValue43);
                  recoveredValue11 = recoveredValue44;
                  recoveredValue12 = recoveredValue45;
                  continue looprecoveredValue13;
               }
            }
         } else {
            double recoveredValue46 = (double)(recoveredValue7);
            double recoveredValue47 = (recoveredValue46 / 255.0D);
            double recoveredValue48 = (double)(arg1);
            double recoveredValue49 = (1.0D / recoveredValue48);
            double recoveredValue50 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(recoveredValue47), (double)(recoveredValue49));
            double recoveredValue51 = (255.0D * recoveredValue50);
            double recoveredValue52 = (recoveredValue51 + 0.5D);
            java.lang.Double recoveredValue53 = java.lang.Double.valueOf((double)(recoveredValue52));
            int recoveredValue54 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue53), (int)(14));
            int recoveredValue55 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(255), (int)(recoveredValue54));
            java.lang.Integer recoveredValue56 = java.lang.Integer.valueOf((int)(recoveredValue55));
            byte recoveredValue57 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue56), (int)(9));
            recoveredValue1[recoveredValue7] = recoveredValue57;
            double recoveredValue58 = (double)(recoveredValue7);
            double recoveredValue59 = (recoveredValue58 / 255.0D);
            double recoveredValue60 = (double)(arg2);
            double recoveredValue61 = (1.0D / recoveredValue60);
            double recoveredValue62 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(recoveredValue59), (double)(recoveredValue61));
            double recoveredValue63 = (255.0D * recoveredValue62);
            double recoveredValue64 = (recoveredValue63 + 0.5D);
            java.lang.Double recoveredValue65 = java.lang.Double.valueOf((double)(recoveredValue64));
            int recoveredValue66 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue65), (int)(14));
            int recoveredValue67 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(255), (int)(recoveredValue66));
            java.lang.Integer recoveredValue68 = java.lang.Integer.valueOf((int)(recoveredValue67));
            byte recoveredValue69 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue68), (int)(9));
            recoveredValue3[recoveredValue7] = recoveredValue69;
            double recoveredValue70 = (double)(recoveredValue7);
            double recoveredValue71 = (recoveredValue70 / 255.0D);
            double recoveredValue72 = (double)(arg3);
            double recoveredValue73 = (1.0D / recoveredValue72);
            double recoveredValue74 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(recoveredValue71), (double)(recoveredValue73));
            double recoveredValue75 = (255.0D * recoveredValue74);
            double recoveredValue76 = (recoveredValue75 + 0.5D);
            java.lang.Double recoveredValue77 = java.lang.Double.valueOf((double)(recoveredValue76));
            int recoveredValue78 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue77), (int)(14));
            int recoveredValue79 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(255), (int)(recoveredValue78));
            java.lang.Integer recoveredValue80 = java.lang.Integer.valueOf((int)(recoveredValue79));
            byte recoveredValue81 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue80), (int)(9));
            int recoveredValue82 = recoveredValue7 + (1);
            recoveredValue5[recoveredValue7] = recoveredValue81;
            int recoveredValue83 = (int)(recoveredValue82);
            int recoveredValue84 = (int)(recoveredValue82);
            recoveredValue7 = recoveredValue83;
            recoveredValue8 = recoveredValue84;
            continue looprecoveredValue9;
         }
      }
   }
}
