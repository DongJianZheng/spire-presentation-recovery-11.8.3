package com.spire.presentation.packages;

public class sprbvk extends sprkuh {
   public static final int spr_u201C_ = 1;
   public static final int spr_u2018_ = 2;
   private sprgf spr_u2020_;
   private int spr_u2026_;
   private byte[] spr_u203C__bytes_;
   private int spr_u203C_;
   private byte[] spr_u201D__bytes_;
   public static final int spr_u201D_ = 3;

   @Override
   public sprbj spr_u222F__u2030_/* $VF was: spr∯‰ */(int i, int j) {
      i /= 8;
      j /= 8;
      byte[] abyte = this.spr_u2551__u2030_/* $VF was: spr║‰ */(1, i);
      byte[] abyte1 = this.spr_u2551__u2030_/* $VF was: spr║‰ */(2, j);
      return new sprkpk(new sprtpk(abyte, 0, i), abyte1, 0, j);
   }

   @Override
   public sprbj spr_u257D__u2030_/* $VF was: spr╽‰ */(int i) {
      i /= 8;
      byte[] abyte = this.spr_u2551__u2030_/* $VF was: spr║‰ */(3, i);
      return new sprtpk(abyte, 0, i);
   }

   @Override
   public sprbj spr_u2122__u2031_/* $VF was: spr™‱ */(int i) {
      i /= 8;
      byte[] abyte = this.spr_u2551__u2030_/* $VF was: spr║‰ */(1, i);
      return new sprtpk(abyte, 0, i);
   }

   public sprbvk(sprgf sprgf) {
      this.spr_u2020_ = sprgf;
      if (sprgf instanceof sprpl) {
         this.spr_u2026_ = sprgf.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
         this.spr_u203C_ = ((sprpl)sprgf).spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */();
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sproci.spr_u2156__u201C_/* $VF was: spr⅖“ */("&f\u0005j\u0011{B"))
               .append(sprgf.spr_u2589_/* $VF was: spr▉ */())
               .append(sprpfm.spr_u2156__u201C_/* $VF was: spr⅖“ */(";)u/n,k3i(~8"))
               .toString()
         );
      }
   }

   private byte[] spr_u2551__u2030_(int arg0, int arg1) {
      byte[] var10000 = new byte[this.spr_u203C_];
      byte var10002 = 1;
      byte[] var3 = var10000;
      var10000 = new byte[arg1];
      // Dead reused-slot assignment; overwritten before the local is read.
      byte[] var4 = var10000;

      int var5;
      for(int var19 = var5 = 0; var19 != var3.length; var19 = var5) {
         int var10001 = var5;
         var10002 = (byte)arg0;
         ++var5;
         var3[var10001] = var10002;
      }

      byte[] var13;
      if (this.spr_u203C__bytes_ != null && this.spr_u203C__bytes_.length != 0) {
         var10000 = new byte[this.spr_u203C_ * ((this.spr_u203C__bytes_.length + this.spr_u203C_ - 1) / this.spr_u203C_)];
         var10002 = 1;
         var13 = var10000;

         int var6;
         for(int var22 = var6 = 0; var22 != var13.length; var22 = var6) {
            int var33 = var6;
            var10002 = this.spr_u203C__bytes_[var6 % this.spr_u203C__bytes_.length];
            ++var6;
            var13[var33] = var10002;
         }
      } else {
         var10000 = new byte[0];
         var10002 = 1;
         var13 = var10000;
      }

      byte[] var14;
      if (this.spr_u201D__bytes_ != null && this.spr_u201D__bytes_.length != 0) {
         var10000 = new byte[this.spr_u203C_ * ((this.spr_u201D__bytes_.length + this.spr_u203C_ - 1) / this.spr_u203C_)];
         var10002 = 1;
         var14 = var10000;

         int var7;
         for(int var25 = var7 = 0; var25 != var14.length; var25 = var7) {
            int var34 = var7;
            var10002 = this.spr_u201D__bytes_[var7 % this.spr_u201D__bytes_.length];
            ++var7;
            var14[var34] = var10002;
         }
      } else {
         var10000 = new byte[0];
         var10002 = 1;
         var14 = var10000;
      }

      var10000 = new byte[var13.length + var14.length];
      var10002 = 1;
      byte[] var15 = var10000;
      System.arraycopy(var13, 0, var15, 0, var13.length);
      System.arraycopy(var14, 0, var15, var13.length, var14.length);
      var10000 = new byte[this.spr_u203C_];
      var10002 = 1;
      byte[] var8 = var10000;
      int var9 = (arg1 + this.spr_u2026_ - 1) / this.spr_u2026_;
      var10000 = new byte[this.spr_u2026_];
      var10002 = 1;
      byte[] var10 = var10000;

      int var11;
      for(int var29 = var11 = 1; var29 <= var9; var29 = var11) {
         this.spr_u2020_.spr_u2449_(var3, 0, var3.length);
         this.spr_u2020_.spr_u2449_(var15, 0, var15.length);
         this.spr_u2020_.spr_u257E_(var10, 0);
         int var12 = 1;

         for(int var30 = var12; var30 < this.spr_u2031_; var30 = var12) {
            this.spr_u2020_.spr_u2449_(var10, 0, var10.length);
            ++var12;
            this.spr_u2020_.spr_u257E_(var10, 0);
         }

         for(int var31 = var12 = 0; var31 != var8.length; var31 = var12) {
            int var35 = var12;
            var10002 = var10[var12 % var10.length];
            ++var12;
            var8[var35] = var10002;
         }

         for(int var32 = var12 = 0; var32 != var15.length / this.spr_u203C_; var32 = var12) {
            this.spr_u253B__u2030_(var15, var12++ * this.spr_u203C_, var8);
         }

         if (var11 == var9) {
            System.arraycopy(var10, 0, var4, (var11 - 1) * this.spr_u2026_, var4.length - (var11 - 1) * this.spr_u2026_);
         } else {
            System.arraycopy(var10, 0, var4, (var11 - 1) * this.spr_u2026_, var10.length);
         }

         ++var11;
      }

      return var4;
   }


   private void spr_u253B__u2030_(byte[] input, int offset, byte[] output) {
      int carry = (output[output.length - 1] & 255) + (input[offset + output.length - 1] & 255) + 1;
      output[output.length - 1] = (byte)carry;
      carry >>>= 8;

      for (int index = output.length - 2; index >= 0; index--) {
         carry += (output[index] & 255) + (input[offset + index] & 255);
         output[index] = (byte)carry;
         carry >>>= 8;
      }
   }
}
