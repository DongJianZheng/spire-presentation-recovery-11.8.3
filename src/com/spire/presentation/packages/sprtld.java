package com.spire.presentation.packages;


import com.spire.presentation.packages.spraiaa;
import com.spire.presentation.packages.spreid;
import com.spire.presentation.packages.spreym;
import com.spire.presentation.packages.sprff;
import com.spire.presentation.packages.sprjkd;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprt;
public final class sprtld implements sprff {
   private static final int spr_u2328_ = 9;
   private static final int spr_u232E_ = 0;
   private static final int spr_u222B_ = 1;
   private static final int spr_u21C6_ = 16;
   private int spr_u06E9_;
   private int[] spr_u233A_;
   private static final int spr_u222C_ = 40;
   private boolean spr_u2326_ = false;
   private int[] spr_u2243_;
   private static final int spr_u2327_ = 0;
   private static final int spr_u232B_ = 0;
   private static final int spr_u2339_ = 1;
   private static final int spr_u21A0_ = 1;
   private static final int spr_u233B_ = 256;
   private int[] spr_u224C_;
   private static final int spr_u232D_ = 0;
   private byte[] spr_u222E_;
   private static final int spr_u232C_ = 8;
   private static final int spr_u224B_ = 0;
   private static final int spr_uFE34_ = 0;
   private static final int spr_u2042_ = 0;
   private static final int spr_u2030_ = 33686018;
   private static final int spr_uFE3C_ = 16;
   private static final int spr_u2023_ = 333;
   private static final int spr_u2013_ = 1;
   private int[] spr_uFEFF__u2014_;
   private int[] spr_u00AC_;
   private static final int spr_uFE3B_ = 1;
   private static final int spr_u203B_ = 1;
   private static final int spr_u00A7_ = 1;
   private static final int spr_u2046_ = 1;
   private static final int spr_u2122_ = 1;
   private static final int spr_u2021_ = 90;
   private static final int spr_u2022_ = 361;
   private static final int spr_u00AE_ = 0;
   private static final int spr_u00A9_ = 180;
   private static final int spr_u2019_ = 16843009;
   private static final int spr_u00B6_ = 0;
   private static final int spr_u201C_ = 16;
   private int[] spr_u2018_;
   private static final int spr_u2020_ = 0;
   private static final int spr_u2026_ = 4;
   private static final byte[][] spr_u203C_;
   private static final int spr_u201D_ = 1;
   private static final int spr_u2031_ = 0;

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 16;
   }

   public sprtld() {
      int[] aint7 = new int[256];
      boolean flag3 = true;
      this.spr_u224C_ = aint7;
      int[] aint6 = new int[256];
      boolean flag2 = true;
      this.spr_u00AC_ = aint6;
      int[] aint5 = new int[256];
      boolean flag1 = true;
      this.spr_u233A_ = aint5;
      int[] aint4 = new int[256];
      boolean flag = true;
      this.spr_u2018_ = aint4;
      this.spr_u06E9_ = 0;
      this.spr_u222E_ = null;
      int[] aint3 = new int[2];
      int i1 = 1;
      int[] aint = aint3;
      aint3 = new int[2];
      i1 = 1;
      int[] aint1 = aint3;
      aint3 = new int[2];
      i1 = 1;
      int[] aint2 = aint3;

      int j;
      for (int k = j = 0; k < 256; k = j) {
         int i = spr_u203C_[0][j] & 255;
         aint[0] = i;
         aint1[0] = this.spr_u2518__uFE3C_/* $VF was: spr┘︼ */(i) & 0xFF;
         aint2[0] = this.spr_u322B__u20E1__uFE3C_/* $VF was: spr㈫⃡︼ */(i) & 0xFF;
         i = spr_u203C_[1][j] & 255;
         aint[1] = i;
         aint1[1] = this.spr_u2518__uFE3C_/* $VF was: spr┘︼ */(i) & 0xFF;
         aint2[1] = this.spr_u322B__u20E1__uFE3C_/* $VF was: spr㈫⃡︼ */(i) & 0xFF;
         this.spr_u224C_[j] = aint[1] | aint1[1] << 8 | aint2[1] << 16 | aint2[1] << 24;
         this.spr_u00AC_[j] = aint2[0] | aint2[0] << 8 | aint1[0] << 16 | aint[0] << 24;
         this.spr_u233A_[j] = aint1[1] | aint2[1] << 8 | aint[1] << 16 | aint2[1] << 24;
         int l = j;
         i1 = aint1[0] | aint[0] << 8 | aint2[0] << 16 | aint1[0] << 24;
         j++;
         this.spr_u2018_[l] = i1;
      }
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) {
      if (this.spr_u222E_ == null) {
         throw new IllegalStateException(spraiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011-*<,)-z+51z,4,.,;)36?!"));
      }

      if (i + 16 > abyte.length) {
         throw new sprjkd(spreym.spr_u2156__u201C_/* $VF was: spr⅖“ */("*g3|7)!|%o&{c},fcz+f1}"));
      }

      if (j + 16 > abyte1.length) {
         throw new spreid(spraiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("*/1*0.e80<#?7z15*z62*(1"));
      }

      if (this.spr_u2326_) {
         this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(abyte, i, abyte1, j);
      } else {
         this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(abyte, i, abyte1, j);
      }

      return 16;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      if (this.spr_u222E_ != null) {
         this.spr_u2501__u2022_/* $VF was: spr━• */(this.spr_u222E_);
      }
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      if (sprt instanceof sprnld) {
         this.spr_u2326_ = (boolean)i;
         this.spr_u222E_ = ((sprnld)sprt).spr_u2447_/* $VF was: spr⑇ */();
         this.spr_u06E9_ = this.spr_u222E_.length / 8;
         this.spr_u2501__u2022_/* $VF was: spr━• */(this.spr_u222E_);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, spreym.spr_u2156__u201C_/* $VF was: spr⅖“ */("`-\u007f\"e*mcy\"{\"d&}&{cy\"z0l')7fc]4f%`0ac`-`7)n)"))
               .append(sprt.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return spraiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011-*<,)-");
   }

   static {
      byte[][] abyte2 = new byte[2][];
      boolean flag = true;
      byte[] abyte = new byte[256];
      boolean flag1 = true;
      abyte[0] = -87;
      abyte[1] = 103;
      abyte[2] = -77;
      abyte[3] = -24;
      abyte[4] = 4;
      abyte[5] = -3;
      abyte[6] = -93;
      abyte[7] = 118;
      abyte[8] = -102;
      abyte[9] = -110;
      abyte[10] = -128;
      abyte[11] = 120;
      abyte[12] = -28;
      abyte[13] = -35;
      abyte[14] = -47;
      abyte[15] = 56;
      abyte[16] = 13;
      abyte[17] = -58;
      abyte[18] = 53;
      abyte[19] = -104;
      abyte[20] = 24;
      abyte[21] = -9;
      abyte[22] = -20;
      abyte[23] = 108;
      abyte[24] = 67;
      abyte[25] = 117;
      abyte[26] = 55;
      abyte[27] = 38;
      abyte[28] = -6;
      abyte[29] = 19;
      abyte[30] = -108;
      abyte[31] = 72;
      abyte[32] = -14;
      abyte[33] = -48;
      abyte[34] = -117;
      abyte[35] = 48;
      abyte[36] = -124;
      abyte[37] = 84;
      abyte[38] = -33;
      abyte[39] = 35;
      abyte[40] = 25;
      abyte[41] = 91;
      abyte[42] = 61;
      abyte[43] = 89;
      abyte[44] = -13;
      abyte[45] = -82;
      abyte[46] = -94;
      abyte[47] = -126;
      abyte[48] = 99;
      abyte[49] = 1;
      abyte[50] = -125;
      abyte[51] = 46;
      abyte[52] = -39;
      abyte[53] = 81;
      abyte[54] = -101;
      abyte[55] = 124;
      abyte[56] = -90;
      abyte[57] = -21;
      abyte[58] = -91;
      abyte[59] = -66;
      abyte[60] = 22;
      abyte[61] = 12;
      abyte[62] = -29;
      abyte[63] = 97;
      abyte[64] = -64;
      abyte[65] = -116;
      abyte[66] = 58;
      abyte[67] = -11;
      abyte[68] = 115;
      abyte[69] = 44;
      abyte[70] = 37;
      abyte[71] = 11;
      abyte[72] = -69;
      abyte[73] = 78;
      abyte[74] = -119;
      abyte[75] = 107;
      abyte[76] = 83;
      abyte[77] = 106;
      abyte[78] = -76;
      abyte[79] = -15;
      abyte[80] = -31;
      abyte[81] = -26;
      abyte[82] = -67;
      abyte[83] = 69;
      abyte[84] = -30;
      abyte[85] = -12;
      abyte[86] = -74;
      abyte[87] = 102;
      abyte[88] = -52;
      abyte[89] = -107;
      abyte[90] = 3;
      abyte[91] = 86;
      abyte[92] = -44;
      abyte[93] = 28;
      abyte[94] = 30;
      abyte[95] = -41;
      abyte[96] = -5;
      abyte[97] = -61;
      abyte[98] = -114;
      abyte[99] = -75;
      abyte[100] = -23;
      abyte[101] = -49;
      abyte[102] = -65;
      abyte[103] = -70;
      abyte[104] = -22;
      abyte[105] = 119;
      abyte[106] = 57;
      abyte[107] = -81;
      abyte[108] = 51;
      abyte[109] = -55;
      abyte[110] = 98;
      abyte[111] = 113;
      abyte[112] = -127;
      abyte[113] = 121;
      abyte[114] = 9;
      abyte[115] = -83;
      abyte[116] = 36;
      abyte[117] = -51;
      abyte[118] = -7;
      abyte[119] = -40;
      abyte[120] = -27;
      abyte[121] = -59;
      abyte[122] = -71;
      abyte[123] = 77;
      abyte[124] = 68;
      abyte[125] = 8;
      abyte[126] = -122;
      abyte[127] = -25;
      abyte[128] = -95;
      abyte[129] = 29;
      abyte[130] = -86;
      abyte[131] = -19;
      abyte[132] = 6;
      abyte[133] = 112;
      abyte[134] = -78;
      abyte[135] = -46;
      abyte[136] = 65;
      abyte[137] = 123;
      abyte[138] = -96;
      abyte[139] = 17;
      abyte[140] = 49;
      abyte[141] = -62;
      abyte[142] = 39;
      abyte[143] = -112;
      abyte[144] = 32;
      abyte[145] = -10;
      abyte[146] = 96;
      abyte[147] = -1;
      abyte[148] = -106;
      abyte[149] = 92;
      abyte[150] = -79;
      abyte[151] = -85;
      abyte[152] = -98;
      abyte[153] = -100;
      abyte[154] = 82;
      abyte[155] = 27;
      abyte[156] = 95;
      abyte[157] = -109;
      abyte[158] = 10;
      abyte[159] = -17;
      abyte[160] = -111;
      abyte[161] = -123;
      abyte[162] = 73;
      abyte[163] = -18;
      abyte[164] = 45;
      abyte[165] = 79;
      abyte[166] = -113;
      abyte[167] = 59;
      abyte[168] = 71;
      abyte[169] = -121;
      abyte[170] = 109;
      abyte[171] = 70;
      abyte[172] = -42;
      abyte[173] = 62;
      abyte[174] = 105;
      abyte[175] = 100;
      abyte[176] = 42;
      abyte[177] = -50;
      abyte[178] = -53;
      abyte[179] = 47;
      abyte[180] = -4;
      abyte[181] = -105;
      abyte[182] = 5;
      abyte[183] = 122;
      abyte[184] = -84;
      abyte[185] = 127;
      abyte[186] = -43;
      abyte[187] = 26;
      abyte[188] = 75;
      abyte[189] = 14;
      abyte[190] = -89;
      abyte[191] = 90;
      abyte[192] = 40;
      abyte[193] = 20;
      abyte[194] = 63;
      abyte[195] = 41;
      abyte[196] = -120;
      abyte[197] = 60;
      abyte[198] = 76;
      abyte[199] = 2;
      abyte[200] = -72;
      abyte[201] = -38;
      abyte[202] = -80;
      abyte[203] = 23;
      abyte[204] = 85;
      abyte[205] = 31;
      abyte[206] = -118;
      abyte[207] = 125;
      abyte[208] = 87;
      abyte[209] = -57;
      abyte[210] = -115;
      abyte[211] = 116;
      abyte[212] = -73;
      abyte[213] = -60;
      abyte[214] = -97;
      abyte[215] = 114;
      abyte[216] = 126;
      abyte[217] = 21;
      abyte[218] = 34;
      abyte[219] = 18;
      abyte[220] = 88;
      abyte[221] = 7;
      abyte[222] = -103;
      abyte[223] = 52;
      abyte[224] = 110;
      abyte[225] = 80;
      abyte[226] = -34;
      abyte[227] = 104;
      abyte[228] = 101;
      abyte[229] = -68;
      abyte[230] = -37;
      abyte[231] = -8;
      abyte[232] = -56;
      abyte[233] = -88;
      abyte[234] = 43;
      abyte[235] = 64;
      abyte[236] = -36;
      abyte[237] = -2;
      abyte[238] = 50;
      abyte[239] = -92;
      abyte[240] = -54;
      abyte[241] = 16;
      abyte[242] = 33;
      abyte[243] = -16;
      abyte[244] = -45;
      abyte[245] = 93;
      abyte[246] = 15;
      abyte[247] = 0;
      abyte[248] = 111;
      abyte[249] = -99;
      abyte[250] = 54;
      abyte[251] = 66;
      abyte[252] = 74;
      abyte[253] = 94;
      abyte[254] = -63;
      abyte[255] = -32;
      abyte2[0] = abyte;
      byte[] abyte1 = new byte[256];
      flag1 = true;
      abyte1[0] = 117;
      abyte1[1] = -13;
      abyte1[2] = -58;
      abyte1[3] = -12;
      abyte1[4] = -37;
      abyte1[5] = 123;
      abyte1[6] = -5;
      abyte1[7] = -56;
      abyte1[8] = 74;
      abyte1[9] = -45;
      abyte1[10] = -26;
      abyte1[11] = 107;
      abyte1[12] = 69;
      abyte1[13] = 125;
      abyte1[14] = -24;
      abyte1[15] = 75;
      abyte1[16] = -42;
      abyte1[17] = 50;
      abyte1[18] = -40;
      abyte1[19] = -3;
      abyte1[20] = 55;
      abyte1[21] = 113;
      abyte1[22] = -15;
      abyte1[23] = -31;
      abyte1[24] = 48;
      abyte1[25] = 15;
      abyte1[26] = -8;
      abyte1[27] = 27;
      abyte1[28] = -121;
      abyte1[29] = -6;
      abyte1[30] = 6;
      abyte1[31] = 63;
      abyte1[32] = 94;
      abyte1[33] = -70;
      abyte1[34] = -82;
      abyte1[35] = 91;
      abyte1[36] = -118;
      abyte1[37] = 0;
      abyte1[38] = -68;
      abyte1[39] = -99;
      abyte1[40] = 109;
      abyte1[41] = -63;
      abyte1[42] = -79;
      abyte1[43] = 14;
      abyte1[44] = -128;
      abyte1[45] = 93;
      abyte1[46] = -46;
      abyte1[47] = -43;
      abyte1[48] = -96;
      abyte1[49] = -124;
      abyte1[50] = 7;
      abyte1[51] = 20;
      abyte1[52] = -75;
      abyte1[53] = -112;
      abyte1[54] = 44;
      abyte1[55] = -93;
      abyte1[56] = -78;
      abyte1[57] = 115;
      abyte1[58] = 76;
      abyte1[59] = 84;
      abyte1[60] = -110;
      abyte1[61] = 116;
      abyte1[62] = 54;
      abyte1[63] = 81;
      abyte1[64] = 56;
      abyte1[65] = -80;
      abyte1[66] = -67;
      abyte1[67] = 90;
      abyte1[68] = -4;
      abyte1[69] = 96;
      abyte1[70] = 98;
      abyte1[71] = -106;
      abyte1[72] = 108;
      abyte1[73] = 66;
      abyte1[74] = -9;
      abyte1[75] = 16;
      abyte1[76] = 124;
      abyte1[77] = 40;
      abyte1[78] = 39;
      abyte1[79] = -116;
      abyte1[80] = 19;
      abyte1[81] = -107;
      abyte1[82] = -100;
      abyte1[83] = -57;
      abyte1[84] = 36;
      abyte1[85] = 70;
      abyte1[86] = 59;
      abyte1[87] = 112;
      abyte1[88] = -54;
      abyte1[89] = -29;
      abyte1[90] = -123;
      abyte1[91] = -53;
      abyte1[92] = 17;
      abyte1[93] = -48;
      abyte1[94] = -109;
      abyte1[95] = -72;
      abyte1[96] = -90;
      abyte1[97] = -125;
      abyte1[98] = 32;
      abyte1[99] = -1;
      abyte1[100] = -97;
      abyte1[101] = 119;
      abyte1[102] = -61;
      abyte1[103] = -52;
      abyte1[104] = 3;
      abyte1[105] = 111;
      abyte1[106] = 8;
      abyte1[107] = -65;
      abyte1[108] = 64;
      abyte1[109] = -25;
      abyte1[110] = 43;
      abyte1[111] = -30;
      abyte1[112] = 121;
      abyte1[113] = 12;
      abyte1[114] = -86;
      abyte1[115] = -126;
      abyte1[116] = 65;
      abyte1[117] = 58;
      abyte1[118] = -22;
      abyte1[119] = -71;
      abyte1[120] = -28;
      abyte1[121] = -102;
      abyte1[122] = -92;
      abyte1[123] = -105;
      abyte1[124] = 126;
      abyte1[125] = -38;
      abyte1[126] = 122;
      abyte1[127] = 23;
      abyte1[128] = 102;
      abyte1[129] = -108;
      abyte1[130] = -95;
      abyte1[131] = 29;
      abyte1[132] = 61;
      abyte1[133] = -16;
      abyte1[134] = -34;
      abyte1[135] = -77;
      abyte1[136] = 11;
      abyte1[137] = 114;
      abyte1[138] = -89;
      abyte1[139] = 28;
      abyte1[140] = -17;
      abyte1[141] = -47;
      abyte1[142] = 83;
      abyte1[143] = 62;
      abyte1[144] = -113;
      abyte1[145] = 51;
      abyte1[146] = 38;
      abyte1[147] = 95;
      abyte1[148] = -20;
      abyte1[149] = 118;
      abyte1[150] = 42;
      abyte1[151] = 73;
      abyte1[152] = -127;
      abyte1[153] = -120;
      abyte1[154] = -18;
      abyte1[155] = 33;
      abyte1[156] = -60;
      abyte1[157] = 26;
      abyte1[158] = -21;
      abyte1[159] = -39;
      abyte1[160] = -59;
      abyte1[161] = 57;
      abyte1[162] = -103;
      abyte1[163] = -51;
      abyte1[164] = -83;
      abyte1[165] = 49;
      abyte1[166] = -117;
      abyte1[167] = 1;
      abyte1[168] = 24;
      abyte1[169] = 35;
      abyte1[170] = -35;
      abyte1[171] = 31;
      abyte1[172] = 78;
      abyte1[173] = 45;
      abyte1[174] = -7;
      abyte1[175] = 72;
      abyte1[176] = 79;
      abyte1[177] = -14;
      abyte1[178] = 101;
      abyte1[179] = -114;
      abyte1[180] = 120;
      abyte1[181] = 92;
      abyte1[182] = 88;
      abyte1[183] = 25;
      abyte1[184] = -115;
      abyte1[185] = -27;
      abyte1[186] = -104;
      abyte1[187] = 87;
      abyte1[188] = 103;
      abyte1[189] = 127;
      abyte1[190] = 5;
      abyte1[191] = 100;
      abyte1[192] = -81;
      abyte1[193] = 99;
      abyte1[194] = -74;
      abyte1[195] = -2;
      abyte1[196] = -11;
      abyte1[197] = -73;
      abyte1[198] = 60;
      abyte1[199] = -91;
      abyte1[200] = -50;
      abyte1[201] = -23;
      abyte1[202] = 104;
      abyte1[203] = 68;
      abyte1[204] = -32;
      abyte1[205] = 77;
      abyte1[206] = 67;
      abyte1[207] = 105;
      abyte1[208] = 41;
      abyte1[209] = 46;
      abyte1[210] = -84;
      abyte1[211] = 21;
      abyte1[212] = 89;
      abyte1[213] = -88;
      abyte1[214] = 10;
      abyte1[215] = -98;
      abyte1[216] = 110;
      abyte1[217] = 71;
      abyte1[218] = -33;
      abyte1[219] = 52;
      abyte1[220] = 53;
      abyte1[221] = 106;
      abyte1[222] = -49;
      abyte1[223] = -36;
      abyte1[224] = 34;
      abyte1[225] = -55;
      abyte1[226] = -64;
      abyte1[227] = -101;
      abyte1[228] = -119;
      abyte1[229] = -44;
      abyte1[230] = -19;
      abyte1[231] = -85;
      abyte1[232] = 18;
      abyte1[233] = -94;
      abyte1[234] = 13;
      abyte1[235] = 82;
      abyte1[236] = -69;
      abyte1[237] = 2;
      abyte1[238] = 47;
      abyte1[239] = -87;
      abyte1[240] = -41;
      abyte1[241] = 97;
      abyte1[242] = 30;
      abyte1[243] = -76;
      abyte1[244] = 80;
      abyte1[245] = 4;
      abyte1[246] = -10;
      abyte1[247] = -62;
      abyte1[248] = 22;
      abyte1[249] = 37;
      abyte1[250] = -122;
      abyte1[251] = 86;
      abyte1[252] = 85;
      abyte1[253] = 9;
      abyte1[254] = -66;
      abyte1[255] = -111;
      abyte2[1] = abyte1;
      spr_u203C_ = abyte2;
   }


       private /* synthetic */ void spr_u2501__u2022_(byte[] arg0) {
           int n;
           int n2;
           int n3;
           int n4;
           int[] nArray = new int[4];
           int[] nArray2 = new int[4];
           int[] nArray3 = new int[4];
           this.spr_u2243_ = new int[40];
           if (this.spr_u06E9_ < 1) {
               throw new IllegalArgumentException(spreym.spr_u2156__u201C_("\bl:)0`9lce&z0)7a\"gc?w)!`7z"));
           }
           if (this.spr_u06E9_ > 4) {
               throw new IllegalArgumentException(spraiaa.spr_u2156__u201C_("\u000e?<z63??e6$(\"?7z12$4ehple8,.6"));
           }
           int n5 = n4 = 0;
           while (n5 < this.spr_u06E9_) {
               n3 = n4 * 8;
               int n6 = n4;
               nArray[n6] = this.spr_u00AC__uFE3C_(arg0, n3);
               sprtld sprtld2 = this;
               nArray2[n6] = sprtld2.spr_u00AC__uFE3C_(arg0, n3 + 4);
               int n7 = sprtld2.spr_u06E9_ - 1 - n4;
               int n8 = this.spr_u222B__uFE3C_(nArray[n4], nArray2[n4]);
               nArray3[n7] = n8;
               n5 = ++n4;
           }
           int n9 = n2 = 0;
           while (n9 < 20) {
               n4 = n2 * 0x2020202;
               sprtld sprtld3 = this;
               n3 = sprtld3.spr_u250A__uFE3C_(n4, nArray);
               int n10 = sprtld3.spr_u250A__uFE3C_(n4 + 0x1010101, nArray2);
               n10 = n10 << 8 | n10 >>> 24;
               sprtld3.spr_u2243_[n2 * 2] = n3 += n10;
               int n11 = n2 * 2 + 1;
               sprtld3.spr_u2243_[n11] = (n3 += n10) << 9 | n3 >>> 23;
               n9 = ++n2;
           }
           n2 = nArray3[0];
           int n12 = nArray3[1];
           int n13 = nArray3[2];
           int n14 = nArray3[3];
           this.spr_uFEFF__u2014_ = new int[1024];
           int n15 = n = 0;
           while (n15 < 256) {
               int n16;
               int n17 = n16 = n;
               int n18 = n16;
               int n19 = n16;
               switch (this.spr_u06E9_ & 3) {
                   case 1: {
                       sprtld sprtld4 = this;
                       sprtld4.spr_uFEFF__u2014_[n * 2] = this.spr_u224C_[spr_u203C_[0][n19] & 0xFF ^ this.spr_u25A6__uFE3B_(n2)];
                       sprtld sprtld5 = this;
                       sprtld4.spr_uFEFF__u2014_[n * 2 + 1] = sprtld5.spr_u00AC_[spr_u203C_[0][n18] & 0xFF ^ this.spr_u2122__uFE3B_(n2)];
                       sprtld5.spr_uFEFF__u2014_[n * 2 + 512] = this.spr_u233A_[spr_u203C_[1][n17] & 0xFF ^ this.spr_u3028__uFE3B_(n2)];
                       sprtld4.spr_uFEFF__u2014_[n * 2 + 513] = this.spr_u2018_[spr_u203C_[1][n16] & 0xFF ^ this.spr_u3004__uFE3C_(n2)];
                       break;
                   }
                   case 0: {
                       n19 = spr_u203C_[1][n19] & 0xFF ^ this.spr_u25A6__uFE3B_(n14);
                       n18 = spr_u203C_[0][n18] & 0xFF ^ this.spr_u2122__uFE3B_(n14);
                       n17 = spr_u203C_[0][n17] & 0xFF ^ this.spr_u3028__uFE3B_(n14);
                       n16 = spr_u203C_[1][n16] & 0xFF ^ this.spr_u3004__uFE3C_(n14);
                   }
                   case 3: {
                       n19 = spr_u203C_[1][n19] & 0xFF ^ this.spr_u25A6__uFE3B_(n13);
                       n18 = spr_u203C_[1][n18] & 0xFF ^ this.spr_u2122__uFE3B_(n13);
                       n17 = spr_u203C_[0][n17] & 0xFF ^ this.spr_u3028__uFE3B_(n13);
                       n16 = spr_u203C_[0][n16] & 0xFF ^ this.spr_u3004__uFE3C_(n13);
                   }
                   case 2: {
                       sprtld sprtld6 = this;
                       sprtld6.spr_uFEFF__u2014_[n * 2] = this.spr_u224C_[spr_u203C_[0][spr_u203C_[0][n19] & 0xFF ^ this.spr_u25A6__uFE3B_(n12)] & 0xFF ^ this.spr_u25A6__uFE3B_(n2)];
                       sprtld sprtld7 = this;
                       sprtld6.spr_uFEFF__u2014_[n * 2 + 1] = sprtld7.spr_u00AC_[spr_u203C_[0][spr_u203C_[1][n18] & 0xFF ^ this.spr_u2122__uFE3B_(n12)] & 0xFF ^ this.spr_u2122__uFE3B_(n2)];
                       sprtld7.spr_uFEFF__u2014_[n * 2 + 512] = this.spr_u233A_[spr_u203C_[1][spr_u203C_[0][n17] & 0xFF ^ this.spr_u3028__uFE3B_(n12)] & 0xFF ^ this.spr_u3028__uFE3B_(n2)];
                       sprtld6.spr_uFEFF__u2014_[n * 2 + 513] = this.spr_u2018_[spr_u203C_[1][spr_u203C_[1][n16] & 0xFF ^ this.spr_u3004__uFE3C_(n12)] & 0xFF ^ this.spr_u3004__uFE3C_(n2)];
                       break;
                   }
               }
               n15 = ++n;
           }
           return;
       }

   
       private /* synthetic */ int spr_u00AC__uFE3C_(byte[] arg0, int arg1) {
           return arg0[arg1] & 0xFF | (arg0[arg1 + 1] & 0xFF) << 8 | (arg0[arg1 + 2] & 0xFF) << 16 | (arg0[arg1 + 3] & 0xFF) << 24;
       }

       private /* synthetic */ void spr_u2103__uFE3C_(byte[] byArray, int n, byte[] byArray2, int n2) {
           int n3;
           sprtld sprtld2 = this;
           int n4 = this.spr_u00AC__uFE3C_(byArray, n) ^ sprtld2.spr_u2243_[4];
           sprtld sprtld3 = this;
           int n5 = sprtld2.spr_u00AC__uFE3C_(byArray, n + 4) ^ sprtld3.spr_u2243_[5];
           sprtld sprtld4 = this;
           int n6 = sprtld3.spr_u00AC__uFE3C_(byArray, n + 8) ^ sprtld4.spr_u2243_[6];
           int n7 = sprtld4.spr_u00AC__uFE3C_(byArray, (int)(n + 12)) ^ this.spr_u2243_[7];
           int n8 = 39;
           int n9 = n3 = 0;
           while (n9 < 16) {
               sprtld sprtld5 = this;
               int n10 = sprtld5.spr_u2526__uFE3C_(n4);
               int n11 = sprtld5.spr_u322D__u20DF__uFE3C_(n5);
               sprtld sprtld6 = this;
               int n12 = n7 ^ n10 + 2 * n11 + sprtld6.spr_u2243_[n8];
               n7 = n12;
               int n13 = (n6 << 1 | n6 >>> 31) ^ n10 + n11 + this.spr_u2243_[--n8];
               n6 = n13;
               n7 = n7 >>> 1 | n7 << 31;
               n10 = sprtld6.spr_u2526__uFE3C_(n6);
               n11 = sprtld5.spr_u322D__u20DF__uFE3C_(n7);
               int n14 = n5 ^ n10 + 2 * n11 + this.spr_u2243_[--n8];
               n5 = n14;
               int n15 = (n4 << 1 | n4 >>> 31) ^ n10 + n11 + this.spr_u2243_[--n8];
               --n8;
               n4 = n15;
               n5 = n5 >>> 1 | n5 << 31;
               n9 = n3 += 2;
           }
           sprtld sprtld7 = this;
           sprtld7.spr_u2591__uFE3C_(n6 ^ sprtld7.spr_u2243_[0], (byte[])byArray2, (int)n2);
           sprtld sprtld8 = this;
           sprtld8.spr_u2591__uFE3C_(n7 ^ sprtld8.spr_u2243_[1], (byte[])byArray2, (int)(n2 + 4));
           sprtld sprtld9 = this;
           sprtld9.spr_u2591__uFE3C_(n4 ^ sprtld9.spr_u2243_[2], (byte[])byArray2, (int)(n2 + 8));
           this.spr_u2591__uFE3C_(n5 ^ this.spr_u2243_[3], (byte[])byArray2, (int)(n2 + 12));
       }

   
       private /* synthetic */ int spr_u2122__uFE3B_(int arg0) {
           return arg0 >>> 8 & 0xFF;
       }

   
       private /* synthetic */ int spr_u222B__uFE3C_(int arg0, int arg1) {
           int n;
           int n2 = arg1;
           int n3 = n = 0;
           while (n3 < 4) {
               n2 = this.spr_u201D__uFE3C_(n2);
               n3 = ++n;
           }
           n2 ^= arg0;
           int n4 = n = 0;
           while (n4 < 4) {
               n2 = this.spr_u201D__uFE3C_(n2);
               n4 = ++n;
           }
           return n2;
       }

       private /* synthetic */ void spr_u2501__uFE3C_(byte[] byArray, int n, byte[] byArray2, int n2) {
           int n3;
           sprtld sprtld2 = this;
           int n4 = this.spr_u00AC__uFE3C_(byArray, n) ^ sprtld2.spr_u2243_[0];
           sprtld sprtld3 = this;
           int n5 = sprtld2.spr_u00AC__uFE3C_(byArray, n + 4) ^ sprtld3.spr_u2243_[1];
           sprtld sprtld4 = this;
           int n6 = sprtld3.spr_u00AC__uFE3C_(byArray, n + 8) ^ sprtld4.spr_u2243_[2];
           int n7 = sprtld4.spr_u00AC__uFE3C_(byArray, (int)(n + 12)) ^ this.spr_u2243_[3];
           int n8 = 8;
           int n9 = n3 = 0;
           while (n9 < 16) {
               sprtld sprtld5 = this;
               int n10 = sprtld5.spr_u2526__uFE3C_(n4);
               int n11 = sprtld5.spr_u322D__u20DF__uFE3C_(n5);
               sprtld sprtld6 = this;
               int n12 = n6 ^ n10 + n11 + sprtld6.spr_u2243_[n8];
               n6 = n12;
               n6 = n12 >>> 1 | n6 << 31;
               int n13 = (n7 << 1 | n7 >>> 31) ^ n10 + 2 * n11 + this.spr_u2243_[++n8];
               n7 = n13;
               n10 = sprtld6.spr_u2526__uFE3C_(n6);
               n11 = sprtld5.spr_u322D__u20DF__uFE3C_(n7);
               int n14 = n4 ^ n10 + n11 + this.spr_u2243_[++n8];
               n4 = n14;
               n4 = n14 >>> 1 | n4 << 31;
               int n15 = (n5 << 1 | n5 >>> 31) ^ n10 + 2 * n11 + this.spr_u2243_[++n8];
               ++n8;
               n5 = n15;
               n9 = n3 += 2;
           }
           sprtld sprtld7 = this;
           sprtld7.spr_u2591__uFE3C_(n6 ^ sprtld7.spr_u2243_[4], (byte[])byArray2, (int)n2);
           sprtld sprtld8 = this;
           sprtld8.spr_u2591__uFE3C_(n7 ^ sprtld8.spr_u2243_[5], (byte[])byArray2, (int)(n2 + 4));
           sprtld sprtld9 = this;
           sprtld9.spr_u2591__uFE3C_(n4 ^ sprtld9.spr_u2243_[6], (byte[])byArray2, (int)(n2 + 8));
           this.spr_u2591__uFE3C_(n5 ^ this.spr_u2243_[7], (byte[])byArray2, (int)(n2 + 12));
       }

       private /* synthetic */ int spr_u250A__uFE3C_(int n, int[] nArray) {
           sprtld sprtld2 = this;
           sprtld sprtld3 = this;
           int n2 = sprtld3.spr_u25A6__uFE3B_((int)n);
           int n3 = sprtld3.spr_u2122__uFE3B_((int)n);
           int n4 = sprtld2.spr_u3028__uFE3B_((int)n);
           int n5 = sprtld2.spr_u3004__uFE3C_((int)n);
           int[] v2 = nArray;
           int var7_7 = v2[0];
           int var8_8 = v2[1];
           int var9_9 = v2[2];
           int n6 = nArray[3];
           int n7 = 0;
           switch (sprtld2.spr_u06E9_ & 3) {
               case 1: {
                   return this.spr_u224C_[spr_u203C_[0][n2] & 0xFF ^ this.spr_u25A6__uFE3B_((int)var7_7)] ^ this.spr_u00AC_[spr_u203C_[0][n3] & 0xFF ^ this.spr_u2122__uFE3B_((int)var7_7)] ^ this.spr_u233A_[spr_u203C_[1][n4] & 0xFF ^ this.spr_u3028__uFE3B_((int)var7_7)] ^ this.spr_u2018_[spr_u203C_[1][n5] & 0xFF ^ this.spr_u3004__uFE3C_((int)var7_7)];
               }
               case 0: {
                   n2 = spr_u203C_[1][n2] & 0xFF ^ this.spr_u25A6__uFE3B_(n6);
                   n3 = spr_u203C_[0][n3] & 0xFF ^ this.spr_u2122__uFE3B_(n6);
                   n4 = spr_u203C_[0][n4] & 0xFF ^ this.spr_u3028__uFE3B_(n6);
                   n5 = spr_u203C_[1][n5] & 0xFF ^ this.spr_u3004__uFE3C_(n6);
               }
               case 3: {
                   n2 = spr_u203C_[1][n2] & 0xFF ^ this.spr_u25A6__uFE3B_((int)var9_9);
                   n3 = spr_u203C_[1][n3] & 0xFF ^ this.spr_u2122__uFE3B_((int)var9_9);
                   n4 = spr_u203C_[0][n4] & 0xFF ^ this.spr_u3028__uFE3B_((int)var9_9);
                   n5 = spr_u203C_[0][n5] & 0xFF ^ this.spr_u3004__uFE3C_((int)var9_9);
               }
               case 2: {
                   return this.spr_u224C_[spr_u203C_[0][spr_u203C_[0][n2] & 0xFF ^ this.spr_u25A6__uFE3B_((int)var8_8)] & 0xFF ^ this.spr_u25A6__uFE3B_((int)var7_7)] ^ this.spr_u00AC_[spr_u203C_[0][spr_u203C_[1][n3] & 0xFF ^ this.spr_u2122__uFE3B_((int)var8_8)] & 0xFF ^ this.spr_u2122__uFE3B_((int)var7_7)] ^ this.spr_u233A_[spr_u203C_[1][spr_u203C_[0][n4] & 0xFF ^ this.spr_u3028__uFE3B_((int)var8_8)] & 0xFF ^ this.spr_u3028__uFE3B_((int)var7_7)] ^ this.spr_u2018_[spr_u203C_[1][spr_u203C_[1][n5] & 0xFF ^ this.spr_u3004__uFE3C_((int)var8_8)] & 0xFF ^ this.spr_u3004__uFE3C_((int)var7_7)];
               }
           }
           return n7;
       }

       private /* synthetic */ int spr_u2518__uFE3C_(int n) {
           int v0 = n;
           return v0 ^ this.spr_u2504__uFE3C_((int)v0);
       }

   
       private /* synthetic */ int spr_u25A6__uFE3B_(int arg0) {
           return arg0 & 0xFF;
       }

   
       private /* synthetic */ int spr_u3004__uFE3C_(int arg0) {
           return arg0 >>> 24 & 0xFF;
       }

   
       private /* synthetic */ int spr_u3028__uFE3B_(int arg0) {
           return arg0 >>> 16 & 0xFF;
       }

       private /* synthetic */ int spr_u322B__u20E1__uFE3C_(int n) {
           int v0 = n;
           return v0 ^ this.spr_u2446__uFE3C_((int)v0) ^ this.spr_u2504__uFE3C_((int)n);
       }

   
       private int spr_u201D__uFE3C_(int arg0) {
      int recoveredValue0 = (arg0 >>> 24);
      int recoveredValue1 = (recoveredValue0 & 255);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (recoveredValue1 << 1);
      int recoveredValue4 = (recoveredValue2 & 128);
      if (recoveredValue4 == 0) {
         int recoveredValue5 = (recoveredValue3 ^ 0);
         int recoveredValue6 = (recoveredValue5 & 255);
         int recoveredValue7 = recoveredValue6;
         int recoveredValue8 = (recoveredValue2 >>> 1);
         int recoveredValue9 = (recoveredValue2 & 1);
         if (recoveredValue9 == 0) {
            int recoveredValue10 = (recoveredValue8 ^ 0);
            int recoveredValue11 = (recoveredValue10 ^ recoveredValue7);
            int recoveredValue12 = recoveredValue11;
            int recoveredValue13 = (arg0 << 8);
            int recoveredValue14 = (recoveredValue12 << 24);
            int recoveredValue15 = (recoveredValue13 ^ recoveredValue14);
            int recoveredValue16 = (recoveredValue7 << 16);
            int recoveredValue17 = (recoveredValue15 ^ recoveredValue16);
            int recoveredValue18 = (recoveredValue12 << 8);
            int recoveredValue19 = (recoveredValue17 ^ recoveredValue18);
            int recoveredValue20 = (recoveredValue19 ^ recoveredValue2);
            return (int)(recoveredValue20);
         } else {
            int recoveredValue21 = (recoveredValue8 ^ 166);
            int recoveredValue22 = (recoveredValue21 ^ recoveredValue7);
            int recoveredValue23 = recoveredValue22;
            int recoveredValue24 = (arg0 << 8);
            int recoveredValue25 = (recoveredValue23 << 24);
            int recoveredValue26 = (recoveredValue24 ^ recoveredValue25);
            int recoveredValue27 = (recoveredValue7 << 16);
            int recoveredValue28 = (recoveredValue26 ^ recoveredValue27);
            int recoveredValue29 = (recoveredValue23 << 8);
            int recoveredValue30 = (recoveredValue28 ^ recoveredValue29);
            int recoveredValue31 = (recoveredValue30 ^ recoveredValue2);
            return (int)(recoveredValue31);
         }
      } else {
         int recoveredValue32 = (recoveredValue3 ^ 333);
         int recoveredValue33 = (recoveredValue32 & 255);
         int recoveredValue34 = recoveredValue33;
         int recoveredValue35 = (recoveredValue2 >>> 1);
         int recoveredValue36 = (recoveredValue2 & 1);
         if (recoveredValue36 == 0) {
            int recoveredValue37 = (recoveredValue35 ^ 0);
            int recoveredValue38 = (recoveredValue37 ^ recoveredValue34);
            int recoveredValue39 = recoveredValue38;
            int recoveredValue40 = (arg0 << 8);
            int recoveredValue41 = (recoveredValue39 << 24);
            int recoveredValue42 = (recoveredValue40 ^ recoveredValue41);
            int recoveredValue43 = (recoveredValue34 << 16);
            int recoveredValue44 = (recoveredValue42 ^ recoveredValue43);
            int recoveredValue45 = (recoveredValue39 << 8);
            int recoveredValue46 = (recoveredValue44 ^ recoveredValue45);
            int recoveredValue47 = (recoveredValue46 ^ recoveredValue2);
            return (int)(recoveredValue47);
         } else {
            int recoveredValue48 = (recoveredValue35 ^ 166);
            int recoveredValue49 = (recoveredValue48 ^ recoveredValue34);
            int recoveredValue50 = recoveredValue49;
            int recoveredValue51 = (arg0 << 8);
            int recoveredValue52 = (recoveredValue50 << 24);
            int recoveredValue53 = (recoveredValue51 ^ recoveredValue52);
            int recoveredValue54 = (recoveredValue34 << 16);
            int recoveredValue55 = (recoveredValue53 ^ recoveredValue54);
            int recoveredValue56 = (recoveredValue50 << 8);
            int recoveredValue57 = (recoveredValue55 ^ recoveredValue56);
            int recoveredValue58 = (recoveredValue57 ^ recoveredValue2);
            return (int)(recoveredValue58);
         }
      }
   }

   
       private /* synthetic */ int spr_u2446__uFE3C_(int arg0) {
           return arg0 >> 1 ^ ((arg0 & 1) != 0 ? 180 : 0);
       }

   
       private /* synthetic */ int spr_u2504__uFE3C_(int arg0) {
           return arg0 >> 2 ^ ((arg0 & 2) != 0 ? 180 : 0) ^ ((arg0 & 1) != 0 ? 90 : 0);
       }

   
       private /* synthetic */ int spr_u2526__uFE3C_(int arg0) {
           return this.spr_uFEFF__u2014_[0 + 2 * (arg0 & 0xFF)] ^ this.spr_uFEFF__u2014_[1 + 2 * (arg0 >>> 8 & 0xFF)] ^ this.spr_uFEFF__u2014_[512 + 2 * (arg0 >>> 16 & 0xFF)] ^ this.spr_uFEFF__u2014_[513 + 2 * (arg0 >>> 24 & 0xFF)];
       }

       private void spr_u2591__uFE3C_(int arg0, byte[] arg1, int arg2) {
      byte recoveredValue0 = (byte)(arg0);
      arg1[arg2] = recoveredValue0;
      int recoveredValue1 = (arg2 + 1);
      int recoveredValue2 = (arg0 >> 8);
      byte recoveredValue3 = (byte)(recoveredValue2);
      arg1[recoveredValue1] = recoveredValue3;
      int recoveredValue4 = (arg2 + 2);
      int recoveredValue5 = (arg0 >> 16);
      byte recoveredValue6 = (byte)(recoveredValue5);
      arg1[recoveredValue4] = recoveredValue6;
      int recoveredValue7 = (arg2 + 3);
      int recoveredValue8 = (arg0 >> 24);
      byte recoveredValue9 = (byte)(recoveredValue8);
      arg1[recoveredValue7] = recoveredValue9;
      return;
   }

   
       private /* synthetic */ int spr_u322D__u20DF__uFE3C_(int arg0) {
           return this.spr_uFEFF__u2014_[0 + 2 * (arg0 >>> 24 & 0xFF)] ^ this.spr_uFEFF__u2014_[1 + 2 * (arg0 & 0xFF)] ^ this.spr_uFEFF__u2014_[512 + 2 * (arg0 >>> 8 & 0xFF)] ^ this.spr_uFEFF__u2014_[513 + 2 * (arg0 >>> 16 & 0xFF)];
       }
}
