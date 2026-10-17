package com.spire.presentation.packages;

public class sprxsfa extends sprhnfa {
   private int spr_u2018_;
   private sprcrfa spr_u2020_;
   private sprcrfa spr_u2026_;
   private sprisfa spr_u203C_;
   private int spr_u201D_;
   private sprcrfa spr_u2031_ = new sprcrfa();

   @Override
   public void spr_u25A0__u2018_/* $VF was: spr■‘ */(sprcrfa sprcrfa, int[] aint, sprkrfa sprkrfa, sprkrfa sprkrfa2) {
      boolean flag1;
      if (this.spr_u203C_ != null) {
         do {
            boolean flag = false;
            if (this.spr_u2026_.spr_u250A__u2013_/* $VF was: spr┊– */()) {
               int i = this.spr_u201D_ + this.spr_u203C_.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               sprxsfa sprxsfa;
               if (this.spr_u201D_ == this.spr_u2031_.spr_u2580__u2509_/* $VF was: spr▀┉ */() && i == this.spr_u2031_.spr_u2109__u2513_/* $VF was: spr℉┓ */()) {
                  int j;
                  if ((j = this.spr_u2018_ + this.spr_u203C_.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) > this.spr_u2031_.spr_u2518__u250A_/* $VF was: spr┘┊ */()) {
                     j = this.spr_u2031_.spr_u2518__u250A_/* $VF was: spr┘┊ */();
                  }

                  sprxsfa = this;
                  this.spr_u2026_ = new sprcrfa(this.spr_u201D_, this.spr_u2018_, this.spr_u203C_.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u222B__u00AC_/* $VF was: spr∫¬ */(), j - this.spr_u2018_);
               } else {
                  if (i > this.spr_u2031_.spr_u2109__u2513_/* $VF was: spr℉┓ */()) {
                     i = this.spr_u2031_.spr_u2109__u2513_/* $VF was: spr℉┓ */();
                  }

                  sprxsfa = this;
                  this.spr_u2026_ = new sprcrfa(this.spr_u201D_, this.spr_u2018_, i - this.spr_u201D_, 1);
               }

               sprxsfa.spr_u2020_ = new sprcrfa(
                  this.spr_u2026_.spr_u2580__u2509_/* $VF was: spr▀┉ */() - this.spr_u2031_.spr_u2580__u2509_/* $VF was: spr▀┉ */(),
                  this.spr_u2026_.spr_u250E__u250A_/* $VF was: spr┎┊ */() - this.spr_u2031_.spr_u250E__u250A_/* $VF was: spr┎┊ */(),
                  this.spr_u2026_.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
                  this.spr_u2026_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
               );
            }

            sprcrfa sprcrfax;
            if ((sprcrfax = sprcrfa.spr_u2591__u201C__uFEFF__u2014_/* $VF was: spr░“﻿— */(sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), this.spr_u2026_.spr_u215C__u2530_/* $VF was: spr⅜┰ */())
                        .spr_u215C__u2530_/* $VF was: spr⅜┰ */())
                     .spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                  > 0
               && sprcrfax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > 0) {
               sprkrfa sprkrfax = sprcrfax.spr_u2528__u2502_/* $VF was: spr┨│ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */();
               int k = sprkrfax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprcrfa.spr_u2580__u2509_/* $VF was: spr▀┉ */();
               int l = sprkrfax.spr_u3181_() - sprcrfa.spr_u250E__u250A_/* $VF was: spr┎┊ */();
               sprcrfax.spr_u25A9__u201C__uFEFF__u2014_/* $VF was: spr▩“﻿— */(-this.spr_u2026_.spr_u2580__u2509_/* $VF was: spr▀┉ */(), -this.spr_u2026_.spr_u250E__u250A_/* $VF was: spr┎┊ */());
               int[] aint1 = this.spr_u203C_.spr_u2020__u250D_/* $VF was: spr†┍ */();

               int i1;
               for (int i2 = i1 = sprcrfax.spr_u250E__u250A_/* $VF was: spr┎┊ */(); i2 < sprcrfax.spr_u2518__u250A_/* $VF was: spr┘┊ */(); i2 = ++i1) {
                  int j1 = k + (l + i1 - sprcrfax.spr_u250E__u250A_/* $VF was: spr┎┊ */()) * sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */();

                  int k1;
                  for (int j2 = k1 = sprcrfax.spr_u2580__u2509_/* $VF was: spr▀┉ */(); j2 < sprcrfax.spr_u2109__u2513_/* $VF was: spr℉┓ */(); j2 = k1) {
                     int l1 = aint[j1];
                     j1++;
                     int k2 = k1 + i1 * this.spr_u2020_.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                     k1++;
                     aint1[k2] = l1;
                  }
               }
            }

            sprcrfa.spr_u2591__u201C__uFEFF__u2014_/* $VF was: spr░“﻿— */(
                  new sprcrfa(0, 0, this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()), this.spr_u2026_.spr_u215C__u2530_/* $VF was: spr⅜┰ */()
               )
               .spr_u258E__u201C__uFEFF__u2014_/* $VF was: spr▎“﻿— */(sprcrfax);
            if (sprcrfax.spr_u222B__u00AC_/* $VF was: spr∫¬ */() == 0
               || sprcrfax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() == 0
               || sprcrfax.spr_u2109__u2513_/* $VF was: spr℉┓ */() <= sprcrfa.spr_u2109__u2513_/* $VF was: spr℉┓ */()
                  && sprcrfax.spr_u2518__u250A_/* $VF was: spr┘┊ */() <= sprcrfa.spr_u2518__u250A_/* $VF was: spr┘┊ */()) {
               this.spr_u2031__u00B6__uFEFF__u2014_/* $VF was: spr‱¶﻿— */()
                  .spr_u25A0__u2018_/* $VF was: spr■‘ */(
                     this.spr_u2020_.spr_u215C__u2530_/* $VF was: spr⅜┰ */(),
                     this.spr_u203C_.spr_u2020__u250D_/* $VF was: spr†┍ */(),
                     this.spr_u2020_.spr_u2528__u2502_/* $VF was: spr┨│ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */(),
                     new sprkrfa(this.spr_u2020_.spr_u2109__u2513_/* $VF was: spr℉┓ */(), this.spr_u2020_.spr_u2518__u250A_/* $VF was: spr┘┊ */())
                  );
               this.spr_u201D_ = this.spr_u201D_ + this.spr_u2026_.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               if (this.spr_u201D_ == this.spr_u2031_.spr_u2109__u2513_/* $VF was: spr℉┓ */()) {
                  this.spr_u2018_ = this.spr_u2018_ + this.spr_u2026_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
                  this.spr_u201D_ = this.spr_u2031_.spr_u2580__u2509_/* $VF was: spr▀┉ */();
               }

               sprcrfa.spr_u2518__u25A0_/* $VF was: spr┘■ */().spr_u258E__u201C__uFEFF__u2014_/* $VF was: spr▎“﻿— */(this.spr_u2026_);
               new sprcrfa();
               sprcrfa sprcrfaxx;
               if ((this.spr_u201D_ == this.spr_u2031_.spr_u2580__u2509_/* $VF was: spr▀┉ */()
                           ? (sprcrfaxx = new sprcrfa(0, 0, this.spr_u2031_.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2031_.spr_u2518__u250A_/* $VF was: spr┘┊ */() - this.spr_u2018_))
                           : (sprcrfaxx = new sprcrfa(0, 0, this.spr_u2031_.spr_u2109__u2513_/* $VF was: spr℉┓ */() - this.spr_u201D_, 1)))
                        .spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                     > 0
                  && sprcrfaxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > 0) {
                  this.spr_u203C_ = sprlufa.spr_u2555__u2019__uFEFF__u2014_/* $VF was: spr╕’﻿— */(sprcrfaxx.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
                  if (this.spr_u2018_ < sprcrfa.spr_u2518__u250A_/* $VF was: spr┘┊ */() && this.spr_u201D_ < sprcrfa.spr_u2109__u2513_/* $VF was: spr℉┓ */()
                     || sprcrfa.spr_u2518__u250A_/* $VF was: spr┘┊ */() == this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                        && sprcrfa.spr_u2109__u2513_/* $VF was: spr℉┓ */() == this.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
                     flag1 = flag = true;
                     continue;
                  }
               } else {
                  this.spr_u203C_ = null;
               }
            }

            flag1 = flag;
         } while (flag1);
      }
   }

   public sprxsfa(int i, int j, int k, int l, int i1, sprfwa sprfwa) {
      super(j, k, l, i1, sprfwa);
      this.spr_u2026_ = new sprcrfa();
      this.spr_u2020_ = new sprcrfa();
      this.spr_u203C_ = sprlufa.spr_u2555__u2019__uFEFF__u2014_/* $VF was: spr╕’﻿— */(new sprcrfa(0, 0, this.spr_u2536__u201C__uFEFF__u2014_/* $VF was: spr┶“﻿— */(), this.spr_u253F__u201C__uFEFF__u2014_/* $VF was: spr┿“﻿— */()));
      sprxsfa sprxsfa;
      switch (i) {
         case 1:
            sprxsfa = this;


            this.spr_u2031_ = new sprcrfa(0, 0, this.spr_u2536__u201C__uFEFF__u2014_/* $VF was: spr┶“﻿— */(), this.spr_u253F__u201C__uFEFF__u2014_/* $VF was: spr┿“﻿— */());
            break;
         case 2:
            sprxsfa = this;
            this.spr_u2031_ = new sprcrfa(
               this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - this.spr_u2536__u201C__uFEFF__u2014_/* $VF was: spr┶“﻿— */(),
               0,
               this.spr_u2536__u201C__uFEFF__u2014_/* $VF was: spr┶“﻿— */(),
               this.spr_u253F__u201C__uFEFF__u2014_/* $VF was: spr┿“﻿— */()
            );
            break;
         case 3:
            sprxsfa = this;
            this.spr_u2031_ = new sprcrfa(
               this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - this.spr_u2536__u201C__uFEFF__u2014_/* $VF was: spr┶“﻿— */(),
               this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - this.spr_u253F__u201C__uFEFF__u2014_/* $VF was: spr┿“﻿— */(),
               this.spr_u2536__u201C__uFEFF__u2014_/* $VF was: spr┶“﻿— */(),
               this.spr_u253F__u201C__uFEFF__u2014_/* $VF was: spr┿“﻿— */()
            );
            break;
         case 4:
            sprxsfa = this;
            this.spr_u2031_ = new sprcrfa(
               0,
               this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - this.spr_u253F__u201C__uFEFF__u2014_/* $VF was: spr┿“﻿— */(),
               this.spr_u2536__u201C__uFEFF__u2014_/* $VF was: spr┶“﻿— */(),
               this.spr_u253F__u201C__uFEFF__u2014_/* $VF was: spr┿“﻿— */()
            );
            break;
         case 5:
            sprxsfa = this;
            this.spr_u2031_ = new sprcrfa(
               (this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - this.spr_u2536__u201C__uFEFF__u2014_/* $VF was: spr┶“﻿— */()) / 2,
               (this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - this.spr_u253F__u201C__uFEFF__u2014_/* $VF was: spr┿“﻿— */()) / 2,
               this.spr_u2536__u201C__uFEFF__u2014_/* $VF was: spr┶“﻿— */(),
               this.spr_u253F__u201C__uFEFF__u2014_/* $VF was: spr┿“﻿— */()
            );
            break;
         default:
            throw new sprawja(
               sprgur.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u007f^sW\u007fyc]\u007f"), sprauq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019s(;?~>r7~mo4k(;$hmu\"omh8k=t?o(\u007fc")
            );
      }

      sprxsfa.spr_u201D_ = this.spr_u2031_.spr_u2580__u2509_/* $VF was: spr▀┉ */();
      this.spr_u2018_ = this.spr_u2031_.spr_u250E__u250A_/* $VF was: spr┎┊ */();
   }
}
