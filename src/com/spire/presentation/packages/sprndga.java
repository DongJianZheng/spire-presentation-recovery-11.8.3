package com.spire.presentation.packages;

import java.awt.Paint;
import java.awt.Rectangle;
import java.awt.TexturePaint;
import java.awt.image.BufferedImage;

public final class sprndga extends sprubga {
   public static int spr_u203C_ = 0;
   public Paint spr_u201D_;
   public BufferedImage spr_u2031_;

   public sprndga(BufferedImage bufferedimage) {
      this.spr_u2031_ = bufferedimage;
   }

   @Override
   public synchronized void spr_u2521__u2021__uFEFF__u2014_/* $VF was: spr┡‡﻿— */(sprocga sprocga) {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new TexturePaint(
            this.spr_u2031_,
            new Rectangle(
               sprocga.spr_u21AE_.spr_u2023_, sprocga.spr_u21AE_.spr_u222C_, (int)(this.spr_u2031_.getWidth() * sprocga.spr_u2030_ + 0.5), (int)(this.spr_u2031_.getHeight() * sprocga.spr_u2030_ + 0.5)
            )
         );
      }

      sprocga.spr_u2243__u2026_/* $VF was: spr≃… */().setPaint(this.spr_u201D_);
   }
}
