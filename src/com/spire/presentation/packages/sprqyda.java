package com.spire.presentation.packages;

import java.awt.image.BufferedImage;
import java.awt.image.DataBufferByte;

public class sprqyda extends sprnwda {
   private static final int spr_u201D_ = 4;
   private spropfa spr_u2031_;

   @Override
   public int spr_u2500__u2121_/* $VF was: spr─℡ */(int i) {
      throw new spreica(
         sprmis.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u000b?\u0003|\u00043\u000b7\r.H?\t2H,\u001a3\u000b9\u001b/H3\u00060\u0011|1\u001f+\u0017H5\u0005=\u000f9")
      );
   }

   @Override
   public spriaa spr_u00AC__u2121_/* $VF was: spr¬℡ */() {
      throw new spreica(sprwgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u001dn\u0006'\u0018b\u0001o\u001acUj\u0000t\u0001'\u001bh\u0001'\u0017bUd\u0014k\u0019b\u0011&"));
   }

   @Override
   public void spr_u252A__u2121_/* $VF was: spr┪℡ */(int i, sprdrda sprdrda) {
      throw new spreica(
         sprmis.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\u000b?\u0003|\u00043\u000b7\r.H?\t2H,\u001a3\u000b9\u001b/H3\u00060\u0011|1\u001f+\u0017H5\u0005=\u000f9")
      );
   }

   public sprqyda(sprvkja sprvkja, sprehea sprehea) {
      super(sprvkja, sprehea);
      this.spr_u2031_ = (spropfa)sprvkja.spr_u2593__u233A__uFEFF__u2014_/* $VF was: spr▓⌺﻿— */().getColorModel().getColorSpace();
   }

   @Override
   public void spr_u2540__u2121_/* $VF was: spr╀℡ */(byte[] abyte) {
      throw new spreica(
         sprwgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("^\u0016d\u001e'\u0019h\u0016l\u0010uUd\u0014iUw\u0007h\u0016b\u0006tUh\u001bk\f',D6LUn\u0018f\u0012b")
      );
   }

   @Override
   public void spr_u21AE__u2121_/* $VF was: spr↮℡ */(byte[] abyte) {
      byte[] abyte1 = ((DataBufferByte)this.spr_u2508__u2121_/* $VF was: spr┈℡ */()).getData();
      BufferedImage bufferedimage = this.spr_u2514__u2121_/* $VF was: spr└℡ */();
      if (this.spr_u00B6_ == 0 && this.spr_u203C_ == 0 && this.spr_u2026_ == bufferedimage.getWidth() && this.spr_u2018_ == bufferedimage.getHeight() && this.spr_u201C_ == 0) {
         this.spr_u2031_.spr_u201C__u201D__uFEFF__u2014_/* $VF was: spr“”﻿— */(abyte1, 0, abyte, 0, abyte1.length / 4);
      } else {
         int i = bufferedimage.getWidth() * 4;
         int j = this.spr_u2026_ * 4;
         int k = this.spr_u00B6_ * 4 + this.spr_u203C_ * i;
         int l = 0;

         int i1;
         for (int j1 = i1 = 0; j1 < this.spr_u2018_; j1 = i1) {
            this.spr_u2031_.spr_u201C__u201D__uFEFF__u2014_/* $VF was: spr“”﻿— */(abyte1, k, abyte, l, j / 4);
            k += i;
            i1++;
            l += this.spr_u201C_ + j;
         }
      }
   }
}
