package com.spire.presentation.packages;

public class sprxzp extends sprgzp {
   private sprfrja spr_u203C_;
   private sprwvn spr_u201D_ = new sprwvn();
   private boolean spr_u2031_;

   public sprybka[] spr_u2512__u252F_/* $VF was: spr┒┯ */() {
      sprybka[] asprybka1 = new sprybka[this.spr_u201D_.size()];
      boolean flag = true;
      sprybka[] asprybka = asprybka1;
      this.spr_u201D_.spr_u2509__u2510_/* $VF was: spr┉┐ */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(asprybka));
      return asprybka;
   }

   @Override
   public sprfrja spr_u203B__u2530_/* $VF was: spr※┰ */(sprjeca sprjeca, sprdeka sprdeka) {
      super.spr_u203B__u2530_/* $VF was: spr※┰ */(sprjeca, sprdeka);
      super.spr_u2031_ = sprjeca.spr_u00B6__u252F_/* $VF was: spr¶┯ */().spr_u2476__u252F_/* $VF was: spr⑶┯ */(sprdeka.spr_u2591__u2449__uFEFF__u2014_/* $VF was: spr░⑉﻿— */());
      sprlfja sprlfjaxx;
      sprlfja sprlfjax = sprlfjaxx = sprdeka.spr_u222C__u2449__uFEFF__u2014_/* $VF was: spr∬⑉﻿— */().spr_u252F__u2013_/* $VF was: spr┯– */();
      int i = (
            sprlfjax.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
               - (
                  sprdeka.spr_u2591__u2449__uFEFF__u2014_/* $VF was: spr░⑉﻿— */().spr_u25A9__u2122_/* $VF was: spr▩™ */().spr_u2580__u2509_/* $VF was: spr▀┉ */()
                     + sprdeka.spr_u2591__u2449__uFEFF__u2014_/* $VF was: spr░⑉﻿— */().spr_u25A9__u2122_/* $VF was: spr▩™ */().spr_u2109__u2513_/* $VF was: spr℉┓ */()
               )
         )
         / 100;
      int j = (
            sprlfjax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
               - (
                  sprdeka.spr_u2591__u2449__uFEFF__u2014_/* $VF was: spr░⑉﻿— */().spr_u25A9__u2122_/* $VF was: spr▩™ */().spr_u2518__u250A_/* $VF was: spr┘┊ */()
                     + sprdeka.spr_u2591__u2449__uFEFF__u2014_/* $VF was: spr░⑉﻿— */().spr_u25A9__u2122_/* $VF was: spr▩™ */().spr_u250E__u250A_/* $VF was: spr┎┊ */()
               )
         )
         / 100;
      int k = sprdeka.spr_u2591__u2449__uFEFF__u2014_/* $VF was: spr░⑉﻿— */().spr_u2328__u252F_/* $VF was: spr⌨┯ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      int l = sprdeka.spr_u2591__u2449__uFEFF__u2014_/* $VF was: spr░⑉﻿— */().spr_u2328__u252F_/* $VF was: spr⌨┯ */().spr_u3181_();
      sprlfja sprlfjaxx__local40_15 = new sprlfja(i * k, j * l);
      sprvkja sprvkja = null;
      if (sprdeka.spr_u2591__u2449__uFEFF__u2014_/* $VF was: spr░⑉﻿— */().getLandscape()) {
         sprvkja = new sprvkja(sprlfjaxx__local40_15.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprlfjaxx__local40_15.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      } else {
         sprvkja = new sprvkja(sprlfjaxx__local40_15.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), sprlfjaxx__local40_15.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
      }

      sprybka sprybka = new sprybka(sprvkja, sprlfjaxx__local40_15);
      this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprybka);
      this.spr_u203C_ = sprfrja.spr_u222C__u2339__uFEFF__u2014_/* $VF was: spr∬⌹﻿— */(sprvkja);
      this.spr_u203C_
         .spr_u25CF__u00B6_/* $VF was: spr●¶ */(
            new sprpgja(sprmqja.spr_u252C__u25A1_/* $VF was: spr┬□ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */()),
            new sprpeja(new sprgvja(0, 0), new sprlfja(sprvkja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprvkja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()))
         );
      if (sprjeca.getOriginAtMargins()) {
         this.spr_u203C_
            .spr_u2535__u00B6_/* $VF was: spr┵¶ */(
               sprjeca.spr_u258E__u2530_/* $VF was: spr▎┰ */().spr_u25A9__u2122_/* $VF was: spr▩™ */().spr_u2580__u2509_/* $VF was: spr▀┉ */(),
               sprjeca.spr_u258E__u2530_/* $VF was: spr▎┰ */().spr_u25A9__u2122_/* $VF was: spr▩™ */().spr_u250E__u250A_/* $VF was: spr┎┊ */()
            );
      }

      if (this.spr_u25A8__u252F_/* $VF was: spr▨┯ */()) {
         this.spr_u203C_.spr_u251F__u00B6_/* $VF was: spr┟¶ */(4);
         this.spr_u203C_.spr_u251D__u00A7_/* $VF was: spr┝§ */(4);
      }

      return this.spr_u203C_;
   }

   @Override
   public void spr_u2532__u2531_/* $VF was: spr┲┱ */(sprjeca sprjeca, sprxzja sprxzja) {
      super.spr_u2532__u2531_/* $VF was: spr┲┱ */(sprjeca, sprxzja);
      if (!sprjeca.spr_u00B6__u252F_/* $VF was: spr¶┯ */().spr_u2046__u2026_/* $VF was: spr⁆… */()) {
         throw new sprobka(sprjeca.spr_u00B6__u252F_/* $VF was: spr¶┯ */());
      }
   }

   @Override
   public void spr_u2522__u2531_/* $VF was: spr┢┱ */(sprjeca sprjeca, sprdeka sprdeka) {
      this.spr_u203C_.dispose();
      this.spr_u203C_ = null;
      super.spr_u2522__u2531_/* $VF was: spr┢┱ */(sprjeca, sprdeka);
   }

   public boolean spr_u25A8__u252F_/* $VF was: spr▨┯ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u25CD__u2531_/* $VF was: spr◍┱ */(sprjeca sprjeca, sprxzja sprxzja) {
      super.spr_u25CD__u2531_/* $VF was: spr◍┱ */(sprjeca, sprxzja);
   }

   @Override
   public boolean spr_u2539__u2530_/* $VF was: spr┹┰ */() {
      return true;
   }

   public void spr_u2544__u252F_/* $VF was: spr╄┯ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }
}
