package com.spire.presentation.packages;

import java.awt.image.DataBuffer;

@Deprecated
public abstract class sprkfea extends sprzfea {
   public abstract int spr_u2500__u2121_/* $VF was: spr─℡ */(int i);

   public sprkfea(sprvkja sprvkja, sprehea sprehea) {
      super(sprvkja, sprehea);
   }

   @Override
   public void spr_u257B__u2121_/* $VF was: spr╻℡ */(int[] aint, byte[] abyte) {
      int i = 0;

      int j;
      for (int i1 = j = 0; i1 < this.spr_u2018_; i1 = j) {
         int k;
         for (int l = k = 0; l < this.spr_u2026_; l = k) {
            short short1 = (short)this.spr_u2500__u2121_/* $VF was: spr─℡ */(aint[j * this.spr_u2026_ + k]);
            int k1 = i;
            int l1 = short1 >> 0;
            i++;
            abyte[k1] = (byte)(l1 & 0xFF);
            int j1 = i;
            k1 = short1 >> 8;
            i++;
            byte b0 = (byte)(k1 & 0xFF);
            k++;
            abyte[j1] = b0;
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
            short short1 = (short)databuffer.getElem(i);
            i++;
            int i2 = k;
            int j2 = short1 >> 0;
            k++;
            abyte[i2] = (byte)(j2 & 0xFF);
            int l1 = k;
            i2 = short1 >> 8;
            k++;
            byte b0 = (byte)(i2 & 0xFF);
            i1++;
            abyte[l1] = b0;
         }

         i += j;
         l++;
         k += this.spr_u201C_;
      }
   }
}
