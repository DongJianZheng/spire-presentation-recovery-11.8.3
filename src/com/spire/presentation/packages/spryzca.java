package com.spire.presentation.packages;

import java.security.SecureRandom;

public class spryzca {
   public static final String spr_u2042_ = sprm.spr_u246B_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public final sprvz spr_u2030_ = sprkeda.spr_u2587__u2158_/* $VF was: spr▇⅘ */();
   public static final String spr_uFE3C_ = sprae.spr_u201D_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final short[] spr_u2023_;
   public static final String spr_u2013_ = sprdg.spr_u224B_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_uFEFF__u2014_ = "1.2.840.113533.7.66.10";
   public static final String spr_u00AC_ = sprae.spr_u2020_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_uFE3B_ = sprm.spr_u2444_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u203B_ = "1.3.6.1.4.1.188.7.1.1.2";
   public static final String spr_u00A7_ = sprdg.spr_u2022_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u2046_ = sprae.spr_u2031_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u2122_ = sprae.spr_u203C_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u2021_ = sprtk.spr_uFE34_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u2022_ = sprae.spr_u2026_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u00AE_ = sprae.spr_u2018_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u00A9_ = sprdg.spr_u224C_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public sprfea spr_u2019_ = null;
   public static final String spr_u00B6_ = sprtk.spr_u203B_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public final SecureRandom spr_u201C_;
   public static final String spr_u2018_ = sprm.spr_u2519_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u2020_ = sprdg.spr_u2018_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u2026_ = sprdg.spr_u2019_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u203C_ = sprdn.spr_u2026_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u201D_ = sprdg.spr_u201D_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u2031_ = sprdn.spr_u2020_.spr_u2539__u2018_/* $VF was: spr┹‘ */();

   public void spr_u253E__u215A_/* $VF was: spr┾⅚ */(sprowca sprowca, String s) {
      sprkee sprkee = new sprkee(sprowca.spr_u2501__u2031_/* $VF was: spr━‱ */(), sprowca.spr_u25A7__u2030_/* $VF was: spr▧‰ */());
      sprrwca sprrwca = new sprrwca();
      sprrwca.spr_u2588__u215A_/* $VF was: spr█⅚ */(new sprije(sprm.spr_u2510_, sprkee));
      sprrwca.spr_u322D__u20DF__u215A_/* $VF was: spr㈭⃟⅚ */(s);
      sprrwca.spr_u25CD__u215A_/* $VF was: spr◍⅚ */(sprowca.spr_u2339__u201C_/* $VF was: spr⌹“ */(s));
      this.spr_u2030_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprrwca);
   }

   public spra spr_u3028__u2159_/* $VF was: spr〨⅙ */(String s, byte[] abyte) {
      spra spra = null;

      try {
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, spr_u2018_)) {
            byte[] abyte2 = new byte[8];
            boolean flag = true;
            byte[] abyte1 = abyte2;
            this.spr_u201C_.nextBytes(abyte1);
            int i;
            int j;
            if ((i = abyte.length * 8) < 256) {
               j = spr_u2023_[i];
            } else {
               j = i;
            }

            spra = new sprfhe(j, abyte1);
         } else {
            spra = sprobda.spr_u2509__u215A_/* $VF was: spr┉⅚ */(s, this.spr_u201C_);
         }
      } catch (sprheda sprheda) {
      }

      return spra;
   }

   public void spr_u2545__u215A_/* $VF was: spr╅⅚ */(String s, sprnld sprnld, sprkne sprkne) {
      sprfdda sprfdda = new sprfdda();
      sprfdda.spr_u00A7__u215A_/* $VF was: spr§⅚ */(sprkne);
      sprfdda.spr_u322D__u20DF__u215A_/* $VF was: spr㈭⃟⅚ */(s);
      sprfdda.spr_u25CD__u215A_/* $VF was: spr◍⅚ */(sprnld);
      this.spr_u2030_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprfdda);
   }

   public sprfea spr_u215E__u2159_/* $VF was: spr⅞⅙ */() {
      return this.spr_u2019_;
   }

   static {
      short[] ashort = new short[256];
      boolean flag = true;
      ashort[0] = 189;
      ashort[1] = 86;
      ashort[2] = 234;
      ashort[3] = 242;
      ashort[4] = 162;
      ashort[5] = 241;
      ashort[6] = 172;
      ashort[7] = 42;
      ashort[8] = 176;
      ashort[9] = 147;
      ashort[10] = 209;
      ashort[11] = 156;
      ashort[12] = 27;
      ashort[13] = 51;
      ashort[14] = 253;
      ashort[15] = 208;
      ashort[16] = 48;
      ashort[17] = 4;
      ashort[18] = 182;
      ashort[19] = 220;
      ashort[20] = 125;
      ashort[21] = 223;
      ashort[22] = 50;
      ashort[23] = 75;
      ashort[24] = 247;
      ashort[25] = 203;
      ashort[26] = 69;
      ashort[27] = 155;
      ashort[28] = 49;
      ashort[29] = 187;
      ashort[30] = 33;
      ashort[31] = 90;
      ashort[32] = 65;
      ashort[33] = 159;
      ashort[34] = 225;
      ashort[35] = 217;
      ashort[36] = 74;
      ashort[37] = 77;
      ashort[38] = 158;
      ashort[39] = 218;
      ashort[40] = 160;
      ashort[41] = 104;
      ashort[42] = 44;
      ashort[43] = 195;
      ashort[44] = 39;
      ashort[45] = 95;
      ashort[46] = 128;
      ashort[47] = 54;
      ashort[48] = 62;
      ashort[49] = 238;
      ashort[50] = 251;
      ashort[51] = 149;
      ashort[52] = 26;
      ashort[53] = 254;
      ashort[54] = 206;
      ashort[55] = 168;
      ashort[56] = 52;
      ashort[57] = 169;
      ashort[58] = 19;
      ashort[59] = 240;
      ashort[60] = 166;
      ashort[61] = 63;
      ashort[62] = 216;
      ashort[63] = 12;
      ashort[64] = 120;
      ashort[65] = 36;
      ashort[66] = 175;
      ashort[67] = 35;
      ashort[68] = 82;
      ashort[69] = 193;
      ashort[70] = 103;
      ashort[71] = 23;
      ashort[72] = 245;
      ashort[73] = 102;
      ashort[74] = 144;
      ashort[75] = 231;
      ashort[76] = 232;
      ashort[77] = 7;
      ashort[78] = 184;
      ashort[79] = 96;
      ashort[80] = 72;
      ashort[81] = 230;
      ashort[82] = 30;
      ashort[83] = 83;
      ashort[84] = 243;
      ashort[85] = 146;
      ashort[86] = 164;
      ashort[87] = 114;
      ashort[88] = 140;
      ashort[89] = 8;
      ashort[90] = 21;
      ashort[91] = 110;
      ashort[92] = 134;
      ashort[93] = 0;
      ashort[94] = 132;
      ashort[95] = 250;
      ashort[96] = 244;
      ashort[97] = 127;
      ashort[98] = 138;
      ashort[99] = 66;
      ashort[100] = 25;
      ashort[101] = 246;
      ashort[102] = 219;
      ashort[103] = 205;
      ashort[104] = 20;
      ashort[105] = 141;
      ashort[106] = 80;
      ashort[107] = 18;
      ashort[108] = 186;
      ashort[109] = 60;
      ashort[110] = 6;
      ashort[111] = 78;
      ashort[112] = 236;
      ashort[113] = 179;
      ashort[114] = 53;
      ashort[115] = 17;
      ashort[116] = 161;
      ashort[117] = 136;
      ashort[118] = 142;
      ashort[119] = 43;
      ashort[120] = 148;
      ashort[121] = 153;
      ashort[122] = 183;
      ashort[123] = 113;
      ashort[124] = 116;
      ashort[125] = 211;
      ashort[126] = 228;
      ashort[127] = 191;
      ashort[128] = 58;
      ashort[129] = 222;
      ashort[130] = 150;
      ashort[131] = 14;
      ashort[132] = 188;
      ashort[133] = 10;
      ashort[134] = 237;
      ashort[135] = 119;
      ashort[136] = 252;
      ashort[137] = 55;
      ashort[138] = 107;
      ashort[139] = 3;
      ashort[140] = 121;
      ashort[141] = 137;
      ashort[142] = 98;
      ashort[143] = 198;
      ashort[144] = 215;
      ashort[145] = 192;
      ashort[146] = 210;
      ashort[147] = 124;
      ashort[148] = 106;
      ashort[149] = 139;
      ashort[150] = 34;
      ashort[151] = 163;
      ashort[152] = 91;
      ashort[153] = 5;
      ashort[154] = 93;
      ashort[155] = 2;
      ashort[156] = 117;
      ashort[157] = 213;
      ashort[158] = 97;
      ashort[159] = 227;
      ashort[160] = 24;
      ashort[161] = 143;
      ashort[162] = 85;
      ashort[163] = 81;
      ashort[164] = 173;
      ashort[165] = 31;
      ashort[166] = 11;
      ashort[167] = 94;
      ashort[168] = 133;
      ashort[169] = 229;
      ashort[170] = 194;
      ashort[171] = 87;
      ashort[172] = 99;
      ashort[173] = 202;
      ashort[174] = 61;
      ashort[175] = 108;
      ashort[176] = 180;
      ashort[177] = 197;
      ashort[178] = 204;
      ashort[179] = 112;
      ashort[180] = 178;
      ashort[181] = 145;
      ashort[182] = 89;
      ashort[183] = 13;
      ashort[184] = 71;
      ashort[185] = 32;
      ashort[186] = 200;
      ashort[187] = 79;
      ashort[188] = 88;
      ashort[189] = 224;
      ashort[190] = 1;
      ashort[191] = 226;
      ashort[192] = 22;
      ashort[193] = 56;
      ashort[194] = 196;
      ashort[195] = 111;
      ashort[196] = 59;
      ashort[197] = 15;
      ashort[198] = 101;
      ashort[199] = 70;
      ashort[200] = 190;
      ashort[201] = 126;
      ashort[202] = 45;
      ashort[203] = 123;
      ashort[204] = 130;
      ashort[205] = 249;
      ashort[206] = 64;
      ashort[207] = 181;
      ashort[208] = 29;
      ashort[209] = 115;
      ashort[210] = 248;
      ashort[211] = 235;
      ashort[212] = 38;
      ashort[213] = 199;
      ashort[214] = 135;
      ashort[215] = 151;
      ashort[216] = 37;
      ashort[217] = 84;
      ashort[218] = 177;
      ashort[219] = 40;
      ashort[220] = 170;
      ashort[221] = 152;
      ashort[222] = 157;
      ashort[223] = 165;
      ashort[224] = 100;
      ashort[225] = 109;
      ashort[226] = 122;
      ashort[227] = 212;
      ashort[228] = 16;
      ashort[229] = 129;
      ashort[230] = 68;
      ashort[231] = 239;
      ashort[232] = 73;
      ashort[233] = 214;
      ashort[234] = 174;
      ashort[235] = 46;
      ashort[236] = 221;
      ashort[237] = 118;
      ashort[238] = 92;
      ashort[239] = 47;
      ashort[240] = 167;
      ashort[241] = 28;
      ashort[242] = 201;
      ashort[243] = 9;
      ashort[244] = 105;
      ashort[245] = 154;
      ashort[246] = 131;
      ashort[247] = 207;
      ashort[248] = 41;
      ashort[249] = 57;
      ashort[250] = 185;
      ashort[251] = 233;
      ashort[252] = 76;
      ashort[253] = 255;
      ashort[254] = 67;
      ashort[255] = 171;
      spr_u2023_ = ashort;
   }

      public void spr_u2153__u215A_(java.lang.String arg0, com.spire.presentation.packages.sprhgb arg1, com.spire.presentation.packages.sprhgb arg2, com.spire.presentation.packages.sprfxca arg3, java.lang.String arg4) {
      com.spire.presentation.packages.sprvz recoveredValue0 = com.spire.presentation.packages.sprkeda.spr_u222C__u2159_((int)(1));
      com.spire.presentation.packages.sprvz recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprvz)(recoveredValue0)).spr_u3028__u00AC_((java.lang.Object)(arg3));
      ((com.spire.presentation.packages.spryzca)(this)).spr_u2020__u215A_((java.lang.String)(arg0), (com.spire.presentation.packages.sprhgb)(arg1), (com.spire.presentation.packages.sprhgb)(arg2), (com.spire.presentation.packages.sprww)(recoveredValue1), (java.lang.String)(arg4));
      return;
   }


      public void spr_u2020__u215A_(java.lang.String arg0, com.spire.presentation.packages.sprhgb arg1, com.spire.presentation.packages.sprhgb arg2, com.spire.presentation.packages.sprww arg3, java.lang.String arg4) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprhgb)(arg1)).spr_uFEFF__u2014__u2046_();
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         com.spire.presentation.packages.sprquha recoveredValue6 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprwfq.spr_u2156__u201C_((java.lang.String)(("\u0012W'J4[2Kw_%F!N#JwD2V"))))), (java.lang.String)((com.spire.presentation.packages.sprxun.spr_u2156__u201C_((java.lang.String)(("S:N;E-p-I)A+E\u0014E&"))))));
         throw recoveredValue6;
      }
      boolean recoveredValue7 = ((com.spire.presentation.packages.sprhgb)(arg2)).spr_uFEFF__u2014__u2046_();
      if (!((recoveredValue7 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprquha recoveredValue13 = new com.spire.presentation.packages.sprquha((java.lang.String)((com.spire.presentation.packages.sprwfq.spr_u2156__u201C_((java.lang.String)(("j/_2L#J3\u000f'Z5C>LwD2V"))))), (java.lang.String)((com.spire.presentation.packages.sprxun.spr_u2156__u201C_((java.lang.String)((",E1D:R\u000fU=L6C\u0014E&"))))));
         throw recoveredValue13;
      }
      com.spire.presentation.packages.spreeda recoveredValue15 = new com.spire.presentation.packages.spreeda();
      com.spire.presentation.packages.spreeda recoveredValue16 = recoveredValue15;
      com.spire.presentation.packages.sprtzd recoveredValue18 = new com.spire.presentation.packages.sprtzd((java.lang.String)(arg0));
      ((com.spire.presentation.packages.spreeda)(recoveredValue16)).spr_u2122__u2159_((com.spire.presentation.packages.sprtzd)(recoveredValue18));
      com.spire.presentation.packages.sprtzd recoveredValue20 = new com.spire.presentation.packages.sprtzd((java.lang.String)(arg4));
      ((com.spire.presentation.packages.spreeda)(recoveredValue16)).spr_u233C__u215B_((com.spire.presentation.packages.sprtzd)(recoveredValue20));
      ((com.spire.presentation.packages.spreeda)(recoveredValue16)).spr_u2521__u215A_((com.spire.presentation.packages.sprww)(arg3));
      com.spire.presentation.packages.sprwnd recoveredValue22 = new com.spire.presentation.packages.sprwnd((com.spire.presentation.packages.sprhgb)(arg2), (com.spire.presentation.packages.sprhgb)(arg1));
      ((com.spire.presentation.packages.spreeda)(recoveredValue16)).spr_u222F__u215B_((com.spire.presentation.packages.sprwnd)(recoveredValue22));
      com.spire.presentation.packages.sprvz recoveredValue23 = ((com.spire.presentation.packages.spryzca)(this)).spr_u2030_;
      int recoveredValue24 = ((com.spire.presentation.packages.sprvz)(recoveredValue23)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue16));
      return;
   }


   public void spr_u25A2__u215A_/* $VF was: spr▢⅚ */(String s, sprnld sprnld, byte[] abyte) {
      this.spr_u2545__u215A_/* $VF was: spr╅⅚ */(s, sprnld, new sprkne(abyte, null, null));
   }

   public void spr_u2531__u215A_/* $VF was: spr┱⅚ */(sprfea sprfea) {
      this.spr_u2019_ = sprfea;
   }

   public spryzca(SecureRandom securerandom) {
      this.spr_u201C_ = securerandom;
   }

   public void spr_u2511__u215A_/* $VF was: spr┑⅚ */(sprhgb sprhgb, byte[] abyte) {
      sprfeda sprfeda = new sprfeda();
      sprfeda.spr_u203C__u215B_/* $VF was: spr‼⅛ */(sprhgb);
      sprfeda.spr_u224C__u215A_/* $VF was: spr≌⅚ */(new sprlqe(abyte));
      this.spr_u2030_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprfeda);
   }

   public sprije spr_u2538__u215A_/* $VF was: spr┸⅚ */(String s, sprnld sprnld, spra spra, sprt[] asprt) {
      sprvva sprvva;
      if (spra != null) {
         sprvva = spra.spr_u201C_/* $VF was: spr“ */();
         asprt[0] = sprobda.spr_u215D__u2159_/* $VF was: spr⅝⅙ */(s, sprnld, sprvva);
      } else {
         sprvva = sprume.spr_u201D_;
         asprt[0] = sprnld;
      }

      return new sprije(new sprtzd(s), sprvva);
   }

   public spryzca() {
      this(new SecureRandom());
   }

   public void spr_u258A__u215A_/* $VF was: spr▊⅚ */(sprfxca sprfxca) {
      sprfeda sprfeda = new sprfeda();
      sprfeda.spr_u2122__u215A_/* $VF was: spr™⅚ */(sprfxca);
      this.spr_u2030_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprfeda);
   }
}
