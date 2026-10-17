package com.spire.presentation.packages;

@sprtea
public class spreto {
   private static final short spr_u2018_ = 176;
   private static final short spr_u2020_ = 183;
   private static final short spr_u2026_ = 65;
   private static final short spr_u203C_ = 64;
   private static final short spr_u201D_ = 191;
   private static final short spr_u2031_ = 184;

   @sprtea
   public static sprtvp spr_u257B__u2524_/* $VF was: spr╻┤ */(sprmzo sprmzo) {
      sprtvp sprtvp = com.spire.presentation.packages.sprtvp.spr_u2022__u2521_/* $VF was: spr•┡ */();

      while (sprmzo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() < sprmzo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2031__u2013_/* $VF was: spr‱– */()) {
         short short1;
         boolean flag;
         int i;
         if ((short1 = (short)(sprmzo.spr_u2501__u00A9_/* $VF was: spr━© */() & 0xFF)) == 64) {
            flag = false;
            i = sprmzo.spr_u2501__u00A9_/* $VF was: spr━© */() & 255;
         } else if (short1 == 65) {
            flag = true;
            i = sprmzo.spr_u2501__u00A9_/* $VF was: spr━© */() & 255;
         } else if (short1 >= 176 && short1 <= 183) {
            flag = false;
            i = short1 - 176 + 1;
         } else {
            if (short1 < 184 || short1 > 191) {
               sprmzo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(sprmzo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() - 1L);
               return sprtvp;
            }

            flag = true;
            i = short1 - 184 + 1;
         }

         int j;
         for (int k = j = 0; k < i; k = ++j) {
            sprtvp.spr_u2554__u00B6_/* $VF was: spr╔¶ */(flag ? sprmzo.spr_u2592__u2503_/* $VF was: spr▒┃ */() : sprmzo.spr_u2501__u00A9_/* $VF was: spr━© */() & 255);
         }
      }

      return sprtvp;
   }

   public static void spr_u253C__u2524_/* $VF was: spr┼┤ */(sprruo sprruo, short[] ashort) {
      int i = 0;

      while (i < ashort.length) {
         int j = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(255, ashort.length - i);
         int l = 0;
         spr_u2530__u251C_/* $VF was: spr┰├ */(sprruo, j);

         for (int k = 0; l < j; l = k) {
            sprruo.spr_u251B__u2517_/* $VF was: spr┛┗ */(ashort[i]);
            k++;
            i++;
         }
      }
   }


    private static void spr_u2530__u251C_(com.spire.presentation.packages.sprruo arg0, int arg1) {
      ((com.spire.presentation.packages.sprruo)(arg0)).spr_u00AE__u2503_((byte)((byte)(65)));
      byte recoveredValue0 = (byte)(arg1);
      ((com.spire.presentation.packages.sprruo)(arg0)).spr_u00AE__u2503_((byte)(recoveredValue0));
      return;
   }
}
