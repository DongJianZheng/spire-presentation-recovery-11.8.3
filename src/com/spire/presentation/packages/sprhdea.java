package com.spire.presentation.packages;

import java.awt.image.Raster;
import java.awt.image.WritableRaster;

public final class sprhdea implements sprpca {
   private final Raster spr_u201D_;
   private final byte spr_u2031_;

   public sprhdea(Raster raster, byte i) {
      this.spr_u201D_ = raster;
      this.spr_u2031_ = (byte)i;
   }

   @Override
   public void spr_u253B__u2018_/* $VF was: spr┻‘ */(WritableRaster writableraster) {
      int i = writableraster.getWidth();
      int j = writableraster.getHeight();
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;

      int k;
      int l;
      for (int i1 = k = 0; i1 < j; i1 = ++k) {
         for (int j1 = l = 0; j1 < i; j1 = l) {
            this.spr_u201D_.getDataElements(l >> this.spr_u2031_, k >> this.spr_u2031_, abyte);
            sprtiea sprtiea = new sprtiea(abyte);
            writableraster.getDataElements(l, k, abyte);
            int k1 = l;
            sprtiea.spr_u258E__u2120_/* $VF was: spr▎℠ */(sprtiea, abyte);
            l++;
            writableraster.setDataElements(k1, k, abyte);
         }
      }
   }

   public static byte spr_u258F__u2120_(byte arg0, byte arg1) {
      byte recoveredValue0 = com.spire.presentation.packages.sprhdea.spr_u00A9__uFEFF__u2014__uFEFF__u2014_((byte)(arg0), (byte)(arg1));
      return (byte)(recoveredValue0);
   }

   private static byte spr_u00A9__uFEFF__u2014__uFEFF__u2014_(byte arg0, byte arg1) {
      int recoveredValue0 = (arg0 * arg1);
      int recoveredValue1 = (recoveredValue0 >> 5);
      byte recoveredValue2 = (byte)(recoveredValue1);
      return (byte)(recoveredValue2);
   }
}
