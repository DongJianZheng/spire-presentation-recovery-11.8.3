package com.spire.presentation.packages;


import com.spire.presentation.packages.spreid;
import com.spire.presentation.packages.sprff;
import com.spire.presentation.packages.sprjdda;
import com.spire.presentation.packages.sprjjo;
import com.spire.presentation.packages.sprjkd;
import com.spire.presentation.packages.sprkkd;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprt;
public class sprsmd implements sprff {
   private int[] spr_u2026_;
   private boolean spr_u203C_;
   private static final int spr_u201D_ = 8;
   private static byte[] spr_u2031_;

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      this.spr_u203C_ = (boolean)i;
      if (sprt instanceof sprkkd) {
         sprkkd sprkkd = (sprkkd)sprt;
         this.spr_u2026_ = this.spr_u2502__uFE3C_/* $VF was: spr│︼ */(sprkkd.spr_u2447_/* $VF was: spr⑇ */(), sprkkd.spr_u250E__uFE34_/* $VF was: spr┎︴ */());
      } else if (sprt instanceof sprnld) {
         byte[] abyte = ((sprnld)sprt).spr_u2447_/* $VF was: spr⑇ */();
         this.spr_u2026_ = this.spr_u2502__uFE3C_/* $VF was: spr│︼ */(abyte, abyte.length * 8);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprjdda.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "y\u001df\u0012|\u001atS`\u0012b\u0012}\u0016d\u0016bS`\u0012c\u0000u\u00170\u0007\u007fSB0\"Sy\u001dy\u00070^0"
                  )
               )
               .append(sprt.getClass().getName())
               .toString()
         );
      }
   }

   static {
      byte[] abyte = new byte[256];
      boolean flag = true;
      abyte[0] = -39;
      abyte[1] = 120;
      abyte[2] = -7;
      abyte[3] = -60;
      abyte[4] = 25;
      abyte[5] = -35;
      abyte[6] = -75;
      abyte[7] = -19;
      abyte[8] = 40;
      abyte[9] = -23;
      abyte[10] = -3;
      abyte[11] = 121;
      abyte[12] = 74;
      abyte[13] = -96;
      abyte[14] = -40;
      abyte[15] = -99;
      abyte[16] = -58;
      abyte[17] = 126;
      abyte[18] = 55;
      abyte[19] = -125;
      abyte[20] = 43;
      abyte[21] = 118;
      abyte[22] = 83;
      abyte[23] = -114;
      abyte[24] = 98;
      abyte[25] = 76;
      abyte[26] = 100;
      abyte[27] = -120;
      abyte[28] = 68;
      abyte[29] = -117;
      abyte[30] = -5;
      abyte[31] = -94;
      abyte[32] = 23;
      abyte[33] = -102;
      abyte[34] = 89;
      abyte[35] = -11;
      abyte[36] = -121;
      abyte[37] = -77;
      abyte[38] = 79;
      abyte[39] = 19;
      abyte[40] = 97;
      abyte[41] = 69;
      abyte[42] = 109;
      abyte[43] = -115;
      abyte[44] = 9;
      abyte[45] = -127;
      abyte[46] = 125;
      abyte[47] = 50;
      abyte[48] = -67;
      abyte[49] = -113;
      abyte[50] = 64;
      abyte[51] = -21;
      abyte[52] = -122;
      abyte[53] = -73;
      abyte[54] = 123;
      abyte[55] = 11;
      abyte[56] = -16;
      abyte[57] = -107;
      abyte[58] = 33;
      abyte[59] = 34;
      abyte[60] = 92;
      abyte[61] = 107;
      abyte[62] = 78;
      abyte[63] = -126;
      abyte[64] = 84;
      abyte[65] = -42;
      abyte[66] = 101;
      abyte[67] = -109;
      abyte[68] = -50;
      abyte[69] = 96;
      abyte[70] = -78;
      abyte[71] = 28;
      abyte[72] = 115;
      abyte[73] = 86;
      abyte[74] = -64;
      abyte[75] = 20;
      abyte[76] = -89;
      abyte[77] = -116;
      abyte[78] = -15;
      abyte[79] = -36;
      abyte[80] = 18;
      abyte[81] = 117;
      abyte[82] = -54;
      abyte[83] = 31;
      abyte[84] = 59;
      abyte[85] = -66;
      abyte[86] = -28;
      abyte[87] = -47;
      abyte[88] = 66;
      abyte[89] = 61;
      abyte[90] = -44;
      abyte[91] = 48;
      abyte[92] = -93;
      abyte[93] = 60;
      abyte[94] = -74;
      abyte[95] = 38;
      abyte[96] = 111;
      abyte[97] = -65;
      abyte[98] = 14;
      abyte[99] = -38;
      abyte[100] = 70;
      abyte[101] = 105;
      abyte[102] = 7;
      abyte[103] = 87;
      abyte[104] = 39;
      abyte[105] = -14;
      abyte[106] = 29;
      abyte[107] = -101;
      abyte[108] = -68;
      abyte[109] = -108;
      abyte[110] = 67;
      abyte[111] = 3;
      abyte[112] = -8;
      abyte[113] = 17;
      abyte[114] = -57;
      abyte[115] = -10;
      abyte[116] = -112;
      abyte[117] = -17;
      abyte[118] = 62;
      abyte[119] = -25;
      abyte[120] = 6;
      abyte[121] = -61;
      abyte[122] = -43;
      abyte[123] = 47;
      abyte[124] = -56;
      abyte[125] = 102;
      abyte[126] = 30;
      abyte[127] = -41;
      abyte[128] = 8;
      abyte[129] = -24;
      abyte[130] = -22;
      abyte[131] = -34;
      abyte[132] = -128;
      abyte[133] = 82;
      abyte[134] = -18;
      abyte[135] = -9;
      abyte[136] = -124;
      abyte[137] = -86;
      abyte[138] = 114;
      abyte[139] = -84;
      abyte[140] = 53;
      abyte[141] = 77;
      abyte[142] = 106;
      abyte[143] = 42;
      abyte[144] = -106;
      abyte[145] = 26;
      abyte[146] = -46;
      abyte[147] = 113;
      abyte[148] = 90;
      abyte[149] = 21;
      abyte[150] = 73;
      abyte[151] = 116;
      abyte[152] = 75;
      abyte[153] = -97;
      abyte[154] = -48;
      abyte[155] = 94;
      abyte[156] = 4;
      abyte[157] = 24;
      abyte[158] = -92;
      abyte[159] = -20;
      abyte[160] = -62;
      abyte[161] = -32;
      abyte[162] = 65;
      abyte[163] = 110;
      abyte[164] = 15;
      abyte[165] = 81;
      abyte[166] = -53;
      abyte[167] = -52;
      abyte[168] = 36;
      abyte[169] = -111;
      abyte[170] = -81;
      abyte[171] = 80;
      abyte[172] = -95;
      abyte[173] = -12;
      abyte[174] = 112;
      abyte[175] = 57;
      abyte[176] = -103;
      abyte[177] = 124;
      abyte[178] = 58;
      abyte[179] = -123;
      abyte[180] = 35;
      abyte[181] = -72;
      abyte[182] = -76;
      abyte[183] = 122;
      abyte[184] = -4;
      abyte[185] = 2;
      abyte[186] = 54;
      abyte[187] = 91;
      abyte[188] = 37;
      abyte[189] = 85;
      abyte[190] = -105;
      abyte[191] = 49;
      abyte[192] = 45;
      abyte[193] = 93;
      abyte[194] = -6;
      abyte[195] = -104;
      abyte[196] = -29;
      abyte[197] = -118;
      abyte[198] = -110;
      abyte[199] = -82;
      abyte[200] = 5;
      abyte[201] = -33;
      abyte[202] = 41;
      abyte[203] = 16;
      abyte[204] = 103;
      abyte[205] = 108;
      abyte[206] = -70;
      abyte[207] = -55;
      abyte[208] = -45;
      abyte[209] = 0;
      abyte[210] = -26;
      abyte[211] = -49;
      abyte[212] = -31;
      abyte[213] = -98;
      abyte[214] = -88;
      abyte[215] = 44;
      abyte[216] = 99;
      abyte[217] = 22;
      abyte[218] = 1;
      abyte[219] = 63;
      abyte[220] = 88;
      abyte[221] = -30;
      abyte[222] = -119;
      abyte[223] = -87;
      abyte[224] = 13;
      abyte[225] = 56;
      abyte[226] = 52;
      abyte[227] = 27;
      abyte[228] = -85;
      abyte[229] = 51;
      abyte[230] = -1;
      abyte[231] = -80;
      abyte[232] = -69;
      abyte[233] = 72;
      abyte[234] = 12;
      abyte[235] = 95;
      abyte[236] = -71;
      abyte[237] = -79;
      abyte[238] = -51;
      abyte[239] = 46;
      abyte[240] = -59;
      abyte[241] = -13;
      abyte[242] = -37;
      abyte[243] = 71;
      abyte[244] = -27;
      abyte[245] = -91;
      abyte[246] = -100;
      abyte[247] = 119;
      abyte[248] = 10;
      abyte[249] = -90;
      abyte[250] = 32;
      abyte[251] = 104;
      abyte[252] = -2;
      abyte[253] = 127;
      abyte[254] = -63;
      abyte[255] = -83;
      spr_u2031_ = abyte;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return "RC2";
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   @Override
   public final int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) {
      if (this.spr_u2026_ == null) {
         throw new IllegalStateException(sprjjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\"\u0014AC\u000fA\bH\u0004\u0006\u000fI\u0015\u0006\bH\bR\bG\rO\u0012C\u0005"));
      }

      if (i + 8 > abyte.length) {
         throw new sprjkd(sprjdda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a~\u0003e\u00070\u0011e\u0015v\u0016bSd\u001c\u007fSc\u001b\u007f\u0001d"));
      }

      if (j + 8 > abyte1.length) {
         throw new spreid(sprjjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eS\u0015V\u0014RAD\u0014@\u0007C\u0013\u0006\u0015I\u000e\u0006\u0012N\u000eT\u0015"));
      }

      if (this.spr_u203C_) {
         this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(abyte, i, abyte1, j);
      } else {
         this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(abyte, i, abyte1, j);
      }

      return 8;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 8;
   }

   private /* synthetic */ int[] spr_u2502__uFE3C_(byte[] arg0, int arg1) {
        int n;
        int n2;
        int n3;
        int n4;
        int[] nArray = new int[128];
        int n5 = n4 = 0;
        while (n5 != arg0.length) {
            int n6 = n4++;
            nArray[n6] = arg0[n6] & 0xFF;
            n5 = n4;
        }
        n4 = arg0.length;
        if (n4 < 128) {
            n3 = 0;
            n2 = nArray[n4 - 1];
            do {
                int n7 = n2 + nArray[n3];
                ++n3;
                n2 = spr_u2031_[n7 & 0xFF] & 0xFF;
                nArray[n4++] = n2;
            } while (n4 < 128);
        }
        n4 = arg1 + 7 >> 3;
        nArray[128 - n4] = n2 = spr_u2031_[nArray[128 - n4] & 255 >> (7 & -arg1)] & 0xFF;
        int n8 = n3 = 128 - n4 - 1;
        while (n8 >= 0) {
            n2 = spr_u2031_[n2 ^ nArray[n3 + n4]] & 0xFF;
            nArray[n3--] = n2;
            n8 = n3;
        }
        int[] nArray2 = new int[64];
        int n9 = n = 0;
        while (n9 != nArray2.length) {
            int n10 = n;
            int n11 = nArray[2 * n10] + (nArray[2 * n + 1] << 8);
            nArray2[n10] = n11;
            n9 = ++n;
        }
        return nArray2;
    }


    private /* synthetic */ void spr_u2501__uFE3C_(byte[] arg0, int arg1, byte[] arg2, int arg3) {
        int n;
        int n2 = ((arg0[arg1 + 7] & 0xFF) << 8) + (arg0[arg1 + 6] & 0xFF);
        int n3 = ((arg0[arg1 + 5] & 0xFF) << 8) + (arg0[arg1 + 4] & 0xFF);
        int n4 = ((arg0[arg1 + 3] & 0xFF) << 8) + (arg0[arg1 + 2] & 0xFF);
        int n5 = ((arg0[arg1 + 1] & 0xFF) << 8) + (arg0[arg1 + 0] & 0xFF);
        int n6 = n = 0;
        while (n6 <= 16) {
            sprsmd sprsmd2 = this;
            sprsmd sprsmd3 = this;
            n5 = sprsmd3.spr_u251C__uFE3C_(n5 + (n4 & ~n2) + (n3 & n2) + sprsmd3.spr_u2026_[n], 1);
            sprsmd sprsmd4 = this;
            n4 = sprsmd2.spr_u251C__uFE3C_(n4 + (n3 & ~n5) + (n2 & n5) + sprsmd4.spr_u2026_[n + 1], 2);
            n3 = sprsmd4.spr_u251C__uFE3C_(n3 + (n2 & ~n4) + (n5 & n4) + this.spr_u2026_[n + 2], 3);
            int n7 = n2 + (n5 & ~n3) + (n4 & n3) + this.spr_u2026_[n + 3];
            n2 = sprsmd2.spr_u251C__uFE3C_(n7, 5);
            n6 = n += 4;
        }
        n3 += this.spr_u2026_[(n4 += this.spr_u2026_[(n5 += this.spr_u2026_[n2 & 0x3F]) & 0x3F]) & 0x3F];
        n2 += this.spr_u2026_[n3 & 0x3F];
        int n8 = n = 20;
        while (n8 <= 40) {
            sprsmd sprsmd5 = this;
            sprsmd sprsmd6 = this;
            n5 = sprsmd6.spr_u251C__uFE3C_(n5 + (n4 & ~n2) + (n3 & n2) + sprsmd6.spr_u2026_[n], 1);
            sprsmd sprsmd7 = this;
            n4 = sprsmd5.spr_u251C__uFE3C_(n4 + (n3 & ~n5) + (n2 & n5) + sprsmd7.spr_u2026_[n + 1], 2);
            n3 = sprsmd7.spr_u251C__uFE3C_(n3 + (n2 & ~n4) + (n5 & n4) + this.spr_u2026_[n + 2], 3);
            int n9 = n2 + (n5 & ~n3) + (n4 & n3) + this.spr_u2026_[n + 3];
            n2 = sprsmd5.spr_u251C__uFE3C_(n9, 5);
            n8 = n += 4;
        }
        n3 += this.spr_u2026_[(n4 += this.spr_u2026_[(n5 += this.spr_u2026_[n2 & 0x3F]) & 0x3F]) & 0x3F];
        n2 += this.spr_u2026_[n3 & 0x3F];
        int n10 = n = 44;
        while (n10 < 64) {
            sprsmd sprsmd8 = this;
            sprsmd sprsmd9 = this;
            n5 = sprsmd9.spr_u251C__uFE3C_(n5 + (n4 & ~n2) + (n3 & n2) + sprsmd9.spr_u2026_[n], 1);
            sprsmd sprsmd10 = this;
            n4 = sprsmd8.spr_u251C__uFE3C_(n4 + (n3 & ~n5) + (n2 & n5) + sprsmd10.spr_u2026_[n + 1], 2);
            n3 = sprsmd10.spr_u251C__uFE3C_(n3 + (n2 & ~n4) + (n5 & n4) + this.spr_u2026_[n + 2], 3);
            int n11 = n2 + (n5 & ~n3) + (n4 & n3) + this.spr_u2026_[n + 3];
            n2 = sprsmd8.spr_u251C__uFE3C_(n11, 5);
            n10 = n += 4;
        }
        int n12 = arg3;
        int n13 = arg3;
        int n14 = arg3;
        arg2[n14 + 0] = (byte)n5;
        arg2[n14 + 1] = (byte)(n5 >> 8);
        arg2[arg3 + 2] = (byte)n4;
        arg2[n13 + 3] = (byte)(n4 >> 8);
        arg2[n13 + 4] = (byte)n3;
        arg2[arg3 + 5] = (byte)(n3 >> 8);
        arg2[n12 + 6] = (byte)n2;
        arg2[n12 + 7] = (byte)(n2 >> 8);
    }

    private /* synthetic */ void spr_u2103__uFE3C_(byte[] arg0, int arg1, byte[] arg2, int arg3) {
        int n;
        int n2 = ((arg0[arg1 + 7] & 0xFF) << 8) + (arg0[arg1 + 6] & 0xFF);
        int n3 = ((arg0[arg1 + 5] & 0xFF) << 8) + (arg0[arg1 + 4] & 0xFF);
        int n4 = ((arg0[arg1 + 3] & 0xFF) << 8) + (arg0[arg1 + 2] & 0xFF);
        int n5 = ((arg0[arg1 + 1] & 0xFF) << 8) + (arg0[arg1 + 0] & 0xFF);
        int n6 = n = 60;
        while (n6 >= 44) {
            sprsmd sprsmd2 = this;
            n2 = sprsmd2.spr_u251C__uFE3C_(n2, 11) - ((n5 & ~n3) + (n4 & n3) + this.spr_u2026_[n + 3]);
            sprsmd sprsmd3 = this;
            n3 = sprsmd2.spr_u251C__uFE3C_(n3, 13) - ((n2 & ~n4) + (n5 & n4) + sprsmd3.spr_u2026_[n + 2]);
            n4 = sprsmd3.spr_u251C__uFE3C_(n4, 14) - ((n3 & ~n5) + (n2 & n5) + this.spr_u2026_[n + 1]);
            int n7 = this.spr_u2026_[n];
            n5 = sprsmd2.spr_u251C__uFE3C_(n5, 15) - ((n4 & ~n2) + (n3 & n2) + n7);
            n6 = n -= 4;
        }
        n2 -= this.spr_u2026_[n3 & 0x3F];
        n3 -= this.spr_u2026_[n4 & 0x3F];
        n4 -= this.spr_u2026_[n5 & 0x3F];
        n5 -= this.spr_u2026_[n2 & 0x3F];
        int n8 = n = 40;
        while (n8 >= 20) {
            sprsmd sprsmd4 = this;
            n2 = sprsmd4.spr_u251C__uFE3C_(n2, 11) - ((n5 & ~n3) + (n4 & n3) + this.spr_u2026_[n + 3]);
            sprsmd sprsmd5 = this;
            n3 = sprsmd4.spr_u251C__uFE3C_(n3, 13) - ((n2 & ~n4) + (n5 & n4) + sprsmd5.spr_u2026_[n + 2]);
            n4 = sprsmd5.spr_u251C__uFE3C_(n4, 14) - ((n3 & ~n5) + (n2 & n5) + this.spr_u2026_[n + 1]);
            int n9 = this.spr_u2026_[n];
            n5 = sprsmd4.spr_u251C__uFE3C_(n5, 15) - ((n4 & ~n2) + (n3 & n2) + n9);
            n8 = n -= 4;
        }
        n2 -= this.spr_u2026_[n3 & 0x3F];
        n3 -= this.spr_u2026_[n4 & 0x3F];
        n4 -= this.spr_u2026_[n5 & 0x3F];
        n5 -= this.spr_u2026_[n2 & 0x3F];
        int n10 = n = 16;
        while (n10 >= 0) {
            sprsmd sprsmd6 = this;
            n2 = sprsmd6.spr_u251C__uFE3C_(n2, 11) - ((n5 & ~n3) + (n4 & n3) + this.spr_u2026_[n + 3]);
            sprsmd sprsmd7 = this;
            n3 = sprsmd6.spr_u251C__uFE3C_(n3, 13) - ((n2 & ~n4) + (n5 & n4) + sprsmd7.spr_u2026_[n + 2]);
            n4 = sprsmd7.spr_u251C__uFE3C_(n4, 14) - ((n3 & ~n5) + (n2 & n5) + this.spr_u2026_[n + 1]);
            int n11 = this.spr_u2026_[n];
            n5 = sprsmd6.spr_u251C__uFE3C_(n5, 15) - ((n4 & ~n2) + (n3 & n2) + n11);
            n10 = n -= 4;
        }
        int n12 = arg3;
        int n13 = arg3;
        int n14 = arg3;
        arg2[n14 + 0] = (byte)n5;
        arg2[n14 + 1] = (byte)(n5 >> 8);
        arg2[arg3 + 2] = (byte)n4;
        arg2[n13 + 3] = (byte)(n4 >> 8);
        arg2[n13 + 4] = (byte)n3;
        arg2[arg3 + 5] = (byte)(n3 >> 8);
        arg2[n12 + 6] = (byte)n2;
        arg2[n12 + 7] = (byte)(n2 >> 8);
    }

    private /* synthetic */ int spr_u251C__uFE3C_(int arg0, int arg1) {
        return (arg0 &= 0xFFFF) << arg1 | arg0 >> 16 - arg1;
    }
}
