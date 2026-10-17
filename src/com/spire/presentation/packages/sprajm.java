package com.spire.presentation.packages;

public class sprajm extends sprcim {
   private static final int[] spr_static_spr_u203C_;
   private static final int[] spr_u201D_;
   private static final int[] spr_u2031_;

   static {
      int[] aint3 = new int[256];
      int j2 = 1;
      int[] aint = aint3;
      aint3 = new int[256];
      j2 = 1;
      int[] aint1 = aint3;
      aint3 = new int[256];
      j2 = 1;
      int[] aint2 = aint3;
      int i = 8388608;

      byte b0;
      for (byte b1 = (byte)(b0 = 1); b1 < 256; b1 = (byte)(b0 <<= 1)) {
         int j = i << 8 >> 31 & 25578747;
         i = i << 1 ^ j;

         int k;
         for (int k1 = k = 0; k1 < b0; k1 = k) {
            int i2 = b0 + k;
            j2 = i ^ aint[k];
            k++;
            aint[i2] = j2;
         }
      }

      for (int l1 = b0 = 1; l1 < 256; l1 = b0) {
         int i1;
         int j1;
         int l = ((j1 = ((i1 = aint[b0]) & 65535) << 8 ^ aint[i1 >> 16 & 0xFF]) & 65535) << 8 ^ aint[j1 >> 16 & 0xFF];
         aint1[b0] = j1;
         aint2[b0++] = l;
      }

      spr_static_spr_u203C_ = aint;
      spr_u2031_ = aint1;
      spr_u201D_ = aint2;
   }

   @Override
   public void spr_u2243__u2476_/* $VF was: spr≃⑶ */(byte[] abyte, int i) {
      this.spr_u203C_ = spr_u201D_[(abyte[i + 0] ^ this.spr_u203C_ >> 16) & 0xFF] ^ spr_u2031_[(abyte[i + 1] ^ this.spr_u203C_ >> 8) & 0xFF] ^ spr_static_spr_u203C_[(abyte[i + 2] ^ this.spr_u203C_) & 0xFF];
   }

   @Override
   public void spr_u2586__u2476_/* $VF was: spr▆⑶ */(int i) {
      int j = (i ^ this.spr_u203C_ >> 16) & 0xFF;
      this.spr_u203C_ = this.spr_u203C_ << 8 ^ spr_static_spr_u203C_[j];
   }
}
