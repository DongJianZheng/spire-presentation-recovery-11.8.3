package com.spire.presentation.packages;

import java.awt.image.BufferedImage;
import java.awt.image.DataBuffer;

@Deprecated
public class sprolea extends sprqiea {
   @Override
   public void spr_u233C__u2120_/* $VF was: spr⌼℠ */() {
      BufferedImage bufferedimage = this.spr_u2514__u2121_/* $VF was: spr└℡ */();
      byte[] abyte = this.spr_u2557__u2121_/* $VF was: spr╗℡ */();
      int i = 0;

      int j;
      for (int j1 = j = 0; j1 < this.spr_u2018_; j1 = j) {
         int k;
         for (int i1 = k = 0; i1 < this.spr_u2026_; i1 = ++k) {
            int l = -16777216;
            l = (l = 0xFF000000 | sprpdga.spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */((abyte[i + 1] & 255) << 8 | abyte[i] & 255) & 255)
               | (sprpdga.spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */((abyte[i + 3] & 255) << 8 | abyte[i + 2] & 255) & 255) << 8
               | (sprpdga.spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */((abyte[i + 5] & 255) << 8 | abyte[i + 4] & 255) & 255) << 16;
            int k1 = this.spr_u00B6_ + k;
            i += 6;
            bufferedimage.setRGB(k1, this.spr_u203C_ + j, l);
         }

         j++;
         i += this.spr_u201C_;
      }
   }

   @Override
   public void spr_u2501__u2121_/* $VF was: spr━℡ */() {
      DataBuffer databuffer = this.spr_u2508__u2121_/* $VF was: spr┈℡ */();
      byte[] abyte = this.spr_u2557__u2121_/* $VF was: spr╗℡ */();
      int i = 0;
      int j = this.spr_u258F__u2121_/* $VF was: spr▏℡ */();
      int k = this.spr_u2536__u2121_/* $VF was: spr┶℡ */();

      int l;
      for (int j2 = l = 0; j2 < this.spr_u2018_; j2 = l) {
         int i1;
         for (int i2 = i1 = 0; i2 < this.spr_u2026_; i2 = i1) {
            int j1 = (abyte[i + 1] & 255) << 8 | abyte[i] & 255;
            int k1 = (abyte[i + 3] & 255) << 8 | abyte[i + 2] & 255;
            int l1 = (abyte[i + 5] & 255) << 8 | abyte[i + 4] & 255;
            databuffer.setElem(j, j1);
            databuffer.setElem(++j, k1);
            j++;
            i1++;
            databuffer.setElem(j, l1);
            i += 6;
            j++;
         }

         i += this.spr_u201C_;
         l++;
         j += k;
      }
   }

   public sprolea(sprvkja sprvkja, sprehea sprehea, sprbnja sprbnja) {
      super(sprvkja, sprehea, sprbnja);
   }
}
