package com.spire.presentation.packages;

import java.awt.image.BufferedImage;
import java.awt.image.DataBuffer;

@Deprecated
public class sprgcea extends sprqiea {
   @Override
   public void spr_u233C__u2120_/* $VF was: spr⌼℠ */() {
      BufferedImage bufferedimage = this.spr_u2514__u2121_/* $VF was: spr└℡ */();
      byte[] abyte = this.spr_u2557__u2121_/* $VF was: spr╗℡ */();
      int i = 0;

      int j;
      for (int l1 = j = 0; l1 < this.spr_u2018_; l1 = j) {
         int k;
         for (l1 = k = 0; l1 < this.spr_u2026_; l1 = ++k) {
            int l = 0;
            l = (l = 0 | sprpdga.spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */((abyte[i + 1] & 255) << 8 | abyte[i] & 255) & 255)
               | (sprpdga.spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */((abyte[i + 3] & 255) << 8 | abyte[i + 2] & 255) & 255) << 8
               | (sprpdga.spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */((abyte[i + 5] & 255) << 8 | abyte[i + 4] & 255) & 255) << 16;
            int i1 = abyte[i + 6] & 255;
            int j1 = (abyte[i + 7] & 255) * 255 + i1;
            int k1 = 0;
            if (j1 >> 5 > 255) {
               k1 = sprpdga.spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */(j1) & 255;
               l1 = l;
            } else {
               k1 = j1 >> 5 & 0xFF;
               l1 = l;
            }

            l = l1 | k1 << 24;
            int i2 = this.spr_u00B6_ + k;
            i += 8;
            bufferedimage.setRGB(i2, this.spr_u203C_ + j, l);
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
      for (int k2 = l = 0; k2 < this.spr_u2018_; k2 = l) {
         int i1;
         for (int j2 = i1 = 0; j2 < this.spr_u2026_; j2 = i1) {
            int j1 = (abyte[i + 1] & 255) << 8 | abyte[i] & 255;
            int k1 = (abyte[i + 3] & 255) << 8 | abyte[i + 2] & 255;
            int l1 = (abyte[i + 5] & 255) << 8 | abyte[i + 4] & 255;
            int i2 = (abyte[i + 7] & 255) << 8 | abyte[i + 6] & 255;
            databuffer.setElem(j, l1);
            databuffer.setElem(++j, k1);
            databuffer.setElem(++j, j1);
            j++;
            i1++;
            databuffer.setElem(j, i2);
            i += 8;
            j++;
         }

         i += this.spr_u201C_;
         l++;
         j += k;
      }
   }

   public sprgcea(sprvkja sprvkja, sprehea sprehea, sprbnja sprbnja) {
      super(sprvkja, sprehea, sprbnja);
   }
}
