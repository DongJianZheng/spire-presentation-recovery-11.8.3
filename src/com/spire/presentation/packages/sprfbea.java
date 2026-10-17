package com.spire.presentation.packages;

import java.awt.image.BufferedImage;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferByte;
import java.awt.image.DataBufferInt;

public class sprfbea extends sprnwda {
   private static final int spr_u201D_ = 3;

   @Override
   public spriaa spr_u00AC__u2121_/* $VF was: spr¬℡ */() {
      throw new spreica(sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0012j\t#\u0017f\u000ek\u0015gZn\u000fp\u000e#\u0014l\u000e#\u0018fZ`\u001bo\u0016f\u001e\""));
   }

   @Override
   public void spr_u21AE__u2121_/* $VF was: spr↮℡ */(byte[] abyte) {
      DataBuffer databuffer = this.spr_u2508__u2121_/* $VF was: spr┈℡ */();
      byte[] abyte1 = null;
      sprfbea sprfbea;
      if (databuffer instanceof DataBufferByte) {
         abyte1 = ((DataBufferByte)databuffer).getData();
         sprfbea = this;
      } else {
         if (databuffer instanceof DataBufferInt) {
            abyte1 = sprhbga.spr_u2580__u2042__uFEFF__u2014_/* $VF was: spr▀⁂﻿— */(((DataBufferInt)databuffer).getData());
         }

         sprfbea = this;
      }

      BufferedImage bufferedimage = sprfbea.spr_u2514__u2121_/* $VF was: spr└℡ */();
      if (this.spr_u00B6_ == 0 && this.spr_u203C_ == 0 && this.spr_u2026_ == bufferedimage.getWidth() && this.spr_u2018_ == bufferedimage.getHeight() && this.spr_u201C_ == 0) {
         System.arraycopy(abyte1, 0, abyte, 0, abyte1.length);
      } else {
         int i = bufferedimage.getWidth() * 3;
         int j = this.spr_u2026_ * 3;
         int k = this.spr_u00B6_ * 3 + this.spr_u203C_ * i;
         int l = 0;

         int i1;
         for (int j1 = i1 = 0; j1 < this.spr_u2018_; j1 = i1) {
            System.arraycopy(abyte1, k, abyte, l, j);
            k += i;
            i1++;
            l += this.spr_u201C_ + j;
         }
      }
   }

   public sprfbea(sprvkja sprvkja, sprehea sprehea) {
      super(sprvkja, sprehea);
   }

   @Override
   public int spr_u2500__u2121_/* $VF was: spr─℡ */(int i) {
      return i;
   }

   @Override
   public void spr_u252A__u2121_/* $VF was: spr┪℡ */(int i, sprdrda sprdrda) {
      byte b0 = (byte)(i >> 16 & 0xFF);
      byte b1 = (byte)(i >> 8 & 0xFF);
      byte b2 = (byte)(i & 0xFF);
      sprdrda.spr_u2154__u2122_/* $VF was: spr⅔™ */(b2);
      sprdrda.spr_u2154__u2122_/* $VF was: spr⅔™ */(b1);
      sprdrda.spr_u2154__u2122_/* $VF was: spr⅔™ */(b0);
   }
}
