package com.spire.presentation.packages;

import java.awt.image.BufferedImage;
import java.awt.image.DataBuffer;

@Deprecated
public class sprdlea extends sprqiea {
   @Override
   public void spr_u233C__u2120_/* $VF was: spr⌼℠ */() {
      BufferedImage bufferedimage = this.spr_u2514__u2121_/* $VF was: spr└℡ */();
      byte[] abyte = this.spr_u2557__u2121_/* $VF was: spr╗℡ */();
      int i = 0;

      int j;
      for (int i2 = j = 0; i2 < this.spr_u2018_; i2 = j) {
         int k;
         for (int l1 = k = 0; l1 < this.spr_u2026_; l1 = k) {
            int i3 = abyte[i] & 255;
            i++;
            int l = i3;
            int l2 = abyte[i] & 255;
            i++;
            int i1 = l2;
            int k2 = abyte[i] & 255;
            i++;
            int j1 = k2;
            int j2 = abyte[i] & 255;
            i++;
            int k1 = j2;
            if (this.spr_u215E__u2121_/* $VF was: spr⅞℡ */() == 139273) {
               k1 = 255;
            }

            j2 = this.spr_u00B6_ + k;
            k2 = this.spr_u203C_ + j;
            l2 = k1 << 24 | j1 << 16 | i1 << 8;
            k++;
            bufferedimage.setRGB(j2, k2, l2 | l);
         }

         j++;
         i += this.spr_u201C_;
      }
   }

   @Override
   public void spr_u2501__u2121_/* $VF was: spr━℡ */() {
      DataBuffer databuffer;
      boolean flag = (databuffer = this.spr_u2508__u2121_/* $VF was: spr┈℡ */()).getDataType() == 0;
      byte[] abyte = this.spr_u2557__u2121_/* $VF was: spr╗℡ */();
      int i = 0;
      int j = this.spr_u258F__u2121_/* $VF was: spr▏℡ */();
      int k = this.spr_u2536__u2121_/* $VF was: spr┶℡ */();

      int l;
      for (int k2 = l = 0; k2 < this.spr_u2018_; k2 = l) {
         int i1;
         for (k2 = i1 = 0; k2 < this.spr_u2026_; k2 = ++i1) {
            int j3 = abyte[i] & 255;
            i++;
            int j1 = j3;
            int i3 = abyte[i] & 255;
            i++;
            int k1 = i3;
            int l2 = abyte[i] & 255;
            i++;
            int l1 = l2;
            k2 = abyte[i] & 255;
            i++;
            int i2 = k2;
            if (flag) {
               databuffer.setElem(j, i2);
               databuffer.setElem(++j, j1);
               databuffer.setElem(++j, k1);
               databuffer.setElem(++j, l1);
               j++;
            } else {
               int j2 = i2 << 24 | l1 << 16 | k1 << 8 | j1;
               databuffer.setElem(j, j2);
               j++;
            }
         }

         i += this.spr_u201C_;
         l++;
         j += k;
      }
   }

   public sprdlea(sprvkja sprvkja, sprehea sprehea, sprbnja sprbnja) {
      super(sprvkja, sprehea, sprbnja);
   }
}
