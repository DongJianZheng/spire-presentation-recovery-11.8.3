package com.spire.presentation.packages;

@sprtea
public class sprowp extends sprhop {
   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return "UTF-8";
   }

   @Override
   public sprxrp spr_u21A1__u252A_/* $VF was: spr↡┪ */(spronp spronp) {
      boolean flag = false;
      int i = 0;
      int j = 0;
      byte[] abyte = spronp.spr_u2046__u2523_/* $VF was: spr⁆┣ */();
      int l = 0;
      byte b0 = 0;
      if (spronp.spr_u2535__u252A_/* $VF was: spr┵┪ */() >= 3 && (abyte[0] & 255) == 239 && (abyte[1] & 255) == 187 && (abyte[2] & 255) == 191) {
         flag = true;
      }

      int k;
      for (int i1 = k = 0; i1 < spronp.spr_u2535__u252A_/* $VF was: spr┵┪ */(); i1 = ++k) {
         byte b1;
         if (((b1 = abyte[k]) & 255 & 128) != 0) {
            if ((b1 & 255 & 224) == 192) {
               l = 1;
            } else if ((b1 & 255 & 240) == 224) {
               l = 2;
            } else {
               if ((b1 & 255 & 248) != 240) {
                  j++;
                  continue;
               }

               l = 3;
            }

            while (++k < spronp.spr_u2535__u252A_/* $VF was: spr┵┪ */()) {
               if (((b1 = abyte[k]) & 255 & 192) != 128) {
                  j++;
                  break;
               }

               if (--l == 0) {
                  i++;
                  break;
               }
            }
         }
      }

      byte b2;
      if (flag && j == 0) {
         b2 = b0 = 100;
      } else if (flag && i > j * 10) {
         b2 = b0 = 80;
      } else if (i > 3 && j == 0) {
         b2 = b0 = 100;
      } else if (i > 0 && j == 0) {
         b2 = b0 = 80;
      } else if (i == 0 && j == 0) {
         b2 = b0 = 15;
      } else {
         if (i > j * 10) {
            b0 = 25;
         }

         b2 = b0;
      }

      return b2 == 0 ? null : new sprxrp(spronp, this, b0);
   }
}
