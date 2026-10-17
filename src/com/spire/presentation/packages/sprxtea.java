package com.spire.presentation.packages;

public class sprxtea extends sprxvea {
   public sprxtea(int i, int j, boolean k) {
      super(i, j, (boolean)k);
   }

   @Override
   public byte[] spr_u2476__u00B6__uFEFF__u2014_/* $VF was: spr⑶¶﻿— */(byte[] abyte) {
      int i = 0;
      sprpdja sprpdja = new sprpdja();

      try {
         int j;
         for (int k1 = j = 0; k1 < this.spr_u2031_; k1 = ++j) {
            int k = 0;
            int l = 0;
            int i1 = 0;

            for (k1 = k; k1 < this.spr_u203C_; k1 = ++k) {
               if (l == 0) {
                  k1 = abyte[i] & 255;
                  i++;
                  i1 = k1;
                  l = 8;
               }

               k1 = i1 >> l - 1;
               l--;
               int j1 = k1 & 1;
               if (this.spr_u201D_) {
                  sprpdja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)j1);
               } else {
                  sprpdja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)(j1 * 255));
               }
            }
         }

         return sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      } finally {
         if (sprpdja != null) {
            sprpdja.dispose();
         }
      }
   }
}
