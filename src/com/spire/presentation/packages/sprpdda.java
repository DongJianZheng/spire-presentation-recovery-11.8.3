package com.spire.presentation.packages;

public class sprpdda implements sprtba {
   private final long[][][] spr_u2031_;

   public sprpdda() {
      long[][][] along = new long[32][][];
      boolean flag = true;
      this.spr_u2031_ = along;
   }

   @Override
   public void spr_u252F__uFEFF__u2014_/* $VF was: spr┯﻿— */(byte[] abyte) {
      long[][] along9 = new long[16][];
      boolean flag1 = true;
      this.spr_u2031_[0] = along9;
      along9 = new long[16][];
      flag1 = true;
      this.spr_u2031_[1] = along9;
      byte b5 = 4;
      long[][] along10 = this.spr_u2031_[0];
      long[] along11 = new long[4];
      boolean flag3 = true;
      along10[0] = along11;
      along9 = this.spr_u2031_[1];
      long[] along8 = new long[4];
      boolean flag2 = true;
      along9[0] = along8;
      this.spr_u2031_[1][8] = sprudda.spr_u2102__u215A_/* $VF was: sprℂ⅚ */(abyte);

      for (byte b0 = 4; b5 >= 1; b5 = b0 >>= 1) {
         long[] along = (long[])this.spr_u2031_[1][b0 + b0].clone();
         sprudda.spr_u2156__u2446_/* $VF was: spr⅖⑆ */(along);
         this.spr_u2031_[1][b0] = along;
      }

      long[] along2 = (long[])this.spr_u2031_[1][1].clone();
      b5 = 4;
      sprudda.spr_u2156__u2446_/* $VF was: spr⅖⑆ */(along2);
      this.spr_u2031_[0][8] = along2;

      for (byte b1 = 4; b5 >= 1; b5 = b1 >>= 1) {
         long[] along3 = (long[])this.spr_u2031_[0][b1 + b1].clone();
         sprudda.spr_u2156__u2446_/* $VF was: spr⅖⑆ */(along3);
         this.spr_u2031_[0][b1] = along3;
      }

      int j = 0;

      while (true) {
         int i;
         byte b2;
         for (byte b4 = b2 = 2; b4 < 16; b4 = b2 += b2) {
            for (int k = i = 1; k < b2; k = i) {
               long[] along1;
               sprudda.spr_u2042__uFE3C_/* $VF was: spr⁂︼ */(along1 = (long[])this.spr_u2031_[j][b2].clone(), this.spr_u2031_[j][i]);
               long[][] along5 = this.spr_u2031_[j];
               int l = b2 + i;
               i++;
               along5[l] = along1;
            }
         }

         if (++j == 32) {
            return;
         }

         if (j > 1) {
            along9 = new long[16][];
            flag1 = true;
            this.spr_u2031_[j] = along9;
            b5 = 8;
            long[][] along6 = this.spr_u2031_[j];
            long[] along7 = new long[4];
            boolean flag = true;
            along6[0] = along7;

            for (byte b3 = 8; b5 > 0; b5 = b3 >>= 1) {
               long[] along4 = (long[])this.spr_u2031_[j - 2][b3].clone();
               sprudda.spr_u3020__u2446_/* $VF was: spr〠⑆ */(along4);
               this.spr_u2031_[j][b3] = along4;
            }
         }
      }
   }

   @Override
   public void spr_u2020__uFEFF__u2014_/* $VF was: spr†﻿— */(byte[] abyte) {
      long[] along2 = new long[4];
      boolean flag = true;
      long[] along = along2;

      int i;
      for (int j = i = 15; j >= 0; j = i) {
         long[] along1 = this.spr_u2031_[i + i][spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[i], 6) & 15];
         along[0] = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along[0], 10) ^ spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along1[0], 10), 10);
         along[1] = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along[1], 10) ^ spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along1[1], 10), 10);
         along[2] = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along[2], 10) ^ spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along1[2], 10), 10);
         along[3] = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along[3], 10) ^ spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along1[3], 10), 10);
         along1 = this.spr_u2031_[i + i + 1][(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[i], 6) & 240) >> 4];
         along[0] = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along[0], 10) ^ spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along1[0], 10), 10);
         along[1] = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along[1], 10) ^ spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along1[1], 10), 10);
         along[2] = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along[2], 10) ^ spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along1[2], 10), 10);
         long k = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along[3], 10) ^ spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(along1[3], 10), 10);
         i--;
         along[3] = k;
      }

      sprdbda.spr_u2543__u215A_/* $VF was: spr╃⅚ */(along[0], abyte, 0);
      sprdbda.spr_u2543__u215A_/* $VF was: spr╃⅚ */(along[1], abyte, 4);
      sprdbda.spr_u2543__u215A_/* $VF was: spr╃⅚ */(along[2], abyte, 8);
      sprdbda.spr_u2543__u215A_/* $VF was: spr╃⅚ */(along[3], abyte, 12);
   }
}
