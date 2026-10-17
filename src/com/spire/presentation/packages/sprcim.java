package com.spire.presentation.packages;

public class sprcim {
   public int spr_u203C_ = 11994318;
   public static final int spr_u201D_ = 25578747;
   public static final int spr_u2031_ = 11994318;

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u203C_ = 11994318;
   }

   public void spr_u2586__u2476_/* $VF was: spr▆⑶ */(int i) {
      int l = 0;
      this.spr_u203C_ ^= i << 16;

      for (int j = 0; l < 8; l = j) {
         int k = this.spr_u203C_ << 8 >> 31 & 25578747;
         int i1 = this.spr_u203C_ << 1;
         j++;
         this.spr_u203C_ = i1 ^ k;
      }
   }

   public void spr_u2243__u2476_/* $VF was: spr≃⑶ */(byte[] abyte, int i) {
      this.spr_u2586__u2476_/* $VF was: spr▆⑶ */(abyte[i + 0] & 255);
      this.spr_u2586__u2476_/* $VF was: spr▆⑶ */(abyte[i + 1] & 255);
      this.spr_u2586__u2476_/* $VF was: spr▆⑶ */(abyte[i + 2] & 255);
   }

   public int spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_ & 16777215;
   }
}
