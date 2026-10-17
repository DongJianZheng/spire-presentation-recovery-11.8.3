package com.spire.presentation.packages;

import java.awt.Point;
import java.awt.Rectangle;

public class sprffea {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 3;
      int l1 = 4 << 3 ^ 3;
      int i2 = 5 << 3 ^ 4;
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

   public static int[] spr_u251F__u2013__uFEFF__u2014_/* $VF was: spr┟–﻿— */(
      Rectangle rectangle, Point point, int i, int j, int k, int l, int i1, int j1, int k1, int l1, int i2, int j2, int k2, int l2
   ) {
      int[] aint1 = new int[6];
      boolean flag = true;
      int[] aint = aint1;
      spr_u2587__u2013__uFEFF__u2014_/* $VF was: spr▇–﻿— */(rectangle.x, rectangle.width, point.x, i, k, i1, k1, i2, k2, aint, 0);
      spr_u2587__u2013__uFEFF__u2014_/* $VF was: spr▇–﻿— */(rectangle.y, rectangle.height, point.y, j, l, j1, l1, j2, l2, aint, 1);
      return aint1;
   }

   private static void spr_u2587__u2013__uFEFF__u2014_(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int[] arg9, int arg10) {
      int recoveredValue0 = 0;
      int recoveredValue1 = -1;
      int recoveredValue2 = -1;
      int recoveredValue3 = -1;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue0);
      int recoveredValue6 = (int)(recoveredValue1);
      int recoveredValue7 = (int)(recoveredValue2);
      int recoveredValue8 = (int)(recoveredValue3);
      int recoveredValue9 = (int)(recoveredValue4);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         if (recoveredValue10 >= arg7) {
            arg9[arg10] = recoveredValue6;
            if (recoveredValue5 != 0) {
               int recoveredValue12 = (arg10 + 2);
               int recoveredValue13 = (recoveredValue8 - recoveredValue6);
               int recoveredValue14 = (recoveredValue13 + 1);
               arg9[recoveredValue12] = recoveredValue14;
               int recoveredValue15 = (arg10 + 4);
               int recoveredValue16 = (recoveredValue7 - recoveredValue6);
               int recoveredValue17 = java.lang.Math.max((int)(recoveredValue16), (int)(1));
               arg9[recoveredValue15] = recoveredValue17;
               return;
            } else {
               int recoveredValue18 = (arg10 + 2);
               arg9[recoveredValue18] = 0;
               int recoveredValue19 = (arg10 + 4);
               int recoveredValue20 = (recoveredValue7 - recoveredValue6);
               int recoveredValue21 = java.lang.Math.max((int)(recoveredValue20), (int)(1));
               arg9[recoveredValue19] = recoveredValue21;
               return;
            }
         } else {
            int recoveredValue22 = (recoveredValue9 * arg8);
            int recoveredValue23 = (arg6 + recoveredValue22);
            int recoveredValue24 = recoveredValue23;
            if (recoveredValue23 >= arg0) {
               int recoveredValue25 = (recoveredValue24 - arg0);
               int recoveredValue26 = (recoveredValue25 % arg5);
               if (recoveredValue26 == 0) {
                  int recoveredValue27 = (arg0 + arg1);
                  if (recoveredValue24 < recoveredValue27) {
                     int recoveredValue28 = (recoveredValue24 - arg0);
                     int recoveredValue29 = (recoveredValue28 / arg5);
                     int recoveredValue30 = (arg2 + recoveredValue29);
                     int recoveredValue31 = recoveredValue30;
                     if (recoveredValue30 >= arg3) {
                        if (recoveredValue31 <= arg4) {
                           if (recoveredValue5 != 0) {
                              if (recoveredValue7 != -1) {
                                 int recoveredValue32 = recoveredValue31;
                                 int recoveredValue33 = recoveredValue9 + (1);
                                 int recoveredValue34 = (int)(recoveredValue5);
                                 int recoveredValue35 = (int)(recoveredValue6);
                                 int recoveredValue36 = (int)(recoveredValue7);
                                 int recoveredValue37 = (int)(recoveredValue32);
                                 int recoveredValue38 = (int)(recoveredValue33);
                                 int recoveredValue39 = (int)(recoveredValue33);
                                 recoveredValue5 = recoveredValue34;
                                 recoveredValue6 = recoveredValue35;
                                 recoveredValue7 = recoveredValue36;
                                 recoveredValue8 = recoveredValue37;
                                 recoveredValue9 = recoveredValue38;
                                 recoveredValue10 = recoveredValue39;
                                 continue looprecoveredValue11;
                              } else {
                                 int recoveredValue40 = recoveredValue31;
                                 int recoveredValue41 = recoveredValue31;
                                 int recoveredValue42 = recoveredValue9 + (1);
                                 int recoveredValue43 = (int)(recoveredValue5);
                                 int recoveredValue44 = (int)(recoveredValue6);
                                 int recoveredValue45 = (int)(recoveredValue40);
                                 int recoveredValue46 = (int)(recoveredValue41);
                                 int recoveredValue47 = (int)(recoveredValue42);
                                 int recoveredValue48 = (int)(recoveredValue42);
                                 recoveredValue5 = recoveredValue43;
                                 recoveredValue6 = recoveredValue44;
                                 recoveredValue7 = recoveredValue45;
                                 recoveredValue8 = recoveredValue46;
                                 recoveredValue9 = recoveredValue47;
                                 recoveredValue10 = recoveredValue48;
                                 continue looprecoveredValue11;
                              }
                           } else {
                              int recoveredValue49 = recoveredValue31;
                              int recoveredValue50 = 1;
                              int recoveredValue51 = recoveredValue31;
                              int recoveredValue52 = recoveredValue9 + (1);
                              int recoveredValue53 = (int)(recoveredValue50);
                              int recoveredValue54 = (int)(recoveredValue49);
                              int recoveredValue55 = (int)(recoveredValue7);
                              int recoveredValue56 = (int)(recoveredValue51);
                              int recoveredValue57 = (int)(recoveredValue52);
                              int recoveredValue58 = (int)(recoveredValue52);
                              recoveredValue5 = recoveredValue53;
                              recoveredValue6 = recoveredValue54;
                              recoveredValue7 = recoveredValue55;
                              recoveredValue8 = recoveredValue56;
                              recoveredValue9 = recoveredValue57;
                              recoveredValue10 = recoveredValue58;
                              continue looprecoveredValue11;
                           }
                        } else {
                           arg9[arg10] = recoveredValue6;
                           if (recoveredValue5 != 0) {
                              int recoveredValue59 = (arg10 + 2);
                              int recoveredValue60 = (recoveredValue8 - recoveredValue6);
                              int recoveredValue61 = (recoveredValue60 + 1);
                              arg9[recoveredValue59] = recoveredValue61;
                              int recoveredValue62 = (arg10 + 4);
                              int recoveredValue63 = (recoveredValue7 - recoveredValue6);
                              int recoveredValue64 = java.lang.Math.max((int)(recoveredValue63), (int)(1));
                              arg9[recoveredValue62] = recoveredValue64;
                              return;
                           } else {
                              int recoveredValue65 = (arg10 + 2);
                              arg9[recoveredValue65] = 0;
                              int recoveredValue66 = (arg10 + 4);
                              int recoveredValue67 = (recoveredValue7 - recoveredValue6);
                              int recoveredValue68 = java.lang.Math.max((int)(recoveredValue67), (int)(1));
                              arg9[recoveredValue66] = recoveredValue68;
                              return;
                           }
                        }
                     } else {
                        int recoveredValue69 = recoveredValue9 + (1);
                        int recoveredValue70 = (int)(recoveredValue5);
                        int recoveredValue71 = (int)(recoveredValue6);
                        int recoveredValue72 = (int)(recoveredValue7);
                        int recoveredValue73 = (int)(recoveredValue8);
                        int recoveredValue74 = (int)(recoveredValue69);
                        int recoveredValue75 = (int)(recoveredValue69);
                        recoveredValue5 = recoveredValue70;
                        recoveredValue6 = recoveredValue71;
                        recoveredValue7 = recoveredValue72;
                        recoveredValue8 = recoveredValue73;
                        recoveredValue9 = recoveredValue74;
                        recoveredValue10 = recoveredValue75;
                        continue looprecoveredValue11;
                     }
                  } else {
                     arg9[arg10] = recoveredValue6;
                     if (recoveredValue5 != 0) {
                        int recoveredValue76 = (arg10 + 2);
                        int recoveredValue77 = (recoveredValue8 - recoveredValue6);
                        int recoveredValue78 = (recoveredValue77 + 1);
                        arg9[recoveredValue76] = recoveredValue78;
                        int recoveredValue79 = (arg10 + 4);
                        int recoveredValue80 = (recoveredValue7 - recoveredValue6);
                        int recoveredValue81 = java.lang.Math.max((int)(recoveredValue80), (int)(1));
                        arg9[recoveredValue79] = recoveredValue81;
                        return;
                     } else {
                        int recoveredValue82 = (arg10 + 2);
                        arg9[recoveredValue82] = 0;
                        int recoveredValue83 = (arg10 + 4);
                        int recoveredValue84 = (recoveredValue7 - recoveredValue6);
                        int recoveredValue85 = java.lang.Math.max((int)(recoveredValue84), (int)(1));
                        arg9[recoveredValue83] = recoveredValue85;
                        return;
                     }
                  }
               } else {
                  int recoveredValue86 = recoveredValue9 + (1);
                  int recoveredValue87 = (int)(recoveredValue5);
                  int recoveredValue88 = (int)(recoveredValue6);
                  int recoveredValue89 = (int)(recoveredValue7);
                  int recoveredValue90 = (int)(recoveredValue8);
                  int recoveredValue91 = (int)(recoveredValue86);
                  int recoveredValue92 = (int)(recoveredValue86);
                  recoveredValue5 = recoveredValue87;
                  recoveredValue6 = recoveredValue88;
                  recoveredValue7 = recoveredValue89;
                  recoveredValue8 = recoveredValue90;
                  recoveredValue9 = recoveredValue91;
                  recoveredValue10 = recoveredValue92;
                  continue looprecoveredValue11;
               }
            } else {
               int recoveredValue93 = recoveredValue9 + (1);
               int recoveredValue94 = (int)(recoveredValue5);
               int recoveredValue95 = (int)(recoveredValue6);
               int recoveredValue96 = (int)(recoveredValue7);
               int recoveredValue97 = (int)(recoveredValue8);
               int recoveredValue98 = (int)(recoveredValue93);
               int recoveredValue99 = (int)(recoveredValue93);
               recoveredValue5 = recoveredValue94;
               recoveredValue6 = recoveredValue95;
               recoveredValue7 = recoveredValue96;
               recoveredValue8 = recoveredValue97;
               recoveredValue9 = recoveredValue98;
               recoveredValue10 = recoveredValue99;
               continue looprecoveredValue11;
            }
         }
      }
   }
}
