package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcxz;
import com.spire.presentation.packages.sprogf;
import java.math.BigInteger;
import java.security.SecureRandom;

public final class sprzma {
   private static final long spr_u00B6_ = 152125131763605L;
   private static SecureRandom spr_u201C_ = null;
   private static final BigInteger spr_u2018_ = BigInteger.valueOf(4L);
   private static final int[] spr_u2020_;
   private static final BigInteger spr_u2026_ = BigInteger.valueOf(0L);
   private static final BigInteger spr_u203C_ = BigInteger.valueOf(2L);
   private static final int[] spr_u201D_;
   private static final BigInteger spr_u2031_ = BigInteger.valueOf(1L);

   public static int spr_u2154__u2021_/* $VF was: spr⅔‡ */(int i) {
      if (i == 0) {
         return 1;
      }

      int j;
      if (i < 0) {
         j = -i;
      } else {
         j = i;
      }

      int k = 0;

      for (int l = j; l > 0; j = l) {
         l = j >>> 8;
         k++;
      }

      return k;
   }

   public static BigInteger spr_u2534__u2021_/* $VF was: spr┴‡ */(BigInteger biginteger, SecureRandom securerandom) {
      int i = biginteger.bitLength();
      BigInteger biginteger1 = BigInteger.valueOf(0L);
      if (securerandom == null) {
         securerandom = spr_u201C_ != null ? spr_u201C_ : new SecureRandom();
      }

      int j;
      for (int k = j = 0; k < 20; k = ++j) {
         if ((biginteger1 = new BigInteger(i, securerandom)).compareTo(biginteger) < 0) {
            return biginteger1;
         }
      }

      return biginteger1.mod(biginteger);
   }

   public static int spr_u2593__u2021_/* $VF was: spr▓‡ */(int i, int j) {
      return BigInteger.valueOf(i).gcd(BigInteger.valueOf(j)).intValue();
   }

   public static BigInteger spr_u2545__u2021_/* $VF was: spr╅‡ */(BigInteger biginteger) {
      return spr_u258D__u2021_/* $VF was: spr▍‡ */(biginteger, 20);
   }

   public static int spr_u2519__u2020_/* $VF was: spr┙† */(int i) {
      int j = 0;

      byte b0;
      for (byte b1 = b0 = 1; b1 < i; b1 = b0) {
         j++;
         b0 <<= 1;
      }

      return j;
   }

   /** @deprecated */
   public static double spr_u2553__u2020_/* $VF was: spr╓† */(double d0) {
      if (d0 > 0.0 && d0 < 1.0) {
         double d4;
         return -spr_u2553__u2020_/* $VF was: spr╓† */(d4 = 1.0 / d0);
      }

      int i = 0;
      double d1 = 1.0;

      double d2;
      for (double d5 = d2 = d0; d5 > 2.0; d5 = d2) {
         i++;
         d2 /= 2.0;
         d1 *= 2.0;
      }

      double d3;
      d3 = spr_u258B__u2021_/* $VF was: spr▋‡ */(d3 = d0 / d1);
      return i + d3;
   }

   public static BigInteger spr_u2513__u2020_/* $VF was: spr┓† */(BigInteger biginteger) {
      if (biginteger.compareTo(spr_u2026_) < 0) {
         throw new ArithmeticException(
            new StringBuilder()
               .insert(0, sprogf.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\"p-q7>&f7l\"}7>1q,jcq%>-{$\u007f7w5{cp6s!{1"))
               .append(biginteger)
               .append(".")
               .toString()
         );
      }

      int i = biginteger.bitLength();
      BigInteger biginteger1 = spr_u2026_;
      BigInteger biginteger2 = spr_u2026_;
      if ((i & 1) != 0) {
         i--;
         biginteger1 = biginteger1.add(spr_u2031_);
      }

      label35:
      while (true) {
         for (int j = i; j > 0; j = i) {
            BigInteger biginteger4 = biginteger2.multiply(spr_u2018_);
            byte b0;
            BigInteger biginteger5;
            if (biginteger.testBit(--i)) {
               b0 = 2;
               biginteger5 = biginteger;
            } else {
               b0 = 0;
               biginteger5 = biginteger;
            }

            i--;
            biginteger2 = biginteger4.add(BigInteger.valueOf(b0 + (biginteger5.testBit(i) ? 1 : 0)));
            BigInteger biginteger3 = biginteger1.multiply(spr_u2018_).add(spr_u2031_);
            biginteger1 = biginteger1.multiply(spr_u203C_);
            if (biginteger2.compareTo(biginteger3) == -1) {
               continue label35;
            }

            biginteger1 = biginteger1.add(spr_u2031_);
            biginteger2 = biginteger2.subtract(biginteger3);
         }

         return biginteger1;
      }
   }

   public static BigInteger spr_u25A2__u2021_/* $VF was: spr▢‡ */(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2) {
      return biginteger.subtract(biginteger1).mod(biginteger2.subtract(biginteger1)).add(biginteger1);
   }

   public static BigInteger spr_u253B__u2021_/* $VF was: spr┻‡ */(BigInteger biginteger, BigInteger biginteger1) {
      if (biginteger.signum() < 0) {
         return spr_u253B__u2021_/* $VF was: spr┻‡ */(biginteger.negate(), biginteger1).negate();
      } else {
         return biginteger1.signum() < 0
            ? spr_u253B__u2021_/* $VF was: spr┻‡ */(biginteger, biginteger1.negate()).negate()
            : biginteger.shiftLeft(1).add(biginteger1).divide(biginteger1.shiftLeft(1));
      }
   }

   public static byte[] spr_u25A6__u2021_/* $VF was: spr▦‡ */(BigInteger biginteger) {
      byte[] abyte = biginteger.abs().toByteArray();
      if ((biginteger.bitLength() & 7) != 0) {
         return abyte;
      }

      byte[] abyte2 = new byte[biginteger.bitLength() >> 3];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, 1, abyte1, 0, abyte1.length);
      return abyte1;
   }

   public static BigInteger[] spr_u2508__u2020_/* $VF was: spr┈† */(BigInteger biginteger, BigInteger biginteger1) {
      BigInteger biginteger2 = spr_u2031_;
      BigInteger biginteger3 = spr_u2026_;
      BigInteger biginteger4 = biginteger;
      if (biginteger1.signum() != 0) {
         BigInteger biginteger5 = spr_u2026_;
         BigInteger biginteger6;
         BigInteger biginteger10 = biginteger6 = biginteger1;

         while (biginteger10.signum() != 0) {
            BigInteger[] abiginteger = biginteger4.divideAndRemainder(biginteger6);
            BigInteger biginteger7 = abiginteger[0];
            BigInteger biginteger8 = abiginteger[1];
            BigInteger biginteger9 = biginteger2.subtract(biginteger7.multiply(biginteger5));
            biginteger2 = biginteger5;
            biginteger4 = biginteger6;
            biginteger5 = biginteger9;
            biginteger10 = biginteger6 = biginteger8;
         }

         biginteger3 = biginteger4.subtract(biginteger.multiply(biginteger2)).divide(biginteger1);
      }

      BigInteger[] abiginteger1 = new BigInteger[3];
      boolean flag = true;
      abiginteger1[0] = biginteger4;
      abiginteger1[1] = biginteger2;
      abiginteger1[2] = biginteger3;
      return abiginteger1;
   }

   public static int spr_u2582__u2020_/* $VF was: spr▂† */(int i) {
      if (i < 0) {
         i = -i;
      }

      if (i == 0) {
         return 1;
      }

      if ((i & 1) == 0) {
         return 2;
      }

      byte b0;
      for (byte b1 = b0 = 3; b1 <= i / b0; b1 = b0) {
         if (i % b0 == 0) {
            return b0;
         }

         b0 += 2;
      }

      return i;
   }

   public static int[] spr_u253D__u2021_/* $VF was: spr┽‡ */(int i, int j) {
      BigInteger biginteger = BigInteger.valueOf(i);
      BigInteger biginteger1 = BigInteger.valueOf(j);
      BigInteger[] abiginteger = spr_u2508__u2020_/* $VF was: spr┈† */(biginteger, biginteger1);
      int[] aint1 = new int[3];
      boolean flag = true;
      int[] aint = aint1;
      aint[0] = abiginteger[0].intValue();
      aint[1] = abiginteger[1].intValue();
      aint[2] = abiginteger[2].intValue();
      return aint;
   }

   public static int spr_u00B6__u2020_/* $VF was: spr¶† */(int i) {
      if (i <= 2) {
         return 1;
      }

      if (i == 3) {
         return 2;
      }

      int j;
      if ((i & 1) == 0) {
         j = --i;
      } else {
         i -= 2;
         j = i;
      }

      while (true) {
         boolean flag;
         int k;
         if (j > 3) {
            flag = true;
            k = i;
         } else {
            flag = false;
            k = i;
         }

         if (!(flag & !spr_u2593__u2020_/* $VF was: spr▓† */(k))) {
            return i;
         }

         i -= 2;
         j = i;
      }
   }

   public static int spr_u25CD__u2020_/* $VF was: spr◍† */(int i) {
      int j = 0;
      if (i != 0) {
         int k = 1;

         for (int l = i; (l & k) == 0; l = i) {
            l = k << 1;
            j++;
            k = l;
         }
      }

      return j;
   }

   public static int spr_u2557__u2021_/* $VF was: spr╗‡ */(int i, int j) {
      int k = 1;

      for (int l = j; l > 0; l = j >>>= 1) {
         if ((j & 1) == 1) {
            k *= i;
         }

         i *= i;
      }

      return k;
   }

   public static int spr_u2538__u2020_/* $VF was: spr┸† */(BigInteger biginteger, BigInteger biginteger1) {
      long i = 1L;
      i = 1L;
      if (biginteger1.equals(spr_u2026_)) {
         return biginteger.abs().equals(spr_u2031_) ? 1 : 0;
      }

      if (!biginteger.testBit(0) && !biginteger1.testBit(0)) {
         return 0;
      }

      BigInteger biginteger2 = biginteger;
      BigInteger biginteger3 = biginteger1;
      if (biginteger1.signum() == -1) {
         biginteger3 = biginteger3.negate();
         if (biginteger2.signum() == -1) {
            i = -1L;
         }
      }

      BigInteger biginteger4 = spr_u2026_;

      for (BigInteger biginteger7 = biginteger3; !biginteger7.testBit(0); biginteger7 = biginteger3 = biginteger3.divide(spr_u203C_)) {
         biginteger4 = biginteger4.add(spr_u2031_);
      }

      if (biginteger4.testBit(0)) {
         i *= spr_u201D_[biginteger2.intValue() & 7];
      }

      if (biginteger2.signum() < 0) {
         if (biginteger3.testBit(1)) {
            i = -i;
         }

         biginteger2 = biginteger2.negate();
      }

      for (BigInteger biginteger5 = biginteger2; biginteger5.signum() != 0; biginteger5 = biginteger2 = biginteger2.subtract(biginteger3)) {
         biginteger4 = spr_u2026_;

         for (BigInteger biginteger6 = biginteger2; !biginteger6.testBit(0); biginteger6 = biginteger2 = biginteger2.divide(spr_u203C_)) {
            biginteger4 = biginteger4.add(spr_u2031_);
         }

         if (biginteger4.testBit(0)) {
            i *= spr_u201D_[biginteger3.intValue() & 7];
         }

         if (biginteger2.compareTo(biginteger3) < 0) {
            biginteger5 = biginteger2;
            biginteger2 = biginteger3;
            biginteger3 = biginteger5;
            if (biginteger2.testBit(1) && biginteger3.testBit(1)) {
               i = -i;
            }
         }
      }

      return biginteger3.equals(spr_u2031_) ? (int)i : 0;
   }

   public static boolean spr_u2593__u2020_/* $VF was: spr▓† */(int i) {
      if (i < 2) {
         return false;
      }

      if (i == 2) {
         return true;
      }

      if ((i & 1) == 0) {
         return false;
      }

      int j;
      if (i < 42) {
         for (int k = j = 0; k < spr_u2020_.length; k = ++j) {
            if (i == spr_u2020_[j]) {
               return true;
            }
         }
      }

      return i % 3 != 0
            && i % 5 != 0
            && i % 7 != 0
            && i % 11 != 0
            && i % 13 != 0
            && i % 17 != 0
            && i % 19 != 0
            && i % 23 != 0
            && i % 29 != 0
            && i % 31 != 0
            && i % 37 != 0
            && i % 41 != 0
         ? BigInteger.valueOf(i).isProbablePrime(20)
         : false;
   }

   public static float spr_u2587__u2020_/* $VF was: spr▇† */(float f, int i) {
      float f1 = 1.0F;

      for (int j = i; j > 0; j = i) {
         i--;
         f1 *= f;
      }

      return f1;
   }

   public static float spr_u2591__u2021_/* $VF was: spr░‡ */(float f) {
      double d0;
      double d1 = d0 = (f - 1.0F) / (f + 1.0F);
      byte b0 = 1;
      float f1 = (float)d0;

      for (double d2 = d1; d2 > 0.001; d2 = d1) {
         b0 += 2;
         d1 *= d0 * d0;
         f1 = (float)(f1 + 1.0 / b0 * d1);
      }

      return 2.0F * f1;
   }

   public static BigInteger spr_u2327__u2020_/* $VF was: spr⌧† */(int i, int j) {
      BigInteger biginteger = spr_u2031_;
      if (i == 0) {
         return j == 0 ? biginteger : spr_u2026_;
      }

      if (j > i >>> 1) {
         j = i - j;
      }

      int k;
      for (int l = k = 1; l <= j; l = k) {
         BigInteger biginteger1 = biginteger.multiply(BigInteger.valueOf(i - (k - 1)));
         long i1 = k;
         k++;
         biginteger = biginteger1.divide(BigInteger.valueOf(i1));
      }

      return biginteger;
   }

   public static int spr_u258E__u2020_/* $VF was: spr▎† */(int i) {
      int j = 0;
      if (i <= 0) {
         return -1;
      }

      int k;
      for (int l = k = i >>> 1; l > 0; k = l) {
         l = k >>> 1;
         j++;
      }

      return j;
   }

   public static int spr_u2585__u2021_/* $VF was: spr▅‡ */(BigInteger biginteger) {
      int i = -1;

      BigInteger biginteger1;
      for (BigInteger biginteger2 = biginteger1 = spr_u2031_; biginteger2.compareTo(biginteger) <= 0; biginteger1 = biginteger2) {
         biginteger2 = biginteger1.shiftLeft(1);
         i++;
      }

      return i;
   }

   public static int spr_u2539__u2021_/* $VF was: spr┹‡ */(long i) {
      if (i == 0L) {
         return 1;
      }

      long j;
      if (i < 0L) {
         j = -i;
      } else {
         j = i;
      }

      int k = 0;

      for (long l = j; l > 0L; j = l) {
         l = j >>> 8;
         k++;
      }

      return k;
   }

   public static BigInteger spr_u25A8__u2020_/* $VF was: spr▨† */(byte[] abyte) {
      return spr_u250F__u2020_/* $VF was: spr┏† */(abyte, 0, abyte.length);
   }

   public static boolean spr_u3180__u2021_/* $VF was: sprㆀ‡ */(BigInteger biginteger) {
      int[] aint1 = new int[239];
      boolean flag = true;
      aint1[0] = 2;
      aint1[1] = 3;
      aint1[2] = 5;
      aint1[3] = 7;
      aint1[4] = 11;
      aint1[5] = 13;
      aint1[6] = 17;
      aint1[7] = 19;
      aint1[8] = 23;
      aint1[9] = 29;
      aint1[10] = 31;
      aint1[11] = 37;
      aint1[12] = 41;
      aint1[13] = 43;
      aint1[14] = 47;
      aint1[15] = 53;
      aint1[16] = 59;
      aint1[17] = 61;
      aint1[18] = 67;
      aint1[19] = 71;
      aint1[20] = 73;
      aint1[21] = 79;
      aint1[22] = 83;
      aint1[23] = 89;
      aint1[24] = 97;
      aint1[25] = 101;
      aint1[26] = 103;
      aint1[27] = 107;
      aint1[28] = 109;
      aint1[29] = 113;
      aint1[30] = 127;
      aint1[31] = 131;
      aint1[32] = 137;
      aint1[33] = 139;
      aint1[34] = 149;
      aint1[35] = 151;
      aint1[36] = 157;
      aint1[37] = 163;
      aint1[38] = 167;
      aint1[39] = 173;
      aint1[40] = 179;
      aint1[41] = 181;
      aint1[42] = 191;
      aint1[43] = 193;
      aint1[44] = 197;
      aint1[45] = 199;
      aint1[46] = 211;
      aint1[47] = 223;
      aint1[48] = 227;
      aint1[49] = 229;
      aint1[50] = 233;
      aint1[51] = 239;
      aint1[52] = 241;
      aint1[53] = 251;
      aint1[54] = 257;
      aint1[55] = 263;
      aint1[56] = 269;
      aint1[57] = 271;
      aint1[58] = 277;
      aint1[59] = 281;
      aint1[60] = 283;
      aint1[61] = 293;
      aint1[62] = 307;
      aint1[63] = 311;
      aint1[64] = 313;
      aint1[65] = 317;
      aint1[66] = 331;
      aint1[67] = 337;
      aint1[68] = 347;
      aint1[69] = 349;
      aint1[70] = 353;
      aint1[71] = 359;
      aint1[72] = 367;
      aint1[73] = 373;
      aint1[74] = 379;
      aint1[75] = 383;
      aint1[76] = 389;
      aint1[77] = 397;
      aint1[78] = 401;
      aint1[79] = 409;
      aint1[80] = 419;
      aint1[81] = 421;
      aint1[82] = 431;
      aint1[83] = 433;
      aint1[84] = 439;
      aint1[85] = 443;
      aint1[86] = 449;
      aint1[87] = 457;
      aint1[88] = 461;
      aint1[89] = 463;
      aint1[90] = 467;
      aint1[91] = 479;
      aint1[92] = 487;
      aint1[93] = 491;
      aint1[94] = 499;
      aint1[95] = 503;
      aint1[96] = 509;
      aint1[97] = 521;
      aint1[98] = 523;
      aint1[99] = 541;
      aint1[100] = 547;
      aint1[101] = 557;
      aint1[102] = 563;
      aint1[103] = 569;
      aint1[104] = 571;
      aint1[105] = 577;
      aint1[106] = 587;
      aint1[107] = 593;
      aint1[108] = 599;
      aint1[109] = 601;
      aint1[110] = 607;
      aint1[111] = 613;
      aint1[112] = 617;
      aint1[113] = 619;
      aint1[114] = 631;
      aint1[115] = 641;
      aint1[116] = 643;
      aint1[117] = 647;
      aint1[118] = 653;
      aint1[119] = 659;
      aint1[120] = 661;
      aint1[121] = 673;
      aint1[122] = 677;
      aint1[123] = 683;
      aint1[124] = 691;
      aint1[125] = 701;
      aint1[126] = 709;
      aint1[127] = 719;
      aint1[128] = 727;
      aint1[129] = 733;
      aint1[130] = 739;
      aint1[131] = 743;
      aint1[132] = 751;
      aint1[133] = 757;
      aint1[134] = 761;
      aint1[135] = 769;
      aint1[136] = 773;
      aint1[137] = 787;
      aint1[138] = 797;
      aint1[139] = 809;
      aint1[140] = 811;
      aint1[141] = 821;
      aint1[142] = 823;
      aint1[143] = 827;
      aint1[144] = 829;
      aint1[145] = 839;
      aint1[146] = 853;
      aint1[147] = 857;
      aint1[148] = 859;
      aint1[149] = 863;
      aint1[150] = 877;
      aint1[151] = 881;
      aint1[152] = 883;
      aint1[153] = 887;
      aint1[154] = 907;
      aint1[155] = 911;
      aint1[156] = 919;
      aint1[157] = 929;
      aint1[158] = 937;
      aint1[159] = 941;
      aint1[160] = 947;
      aint1[161] = 953;
      aint1[162] = 967;
      aint1[163] = 971;
      aint1[164] = 977;
      aint1[165] = 983;
      aint1[166] = 991;
      aint1[167] = 997;
      aint1[168] = 1009;
      aint1[169] = 1013;
      aint1[170] = 1019;
      aint1[171] = 1021;
      aint1[172] = 1031;
      aint1[173] = 1033;
      aint1[174] = 1039;
      aint1[175] = 1049;
      aint1[176] = 1051;
      aint1[177] = 1061;
      aint1[178] = 1063;
      aint1[179] = 1069;
      aint1[180] = 1087;
      aint1[181] = 1091;
      aint1[182] = 1093;
      aint1[183] = 1097;
      aint1[184] = 1103;
      aint1[185] = 1109;
      aint1[186] = 1117;
      aint1[187] = 1123;
      aint1[188] = 1129;
      aint1[189] = 1151;
      aint1[190] = 1153;
      aint1[191] = 1163;
      aint1[192] = 1171;
      aint1[193] = 1181;
      aint1[194] = 1187;
      aint1[195] = 1193;
      aint1[196] = 1201;
      aint1[197] = 1213;
      aint1[198] = 1217;
      aint1[199] = 1223;
      aint1[200] = 1229;
      aint1[201] = 1231;
      aint1[202] = 1237;
      aint1[203] = 1249;
      aint1[204] = 1259;
      aint1[205] = 1277;
      aint1[206] = 1279;
      aint1[207] = 1283;
      aint1[208] = 1289;
      aint1[209] = 1291;
      aint1[210] = 1297;
      aint1[211] = 1301;
      aint1[212] = 1303;
      aint1[213] = 1307;
      aint1[214] = 1319;
      aint1[215] = 1321;
      aint1[216] = 1327;
      aint1[217] = 1361;
      aint1[218] = 1367;
      aint1[219] = 1373;
      aint1[220] = 1381;
      aint1[221] = 1399;
      aint1[222] = 1409;
      aint1[223] = 1423;
      aint1[224] = 1427;
      aint1[225] = 1429;
      aint1[226] = 1433;
      aint1[227] = 1439;
      aint1[228] = 1447;
      aint1[229] = 1451;
      aint1[230] = 1453;
      aint1[231] = 1459;
      aint1[232] = 1471;
      aint1[233] = 1481;
      aint1[234] = 1483;
      aint1[235] = 1487;
      aint1[236] = 1489;
      aint1[237] = 1493;
      aint1[238] = 1499;
      int[] aint = aint1;

      int i;
      for (int j = i = 0; j < aint.length; j = ++i) {
         if (biginteger.mod(BigInteger.valueOf(aint[i])).equals(spr_u2026_)) {
            return false;
         }
      }

      return true;
   }

   public static int spr_u3181__u2021_/* $VF was: sprㆁ‡ */(int i, int j) {
      if (i <= 0) {
         return -1;
      }

      int k = 0;

      int l;
      for (int i1 = l = i; i1 > 1; i1 = l) {
         if (l % j != 0) {
            return -1;
         }

         k++;
         l /= j;
      }

      return k;
   }

   public static BigInteger spr_u25A4__u2020_/* $VF was: spr▤† */(BigInteger biginteger, BigInteger biginteger1) throws IllegalArgumentException {
      BigInteger biginteger2 = null;
      if (biginteger.compareTo(spr_u2026_) < 0) {
         biginteger = biginteger.add(biginteger1);
      }

      if (biginteger.equals(spr_u2026_)) {
         return spr_u2026_;
      }

      if (biginteger1.equals(spr_u203C_)) {
         return biginteger;
      }

      if (biginteger1.testBit(0) && biginteger1.testBit(1)) {
         if (spr_u2538__u2020_/* $VF was: spr┸† */(biginteger, biginteger1) == 1) {
            biginteger2 = biginteger1.add(spr_u2031_).shiftRight(2);
            return biginteger.modPow(biginteger2, biginteger1);
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprcxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("]y3gfwwdrbzu3dvezrfs)6"))
                  .append(biginteger)
                  .append(sprogf.spr_u2156__u201C_/* $VF was: spr⅖“ */("2c"))
                  .append(biginteger1)
                  .toString()
            );
         }
      } else {
         long i = 0L;
         BigInteger biginteger3 = biginteger1.subtract(spr_u2031_);
         long j = 0L;

         for (BigInteger biginteger11 = biginteger3; !biginteger11.testBit(0); biginteger11 = biginteger3 = biginteger3.shiftRight(1)) {
            j++;
         }

         biginteger3 = biginteger3.subtract(spr_u2031_).shiftRight(1);
         BigInteger biginteger8 = biginteger.modPow(biginteger3, biginteger1);
         BigInteger biginteger5 = biginteger8.multiply(biginteger8).remainder(biginteger1).multiply(biginteger).remainder(biginteger1);
         BigInteger biginteger4 = biginteger8.multiply(biginteger).remainder(biginteger1);
         if (biginteger5.equals(spr_u2031_)) {
            return biginteger4;
         }

         BigInteger biginteger6;
         biginteger8 = biginteger6 = spr_u203C_;

         while (spr_u2538__u2020_/* $VF was: spr┸† */(biginteger8, biginteger1) == 1) {
            biginteger8 = biginteger6 = biginteger6.add(spr_u2031_);
         }

         biginteger2 = biginteger3.multiply(spr_u203C_).add(spr_u2031_);
         BigInteger biginteger7 = biginteger6.modPow(biginteger2, biginteger1);

         for (BigInteger biginteger9 = biginteger5;
            biginteger9.compareTo(spr_u2031_) == 1;
            biginteger9 = biginteger5 = biginteger5.multiply(biginteger7).mod(biginteger1)
         ) {
            biginteger3 = biginteger5;
            i = j;
            j = 0L;

            for (BigInteger biginteger10 = biginteger3; !biginteger10.equals(spr_u2031_); biginteger10 = biginteger3) {
               biginteger3 = biginteger3.multiply(biginteger3).mod(biginteger1);
               j++;
            }

            if ((i = i - j) == 0L) {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, sprcxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("]y3gfwwdrbzu3dvezrfs)6"))
                     .append(biginteger)
                     .append(sprogf.spr_u2156__u201C_/* $VF was: spr⅖“ */("2c"))
                     .append(biginteger1)
                     .toString()
               );
            }

            biginteger2 = spr_u2031_;

            long k;
            for (long l = k = 0L; l < i - 1L; l = ++k) {
               biginteger2 = biginteger2.shiftLeft(1);
            }

            biginteger7 = biginteger7.modPow(biginteger2, biginteger1);
            biginteger4 = biginteger4.multiply(biginteger7).remainder(biginteger1);
            biginteger7 = biginteger7.multiply(biginteger7).remainder(biginteger1);
         }

         return biginteger4;
      }
   }

   public static int spr_uFEFF__u2014__u2020_/* $VF was: spr﻿—† */(int i, int j) {
      int k = i % j;
      int l = 1;
      if (k == 0) {
         throw new IllegalArgumentException(
            i
               + sprcxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("6ze3x|b3w}6vzv{vxg6|p3L<>")
               + j
               + sprogf.spr_u2156__u201C_/* $VF was: spr⅖“ */("Dj@i%cw7>*mcp,jcs&\u007f-w-y%k/>7qc},s3k7{cw7mcq1z&lm")
         );
      }

      for (int i1 = k; i1 != 1; i1 = k) {
         if ((k = (k = k * i) % j) < 0) {
            k += j;
         }

         l++;
      }

      return l;
   }

   public static int spr_u2579__u2020_/* $VF was: spr╹† */(int i, int j, int k) {
      if (k > 0 && k * k <= Integer.MAX_VALUE && j >= 0) {
         int l = 1;
         i = (i % k + k) % k;

         for (int i1 = j; i1 > 0; i1 = j >>>= 1) {
            if ((j & 1) == 1) {
               l = l * i % k;
            }

            i = i * i % k;
         }

         return l;
      } else {
         return 0;
      }
   }

   public static int spr_u2551__u2021_/* $VF was: spr║‡ */(int i) {
      int j = 0;

      for (int k = i; k != 0; k = i >>>= 1) {
         j += i & 1;
      }

      return j;
   }

   static {
      int[] aint = new int[12];
      boolean flag = true;
      aint[0] = 3;
      aint[1] = 5;
      aint[2] = 7;
      aint[3] = 11;
      aint[4] = 13;
      aint[5] = 17;
      aint[6] = 19;
      aint[7] = 23;
      aint[8] = 29;
      aint[9] = 31;
      aint[10] = 37;
      aint[11] = 41;
      spr_u2020_ = aint;
      aint = new int[8];
      flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 0;
      aint[3] = -1;
      aint[4] = 0;
      aint[5] = -1;
      aint[6] = 0;
      aint[7] = 1;
      spr_u201D_ = aint;
   }

   /** @deprecated */
   public static double spr_u2532__u2020_/* $VF was: spr┲† */(long i) {
      int j = spr_u2585__u2021_/* $VF was: spr▅‡ */(BigInteger.valueOf(i));
      long k = 1 << j;
      double d0 = spr_u258B__u2021_/* $VF was: spr▋‡ */((double)i / k);
      return j + d0;
   }

   public static boolean spr_u2544__u2020_/* $VF was: spr╄† */(int[] aint) {
      int i;
      for (int j = i = 1; j < aint.length; j = ++i) {
         if (aint[i - 1] >= aint[i]) {
            System.out
               .println(
                  new StringBuilder()
                     .insert(0, sprcxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("rM"))
                     .append(i - 1)
                     .append(sprogf.spr_u2156__u201C_/* $VF was: spr⅖“ */("Cc#c"))
                     .append(aint[i - 1])
                     .append(sprcxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("3(.6"))
                     .append(aint[i])
                     .append(sprogf.spr_u2156__u201C_/* $VF was: spr⅖“ */("c#c\u007f\u0018"))
                     .append(i)
                     .append("]")
                     .toString()
               );
            return false;
         }
      }

      return true;
   }

   public static BigInteger spr_u253A__u2020_/* $VF was: spr┺† */(BigInteger biginteger) {
      if (spr_u201C_ == null) {
         spr_u201C_ = new SecureRandom();
      }

      return spr_u2534__u2021_/* $VF was: spr┴‡ */(biginteger, spr_u201C_);
   }

   public static BigInteger spr_u250F__u2020_/* $VF was: spr┏† */(byte[] abyte, int i, int j) {
      byte[] abyte2 = new byte[j + 1];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      abyte1[0] = 0;
      System.arraycopy(abyte, i, abyte1, 1, j);
      return new BigInteger(abyte1);
   }

   public static float spr_u254B__u2020_/* $VF was: spr╋† */(int i, int j) {
      float f = i / j;
      float f1 = 0.0F;
      int k = 0;

      for (float f3 = f1; Math.abs(f3 - f) > 1.0E-4; f3 = f1) {
         float f2;
         f3 = f2 = spr_u2587__u2020_/* $VF was: spr▇† */(f, j);

         while (Float.isInfinite(f3)) {
            f3 = f2 = spr_u2587__u2020_/* $VF was: spr▇† */(f = (f + f1) / 2.0F, j);
         }

         k++;
         f1 = f;
         f = f1 - (f2 - i) / (j * spr_u2587__u2020_/* $VF was: spr▇† */(f1, j - 1));
      }

      return f;
   }

   public static void main(String[] astring) {
      System.out.println(sprcxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("gs`b"));
      System.out.println(spr_u2591__u2021_/* $VF was: spr░‡ */(10.0F));
      System.out.println(sprogf.spr_u2156__u201C_/* $VF was: spr⅖“ */("7{0jq"));
   }

   public static long spr_u2583__u2020_/* $VF was: spr▃† */(long i, long j) {
      return BigInteger.valueOf(i).modInverse(BigInteger.valueOf(j)).longValue();
   }

   public static BigInteger spr_u25A7__u2021_/* $VF was: spr▧‡ */(long i) {
      boolean flag = false;
      long k = 0L;
      if (i <= 1L) {
         return BigInteger.valueOf(2L);
      }

      if (i == 2L) {
         return BigInteger.valueOf(3L);
      }

      long j;
      long j1 = j = i + 1L + (i & 1L);

      while (j1 <= i << 1 && !flag) {
         long l;
         for (long i1 = l = 3L; i1 <= j >> 1 && !flag; i1 = l += 2L) {
            if (j % l == 0L) {
               flag = true;
            }
         }

         if (flag) {
            flag = false;
            j1 = j;
         } else {
            k = j;
            flag = true;
            j1 = j;
         }

         j1 = j = j1 + 2L;
      }

      return BigInteger.valueOf(k);
   }

   public static BigInteger[] spr_u258A__u2020_/* $VF was: spr▊† */(BigInteger[] abiginteger, BigInteger biginteger) {
      BigInteger[] abiginteger2 = new BigInteger[abiginteger.length];
      boolean flag = true;
      BigInteger[] abiginteger1 = abiginteger2;

      int i;
      for (int j = i = 0; j < abiginteger.length; j = i) {
         int k = i;
         BigInteger biginteger1 = spr_u253B__u2021_/* $VF was: spr┻‡ */(abiginteger[i], biginteger);
         i++;
         abiginteger1[k] = biginteger1;
      }

      return abiginteger1;
   }

   public static BigInteger spr_u2156__u2021_/* $VF was: spr⅖‡ */(BigInteger[] abiginteger) {
      int i = abiginteger.length;
      BigInteger biginteger = abiginteger[0];

      int j;
      for (int k = j = 1; k < i; k = j) {
         BigInteger biginteger1 = biginteger.gcd(abiginteger[j]);
         BigInteger biginteger2 = biginteger.multiply(abiginteger[j]);
         j++;
         biginteger = biginteger2.divide(biginteger1);
      }

      return biginteger;
   }

   public static long spr_u2550__u2021_/* $VF was: spr═‡ */(long i, int j) {
      long k = 1L;

      for (int l = j; l > 0; l = j >>>= 1) {
         if ((j & 1) == 1) {
            k *= i;
         }

         i *= i;
      }

      return k;
   }

   public static int spr_u258C__u2020_/* $VF was: spr▌† */(BigInteger biginteger) {
      int i = 0;

      BigInteger biginteger1;
      for (BigInteger biginteger2 = biginteger1 = spr_u2031_; biginteger2.compareTo(biginteger) < 0; biginteger1 = biginteger2) {
         biginteger2 = biginteger1.shiftLeft(1);
         i++;
      }

      return i;
   }

   public static int spr_u215B__u2021_/* $VF was: spr⅛‡ */(int i, int j) {
      return BigInteger.valueOf(i).modInverse(BigInteger.valueOf(j)).intValue();
   }

   public static long spr_u2502__u2020_/* $VF was: spr│† */(long i, long j) {
      long k;
      if ((k = i % j) < 0L) {
         k += j;
      }

      return k;
   }

   public static BigInteger spr_u258D__u2021_/* $VF was: spr▍‡ */(BigInteger biginteger, int i) {
      if (biginteger.signum() >= 0 && biginteger.signum() != 0 && !biginteger.equals(spr_u2031_)) {
         BigInteger biginteger1;
         if (!(biginteger1 = biginteger.add(spr_u2031_)).testBit(0)) {
            biginteger1 = biginteger1.add(spr_u2031_);
         }

         BigInteger biginteger2 = biginteger1;

         while (true) {
            long j;
            while (
               biginteger2.bitLength() <= 6
                  || (j = biginteger1.remainder(BigInteger.valueOf(152125131763605L)).longValue()) % 3L != 0L
                     && j % 5L != 0L
                     && j % 7L != 0L
                     && j % 11L != 0L
                     && j % 13L != 0L
                     && j % 17L != 0L
                     && j % 19L != 0L
                     && j % 23L != 0L
                     && j % 29L != 0L
                     && j % 31L != 0L
                     && j % 37L != 0L
                     && j % 41L != 0L
            ) {
               if (biginteger1.bitLength() < 4) {
                  return biginteger1;
               }

               if (biginteger1.isProbablePrime(i)) {
                  return biginteger1;
               }

               biginteger2 = biginteger1 = biginteger1.add(spr_u203C_);
            }

            biginteger2 = biginteger1 = biginteger1.add(spr_u203C_);
         }
      } else {
         return spr_u203C_;
      }
   }

   private static double spr_u258B__u2021_(double arg0) {
      double[] recoveredValue0 = new double[100];
      recoveredValue0[0] = 1.0D;
      recoveredValue0[1] = 0.5849625007211562D;
      recoveredValue0[2] = 0.32192809488736235D;
      recoveredValue0[3] = 0.16992500144231237D;
      recoveredValue0[4] = 0.0874628412503394D;
      recoveredValue0[5] = 0.044394119358453436D;
      recoveredValue0[6] = 0.02236781302845451D;
      recoveredValue0[7] = 0.01122725542325412D;
      recoveredValue0[8] = 0.005624549193878107D;
      recoveredValue0[9] = 0.0028150156070540383D;
      recoveredValue0[10] = 0.0014081943928083889D;
      recoveredValue0[11] = 0.0007042690112466433D;
      recoveredValue0[12] = 0.00035217748030102726D;
      recoveredValue0[13] = 0.00017609948644250602D;
      recoveredValue0[14] = 8.80524301221769e-05D;
      recoveredValue0[15] = 4.4026886827316716e-05D;
      recoveredValue0[16] = 2.2013611360340496e-05D;
      recoveredValue0[17] = 1.1006847667481442e-05D;
      recoveredValue0[18] = 5.503434330648604e-06D;
      recoveredValue0[19] = 2.751719789561283e-06D;
      recoveredValue0[20] = 1.375860550841138e-06D;
      recoveredValue0[21] = 6.879304394358497e-07D;
      recoveredValue0[22] = 3.4396526072176454e-07D;
      recoveredValue0[23] = 1.7198264061184464e-07D;
      recoveredValue0[24] = 8.599132286866321e-08D;
      recoveredValue0[25] = 4.299566207501687e-08D;
      recoveredValue0[26] = 2.1497831197679756e-08D;
      recoveredValue0[27] = 1.0748915638882709e-08D;
      recoveredValue0[28] = 5.374457829452062e-09D;
      recoveredValue0[29] = 2.687228917228708e-09D;
      recoveredValue0[30] = 1.3436144592400231e-09D;
      recoveredValue0[31] = 6.718072297764289e-10D;
      recoveredValue0[32] = 3.3590361492731876e-10D;
      recoveredValue0[33] = 1.6795180747343547e-10D;
      recoveredValue0[34] = 8.397590373916176e-11D;
      recoveredValue0[35] = 4.1987951870191886e-11D;
      recoveredValue0[36] = 2.0993975935248694e-11D;
      recoveredValue0[37] = 1.0496987967662534e-11D;
      recoveredValue0[38] = 5.2484939838408146e-12D;
      recoveredValue0[39] = 2.624246991922794e-12D;
      recoveredValue0[40] = 1.3121234959619935e-12D;
      recoveredValue0[41] = 6.56061747981146e-13D;
      recoveredValue0[42] = 3.2803087399061026e-13D;
      recoveredValue0[43] = 1.6401543699531447e-13D;
      recoveredValue0[44] = 8.200771849765956e-14D;
      recoveredValue0[45] = 4.1003859248830365e-14D;
      recoveredValue0[46] = 2.0501929624415328e-14D;
      recoveredValue0[47] = 1.02509648122077e-14D;
      recoveredValue0[48] = 5.1254824061038595e-15D;
      recoveredValue0[49] = 2.5627412030519317e-15D;
      recoveredValue0[50] = 1.2813706015259665e-15D;
      recoveredValue0[51] = 6.406853007629834e-16D;
      recoveredValue0[52] = 3.203426503814917e-16D;
      recoveredValue0[53] = 1.6017132519074588e-16D;
      recoveredValue0[54] = 8.008566259537294e-17D;
      recoveredValue0[55] = 4.004283129768647e-17D;
      recoveredValue0[56] = 2.0021415648843235e-17D;
      recoveredValue0[57] = 1.0010707824421618e-17D;
      recoveredValue0[58] = 5.005353912210809e-18D;
      recoveredValue0[59] = 2.5026769561054044e-18D;
      recoveredValue0[60] = 1.2513384780527022e-18D;
      recoveredValue0[61] = 6.256692390263511e-19D;
      recoveredValue0[62] = 3.1283461951317555e-19D;
      recoveredValue0[63] = 1.5641730975658778e-19D;
      recoveredValue0[64] = 7.820865487829389e-20D;
      recoveredValue0[65] = 3.9104327439146944e-20D;
      recoveredValue0[66] = 1.9552163719573472e-20D;
      recoveredValue0[67] = 9.776081859786736e-21D;
      recoveredValue0[68] = 4.888040929893368e-21D;
      recoveredValue0[69] = 2.444020464946684e-21D;
      recoveredValue0[70] = 1.222010232473342e-21D;
      recoveredValue0[71] = 6.11005116236671e-22D;
      recoveredValue0[72] = 3.055025581183355e-22D;
      recoveredValue0[73] = 1.5275127905916775e-22D;
      recoveredValue0[74] = 7.637563952958387e-23D;
      recoveredValue0[75] = 3.818781976479194e-23D;
      recoveredValue0[76] = 1.909390988239597e-23D;
      recoveredValue0[77] = 9.546954941197984e-24D;
      recoveredValue0[78] = 4.773477470598992e-24D;
      recoveredValue0[79] = 2.386738735299496e-24D;
      recoveredValue0[80] = 1.193369367649748e-24D;
      recoveredValue0[81] = 5.96684683824874e-25D;
      recoveredValue0[82] = 2.98342341912437e-25D;
      recoveredValue0[83] = 1.491711709562185e-25D;
      recoveredValue0[84] = 7.458558547810925e-26D;
      recoveredValue0[85] = 3.7292792739054626e-26D;
      recoveredValue0[86] = 1.8646396369527313e-26D;
      recoveredValue0[87] = 9.323198184763657e-27D;
      recoveredValue0[88] = 4.661599092381828e-27D;
      recoveredValue0[89] = 2.330799546190914e-27D;
      recoveredValue0[90] = 1.165399773095457e-27D;
      recoveredValue0[91] = 5.826998865477285e-28D;
      recoveredValue0[92] = 2.9134994327386427e-28D;
      recoveredValue0[93] = 1.4567497163693213e-28D;
      recoveredValue0[94] = 7.283748581846607e-29D;
      recoveredValue0[95] = 3.6418742909233034e-29D;
      recoveredValue0[96] = 1.8209371454616517e-29D;
      recoveredValue0[97] = 9.104685727308258e-30D;
      recoveredValue0[98] = 4.552342863654129e-30D;
      recoveredValue0[99] = 2.2761714318270646e-30D;
      double[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 53;
      double recoveredValue3 = 1.0D;
      double recoveredValue4 = 0.0D;
      double recoveredValue5 = 1.0D;
      int recoveredValue6 = 0;
      double recoveredValue7 = (double)(recoveredValue3);
      double recoveredValue8 = (double)(recoveredValue4);
      double recoveredValue9 = (double)(recoveredValue5);
      int recoveredValue10 = (int)(recoveredValue6);
      int recoveredValue11 = (int)(0);
      looprecoveredValue12: while (true) {
         if (recoveredValue11 >= recoveredValue2) {
            return (double)(recoveredValue8);
         } else {
            double recoveredValue13 = (recoveredValue7 * recoveredValue9);
            double recoveredValue14 = (recoveredValue7 + recoveredValue13);
            double recoveredValue15 = recoveredValue14;
            int recoveredValue16 = (recoveredValue14 < arg0 ? -1 : recoveredValue14 == arg0 ? 0 : 1);
            if (recoveredValue16 > 0) {
               int recoveredValue17 = recoveredValue10 + (1);
               double recoveredValue18 = (recoveredValue9 * 0.5D);
               double recoveredValue19 = recoveredValue18;
               double recoveredValue20 = (double)(recoveredValue7);
               double recoveredValue21 = (double)(recoveredValue8);
               double recoveredValue22 = (double)(recoveredValue19);
               int recoveredValue23 = (int)(recoveredValue17);
               int recoveredValue24 = (int)(recoveredValue17);
               recoveredValue7 = recoveredValue20;
               recoveredValue8 = recoveredValue21;
               recoveredValue9 = recoveredValue22;
               recoveredValue10 = recoveredValue23;
               recoveredValue11 = recoveredValue24;
               continue looprecoveredValue12;
            } else {
               double recoveredValue25 = recoveredValue15;
               double recoveredValue26 = recoveredValue1[recoveredValue10];
               double recoveredValue27 = (recoveredValue8 + recoveredValue26);
               double recoveredValue28 = recoveredValue27;
               int recoveredValue29 = recoveredValue10 + (1);
               double recoveredValue30 = (recoveredValue9 * 0.5D);
               double recoveredValue31 = recoveredValue30;
               double recoveredValue32 = (double)(recoveredValue25);
               double recoveredValue33 = (double)(recoveredValue28);
               double recoveredValue34 = (double)(recoveredValue31);
               int recoveredValue35 = (int)(recoveredValue29);
               int recoveredValue36 = (int)(recoveredValue29);
               recoveredValue7 = recoveredValue32;
               recoveredValue8 = recoveredValue33;
               recoveredValue9 = recoveredValue34;
               recoveredValue10 = recoveredValue35;
               recoveredValue11 = recoveredValue36;
               continue looprecoveredValue12;
            }
         }
      }
   }
}
