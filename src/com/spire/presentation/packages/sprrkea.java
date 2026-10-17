package com.spire.presentation.packages;

import java.awt.image.BufferedImage;
import java.awt.image.DataBuffer;

@Deprecated
public abstract class sprrkea extends sprqiea {
   public abstract int spr_u00B6__u2121_/* $VF was: spr¶℡ */(int i);

   @Override
   public void spr_u2501__u2121_/* $VF was: spr━℡ */() {
      DataBuffer databuffer = this.spr_u2508__u2121_/* $VF was: spr┈℡ */();
      byte[] abyte = this.spr_u2557__u2121_/* $VF was: spr╗℡ */();
      int i = 0;
      int j = this.spr_u258F__u2121_/* $VF was: spr▏℡ */();
      int k = this.spr_u2536__u2121_/* $VF was: spr┶℡ */();

      int l;
      for (int i2 = l = 0; i2 < this.spr_u2018_; i2 = l) {
         int i1;
         for (int l1 = i1 = 0; l1 < this.spr_u2026_; l1 = i1) {
            int k2 = abyte[i] & 255;
            i++;
            int j1 = k2;
            int j2 = abyte[i] & 255;
            i++;
            int k1 = j2 << 8 | j1;
            databuffer.setElem(j, k1);
            i1++;
            j++;
         }

         i += this.spr_u201C_;
         l++;
         j += k;
      }
   }

   public sprrkea(sprvkja sprvkja, sprehea sprehea, sprbnja sprbnja) {
      super(sprvkja, sprehea, sprbnja);
   }

   @Override
   public void spr_u233C__u2120_/* $VF was: spr⌼℠ */() {
      BufferedImage bufferedimage = this.spr_u2514__u2121_/* $VF was: spr└℡ */();
      byte[] abyte = this.spr_u2557__u2121_/* $VF was: spr╗℡ */();
      int i = 0;

      int j;
      for (int k1 = j = 0; k1 < this.spr_u2018_; k1 = j) {
         int k;
         for (int j1 = k = 0; j1 < this.spr_u2026_; j1 = k) {
            int i2 = abyte[i] & 255;
            i++;
            int l = i2;
            int l1 = abyte[i] & 255;
            i++;
            int i1 = l1 << 8 | l;
            l1 = this.spr_u00B6_ + k;
            i2 = this.spr_u203C_ + j;
            k++;
            bufferedimage.setRGB(l1, i2, this.spr_u00B6__u2121_/* $VF was: spr¶℡ */(i1));
         }

         j++;
         i += this.spr_u201C_;
      }
   }
}
