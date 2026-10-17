package com.spire.presentation.packages;

public class sprkvca implements sprtba {
   private final long[][][] spr_u2031_;

   @Override
   public void spr_u252F__uFEFF__u2014_/* $VF was: spr┯﻿— */(byte[] abyte) {
      long[][] along6 = new long[256][];
      boolean flag = true;
      this.spr_u2031_[0] = along6;
      short short2 = 64;
      along6 = this.spr_u2031_[0];
      long[] along5 = new long[4];
      boolean flag2 = true;
      along6[0] = along5;
      this.spr_u2031_[0][128] = sprudda.spr_u2102__u215A_/* $VF was: sprℂ⅚ */(abyte);

      for (byte b0 = 64; short2 >= 1; short2 = b0 >>= 1) {
         long[] along = (long[])this.spr_u2031_[0][b0 + b0].clone();
         sprudda.spr_u2156__u2446_/* $VF was: spr⅖⑆ */(along);
         this.spr_u2031_[0][b0] = along;
      }

      int j = 0;

      while (true) {
         int i;
         byte b1;
         for (byte b2 = b1 = 2; b2 < 256; b2 = b1 += b1) {
            for (int k = i = 1; k < b1; k = i) {
               long[] along1;
               sprudda.spr_u2042__uFE3C_/* $VF was: spr⁂︼ */(along1 = (long[])this.spr_u2031_[j][b1].clone(), this.spr_u2031_[j][i]);
               long[][] along3 = this.spr_u2031_[j];
               int l = b1 + i;
               i++;
               along3[l] = along1;
            }
         }

         if (++j == 16) {
            return;
         }

         along6 = new long[256][];
         flag = true;
         this.spr_u2031_[j] = along6;
         short2 = 128;
         long[][] along4 = this.spr_u2031_[j];
         long[] along7 = new long[4];
         boolean flag1 = true;
         along4[0] = along7;

         for (short short1 = 128; short2 > 0; short2 = short1 >>= 1) {
            long[] along2 = (long[])this.spr_u2031_[j - 1][short1].clone();
            sprudda.spr_u3020__u2446_/* $VF was: spr〠⑆ */(along2);
            this.spr_u2031_[j][short1] = along2;
         }
      }
   }

   public sprkvca() {
      long[][][] along = new long[16][][];
      boolean flag = true;
      this.spr_u2031_ = along;
   }

   @Override
   public void spr_u2020__uFEFF__u2014_/* $VF was: spr†﻿— */(byte[] abyte) {
      long[] along2 = new long[4];
      boolean flag = true;
      long[] along = along2;

      int i;
      for (int j = i = 0; j != 16; j = i) {
         long[] along1 = this.spr_u2031_[i][spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[i], 6)];
         along[0] = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along[0], 10) ^ spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along1[0], 10), 10);
         along[1] = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along[1], 10) ^ spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along1[1], 10), 10);
         along[2] = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along[2], 10) ^ spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along1[2], 10), 10);
         long k = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along[3], 10) ^ spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along1[3], 10), 10);
         i++;
         along[3] = k;
      }

      sprdbda.spr_u2543__u215A_/* $VF was: spr╃⅚ */(along[0], abyte, 0);
      sprdbda.spr_u2543__u215A_/* $VF was: spr╃⅚ */(along[1], abyte, 4);
      sprdbda.spr_u2543__u215A_/* $VF was: spr╃⅚ */(along[2], abyte, 8);
      sprdbda.spr_u2543__u215A_/* $VF was: spr╃⅚ */(along[3], abyte, 12);
   }
}
