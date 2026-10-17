package com.spire.presentation.packages;

public class spryfb {
   public int spr_u203C_;
   public byte[] spr_u201D_;
   public int spr_u2031_;

   public spryfb spr_u2590__u2042_/* $VF was: spr▐⁂ */(int i) {
      spryfb spryfb = new spryfb();
      int l = 0;
      spryfb.spr_u203C_ = (i + 7) / 8;
      byte[] abyte = new byte[spryfb.spr_u203C_];
      boolean flag = true;
      spryfb.spr_u201D_ = abyte;

      for (int j = 0; l < spryfb.spr_u203C_; l = j) {
         int i1 = j;
         byte b0 = this.spr_u201D_[j];
         j++;
         spryfb.spr_u201D_[i1] = b0;
      }

      spryfb.spr_u2031_ = i % 8;
      if (spryfb.spr_u2031_ == 0) {
         spryfb.spr_u2031_ = 8;
         return spryfb;
      } else {
         int k = 32 - spryfb.spr_u2031_;
         spryfb.spr_u201D_[spryfb.spr_u203C_ - 1] = (byte)(spryfb.spr_u201D_[spryfb.spr_u203C_ - 1] << k >>> k);
         return spryfb;
      }
   }

   public void spr_u2447__u2042_/* $VF was: spr⑇⁂ */(byte i) {
      if (this.spr_u203C_ == this.spr_u201D_.length) {
         this.spr_u201D_ = sprogb.spr_u257A__u2042_/* $VF was: spr╺⁂ */(this.spr_u201D_, 2 * this.spr_u201D_.length);
      }

      if (this.spr_u203C_ == 0) {
         this.spr_u203C_ = 1;
         this.spr_u201D_[0] = (byte)i;
         this.spr_u2031_ = 8;
      } else if (this.spr_u2031_ == 8) {
         this.spr_u201D_[this.spr_u203C_++] = (byte)i;
      } else {
         int j = 8 - this.spr_u2031_;
         this.spr_u201D_[this.spr_u203C_ - 1] = (byte)(this.spr_u201D_[this.spr_u203C_ - 1] | (i & 0xFF) << this.spr_u2031_);
         this.spr_u201D_[this.spr_u203C_++] = (byte)((i & 0xFF) >> j);
      }
   }

   public void spr_u2121__u2042_/* $VF was: spr℡⁂ */(byte[] abyte) {
      int i;
      for (int j = i = 0; j != abyte.length; j = i) {
         this.spr_u2447__u2042_/* $VF was: spr⑇⁂ */(abyte[i++]);
      }
   }

   public int spr_u2515__u2042_/* $VF was: spr┕⁂ */(int i) {
      int j;
      int k = (j = (this.spr_u203C_ - 1) * 8 + this.spr_u2031_ - i) / 8;
      int l = j % 8;
      int i1 = (this.spr_u201D_[k] & 255) >>> l;
      int j1 = 8 - l;

      int k1;
      for (int l1 = k1 = k + 1; l1 < this.spr_u203C_; l1 = ++k1) {
         int i2 = this.spr_u201D_[k1] & 255;
         int j2 = j1;
         j1 += 8;
         i1 |= i2 << j2;
      }

      return i1;
   }

   public spryfb() {
      byte[] abyte = new byte[4];
      boolean flag = true;
      this.spr_u201D_ = abyte;
   }

   public byte[] spr_u00A7__u00AC_/* $VF was: spr§¬ */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }
}
