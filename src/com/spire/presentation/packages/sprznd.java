package com.spire.presentation.packages;

public class sprznd implements sprmo {
   private int[][][] spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public void spr_u2020__uFEFF__u2014_/* $VF was: spr†﻿— */(byte[] abyte) {
      int[] aint2 = new int[4];
      int k = 1;
      int[] aint = aint2;

      int i;
      for (int j = i = 15; j >= 0; j = i) {
         int[] aint1 = this.spr_u201D_[i + i][abyte[i] & 15];
         aint[0] ^= aint1[0];
         aint[1] ^= aint1[1];
         aint[2] ^= aint1[2];
         aint[3] ^= aint1[3];
         aint1 = this.spr_u201D_[i + i + 1][(abyte[i] & 240) >>> 4];
         aint[0] ^= aint1[0];
         aint[1] ^= aint1[1];
         aint[2] ^= aint1[2];
         k = aint[3] ^ aint1[3];
         i--;
         aint[3] = k;
      }

      sprtsa.spr_u3020__u201D_/* $VF was: spr〠” */(aint, abyte, 0);
   }

   @Override
   public void spr_u252F__uFEFF__u2014_/* $VF was: spr┯﻿— */(byte[] abyte) {
      sprznd sprznd;
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new int[32][16][4];
         sprznd = this;
      } else {
         if (sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, abyte)) {
            return;
         }

         sprznd = this;
      }

      sprznd.spr_u2031_ = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      byte b3 = 4;
      sprdnd.spr_u25D1__uFE3C_/* $VF was: spr◑︼ */(abyte, this.spr_u201D_[1][8]);

      for (byte b0 = 4; b3 >= 1; b3 = b0 >>= 1) {
         sprdnd.spr_u258E__uFE3B_/* $VF was: spr▎︻ */(this.spr_u201D_[1][b0 + b0], this.spr_u201D_[1][b0]);
      }

      sprdnd.spr_u258E__uFE3B_/* $VF was: spr▎︻ */(this.spr_u201D_[1][1], this.spr_u201D_[0][8]);

      byte b2;
      for (byte b4 = (byte)(b2 = 4); b4 >= 1; b4 = (byte)(b2 >>= 1)) {
         sprdnd.spr_u258E__uFE3B_/* $VF was: spr▎︻ */(this.spr_u201D_[0][b2 + b2], this.spr_u201D_[0][b2]);
      }

      b2 = 0;

      while (true) {
         byte b1;
         int i;
         for (byte b5 = b1 = 2; b5 < 16; b5 = b1 += b1) {
            for (int j = i = 1; j < b1; j = i) {
               int[] aint = this.spr_u201D_[b2][b1];
               int[] aint1 = this.spr_u201D_[b2][i];
               int[][] aint2 = this.spr_u201D_[b2];
               int k = b1 + i;
               i++;
               sprdnd.spr_u2534__uFE3C_/* $VF was: spr┴︼ */(aint, aint1, aint2[k]);
            }
         }

         if (++b2 == 32) {
            return;
         }

         if (b2 > 1) {
            for (byte b6 = b1 = 8; b6 > 0; b6 = b1 >>= 1) {
               sprdnd.spr_u2020__uFE3C_/* $VF was: spr†︼ */(this.spr_u201D_[b2 - 2][b1], this.spr_u201D_[b2][b1]);
            }
         }
      }
   }
}
