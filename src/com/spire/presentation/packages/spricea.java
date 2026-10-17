package com.spire.presentation.packages;

import java.awt.image.ColorModel;
import java.awt.image.Raster;

public class spricea implements sprgka {
   public final java.lang.Object spr_u2026_;
   public final sprzaea spr_u203C_;
   public final java.awt.image.ColorModel spr_u201D_;
   public final java.awt.image.Raster spr_u2031_;

   public spricea(sprzaea sprzaea, ColorModel colormodel, Raster raster, Object object) {
      this.spr_u203C_ = sprzaea;
      this.spr_u201D_ = colormodel;
      this.spr_u2031_ = raster;
      this.spr_u2026_ = object;
   }

   @Override
   public void spr_u258A__u2018_/* $VF was: spr▊‘ */(int i, int j, int k, int l, sprdrda sprdrda) {
      int i1 = this.spr_u201D_.getRGB(this.spr_u2031_.getDataElements(k, l, this.spr_u2026_));
      int j1 = this.spr_u203C_.spr_u2500__u2121_/* $VF was: spr─℡ */(i1);
      this.spr_u203C_.spr_u252A__u2121_/* $VF was: spr┪℡ */(j1, sprdrda);
   }
}
