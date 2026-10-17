package com.spire.presentation.packages;


import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprhel;
import com.spire.presentation.packages.sprhx;
import com.spire.presentation.packages.spriil;
import com.spire.presentation.packages.sprpl;
import com.spire.presentation.packages.spruuy;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprybl;
public class sprpbl implements sprpl, sprhx {
   private int spr_u2019_;
   private int spr_u00B6_;
   private final spriil spr_u201C_;
   private static final byte[] spr_u2018_;
   private int spr_u2020_;
   private byte[] spr_u2026_;
   private static final int spr_u203C_ = 16;
   private byte[] spr_u201D_;
   private byte[] spr_u2031_;

   public sprpbl(sprpbl sprpbl) {
      byte[] abyte2 = new byte[48];
      boolean flag2 = true;
      this.spr_u201D_ = abyte2;
      byte[] abyte1 = new byte[16];
      boolean flag1 = true;
      this.spr_u2026_ = abyte1;
      byte[] abyte = new byte[16];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u201C_ = sprpbl.spr_u201C_;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprhel.spr_u2546__u2449_/* $VF was: spr╆⑉ */(this, 64, this.spr_u201C_));
      this.spr_u252D__u244A_/* $VF was: spr┭⑊ */(sprpbl);
   }

   public sprpbl(spriil spriil) {
      byte[] abyte2 = new byte[48];
      boolean flag2 = true;
      this.spr_u201D_ = abyte2;
      byte[] abyte1 = new byte[16];
      boolean flag1 = true;
      this.spr_u2026_ = abyte1;
      byte[] abyte = new byte[16];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u201C_ = spriil;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprhel.spr_u2546__u2449_/* $VF was: spr╆⑉ */(this, 64, spriil));
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   public void spr_u2506__u21A1_/* $VF was: spr┆↡ */(byte[] abyte) {
      int i;
      for (int j1 = i = 0; j1 < 16; j1 = i) {
         this.spr_u201D_[i + 16] = abyte[i];
         int k1 = i + 32;
         byte b1 = (byte)(abyte[i] ^ this.spr_u201D_[i]);
         i++;
         this.spr_u201D_[k1] = b1;
      }

      i = 0;

      int j;
      for (int l = j = 0; l < 18; l = j) {
         int k;
         for (int i1 = k = 0; i1 < 48; i1 = k) {
            byte b0 = this.spr_u201D_[k] = (byte)(this.spr_u201D_[k] ^ spr_u2018_[i]);
            k++;
            i = b0 & 255;
         }

         l = i + j;
         j++;
         i = l % 256;
      }
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      byte b0 = (byte)(this.spr_u2026_.length - this.spr_u2020_);

      int j;
      for (int k = j = this.spr_u2020_; k < this.spr_u2026_.length; k = j) {
         this.spr_u2026_[j++] = b0;
      }

      this.spr_u2529__u06E9_/* $VF was: spr┩۩ */(this.spr_u2026_);
      this.spr_u2506__u21A1_/* $VF was: spr┆↡ */(this.spr_u2026_);
      this.spr_u2506__u21A1_/* $VF was: spr┆↡ */(this.spr_u2031_);
      System.arraycopy(this.spr_u201D_, this.spr_u00B6_, abyte, i, 16);
      this.spr_u2504_/* $VF was: spr┄ */();
      return 16;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return spruuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("?!@");
   }

   static {
      byte[] abyte = new byte[256];
      boolean flag = true;
      abyte[0] = 41;
      abyte[1] = 46;
      abyte[2] = 67;
      abyte[3] = -55;
      abyte[4] = -94;
      abyte[5] = -40;
      abyte[6] = 124;
      abyte[7] = 1;
      abyte[8] = 61;
      abyte[9] = 54;
      abyte[10] = 84;
      abyte[11] = -95;
      abyte[12] = -20;
      abyte[13] = -16;
      abyte[14] = 6;
      abyte[15] = 19;
      abyte[16] = 98;
      abyte[17] = -89;
      abyte[18] = 5;
      abyte[19] = -13;
      abyte[20] = -64;
      abyte[21] = -57;
      abyte[22] = 115;
      abyte[23] = -116;
      abyte[24] = -104;
      abyte[25] = -109;
      abyte[26] = 43;
      abyte[27] = -39;
      abyte[28] = -68;
      abyte[29] = 76;
      abyte[30] = -126;
      abyte[31] = -54;
      abyte[32] = 30;
      abyte[33] = -101;
      abyte[34] = 87;
      abyte[35] = 60;
      abyte[36] = -3;
      abyte[37] = -44;
      abyte[38] = -32;
      abyte[39] = 22;
      abyte[40] = 103;
      abyte[41] = 66;
      abyte[42] = 111;
      abyte[43] = 24;
      abyte[44] = -118;
      abyte[45] = 23;
      abyte[46] = -27;
      abyte[47] = 18;
      abyte[48] = -66;
      abyte[49] = 78;
      abyte[50] = -60;
      abyte[51] = -42;
      abyte[52] = -38;
      abyte[53] = -98;
      abyte[54] = -34;
      abyte[55] = 73;
      abyte[56] = -96;
      abyte[57] = -5;
      abyte[58] = -11;
      abyte[59] = -114;
      abyte[60] = -69;
      abyte[61] = 47;
      abyte[62] = -18;
      abyte[63] = 122;
      abyte[64] = -87;
      abyte[65] = 104;
      abyte[66] = 121;
      abyte[67] = -111;
      abyte[68] = 21;
      abyte[69] = -78;
      abyte[70] = 7;
      abyte[71] = 63;
      abyte[72] = -108;
      abyte[73] = -62;
      abyte[74] = 16;
      abyte[75] = -119;
      abyte[76] = 11;
      abyte[77] = 34;
      abyte[78] = 95;
      abyte[79] = 33;
      abyte[80] = -128;
      abyte[81] = 127;
      abyte[82] = 93;
      abyte[83] = -102;
      abyte[84] = 90;
      abyte[85] = -112;
      abyte[86] = 50;
      abyte[87] = 39;
      abyte[88] = 53;
      abyte[89] = 62;
      abyte[90] = -52;
      abyte[91] = -25;
      abyte[92] = -65;
      abyte[93] = -9;
      abyte[94] = -105;
      abyte[95] = 3;
      abyte[96] = -1;
      abyte[97] = 25;
      abyte[98] = 48;
      abyte[99] = -77;
      abyte[100] = 72;
      abyte[101] = -91;
      abyte[102] = -75;
      abyte[103] = -47;
      abyte[104] = -41;
      abyte[105] = 94;
      abyte[106] = -110;
      abyte[107] = 42;
      abyte[108] = -84;
      abyte[109] = 86;
      abyte[110] = -86;
      abyte[111] = -58;
      abyte[112] = 79;
      abyte[113] = -72;
      abyte[114] = 56;
      abyte[115] = -46;
      abyte[116] = -106;
      abyte[117] = -92;
      abyte[118] = 125;
      abyte[119] = -74;
      abyte[120] = 118;
      abyte[121] = -4;
      abyte[122] = 107;
      abyte[123] = -30;
      abyte[124] = -100;
      abyte[125] = 116;
      abyte[126] = 4;
      abyte[127] = -15;
      abyte[128] = 69;
      abyte[129] = -99;
      abyte[130] = 112;
      abyte[131] = 89;
      abyte[132] = 100;
      abyte[133] = 113;
      abyte[134] = -121;
      abyte[135] = 32;
      abyte[136] = -122;
      abyte[137] = 91;
      abyte[138] = -49;
      abyte[139] = 101;
      abyte[140] = -26;
      abyte[141] = 45;
      abyte[142] = -88;
      abyte[143] = 2;
      abyte[144] = 27;
      abyte[145] = 96;
      abyte[146] = 37;
      abyte[147] = -83;
      abyte[148] = -82;
      abyte[149] = -80;
      abyte[150] = -71;
      abyte[151] = -10;
      abyte[152] = 28;
      abyte[153] = 70;
      abyte[154] = 97;
      abyte[155] = 105;
      abyte[156] = 52;
      abyte[157] = 64;
      abyte[158] = 126;
      abyte[159] = 15;
      abyte[160] = 85;
      abyte[161] = 71;
      abyte[162] = -93;
      abyte[163] = 35;
      abyte[164] = -35;
      abyte[165] = 81;
      abyte[166] = -81;
      abyte[167] = 58;
      abyte[168] = -61;
      abyte[169] = 92;
      abyte[170] = -7;
      abyte[171] = -50;
      abyte[172] = -70;
      abyte[173] = -59;
      abyte[174] = -22;
      abyte[175] = 38;
      abyte[176] = 44;
      abyte[177] = 83;
      abyte[178] = 13;
      abyte[179] = 110;
      abyte[180] = -123;
      abyte[181] = 40;
      abyte[182] = -124;
      abyte[183] = 9;
      abyte[184] = -45;
      abyte[185] = -33;
      abyte[186] = -51;
      abyte[187] = -12;
      abyte[188] = 65;
      abyte[189] = -127;
      abyte[190] = 77;
      abyte[191] = 82;
      abyte[192] = 106;
      abyte[193] = -36;
      abyte[194] = 55;
      abyte[195] = -56;
      abyte[196] = 108;
      abyte[197] = -63;
      abyte[198] = -85;
      abyte[199] = -6;
      abyte[200] = 36;
      abyte[201] = -31;
      abyte[202] = 123;
      abyte[203] = 8;
      abyte[204] = 12;
      abyte[205] = -67;
      abyte[206] = -79;
      abyte[207] = 74;
      abyte[208] = 120;
      abyte[209] = -120;
      abyte[210] = -107;
      abyte[211] = -117;
      abyte[212] = -29;
      abyte[213] = 99;
      abyte[214] = -24;
      abyte[215] = 109;
      abyte[216] = -23;
      abyte[217] = -53;
      abyte[218] = -43;
      abyte[219] = -2;
      abyte[220] = 59;
      abyte[221] = 0;
      abyte[222] = 29;
      abyte[223] = 57;
      abyte[224] = -14;
      abyte[225] = -17;
      abyte[226] = -73;
      abyte[227] = 14;
      abyte[228] = 102;
      abyte[229] = 88;
      abyte[230] = -48;
      abyte[231] = -28;
      abyte[232] = -90;
      abyte[233] = 119;
      abyte[234] = 114;
      abyte[235] = -8;
      abyte[236] = -21;
      abyte[237] = 117;
      abyte[238] = 75;
      abyte[239] = 10;
      abyte[240] = 49;
      abyte[241] = 68;
      abyte[242] = 80;
      abyte[243] = -76;
      abyte[244] = -113;
      abyte[245] = -19;
      abyte[246] = 31;
      abyte[247] = 26;
      abyte[248] = -37;
      abyte[249] = -103;
      abyte[250] = -115;
      abyte[251] = 51;
      abyte[252] = -97;
      abyte[253] = 17;
      abyte[254] = -125;
      abyte[255] = 20;
      spr_u2018_ = abyte;
   }

   @Override
   public sprhx spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprpbl(this);
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2026_[this.spr_u2020_++] = (byte)i;
      if (this.spr_u2020_ == 16) {
         this.spr_u2529__u06E9_/* $VF was: spr┩۩ */(this.spr_u2026_);
         this.spr_u2506__u21A1_/* $VF was: spr┆↡ */(this.spr_u2026_);
         this.spr_u2020_ = 0;
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int i;
      for (int l = i = this.spr_u00B6_ = 0; l != this.spr_u201D_.length; l = i) {
         this.spr_u201D_[i++] = 0;
      }

      this.spr_u2020_ = 0;

      for (int j = i = 0; j != this.spr_u2026_.length; j = i) {
         this.spr_u2026_[i++] = 0;
      }

      this.spr_u2019_ = 0;

      for (int k = i = 0; k != this.spr_u2031_.length; k = i) {
         this.spr_u2031_[i++] = 0;
      }
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      sprpbl sprpbl = this;

      while (sprpbl.spr_u2020_ != 0 && j > 0) {
         sprpbl = this;
         this.spr_u244A_/* $VF was: spr⑊ */(abyte[i++]);
         j--;
      }

      for (int k = j; k >= 16; k = j) {
         System.arraycopy(abyte, i, this.spr_u2026_, 0, 16);
         j -= 16;
         this.spr_u2529__u06E9_/* $VF was: spr┩۩ */(this.spr_u2026_);
         this.spr_u2506__u21A1_/* $VF was: spr┆↡ */(this.spr_u2026_);
         i += 16;
      }

      for (int l = j; l > 0; l = --j) {
         this.spr_u244A_/* $VF was: spr⑊ */(abyte[i++]);
      }
   }

   public void spr_u2529__u06E9_/* $VF was: spr┩۩ */(byte[] abyte) {
      byte b0 = this.spr_u2031_[15];

      int i;
      for (int j = i = 0; j < 16; j = i) {
         this.spr_u2031_[i] = (byte)(this.spr_u2031_[i] ^ spr_u2018_[(abyte[i] ^ b0) & 0xFF]);
         b0 = this.spr_u2031_[i++];
      }
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return 16;
   }

   @Override
   public int spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */() {
      return 16;
   }

   public sprpbl() {
      this(spriil.spr_u2020_);
   }

   @Override
   public void spr_u224C__u00AC_/* $VF was: spr≌¬ */(sprhx sprhx) {
      sprpbl sprpbl = (sprpbl)sprhx;
      this.spr_u252D__u244A_/* $VF was: spr┭⑊ */(sprpbl);
   }

   private /* synthetic */ void spr_u252D__u244A_(sprpbl arg0) {
        System.arraycopy(arg0.spr_u201D_, 0, this.spr_u201D_, 0, arg0.spr_u201D_.length);
        sprpbl sprpbl2 = arg0;
        this.spr_u00B6_ = sprpbl2.spr_u00B6_;
        System.arraycopy(sprpbl2.spr_u2026_, 0, this.spr_u2026_, 0, arg0.spr_u2026_.length);
        sprpbl sprpbl3 = arg0;
        this.spr_u2020_ = sprpbl3.spr_u2020_;
        System.arraycopy(sprpbl3.spr_u2031_, 0, this.spr_u2031_, 0, arg0.spr_u2031_.length);
        this.spr_u2019_ = arg0.spr_u2019_;
    }
}
