package com.spire.presentation.packages;

@sprtea
public class sprbro {
   private long spr_u00B6_;
   private long spr_u201C_;
   private long spr_u2018_;
   private static int[] spr_u2020_;
   private static final long spr_u2026_ = 770703360L;
   public static sprbro spr_u203C_ = new sprbro(0L, 0L, 0L, 0L);
   private static int[] spr_u201D_;
   private long spr_u2031_;

   public long spr_u21C6__u251D_/* $VF was: spr⇆┝ */() {
      return this.spr_u2018_;
   }

   public long spr_u2103__u2524_/* $VF was: spr℃┤ */() {
      return this.spr_u00B6_;
   }

   @sprtea
   public boolean spr_u2585__u251D_/* $VF was: spr▅┝ */(int i) {
      int j;
      if ((j = spr_u2155__u2524_/* $VF was: spr⅕┤ */(i)) == -1) {
         return false;
      }

      long k;
      if (j < 32) {
         k = this.spr_u00B6_;
      } else if (j < 64) {
         j -= 32;
         k = this.spr_u2031_;
      } else if (j < 96) {
         j -= 64;
         k = this.spr_u2018_;
      } else {
         j -= 96;
         k = this.spr_u201C_;
      }

      long l = 1L << j & 4294967295L;
      return (k & 4294967295L & l & 4294967295L) == (l & 4294967295L);
   }

   public long spr_u2019__u251D_/* $VF was: spr’┝ */() {
      return this.spr_u201C_;
   }

   @Override
   public boolean equals(Object object) {
      if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(null, object)) {
         return false;
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this, object)) {
         return true;
      } else {
         return object.getClass() != this.getClass() ? false : this.spr_u322B__u20E1__u2524_/* $VF was: spr㈫⃡┤ */((sprbro)object);
      }
   }

   @Override
   public int hashCode() {
      int i;
      return (((i = (int)(this.spr_u00B6_ & 4294967295L)) * 397 ^ (int)(this.spr_u2031_ & 4294967295L)) * 397 ^ (int)(this.spr_u2018_ & 4294967295L)) * 397
         ^ (int)(this.spr_u201C_ & 4294967295L);
   }

   public sprbro(long i, long j, long k, long l) {
      this.spr_u00B6_ = i;
      this.spr_u2031_ = j;
      this.spr_u2018_ = k;
      this.spr_u201C_ = l;
   }

   static {
      int[] aint = new int[338];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 127;
      aint[2] = 128;
      aint[3] = 255;
      aint[4] = 256;
      aint[5] = 383;
      aint[6] = 384;
      aint[7] = 591;
      aint[8] = 592;
      aint[9] = 687;
      aint[10] = 688;
      aint[11] = 767;
      aint[12] = 768;
      aint[13] = 879;
      aint[14] = 880;
      aint[15] = 1023;
      aint[16] = 1024;
      aint[17] = 1279;
      aint[18] = 1280;
      aint[19] = 1327;
      aint[20] = 1328;
      aint[21] = 1423;
      aint[22] = 1424;
      aint[23] = 1535;
      aint[24] = 1536;
      aint[25] = 1791;
      aint[26] = 1792;
      aint[27] = 1871;
      aint[28] = 1872;
      aint[29] = 1919;
      aint[30] = 1920;
      aint[31] = 1983;
      aint[32] = 1984;
      aint[33] = 2047;
      aint[34] = 2304;
      aint[35] = 2431;
      aint[36] = 2432;
      aint[37] = 2559;
      aint[38] = 2560;
      aint[39] = 2687;
      aint[40] = 2688;
      aint[41] = 2815;
      aint[42] = 2816;
      aint[43] = 2943;
      aint[44] = 2944;
      aint[45] = 3071;
      aint[46] = 3072;
      aint[47] = 3199;
      aint[48] = 3200;
      aint[49] = 3327;
      aint[50] = 3328;
      aint[51] = 3455;
      aint[52] = 3456;
      aint[53] = 3583;
      aint[54] = 3584;
      aint[55] = 3711;
      aint[56] = 3712;
      aint[57] = 3839;
      aint[58] = 3840;
      aint[59] = 4095;
      aint[60] = 4096;
      aint[61] = 4255;
      aint[62] = 4256;
      aint[63] = 4351;
      aint[64] = 4352;
      aint[65] = 4607;
      aint[66] = 4608;
      aint[67] = 4991;
      aint[68] = 4992;
      aint[69] = 5023;
      aint[70] = 5024;
      aint[71] = 5119;
      aint[72] = 5120;
      aint[73] = 5759;
      aint[74] = 5760;
      aint[75] = 5791;
      aint[76] = 5792;
      aint[77] = 5887;
      aint[78] = 5888;
      aint[79] = 5919;
      aint[80] = 5920;
      aint[81] = 5951;
      aint[82] = 5952;
      aint[83] = 5983;
      aint[84] = 5984;
      aint[85] = 6015;
      aint[86] = 6016;
      aint[87] = 6143;
      aint[88] = 6144;
      aint[89] = 6319;
      aint[90] = 6400;
      aint[91] = 6479;
      aint[92] = 6480;
      aint[93] = 6527;
      aint[94] = 6528;
      aint[95] = 6623;
      aint[96] = 6624;
      aint[97] = 6655;
      aint[98] = 6656;
      aint[99] = 6687;
      aint[100] = 6912;
      aint[101] = 7039;
      aint[102] = 7040;
      aint[103] = 7103;
      aint[104] = 7168;
      aint[105] = 7247;
      aint[106] = 7248;
      aint[107] = 7295;
      aint[108] = 7424;
      aint[109] = 7551;
      aint[110] = 7552;
      aint[111] = 7615;
      aint[112] = 7616;
      aint[113] = 7679;
      aint[114] = 7680;
      aint[115] = 7935;
      aint[116] = 7936;
      aint[117] = 8191;
      aint[118] = 8192;
      aint[119] = 8303;
      aint[120] = 8304;
      aint[121] = 8351;
      aint[122] = 8352;
      aint[123] = 8399;
      aint[124] = 8400;
      aint[125] = 8447;
      aint[126] = 8448;
      aint[127] = 8527;
      aint[128] = 8528;
      aint[129] = 8591;
      aint[130] = 8592;
      aint[131] = 8703;
      aint[132] = 8704;
      aint[133] = 8959;
      aint[134] = 8960;
      aint[135] = 9215;
      aint[136] = 9216;
      aint[137] = 9279;
      aint[138] = 9280;
      aint[139] = 9311;
      aint[140] = 9312;
      aint[141] = 9471;
      aint[142] = 9472;
      aint[143] = 9599;
      aint[144] = 9600;
      aint[145] = 9631;
      aint[146] = 9632;
      aint[147] = 9727;
      aint[148] = 9728;
      aint[149] = 9983;
      aint[150] = 9984;
      aint[151] = 10175;
      aint[152] = 10176;
      aint[153] = 10223;
      aint[154] = 10224;
      aint[155] = 10239;
      aint[156] = 10240;
      aint[157] = 10495;
      aint[158] = 10496;
      aint[159] = 10623;
      aint[160] = 10624;
      aint[161] = 10751;
      aint[162] = 10752;
      aint[163] = 11007;
      aint[164] = 11008;
      aint[165] = 11263;
      aint[166] = 11264;
      aint[167] = 11359;
      aint[168] = 11360;
      aint[169] = 11391;
      aint[170] = 11392;
      aint[171] = 11519;
      aint[172] = 11520;
      aint[173] = 11567;
      aint[174] = 11568;
      aint[175] = 11647;
      aint[176] = 11648;
      aint[177] = 11743;
      aint[178] = 11744;
      aint[179] = 11775;
      aint[180] = 11776;
      aint[181] = 11903;
      aint[182] = 11904;
      aint[183] = 12031;
      aint[184] = 12032;
      aint[185] = 12255;
      aint[186] = 12272;
      aint[187] = 12287;
      aint[188] = 12288;
      aint[189] = 12351;
      aint[190] = 12352;
      aint[191] = 12447;
      aint[192] = 12448;
      aint[193] = 12543;
      aint[194] = 12544;
      aint[195] = 12591;
      aint[196] = 12592;
      aint[197] = 12687;
      aint[198] = 12688;
      aint[199] = 12703;
      aint[200] = 12704;
      aint[201] = 12735;
      aint[202] = 12736;
      aint[203] = 12783;
      aint[204] = 12784;
      aint[205] = 12799;
      aint[206] = 12800;
      aint[207] = 13055;
      aint[208] = 13056;
      aint[209] = 13311;
      aint[210] = 13312;
      aint[211] = 19903;
      aint[212] = 19904;
      aint[213] = 19967;
      aint[214] = 19968;
      aint[215] = 40959;
      aint[216] = 40960;
      aint[217] = 42127;
      aint[218] = 42128;
      aint[219] = 42191;
      aint[220] = 42240;
      aint[221] = 42559;
      aint[222] = 42560;
      aint[223] = 42655;
      aint[224] = 42752;
      aint[225] = 42783;
      aint[226] = 42784;
      aint[227] = 43007;
      aint[228] = 43008;
      aint[229] = 43055;
      aint[230] = 43072;
      aint[231] = 43135;
      aint[232] = 43136;
      aint[233] = 43231;
      aint[234] = 43264;
      aint[235] = 43311;
      aint[236] = 43312;
      aint[237] = 43359;
      aint[238] = 43520;
      aint[239] = 43615;
      aint[240] = 44032;
      aint[241] = 55215;
      aint[242] = 55296;
      aint[243] = 57343;
      aint[244] = 57344;
      aint[245] = 63743;
      aint[246] = 63744;
      aint[247] = 64255;
      aint[248] = 64256;
      aint[249] = 64335;
      aint[250] = 64336;
      aint[251] = 65023;
      aint[252] = 65024;
      aint[253] = 65039;
      aint[254] = 65040;
      aint[255] = 65055;
      aint[256] = 65056;
      aint[257] = 65071;
      aint[258] = 65072;
      aint[259] = 65103;
      aint[260] = 65104;
      aint[261] = 65135;
      aint[262] = 65136;
      aint[263] = 65279;
      aint[264] = 65280;
      aint[265] = 65519;
      aint[266] = 65520;
      aint[267] = 65535;
      aint[268] = 65536;
      aint[269] = 65663;
      aint[270] = 65664;
      aint[271] = 65791;
      aint[272] = 65792;
      aint[273] = 65855;
      aint[274] = 65856;
      aint[275] = 65935;
      aint[276] = 65936;
      aint[277] = 65999;
      aint[278] = 66000;
      aint[279] = 66047;
      aint[280] = 66176;
      aint[281] = 66207;
      aint[282] = 66208;
      aint[283] = 66271;
      aint[284] = 66304;
      aint[285] = 66351;
      aint[286] = 66352;
      aint[287] = 66383;
      aint[288] = 66432;
      aint[289] = 66463;
      aint[290] = 66464;
      aint[291] = 66527;
      aint[292] = 66560;
      aint[293] = 66639;
      aint[294] = 66640;
      aint[295] = 66687;
      aint[296] = 66688;
      aint[297] = 66735;
      aint[298] = 67584;
      aint[299] = 67647;
      aint[300] = 67840;
      aint[301] = 67871;
      aint[302] = 67872;
      aint[303] = 67903;
      aint[304] = 68096;
      aint[305] = 68191;
      aint[306] = 73728;
      aint[307] = 74751;
      aint[308] = 74752;
      aint[309] = 74879;
      aint[310] = 118784;
      aint[311] = 119039;
      aint[312] = 119040;
      aint[313] = 119295;
      aint[314] = 119296;
      aint[315] = 119375;
      aint[316] = 119552;
      aint[317] = 119647;
      aint[318] = 119648;
      aint[319] = 119679;
      aint[320] = 119808;
      aint[321] = 120831;
      aint[322] = 126976;
      aint[323] = 127023;
      aint[324] = 127024;
      aint[325] = 127135;
      aint[326] = 131072;
      aint[327] = 173791;
      aint[328] = 194560;
      aint[329] = 195103;
      aint[330] = 917504;
      aint[331] = 917631;
      aint[332] = 917760;
      aint[333] = 917999;
      aint[334] = 1044480;
      aint[335] = 1048573;
      aint[336] = 1048576;
      aint[337] = 1114109;
      spr_u2020_ = aint;
      aint = new int[169];
      flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      aint[6] = 6;
      aint[7] = 7;
      aint[8] = 9;
      aint[9] = 9;
      aint[10] = 10;
      aint[11] = 11;
      aint[12] = 13;
      aint[13] = 71;
      aint[14] = 13;
      aint[15] = 72;
      aint[16] = 14;
      aint[17] = 15;
      aint[18] = 16;
      aint[19] = 17;
      aint[20] = 18;
      aint[21] = 19;
      aint[22] = 20;
      aint[23] = 21;
      aint[24] = 22;
      aint[25] = 23;
      aint[26] = 73;
      aint[27] = 24;
      aint[28] = 25;
      aint[29] = 70;
      aint[30] = 74;
      aint[31] = 26;
      aint[32] = 28;
      aint[33] = 75;
      aint[34] = 75;
      aint[35] = 76;
      aint[36] = 77;
      aint[37] = 78;
      aint[38] = 79;
      aint[39] = 84;
      aint[40] = 84;
      aint[41] = 84;
      aint[42] = 84;
      aint[43] = 80;
      aint[44] = 81;
      aint[45] = 93;
      aint[46] = 94;
      aint[47] = 95;
      aint[48] = 80;
      aint[49] = 96;
      aint[50] = 27;
      aint[51] = 112;
      aint[52] = 113;
      aint[53] = 114;
      aint[54] = 4;
      aint[55] = 4;
      aint[56] = 6;
      aint[57] = 29;
      aint[58] = 30;
      aint[59] = 31;
      aint[60] = 32;
      aint[61] = 33;
      aint[62] = 34;
      aint[63] = 35;
      aint[64] = 36;
      aint[65] = 37;
      aint[66] = 38;
      aint[67] = 39;
      aint[68] = 40;
      aint[69] = 41;
      aint[70] = 42;
      aint[71] = 43;
      aint[72] = 44;
      aint[73] = 45;
      aint[74] = 46;
      aint[75] = 47;
      aint[76] = 38;
      aint[77] = 37;
      aint[78] = 82;
      aint[79] = 37;
      aint[80] = 38;
      aint[81] = 38;
      aint[82] = 37;
      aint[83] = 97;
      aint[84] = 29;
      aint[85] = 8;
      aint[86] = 26;
      aint[87] = 98;
      aint[88] = 75;
      aint[89] = 9;
      aint[90] = 31;
      aint[91] = 59;
      aint[92] = 59;
      aint[93] = 59;
      aint[94] = 48;
      aint[95] = 49;
      aint[96] = 50;
      aint[97] = 51;
      aint[98] = 52;
      aint[99] = 59;
      aint[100] = 51;
      aint[101] = 61;
      aint[102] = 50;
      aint[103] = 54;
      aint[104] = 55;
      aint[105] = 59;
      aint[106] = 99;
      aint[107] = 59;
      aint[108] = 83;
      aint[109] = 83;
      aint[110] = 12;
      aint[111] = 9;
      aint[112] = 5;
      aint[113] = 29;
      aint[114] = 100;
      aint[115] = 53;
      aint[116] = 115;
      aint[117] = 116;
      aint[118] = 117;
      aint[119] = 118;
      aint[120] = 56;
      aint[121] = 57;
      aint[122] = 60;
      aint[123] = 61;
      aint[124] = 62;
      aint[125] = 63;
      aint[126] = 91;
      aint[127] = 65;
      aint[128] = 64;
      aint[129] = 65;
      aint[130] = 66;
      aint[131] = 67;
      aint[132] = 68;
      aint[133] = 69;
      aint[134] = 101;
      aint[135] = 101;
      aint[136] = 101;
      aint[137] = 102;
      aint[138] = 119;
      aint[139] = 120;
      aint[140] = 121;
      aint[141] = 121;
      aint[142] = 85;
      aint[143] = 86;
      aint[144] = 103;
      aint[145] = 104;
      aint[146] = 87;
      aint[147] = 105;
      aint[148] = 106;
      aint[149] = 107;
      aint[150] = 58;
      aint[151] = 121;
      aint[152] = 108;
      aint[153] = 110;
      aint[154] = 110;
      aint[155] = 88;
      aint[156] = 88;
      aint[157] = 88;
      aint[158] = 109;
      aint[159] = 111;
      aint[160] = 89;
      aint[161] = 122;
      aint[162] = 122;
      aint[163] = 59;
      aint[164] = 61;
      aint[165] = 92;
      aint[166] = 91;
      aint[167] = 90;
      aint[168] = 90;
      spr_u201D_ = aint;
   }

   @sprtea
   public boolean spr_u222E__u2524_/* $VF was: spr∮┤ */() {
      return sproup.spr_u2502__u2523_/* $VF was: spr│┣ */(this.spr_u2031_, 770703360L);
   }

   public long spr_u2520__u251D_/* $VF was: spr┠┝ */() {
      return this.spr_u2031_;
   }

   public boolean spr_u322B__u20E1__u2524_/* $VF was: spr㈫⃡┤ */(sprbro sprbro) {
      return this.spr_u00B6_ == sprbro.spr_u00B6_ && this.spr_u2031_ == sprbro.spr_u2031_ && this.spr_u2018_ == sprbro.spr_u2018_ && this.spr_u201C_ == sprbro.spr_u201C_;
   }

   public sprbro(byte[] abyte, int i) {
      this.spr_u00B6_ = sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(abyte, i);
      this.spr_u2031_ = sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(abyte, i + 4);
      this.spr_u2018_ = sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(abyte, i + 8);
      this.spr_u201C_ = sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(abyte, i + 12);
   }


    private static  int spr_u2155__u2524_(int arg0) {
        int n;
        int n2 = sprkpp.spr_u257A__u252B_(spr_u2020_, 0, spr_u2020_.length, arg0);
        if (n2 >= 0) {
            int n3 = n2 / 2;
            return spr_u201D_[n3];
        }
        if (n2 < 0 && (n = ~n2) < spr_u2020_.length) {
            boolean bl;
            int n4 = n / 2;
            boolean bl2 = n % 2 == 0;
            boolean bl3 = bl = bl2 && n > 0 && spr_u2020_[n] - spr_u2020_[n - 1] > 1;
            if (!bl) {
                return spr_u201D_[n4];
            }
        }
        return -1;
    }
}
