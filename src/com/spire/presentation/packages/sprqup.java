package com.spire.presentation.packages;

@sprtea
public abstract class sprqup extends sprhop {
   @sprtea
   public int spr_u215B__u252A_/* $VF was: spr⅛┪ */(spronp spronp, int[] aint) {
      int i = 0;
      int j = 0;
      int k = 0;
      int l = 0;
      int i1 = 0;
      int j1 = 0;
      sprxxp sprxxp;
      (sprxxp = new sprxxp()).spr_u2504_/* $VF was: spr┄ */();

      while (this.spr_u2447__u2523_/* $VF was: spr⑇┣ */(sprxxp, spronp)) {
         i1++;
         int l1;
         if (sprxxp.spr_u2031_) {
            l1 = ++l;
         } else {
            long k1;
            if ((k1 = sprxxp.spr_u201D_ & 4294967295L) <= 255L) {
               l1 = l;
               i++;
            } else {
               j++;
               if (aint != null && sprkpp.spr_u257A__u252B_/* $VF was: spr╺┫ */(aint, 0, aint.length, (int)k1) >= 0) {
                  k++;
               }

               l1 = l;
            }
         }

         if (l1 >= 2 && l * 5 >= j) {
            return j1;
         }
      }

      if (j <= 10 && l == 0) {
         if (j == 0 && i1 < 10) {
            boolean flag1 = false;
            return 0;
         } else {
            j1 = (byte)10;
            return 10;
         }
      } else {
         if (j < 20 * l) {
            boolean flag = false;
            return 0;
         }

         if (aint == null) {
            if ((j1 = 30 + j - 20 * l) > 100) {
               byte b0 = 100;
               return 100;
            }
         } else {
            double d1 = sprrgga.spr_u2553__u2020_/* $VF was: spr╓† */(j / 4.0F);
            double d0 = 90.0 / d1;
            j1 = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */((int)(sprrgga.spr_u2553__u2020_/* $VF was: spr╓† */(k + 1) * d0 + 10.0), 100);
         }

         return j1;
      }
   }

   @sprtea
   public abstract boolean spr_u2447__u2523_/* $VF was: spr⑇┣ */(sprxxp sprxxp, spronp spronp);
}
