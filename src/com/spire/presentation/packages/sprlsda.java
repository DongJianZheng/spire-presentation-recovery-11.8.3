package com.spire.presentation.packages;

import java.awt.image.BufferedImage;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferByte;
import java.awt.image.DataBufferInt;

public class sprlsda extends sprgrda {
   private static final int spr_u201D_ = 3;

   @Override
   public void spr_u2501__u2121_/* $VF was: spr━℡ */() {
      byte[] abyte = this.spr_u2557__u2121_/* $VF was: spr╗℡ */();
      DataBuffer databuffer = this.spr_u2508__u2121_/* $VF was: spr┈℡ */();
      byte[] abyte1 = null;
      sprlsda sprlsda;
      if (databuffer instanceof DataBufferByte) {
         abyte1 = ((DataBufferByte)databuffer).getData();
         sprlsda = this;
      } else {
         if (databuffer instanceof DataBufferInt) {
            abyte1 = sprhbga.spr_u2580__u2042__uFEFF__u2014_/* $VF was: spr▀⁂﻿— */(((DataBufferInt)databuffer).getData());
         }

         sprlsda = this;
      }

      BufferedImage bufferedimage = sprlsda.spr_u2514__u2121_/* $VF was: spr└℡ */();
      if (this.spr_u00B6_ == 0 && this.spr_u203C_ == 0 && this.spr_u2026_ == bufferedimage.getWidth() && this.spr_u2018_ == bufferedimage.getHeight() && this.spr_u201C_ == 0) {
         System.arraycopy(abyte, 0, abyte1, 0, abyte1.length);
      } else {
         int i = bufferedimage.getWidth() * 3;
         int j = this.spr_u2026_ * 3;
         int k = this.spr_u00B6_ * 3 + this.spr_u203C_ * i;
         int l = 0;

         int i1;
         for (int j1 = i1 = 0; j1 < this.spr_u2018_; j1 = i1) {
            System.arraycopy(abyte, l, abyte1, k, j);
            k += i;
            i1++;
            l += this.spr_u201C_ + j;
         }
      }
   }

   @Override
   public int spr_u2533__u2121_/* $VF was: spr┳℡ */(sprdrda sprdrda) {
      int i = sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 255;
      int j = sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 255;
      int k = sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 255;
      return 0xFF000000 | k << 16 | j << 8 | i;
   }

   @Override
   public spriaa spr_u00AC__u2121_/* $VF was: spr¬℡ */() {
      throw new spreica(sprjvg.spr_u2156__u201C_/* $VF was: spr⅖“ */("$P\u0019KPU\u0015L\u0018W\u0014\u0018\u001dM\u0003LPV\u001fLPZ\u0015\u0018\u0013Y\u001cT\u0015\\Q"));
   }

   public sprlsda(sprvkja sprvkja, sprehea sprehea, sprbnja sprbnja) {
      super(sprvkja, sprehea, sprbnja);
   }
}
