package com.spire.presentation.packages;

public final class spriis extends sprvhs {
   private sprfcs spr_u201D_;
   private sprfcs spr_u2031_;

      public spriis(com.spire.presentation.packages.sprfcs arg0, com.spire.presentation.packages.sprfcs arg1) {
      super();
      ((com.spire.presentation.packages.spriis)(this)).spr_u2507__u2547_((com.spire.presentation.packages.sprfcs)(arg0));
      ((com.spire.presentation.packages.spriis)(this)).spr_u253F__u2547_((com.spire.presentation.packages.sprfcs)(arg1));
      return;
   }


   @Override
   public sprfcs spr_u252B__u2557_/* $VF was: spr┫╗ */(sprgos sprgos, sprfcs sprfcs) {
      double a = this.spr_u2031_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprfcs.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      double ax = this.spr_u2031_.spr_u3181_() - sprfcs.spr_u3181_();
      double axx = this.spr_u201D_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprfcs.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      double d3 = this.spr_u201D_.spr_u3181_() - sprfcs.spr_u3181_();
      double d4 = a * 2.0 / 3.0;
      double d5 = ax * 2.0 / 3.0;
      double d6 = d4 + axx / 3.0;
      double d7 = d5 + d3 / 3.0;
      sprfcs sprfcsx = new sprfcs(sprfcs.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + d4, sprfcs.spr_u3181_() + d5);
      sprfcs sprfcsx__local23_14 = new sprfcs(sprfcs.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + d6, sprfcs.spr_u3181_() + d7);
      sprgos.spr_u2156__u2515_/* $VF was: spr⅖┕ */(
         sprfcs.spr_u2042__u2544_/* $VF was: spr⁂╄ */(), sprfcsx__local23_14.spr_u2042__u2544_/* $VF was: spr⁂╄ */(), sprfcsx__local23_14.spr_u2042__u2544_/* $VF was: spr⁂╄ */(), this.spr_u201D_.spr_u2042__u2544_/* $VF was: spr⁂╄ */()
      );
      return this.spr_u201D_;
   }

   public sprfcs spr_u2019__u2557_/* $VF was: spr’╗ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprvhs spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new spriis(this.spr_u2031_, this.spr_u201D_);
   }

   public void spr_u253F__u2547_/* $VF was: spr┿╇ */(sprfcs sprfcs) {
      this.spr_u201D_ = sprfcs;
   }

   public sprfcs spr_u2525__u2557_/* $VF was: spr┥╗ */() {
      return this.spr_u201D_;
   }

   public void spr_u2507__u2547_/* $VF was: spr┇╇ */(sprfcs sprfcs) {
      this.spr_u2031_ = sprfcs;
   }
}
