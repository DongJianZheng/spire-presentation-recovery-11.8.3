package com.spire.presentation.packages;

public class sprjhf {
   public int spr_u203C_;
   public int spr_u201D_;
   public byte[] spr_u2031_;

   public sprjhf() {
      byte[] abyte = new byte[4];
      boolean flag = true;
      this.spr_u2031_ = abyte;
   }

   public void spr_u2447__u2042_/* $VF was: spr⑇⁂ */(byte i) {
      if (this.spr_u201D_ == this.spr_u2031_.length) {
         this.spr_u2031_ = sprdze.spr_u257A__u2042_/* $VF was: spr╺⁂ */(this.spr_u2031_, 2 * this.spr_u2031_.length);
      }

      if (this.spr_u201D_ == 0) {
         this.spr_u201D_ = 1;
         this.spr_u2031_[0] = (byte)i;
         this.spr_u203C_ = 8;
      } else if (this.spr_u203C_ == 8) {
         this.spr_u2031_[this.spr_u201D_++] = (byte)i;
      } else {
         int j = 8 - this.spr_u203C_;
         this.spr_u2031_[this.spr_u201D_ - 1] = (byte)(this.spr_u2031_[this.spr_u201D_ - 1] | (i & 0xFF) << this.spr_u203C_);
         this.spr_u2031_[this.spr_u201D_++] = (byte)((i & 0xFF) >> j);
      }
   }

   public int spr_u2515__u2042_/* $VF was: spr┕⁂ */(int i) {
      int j;
      int k = (j = (this.spr_u201D_ - 1) * 8 + this.spr_u203C_ - i) / 8;
      int l = j % 8;
      int i1 = (this.spr_u2031_[k] & 255) >>> l;
      int j1 = 8 - l;

      int k1;
      for (int l1 = k1 = k + 1; l1 < this.spr_u201D_; l1 = ++k1) {
         int i2 = this.spr_u2031_[k1] & 255;
         int j2 = j1;
         j1 += 8;
         i1 |= i2 << j2;
      }

      return i1;
   }

   public sprjhf spr_u2590__u2042_/* $VF was: spr▐⁂ */(int i) {
      sprjhf sprjhf = new sprjhf();
      int l = 0;
      sprjhf.spr_u201D_ = (i + 7) / 8;
      byte[] abyte = new byte[sprjhf.spr_u201D_];
      boolean flag = true;
      sprjhf.spr_u2031_ = abyte;

      for (int j = 0; l < sprjhf.spr_u201D_; l = j) {
         int i1 = j;
         byte b0 = this.spr_u2031_[j];
         j++;
         sprjhf.spr_u2031_[i1] = b0;
      }

      sprjhf.spr_u203C_ = i % 8;
      if (sprjhf.spr_u203C_ == 0) {
         sprjhf.spr_u203C_ = 8;
         return sprjhf;
      } else {
         int k = 32 - sprjhf.spr_u203C_;
         sprjhf.spr_u2031_[sprjhf.spr_u201D_ - 1] = (byte)(sprjhf.spr_u2031_[sprjhf.spr_u201D_ - 1] << k >>> k);
         return sprjhf;
      }
   }

   public byte[] spr_u00A7__u00AC_/* $VF was: spr§¬ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public void spr_u2121__u2042_/* $VF was: spr℡⁂ */(byte[] abyte) {
      int i;
      for (int j = i = 0; j != abyte.length; j = i) {
         this.spr_u2447__u2042_/* $VF was: spr⑇⁂ */(abyte[i++]);
      }
   }
}
