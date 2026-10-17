package com.spire.presentation.packages;

import java.awt.image.DataBuffer;

@Deprecated
public class sprujea extends sprzfea {
   public sprujea(sprvkja sprvkja, sprehea sprehea) {
      super(sprvkja, sprehea);
   }

   @Override
   public void spr_u257B__u2121_/* $VF was: spr╻℡ */(int[] aint, byte[] abyte) {
      int i = 0;

      int j;
      for (int j1 = j = 0; j1 < this.spr_u2018_; j1 = j) {
         int k;
         for (int i1 = k = 0; i1 < this.spr_u2026_; i1 = k) {
            int l;
            byte b0 = (byte)((l = aint[j * this.spr_u2026_ + k]) >> 16 & 0xFF);
            byte b1 = (byte)(l >> 8 & 0xFF);
            byte b2 = (byte)(l & 0xFF);
            abyte[i++] = b2;
            abyte[i++] = b1;
            int k1 = i++;
            k++;
            abyte[k1] = b0;
         }

         j++;
         i += this.spr_u201C_;
      }
   }

   @Override
   public void spr_u21AE__u2121_/* $VF was: spr↮℡ */(byte[] abyte) {
      DataBuffer databuffer = this.spr_u2508__u2121_/* $VF was: spr┈℡ */();
      int i = this.spr_u258F__u2121_/* $VF was: spr▏℡ */();
      int j = this.spr_u2536__u2121_/* $VF was: spr┶℡ */();
      int k = 0;

      int l;
      for (int k1 = l = 0; k1 < this.spr_u2018_; k1 = l) {
         int i1;
         for (int j1 = i1 = 0; j1 < this.spr_u2026_; j1 = i1) {
            int j2 = k;
            int l2 = i++;
            k++;
            abyte[j2] = (byte)databuffer.getElem(l2);
            int i2 = k;
            int k2 = i++;
            k++;
            abyte[i2] = (byte)databuffer.getElem(k2);
            int l1 = k;
            j2 = i++;
            k++;
            byte b0 = (byte)databuffer.getElem(j2);
            i1++;
            abyte[l1] = b0;
         }

         i += j;
         l++;
         k += this.spr_u201C_;
      }
   }
}
