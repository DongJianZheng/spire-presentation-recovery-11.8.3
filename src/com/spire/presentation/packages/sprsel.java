package com.spire.presentation.packages;

public final class sprsel implements sprpl, sprhx {
   private long[] spr_u2042_;
   private short[] spr_u2030_;
   private static final int spr_uFE3C_ = 32;
   private static final long[] spr_u2023_;
   private static final long[] spr_u2013_;
   private static final int spr_uFEFF__u2014_ = 64;
   private byte[] spr_u00AC_;
   private static final long[] spr_uFE3B_;
   private final long[] spr_u203B_;
   private static final long[] spr_u00A7_;
   private static final int spr_u2046_ = 285;
   private static final long[] spr_u2122_;
   private long[] spr_u2021_;
   private static final int spr_u2022_ = 10;
   private long[] spr_u00AE_;
   private static final int spr_u00A9_ = 64;
   private long[] spr_u2019_;
   private static final short[] spr_u00B6_;
   private static final int[] spr_u201C_;
   private int spr_u2018_;
   private long[] spr_u2020_;
   private static final long[] spr_u2026_;
   private static final long[] spr_u203C_;
   private static final long[] spr_u201D_;
   private final spriil spr_u2031_;

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u00AC_[this.spr_u2018_] = (byte)i;
      if (++this.spr_u2018_ == this.spr_u00AC_.length) {
         this.spr_u2579__u06E9_/* $VF was: spr╹۩ */(this.spr_u00AC_, 0);
      }

      this.spr_u244A__u21A1_/* $VF was: spr⑊↡ */();
   }

   public sprsel(sprsel sprsel) {
      long[] along5 = new long[11];
      boolean flag7 = true;
      this.spr_u203B_ = along5;
      byte[] abyte = new byte[64];
      boolean flag5 = true;
      this.spr_u00AC_ = abyte;
      this.spr_u2018_ = 0;
      short[] ashort = new short[32];
      boolean flag6 = true;
      this.spr_u2030_ = ashort;
      long[] along4 = new long[8];
      boolean flag4 = true;
      this.spr_u00AE_ = along4;
      long[] along3 = new long[8];
      boolean flag3 = true;
      this.spr_u2019_ = along3;
      long[] along2 = new long[8];
      boolean flag2 = true;
      this.spr_u2020_ = along2;
      long[] along1 = new long[8];
      boolean flag1 = true;
      this.spr_u2021_ = along1;
      long[] along = new long[8];
      boolean flag = true;
      this.spr_u2042_ = along;
      this.spr_u2031_ = sprsel.spr_u2031_;
      this.spr_u224C__u00AC_/* $VF was: spr≌¬ */(sprsel);
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprhel.spr_u2546__u2449_/* $VF was: spr╆⑉ */(this, this.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */(), this.spr_u2031_));
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2018_ = 0;
      sproze.spr_u2326__u201D_/* $VF was: spr⌦” */(this.spr_u2030_, (short)0);
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u00AC_, (byte)0);
      sproze.spr_u257A__u201D_/* $VF was: spr╺” */(this.spr_u00AE_, 0L);
      sproze.spr_u257A__u201D_/* $VF was: spr╺” */(this.spr_u2019_, 0L);
      sproze.spr_u257A__u201D_/* $VF was: spr╺” */(this.spr_u2020_, 0L);
      sproze.spr_u257A__u201D_/* $VF was: spr╺” */(this.spr_u2021_, 0L);
      sproze.spr_u257A__u201D_/* $VF was: spr╺” */(this.spr_u2042_, 0L);
   }

   @Override
   public int spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */() {
      return 64;
   }

   public void spr_u2588__uFE3C_/* $VF was: spr█︼ */() {
      int i;
      for (int i3 = i = 0; i3 < 8; i3 = i) {
         int j3 = i;
         long k3 = this.spr_u2021_[i] ^ (this.spr_u2019_[i] = this.spr_u00AE_[i]);
         i++;
         this.spr_u2042_[j3] = k3;
      }

      for (int l = i = 1; l <= 10; l = i) {
         int j;
         for (int i1 = j = 0; i1 < 8; i1 = j) {
            this.spr_u2020_[j] = 0L;
            this.spr_u2020_[j] = this.spr_u2020_[j] ^ spr_u2013_[(int)(this.spr_u2019_[j - 0 & 7] >>> 56) & 0xFF];
            this.spr_u2020_[j] = this.spr_u2020_[j] ^ spr_u2023_[(int)(this.spr_u2019_[j - 1 & 7] >>> 48) & 0xFF];
            this.spr_u2020_[j] = this.spr_u2020_[j] ^ spr_u203C_[(int)(this.spr_u2019_[j - 2 & 7] >>> 40) & 0xFF];
            this.spr_u2020_[j] = this.spr_u2020_[j] ^ spr_u2122_[(int)(this.spr_u2019_[j - 3 & 7] >>> 32) & 0xFF];
            this.spr_u2020_[j] = this.spr_u2020_[j] ^ spr_uFE3B_[(int)(this.spr_u2019_[j - 4 & 7] >>> 24) & 0xFF];
            this.spr_u2020_[j] = this.spr_u2020_[j] ^ spr_u2026_[(int)(this.spr_u2019_[j - 5 & 7] >>> 16) & 0xFF];
            this.spr_u2020_[j] = this.spr_u2020_[j] ^ spr_u201D_[(int)(this.spr_u2019_[j - 6 & 7] >>> 8) & 0xFF];
            int k1 = j;
            long j2 = this.spr_u2020_[j] ^ spr_u00A7_[(int)this.spr_u2019_[j - 7 & 7] & 0xFF];
            j++;
            this.spr_u2020_[k1] = j2;
         }

         System.arraycopy(this.spr_u2020_, 0, this.spr_u2019_, 0, this.spr_u2019_.length);
         l = 0;
         this.spr_u2019_[0] = this.spr_u2019_[0] ^ this.spr_u203B_[i];

         for (int k = 0; l < 8; l = k) {
            this.spr_u2020_[k] = this.spr_u2019_[k];
            this.spr_u2020_[k] = this.spr_u2020_[k] ^ spr_u2013_[(int)(this.spr_u2042_[k - 0 & 7] >>> 56) & 0xFF];
            this.spr_u2020_[k] = this.spr_u2020_[k] ^ spr_u2023_[(int)(this.spr_u2042_[k - 1 & 7] >>> 48) & 0xFF];
            this.spr_u2020_[k] = this.spr_u2020_[k] ^ spr_u203C_[(int)(this.spr_u2042_[k - 2 & 7] >>> 40) & 0xFF];
            this.spr_u2020_[k] = this.spr_u2020_[k] ^ spr_u2122_[(int)(this.spr_u2042_[k - 3 & 7] >>> 32) & 0xFF];
            this.spr_u2020_[k] = this.spr_u2020_[k] ^ spr_uFE3B_[(int)(this.spr_u2042_[k - 4 & 7] >>> 24) & 0xFF];
            this.spr_u2020_[k] = this.spr_u2020_[k] ^ spr_u2026_[(int)(this.spr_u2042_[k - 5 & 7] >>> 16) & 0xFF];
            this.spr_u2020_[k] = this.spr_u2020_[k] ^ spr_u201D_[(int)(this.spr_u2042_[k - 6 & 7] >>> 8) & 0xFF];
            int l1 = k;
            long k2 = this.spr_u2020_[k] ^ spr_u00A7_[(int)this.spr_u2042_[k - 7 & 7] & 0xFF];
            k++;
            this.spr_u2020_[l1] = k2;
         }

         i++;
         System.arraycopy(this.spr_u2020_, 0, this.spr_u2042_, 0, this.spr_u2042_.length);
      }

      for (int j1 = i = 0; j1 < 8; j1 = i) {
         int i2 = i;
         long l2 = this.spr_u00AE_[i] ^ this.spr_u2042_[i] ^ this.spr_u2021_[i];
         i++;
         this.spr_u00AE_[i2] = l2;
      }
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return 64;
   }

   static {
      int[] aint = new int[256];
      boolean flag = true;
      aint[0] = 24;
      aint[1] = 35;
      aint[2] = 198;
      aint[3] = 232;
      aint[4] = 135;
      aint[5] = 184;
      aint[6] = 1;
      aint[7] = 79;
      aint[8] = 54;
      aint[9] = 166;
      aint[10] = 210;
      aint[11] = 245;
      aint[12] = 121;
      aint[13] = 111;
      aint[14] = 145;
      aint[15] = 82;
      aint[16] = 96;
      aint[17] = 188;
      aint[18] = 155;
      aint[19] = 142;
      aint[20] = 163;
      aint[21] = 12;
      aint[22] = 123;
      aint[23] = 53;
      aint[24] = 29;
      aint[25] = 224;
      aint[26] = 215;
      aint[27] = 194;
      aint[28] = 46;
      aint[29] = 75;
      aint[30] = 254;
      aint[31] = 87;
      aint[32] = 21;
      aint[33] = 119;
      aint[34] = 55;
      aint[35] = 229;
      aint[36] = 159;
      aint[37] = 240;
      aint[38] = 74;
      aint[39] = 218;
      aint[40] = 88;
      aint[41] = 201;
      aint[42] = 41;
      aint[43] = 10;
      aint[44] = 177;
      aint[45] = 160;
      aint[46] = 107;
      aint[47] = 133;
      aint[48] = 189;
      aint[49] = 93;
      aint[50] = 16;
      aint[51] = 244;
      aint[52] = 203;
      aint[53] = 62;
      aint[54] = 5;
      aint[55] = 103;
      aint[56] = 228;
      aint[57] = 39;
      aint[58] = 65;
      aint[59] = 139;
      aint[60] = 167;
      aint[61] = 125;
      aint[62] = 149;
      aint[63] = 216;
      aint[64] = 251;
      aint[65] = 238;
      aint[66] = 124;
      aint[67] = 102;
      aint[68] = 221;
      aint[69] = 23;
      aint[70] = 71;
      aint[71] = 158;
      aint[72] = 202;
      aint[73] = 45;
      aint[74] = 191;
      aint[75] = 7;
      aint[76] = 173;
      aint[77] = 90;
      aint[78] = 131;
      aint[79] = 51;
      aint[80] = 99;
      aint[81] = 2;
      aint[82] = 170;
      aint[83] = 113;
      aint[84] = 200;
      aint[85] = 25;
      aint[86] = 73;
      aint[87] = 217;
      aint[88] = 242;
      aint[89] = 227;
      aint[90] = 91;
      aint[91] = 136;
      aint[92] = 154;
      aint[93] = 38;
      aint[94] = 50;
      aint[95] = 176;
      aint[96] = 233;
      aint[97] = 15;
      aint[98] = 213;
      aint[99] = 128;
      aint[100] = 190;
      aint[101] = 205;
      aint[102] = 52;
      aint[103] = 72;
      aint[104] = 255;
      aint[105] = 122;
      aint[106] = 144;
      aint[107] = 95;
      aint[108] = 32;
      aint[109] = 104;
      aint[110] = 26;
      aint[111] = 174;
      aint[112] = 180;
      aint[113] = 84;
      aint[114] = 147;
      aint[115] = 34;
      aint[116] = 100;
      aint[117] = 241;
      aint[118] = 115;
      aint[119] = 18;
      aint[120] = 64;
      aint[121] = 8;
      aint[122] = 195;
      aint[123] = 236;
      aint[124] = 219;
      aint[125] = 161;
      aint[126] = 141;
      aint[127] = 61;
      aint[128] = 151;
      aint[129] = 0;
      aint[130] = 207;
      aint[131] = 43;
      aint[132] = 118;
      aint[133] = 130;
      aint[134] = 214;
      aint[135] = 27;
      aint[136] = 181;
      aint[137] = 175;
      aint[138] = 106;
      aint[139] = 80;
      aint[140] = 69;
      aint[141] = 243;
      aint[142] = 48;
      aint[143] = 239;
      aint[144] = 63;
      aint[145] = 85;
      aint[146] = 162;
      aint[147] = 234;
      aint[148] = 101;
      aint[149] = 186;
      aint[150] = 47;
      aint[151] = 192;
      aint[152] = 222;
      aint[153] = 28;
      aint[154] = 253;
      aint[155] = 77;
      aint[156] = 146;
      aint[157] = 117;
      aint[158] = 6;
      aint[159] = 138;
      aint[160] = 178;
      aint[161] = 230;
      aint[162] = 14;
      aint[163] = 31;
      aint[164] = 98;
      aint[165] = 212;
      aint[166] = 168;
      aint[167] = 150;
      aint[168] = 249;
      aint[169] = 197;
      aint[170] = 37;
      aint[171] = 89;
      aint[172] = 132;
      aint[173] = 114;
      aint[174] = 57;
      aint[175] = 76;
      aint[176] = 94;
      aint[177] = 120;
      aint[178] = 56;
      aint[179] = 140;
      aint[180] = 209;
      aint[181] = 165;
      aint[182] = 226;
      aint[183] = 97;
      aint[184] = 179;
      aint[185] = 33;
      aint[186] = 156;
      aint[187] = 30;
      aint[188] = 67;
      aint[189] = 199;
      aint[190] = 252;
      aint[191] = 4;
      aint[192] = 81;
      aint[193] = 153;
      aint[194] = 109;
      aint[195] = 13;
      aint[196] = 250;
      aint[197] = 223;
      aint[198] = 126;
      aint[199] = 36;
      aint[200] = 59;
      aint[201] = 171;
      aint[202] = 206;
      aint[203] = 17;
      aint[204] = 143;
      aint[205] = 78;
      aint[206] = 183;
      aint[207] = 235;
      aint[208] = 60;
      aint[209] = 129;
      aint[210] = 148;
      aint[211] = 247;
      aint[212] = 185;
      aint[213] = 19;
      aint[214] = 44;
      aint[215] = 211;
      aint[216] = 231;
      aint[217] = 110;
      aint[218] = 196;
      aint[219] = 3;
      aint[220] = 86;
      aint[221] = 68;
      aint[222] = 127;
      aint[223] = 169;
      aint[224] = 42;
      aint[225] = 187;
      aint[226] = 193;
      aint[227] = 83;
      aint[228] = 220;
      aint[229] = 11;
      aint[230] = 157;
      aint[231] = 108;
      aint[232] = 49;
      aint[233] = 116;
      aint[234] = 246;
      aint[235] = 70;
      aint[236] = 172;
      aint[237] = 137;
      aint[238] = 20;
      aint[239] = 225;
      aint[240] = 22;
      aint[241] = 58;
      aint[242] = 105;
      aint[243] = 9;
      aint[244] = 112;
      aint[245] = 182;
      aint[246] = 208;
      aint[247] = 237;
      aint[248] = 204;
      aint[249] = 66;
      aint[250] = 152;
      aint[251] = 164;
      aint[252] = 40;
      aint[253] = 92;
      aint[254] = 248;
      aint[255] = 134;
      spr_u201C_ = aint;
      long[] along = new long[256];
      flag = true;
      spr_u2013_ = along;
      long[] along1 = new long[256];
      flag = true;
      spr_u2023_ = along1;
      long[] along2 = new long[256];
      flag = true;
      spr_u203C_ = along2;
      long[] along3 = new long[256];
      flag = true;
      spr_u2122_ = along3;
      long[] along4 = new long[256];
      flag = true;
      spr_uFE3B_ = along4;
      long[] along5 = new long[256];
      flag = true;
      spr_u2026_ = along5;
      long[] along6 = new long[256];
      flag = true;
      spr_u201D_ = along6;
      long[] along7 = new long[256];
      flag = true;
      spr_u00A7_ = along7;
      short[] ashort = new short[32];
      flag = true;
      spr_u00B6_ = ashort;
      spr_u00B6_[31] = 8;

      int i;
      for (int l1 = i = 0; l1 < 256; l1 = i) {
         int j;
         int k;
         int l;
         int i1 = (l = spr_u233B__u244A_/* $VF was: spr⌻⑊ */(k = spr_u233B__u244A_/* $VF was: spr⌻⑊ */(j = spr_u201C_[i]))) ^ j;
         int j1;
         int k1 = (j1 = spr_u233B__u244A_/* $VF was: spr⌻⑊ */(l)) ^ j;
         spr_u2013_[i] = spr_u2533__u06E9_/* $VF was: spr┳۩ */(j, j, l, j, j1, i1, k, k1);
         spr_u2023_[i] = spr_u2533__u06E9_/* $VF was: spr┳۩ */(k1, j, j, l, j, j1, i1, k);
         spr_u203C_[i] = spr_u2533__u06E9_/* $VF was: spr┳۩ */(k, k1, j, j, l, j, j1, i1);
         spr_u2122_[i] = spr_u2533__u06E9_/* $VF was: spr┳۩ */(i1, k, k1, j, j, l, j, j1);
         spr_uFE3B_[i] = spr_u2533__u06E9_/* $VF was: spr┳۩ */(j1, i1, k, k1, j, j, l, j);
         spr_u2026_[i] = spr_u2533__u06E9_/* $VF was: spr┳۩ */(j, j1, i1, k, k1, j, j, l);
         spr_u201D_[i] = spr_u2533__u06E9_/* $VF was: spr┳۩ */(l, j, j1, i1, k, k1, j, j);
         long[] along8 = spr_u00A7_;
         int j2 = i;
         long i2 = spr_u2533__u06E9_/* $VF was: spr┳۩ */(j, l, j, j1, i1, k, k1, j);
         i++;
         along8[j2] = i2;
      }
   }

   @Override
   public void spr_u224C__u00AC_/* $VF was: spr≌¬ */(sprhx sprhx) {
      sprsel sprsel;
      System.arraycopy((sprsel = (sprsel)sprhx).spr_u203B_, 0, this.spr_u203B_, 0, this.spr_u203B_.length);
      System.arraycopy(sprsel.spr_u00AC_, 0, this.spr_u00AC_, 0, this.spr_u00AC_.length);
      this.spr_u2018_ = sprsel.spr_u2018_;
      System.arraycopy(sprsel.spr_u2030_, 0, this.spr_u2030_, 0, this.spr_u2030_.length);
      System.arraycopy(sprsel.spr_u00AE_, 0, this.spr_u00AE_, 0, this.spr_u00AE_.length);
      System.arraycopy(sprsel.spr_u2019_, 0, this.spr_u2019_, 0, this.spr_u2019_.length);
      System.arraycopy(sprsel.spr_u2020_, 0, this.spr_u2020_, 0, this.spr_u2020_.length);
      System.arraycopy(sprsel.spr_u2021_, 0, this.spr_u2021_, 0, this.spr_u2021_.length);
      System.arraycopy(sprsel.spr_u2042_, 0, this.spr_u2042_, 0, this.spr_u2042_.length);
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      this.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
      sprpxe.spr_u2156__u201D_/* $VF was: spr⅖” */(this.spr_u00AE_, abyte, i);
      this.spr_u2504_/* $VF was: spr┄ */();
      return this.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
   }

   public sprsel(spriil spriil) {
      super();
      int k = 1;
      long[] along5 = new long[11];
      boolean flag7 = true;
      this.spr_u203B_ = along5;
      byte[] abyte = new byte[64];
      boolean flag5 = true;
      this.spr_u00AC_ = abyte;
      this.spr_u2018_ = 0;
      short[] ashort = new short[32];
      boolean flag6 = true;
      this.spr_u2030_ = ashort;
      long[] along4 = new long[8];
      boolean flag4 = true;
      this.spr_u00AE_ = along4;
      long[] along3 = new long[8];
      boolean flag3 = true;
      this.spr_u2019_ = along3;
      long[] along2 = new long[8];
      boolean flag2 = true;
      this.spr_u2020_ = along2;
      long[] along1 = new long[8];
      boolean flag1 = true;
      this.spr_u2021_ = along1;
      long[] along = new long[8];
      boolean flag = true;
      this.spr_u2042_ = along;
      this.spr_u203B_[0] = 0L;

      for (int i = 1; k <= 10; k = i) {
         int j = 8 * (i - 1);
         int l = i;
         long i1 = spr_u2013_[j] & -72057594037927936L
            ^ spr_u2023_[j + 1] & 71776119061217280L
            ^ spr_u203C_[j + 2] & 280375465082880L
            ^ spr_u2122_[j + 3] & 1095216660480L
            ^ spr_uFE3B_[j + 4] & 4278190080L
            ^ spr_u2026_[j + 5] & 16711680L
            ^ spr_u201D_[j + 6] & 65280L
            ^ spr_u00A7_[j + 7] & 255L;
         i++;
         this.spr_u203B_[l] = i1;
      }

      this.spr_u2031_ = spriil;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprhel.spr_u2546__u2449_/* $VF was: spr╆⑉ */(this, this.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */(), spriil));
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprkop.spr_u2156__u201C_/* $VF was: spr⅖“ */("{:E @\"C=@");
   }

   @Override
   public sprhx spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprsel(this);
   }

   public sprsel() {
      this(spriil.spr_u2020_);
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      for (int k = j; k > 0; k = --j) {
         this.spr_u244A_/* $VF was: spr⑊ */(abyte[i++]);
      }
   }

   private static long spr_u2533__u06E9_(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7) {
      return (long)arg0 << 56 ^ (long)arg1 << 48 ^ (long)arg2 << 40 ^ (long)arg3 << 32 ^ (long)arg4 << 24 ^ (long)arg5 << 16 ^ (long)arg6 << 8 ^ (long)arg7;
   }

   private static int spr_u233B__u244A_(int arg0) {
      return arg0 << 1 ^ -(arg0 >>> 7) & 285;
   }


private /* synthetic */ void spr_u244A__u21A1_() {
        int n;
        int n2 = 0;
        int n3 = n = this.spr_u2030_.length - 1;
        while (n3 >= 0) {
            sprsel sprsel2 = this;
            int n4 = (sprsel2.spr_u2030_[n] & 0xFF) + spr_u00B6_[n] + n2;
            n2 = n4 >>> 8;
            sprsel2.spr_u2030_[n--] = (short)(n4 & 0xFF);
            n3 = n;
        }
    }

private /* synthetic */ void spr_u2547__uFE34_() {
        sprsel sprsel2 = this;
        byte[] byArray = sprsel2.spr_u25D1__u06E9_();
        sprsel sprsel3 = this;
        byte[] byArray2 = sprsel2.spr_u00AC_;
        int n = sprsel3.spr_u2018_++;
        byArray2[n] = (byte)(byArray2[n] | 0x80);
        if (sprsel3.spr_u2018_ == this.spr_u00AC_.length) {
            sprsel sprsel4 = this;
            sprsel4.spr_u2579__u06E9_(sprsel4.spr_u00AC_, 0);
        }
        if (this.spr_u2018_ > 32) {
            sprsel sprsel5 = this;
            while (sprsel5.spr_u2018_ != 0) {
                sprsel sprsel6 = this;
                sprsel5 = sprsel6;
                sprsel6.spr_u244A_((byte)0);
            }
        }
        sprsel sprsel7 = this;
        while (sprsel7.spr_u2018_ <= 32) {
            sprsel sprsel8 = this;
            sprsel7 = sprsel8;
            sprsel8.spr_u244A_((byte)0);
        }
        System.arraycopy(byArray, 0, this.spr_u00AC_, 32, byArray.length);
        sprsel sprsel9 = this;
        sprsel9.spr_u2579__u06E9_(sprsel9.spr_u00AC_, 0);
    }

private /* synthetic */ void spr_u2579__u06E9_(byte[] byArray, int n) {
        sprsel sprsel2 = this;
        sprpxe.spr_u21A0__u201D_(this.spr_u00AC_, 0, this.spr_u2021_);
        sprsel2.spr_u2588__uFE3C_();
        sprsel2.spr_u2018_ = 0;
        sproze.spr_u21C7__u2021_(sprsel2.spr_u00AC_, (byte)0);
    }


private /* synthetic */ byte[] spr_u25D1__u06E9_() {
        int n;
        byte[] byArray = new byte[32];
        int n2 = n = 0;
        while (n2 < byArray.length) {
            int n3 = n++;
            byArray[n3] = (byte)(this.spr_u2030_[n3] & 0xFF);
            n2 = n;
        }
        return byArray;
    }
}
