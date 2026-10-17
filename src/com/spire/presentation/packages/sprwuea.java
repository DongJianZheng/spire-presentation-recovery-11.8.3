package com.spire.presentation.packages;

public class sprwuea extends sprxvea {
   @Override
   public byte[] spr_u2476__u00B6__uFEFF__u2014_/* $VF was: spr⑶¶﻿— */(byte[] abyte) {
      int i = 0;
      sprpdja sprpdja = new sprpdja();

      try {
         int j;
         for (int j1 = j = 0; j1 < this.spr_u2031_; j1 = ++j) {
            int k = 0;
            byte b0 = 0;
            int l = 0;

            for (j1 = k; j1 < this.spr_u203C_; j1 = ++k) {
               if (b0 <= 0) {
                  j1 = abyte[i] & 255;
                  i++;
                  l = j1;
                  b0 = 5;
               }

               j1 = l >> b0 - 1;
               b0 -= 4;
               int i1 = j1 & 15;
               if (this.spr_u201D_) {
                  sprpdja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)i1);
               } else {
                  sprpdja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)sprrgga.spr_u2547__u2042__uFEFF__u2014_/* $VF was: spr╇⁂﻿— */(i1 * 255 / 15.0 + 0.5));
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

   public sprwuea(int i, int j, boolean k) {
      super(i, j, (boolean)k);
   }
}
