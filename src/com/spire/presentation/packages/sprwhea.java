package com.spire.presentation.packages;

import java.awt.image.DataBuffer;

@Deprecated
public class sprwhea extends sprkdea {
   @Override
   public void spr_u257B__u2121_/* $VF was: spr╻℡ */(int[] aint, byte[] abyte) {
      int i = 0;

      int j;
      for (int j4 = j = 0; j4 < this.spr_u2018_; j4 = j) {
         int k;
         for (int k2 = k = 0; k2 < this.spr_u2026_; k2 = k) {
            int l;
            int i1 = (l = aint[j * this.spr_u2026_ + k]) >> 24 & 0xFF;
            int j1 = l >> 16 & 0xFF;
            int k1 = l >> 8 & 0xFF;
            byte[] abyte1;
            int l1 = (abyte1 = this.spr_u246B__u2121_/* $VF was: spr⑫℡ */((byte)(l & 0xFF))).length;

            int i2;
            for (int l2 = i2 = 0; l2 < l1; l2 = i2) {
               byte b0 = abyte1[i2];
               int k4 = i++;
               i2++;
               abyte[k4] = b0;
            }

            l1 = (abyte1 = this.spr_u246B__u2121_/* $VF was: spr⑫℡ */((byte)k1)).length;

            for (int i3 = i2 = 0; i3 < l1; i3 = i2) {
               byte b1 = abyte1[i2];
               int k3 = i++;
               i2++;
               abyte[k3] = b1;
            }

            l1 = (abyte1 = this.spr_u246B__u2121_/* $VF was: spr⑫℡ */((byte)j1)).length;

            for (int j3 = i2 = 0; j3 < l1; j3 = i2) {
               byte b2 = abyte1[i2];
               int l3 = i++;
               i2++;
               abyte[l3] = b2;
            }

            int j2 = (i1 & 0xFF) << 5;
            int l4 = i;
            int i5 = j2 % 255;
            i++;
            abyte[l4] = (byte)i5;
            int i4 = i;
            l4 = j2 / 255;
            i++;
            byte b3 = (byte)(l4 & 0xFF);
            k++;
            abyte[i4] = b3;
         }

         j++;
         i += this.spr_u201C_;
      }
   }

   public sprwhea(sprvkja sprvkja, sprehea sprehea) {
      super(sprvkja, sprehea);
   }

   @Override
   public void spr_u21AE__u2121_/* $VF was: spr↮℡ */(byte[] abyte) {
      DataBuffer databuffer = this.spr_u2508__u2121_/* $VF was: spr┈℡ */();
      int i = this.spr_u258F__u2121_/* $VF was: spr▏℡ */();
      int j = this.spr_u2536__u2121_/* $VF was: spr┶℡ */();
      int k = 0;

      int l;
      for (int k2 = l = 0; k2 < this.spr_u2018_; k2 = l) {
         int i1;
         for (int j2 = i1 = 0; j2 < this.spr_u2026_; j2 = i1) {
            int j1 = databuffer.getElem(i);
            int k1 = databuffer.getElem(++i);
            int l1 = databuffer.getElem(++i);
            int i2 = databuffer.getElem(++i);
            i++;
            int k4 = k;
            int l4 = l1 & 0xFF;
            k++;
            abyte[k4] = (byte)l4;
            int j4 = k;
            k4 = l1 >> 8;
            k++;
            abyte[j4] = (byte)(k4 & 0xFF);
            int i4 = k;
            j4 = k1 & 0xFF;
            k++;
            abyte[i4] = (byte)j4;
            int l3 = k;
            i4 = k1 >> 8;
            k++;
            abyte[l3] = (byte)(i4 & 0xFF);
            int k3 = k;
            l3 = j1 & 0xFF;
            k++;
            abyte[k3] = (byte)l3;
            int j3 = k;
            k3 = j1 >> 8;
            k++;
            abyte[j3] = (byte)(k3 & 0xFF);
            int i3 = k;
            j3 = i2 & 0xFF;
            k++;
            abyte[i3] = (byte)j3;
            int l2 = k;
            i3 = i2 >> 8;
            k++;
            byte b0 = (byte)(i3 & 0xFF);
            i1++;
            abyte[l2] = b0;
         }

         i += j;
         l++;
         k += this.spr_u201C_;
      }
   }
}
