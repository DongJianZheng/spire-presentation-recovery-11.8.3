package com.spire.presentation.packages;

public abstract class sprbtga {
   public static sprbtga spr_u250A__u21A1__uFEFF__u2014_/* $VF was: spr┊↡﻿— */(sprfcga sprfcga) {
      if (sprfcga instanceof sprifha) {
         return new sprdyga(spr_u250A__u21A1__uFEFF__u2014_/* $VF was: spr┊↡﻿— */(((sprifha)sprfcga).spr_u2031_), spr_u250A__u21A1__uFEFF__u2014_/* $VF was: spr┊↡﻿— */(((sprifha)sprfcga).spr_u201D_));
      }

      if (sprfcga instanceof sprmnha) {
         return new sprviha(new sprbhha(12, 0));
      }

      if (sprfcga instanceof sprpkha) {
         return new sprviha((sprpkha)sprfcga);
      }

      if (sprfcga instanceof sprdlha) {
         return new sprviha((sprdlha)sprfcga);
      }

      if (sprfcga instanceof sprwfha) {
         sprbtga sprbtga = spr_u250A__u21A1__uFEFF__u2014_/* $VF was: spr┊↡﻿— */(((sprwfha)sprfcga).spr_u2031_);
         sprviha sprvihax = (sprviha)spr_u250A__u21A1__uFEFF__u2014_/* $VF was: spr┊↡﻿— */(((sprwfha)sprfcga).spr_u201D_);
         sprvihax.spr_u25A1__u21A1__uFEFF__u2014_/* $VF was: spr□↡﻿— */(sprbtga, false);
         return sprvihax;
      }

      if (sprfcga instanceof sprppha) {
         if (((sprppha)sprfcga).spr_u201D_ instanceof sprmnha) {
            return spr_u250A__u21A1__uFEFF__u2014_/* $VF was: spr┊↡﻿— */(((sprppha)sprfcga).spr_u203C_);
         }

         sprbtga sprbtgax = spr_u250A__u21A1__uFEFF__u2014_/* $VF was: spr┊↡﻿— */(((sprppha)sprfcga).spr_u201D_);
         sprviha sprviha = (sprviha)spr_u250A__u21A1__uFEFF__u2014_/* $VF was: spr┊↡﻿— */(((sprppha)sprfcga).spr_u203C_);
         sprviha.spr_u25A1__u21A1__uFEFF__u2014_/* $VF was: spr□↡﻿— */(sprbtgax, true);
         return sprviha;
      } else if (sprfcga instanceof sprquga) {
         sprfcga sprfcgax;
         spraiha spraiha = (sprfcgax = ((sprquga)sprfcga).spr_u2539__u2018_/* $VF was: spr┹‘ */()) instanceof spraiha ? (spraiha)sprfcgax : null;
         return new sprehha(spraiha.spr_u2540_/* $VF was: spr╀ */());
      } else {
         return sprfcga instanceof sprpsga ? new sprfjha((sprpsga)sprfcga) : null;
      }
   }

   public int spr_u2547__u203C__uFEFF__u2014_/* $VF was: spr╇‼﻿— */() {
      return 9;
   }

   public abstract boolean spr_u00B6__u21A0__uFEFF__u2014_/* $VF was: spr¶↠﻿— */(sprzzga sprzzga, sprwrga sprwrga);

   public static sprbtga spr_u2522__u21A0__uFEFF__u2014_/* $VF was: spr┢↠﻿— */(String s, sprrkha sprrkha) {
      return spr_u250A__u21A1__uFEFF__u2014_/* $VF was: spr┊↡﻿— */(sprrkha.spr_u203B_.spr_u252F__u203B__uFEFF__u2014_/* $VF was: spr┯※﻿— */(s));
   }

   public double spr_uFE3C__u21A0__uFEFF__u2014_/* $VF was: spr︼↠﻿— */() {
      return 0.5;
   }
}
