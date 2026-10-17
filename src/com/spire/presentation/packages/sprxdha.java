package com.spire.presentation.packages;

public class sprxdha {
   public static final int spr_u00AE_ = 16;
   public static final int spr_u00A9_ = 2;
   public static final int spr_u2019_ = 1;
   private static final sprusca spr_u00B6_;
   public static final int spr_u201C_ = 32;
   public static byte[] spr_u2018_;
   public static final int spr_u2020_ = 128;
   public static final int spr_u2026_ = 4;
   public static char[] spr_u203C_;
   public static final int spr_u201D_ = 8;
   public static final int spr_u2031_ = 64;

   public static boolean spr_u2328__u21A1__uFEFF__u2014_/* $VF was: spr⌨↡﻿— */(int i) {
      return i > 0 && i < spr_u2018_.length && (spr_u2018_[i] & 255 & 16) != 0;
   }

   public static boolean spr_u215A__uFE3C__uFEFF__u2014_/* $VF was: spr⅚︼﻿— */(char i) {
      return i == 60 || i == 38 || i == 37;
   }

   public static boolean spr_u2153__u203B__uFEFF__u2014_/* $VF was: spr⅓※﻿— */(int i) {
      return i > 0 && i < spr_u2018_.length && (spr_u2018_[i] & 255 & 32) != 0;
   }

   public static boolean spr_u25A8__uFE3C__uFEFF__u2014_/* $VF was: spr▨︼﻿— */(String s, sprcqq[] asprcqq) {
      asprcqq[0] = null;
      if (s.length() == 0) {
         boolean flag1 = false;
         asprcqq[0] = new spryyga(
            sprzuy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ":':\u0005\u0019\u0001T\u0007\u0015\nT\n\u001b\u0010T\u0006\u0011D\u0015\nT\u0001\u0019\u0014\u0000\u001dT\u0017\u0000\u0016\u001d\n\u0013"
            ),
            null
         );
         return false;
      }

      char c0;
      if (!spr_u2159__uFE3C__uFEFF__u2014_/* $VF was: spr⅙︼﻿— */(c0 = s.charAt(0))) {
         Object[] aobject = new Object[3];
         boolean flag = true;
         aobject[0] = spruin.spr_u2156__u201C_/* $VF was: spr⅖“ */("1p\u00008\u0006p\u0004j\u0004{\u0011}\u00178B");
         aobject[1] = c0;
         aobject[2] = sprzuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("SD\u0017\u0005\u001a\n\u001b\u0010T\u0017\u0000\u0005\u0006\u0010T\u0005T*7*\u0015\t\u0011");
         asprcqq[0] = new spryyga(sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject), null);
         return false;
      }

      int i;
      for (int j = i = 1; j < s.length(); j = ++i) {
         if (!spr_u2511__u06E9__uFEFF__u2014_/* $VF was: spr┑۩﻿— */(c0 = s.charAt(i))) {
            Object[] aobject1 = new Object[3];
            boolean flag2 = true;
            aobject1[0] = spruin.spr_u2156__u201C_/* $VF was: spr⅖“ */("1p\u00008\u0006p\u0004j\u0004{\u0011}\u00178B");
            aobject1[1] = c0;
            aobject1[2] = sprzuy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "CT\r\u0007D\u001a\u000b\u0000D\u0015\b\u0018\u000b\u0003\u0001\u0010D\u001d\nT\u0005T*7*\u0015\t\u0011"
            );
            asprcqq[0] = new spryyga(sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject1), null);
            return false;
         }
      }

      return true;
   }

   public static boolean spr_u244A__uFE3B_/* $VF was: spr⑊︻ */(int i) {
      return i > 65535 ? i < 1114112 : i > 0 && (spr_u2018_[i] & 255 & 1) != 0;
   }

   public static boolean spr_u222C__u06E9__uFEFF__u2014_/* $VF was: spr∬۩﻿— */(int i) {
      return i > 0 && i < spr_u2018_.length && (spr_u2018_[i] & 255 & 4) != 0;
   }

   public static boolean spr_u21A0__u253B_/* $VF was: spr↠┻ */(char i) {
      return (spr_u2018_[i] & 255 & 2) != 0;
   }

   public static boolean spr_u2122__u21A1__uFEFF__u2014_/* $VF was: spr™↡﻿— */(String s, sprcqq[] asprcqq) {
      asprcqq[0] = null;
      if (s.length() == 0) {
         boolean flag = false;
         asprcqq[0] = new spryyga(spruin.spr_u2156__u201C_/* $VF was: spr⅖“ */("V(L*S VE{\u0004vEv\nlEz\u00008\u0004vE}\bh\u0011aEk\u0011j\fv\u0002"), null);
         return false;
      }

      int i;
      for (int j = i = 0; j < s.length(); j = ++i) {
         char c0;
         if (!spr_u2026__u21A1__uFEFF__u2014_/* $VF was: spr…↡﻿— */(c0 = s.charAt(i))) {
            Object[] aobject = new Object[3];
            boolean flag1 = true;
            aobject[0] = sprzuy.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \f\u0011D\u0017\f\u0015\u0016\u0015\u0007\u0000\u0001\u0006DS");
            aobject[1] = c0;
            aobject[2] = spruin.spr_u2156__u201C_/* $VF was: spr⅖“ */("B8\fkEv\nlEy\tt\no\u0000|Eq\u000b8\u00048+U1W.]+");
            asprcqq[0] = new spryyga(sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject), null);
            return false;
         }
      }

      return true;
   }

   public static boolean spr_u2019__u21A1__uFEFF__u2014_/* $VF was: spr’↡﻿— */(String s) {
      int i;
      char c0;
      if (s != null && (i = s.length()) > 0 && ((c0 = s.charAt(0)) >= 'A' && c0 <= 'Z' || c0 >= 'a' && c0 <= 'z')) {
         int j;
         for (int k = j = 1; k < i; k = ++j) {
            if (((c0 = s.charAt(j)) < 'A' || c0 > 'Z') && (c0 < 'a' || c0 > 'z') && (c0 < '0' || c0 > '9') && c0 != '.' && c0 != '_' && c0 != '-') {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean spr_u2153__u06E9__uFEFF__u2014_/* $VF was: spr⅓۩﻿— */(int i) {
      return !spr_u244A__uFE3B_/* $VF was: spr⑊︻ */(i);
   }

   public static boolean spr_u2121__u06E9__uFEFF__u2014_/* $VF was: spr℡۩﻿— */(char i) {
      return (spr_u2018_[i] & 255 & 32) != 0;
   }

   public static boolean spr_u2511__u06E9__uFEFF__u2014_/* $VF was: spr┑۩﻿— */(char i) {
      return (spr_u2018_[i] & 255 & 128) != 0;
   }

   public static boolean spr_u2554__u06E9__uFEFF__u2014_/* $VF was: spr╔۩﻿— */(int i) {
      return i > 0 && i < spr_u2018_.length && (i == 60 || i == 38 || i == 37);
   }

   public static int spr_u2446__u06E9__uFEFF__u2014_/* $VF was: spr⑆۩﻿— */(String s) {
      switch (spr_u00B6_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:

            return 38;
         case 1:
            return 60;
         case 2:
            return 62;
         case 3:
            return 34;
         case 4:
            return 39;
         default:
            return -1;
      }
   }

   static {
      char[] achar = new char[4];
      achar[0] = 32;
      achar[1] = 10;
      achar[2] = 9;
      achar[3] = 13;
      spr_u203C_ = achar;
      byte[] abyte = new byte[65536];
      spr_u2018_ = abyte;
      int[] aint14 = new int[8];
      aint14[0] = 9;
      aint14[1] = 10;
      aint14[2] = 13;
      aint14[3] = 13;
      aint14[4] = 32;
      aint14[5] = 55295;
      aint14[6] = 57344;
      aint14[7] = 65533;
      int[] aint = aint14;
      aint14 = new int[4];
      aint14[0] = 32;
      aint14[1] = 9;
      aint14[2] = 13;
      aint14[3] = 10;
      int[] aint1 = aint14;
      aint14 = new int[2];
      aint14[0] = 45;
      aint14[1] = 46;
      int[] aint2 = aint14;
      aint14 = new int[2];
      aint14[0] = 58;
      aint14[1] = 95;
      int[] aint3 = aint14;
      aint14 = new int[9];
      aint14[0] = 10;
      aint14[1] = 13;
      aint14[2] = 32;
      aint14[3] = 33;
      aint14[4] = 35;
      aint14[5] = 36;
      aint14[6] = 37;
      aint14[7] = 61;
      aint14[8] = 95;
      int[] aint4 = aint14;
      aint14 = new int[6];
      aint14[0] = 39;
      aint14[1] = 59;
      aint14[2] = 63;
      aint14[3] = 90;
      aint14[4] = 97;
      aint14[5] = 122;
      int[] aint5 = aint14;
      aint14 = new int[302];
      aint14[0] = 65;
      aint14[1] = 90;
      aint14[2] = 97;
      aint14[3] = 122;
      aint14[4] = 192;
      aint14[5] = 214;
      aint14[6] = 216;
      aint14[7] = 246;
      aint14[8] = 248;
      aint14[9] = 305;
      aint14[10] = 308;
      aint14[11] = 318;
      aint14[12] = 321;
      aint14[13] = 328;
      aint14[14] = 330;
      aint14[15] = 382;
      aint14[16] = 384;
      aint14[17] = 451;
      aint14[18] = 461;
      aint14[19] = 496;
      aint14[20] = 500;
      aint14[21] = 501;
      aint14[22] = 506;
      aint14[23] = 535;
      aint14[24] = 592;
      aint14[25] = 680;
      aint14[26] = 699;
      aint14[27] = 705;
      aint14[28] = 904;
      aint14[29] = 906;
      aint14[30] = 910;
      aint14[31] = 929;
      aint14[32] = 931;
      aint14[33] = 974;
      aint14[34] = 976;
      aint14[35] = 982;
      aint14[36] = 994;
      aint14[37] = 1011;
      aint14[38] = 1025;
      aint14[39] = 1036;
      aint14[40] = 1038;
      aint14[41] = 1103;
      aint14[42] = 1105;
      aint14[43] = 1116;
      aint14[44] = 1118;
      aint14[45] = 1153;
      aint14[46] = 1168;
      aint14[47] = 1220;
      aint14[48] = 1223;
      aint14[49] = 1224;
      aint14[50] = 1227;
      aint14[51] = 1228;
      aint14[52] = 1232;
      aint14[53] = 1259;
      aint14[54] = 1262;
      aint14[55] = 1269;
      aint14[56] = 1272;
      aint14[57] = 1273;
      aint14[58] = 1329;
      aint14[59] = 1366;
      aint14[60] = 1377;
      aint14[61] = 1414;
      aint14[62] = 1488;
      aint14[63] = 1514;
      aint14[64] = 1520;
      aint14[65] = 1522;
      aint14[66] = 1569;
      aint14[67] = 1594;
      aint14[68] = 1601;
      aint14[69] = 1610;
      aint14[70] = 1649;
      aint14[71] = 1719;
      aint14[72] = 1722;
      aint14[73] = 1726;
      aint14[74] = 1728;
      aint14[75] = 1742;
      aint14[76] = 1744;
      aint14[77] = 1747;
      aint14[78] = 1765;
      aint14[79] = 1766;
      aint14[80] = 2309;
      aint14[81] = 2361;
      aint14[82] = 2392;
      aint14[83] = 2401;
      aint14[84] = 2437;
      aint14[85] = 2444;
      aint14[86] = 2447;
      aint14[87] = 2448;
      aint14[88] = 2451;
      aint14[89] = 2472;
      aint14[90] = 2474;
      aint14[91] = 2480;
      aint14[92] = 2486;
      aint14[93] = 2489;
      aint14[94] = 2524;
      aint14[95] = 2525;
      aint14[96] = 2527;
      aint14[97] = 2529;
      aint14[98] = 2544;
      aint14[99] = 2545;
      aint14[100] = 2565;
      aint14[101] = 2570;
      aint14[102] = 2575;
      aint14[103] = 2576;
      aint14[104] = 2579;
      aint14[105] = 2600;
      aint14[106] = 2602;
      aint14[107] = 2608;
      aint14[108] = 2610;
      aint14[109] = 2611;
      aint14[110] = 2613;
      aint14[111] = 2614;
      aint14[112] = 2616;
      aint14[113] = 2617;
      aint14[114] = 2649;
      aint14[115] = 2652;
      aint14[116] = 2674;
      aint14[117] = 2676;
      aint14[118] = 2693;
      aint14[119] = 2699;
      aint14[120] = 2703;
      aint14[121] = 2705;
      aint14[122] = 2707;
      aint14[123] = 2728;
      aint14[124] = 2730;
      aint14[125] = 2736;
      aint14[126] = 2738;
      aint14[127] = 2739;
      aint14[128] = 2741;
      aint14[129] = 2745;
      aint14[130] = 2821;
      aint14[131] = 2828;
      aint14[132] = 2831;
      aint14[133] = 2832;
      aint14[134] = 2835;
      aint14[135] = 2856;
      aint14[136] = 2858;
      aint14[137] = 2864;
      aint14[138] = 2866;
      aint14[139] = 2867;
      aint14[140] = 2870;
      aint14[141] = 2873;
      aint14[142] = 2908;
      aint14[143] = 2909;
      aint14[144] = 2911;
      aint14[145] = 2913;
      aint14[146] = 2949;
      aint14[147] = 2954;
      aint14[148] = 2958;
      aint14[149] = 2960;
      aint14[150] = 2962;
      aint14[151] = 2965;
      aint14[152] = 2969;
      aint14[153] = 2970;
      aint14[154] = 2974;
      aint14[155] = 2975;
      aint14[156] = 2979;
      aint14[157] = 2980;
      aint14[158] = 2984;
      aint14[159] = 2986;
      aint14[160] = 2990;
      aint14[161] = 2997;
      aint14[162] = 2999;
      aint14[163] = 3001;
      aint14[164] = 3077;
      aint14[165] = 3084;
      aint14[166] = 3086;
      aint14[167] = 3088;
      aint14[168] = 3090;
      aint14[169] = 3112;
      aint14[170] = 3114;
      aint14[171] = 3123;
      aint14[172] = 3125;
      aint14[173] = 3129;
      aint14[174] = 3168;
      aint14[175] = 3169;
      aint14[176] = 3205;
      aint14[177] = 3212;
      aint14[178] = 3214;
      aint14[179] = 3216;
      aint14[180] = 3218;
      aint14[181] = 3240;
      aint14[182] = 3242;
      aint14[183] = 3251;
      aint14[184] = 3253;
      aint14[185] = 3257;
      aint14[186] = 3296;
      aint14[187] = 3297;
      aint14[188] = 3333;
      aint14[189] = 3340;
      aint14[190] = 3342;
      aint14[191] = 3344;
      aint14[192] = 3346;
      aint14[193] = 3368;
      aint14[194] = 3370;
      aint14[195] = 3385;
      aint14[196] = 3424;
      aint14[197] = 3425;
      aint14[198] = 3585;
      aint14[199] = 3630;
      aint14[200] = 3634;
      aint14[201] = 3635;
      aint14[202] = 3648;
      aint14[203] = 3653;
      aint14[204] = 3713;
      aint14[205] = 3714;
      aint14[206] = 3719;
      aint14[207] = 3720;
      aint14[208] = 3732;
      aint14[209] = 3735;
      aint14[210] = 3737;
      aint14[211] = 3743;
      aint14[212] = 3745;
      aint14[213] = 3747;
      aint14[214] = 3754;
      aint14[215] = 3755;
      aint14[216] = 3757;
      aint14[217] = 3758;
      aint14[218] = 3762;
      aint14[219] = 3763;
      aint14[220] = 3776;
      aint14[221] = 3780;
      aint14[222] = 3904;
      aint14[223] = 3911;
      aint14[224] = 3913;
      aint14[225] = 3945;
      aint14[226] = 4256;
      aint14[227] = 4293;
      aint14[228] = 4304;
      aint14[229] = 4342;
      aint14[230] = 4354;
      aint14[231] = 4355;
      aint14[232] = 4357;
      aint14[233] = 4359;
      aint14[234] = 4363;
      aint14[235] = 4364;
      aint14[236] = 4366;
      aint14[237] = 4370;
      aint14[238] = 4436;
      aint14[239] = 4437;
      aint14[240] = 4447;
      aint14[241] = 4449;
      aint14[242] = 4461;
      aint14[243] = 4462;
      aint14[244] = 4466;
      aint14[245] = 4467;
      aint14[246] = 4526;
      aint14[247] = 4527;
      aint14[248] = 4535;
      aint14[249] = 4536;
      aint14[250] = 4540;
      aint14[251] = 4546;
      aint14[252] = 7680;
      aint14[253] = 7835;
      aint14[254] = 7840;
      aint14[255] = 7929;
      aint14[256] = 7936;
      aint14[257] = 7957;
      aint14[258] = 7960;
      aint14[259] = 7965;
      aint14[260] = 7968;
      aint14[261] = 8005;
      aint14[262] = 8008;
      aint14[263] = 8013;
      aint14[264] = 8016;
      aint14[265] = 8023;
      aint14[266] = 8031;
      aint14[267] = 8061;
      aint14[268] = 8064;
      aint14[269] = 8116;
      aint14[270] = 8118;
      aint14[271] = 8124;
      aint14[272] = 8130;
      aint14[273] = 8132;
      aint14[274] = 8134;
      aint14[275] = 8140;
      aint14[276] = 8144;
      aint14[277] = 8147;
      aint14[278] = 8150;
      aint14[279] = 8155;
      aint14[280] = 8160;
      aint14[281] = 8172;
      aint14[282] = 8178;
      aint14[283] = 8180;
      aint14[284] = 8182;
      aint14[285] = 8188;
      aint14[286] = 8490;
      aint14[287] = 8491;
      aint14[288] = 8576;
      aint14[289] = 8578;
      aint14[290] = 12353;
      aint14[291] = 12436;
      aint14[292] = 12449;
      aint14[293] = 12538;
      aint14[294] = 12549;
      aint14[295] = 12588;
      aint14[296] = 44032;
      aint14[297] = 55203;
      aint14[298] = 12321;
      aint14[299] = 12329;
      aint14[300] = 19968;
      aint14[301] = 40869;
      int[] aint6 = aint14;
      aint14 = new int[53];
      aint14[0] = 902;
      aint14[1] = 908;
      aint14[2] = 986;
      aint14[3] = 988;
      aint14[4] = 990;
      aint14[5] = 992;
      aint14[6] = 1369;
      aint14[7] = 1749;
      aint14[8] = 2365;
      aint14[9] = 2482;
      aint14[10] = 2654;
      aint14[11] = 2701;
      aint14[12] = 2749;
      aint14[13] = 2784;
      aint14[14] = 2877;
      aint14[15] = 2972;
      aint14[16] = 3294;
      aint14[17] = 3632;
      aint14[18] = 3716;
      aint14[19] = 3722;
      aint14[20] = 3725;
      aint14[21] = 3749;
      aint14[22] = 3751;
      aint14[23] = 3760;
      aint14[24] = 3773;
      aint14[25] = 4352;
      aint14[26] = 4361;
      aint14[27] = 4412;
      aint14[28] = 4414;
      aint14[29] = 4416;
      aint14[30] = 4428;
      aint14[31] = 4430;
      aint14[32] = 4432;
      aint14[33] = 4441;
      aint14[34] = 4451;
      aint14[35] = 4453;
      aint14[36] = 4455;
      aint14[37] = 4457;
      aint14[38] = 4469;
      aint14[39] = 4510;
      aint14[40] = 4520;
      aint14[41] = 4523;
      aint14[42] = 4538;
      aint14[43] = 4587;
      aint14[44] = 4592;
      aint14[45] = 4601;
      aint14[46] = 8025;
      aint14[47] = 8027;
      aint14[48] = 8029;
      aint14[49] = 8126;
      aint14[50] = 8486;
      aint14[51] = 8494;
      aint14[52] = 12295;
      int[] aint7 = aint14;
      aint14 = new int[132];
      aint14[0] = 768;
      aint14[1] = 837;
      aint14[2] = 864;
      aint14[3] = 865;
      aint14[4] = 1155;
      aint14[5] = 1158;
      aint14[6] = 1425;
      aint14[7] = 1441;
      aint14[8] = 1443;
      aint14[9] = 1465;
      aint14[10] = 1467;
      aint14[11] = 1469;
      aint14[12] = 1473;
      aint14[13] = 1474;
      aint14[14] = 1611;
      aint14[15] = 1618;
      aint14[16] = 1750;
      aint14[17] = 1756;
      aint14[18] = 1757;
      aint14[19] = 1759;
      aint14[20] = 1760;
      aint14[21] = 1764;
      aint14[22] = 1767;
      aint14[23] = 1768;
      aint14[24] = 1770;
      aint14[25] = 1773;
      aint14[26] = 2305;
      aint14[27] = 2307;
      aint14[28] = 2366;
      aint14[29] = 2380;
      aint14[30] = 2385;
      aint14[31] = 2388;
      aint14[32] = 2402;
      aint14[33] = 2403;
      aint14[34] = 2433;
      aint14[35] = 2435;
      aint14[36] = 2496;
      aint14[37] = 2500;
      aint14[38] = 2503;
      aint14[39] = 2504;
      aint14[40] = 2507;
      aint14[41] = 2509;
      aint14[42] = 2530;
      aint14[43] = 2531;
      aint14[44] = 2624;
      aint14[45] = 2626;
      aint14[46] = 2631;
      aint14[47] = 2632;
      aint14[48] = 2635;
      aint14[49] = 2637;
      aint14[50] = 2672;
      aint14[51] = 2673;
      aint14[52] = 2689;
      aint14[53] = 2691;
      aint14[54] = 2750;
      aint14[55] = 2757;
      aint14[56] = 2759;
      aint14[57] = 2761;
      aint14[58] = 2763;
      aint14[59] = 2765;
      aint14[60] = 2817;
      aint14[61] = 2819;
      aint14[62] = 2878;
      aint14[63] = 2883;
      aint14[64] = 2887;
      aint14[65] = 2888;
      aint14[66] = 2891;
      aint14[67] = 2893;
      aint14[68] = 2902;
      aint14[69] = 2903;
      aint14[70] = 2946;
      aint14[71] = 2947;
      aint14[72] = 3006;
      aint14[73] = 3010;
      aint14[74] = 3014;
      aint14[75] = 3016;
      aint14[76] = 3018;
      aint14[77] = 3021;
      aint14[78] = 3073;
      aint14[79] = 3075;
      aint14[80] = 3134;
      aint14[81] = 3140;
      aint14[82] = 3142;
      aint14[83] = 3144;
      aint14[84] = 3146;
      aint14[85] = 3149;
      aint14[86] = 3157;
      aint14[87] = 3158;
      aint14[88] = 3202;
      aint14[89] = 3203;
      aint14[90] = 3262;
      aint14[91] = 3268;
      aint14[92] = 3270;
      aint14[93] = 3272;
      aint14[94] = 3274;
      aint14[95] = 3277;
      aint14[96] = 3285;
      aint14[97] = 3286;
      aint14[98] = 3330;
      aint14[99] = 3331;
      aint14[100] = 3390;
      aint14[101] = 3395;
      aint14[102] = 3398;
      aint14[103] = 3400;
      aint14[104] = 3402;
      aint14[105] = 3405;
      aint14[106] = 3636;
      aint14[107] = 3642;
      aint14[108] = 3655;
      aint14[109] = 3662;
      aint14[110] = 3764;
      aint14[111] = 3769;
      aint14[112] = 3771;
      aint14[113] = 3772;
      aint14[114] = 3784;
      aint14[115] = 3789;
      aint14[116] = 3864;
      aint14[117] = 3865;
      aint14[118] = 3953;
      aint14[119] = 3972;
      aint14[120] = 3974;
      aint14[121] = 3979;
      aint14[122] = 3984;
      aint14[123] = 3989;
      aint14[124] = 3993;
      aint14[125] = 4013;
      aint14[126] = 4017;
      aint14[127] = 4023;
      aint14[128] = 8400;
      aint14[129] = 8412;
      aint14[130] = 12330;
      aint14[131] = 12335;
      int[] aint8 = aint14;
      aint14 = new int[29];
      aint14[0] = 1471;
      aint14[1] = 1476;
      aint14[2] = 1648;
      aint14[3] = 2364;
      aint14[4] = 2381;
      aint14[5] = 2492;
      aint14[6] = 2494;
      aint14[7] = 2495;
      aint14[8] = 2519;
      aint14[9] = 2562;
      aint14[10] = 2620;
      aint14[11] = 2622;
      aint14[12] = 2623;
      aint14[13] = 2748;
      aint14[14] = 2876;
      aint14[15] = 3031;
      aint14[16] = 3415;
      aint14[17] = 3633;
      aint14[18] = 3761;
      aint14[19] = 3893;
      aint14[20] = 3895;
      aint14[21] = 3897;
      aint14[22] = 3902;
      aint14[23] = 3903;
      aint14[24] = 3991;
      aint14[25] = 4025;
      aint14[26] = 8417;
      aint14[27] = 12441;
      aint14[28] = 12442;
      int[] aint9 = aint14;
      aint14 = new int[30];
      aint14[0] = 48;
      aint14[1] = 57;
      aint14[2] = 1632;
      aint14[3] = 1641;
      aint14[4] = 1776;
      aint14[5] = 1785;
      aint14[6] = 2406;
      aint14[7] = 2415;
      aint14[8] = 2534;
      aint14[9] = 2543;
      aint14[10] = 2662;
      aint14[11] = 2671;
      aint14[12] = 2790;
      aint14[13] = 2799;
      aint14[14] = 2918;
      aint14[15] = 2927;
      aint14[16] = 3047;
      aint14[17] = 3055;
      aint14[18] = 3174;
      aint14[19] = 3183;
      aint14[20] = 3302;
      aint14[21] = 3311;
      aint14[22] = 3430;
      aint14[23] = 3439;
      aint14[24] = 3664;
      aint14[25] = 3673;
      aint14[26] = 3792;
      aint14[27] = 3801;
      aint14[28] = 3872;
      aint14[29] = 3881;
      int[] aint10 = aint14;
      aint14 = new int[6];
      aint14[0] = 12337;
      aint14[1] = 12341;
      aint14[2] = 12445;
      aint14[3] = 12446;
      aint14[4] = 12540;
      aint14[5] = 12542;
      int[] aint11 = aint14;
      aint14 = new int[8];
      aint14[0] = 183;
      aint14[1] = 720;
      aint14[2] = 721;
      aint14[3] = 903;
      aint14[4] = 1600;
      aint14[5] = 3654;
      aint14[6] = 3782;
      aint14[7] = 12293;
      int[] aint12 = aint14;
      aint14 = new int[5];
      aint14[0] = 60;
      aint14[1] = 38;
      aint14[2] = 10;
      aint14[3] = 13;
      aint14[4] = 93;
      int[] aint13 = aint14;

      byte b12;
      byte b0;
      for (byte b6 = (byte)(b0 = 0); b6 < aint.length; b6 = (byte)b0) {
         int i;
         for (int k1 = i = aint[b0]; k1 <= aint[b0 + 1]; k1 = i) {
            int j8 = i;
            b12 = (byte)(spr_u2018_[i] & 0xFF | 1 | 32);
            i++;
            spr_u2018_[j8] = b12;
         }

         b0 += 2;
      }

      for (int l1 = b0 = 0; l1 < aint13.length; l1 = b0) {
         int i5 = aint13[b0];
         b12 = (byte)(spr_u2018_[aint13[b0]] & 0xFF & -33);
         b0++;
         spr_u2018_[i5] = b12;
      }

      for (int i2 = b0 = 0; i2 < aint1.length; i2 = b0) {
         int j5 = aint1[b0];
         b12 = (byte)(spr_u2018_[aint1[b0]] & 0xFF | 2);
         b0++;
         spr_u2018_[j5] = b12;
      }

      for (int j2 = b0 = 0; j2 < aint3.length; j2 = b0) {
         int k5 = aint3[b0];
         b12 = (byte)(spr_u2018_[aint3[b0]] & 0xFF | 4 | 8 | 64 | 128);
         b0++;
         spr_u2018_[k5] = b12;
      }

      for (byte b7 = 0; b7 < aint6.length; b7 = b7) {
         int j;
         for (int k2 = j = aint6[b7]; k2 <= aint6[b7 + 1]; k2 = j) {
            int l5 = j;
            b12 = (byte)(spr_u2018_[j] & 0xFF | 4 | 8 | 64 | 128);
            j++;
            spr_u2018_[l5] = b12;
         }

         b7 += 2;
      }

      for (int l2 = b0 = 0; l2 < aint7.length; l2 = b0) {
         int i6 = aint7[b0];
         b12 = (byte)(spr_u2018_[aint7[b0]] & 0xFF | 4 | 8 | 64 | 128);
         b0++;
         spr_u2018_[i6] = b12;
      }

      for (int i3 = b0 = 0; i3 < aint2.length; i3 = b0) {
         int j6 = aint2[b0];
         b12 = (byte)(spr_u2018_[aint2[b0]] & 0xFF | 8 | 128);
         b0++;
         spr_u2018_[j6] = b12;
      }

      for (byte b8 = 0; b8 < aint10.length; b8 = b8) {
         int k;
         for (int j3 = k = aint10[b8]; j3 <= aint10[b8 + 1]; j3 = k) {
            int k6 = k;
            b12 = (byte)(spr_u2018_[k] & 0xFF | 8 | 128);
            k++;
            spr_u2018_[k6] = b12;
         }

         b8 += 2;
      }

      for (byte b9 = 0; b9 < aint8.length; b9 = b9) {
         int l;
         for (int k3 = l = aint8[b9]; k3 <= aint8[b9 + 1]; k3 = l) {
            int l6 = l;
            b12 = (byte)(spr_u2018_[l] & 0xFF | 8 | 128);
            l++;
            spr_u2018_[l6] = b12;
         }

         b9 += 2;
      }

      for (int l3 = b0 = 0; l3 < aint9.length; l3 = b0) {
         int i7 = aint9[b0];
         b12 = (byte)(spr_u2018_[aint9[b0]] & 0xFF | 8 | 128);
         b0++;
         spr_u2018_[i7] = b12;
      }

      for (byte b10 = 0; b10 < aint11.length; b10 = b10) {
         int i1;
         for (int i4 = i1 = aint11[b10]; i4 <= aint11[b10 + 1]; i4 = i1) {
            int j7 = i1;
            b12 = (byte)(spr_u2018_[i1] & 0xFF | 8 | 128);
            i1++;
            spr_u2018_[j7] = b12;
         }

         b10 += 2;
      }

      for (int j4 = b0 = 0; j4 < aint12.length; j4 = b0) {
         int k7 = aint12[b0];
         b12 = (byte)(spr_u2018_[aint12[b0]] & 0xFF | 8 | 128);
         b0++;
         spr_u2018_[k7] = b12;
      }

      spr_u2018_[58] = (byte)(spr_u2018_[58] & 0xFF & -193);

      for (int k4 = b0 = 0; k4 < aint4.length; k4 = b0) {
         int l7 = aint4[b0];
         b12 = (byte)(spr_u2018_[aint4[b0]] & 0xFF | 16);
         b0++;
         spr_u2018_[l7] = b12;
      }

      for (byte b11 = 0; b11 < aint5.length; b11 = b11) {
         int j1;
         for (int l4 = j1 = aint5[b11]; l4 <= aint5[b11 + 1]; l4 = j1) {
            int i8 = j1;
            b12 = (byte)(spr_u2018_[j1] & 0xFF | 16);
            j1++;
            spr_u2018_[i8] = b12;
         }

         b11 += 2;
      }

      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = sprzuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\t\u0004");
      astring[1] = "lt";
      astring[2] = spruin.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0011");
      astring[3] = sprzuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\u0001\u000b\u0000");
      astring[4] = spruin.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u0015w\u0016");
      spr_u00B6_ = new sprusca(astring);
   }

   public static boolean spr_u253C__u06E9__uFEFF__u2014_/* $VF was: spr┼۩﻿— */(String s) {
      if (s.length() == 0) {
         return false;
      }

      int i;
      for (int j = i = 0; j < s.length(); j = ++i) {
         if (!spr_u2026__u21A1__uFEFF__u2014_/* $VF was: spr…↡﻿— */(s.charAt(i))) {
            return false;
         }
      }

      return true;
   }

   public static boolean spr_u2538__u215C_/* $VF was: spr┸⅜ */(int i) {
      return i > 0 && i < spr_u2018_.length && (spr_u2018_[i] & 255 & 2) != 0;
   }

   public static boolean spr_u250B__u06E9__uFEFF__u2014_/* $VF was: spr┋۩﻿— */(char i) {
      return (spr_u2018_[i] & 255 & 4) != 0;
   }

   public static boolean spr_u2326__u06E9__uFEFF__u2014_/* $VF was: spr⌦۩﻿— */(int i) {
      return i > 0 && i < spr_u2018_.length && (spr_u2018_[i] & 255 & 128) != 0;
   }

   public static boolean spr_u00A9__u06E9__uFEFF__u2014_/* $VF was: spr©۩﻿— */(char i) {
      return !spr_u2515__u06E9__uFEFF__u2014_/* $VF was: spr┕۩﻿— */((char)i);
   }

   public static boolean spr_u258B__u06E9__uFEFF__u2014_/* $VF was: spr▋۩﻿— */(String s, sprcqq[] asprcqq) {
      asprcqq[0] = null;
      if (s.length() == 0) {
         boolean flag1 = false;
         asprcqq[0] = new spryyga(
            sprzuy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ":\u0005\u0019\u0001T\u0007\u0015\nT\n\u001b\u0010T\u0006\u0011D\u0015\nT\u0001\u0019\u0014\u0000\u001dT\u0017\u0000\u0016\u001d\n\u0013"
            ),
            null
         );
         return false;
      }

      char c0;
      if (!spr_u250B__u06E9__uFEFF__u2014_/* $VF was: spr┋۩﻿— */(c0 = s.charAt(0))) {
         Object[] aobject = new Object[3];
         boolean flag = true;
         aobject[0] = spruin.spr_u2156__u201C_/* $VF was: spr⅖“ */("1p\u00008\u0006p\u0004j\u0004{\u0011}\u00178B");
         aobject[1] = c0;
         aobject[2] = sprzuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("SD\u0017\u0005\u001a\n\u001b\u0010T\u0017\u0000\u0005\u0006\u0010T\u0005T*\u0015\t\u0011");
         asprcqq[0] = new spryyga(sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject), null);
         return false;
      }

      int i;
      for (int j = i = 1; j < s.length(); j = ++i) {
         if (!spr_u2026__u21A1__uFEFF__u2014_/* $VF was: spr…↡﻿— */(c0 = s.charAt(i))) {
            Object[] aobject1 = new Object[3];
            boolean flag2 = true;
            aobject1[0] = spruin.spr_u2156__u201C_/* $VF was: spr⅖“ */("1p\u00008\u0006p\u0004j\u0004{\u0011}\u00178B");
            aobject1[1] = c0;
            aobject1[2] = sprzuy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "CT\r\u0007D\u001a\u000b\u0000D\u0015\b\u0018\u000b\u0003\u0001\u0010D\u001d\nT\u0005T*\u0015\t\u0011"
            );
            asprcqq[0] = new spryyga(sprraia.spr_u2531__u21C6__uFEFF__u2014_/* $VF was: spr┱⇆﻿— */(aobject1), null);
            return false;
         }
      }

      return true;
   }

   public static boolean spr_u25CD__uFE3C__uFEFF__u2014_/* $VF was: spr◍︼﻿— */(int i) {
      return i > 0 && i < spr_u2018_.length && (spr_u2018_[i] & 255 & 8) != 0;
   }

   public static boolean spr_u2507__u2030__uFEFF__u2014_/* $VF was: spr┇‰﻿— */(String s) {
      if (s.length() == 0) {
         return false;
      }

      if (!spr_u250B__u06E9__uFEFF__u2014_/* $VF was: spr┋۩﻿— */(s.charAt(0))) {
         return false;
      }

      int i;
      for (int j = i = 1; j < s.length(); j = ++i) {
         if (!spr_u2026__u21A1__uFEFF__u2014_/* $VF was: spr…↡﻿— */(s.charAt(i))) {
            return false;
         }
      }

      return true;
   }

   public static boolean spr_u2026__u21A1__uFEFF__u2014_/* $VF was: spr…↡﻿— */(char i) {
      return (spr_u2018_[i] & 255 & 8) != 0;
   }

   public static int spr_u25A8__u06E9__uFEFF__u2014_/* $VF was: spr▨۩﻿— */(String s) {
      if (s.length() == 0) {
         return 0;
      }

      if (!spr_u250B__u06E9__uFEFF__u2014_/* $VF was: spr┋۩﻿— */(s.charAt(0))) {
         return 0;
      }

      int i;
      for (int j = i = 1; j < s.length(); j = ++i) {
         if (!spr_u2026__u21A1__uFEFF__u2014_/* $VF was: spr…↡﻿— */(s.charAt(i))) {
            return i;
         }
      }

      return -1;
   }

   public static boolean spr_u2515__u06E9__uFEFF__u2014_/* $VF was: spr┕۩﻿— */(char i) {
      return i > 0 && (spr_u2018_[i] & 255 & 1) != 0;
   }

   public static boolean spr_u00A9__u21A1__uFEFF__u2014_/* $VF was: spr©↡﻿— */(String s) {
      if (s.length() == 0) {
         return false;
      }

      if (!spr_u250B__u06E9__uFEFF__u2014_/* $VF was: spr┋۩﻿— */(s.charAt(0))) {
         return false;
      }

      int i;
      for (int j = i = 0; j < s.length(); j = ++i) {
         if (!spr_u2511__u06E9__uFEFF__u2014_/* $VF was: spr┑۩﻿— */(s.charAt(i))) {
            return false;
         }
      }

      return true;
   }

   public static boolean spr_u203C__u06E9__uFEFF__u2014_/* $VF was: spr‼۩﻿— */(String s) {
      int i;
      for (int j = i = 0; j < s.length(); j = ++i) {
         if (!spr_u21A0__u253B_/* $VF was: spr↠┻ */(s.charAt(i))) {
            return false;
         }
      }

      return true;
   }

   public static boolean spr_u2159__uFE3C__uFEFF__u2014_/* $VF was: spr⅙︼﻿— */(char i) {
      return (spr_u2018_[i] & 255 & 64) != 0;
   }

   public static boolean spr_u21AE__u06E9__uFEFF__u2014_/* $VF was: spr↮۩﻿— */(int i) {
      return i > 0 && i < spr_u2018_.length && (spr_u2018_[i] & 255 & 64) != 0;
   }

   public static boolean spr_u258D__u06E9__uFEFF__u2014_/* $VF was: spr▍۩﻿— */(char i) {
      return (spr_u2018_[i] & 255 & 16) != 0;
   }
}
