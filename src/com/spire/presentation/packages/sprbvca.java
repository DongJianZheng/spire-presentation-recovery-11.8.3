package com.spire.presentation.packages;

public final class sprbvca {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 1;
      int l1 = 5 << 3 ^ 2 ^ 5;
      int i2 = (3 ^ 5) << 3;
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

   public static boolean spr_u2533__u2159_(byte[] arg0, byte[] arg1) {
      if (((java.lang.Object)(arg0)) != ((java.lang.Object)(arg1))) {
         if (arg0 == null) {
            return ((0 & 1) != 0);
         } else {
            if (arg1 != null) {
               boolean recoveredValue0 = com.spire.presentation.packages.sprbvca.spr_u25A0__u2158_((byte[])(arg0), (byte[])(arg1));
               return recoveredValue0;
            } else {
               return ((0 & 1) != 0);
            }
         }
      } else {
         return ((1 & 1) != 0);
      }
   }

   public static boolean spr_u233C__u2021_/* $VF was: spr⌼‡ */(byte[] abyte, byte[] abyte1) {
      int i;
      if ((i = abyte.length) != abyte1.length) {
         return false;
      }

      int j = 0;

      for (int k = i; k != 0; k = i) {
         j |= spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[--i], 6) ^ spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte1[i], 6);
      }

      return j == 0;
   }

   public static String spr_u2582__u2159_/* $VF was: spr▂⅙ */(Object[] aobject) {
      sprghha sprghha = new sprghha(91);
      if (aobject.length > 0) {
         sprghha.spr_u2526__u21C7__uFEFF__u2014_/* $VF was: spr┦⇇﻿— */(aobject[0]);
         int i = 1;

         for (int j = i; j < aobject.length; j = i) {
            sprghha.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprzmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nm")).spr_u2526__u21C7__uFEFF__u2014_/* $VF was: spr┦⇇﻿— */(aobject[i++]);
         }
      }

      sprghha.spr_u257D__u2523_/* $VF was: spr╽┣ */(']');
      return sprghha.toString();
   }

   public static int[] spr_u25A8__u2159_/* $VF was: spr▨⅙ */(int[] aint) {
      return aint == null ? null : (int[])aint.clone();
   }

   public static boolean spr_u250D__u2021_(boolean[] arg0, boolean[] arg1) {
      if (((java.lang.Object)(arg0)) != ((java.lang.Object)(arg1))) {
         if (arg0 == null) {
            return ((0 & 1) != 0);
         } else {
            if (arg1 != null) {
               boolean recoveredValue0 = com.spire.presentation.packages.sprbvca.spr_u215C__u2158_((boolean[])(arg0), (boolean[])(arg1));
               return recoveredValue0;
            } else {
               return ((0 & 1) != 0);
            }
         }
      } else {
         return ((1 & 1) != 0);
      }
   }

   public static boolean spr_u2242__u2021_(char[] arg0, char[] arg1) {
      if (((java.lang.Object)(arg0)) != ((java.lang.Object)(arg1))) {
         if (arg0 == null) {
            return ((0 & 1) != 0);
         } else {
            if (arg1 != null) {
               boolean recoveredValue0 = com.spire.presentation.packages.sprbvca.spr_u2545__u2159_((char[])(arg0), (char[])(arg1));
               return recoveredValue0;
            } else {
               return ((0 & 1) != 0);
            }
         }
      } else {
         return ((1 & 1) != 0);
      }
   }

   @Deprecated
   public static boolean spr_u21AE__u2159_/* $VF was: spr↮⅙ */(byte[] abyte, byte[] abyte1) {
      return spr_u2533__u2159_/* $VF was: spr┳⅙ */(abyte, abyte1);
   }

   public static byte[] spr_u2535__u2158_/* $VF was: spr┵⅘ */(byte[] abyte) {
      return abyte == null ? null : (byte[])abyte.clone();
   }

   public static int spr_u06E9__u2021_/* $VF was: spr۩‡ */(byte[] abyte) {
      if (abyte == null) {
         return 0;
      }

      int i;
      int j = (i = abyte.length) + 1;

      while (--i >= 0) {
         int k;
         j = (k = j * 257) ^ spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[i], 6);
      }

      return j;
   }

   public static boolean spr_u2447__u201D_(int[] arg0, int[] arg1) {
      if (((java.lang.Object)(arg0)) != ((java.lang.Object)(arg1))) {
         if (arg0 == null) {
            return ((0 & 1) != 0);
         } else {
            if (arg1 != null) {
               boolean recoveredValue0 = com.spire.presentation.packages.sprbvca.spr_u21C7__u2159_((int[])(arg0), (int[])(arg1));
               return recoveredValue0;
            } else {
               return ((0 & 1) != 0);
            }
         }
      } else {
         return ((1 & 1) != 0);
      }
   }

   private static boolean spr_u215C__u2158_(boolean[] arg0, boolean[] arg1) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = arg1.length;
      if (recoveredValue0 == recoveredValue2) {
         int recoveredValue3 = (int)(recoveredValue1);
         looprecoveredValue4: while (true) {
            if (recoveredValue3 == 0) {
               return ((1 & 1) != 0);
            } else {
               int recoveredValue5 = recoveredValue3 + (-1);
               boolean recoveredValue6 = arg0[recoveredValue5];
               boolean recoveredValue7 = arg1[recoveredValue5];
               if ((recoveredValue6 ? 1 : 0) == (recoveredValue7 ? 1 : 0)) {
                  int recoveredValue8 = (int)(recoveredValue5);
                  recoveredValue3 = recoveredValue8;
                  continue looprecoveredValue4;
               } else {
                  return ((0 & 1) != 0);
               }
            }
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   private static boolean spr_u2545__u2159_(char[] arg0, char[] arg1) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = arg1.length;
      if (recoveredValue0 == recoveredValue2) {
         int recoveredValue3 = (int)(recoveredValue1);
         looprecoveredValue4: while (true) {
            if (recoveredValue3 == 0) {
               return ((1 & 1) != 0);
            } else {
               int recoveredValue5 = recoveredValue3 + (-1);
               char recoveredValue6 = arg0[recoveredValue5];
               char recoveredValue7 = arg1[recoveredValue5];
               if (recoveredValue6 == recoveredValue7) {
                  int recoveredValue8 = (int)(recoveredValue5);
                  recoveredValue3 = recoveredValue8;
                  continue looprecoveredValue4;
               } else {
                  return ((0 & 1) != 0);
               }
            }
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   private static boolean spr_u25A0__u2158_(byte[] arg0, byte[] arg1) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = arg1.length;
      if (recoveredValue0 == recoveredValue2) {
         int recoveredValue3 = (int)(recoveredValue1);
         looprecoveredValue4: while (true) {
            if (recoveredValue3 == 0) {
               return ((1 & 1) != 0);
            } else {
               int recoveredValue5 = recoveredValue3 + (-1);
               byte recoveredValue6 = arg0[recoveredValue5];
               java.lang.Byte recoveredValue7 = java.lang.Byte.valueOf((byte)(recoveredValue6));
               int recoveredValue8 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue7), (int)(6));
               byte recoveredValue9 = arg1[recoveredValue5];
               java.lang.Byte recoveredValue10 = java.lang.Byte.valueOf((byte)(recoveredValue9));
               int recoveredValue11 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue10), (int)(6));
               if (recoveredValue8 == recoveredValue11) {
                  int recoveredValue12 = (int)(recoveredValue5);
                  recoveredValue3 = recoveredValue12;
                  continue looprecoveredValue4;
               } else {
                  return ((0 & 1) != 0);
               }
            }
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   private static boolean spr_u21C7__u2159_(int[] arg0, int[] arg1) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = arg1.length;
      if (recoveredValue0 == recoveredValue2) {
         int recoveredValue3 = (int)(recoveredValue1);
         looprecoveredValue4: while (true) {
            if (recoveredValue3 == 0) {
               return ((1 & 1) != 0);
            } else {
               int recoveredValue5 = recoveredValue3 + (-1);
               int recoveredValue6 = arg0[recoveredValue5];
               int recoveredValue7 = arg1[recoveredValue5];
               if (recoveredValue6 == recoveredValue7) {
                  int recoveredValue8 = (int)(recoveredValue5);
                  recoveredValue3 = recoveredValue8;
                  continue looprecoveredValue4;
               } else {
                  return ((0 & 1) != 0);
               }
            }
         }
      } else {
         return ((0 & 1) != 0);
      }
   }
}
