package com.spire.presentation.packages;

import javax.imageio.stream.ImageOutputStream;

public class sprblea extends sprqkea {
   private static final int spr_u201D_ = 32768;
   private final ImageOutputStream spr_u2031_;

   @Override
   public final void spr_u252E__u2013__uFEFF__u2014_/* $VF was: spr┮–﻿— */(byte[] abyte, int i) {
      sprpfea sprpfea = new sprpfea(i, sprafea.spr_u201C_, false);
      sprpfea.spr_u2031_ = abyte;
      sprpfea.spr_u2447__u2013__uFEFF__u2014_/* $VF was: spr⑇–﻿— */(this.spr_u2031_);
   }

   public sprblea(ImageOutputStream imageoutputstream, int i) {
      super(i > 0 ? i : 32768);
      this.spr_u2031_ = imageoutputstream;
   }

   public sprblea(ImageOutputStream imageoutputstream) {
      this(imageoutputstream, 0);
   }
}
