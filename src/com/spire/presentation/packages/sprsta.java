package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprsta extends spryua {
   private static final long[] spr_u00B6_;
   private long[] spr_u201C_;
   private int spr_u2018_;
   private static final long[] spr_u2020_;
   private int spr_u2026_;
   private static final int spr_u203C_ = 64;
   private static final int[] spr_u2031_;

   

   static {
      long[] along = new long[64];
      boolean flag = true;
      along[0] = 1L;
      along[1] = 2L;
      along[2] = 4L;
      along[3] = 8L;
      along[4] = 16L;
      along[5] = 32L;
      along[6] = 64L;
      along[7] = 128L;
      along[8] = 256L;
      along[9] = 512L;
      along[10] = 1024L;
      along[11] = 2048L;
      along[12] = 4096L;
      along[13] = 8192L;
      along[14] = 16384L;
      along[15] = 32768L;
      along[16] = 65536L;
      along[17] = 131072L;
      along[18] = 262144L;
      along[19] = 524288L;
      along[20] = 1048576L;
      along[21] = 2097152L;
      along[22] = 4194304L;
      along[23] = 8388608L;
      along[24] = 16777216L;
      along[25] = 33554432L;
      along[26] = 67108864L;
      along[27] = 134217728L;
      along[28] = 268435456L;
      along[29] = 536870912L;
      along[30] = 1073741824L;
      along[31] = 2147483648L;
      along[32] = 4294967296L;
      along[33] = 8589934592L;
      along[34] = 17179869184L;
      along[35] = 34359738368L;
      along[36] = 68719476736L;
      along[37] = 137438953472L;
      along[38] = 274877906944L;
      along[39] = 549755813888L;
      along[40] = 1099511627776L;
      along[41] = 2199023255552L;
      along[42] = 4398046511104L;
      along[43] = 8796093022208L;
      along[44] = 17592186044416L;
      along[45] = 35184372088832L;
      along[46] = 70368744177664L;
      along[47] = 140737488355328L;
      along[48] = 281474976710656L;
      along[49] = 562949953421312L;
      along[50] = 1125899906842624L;
      along[51] = 2251799813685248L;
      along[52] = 4503599627370496L;
      along[53] = 9007199254740992L;
      along[54] = 18014398509481984L;
      along[55] = 36028797018963968L;
      along[56] = 72057594037927936L;
      along[57] = 144115188075855872L;
      along[58] = 288230376151711744L;
      along[59] = 576460752303423488L;
      along[60] = 1152921504606846976L;
      along[61] = 2305843009213693952L;
      along[62] = 4611686018427387904L;
      along[63] = Long.MIN_VALUE;
      spr_u00B6_ = along;
      along = new long[64];
      flag = true;
      along[0] = 1L;
      along[1] = 3L;
      along[2] = 7L;
      along[3] = 15L;
      along[4] = 31L;
      along[5] = 63L;
      along[6] = 127L;
      along[7] = 255L;
      along[8] = 511L;
      along[9] = 1023L;
      along[10] = 2047L;
      along[11] = 4095L;
      along[12] = 8191L;
      along[13] = 16383L;
      along[14] = 32767L;
      along[15] = 65535L;
      along[16] = 131071L;
      along[17] = 262143L;
      along[18] = 524287L;
      along[19] = 1048575L;
      along[20] = 2097151L;
      along[21] = 4194303L;
      along[22] = 8388607L;
      along[23] = 16777215L;
      along[24] = 33554431L;
      along[25] = 67108863L;
      along[26] = 134217727L;
      along[27] = 268435455L;
      along[28] = 536870911L;
      along[29] = 1073741823L;
      along[30] = 2147483647L;
      along[31] = 4294967295L;
      along[32] = 8589934591L;
      along[33] = 17179869183L;
      along[34] = 34359738367L;
      along[35] = 68719476735L;
      along[36] = 137438953471L;
      along[37] = 274877906943L;
      along[38] = 549755813887L;
      along[39] = 1099511627775L;
      along[40] = 2199023255551L;
      along[41] = 4398046511103L;
      along[42] = 8796093022207L;
      along[43] = 17592186044415L;
      along[44] = 35184372088831L;
      along[45] = 70368744177663L;
      along[46] = 140737488355327L;
      along[47] = 281474976710655L;
      along[48] = 562949953421311L;
      along[49] = 1125899906842623L;
      along[50] = 2251799813685247L;
      along[51] = 4503599627370495L;
      along[52] = 9007199254740991L;
      along[53] = 18014398509481983L;
      along[54] = 36028797018963967L;
      along[55] = 72057594037927935L;
      along[56] = 144115188075855871L;
      along[57] = 288230376151711743L;
      along[58] = 576460752303423487L;
      along[59] = 1152921504606846975L;
      along[60] = 2305843009213693951L;
      along[61] = 4611686018427387903L;
      along[62] = Long.MAX_VALUE;
      along[63] = -1L;
      spr_u2020_ = along;
      int[] aint = new int[384];
      flag = true;
      aint[0] = 0;
      aint[1] = 0;
      aint[2] = 0;
      aint[3] = 0;
      aint[4] = 0;
      aint[5] = 0;
      aint[6] = 0;
      aint[7] = 0;
      aint[8] = 0;
      aint[9] = 0;
      aint[10] = 0;
      aint[11] = 0;
      aint[12] = 0;
      aint[13] = 0;
      aint[14] = 0;
      aint[15] = 0;
      aint[16] = 0;
      aint[17] = 0;
      aint[18] = 0;
      aint[19] = 0;
      aint[20] = 0;
      aint[21] = 0;
      aint[22] = 0;
      aint[23] = 0;
      aint[24] = 0;
      aint[25] = 0;
      aint[26] = 0;
      aint[27] = 0;
      aint[28] = 0;
      aint[29] = 0;
      aint[30] = 0;
      aint[31] = 0;
      aint[32] = 0;
      aint[33] = 0;
      aint[34] = 0;
      aint[35] = 0;
      aint[36] = 0;
      aint[37] = 0;
      aint[38] = 0;
      aint[39] = 0;
      aint[40] = 0;
      aint[41] = 0;
      aint[42] = 0;
      aint[43] = 0;
      aint[44] = 0;
      aint[45] = 0;
      aint[46] = 0;
      aint[47] = 0;
      aint[48] = 0;
      aint[49] = 0;
      aint[50] = 0;
      aint[51] = 0;
      aint[52] = 0;
      aint[53] = 0;
      aint[54] = 0;
      aint[55] = 0;
      aint[56] = 0;
      aint[57] = 0;
      aint[58] = 0;
      aint[59] = 0;
      aint[60] = 0;
      aint[61] = 0;
      aint[62] = 0;
      aint[63] = 0;
      aint[64] = 1;
      aint[65] = 1;
      aint[66] = 1;
      aint[67] = 1;
      aint[68] = 1;
      aint[69] = 1;
      aint[70] = 1;
      aint[71] = 1;
      aint[72] = 1;
      aint[73] = 1;
      aint[74] = 1;
      aint[75] = 1;
      aint[76] = 1;
      aint[77] = 1;
      aint[78] = 1;
      aint[79] = 1;
      aint[80] = 1;
      aint[81] = 1;
      aint[82] = 1;
      aint[83] = 1;
      aint[84] = 1;
      aint[85] = 1;
      aint[86] = 1;
      aint[87] = 1;
      aint[88] = 1;
      aint[89] = 1;
      aint[90] = 1;
      aint[91] = 1;
      aint[92] = 1;
      aint[93] = 1;
      aint[94] = 1;
      aint[95] = 1;
      aint[96] = 1;
      aint[97] = 1;
      aint[98] = 1;
      aint[99] = 1;
      aint[100] = 1;
      aint[101] = 1;
      aint[102] = 1;
      aint[103] = 1;
      aint[104] = 1;
      aint[105] = 1;
      aint[106] = 1;
      aint[107] = 1;
      aint[108] = 1;
      aint[109] = 1;
      aint[110] = 1;
      aint[111] = 1;
      aint[112] = 1;
      aint[113] = 1;
      aint[114] = 1;
      aint[115] = 1;
      aint[116] = 1;
      aint[117] = 1;
      aint[118] = 1;
      aint[119] = 1;
      aint[120] = 1;
      aint[121] = 1;
      aint[122] = 1;
      aint[123] = 1;
      aint[124] = 1;
      aint[125] = 1;
      aint[126] = 1;
      aint[127] = 1;
      aint[128] = 2;
      aint[129] = 2;
      aint[130] = 2;
      aint[131] = 2;
      aint[132] = 2;
      aint[133] = 2;
      aint[134] = 2;
      aint[135] = 2;
      aint[136] = 2;
      aint[137] = 2;
      aint[138] = 2;
      aint[139] = 2;
      aint[140] = 2;
      aint[141] = 2;
      aint[142] = 2;
      aint[143] = 2;
      aint[144] = 2;
      aint[145] = 2;
      aint[146] = 2;
      aint[147] = 2;
      aint[148] = 2;
      aint[149] = 2;
      aint[150] = 2;
      aint[151] = 2;
      aint[152] = 2;
      aint[153] = 2;
      aint[154] = 2;
      aint[155] = 2;
      aint[156] = 2;
      aint[157] = 2;
      aint[158] = 2;
      aint[159] = 2;
      aint[160] = 2;
      aint[161] = 2;
      aint[162] = 2;
      aint[163] = 2;
      aint[164] = 2;
      aint[165] = 2;
      aint[166] = 2;
      aint[167] = 2;
      aint[168] = 2;
      aint[169] = 2;
      aint[170] = 2;
      aint[171] = 2;
      aint[172] = 2;
      aint[173] = 2;
      aint[174] = 2;
      aint[175] = 2;
      aint[176] = 2;
      aint[177] = 2;
      aint[178] = 2;
      aint[179] = 2;
      aint[180] = 2;
      aint[181] = 2;
      aint[182] = 2;
      aint[183] = 2;
      aint[184] = 2;
      aint[185] = 2;
      aint[186] = 2;
      aint[187] = 2;
      aint[188] = 2;
      aint[189] = 2;
      aint[190] = 2;
      aint[191] = 2;
      aint[192] = 3;
      aint[193] = 3;
      aint[194] = 3;
      aint[195] = 3;
      aint[196] = 3;
      aint[197] = 3;
      aint[198] = 3;
      aint[199] = 3;
      aint[200] = 3;
      aint[201] = 3;
      aint[202] = 3;
      aint[203] = 3;
      aint[204] = 3;
      aint[205] = 3;
      aint[206] = 3;
      aint[207] = 3;
      aint[208] = 3;
      aint[209] = 3;
      aint[210] = 3;
      aint[211] = 3;
      aint[212] = 3;
      aint[213] = 3;
      aint[214] = 3;
      aint[215] = 3;
      aint[216] = 3;
      aint[217] = 3;
      aint[218] = 3;
      aint[219] = 3;
      aint[220] = 3;
      aint[221] = 3;
      aint[222] = 3;
      aint[223] = 3;
      aint[224] = 3;
      aint[225] = 3;
      aint[226] = 3;
      aint[227] = 3;
      aint[228] = 3;
      aint[229] = 3;
      aint[230] = 3;
      aint[231] = 3;
      aint[232] = 3;
      aint[233] = 3;
      aint[234] = 3;
      aint[235] = 3;
      aint[236] = 3;
      aint[237] = 3;
      aint[238] = 3;
      aint[239] = 3;
      aint[240] = 3;
      aint[241] = 3;
      aint[242] = 3;
      aint[243] = 3;
      aint[244] = 3;
      aint[245] = 3;
      aint[246] = 3;
      aint[247] = 3;
      aint[248] = 3;
      aint[249] = 3;
      aint[250] = 3;
      aint[251] = 3;
      aint[252] = 3;
      aint[253] = 3;
      aint[254] = 3;
      aint[255] = 3;
      aint[256] = 4;
      aint[257] = 4;
      aint[258] = 4;
      aint[259] = 4;
      aint[260] = 4;
      aint[261] = 4;
      aint[262] = 4;
      aint[263] = 4;
      aint[264] = 4;
      aint[265] = 4;
      aint[266] = 4;
      aint[267] = 4;
      aint[268] = 4;
      aint[269] = 4;
      aint[270] = 4;
      aint[271] = 4;
      aint[272] = 4;
      aint[273] = 4;
      aint[274] = 4;
      aint[275] = 4;
      aint[276] = 4;
      aint[277] = 4;
      aint[278] = 4;
      aint[279] = 4;
      aint[280] = 4;
      aint[281] = 4;
      aint[282] = 4;
      aint[283] = 4;
      aint[284] = 4;
      aint[285] = 4;
      aint[286] = 4;
      aint[287] = 4;
      aint[288] = 4;
      aint[289] = 4;
      aint[290] = 4;
      aint[291] = 4;
      aint[292] = 4;
      aint[293] = 4;
      aint[294] = 4;
      aint[295] = 4;
      aint[296] = 4;
      aint[297] = 4;
      aint[298] = 4;
      aint[299] = 4;
      aint[300] = 4;
      aint[301] = 4;
      aint[302] = 4;
      aint[303] = 4;
      aint[304] = 4;
      aint[305] = 4;
      aint[306] = 4;
      aint[307] = 4;
      aint[308] = 4;
      aint[309] = 4;
      aint[310] = 4;
      aint[311] = 4;
      aint[312] = 4;
      aint[313] = 4;
      aint[314] = 4;
      aint[315] = 4;
      aint[316] = 4;
      aint[317] = 4;
      aint[318] = 4;
      aint[319] = 4;
      aint[320] = 5;
      aint[321] = 5;
      aint[322] = 5;
      aint[323] = 5;
      aint[324] = 5;
      aint[325] = 5;
      aint[326] = 5;
      aint[327] = 5;
      aint[328] = 5;
      aint[329] = 5;
      aint[330] = 5;
      aint[331] = 5;
      aint[332] = 5;
      aint[333] = 5;
      aint[334] = 5;
      aint[335] = 5;
      aint[336] = 5;
      aint[337] = 5;
      aint[338] = 5;
      aint[339] = 5;
      aint[340] = 5;
      aint[341] = 5;
      aint[342] = 5;
      aint[343] = 5;
      aint[344] = 5;
      aint[345] = 5;
      aint[346] = 5;
      aint[347] = 5;
      aint[348] = 5;
      aint[349] = 5;
      aint[350] = 5;
      aint[351] = 5;
      aint[352] = 5;
      aint[353] = 5;
      aint[354] = 5;
      aint[355] = 5;
      aint[356] = 5;
      aint[357] = 5;
      aint[358] = 5;
      aint[359] = 5;
      aint[360] = 5;
      aint[361] = 5;
      aint[362] = 5;
      aint[363] = 5;
      aint[364] = 5;
      aint[365] = 5;
      aint[366] = 5;
      aint[367] = 5;
      aint[368] = 5;
      aint[369] = 5;
      aint[370] = 5;
      aint[371] = 5;
      aint[372] = 5;
      aint[373] = 5;
      aint[374] = 5;
      aint[375] = 5;
      aint[376] = 5;
      aint[377] = 5;
      aint[378] = 5;
      aint[379] = 5;
      aint[380] = 5;
      aint[381] = 5;
      aint[382] = 5;
      aint[383] = 5;
      spr_u2031_ = aint;
   }

   @Override
   public spri spr_u21A1_/* $VF was: spr↡ */(spri spri) throws RuntimeException {
      sprsta sprsta = new sprsta(this);
      sprsta.spr_u21C6_/* $VF was: spr⇆ */(spri);
      return sprsta;
   }

   public static com.spire.presentation.packages.sprsta spr_u2511__u2046_(com.spire.presentation.packages.sprwla arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprwla)(arg0)).spr_u3028__u2021_();
      int recoveredValue1 = recoveredValue0;
      long[] recoveredValue2 = new long[recoveredValue0];
      long[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = (recoveredValue1 - 1);
         if (recoveredValue6 >= recoveredValue8) {
            int recoveredValue9 = (recoveredValue1 - 1);
            long[] recoveredValue10 = com.spire.presentation.packages.sprsta.spr_u2020_;
            int recoveredValue11 = ((com.spire.presentation.packages.sprwla)(arg0)).spr_u21A0__u2020_();
            int recoveredValue12 = (recoveredValue11 - 1);
            long recoveredValue13 = recoveredValue10[recoveredValue12];
            recoveredValue3[recoveredValue9] = recoveredValue13;
            com.spire.presentation.packages.sprsta recoveredValue15 = new com.spire.presentation.packages.sprsta((com.spire.presentation.packages.sprwla)(arg0), (long[])(recoveredValue3));
            return (com.spire.presentation.packages.sprsta)(recoveredValue15);
         } else {
            int recoveredValue16 = recoveredValue5 + (1);
            recoveredValue3[recoveredValue5] = -1L;
            int recoveredValue17 = (int)(recoveredValue16);
            int recoveredValue18 = (int)(recoveredValue16);
            recoveredValue5 = recoveredValue17;
            recoveredValue6 = recoveredValue18;
            continue looprecoveredValue7;
         }
      }
   }

   @Override
   public java.lang.String spr_u2243_(int arg0) {
      java.lang.String recoveredValue0 = "";
      java.lang.String recoveredValue1 = recoveredValue0;
      long[] recoveredValue2 = this.spr_u2547__u2020_();
      long[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = ((com.spire.presentation.packages.sprsta)(this)).spr_u2026_;
      int recoveredValue5 = recoveredValue4;
      if (arg0 != 2) {
         if (arg0 != 16) {
            return (java.lang.String)(recoveredValue1);
         } else {
            char[] recoveredValue6 = new char[16];
            recoveredValue6[0] = (char)(48);
            recoveredValue6[1] = (char)(49);
            recoveredValue6[2] = (char)(50);
            recoveredValue6[3] = (char)(51);
            recoveredValue6[4] = (char)(52);
            recoveredValue6[5] = (char)(53);
            recoveredValue6[6] = (char)(54);
            recoveredValue6[7] = (char)(55);
            recoveredValue6[8] = (char)(56);
            recoveredValue6[9] = (char)(57);
            recoveredValue6[10] = (char)(97);
            recoveredValue6[11] = (char)(98);
            recoveredValue6[12] = (char)(99);
            recoveredValue6[13] = (char)(100);
            recoveredValue6[14] = (char)(101);
            recoveredValue6[15] = (char)(102);
            char[] recoveredValue7 = recoveredValue6;
            int recoveredValue8 = recoveredValue3.length;
            int recoveredValue9 = (recoveredValue8 - 1);
            int recoveredValue10 = recoveredValue9;
            java.lang.String recoveredValue11 = (java.lang.String)(recoveredValue1);
            int recoveredValue12 = (int)(recoveredValue10);
            int recoveredValue13 = (int)(recoveredValue9);
            looprecoveredValue14: while (true) {
               if (recoveredValue13 < 0) {
                  return (java.lang.String)(recoveredValue11);
               } else {
                  java.lang.StringBuilder recoveredValue16 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue17 = ((java.lang.StringBuilder)(recoveredValue16)).insert((int)(0), (java.lang.String)(recoveredValue11));
                  long recoveredValue18 = recoveredValue3[recoveredValue12];
                  long recoveredValue19 = (recoveredValue18 >>> 60);
                  int recoveredValue20 = (int)(recoveredValue19);
                  int recoveredValue21 = (recoveredValue20 & 15);
                  char recoveredValue22 = recoveredValue7[recoveredValue21];
                  java.lang.StringBuilder recoveredValue23 = ((java.lang.StringBuilder)(recoveredValue17)).append((char)(recoveredValue22));
                  java.lang.String recoveredValue24 = ((java.lang.StringBuilder)(recoveredValue23)).toString();
                  java.lang.String recoveredValue25 = recoveredValue24;
                  java.lang.StringBuilder recoveredValue27 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue28 = ((java.lang.StringBuilder)(recoveredValue27)).insert((int)(0), (java.lang.String)(recoveredValue25));
                  long recoveredValue29 = recoveredValue3[recoveredValue12];
                  long recoveredValue30 = (recoveredValue29 >>> 56);
                  int recoveredValue31 = (int)(recoveredValue30);
                  int recoveredValue32 = (recoveredValue31 & 15);
                  char recoveredValue33 = recoveredValue7[recoveredValue32];
                  java.lang.StringBuilder recoveredValue34 = ((java.lang.StringBuilder)(recoveredValue28)).append((char)(recoveredValue33));
                  java.lang.String recoveredValue35 = ((java.lang.StringBuilder)(recoveredValue34)).toString();
                  java.lang.String recoveredValue36 = recoveredValue35;
                  java.lang.StringBuilder recoveredValue38 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue39 = ((java.lang.StringBuilder)(recoveredValue38)).insert((int)(0), (java.lang.String)(recoveredValue36));
                  long recoveredValue40 = recoveredValue3[recoveredValue12];
                  long recoveredValue41 = (recoveredValue40 >>> 52);
                  int recoveredValue42 = (int)(recoveredValue41);
                  int recoveredValue43 = (recoveredValue42 & 15);
                  char recoveredValue44 = recoveredValue7[recoveredValue43];
                  java.lang.StringBuilder recoveredValue45 = ((java.lang.StringBuilder)(recoveredValue39)).append((char)(recoveredValue44));
                  java.lang.String recoveredValue46 = ((java.lang.StringBuilder)(recoveredValue45)).toString();
                  java.lang.String recoveredValue47 = recoveredValue46;
                  java.lang.StringBuilder recoveredValue49 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue50 = ((java.lang.StringBuilder)(recoveredValue49)).insert((int)(0), (java.lang.String)(recoveredValue47));
                  long recoveredValue51 = recoveredValue3[recoveredValue12];
                  long recoveredValue52 = (recoveredValue51 >>> 48);
                  int recoveredValue53 = (int)(recoveredValue52);
                  int recoveredValue54 = (recoveredValue53 & 15);
                  char recoveredValue55 = recoveredValue7[recoveredValue54];
                  java.lang.StringBuilder recoveredValue56 = ((java.lang.StringBuilder)(recoveredValue50)).append((char)(recoveredValue55));
                  java.lang.String recoveredValue57 = ((java.lang.StringBuilder)(recoveredValue56)).toString();
                  java.lang.String recoveredValue58 = recoveredValue57;
                  java.lang.StringBuilder recoveredValue60 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue61 = ((java.lang.StringBuilder)(recoveredValue60)).insert((int)(0), (java.lang.String)(recoveredValue58));
                  long recoveredValue62 = recoveredValue3[recoveredValue12];
                  long recoveredValue63 = (recoveredValue62 >>> 44);
                  int recoveredValue64 = (int)(recoveredValue63);
                  int recoveredValue65 = (recoveredValue64 & 15);
                  char recoveredValue66 = recoveredValue7[recoveredValue65];
                  java.lang.StringBuilder recoveredValue67 = ((java.lang.StringBuilder)(recoveredValue61)).append((char)(recoveredValue66));
                  java.lang.String recoveredValue68 = ((java.lang.StringBuilder)(recoveredValue67)).toString();
                  java.lang.String recoveredValue69 = recoveredValue68;
                  java.lang.StringBuilder recoveredValue71 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue72 = ((java.lang.StringBuilder)(recoveredValue71)).insert((int)(0), (java.lang.String)(recoveredValue69));
                  long recoveredValue73 = recoveredValue3[recoveredValue12];
                  long recoveredValue74 = (recoveredValue73 >>> 40);
                  int recoveredValue75 = (int)(recoveredValue74);
                  int recoveredValue76 = (recoveredValue75 & 15);
                  char recoveredValue77 = recoveredValue7[recoveredValue76];
                  java.lang.StringBuilder recoveredValue78 = ((java.lang.StringBuilder)(recoveredValue72)).append((char)(recoveredValue77));
                  java.lang.String recoveredValue79 = ((java.lang.StringBuilder)(recoveredValue78)).toString();
                  java.lang.String recoveredValue80 = recoveredValue79;
                  java.lang.StringBuilder recoveredValue82 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue83 = ((java.lang.StringBuilder)(recoveredValue82)).insert((int)(0), (java.lang.String)(recoveredValue80));
                  long recoveredValue84 = recoveredValue3[recoveredValue12];
                  long recoveredValue85 = (recoveredValue84 >>> 36);
                  int recoveredValue86 = (int)(recoveredValue85);
                  int recoveredValue87 = (recoveredValue86 & 15);
                  char recoveredValue88 = recoveredValue7[recoveredValue87];
                  java.lang.StringBuilder recoveredValue89 = ((java.lang.StringBuilder)(recoveredValue83)).append((char)(recoveredValue88));
                  java.lang.String recoveredValue90 = ((java.lang.StringBuilder)(recoveredValue89)).toString();
                  java.lang.String recoveredValue91 = recoveredValue90;
                  java.lang.StringBuilder recoveredValue93 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue94 = ((java.lang.StringBuilder)(recoveredValue93)).insert((int)(0), (java.lang.String)(recoveredValue91));
                  long recoveredValue95 = recoveredValue3[recoveredValue12];
                  long recoveredValue96 = (recoveredValue95 >>> 32);
                  int recoveredValue97 = (int)(recoveredValue96);
                  int recoveredValue98 = (recoveredValue97 & 15);
                  char recoveredValue99 = recoveredValue7[recoveredValue98];
                  java.lang.StringBuilder recoveredValue100 = ((java.lang.StringBuilder)(recoveredValue94)).append((char)(recoveredValue99));
                  java.lang.String recoveredValue101 = ((java.lang.StringBuilder)(recoveredValue100)).toString();
                  java.lang.String recoveredValue102 = recoveredValue101;
                  java.lang.StringBuilder recoveredValue104 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue105 = ((java.lang.StringBuilder)(recoveredValue104)).insert((int)(0), (java.lang.String)(recoveredValue102));
                  long recoveredValue106 = recoveredValue3[recoveredValue12];
                  long recoveredValue107 = (recoveredValue106 >>> 28);
                  int recoveredValue108 = (int)(recoveredValue107);
                  int recoveredValue109 = (recoveredValue108 & 15);
                  char recoveredValue110 = recoveredValue7[recoveredValue109];
                  java.lang.StringBuilder recoveredValue111 = ((java.lang.StringBuilder)(recoveredValue105)).append((char)(recoveredValue110));
                  java.lang.String recoveredValue112 = ((java.lang.StringBuilder)(recoveredValue111)).toString();
                  java.lang.String recoveredValue113 = recoveredValue112;
                  java.lang.StringBuilder recoveredValue115 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue116 = ((java.lang.StringBuilder)(recoveredValue115)).insert((int)(0), (java.lang.String)(recoveredValue113));
                  long recoveredValue117 = recoveredValue3[recoveredValue12];
                  long recoveredValue118 = (recoveredValue117 >>> 24);
                  int recoveredValue119 = (int)(recoveredValue118);
                  int recoveredValue120 = (recoveredValue119 & 15);
                  char recoveredValue121 = recoveredValue7[recoveredValue120];
                  java.lang.StringBuilder recoveredValue122 = ((java.lang.StringBuilder)(recoveredValue116)).append((char)(recoveredValue121));
                  java.lang.String recoveredValue123 = ((java.lang.StringBuilder)(recoveredValue122)).toString();
                  java.lang.String recoveredValue124 = recoveredValue123;
                  java.lang.StringBuilder recoveredValue126 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue127 = ((java.lang.StringBuilder)(recoveredValue126)).insert((int)(0), (java.lang.String)(recoveredValue124));
                  long recoveredValue128 = recoveredValue3[recoveredValue12];
                  long recoveredValue129 = (recoveredValue128 >>> 20);
                  int recoveredValue130 = (int)(recoveredValue129);
                  int recoveredValue131 = (recoveredValue130 & 15);
                  char recoveredValue132 = recoveredValue7[recoveredValue131];
                  java.lang.StringBuilder recoveredValue133 = ((java.lang.StringBuilder)(recoveredValue127)).append((char)(recoveredValue132));
                  java.lang.String recoveredValue134 = ((java.lang.StringBuilder)(recoveredValue133)).toString();
                  java.lang.String recoveredValue135 = recoveredValue134;
                  java.lang.StringBuilder recoveredValue137 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue138 = ((java.lang.StringBuilder)(recoveredValue137)).insert((int)(0), (java.lang.String)(recoveredValue135));
                  long recoveredValue139 = recoveredValue3[recoveredValue12];
                  long recoveredValue140 = (recoveredValue139 >>> 16);
                  int recoveredValue141 = (int)(recoveredValue140);
                  int recoveredValue142 = (recoveredValue141 & 15);
                  char recoveredValue143 = recoveredValue7[recoveredValue142];
                  java.lang.StringBuilder recoveredValue144 = ((java.lang.StringBuilder)(recoveredValue138)).append((char)(recoveredValue143));
                  java.lang.String recoveredValue145 = ((java.lang.StringBuilder)(recoveredValue144)).toString();
                  java.lang.String recoveredValue146 = recoveredValue145;
                  java.lang.StringBuilder recoveredValue148 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue149 = ((java.lang.StringBuilder)(recoveredValue148)).insert((int)(0), (java.lang.String)(recoveredValue146));
                  long recoveredValue150 = recoveredValue3[recoveredValue12];
                  long recoveredValue151 = (recoveredValue150 >>> 12);
                  int recoveredValue152 = (int)(recoveredValue151);
                  int recoveredValue153 = (recoveredValue152 & 15);
                  char recoveredValue154 = recoveredValue7[recoveredValue153];
                  java.lang.StringBuilder recoveredValue155 = ((java.lang.StringBuilder)(recoveredValue149)).append((char)(recoveredValue154));
                  java.lang.String recoveredValue156 = ((java.lang.StringBuilder)(recoveredValue155)).toString();
                  java.lang.String recoveredValue157 = recoveredValue156;
                  java.lang.StringBuilder recoveredValue159 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue160 = ((java.lang.StringBuilder)(recoveredValue159)).insert((int)(0), (java.lang.String)(recoveredValue157));
                  long recoveredValue161 = recoveredValue3[recoveredValue12];
                  long recoveredValue162 = (recoveredValue161 >>> 8);
                  int recoveredValue163 = (int)(recoveredValue162);
                  int recoveredValue164 = (recoveredValue163 & 15);
                  char recoveredValue165 = recoveredValue7[recoveredValue164];
                  java.lang.StringBuilder recoveredValue166 = ((java.lang.StringBuilder)(recoveredValue160)).append((char)(recoveredValue165));
                  java.lang.String recoveredValue167 = ((java.lang.StringBuilder)(recoveredValue166)).toString();
                  java.lang.String recoveredValue168 = recoveredValue167;
                  java.lang.StringBuilder recoveredValue170 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue171 = ((java.lang.StringBuilder)(recoveredValue170)).insert((int)(0), (java.lang.String)(recoveredValue168));
                  long recoveredValue172 = recoveredValue3[recoveredValue12];
                  long recoveredValue173 = (recoveredValue172 >>> 4);
                  int recoveredValue174 = (int)(recoveredValue173);
                  int recoveredValue175 = (recoveredValue174 & 15);
                  char recoveredValue176 = recoveredValue7[recoveredValue175];
                  java.lang.StringBuilder recoveredValue177 = ((java.lang.StringBuilder)(recoveredValue171)).append((char)(recoveredValue176));
                  java.lang.String recoveredValue178 = ((java.lang.StringBuilder)(recoveredValue177)).toString();
                  java.lang.String recoveredValue179 = recoveredValue178;
                  java.lang.StringBuilder recoveredValue181 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue182 = ((java.lang.StringBuilder)(recoveredValue181)).insert((int)(0), (java.lang.String)(recoveredValue179));
                  long recoveredValue183 = recoveredValue3[recoveredValue12];
                  int recoveredValue184 = (int)(recoveredValue183);
                  int recoveredValue185 = (recoveredValue184 & 15);
                  char recoveredValue186 = recoveredValue7[recoveredValue185];
                  java.lang.StringBuilder recoveredValue187 = ((java.lang.StringBuilder)(recoveredValue182)).append((char)(recoveredValue186));
                  java.lang.String recoveredValue188 = ((java.lang.StringBuilder)(recoveredValue187)).toString();
                  java.lang.String recoveredValue189 = recoveredValue188;
                  java.lang.StringBuilder recoveredValue191 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue192 = ((java.lang.StringBuilder)(recoveredValue191)).insert((int)(0), (java.lang.String)(recoveredValue189));
                  java.lang.String recoveredValue193 = " ";
                  int recoveredValue194 = recoveredValue12 + (-1);
                  java.lang.StringBuilder recoveredValue195 = ((java.lang.StringBuilder)(recoveredValue192)).append((java.lang.String)(recoveredValue193));
                  java.lang.String recoveredValue196 = ((java.lang.StringBuilder)(recoveredValue195)).toString();
                  java.lang.String recoveredValue197 = recoveredValue196;
                  java.lang.String recoveredValue198 = (java.lang.String)(recoveredValue197);
                  int recoveredValue199 = (int)(recoveredValue194);
                  int recoveredValue200 = (int)(recoveredValue194);
                  recoveredValue11 = recoveredValue198;
                  recoveredValue12 = recoveredValue199;
                  recoveredValue13 = recoveredValue200;
                  continue looprecoveredValue14;
               }
            }
         }
      } else {
         int recoveredValue201 = (recoveredValue5 - 1);
         int recoveredValue202 = recoveredValue201;
         java.lang.String recoveredValue203 = (java.lang.String)(recoveredValue1);
         int recoveredValue204 = (int)(recoveredValue202);
         int recoveredValue205 = (int)(recoveredValue201);
         looprecoveredValue206: while (true) {
            if (recoveredValue205 < 0) {
               int recoveredValue207 = recoveredValue3.length;
               int recoveredValue208 = (recoveredValue207 - 2);
               int recoveredValue209 = recoveredValue208;
               java.lang.String recoveredValue210 = (java.lang.String)(recoveredValue203);
               int recoveredValue211 = (int)(recoveredValue209);
               int recoveredValue212 = (int)(recoveredValue208);
               looprecoveredValue213: while (true) {
                  if (recoveredValue212 < 0) {
                     return (java.lang.String)(recoveredValue210);
                  } else {
                     int recoveredValue214 = 63;
                     java.lang.String recoveredValue215 = (java.lang.String)(recoveredValue210);
                     int recoveredValue216 = (int)(recoveredValue214);
                     int recoveredValue217 = (int)(63);
                     looprecoveredValue218: while (true) {
                        if (recoveredValue217 < 0) {
                           int recoveredValue219 = recoveredValue211 + (-1);
                           java.lang.String recoveredValue220 = (java.lang.String)(recoveredValue215);
                           int recoveredValue221 = (int)(recoveredValue219);
                           int recoveredValue222 = (int)(recoveredValue219);
                           recoveredValue210 = recoveredValue220;
                           recoveredValue211 = recoveredValue221;
                           recoveredValue212 = recoveredValue222;
                           continue looprecoveredValue213;
                        } else {
                           long recoveredValue223 = recoveredValue3[recoveredValue211];
                           long[] recoveredValue224 = com.spire.presentation.packages.sprsta.spr_u00B6_;
                           long recoveredValue225 = recoveredValue224[recoveredValue216];
                           long recoveredValue226 = (recoveredValue223 & recoveredValue225);
                           int recoveredValue227 = (recoveredValue226 > 0L ? 1 : recoveredValue226 == 0L ? 0 : -1);
                           if (recoveredValue227 != 0) {
                              java.lang.StringBuilder recoveredValue229 = new java.lang.StringBuilder();
                              java.lang.StringBuilder recoveredValue230 = ((java.lang.StringBuilder)(recoveredValue229)).insert((int)(0), (java.lang.String)(recoveredValue215));
                              java.lang.String recoveredValue231 = "1";
                              java.lang.StringBuilder recoveredValue232 = ((java.lang.StringBuilder)(recoveredValue230)).append((java.lang.String)(recoveredValue231));
                              java.lang.String recoveredValue233 = ((java.lang.StringBuilder)(recoveredValue232)).toString();
                              java.lang.String recoveredValue234 = recoveredValue233;
                              int recoveredValue235 = recoveredValue216 + (-1);
                              java.lang.String recoveredValue236 = (java.lang.String)(recoveredValue234);
                              int recoveredValue237 = (int)(recoveredValue235);
                              int recoveredValue238 = (int)(recoveredValue235);
                              recoveredValue215 = recoveredValue236;
                              recoveredValue216 = recoveredValue237;
                              recoveredValue217 = recoveredValue238;
                              continue looprecoveredValue218;
                           } else {
                              java.lang.StringBuilder recoveredValue239 = new java.lang.StringBuilder();
                              java.lang.StringBuilder recoveredValue240 = ((java.lang.StringBuilder)(recoveredValue239)).insert((int)(0), (java.lang.String)(recoveredValue215));
                              java.lang.String recoveredValue241 = "0";
                              java.lang.StringBuilder recoveredValue242 = ((java.lang.StringBuilder)(recoveredValue240)).append((java.lang.String)(recoveredValue241));
                              java.lang.String recoveredValue243 = ((java.lang.StringBuilder)(recoveredValue242)).toString();
                              java.lang.String recoveredValue244 = recoveredValue243;
                              int recoveredValue245 = recoveredValue216 + (-1);
                              java.lang.String recoveredValue246 = (java.lang.String)(recoveredValue244);
                              int recoveredValue247 = (int)(recoveredValue245);
                              int recoveredValue248 = (int)(recoveredValue245);
                              recoveredValue215 = recoveredValue246;
                              recoveredValue216 = recoveredValue247;
                              recoveredValue217 = recoveredValue248;
                              continue looprecoveredValue218;
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue249 = recoveredValue3.length;
               int recoveredValue250 = (recoveredValue249 - 1);
               long recoveredValue251 = recoveredValue3[recoveredValue250];
               long recoveredValue252 = (1L << recoveredValue204);
               long recoveredValue253 = (recoveredValue251 & recoveredValue252);
               int recoveredValue254 = (recoveredValue253 > 0L ? 1 : recoveredValue253 == 0L ? 0 : -1);
               if (recoveredValue254 != 0) {
                  java.lang.StringBuilder recoveredValue256 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue257 = ((java.lang.StringBuilder)(recoveredValue256)).insert((int)(0), (java.lang.String)(recoveredValue203));
                  java.lang.String recoveredValue258 = "1";
                  java.lang.StringBuilder recoveredValue259 = ((java.lang.StringBuilder)(recoveredValue257)).append((java.lang.String)(recoveredValue258));
                  java.lang.String recoveredValue260 = ((java.lang.StringBuilder)(recoveredValue259)).toString();
                  java.lang.String recoveredValue261 = recoveredValue260;
                  int recoveredValue262 = recoveredValue204 + (-1);
                  java.lang.String recoveredValue263 = (java.lang.String)(recoveredValue261);
                  int recoveredValue264 = (int)(recoveredValue262);
                  int recoveredValue265 = (int)(recoveredValue262);
                  recoveredValue203 = recoveredValue263;
                  recoveredValue204 = recoveredValue264;
                  recoveredValue205 = recoveredValue265;
                  continue looprecoveredValue206;
               } else {
                  java.lang.StringBuilder recoveredValue267 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue268 = ((java.lang.StringBuilder)(recoveredValue267)).insert((int)(0), (java.lang.String)(recoveredValue203));
                  java.lang.String recoveredValue269 = "0";
                  java.lang.StringBuilder recoveredValue270 = ((java.lang.StringBuilder)(recoveredValue268)).append((java.lang.String)(recoveredValue269));
                  java.lang.String recoveredValue271 = ((java.lang.StringBuilder)(recoveredValue270)).toString();
                  java.lang.String recoveredValue272 = recoveredValue271;
                  int recoveredValue273 = recoveredValue204 + (-1);
                  java.lang.String recoveredValue274 = (java.lang.String)(recoveredValue272);
                  int recoveredValue275 = (int)(recoveredValue273);
                  int recoveredValue276 = (int)(recoveredValue273);
                  recoveredValue203 = recoveredValue274;
                  recoveredValue204 = recoveredValue275;
                  recoveredValue205 = recoveredValue276;
                  continue looprecoveredValue206;
               }
            }
         }
      }
   }

   @Override
   public BigInteger spr_u222E_/* $VF was: spr∮ */() {
      return new BigInteger(1, this.spr_u21C7_/* $VF was: spr⇇ */());
   }

   public static com.spire.presentation.packages.sprsta spr_u2327__u2042_(com.spire.presentation.packages.sprwla arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprwla)(arg0)).spr_u3028__u2021_();
      long[] recoveredValue1 = new long[recoveredValue0];
      long[] recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprsta recoveredValue4 = new com.spire.presentation.packages.sprsta((com.spire.presentation.packages.sprwla)(arg0), (long[])(recoveredValue2));
      return (com.spire.presentation.packages.sprsta)(recoveredValue4);
   }

   @Override
   public int hashCode() {
      return this.spr_u201C_.hashCode();
   }

   public void spr_u252E__u2020_/* $VF was: spr┮† */() throws ArithmeticException {
      if (this.spr_u21AE_/* $VF was: spr↮ */()) {
         throw new ArithmeticException();
      }

      int i = 31;

      boolean flag;
      for (boolean flag1 = flag = false; !flag1 && i >= 0; flag1 = flag) {
         if ((this.spr_u201D_ - 1 & spr_u00B6_[i]) != 0L) {
            flag = true;
         }

         i--;
      }

      i++;
      sprsta sprsta = spr_u2327__u2042_/* $VF was: spr⌧⁂ */((sprwla)super.spr_u2031_);
      sprsta sprstax = new sprsta(this);
      int j = 1;

      int k;
      for (int i1 = k = i - 1; i1 >= 0; i1 = --k) {
         spryua spryua = (spryua)sprstax.clone();

         int l;
         for (int j1 = l = 1; j1 <= j; j1 = l) {
            l++;
            spryua.spr_u25D1__u2021_/* $VF was: spr◑‡ */();
         }

         sprstax.spr_u21C6_/* $VF was: spr⇆ */(spryua);
         j <<= 1;
         if ((this.spr_u201D_ - 1 & spr_u00B6_[k]) != 0L) {
            j++;
            sprstax.spr_u25D1__u2021_/* $VF was: spr◑‡ */();
            sprstax.spr_u21C6_/* $VF was: spr⇆ */(this);
         }
      }

      sprstax.spr_u25D1__u2021_/* $VF was: spr◑‡ */();
   }

   @Override
   public int spr_u2157__u2021_/* $VF was: spr⅗‡ */() {
      byte b0 = 0;
      int i = this.spr_u2018_ - 1;

      int j;
      int k;
      for (int j1 = j = 0; j1 < i; j1 = ++j) {
         for (int l = k = 0; l < 64; l = ++k) {
            if ((this.spr_u201C_[j] & spr_u00B6_[k]) != 0L) {
               b0 ^= 1;
            }
         }
      }

      j = this.spr_u2026_;

      for (int i1 = k = 0; i1 < j; i1 = ++k) {
         if ((this.spr_u201C_[i] & spr_u00B6_[k]) != 0L) {
            b0 ^= 1;
         }
      }

      return b0;
   }

   @Override
   public spryua spr_u2589__u2020_/* $VF was: spr▉† */() {
      sprsta sprsta = new sprsta(this);
      sprsta.spr_u233B__u2020_/* $VF was: spr⌻† */();
      return sprsta;
   }

   @Override
   public void spr_u232B_/* $VF was: spr⌫ */(spri spri) throws RuntimeException {
      if (!(spri instanceof sprsta)) {
         throw new RuntimeException();
      }

      if (!super.spr_u2031_.equals(((spryua)spri).spr_u2031_)) {
         throw new RuntimeException();
      }

      int i;
      for (int j = i = 0; j < this.spr_u2018_; j = i) {
         int k = i;
         long l = this.spr_u201C_[i] ^ ((sprsta)spri).spr_u201C_[i];
         i++;
         this.spr_u201C_[k] = l;
      }
   }

   @Override
   public void spr_u2530__u2020_/* $VF was: spr┰† */() {
      long[] along = new long[this.spr_u2018_];
      boolean flag = true;
      this.spr_u201C_ = along;
   }

   

   @Override
   public Object clone() {
      return new sprsta(this);
   }

   @Override
   public String toString() {
      return this.spr_u2243_/* $VF was: spr≃ */(16);
   }

   @Override
   public boolean spr_u224C_/* $VF was: spr≌ */() {
      boolean flag = true;

      int i;
      for (int j = i = 0; j < this.spr_u2018_ - 1 && flag; j = ++i) {
         flag = flag && (this.spr_u201C_[i] & -1L) == -1L;
      }

      if (flag) {
         flag = flag && (this.spr_u201C_[this.spr_u2018_ - 1] & spr_u2020_[this.spr_u2026_ - 1]) == spr_u2020_[this.spr_u2026_ - 1];
      }

      return flag;
   }

   @Override
   public void spr_u25D1__u2021_/* $VF was: spr◑‡ */() {
      long[] along = this.spr_u2547__u2020_/* $VF was: spr╇† */();
      int i = this.spr_u2018_ - 1;
      int j = this.spr_u2026_ - 1;
      long k = spr_u00B6_[63];
      boolean flag = (along[i] & spr_u00B6_[j]) != 0L;

      int l;
      for (int i1 = l = 0; i1 < i; i1 = l) {
         boolean flag1 = (along[l] & k) != 0L;
         along[l] <<= 1;
         if (flag) {
            along[l] ^= 1L;
         }

         l++;
         flag = flag1;
      }

      boolean flag2 = (along[i] & spr_u00B6_[j]) != 0L;
      along[i] <<= 1;
      if (flag) {
         along[i] ^= 1L;
      }

      if (flag2) {
         along[i] ^= spr_u00B6_[j + 1];
      }

      this.spr_u2529__u2021_/* $VF was: spr┩‡ */(along);
   }

   @Override
   public spryua spr_u2556__u2021_/* $VF was: spr╖‡ */() {
      sprsta sprsta = new sprsta(this);
      sprsta.spr_u2542__u2020_/* $VF was: spr╂† */();
      return sprsta;
   }

   @Override
   public boolean spr_u21AE_/* $VF was: spr↮ */() {
      boolean flag = true;

      int i;
      for (int j = i = 0; j < this.spr_u2018_ && flag; j = ++i) {
         flag = flag && (this.spr_u201C_[i] & -1L) == 0L;
      }

      return flag;
   }

   @Override
   public boolean spr_u2444__u2020_/* $VF was: spr⑄† */(int i) {
      return i >= 0 && i <= this.spr_u201D_ ? (this.spr_u201C_[i >>> 6] & spr_u00B6_[i & 63]) != 0L : false;
   }

   @Override
   public void spr_u25A5__u2021_/* $VF was: spr▥‡ */() {
      int i;
      for (int j = i = 0; j < this.spr_u2018_ - 1; j = i) {
         this.spr_u201C_[i++] = -1L;
      }

      this.spr_u201C_[this.spr_u2018_ - 1] = spr_u2020_[this.spr_u2026_ - 1];
   }

   @Override
   public void spr_u2542__u2020_/* $VF was: spr╂† */() {
      this.spr_u232B_/* $VF was: spr⌫ */(spr_u2511__u2046_/* $VF was: spr┑⁆ */((sprwla)super.spr_u2031_));
   }

   @Override
   public boolean equals(Object object) {
      if (object != null && object instanceof sprsta) {
         sprsta sprsta = (sprsta)object;

         int i;
         for (int j = i = 0; j < this.spr_u2018_; j = ++i) {
            if (this.spr_u201C_[i] != sprsta.spr_u201C_[i]) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   

   public void spr_u2595__u2021_() {
      long[] recoveredValue0 = this.spr_u2587__u2021_();
      this.spr_u201C_ = recoveredValue0;
      return;
   }

   @Override
   public spri spr_u233A_/* $VF was: spr⌺ */() throws ArithmeticException {
      sprsta sprsta = new sprsta(this);
      sprsta.spr_u252E__u2020_/* $VF was: spr┮† */();
      return sprsta;
   }

   @Override
   public void spr_u233B__u2020_/* $VF was: spr⌻† */() {
      boolean flag2;
      long[] along = this.spr_u2547__u2020_/* $VF was: spr╇† */();
      int i = this.spr_u2018_ - 1;
      int j = this.spr_u2026_ - 1;
      long k = spr_u00B6_[63];
      boolean flag = (along[0] & 1L) != 0L;

      int l;
      for (int i1 = l = i; i1 >= 0; i1 = --l) {
         label31: {
            boolean flag1 = (along[l] & 1L) != 0L;
            along[l] >>>= 1;
            if (flag) {
               if (l == i) {
                  flag2 = flag1;
                  along[l] ^= spr_u00B6_[j];
                  break label31;
               }

               along[l] ^= k;
            }

            flag2 = flag1;
         }

         flag = flag2;
      }

      this.spr_u2529__u2021_/* $VF was: spr┩‡ */(along);
   }

   @Override
   public spryua spr_u2584__u2021_/* $VF was: spr▄‡ */() {
      sprsta sprsta = new sprsta(this);
      sprsta.spr_u25D1__u2021_/* $VF was: spr◑‡ */();
      return sprsta;
   }

   @Override
   public boolean spr_u2542__u2021_/* $VF was: spr╂‡ */() {
      return (this.spr_u201C_[this.spr_u2018_ - 1] & spr_u00B6_[this.spr_u2026_ - 1]) != 0L;
   }

   

   @Override
   public spri spr_u2326_/* $VF was: spr⌦ */(spri spri) throws RuntimeException {
      sprsta sprsta = new sprsta(this);
      sprsta.spr_u232B_/* $VF was: spr⌫ */(spri);
      return sprsta;
   }

   @Override
   public com.spire.presentation.packages.spryua spr_u253B__u2020_() throws java.lang.RuntimeException {
      int recoveredValue0 = ((com.spire.presentation.packages.sprsta)(this)).spr_u2157__u2021_();
      if (recoveredValue0 != 1) {
         long[] recoveredValue1 = com.spire.presentation.packages.sprsta.spr_u00B6_;
         long recoveredValue2 = recoveredValue1[63];
         long recoveredValue3 = recoveredValue2;
         long recoveredValue4 = 0L;
         long recoveredValue5 = 1L;
         int recoveredValue6 = ((com.spire.presentation.packages.sprsta)(this)).spr_u2018_;
         long[] recoveredValue7 = new long[recoveredValue6];
         long[] recoveredValue8 = recoveredValue7;
         long recoveredValue9 = 0L;
         int recoveredValue10 = 1;
         int recoveredValue11 = 0;
         long recoveredValue12 = (long)(recoveredValue9);
         int recoveredValue13 = (int)(recoveredValue10);
         int recoveredValue14 = (int)(recoveredValue11);
         int recoveredValue15 = (int)(0);
         looprecoveredValue16: while (true) {
            int recoveredValue17 = ((com.spire.presentation.packages.sprsta)(this)).spr_u2018_;
            int recoveredValue18 = (recoveredValue17 - 1);
            if (recoveredValue15 >= recoveredValue18) {
               int recoveredValue19 = ((com.spire.presentation.packages.spryua)(this)).spr_u201D_;
               int recoveredValue20 = (recoveredValue19 & 63);
               int recoveredValue21 = recoveredValue20;
               long[] recoveredValue22 = ((com.spire.presentation.packages.sprsta)(this)).spr_u201C_;
               int recoveredValue23 = ((com.spire.presentation.packages.sprsta)(this)).spr_u2018_;
               int recoveredValue24 = (recoveredValue23 - 1);
               long recoveredValue25 = recoveredValue22[recoveredValue24];
               long recoveredValue26 = recoveredValue25;
               int recoveredValue27 = 1;
               long recoveredValue28 = (long)(recoveredValue12);
               int recoveredValue29 = (int)(recoveredValue27);
               int recoveredValue30 = (int)(1);
               looprecoveredValue31: while (true) {
                  if (recoveredValue30 >= recoveredValue21) {
                     int recoveredValue32 = ((com.spire.presentation.packages.sprsta)(this)).spr_u2018_;
                     int recoveredValue33 = (recoveredValue32 - 1);
                     recoveredValue8[recoveredValue33] = recoveredValue28;
                     com.spire.presentation.packages.sprsta recoveredValue37 = new com.spire.presentation.packages.sprsta((com.spire.presentation.packages.sprwla)(((com.spire.presentation.packages.sprwla)((java.lang.Object)((((com.spire.presentation.packages.spryua)(this)).spr_u2031_))))), (long[])(recoveredValue8));
                     return (com.spire.presentation.packages.spryua)(recoveredValue37);
                  } else {
                     long[] recoveredValue38 = com.spire.presentation.packages.sprsta.spr_u00B6_;
                     long recoveredValue39 = recoveredValue38[recoveredValue29];
                     long recoveredValue40 = (recoveredValue39 & recoveredValue26);
                     int recoveredValue41 = (recoveredValue40 > recoveredValue4 ? 1 : recoveredValue40 == recoveredValue4 ? 0 : -1);
                     if (recoveredValue41 == 0) {
                        long[] recoveredValue42 = com.spire.presentation.packages.sprsta.spr_u00B6_;
                        long recoveredValue43 = recoveredValue42[recoveredValue29];
                        long recoveredValue44 = (recoveredValue43 & recoveredValue26);
                        int recoveredValue45 = (recoveredValue44 > recoveredValue4 ? 1 : recoveredValue44 == recoveredValue4 ? 0 : -1);
                        if (recoveredValue45 != 0) {
                           long[] recoveredValue46 = com.spire.presentation.packages.sprsta.spr_u00B6_;
                           long recoveredValue47 = recoveredValue46[recoveredValue29];
                           long recoveredValue48 = (recoveredValue28 ^ recoveredValue47);
                           long recoveredValue49 = recoveredValue48;
                           int recoveredValue50 = recoveredValue29 + (1);
                           long recoveredValue51 = (long)(recoveredValue49);
                           int recoveredValue52 = (int)(recoveredValue50);
                           int recoveredValue53 = (int)(recoveredValue50);
                           recoveredValue28 = recoveredValue51;
                           recoveredValue29 = recoveredValue52;
                           recoveredValue30 = recoveredValue53;
                           continue looprecoveredValue31;
                        } else {
                           long[] recoveredValue54 = com.spire.presentation.packages.sprsta.spr_u00B6_;
                           int recoveredValue55 = (recoveredValue29 - 1);
                           long recoveredValue56 = recoveredValue54[recoveredValue55];
                           long recoveredValue57 = (recoveredValue56 & recoveredValue28);
                           int recoveredValue58 = (recoveredValue57 > recoveredValue4 ? 1 : recoveredValue57 == recoveredValue4 ? 0 : -1);
                           if (recoveredValue58 == 0) {
                              int recoveredValue59 = recoveredValue29 + (1);
                              long recoveredValue60 = (long)(recoveredValue28);
                              int recoveredValue61 = (int)(recoveredValue59);
                              int recoveredValue62 = (int)(recoveredValue59);
                              recoveredValue28 = recoveredValue60;
                              recoveredValue29 = recoveredValue61;
                              recoveredValue30 = recoveredValue62;
                              continue looprecoveredValue31;
                           } else {
                              long[] recoveredValue63 = com.spire.presentation.packages.sprsta.spr_u00B6_;
                              long recoveredValue64 = recoveredValue63[recoveredValue29];
                              long recoveredValue65 = (recoveredValue28 ^ recoveredValue64);
                              long recoveredValue66 = recoveredValue65;
                              int recoveredValue67 = recoveredValue29 + (1);
                              long recoveredValue68 = (long)(recoveredValue66);
                              int recoveredValue69 = (int)(recoveredValue67);
                              int recoveredValue70 = (int)(recoveredValue67);
                              recoveredValue28 = recoveredValue68;
                              recoveredValue29 = recoveredValue69;
                              recoveredValue30 = recoveredValue70;
                              continue looprecoveredValue31;
                           }
                        }
                     } else {
                        long[] recoveredValue71 = com.spire.presentation.packages.sprsta.spr_u00B6_;
                        int recoveredValue72 = (recoveredValue29 - 1);
                        long recoveredValue73 = recoveredValue71[recoveredValue72];
                        long recoveredValue74 = (recoveredValue73 & recoveredValue28);
                        int recoveredValue75 = (recoveredValue74 > recoveredValue4 ? 1 : recoveredValue74 == recoveredValue4 ? 0 : -1);
                        if (recoveredValue75 != 0) {
                           int recoveredValue76 = recoveredValue29 + (1);
                           long recoveredValue77 = (long)(recoveredValue28);
                           int recoveredValue78 = (int)(recoveredValue76);
                           int recoveredValue79 = (int)(recoveredValue76);
                           recoveredValue28 = recoveredValue77;
                           recoveredValue29 = recoveredValue78;
                           recoveredValue30 = recoveredValue79;
                           continue looprecoveredValue31;
                        } else {
                           long[] recoveredValue80 = com.spire.presentation.packages.sprsta.spr_u00B6_;
                           long recoveredValue81 = recoveredValue80[recoveredValue29];
                           long recoveredValue82 = (recoveredValue81 & recoveredValue26);
                           int recoveredValue83 = (recoveredValue82 > recoveredValue4 ? 1 : recoveredValue82 == recoveredValue4 ? 0 : -1);
                           if (recoveredValue83 != 0) {
                              long[] recoveredValue84 = com.spire.presentation.packages.sprsta.spr_u00B6_;
                              long recoveredValue85 = recoveredValue84[recoveredValue29];
                              long recoveredValue86 = (recoveredValue28 ^ recoveredValue85);
                              long recoveredValue87 = recoveredValue86;
                              int recoveredValue88 = recoveredValue29 + (1);
                              long recoveredValue89 = (long)(recoveredValue87);
                              int recoveredValue90 = (int)(recoveredValue88);
                              int recoveredValue91 = (int)(recoveredValue88);
                              recoveredValue28 = recoveredValue89;
                              recoveredValue29 = recoveredValue90;
                              recoveredValue30 = recoveredValue91;
                              continue looprecoveredValue31;
                           } else {
                              long[] recoveredValue92 = com.spire.presentation.packages.sprsta.spr_u00B6_;
                              int recoveredValue93 = (recoveredValue29 - 1);
                              long recoveredValue94 = recoveredValue92[recoveredValue93];
                              long recoveredValue95 = (recoveredValue94 & recoveredValue28);
                              int recoveredValue96 = (recoveredValue95 > recoveredValue4 ? 1 : recoveredValue95 == recoveredValue4 ? 0 : -1);
                              if (recoveredValue96 == 0) {
                                 int recoveredValue97 = recoveredValue29 + (1);
                                 long recoveredValue98 = (long)(recoveredValue28);
                                 int recoveredValue99 = (int)(recoveredValue97);
                                 int recoveredValue100 = (int)(recoveredValue97);
                                 recoveredValue28 = recoveredValue98;
                                 recoveredValue29 = recoveredValue99;
                                 recoveredValue30 = recoveredValue100;
                                 continue looprecoveredValue31;
                              } else {
                                 long[] recoveredValue101 = com.spire.presentation.packages.sprsta.spr_u00B6_;
                                 long recoveredValue102 = recoveredValue101[recoveredValue29];
                                 long recoveredValue103 = (recoveredValue28 ^ recoveredValue102);
                                 long recoveredValue104 = recoveredValue103;
                                 int recoveredValue105 = recoveredValue29 + (1);
                                 long recoveredValue106 = (long)(recoveredValue104);
                                 int recoveredValue107 = (int)(recoveredValue105);
                                 int recoveredValue108 = (int)(recoveredValue105);
                                 recoveredValue28 = recoveredValue106;
                                 recoveredValue29 = recoveredValue107;
                                 recoveredValue30 = recoveredValue108;
                                 continue looprecoveredValue31;
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue109 = 1;
               long recoveredValue110 = (long)(recoveredValue12);
               int recoveredValue111 = (int)(recoveredValue109);
               int recoveredValue112 = (int)(1);
               looprecoveredValue113: while (true) {
                  if (recoveredValue112 >= 64) {
                     recoveredValue8[recoveredValue14] = recoveredValue110;
                     long recoveredValue114 = (recoveredValue3 & recoveredValue110);
                     int recoveredValue115 = (recoveredValue114 > recoveredValue4 ? 1 : recoveredValue114 == recoveredValue4 ? 0 : -1);
                     if (recoveredValue115 == 0) {
                        long recoveredValue116 = (recoveredValue3 & recoveredValue110);
                        int recoveredValue117 = (recoveredValue116 > recoveredValue4 ? 1 : recoveredValue116 == recoveredValue4 ? 0 : -1);
                        if (recoveredValue117 != 0) {
                           long recoveredValue118 = recoveredValue5;
                           int recoveredValue119 = recoveredValue14 + (1);
                           long recoveredValue120 = (long)(recoveredValue118);
                           int recoveredValue121 = (int)(recoveredValue111);
                           int recoveredValue122 = (int)(recoveredValue119);
                           int recoveredValue123 = (int)(recoveredValue119);
                           recoveredValue12 = recoveredValue120;
                           recoveredValue13 = recoveredValue121;
                           recoveredValue14 = recoveredValue122;
                           recoveredValue15 = recoveredValue123;
                           continue looprecoveredValue16;
                        } else {
                           long[] recoveredValue124 = ((com.spire.presentation.packages.sprsta)(this)).spr_u201C_;
                           int recoveredValue125 = (recoveredValue14 + 1);
                           long recoveredValue126 = recoveredValue124[recoveredValue125];
                           long recoveredValue127 = (recoveredValue5 & recoveredValue126);
                           int recoveredValue128 = (recoveredValue127 > recoveredValue4 ? 1 : recoveredValue127 == recoveredValue4 ? 0 : -1);
                           if (recoveredValue128 != 0) {
                              long recoveredValue129 = recoveredValue5;
                              int recoveredValue130 = recoveredValue14 + (1);
                              long recoveredValue131 = (long)(recoveredValue129);
                              int recoveredValue132 = (int)(recoveredValue111);
                              int recoveredValue133 = (int)(recoveredValue130);
                              int recoveredValue134 = (int)(recoveredValue130);
                              recoveredValue12 = recoveredValue131;
                              recoveredValue13 = recoveredValue132;
                              recoveredValue14 = recoveredValue133;
                              recoveredValue15 = recoveredValue134;
                              continue looprecoveredValue16;
                           } else {
                              long recoveredValue135 = recoveredValue4;
                              int recoveredValue136 = recoveredValue14 + (1);
                              long recoveredValue137 = (long)(recoveredValue135);
                              int recoveredValue138 = (int)(recoveredValue111);
                              int recoveredValue139 = (int)(recoveredValue136);
                              int recoveredValue140 = (int)(recoveredValue136);
                              recoveredValue12 = recoveredValue137;
                              recoveredValue13 = recoveredValue138;
                              recoveredValue14 = recoveredValue139;
                              recoveredValue15 = recoveredValue140;
                              continue looprecoveredValue16;
                           }
                        }
                     } else {
                        long[] recoveredValue141 = ((com.spire.presentation.packages.sprsta)(this)).spr_u201C_;
                        int recoveredValue142 = (recoveredValue14 + 1);
                        long recoveredValue143 = recoveredValue141[recoveredValue142];
                        long recoveredValue144 = (recoveredValue5 & recoveredValue143);
                        int recoveredValue145 = (recoveredValue144 > recoveredValue5 ? 1 : recoveredValue144 == recoveredValue5 ? 0 : -1);
                        if (recoveredValue145 == 0) {
                           long recoveredValue146 = recoveredValue4;
                           int recoveredValue147 = recoveredValue14 + (1);
                           long recoveredValue148 = (long)(recoveredValue146);
                           int recoveredValue149 = (int)(recoveredValue111);
                           int recoveredValue150 = (int)(recoveredValue147);
                           int recoveredValue151 = (int)(recoveredValue147);
                           recoveredValue12 = recoveredValue148;
                           recoveredValue13 = recoveredValue149;
                           recoveredValue14 = recoveredValue150;
                           recoveredValue15 = recoveredValue151;
                           continue looprecoveredValue16;
                        } else {
                           long recoveredValue152 = (recoveredValue3 & recoveredValue110);
                           int recoveredValue153 = (recoveredValue152 > recoveredValue4 ? 1 : recoveredValue152 == recoveredValue4 ? 0 : -1);
                           if (recoveredValue153 != 0) {
                              long recoveredValue154 = recoveredValue5;
                              int recoveredValue155 = recoveredValue14 + (1);
                              long recoveredValue156 = (long)(recoveredValue154);
                              int recoveredValue157 = (int)(recoveredValue111);
                              int recoveredValue158 = (int)(recoveredValue155);
                              int recoveredValue159 = (int)(recoveredValue155);
                              recoveredValue12 = recoveredValue156;
                              recoveredValue13 = recoveredValue157;
                              recoveredValue14 = recoveredValue158;
                              recoveredValue15 = recoveredValue159;
                              continue looprecoveredValue16;
                           } else {
                              long[] recoveredValue160 = ((com.spire.presentation.packages.sprsta)(this)).spr_u201C_;
                              int recoveredValue161 = (recoveredValue14 + 1);
                              long recoveredValue162 = recoveredValue160[recoveredValue161];
                              long recoveredValue163 = (recoveredValue5 & recoveredValue162);
                              int recoveredValue164 = (recoveredValue163 > recoveredValue4 ? 1 : recoveredValue163 == recoveredValue4 ? 0 : -1);
                              if (recoveredValue164 != 0) {
                                 long recoveredValue165 = recoveredValue5;
                                 int recoveredValue166 = recoveredValue14 + (1);
                                 long recoveredValue167 = (long)(recoveredValue165);
                                 int recoveredValue168 = (int)(recoveredValue111);
                                 int recoveredValue169 = (int)(recoveredValue166);
                                 int recoveredValue170 = (int)(recoveredValue166);
                                 recoveredValue12 = recoveredValue167;
                                 recoveredValue13 = recoveredValue168;
                                 recoveredValue14 = recoveredValue169;
                                 recoveredValue15 = recoveredValue170;
                                 continue looprecoveredValue16;
                              } else {
                                 long recoveredValue171 = recoveredValue4;
                                 int recoveredValue172 = recoveredValue14 + (1);
                                 long recoveredValue173 = (long)(recoveredValue171);
                                 int recoveredValue174 = (int)(recoveredValue111);
                                 int recoveredValue175 = (int)(recoveredValue172);
                                 int recoveredValue176 = (int)(recoveredValue172);
                                 recoveredValue12 = recoveredValue173;
                                 recoveredValue13 = recoveredValue174;
                                 recoveredValue14 = recoveredValue175;
                                 recoveredValue15 = recoveredValue176;
                                 continue looprecoveredValue16;
                              }
                           }
                        }
                     }
                  } else {
                     long[] recoveredValue177 = com.spire.presentation.packages.sprsta.spr_u00B6_;
                     long recoveredValue178 = recoveredValue177[recoveredValue111];
                     long[] recoveredValue179 = ((com.spire.presentation.packages.sprsta)(this)).spr_u201C_;
                     long recoveredValue180 = recoveredValue179[recoveredValue14];
                     long recoveredValue181 = (recoveredValue178 & recoveredValue180);
                     int recoveredValue182 = (recoveredValue181 > recoveredValue4 ? 1 : recoveredValue181 == recoveredValue4 ? 0 : -1);
                     if (recoveredValue182 == 0) {
                        long[] recoveredValue183 = ((com.spire.presentation.packages.sprsta)(this)).spr_u201C_;
                        long recoveredValue184 = recoveredValue183[recoveredValue14];
                        long[] recoveredValue185 = com.spire.presentation.packages.sprsta.spr_u00B6_;
                        long recoveredValue186 = recoveredValue185[recoveredValue111];
                        long recoveredValue187 = (recoveredValue184 & recoveredValue186);
                        int recoveredValue188 = (recoveredValue187 > recoveredValue4 ? 1 : recoveredValue187 == recoveredValue4 ? 0 : -1);
                        if (recoveredValue188 != 0) {
                           long[] recoveredValue189 = com.spire.presentation.packages.sprsta.spr_u00B6_;
                           long recoveredValue190 = recoveredValue189[recoveredValue111];
                           long recoveredValue191 = (recoveredValue110 ^ recoveredValue190);
                           long recoveredValue192 = recoveredValue191;
                           int recoveredValue193 = recoveredValue111 + (1);
                           long recoveredValue194 = (long)(recoveredValue192);
                           int recoveredValue195 = (int)(recoveredValue193);
                           int recoveredValue196 = (int)(recoveredValue193);
                           recoveredValue110 = recoveredValue194;
                           recoveredValue111 = recoveredValue195;
                           recoveredValue112 = recoveredValue196;
                           continue looprecoveredValue113;
                        } else {
                           long[] recoveredValue197 = com.spire.presentation.packages.sprsta.spr_u00B6_;
                           int recoveredValue198 = (recoveredValue111 - 1);
                           long recoveredValue199 = recoveredValue197[recoveredValue198];
                           long recoveredValue200 = (recoveredValue110 & recoveredValue199);
                           int recoveredValue201 = (recoveredValue200 > recoveredValue4 ? 1 : recoveredValue200 == recoveredValue4 ? 0 : -1);
                           if (recoveredValue201 == 0) {
                              int recoveredValue202 = recoveredValue111 + (1);
                              long recoveredValue203 = (long)(recoveredValue110);
                              int recoveredValue204 = (int)(recoveredValue202);
                              int recoveredValue205 = (int)(recoveredValue202);
                              recoveredValue110 = recoveredValue203;
                              recoveredValue111 = recoveredValue204;
                              recoveredValue112 = recoveredValue205;
                              continue looprecoveredValue113;
                           } else {
                              long[] recoveredValue206 = com.spire.presentation.packages.sprsta.spr_u00B6_;
                              long recoveredValue207 = recoveredValue206[recoveredValue111];
                              long recoveredValue208 = (recoveredValue110 ^ recoveredValue207);
                              long recoveredValue209 = recoveredValue208;
                              int recoveredValue210 = recoveredValue111 + (1);
                              long recoveredValue211 = (long)(recoveredValue209);
                              int recoveredValue212 = (int)(recoveredValue210);
                              int recoveredValue213 = (int)(recoveredValue210);
                              recoveredValue110 = recoveredValue211;
                              recoveredValue111 = recoveredValue212;
                              recoveredValue112 = recoveredValue213;
                              continue looprecoveredValue113;
                           }
                        }
                     } else {
                        long[] recoveredValue214 = com.spire.presentation.packages.sprsta.spr_u00B6_;
                        int recoveredValue215 = (recoveredValue111 - 1);
                        long recoveredValue216 = recoveredValue214[recoveredValue215];
                        long recoveredValue217 = (recoveredValue110 & recoveredValue216);
                        int recoveredValue218 = (recoveredValue217 > recoveredValue4 ? 1 : recoveredValue217 == recoveredValue4 ? 0 : -1);
                        if (recoveredValue218 != 0) {
                           int recoveredValue219 = recoveredValue111 + (1);
                           long recoveredValue220 = (long)(recoveredValue110);
                           int recoveredValue221 = (int)(recoveredValue219);
                           int recoveredValue222 = (int)(recoveredValue219);
                           recoveredValue110 = recoveredValue220;
                           recoveredValue111 = recoveredValue221;
                           recoveredValue112 = recoveredValue222;
                           continue looprecoveredValue113;
                        } else {
                           long[] recoveredValue223 = ((com.spire.presentation.packages.sprsta)(this)).spr_u201C_;
                           long recoveredValue224 = recoveredValue223[recoveredValue14];
                           long[] recoveredValue225 = com.spire.presentation.packages.sprsta.spr_u00B6_;
                           long recoveredValue226 = recoveredValue225[recoveredValue111];
                           long recoveredValue227 = (recoveredValue224 & recoveredValue226);
                           int recoveredValue228 = (recoveredValue227 > recoveredValue4 ? 1 : recoveredValue227 == recoveredValue4 ? 0 : -1);
                           if (recoveredValue228 != 0) {
                              long[] recoveredValue229 = com.spire.presentation.packages.sprsta.spr_u00B6_;
                              long recoveredValue230 = recoveredValue229[recoveredValue111];
                              long recoveredValue231 = (recoveredValue110 ^ recoveredValue230);
                              long recoveredValue232 = recoveredValue231;
                              int recoveredValue233 = recoveredValue111 + (1);
                              long recoveredValue234 = (long)(recoveredValue232);
                              int recoveredValue235 = (int)(recoveredValue233);
                              int recoveredValue236 = (int)(recoveredValue233);
                              recoveredValue110 = recoveredValue234;
                              recoveredValue111 = recoveredValue235;
                              recoveredValue112 = recoveredValue236;
                              continue looprecoveredValue113;
                           } else {
                              long[] recoveredValue237 = com.spire.presentation.packages.sprsta.spr_u00B6_;
                              int recoveredValue238 = (recoveredValue111 - 1);
                              long recoveredValue239 = recoveredValue237[recoveredValue238];
                              long recoveredValue240 = (recoveredValue110 & recoveredValue239);
                              int recoveredValue241 = (recoveredValue240 > recoveredValue4 ? 1 : recoveredValue240 == recoveredValue4 ? 0 : -1);
                              if (recoveredValue241 == 0) {
                                 int recoveredValue242 = recoveredValue111 + (1);
                                 long recoveredValue243 = (long)(recoveredValue110);
                                 int recoveredValue244 = (int)(recoveredValue242);
                                 int recoveredValue245 = (int)(recoveredValue242);
                                 recoveredValue110 = recoveredValue243;
                                 recoveredValue111 = recoveredValue244;
                                 recoveredValue112 = recoveredValue245;
                                 continue looprecoveredValue113;
                              } else {
                                 long[] recoveredValue246 = com.spire.presentation.packages.sprsta.spr_u00B6_;
                                 long recoveredValue247 = recoveredValue246[recoveredValue111];
                                 long recoveredValue248 = (recoveredValue110 ^ recoveredValue247);
                                 long recoveredValue249 = recoveredValue248;
                                 int recoveredValue250 = recoveredValue111 + (1);
                                 long recoveredValue251 = (long)(recoveredValue249);
                                 int recoveredValue252 = (int)(recoveredValue250);
                                 int recoveredValue253 = (int)(recoveredValue250);
                                 recoveredValue110 = recoveredValue251;
                                 recoveredValue111 = recoveredValue252;
                                 recoveredValue112 = recoveredValue253;
                                 continue looprecoveredValue113;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         java.lang.RuntimeException recoveredValue255 = new java.lang.RuntimeException();
         throw recoveredValue255;
      }
   }

   @Override
   public void spr_u21C6_/* $VF was: spr⇆ */(spri spri) throws RuntimeException {
      if (!(spri instanceof sprsta)) {
         throw new RuntimeException(
            sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("cCR\u000bRGRFRECX\u0017CV]R\u000bSBQMRYREC\u000bENGYRXRECJCBXE\r\u000bYDC\u000bNNC\u000b^FGGRFRECNS")
         );
      }

      if (!super.spr_u2031_.equals(((spryua)spri).spr_u2031_)) {
         throw new RuntimeException();
      }

      if (this.equals(spri)) {
         this.spr_u25D1__u2021_/* $VF was: spr◑‡ */();
      } else {
         long[] along = this.spr_u201C_;
         long[] along1 = ((sprsta)spri).spr_u201C_;
         long[] along3 = new long[this.spr_u2018_];
         boolean flag5 = true;
         long[] along2 = along3;
         int[][] aint = ((sprwla)super.spr_u2031_).spr_u201D_;
         int i = this.spr_u2018_ - 1;
         int j = this.spr_u2026_ - 1;
         boolean flag = false;
         long k1 = spr_u00B6_[63];
         long l1 = spr_u00B6_[j];

         int i2;
         for (int l3 = i2 = 0; l3 < this.spr_u201D_; l3 = ++i2) {
            flag = false;

            int j2;
            for (int i3 = j2 = 0; i3 < this.spr_u201D_; i3 = ++j2) {
               int k = spr_u2031_[j2];
               int i1 = j2 & 63;
               int l = spr_u2031_[aint[j2][0]];
               int j1 = aint[j2][0] & 63;
               if ((along[k] & spr_u00B6_[i1]) != 0L) {
                  if ((along1[l] & spr_u00B6_[j1]) != 0L) {
                     flag ^= true;
                  }

                  if (aint[j2][1] != -1) {
                     l = spr_u2031_[aint[j2][1]];
                     j1 = aint[j2][1] & 63;
                     if ((along1[l] & spr_u00B6_[j1]) != 0L) {
                        flag ^= true;
                     }
                  }
               }
            }

            int k2 = spr_u2031_[i2];
            int l2 = i2 & 63;
            if (flag) {
               along2[k2] ^= spr_u00B6_[l2];
            }

            if (this.spr_u2018_ <= 1) {
               boolean flag3 = (along[0] & 1L) == 1L;
               along[0] >>>= 1;
               if (flag3) {
                  along[0] ^= l1;
               }

               flag3 = (along1[0] & 1L) == 1L;
               along1[0] >>>= 1;
               if (flag3) {
                  along1[0] ^= l1;
               }
            } else {
               boolean flag1 = (along[i] & 1L) == 1L;

               for (int j3 = j2 = i - 1; j3 >= 0; j3 = j2) {
                  boolean flag2 = (along[j2] & 1L) != 0L;
                  along[j2] >>>= 1;
                  if (flag1) {
                     along[j2] ^= k1;
                  }

                  j2--;
                  flag1 = flag2;
               }

               along[i] >>>= 1;
               if (flag1) {
                  along[i] ^= l1;
               }

               flag1 = (along1[i] & 1L) == 1L;

               for (int k3 = j2 = i - 1; k3 >= 0; k3 = j2) {
                  boolean flag4 = (along1[j2] & 1L) != 0L;
                  along1[j2] >>>= 1;
                  if (flag1) {
                     along1[j2] ^= k1;
                  }

                  j2--;
                  flag1 = flag4;
               }

               along1[i] >>>= 1;
               if (flag1) {
                  along1[i] ^= l1;
               }
            }
         }

         this.spr_u2529__u2021_/* $VF was: spr┩‡ */(along2);
      }
   }

   @Override
   public byte[] spr_u21C7_/* $VF was: spr⇇ */() {
      int i;
      byte[] abyte1 = new byte[i = (this.spr_u201D_ - 1 >> 3) + 1];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int j;
      for (int k = j = 0; k < i; k = j) {
         int l = i - j - 1;
         b0 = (byte)((this.spr_u201C_[j >>> 3] & 255L << ((j & 7) << 3)) >>> ((j & 7) << 3));
         j++;
         abyte[l] = b0;
      }

      return abyte;
   }

   private long[] spr_u2547__u2020_() {
      long[] var10000 = new long[this.spr_u201C_.length];
      boolean var10002 = true;
      long[] var1 = var10000;
      System.arraycopy(this.spr_u201C_, 0, var1, 0, this.spr_u201C_.length);
      return var1;
   }

   private void spr_u2529__u2021_(long[] arg0) {
      System.arraycopy(arg0, 0, this.spr_u201C_, 0, this.spr_u2018_);
   }

   private void spr_u201C__u2020_(java.math.BigInteger arg0) {
      byte[] recoveredValue0 = ((java.math.BigInteger)(arg0)).toByteArray();
      this.spr_u2509__u2020_((byte[])(recoveredValue0));
      return;
   }

   private long[] spr_u2587__u2021_() {
      long[] recoveredValue0 = ((com.spire.presentation.packages.sprsta)(this)).spr_u201C_;
      int recoveredValue1 = recoveredValue0.length;
      long[] recoveredValue2 = new long[recoveredValue1];
      long[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = ((com.spire.presentation.packages.spryua)(this)).spr_u201D_;
         if (recoveredValue6 >= recoveredValue8) {
            return (long[])(recoveredValue3);
         } else {
            int recoveredValue9 = ((com.spire.presentation.packages.spryua)(this)).spr_u201D_;
            int recoveredValue10 = (recoveredValue9 - recoveredValue5);
            int recoveredValue11 = (recoveredValue10 - 1);
            boolean recoveredValue12 = ((com.spire.presentation.packages.sprsta)(this)).spr_u2444__u2020_((int)(recoveredValue11));
            if ((recoveredValue12 ? 1 : 0) == 0) {
               int recoveredValue13 = recoveredValue5 + (1);
               int recoveredValue14 = (int)(recoveredValue13);
               int recoveredValue15 = (int)(recoveredValue13);
               recoveredValue5 = recoveredValue14;
               recoveredValue6 = recoveredValue15;
               continue looprecoveredValue7;
            } else {
               int recoveredValue16 = (recoveredValue5 >>> 6);
               long recoveredValue17 = recoveredValue3[recoveredValue16];
               long[] recoveredValue18 = com.spire.presentation.packages.sprsta.spr_u00B6_;
               int recoveredValue19 = (recoveredValue5 & 63);
               long recoveredValue20 = recoveredValue18[recoveredValue19];
               long recoveredValue21 = (recoveredValue17 | recoveredValue20);
               recoveredValue3[recoveredValue16] = recoveredValue21;
               int recoveredValue22 = recoveredValue5 + (1);
               int recoveredValue23 = (int)(recoveredValue22);
               int recoveredValue24 = (int)(recoveredValue22);
               recoveredValue5 = recoveredValue23;
               recoveredValue6 = recoveredValue24;
               continue looprecoveredValue7;
            }
         }
      }
   }

   private void spr_u2509__u2020_(byte[] arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprsta)(this)).spr_u2018_;
      long[] recoveredValue1 = new long[recoveredValue0];
      ((com.spire.presentation.packages.sprsta)(this)).spr_u201C_ = recoveredValue1;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = arg0.length;
         if (recoveredValue4 >= recoveredValue6) {
            return;
         } else {
            long[] recoveredValue7 = ((com.spire.presentation.packages.sprsta)(this)).spr_u201C_;
            int recoveredValue8 = (recoveredValue3 >>> 3);
            long recoveredValue9 = recoveredValue7[recoveredValue8];
            int recoveredValue10 = arg0.length;
            int recoveredValue11 = (recoveredValue10 - 1);
            int recoveredValue12 = (recoveredValue11 - recoveredValue3);
            byte recoveredValue13 = arg0[recoveredValue12];
            long recoveredValue14 = (long)(recoveredValue13);
            long recoveredValue15 = (recoveredValue14 & 255L);
            int recoveredValue16 = (recoveredValue3 & 7);
            int recoveredValue17 = (recoveredValue16 << 3);
            long recoveredValue18 = (recoveredValue15 << recoveredValue17);
            long recoveredValue19 = (recoveredValue9 | recoveredValue18);
            int recoveredValue20 = recoveredValue3 + (1);
            recoveredValue7[recoveredValue8] = recoveredValue19;
            int recoveredValue21 = (int)(recoveredValue20);
            int recoveredValue22 = (int)(recoveredValue20);
            recoveredValue3 = recoveredValue21;
            recoveredValue4 = recoveredValue22;
            continue looprecoveredValue5;
         }
      }
   }


   public sprsta(com.spire.presentation.packages.sprwla arg0, java.math.BigInteger arg1) {
      super();
      ((com.spire.presentation.packages.spryua)(this)).spr_u2031_ = arg0;
      com.spire.presentation.packages.sprrma recoveredValue0 = ((com.spire.presentation.packages.spryua)(this)).spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprrma)(recoveredValue0)).spr_u2528_();
      ((com.spire.presentation.packages.spryua)(this)).spr_u201D_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprwla)(arg0)).spr_u3028__u2021_();
      this.spr_u2018_ = recoveredValue2;
      int recoveredValue3 = ((com.spire.presentation.packages.sprwla)(arg0)).spr_u21A0__u2020_();
      this.spr_u2026_ = recoveredValue3;
      int recoveredValue4 = ((com.spire.presentation.packages.sprsta)(this)).spr_u2018_;
      long[] recoveredValue5 = new long[recoveredValue4];
      this.spr_u201C_ = recoveredValue5;
      this.spr_u201C__u2020_((java.math.BigInteger)(arg1));
      return;
   }

   public sprsta(com.spire.presentation.packages.sprsta arg0) {
      super();
      com.spire.presentation.packages.sprrma recoveredValue0 = ((com.spire.presentation.packages.spryua)(arg0)).spr_u2031_;
      ((com.spire.presentation.packages.spryua)(this)).spr_u2031_ = recoveredValue0;
      com.spire.presentation.packages.sprrma recoveredValue1 = ((com.spire.presentation.packages.spryua)(this)).spr_u2031_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprrma)(recoveredValue1)).spr_u2528_();
      ((com.spire.presentation.packages.spryua)(this)).spr_u201D_ = recoveredValue2;
      com.spire.presentation.packages.sprrma recoveredValue3 = ((com.spire.presentation.packages.spryua)(this)).spr_u2031_;
      com.spire.presentation.packages.sprwla recoveredValue4 = (com.spire.presentation.packages.sprwla)((java.lang.Object)(recoveredValue3));
      int recoveredValue5 = ((com.spire.presentation.packages.sprwla)(recoveredValue4)).spr_u3028__u2021_();
      this.spr_u2018_ = recoveredValue5;
      com.spire.presentation.packages.sprrma recoveredValue6 = ((com.spire.presentation.packages.spryua)(this)).spr_u2031_;
      com.spire.presentation.packages.sprwla recoveredValue7 = (com.spire.presentation.packages.sprwla)((java.lang.Object)(recoveredValue6));
      int recoveredValue8 = ((com.spire.presentation.packages.sprwla)(recoveredValue7)).spr_u21A0__u2020_();
      this.spr_u2026_ = recoveredValue8;
      int recoveredValue9 = ((com.spire.presentation.packages.sprsta)(this)).spr_u2018_;
      long[] recoveredValue10 = new long[recoveredValue9];
      this.spr_u201C_ = recoveredValue10;
      long[] recoveredValue11 = arg0.spr_u2547__u2020_();
      this.spr_u2529__u2021_((long[])(recoveredValue11));
      return;
   }

   private sprsta(com.spire.presentation.packages.sprwla arg0, long[] arg1) {
      super();
      ((com.spire.presentation.packages.spryua)(this)).spr_u2031_ = arg0;
      com.spire.presentation.packages.sprrma recoveredValue0 = ((com.spire.presentation.packages.spryua)(this)).spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprrma)(recoveredValue0)).spr_u2528_();
      ((com.spire.presentation.packages.spryua)(this)).spr_u201D_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprwla)(arg0)).spr_u3028__u2021_();
      this.spr_u2018_ = recoveredValue2;
      int recoveredValue3 = ((com.spire.presentation.packages.sprwla)(arg0)).spr_u21A0__u2020_();
      this.spr_u2026_ = recoveredValue3;
      this.spr_u201C_ = arg1;
      return;
   }

   public sprsta(com.spire.presentation.packages.sprwla arg0, byte[] arg1) {
      super();
      ((com.spire.presentation.packages.spryua)(this)).spr_u2031_ = arg0;
      com.spire.presentation.packages.sprrma recoveredValue0 = ((com.spire.presentation.packages.spryua)(this)).spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprrma)(recoveredValue0)).spr_u2528_();
      ((com.spire.presentation.packages.spryua)(this)).spr_u201D_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprwla)(arg0)).spr_u3028__u2021_();
      this.spr_u2018_ = recoveredValue2;
      int recoveredValue3 = ((com.spire.presentation.packages.sprwla)(arg0)).spr_u21A0__u2020_();
      this.spr_u2026_ = recoveredValue3;
      int recoveredValue4 = ((com.spire.presentation.packages.sprsta)(this)).spr_u2018_;
      long[] recoveredValue5 = new long[recoveredValue4];
      this.spr_u201C_ = recoveredValue5;
      this.spr_u2509__u2020_((byte[])(arg1));
      return;
   }

   public sprsta(com.spire.presentation.packages.sprwla arg0, java.security.SecureRandom arg1) {
      super();
      ((com.spire.presentation.packages.spryua)(this)).spr_u2031_ = arg0;
      com.spire.presentation.packages.sprrma recoveredValue0 = ((com.spire.presentation.packages.spryua)(this)).spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprrma)(recoveredValue0)).spr_u2528_();
      ((com.spire.presentation.packages.spryua)(this)).spr_u201D_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprwla)(arg0)).spr_u3028__u2021_();
      this.spr_u2018_ = recoveredValue2;
      int recoveredValue3 = ((com.spire.presentation.packages.sprwla)(arg0)).spr_u21A0__u2020_();
      this.spr_u2026_ = recoveredValue3;
      int recoveredValue4 = ((com.spire.presentation.packages.sprsta)(this)).spr_u2018_;
      long[] recoveredValue5 = new long[recoveredValue4];
      this.spr_u201C_ = recoveredValue5;
      int recoveredValue6 = ((com.spire.presentation.packages.sprsta)(this)).spr_u2018_;
      if (recoveredValue6 <= 1) {
         long[] recoveredValue7 = ((com.spire.presentation.packages.sprsta)(this)).spr_u201C_;
         long recoveredValue8 = ((java.security.SecureRandom)(arg1)).nextLong();
         recoveredValue7[0] = recoveredValue8;
         long[] recoveredValue9 = ((com.spire.presentation.packages.sprsta)(this)).spr_u201C_;
         long[] recoveredValue10 = ((com.spire.presentation.packages.sprsta)(this)).spr_u201C_;
         long recoveredValue11 = recoveredValue10[0];
         int recoveredValue12 = ((com.spire.presentation.packages.sprsta)(this)).spr_u2026_;
         int recoveredValue13 = (64 - recoveredValue12);
         long recoveredValue14 = (recoveredValue11 >>> recoveredValue13);
         recoveredValue9[0] = recoveredValue14;
         return;
      } else {
         int recoveredValue15 = 0;
         int recoveredValue16 = (int)(recoveredValue15);
         int recoveredValue17 = (int)(0);
         looprecoveredValue18: while (true) {
            int recoveredValue19 = ((com.spire.presentation.packages.sprsta)(this)).spr_u2018_;
            int recoveredValue20 = (recoveredValue19 - 1);
            if (recoveredValue17 >= recoveredValue20) {
               long recoveredValue21 = ((java.security.SecureRandom)(arg1)).nextLong();
               long recoveredValue22 = recoveredValue21;
               long[] recoveredValue23 = ((com.spire.presentation.packages.sprsta)(this)).spr_u201C_;
               int recoveredValue24 = ((com.spire.presentation.packages.sprsta)(this)).spr_u2018_;
               int recoveredValue25 = (recoveredValue24 - 1);
               int recoveredValue26 = ((com.spire.presentation.packages.sprsta)(this)).spr_u2026_;
               int recoveredValue27 = (64 - recoveredValue26);
               long recoveredValue28 = (recoveredValue22 >>> recoveredValue27);
               recoveredValue23[recoveredValue25] = recoveredValue28;
               return;
            } else {
               long[] recoveredValue29 = ((com.spire.presentation.packages.sprsta)(this)).spr_u201C_;
               long recoveredValue30 = ((java.security.SecureRandom)(arg1)).nextLong();
               int recoveredValue31 = recoveredValue16 + (1);
               recoveredValue29[recoveredValue16] = recoveredValue30;
               int recoveredValue32 = (int)(recoveredValue31);
               int recoveredValue33 = (int)(recoveredValue31);
               recoveredValue16 = recoveredValue32;
               recoveredValue17 = recoveredValue33;
               continue looprecoveredValue18;
            }
         }
      }
   }
}
