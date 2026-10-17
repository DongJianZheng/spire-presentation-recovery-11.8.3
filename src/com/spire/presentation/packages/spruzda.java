package com.spire.presentation.packages;

import java.awt.image.Raster;

public class spruzda implements sprgka {
   public final java.awt.image.Raster spr_u201D_;
   public final sprdbea spr_u2031_;

   @Override
   public void spr_u258A__u2018_/* $VF was: spr▊‘ */(int i, int j, int k, int l, sprdrda sprdrda) {
      int i1 = this.spr_u201D_.getSample(k, l, 0);
      this.spr_u2031_.spr_u252A__u2121_/* $VF was: spr┪℡ */(i1, sprdrda);
   }

   public spruzda(sprdbea sprdbea, Raster raster) {
      this.spr_u2031_ = sprdbea;
      this.spr_u201D_ = raster;
   }
}
