package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprfcf extends sprdcf {
   private long[] spr_u201C_;
   private int spr_u2018_;
   private int spr_u2020_;
   private static final long[] spr_u2026_;
   private static final int spr_u203C_ = 64;
   private static final long[] spr_u201D_;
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
      spr_u2026_ = along;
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
      spr_u201D_ = along;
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

   private void spr_u2529__u2021_/* $VF was: spr┩‡ */(long[] values) {
      System.arraycopy(values, 0, this.spr_u201C_, 0, this.spr_u2020_);
   }

   private long[] spr_u2547__u2020_/* $VF was: spr╇† */() {
      long[] result = new long[this.spr_u201C_.length];
      System.arraycopy(this.spr_u201C_, 0, result, 0, this.spr_u201C_.length);
      return result;
   }

   private void spr_u201C__u2020_/* $VF was: spr“† */(BigInteger value) {
      this.spr_u2509__u2020_/* $VF was: spr┉† */(value.toByteArray());
   }

   private long[] spr_u2587__u2021_/* $VF was: spr▇‡ */() {
      long[] result = new long[this.spr_u201C_.length];
      for (int i = 0; i < super.spr_u2031_; i++) {
         if (this.spr_u2444__u2020_/* $VF was: spr⑄† */(super.spr_u2031_ - i - 1)) {
            result[i >>> 6] |= spr_u2026_[i & 63];
         }
      }
      return result;
   }

   private sprfcf(sprjef field, long[] values) {
      super.spr_u201D_ = field;
      super.spr_u2031_ = super.spr_u201D_.spr_u2528_/* $VF was: spr┨ */();
      this.spr_u2020_ = field.spr_u3028__u2021_/* $VF was: spr〨‡ */();
      this.spr_u2018_ = field.spr_u21A0__u2020_/* $VF was: spr↠† */();
      this.spr_u201C_ = values;
   }

   private void spr_u2509__u2020_/* $VF was: spr┉† */(byte[] bytes) {
      this.spr_u201C_ = new long[this.spr_u2020_];
      for (int i = 0; i < bytes.length; i++) {
         int index = i >>> 3;
         this.spr_u201C_[index] |= ((long)bytes[bytes.length - 1 - i] & 255L) << ((i & 7) << 3);
      }
   }

   public sprfcf(sprfcf sprfcf) {
      super.spr_u201D_ = ((sprdcf)sprfcf).spr_u201D_;
      super.spr_u2031_ = super.spr_u201D_.spr_u2528_/* $VF was: spr┨ */();
      this.spr_u2020_ = ((sprjef)super.spr_u201D_).spr_u3028__u2021_/* $VF was: spr〨‡ */();
      this.spr_u2018_ = ((sprjef)super.spr_u201D_).spr_u21A0__u2020_/* $VF was: spr↠† */();
      long[] along = new long[this.spr_u2020_];
      boolean flag = true;
      this.spr_u201C_ = along;
      this.spr_u2529__u2021_/* $VF was: spr┩‡ */(sprfcf.spr_u2547__u2020_/* $VF was: spr╇† */());
   }

   @Override
   public void spr_u2530__u2020_/* $VF was: spr┰† */() {
      long[] along = new long[this.spr_u2020_];
      boolean flag = true;
      this.spr_u201C_ = along;
   }

   @Override
   public sprzd spr_u2524__uFEFF__u2014_/* $VF was: spr┤﻿— */(sprzd sprzd) throws RuntimeException {
      sprfcf sprfcf = new sprfcf(this);
      sprfcf.spr_u2550__uFEFF__u2014_/* $VF was: spr═﻿— */(sprzd);
      return sprfcf;
   }

   @Override
   public sprdcf spr_u2556__u2021_/* $VF was: spr╖‡ */() {
      sprfcf sprfcf = new sprfcf(this);
      sprfcf.spr_u2542__u2020_/* $VF was: spr╂† */();
      return sprfcf;
   }

   @Override
   public boolean equals(Object object) {
      if (object != null && object instanceof sprfcf) {
         sprfcf sprfcf = (sprfcf)object;

         int i;
         for (int j = i = 0; j < this.spr_u2020_; j = ++i) {
            if (this.spr_u201C_[i] != sprfcf.spr_u201C_[i]) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean spr_u2542__u2021_/* $VF was: spr╂‡ */() {
      return (this.spr_u201C_[this.spr_u2020_ - 1] & spr_u2026_[this.spr_u2018_ - 1]) != 0L;
   }

   @Override
   public boolean spr_u21AE_/* $VF was: spr↮ */() {
      boolean flag = true;

      int i;
      for (int j = i = 0; j < this.spr_u2020_ && flag; j = ++i) {
         flag = flag && (this.spr_u201C_[i] & -1L) == 0L;
      }

      return flag;
   }

   @Override
   public void spr_u233B__u2020_/* $VF was: spr⌻† */() {
      long[] along = this.spr_u2547__u2020_/* $VF was: spr╇† */();
      int i = this.spr_u2020_ - 1;
      int j = this.spr_u2018_ - 1;
      long k = spr_u2026_[63];
      boolean flag = (along[0] & 1L) != 0L;

      int l;
      for (int i1 = l = i; i1 >= 0; i1 = --l) {
         boolean flag2;
         label31: {
            boolean flag1 = (along[l] & 1L) != 0L;
            along[l] >>>= 1;
            if (flag) {
               if (l == i) {
                  flag2 = flag1;
                  along[l] ^= spr_u2026_[j];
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
   public int spr_u2157__u2021_/* $VF was: spr⅗‡ */() {
      byte b0 = 0;
      int i = this.spr_u2020_ - 1;

      int j;
      int k;
      for (int j1 = j = 0; j1 < i; j1 = ++j) {
         for (int l = k = 0; l < 64; l = ++k) {
            if ((this.spr_u201C_[j] & spr_u2026_[k]) != 0L) {
               b0 ^= 1;
            }
         }
      }

      j = this.spr_u2018_;

      for (int i1 = k = 0; i1 < j; i1 = ++k) {
         if ((this.spr_u201C_[i] & spr_u2026_[k]) != 0L) {
            b0 ^= 1;
         }
      }

      return b0;
   }

   public void spr_u252E__u2020_/* $VF was: spr┮† */() throws ArithmeticException {
      if (this.spr_u21AE_/* $VF was: spr↮ */()) {
         throw new ArithmeticException();
      }

      int i = 31;

      boolean flag;
      for (boolean flag1 = flag = false; !flag1 && i >= 0; flag1 = flag) {
         if ((super.spr_u2031_ - 1 & spr_u2026_[i]) != 0L) {
            flag = true;
         }

         i--;
      }

      i++;
      sprfcf sprfcf = spr_u2591__u222D_/* $VF was: spr░∭ */((sprjef)super.spr_u201D_);
      sprfcf sprfcfx = new sprfcf(this);
      int j = 1;

      int k;
      for (int i1 = k = i - 1; i1 >= 0; i1 = --k) {
         sprdcf sprdcf = (sprdcf)sprfcfx.clone();

         int l;
         for (int j1 = l = 1; j1 <= j; j1 = l) {
            l++;
            sprdcf.spr_u25D1__u2021_/* $VF was: spr◑‡ */();
         }

         sprfcfx.spr_u322D__u20DF_/* $VF was: spr㈭⃟ */(sprdcf);
         j <<= 1;
         if ((super.spr_u2031_ - 1 & spr_u2026_[k]) != 0L) {
            j++;
            sprfcfx.spr_u25D1__u2021_/* $VF was: spr◑‡ */();
            sprfcfx.spr_u322D__u20DF_/* $VF was: spr㈭⃟ */(this);
         }
      }

      sprfcfx.spr_u25D1__u2021_/* $VF was: spr◑‡ */();
   }

   @Override
   public String toString() {
      return this.spr_u2243_/* $VF was: spr≃ */(16);
   }

   @Override
   public void spr_u25D1__u2021_/* $VF was: spr◑‡ */() {
      long[] along = this.spr_u2547__u2020_/* $VF was: spr╇† */();
      int i = this.spr_u2020_ - 1;
      int j = this.spr_u2018_ - 1;
      long k = spr_u2026_[63];
      boolean flag = (along[i] & spr_u2026_[j]) != 0L;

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

      boolean flag2 = (along[i] & spr_u2026_[j]) != 0L;
      along[i] <<= 1;
      if (flag) {
         along[i] ^= 1L;
      }

      if (flag2) {
         along[i] ^= spr_u2026_[j + 1];
      }

      this.spr_u2529__u2021_/* $VF was: spr┩‡ */(along);
   }

   @Override
   public String spr_u2243_/* $VF was: spr≃ */(int i) {
      String s = "";
      long[] along = this.spr_u2547__u2020_/* $VF was: spr╇† */();
      int j = this.spr_u2018_;
      if (i == 2) {
         int k;
         for (int i2 = k = j - 1; i2 >= 0; i2 = --k) {
            if ((along[along.length - 1] & 1L << k) == 0L) {
               s = new StringBuilder().insert(0, s).append("0").toString();
            } else {
               s = new StringBuilder().insert(0, s).append("1").toString();
            }
         }

         int l;
         for (int j1 = k = along.length - 2; j1 >= 0; j1 = --k) {
            for (j1 = l = 63; j1 >= 0; j1 = --l) {
               long l1;
               j1 = (l1 = (along[k] & spr_u2026_[l]) - 0L) == 0L ? 0 : (l1 < 0L ? -1 : 1);
               StringBuilder stringbuilder1 = new StringBuilder();
               if (j1 == 0) {
                  stringbuilder1 = new StringBuilder();
                  s = stringbuilder1.insert(0, s).append("0").toString();
               } else {
                  stringbuilder1 = new StringBuilder();
                  s = stringbuilder1.insert(0, s).append("1").toString();
               }
            }
         }
      } else if (i == 16) {
         char[] achar1 = new char[16];
         boolean flag = true;
         achar1[0] = '0';
         achar1[1] = '1';
         achar1[2] = '2';
         achar1[3] = '3';
         achar1[4] = '4';
         achar1[5] = '5';
         achar1[6] = '6';
         achar1[7] = '7';
         achar1[8] = '8';
         achar1[9] = '9';
         achar1[10] = 'a';
         achar1[11] = 'b';
         achar1[12] = 'c';
         achar1[13] = 'd';
         achar1[14] = 'e';
         achar1[15] = 'f';
         char[] achar = achar1;

         int i1;
         for (int k1 = i1 = along.length - 1; k1 >= 0; k1 = i1) {
            s = new StringBuilder().insert(0, s).append(achar[(int)(along[i1] >>> 60) & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[(int)(along[i1] >>> 56) & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[(int)(along[i1] >>> 52) & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[(int)(along[i1] >>> 48) & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[(int)(along[i1] >>> 44) & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[(int)(along[i1] >>> 40) & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[(int)(along[i1] >>> 36) & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[(int)(along[i1] >>> 32) & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[(int)(along[i1] >>> 28) & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[(int)(along[i1] >>> 24) & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[(int)(along[i1] >>> 20) & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[(int)(along[i1] >>> 16) & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[(int)(along[i1] >>> 12) & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[(int)(along[i1] >>> 8) & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[(int)(along[i1] >>> 4) & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[(int)along[i1] & 15]).toString();
            StringBuilder stringbuilder = new StringBuilder().insert(0, s);
            i1--;
            s = stringbuilder.append(" ").toString();
         }
      }

      return s;
   }

   @Override
   public void spr_u322D__u20DF_/* $VF was: spr㈭⃟ */(sprzd sprzd) throws RuntimeException {
      if (!(sprzd instanceof sprfcf)) {
         throw new RuntimeException(
            sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0000\t1A1\r1\f1\u000f \u0012t\t5\u00171A0\b2\u00071\u00131\u000f A&\u0004$\u00131\u00121\u000f \u0000 \b;\u000fnA:\u000e A-\u0004 A=\f$\r1\f1\u000f \u00040"
            )
         );
      }

      if (!super.spr_u201D_.equals(((sprdcf)sprzd).spr_u201D_)) {
         throw new RuntimeException();
      }

      if (this.equals(sprzd)) {
         this.spr_u25D1__u2021_/* $VF was: spr◑‡ */();
      } else {
         long[] along = this.spr_u201C_;
         long[] along1 = ((sprfcf)sprzd).spr_u201C_;
         long[] along3 = new long[this.spr_u2020_];
         boolean flag5 = true;
         long[] along2 = along3;
         int[][] aint = ((sprjef)super.spr_u201D_).spr_u201D_;
         int i = this.spr_u2020_ - 1;
         int j = this.spr_u2018_ - 1;
         boolean flag = false;
         long k1 = spr_u2026_[63];
         long l1 = spr_u2026_[j];

         int i2;
         for (int l3 = i2 = 0; l3 < super.spr_u2031_; l3 = ++i2) {
            flag = false;

            int j2;
            for (int i3 = j2 = 0; i3 < super.spr_u2031_; i3 = ++j2) {
               int k = spr_u2031_[j2];
               int i1 = j2 & 63;
               int l = spr_u2031_[aint[j2][0]];
               int j1 = aint[j2][0] & 63;
               if ((along[k] & spr_u2026_[i1]) != 0L) {
                  if ((along1[l] & spr_u2026_[j1]) != 0L) {
                     flag ^= true;
                  }

                  if (aint[j2][1] != -1) {
                     l = spr_u2031_[aint[j2][1]];
                     j1 = aint[j2][1] & 63;
                     if ((along1[l] & spr_u2026_[j1]) != 0L) {
                        flag ^= true;
                     }
                  }
               }
            }

            int k2 = spr_u2031_[i2];
            int l2 = i2 & 63;
            if (flag) {
               along2[k2] ^= spr_u2026_[l2];
            }

            if (this.spr_u2020_ <= 1) {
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

   public sprfcf(sprjef sprjef, byte[] abyte) {
      super.spr_u201D_ = sprjef;
      super.spr_u2031_ = super.spr_u201D_.spr_u2528_/* $VF was: spr┨ */();
      this.spr_u2020_ = sprjef.spr_u3028__u2021_/* $VF was: spr〨‡ */();
      this.spr_u2018_ = sprjef.spr_u21A0__u2020_/* $VF was: spr↠† */();
      long[] along = new long[this.spr_u2020_];
      boolean flag = true;
      this.spr_u201C_ = along;
      this.spr_u2509__u2020_/* $VF was: spr┉† */(abyte);
   }

   @Override
   public sprzd spr_u233A_/* $VF was: spr⌺ */() throws ArithmeticException {
      sprfcf sprfcf = new sprfcf(this);
      sprfcf.spr_u252E__u2020_/* $VF was: spr┮† */();
      return sprfcf;
   }

   @Override
   public sprdcf spr_u253B__u2020_/* $VF was: spr┻† */() throws RuntimeException {
      if (this.spr_u2157__u2021_/* $VF was: spr⅗‡ */() == 1) {
         throw new RuntimeException();
      }

      long i = spr_u2026_[63];
      long j = 0L;
      long k = 1L;
      long[] along1 = new long[this.spr_u2020_];
      boolean flag = true;
      long[] along = along1;
      long l = 0L;
      int i1 = 1;

      int j1;
      for (int l1 = j1 = 0; l1 < this.spr_u2020_ - 1; l1 = ++j1) {
         for (int i2 = i1 = 1; i2 < 64; i2 = ++i1) {
            if (((spr_u2026_[i1] & this.spr_u201C_[j1]) == j || (l & spr_u2026_[i1 - 1]) == j) && ((this.spr_u201C_[j1] & spr_u2026_[i1]) != j || (l & spr_u2026_[i1 - 1]) != j)) {
               l ^= spr_u2026_[i1];
            }
         }

         along[j1] = l;
         if (((i & l) == j || (k & this.spr_u201C_[j1 + 1]) != k) && ((i & l) != j || (k & this.spr_u201C_[j1 + 1]) != j)) {
            l = k;
         } else {
            l = j;
         }
      }

      j1 = super.spr_u2031_ & 63;
      long k1 = this.spr_u201C_[this.spr_u2020_ - 1];

      for (int j2 = i1 = 1; j2 < j1; j2 = ++i1) {
         if (((spr_u2026_[i1] & k1) == j || (spr_u2026_[i1 - 1] & l) == j) && ((spr_u2026_[i1] & k1) != j || (spr_u2026_[i1 - 1] & l) != j)) {
            l ^= spr_u2026_[i1];
         }
      }

      along[this.spr_u2020_ - 1] = l;
      return new sprfcf((sprjef)super.spr_u201D_, along);
   }

   public static sprfcf spr_u251F__u222D_/* $VF was: spr┟∭ */(sprjef sprjef) {
      int i;
      long[] along1 = new long[i = sprjef.spr_u3028__u2021_/* $VF was: spr〨‡ */()];
      boolean flag = true;
      long[] along = along1;

      int j;
      for (int k = j = 0; k < i - 1; k = j) {
         along[j++] = -1L;
      }

      along[i - 1] = spr_u201D_[sprjef.spr_u21A0__u2020_/* $VF was: spr↠† */() - 1];
      return new sprfcf(sprjef, along);
   }

   @Override
   public boolean spr_u2444__u2020_/* $VF was: spr⑄† */(int i) {
      return i >= 0 && i <= super.spr_u2031_ ? (this.spr_u201C_[i >>> 6] & spr_u2026_[i & 63]) != 0L : false;
   }

   @Override
   public void spr_u25A5__u2021_/* $VF was: spr▥‡ */() {
      int i;
      for (int j = i = 0; j < this.spr_u2020_ - 1; j = i) {
         this.spr_u201C_[i++] = -1L;
      }

      this.spr_u201C_[this.spr_u2020_ - 1] = spr_u201D_[this.spr_u2018_ - 1];
   }

   @Override
   public byte[] spr_u21C7_/* $VF was: spr⇇ */() {
      int i;
      byte[] abyte1 = new byte[i = (super.spr_u2031_ - 1 >> 3) + 1];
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

   @Override
   public void spr_u2542__u2020_/* $VF was: spr╂† */() {
      this.spr_u2550__uFEFF__u2014_/* $VF was: spr═﻿— */(spr_u251F__u222D_/* $VF was: spr┟∭ */((sprjef)super.spr_u201D_));
   }

   @Override
   public int hashCode() {
      return sproze.spr_u2023__u222C_/* $VF was: spr‣∬ */(this.spr_u201C_);
   }

   @Override
   public BigInteger spr_u222E_/* $VF was: spr∮ */() {
      return new BigInteger(1, this.spr_u21C7_/* $VF was: spr⇇ */());
   }

   public sprfcf(sprjef sprjef, SecureRandom securerandom) {
      super.spr_u201D_ = sprjef;
      super.spr_u2031_ = super.spr_u201D_.spr_u2528_/* $VF was: spr┨ */();
      this.spr_u2020_ = sprjef.spr_u3028__u2021_/* $VF was: spr〨‡ */();
      this.spr_u2018_ = sprjef.spr_u21A0__u2020_/* $VF was: spr↠† */();
      long[] along1 = new long[this.spr_u2020_];
      boolean flag = true;
      this.spr_u201C_ = along1;
      if (this.spr_u2020_ <= 1) {
         this.spr_u201C_[0] = securerandom.nextLong();
         this.spr_u201C_[0] = this.spr_u201C_[0] >>> 64 - this.spr_u2018_;
      } else {
         int i;
         for (int l = i = 0; l < this.spr_u2020_ - 1; l = i) {
            long[] along = this.spr_u201C_;
            int i1 = i;
            long k = securerandom.nextLong();
            i++;
            along[i1] = k;
         }

         long j = securerandom.nextLong();
         this.spr_u201C_[this.spr_u2020_ - 1] = j >>> 64 - this.spr_u2018_;
      }
   }

   @Override
   public void spr_u2550__uFEFF__u2014_/* $VF was: spr═﻿— */(sprzd sprzd) throws RuntimeException {
      if (!(sprzd instanceof sprfcf)) {
         throw new RuntimeException();
      }

      if (!super.spr_u201D_.equals(((sprdcf)sprzd).spr_u201D_)) {
         throw new RuntimeException();
      }

      int i;
      for (int j = i = 0; j < this.spr_u2020_; j = i) {
         int k = i;
         long l = this.spr_u201C_[i] ^ ((sprfcf)sprzd).spr_u201C_[i];
         i++;
         this.spr_u201C_[k] = l;
      }
   }

   public static sprfcf spr_u2591__u222D_/* $VF was: spr░∭ */(sprjef sprjef) {
      long[] along1 = new long[sprjef.spr_u3028__u2021_/* $VF was: spr〨‡ */()];
      boolean flag = true;
      long[] along = along1;
      return new sprfcf(sprjef, along);
   }

   public void spr_u2595__u2021_/* $VF was: spr▕‡ */() {
      this.spr_u201C_ = this.spr_u2587__u2021_/* $VF was: spr▇‡ */();
   }

   @Override
   public boolean spr_u224C_/* $VF was: spr≌ */() {
      boolean flag = true;

      int i;
      for (int j = i = 0; j < this.spr_u2020_ - 1 && flag; j = ++i) {
         flag = flag && (this.spr_u201C_[i] & -1L) == -1L;
      }

      if (flag) {
         flag = flag && (this.spr_u201C_[this.spr_u2020_ - 1] & spr_u201D_[this.spr_u2018_ - 1]) == spr_u201D_[this.spr_u2018_ - 1];
      }

      return flag;
   }

   @Override
   public sprdcf spr_u2589__u2020_/* $VF was: spr▉† */() {
      sprfcf sprfcf = new sprfcf(this);
      sprfcf.spr_u233B__u2020_/* $VF was: spr⌻† */();
      return sprfcf;
   }

   @Override
   public Object clone() {
      return new sprfcf(this);
   }

   @Override
   public sprzd spr_u2505__uFEFF__u2014_/* $VF was: spr┅﻿— */(sprzd sprzd) throws RuntimeException {
      sprfcf sprfcf = new sprfcf(this);
      sprfcf.spr_u322D__u20DF_/* $VF was: spr㈭⃟ */(sprzd);
      return sprfcf;
   }

   @Override
   public sprdcf spr_u2584__u2021_/* $VF was: spr▄‡ */() {
      sprfcf sprfcf = new sprfcf(this);
      sprfcf.spr_u25D1__u2021_/* $VF was: spr◑‡ */();
      return sprfcf;
   }

   public sprfcf(sprjef sprjef, BigInteger biginteger) {
      super.spr_u201D_ = sprjef;
      super.spr_u2031_ = super.spr_u201D_.spr_u2528_/* $VF was: spr┨ */();
      this.spr_u2020_ = sprjef.spr_u3028__u2021_/* $VF was: spr〨‡ */();
      this.spr_u2018_ = sprjef.spr_u21A0__u2020_/* $VF was: spr↠† */();
      long[] along = new long[this.spr_u2020_];
      boolean flag = true;
      this.spr_u201C_ = along;
      this.spr_u201C__u2020_/* $VF was: spr“† */(biginteger);
   }
}
