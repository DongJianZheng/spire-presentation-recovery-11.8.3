package com.spire.presentation.packages;

public final class sprgvda {
   @sprwqa(spr_u2022__u201C_ = false)
   public static boolean spr_u232E__u215F_/* $VF was: spr⌮⅟ */(String s, int i, sprcta sprcta, byte[] abyte) {
      int j = 0;
      abyte[0] = 0;
      int[] aint1 = new int[1];
      boolean flag1 = true;
      aint1[0] = j;
      int[] aint = aint1;
      boolean flag = !sprsvda.spr_u232C__u215B_/* $VF was: spr⌬⅛ */(s, i, sprcta, aint);
      j = aint[0];
      if (flag) {
         return false;
      } else if (j <= 127 && j >= -128) {
         abyte[0] = (byte)j;
         return true;
      } else {
         return false;
      }
   }

   public static byte spr_u25A1__u215A_/* $VF was: spr□⅚ */(String s, int i, sprcta sprcta) {
      int j = sprsvda.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, i, sprcta);
      if ((i & 512) != 0) {
         if (j >= 0 && j <= 255) {
            return (byte)j;
         }
      } else if (j <= 127 && j >= -128) {
         return (byte)j;
      }

      throw new sprskia(sprgpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("1m\u000by\u0002,\u0013c\b,\u000bm\u0015k\u0002,\b~Gx\bcG\u007f\nm\u000b`I"));
   }

   @sprwqa(spr_u2022__u201C_ = false)
   public static boolean spr_u2582__u215E_/* $VF was: spr▂⅞ */(String s, byte[] abyte) {
      Object object = null;
      RuntimeException[] aruntimeexception1 = new RuntimeException[1];
      boolean flag1 = true;
      aruntimeexception1[0] = (RuntimeException)object;
      RuntimeException[] aruntimeexception = aruntimeexception1;
      boolean flag = !spr_u222B__u215F_/* $VF was: spr∫⅟ */(s, true, abyte, aruntimeexception);
      object = aruntimeexception[0];
      return flag ? (abyte[0] = 0) == 0 : true;
   }

   public static byte spr_u215F__u2159_/* $VF was: spr⅟⅙ */(String s, int i) {
      return spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, i, null);
   }

   @sprwqa(spr_u2022__u201C_ = false)
   public static byte spr_u251E__u2512_(java.lang.String arg0) {
      java.lang.Object recoveredValue0 = null;
      int recoveredValue1 = 0;
      byte[] recoveredValue2 = new byte[1];
      recoveredValue2[0] = (byte)(recoveredValue1);
      byte[] recoveredValue3 = recoveredValue2;
      java.lang.RuntimeException[] recoveredValue4 = new java.lang.RuntimeException[1];
      ((java.lang.Object[])(recoveredValue4))[0] = recoveredValue0;
      java.lang.RuntimeException[] recoveredValue5 = recoveredValue4;
      boolean recoveredValue6 = com.spire.presentation.packages.sprgvda.spr_u222B__u215F_((java.lang.String)(arg0), (boolean)(((0 & 1) != 0)), (byte[])(recoveredValue3), (java.lang.RuntimeException[])(recoveredValue5));
      if ((recoveredValue6 ? 1 : 0) != 0) {
         int recoveredValue7 = 0;
         byte recoveredValue8 = recoveredValue3[0];
         byte recoveredValue9 = recoveredValue8;
         java.lang.RuntimeException recoveredValue10 = recoveredValue5[0];
         java.lang.RuntimeException recoveredValue11 = recoveredValue10;
         if (recoveredValue7 == 0) {
            return (byte)(recoveredValue9);
         } else {
            throw recoveredValue11;
         }
      } else {
         int recoveredValue12 = 1;
         byte recoveredValue13 = recoveredValue3[0];
         byte recoveredValue14 = recoveredValue13;
         java.lang.RuntimeException recoveredValue15 = recoveredValue5[0];
         java.lang.RuntimeException recoveredValue16 = recoveredValue15;
         if (recoveredValue12 == 0) {
            return (byte)(recoveredValue14);
         } else {
            throw recoveredValue16;
         }
      }
   }

   public static byte spr_u258C__u215A_/* $VF was: spr▌⅚ */(String s, sprcta sprcta) {
      return spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 7, sprcta);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 4;
      int l1 = 3 << 3 ^ 2 ^ 5;
      int i2 = (3 ^ 5) << 4 ^ 3 << 1;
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

   public static boolean spr_u222B__u215F_/* $VF was: spr∫⅟ */(String s, boolean i, byte[] abyte, RuntimeException[] aruntimeexception) {
      int j = 0;
      boolean flag = false;
      boolean flag1 = false;
      aruntimeexception[abyte[0] = (byte)0] = null;
      if (s == null) {
         if (!i) {
            boolean flag2 = false;
            aruntimeexception[0] = new sprkyja("s");
         }

         return false;
      } else {
         int k = s.length();
         int l;
         int l1 = l = 0;

         while (true) {
            if (l1 >= k) {
               l1 = l;
               break;
            }

            if (!sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(s.charAt(l))) {
               l1 = l;
               break;
            }

            l1 = ++l;
         }

         if (l1 == k) {
            if (!i) {
               aruntimeexception[0] = sprsvda.spr_u2533__u215F_/* $VF was: spr┳⅟ */();
            }

            return false;
         } else {
            char c0;
            if ((c0 = s.charAt(l)) == '+') {
               l1 = ++l;
            } else {
               if (c0 == '-') {
                  l++;
                  flag = true;
               }

               l1 = l;
            }

            while (l1 < k) {
               if ((c0 = s.charAt(l)) < '0' || c0 > '9') {
                  if (!sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(c0)) {
                     if (!i) {
                        aruntimeexception[0] = sprsvda.spr_u2533__u215F_/* $VF was: spr┳⅟ */();
                     }

                     return false;
                  }

                  for (int k1 = ++l; k1 < k; k1 = ++l) {
                     if (!sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(s.charAt(l))) {
                        if (!i) {
                           aruntimeexception[0] = sprsvda.spr_u2533__u215F_/* $VF was: spr┳⅟ */();
                        }

                        return false;
                     }
                  }
                  break;
               }

               if (i) {
                  int i1;
                  if ((i1 = j * 10 - (c0 - '0')) < -128) {
                     return false;
                  }

                  j = (byte)i1;
               } else {
                  long j1;
                  if ((j1 = j * 10L - (c0 - '0')) > 127L || j1 < -128L) {
                     throw new sprskia();
                  }

                  j = (int)j1;
               }

               flag1 = true;
               l1 = ++l;
            }

            if (!flag1) {
               if (!i) {
                  aruntimeexception[0] = sprsvda.spr_u2533__u215F_/* $VF was: spr┳⅟ */();
               }

               return false;
            } else {
               j = flag ? j : -j;
               if (j >= -128 && j <= 127) {
                  abyte[0] = (byte)j;
                  return true;
               }

               if (!i) {
                  aruntimeexception[0] = new sprskia();
               }

               return false;
            }
         }
      }
   }
}
