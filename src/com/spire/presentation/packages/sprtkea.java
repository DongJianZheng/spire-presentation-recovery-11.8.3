package com.spire.presentation.packages;

import java.awt.image.ColorModel;
import java.awt.image.WritableRaster;

public class sprtkea implements sprgka {
   public final sprftda spr_u2026_;
   public final java.awt.image.ColorModel spr_u203C_;
   public final java.lang.Object spr_u201D_;
   public final java.awt.image.WritableRaster spr_u2031_;

   public sprtkea(sprftda sprftda, WritableRaster writableraster, ColorModel colormodel, Object object) {
      this.spr_u2026_ = sprftda;
      this.spr_u2031_ = writableraster;
      this.spr_u203C_ = colormodel;
      this.spr_u201D_ = object;
   }

   @Override
   public void spr_u258A__u2018_/* $VF was: spr▊‘ */(int i, int j, int k, int l, sprdrda sprdrda) {
      int i1 = this.spr_u2026_.spr_u2533__u2121_/* $VF was: spr┳℡ */(sprdrda);
      int j1 = this.spr_u2026_.spr_u00B6__u2121_/* $VF was: spr¶℡ */(i1);
      this.spr_u2031_.setDataElements(k, l, this.spr_u203C_.getDataElements(j1, this.spr_u201D_));
   }
}
