package com.spire.presentation.packages;

public class sprwcia extends sprigia {
   private sprghia[] spr_u2031_;

   @Override
   public void spr_u215B__u3181_/* $VF was: spr⅛ㆁ */(spreen spreen) {
      sprfgja sprfgja = new sprfgja(spreen);

      try {
         sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)0);
         sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)1);
         sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)this.spr_u2031_.length);
         int i = 0;

         while (i < this.spr_u2031_.length) {
            sprghia sprghia;
            sprxjia sprxjiax;
            sprxjia sprxjiax__local19_21 = sprxjiax = (sprghia = this.spr_u2031_[i]).spr_u2013__u222F__uFEFF__u2014_/* $VF was: spr–∯﻿— */();
            sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */(sprxjiax__local19_21.spr_u201C_);
            sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */(sprxjiax__local19_21.spr_u2020_);
            sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */(sprxjiax__local19_21.spr_u00B6_);
            sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)0);
            sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */(sprxjiax__local19_21.spr_u2018_);
            sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */(sprxjiax__local19_21.spr_u2026_);
            sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(sprxjiax__local19_21.spr_u203C_.length);
            sprhcia sprhcia = sprghia.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
            i++;
            sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)sprhcia.spr_u2539__u2018_/* $VF was: spr┹‘ */());
         }
      } finally {
         if (sprfgja != null) {
            sprfgja.dispose();
         }
      }
   }

   public sprwcia(int i, int j, sprghia[] asprghia) {
      super(14, i, j);
      this.spr_u2031_ = asprghia;
   }
}
