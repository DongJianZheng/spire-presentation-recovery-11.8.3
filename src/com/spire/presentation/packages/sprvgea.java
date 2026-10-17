package com.spire.presentation.packages;

import java.awt.image.DataBuffer;

@Deprecated
public class sprvgea extends sprzfea {
   @Override
   public void spr_u21AE__u2121_/* $VF was: spr↮℡ */(byte[] abyte) {
      DataBuffer databuffer;
      boolean flag = (databuffer = this.spr_u2508__u2121_/* $VF was: spr┈℡ */()).getDataType() == 0;
      int i = this.spr_u258F__u2121_/* $VF was: spr▏℡ */();
      int j = this.spr_u2536__u2121_/* $VF was: spr┶℡ */();
      int k = 0;

      int l;
      for (int l1 = l = 0; l1 < this.spr_u2018_; l1 = l) {
         int i1;
         for (l1 = i1 = 0; l1 < this.spr_u2026_; l1 = i1) {
            byte b0;
            byte b1;
            byte b2;
            byte b3;
            byte[] abyte1;
            if (flag) {
               abyte1 = abyte;
               b0 = (byte)databuffer.getElem(i);
               b3 = (byte)databuffer.getElem(++i);
               b2 = (byte)databuffer.getElem(++i);
               b1 = (byte)databuffer.getElem(++i);
               i++;
            } else {
               int j1;
               l1 = j1 = databuffer.getElem(i);
               i++;
               b0 = (byte)(l1 >> 24 & 0xFF);
               b1 = (byte)(j1 >> 16 & 0xFF);
               b2 = (byte)(j1 >> 8 & 0xFF);
               b3 = (byte)(j1 & 0xFF);
               abyte1 = abyte;
            }

            abyte1[k++] = b3;
            abyte[k++] = b2;
            abyte[k++] = b1;
            int k1 = k++;
            i1++;
            abyte[k1] = b0;
         }

         i += j;
         l++;
         k += this.spr_u201C_;
      }
   }

   public sprvgea(sprvkja sprvkja, sprehea sprehea) {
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
            byte b0 = (byte)((l = aint[j * this.spr_u2026_ + k]) >> 24 & 0xFF);
            byte b1 = (byte)(l >> 16 & 0xFF);
            byte b2 = (byte)(l >> 8 & 0xFF);
            byte b3 = (byte)(l & 0xFF);
            abyte[i++] = b3;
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
}
