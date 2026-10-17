package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprfdl;
import com.spire.presentation.packages.spriil;
import com.spire.presentation.packages.sprlfg;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sprplc;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprwjl;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprybl;
public class sprcwk implements sprmr {
   private int[] spr_u201C_;
   private int[] spr_u2018_;
   public static final int spr_u2020_ = 8;
   private int[] spr_u2026_;
   private int[] spr_u203C_;
   private boolean spr_u201D_;
   public static short[] spr_u2031_;

   public int spr_u2103__uFE3C_/* $VF was: spr℃︼ */(byte[] abyte, int i, byte[] abyte1, int j) {
      int k = (abyte[i + 0] << 8) + (abyte[i + 1] & 255);
      int l = (abyte[i + 2] << 8) + (abyte[i + 3] & 255);
      int i1 = (abyte[i + 4] << 8) + (abyte[i + 5] & 255);
      int j1 = (abyte[i + 6] << 8) + (abyte[i + 7] & 255);
      int k1 = 31;

      int l1;
      for (int i3 = l1 = 0; i3 < 2; i3 = ++l1) {
         int i2;
         for (int l2 = i2 = 0; l2 < 8; l2 = ++i2) {
            int j2 = i1;
            i1 = j1;
            j1 = k;
            l = (k = this.spr_u215D__uFE3B_/* $VF was: spr⅝︻ */(k1, l)) ^ j2 ^ k1-- + 1;
         }

         for (i3 = i2 = 0; i3 < 8; i3 = ++i2) {
            int k2 = i1;
            i1 = j1;
            j1 = l ^ k ^ k1 + 1;
            i3 = this.spr_u215D__uFE3B_/* $VF was: spr⅝︻ */(k1, l);
            k1--;
            k = i3;
            l = k2;
         }
      }

      abyte1[j + 0] = (byte)(k >> 8);
      abyte1[j + 1] = (byte)k;
      abyte1[j + 2] = (byte)(l >> 8);
      abyte1[j + 3] = (byte)l;
      abyte1[j + 4] = (byte)(i1 >> 8);
      abyte1[j + 5] = (byte)i1;
      abyte1[j + 6] = (byte)(j1 >> 8);
      abyte1[j + 7] = (byte)j1;
      return 8;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (!(sprbj instanceof sprtpk)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprplc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u000f#\u0010,\n$\u0002m\u0016,\u0014,\u000b(\u0012(\u0014m\u0016,\u0015>\u0003)F9\tm5\u0006/\u001d,\f%\u0006F$\b$\u0012mKm"
                  )
               )
               .append(sprbj.getClass().getName())
               .toString()
         );
      }

      byte[] abyte = ((sprtpk)sprbj).spr_u2447_/* $VF was: spr⑇ */();
      int l = 0;
      this.spr_u201D_ = (boolean)i;
      int[] aint3 = new int[32];
      boolean flag3 = true;
      this.spr_u203C_ = aint3;
      int[] aint2 = new int[32];
      boolean flag2 = true;
      this.spr_u2026_ = aint2;
      int[] aint1 = new int[32];
      boolean flag1 = true;
      this.spr_u2018_ = aint1;
      int[] aint = new int[32];
      boolean flag = true;
      this.spr_u201C_ = aint;

      for (int j = 0; l < 32; l = j) {
         this.spr_u203C_[j] = abyte[j * 4 % 10] & 255;
         this.spr_u2026_[j] = abyte[(j * 4 + 1) % 10] & 255;
         this.spr_u2018_[j] = abyte[(j * 4 + 2) % 10] & 255;
         int i1 = j;
         int k = abyte[(j * 4 + 3) % 10] & 255;
         j++;
         this.spr_u201C_[i1] = k;
      }

      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(new sprfdl(this.spr_u2589_/* $VF was: spr▉ */(), 80, sprbj, this.spr_u233B__u2013_/* $VF was: spr⌻– */()));
   }

   public int spr_u2501__uFE3C_/* $VF was: spr━︼ */(byte[] abyte, int i, byte[] abyte1, int j) {
      int k = (abyte[i + 0] << 8) + (abyte[i + 1] & 255);
      int l = (abyte[i + 2] << 8) + (abyte[i + 3] & 255);
      int i1 = (abyte[i + 4] << 8) + (abyte[i + 5] & 255);
      int j1 = (abyte[i + 6] << 8) + (abyte[i + 7] & 255);
      int k1 = 0;

      int l1;
      for (int i3 = l1 = 0; i3 < 2; i3 = ++l1) {
         int i2;
         for (int l2 = i2 = 0; l2 < 8; l2 = ++i2) {
            int j2 = j1;
            j1 = i1;
            i1 = l;
            k = (l = this.spr_u3181__uFE3B_/* $VF was: sprㆁ︻ */(k1, k)) ^ j2 ^ k1++ + 1;
         }

         for (i3 = i2 = 0; i3 < 8; i3 = ++i2) {
            int k2 = j1;
            j1 = i1;
            i1 = k ^ l ^ k1 + 1;
            i3 = this.spr_u3181__uFE3B_/* $VF was: sprㆁ︻ */(k1, k);
            k1++;
            l = i3;
            k = k2;
         }
      }

      abyte1[j + 0] = (byte)(k >> 8);
      abyte1[j + 1] = (byte)k;
      abyte1[j + 2] = (byte)(l >> 8);
      abyte1[j + 3] = (byte)l;
      abyte1[j + 4] = (byte)(i1 >> 8);
      abyte1[j + 5] = (byte)i1;
      abyte1[j + 6] = (byte)(j1 >> 8);
      abyte1[j + 7] = (byte)j1;
      return 8;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) {
      if (this.spr_u2026_ == null) {
         throw new IllegalStateException(sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q9K\"H3A9\"\u0017l\u0015k\u001cgRl\u001dvRk\u001ck\u0006k\u0013n\u001bq\u0017f"));
      }

      if (i + 8 > abyte.length) {
         throw new sprddl(sprplc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f#\u00168\u0012m\u00048\u0000+\u0003?F9\t\"F>\u000e\"\u00149"));
      }

      if (j + 8 > abyte1.length) {
         throw new sprwjl(sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\u0007v\u0002w\u0006\"\u0010w\u0014d\u0017pRv\u001dmRq\u001am\u0000v"));
      }

      if (this.spr_u201D_) {
         this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(abyte, i, abyte1, j);
      } else {
         this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(abyte, i, abyte1, j);
      }

      return 8;
   }

   public sprcwk() {
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(new sprfdl(this.spr_u2589_/* $VF was: spr▉ */(), 80));
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprplc.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u0006/\u001d,\f%\u0006");
   }

   static {
      short[] ashort = new short[256];
      boolean flag = true;
      ashort[0] = 163;
      ashort[1] = 215;
      ashort[2] = 9;
      ashort[3] = 131;
      ashort[4] = 248;
      ashort[5] = 72;
      ashort[6] = 246;
      ashort[7] = 244;
      ashort[8] = 179;
      ashort[9] = 33;
      ashort[10] = 21;
      ashort[11] = 120;
      ashort[12] = 153;
      ashort[13] = 177;
      ashort[14] = 175;
      ashort[15] = 249;
      ashort[16] = 231;
      ashort[17] = 45;
      ashort[18] = 77;
      ashort[19] = 138;
      ashort[20] = 206;
      ashort[21] = 76;
      ashort[22] = 202;
      ashort[23] = 46;
      ashort[24] = 82;
      ashort[25] = 149;
      ashort[26] = 217;
      ashort[27] = 30;
      ashort[28] = 78;
      ashort[29] = 56;
      ashort[30] = 68;
      ashort[31] = 40;
      ashort[32] = 10;
      ashort[33] = 223;
      ashort[34] = 2;
      ashort[35] = 160;
      ashort[36] = 23;
      ashort[37] = 241;
      ashort[38] = 96;
      ashort[39] = 104;
      ashort[40] = 18;
      ashort[41] = 183;
      ashort[42] = 122;
      ashort[43] = 195;
      ashort[44] = 233;
      ashort[45] = 250;
      ashort[46] = 61;
      ashort[47] = 83;
      ashort[48] = 150;
      ashort[49] = 132;
      ashort[50] = 107;
      ashort[51] = 186;
      ashort[52] = 242;
      ashort[53] = 99;
      ashort[54] = 154;
      ashort[55] = 25;
      ashort[56] = 124;
      ashort[57] = 174;
      ashort[58] = 229;
      ashort[59] = 245;
      ashort[60] = 247;
      ashort[61] = 22;
      ashort[62] = 106;
      ashort[63] = 162;
      ashort[64] = 57;
      ashort[65] = 182;
      ashort[66] = 123;
      ashort[67] = 15;
      ashort[68] = 193;
      ashort[69] = 147;
      ashort[70] = 129;
      ashort[71] = 27;
      ashort[72] = 238;
      ashort[73] = 180;
      ashort[74] = 26;
      ashort[75] = 234;
      ashort[76] = 208;
      ashort[77] = 145;
      ashort[78] = 47;
      ashort[79] = 184;
      ashort[80] = 85;
      ashort[81] = 185;
      ashort[82] = 218;
      ashort[83] = 133;
      ashort[84] = 63;
      ashort[85] = 65;
      ashort[86] = 191;
      ashort[87] = 224;
      ashort[88] = 90;
      ashort[89] = 88;
      ashort[90] = 128;
      ashort[91] = 95;
      ashort[92] = 102;
      ashort[93] = 11;
      ashort[94] = 216;
      ashort[95] = 144;
      ashort[96] = 53;
      ashort[97] = 213;
      ashort[98] = 192;
      ashort[99] = 167;
      ashort[100] = 51;
      ashort[101] = 6;
      ashort[102] = 101;
      ashort[103] = 105;
      ashort[104] = 69;
      ashort[105] = 0;
      ashort[106] = 148;
      ashort[107] = 86;
      ashort[108] = 109;
      ashort[109] = 152;
      ashort[110] = 155;
      ashort[111] = 118;
      ashort[112] = 151;
      ashort[113] = 252;
      ashort[114] = 178;
      ashort[115] = 194;
      ashort[116] = 176;
      ashort[117] = 254;
      ashort[118] = 219;
      ashort[119] = 32;
      ashort[120] = 225;
      ashort[121] = 235;
      ashort[122] = 214;
      ashort[123] = 228;
      ashort[124] = 221;
      ashort[125] = 71;
      ashort[126] = 74;
      ashort[127] = 29;
      ashort[128] = 66;
      ashort[129] = 237;
      ashort[130] = 158;
      ashort[131] = 110;
      ashort[132] = 73;
      ashort[133] = 60;
      ashort[134] = 205;
      ashort[135] = 67;
      ashort[136] = 39;
      ashort[137] = 210;
      ashort[138] = 7;
      ashort[139] = 212;
      ashort[140] = 222;
      ashort[141] = 199;
      ashort[142] = 103;
      ashort[143] = 24;
      ashort[144] = 137;
      ashort[145] = 203;
      ashort[146] = 48;
      ashort[147] = 31;
      ashort[148] = 141;
      ashort[149] = 198;
      ashort[150] = 143;
      ashort[151] = 170;
      ashort[152] = 200;
      ashort[153] = 116;
      ashort[154] = 220;
      ashort[155] = 201;
      ashort[156] = 93;
      ashort[157] = 92;
      ashort[158] = 49;
      ashort[159] = 164;
      ashort[160] = 112;
      ashort[161] = 136;
      ashort[162] = 97;
      ashort[163] = 44;
      ashort[164] = 159;
      ashort[165] = 13;
      ashort[166] = 43;
      ashort[167] = 135;
      ashort[168] = 80;
      ashort[169] = 130;
      ashort[170] = 84;
      ashort[171] = 100;
      ashort[172] = 38;
      ashort[173] = 125;
      ashort[174] = 3;
      ashort[175] = 64;
      ashort[176] = 52;
      ashort[177] = 75;
      ashort[178] = 28;
      ashort[179] = 115;
      ashort[180] = 209;
      ashort[181] = 196;
      ashort[182] = 253;
      ashort[183] = 59;
      ashort[184] = 204;
      ashort[185] = 251;
      ashort[186] = 127;
      ashort[187] = 171;
      ashort[188] = 230;
      ashort[189] = 62;
      ashort[190] = 91;
      ashort[191] = 165;
      ashort[192] = 173;
      ashort[193] = 4;
      ashort[194] = 35;
      ashort[195] = 156;
      ashort[196] = 20;
      ashort[197] = 81;
      ashort[198] = 34;
      ashort[199] = 240;
      ashort[200] = 41;
      ashort[201] = 121;
      ashort[202] = 113;
      ashort[203] = 126;
      ashort[204] = 255;
      ashort[205] = 140;
      ashort[206] = 14;
      ashort[207] = 226;
      ashort[208] = 12;
      ashort[209] = 239;
      ashort[210] = 188;
      ashort[211] = 114;
      ashort[212] = 117;
      ashort[213] = 111;
      ashort[214] = 55;
      ashort[215] = 161;
      ashort[216] = 236;
      ashort[217] = 211;
      ashort[218] = 142;
      ashort[219] = 98;
      ashort[220] = 139;
      ashort[221] = 134;
      ashort[222] = 16;
      ashort[223] = 232;
      ashort[224] = 8;
      ashort[225] = 119;
      ashort[226] = 17;
      ashort[227] = 190;
      ashort[228] = 146;
      ashort[229] = 79;
      ashort[230] = 36;
      ashort[231] = 197;
      ashort[232] = 50;
      ashort[233] = 54;
      ashort[234] = 157;
      ashort[235] = 207;
      ashort[236] = 243;
      ashort[237] = 166;
      ashort[238] = 187;
      ashort[239] = 172;
      ashort[240] = 94;
      ashort[241] = 108;
      ashort[242] = 169;
      ashort[243] = 19;
      ashort[244] = 87;
      ashort[245] = 37;
      ashort[246] = 181;
      ashort[247] = 227;
      ashort[248] = 189;
      ashort[249] = 168;
      ashort[250] = 58;
      ashort[251] = 1;
      ashort[252] = 5;
      ashort[253] = 89;
      ashort[254] = 42;
      ashort[255] = 70;
      spr_u2031_ = ashort;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 8;
   }

   private /* synthetic */ int spr_u215D__uFE3B_(int arg0, int arg1) {
        int n = arg1 & 0xFF;
        int n2 = arg1 >> 8 & 0xFF;
        int n3 = spr_u2031_[n2 ^ this.spr_u201C_[arg0]] ^ n;
        int n4 = spr_u2031_[n3 ^ this.spr_u2018_[arg0]] ^ n2;
        int n5 = spr_u2031_[n4 ^ this.spr_u2026_[arg0]] ^ n3;
        return ((spr_u2031_[n5 ^ this.spr_u203C_[arg0]] ^ n4) << 8) + n5;
    }

   private /* synthetic */ int spr_u3181__uFE3B_(int arg0, int arg1) {
        int n = arg1 >> 8 & 0xFF;
        int n2 = arg1 & 0xFF;
        int n3 = spr_u2031_[n2 ^ this.spr_u203C_[arg0]] ^ n;
        int n4 = spr_u2031_[n3 ^ this.spr_u2026_[arg0]] ^ n2;
        int n5 = spr_u2031_[n4 ^ this.spr_u2018_[arg0]] ^ n3;
        int n6 = spr_u2031_[n5 ^ this.spr_u201C_[arg0]] ^ n4;
        return (n5 << 8) + n6;
    }

   private com.spire.presentation.packages.spriil spr_u233B__u2013_() {
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprcwk)(this)).spr_u203C_;
      if (recoveredValue0 != null) {
         boolean recoveredValue1 = ((com.spire.presentation.packages.sprcwk)(this)).spr_u201D_;
         if ((recoveredValue1 ? 1 : 0) == 0) {
            com.spire.presentation.packages.spriil recoveredValue2 = com.spire.presentation.packages.spriil.spr_u2019_;
            return (com.spire.presentation.packages.spriil)(recoveredValue2);
         } else {
            com.spire.presentation.packages.spriil recoveredValue3 = com.spire.presentation.packages.spriil.spr_u201D_;
            return (com.spire.presentation.packages.spriil)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spriil recoveredValue4 = com.spire.presentation.packages.spriil.spr_u2020_;
         return (com.spire.presentation.packages.spriil)(recoveredValue4);
      }
   }
}
