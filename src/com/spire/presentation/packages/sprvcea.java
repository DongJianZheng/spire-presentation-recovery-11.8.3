package com.spire.presentation.packages;

import java.awt.image.DataBuffer;

@Deprecated
public class sprvcea extends sprkdea {
   public sprvcea(sprvkja sprvkja, sprehea sprehea) {
      super(sprvkja, sprehea);
   }

   @Override
   public void spr_u21AE__u2121_/* $VF was: spr↮℡ */(byte[] abyte) {
      DataBuffer databuffer = this.spr_u2508__u2121_/* $VF was: spr┈℡ */();
      int i = this.spr_u258F__u2121_/* $VF was: spr▏℡ */();
      int j = this.spr_u2536__u2121_/* $VF was: spr┶℡ */();
      int k = 0;

      int l;
      for (int j2 = l = 0; j2 < this.spr_u2018_; j2 = l) {
         int i1;
         for (int i2 = i1 = 0; i2 < this.spr_u2026_; i2 = i1) {
            int j1 = databuffer.getElem(i);
            int k1 = databuffer.getElem(++i);
            int l1 = databuffer.getElem(++i);
            i++;
            int l3 = k;
            int i4 = j1 & 0xFF;
            k++;
            abyte[l3] = (byte)i4;
            int k3 = k;
            l3 = j1 >> 8;
            k++;
            abyte[k3] = (byte)(l3 & 0xFF);
            int j3 = k;
            k3 = k1 & 0xFF;
            k++;
            abyte[j3] = (byte)k3;
            int i3 = k;
            j3 = k1 >> 8;
            k++;
            abyte[i3] = (byte)(j3 & 0xFF);
            int l2 = k;
            i3 = l1 & 0xFF;
            k++;
            abyte[l2] = (byte)i3;
            int k2 = k;
            l2 = l1 >> 8;
            k++;
            byte b0 = (byte)(l2 & 0xFF);
            i1++;
            abyte[k2] = b0;
         }

         i += j;
         l++;
         k += this.spr_u201C_;
      }
   }

   @Override
   public void spr_u257B__u2121_/* $VF was: spr╻℡ */(int[] aint, byte[] abyte) {
      int i = 0;

      int j;
      for (int k3 = j = 0; k3 < this.spr_u2018_; k3 = j) {
         int k;
         for (int i2 = k = 0; i2 < this.spr_u2026_; i2 = ++k) {
            int l;
            int i1 = (l = aint[j * this.spr_u2026_ + k]) >> 16 & 0xFF;
            int j1 = l >> 8 & 0xFF;
            byte[] abyte1;
            int k1 = (abyte1 = this.spr_u246B__u2121_/* $VF was: spr⑫℡ */((byte)(l & 0xFF))).length;

            int l1;
            for (int j2 = l1 = 0; j2 < k1; j2 = l1) {
               byte b0 = abyte1[l1];
               int l3 = i++;
               l1++;
               abyte[l3] = b0;
            }

            k1 = (abyte1 = this.spr_u246B__u2121_/* $VF was: spr⑫℡ */((byte)j1)).length;

            for (int k2 = l1 = 0; k2 < k1; k2 = l1) {
               byte b1 = abyte1[l1];
               int i3 = i++;
               l1++;
               abyte[i3] = b1;
            }

            k1 = (abyte1 = this.spr_u246B__u2121_/* $VF was: spr⑫℡ */((byte)i1)).length;

            for (int l2 = l1 = 0; l2 < k1; l2 = l1) {
               byte b2 = abyte1[l1];
               int j3 = i++;
               l1++;
               abyte[j3] = b2;
            }
         }

         j++;
         i += this.spr_u201C_;
      }
   }
}
