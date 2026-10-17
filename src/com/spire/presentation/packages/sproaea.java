package com.spire.presentation.packages;


import com.spire.presentation.packages.sprhaia;
import com.spire.presentation.packages.sprheia;
import com.spire.presentation.packages.sprhtha;
import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprkgka;
import com.spire.presentation.packages.sprkpr;
import com.spire.presentation.packages.sprlcia;
import com.spire.presentation.packages.sprlob;
import com.spire.presentation.packages.sprosda;
import com.spire.presentation.packages.sprqsha;
import com.spire.presentation.packages.sprrtda;
import com.spire.presentation.packages.sprskia;
import com.spire.presentation.packages.sprtzja;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprwtha;
import com.spire.presentation.packages.sprwzha;
import com.spire.presentation.packages.spryhda;
public final class sproaea {
   private static byte[] spr_u2026_;
   private static byte[] spr_u203C_;
   private static byte[] spr_u201D_;
   private static byte[] spr_u2031_;

   public static byte[] spr_u2502__u215E_/* $VF was: spr│⅞ */(sprrtda sprrtda, spryhda spryhda, byte[] abyte) {
      int i = sprrtda.spr_u251B__u2022_/* $VF was: spr┛• */() / 8;
      int j = spryhda.spr_u2122__u2446_/* $VF was: spr™⑆ */() / 8;
      if (i >= 2 * j + 2 && abyte.length == i) {
         byte[] abyte1 = spr_u2583__u2520_/* $VF was: spr▃┠ */(abyte);
         byte[] abyte2 = spr_uFE3B__u2528_/* $VF was: spr︻┨ */(spr_u2522__u215E_/* $VF was: spr┢⅞ */(sprrtda, abyte1), i);
         byte[] abyte12 = new byte[j];
         boolean flag1 = true;
         byte[] abyte3 = abyte12;
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2), 1, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte3), 0, abyte3.length);
         abyte12 = new byte[i - j - 1];
         flag1 = true;
         byte[] abyte4 = abyte12;
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
            sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2), abyte2.length - abyte4.length, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte4), 0, abyte4.length
         );
         byte[] abyte5 = spr_u2511__u215F_/* $VF was: spr┑⅟ */(spryhda, abyte4, j);
         byte[] abyte6 = spr_u2511__u215F_/* $VF was: spr┑⅟ */(spryhda, spr_u25D1__u2046_/* $VF was: spr◑⁆ */(abyte3, abyte5), i - j - 1);
         byte[] abyte7 = spr_u25D1__u2046_/* $VF was: spr◑⁆ */(abyte4, abyte6);
         byte[] abyte8;
         abyte12 = new byte[(abyte8 = spr_u250D__u215F_/* $VF was: spr┍⅟ */(spryhda)).length];
         flag1 = true;
         byte[] abyte9 = abyte12;
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte7), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte9), 0, abyte9.length);
         boolean flag = spr_u25A0__u215C_/* $VF was: spr■⅜ */(abyte8, abyte9);
         int k = abyte8.length;

         for (byte[] abyte11 = abyte7; abyte11[k] == 0; k++) {
            abyte11 = abyte7;
         }

         int l;
         abyte12 = new byte[l = abyte7.length - k - 1];
         flag1 = true;
         byte[] abyte10 = abyte12;
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte7), k + 1, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte10), 0, l);
         return abyte2[0] == 0 && flag && abyte7[k] == 1 ? abyte10 : null;
      } else {
         throw new sprlcia(sprkpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("|a{vatlmwj8ajvwv"));
      }
   }

   public static byte[] spr_u2527__u215E_/* $VF was: spr┧⅞ */(int i, int j) {
      byte[] abyte = sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */(i);
      sprjgga.spr_u251A__u2042__uFEFF__u2014_/* $VF was: spr┚⁂﻿— */(abyte, 0, abyte.length);
      return spr_uFE3B__u2528_/* $VF was: spr︻┨ */(abyte, j);
   }

   public static byte[] spr_u06E9__u215F_/* $VF was: spr۩⅟ */(sprrtda sprrtda, byte[] abyte) {
      int i;
      if ((i = sprrtda.spr_u251B__u2022_/* $VF was: spr┛• */() >> 3) >= 11 && abyte.length <= i) {
         byte[] abyte1 = spr_u2583__u2520_/* $VF was: spr▃┠ */(abyte);
         byte[] abyte2;
         if ((abyte2 = spr_uFE3B__u2528_/* $VF was: spr︻┨ */(spr_u2522__u215E_/* $VF was: spr┢⅞ */(sprrtda, abyte1), i))[0] == 0 && abyte2[1] == 2) {
            int j = 10;

            for (byte[] abyte5 = abyte2; abyte5[j] != 0 && j < abyte2.length; j++) {
               abyte5 = abyte2;
            }

            if (abyte2[j] != 0) {
               return null;
            }

            j++;
            byte[] abyte4 = new byte[abyte2.length - j];
            boolean flag = true;
            byte[] abyte3 = abyte4;
            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2), j, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte3), 0, abyte3.length);
            return abyte3;
         } else {
            return null;
         }
      } else {
         throw new sprlcia(sprlob.spr_u2156__u201C_/* $VF was: spr⅖“ */("[n\\yF{KbPe\u001fnMyPy"));
      }
   }

   public static byte[] spr_u251F__u215F_/* $VF was: spr┟⅟ */(spryhda spryhda, byte[] abyte, int i) {
      if (abyte.length != spryhda.spr_u2122__u2446_/* $VF was: spr™⑆ */() >> 3) {
         throw new sprlcia(new StringBuilder().insert(0, sprkpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("ze|$pekl8h}j\u007fpp$~kj$")).append(spryhda.toString()).toString());
      }

      Object object = null;
      String s;
      byte[] abyte2;
      if ((s = sprheia.spr_u2546__u222D__uFEFF__u2014_/* $VF was: spr╆∭﻿— */(spryhda.toString())) != null) {
         sprosda sprosdaxx = new sprosda((byte)48);
         sprosdaxx.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(new sprosda(sprheia.spr_u2520__u2158_/* $VF was: spr┠⅘ */(s)));
         sprosdaxx.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(new sprosda((byte)5));
         sprosda sprosdax = new sprosda((byte)4, abyte);
         sprosda sprosdaxx__local100_18;
         (sprosdaxx__local100_18 = new sprosda((byte)48)).spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(sprosdaxx__local100_18);
         sprosdaxx__local100_18.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(sprosdax);
         object = sprosdaxx__local100_18.spr_u00A7__u00AC_/* $VF was: spr§¬ */();
         abyte2 = abyte;
      } else {
         abyte2 = (byte[])(object = abyte);
      }

      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(object), ((Object[])object).length - abyte.length, abyte.length
      );
      int j;
      abyte2 = new byte[(j = Math.max(8, i - ((Object[])object).length - 3)) + ((Object[])object).length + 3];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      int l = 2;
      abyte1[1] = 1;

      for (int k = 2; l < j + 2; l = k) {
         abyte1[k++] = -1;
      }

      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(object), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), j + 3, ((Object[])object).length
      );
      return abyte1;
   }

   public static byte[] spr_u246B__u215F_/* $VF was: spr⑫⅟ */(sprrtda sprrtda, byte[] abyte) {
      return sprrtda.spr_u2509__u215E_/* $VF was: spr┉⅞ */(abyte);
   }

   public static byte[] spr_u2042__u215E_/* $VF was: spr⁂⅞ */(sprrtda sprrtda, sprhaia sprhaia, byte[] abyte) {
      int i = sprrtda.spr_u251B__u2022_/* $VF was: spr┛• */() / 8;
      if (abyte.length > i - 11) {
         throw new sprlcia(sprlob.spr_u2156__u201C_/* $VF was: spr⅖“ */("RnLx^lZ+KdP+SdQl"));
      }

      int j;
      byte[] abyte4 = new byte[j = Math.max(8, i - abyte.length - 3)];
      boolean flag = true;
      byte[] abyte1 = abyte4;
      sprhaia.spr_u2550__u222D__uFEFF__u2014_/* $VF was: spr═∭﻿— */(abyte1);
      abyte4 = new byte[i];
      flag = true;
      byte[] abyte2 = abyte4;
      abyte2[1] = 2;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2), 2, j);
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2), i - abyte.length, abyte.length
      );
      byte[] abyte3 = spr_u2583__u2520_/* $VF was: spr▃┠ */(abyte2);
      return spr_uFE3B__u2528_/* $VF was: spr︻┨ */(spr_u246B__u215F_/* $VF was: spr⑫⅟ */(sprrtda, abyte3), i);
   }

   public static boolean spr_u251A__u215E_/* $VF was: spr┚⅞ */(sprrtda sprrtda, spryhda spryhda, byte[] abyte, byte[] abyte1) {
      return spr_u2247__u215F_/* $VF was: spr≇⅟ */(sprrtda, spryhda, abyte, abyte1, false);
   }

   public static byte[] spr_u2511__u215F_/* $VF was: spr┑⅟ */(spryhda spryhda, byte[] abyte, int i) {
      if (i < 0) {
         throw new sprskia();
      }

      int j = abyte.length;
      int k = spryhda.spr_u2122__u2446_/* $VF was: spr™⑆ */() >> 3;
      int l = i / k;
      if (i % k != 0) {
         l++;
      }

      byte[] abyte5 = new byte[l * k];
      boolean flag = true;
      byte[] abyte1 = abyte5;
      abyte5 = new byte[j + 4];
      flag = true;
      byte[] abyte2 = abyte5;
      int i1 = 0;

      int j1;
      for (int k1 = j1 = 0; k1 < l; k1 = j1) {
         byte[] abyte3 = spr_u2527__u215E_/* $VF was: spr┧⅞ */(j1, 4);
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2), 0, j);
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte3), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2), j, 4);
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
            sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(spryhda.spr_u2518__u215C_/* $VF was: spr┘⅜ */(abyte2)), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), i1, k
         );
         j1++;
         i1 += j;
      }

      abyte5 = new byte[i];
      flag = true;
      byte[] abyte4 = abyte5;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte4), 0, i);
      return abyte4;
   }

   public static byte[] spr_u2583__u2520_/* $VF was: spr▃┠ */(byte[] abyte) {
      int i = 0;
      byte[] abyte2 = abyte;

      while (abyte2[i] == 0 && ++i < abyte.length) {
         abyte2 = abyte;
      }

      if (--i > 0) {
         abyte2 = new byte[abyte.length - i];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, abyte1.length);
         return abyte1;
      } else {
         return abyte;
      }
   }

   public static byte[] spr_u2522__u215E_/* $VF was: spr┢⅞ */(sprrtda sprrtda, byte[] abyte) {
      return sprrtda.spr_u233C__u215E_/* $VF was: spr⌼⅞ */(abyte);
   }

   static {
      byte[] abyte = new byte[20];
      boolean flag = true;
      abyte[0] = -38;
      abyte[1] = 57;
      abyte[2] = -93;
      abyte[3] = -18;
      abyte[4] = 94;
      abyte[5] = 107;
      abyte[6] = 75;
      abyte[7] = 13;
      abyte[8] = 50;
      abyte[9] = 85;
      abyte[10] = -65;
      abyte[11] = -17;
      abyte[12] = -107;
      abyte[13] = 96;
      abyte[14] = 24;
      abyte[15] = -112;
      abyte[16] = -81;
      abyte[17] = -40;
      abyte[18] = 7;
      abyte[19] = 9;
      spr_u201D_ = abyte;
      abyte = new byte[32];
      flag = true;
      abyte[0] = -29;
      abyte[1] = -80;
      abyte[2] = -60;
      abyte[3] = 66;
      abyte[4] = -104;
      abyte[5] = -4;
      abyte[6] = 28;
      abyte[7] = 20;
      abyte[8] = -102;
      abyte[9] = -5;
      abyte[10] = -12;
      abyte[11] = -56;
      abyte[12] = -103;
      abyte[13] = 111;
      abyte[14] = -71;
      abyte[15] = 36;
      abyte[16] = 39;
      abyte[17] = -82;
      abyte[18] = 65;
      abyte[19] = -28;
      abyte[20] = 100;
      abyte[21] = -101;
      abyte[22] = -109;
      abyte[23] = 76;
      abyte[24] = -92;
      abyte[25] = -107;
      abyte[26] = -103;
      abyte[27] = 27;
      abyte[28] = 120;
      abyte[29] = 82;
      abyte[30] = -72;
      abyte[31] = 85;
      spr_u2026_ = abyte;
      abyte = new byte[48];
      flag = true;
      abyte[0] = 56;
      abyte[1] = -80;
      abyte[2] = 96;
      abyte[3] = -89;
      abyte[4] = 81;
      abyte[5] = -84;
      abyte[6] = -106;
      abyte[7] = 56;
      abyte[8] = 76;
      abyte[9] = -39;
      abyte[10] = 50;
      abyte[11] = 126;
      abyte[12] = -79;
      abyte[13] = -79;
      abyte[14] = -29;
      abyte[15] = 106;
      abyte[16] = 33;
      abyte[17] = -3;
      abyte[18] = -73;
      abyte[19] = 17;
      abyte[20] = 20;
      abyte[21] = -66;
      abyte[22] = 7;
      abyte[23] = 67;
      abyte[24] = 76;
      abyte[25] = 12;
      abyte[26] = -57;
      abyte[27] = -65;
      abyte[28] = 99;
      abyte[29] = -10;
      abyte[30] = -31;
      abyte[31] = -38;
      abyte[32] = 39;
      abyte[33] = 78;
      abyte[34] = -34;
      abyte[35] = -65;
      abyte[36] = -25;
      abyte[37] = 111;
      abyte[38] = 101;
      abyte[39] = -5;
      abyte[40] = -43;
      abyte[41] = 26;
      abyte[42] = -46;
      abyte[43] = -15;
      abyte[44] = 72;
      abyte[45] = -104;
      abyte[46] = -71;
      abyte[47] = 91;
      spr_u203C_ = abyte;
      abyte = new byte[64];
      flag = true;
      abyte[0] = -49;
      abyte[1] = -125;
      abyte[2] = -31;
      abyte[3] = 53;
      abyte[4] = 126;
      abyte[5] = -17;
      abyte[6] = -72;
      abyte[7] = -67;
      abyte[8] = -15;
      abyte[9] = 84;
      abyte[10] = 40;
      abyte[11] = 80;
      abyte[12] = -42;
      abyte[13] = 109;
      abyte[14] = -128;
      abyte[15] = 7;
      abyte[16] = -42;
      abyte[17] = 32;
      abyte[18] = -28;
      abyte[19] = 5;
      abyte[20] = 11;
      abyte[21] = 87;
      abyte[22] = 21;
      abyte[23] = -36;
      abyte[24] = -125;
      abyte[25] = -12;
      abyte[26] = -87;
      abyte[27] = 33;
      abyte[28] = -45;
      abyte[29] = 108;
      abyte[30] = -23;
      abyte[31] = -50;
      abyte[32] = 71;
      abyte[33] = -48;
      abyte[34] = -47;
      abyte[35] = 60;
      abyte[36] = 93;
      abyte[37] = -123;
      abyte[38] = -14;
      abyte[39] = -80;
      abyte[40] = -1;
      abyte[41] = -125;
      abyte[42] = 24;
      abyte[43] = -46;
      abyte[44] = -121;
      abyte[45] = 126;
      abyte[46] = -20;
      abyte[47] = 47;
      abyte[48] = 99;
      abyte[49] = -71;
      abyte[50] = 49;
      abyte[51] = -67;
      abyte[52] = 71;
      abyte[53] = 65;
      abyte[54] = 122;
      abyte[55] = -127;
      abyte[56] = -91;
      abyte[57] = 56;
      abyte[58] = 50;
      abyte[59] = 122;
      abyte[60] = -7;
      abyte[61] = 39;
      abyte[62] = -38;
      abyte[63] = 62;
      spr_u2031_ = abyte;
   }

   public static boolean spr_u2247__u215F_/* $VF was: spr≇⅟ */(sprrtda sprrtda, spryhda spryhda, byte[] abyte, byte[] abyte1, boolean i) {
      int j = sprrtda.spr_u251B__u2022_/* $VF was: spr┛• */() >> 3;
      byte[] abyte2 = spr_uFE3B__u2528_/* $VF was: spr︻┨ */(spr_u2514__u215F_/* $VF was: spr└⅟ */(sprrtda, spr_u2583__u2520_/* $VF was: spr▃┠ */(abyte1)), j);
      boolean flag;
      if (!(flag = spr_u25A0__u215C_/* $VF was: spr■⅜ */(spr_u251F__u215F_/* $VF was: spr┟⅟ */(spryhda, abyte, j), abyte2)) && i) {
         if (abyte2[0] == 0 && abyte2[1] == 1) {
            int k;
            for (int l = k = 2; l < abyte2.length - abyte.length - 1; l = ++k) {
               if ((abyte2[k] & 255) != 255) {
                  return false;
               }
            }

            byte b0 = abyte2[k];
            k++;
            if (b0 != 0) {
               return false;
            }

            byte[] abyte4 = new byte[abyte.length];
            boolean flag1 = true;
            byte[] abyte3 = abyte4;
            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2), k, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte3), 0, abyte3.length);
            return spr_u25A0__u215C_/* $VF was: spr■⅜ */(abyte3, abyte);
         } else {
            return false;
         }
      } else {
         return flag;
      }
   }

   public static byte[] spr_uFE3B__u2528_/* $VF was: spr︻┨ */(byte[] abyte, int i) {
      byte[] abyte2 = new byte[i];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), abyte1.length - abyte.length, abyte.length
      );
      return abyte1;
   }

   public static byte[] spr_u25A8__u215E_/* $VF was: spr▨⅞ */(sprrtda sprrtda, spryhda spryhda, byte[] abyte) {
      int i = sprrtda.spr_u251B__u2022_/* $VF was: spr┛• */() >> 3;
      return spr_uFE3B__u2528_/* $VF was: spr︻┨ */(spr_u322C__u20DD__u215E_/* $VF was: spr㈬⃝⅞ */(sprrtda, spr_u2583__u2520_/* $VF was: spr▃┠ */(spr_u251F__u215F_/* $VF was: spr┟⅟ */(spryhda, abyte, i))), i);
   }

   public static byte[] spr_u322C__u20DD__u215E_/* $VF was: spr㈬⃝⅞ */(sprrtda sprrtda, byte[] abyte) {
      return sprrtda.spr_u233C__u215E_/* $VF was: spr⌼⅞ */(abyte);
   }

   public static byte[] spr_u2514__u215F_/* $VF was: spr└⅟ */(sprrtda sprrtda, byte[] abyte) {
      return sprrtda.spr_u2509__u215E_/* $VF was: spr┉⅞ */(abyte);
   }

   public static byte[] spr_u2023__u215E_/* $VF was: spr‣⅞ */(sprrtda sprrtda, spryhda spryhda, sprhaia sprhaia, byte[] abyte) {
      int i = sprrtda.spr_u251B__u2022_/* $VF was: spr┛• */() / 8;
      int j = spryhda.spr_u2122__u2446_/* $VF was: spr™⑆ */() / 8;
      if (abyte.length > i - 2 * j - 2) {
         throw new sprlcia(sprkpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("uakwyc}$lkw$tkvc"));
      }

      byte[] abyte1 = spr_u250D__u215F_/* $VF was: spr┍⅟ */(spryhda);
      int k = i - abyte.length - 2 * j - 2;
      byte[] abyte10 = new byte[abyte1.length + k + 1 + abyte.length];
      boolean flag = true;
      byte[] abyte2 = abyte10;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2), 0, abyte1.length);
      abyte2[abyte1.length + k] = 1;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2), abyte2.length - abyte.length, abyte.length
      );
      abyte10 = new byte[j];
      flag = true;
      byte[] abyte3 = abyte10;
      sprhaia.spr_u2503__u222D__uFEFF__u2014_/* $VF was: spr┃∭﻿— */(abyte3);
      byte[] abyte4 = spr_u2511__u215F_/* $VF was: spr┑⅟ */(spryhda, abyte3, i - j - 1);
      byte[] abyte5;
      byte[] abyte6 = spr_u2511__u215F_/* $VF was: spr┑⅟ */(spryhda, abyte5 = spr_u25D1__u2046_/* $VF was: spr◑⁆ */(abyte2, abyte4), j);
      byte[] abyte7;
      abyte10 = new byte[(abyte7 = spr_u25D1__u2046_/* $VF was: spr◑⁆ */(abyte3, abyte6)).length + abyte5.length + 1];
      flag = true;
      byte[] abyte8 = abyte10;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte7), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte8), 1, abyte7.length);
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte5), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte8), abyte7.length + 1, abyte5.length
      );
      byte[] abyte9 = spr_u2583__u2520_/* $VF was: spr▃┠ */(abyte8);
      return spr_uFE3B__u2528_/* $VF was: spr︻┨ */(spr_u246B__u215F_/* $VF was: spr⑫⅟ */(sprrtda, abyte9), i);
   }

   private static byte[] spr_u25D1__u2046_(byte[] arg0, byte[] arg1) {
      byte[] var10000 = new byte[arg0.length];
      int var10002 = 1;
      byte[] var2 = var10000;

      int var3;
      for(int var4 = var3 = 0; var4 < var2.length; var4 = var3) {
         var10002 = arg0[var3] & 255;
         int var10001 = var3;
         var10002 = (byte)(var10002 ^ arg1[var3] & 255);
         ++var3;
         var2[var10001] = (byte)var10002;
      }

      return var2;
   }

   private static boolean spr_u25A0__u215C_(byte[] arg0, byte[] arg1) {
      boolean var2 = arg0.length == arg1.length;
      int var3;
      if (var2) {
         for(int var10000 = var3 = 0; var10000 < arg0.length; var10000 = var3) {
            if (arg0[var3] != arg1[var3]) {
               return false;
            }

            ++var3;
         }
      }

      return var2;
   }

   private static /* synthetic */ byte[] spr_u250D__u215F_(spryhda arg0) {
        if (arg0 instanceof sprwtha) {
            return spr_u201D_;
        }
        if (arg0 instanceof sprwzha) {
            return spr_u2026_;
        }
        if (arg0 instanceof sprqsha) {
            return spr_u203C_;
        }
        if (arg0 instanceof sprhtha) {
            return spr_u2031_;
        }
        return arg0.spr_u2518__u215C_((byte[])null);
    }
}
