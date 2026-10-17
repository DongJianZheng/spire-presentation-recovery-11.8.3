package com.spire.presentation.packages;

public class sprvyf {
   private final int spr_u201D_;
   private final sprncg spr_u2031_;

   public void spr_u2524__u2243_/* $VF was: spr┤≃ */(byte[] abyte, int i, int j, int[] aint, int k, int l) {
      byte b0 = 0;
      int i1 = 0;

      int j1;
      for (int k1 = j1 = 0; k1 < l; k1 = j1) {
         if (i1 == 0) {
            b0 = abyte[i];
            i1 += 8;
            i++;
         }

         i1 -= this.spr_u2031_.spr_u201D_;
         int l1 = k;
         int i2 = b0 >>> i1;
         k++;
         i2 &= j - 1;
         j1++;
         aint[l1] = i2;
      }
   }

   public sprvyf(sprncg sprncg) {
      this.spr_u2031_ = sprncg;
      this.spr_u201D_ = this.spr_u2031_.spr_u201C_;
   }

   public byte[] spr_u2541__u222F_/* $VF was: spr╁∯ */(byte[] abyte, byte[] abyte1, byte[] abyte2, sprydg sprydg) {
      sprydg sprydgx = new sprydg(sprydg);
      int[] aint1 = new int[this.spr_u2031_.spr_u203C_];
      int l1 = 1;
      int[] aint = aint1;
      this.spr_u2524__u2243_/* $VF was: spr┤≃ */(abyte, 0, this.spr_u201D_, aint, 0, this.spr_u2031_.spr_u2031_);
      int i = 0;

      int j;
      for (int l = j = 0; l < this.spr_u2031_.spr_u2031_; l = j) {
         int k1 = this.spr_u201D_ - 1;
         l1 = aint[j];
         j++;
         i += k1 - l1;
      }

      if (this.spr_u2031_.spr_u201D_ % 8 != 0) {
         i <<= 8 - this.spr_u2031_.spr_u2021_ * this.spr_u2031_.spr_u201D_ % 8;
      }

      j = (this.spr_u2031_.spr_u2021_ * this.spr_u2031_.spr_u201D_ + 7) / 8;
      this.spr_u2524__u2243_/* $VF was: spr┤≃ */(sprpxe.spr_u2046__u2021_/* $VF was: spr⁆‡ */(i), 4 - j, this.spr_u201D_, aint, this.spr_u2031_.spr_u2031_, this.spr_u2031_.spr_u2021_);
      byte[][] abyte5 = new byte[this.spr_u2031_.spr_u203C_][];
      boolean flag = true;
      byte[][] abyte3 = abyte5;

      int k;
      for (int i1 = k = 0; i1 < this.spr_u2031_.spr_u203C_; i1 = k) {
         sprydgx.spr_u2585__u06E9_/* $VF was: spr▅۩ */(5);
         sprydgx.spr_u2502__u2243_/* $VF was: spr│≃ */(sprydg.spr_u2121__u2242_/* $VF was: spr℡≂ */());
         sprydgx.spr_u252B__u2243_/* $VF was: spr┫≃ */(k);
         sprydgx.spr_u2521__u2242_/* $VF was: spr┡≂ */(0);
         byte[] abyte4 = this.spr_u2031_.spr_u2511__u2243_/* $VF was: spr┑≃ */(abyte2, abyte1, sprydgx);
         sprydgx.spr_u2585__u06E9_/* $VF was: spr▅۩ */(0);
         sprydgx.spr_u2502__u2243_/* $VF was: spr│≃ */(sprydg.spr_u2121__u2242_/* $VF was: spr℡≂ */());
         sprydgx.spr_u252B__u2243_/* $VF was: spr┫≃ */(k);
         sprydgx.spr_u2521__u2242_/* $VF was: spr┡≂ */(0);
         int j1 = k;
         byte[] abyte6 = this.spr_u2122__u222F_/* $VF was: spr™∯ */(abyte4, 0, aint[k], abyte2, sprydgx);
         k++;
         abyte3[j1] = abyte6;
      }

      return sproze.spr_u2551__u2046_/* $VF was: spr║⁆ */(abyte3);
   }

   public byte[] spr_u2102__u222E_/* $VF was: sprℂ∮ */(byte[] abyte, byte[] abyte1, sprydg sprydg) {
      sprydg sprydgx = new sprydg(sprydg);
      byte[][] abyte5 = new byte[this.spr_u2031_.spr_u203C_][];
      boolean flag = true;
      byte[][] abyte2 = abyte5;

      int i;
      for (int j = i = 0; j < this.spr_u2031_.spr_u203C_; j = i) {
         sprydg sprydgxx;
         sprydg sprydgxxx = sprydgxx = new sprydg(sprydg);
         sprydgxx.spr_u2585__u06E9_/* $VF was: spr▅۩ */(5);
         sprydgxx.spr_u2502__u2243_/* $VF was: spr│≃ */(sprydg.spr_u2121__u2242_/* $VF was: spr℡≂ */());
         sprydgxx.spr_u252B__u2243_/* $VF was: spr┫≃ */(i);
         sprydgxx.spr_u2521__u2242_/* $VF was: spr┡≂ */(0);
         byte[] abyte3 = this.spr_u2031_.spr_u2511__u2243_/* $VF was: spr┑≃ */(abyte1, abyte, sprydgxx);
         sprydgxxx.spr_u2585__u06E9_/* $VF was: spr▅۩ */(0);
         sprydgxx.spr_u2502__u2243_/* $VF was: spr│≃ */(sprydg.spr_u2121__u2242_/* $VF was: spr℡≂ */());
         sprydgxxx.spr_u252B__u2243_/* $VF was: spr┫≃ */(i);
         sprydgxxx.spr_u2521__u2242_/* $VF was: spr┡≂ */(0);
         int k = i;
         byte[] abyte4 = this.spr_u2122__u222F_/* $VF was: spr™∯ */(abyte3, 0, this.spr_u201D_ - 1, abyte1, sprydgxx);
         i++;
         abyte2[k] = abyte4;
      }

      sprydgx.spr_u2585__u06E9_/* $VF was: spr▅۩ */(1);
      sprydgx.spr_u2502__u2243_/* $VF was: spr│≃ */(sprydg.spr_u2121__u2242_/* $VF was: spr℡≂ */());
      return this.spr_u2031_.spr_u232B__u2242_/* $VF was: spr⌫≂ */(abyte1, sprydgx, sproze.spr_u2551__u2046_/* $VF was: spr║⁆ */(abyte2));
   }

   public byte[] spr_u2122__u222F_/* $VF was: spr™∯ */(byte[] abyte, int i, int j, byte[] abyte1, sprydg sprydg) {
      if (j == 0) {
         return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      }

      if (i + j > this.spr_u201D_ - 1) {
         return null;
      }

      byte[] abyte2 = abyte;

      int k;
      for (int l = k = 0; l < j; l = k) {
         sprydg.spr_u2521__u2242_/* $VF was: spr┡≂ */(i + k);
         k++;
         abyte2 = this.spr_u2031_.spr_u2500__u2242_/* $VF was: spr─≂ */(abyte1, sprydg, abyte2);
      }

      return abyte2;
   }

   public byte[] spr_u222B__u222F_/* $VF was: spr∫∯ */(byte[] abyte, byte[] abyte1, byte[] abyte2, sprydg sprydg) {
      sprydg sprydgx = new sprydg(sprydg);
      int[] aint1 = new int[this.spr_u2031_.spr_u203C_];
      int l1 = 1;
      int[] aint = aint1;
      this.spr_u2524__u2243_/* $VF was: spr┤≃ */(abyte1, 0, this.spr_u201D_, aint, 0, this.spr_u2031_.spr_u2031_);
      int i = 0;

      int j;
      for (int l = j = 0; l < this.spr_u2031_.spr_u2031_; l = j) {
         int k1 = this.spr_u201D_ - 1;
         l1 = aint[j];
         j++;
         i += k1 - l1;
      }

      i <<= 8 - this.spr_u2031_.spr_u2021_ * this.spr_u2031_.spr_u201D_ % 8;
      j = (this.spr_u2031_.spr_u2021_ * this.spr_u2031_.spr_u201D_ + 7) / 8;
      this.spr_u2524__u2243_/* $VF was: spr┤≃ */(sprpxe.spr_u2046__u2021_/* $VF was: spr⁆‡ */(i), 4 - j, this.spr_u201D_, aint, this.spr_u2031_.spr_u2031_, this.spr_u2031_.spr_u2021_);
      byte[] abyte6 = new byte[this.spr_u2031_.spr_u00B6_];
      boolean flag1 = true;
      byte[] abyte3 = abyte6;
      byte[][] abyte5 = new byte[this.spr_u2031_.spr_u203C_][];
      boolean flag = true;
      byte[][] abyte4 = abyte5;

      int k;
      for (int i1 = k = 0; i1 < this.spr_u2031_.spr_u203C_; i1 = k) {
         int j1 = k;
         sprydg.spr_u252B__u2243_/* $VF was: spr┫≃ */(k);
         System.arraycopy(abyte, k * this.spr_u2031_.spr_u00B6_, abyte3, 0, this.spr_u2031_.spr_u00B6_);
         byte[] abyte7 = this.spr_u2122__u222F_/* $VF was: spr™∯ */(abyte3, aint[k], this.spr_u201D_ - 1 - aint[k], abyte2, sprydg);
         k++;
         abyte4[j1] = abyte7;
      }

      sprydgx.spr_u2585__u06E9_/* $VF was: spr▅۩ */(1);
      sprydgx.spr_u2502__u2243_/* $VF was: spr│≃ */(sprydg.spr_u2121__u2242_/* $VF was: spr℡≂ */());
      return this.spr_u2031_.spr_u232B__u2242_/* $VF was: spr⌫≂ */(abyte2, sprydgx, sproze.spr_u2551__u2046_/* $VF was: spr║⁆ */(abyte4));
   }
}
