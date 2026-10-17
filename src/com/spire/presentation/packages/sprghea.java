package com.spire.presentation.packages;

import java.awt.color.ColorSpace;
import java.awt.image.DirectColorModel;
import javax.imageio.ImageTypeSpecifier;

public final class sprghea {
   private static final ImageTypeSpecifier spr_u2026_ = spr_u00A9__u2120_/* $VF was: spr©℠ */(ColorSpace.getInstance(1000), 24, 16711680, 65280, 255, 0, 3, false);
   private static final ImageTypeSpecifier spr_u203C_ = spr_u00A9__u2120_/* $VF was: spr©℠ */(ColorSpace.getInstance(1000), 24, 255, 65280, 16711680, 0, 3, false);
   private static final ImageTypeSpecifier spr_u201D_ = spr_u00A9__u2120_/* $VF was: spr©℠ */(ColorSpace.getInstance(1000), 16, 63488, 2016, 31, 0, 1, false);
   private static final ImageTypeSpecifier spr_u2031_ = spr_u00A9__u2120_/* $VF was: spr©℠ */(ColorSpace.getInstance(1000), 15, 31744, 992, 31, 0, 1, false);

   public static ImageTypeSpecifier spr_u254B__u2121_/* $VF was: spr╋℡ */(ColorSpace colorspace, int[] aint, int i, boolean j, boolean k) {
      return i == 3
         ? sprojea.spr_u250E__u2121_/* $VF was: spr┎℡ */(colorspace, aint, (boolean)j, (boolean)k)
         : ImageTypeSpecifier.createInterleaved(colorspace, aint, i, (boolean)j, (boolean)k);
   }

   public static ImageTypeSpecifier spr_u00A9__u2120_/* $VF was: spr©℠ */(ColorSpace colorspace, int i, int j, int k, int l, int i1, int j1, boolean k1) {
      sprdhea.spr_u2042__u2121_/* $VF was: spr⁂℡ */(colorspace, sprewi.spr_u2156__u201C_/* $VF was: spr⅖“ */("y2v2h\u000ej<y8"));
      boolean flag;
      ColorSpace colorspace1;
      if (colorspace.getType() == 5) {
         flag = true;
         colorspace1 = colorspace;
      } else {
         flag = false;
         colorspace1 = colorspace;
      }

      sprdhea.spr_u2031__u2121_/* $VF was: spr‱℡ */(flag, colorspace1, sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("A)n)p\u0015r'a#\"+w5vf`#\"\u0012[\u0016G\u0019P\u0001@"));
      sprdhea.spr_u322D__u20DF__u2122_/* $VF was: spr㈭⃟™ */(j != 0 || k != 0 || l != 0 || i1 != 0, sprewi.spr_u2156__u201C_/* $VF was: spr⅖“ */("T2:0{.q}r<i}{):1\u007f<i):l:?s):.\u007f)"));
      DirectColorModel directcolormodel = new DirectColorModel(colorspace, i, j, k, l, i1, (boolean)k1, j1);
      return new ImageTypeSpecifier(directcolormodel, directcolormodel.createCompatibleSampleModel(1, 1));
   }

   public static ImageTypeSpecifier spr_u203C__u2121_/* $VF was: spr‼℡ */(int i) {
      switch (i) {
         case 1:

            return spr_u2026_;
         case 2:
         case 3:
         case 5:
         case 6:
         case 7:
         default:
            return ImageTypeSpecifier.createFromBufferedImageType(i);
         case 4:
            return spr_u203C_;
         case 8:
            return spr_u201D_;
         case 9:
            return spr_u2031_;
      }
   }
}
