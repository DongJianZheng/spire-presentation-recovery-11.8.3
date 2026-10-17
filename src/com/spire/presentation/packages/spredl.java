package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;

public class spredl implements sprgf {
   private final int spr_u2046_;
   private int spr_u2122_;
   private final int spr_u2021_;
   private final int spr_u2022_;
   private final ByteArrayOutputStream spr_u00AE_;
   private final int spr_u00A9_;
   private final int spr_u2019_;
   private final int spr_u00B6_;
   private final int[] spr_u201C_;
   private final int spr_u2018_ = 48;
   private byte[] spr_u2020_;
   private final int spr_u2026_;
   private final int spr_u203C_;
   private int spr_u201D_;
   private sprrdl spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u2020_, (byte)0);
      this.spr_u201D_ = 2;
      this.spr_u2031_ = sprrdl.spr_u203C_;
      this.spr_u2122_ = 16;
      this.spr_u00AE_.reset();
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("g}PvFsT2wsLz");
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return 32;
   }

   public spredl() {
      this.spr_u2022_ = 16;
      this.spr_u2021_ = 1;
      this.spr_u2046_ = 2;
      this.spr_u00B6_ = 12;
      this.spr_u2019_ = 3;
      this.spr_u2026_ = 4;
      this.spr_u00A9_ = 12;
      this.spr_u203C_ = 16;
      int[] aint = new int[12];
      boolean flag1 = true;
      aint[0] = 88;
      aint[1] = 56;
      aint[2] = 960;
      aint[3] = 208;
      aint[4] = 288;
      aint[5] = 20;
      aint[6] = 96;
      aint[7] = 44;
      aint[8] = 896;
      aint[9] = 240;
      aint[10] = 416;
      aint[11] = 18;
      this.spr_u201C_ = aint;
      this.spr_u00AE_ = new ByteArrayOutputStream();
      byte[] abyte = new byte[48];
      boolean flag = true;
      this.spr_u2020_ = abyte;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (i + j > abyte.length) {
         throw new sprddl(sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("?Z&A\"\u00144A0R3Fv@9[vG>[$@"));
      }

      this.spr_u00AE_.write(abyte, i, j);
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u00AE_.write(i);
   }

   public void spr_u3028__u2449_/* $VF was: spr〨⑉ */(byte[] abyte, int i, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < j; i1 = l) {
         int j1 = l;
         byte b0 = (byte)(this.spr_u2020_[l] ^ abyte[i]);
         i++;
         l++;
         this.spr_u2020_[j1] = b0;
      }

      this.spr_u2020_[j] = (byte)(this.spr_u2020_[j] ^ 1);
      this.spr_u2020_[47] = (byte)(this.spr_u2020_[47] ^ (this.spr_u2031_ == sprrdl.spr_u203C_ ? k & 1 : k));
      this.spr_u201D_ = 1;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      if (32 + i > abyte.length) {
         throw new sprwjl(sprbjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("PgKbJf\u001fpJtYwM2Va\u001ffP}\u001faW}Mf"));
      }

      byte[] abyte1 = this.spr_u00AE_.toByteArray();
      int j = 0;
      int k = this.spr_u00AE_.size();
      byte b0 = 3;

      int l;
      do {
         if (this.spr_u201D_ != 2) {
            this.spr_u222F__u2449_/* $VF was: spr∯⑉ */(null, 0, 0, 0);
         }

         l = Math.min(k, this.spr_u2122_);
         this.spr_u3028__u2449_/* $VF was: spr〨⑉ */(abyte1, j, l, b0);
         b0 = 0;
         j += l;
      } while ((k -= l) != 0);

      this.spr_u222F__u2449_/* $VF was: spr∯⑉ */(abyte, i, 16, 64);
      this.spr_u3028__u2449_/* $VF was: spr〨⑉ */(null, 0, 0, 0);
      this.spr_u222F__u2449_/* $VF was: spr∯⑉ */(abyte, i + 16, 16, 0);
      return 32;
   }

   private void spr_u222F__u2449_(byte[] arg0, int arg1, int arg2, int arg3) {
      if (this.spr_u2031_ != sprrdl.spr_u203C_) {
         byte[] var10000 = this.spr_u2020_;
         var10000[47] = (byte)(var10000[47] ^ arg3);
      }

      int[] var19 = new int[12];
      int var10002 = 1;
      int[] var5 = var19;
      sprpxe.spr_u322D__u20DF__u201D_(this.spr_u2020_, 0, var5, 0, var5.length);
      var19 = new int[12];
      var10002 = 1;
      int[] var8 = var19;
      var19 = new int[4];
      var10002 = 1;
      int[] var9 = var19;
      var19 = new int[4];
      var10002 = 1;
      int[] var10 = var19;

      int var11;
      for(int var23 = var11 = 0; var23 < 12; var23 = var11) {
         int var6;
         for(int var24 = var6 = 0; var24 < 4; var24 = var6) {
            int var10001 = var6;
            var10002 = var5[this.spr_u2476__u244A_(var6, 0)] ^ var5[this.spr_u2476__u244A_(var6, 1)] ^ var5[this.spr_u2476__u244A_(var6, 2)];
            ++var6;
            var9[var10001] = var10002;
         }

         for(int var25 = var6 = 0; var25 < 4; var25 = var6) {
            int var7 = var9[var6 + 3 & 3];
            int var32 = var6;
            var10002 = this.spr_u2530__u244A_(var7, 5) ^ this.spr_u2530__u244A_(var7, 14);
            ++var6;
            var10[var32] = var10002;
         }

         for(int var26 = var6 = 0; var26 < 4; var26 = var6) {
            int var17;
            for(int var27 = var17 = 0; var27 < 3; var27 = var17) {
               int var33 = this.spr_u2476__u244A_(var6, var17);
               var10002 = var5[var33] ^ var10[var6];
               ++var17;
               var5[var33] = var10002;
            }

            ++var6;
         }

         for(int var28 = var6 = 0; var28 < 4; var28 = var6) {
            var8[this.spr_u2476__u244A_(var6, 0)] = var5[this.spr_u2476__u244A_(var6, 0)];
            var8[this.spr_u2476__u244A_(var6, 1)] = var5[this.spr_u2476__u244A_(var6 + 3, 1)];
            int var34 = this.spr_u2476__u244A_(var6, 2);
            var10002 = this.spr_u2530__u244A_(var5[this.spr_u2476__u244A_(var6, 2)], 11);
            ++var6;
            var8[var34] = var10002;
         }

         var8[0] ^= this.spr_u201C_[var11];

         for(int var29 = var6 = 0; var29 < 4; var29 = var6) {
            int var18;
            for(int var30 = var18 = 0; var30 < 3; var30 = var18) {
               int var35 = this.spr_u2476__u244A_(var6, var18);
               var10002 = var8[this.spr_u2476__u244A_(var6, var18)] ^ ~var8[this.spr_u2476__u244A_(var6, var18 + 1)] & var8[this.spr_u2476__u244A_(var6, var18 + 2)];
               ++var18;
               var5[var35] = var10002;
            }

            ++var6;
         }

         for(int var31 = var6 = 0; var31 < 4; var31 = var6) {
            var8[this.spr_u2476__u244A_(var6, 0)] = var5[this.spr_u2476__u244A_(var6, 0)];
            var8[this.spr_u2476__u244A_(var6, 1)] = this.spr_u2530__u244A_(var5[this.spr_u2476__u244A_(var6, 1)], 1);
            int var36 = this.spr_u2476__u244A_(var6, 2);
            var10002 = this.spr_u2530__u244A_(var5[this.spr_u2476__u244A_(var6 + 2, 2)], 8);
            ++var6;
            var8[var36] = var10002;
         }

         ++var11;
         System.arraycopy(var8, 0, var5, 0, 12);
      }

      sprpxe.spr_u258C__u222C_(var5, 0, var5.length, this.spr_u2020_, 0);
      this.spr_u201D_ = 2;
      if (arg0 != null) {
         System.arraycopy(this.spr_u2020_, 0, arg0, arg1, arg2);
      }

   }

   private int spr_u2476__u244A_(int arg0, int arg1) {
      return arg1 % 3 * 4 + arg0 % 4;
   }

   private int spr_u2530__u244A_(int arg0, int arg1) {
      return arg0 << (arg1 & 31) ^ arg0 >>> (32 - arg1 & 31);
   }
}
