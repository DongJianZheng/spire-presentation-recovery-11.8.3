package com.spire.presentation.packages;

public class sprvdd extends sprngd {
   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u000e5\u0000H\b6\u0002V");
   }

   @Override
   public void spr_u00A7__uFE3C_/* $VF was: spr§︼ */(byte[] abyte, byte[] abyte1) {
      int i2 = this.spr_u2026_ = 0;
      byte[] abyte2 = new byte[256];
      boolean flag = true;
      this.spr_u201D_ = abyte2;

      for (int i = 0; i2 < 256; i2 = i) {
         int j2 = i;
         byte b3 = (byte)i;
         i++;
         this.spr_u201D_[j2] = b3;
      }

      int j;
      for (int k = j = 0; k < 768; k = j) {
         this.spr_u2026_ = this.spr_u201D_[this.spr_u2026_ + this.spr_u201D_[j & 0xFF] + abyte[j % abyte.length] & 0xFF];
         byte b0 = this.spr_u201D_[j & 0xFF];
         this.spr_u201D_[j & 0xFF] = this.spr_u201D_[this.spr_u2026_ & 0xFF];
         int j1 = this.spr_u2026_ & 255;
         j++;
         this.spr_u201D_[j1] = b0;
      }

      for (int l = j = 0; l < 768; l = j) {
         this.spr_u2026_ = this.spr_u201D_[this.spr_u2026_ + this.spr_u201D_[j & 0xFF] + abyte1[j % abyte1.length] & 0xFF];
         byte b1 = this.spr_u201D_[j & 0xFF];
         this.spr_u201D_[j & 0xFF] = this.spr_u201D_[this.spr_u2026_ & 0xFF];
         int k1 = this.spr_u2026_ & 255;
         j++;
         this.spr_u201D_[k1] = b1;
      }

      for (int i1 = j = 0; i1 < 768; i1 = j) {
         this.spr_u2026_ = this.spr_u201D_[this.spr_u2026_ + this.spr_u201D_[j & 0xFF] + abyte[j % abyte.length] & 0xFF];
         byte b2 = this.spr_u201D_[j & 0xFF];
         this.spr_u201D_[j & 0xFF] = this.spr_u201D_[this.spr_u2026_ & 0xFF];
         int l1 = this.spr_u2026_ & 255;
         j++;
         this.spr_u201D_[l1] = b2;
      }

      this.spr_u2020_ = 0;
   }
}
