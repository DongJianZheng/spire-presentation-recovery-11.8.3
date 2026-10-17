package com.spire.presentation.packages;

public class sprieda extends sprbyca {
   public static final int spr_u201D_ = 3;
   public static final int spr_u2018_ = 2;
   private final int spr_u2020_;
   public static final int spr_u201C_ = 1;
   private final sprlc spr_u2026_;
   private final int spr_u203C_;

   public sprt spr_u2540__u215A_/* $VF was: spr╀⅚ */(String s, int i, int j) {
      i /= 8;
      j /= 8;
      byte[] abyte = this.spr_u2551__u2030_/* $VF was: spr║‰ */(1, i);
      sprnld sprnld = sprobda.spr_u2046__u215B_/* $VF was: spr⁆⅛ */(s, abyte, 0, i);
      byte[] abyte1 = this.spr_u2551__u2030_/* $VF was: spr║‰ */(2, j);
      return new sprnjd(sprnld, abyte1, 0, j);
   }

   public sprt spr_u222D__u215B_/* $VF was: spr∭⅛ */(String s, int i) {
      i /= 8;
      byte[] abyte = this.spr_u2551__u2030_/* $VF was: spr║‰ */(1, i);
      return sprobda.spr_u2046__u215B_/* $VF was: spr⁆⅛ */(s, abyte, 0, i);
   }

   public sprieda(sprlc sprlc) {
      super(sprlc);
      this.spr_u2026_ = sprlc;
      this.spr_u2020_ = sprlc.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      this.spr_u203C_ = sprxdda.spr_u25A1__uFE3B_/* $VF was: spr□︻ */(sprlc);
   }

   private byte[] spr_u2551__u2030_(int arg0, int arg1) {
      byte[] var10000 = new byte[this.spr_u203C_];
      byte var10002 = 1;
      byte[] var3 = var10000;
      var10000 = new byte[arg1];
      var10002 = 1;
      byte[] var4 = var10000;

      int var5;
      for(int var19 = var5 = 0; var19 != var3.length; var19 = var5) {
         int var10001 = var5;
         var10002 = spresca.spr_u2507__u2158_(arg0, 9);
         ++var5;
         var3[var10001] = var10002;
      }

      byte[] var13;
      if (this.spr_u2501__u2031_() != null && this.spr_u2501__u2031_().length != 0) {
         var10000 = new byte[this.spr_u203C_ * ((this.spr_u2501__u2031_().length + this.spr_u203C_ - 1) / this.spr_u203C_)];
         var10002 = 1;
         var13 = var10000;

         int var6;
         for(int var22 = var6 = 0; var22 != var13.length; var22 = var6) {
            byte[] var40 = this.spr_u2501__u2031_();
            int var32 = var6;
            byte var41 = var40[var6 % this.spr_u2501__u2031_().length];
            ++var6;
            var13[var32] = var41;
         }
      } else {
         var10000 = new byte[0];
         var10002 = 1;
         var13 = var10000;
      }

      byte[] var14;
      if (this.spr_u2522_() != null && this.spr_u2522_().length != 0) {
         var10000 = new byte[this.spr_u203C_ * ((this.spr_u2522_().length + this.spr_u203C_ - 1) / this.spr_u203C_)];
         var10002 = 1;
         var14 = var10000;

         int var7;
         for(int var25 = var7 = 0; var25 != var14.length; var25 = var7) {
            byte[] var44 = this.spr_u2522_();
            int var33 = var7;
            byte var45 = var44[var7 % this.spr_u2522_().length];
            ++var7;
            var14[var33] = var45;
         }
      } else {
         var10000 = new byte[0];
         var10002 = 1;
         var14 = var10000;
      }

      var10000 = new byte[var13.length + var14.length];
      var10002 = 1;
      byte[] var15 = var10000;
      sprvvja.spr_u2026__u2449__uFEFF__u2014_(sprvvja.spr_u2243__u2158_(var13), 0, sprvvja.spr_u2243__u2158_(var15), 0, var13.length);
      sprvvja.spr_u2026__u2449__uFEFF__u2014_(sprvvja.spr_u2243__u2158_(var14), 0, sprvvja.spr_u2243__u2158_(var15), var13.length, var14.length);
      var10000 = new byte[this.spr_u203C_];
      var10002 = 1;
      byte[] var8 = var10000;
      int var9 = (arg1 + this.spr_u2020_ - 1) / this.spr_u2020_;

      int var10;
      for(int var28 = var10 = 1; var28 <= var9; var28 = var10) {
         byte[] var34 = new byte[this.spr_u2020_];
         boolean var10003 = true;
         byte[] var11 = var34;
         this.spr_u2026_.spr_u2449_(var3, 0, var3.length);
         this.spr_u2026_.spr_u2449_(var15, 0, var15.length);
         this.spr_u2026_.spr_u257E_(var11, 0);
         int var12 = 1;

         for(int var29 = var12; var29 != this.spr_u25A7__u2030_(); var29 = var12) {
            this.spr_u2026_.spr_u2449_(var11, 0, var11.length);
            ++var12;
            this.spr_u2026_.spr_u257E_(var11, 0);
         }

         for(int var30 = var12 = 0; var30 != var8.length; var30 = var12) {
            int var35 = var12;
            var10002 = var11[var12 % var11.length];
            ++var12;
            var8[var35] = var10002;
         }

         for(int var31 = var12 = 0; var31 != var15.length / this.spr_u203C_; var31 = var12) {
            this.spr_u253B__u2030_(var15, var12++ * this.spr_u203C_, var8);
         }

         if (var10 == var9) {
            sprvvja.spr_u2026__u2449__uFEFF__u2014_(sprvvja.spr_u2243__u2158_(var11), 0, sprvvja.spr_u2243__u2158_(var4), (var10 - 1) * this.spr_u2020_, var4.length - (var10 - 1) * this.spr_u2020_);
         } else {
            sprvvja.spr_u2026__u2449__uFEFF__u2014_(sprvvja.spr_u2243__u2158_(var11), 0, sprvvja.spr_u2243__u2158_(var4), (var10 - 1) * this.spr_u2020_, var11.length);
         }

         ++var10;
      }

      return var4;
   }

   private void spr_u253B__u2030_(byte[] arg0, int arg1, byte[] arg2) {
      int recoveredValue0 = arg2.length;
      int recoveredValue1 = (recoveredValue0 - 1);
      byte recoveredValue2 = arg2[recoveredValue1];
      java.lang.Byte recoveredValue3 = java.lang.Byte.valueOf((byte)(recoveredValue2));
      int recoveredValue4 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue3), (int)(6));
      int recoveredValue5 = (recoveredValue4 & 255);
      int recoveredValue6 = arg2.length;
      int recoveredValue7 = (arg1 + recoveredValue6);
      int recoveredValue8 = (recoveredValue7 - 1);
      byte recoveredValue9 = arg0[recoveredValue8];
      java.lang.Byte recoveredValue10 = java.lang.Byte.valueOf((byte)(recoveredValue9));
      int recoveredValue11 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue10), (int)(6));
      int recoveredValue12 = (recoveredValue11 & 255);
      int recoveredValue13 = (recoveredValue5 + recoveredValue12);
      int recoveredValue14 = (recoveredValue13 + 1);
      int recoveredValue15 = recoveredValue14;
      int recoveredValue16 = arg2.length;
      int recoveredValue17 = (arg1 + recoveredValue16);
      int recoveredValue18 = (recoveredValue17 - 1);
      java.lang.Integer recoveredValue19 = java.lang.Integer.valueOf((int)(recoveredValue15));
      byte recoveredValue20 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue19), (int)(9));
      arg0[recoveredValue18] = recoveredValue20;
      java.lang.Integer recoveredValue21 = java.lang.Integer.valueOf((int)(recoveredValue15));
      long recoveredValue22 = com.spire.presentation.packages.spresca.spr_u250C__u2158_((java.lang.Object)(recoveredValue21), (int)(9));
      java.lang.Long recoveredValue23 = java.lang.Long.valueOf((long)(recoveredValue22));
      long recoveredValue24 = com.spire.presentation.packages.spresca.spr_u250C__u2158_((java.lang.Object)(recoveredValue23), (int)(10));
      long recoveredValue25 = (recoveredValue24 >> 8);
      java.lang.Long recoveredValue26 = java.lang.Long.valueOf((long)(recoveredValue25));
      int recoveredValue27 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue26), (int)(10));
      int recoveredValue28 = recoveredValue27;
      int recoveredValue29 = arg2.length;
      int recoveredValue30 = (recoveredValue29 - 2);
      int recoveredValue31 = recoveredValue30;
      int recoveredValue32 = (int)(recoveredValue28);
      int recoveredValue33 = (int)(recoveredValue31);
      int recoveredValue34 = (int)(recoveredValue30);
      looprecoveredValue35: while (true) {
         if (recoveredValue34 < 0) {
            return;
         } else {
            byte recoveredValue36 = arg2[recoveredValue33];
            java.lang.Byte recoveredValue37 = java.lang.Byte.valueOf((byte)(recoveredValue36));
            int recoveredValue38 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue37), (int)(6));
            int recoveredValue39 = (recoveredValue38 & 255);
            int recoveredValue40 = (arg1 + recoveredValue33);
            byte recoveredValue41 = arg0[recoveredValue40];
            java.lang.Byte recoveredValue42 = java.lang.Byte.valueOf((byte)(recoveredValue41));
            int recoveredValue43 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue42), (int)(6));
            int recoveredValue44 = (recoveredValue43 & 255);
            int recoveredValue45 = (recoveredValue39 + recoveredValue44);
            int recoveredValue46 = (recoveredValue32 + recoveredValue45);
            int recoveredValue47 = recoveredValue46;
            int recoveredValue48 = (arg1 + recoveredValue33);
            java.lang.Integer recoveredValue49 = java.lang.Integer.valueOf((int)(recoveredValue47));
            byte recoveredValue50 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue49), (int)(9));
            arg0[recoveredValue48] = recoveredValue50;
            java.lang.Integer recoveredValue51 = java.lang.Integer.valueOf((int)(recoveredValue47));
            long recoveredValue52 = com.spire.presentation.packages.spresca.spr_u250C__u2158_((java.lang.Object)(recoveredValue51), (int)(9));
            java.lang.Long recoveredValue53 = java.lang.Long.valueOf((long)(recoveredValue52));
            long recoveredValue54 = com.spire.presentation.packages.spresca.spr_u250C__u2158_((java.lang.Object)(recoveredValue53), (int)(10));
            long recoveredValue55 = (recoveredValue54 >> 8);
            java.lang.Long recoveredValue56 = java.lang.Long.valueOf((long)(recoveredValue55));
            int recoveredValue57 = recoveredValue33 + (-1);
            int recoveredValue58 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue56), (int)(10));
            int recoveredValue59 = recoveredValue58;
            int recoveredValue60 = (int)(recoveredValue59);
            int recoveredValue61 = (int)(recoveredValue57);
            int recoveredValue62 = (int)(recoveredValue57);
            recoveredValue32 = recoveredValue60;
            recoveredValue33 = recoveredValue61;
            recoveredValue34 = recoveredValue62;
            continue looprecoveredValue35;
         }
      }
   }
}
