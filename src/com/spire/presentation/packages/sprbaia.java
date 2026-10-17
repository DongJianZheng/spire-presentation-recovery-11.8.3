package com.spire.presentation.packages;

public class sprbaia {
   private static final int spr_u2018_ = 64;
   private long[] spr_u2020_;
   private long[] spr_u2026_;
   private long spr_u203C_;
   private int spr_u201D_;
   private byte[] spr_u2031_;

   public void spr_u2508__u222C__uFEFF__u2014_/* $VF was: spr┈∬﻿— */(long i, byte[] abyte, int j) {
      int k3 = j;
      long l3 = i >> 56;
      j++;
      abyte[k3] = (byte)l3;
      int j3 = j;
      long l1 = i >> 48;
      j++;
      abyte[j3] = (byte)l1;
      int i3 = j;
      long k1 = i >> 40;
      j++;
      abyte[i3] = (byte)k1;
      int l2 = j;
      long j1 = i >> 32;
      j++;
      abyte[l2] = (byte)j1;
      int k2 = j;
      long i1 = i >> 24;
      j++;
      abyte[k2] = (byte)i1;
      int j2 = j;
      long l = i >> 16;
      j++;
      abyte[j2] = (byte)l;
      int i2 = j;
      long k = i >> 8;
      j++;
      abyte[i2] = (byte)k;
      abyte[j] = (byte)i;
   }

   public void spr_u250A__u2018_/* $VF was: spr┊‘ */() {
      this.spr_u203C_ = 0L;
      this.spr_u201D_ = 0;
      this.spr_u2020_[0] = 1732584193L;
      this.spr_u2020_[1] = 4023233417L;
      this.spr_u2020_[2] = 2562383102L;
      this.spr_u2020_[3] = 271733878L;
      this.spr_u2020_[4] = 3285377520L;
   }

   public void spr_u2504__u215C_/* $VF was: spr┄⅜ */(byte[] abyte, int i, int j) {
      if (this.spr_u201D_ != 0) {
         if (j < 64 - this.spr_u201D_) {
            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), this.spr_u201D_, j);
            this.spr_u201D_ += j;
            return;
         }

         int k = 64 - this.spr_u201D_;
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), this.spr_u201D_, k);
         this.spr_u2476__u222C__uFEFF__u2014_/* $VF was: spr⑶∬﻿— */(this.spr_u2031_, 0L);
         this.spr_u201D_ = 0;
         i += k;
         j -= k;
      }

      byte b0;
      for (byte b1 = b0 = 0; b1 < j - j % 64; b1 = b0) {
         byte b2 = b0;
         b0 += 64;
         this.spr_u2476__u222C__uFEFF__u2014_/* $VF was: spr⑶∬﻿— */(abyte, i + b2);
      }

      if (j % 64 != 0) {
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
            sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), j - j % 64 + i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), 0, j % 64
         );
         this.spr_u201D_ = j % 64;
      }
   }

   public byte[] spr_u2524__u215B_/* $VF was: spr┤⅛ */() {
      byte[] abyte1 = new byte[20];
      byte b0 = 1;
      byte[] abyte = abyte1;
      int k = 0;
      this.spr_u2102__u222C__uFEFF__u2014_/* $VF was: sprℂ∬﻿— */(this.spr_u2031_, 0, this.spr_u201D_);

      int j;
      for (int i = 0; k < 5; k = ++i) {
         for (int l = j = 0; l < 4; l = j) {
            int i1 = i * 4 + j;
            b0 = (byte)((this.spr_u2020_[i] & 4294967295L) >> 8 * (3 - j));
            j++;
            abyte[i1] = b0;
         }
      }

      return abyte;
   }

   public sprbaia() {
      long[] along1 = new long[5];
      boolean flag2 = true;
      this.spr_u2020_ = along1;
      byte[] abyte = new byte[64];
      boolean flag1 = true;
      this.spr_u2031_ = abyte;
      long[] along = new long[80];
      boolean flag = true;
      this.spr_u2026_ = along;
      this.spr_u250A__u2018_/* $VF was: spr┊‘ */();
   }

   private void spr_u2476__u222C__uFEFF__u2014_(byte[] arg0, long arg1) {
      this.spr_u203C_ += 64L;
      long[] var14 = this.spr_u2020_;
      long[] var15 = this.spr_u2026_;
      spr_u257E__u222C__uFEFF__u2014_(var15, arg0, arg1);
      spr_u2501__u222C__uFEFF__u2014_(var15);
      long var4 = var14[0];
      long var6 = var14[1];
      long var8 = var14[2];
      long var10 = var14[3];
      long var12 = var14[4];

      int var16;
      for(int var10000 = var16 = 0; var10000 < 20; var10000 = var16) {
         long var33 = (var12 & 4294967295L) + (var4 << 5 & 4294967295L | (var4 & 4294967295L) >> 27) + ((var8 & 4294967295L ^ var10 & 4294967295L) & var6 & 4294967295L ^ var10 & 4294967295L) + 1518500249L + (var15[var16] & 4294967295L);
         long var21 = var6 << 30 & 4294967295L | (var6 & 4294967295L) >> 2;
         long var29 = (var10 & 4294967295L) + (var33 << 5 & 4294967295L | (var33 & 4294967295L) >> 27) + ((var21 & 4294967295L ^ var8 & 4294967295L) & var4 & 4294967295L ^ var8 & 4294967295L) + 1518500249L + (var15[var16 + 1] & 4294967295L);
         var4 = var4 << 30 & 4294967295L | (var4 & 4294967295L) >> 2;
         var8 = (var8 & 4294967295L) + (var29 << 5 & 4294967295L | (var29 & 4294967295L) >> 27) + ((var4 & 4294967295L ^ var21 & 4294967295L) & var33 & 4294967295L ^ var21 & 4294967295L) + 1518500249L + (var15[var16 + 2] & 4294967295L);
         var12 = var33 << 30 & 4294967295L | (var33 & 4294967295L) >> 2;
         var6 = (var21 & 4294967295L) + (var8 << 5 & 4294967295L | (var8 & 4294967295L) >> 27) + ((var12 & 4294967295L ^ var4 & 4294967295L) & var29 & 4294967295L ^ var4 & 4294967295L) + 1518500249L + (var15[var16 + 3] & 4294967295L);
         var10 = var29 << 30 & 4294967295L | (var29 & 4294967295L) >> 2;
         var4 = (var4 & 4294967295L) + (var6 << 5 & 4294967295L | (var6 & 4294967295L) >> 27) + ((var10 & 4294967295L ^ var12 & 4294967295L) & var8 & 4294967295L ^ var12 & 4294967295L) + 1518500249L + (var15[var16 + 4] & 4294967295L);
         long var37 = var8 << 30 & 4294967295L;
         long var10001 = var8 & 4294967295L;
         var16 += 5;
         var8 = var37 | var10001 >> 2;
      }

      for(int var38 = var16; var38 < 40; var38 = var16) {
         long var34 = (var12 & 4294967295L) + (var4 << 5 & 4294967295L | (var4 & 4294967295L) >> 27) + (var6 & 4294967295L ^ var8 & 4294967295L ^ var10 & 4294967295L) + 1859775393L + (var15[var16] & 4294967295L);
         long var22 = var6 << 30 & 4294967295L | (var6 & 4294967295L) >> 2;
         long var30 = (var10 & 4294967295L) + (var34 << 5 & 4294967295L | (var34 & 4294967295L) >> 27) + (var4 & 4294967295L ^ var22 & 4294967295L ^ var8 & 4294967295L) + 1859775393L + (var15[var16 + 1] & 4294967295L);
         var4 = var4 << 30 & 4294967295L | (var4 & 4294967295L) >> 2;
         var8 = (var8 & 4294967295L) + (var30 << 5 & 4294967295L | (var30 & 4294967295L) >> 27) + (var34 & 4294967295L ^ var4 & 4294967295L ^ var22 & 4294967295L) + 1859775393L + (var15[var16 + 2] & 4294967295L);
         var12 = var34 << 30 & 4294967295L | (var34 & 4294967295L) >> 2;
         var6 = (var22 & 4294967295L) + (var8 << 5 & 4294967295L | (var8 & 4294967295L) >> 27) + (var30 & 4294967295L ^ var12 & 4294967295L ^ var4 & 4294967295L) + 1859775393L + (var15[var16 + 3] & 4294967295L);
         var10 = var30 << 30 & 4294967295L | (var30 & 4294967295L) >> 2;
         var4 = (var4 & 4294967295L) + (var6 << 5 & 4294967295L | (var6 & 4294967295L) >> 27) + (var8 & 4294967295L ^ var10 & 4294967295L ^ var12 & 4294967295L) + 1859775393L + (var15[var16 + 4] & 4294967295L);
         long var39 = var8 << 30 & 4294967295L;
         long var44 = var8 & 4294967295L;
         var16 += 5;
         var8 = var39 | var44 >> 2;
      }

      for(int var40 = var16; var40 < 60; var40 = var16) {
         long var35 = (var12 & 4294967295L) + (var4 << 5 & 4294967295L | (var4 & 4294967295L) >> 27) + (var6 & 4294967295L & var8 & 4294967295L | var6 & 4294967295L & var10 & 4294967295L | var8 & 4294967295L & var10 & 4294967295L) + 2400959708L + (var15[var16] & 4294967295L);
         long var23 = var6 << 30 & 4294967295L | (var6 & 4294967295L) >> 2;
         long var31 = (var10 & 4294967295L) + (var35 << 5 & 4294967295L | (var35 & 4294967295L) >> 27) + (var4 & 4294967295L & var23 & 4294967295L | var4 & 4294967295L & var8 & 4294967295L | var23 & 4294967295L & var8 & 4294967295L) + 2400959708L + (var15[var16 + 1] & 4294967295L);
         var4 = var4 << 30 & 4294967295L | (var4 & 4294967295L) >> 2;
         var8 = (var8 & 4294967295L) + (var31 << 5 & 4294967295L | (var31 & 4294967295L) >> 27) + (var35 & 4294967295L & var4 & 4294967295L | var35 & 4294967295L & var23 & 4294967295L | var4 & 4294967295L & var23 & 4294967295L) + 2400959708L + (var15[var16 + 2] & 4294967295L);
         var12 = var35 << 30 & 4294967295L | (var35 & 4294967295L) >> 2;
         var6 = (var23 & 4294967295L) + (var8 << 5 & 4294967295L | (var8 & 4294967295L) >> 27) + (var31 & 4294967295L & var12 & 4294967295L | var31 & 4294967295L & var4 & 4294967295L | var12 & 4294967295L & var4 & 4294967295L) + 2400959708L + (var15[var16 + 3] & 4294967295L);
         var10 = var31 << 30 & 4294967295L | (var31 & 4294967295L) >> 2;
         var4 = (var4 & 4294967295L) + (var6 << 5 & 4294967295L | (var6 & 4294967295L) >> 27) + (var8 & 4294967295L & var10 & 4294967295L | var8 & 4294967295L & var12 & 4294967295L | var10 & 4294967295L & var12 & 4294967295L) + 2400959708L + (var15[var16 + 4] & 4294967295L);
         long var41 = var8 << 30 & 4294967295L;
         long var45 = var8 & 4294967295L;
         var16 += 5;
         var8 = var41 | var45 >> 2;
      }

      for(int var42 = var16; var42 < 80; var42 = var16) {
         long var36 = (var12 & 4294967295L) + (var4 << 5 & 4294967295L | (var4 & 4294967295L) >> 27) + (var6 & 4294967295L ^ var8 & 4294967295L ^ var10 & 4294967295L) + 3395469782L + (var15[var16] & 4294967295L);
         long var24 = var6 << 30 & 4294967295L | (var6 & 4294967295L) >> 2;
         long var32 = (var10 & 4294967295L) + (var36 << 5 & 4294967295L | (var36 & 4294967295L) >> 27) + (var4 & 4294967295L ^ var24 & 4294967295L ^ var8 & 4294967295L) + 3395469782L + (var15[var16 + 1] & 4294967295L);
         var4 = var4 << 30 & 4294967295L | (var4 & 4294967295L) >> 2;
         var8 = (var8 & 4294967295L) + (var32 << 5 & 4294967295L | (var32 & 4294967295L) >> 27) + (var36 & 4294967295L ^ var4 & 4294967295L ^ var24 & 4294967295L) + 3395469782L + (var15[var16 + 2] & 4294967295L);
         var12 = var36 << 30 & 4294967295L | (var36 & 4294967295L) >> 2;
         var6 = (var24 & 4294967295L) + (var8 << 5 & 4294967295L | (var8 & 4294967295L) >> 27) + (var32 & 4294967295L ^ var12 & 4294967295L ^ var4 & 4294967295L) + 3395469782L + (var15[var16 + 3] & 4294967295L);
         var10 = var32 << 30 & 4294967295L | (var32 & 4294967295L) >> 2;
         var4 = (var4 & 4294967295L) + (var6 << 5 & 4294967295L | (var6 & 4294967295L) >> 27) + (var8 & 4294967295L ^ var10 & 4294967295L ^ var12 & 4294967295L) + 3395469782L + (var15[var16 + 4] & 4294967295L);
         long var43 = var8 << 30 & 4294967295L;
         long var46 = var8 & 4294967295L;
         var16 += 5;
         var8 = var43 | var46 >> 2;
      }

      var14[0] = (var14[0] & 4294967295L) + (var4 & 4294967295L);
      var14[1] = (var14[1] & 4294967295L) + (var6 & 4294967295L);
      var14[2] = (var14[2] & 4294967295L) + (var8 & 4294967295L);
      var14[3] = (var14[3] & 4294967295L) + (var10 & 4294967295L);
      var14[4] = (var14[4] & 4294967295L) + (var12 & 4294967295L);
   }

   private static void spr_u257E__u222C__uFEFF__u2014_(long[] arg0, byte[] arg1, long arg2) {
      long recoveredValue0 = (arg2 & 4294967295L);
      long recoveredValue1 = (recoveredValue0 + 0L);
      int recoveredValue2 = (int)(recoveredValue1);
      byte recoveredValue3 = arg1[recoveredValue2];
      int recoveredValue4 = (recoveredValue3 & 255);
      int recoveredValue5 = (recoveredValue4 << 24);
      long recoveredValue6 = (arg2 & 4294967295L);
      long recoveredValue7 = (recoveredValue6 + 1L);
      int recoveredValue8 = (int)(recoveredValue7);
      byte recoveredValue9 = arg1[recoveredValue8];
      int recoveredValue10 = (recoveredValue9 & 255);
      int recoveredValue11 = (recoveredValue10 << 16);
      int recoveredValue12 = (recoveredValue5 | recoveredValue11);
      long recoveredValue13 = (arg2 & 4294967295L);
      long recoveredValue14 = (recoveredValue13 + 2L);
      int recoveredValue15 = (int)(recoveredValue14);
      byte recoveredValue16 = arg1[recoveredValue15];
      int recoveredValue17 = (recoveredValue16 & 255);
      int recoveredValue18 = (recoveredValue17 << 8);
      int recoveredValue19 = (recoveredValue12 | recoveredValue18);
      long recoveredValue20 = (arg2 & 4294967295L);
      long recoveredValue21 = (recoveredValue20 + 3L);
      int recoveredValue22 = (int)(recoveredValue21);
      byte recoveredValue23 = arg1[recoveredValue22];
      int recoveredValue24 = (recoveredValue23 & 255);
      int recoveredValue25 = (recoveredValue19 | recoveredValue24);
      long recoveredValue26 = (long)(recoveredValue25);
      arg0[0] = recoveredValue26;
      long recoveredValue28 = (arg2 & 4294967295L);
      long recoveredValue29 = (recoveredValue28 + 4L);
      int recoveredValue30 = (int)(recoveredValue29);
      byte recoveredValue31 = arg1[recoveredValue30];
      int recoveredValue32 = (recoveredValue31 & 255);
      int recoveredValue33 = (recoveredValue32 << 24);
      long recoveredValue34 = (arg2 & 4294967295L);
      long recoveredValue35 = (recoveredValue34 + 5L);
      int recoveredValue36 = (int)(recoveredValue35);
      byte recoveredValue37 = arg1[recoveredValue36];
      int recoveredValue38 = (recoveredValue37 & 255);
      int recoveredValue39 = (recoveredValue38 << 16);
      int recoveredValue40 = (recoveredValue33 | recoveredValue39);
      long recoveredValue41 = (arg2 & 4294967295L);
      long recoveredValue42 = (recoveredValue41 + 6L);
      int recoveredValue43 = (int)(recoveredValue42);
      byte recoveredValue44 = arg1[recoveredValue43];
      int recoveredValue45 = (recoveredValue44 & 255);
      int recoveredValue46 = (recoveredValue45 << 8);
      int recoveredValue47 = (recoveredValue40 | recoveredValue46);
      long recoveredValue48 = (arg2 & 4294967295L);
      long recoveredValue49 = (recoveredValue48 + 7L);
      int recoveredValue50 = (int)(recoveredValue49);
      byte recoveredValue51 = arg1[recoveredValue50];
      int recoveredValue52 = (recoveredValue51 & 255);
      int recoveredValue53 = (recoveredValue47 | recoveredValue52);
      long recoveredValue54 = (long)(recoveredValue53);
      arg0[1] = recoveredValue54;
      long recoveredValue56 = (arg2 & 4294967295L);
      long recoveredValue57 = (recoveredValue56 + 8L);
      int recoveredValue58 = (int)(recoveredValue57);
      byte recoveredValue59 = arg1[recoveredValue58];
      int recoveredValue60 = (recoveredValue59 & 255);
      int recoveredValue61 = (recoveredValue60 << 24);
      long recoveredValue62 = (arg2 & 4294967295L);
      long recoveredValue63 = (recoveredValue62 + 9L);
      int recoveredValue64 = (int)(recoveredValue63);
      byte recoveredValue65 = arg1[recoveredValue64];
      int recoveredValue66 = (recoveredValue65 & 255);
      int recoveredValue67 = (recoveredValue66 << 16);
      int recoveredValue68 = (recoveredValue61 | recoveredValue67);
      long recoveredValue69 = (arg2 & 4294967295L);
      long recoveredValue70 = (recoveredValue69 + 10L);
      int recoveredValue71 = (int)(recoveredValue70);
      byte recoveredValue72 = arg1[recoveredValue71];
      int recoveredValue73 = (recoveredValue72 & 255);
      int recoveredValue74 = (recoveredValue73 << 8);
      int recoveredValue75 = (recoveredValue68 | recoveredValue74);
      long recoveredValue76 = (arg2 & 4294967295L);
      long recoveredValue77 = (recoveredValue76 + 11L);
      int recoveredValue78 = (int)(recoveredValue77);
      byte recoveredValue79 = arg1[recoveredValue78];
      int recoveredValue80 = (recoveredValue79 & 255);
      int recoveredValue81 = (recoveredValue75 | recoveredValue80);
      long recoveredValue82 = (long)(recoveredValue81);
      arg0[2] = recoveredValue82;
      long recoveredValue84 = (arg2 & 4294967295L);
      long recoveredValue85 = (recoveredValue84 + 12L);
      int recoveredValue86 = (int)(recoveredValue85);
      byte recoveredValue87 = arg1[recoveredValue86];
      int recoveredValue88 = (recoveredValue87 & 255);
      int recoveredValue89 = (recoveredValue88 << 24);
      long recoveredValue90 = (arg2 & 4294967295L);
      long recoveredValue91 = (recoveredValue90 + 13L);
      int recoveredValue92 = (int)(recoveredValue91);
      byte recoveredValue93 = arg1[recoveredValue92];
      int recoveredValue94 = (recoveredValue93 & 255);
      int recoveredValue95 = (recoveredValue94 << 16);
      int recoveredValue96 = (recoveredValue89 | recoveredValue95);
      long recoveredValue97 = (arg2 & 4294967295L);
      long recoveredValue98 = (recoveredValue97 + 14L);
      int recoveredValue99 = (int)(recoveredValue98);
      byte recoveredValue100 = arg1[recoveredValue99];
      int recoveredValue101 = (recoveredValue100 & 255);
      int recoveredValue102 = (recoveredValue101 << 8);
      int recoveredValue103 = (recoveredValue96 | recoveredValue102);
      long recoveredValue104 = (arg2 & 4294967295L);
      long recoveredValue105 = (recoveredValue104 + 15L);
      int recoveredValue106 = (int)(recoveredValue105);
      byte recoveredValue107 = arg1[recoveredValue106];
      int recoveredValue108 = (recoveredValue107 & 255);
      int recoveredValue109 = (recoveredValue103 | recoveredValue108);
      long recoveredValue110 = (long)(recoveredValue109);
      arg0[3] = recoveredValue110;
      long recoveredValue112 = (arg2 & 4294967295L);
      long recoveredValue113 = (recoveredValue112 + 16L);
      int recoveredValue114 = (int)(recoveredValue113);
      byte recoveredValue115 = arg1[recoveredValue114];
      int recoveredValue116 = (recoveredValue115 & 255);
      int recoveredValue117 = (recoveredValue116 << 24);
      long recoveredValue118 = (arg2 & 4294967295L);
      long recoveredValue119 = (recoveredValue118 + 17L);
      int recoveredValue120 = (int)(recoveredValue119);
      byte recoveredValue121 = arg1[recoveredValue120];
      int recoveredValue122 = (recoveredValue121 & 255);
      int recoveredValue123 = (recoveredValue122 << 16);
      int recoveredValue124 = (recoveredValue117 | recoveredValue123);
      long recoveredValue125 = (arg2 & 4294967295L);
      long recoveredValue126 = (recoveredValue125 + 18L);
      int recoveredValue127 = (int)(recoveredValue126);
      byte recoveredValue128 = arg1[recoveredValue127];
      int recoveredValue129 = (recoveredValue128 & 255);
      int recoveredValue130 = (recoveredValue129 << 8);
      int recoveredValue131 = (recoveredValue124 | recoveredValue130);
      long recoveredValue132 = (arg2 & 4294967295L);
      long recoveredValue133 = (recoveredValue132 + 19L);
      int recoveredValue134 = (int)(recoveredValue133);
      byte recoveredValue135 = arg1[recoveredValue134];
      int recoveredValue136 = (recoveredValue135 & 255);
      int recoveredValue137 = (recoveredValue131 | recoveredValue136);
      long recoveredValue138 = (long)(recoveredValue137);
      arg0[4] = recoveredValue138;
      long recoveredValue140 = (arg2 & 4294967295L);
      long recoveredValue141 = (recoveredValue140 + 20L);
      int recoveredValue142 = (int)(recoveredValue141);
      byte recoveredValue143 = arg1[recoveredValue142];
      int recoveredValue144 = (recoveredValue143 & 255);
      int recoveredValue145 = (recoveredValue144 << 24);
      long recoveredValue146 = (arg2 & 4294967295L);
      long recoveredValue147 = (recoveredValue146 + 21L);
      int recoveredValue148 = (int)(recoveredValue147);
      byte recoveredValue149 = arg1[recoveredValue148];
      int recoveredValue150 = (recoveredValue149 & 255);
      int recoveredValue151 = (recoveredValue150 << 16);
      int recoveredValue152 = (recoveredValue145 | recoveredValue151);
      long recoveredValue153 = (arg2 & 4294967295L);
      long recoveredValue154 = (recoveredValue153 + 22L);
      int recoveredValue155 = (int)(recoveredValue154);
      byte recoveredValue156 = arg1[recoveredValue155];
      int recoveredValue157 = (recoveredValue156 & 255);
      int recoveredValue158 = (recoveredValue157 << 8);
      int recoveredValue159 = (recoveredValue152 | recoveredValue158);
      long recoveredValue160 = (arg2 & 4294967295L);
      long recoveredValue161 = (recoveredValue160 + 23L);
      int recoveredValue162 = (int)(recoveredValue161);
      byte recoveredValue163 = arg1[recoveredValue162];
      int recoveredValue164 = (recoveredValue163 & 255);
      int recoveredValue165 = (recoveredValue159 | recoveredValue164);
      long recoveredValue166 = (long)(recoveredValue165);
      arg0[5] = recoveredValue166;
      long recoveredValue168 = (arg2 & 4294967295L);
      long recoveredValue169 = (recoveredValue168 + 24L);
      int recoveredValue170 = (int)(recoveredValue169);
      byte recoveredValue171 = arg1[recoveredValue170];
      int recoveredValue172 = (recoveredValue171 & 255);
      int recoveredValue173 = (recoveredValue172 << 24);
      long recoveredValue174 = (arg2 & 4294967295L);
      long recoveredValue175 = (recoveredValue174 + 25L);
      int recoveredValue176 = (int)(recoveredValue175);
      byte recoveredValue177 = arg1[recoveredValue176];
      int recoveredValue178 = (recoveredValue177 & 255);
      int recoveredValue179 = (recoveredValue178 << 16);
      int recoveredValue180 = (recoveredValue173 | recoveredValue179);
      long recoveredValue181 = (arg2 & 4294967295L);
      long recoveredValue182 = (recoveredValue181 + 26L);
      int recoveredValue183 = (int)(recoveredValue182);
      byte recoveredValue184 = arg1[recoveredValue183];
      int recoveredValue185 = (recoveredValue184 & 255);
      int recoveredValue186 = (recoveredValue185 << 8);
      int recoveredValue187 = (recoveredValue180 | recoveredValue186);
      long recoveredValue188 = (arg2 & 4294967295L);
      long recoveredValue189 = (recoveredValue188 + 27L);
      int recoveredValue190 = (int)(recoveredValue189);
      byte recoveredValue191 = arg1[recoveredValue190];
      int recoveredValue192 = (recoveredValue191 & 255);
      int recoveredValue193 = (recoveredValue187 | recoveredValue192);
      long recoveredValue194 = (long)(recoveredValue193);
      arg0[6] = recoveredValue194;
      long recoveredValue196 = (arg2 & 4294967295L);
      long recoveredValue197 = (recoveredValue196 + 28L);
      int recoveredValue198 = (int)(recoveredValue197);
      byte recoveredValue199 = arg1[recoveredValue198];
      int recoveredValue200 = (recoveredValue199 & 255);
      int recoveredValue201 = (recoveredValue200 << 24);
      long recoveredValue202 = (arg2 & 4294967295L);
      long recoveredValue203 = (recoveredValue202 + 29L);
      int recoveredValue204 = (int)(recoveredValue203);
      byte recoveredValue205 = arg1[recoveredValue204];
      int recoveredValue206 = (recoveredValue205 & 255);
      int recoveredValue207 = (recoveredValue206 << 16);
      int recoveredValue208 = (recoveredValue201 | recoveredValue207);
      long recoveredValue209 = (arg2 & 4294967295L);
      long recoveredValue210 = (recoveredValue209 + 30L);
      int recoveredValue211 = (int)(recoveredValue210);
      byte recoveredValue212 = arg1[recoveredValue211];
      int recoveredValue213 = (recoveredValue212 & 255);
      int recoveredValue214 = (recoveredValue213 << 8);
      int recoveredValue215 = (recoveredValue208 | recoveredValue214);
      long recoveredValue216 = (arg2 & 4294967295L);
      long recoveredValue217 = (recoveredValue216 + 31L);
      int recoveredValue218 = (int)(recoveredValue217);
      byte recoveredValue219 = arg1[recoveredValue218];
      int recoveredValue220 = (recoveredValue219 & 255);
      int recoveredValue221 = (recoveredValue215 | recoveredValue220);
      long recoveredValue222 = (long)(recoveredValue221);
      arg0[7] = recoveredValue222;
      long recoveredValue224 = (arg2 & 4294967295L);
      long recoveredValue225 = (recoveredValue224 + 32L);
      int recoveredValue226 = (int)(recoveredValue225);
      byte recoveredValue227 = arg1[recoveredValue226];
      int recoveredValue228 = (recoveredValue227 & 255);
      int recoveredValue229 = (recoveredValue228 << 24);
      long recoveredValue230 = (arg2 & 4294967295L);
      long recoveredValue231 = (recoveredValue230 + 33L);
      int recoveredValue232 = (int)(recoveredValue231);
      byte recoveredValue233 = arg1[recoveredValue232];
      int recoveredValue234 = (recoveredValue233 & 255);
      int recoveredValue235 = (recoveredValue234 << 16);
      int recoveredValue236 = (recoveredValue229 | recoveredValue235);
      long recoveredValue237 = (arg2 & 4294967295L);
      long recoveredValue238 = (recoveredValue237 + 34L);
      int recoveredValue239 = (int)(recoveredValue238);
      byte recoveredValue240 = arg1[recoveredValue239];
      int recoveredValue241 = (recoveredValue240 & 255);
      int recoveredValue242 = (recoveredValue241 << 8);
      int recoveredValue243 = (recoveredValue236 | recoveredValue242);
      long recoveredValue244 = (arg2 & 4294967295L);
      long recoveredValue245 = (recoveredValue244 + 35L);
      int recoveredValue246 = (int)(recoveredValue245);
      byte recoveredValue247 = arg1[recoveredValue246];
      int recoveredValue248 = (recoveredValue247 & 255);
      int recoveredValue249 = (recoveredValue243 | recoveredValue248);
      long recoveredValue250 = (long)(recoveredValue249);
      arg0[8] = recoveredValue250;
      long recoveredValue252 = (arg2 & 4294967295L);
      long recoveredValue253 = (recoveredValue252 + 36L);
      int recoveredValue254 = (int)(recoveredValue253);
      byte recoveredValue255 = arg1[recoveredValue254];
      int recoveredValue256 = (recoveredValue255 & 255);
      int recoveredValue257 = (recoveredValue256 << 24);
      long recoveredValue258 = (arg2 & 4294967295L);
      long recoveredValue259 = (recoveredValue258 + 37L);
      int recoveredValue260 = (int)(recoveredValue259);
      byte recoveredValue261 = arg1[recoveredValue260];
      int recoveredValue262 = (recoveredValue261 & 255);
      int recoveredValue263 = (recoveredValue262 << 16);
      int recoveredValue264 = (recoveredValue257 | recoveredValue263);
      long recoveredValue265 = (arg2 & 4294967295L);
      long recoveredValue266 = (recoveredValue265 + 38L);
      int recoveredValue267 = (int)(recoveredValue266);
      byte recoveredValue268 = arg1[recoveredValue267];
      int recoveredValue269 = (recoveredValue268 & 255);
      int recoveredValue270 = (recoveredValue269 << 8);
      int recoveredValue271 = (recoveredValue264 | recoveredValue270);
      long recoveredValue272 = (arg2 & 4294967295L);
      long recoveredValue273 = (recoveredValue272 + 39L);
      int recoveredValue274 = (int)(recoveredValue273);
      byte recoveredValue275 = arg1[recoveredValue274];
      int recoveredValue276 = (recoveredValue275 & 255);
      int recoveredValue277 = (recoveredValue271 | recoveredValue276);
      long recoveredValue278 = (long)(recoveredValue277);
      arg0[9] = recoveredValue278;
      long recoveredValue280 = (arg2 & 4294967295L);
      long recoveredValue281 = (recoveredValue280 + 40L);
      int recoveredValue282 = (int)(recoveredValue281);
      byte recoveredValue283 = arg1[recoveredValue282];
      int recoveredValue284 = (recoveredValue283 & 255);
      int recoveredValue285 = (recoveredValue284 << 24);
      long recoveredValue286 = (arg2 & 4294967295L);
      long recoveredValue287 = (recoveredValue286 + 41L);
      int recoveredValue288 = (int)(recoveredValue287);
      byte recoveredValue289 = arg1[recoveredValue288];
      int recoveredValue290 = (recoveredValue289 & 255);
      int recoveredValue291 = (recoveredValue290 << 16);
      int recoveredValue292 = (recoveredValue285 | recoveredValue291);
      long recoveredValue293 = (arg2 & 4294967295L);
      long recoveredValue294 = (recoveredValue293 + 42L);
      int recoveredValue295 = (int)(recoveredValue294);
      byte recoveredValue296 = arg1[recoveredValue295];
      int recoveredValue297 = (recoveredValue296 & 255);
      int recoveredValue298 = (recoveredValue297 << 8);
      int recoveredValue299 = (recoveredValue292 | recoveredValue298);
      long recoveredValue300 = (arg2 & 4294967295L);
      long recoveredValue301 = (recoveredValue300 + 43L);
      int recoveredValue302 = (int)(recoveredValue301);
      byte recoveredValue303 = arg1[recoveredValue302];
      int recoveredValue304 = (recoveredValue303 & 255);
      int recoveredValue305 = (recoveredValue299 | recoveredValue304);
      long recoveredValue306 = (long)(recoveredValue305);
      arg0[10] = recoveredValue306;
      long recoveredValue308 = (arg2 & 4294967295L);
      long recoveredValue309 = (recoveredValue308 + 44L);
      int recoveredValue310 = (int)(recoveredValue309);
      byte recoveredValue311 = arg1[recoveredValue310];
      int recoveredValue312 = (recoveredValue311 & 255);
      int recoveredValue313 = (recoveredValue312 << 24);
      long recoveredValue314 = (arg2 & 4294967295L);
      long recoveredValue315 = (recoveredValue314 + 45L);
      int recoveredValue316 = (int)(recoveredValue315);
      byte recoveredValue317 = arg1[recoveredValue316];
      int recoveredValue318 = (recoveredValue317 & 255);
      int recoveredValue319 = (recoveredValue318 << 16);
      int recoveredValue320 = (recoveredValue313 | recoveredValue319);
      long recoveredValue321 = (arg2 & 4294967295L);
      long recoveredValue322 = (recoveredValue321 + 46L);
      int recoveredValue323 = (int)(recoveredValue322);
      byte recoveredValue324 = arg1[recoveredValue323];
      int recoveredValue325 = (recoveredValue324 & 255);
      int recoveredValue326 = (recoveredValue325 << 8);
      int recoveredValue327 = (recoveredValue320 | recoveredValue326);
      long recoveredValue328 = (arg2 & 4294967295L);
      long recoveredValue329 = (recoveredValue328 + 47L);
      int recoveredValue330 = (int)(recoveredValue329);
      byte recoveredValue331 = arg1[recoveredValue330];
      int recoveredValue332 = (recoveredValue331 & 255);
      int recoveredValue333 = (recoveredValue327 | recoveredValue332);
      long recoveredValue334 = (long)(recoveredValue333);
      arg0[11] = recoveredValue334;
      long recoveredValue336 = (arg2 & 4294967295L);
      long recoveredValue337 = (recoveredValue336 + 48L);
      int recoveredValue338 = (int)(recoveredValue337);
      byte recoveredValue339 = arg1[recoveredValue338];
      int recoveredValue340 = (recoveredValue339 & 255);
      int recoveredValue341 = (recoveredValue340 << 24);
      long recoveredValue342 = (arg2 & 4294967295L);
      long recoveredValue343 = (recoveredValue342 + 49L);
      int recoveredValue344 = (int)(recoveredValue343);
      byte recoveredValue345 = arg1[recoveredValue344];
      int recoveredValue346 = (recoveredValue345 & 255);
      int recoveredValue347 = (recoveredValue346 << 16);
      int recoveredValue348 = (recoveredValue341 | recoveredValue347);
      long recoveredValue349 = (arg2 & 4294967295L);
      long recoveredValue350 = (recoveredValue349 + 50L);
      int recoveredValue351 = (int)(recoveredValue350);
      byte recoveredValue352 = arg1[recoveredValue351];
      int recoveredValue353 = (recoveredValue352 & 255);
      int recoveredValue354 = (recoveredValue353 << 8);
      int recoveredValue355 = (recoveredValue348 | recoveredValue354);
      long recoveredValue356 = (arg2 & 4294967295L);
      long recoveredValue357 = (recoveredValue356 + 51L);
      int recoveredValue358 = (int)(recoveredValue357);
      byte recoveredValue359 = arg1[recoveredValue358];
      int recoveredValue360 = (recoveredValue359 & 255);
      int recoveredValue361 = (recoveredValue355 | recoveredValue360);
      long recoveredValue362 = (long)(recoveredValue361);
      arg0[12] = recoveredValue362;
      long recoveredValue364 = (arg2 & 4294967295L);
      long recoveredValue365 = (recoveredValue364 + 52L);
      int recoveredValue366 = (int)(recoveredValue365);
      byte recoveredValue367 = arg1[recoveredValue366];
      int recoveredValue368 = (recoveredValue367 & 255);
      int recoveredValue369 = (recoveredValue368 << 24);
      long recoveredValue370 = (arg2 & 4294967295L);
      long recoveredValue371 = (recoveredValue370 + 53L);
      int recoveredValue372 = (int)(recoveredValue371);
      byte recoveredValue373 = arg1[recoveredValue372];
      int recoveredValue374 = (recoveredValue373 & 255);
      int recoveredValue375 = (recoveredValue374 << 16);
      int recoveredValue376 = (recoveredValue369 | recoveredValue375);
      long recoveredValue377 = (arg2 & 4294967295L);
      long recoveredValue378 = (recoveredValue377 + 54L);
      int recoveredValue379 = (int)(recoveredValue378);
      byte recoveredValue380 = arg1[recoveredValue379];
      int recoveredValue381 = (recoveredValue380 & 255);
      int recoveredValue382 = (recoveredValue381 << 8);
      int recoveredValue383 = (recoveredValue376 | recoveredValue382);
      long recoveredValue384 = (arg2 & 4294967295L);
      long recoveredValue385 = (recoveredValue384 + 55L);
      int recoveredValue386 = (int)(recoveredValue385);
      byte recoveredValue387 = arg1[recoveredValue386];
      int recoveredValue388 = (recoveredValue387 & 255);
      int recoveredValue389 = (recoveredValue383 | recoveredValue388);
      long recoveredValue390 = (long)(recoveredValue389);
      arg0[13] = recoveredValue390;
      long recoveredValue392 = (arg2 & 4294967295L);
      long recoveredValue393 = (recoveredValue392 + 56L);
      int recoveredValue394 = (int)(recoveredValue393);
      byte recoveredValue395 = arg1[recoveredValue394];
      int recoveredValue396 = (recoveredValue395 & 255);
      int recoveredValue397 = (recoveredValue396 << 24);
      long recoveredValue398 = (arg2 & 4294967295L);
      long recoveredValue399 = (recoveredValue398 + 57L);
      int recoveredValue400 = (int)(recoveredValue399);
      byte recoveredValue401 = arg1[recoveredValue400];
      int recoveredValue402 = (recoveredValue401 & 255);
      int recoveredValue403 = (recoveredValue402 << 16);
      int recoveredValue404 = (recoveredValue397 | recoveredValue403);
      long recoveredValue405 = (arg2 & 4294967295L);
      long recoveredValue406 = (recoveredValue405 + 58L);
      int recoveredValue407 = (int)(recoveredValue406);
      byte recoveredValue408 = arg1[recoveredValue407];
      int recoveredValue409 = (recoveredValue408 & 255);
      int recoveredValue410 = (recoveredValue409 << 8);
      int recoveredValue411 = (recoveredValue404 | recoveredValue410);
      long recoveredValue412 = (arg2 & 4294967295L);
      long recoveredValue413 = (recoveredValue412 + 59L);
      int recoveredValue414 = (int)(recoveredValue413);
      byte recoveredValue415 = arg1[recoveredValue414];
      int recoveredValue416 = (recoveredValue415 & 255);
      int recoveredValue417 = (recoveredValue411 | recoveredValue416);
      long recoveredValue418 = (long)(recoveredValue417);
      arg0[14] = recoveredValue418;
      long recoveredValue420 = (arg2 & 4294967295L);
      long recoveredValue421 = (recoveredValue420 + 60L);
      int recoveredValue422 = (int)(recoveredValue421);
      byte recoveredValue423 = arg1[recoveredValue422];
      int recoveredValue424 = (recoveredValue423 & 255);
      int recoveredValue425 = (recoveredValue424 << 24);
      long recoveredValue426 = (arg2 & 4294967295L);
      long recoveredValue427 = (recoveredValue426 + 61L);
      int recoveredValue428 = (int)(recoveredValue427);
      byte recoveredValue429 = arg1[recoveredValue428];
      int recoveredValue430 = (recoveredValue429 & 255);
      int recoveredValue431 = (recoveredValue430 << 16);
      int recoveredValue432 = (recoveredValue425 | recoveredValue431);
      long recoveredValue433 = (arg2 & 4294967295L);
      long recoveredValue434 = (recoveredValue433 + 62L);
      int recoveredValue435 = (int)(recoveredValue434);
      byte recoveredValue436 = arg1[recoveredValue435];
      int recoveredValue437 = (recoveredValue436 & 255);
      int recoveredValue438 = (recoveredValue437 << 8);
      int recoveredValue439 = (recoveredValue432 | recoveredValue438);
      long recoveredValue440 = (arg2 & 4294967295L);
      long recoveredValue441 = (recoveredValue440 + 63L);
      int recoveredValue442 = (int)(recoveredValue441);
      byte recoveredValue443 = arg1[recoveredValue442];
      int recoveredValue444 = (recoveredValue443 & 255);
      int recoveredValue445 = (recoveredValue439 | recoveredValue444);
      long recoveredValue446 = (long)(recoveredValue445);
      arg0[15] = recoveredValue446;
      return;
   }

   private static void spr_u2501__u222C__uFEFF__u2014_(long[] arg0) {
      int recoveredValue0 = 16;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(16);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 80) {
            return;
         } else {
            int recoveredValue4 = (recoveredValue1 - 3);
            long recoveredValue5 = arg0[recoveredValue4];
            long recoveredValue6 = (recoveredValue5 & 4294967295L);
            int recoveredValue7 = (recoveredValue1 - 8);
            long recoveredValue8 = arg0[recoveredValue7];
            long recoveredValue9 = (recoveredValue8 & 4294967295L);
            long recoveredValue10 = (recoveredValue6 ^ recoveredValue9);
            int recoveredValue11 = (recoveredValue1 - 14);
            long recoveredValue12 = arg0[recoveredValue11];
            long recoveredValue13 = (recoveredValue12 & 4294967295L);
            long recoveredValue14 = (recoveredValue10 ^ recoveredValue13);
            int recoveredValue15 = (recoveredValue1 - 16);
            long recoveredValue16 = arg0[recoveredValue15];
            long recoveredValue17 = (recoveredValue16 & 4294967295L);
            long recoveredValue18 = (recoveredValue14 ^ recoveredValue17);
            long recoveredValue19 = recoveredValue18;
            long recoveredValue20 = (recoveredValue19 << 1);
            long recoveredValue21 = (recoveredValue20 & 4294967295L);
            long recoveredValue22 = (recoveredValue19 & 4294967295L);
            long recoveredValue23 = (recoveredValue22 >> 31);
            long recoveredValue24 = (recoveredValue21 | recoveredValue23);
            arg0[recoveredValue1] = recoveredValue24;
            int recoveredValue25 = (recoveredValue1 - 2);
            long recoveredValue26 = arg0[recoveredValue25];
            long recoveredValue27 = (recoveredValue26 & 4294967295L);
            int recoveredValue28 = (recoveredValue1 - 7);
            long recoveredValue29 = arg0[recoveredValue28];
            long recoveredValue30 = (recoveredValue29 & 4294967295L);
            long recoveredValue31 = (recoveredValue27 ^ recoveredValue30);
            int recoveredValue32 = (recoveredValue1 - 13);
            long recoveredValue33 = arg0[recoveredValue32];
            long recoveredValue34 = (recoveredValue33 & 4294967295L);
            long recoveredValue35 = (recoveredValue31 ^ recoveredValue34);
            int recoveredValue36 = (recoveredValue1 - 15);
            long recoveredValue37 = arg0[recoveredValue36];
            long recoveredValue38 = (recoveredValue37 & 4294967295L);
            long recoveredValue39 = (recoveredValue35 ^ recoveredValue38);
            long recoveredValue40 = recoveredValue39;
            int recoveredValue41 = (recoveredValue1 + 1);
            long recoveredValue42 = (recoveredValue40 << 1);
            long recoveredValue43 = (recoveredValue42 & 4294967295L);
            long recoveredValue44 = (recoveredValue40 & 4294967295L);
            long recoveredValue45 = (recoveredValue44 >> 31);
            long recoveredValue46 = (recoveredValue43 | recoveredValue45);
            arg0[recoveredValue41] = recoveredValue46;
            int recoveredValue47 = (recoveredValue1 - 1);
            long recoveredValue48 = arg0[recoveredValue47];
            long recoveredValue49 = (recoveredValue48 & 4294967295L);
            int recoveredValue50 = (recoveredValue1 - 6);
            long recoveredValue51 = arg0[recoveredValue50];
            long recoveredValue52 = (recoveredValue51 & 4294967295L);
            long recoveredValue53 = (recoveredValue49 ^ recoveredValue52);
            int recoveredValue54 = (recoveredValue1 - 12);
            long recoveredValue55 = arg0[recoveredValue54];
            long recoveredValue56 = (recoveredValue55 & 4294967295L);
            long recoveredValue57 = (recoveredValue53 ^ recoveredValue56);
            int recoveredValue58 = (recoveredValue1 - 14);
            long recoveredValue59 = arg0[recoveredValue58];
            long recoveredValue60 = (recoveredValue59 & 4294967295L);
            long recoveredValue61 = (recoveredValue57 ^ recoveredValue60);
            long recoveredValue62 = recoveredValue61;
            int recoveredValue63 = (recoveredValue1 + 2);
            long recoveredValue64 = (recoveredValue62 << 1);
            long recoveredValue65 = (recoveredValue64 & 4294967295L);
            long recoveredValue66 = (recoveredValue62 & 4294967295L);
            long recoveredValue67 = (recoveredValue66 >> 31);
            long recoveredValue68 = (recoveredValue65 | recoveredValue67);
            arg0[recoveredValue63] = recoveredValue68;
            int recoveredValue69 = (recoveredValue1 + 0);
            long recoveredValue70 = arg0[recoveredValue69];
            long recoveredValue71 = (recoveredValue70 & 4294967295L);
            int recoveredValue72 = (recoveredValue1 - 5);
            long recoveredValue73 = arg0[recoveredValue72];
            long recoveredValue74 = (recoveredValue73 & 4294967295L);
            long recoveredValue75 = (recoveredValue71 ^ recoveredValue74);
            int recoveredValue76 = (recoveredValue1 - 11);
            long recoveredValue77 = arg0[recoveredValue76];
            long recoveredValue78 = (recoveredValue77 & 4294967295L);
            long recoveredValue79 = (recoveredValue75 ^ recoveredValue78);
            int recoveredValue80 = (recoveredValue1 - 13);
            long recoveredValue81 = arg0[recoveredValue80];
            long recoveredValue82 = (recoveredValue81 & 4294967295L);
            long recoveredValue83 = (recoveredValue79 ^ recoveredValue82);
            long recoveredValue84 = recoveredValue83;
            int recoveredValue85 = (recoveredValue1 + 3);
            long recoveredValue86 = (recoveredValue84 << 1);
            long recoveredValue87 = (recoveredValue86 & 4294967295L);
            long recoveredValue88 = (recoveredValue84 & 4294967295L);
            long recoveredValue89 = (recoveredValue88 >> 31);
            long recoveredValue90 = (recoveredValue87 | recoveredValue89);
            arg0[recoveredValue85] = recoveredValue90;
            int recoveredValue91 = (recoveredValue1 + 1);
            long recoveredValue92 = arg0[recoveredValue91];
            long recoveredValue93 = (recoveredValue92 & 4294967295L);
            int recoveredValue94 = (recoveredValue1 - 4);
            long recoveredValue95 = arg0[recoveredValue94];
            long recoveredValue96 = (recoveredValue95 & 4294967295L);
            long recoveredValue97 = (recoveredValue93 ^ recoveredValue96);
            int recoveredValue98 = (recoveredValue1 - 10);
            long recoveredValue99 = arg0[recoveredValue98];
            long recoveredValue100 = (recoveredValue99 & 4294967295L);
            long recoveredValue101 = (recoveredValue97 ^ recoveredValue100);
            int recoveredValue102 = (recoveredValue1 - 12);
            long recoveredValue103 = arg0[recoveredValue102];
            long recoveredValue104 = (recoveredValue103 & 4294967295L);
            long recoveredValue105 = (recoveredValue101 ^ recoveredValue104);
            long recoveredValue106 = recoveredValue105;
            int recoveredValue107 = (recoveredValue1 + 4);
            long recoveredValue108 = (recoveredValue106 << 1);
            long recoveredValue109 = (recoveredValue108 & 4294967295L);
            long recoveredValue110 = (recoveredValue106 & 4294967295L);
            long recoveredValue111 = (recoveredValue110 >> 31);
            long recoveredValue112 = (recoveredValue109 | recoveredValue111);
            arg0[recoveredValue107] = recoveredValue112;
            int recoveredValue113 = (recoveredValue1 + 2);
            long recoveredValue114 = arg0[recoveredValue113];
            long recoveredValue115 = (recoveredValue114 & 4294967295L);
            int recoveredValue116 = (recoveredValue1 - 3);
            long recoveredValue117 = arg0[recoveredValue116];
            long recoveredValue118 = (recoveredValue117 & 4294967295L);
            long recoveredValue119 = (recoveredValue115 ^ recoveredValue118);
            int recoveredValue120 = (recoveredValue1 - 9);
            long recoveredValue121 = arg0[recoveredValue120];
            long recoveredValue122 = (recoveredValue121 & 4294967295L);
            long recoveredValue123 = (recoveredValue119 ^ recoveredValue122);
            int recoveredValue124 = (recoveredValue1 - 11);
            long recoveredValue125 = arg0[recoveredValue124];
            long recoveredValue126 = (recoveredValue125 & 4294967295L);
            long recoveredValue127 = (recoveredValue123 ^ recoveredValue126);
            long recoveredValue128 = recoveredValue127;
            int recoveredValue129 = (recoveredValue1 + 5);
            long recoveredValue130 = (recoveredValue128 << 1);
            long recoveredValue131 = (recoveredValue130 & 4294967295L);
            long recoveredValue132 = (recoveredValue128 & 4294967295L);
            long recoveredValue133 = (recoveredValue132 >> 31);
            long recoveredValue134 = (recoveredValue131 | recoveredValue133);
            arg0[recoveredValue129] = recoveredValue134;
            int recoveredValue135 = (recoveredValue1 + 3);
            long recoveredValue136 = arg0[recoveredValue135];
            long recoveredValue137 = (recoveredValue136 & 4294967295L);
            int recoveredValue138 = (recoveredValue1 - 2);
            long recoveredValue139 = arg0[recoveredValue138];
            long recoveredValue140 = (recoveredValue139 & 4294967295L);
            long recoveredValue141 = (recoveredValue137 ^ recoveredValue140);
            int recoveredValue142 = (recoveredValue1 - 8);
            long recoveredValue143 = arg0[recoveredValue142];
            long recoveredValue144 = (recoveredValue143 & 4294967295L);
            long recoveredValue145 = (recoveredValue141 ^ recoveredValue144);
            int recoveredValue146 = (recoveredValue1 - 10);
            long recoveredValue147 = arg0[recoveredValue146];
            long recoveredValue148 = (recoveredValue147 & 4294967295L);
            long recoveredValue149 = (recoveredValue145 ^ recoveredValue148);
            long recoveredValue150 = recoveredValue149;
            int recoveredValue151 = (recoveredValue1 + 6);
            long recoveredValue152 = (recoveredValue150 << 1);
            long recoveredValue153 = (recoveredValue152 & 4294967295L);
            long recoveredValue154 = (recoveredValue150 & 4294967295L);
            long recoveredValue155 = (recoveredValue154 >> 31);
            long recoveredValue156 = (recoveredValue153 | recoveredValue155);
            arg0[recoveredValue151] = recoveredValue156;
            int recoveredValue157 = (recoveredValue1 + 4);
            long recoveredValue158 = arg0[recoveredValue157];
            long recoveredValue159 = (recoveredValue158 & 4294967295L);
            int recoveredValue160 = (recoveredValue1 - 1);
            long recoveredValue161 = arg0[recoveredValue160];
            long recoveredValue162 = (recoveredValue161 & 4294967295L);
            long recoveredValue163 = (recoveredValue159 ^ recoveredValue162);
            int recoveredValue164 = (recoveredValue1 - 7);
            long recoveredValue165 = arg0[recoveredValue164];
            long recoveredValue166 = (recoveredValue165 & 4294967295L);
            long recoveredValue167 = (recoveredValue163 ^ recoveredValue166);
            int recoveredValue168 = (recoveredValue1 - 9);
            long recoveredValue169 = arg0[recoveredValue168];
            long recoveredValue170 = (recoveredValue169 & 4294967295L);
            long recoveredValue171 = (recoveredValue167 ^ recoveredValue170);
            long recoveredValue172 = recoveredValue171;
            int recoveredValue173 = (recoveredValue1 + 7);
            long recoveredValue174 = (recoveredValue172 << 1);
            long recoveredValue175 = (recoveredValue174 & 4294967295L);
            long recoveredValue176 = (recoveredValue172 & 4294967295L);
            long recoveredValue177 = (recoveredValue176 >> 31);
            long recoveredValue178 = (recoveredValue175 | recoveredValue177);
            int recoveredValue179 = recoveredValue1 + (8);
            arg0[recoveredValue173] = recoveredValue178;
            int recoveredValue180 = (int)(recoveredValue179);
            int recoveredValue181 = (int)(recoveredValue179);
            recoveredValue1 = recoveredValue180;
            recoveredValue2 = recoveredValue181;
            continue looprecoveredValue3;
         }
      }
   }

   private void spr_u2102__u222C__uFEFF__u2014_(byte[] arg0, int arg1, int arg2) {
      long recoveredValue0 = ((com.spire.presentation.packages.sprbaia)(this)).spr_u203C_;
      long recoveredValue1 = (long)(arg2);
      long recoveredValue2 = (recoveredValue0 + recoveredValue1);
      long recoveredValue3 = recoveredValue2;
      long recoveredValue4 = (recoveredValue3 % 64L);
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (56 - recoveredValue5);
      int recoveredValue7 = recoveredValue6;
      if (recoveredValue6 >= 1) {
         int recoveredValue8 = (arg2 + recoveredValue7);
         int recoveredValue9 = (recoveredValue8 + 8);
         int recoveredValue10 = recoveredValue9;
         if (recoveredValue9 != 64) {
            byte[] recoveredValue11 = new byte[recoveredValue10];
            byte[] recoveredValue12 = recoveredValue11;
            int recoveredValue13 = 0;
            int recoveredValue14 = (int)(recoveredValue13);
            int recoveredValue15 = (int)(0);
            looprecoveredValue16: while (true) {
               if (recoveredValue15 >= arg2) {
                  recoveredValue12[arg2] = (byte)(-128);
                  int recoveredValue17 = (arg2 + 1);
                  int recoveredValue18 = recoveredValue17;
                  int recoveredValue19 = (int)(recoveredValue18);
                  int recoveredValue20 = (int)(recoveredValue17);
                  looprecoveredValue21: while (true) {
                     int recoveredValue22 = (arg2 + recoveredValue7);
                     if (recoveredValue20 >= recoveredValue22) {
                        long recoveredValue23 = (recoveredValue3 << 3);
                        long recoveredValue24 = recoveredValue23;
                        int recoveredValue25 = (arg2 + recoveredValue7);
                        ((com.spire.presentation.packages.sprbaia)(this)).spr_u2508__u222C__uFEFF__u2014_((long)(recoveredValue24), (byte[])(recoveredValue12), (int)(recoveredValue25));
                        this.spr_u2476__u222C__uFEFF__u2014_((byte[])(recoveredValue12), (long)(0L));
                        if (recoveredValue10 != 128) {
                           return;
                        } else {
                           this.spr_u2476__u222C__uFEFF__u2014_((byte[])(recoveredValue12), (long)(64L));
                           return;
                        }
                     } else {
                        int recoveredValue26 = recoveredValue19 + (1);
                        recoveredValue12[recoveredValue19] = (byte)(0);
                        int recoveredValue27 = (int)(recoveredValue26);
                        int recoveredValue28 = (int)(recoveredValue26);
                        recoveredValue19 = recoveredValue27;
                        recoveredValue20 = recoveredValue28;
                        continue looprecoveredValue21;
                     }
                  }
               } else {
                  int recoveredValue29 = (recoveredValue14 + arg1);
                  byte recoveredValue30 = arg0[recoveredValue29];
                  int recoveredValue31 = recoveredValue14 + (1);
                  recoveredValue12[recoveredValue14] = recoveredValue30;
                  int recoveredValue32 = (int)(recoveredValue31);
                  int recoveredValue33 = (int)(recoveredValue31);
                  recoveredValue14 = recoveredValue32;
                  recoveredValue15 = recoveredValue33;
                  continue looprecoveredValue16;
               }
            }
         } else {
            byte[] recoveredValue34 = ((com.spire.presentation.packages.sprbaia)(this)).spr_u2031_;
            byte[] recoveredValue35 = recoveredValue34;
            int recoveredValue36 = 0;
            int recoveredValue37 = (int)(recoveredValue36);
            int recoveredValue38 = (int)(0);
            looprecoveredValue39: while (true) {
               if (recoveredValue38 >= arg2) {
                  recoveredValue35[arg2] = (byte)(-128);
                  int recoveredValue40 = (arg2 + 1);
                  int recoveredValue41 = recoveredValue40;
                  int recoveredValue42 = (int)(recoveredValue41);
                  int recoveredValue43 = (int)(recoveredValue40);
                  looprecoveredValue44: while (true) {
                     int recoveredValue45 = (arg2 + recoveredValue7);
                     if (recoveredValue43 >= recoveredValue45) {
                        long recoveredValue46 = (recoveredValue3 << 3);
                        long recoveredValue47 = recoveredValue46;
                        int recoveredValue48 = (arg2 + recoveredValue7);
                        ((com.spire.presentation.packages.sprbaia)(this)).spr_u2508__u222C__uFEFF__u2014_((long)(recoveredValue47), (byte[])(recoveredValue35), (int)(recoveredValue48));
                        this.spr_u2476__u222C__uFEFF__u2014_((byte[])(recoveredValue35), (long)(0L));
                        if (recoveredValue10 != 128) {
                           return;
                        } else {
                           this.spr_u2476__u222C__uFEFF__u2014_((byte[])(recoveredValue35), (long)(64L));
                           return;
                        }
                     } else {
                        int recoveredValue49 = recoveredValue42 + (1);
                        recoveredValue35[recoveredValue42] = (byte)(0);
                        int recoveredValue50 = (int)(recoveredValue49);
                        int recoveredValue51 = (int)(recoveredValue49);
                        recoveredValue42 = recoveredValue50;
                        recoveredValue43 = recoveredValue51;
                        continue looprecoveredValue44;
                     }
                  }
               } else {
                  int recoveredValue52 = (recoveredValue37 + arg1);
                  byte recoveredValue53 = arg0[recoveredValue52];
                  int recoveredValue54 = recoveredValue37 + (1);
                  recoveredValue35[recoveredValue37] = recoveredValue53;
                  int recoveredValue55 = (int)(recoveredValue54);
                  int recoveredValue56 = (int)(recoveredValue54);
                  recoveredValue37 = recoveredValue55;
                  recoveredValue38 = recoveredValue56;
                  continue looprecoveredValue39;
               }
            }
         }
      } else {
         int recoveredValue57 = recoveredValue7 + (64);
         int recoveredValue58 = (arg2 + recoveredValue57);
         int recoveredValue59 = (recoveredValue58 + 8);
         int recoveredValue60 = recoveredValue59;
         if (recoveredValue59 != 64) {
            byte[] recoveredValue61 = new byte[recoveredValue60];
            byte[] recoveredValue62 = recoveredValue61;
            int recoveredValue63 = 0;
            int recoveredValue64 = (int)(recoveredValue63);
            int recoveredValue65 = (int)(0);
            looprecoveredValue66: while (true) {
               if (recoveredValue65 >= arg2) {
                  recoveredValue62[arg2] = (byte)(-128);
                  int recoveredValue67 = (arg2 + 1);
                  int recoveredValue68 = recoveredValue67;
                  int recoveredValue69 = (int)(recoveredValue68);
                  int recoveredValue70 = (int)(recoveredValue67);
                  looprecoveredValue71: while (true) {
                     int recoveredValue72 = (arg2 + recoveredValue57);
                     if (recoveredValue70 >= recoveredValue72) {
                        long recoveredValue73 = (recoveredValue3 << 3);
                        long recoveredValue74 = recoveredValue73;
                        int recoveredValue75 = (arg2 + recoveredValue57);
                        ((com.spire.presentation.packages.sprbaia)(this)).spr_u2508__u222C__uFEFF__u2014_((long)(recoveredValue74), (byte[])(recoveredValue62), (int)(recoveredValue75));
                        this.spr_u2476__u222C__uFEFF__u2014_((byte[])(recoveredValue62), (long)(0L));
                        if (recoveredValue60 != 128) {
                           return;
                        } else {
                           this.spr_u2476__u222C__uFEFF__u2014_((byte[])(recoveredValue62), (long)(64L));
                           return;
                        }
                     } else {
                        int recoveredValue76 = recoveredValue69 + (1);
                        recoveredValue62[recoveredValue69] = (byte)(0);
                        int recoveredValue77 = (int)(recoveredValue76);
                        int recoveredValue78 = (int)(recoveredValue76);
                        recoveredValue69 = recoveredValue77;
                        recoveredValue70 = recoveredValue78;
                        continue looprecoveredValue71;
                     }
                  }
               } else {
                  int recoveredValue79 = (recoveredValue64 + arg1);
                  byte recoveredValue80 = arg0[recoveredValue79];
                  int recoveredValue81 = recoveredValue64 + (1);
                  recoveredValue62[recoveredValue64] = recoveredValue80;
                  int recoveredValue82 = (int)(recoveredValue81);
                  int recoveredValue83 = (int)(recoveredValue81);
                  recoveredValue64 = recoveredValue82;
                  recoveredValue65 = recoveredValue83;
                  continue looprecoveredValue66;
               }
            }
         } else {
            byte[] recoveredValue84 = ((com.spire.presentation.packages.sprbaia)(this)).spr_u2031_;
            byte[] recoveredValue85 = recoveredValue84;
            int recoveredValue86 = 0;
            int recoveredValue87 = (int)(recoveredValue86);
            int recoveredValue88 = (int)(0);
            looprecoveredValue89: while (true) {
               if (recoveredValue88 >= arg2) {
                  recoveredValue85[arg2] = (byte)(-128);
                  int recoveredValue90 = (arg2 + 1);
                  int recoveredValue91 = recoveredValue90;
                  int recoveredValue92 = (int)(recoveredValue91);
                  int recoveredValue93 = (int)(recoveredValue90);
                  looprecoveredValue94: while (true) {
                     int recoveredValue95 = (arg2 + recoveredValue57);
                     if (recoveredValue93 >= recoveredValue95) {
                        long recoveredValue96 = (recoveredValue3 << 3);
                        long recoveredValue97 = recoveredValue96;
                        int recoveredValue98 = (arg2 + recoveredValue57);
                        ((com.spire.presentation.packages.sprbaia)(this)).spr_u2508__u222C__uFEFF__u2014_((long)(recoveredValue97), (byte[])(recoveredValue85), (int)(recoveredValue98));
                        this.spr_u2476__u222C__uFEFF__u2014_((byte[])(recoveredValue85), (long)(0L));
                        if (recoveredValue60 != 128) {
                           return;
                        } else {
                           this.spr_u2476__u222C__uFEFF__u2014_((byte[])(recoveredValue85), (long)(64L));
                           return;
                        }
                     } else {
                        int recoveredValue99 = recoveredValue92 + (1);
                        recoveredValue85[recoveredValue92] = (byte)(0);
                        int recoveredValue100 = (int)(recoveredValue99);
                        int recoveredValue101 = (int)(recoveredValue99);
                        recoveredValue92 = recoveredValue100;
                        recoveredValue93 = recoveredValue101;
                        continue looprecoveredValue94;
                     }
                  }
               } else {
                  int recoveredValue102 = (recoveredValue87 + arg1);
                  byte recoveredValue103 = arg0[recoveredValue102];
                  int recoveredValue104 = recoveredValue87 + (1);
                  recoveredValue85[recoveredValue87] = recoveredValue103;
                  int recoveredValue105 = (int)(recoveredValue104);
                  int recoveredValue106 = (int)(recoveredValue104);
                  recoveredValue87 = recoveredValue105;
                  recoveredValue88 = recoveredValue106;
                  continue looprecoveredValue89;
               }
            }
         }
      }
   }
}
