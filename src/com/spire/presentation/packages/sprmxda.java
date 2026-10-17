package com.spire.presentation.packages;

public final class sprmxda {
   public static boolean spr_u2553__u215F_/* $VF was: spr╓⅟ */(String s, boolean i, short[] ashort, RuntimeException[] aruntimeexception) {
      short short1 = 0;
      byte b0 = 1;
      boolean flag = false;
      aruntimeexception[ashort[0] = (short)0] = null;
      if (s == null) {
         if (!i) {
            boolean flag2 = false;
            aruntimeexception[0] = new sprkyja("s");
         }

         return false;
      } else {
         int j = s.length();
         int k;
         int l = k = 0;

         while (true) {
            if (l >= j) {
               l = k;
               break;
            }

            if (!sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(s.charAt(k))) {
               l = k;
               break;
            }

            l = ++k;
         }

         if (l == j) {
            if (!i) {
               aruntimeexception[0] = sprsvda.spr_u2533__u215F_/* $VF was: spr┳⅟ */();
            }

            return false;
         } else {
            char c0;
            if ((c0 = s.charAt(k)) == '+') {
               l = ++k;
            } else {
               if (c0 == '-') {
                  k++;
                  b0 = -1;
               }

               l = k;
            }

            for (; l < j; l = ++k) {
               if ((c0 = s.charAt(k)) >= '0' && c0 <= '9') {
                  byte b1 = (byte)(c0 - '0');
                  if (short1 > 3276) {
                     if (!i) {
                        aruntimeexception[0] = new sprskia(sprbco.spr_u2156__u201C_/* $VF was: spr⅖“ */("f2\\&UsY \u0010'_<\u0010?Q!W6"));
                     }

                     return false;
                  }

                  if (short1 == 3276) {
                     if ((b1 & 255) <= 7 || b0 != 1 && (b1 & 255) <= 8) {
                        boolean flag1;
                        if (b0 == -1) {
                           short1 = (short)(short1 * b0 * 10 - (b1 & 255));
                           flag1 = (boolean)i;
                        } else {
                           short1 = (short)(short1 * 10 + (b1 & 255));
                           flag1 = (boolean)i;
                        }

                        if (sprsvda.spr_u2242__u2122_/* $VF was: spr≂™ */(flag1, s, k + 1, aruntimeexception)) {
                           ashort[0] = short1;
                           return true;
                        }

                        if (!i) {
                           aruntimeexception[0] = new sprskia(sprbco.spr_u2156__u201C_/* $VF was: spr⅖“ */("f2\\&UsY \u0010'_<\u0010?Q!W6"));
                        }

                        return false;
                     }

                     if (!i) {
                        aruntimeexception[0] = new sprskia(sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("3u\ta\u00004\fgE`\n{Ex\u0004f\u0002q"));
                     }

                     return false;
                  }

                  short1 = (short)(short1 * 10 + (b1 & 255));
                  flag = true;
               } else if (!sprsvda.spr_u2242__u2122_/* $VF was: spr≂™ */((boolean)i, s, k, aruntimeexception)) {
                  return false;
               }
            }

            if (!flag) {
               if (!i) {
                  aruntimeexception[0] = sprsvda.spr_u2533__u215F_/* $VF was: spr┳⅟ */();
               }

               return false;
            } else {
               if (b0 == -1) {
                  ashort[0] = (short)(short1 * b0);
               } else {
                  ashort[0] = short1;
               }

               return true;
            }
         }
      }
   }

   public static boolean spr_u2042__u2122_/* $VF was: spr⁂™ */(String s, short[] ashort) {
      Object object = null;
      RuntimeException[] aruntimeexception1 = new RuntimeException[1];
      boolean flag1 = true;
      aruntimeexception1[0] = (RuntimeException)object;
      RuntimeException[] aruntimeexception = aruntimeexception1;
      boolean flag = !spr_u2553__u215F_/* $VF was: spr╓⅟ */(s, true, ashort, aruntimeexception);
      object = aruntimeexception[0];
      return flag ? (ashort[0] = 0) == 0 : true;
   }

   public static short spr_u215F__u2159_/* $VF was: spr⅟⅙ */(String s, int i) {
      return spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, i, null);
   }

   public static short spr_u251E__u2512_(java.lang.String arg0) {
      java.lang.Object recoveredValue0 = null;
      int recoveredValue1 = 0;
      short[] recoveredValue2 = new short[1];
      recoveredValue2[0] = (short)(recoveredValue1);
      short[] recoveredValue3 = recoveredValue2;
      java.lang.RuntimeException[] recoveredValue4 = new java.lang.RuntimeException[1];
      ((java.lang.Object[])(recoveredValue4))[0] = recoveredValue0;
      java.lang.RuntimeException[] recoveredValue5 = recoveredValue4;
      boolean recoveredValue6 = com.spire.presentation.packages.sprmxda.spr_u2553__u215F_((java.lang.String)(arg0), (boolean)(((0 & 1) != 0)), (short[])(recoveredValue3), (java.lang.RuntimeException[])(recoveredValue5));
      if ((recoveredValue6 ? 1 : 0) != 0) {
         int recoveredValue7 = 0;
         short recoveredValue8 = recoveredValue3[0];
         short recoveredValue9 = recoveredValue8;
         java.lang.RuntimeException recoveredValue10 = recoveredValue5[0];
         java.lang.RuntimeException recoveredValue11 = recoveredValue10;
         if (recoveredValue7 == 0) {
            return (short)(recoveredValue9);
         } else {
            throw recoveredValue11;
         }
      } else {
         int recoveredValue12 = 1;
         short recoveredValue13 = recoveredValue3[0];
         short recoveredValue14 = recoveredValue13;
         java.lang.RuntimeException recoveredValue15 = recoveredValue5[0];
         java.lang.RuntimeException recoveredValue16 = recoveredValue15;
         if (recoveredValue12 == 0) {
            return (short)(recoveredValue14);
         } else {
            throw recoveredValue16;
         }
      }
   }

   public static boolean spr_u3180__u215F_/* $VF was: sprㆀ⅟ */(String s, int i, sprcta sprcta, short[] ashort) {
      int j = 0;
      ashort[0] = 0;
      int[] aint1 = new int[1];
      boolean flag1 = true;
      aint1[0] = j;
      int[] aint = aint1;
      boolean flag = !sprsvda.spr_u232C__u215B_/* $VF was: spr⌬⅛ */(s, i, sprcta, aint);
      j = aint[0];
      if (flag) {
         return false;
      } else if (j <= 32767 && j >= -32768) {
         ashort[0] = (short)j;
         return true;
      } else {
         return false;
      }
   }

   public static short spr_u25A1__u215A_/* $VF was: spr□⅚ */(String s, int i, sprcta sprcta) {
      int j = sprsvda.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, i, sprcta);
      if ((i & 512) != 0) {
         if (j >= 0 && j <= 65535) {
            return (short)j;
         }
      } else if (j <= 32767 && j >= -32768) {
         return (short)j;
      }

      throw new sprskia(sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0004x\u0010qE`\n{Ex\u0004f\u0002qE{\u00174\u0011{\n4\u0016y\u0004x\t:"));
   }

   public static short spr_u258C__u215A_/* $VF was: spr▌⅚ */(String s, sprcta sprcta) {
      return spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 7, sprcta);
   }
}
