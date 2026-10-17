package com.spire.presentation.packages;

import java.awt.color.ColorSpace;
import java.awt.image.BandedSampleModel;
import java.awt.image.PixelInterleavedSampleModel;
import javax.imageio.ImageTypeSpecifier;

public final class sprojea extends ImageTypeSpecifier {
   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprojea)) {
         return false;
      }

      sprojea sprojea = (sprojea)object;
      return this.colorModel.equals(sprojea.colorModel) && this.sampleModel.equals(sprojea.sampleModel);
   }

   public static ImageTypeSpecifier spr_u250E__u2121_/* $VF was: spr┎℡ */(ColorSpace colorspace, int[] aint, boolean i, boolean j) {
      return new sprojea(
         colorspace,
         (boolean)i,
         (boolean)j,
         new PixelInterleavedSampleModel(3, 1, 1, colorspace.getNumComponents() + (i ? 1 : 0), colorspace.getNumComponents() + (i ? 1 : 0), aint)
      );
   }

   public static javax.imageio.ImageTypeSpecifier spr_u2538__u2121_(java.awt.color.ColorSpace arg0, int[] arg1, int[] arg2, boolean arg3, boolean arg4) {
      com.spire.presentation.packages.sprojea recoveredValue3 = new com.spire.presentation.packages.sprojea((java.awt.color.ColorSpace)(arg0), (boolean)(arg3), (boolean)(arg4), (java.awt.image.SampleModel)((new java.awt.image.BandedSampleModel((int)(3), (int)(1), (int)(1), (int)(1), (int[])(arg1), (int[])(arg2)))));
      return (javax.imageio.ImageTypeSpecifier)(recoveredValue3);
   }


   private sprojea(java.awt.color.ColorSpace arg0, boolean arg1, boolean arg2, java.awt.image.SampleModel arg3) {
      com.spire.presentation.packages.sprogea recoveredValue1 = new com.spire.presentation.packages.sprogea((java.awt.color.ColorSpace)(arg0), (boolean)(arg1), (boolean)(arg2));
      super((java.awt.image.ColorModel)(recoveredValue1), (java.awt.image.SampleModel)(arg3));
      return;
   }
}
