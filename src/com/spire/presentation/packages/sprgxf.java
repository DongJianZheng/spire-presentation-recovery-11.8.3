package com.spire.presentation.packages;

public class sprgxf extends sprsag {
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u2026_[this.spr_u203C_++] ^= i;
      if (this.spr_u203C_ == 32) {
         this.spr_u215E__u2242_/* $VF was: spr⅞≂ */(this.spr_u2026_);
         this.spr_u203C_ = 0;
      }
   }

   public sprgxf(byte[] abyte) {
      byte[] abyte2 = new byte[640];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      this.spr_u2543__u2013_/* $VF was: spr╃– */(abyte1, 0, abyte1.length);
      this.spr_u201D_ = new long[10][8];
      this.spr_u2031_ = new int[10][8];

      int i;
      for (int j = i = 0; j < 10; j = i) {
         this.spr_u2554__u2242_/* $VF was: spr╔≂ */(this.spr_u2031_[i], abyte1, i << 5);
         this.spr_u2578__u2242_/* $VF was: spr╸≂ */(this.spr_u201D_[i], abyte1, i++ << 6);
      }
   }

   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprvrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("c(Y(@(\u0006\u001a");
   }

   public int spr_u2543__u2013_/* $VF was: spr╃– */(byte[] abyte, int i, int j) {
      int k = j;
      int l = j;
      this.spr_u2026_[this.spr_u203C_] = (byte)(this.spr_u2026_[this.spr_u203C_] ^ 31);

      for (this.spr_u2026_[31] = (byte)(this.spr_u2026_[31] ^ 128); l >= 32; l = j) {
         this.spr_u215E__u2242_/* $VF was: spr⅞≂ */(this.spr_u2026_);
         int i1 = i;
         i += 32;
         System.arraycopy(this.spr_u2026_, 0, abyte, i1, 32);
         j -= 32;
      }

      if (j > 0) {
         this.spr_u215E__u2242_/* $VF was: spr⅞≂ */(this.spr_u2026_);
         System.arraycopy(this.spr_u2026_, 0, abyte, i, j);
      }

      this.spr_u2504_/* $VF was: spr┄ */();
      return k;
   }

   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      int k = i;
      int i1 = j + this.spr_u203C_ >> 5;

      int l;
      for (int l1 = l = 0; l1 < i1; l1 = l) {
         for (sprgxf sprgxf = this; sprgxf.spr_u203C_ < 32; sprgxf = this) {
            byte[] abyte1 = this.spr_u2026_;
            int i2 = this.spr_u203C_++;
            byte b1 = (byte)(abyte1[i2] ^ abyte[k]);
            k++;
            abyte1[i2] = b1;
         }

         l++;
         this.spr_u215E__u2242_/* $VF was: spr⅞≂ */(this.spr_u2026_);
         this.spr_u203C_ = 0;
      }

      for (int j1 = k; j1 < i + j; j1 = k) {
         byte[] abyte2 = this.spr_u2026_;
         int k1 = this.spr_u203C_++;
         byte b0 = (byte)(abyte2[k1] ^ abyte[k]);
         k++;
         abyte2[k1] = b0;
      }
   }
}
