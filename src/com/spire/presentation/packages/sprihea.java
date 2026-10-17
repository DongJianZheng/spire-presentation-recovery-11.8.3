package com.spire.presentation.packages;

import java.awt.image.BufferedImage;
import java.awt.image.DataBuffer;

@Deprecated
public class sprihea extends sprqiea {
   @Override
   public void spr_u2501__u2121_/* $VF was: spr━℡ */() {
      DataBuffer databuffer = this.spr_u2508__u2121_/* $VF was: spr┈℡ */();
      byte[] abyte = this.spr_u2557__u2121_/* $VF was: spr╗℡ */();
      int i = 0;
      int j = this.spr_u258F__u2121_/* $VF was: spr▏℡ */();
      int k = this.spr_u2536__u2121_/* $VF was: spr┶℡ */();

      int l;
      for (int k1 = l = 0; k1 < this.spr_u2018_; k1 = l) {
         int i1;
         for (int j1 = i1 = 0; j1 < this.spr_u2026_; j1 = i1) {
            int j2 = j;
            int l2 = i++;
            j++;
            databuffer.setElem(j2, abyte[l2] & 255);
            int i2 = j;
            int k2 = i++;
            j++;
            databuffer.setElem(i2, abyte[k2] & 255);
            int l1 = j;
            j2 = i++;
            j++;
            byte b0 = abyte[j2];
            i1++;
            databuffer.setElem(l1, b0 & 255);
         }

         i += this.spr_u201C_;
         l++;
         j += k;
      }
   }

   @Override
   public void spr_u233C__u2120_/* $VF was: spr⌼℠ */() {
      BufferedImage bufferedimage = this.spr_u2514__u2121_/* $VF was: spr└℡ */();
      byte[] abyte = this.spr_u2557__u2121_/* $VF was: spr╗℡ */();
      int i = 0;

      int j;
      for (int l1 = j = 0; l1 < this.spr_u2018_; l1 = j) {
         int k;
         for (int k1 = k = 0; k1 < this.spr_u2026_; k1 = k) {
            int k2 = abyte[i] & 255;
            i++;
            int l = k2;
            int j2 = abyte[i] & 255;
            i++;
            int i1 = j2;
            int i2 = abyte[i] & 255;
            i++;
            int j1 = i2;
            i2 = this.spr_u00B6_ + k;
            j2 = this.spr_u203C_ + j;
            k2 = 0xFF000000 | j1 << 16 | i1 << 8;
            k++;
            bufferedimage.setRGB(i2, j2, k2 | l);
         }

         j++;
         i += this.spr_u201C_;
      }
   }

   public sprihea(sprvkja sprvkja, sprehea sprehea, sprbnja sprbnja) {
      super(sprvkja, sprehea, sprbnja);
   }
}
