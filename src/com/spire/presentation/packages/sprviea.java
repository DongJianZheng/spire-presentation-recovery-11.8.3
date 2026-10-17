package com.spire.presentation.packages;

import java.awt.image.DataBuffer;

@Deprecated
public class sprviea extends sprkdea {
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

   public sprviea(sprvkja sprvkja, sprehea sprehea) {
      super(sprvkja, sprehea);
   }

   @Override
   public void spr_u257B__u2121_/* $VF was: spr╻℡ */(int[] aint, byte[] abyte) {
      int i = 0;

      int j;
      for (int j3 = j = 0; j3 < this.spr_u2018_; j3 = j) {
         int k;
         for (int i3 = k = 0; i3 < this.spr_u2026_; i3 = k) {
            int l;
            int i1 = (l = aint[j * this.spr_u2026_ + k]) >> 24 & 0xFF;
            int j1 = l >> 16 & 0xFF;
            int k1 = l >> 8 & 0xFF;
            int l1 = ((l & 0xFF) << 8 | i1) & 65535;
            int i2;
            int j2 = (i2 = sprpdga.spr_u2555__u2046__uFEFF__u2014_/* $VF was: spr╕⁆﻿— */()[l1]) >> 8 & 0xFF;
            int k2 = i2 & 0xFF;
            int j5 = i;
            byte b6 = (byte)j2;
            i++;
            abyte[j5] = b6;
            int i5 = i;
            byte b5 = (byte)k2;
            i++;
            abyte[i5] = b5;
            l1 = (k1 << 8 | i1) & 65535;
            j2 = (i2 = sprpdga.spr_u2555__u2046__uFEFF__u2014_/* $VF was: spr╕⁆﻿— */()[l1]) >> 8 & 0xFF;
            k2 = i2 & 0xFF;
            int l4 = i;
            byte b4 = (byte)j2;
            i++;
            abyte[l4] = b4;
            int k4 = i;
            byte b3 = (byte)k2;
            i++;
            abyte[k4] = b3;
            l1 = (j1 << 8 | i1) & 65535;
            j2 = (i2 = sprpdga.spr_u2555__u2046__uFEFF__u2014_/* $VF was: spr╕⁆﻿— */()[l1]) >> 8 & 0xFF;
            k2 = i2 & 0xFF;
            int j4 = i;
            byte b2 = (byte)j2;
            i++;
            abyte[j4] = b2;
            int i4 = i;
            byte b1 = (byte)k2;
            i++;
            abyte[i4] = b1;
            int l2 = (i1 & 0xFF) << 5;
            int l3 = i;
            i4 = l2 % 255;
            i++;
            abyte[l3] = (byte)i4;
            int k3 = i;
            l3 = l2 / 255;
            i++;
            byte b0 = (byte)(l3 & 0xFF);
            k++;
            abyte[k3] = b0;
         }

         j++;
         i += this.spr_u201C_;
      }
   }
}
