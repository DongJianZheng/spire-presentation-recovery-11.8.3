package com.spire.presentation.packages;

import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;

public class sprirda extends sprgrda {
   private static final int spr_u201D_ = 4;
   private spropfa spr_u2031_;

   @Override
   public void spr_u233C__u2120_/* $VF was: spr⌼℠ */() {
      throw new spreica(sprtno.spr_u2156__u201C_/* $VF was: spr⅖“ */("K)q!2?|&})y/`jq+|jb8})w9aj}$~32\u0013Q\tYj{'s-w"));
   }

   public sprirda(sprvkja sprvkja, sprehea sprehea, sprbnja sprbnja) {
      super(sprvkja, sprehea, sprbnja);
      this.spr_u2031_ = (spropfa)sprvkja.spr_u2593__u233A__uFEFF__u2014_/* $VF was: spr▓⌺﻿— */().getColorModel().getColorSpace();
   }

   @Override
   public spriaa spr_u00AC__u2121_/* $VF was: spr¬℡ */() {
      throw new spreica(sprgbo.spr_u2156__u201C_/* $VF was: spr⅖“ */("PQmJ$TaMlV`\u0019iLwM$WkM$[a\u0019gXhUa]%"));
   }

   @Override
   public int spr_u2533__u2121_/* $VF was: spr┳℡ */(sprdrda sprdrda) {
      throw new spreica(sprtno.spr_u2156__u201C_/* $VF was: spr⅖“ */("K)q!2?|&})y/`jq+|jb8})w9aj}$~32\u0013Q\tYj{'s-w"));
   }

   @Override
   public void spr_u2501__u2121_/* $VF was: spr━℡ */() {
      byte[] abyte = this.spr_u2557__u2121_/* $VF was: spr╗℡ */();
      byte[] abyte1 = ((DataBufferByte)this.spr_u2508__u2121_/* $VF was: spr┈℡ */()).getData();
      BufferedImage bufferedimage = this.spr_u2514__u2121_/* $VF was: spr└℡ */();
      if (this.spr_u00B6_ == 0 && this.spr_u203C_ == 0 && this.spr_u2026_ == bufferedimage.getWidth() && this.spr_u2018_ == bufferedimage.getHeight() && this.spr_u201C_ == 0) {
         this.spr_u2031_.spr_u254B__u201D__uFEFF__u2014_/* $VF was: spr╋”﻿— */(abyte, 0, abyte1, 0, abyte1.length / 4);
      } else {
         int i = bufferedimage.getWidth() * 4;
         int j = this.spr_u2026_ * 4;
         int k = this.spr_u00B6_ * 4 + this.spr_u203C_ * i;
         int l = 0;

         int i1;
         for (int j1 = i1 = 0; j1 < this.spr_u2018_; j1 = i1) {
            this.spr_u2031_.spr_u254B__u201D__uFEFF__u2014_/* $VF was: spr╋”﻿— */(abyte, l, abyte1, k, j / 4);
            k += i;
            i1++;
            l += this.spr_u201C_ + j;
         }
      }
   }
}
