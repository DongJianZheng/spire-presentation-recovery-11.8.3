package com.spire.presentation.packages;

import java.awt.image.WritableRaster;

public final class sprhmea implements sprpca {
   private final byte[] spr_u201D_;
   private final byte spr_u2031_;

   @Override
   public void spr_u253B__u2018_/* $VF was: spr┻‘ */(WritableRaster writableraster) {
      int i = writableraster.getWidth();
      int j = writableraster.getHeight();
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;

      int k;
      int l;
      for (int j2 = k = 0; j2 < j; j2 = ++k) {
         for (int k2 = l = i - 1; k2 >= 0; k2 = l) {
            int i1 = 8 >> this.spr_u2031_;
            int j1 = 1 << this.spr_u2031_;
            int k1 = l / j1;
            int l1 = i1 * (l % j1);
            int i2 = writableraster.getSample(k1, k, 1) >> l1 & (1 << i1) - 1;
            System.arraycopy(this.spr_u201D_, i2 * 4, abyte, 0, 4);
            writableraster.setDataElements(l--, k, abyte);
         }
      }
   }

   public sprhmea(byte[] abyte, byte i) {
      this.spr_u201D_ = abyte;
      this.spr_u2031_ = (byte)i;
   }
}
