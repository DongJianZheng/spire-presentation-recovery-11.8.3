package com.spire.presentation.packages;

import java.awt.image.WritableRaster;

public class sprqtda implements sprgka {
   public final sprnyda spr_u201D_;
   public final java.awt.image.WritableRaster spr_u2031_;

   @Override
   public void spr_u258A__u2018_/* $VF was: spr▊‘ */(int i, int j, int k, int l, sprdrda sprdrda) {
      byte b0 = sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */();
      this.spr_u2031_.setSample(k, l, 0, b0);
   }

   public sprqtda(sprnyda sprnyda, WritableRaster writableraster) {
      this.spr_u201D_ = sprnyda;
      this.spr_u2031_ = writableraster;
   }
}
