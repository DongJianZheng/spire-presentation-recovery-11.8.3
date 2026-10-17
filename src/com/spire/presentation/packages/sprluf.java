package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprluf {
   public static short[][] spr_u2328__u2243_/* $VF was: spr⌨≃ */(short[][] ashort) {
      short[][] ashort3 = new short[ashort.length][];
      boolean flag = true;
      short[][] ashort1 = ashort3;

      int i;
      for (int j = i = 0; j < ashort.length; j = i) {
         int k = i;
         short[] ashort2 = sproze.spr_u2449__u2021_/* $VF was: spr⑉‡ */(ashort[i]);
         i++;
         ashort1[k] = ashort2;
      }

      return ashort1;
   }

   public static boolean spr_u2531__u2046_/* $VF was: spr┱⁆ */(short[] ashort, short[] ashort1) {
      if (ashort.length != ashort1.length) {
         return false;
      }

      boolean flag = true;

      int i;
      for (int j = i = ashort.length - 1; j >= 0; j = i) {
         boolean flag1 = flag & ashort[i] == ashort1[i];
         i--;
         flag = flag1;
      }

      return flag;
   }

   public static byte[] spr_uFEFF__u2014__u2243_/* $VF was: spr﻿—≃ */(short[][] ashort) {
      int i = ashort.length;
      int j = ashort[0].length;
      byte[] abyte1 = new byte[i * j];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int k;
      int l;
      for (int i1 = k = 0; i1 < j; i1 = ++k) {
         for (int j1 = l = 0; j1 < i; j1 = l) {
            int k1 = k * i + l;
            b0 = (byte)ashort[l][k];
            l++;
            abyte[k1] = b0;
         }
      }

      return abyte;
   }

   public static short[][][] spr_u232D__u2243_/* $VF was: spr⌭≃ */(short[][][] ashort) {
      short[][][] ashort1 = new short[ashort.length][ashort[0].length][];

      int i;
      int j;
      for (int l = i = 0; l < ashort.length; l = ++i) {
         for (int k = j = 0; k < ashort[0].length; k = j) {
            short[][] ashort2 = ashort1[i];
            short[][] ashort4 = ashort[i];
            int i1 = j;
            short[] ashort3 = sproze.spr_u2449__u2021_/* $VF was: spr⑉‡ */(ashort4[j]);
            j++;
            ashort2[i1] = ashort3;
         }
      }

      return ashort1;
   }

   public static int spr_u233C__u2242_/* $VF was: spr⌼≂ */(short[][][] ashort, byte[] abyte, int i, boolean j) {
      int k = ashort.length;
      int l = ashort[0].length;
      int i1 = ashort[0][0].length;
      int j1 = 0;

      int k1;
      int l1;
      for (int l2 = k1 = 0; l2 < l; l2 = ++k1) {
         int i2;
         for (int j2 = l1 = 0; j2 < i1; j2 = ++l1) {
            for (int k2 = i2 = 0; k2 < k; k2 = ++i2) {
               if (!j || k1 <= l1) {
                  short[] ashort1 = ashort[i2][k1];
                  int i3 = i + j1;
                  j1++;
                  ashort1[l1] = (short)(abyte[i3] & 0xFF);
               }
            }
         }
      }

      return j1;
   }

   public static byte[] spr_u2506__u2243_/* $VF was: spr┆≃ */(short[][][] ashort, boolean i) {
      int j = ashort.length;
      int k = ashort[0].length;
      int l = ashort[0][0].length;
      int i1;
      byte[] abyte1 = new byte[i ? (i1 = j * (k * (k + 1) / 2)) : j * k * l];
      byte b0 = 1;
      byte[] abyte = abyte1;
      int j1 = 0;

      int k1;
      int l1;
      for (int j2 = k1 = 0; j2 < k; j2 = ++k1) {
         int i2;
         for (int k2 = l1 = 0; k2 < l; k2 = ++l1) {
            for (int l2 = i2 = 0; l2 < j; l2 = ++i2) {
               if (!i || k1 <= l1) {
                  int i3 = j1;
                  b0 = (byte)ashort[i2][k1][l1];
                  j1++;
                  abyte[i3] = b0;
               }
            }
         }
      }

      return abyte;
   }

   public static byte[] spr_u2588__u2242_/* $VF was: spr█≂ */(sprgf sprgf, byte[] abyte, int i) {
      int j = sprgf.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      sprgf.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      byte[] abyte4 = new byte[j];
      boolean flag1 = true;
      byte[] abyte2 = abyte4;
      sprgf.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
      if (i == j) {
         return abyte2;
      }

      if (i < j) {
         return sproze.spr_u2023__u201D_/* $VF was: spr‣” */(abyte2, i);
      }

      byte[] abyte1 = sproze.spr_u2023__u201D_/* $VF was: spr‣” */(abyte2, j);

      int k;
      for (int i1 = k = i - j; i1 >= j; i1 = k) {
         sprgf.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, j);
         byte[] abyte5 = new byte[j];
         boolean flag2 = true;
         abyte2 = abyte5;
         sprgf.spr_u257E_/* $VF was: spr╾ */(abyte5, 0);
         abyte1 = sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte1, abyte2);
         k -= j;
      }

      if (k > 0) {
         sprgf.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, j);
         byte[] abyte3 = new byte[j];
         boolean flag = true;
         abyte2 = abyte3;
         sprgf.spr_u257E_/* $VF was: spr╾ */(abyte3, 0);
         int l = abyte1.length;
         abyte1 = sproze.spr_u2023__u201D_/* $VF was: spr‣” */(abyte1, l + k);
         System.arraycopy(abyte2, 0, abyte1, l, k);
      }

      return abyte1;
   }

   public static short[][][] spr_u25A1__u2242_(java.security.SecureRandom arg0, int arg1, int arg2, int arg3, boolean arg4) {
      if ((arg4 ? 1 : 0) == 0) {
         int recoveredValue0 = (arg1 * arg2);
         int recoveredValue1 = (recoveredValue0 * arg3);
         int recoveredValue2 = recoveredValue1;
         byte[] recoveredValue3 = new byte[recoveredValue1];
         byte[] recoveredValue4 = recoveredValue3;
         ((java.security.SecureRandom)(arg0)).nextBytes((byte[])(recoveredValue4));
         int recoveredValue5 = 0;
         short[][][] recoveredValue6 = new short[arg1][arg2][arg3];
         short[][][] recoveredValue7 = recoveredValue6;
         int recoveredValue8 = 0;
         int recoveredValue9 = (int)(recoveredValue5);
         int recoveredValue10 = (int)(recoveredValue8);
         int recoveredValue11 = (int)(0);
         looprecoveredValue12: while (true) {
            if (recoveredValue11 >= arg2) {
               return (short[][][])(recoveredValue7);
            } else {
               int recoveredValue13 = 0;
               int recoveredValue14 = (int)(recoveredValue9);
               int recoveredValue15 = (int)(recoveredValue13);
               int recoveredValue16 = (int)(0);
               looprecoveredValue17: while (true) {
                  if (recoveredValue16 >= arg3) {
                     int recoveredValue18 = recoveredValue10 + (1);
                     int recoveredValue19 = (int)(recoveredValue14);
                     int recoveredValue20 = (int)(recoveredValue18);
                     int recoveredValue21 = (int)(recoveredValue18);
                     recoveredValue9 = recoveredValue19;
                     recoveredValue10 = recoveredValue20;
                     recoveredValue11 = recoveredValue21;
                     continue looprecoveredValue12;
                  } else {
                     int recoveredValue22 = 0;
                     int recoveredValue23 = (int)(recoveredValue14);
                     int recoveredValue24 = (int)(recoveredValue22);
                     int recoveredValue25 = (int)(0);
                     looprecoveredValue26: while (true) {
                        if (recoveredValue25 >= arg1) {
                           int recoveredValue27 = recoveredValue15 + (1);
                           int recoveredValue28 = (int)(recoveredValue23);
                           int recoveredValue29 = (int)(recoveredValue27);
                           int recoveredValue30 = (int)(recoveredValue27);
                           recoveredValue14 = recoveredValue28;
                           recoveredValue15 = recoveredValue29;
                           recoveredValue16 = recoveredValue30;
                           continue looprecoveredValue17;
                        } else {
                           if ((arg4 ? 1 : 0) == 0) {
                              short[][] recoveredValue31 = recoveredValue7[recoveredValue24];
                              short[] recoveredValue32 = recoveredValue31[recoveredValue10];
                              byte recoveredValue33 = recoveredValue4[recoveredValue23];
                              int recoveredValue34 = (recoveredValue33 & 255);
                              int recoveredValue35 = recoveredValue23 + (1);
                              short recoveredValue36 = (short)(recoveredValue34);
                              recoveredValue32[recoveredValue15] = recoveredValue36;
                              int recoveredValue37 = recoveredValue24 + (1);
                              int recoveredValue38 = (int)(recoveredValue35);
                              int recoveredValue39 = (int)(recoveredValue37);
                              int recoveredValue40 = (int)(recoveredValue37);
                              recoveredValue23 = recoveredValue38;
                              recoveredValue24 = recoveredValue39;
                              recoveredValue25 = recoveredValue40;
                              continue looprecoveredValue26;
                           } else {
                              if (recoveredValue10 <= recoveredValue15) {
                                 short[][] recoveredValue41 = recoveredValue7[recoveredValue24];
                                 short[] recoveredValue42 = recoveredValue41[recoveredValue10];
                                 byte recoveredValue43 = recoveredValue4[recoveredValue23];
                                 int recoveredValue44 = (recoveredValue43 & 255);
                                 int recoveredValue45 = recoveredValue23 + (1);
                                 short recoveredValue46 = (short)(recoveredValue44);
                                 recoveredValue42[recoveredValue15] = recoveredValue46;
                                 int recoveredValue47 = recoveredValue24 + (1);
                                 int recoveredValue48 = (int)(recoveredValue45);
                                 int recoveredValue49 = (int)(recoveredValue47);
                                 int recoveredValue50 = (int)(recoveredValue47);
                                 recoveredValue23 = recoveredValue48;
                                 recoveredValue24 = recoveredValue49;
                                 recoveredValue25 = recoveredValue50;
                                 continue looprecoveredValue26;
                              } else {
                                 int recoveredValue51 = recoveredValue24 + (1);
                                 int recoveredValue52 = (int)(recoveredValue23);
                                 int recoveredValue53 = (int)(recoveredValue51);
                                 int recoveredValue54 = (int)(recoveredValue51);
                                 recoveredValue23 = recoveredValue52;
                                 recoveredValue24 = recoveredValue53;
                                 recoveredValue25 = recoveredValue54;
                                 continue looprecoveredValue26;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         int recoveredValue55 = (arg2 + 1);
         int recoveredValue56 = (arg2 * recoveredValue55);
         int recoveredValue57 = (recoveredValue56 / 2);
         int recoveredValue58 = (arg1 * recoveredValue57);
         int recoveredValue59 = recoveredValue58;
         byte[] recoveredValue60 = new byte[recoveredValue58];
         byte[] recoveredValue61 = recoveredValue60;
         ((java.security.SecureRandom)(arg0)).nextBytes((byte[])(recoveredValue61));
         int recoveredValue62 = 0;
         short[][][] recoveredValue63 = new short[arg1][arg2][arg3];
         short[][][] recoveredValue64 = recoveredValue63;
         int recoveredValue65 = 0;
         int recoveredValue66 = (int)(recoveredValue62);
         int recoveredValue67 = (int)(recoveredValue65);
         int recoveredValue68 = (int)(0);
         looprecoveredValue69: while (true) {
            if (recoveredValue68 >= arg2) {
               return (short[][][])(recoveredValue64);
            } else {
               int recoveredValue70 = 0;
               int recoveredValue71 = (int)(recoveredValue66);
               int recoveredValue72 = (int)(recoveredValue70);
               int recoveredValue73 = (int)(0);
               looprecoveredValue74: while (true) {
                  if (recoveredValue73 >= arg3) {
                     int recoveredValue75 = recoveredValue67 + (1);
                     int recoveredValue76 = (int)(recoveredValue71);
                     int recoveredValue77 = (int)(recoveredValue75);
                     int recoveredValue78 = (int)(recoveredValue75);
                     recoveredValue66 = recoveredValue76;
                     recoveredValue67 = recoveredValue77;
                     recoveredValue68 = recoveredValue78;
                     continue looprecoveredValue69;
                  } else {
                     int recoveredValue79 = 0;
                     int recoveredValue80 = (int)(recoveredValue71);
                     int recoveredValue81 = (int)(recoveredValue79);
                     int recoveredValue82 = (int)(0);
                     looprecoveredValue83: while (true) {
                        if (recoveredValue82 >= arg1) {
                           int recoveredValue84 = recoveredValue72 + (1);
                           int recoveredValue85 = (int)(recoveredValue80);
                           int recoveredValue86 = (int)(recoveredValue84);
                           int recoveredValue87 = (int)(recoveredValue84);
                           recoveredValue71 = recoveredValue85;
                           recoveredValue72 = recoveredValue86;
                           recoveredValue73 = recoveredValue87;
                           continue looprecoveredValue74;
                        } else {
                           if ((arg4 ? 1 : 0) == 0) {
                              short[][] recoveredValue88 = recoveredValue64[recoveredValue81];
                              short[] recoveredValue89 = recoveredValue88[recoveredValue67];
                              byte recoveredValue90 = recoveredValue61[recoveredValue80];
                              int recoveredValue91 = (recoveredValue90 & 255);
                              int recoveredValue92 = recoveredValue80 + (1);
                              short recoveredValue93 = (short)(recoveredValue91);
                              recoveredValue89[recoveredValue72] = recoveredValue93;
                              int recoveredValue94 = recoveredValue81 + (1);
                              int recoveredValue95 = (int)(recoveredValue92);
                              int recoveredValue96 = (int)(recoveredValue94);
                              int recoveredValue97 = (int)(recoveredValue94);
                              recoveredValue80 = recoveredValue95;
                              recoveredValue81 = recoveredValue96;
                              recoveredValue82 = recoveredValue97;
                              continue looprecoveredValue83;
                           } else {
                              if (recoveredValue67 <= recoveredValue72) {
                                 short[][] recoveredValue98 = recoveredValue64[recoveredValue81];
                                 short[] recoveredValue99 = recoveredValue98[recoveredValue67];
                                 byte recoveredValue100 = recoveredValue61[recoveredValue80];
                                 int recoveredValue101 = (recoveredValue100 & 255);
                                 int recoveredValue102 = recoveredValue80 + (1);
                                 short recoveredValue103 = (short)(recoveredValue101);
                                 recoveredValue99[recoveredValue72] = recoveredValue103;
                                 int recoveredValue104 = recoveredValue81 + (1);
                                 int recoveredValue105 = (int)(recoveredValue102);
                                 int recoveredValue106 = (int)(recoveredValue104);
                                 int recoveredValue107 = (int)(recoveredValue104);
                                 recoveredValue80 = recoveredValue105;
                                 recoveredValue81 = recoveredValue106;
                                 recoveredValue82 = recoveredValue107;
                                 continue looprecoveredValue83;
                              } else {
                                 int recoveredValue108 = recoveredValue81 + (1);
                                 int recoveredValue109 = (int)(recoveredValue80);
                                 int recoveredValue110 = (int)(recoveredValue108);
                                 int recoveredValue111 = (int)(recoveredValue108);
                                 recoveredValue80 = recoveredValue109;
                                 recoveredValue81 = recoveredValue110;
                                 recoveredValue82 = recoveredValue111;
                                 continue looprecoveredValue83;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static int spr_u253E__u2242_/* $VF was: spr┾≂ */(short[][] ashort, byte[] abyte, int i) {
      int j = ashort.length;
      int k = ashort[0].length;

      int l;
      int i1;
      for (int k1 = l = 0; k1 < k; k1 = ++l) {
         for (int j1 = i1 = 0; j1 < j; j1 = i1) {
            short[] ashort1 = ashort[i1];
            short short1 = (short)(abyte[i + l * j + i1] & 0xFF);
            i1++;
            ashort1[l] = short1;
         }
      }

      return j * k;
   }

   public static boolean spr_u322C__u20DD__u2020_/* $VF was: spr㈬⃝† */(short[][] ashort, short[][] ashort1) {
      if (ashort.length != ashort1.length) {
         return false;
      }

      boolean flag = true;

      int i;
      for (int j = i = ashort.length - 1; j >= 0; j = i) {
         short[] ashort2 = ashort[i];
         short[] ashort3 = ashort1[i];
         i--;
         flag &= spr_u2531__u2046_/* $VF was: spr┱⁆ */(ashort2, ashort3);
      }

      return flag;
   }

   public static byte[] spr_u2500__u2046_/* $VF was: spr─⁆ */(short[] ashort) {
      byte[] abyte1 = new byte[ashort.length];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int i;
      for (int j = i = 0; j < ashort.length; j = i) {
         int k = i;
         b0 = (byte)ashort[i];
         i++;
         abyte[k] = b0;
      }

      return abyte;
   }

   public static short[] spr_u2026__u2042_/* $VF was: spr…⁂ */(byte[] abyte) {
      short[] ashort1 = new short[abyte.length];
      short short1 = 1;
      short[] ashort = ashort1;

      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         int k = i;
         short1 = (short)(abyte[i] & 0xFF);
         i++;
         ashort[k] = short1;
      }

      return ashort;
   }

   public static short[][] spr_u2102__u2242_(java.security.SecureRandom arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg1 * arg2);
      byte[] recoveredValue1 = new byte[recoveredValue0];
      byte[] recoveredValue2 = recoveredValue1;
      ((java.security.SecureRandom)(arg0)).nextBytes((byte[])(recoveredValue2));
      short[][] recoveredValue3 = new short[arg1][arg2];
      short[][] recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         if (recoveredValue7 >= arg2) {
            return (short[][])(recoveredValue4);
         } else {
            int recoveredValue9 = 0;
            int recoveredValue10 = (int)(recoveredValue9);
            int recoveredValue11 = (int)(0);
            looprecoveredValue12: while (true) {
               if (recoveredValue11 >= arg1) {
                  int recoveredValue13 = recoveredValue6 + (1);
                  int recoveredValue14 = (int)(recoveredValue13);
                  int recoveredValue15 = (int)(recoveredValue13);
                  recoveredValue6 = recoveredValue14;
                  recoveredValue7 = recoveredValue15;
                  continue looprecoveredValue8;
               } else {
                  short[] recoveredValue16 = recoveredValue4[recoveredValue10];
                  int recoveredValue17 = (recoveredValue6 * arg1);
                  int recoveredValue18 = (recoveredValue17 + recoveredValue10);
                  byte recoveredValue19 = recoveredValue2[recoveredValue18];
                  int recoveredValue20 = (recoveredValue19 & 255);
                  short recoveredValue21 = (short)(recoveredValue20);
                  int recoveredValue22 = recoveredValue10 + (1);
                  recoveredValue16[recoveredValue6] = recoveredValue21;
                  int recoveredValue23 = (int)(recoveredValue22);
                  int recoveredValue24 = (int)(recoveredValue22);
                  recoveredValue10 = recoveredValue23;
                  recoveredValue11 = recoveredValue24;
                  continue looprecoveredValue12;
               }
            }
         }
      }
   }

   public static boolean spr_u2023__u2046_/* $VF was: spr‣⁆ */(short[][][] ashort, short[][][] ashort1) {
      if (ashort.length != ashort1.length) {
         return false;
      }

      boolean flag = true;

      int i;
      for (int j = i = ashort.length - 1; j >= 0; j = i) {
         short[][] ashort2 = ashort[i];
         short[][] ashort3 = ashort1[i];
         i--;
         flag &= spr_u322C__u20DD__u2020_/* $VF was: spr㈬⃝† */(ashort2, ashort3);
      }

      return flag;
   }

   public static byte[] spr_u2157__u2242_/* $VF was: spr⅗≂ */(sprgf sprgf, byte[] abyte, byte[] abyte1, byte[] abyte2) {
      int i = sprgf.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      sprgf.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      sprgf.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      if (abyte2.length == i) {
         sprgf.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
         return abyte2;
      }

      byte[] abyte4 = new byte[i];
      boolean flag = true;
      byte[] abyte3 = abyte4;
      sprgf.spr_u257E_/* $VF was: spr╾ */(abyte3, 0);
      if (abyte2.length < i) {
         System.arraycopy(abyte3, 0, abyte2, 0, abyte2.length);
         return abyte2;
      }

      System.arraycopy(abyte3, 0, abyte2, 0, abyte3.length);
      int j = abyte2.length - i;
      int k = i;

      for (int l = j; l >= abyte3.length; l = j) {
         sprgf.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
         sprgf.spr_u257E_/* $VF was: spr╾ */(abyte3, 0);
         System.arraycopy(abyte3, 0, abyte2, k, abyte3.length);
         j -= abyte3.length;
         k += abyte3.length;
      }

      if (j > 0) {
         sprgf.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
         sprgf.spr_u257E_/* $VF was: spr╾ */(abyte3, 0);
         System.arraycopy(abyte3, 0, abyte2, k, j);
      }

      return abyte2;
   }
}
