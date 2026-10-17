package com.spire.presentation.packages;

public class sprwbl implements sprmr {
   private final byte[] spr_u2019_;
   private static final byte[] spr_u00B6_;
   private byte[][] spr_u201C_;
   private int spr_u2018_;
   private boolean spr_u2020_;
   public static final int spr_u2026_ = 16;
   private byte[][] spr_u203C_;
   private int spr_u201D_;
   private static final byte[] spr_u2031_;

   @Override
   public void spr_u25A8__uFEFF__u2014_(boolean arg0, com.spire.presentation.packages.sprbj arg1) throws java.lang.IllegalArgumentException {
      boolean recoveredValue0 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprtpk);
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         ((com.spire.presentation.packages.sprwbl)(this)).spr_u2020_ = arg0;
         com.spire.presentation.packages.sprtpk recoveredValue1 = (com.spire.presentation.packages.sprtpk)((java.lang.Object)(arg1));
         byte[] recoveredValue2 = ((com.spire.presentation.packages.sprtpk)(recoveredValue1)).spr_u2447_();
         this.spr_u2500__u244A_((byte[])(recoveredValue2));
         return;
      }
      if (!(arg1 == null)) {
         java.lang.IllegalArgumentException recoveredValue13 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprstq.spr_u2156__u201C_((java.lang.String)(("1#.,4$<m(,*,5(,(*m(,+>=)x97m\u001f\u0002\u000b\u0019kyi\u007f\u0007\u007fh|mm1#19x`x"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg1)).getClass()))).getName())))))).toString())));
         throw recoveredValue13;
      }
      return;
   }

   public sprwbl() {
      byte[] abyte = new byte[16];
      boolean flag = true;
      abyte[0] = -108;
      abyte[1] = 32;
      abyte[2] = -123;
      abyte[3] = 16;
      abyte[4] = -62;
      abyte[5] = -64;
      abyte[6] = 1;
      abyte[7] = -5;
      abyte[8] = 1;
      abyte[9] = -64;
      abyte[10] = -62;
      abyte[11] = 16;
      abyte[12] = -123;
      abyte[13] = 32;
      abyte[14] = -108;
      abyte[15] = 1;
      this.spr_u2019_ = abyte;
      this.spr_u2018_ = 32;
      this.spr_u201D_ = this.spr_u2018_ / 2;
      this.spr_u203C_ = (byte[][])null;
      this.spr_u201C_ = spr_u2528__u244A_/* $VF was: spr┨⑊ */();
   }

   @Override
   public int spr_u2543_(byte[] arg0, int arg1, byte[] arg2, int arg3) throws com.spire.presentation.packages.sprddl, java.lang.IllegalStateException {
      byte[][] recoveredValue0 = ((com.spire.presentation.packages.sprwbl)(this)).spr_u203C_;
      if (!(recoveredValue0 != null)) {
         java.lang.IllegalStateException recoveredValue4 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprjbz.spr_u2156__u201C_((java.lang.String)(("m\u0016y\r\u0019m\u001bkuk\u001ah\u001fyO7M0D<\n7E-\n0D0^0K5C*O="))))));
         throw recoveredValue4;
      }
      int recoveredValue5 = (arg1 + 16);
      int recoveredValue6 = arg0.length;
      if (!(recoveredValue5 <= recoveredValue6)) {
         com.spire.presentation.packages.sprddl recoveredValue10 = new com.spire.presentation.packages.sprddl((java.lang.String)((com.spire.presentation.packages.sprstq.spr_u2156__u201C_((java.lang.String)(("$6=-9x/-+>(*m,\"7m+%7?,"))))));
         throw recoveredValue10;
      }
      int recoveredValue11 = (arg3 + 16);
      int recoveredValue12 = arg2.length;
      if (!(recoveredValue11 <= recoveredValue12)) {
         com.spire.presentation.packages.sprwjl recoveredValue16 = new com.spire.presentation.packages.sprwjl((java.lang.String)((com.spire.presentation.packages.sprjbz.spr_u2156__u201C_((java.lang.String)(("6_-Z,^yH,L?O+\n-E6\n*B6X-"))))));
         throw recoveredValue16;
      }
      this.spr_u2504__u244A_((byte[])(arg0), (int)(arg1), (byte[])(arg2), (int)(arg3));
      return (int)(16);
   }

   static {
      byte[] abyte = new byte[256];
      boolean flag = true;
      abyte[0] = -4;
      abyte[1] = -18;
      abyte[2] = -35;
      abyte[3] = 17;
      abyte[4] = -49;
      abyte[5] = 110;
      abyte[6] = 49;
      abyte[7] = 22;
      abyte[8] = -5;
      abyte[9] = -60;
      abyte[10] = -6;
      abyte[11] = -38;
      abyte[12] = 35;
      abyte[13] = -59;
      abyte[14] = 4;
      abyte[15] = 77;
      abyte[16] = -23;
      abyte[17] = 119;
      abyte[18] = -16;
      abyte[19] = -37;
      abyte[20] = -109;
      abyte[21] = 46;
      abyte[22] = -103;
      abyte[23] = -70;
      abyte[24] = 23;
      abyte[25] = 54;
      abyte[26] = -15;
      abyte[27] = -69;
      abyte[28] = 20;
      abyte[29] = -51;
      abyte[30] = 95;
      abyte[31] = -63;
      abyte[32] = -7;
      abyte[33] = 24;
      abyte[34] = 101;
      abyte[35] = 90;
      abyte[36] = -30;
      abyte[37] = 92;
      abyte[38] = -17;
      abyte[39] = 33;
      abyte[40] = -127;
      abyte[41] = 28;
      abyte[42] = 60;
      abyte[43] = 66;
      abyte[44] = -117;
      abyte[45] = 1;
      abyte[46] = -114;
      abyte[47] = 79;
      abyte[48] = 5;
      abyte[49] = -124;
      abyte[50] = 2;
      abyte[51] = -82;
      abyte[52] = -29;
      abyte[53] = 106;
      abyte[54] = -113;
      abyte[55] = -96;
      abyte[56] = 6;
      abyte[57] = 11;
      abyte[58] = -19;
      abyte[59] = -104;
      abyte[60] = 127;
      abyte[61] = -44;
      abyte[62] = -45;
      abyte[63] = 31;
      abyte[64] = -21;
      abyte[65] = 52;
      abyte[66] = 44;
      abyte[67] = 81;
      abyte[68] = -22;
      abyte[69] = -56;
      abyte[70] = 72;
      abyte[71] = -85;
      abyte[72] = -14;
      abyte[73] = 42;
      abyte[74] = 104;
      abyte[75] = -94;
      abyte[76] = -3;
      abyte[77] = 58;
      abyte[78] = -50;
      abyte[79] = -52;
      abyte[80] = -75;
      abyte[81] = 112;
      abyte[82] = 14;
      abyte[83] = 86;
      abyte[84] = 8;
      abyte[85] = 12;
      abyte[86] = 118;
      abyte[87] = 18;
      abyte[88] = -65;
      abyte[89] = 114;
      abyte[90] = 19;
      abyte[91] = 71;
      abyte[92] = -100;
      abyte[93] = -73;
      abyte[94] = 93;
      abyte[95] = -121;
      abyte[96] = 21;
      abyte[97] = -95;
      abyte[98] = -106;
      abyte[99] = 41;
      abyte[100] = 16;
      abyte[101] = 123;
      abyte[102] = -102;
      abyte[103] = -57;
      abyte[104] = -13;
      abyte[105] = -111;
      abyte[106] = 120;
      abyte[107] = 111;
      abyte[108] = -99;
      abyte[109] = -98;
      abyte[110] = -78;
      abyte[111] = -79;
      abyte[112] = 50;
      abyte[113] = 117;
      abyte[114] = 25;
      abyte[115] = 61;
      abyte[116] = -1;
      abyte[117] = 53;
      abyte[118] = -118;
      abyte[119] = 126;
      abyte[120] = 109;
      abyte[121] = 84;
      abyte[122] = -58;
      abyte[123] = -128;
      abyte[124] = -61;
      abyte[125] = -67;
      abyte[126] = 13;
      abyte[127] = 87;
      abyte[128] = -33;
      abyte[129] = -11;
      abyte[130] = 36;
      abyte[131] = -87;
      abyte[132] = 62;
      abyte[133] = -88;
      abyte[134] = 67;
      abyte[135] = -55;
      abyte[136] = -41;
      abyte[137] = 121;
      abyte[138] = -42;
      abyte[139] = -10;
      abyte[140] = 124;
      abyte[141] = 34;
      abyte[142] = -71;
      abyte[143] = 3;
      abyte[144] = -32;
      abyte[145] = 15;
      abyte[146] = -20;
      abyte[147] = -34;
      abyte[148] = 122;
      abyte[149] = -108;
      abyte[150] = -80;
      abyte[151] = -68;
      abyte[152] = -36;
      abyte[153] = -24;
      abyte[154] = 40;
      abyte[155] = 80;
      abyte[156] = 78;
      abyte[157] = 51;
      abyte[158] = 10;
      abyte[159] = 74;
      abyte[160] = -89;
      abyte[161] = -105;
      abyte[162] = 96;
      abyte[163] = 115;
      abyte[164] = 30;
      abyte[165] = 0;
      abyte[166] = 98;
      abyte[167] = 68;
      abyte[168] = 26;
      abyte[169] = -72;
      abyte[170] = 56;
      abyte[171] = -126;
      abyte[172] = 100;
      abyte[173] = -97;
      abyte[174] = 38;
      abyte[175] = 65;
      abyte[176] = -83;
      abyte[177] = 69;
      abyte[178] = 70;
      abyte[179] = -110;
      abyte[180] = 39;
      abyte[181] = 94;
      abyte[182] = 85;
      abyte[183] = 47;
      abyte[184] = -116;
      abyte[185] = -93;
      abyte[186] = -91;
      abyte[187] = 125;
      abyte[188] = 105;
      abyte[189] = -43;
      abyte[190] = -107;
      abyte[191] = 59;
      abyte[192] = 7;
      abyte[193] = 88;
      abyte[194] = -77;
      abyte[195] = 64;
      abyte[196] = -122;
      abyte[197] = -84;
      abyte[198] = 29;
      abyte[199] = -9;
      abyte[200] = 48;
      abyte[201] = 55;
      abyte[202] = 107;
      abyte[203] = -28;
      abyte[204] = -120;
      abyte[205] = -39;
      abyte[206] = -25;
      abyte[207] = -119;
      abyte[208] = -31;
      abyte[209] = 27;
      abyte[210] = -125;
      abyte[211] = 73;
      abyte[212] = 76;
      abyte[213] = 63;
      abyte[214] = -8;
      abyte[215] = -2;
      abyte[216] = -115;
      abyte[217] = 83;
      abyte[218] = -86;
      abyte[219] = -112;
      abyte[220] = -54;
      abyte[221] = -40;
      abyte[222] = -123;
      abyte[223] = 97;
      abyte[224] = 32;
      abyte[225] = 113;
      abyte[226] = 103;
      abyte[227] = -92;
      abyte[228] = 45;
      abyte[229] = 43;
      abyte[230] = 9;
      abyte[231] = 91;
      abyte[232] = -53;
      abyte[233] = -101;
      abyte[234] = 37;
      abyte[235] = -48;
      abyte[236] = -66;
      abyte[237] = -27;
      abyte[238] = 108;
      abyte[239] = 82;
      abyte[240] = 89;
      abyte[241] = -90;
      abyte[242] = 116;
      abyte[243] = -46;
      abyte[244] = -26;
      abyte[245] = -12;
      abyte[246] = -76;
      abyte[247] = -64;
      abyte[248] = -47;
      abyte[249] = 102;
      abyte[250] = -81;
      abyte[251] = -62;
      abyte[252] = 57;
      abyte[253] = 75;
      abyte[254] = 99;
      abyte[255] = -74;
      spr_u00B6_ = abyte;
      abyte = new byte[256];
      flag = true;
      abyte[0] = -91;
      abyte[1] = 45;
      abyte[2] = 50;
      abyte[3] = -113;
      abyte[4] = 14;
      abyte[5] = 48;
      abyte[6] = 56;
      abyte[7] = -64;
      abyte[8] = 84;
      abyte[9] = -26;
      abyte[10] = -98;
      abyte[11] = 57;
      abyte[12] = 85;
      abyte[13] = 126;
      abyte[14] = 82;
      abyte[15] = -111;
      abyte[16] = 100;
      abyte[17] = 3;
      abyte[18] = 87;
      abyte[19] = 90;
      abyte[20] = 28;
      abyte[21] = 96;
      abyte[22] = 7;
      abyte[23] = 24;
      abyte[24] = 33;
      abyte[25] = 114;
      abyte[26] = -88;
      abyte[27] = -47;
      abyte[28] = 41;
      abyte[29] = -58;
      abyte[30] = -92;
      abyte[31] = 63;
      abyte[32] = -32;
      abyte[33] = 39;
      abyte[34] = -115;
      abyte[35] = 12;
      abyte[36] = -126;
      abyte[37] = -22;
      abyte[38] = -82;
      abyte[39] = -76;
      abyte[40] = -102;
      abyte[41] = 99;
      abyte[42] = 73;
      abyte[43] = -27;
      abyte[44] = 66;
      abyte[45] = -28;
      abyte[46] = 21;
      abyte[47] = -73;
      abyte[48] = -56;
      abyte[49] = 6;
      abyte[50] = 112;
      abyte[51] = -99;
      abyte[52] = 65;
      abyte[53] = 117;
      abyte[54] = 25;
      abyte[55] = -55;
      abyte[56] = -86;
      abyte[57] = -4;
      abyte[58] = 77;
      abyte[59] = -65;
      abyte[60] = 42;
      abyte[61] = 115;
      abyte[62] = -124;
      abyte[63] = -43;
      abyte[64] = -61;
      abyte[65] = -81;
      abyte[66] = 43;
      abyte[67] = -122;
      abyte[68] = -89;
      abyte[69] = -79;
      abyte[70] = -78;
      abyte[71] = 91;
      abyte[72] = 70;
      abyte[73] = -45;
      abyte[74] = -97;
      abyte[75] = -3;
      abyte[76] = -44;
      abyte[77] = 15;
      abyte[78] = -100;
      abyte[79] = 47;
      abyte[80] = -101;
      abyte[81] = 67;
      abyte[82] = -17;
      abyte[83] = -39;
      abyte[84] = 121;
      abyte[85] = -74;
      abyte[86] = 83;
      abyte[87] = 127;
      abyte[88] = -63;
      abyte[89] = -16;
      abyte[90] = 35;
      abyte[91] = -25;
      abyte[92] = 37;
      abyte[93] = 94;
      abyte[94] = -75;
      abyte[95] = 30;
      abyte[96] = -94;
      abyte[97] = -33;
      abyte[98] = -90;
      abyte[99] = -2;
      abyte[100] = -84;
      abyte[101] = 34;
      abyte[102] = -7;
      abyte[103] = -30;
      abyte[104] = 74;
      abyte[105] = -68;
      abyte[106] = 53;
      abyte[107] = -54;
      abyte[108] = -18;
      abyte[109] = 120;
      abyte[110] = 5;
      abyte[111] = 107;
      abyte[112] = 81;
      abyte[113] = -31;
      abyte[114] = 89;
      abyte[115] = -93;
      abyte[116] = -14;
      abyte[117] = 113;
      abyte[118] = 86;
      abyte[119] = 17;
      abyte[120] = 106;
      abyte[121] = -119;
      abyte[122] = -108;
      abyte[123] = 101;
      abyte[124] = -116;
      abyte[125] = -69;
      abyte[126] = 119;
      abyte[127] = 60;
      abyte[128] = 123;
      abyte[129] = 40;
      abyte[130] = -85;
      abyte[131] = -46;
      abyte[132] = 49;
      abyte[133] = -34;
      abyte[134] = -60;
      abyte[135] = 95;
      abyte[136] = -52;
      abyte[137] = -49;
      abyte[138] = 118;
      abyte[139] = 44;
      abyte[140] = -72;
      abyte[141] = -40;
      abyte[142] = 46;
      abyte[143] = 54;
      abyte[144] = -37;
      abyte[145] = 105;
      abyte[146] = -77;
      abyte[147] = 20;
      abyte[148] = -107;
      abyte[149] = -66;
      abyte[150] = 98;
      abyte[151] = -95;
      abyte[152] = 59;
      abyte[153] = 22;
      abyte[154] = 102;
      abyte[155] = -23;
      abyte[156] = 92;
      abyte[157] = 108;
      abyte[158] = 109;
      abyte[159] = -83;
      abyte[160] = 55;
      abyte[161] = 97;
      abyte[162] = 75;
      abyte[163] = -71;
      abyte[164] = -29;
      abyte[165] = -70;
      abyte[166] = -15;
      abyte[167] = -96;
      abyte[168] = -123;
      abyte[169] = -125;
      abyte[170] = -38;
      abyte[171] = 71;
      abyte[172] = -59;
      abyte[173] = -80;
      abyte[174] = 51;
      abyte[175] = -6;
      abyte[176] = -106;
      abyte[177] = 111;
      abyte[178] = 110;
      abyte[179] = -62;
      abyte[180] = -10;
      abyte[181] = 80;
      abyte[182] = -1;
      abyte[183] = 93;
      abyte[184] = -87;
      abyte[185] = -114;
      abyte[186] = 23;
      abyte[187] = 27;
      abyte[188] = -105;
      abyte[189] = 125;
      abyte[190] = -20;
      abyte[191] = 88;
      abyte[192] = -9;
      abyte[193] = 31;
      abyte[194] = -5;
      abyte[195] = 124;
      abyte[196] = 9;
      abyte[197] = 13;
      abyte[198] = 122;
      abyte[199] = 103;
      abyte[200] = 69;
      abyte[201] = -121;
      abyte[202] = -36;
      abyte[203] = -24;
      abyte[204] = 79;
      abyte[205] = 29;
      abyte[206] = 78;
      abyte[207] = 4;
      abyte[208] = -21;
      abyte[209] = -8;
      abyte[210] = -13;
      abyte[211] = 62;
      abyte[212] = 61;
      abyte[213] = -67;
      abyte[214] = -118;
      abyte[215] = -120;
      abyte[216] = -35;
      abyte[217] = -51;
      abyte[218] = 11;
      abyte[219] = 19;
      abyte[220] = -104;
      abyte[221] = 2;
      abyte[222] = -109;
      abyte[223] = -128;
      abyte[224] = -112;
      abyte[225] = -48;
      abyte[226] = 36;
      abyte[227] = 52;
      abyte[228] = -53;
      abyte[229] = -19;
      abyte[230] = -12;
      abyte[231] = -50;
      abyte[232] = -103;
      abyte[233] = 16;
      abyte[234] = 68;
      abyte[235] = 64;
      abyte[236] = -110;
      abyte[237] = 58;
      abyte[238] = 1;
      abyte[239] = 38;
      abyte[240] = 18;
      abyte[241] = 26;
      abyte[242] = 72;
      abyte[243] = 104;
      abyte[244] = -11;
      abyte[245] = -127;
      abyte[246] = -117;
      abyte[247] = -57;
      abyte[248] = -42;
      abyte[249] = 32;
      abyte[250] = 10;
      abyte[251] = 8;
      abyte[252] = 0;
      abyte[253] = 76;
      abyte[254] = -41;
      abyte[255] = 116;
      spr_u2031_ = abyte;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 16;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprjbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ee\n~j\u001eh\u0018\u0006\u0018i\u001bl");
   }

   private void spr_u2504__u244A_(byte[] arg0, int arg1, byte[] arg2, int arg3) {
      byte[] recoveredValue0 = new byte[16];
      byte[] recoveredValue1 = recoveredValue0;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(arg1), (java.lang.Object)(recoveredValue1), (int)(0), (int)(16));
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprwbl)(this)).spr_u2020_;
      if ((recoveredValue2 ? 1 : 0) == 0) {
         int recoveredValue3 = 9;
         byte[] recoveredValue4 = (byte[])(recoveredValue1);
         int recoveredValue5 = (int)(recoveredValue3);
         int recoveredValue6 = (int)(9);
         looprecoveredValue7: while (true) {
            if (recoveredValue6 <= 0) {
               byte[][] recoveredValue8 = ((com.spire.presentation.packages.sprwbl)(this)).spr_u203C_;
               byte[] recoveredValue9 = recoveredValue8[0];
               this.spr_u2578__u2449_((byte[])(recoveredValue4), (byte[])(recoveredValue9));
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue4), (int)(0), (java.lang.Object)(arg2), (int)(arg3), (int)(16));
               return;
            } else {
               byte[][] recoveredValue10 = ((com.spire.presentation.packages.sprwbl)(this)).spr_u203C_;
               byte[] recoveredValue11 = recoveredValue10[recoveredValue5];
               byte[] recoveredValue12 = this.spr_u2586__u2449_((byte[])(recoveredValue11), (byte[])(recoveredValue4));
               byte[] recoveredValue13 = recoveredValue12;
               int recoveredValue14 = recoveredValue5 + (-1);
               byte[] recoveredValue15 = com.spire.presentation.packages.sproze.spr_u2023__u201D_((byte[])(recoveredValue12), (int)(16));
               byte[] recoveredValue16 = recoveredValue15;
               byte[] recoveredValue17 = (byte[])(recoveredValue16);
               int recoveredValue18 = (int)(recoveredValue14);
               int recoveredValue19 = (int)(recoveredValue14);
               recoveredValue4 = recoveredValue17;
               recoveredValue5 = recoveredValue18;
               recoveredValue6 = recoveredValue19;
               continue looprecoveredValue7;
            }
         }
      } else {
         int recoveredValue20 = 0;
         byte[] recoveredValue21 = (byte[])(recoveredValue1);
         int recoveredValue22 = (int)(recoveredValue20);
         int recoveredValue23 = (int)(0);
         looprecoveredValue24: while (true) {
            if (recoveredValue23 >= 9) {
               byte[][] recoveredValue25 = ((com.spire.presentation.packages.sprwbl)(this)).spr_u203C_;
               byte[] recoveredValue26 = recoveredValue25[9];
               this.spr_u2578__u2449_((byte[])(recoveredValue21), (byte[])(recoveredValue26));
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue21), (int)(0), (java.lang.Object)(arg2), (int)(arg3), (int)(16));
               return;
            } else {
               byte[][] recoveredValue27 = ((com.spire.presentation.packages.sprwbl)(this)).spr_u203C_;
               byte[] recoveredValue28 = recoveredValue27[recoveredValue22];
               byte[] recoveredValue29 = this.spr_u2529__u244A_((byte[])(recoveredValue28), (byte[])(recoveredValue21));
               byte[] recoveredValue30 = recoveredValue29;
               int recoveredValue31 = recoveredValue22 + (1);
               byte[] recoveredValue32 = com.spire.presentation.packages.sproze.spr_u2023__u201D_((byte[])(recoveredValue29), (int)(16));
               byte[] recoveredValue33 = recoveredValue32;
               byte[] recoveredValue34 = (byte[])(recoveredValue33);
               int recoveredValue35 = (int)(recoveredValue31);
               int recoveredValue36 = (int)(recoveredValue31);
               recoveredValue21 = recoveredValue34;
               recoveredValue22 = recoveredValue35;
               recoveredValue23 = recoveredValue36;
               continue looprecoveredValue24;
            }
         }
      }
   }

   private void spr_u2500__u244A_(byte[] arg0) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = ((com.spire.presentation.packages.sprwbl)(this)).spr_u2018_;
      if (!(recoveredValue0 == recoveredValue1)) {
         java.lang.IllegalArgumentException recoveredValue5 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprstq.spr_u2156__u201C_((java.lang.String)(("\u0006=4x!=#?90m1#.,4$<cx\u0006=4x#=(<>x97m:(x~jm:4,(x`x\u007fm{x/19yly"))))));
         throw recoveredValue5;
      }
      byte[][] recoveredValue6 = new byte[10][];
      ((com.spire.presentation.packages.sprwbl)(this)).spr_u203C_ = recoveredValue6;
      int recoveredValue7 = 0;
      int recoveredValue8 = (int)(recoveredValue7);
      int recoveredValue9 = (int)(0);
      looprecoveredValue10: while (true) {
         if (recoveredValue9 >= 10) {
            int recoveredValue11 = ((com.spire.presentation.packages.sprwbl)(this)).spr_u201D_;
            byte[] recoveredValue12 = new byte[recoveredValue11];
            byte[] recoveredValue13 = recoveredValue12;
            int recoveredValue14 = ((com.spire.presentation.packages.sprwbl)(this)).spr_u201D_;
            byte[] recoveredValue15 = new byte[recoveredValue14];
            byte[] recoveredValue16 = recoveredValue15;
            int recoveredValue17 = 0;
            int recoveredValue18 = (int)(recoveredValue17);
            int recoveredValue19 = (int)(0);
            looprecoveredValue20: while (true) {
               int recoveredValue21 = ((com.spire.presentation.packages.sprwbl)(this)).spr_u201D_;
               if (recoveredValue19 >= recoveredValue21) {
                  int recoveredValue22 = ((com.spire.presentation.packages.sprwbl)(this)).spr_u201D_;
                  byte[] recoveredValue23 = new byte[recoveredValue22];
                  byte[] recoveredValue24 = recoveredValue23;
                  int recoveredValue25 = 1;
                  int recoveredValue26 = (int)(recoveredValue25);
                  int recoveredValue27 = (int)(1);
                  looprecoveredValue28: while (true) {
                     if (recoveredValue27 >= 5) {
                        return;
                     } else {
                        int recoveredValue29 = 1;
                        int recoveredValue30 = (int)(recoveredValue29);
                        int recoveredValue31 = (int)(1);
                        looprecoveredValue32: while (true) {
                           if (recoveredValue31 > 8) {
                              byte[][] recoveredValue33 = ((com.spire.presentation.packages.sprwbl)(this)).spr_u203C_;
                              int recoveredValue34 = (2 * recoveredValue26);
                              byte[] recoveredValue35 = recoveredValue33[recoveredValue34];
                              int recoveredValue36 = ((com.spire.presentation.packages.sprwbl)(this)).spr_u201D_;
                              java.lang.System.arraycopy((java.lang.Object)(recoveredValue13), (int)(0), (java.lang.Object)(recoveredValue35), (int)(0), (int)(recoveredValue36));
                              byte[][] recoveredValue37 = ((com.spire.presentation.packages.sprwbl)(this)).spr_u203C_;
                              int recoveredValue38 = (2 * recoveredValue26);
                              int recoveredValue39 = (recoveredValue38 + 1);
                              byte[] recoveredValue40 = recoveredValue37[recoveredValue39];
                              int recoveredValue41 = recoveredValue26 + (1);
                              int recoveredValue42 = ((com.spire.presentation.packages.sprwbl)(this)).spr_u201D_;
                              java.lang.System.arraycopy((java.lang.Object)(recoveredValue16), (int)(0), (java.lang.Object)(recoveredValue40), (int)(0), (int)(recoveredValue42));
                              int recoveredValue43 = (int)(recoveredValue41);
                              int recoveredValue44 = (int)(recoveredValue41);
                              recoveredValue26 = recoveredValue43;
                              recoveredValue27 = recoveredValue44;
                              continue looprecoveredValue28;
                           } else {
                              int recoveredValue45 = (recoveredValue26 - 1);
                              int recoveredValue46 = (8 * recoveredValue45);
                              int recoveredValue47 = (recoveredValue46 + recoveredValue30);
                              int recoveredValue48 = recoveredValue30 + (1);
                              this.spr_u2587__u2449_((byte[])(recoveredValue24), (int)(recoveredValue47));
                              this.spr_u258B__u2449_((byte[])(recoveredValue24), (byte[])(recoveredValue13), (byte[])(recoveredValue16));
                              int recoveredValue49 = (int)(recoveredValue48);
                              int recoveredValue50 = (int)(recoveredValue48);
                              recoveredValue30 = recoveredValue49;
                              recoveredValue31 = recoveredValue50;
                              continue looprecoveredValue32;
                           }
                        }
                     }
                  }
               } else {
                  byte[][] recoveredValue51 = ((com.spire.presentation.packages.sprwbl)(this)).spr_u203C_;
                  byte[] recoveredValue52 = recoveredValue51[0];
                  byte recoveredValue53 = arg0[recoveredValue18];
                  recoveredValue13[recoveredValue18] = recoveredValue53;
                  recoveredValue52[recoveredValue18] = recoveredValue53;
                  byte[][] recoveredValue54 = ((com.spire.presentation.packages.sprwbl)(this)).spr_u203C_;
                  byte[] recoveredValue55 = recoveredValue54[1];
                  int recoveredValue56 = ((com.spire.presentation.packages.sprwbl)(this)).spr_u201D_;
                  int recoveredValue57 = (recoveredValue18 + recoveredValue56);
                  byte recoveredValue58 = arg0[recoveredValue57];
                  recoveredValue16[recoveredValue18] = recoveredValue58;
                  int recoveredValue59 = recoveredValue18 + (1);
                  recoveredValue55[recoveredValue18] = recoveredValue58;
                  int recoveredValue60 = (int)(recoveredValue59);
                  int recoveredValue61 = (int)(recoveredValue59);
                  recoveredValue18 = recoveredValue60;
                  recoveredValue19 = recoveredValue61;
                  continue looprecoveredValue20;
               }
            }
         } else {
            byte[][] recoveredValue62 = ((com.spire.presentation.packages.sprwbl)(this)).spr_u203C_;
            int recoveredValue63 = ((com.spire.presentation.packages.sprwbl)(this)).spr_u201D_;
            byte[] recoveredValue64 = new byte[recoveredValue63];
            int recoveredValue65 = recoveredValue8 + (1);
            ((java.lang.Object[])(recoveredValue62))[recoveredValue8] = recoveredValue64;
            int recoveredValue66 = (int)(recoveredValue65);
            int recoveredValue67 = (int)(recoveredValue65);
            recoveredValue8 = recoveredValue66;
            recoveredValue9 = recoveredValue67;
            continue looprecoveredValue10;
         }
      }
   }

   private static byte[][] spr_u2528__u244A_() {
      byte[][] recoveredValue0 = new byte[256][];
      byte[][] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= 256) {
            return (byte[][])(recoveredValue1);
         } else {
            byte[] recoveredValue6 = new byte[256];
            ((java.lang.Object[])(recoveredValue1))[recoveredValue3] = recoveredValue6;
            int recoveredValue7 = 0;
            int recoveredValue8 = (int)(recoveredValue7);
            int recoveredValue9 = (int)(0);
            looprecoveredValue10: while (true) {
               if (recoveredValue9 >= 256) {
                  int recoveredValue11 = recoveredValue3 + (1);
                  int recoveredValue12 = (int)(recoveredValue11);
                  int recoveredValue13 = (int)(recoveredValue11);
                  recoveredValue3 = recoveredValue12;
                  recoveredValue4 = recoveredValue13;
                  continue looprecoveredValue5;
               } else {
                  byte[] recoveredValue14 = recoveredValue1[recoveredValue3];
                  byte recoveredValue15 = (byte)(recoveredValue3);
                  byte recoveredValue16 = (byte)(recoveredValue8);
                  byte recoveredValue17 = com.spire.presentation.packages.sprwbl.spr_u2528__u2449_((byte)(recoveredValue15), (byte)(recoveredValue16));
                  int recoveredValue18 = recoveredValue8 + (1);
                  recoveredValue14[recoveredValue8] = recoveredValue17;
                  int recoveredValue19 = (int)(recoveredValue18);
                  int recoveredValue20 = (int)(recoveredValue18);
                  recoveredValue8 = recoveredValue19;
                  recoveredValue9 = recoveredValue20;
                  continue looprecoveredValue10;
               }
            }
         }
      }
   }

   private void spr_u258B__u2449_(byte[] arg0, byte[] arg1, byte[] arg2) {
      byte[] recoveredValue0 = this.spr_u2529__u244A_((byte[])(arg0), (byte[])(arg1));
      byte[] recoveredValue1 = recoveredValue0;
      this.spr_u2578__u2449_((byte[])(recoveredValue0), (byte[])(arg2));
      int recoveredValue2 = ((com.spire.presentation.packages.sprwbl)(this)).spr_u201D_;
      java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(arg2), (int)(0), (int)(recoveredValue2));
      int recoveredValue3 = ((com.spire.presentation.packages.sprwbl)(this)).spr_u201D_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(0), (java.lang.Object)(arg1), (int)(0), (int)(recoveredValue3));
      return;
   }

   private byte[] spr_u2529__u244A_(byte[] arg0, byte[] arg1) {
      int recoveredValue0 = arg0.length;
      byte[] recoveredValue1 = com.spire.presentation.packages.sproze.spr_u2023__u201D_((byte[])(arg0), (int)(recoveredValue0));
      byte[] recoveredValue2 = recoveredValue1;
      this.spr_u2578__u2449_((byte[])(recoveredValue2), (byte[])(arg1));
      this.spr_u252A__u2449_((byte[])(recoveredValue2));
      this.spr_u2516__u2449_((byte[])(recoveredValue2));
      return (byte[])(recoveredValue2);
   }

   private void spr_u2587__u2449_(byte[] arg0, int arg1) {
      com.spire.presentation.packages.sproze.spr_u2579__uFE3C_((byte[])(arg0));
      byte recoveredValue0 = (byte)(arg1);
      arg0[15] = recoveredValue0;
      this.spr_u2516__u2449_((byte[])(arg0));
      return;
   }

   private byte[] spr_u2586__u2449_(byte[] arg0, byte[] arg1) {
      int recoveredValue0 = arg0.length;
      byte[] recoveredValue1 = com.spire.presentation.packages.sproze.spr_u2023__u201D_((byte[])(arg0), (int)(recoveredValue0));
      byte[] recoveredValue2 = recoveredValue1;
      this.spr_u2578__u2449_((byte[])(recoveredValue2), (byte[])(arg1));
      this.spr_u257D__u2449_((byte[])(recoveredValue2));
      this.spr_u252E__u2449_((byte[])(recoveredValue2));
      return (byte[])(recoveredValue2);
   }

   private void spr_u2578__u2449_(byte[] arg0, byte[] arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = arg0.length;
         if (recoveredValue2 >= recoveredValue4) {
            return;
         } else {
            byte recoveredValue5 = arg0[recoveredValue1];
            byte recoveredValue6 = arg1[recoveredValue1];
            int recoveredValue7 = (recoveredValue5 ^ recoveredValue6);
            byte recoveredValue8 = (byte)(recoveredValue7);
            int recoveredValue9 = recoveredValue1 + (1);
            arg0[recoveredValue1] = recoveredValue8;
            int recoveredValue10 = (int)(recoveredValue9);
            int recoveredValue11 = (int)(recoveredValue9);
            recoveredValue1 = recoveredValue10;
            recoveredValue2 = recoveredValue11;
            continue looprecoveredValue3;
         }
      }
   }

   private static byte spr_u2528__u2449_(byte arg0, byte arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(arg0);
      int recoveredValue3 = (int)(arg1);
      int recoveredValue4 = (int)(recoveredValue0);
      int recoveredValue5 = (int)(recoveredValue1);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= 8) {
            return (byte)((byte)(recoveredValue4));
         } else {
            if (recoveredValue2 == 0) {
               return (byte)((byte)(recoveredValue4));
            } else {
               if (recoveredValue3 == 0) {
                  return (byte)((byte)(recoveredValue4));
               } else {
                  int recoveredValue8 = (recoveredValue3 & 1);
                  if (recoveredValue8 == 0) {
                     int recoveredValue9 = (recoveredValue2 & 128);
                     byte recoveredValue10 = (byte)(recoveredValue9);
                     byte recoveredValue11 = recoveredValue10;
                     int recoveredValue12 = (recoveredValue2 << 1);
                     byte recoveredValue13 = (byte)(recoveredValue12);
                     byte recoveredValue14 = recoveredValue13;
                     if (recoveredValue11 == 0) {
                        int recoveredValue15 = (recoveredValue3 >> 1);
                        byte recoveredValue16 = (byte)(recoveredValue15);
                        byte recoveredValue17 = recoveredValue16;
                        int recoveredValue18 = (recoveredValue5 + 1);
                        byte recoveredValue19 = (byte)(recoveredValue18);
                        byte recoveredValue20 = recoveredValue19;
                        int recoveredValue21 = (int)(recoveredValue14);
                        int recoveredValue22 = (int)(recoveredValue17);
                        int recoveredValue23 = (int)(recoveredValue4);
                        int recoveredValue24 = (int)(recoveredValue20);
                        int recoveredValue25 = (int)(recoveredValue19);
                        recoveredValue2 = recoveredValue21;
                        recoveredValue3 = recoveredValue22;
                        recoveredValue4 = recoveredValue23;
                        recoveredValue5 = recoveredValue24;
                        recoveredValue6 = recoveredValue25;
                        continue looprecoveredValue7;
                     } else {
                        int recoveredValue26 = (recoveredValue14 ^ 195);
                        byte recoveredValue27 = (byte)(recoveredValue26);
                        byte recoveredValue28 = recoveredValue27;
                        int recoveredValue29 = (recoveredValue3 >> 1);
                        byte recoveredValue30 = (byte)(recoveredValue29);
                        byte recoveredValue31 = recoveredValue30;
                        int recoveredValue32 = (recoveredValue5 + 1);
                        byte recoveredValue33 = (byte)(recoveredValue32);
                        byte recoveredValue34 = recoveredValue33;
                        int recoveredValue35 = (int)(recoveredValue28);
                        int recoveredValue36 = (int)(recoveredValue31);
                        int recoveredValue37 = (int)(recoveredValue4);
                        int recoveredValue38 = (int)(recoveredValue34);
                        int recoveredValue39 = (int)(recoveredValue33);
                        recoveredValue2 = recoveredValue35;
                        recoveredValue3 = recoveredValue36;
                        recoveredValue4 = recoveredValue37;
                        recoveredValue5 = recoveredValue38;
                        recoveredValue6 = recoveredValue39;
                        continue looprecoveredValue7;
                     }
                  } else {
                     int recoveredValue40 = (recoveredValue4 ^ recoveredValue2);
                     byte recoveredValue41 = (byte)(recoveredValue40);
                     byte recoveredValue42 = recoveredValue41;
                     int recoveredValue43 = (recoveredValue2 & 128);
                     byte recoveredValue44 = (byte)(recoveredValue43);
                     byte recoveredValue45 = recoveredValue44;
                     int recoveredValue46 = (recoveredValue2 << 1);
                     byte recoveredValue47 = (byte)(recoveredValue46);
                     byte recoveredValue48 = recoveredValue47;
                     if (recoveredValue45 == 0) {
                        int recoveredValue49 = (recoveredValue3 >> 1);
                        byte recoveredValue50 = (byte)(recoveredValue49);
                        byte recoveredValue51 = recoveredValue50;
                        int recoveredValue52 = (recoveredValue5 + 1);
                        byte recoveredValue53 = (byte)(recoveredValue52);
                        byte recoveredValue54 = recoveredValue53;
                        int recoveredValue55 = (int)(recoveredValue48);
                        int recoveredValue56 = (int)(recoveredValue51);
                        int recoveredValue57 = (int)(recoveredValue42);
                        int recoveredValue58 = (int)(recoveredValue54);
                        int recoveredValue59 = (int)(recoveredValue53);
                        recoveredValue2 = recoveredValue55;
                        recoveredValue3 = recoveredValue56;
                        recoveredValue4 = recoveredValue57;
                        recoveredValue5 = recoveredValue58;
                        recoveredValue6 = recoveredValue59;
                        continue looprecoveredValue7;
                     } else {
                        int recoveredValue60 = (recoveredValue48 ^ 195);
                        byte recoveredValue61 = (byte)(recoveredValue60);
                        byte recoveredValue62 = recoveredValue61;
                        int recoveredValue63 = (recoveredValue3 >> 1);
                        byte recoveredValue64 = (byte)(recoveredValue63);
                        byte recoveredValue65 = recoveredValue64;
                        int recoveredValue66 = (recoveredValue5 + 1);
                        byte recoveredValue67 = (byte)(recoveredValue66);
                        byte recoveredValue68 = recoveredValue67;
                        int recoveredValue69 = (int)(recoveredValue62);
                        int recoveredValue70 = (int)(recoveredValue65);
                        int recoveredValue71 = (int)(recoveredValue42);
                        int recoveredValue72 = (int)(recoveredValue68);
                        int recoveredValue73 = (int)(recoveredValue67);
                        recoveredValue2 = recoveredValue69;
                        recoveredValue3 = recoveredValue70;
                        recoveredValue4 = recoveredValue71;
                        recoveredValue5 = recoveredValue72;
                        recoveredValue6 = recoveredValue73;
                        continue looprecoveredValue7;
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u252E__u2449_(byte[] arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = arg0.length;
         if (recoveredValue2 >= recoveredValue4) {
            return;
         } else {
            byte[] recoveredValue5 = com.spire.presentation.packages.sprwbl.spr_u2031_;
            byte recoveredValue6 = arg0[recoveredValue1];
            int recoveredValue7 = this.spr_u2506__u2449_((byte)(recoveredValue6));
            byte recoveredValue8 = recoveredValue5[recoveredValue7];
            int recoveredValue9 = recoveredValue1 + (1);
            arg0[recoveredValue1] = recoveredValue8;
            int recoveredValue10 = (int)(recoveredValue9);
            int recoveredValue11 = (int)(recoveredValue9);
            recoveredValue1 = recoveredValue10;
            recoveredValue2 = recoveredValue11;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u2516__u2449_(byte[] arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 16) {
            return;
         } else {
            int recoveredValue4 = recoveredValue1 + (1);
            this.spr_uFE3B__u244A_((byte[])(arg0));
            int recoveredValue5 = (int)(recoveredValue4);
            int recoveredValue6 = (int)(recoveredValue4);
            recoveredValue1 = recoveredValue5;
            recoveredValue2 = recoveredValue6;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u252A__u2449_(byte[] arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = arg0.length;
         if (recoveredValue2 >= recoveredValue4) {
            return;
         } else {
            byte[] recoveredValue5 = com.spire.presentation.packages.sprwbl.spr_u00B6_;
            byte recoveredValue6 = arg0[recoveredValue1];
            int recoveredValue7 = this.spr_u2506__u2449_((byte)(recoveredValue6));
            byte recoveredValue8 = recoveredValue5[recoveredValue7];
            int recoveredValue9 = recoveredValue1 + (1);
            arg0[recoveredValue1] = recoveredValue8;
            int recoveredValue10 = (int)(recoveredValue9);
            int recoveredValue11 = (int)(recoveredValue9);
            recoveredValue1 = recoveredValue10;
            recoveredValue2 = recoveredValue11;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u257D__u2449_(byte[] arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 16) {
            return;
         } else {
            int recoveredValue4 = recoveredValue1 + (1);
            this.spr_u215A__u2449_((byte[])(arg0));
            int recoveredValue5 = (int)(recoveredValue4);
            int recoveredValue6 = (int)(recoveredValue4);
            recoveredValue1 = recoveredValue5;
            recoveredValue2 = recoveredValue6;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_uFE3B__u244A_(byte[] arg0) {
      byte recoveredValue0 = this.spr_u2513__u2449_((byte[])(arg0));
      byte recoveredValue1 = recoveredValue0;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(arg0), (int)(1), (int)(15));
      arg0[0] = recoveredValue1;
      return;
   }

   private int spr_u2506__u2449_(byte arg0) {
      int recoveredValue0 = (arg0 & 255);
      return (int)(recoveredValue0);
   }

   private void spr_u215A__u2449_(byte[] arg0) {
      byte[] recoveredValue0 = new byte[16];
      byte[] recoveredValue1 = recoveredValue0;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(1), (java.lang.Object)(recoveredValue1), (int)(0), (int)(15));
      byte recoveredValue2 = arg0[0];
      recoveredValue1[15] = recoveredValue2;
      byte recoveredValue3 = this.spr_u2513__u2449_((byte[])(recoveredValue1));
      byte recoveredValue4 = recoveredValue3;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(1), (java.lang.Object)(arg0), (int)(0), (int)(15));
      arg0[15] = recoveredValue4;
      return;
   }

   private byte spr_u2513__u2449_(byte[] arg0) {
      byte recoveredValue0 = arg0[15];
      byte recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 14;
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(recoveredValue2);
      int recoveredValue5 = (int)(14);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 < 0) {
            return (byte)((byte)(recoveredValue3));
         } else {
            byte[][] recoveredValue7 = ((com.spire.presentation.packages.sprwbl)(this)).spr_u201C_;
            byte recoveredValue8 = arg0[recoveredValue4];
            int recoveredValue9 = this.spr_u2506__u2449_((byte)(recoveredValue8));
            byte[] recoveredValue10 = recoveredValue7[recoveredValue9];
            byte[] recoveredValue11 = ((com.spire.presentation.packages.sprwbl)(this)).spr_u2019_;
            byte recoveredValue12 = recoveredValue11[recoveredValue4];
            int recoveredValue13 = this.spr_u2506__u2449_((byte)(recoveredValue12));
            byte recoveredValue14 = recoveredValue10[recoveredValue13];
            int recoveredValue15 = recoveredValue4 + (-1);
            int recoveredValue16 = (recoveredValue3 ^ recoveredValue14);
            byte recoveredValue17 = (byte)(recoveredValue16);
            byte recoveredValue18 = recoveredValue17;
            int recoveredValue19 = (int)(recoveredValue18);
            int recoveredValue20 = (int)(recoveredValue15);
            int recoveredValue21 = (int)(recoveredValue15);
            recoveredValue3 = recoveredValue19;
            recoveredValue4 = recoveredValue20;
            recoveredValue5 = recoveredValue21;
            continue looprecoveredValue6;
         }
      }
   }
}
