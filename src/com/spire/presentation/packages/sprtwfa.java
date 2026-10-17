package com.spire.presentation.packages;

import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.IOException;
import java.io.OutputStream;

public class sprtwfa {
   private byte[] spr_u201D_;
   private RenderedImage spr_u2031_;

   public sprtwfa(byte[] abyte, RenderedImage renderedimage) {
      this.spr_u201D_ = abyte;
      this.spr_u2031_ = renderedimage;
   }

   public void spr_u21AE__uFEFF__u2014_/* $VF was: spr↮﻿— */(OutputStream outputstream) throws IOException {
      outputstream.write(this.spr_u201D_, 0, this.spr_u201D_.length);
   }

   public byte[] spr_u2525__u2594_/* $VF was: spr┥▔ */() {
      return (byte[])this.spr_u201D_.clone();
   }

   public BufferedImage spr_u2523__u00A7_/* $VF was: spr┣§ */() {
      return new BufferedImage(this.spr_u2031_.getColorModel(), this.spr_u2031_.copyData(null), false, null);
   }
}
