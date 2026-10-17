package com.spire.presentation.packages;

public final class sprwaia extends sprbbia {
   private static long[] spr_u201C_;
   private static final int spr_u2018_ = 64;
   private long[] spr_u2020_;
   private long[] spr_u2026_;
   private long spr_u203C_;
   private int spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (this.spr_u2031_ != null) {
         sprjgga.spr_u252E__u2242_/* $VF was: spr┮≂ */(this.spr_u2031_, 0, this.spr_u2031_.length);
         this.spr_u2031_ = null;
      }

      if (this.spr_u2026_ != null) {
         sprjgga.spr_u2589__u201D__uFEFF__u2014_/* $VF was: spr▉”﻿— */(this.spr_u2026_, 0, this.spr_u2026_.length);
         this.spr_u2026_ = null;
      }

      if (this.spr_u2020_ != null) {
         sprjgga.spr_u2589__u201D__uFEFF__u2014_/* $VF was: spr▉”﻿— */(this.spr_u2020_, 0, this.spr_u2020_.length);
         this.spr_u2020_ = null;
      }
   }

   @Override
   public void spr_u2504__u215C_/* $VF was: spr┄⅜ */(byte[] abyte, int i, int j) {
      this.spr_u203C_ = 1;
      if (this.spr_u201D_ != 0) {
         if (j < 64 - this.spr_u201D_) {
            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), this.spr_u201D_, j);
            this.spr_u201D_ += j;
            return;
         }

         int k = 64 - this.spr_u201D_;
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), this.spr_u201D_, k);
         this.spr_u2327__u21A1_/* $VF was: spr⌧↡ */(this.spr_u2031_, 0);
         this.spr_u201D_ = 0;
         i += k;
         j -= k;
      }

      byte b0;
      for (byte b1 = b0 = 0; b1 < j - j % 64; b1 = b0) {
         byte b2 = b0;
         b0 += 64;
         this.spr_u2327__u21A1_/* $VF was: spr⌧↡ */(abyte, i + b2);
      }

      if (j % 64 != 0) {
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
            sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), j - j % 64 + i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), 0, j % 64
         );
         this.spr_u201D_ = j % 64;
      }
   }

   @Override
   public void spr_u250A__u2018_/* $VF was: spr┊‘ */() {
      this.spr_u203C_ = 0L;
      this.spr_u201D_ = 0;
      this.spr_u2026_[0] = 1732584193L;
      this.spr_u2026_[1] = 4023233417L;
      this.spr_u2026_[2] = 2562383102L;
      this.spr_u2026_[3] = 271733878L;
   }

   public sprwaia() {
      long[] along1 = new long[4];
      boolean flag2 = true;
      this.spr_u2026_ = along1;
      long[] along = new long[16];
      boolean flag1 = true;
      this.spr_u2020_ = along;
      byte[] abyte = new byte[64];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u250A__u2018_/* $VF was: spr┊‘ */();
   }

   @Override
   public byte[] spr_u2524__u215B_/* $VF was: spr┤⅛ */() {
      byte[] abyte1 = new byte[16];
      byte b0 = 1;
      byte[] abyte = abyte1;
      int k = 0;
      this.spr_u2102__u222C__uFEFF__u2014_/* $VF was: sprℂ∬﻿— */(this.spr_u2031_, 0, this.spr_u201D_);

      int j;
      for (int i = 0; k < 4; k = ++i) {
         for (int l = j = 0; l < 4; l = j) {
            int i1 = i * 4 + j;
            b0 = (byte)((this.spr_u2026_[i] & 4294967295L) >> j * 8);
            j++;
            abyte[i1] = b0;
         }
      }

      return abyte;
   }

   static {
      long[] along = new long[64];
      boolean flag = true;
      along[0] = 3614090360L;
      along[1] = 3905402710L;
      along[2] = 606105819L;
      along[3] = 3250441966L;
      along[4] = 4118548399L;
      along[5] = 1200080426L;
      along[6] = 2821735955L;
      along[7] = 4249261313L;
      along[8] = 1770035416L;
      along[9] = 2336552879L;
      along[10] = 4294925233L;
      along[11] = 2304563134L;
      along[12] = 1804603682L;
      along[13] = 4254626195L;
      along[14] = 2792965006L;
      along[15] = 1236535329L;
      along[16] = 4129170786L;
      along[17] = 3225465664L;
      along[18] = 643717713L;
      along[19] = 3921069994L;
      along[20] = 3593408605L;
      along[21] = 38016083L;
      along[22] = 3634488961L;
      along[23] = 3889429448L;
      along[24] = 568446438L;
      along[25] = 3275163606L;
      along[26] = 4107603335L;
      along[27] = 1163531501L;
      along[28] = 2850285829L;
      along[29] = 4243563512L;
      along[30] = 1735328473L;
      along[31] = 2368359562L;
      along[32] = 4294588738L;
      along[33] = 2272392833L;
      along[34] = 1839030562L;
      along[35] = 4259657740L;
      along[36] = 2763975236L;
      along[37] = 1272893353L;
      along[38] = 4139469664L;
      along[39] = 3200236656L;
      along[40] = 681279174L;
      along[41] = 3936430074L;
      along[42] = 3572445317L;
      along[43] = 76029189L;
      along[44] = 3654602809L;
      along[45] = 3873151461L;
      along[46] = 530742520L;
      along[47] = 3299628645L;
      along[48] = 4096336452L;
      along[49] = 1126891415L;
      along[50] = 2878612391L;
      along[51] = 4237533241L;
      along[52] = 1700485571L;
      along[53] = 2399980690L;
      along[54] = 4293915773L;
      along[55] = 2240044497L;
      along[56] = 1873313359L;
      along[57] = 4264355552L;
      along[58] = 2734768916L;
      along[59] = 1309151649L;
      along[60] = 4149444226L;
      along[61] = 3174756917L;
      along[62] = 718787259L;
      along[63] = 3951481745L;
      spr_u201C_ = along;
   }

   public void spr_u2508__u222C__uFEFF__u2014_/* $VF was: spr┈∬﻿— */(long i, byte[] abyte, int j) {
      int k3 = j;
      byte b0 = (byte)i;
      j++;
      abyte[k3] = b0;
      int j3 = j;
      long l1 = i >> 8;
      j++;
      abyte[j3] = (byte)l1;
      int i3 = j;
      long k1 = i >> 16;
      j++;
      abyte[i3] = (byte)k1;
      int l2 = j;
      long j1 = i >> 24;
      j++;
      abyte[l2] = (byte)j1;
      int k2 = j;
      long i1 = i >> 32;
      j++;
      abyte[k2] = (byte)i1;
      int j2 = j;
      long l = i >> 40;
      j++;
      abyte[j2] = (byte)l;
      int i2 = j;
      long k = i >> 48;
      j++;
      abyte[i2] = (byte)k;
      abyte[j] = (byte)(i >> 56);
   }

   private void spr_u2327__u21A1_(byte[] arg0, int arg1) {
      int var10000 = 0;
      this.spr_u203C_ += 64L;

      for(int var11 = 0; var10000 < 16; var10000 = var11) {
         int var10001 = var11;
         long var10002 = (long)(arg0[arg1 + 4 * var11] & 255) & 4294967295L | (long)(arg0[arg1 + 4 * var11 + 1] & 255) << 8 & 4294967295L | (long)(arg0[arg1 + 4 * var11 + 2] & 255) << 16 & 4294967295L | (long)(arg0[arg1 + 4 * var11 + 3] & 255) << 24 & 4294967295L;
         ++var11;
         this.spr_u2020_[var10001] = var10002;
      }

      long var3 = this.spr_u2026_[0];
      long var5 = this.spr_u2026_[1];
      long var7 = this.spr_u2026_[2];
      long var9 = this.spr_u2026_[3];
      long var12;
      var3 = (((var12 = (var3 & 4294967295L) + ((var7 & 4294967295L ^ var9 & 4294967295L) & var5 & 4294967295L ^ var9 & 4294967295L) + (spr_u201C_[0] & 4294967295L) + (this.spr_u2020_[0] & 4294967295L)) << 7 & 4294967295L | (var12 & 4294967295L) >> 25) & 4294967295L) + (var5 & 4294967295L);
      long var108;
      var9 = (((var108 = (var9 & 4294967295L) + ((var5 & 4294967295L ^ var7 & 4294967295L) & var3 & 4294967295L ^ var7 & 4294967295L) + (spr_u201C_[1] & 4294967295L) + (this.spr_u2020_[1] & 4294967295L)) << 12 & 4294967295L | (var108 & 4294967295L) >> 20) & 4294967295L) + (var3 & 4294967295L);
      long var76;
      var7 = (((var76 = (var7 & 4294967295L) + ((var3 & 4294967295L ^ var5 & 4294967295L) & var9 & 4294967295L ^ var5 & 4294967295L) + (spr_u201C_[2] & 4294967295L) + (this.spr_u2020_[2] & 4294967295L)) << 17 & 4294967295L | (var76 & 4294967295L) >> 15) & 4294967295L) + (var9 & 4294967295L);
      long var44;
      var5 = (((var44 = (var5 & 4294967295L) + ((var9 & 4294967295L ^ var3 & 4294967295L) & var7 & 4294967295L ^ var3 & 4294967295L) + (spr_u201C_[3] & 4294967295L) + (this.spr_u2020_[3] & 4294967295L)) << 22 & 4294967295L | (var44 & 4294967295L) >> 10) & 4294967295L) + (var7 & 4294967295L);
      long var14;
      var3 = (((var14 = (var3 & 4294967295L) + ((var7 & 4294967295L ^ var9 & 4294967295L) & var5 & 4294967295L ^ var9 & 4294967295L) + (spr_u201C_[4] & 4294967295L) + (this.spr_u2020_[4] & 4294967295L)) << 7 & 4294967295L | (var14 & 4294967295L) >> 25) & 4294967295L) + (var5 & 4294967295L);
      long var110;
      var9 = (((var110 = (var9 & 4294967295L) + ((var5 & 4294967295L ^ var7 & 4294967295L) & var3 & 4294967295L ^ var7 & 4294967295L) + (spr_u201C_[5] & 4294967295L) + (this.spr_u2020_[5] & 4294967295L)) << 12 & 4294967295L | (var110 & 4294967295L) >> 20) & 4294967295L) + (var3 & 4294967295L);
      long var78;
      var7 = (((var78 = (var7 & 4294967295L) + ((var3 & 4294967295L ^ var5 & 4294967295L) & var9 & 4294967295L ^ var5 & 4294967295L) + (spr_u201C_[6] & 4294967295L) + (this.spr_u2020_[6] & 4294967295L)) << 17 & 4294967295L | (var78 & 4294967295L) >> 15) & 4294967295L) + (var9 & 4294967295L);
      long var46;
      var5 = (((var46 = (var5 & 4294967295L) + ((var9 & 4294967295L ^ var3 & 4294967295L) & var7 & 4294967295L ^ var3 & 4294967295L) + (spr_u201C_[7] & 4294967295L) + (this.spr_u2020_[7] & 4294967295L)) << 22 & 4294967295L | (var46 & 4294967295L) >> 10) & 4294967295L) + (var7 & 4294967295L);
      long var16;
      var3 = (((var16 = (var3 & 4294967295L) + ((var7 & 4294967295L ^ var9 & 4294967295L) & var5 & 4294967295L ^ var9 & 4294967295L) + (spr_u201C_[8] & 4294967295L) + (this.spr_u2020_[8] & 4294967295L)) << 7 & 4294967295L | (var16 & 4294967295L) >> 25) & 4294967295L) + (var5 & 4294967295L);
      long var112;
      var9 = (((var112 = (var9 & 4294967295L) + ((var5 & 4294967295L ^ var7 & 4294967295L) & var3 & 4294967295L ^ var7 & 4294967295L) + (spr_u201C_[9] & 4294967295L) + (this.spr_u2020_[9] & 4294967295L)) << 12 & 4294967295L | (var112 & 4294967295L) >> 20) & 4294967295L) + (var3 & 4294967295L);
      long var80;
      var7 = (((var80 = (var7 & 4294967295L) + ((var3 & 4294967295L ^ var5 & 4294967295L) & var9 & 4294967295L ^ var5 & 4294967295L) + (spr_u201C_[10] & 4294967295L) + (this.spr_u2020_[10] & 4294967295L)) << 17 & 4294967295L | (var80 & 4294967295L) >> 15) & 4294967295L) + (var9 & 4294967295L);
      long var48;
      var5 = (((var48 = (var5 & 4294967295L) + ((var9 & 4294967295L ^ var3 & 4294967295L) & var7 & 4294967295L ^ var3 & 4294967295L) + (spr_u201C_[11] & 4294967295L) + (this.spr_u2020_[11] & 4294967295L)) << 22 & 4294967295L | (var48 & 4294967295L) >> 10) & 4294967295L) + (var7 & 4294967295L);
      long var18;
      var3 = (((var18 = (var3 & 4294967295L) + ((var7 & 4294967295L ^ var9 & 4294967295L) & var5 & 4294967295L ^ var9 & 4294967295L) + (spr_u201C_[12] & 4294967295L) + (this.spr_u2020_[12] & 4294967295L)) << 7 & 4294967295L | (var18 & 4294967295L) >> 25) & 4294967295L) + (var5 & 4294967295L);
      long var114;
      var9 = (((var114 = (var9 & 4294967295L) + ((var5 & 4294967295L ^ var7 & 4294967295L) & var3 & 4294967295L ^ var7 & 4294967295L) + (spr_u201C_[13] & 4294967295L) + (this.spr_u2020_[13] & 4294967295L)) << 12 & 4294967295L | (var114 & 4294967295L) >> 20) & 4294967295L) + (var3 & 4294967295L);
      long var82;
      var7 = (((var82 = (var7 & 4294967295L) + ((var3 & 4294967295L ^ var5 & 4294967295L) & var9 & 4294967295L ^ var5 & 4294967295L) + (spr_u201C_[14] & 4294967295L) + (this.spr_u2020_[14] & 4294967295L)) << 17 & 4294967295L | (var82 & 4294967295L) >> 15) & 4294967295L) + (var9 & 4294967295L);
      long var50;
      var5 = (((var50 = (var5 & 4294967295L) + ((var9 & 4294967295L ^ var3 & 4294967295L) & var7 & 4294967295L ^ var3 & 4294967295L) + (spr_u201C_[15] & 4294967295L) + (this.spr_u2020_[15] & 4294967295L)) << 22 & 4294967295L | (var50 & 4294967295L) >> 10) & 4294967295L) + (var7 & 4294967295L);
      long var20;
      var3 = (((var20 = (var3 & 4294967295L) + ((var5 & 4294967295L ^ var7 & 4294967295L) & var9 & 4294967295L ^ var7 & 4294967295L) + (spr_u201C_[16] & 4294967295L) + (this.spr_u2020_[1] & 4294967295L)) << 5 & 4294967295L | (var20 & 4294967295L) >> 27) & 4294967295L) + (var5 & 4294967295L);
      long var116;
      var9 = (((var116 = (var9 & 4294967295L) + ((var3 & 4294967295L ^ var5 & 4294967295L) & var7 & 4294967295L ^ var5 & 4294967295L) + (spr_u201C_[17] & 4294967295L) + (this.spr_u2020_[6] & 4294967295L)) << 9 & 4294967295L | (var116 & 4294967295L) >> 23) & 4294967295L) + (var3 & 4294967295L);
      long var84;
      var7 = (((var84 = (var7 & 4294967295L) + ((var9 & 4294967295L ^ var3 & 4294967295L) & var5 & 4294967295L ^ var3 & 4294967295L) + (spr_u201C_[18] & 4294967295L) + (this.spr_u2020_[11] & 4294967295L)) << 14 & 4294967295L | (var84 & 4294967295L) >> 18) & 4294967295L) + (var9 & 4294967295L);
      long var52;
      var5 = (((var52 = (var5 & 4294967295L) + ((var7 & 4294967295L ^ var9 & 4294967295L) & var3 & 4294967295L ^ var9 & 4294967295L) + (spr_u201C_[19] & 4294967295L) + (this.spr_u2020_[0] & 4294967295L)) << 20 & 4294967295L | (var52 & 4294967295L) >> 12) & 4294967295L) + (var7 & 4294967295L);
      long var22;
      var3 = (((var22 = (var3 & 4294967295L) + ((var5 & 4294967295L ^ var7 & 4294967295L) & var9 & 4294967295L ^ var7 & 4294967295L) + (spr_u201C_[20] & 4294967295L) + (this.spr_u2020_[5] & 4294967295L)) << 5 & 4294967295L | (var22 & 4294967295L) >> 27) & 4294967295L) + (var5 & 4294967295L);
      long var118;
      var9 = (((var118 = (var9 & 4294967295L) + ((var3 & 4294967295L ^ var5 & 4294967295L) & var7 & 4294967295L ^ var5 & 4294967295L) + (spr_u201C_[21] & 4294967295L) + (this.spr_u2020_[10] & 4294967295L)) << 9 & 4294967295L | (var118 & 4294967295L) >> 23) & 4294967295L) + (var3 & 4294967295L);
      long var86;
      var7 = (((var86 = (var7 & 4294967295L) + ((var9 & 4294967295L ^ var3 & 4294967295L) & var5 & 4294967295L ^ var3 & 4294967295L) + (spr_u201C_[22] & 4294967295L) + (this.spr_u2020_[15] & 4294967295L)) << 14 & 4294967295L | (var86 & 4294967295L) >> 18) & 4294967295L) + (var9 & 4294967295L);
      long var54;
      var5 = (((var54 = (var5 & 4294967295L) + ((var7 & 4294967295L ^ var9 & 4294967295L) & var3 & 4294967295L ^ var9 & 4294967295L) + (spr_u201C_[23] & 4294967295L) + (this.spr_u2020_[4] & 4294967295L)) << 20 & 4294967295L | (var54 & 4294967295L) >> 12) & 4294967295L) + (var7 & 4294967295L);
      long var24;
      var3 = (((var24 = (var3 & 4294967295L) + ((var5 & 4294967295L ^ var7 & 4294967295L) & var9 & 4294967295L ^ var7 & 4294967295L) + (spr_u201C_[24] & 4294967295L) + (this.spr_u2020_[9] & 4294967295L)) << 5 & 4294967295L | (var24 & 4294967295L) >> 27) & 4294967295L) + (var5 & 4294967295L);
      long var120;
      var9 = (((var120 = (var9 & 4294967295L) + ((var3 & 4294967295L ^ var5 & 4294967295L) & var7 & 4294967295L ^ var5 & 4294967295L) + (spr_u201C_[25] & 4294967295L) + (this.spr_u2020_[14] & 4294967295L)) << 9 & 4294967295L | (var120 & 4294967295L) >> 23) & 4294967295L) + (var3 & 4294967295L);
      long var88;
      var7 = (((var88 = (var7 & 4294967295L) + ((var9 & 4294967295L ^ var3 & 4294967295L) & var5 & 4294967295L ^ var3 & 4294967295L) + (spr_u201C_[26] & 4294967295L) + (this.spr_u2020_[3] & 4294967295L)) << 14 & 4294967295L | (var88 & 4294967295L) >> 18) & 4294967295L) + (var9 & 4294967295L);
      long var56;
      var5 = (((var56 = (var5 & 4294967295L) + ((var7 & 4294967295L ^ var9 & 4294967295L) & var3 & 4294967295L ^ var9 & 4294967295L) + (spr_u201C_[27] & 4294967295L) + (this.spr_u2020_[8] & 4294967295L)) << 20 & 4294967295L | (var56 & 4294967295L) >> 12) & 4294967295L) + (var7 & 4294967295L);
      long var26;
      var3 = (((var26 = (var3 & 4294967295L) + ((var5 & 4294967295L ^ var7 & 4294967295L) & var9 & 4294967295L ^ var7 & 4294967295L) + (spr_u201C_[28] & 4294967295L) + (this.spr_u2020_[13] & 4294967295L)) << 5 & 4294967295L | (var26 & 4294967295L) >> 27) & 4294967295L) + (var5 & 4294967295L);
      long var122;
      var9 = (((var122 = (var9 & 4294967295L) + ((var3 & 4294967295L ^ var5 & 4294967295L) & var7 & 4294967295L ^ var5 & 4294967295L) + (spr_u201C_[29] & 4294967295L) + (this.spr_u2020_[2] & 4294967295L)) << 9 & 4294967295L | (var122 & 4294967295L) >> 23) & 4294967295L) + (var3 & 4294967295L);
      long var90;
      var7 = (((var90 = (var7 & 4294967295L) + ((var9 & 4294967295L ^ var3 & 4294967295L) & var5 & 4294967295L ^ var3 & 4294967295L) + (spr_u201C_[30] & 4294967295L) + (this.spr_u2020_[7] & 4294967295L)) << 14 & 4294967295L | (var90 & 4294967295L) >> 18) & 4294967295L) + (var9 & 4294967295L);
      long var58;
      var5 = (((var58 = (var5 & 4294967295L) + ((var7 & 4294967295L ^ var9 & 4294967295L) & var3 & 4294967295L ^ var9 & 4294967295L) + (spr_u201C_[31] & 4294967295L) + (this.spr_u2020_[12] & 4294967295L)) << 20 & 4294967295L | (var58 & 4294967295L) >> 12) & 4294967295L) + (var7 & 4294967295L);
      long var28;
      var3 = (((var28 = (var3 & 4294967295L) + (var5 & 4294967295L ^ var7 & 4294967295L ^ var9 & 4294967295L) + (spr_u201C_[32] & 4294967295L) + (this.spr_u2020_[5] & 4294967295L)) << 4 & 4294967295L | (var28 & 4294967295L) >> 28) & 4294967295L) + (var5 & 4294967295L);
      long var124;
      var9 = (((var124 = (var9 & 4294967295L) + (var3 & 4294967295L ^ var5 & 4294967295L ^ var7 & 4294967295L) + (spr_u201C_[33] & 4294967295L) + (this.spr_u2020_[8] & 4294967295L)) << 11 & 4294967295L | (var124 & 4294967295L) >> 21) & 4294967295L) + (var3 & 4294967295L);
      long var92;
      var7 = (((var92 = (var7 & 4294967295L) + (var9 & 4294967295L ^ var3 & 4294967295L ^ var5 & 4294967295L) + (spr_u201C_[34] & 4294967295L) + (this.spr_u2020_[11] & 4294967295L)) << 16 & 4294967295L | (var92 & 4294967295L) >> 16) & 4294967295L) + (var9 & 4294967295L);
      long var60;
      var5 = (((var60 = (var5 & 4294967295L) + (var7 & 4294967295L ^ var9 & 4294967295L ^ var3 & 4294967295L) + (spr_u201C_[35] & 4294967295L) + (this.spr_u2020_[14] & 4294967295L)) << 23 & 4294967295L | (var60 & 4294967295L) >> 9) & 4294967295L) + (var7 & 4294967295L);
      long var30;
      var3 = (((var30 = (var3 & 4294967295L) + (var5 & 4294967295L ^ var7 & 4294967295L ^ var9 & 4294967295L) + (spr_u201C_[36] & 4294967295L) + (this.spr_u2020_[1] & 4294967295L)) << 4 & 4294967295L | (var30 & 4294967295L) >> 28) & 4294967295L) + (var5 & 4294967295L);
      long var126;
      var9 = (((var126 = (var9 & 4294967295L) + (var3 & 4294967295L ^ var5 & 4294967295L ^ var7 & 4294967295L) + (spr_u201C_[37] & 4294967295L) + (this.spr_u2020_[4] & 4294967295L)) << 11 & 4294967295L | (var126 & 4294967295L) >> 21) & 4294967295L) + (var3 & 4294967295L);
      long var94;
      var7 = (((var94 = (var7 & 4294967295L) + (var9 & 4294967295L ^ var3 & 4294967295L ^ var5 & 4294967295L) + (spr_u201C_[38] & 4294967295L) + (this.spr_u2020_[7] & 4294967295L)) << 16 & 4294967295L | (var94 & 4294967295L) >> 16) & 4294967295L) + (var9 & 4294967295L);
      long var62;
      var5 = (((var62 = (var5 & 4294967295L) + (var7 & 4294967295L ^ var9 & 4294967295L ^ var3 & 4294967295L) + (spr_u201C_[39] & 4294967295L) + (this.spr_u2020_[10] & 4294967295L)) << 23 & 4294967295L | (var62 & 4294967295L) >> 9) & 4294967295L) + (var7 & 4294967295L);
      long var32;
      var3 = (((var32 = (var3 & 4294967295L) + (var5 & 4294967295L ^ var7 & 4294967295L ^ var9 & 4294967295L) + (spr_u201C_[40] & 4294967295L) + (this.spr_u2020_[13] & 4294967295L)) << 4 & 4294967295L | (var32 & 4294967295L) >> 28) & 4294967295L) + (var5 & 4294967295L);
      long var128;
      var9 = (((var128 = (var9 & 4294967295L) + (var3 & 4294967295L ^ var5 & 4294967295L ^ var7 & 4294967295L) + (spr_u201C_[41] & 4294967295L) + (this.spr_u2020_[0] & 4294967295L)) << 11 & 4294967295L | (var128 & 4294967295L) >> 21) & 4294967295L) + (var3 & 4294967295L);
      long var96;
      var7 = (((var96 = (var7 & 4294967295L) + (var9 & 4294967295L ^ var3 & 4294967295L ^ var5 & 4294967295L) + (spr_u201C_[42] & 4294967295L) + (this.spr_u2020_[3] & 4294967295L)) << 16 & 4294967295L | (var96 & 4294967295L) >> 16) & 4294967295L) + (var9 & 4294967295L);
      long var64;
      var5 = (((var64 = (var5 & 4294967295L) + (var7 & 4294967295L ^ var9 & 4294967295L ^ var3 & 4294967295L) + (spr_u201C_[43] & 4294967295L) + (this.spr_u2020_[6] & 4294967295L)) << 23 & 4294967295L | (var64 & 4294967295L) >> 9) & 4294967295L) + (var7 & 4294967295L);
      long var34;
      var3 = (((var34 = (var3 & 4294967295L) + (var5 & 4294967295L ^ var7 & 4294967295L ^ var9 & 4294967295L) + (spr_u201C_[44] & 4294967295L) + (this.spr_u2020_[9] & 4294967295L)) << 4 & 4294967295L | (var34 & 4294967295L) >> 28) & 4294967295L) + (var5 & 4294967295L);
      long var130;
      var9 = (((var130 = (var9 & 4294967295L) + (var3 & 4294967295L ^ var5 & 4294967295L ^ var7 & 4294967295L) + (spr_u201C_[45] & 4294967295L) + (this.spr_u2020_[12] & 4294967295L)) << 11 & 4294967295L | (var130 & 4294967295L) >> 21) & 4294967295L) + (var3 & 4294967295L);
      long var98;
      var7 = (((var98 = (var7 & 4294967295L) + (var9 & 4294967295L ^ var3 & 4294967295L ^ var5 & 4294967295L) + (spr_u201C_[46] & 4294967295L) + (this.spr_u2020_[15] & 4294967295L)) << 16 & 4294967295L | (var98 & 4294967295L) >> 16) & 4294967295L) + (var9 & 4294967295L);
      long var66;
      var5 = (((var66 = (var5 & 4294967295L) + (var7 & 4294967295L ^ var9 & 4294967295L ^ var3 & 4294967295L) + (spr_u201C_[47] & 4294967295L) + (this.spr_u2020_[2] & 4294967295L)) << 23 & 4294967295L | (var66 & 4294967295L) >> 9) & 4294967295L) + (var7 & 4294967295L);
      long var36;
      var3 = (((var36 = (var3 & 4294967295L) + ((~(var9 & 4294967295L) | var5 & 4294967295L) ^ var7 & 4294967295L) + (spr_u201C_[48] & 4294967295L) + (this.spr_u2020_[0] & 4294967295L)) << 6 & 4294967295L | (var36 & 4294967295L) >> 26) & 4294967295L) + (var5 & 4294967295L);
      long var132;
      var9 = (((var132 = (var9 & 4294967295L) + ((~(var7 & 4294967295L) | var3 & 4294967295L) ^ var5 & 4294967295L) + (spr_u201C_[49] & 4294967295L) + (this.spr_u2020_[7] & 4294967295L)) << 10 & 4294967295L | (var132 & 4294967295L) >> 22) & 4294967295L) + (var3 & 4294967295L);
      long var100;
      var7 = (((var100 = (var7 & 4294967295L) + ((~(var5 & 4294967295L) | var9 & 4294967295L) ^ var3 & 4294967295L) + (spr_u201C_[50] & 4294967295L) + (this.spr_u2020_[14] & 4294967295L)) << 15 & 4294967295L | (var100 & 4294967295L) >> 17) & 4294967295L) + (var9 & 4294967295L);
      long var68;
      var5 = (((var68 = (var5 & 4294967295L) + ((~(var3 & 4294967295L) | var7 & 4294967295L) ^ var9 & 4294967295L) + (spr_u201C_[51] & 4294967295L) + (this.spr_u2020_[5] & 4294967295L)) << 21 & 4294967295L | (var68 & 4294967295L) >> 11) & 4294967295L) + (var7 & 4294967295L);
      long var38;
      var3 = (((var38 = (var3 & 4294967295L) + ((~(var9 & 4294967295L) | var5 & 4294967295L) ^ var7 & 4294967295L) + (spr_u201C_[52] & 4294967295L) + (this.spr_u2020_[12] & 4294967295L)) << 6 & 4294967295L | (var38 & 4294967295L) >> 26) & 4294967295L) + (var5 & 4294967295L);
      long var134;
      var9 = (((var134 = (var9 & 4294967295L) + ((~(var7 & 4294967295L) | var3 & 4294967295L) ^ var5 & 4294967295L) + (spr_u201C_[53] & 4294967295L) + (this.spr_u2020_[3] & 4294967295L)) << 10 & 4294967295L | (var134 & 4294967295L) >> 22) & 4294967295L) + (var3 & 4294967295L);
      long var102;
      var7 = (((var102 = (var7 & 4294967295L) + ((~(var5 & 4294967295L) | var9 & 4294967295L) ^ var3 & 4294967295L) + (spr_u201C_[54] & 4294967295L) + (this.spr_u2020_[10] & 4294967295L)) << 15 & 4294967295L | (var102 & 4294967295L) >> 17) & 4294967295L) + (var9 & 4294967295L);
      long var70;
      var5 = (((var70 = (var5 & 4294967295L) + ((~(var3 & 4294967295L) | var7 & 4294967295L) ^ var9 & 4294967295L) + (spr_u201C_[55] & 4294967295L) + (this.spr_u2020_[1] & 4294967295L)) << 21 & 4294967295L | (var70 & 4294967295L) >> 11) & 4294967295L) + (var7 & 4294967295L);
      long var40;
      var3 = (((var40 = (var3 & 4294967295L) + ((~(var9 & 4294967295L) | var5 & 4294967295L) ^ var7 & 4294967295L) + (spr_u201C_[56] & 4294967295L) + (this.spr_u2020_[8] & 4294967295L)) << 6 & 4294967295L | (var40 & 4294967295L) >> 26) & 4294967295L) + (var5 & 4294967295L);
      long var136;
      var9 = (((var136 = (var9 & 4294967295L) + ((~(var7 & 4294967295L) | var3 & 4294967295L) ^ var5 & 4294967295L) + (spr_u201C_[57] & 4294967295L) + (this.spr_u2020_[15] & 4294967295L)) << 10 & 4294967295L | (var136 & 4294967295L) >> 22) & 4294967295L) + (var3 & 4294967295L);
      long var104;
      var7 = (((var104 = (var7 & 4294967295L) + ((~(var5 & 4294967295L) | var9 & 4294967295L) ^ var3 & 4294967295L) + (spr_u201C_[58] & 4294967295L) + (this.spr_u2020_[6] & 4294967295L)) << 15 & 4294967295L | (var104 & 4294967295L) >> 17) & 4294967295L) + (var9 & 4294967295L);
      long var72;
      var5 = (((var72 = (var5 & 4294967295L) + ((~(var3 & 4294967295L) | var7 & 4294967295L) ^ var9 & 4294967295L) + (spr_u201C_[59] & 4294967295L) + (this.spr_u2020_[13] & 4294967295L)) << 21 & 4294967295L | (var72 & 4294967295L) >> 11) & 4294967295L) + (var7 & 4294967295L);
      long var42;
      var3 = (((var42 = (var3 & 4294967295L) + ((~(var9 & 4294967295L) | var5 & 4294967295L) ^ var7 & 4294967295L) + (spr_u201C_[60] & 4294967295L) + (this.spr_u2020_[4] & 4294967295L)) << 6 & 4294967295L | (var42 & 4294967295L) >> 26) & 4294967295L) + (var5 & 4294967295L);
      long var138;
      var9 = (((var138 = (var9 & 4294967295L) + ((~(var7 & 4294967295L) | var3 & 4294967295L) ^ var5 & 4294967295L) + (spr_u201C_[61] & 4294967295L) + (this.spr_u2020_[11] & 4294967295L)) << 10 & 4294967295L | (var138 & 4294967295L) >> 22) & 4294967295L) + (var3 & 4294967295L);
      long var106;
      var7 = (((var106 = (var7 & 4294967295L) + ((~(var5 & 4294967295L) | var9 & 4294967295L) ^ var3 & 4294967295L) + (spr_u201C_[62] & 4294967295L) + (this.spr_u2020_[2] & 4294967295L)) << 15 & 4294967295L | (var106 & 4294967295L) >> 17) & 4294967295L) + (var9 & 4294967295L);
      long var74;
      var5 = (((var74 = (var5 & 4294967295L) + ((~(var3 & 4294967295L) | var7 & 4294967295L) ^ var9 & 4294967295L) + (spr_u201C_[63] & 4294967295L) + (this.spr_u2020_[9] & 4294967295L)) << 21 & 4294967295L | (var74 & 4294967295L) >> 11) & 4294967295L) + (var7 & 4294967295L);
      this.spr_u2026_[0] = (this.spr_u2026_[0] & 4294967295L) + (var3 & 4294967295L);
      this.spr_u2026_[1] = (this.spr_u2026_[1] & 4294967295L) + (var5 & 4294967295L);
      this.spr_u2026_[2] = (this.spr_u2026_[2] & 4294967295L) + (var7 & 4294967295L);
      this.spr_u2026_[3] = (this.spr_u2026_[3] & 4294967295L) + (var9 & 4294967295L);
   }

   private void spr_u2102__u222C__uFEFF__u2014_(byte[] arg0, int arg1, int arg2) {
      long recoveredValue0 = ((com.spire.presentation.packages.sprwaia)(this)).spr_u203C_;
      long recoveredValue1 = (long)(arg2);
      long recoveredValue2 = (recoveredValue0 + recoveredValue1);
      long recoveredValue3 = recoveredValue2;
      long recoveredValue4 = (recoveredValue3 % 64L);
      long recoveredValue5 = (56L - recoveredValue4);
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = recoveredValue6;
      if (recoveredValue6 >= 1) {
         int recoveredValue8 = (arg2 + recoveredValue7);
         int recoveredValue9 = (recoveredValue8 + 8);
         byte[] recoveredValue10 = new byte[recoveredValue9];
         byte[] recoveredValue11 = recoveredValue10;
         int recoveredValue12 = 0;
         int recoveredValue13 = (int)(recoveredValue12);
         int recoveredValue14 = (int)(0);
         looprecoveredValue15: while (true) {
            if (recoveredValue14 >= arg2) {
               recoveredValue11[arg2] = (byte)(-128);
               int recoveredValue16 = (arg2 + 1);
               int recoveredValue17 = recoveredValue16;
               int recoveredValue18 = (int)(recoveredValue17);
               int recoveredValue19 = (int)(recoveredValue16);
               looprecoveredValue20: while (true) {
                  int recoveredValue21 = (arg2 + recoveredValue7);
                  if (recoveredValue19 >= recoveredValue21) {
                     long recoveredValue22 = (recoveredValue3 << 3);
                     long recoveredValue23 = recoveredValue22;
                     int recoveredValue24 = (arg2 + recoveredValue7);
                     ((com.spire.presentation.packages.sprwaia)(this)).spr_u2508__u222C__uFEFF__u2014_((long)(recoveredValue23), (byte[])(recoveredValue11), (int)(recoveredValue24));
                     this.spr_u2327__u21A1_((byte[])(recoveredValue11), (int)(0));
                     int recoveredValue25 = (arg2 + recoveredValue7);
                     int recoveredValue26 = (recoveredValue25 + 8);
                     if (recoveredValue26 != 128) {
                        return;
                     } else {
                        this.spr_u2327__u21A1_((byte[])(recoveredValue11), (int)(64));
                        return;
                     }
                  } else {
                     int recoveredValue27 = recoveredValue18 + (1);
                     recoveredValue11[recoveredValue18] = (byte)(0);
                     int recoveredValue28 = (int)(recoveredValue27);
                     int recoveredValue29 = (int)(recoveredValue27);
                     recoveredValue18 = recoveredValue28;
                     recoveredValue19 = recoveredValue29;
                     continue looprecoveredValue20;
                  }
               }
            } else {
               int recoveredValue30 = (recoveredValue13 + arg1);
               byte recoveredValue31 = arg0[recoveredValue30];
               int recoveredValue32 = recoveredValue13 + (1);
               recoveredValue11[recoveredValue13] = recoveredValue31;
               int recoveredValue33 = (int)(recoveredValue32);
               int recoveredValue34 = (int)(recoveredValue32);
               recoveredValue13 = recoveredValue33;
               recoveredValue14 = recoveredValue34;
               continue looprecoveredValue15;
            }
         }
      } else {
         int recoveredValue35 = recoveredValue7 + (64);
         int recoveredValue36 = (arg2 + recoveredValue35);
         int recoveredValue37 = (recoveredValue36 + 8);
         byte[] recoveredValue38 = new byte[recoveredValue37];
         byte[] recoveredValue39 = recoveredValue38;
         int recoveredValue40 = 0;
         int recoveredValue41 = (int)(recoveredValue40);
         int recoveredValue42 = (int)(0);
         looprecoveredValue43: while (true) {
            if (recoveredValue42 >= arg2) {
               recoveredValue39[arg2] = (byte)(-128);
               int recoveredValue44 = (arg2 + 1);
               int recoveredValue45 = recoveredValue44;
               int recoveredValue46 = (int)(recoveredValue45);
               int recoveredValue47 = (int)(recoveredValue44);
               looprecoveredValue48: while (true) {
                  int recoveredValue49 = (arg2 + recoveredValue35);
                  if (recoveredValue47 >= recoveredValue49) {
                     long recoveredValue50 = (recoveredValue3 << 3);
                     long recoveredValue51 = recoveredValue50;
                     int recoveredValue52 = (arg2 + recoveredValue35);
                     ((com.spire.presentation.packages.sprwaia)(this)).spr_u2508__u222C__uFEFF__u2014_((long)(recoveredValue51), (byte[])(recoveredValue39), (int)(recoveredValue52));
                     this.spr_u2327__u21A1_((byte[])(recoveredValue39), (int)(0));
                     int recoveredValue53 = (arg2 + recoveredValue35);
                     int recoveredValue54 = (recoveredValue53 + 8);
                     if (recoveredValue54 != 128) {
                        return;
                     } else {
                        this.spr_u2327__u21A1_((byte[])(recoveredValue39), (int)(64));
                        return;
                     }
                  } else {
                     int recoveredValue55 = recoveredValue46 + (1);
                     recoveredValue39[recoveredValue46] = (byte)(0);
                     int recoveredValue56 = (int)(recoveredValue55);
                     int recoveredValue57 = (int)(recoveredValue55);
                     recoveredValue46 = recoveredValue56;
                     recoveredValue47 = recoveredValue57;
                     continue looprecoveredValue48;
                  }
               }
            } else {
               int recoveredValue58 = (recoveredValue41 + arg1);
               byte recoveredValue59 = arg0[recoveredValue58];
               int recoveredValue60 = recoveredValue41 + (1);
               recoveredValue39[recoveredValue41] = recoveredValue59;
               int recoveredValue61 = (int)(recoveredValue60);
               int recoveredValue62 = (int)(recoveredValue60);
               recoveredValue41 = recoveredValue61;
               recoveredValue42 = recoveredValue62;
               continue looprecoveredValue43;
            }
         }
      }
   }
}
