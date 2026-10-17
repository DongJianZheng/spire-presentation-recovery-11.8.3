package com.spire.presentation.packages;

public class sprqrk implements sprot {
   private long[][] spr_u2031_;

   @Override
   public void spr_u00B6__u00AC_/* $VF was: spr¶¬ */(long[] along) {
      long[] along2 = new long[4];
      boolean flag = true;
      long[] along1 = along2;
      int j = 30;
      sprxqk.spr_u2046__u2326_/* $VF was: spr⁆⌦ */(this.spr_u2031_[(int)(along[3] >>> 56) & 0xFF], along1);

      for (int i = 30; j >= 0; j = i) {
         sprxqk.spr_u2582__u2447_/* $VF was: spr▂⑇ */(along1, along1);
         along2 = this.spr_u2031_[(int)(along[i >>> 3] >>> ((i & 7) << 3)) & 0xFF];
         i--;
         sprxqk.spr_u258B__u2327_/* $VF was: spr▋⌧ */(along2, along1, along1);
      }

      sprxqk.spr_u2046__u2326_/* $VF was: spr⁆⌦ */(along1, along);
   }

   @Override
   public void spr_u2157__u2013_/* $VF was: spr⅗– */(long[] along) {
      long[] along1;
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = new long[256][4];
         along1 = along;
      } else {
         if (sprxqk.spr_u2516__u2447_/* $VF was: spr┖⑇ */(along, this.spr_u2031_[1])) {
            return;
         }

         along1 = along;
      }

      sprxqk.spr_u2046__u2326_/* $VF was: spr⁆⌦ */(along1, this.spr_u2031_[1]);

      byte b0;
      for (byte b1 = b0 = 2; b1 < 256; b1 = b0) {
         sprxqk.spr_u2042__u2449_/* $VF was: spr⁂⑉ */(this.spr_u2031_[b0 >> 1], this.spr_u2031_[b0]);
         along1 = this.spr_u2031_[b0];
         long[] along2 = this.spr_u2031_[1];
         int i = b0 + 1;
         b0 += 2;
         sprxqk.spr_u258B__u2327_/* $VF was: spr▋⌧ */(along1, along2, this.spr_u2031_[i]);
      }
   }
}
