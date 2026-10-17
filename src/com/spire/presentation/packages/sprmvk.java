package com.spire.presentation.packages;

public class sprmvk implements sprmr {
   private int[] spr_u2018_;
   private final int[] spr_u2020_;
   private static final int spr_u2026_ = 16;
   private static final byte[] spr_u203C_;
   private static final int[] spr_u201D_;
   private static final int[] spr_u2031_;

   public sprmvk() {
      int[] aint = new int[4];
      boolean flag = true;
      this.spr_u2020_ = aint;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_(boolean arg0, com.spire.presentation.packages.sprbj arg1) throws java.lang.IllegalArgumentException {
      boolean recoveredValue0 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprtpk);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         java.lang.IllegalArgumentException recoveredValue11 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spratc.spr_u2156__u201C_((java.lang.String)(("5\u000f*\u00000\b8A,\u0000.\u00001\u0004(\u0004.A,\u0000/\u00129\u0005|\u00153A\u000f,hA5\u000f5\u0015|L|"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg1)).getClass()))).getName())))))).toString())));
         throw recoveredValue11;
      } else {
         com.spire.presentation.packages.sprtpk recoveredValue12 = (com.spire.presentation.packages.sprtpk)((java.lang.Object)(arg1));
         byte[] recoveredValue13 = ((com.spire.presentation.packages.sprtpk)(recoveredValue12)).spr_u2447_();
         byte[] recoveredValue14 = recoveredValue13;
         int recoveredValue15 = recoveredValue13.length;
         if (!(recoveredValue15 == 16)) {
            java.lang.IllegalArgumentException recoveredValue19 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spruyda.spr_u2156__u201C_((java.lang.String)(("|E\u001b(]m^}FzJ{\u000fi\u000f9\u001d0\u000fjF|\u000fcJq"))))));
            throw recoveredValue19;
         }
         int[] recoveredValue20 = this.spr_u2523__u244A_((boolean)(arg0), (byte[])(recoveredValue14));
         ((com.spire.presentation.packages.sprmvk)(this)).spr_u2018_ = recoveredValue20;
         com.spire.presentation.packages.sprfdl recoveredValue24 = new com.spire.presentation.packages.sprfdl((java.lang.String)((((com.spire.presentation.packages.sprmvk)(this)).spr_u2589_())), (int)(128), (java.lang.Object)(arg1), (com.spire.presentation.packages.spriil)((com.spire.presentation.packages.sprlrk.spr_u251C__u2446_((boolean)(arg0)))));
         com.spire.presentation.packages.sprybl.spr_u322C__u20DD__u246B_((com.spire.presentation.packages.sprxq)(recoveredValue24));
         return;
      }
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprddl, IllegalStateException {
      if (this.spr_u2018_ == null) {
         throw new IllegalStateException(spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("[b<\u000ff@|\u000faAa[aNdF{Jl"));
      }

      if (i + 16 > abyte.length) {
         throw new sprddl(spratc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b2\u0011)\u0015|\u0003)\u0007:\u0004.A(\u000e3A/\t3\u0013("));
      }

      if (j + 16 > abyte1.length) {
         throw new sprwjl(spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("gZ|_}[(M}InJz\u000f|@g\u000f{Gg]|"));
      }

      this.spr_u2020_[0] = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, i);
      this.spr_u2020_[1] = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, i + 4);
      this.spr_u2020_[2] = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, i + 8);
      this.spr_u2020_[3] = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte, i + 12);

      byte b0;
      for (byte b1 = b0 = 0; b1 < 32; b1 = b0) {
         this.spr_u2020_[0] = this.spr_u2583__u2449_/* $VF was: spr▃⑉ */(this.spr_u2020_, this.spr_u2018_[b0]);
         this.spr_u2020_[1] = this.spr_u2595__u2449_/* $VF was: spr▕⑉ */(this.spr_u2020_, this.spr_u2018_[b0 + 1]);
         this.spr_u2020_[2] = this.spr_u253B__u244A_/* $VF was: spr┻⑊ */(this.spr_u2020_, this.spr_u2018_[b0 + 2]);
         int[] aint = this.spr_u2020_;
         int k = this.spr_u253F__u2449_/* $VF was: spr┿⑉ */(this.spr_u2020_, this.spr_u2018_[b0 + 3]);
         b0 += 4;
         aint[3] = k;
      }

      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2020_[3], abyte1, j);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2020_[2], abyte1, j + 4);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2020_[1], abyte1, j + 8);
      sprpxe.spr_u2503__u2021_/* $VF was: spr┃‡ */(this.spr_u2020_[0], abyte1, j + 12);
      return 16;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return spratc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f,h");
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 16;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   static {
      byte[] aint = new byte[256];
      boolean flag = true;
      aint[0] = -42;
      aint[1] = -112;
      aint[2] = -23;
      aint[3] = -2;
      aint[4] = -52;
      aint[5] = -31;
      aint[6] = 61;
      aint[7] = -73;
      aint[8] = 22;
      aint[9] = -74;
      aint[10] = 20;
      aint[11] = -62;
      aint[12] = 40;
      aint[13] = -5;
      aint[14] = 44;
      aint[15] = 5;
      aint[16] = 43;
      aint[17] = 103;
      aint[18] = -102;
      aint[19] = 118;
      aint[20] = 42;
      aint[21] = -66;
      aint[22] = 4;
      aint[23] = -61;
      aint[24] = -86;
      aint[25] = 68;
      aint[26] = 19;
      aint[27] = 38;
      aint[28] = 73;
      aint[29] = -122;
      aint[30] = 6;
      aint[31] = -103;
      aint[32] = -100;
      aint[33] = 66;
      aint[34] = 80;
      aint[35] = -12;
      aint[36] = -111;
      aint[37] = -17;
      aint[38] = -104;
      aint[39] = 122;
      aint[40] = 51;
      aint[41] = 84;
      aint[42] = 11;
      aint[43] = 67;
      aint[44] = -19;
      aint[45] = -49;
      aint[46] = -84;
      aint[47] = 98;
      aint[48] = -28;
      aint[49] = -77;
      aint[50] = 28;
      aint[51] = -87;
      aint[52] = -55;
      aint[53] = 8;
      aint[54] = -24;
      aint[55] = -107;
      aint[56] = -128;
      aint[57] = -33;
      aint[58] = -108;
      aint[59] = -6;
      aint[60] = 117;
      aint[61] = -113;
      aint[62] = 63;
      aint[63] = -90;
      aint[64] = 71;
      aint[65] = 7;
      aint[66] = -89;
      aint[67] = -4;
      aint[68] = -13;
      aint[69] = 115;
      aint[70] = 23;
      aint[71] = -70;
      aint[72] = -125;
      aint[73] = 89;
      aint[74] = 60;
      aint[75] = 25;
      aint[76] = -26;
      aint[77] = -123;
      aint[78] = 79;
      aint[79] = -88;
      aint[80] = 104;
      aint[81] = 107;
      aint[82] = -127;
      aint[83] = -78;
      aint[84] = 113;
      aint[85] = 100;
      aint[86] = -38;
      aint[87] = -117;
      aint[88] = -8;
      aint[89] = -21;
      aint[90] = 15;
      aint[91] = 75;
      aint[92] = 112;
      aint[93] = 86;
      aint[94] = -99;
      aint[95] = 53;
      aint[96] = 30;
      aint[97] = 36;
      aint[98] = 14;
      aint[99] = 94;
      aint[100] = 99;
      aint[101] = 88;
      aint[102] = -47;
      aint[103] = -94;
      aint[104] = 37;
      aint[105] = 34;
      aint[106] = 124;
      aint[107] = 59;
      aint[108] = 1;
      aint[109] = 33;
      aint[110] = 120;
      aint[111] = -121;
      aint[112] = -44;
      aint[113] = 0;
      aint[114] = 70;
      aint[115] = 87;
      aint[116] = -97;
      aint[117] = -45;
      aint[118] = 39;
      aint[119] = 82;
      aint[120] = 76;
      aint[121] = 54;
      aint[122] = 2;
      aint[123] = -25;
      aint[124] = -96;
      aint[125] = -60;
      aint[126] = -56;
      aint[127] = -98;
      aint[128] = -22;
      aint[129] = -65;
      aint[130] = -118;
      aint[131] = -46;
      aint[132] = 64;
      aint[133] = -57;
      aint[134] = 56;
      aint[135] = -75;
      aint[136] = -93;
      aint[137] = -9;
      aint[138] = -14;
      aint[139] = -50;
      aint[140] = -7;
      aint[141] = 97;
      aint[142] = 21;
      aint[143] = -95;
      aint[144] = -32;
      aint[145] = -82;
      aint[146] = 93;
      aint[147] = -92;
      aint[148] = -101;
      aint[149] = 52;
      aint[150] = 26;
      aint[151] = 85;
      aint[152] = -83;
      aint[153] = -109;
      aint[154] = 50;
      aint[155] = 48;
      aint[156] = -11;
      aint[157] = -116;
      aint[158] = -79;
      aint[159] = -29;
      aint[160] = 29;
      aint[161] = -10;
      aint[162] = -30;
      aint[163] = 46;
      aint[164] = -126;
      aint[165] = 102;
      aint[166] = -54;
      aint[167] = 96;
      aint[168] = -64;
      aint[169] = 41;
      aint[170] = 35;
      aint[171] = -85;
      aint[172] = 13;
      aint[173] = 83;
      aint[174] = 78;
      aint[175] = 111;
      aint[176] = -43;
      aint[177] = -37;
      aint[178] = 55;
      aint[179] = 69;
      aint[180] = -34;
      aint[181] = -3;
      aint[182] = -114;
      aint[183] = 47;
      aint[184] = 3;
      aint[185] = -1;
      aint[186] = 106;
      aint[187] = 114;
      aint[188] = 109;
      aint[189] = 108;
      aint[190] = 91;
      aint[191] = 81;
      aint[192] = -115;
      aint[193] = 27;
      aint[194] = -81;
      aint[195] = -110;
      aint[196] = -69;
      aint[197] = -35;
      aint[198] = -68;
      aint[199] = 127;
      aint[200] = 17;
      aint[201] = -39;
      aint[202] = 92;
      aint[203] = 65;
      aint[204] = 31;
      aint[205] = 16;
      aint[206] = 90;
      aint[207] = -40;
      aint[208] = 10;
      aint[209] = -63;
      aint[210] = 49;
      aint[211] = -120;
      aint[212] = -91;
      aint[213] = -51;
      aint[214] = 123;
      aint[215] = -67;
      aint[216] = 45;
      aint[217] = 116;
      aint[218] = -48;
      aint[219] = 18;
      aint[220] = -72;
      aint[221] = -27;
      aint[222] = -76;
      aint[223] = -80;
      aint[224] = -119;
      aint[225] = 105;
      aint[226] = -105;
      aint[227] = 74;
      aint[228] = 12;
      aint[229] = -106;
      aint[230] = 119;
      aint[231] = 126;
      aint[232] = 101;
      aint[233] = -71;
      aint[234] = -15;
      aint[235] = 9;
      aint[236] = -59;
      aint[237] = 110;
      aint[238] = -58;
      aint[239] = -124;
      aint[240] = 24;
      aint[241] = -16;
      aint[242] = 125;
      aint[243] = -20;
      aint[244] = 58;
      aint[245] = -36;
      aint[246] = 77;
      aint[247] = 32;
      aint[248] = 121;
      aint[249] = -18;
      aint[250] = 95;
      aint[251] = 62;
      aint[252] = -41;
      aint[253] = -53;
      aint[254] = 57;
      aint[255] = 72;
      spr_u203C_ = (byte[])aint;
      int[] aint__int_array_735_92 = new int[32];
      flag = true;
      aint__int_array_735_92[0] = 462357;
      aint__int_array_735_92[1] = 472066609;
      aint__int_array_735_92[2] = 943670861;
      aint__int_array_735_92[3] = 1415275113;
      aint__int_array_735_92[4] = 1886879365;
      aint__int_array_735_92[5] = -1936483679;
      aint__int_array_735_92[6] = -1464879427;
      aint__int_array_735_92[7] = -993275175;
      aint__int_array_735_92[8] = -521670923;
      aint__int_array_735_92[9] = -66909679;
      aint__int_array_735_92[10] = 404694573;
      aint__int_array_735_92[11] = 876298825;
      aint__int_array_735_92[12] = 1347903077;
      aint__int_array_735_92[13] = 1819507329;
      aint__int_array_735_92[14] = -2003855715;
      aint__int_array_735_92[15] = -1532251463;
      aint__int_array_735_92[16] = -1060647211;
      aint__int_array_735_92[17] = -589042959;
      aint__int_array_735_92[18] = -117504499;
      aint__int_array_735_92[19] = 337322537;
      aint__int_array_735_92[20] = 808926789;
      aint__int_array_735_92[21] = 1280531041;
      aint__int_array_735_92[22] = 1752135293;
      aint__int_array_735_92[23] = -2071227751;
      aint__int_array_735_92[24] = -1599623499;
      aint__int_array_735_92[25] = -1128019247;
      aint__int_array_735_92[26] = -656414995;
      aint__int_array_735_92[27] = -184876535;
      aint__int_array_735_92[28] = 269950501;
      aint__int_array_735_92[29] = 741554753;
      aint__int_array_735_92[30] = 1213159005;
      aint__int_array_735_92[31] = 1684763257;
      spr_u201D_ = aint__int_array_735_92;
      aint__int_array_735_92 = new int[4];
      flag = true;
      aint__int_array_735_92[0] = -1548633402;
      aint__int_array_735_92[1] = 1453994832;
      aint__int_array_735_92[2] = 1736282519;
      aint__int_array_735_92[3] = -1301273892;
      spr_u2031_ = aint__int_array_735_92;
   }

   private int spr_u2595__u2449_(int[] arg0, int arg1) {
      int recoveredValue0 = arg0[1];
      int recoveredValue1 = arg0[2];
      int recoveredValue2 = arg0[3];
      int recoveredValue3 = (recoveredValue1 ^ recoveredValue2);
      int recoveredValue4 = arg0[0];
      int recoveredValue5 = (recoveredValue3 ^ recoveredValue4);
      int recoveredValue6 = (recoveredValue5 ^ arg1);
      int recoveredValue7 = this.spr_u00AC__u244A_((int)(recoveredValue6));
      int recoveredValue8 = (recoveredValue0 ^ recoveredValue7);
      return (int)(recoveredValue8);
   }

   private int spr_u253F__u2449_(int[] arg0, int arg1) {
      int recoveredValue0 = arg0[3];
      int recoveredValue1 = arg0[0];
      int recoveredValue2 = arg0[1];
      int recoveredValue3 = (recoveredValue1 ^ recoveredValue2);
      int recoveredValue4 = arg0[2];
      int recoveredValue5 = (recoveredValue3 ^ recoveredValue4);
      int recoveredValue6 = (recoveredValue5 ^ arg1);
      int recoveredValue7 = this.spr_u00AC__u244A_((int)(recoveredValue6));
      int recoveredValue8 = (recoveredValue0 ^ recoveredValue7);
      return (int)(recoveredValue8);
   }

   private int spr_u253B__u244A_(int[] arg0, int arg1) {
      int recoveredValue0 = arg0[2];
      int recoveredValue1 = arg0[3];
      int recoveredValue2 = arg0[0];
      int recoveredValue3 = (recoveredValue1 ^ recoveredValue2);
      int recoveredValue4 = arg0[1];
      int recoveredValue5 = (recoveredValue3 ^ recoveredValue4);
      int recoveredValue6 = (recoveredValue5 ^ arg1);
      int recoveredValue7 = this.spr_u00AC__u244A_((int)(recoveredValue6));
      int recoveredValue8 = (recoveredValue0 ^ recoveredValue7);
      return (int)(recoveredValue8);
   }

   private int spr_u2583__u2449_(int[] arg0, int arg1) {
      int recoveredValue0 = arg0[0];
      int recoveredValue1 = arg0[1];
      int recoveredValue2 = arg0[2];
      int recoveredValue3 = (recoveredValue1 ^ recoveredValue2);
      int recoveredValue4 = arg0[3];
      int recoveredValue5 = (recoveredValue3 ^ recoveredValue4);
      int recoveredValue6 = (recoveredValue5 ^ arg1);
      int recoveredValue7 = this.spr_u00AC__u244A_((int)(recoveredValue6));
      int recoveredValue8 = (recoveredValue0 ^ recoveredValue7);
      return (int)(recoveredValue8);
   }

   private int spr_u00AC__u244A_(int arg0) {
      int recoveredValue0 = this.spr_uFE34__u244A_((int)(arg0));
      int recoveredValue1 = this.spr_u25CD__u2449_((int)(recoveredValue0));
      return (int)(recoveredValue1);
   }

   private int spr_u25CD__u2449_(int arg0) {
      int recoveredValue0 = this.spr_u00AE__u2021_((int)(arg0), (int)(2));
      int recoveredValue1 = (arg0 ^ recoveredValue0);
      int recoveredValue2 = this.spr_u00AE__u2021_((int)(arg0), (int)(10));
      int recoveredValue3 = (recoveredValue1 ^ recoveredValue2);
      int recoveredValue4 = this.spr_u00AE__u2021_((int)(arg0), (int)(18));
      int recoveredValue5 = (recoveredValue3 ^ recoveredValue4);
      int recoveredValue6 = this.spr_u00AE__u2021_((int)(arg0), (int)(24));
      int recoveredValue7 = (recoveredValue5 ^ recoveredValue6);
      return (int)(recoveredValue7);
   }

   private int spr_uFE34__u244A_(int arg0) {
      byte[] recoveredValue0 = com.spire.presentation.packages.sprmvk.spr_u203C_;
      int recoveredValue1 = (arg0 >> 24);
      int recoveredValue2 = (recoveredValue1 & 255);
      byte recoveredValue3 = recoveredValue0[recoveredValue2];
      int recoveredValue4 = (recoveredValue3 & 255);
      int recoveredValue5 = recoveredValue4;
      byte[] recoveredValue6 = com.spire.presentation.packages.sprmvk.spr_u203C_;
      int recoveredValue7 = (arg0 >> 16);
      int recoveredValue8 = (recoveredValue7 & 255);
      byte recoveredValue9 = recoveredValue6[recoveredValue8];
      int recoveredValue10 = (recoveredValue9 & 255);
      int recoveredValue11 = recoveredValue10;
      byte[] recoveredValue12 = com.spire.presentation.packages.sprmvk.spr_u203C_;
      int recoveredValue13 = (arg0 >> 8);
      int recoveredValue14 = (recoveredValue13 & 255);
      byte recoveredValue15 = recoveredValue12[recoveredValue14];
      int recoveredValue16 = (recoveredValue15 & 255);
      int recoveredValue17 = recoveredValue16;
      byte[] recoveredValue18 = com.spire.presentation.packages.sprmvk.spr_u203C_;
      int recoveredValue19 = (arg0 & 255);
      byte recoveredValue20 = recoveredValue18[recoveredValue19];
      int recoveredValue21 = (recoveredValue20 & 255);
      int recoveredValue22 = recoveredValue21;
      int recoveredValue23 = (recoveredValue5 << 24);
      int recoveredValue24 = (recoveredValue11 << 16);
      int recoveredValue25 = (recoveredValue23 | recoveredValue24);
      int recoveredValue26 = (recoveredValue17 << 8);
      int recoveredValue27 = (recoveredValue25 | recoveredValue26);
      int recoveredValue28 = (recoveredValue27 | recoveredValue22);
      return (int)(recoveredValue28);
   }

   private int spr_u00AE__u2021_(int arg0, int arg1) {
      int recoveredValue0 = (arg0 << arg1);
      int recoveredValue1 = -(arg1);
      int recoveredValue2 = (arg0 >>> recoveredValue1);
      int recoveredValue3 = (recoveredValue0 | recoveredValue2);
      return (int)(recoveredValue3);
   }

   private int[] spr_u2523__u244A_(boolean arg0, byte[] arg1) {
      int[] recoveredValue0 = new int[32];
      int[] recoveredValue1 = recoveredValue0;
      int[] recoveredValue2 = new int[4];
      int[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = com.spire.presentation.packages.sprpxe.spr_u246B__u201D_((byte[])(arg1), (int)(0));
      recoveredValue3[0] = recoveredValue4;
      int recoveredValue5 = com.spire.presentation.packages.sprpxe.spr_u246B__u201D_((byte[])(arg1), (int)(4));
      recoveredValue3[1] = recoveredValue5;
      int recoveredValue6 = com.spire.presentation.packages.sprpxe.spr_u246B__u201D_((byte[])(arg1), (int)(8));
      recoveredValue3[2] = recoveredValue6;
      int recoveredValue7 = com.spire.presentation.packages.sprpxe.spr_u246B__u201D_((byte[])(arg1), (int)(12));
      recoveredValue3[3] = recoveredValue7;
      int[] recoveredValue8 = new int[4];
      int[] recoveredValue9 = recoveredValue8;
      int recoveredValue10 = recoveredValue3[0];
      int[] recoveredValue11 = com.spire.presentation.packages.sprmvk.spr_u2031_;
      int recoveredValue12 = recoveredValue11[0];
      int recoveredValue13 = (recoveredValue10 ^ recoveredValue12);
      recoveredValue9[0] = recoveredValue13;
      int recoveredValue14 = recoveredValue3[1];
      int[] recoveredValue15 = com.spire.presentation.packages.sprmvk.spr_u2031_;
      int recoveredValue16 = recoveredValue15[1];
      int recoveredValue17 = (recoveredValue14 ^ recoveredValue16);
      recoveredValue9[1] = recoveredValue17;
      int recoveredValue18 = recoveredValue3[2];
      int[] recoveredValue19 = com.spire.presentation.packages.sprmvk.spr_u2031_;
      int recoveredValue20 = recoveredValue19[2];
      int recoveredValue21 = (recoveredValue18 ^ recoveredValue20);
      recoveredValue9[2] = recoveredValue21;
      int recoveredValue22 = recoveredValue3[3];
      int[] recoveredValue23 = com.spire.presentation.packages.sprmvk.spr_u2031_;
      int recoveredValue24 = recoveredValue23[3];
      int recoveredValue25 = (recoveredValue22 ^ recoveredValue24);
      recoveredValue9[3] = recoveredValue25;
      if ((arg0 ? 1 : 0) == 0) {
         int recoveredValue26 = recoveredValue9[0];
         int recoveredValue27 = recoveredValue9[1];
         int recoveredValue28 = recoveredValue9[2];
         int recoveredValue29 = (recoveredValue27 ^ recoveredValue28);
         int recoveredValue30 = recoveredValue9[3];
         int recoveredValue31 = (recoveredValue29 ^ recoveredValue30);
         int[] recoveredValue32 = com.spire.presentation.packages.sprmvk.spr_u201D_;
         int recoveredValue33 = recoveredValue32[0];
         int recoveredValue34 = (recoveredValue31 ^ recoveredValue33);
         int recoveredValue35 = this.spr_u2514__u244A_((int)(recoveredValue34));
         int recoveredValue36 = (recoveredValue26 ^ recoveredValue35);
         recoveredValue1[31] = recoveredValue36;
         int recoveredValue37 = recoveredValue9[1];
         int recoveredValue38 = recoveredValue9[2];
         int recoveredValue39 = recoveredValue9[3];
         int recoveredValue40 = (recoveredValue38 ^ recoveredValue39);
         int recoveredValue41 = recoveredValue1[31];
         int recoveredValue42 = (recoveredValue40 ^ recoveredValue41);
         int[] recoveredValue43 = com.spire.presentation.packages.sprmvk.spr_u201D_;
         int recoveredValue44 = recoveredValue43[1];
         int recoveredValue45 = (recoveredValue42 ^ recoveredValue44);
         int recoveredValue46 = this.spr_u2514__u244A_((int)(recoveredValue45));
         int recoveredValue47 = (recoveredValue37 ^ recoveredValue46);
         recoveredValue1[30] = recoveredValue47;
         int recoveredValue48 = recoveredValue9[2];
         int recoveredValue49 = recoveredValue9[3];
         int recoveredValue50 = recoveredValue1[31];
         int recoveredValue51 = (recoveredValue49 ^ recoveredValue50);
         int recoveredValue52 = recoveredValue1[30];
         int recoveredValue53 = (recoveredValue51 ^ recoveredValue52);
         int[] recoveredValue54 = com.spire.presentation.packages.sprmvk.spr_u201D_;
         int recoveredValue55 = recoveredValue54[2];
         int recoveredValue56 = (recoveredValue53 ^ recoveredValue55);
         int recoveredValue57 = this.spr_u2514__u244A_((int)(recoveredValue56));
         int recoveredValue58 = (recoveredValue48 ^ recoveredValue57);
         recoveredValue1[29] = recoveredValue58;
         int recoveredValue59 = recoveredValue9[3];
         int recoveredValue60 = recoveredValue1[31];
         int recoveredValue61 = recoveredValue1[30];
         int recoveredValue62 = (recoveredValue60 ^ recoveredValue61);
         int recoveredValue63 = recoveredValue1[29];
         int recoveredValue64 = (recoveredValue62 ^ recoveredValue63);
         int[] recoveredValue65 = com.spire.presentation.packages.sprmvk.spr_u201D_;
         int recoveredValue66 = recoveredValue65[3];
         int recoveredValue67 = (recoveredValue64 ^ recoveredValue66);
         int recoveredValue68 = this.spr_u2514__u244A_((int)(recoveredValue67));
         int recoveredValue69 = (recoveredValue59 ^ recoveredValue68);
         recoveredValue1[28] = recoveredValue69;
         int recoveredValue70 = 27;
         int recoveredValue71 = (int)(recoveredValue70);
         int recoveredValue72 = (int)(27);
         looprecoveredValue73: while (true) {
            if (recoveredValue72 < 0) {
               return (int[])(recoveredValue1);
            } else {
               int recoveredValue74 = (recoveredValue71 + 4);
               int recoveredValue75 = recoveredValue1[recoveredValue74];
               int recoveredValue76 = (recoveredValue71 + 3);
               int recoveredValue77 = recoveredValue1[recoveredValue76];
               int recoveredValue78 = (recoveredValue71 + 2);
               int recoveredValue79 = recoveredValue1[recoveredValue78];
               int recoveredValue80 = (recoveredValue77 ^ recoveredValue79);
               int recoveredValue81 = (recoveredValue71 + 1);
               int recoveredValue82 = recoveredValue1[recoveredValue81];
               int recoveredValue83 = (recoveredValue80 ^ recoveredValue82);
               int[] recoveredValue84 = com.spire.presentation.packages.sprmvk.spr_u201D_;
               int recoveredValue85 = (31 - recoveredValue71);
               int recoveredValue86 = recoveredValue84[recoveredValue85];
               int recoveredValue87 = (recoveredValue83 ^ recoveredValue86);
               int recoveredValue88 = this.spr_u2514__u244A_((int)(recoveredValue87));
               int recoveredValue89 = (recoveredValue75 ^ recoveredValue88);
               int recoveredValue90 = recoveredValue71 + (-1);
               recoveredValue1[recoveredValue71] = recoveredValue89;
               int recoveredValue91 = (int)(recoveredValue90);
               int recoveredValue92 = (int)(recoveredValue90);
               recoveredValue71 = recoveredValue91;
               recoveredValue72 = recoveredValue92;
               continue looprecoveredValue73;
            }
         }
      } else {
         int recoveredValue93 = recoveredValue9[0];
         int recoveredValue94 = recoveredValue9[1];
         int recoveredValue95 = recoveredValue9[2];
         int recoveredValue96 = (recoveredValue94 ^ recoveredValue95);
         int recoveredValue97 = recoveredValue9[3];
         int recoveredValue98 = (recoveredValue96 ^ recoveredValue97);
         int[] recoveredValue99 = com.spire.presentation.packages.sprmvk.spr_u201D_;
         int recoveredValue100 = recoveredValue99[0];
         int recoveredValue101 = (recoveredValue98 ^ recoveredValue100);
         int recoveredValue102 = this.spr_u2514__u244A_((int)(recoveredValue101));
         int recoveredValue103 = (recoveredValue93 ^ recoveredValue102);
         recoveredValue1[0] = recoveredValue103;
         int recoveredValue104 = recoveredValue9[1];
         int recoveredValue105 = recoveredValue9[2];
         int recoveredValue106 = recoveredValue9[3];
         int recoveredValue107 = (recoveredValue105 ^ recoveredValue106);
         int recoveredValue108 = recoveredValue1[0];
         int recoveredValue109 = (recoveredValue107 ^ recoveredValue108);
         int[] recoveredValue110 = com.spire.presentation.packages.sprmvk.spr_u201D_;
         int recoveredValue111 = recoveredValue110[1];
         int recoveredValue112 = (recoveredValue109 ^ recoveredValue111);
         int recoveredValue113 = this.spr_u2514__u244A_((int)(recoveredValue112));
         int recoveredValue114 = (recoveredValue104 ^ recoveredValue113);
         recoveredValue1[1] = recoveredValue114;
         int recoveredValue115 = recoveredValue9[2];
         int recoveredValue116 = recoveredValue9[3];
         int recoveredValue117 = recoveredValue1[0];
         int recoveredValue118 = (recoveredValue116 ^ recoveredValue117);
         int recoveredValue119 = recoveredValue1[1];
         int recoveredValue120 = (recoveredValue118 ^ recoveredValue119);
         int[] recoveredValue121 = com.spire.presentation.packages.sprmvk.spr_u201D_;
         int recoveredValue122 = recoveredValue121[2];
         int recoveredValue123 = (recoveredValue120 ^ recoveredValue122);
         int recoveredValue124 = this.spr_u2514__u244A_((int)(recoveredValue123));
         int recoveredValue125 = (recoveredValue115 ^ recoveredValue124);
         recoveredValue1[2] = recoveredValue125;
         int recoveredValue126 = recoveredValue9[3];
         int recoveredValue127 = recoveredValue1[0];
         int recoveredValue128 = recoveredValue1[1];
         int recoveredValue129 = (recoveredValue127 ^ recoveredValue128);
         int recoveredValue130 = recoveredValue1[2];
         int recoveredValue131 = (recoveredValue129 ^ recoveredValue130);
         int[] recoveredValue132 = com.spire.presentation.packages.sprmvk.spr_u201D_;
         int recoveredValue133 = recoveredValue132[3];
         int recoveredValue134 = (recoveredValue131 ^ recoveredValue133);
         int recoveredValue135 = this.spr_u2514__u244A_((int)(recoveredValue134));
         int recoveredValue136 = (recoveredValue126 ^ recoveredValue135);
         recoveredValue1[3] = recoveredValue136;
         int recoveredValue137 = 4;
         int recoveredValue138 = (int)(recoveredValue137);
         int recoveredValue139 = (int)(4);
         looprecoveredValue140: while (true) {
            if (recoveredValue139 >= 32) {
               return (int[])(recoveredValue1);
            } else {
               int recoveredValue141 = (recoveredValue138 - 4);
               int recoveredValue142 = recoveredValue1[recoveredValue141];
               int recoveredValue143 = (recoveredValue138 - 3);
               int recoveredValue144 = recoveredValue1[recoveredValue143];
               int recoveredValue145 = (recoveredValue138 - 2);
               int recoveredValue146 = recoveredValue1[recoveredValue145];
               int recoveredValue147 = (recoveredValue144 ^ recoveredValue146);
               int recoveredValue148 = (recoveredValue138 - 1);
               int recoveredValue149 = recoveredValue1[recoveredValue148];
               int recoveredValue150 = (recoveredValue147 ^ recoveredValue149);
               int[] recoveredValue151 = com.spire.presentation.packages.sprmvk.spr_u201D_;
               int recoveredValue152 = recoveredValue151[recoveredValue138];
               int recoveredValue153 = (recoveredValue150 ^ recoveredValue152);
               int recoveredValue154 = this.spr_u2514__u244A_((int)(recoveredValue153));
               int recoveredValue155 = (recoveredValue142 ^ recoveredValue154);
               int recoveredValue156 = recoveredValue138 + (1);
               recoveredValue1[recoveredValue138] = recoveredValue155;
               int recoveredValue157 = (int)(recoveredValue156);
               int recoveredValue158 = (int)(recoveredValue156);
               recoveredValue138 = recoveredValue157;
               recoveredValue139 = recoveredValue158;
               continue looprecoveredValue140;
            }
         }
      }
   }

   private int spr_u2514__u244A_(int arg0) {
      int recoveredValue0 = this.spr_uFE34__u244A_((int)(arg0));
      int recoveredValue1 = this.spr_u253B__u2449_((int)(recoveredValue0));
      return (int)(recoveredValue1);
   }

   private int spr_u253B__u2449_(int arg0) {
      int recoveredValue0 = this.spr_u00AE__u2021_((int)(arg0), (int)(13));
      int recoveredValue1 = (arg0 ^ recoveredValue0);
      int recoveredValue2 = this.spr_u00AE__u2021_((int)(arg0), (int)(23));
      int recoveredValue3 = (recoveredValue1 ^ recoveredValue2);
      return (int)(recoveredValue3);
   }
}
