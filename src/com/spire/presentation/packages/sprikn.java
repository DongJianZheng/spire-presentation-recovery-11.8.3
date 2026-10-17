package com.spire.presentation.packages;

@sprtea
public class sprikn {
   private double spr_u201C_;
   private double spr_u2018_;
   private sprsuja spr_u2020_;
   private double spr_u2026_;
   private static final double spr_u203C_ = 45.0;
   private double spr_u201D_;
   private sprphja spr_u2031_;

   public sprsuja spr_u2525__u250A_/* $VF was: spr┥┊ */() {
      return this.spr_u2505__u250B_/* $VF was: spr┅┋ */(spryxp.spr_u2594__u2523_/* $VF was: spr▔┣ */(this.spr_u00A9__u250B_/* $VF was: spr©┋ */() + this.spr_u2533__u250B_/* $VF was: spr┳┋ */()));
   }

   public sprsuja spr_u2528__u2502_/* $VF was: spr┨│ */() {
      return this.spr_u2020_;
   }

   public void spr_u2527__u250B_/* $VF was: spr┧┋ */(double d0) {
      this.spr_u201C_ = d0;
   }

   public sprikn() {
      this.spr_u2031_ = sprphja.spr_u2031_;
   }

   public sprphja spr_u06E9__u250B_/* $VF was: spr۩┋ */() {
      return new sprphja(
         this.spr_u252F__u2013_/* $VF was: spr┯– */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0F, this.spr_u252F__u2013_/* $VF was: spr┯– */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2.0F
      );
   }

   public sprhjn spr_u2536__u250A_/* $VF was: spr┶┊ */() {
      if (this.spr_u2031_.spr_u222B__u00AC_/* $VF was: spr∫¬ */() != 0.0F && this.spr_u2031_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() != 0.0F) {
         double d0 = this.spr_u2533__u250B_/* $VF was: spr┳┋ */() >= 360.0 ? 90.0 : 45.0;
         int i = (int)(sprrgga.spr_u215F__u252D_/* $VF was: spr⅟┭ */(this.spr_u2533__u250B_/* $VF was: spr┳┋ */()) / d0);
         if (this.spr_u2533__u250B_/* $VF was: spr┳┋ */() % d0 != 0.0) {
            i++;
         }

         i = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(i, (int)(360.0 / d0));
         sprhjn sprhjnx = new sprhjn(i);
         double d1 = this.spr_u00A9__u250B_/* $VF was: spr©┋ */();
         double d2 = sprrgga.spr_uFE3B__u2042__uFEFF__u2014_/* $VF was: spr︻⁂﻿— */(this.spr_u2533__u250B_/* $VF was: spr┳┋ */());

         int j;
         for (int k = j = 0; k < i; k = j) {
            double d3 = sprrgga.spr_u258F__u2042__uFEFF__u2014_/* $VF was: spr▏⁂﻿— */(
                  d0, sprrgga.spr_u215F__u252D_/* $VF was: spr⅟┭ */(this.spr_u00A9__u250B_/* $VF was: spr©┋ */() + this.spr_u2533__u250B_/* $VF was: spr┳┋ */() - d1)
               )
               * d2;
            this.spr_u233A__u250B_/* $VF was: spr⌺┋ */(sprhjnx, d1, d3);
            j++;
            d1 += d3;
         }

         return sprhjnx;
      } else {
         sprhjn sprhjn = new sprhjn(1);
         sprhjn.spr_u251F__u250A_/* $VF was: spr┟┊ */(
            0,
            this.spr_u2020_,
            this.spr_u2020_,
            new sprsuja(
               this.spr_u2020_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + this.spr_u2031_.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2020_.spr_u3181_() + this.spr_u2031_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
            ),
            new sprsuja(
               this.spr_u2020_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + this.spr_u2031_.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2020_.spr_u3181_() + this.spr_u2031_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
            )
         );
         return sprhjn;
      }
   }

   public sprsuja spr_u3004__u2509_/* $VF was: spr〄┉ */() {
      return this.spr_u2505__u250B_/* $VF was: spr┅┋ */(spryxp.spr_u2594__u2523_/* $VF was: spr▔┣ */(this.spr_u00A9__u250B_/* $VF was: spr©┋ */()));
   }

   public void spr_u232B__u2509_/* $VF was: spr⌫┉ */(sprphja sprphja) {
      this.spr_u2031_ = sprphja;
   }

   public void spr_u2535__u250B_/* $VF was: spr┵┋ */(sprsuja sprsuja) {
      this.spr_u2020_ = sprsuja;
   }

   public sprsuja spr_u250F__u232E_/* $VF was: spr┏⌮ */() {
      return new sprsuja(
         this.spr_u2528__u2502_/* $VF was: spr┨│ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + this.spr_u06E9__u250B_/* $VF was: spr۩┋ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
         this.spr_u2528__u2502_/* $VF was: spr┨│ */().spr_u3181_() + this.spr_u06E9__u250B_/* $VF was: spr۩┋ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
      );
   }

   public void spr_u2594__u250A_/* $VF was: spr▔┊ */(double d0) {
      this.spr_u2018_ = d0;
   }

   public sprikn(sprgeja sprgeja, double d0, double d1) {
      this.spr_u2031_ = sprphja.spr_u2031_;
      this.spr_u2020_ = sprgeja.spr_u2528__u2502_/* $VF was: spr┨│ */();
      this.spr_u2031_ = sprgeja.spr_u252F__u2013_/* $VF was: spr┯– */();
      this.spr_u2018_ = d0;
      this.spr_u201C_ = d1;
   }

   public sprphja spr_u252F__u2013_/* $VF was: spr┯– */() {
      return this.spr_u2031_;
   }

   public double spr_u2533__u250B_/* $VF was: spr┳┋ */() {
      return this.spr_u201C_;
   }

   public sprikn(sprgeja sprgeja, double d0, double d1, double d2, double d3) {
      this(sprgeja, d0, d1);
      this.spr_u2026_ = d2;
      this.spr_u201D_ = d3;
   }

   public sprikn(sprgeja sprgeja) {
      this(sprgeja, 0.0, 360.0);
   }

   public double spr_u00A9__u250B_/* $VF was: spr©┋ */() {
      return this.spr_u2018_;
   }

   private sprsuja spr_u2505__u250B_(double arg0) {
      double var3 = this.spr_u00AC__u250B_(arg0);
      return new sprsuja((float)((double)this.spr_u250F__u232E_().spr_u2546__uFEFF__u2014_() + (double)this.spr_u06E9__u250B_().spr_u222B__u00AC_() * sprrgga.spr_u2513__u2042__uFEFF__u2014_(var3)), (float)((double)this.spr_u250F__u232E_().spr_u3181_() + (double)this.spr_u06E9__u250B_().spr_u2525__uFEFF__u2014_() * sprrgga.spr_u2023__u203B__uFEFF__u2014_(var3)));
   }

   private double spr_u00AC__u250B_(double arg0) {
      double recoveredValue0 = this.spr_u201D_;
      int recoveredValue1 = (recoveredValue0 > 0.0D ? 1 : recoveredValue0 == 0.0D ? 0 : -1);
      if (recoveredValue1 == 0) {
         com.spire.presentation.packages.sprphja recoveredValue2 = ((com.spire.presentation.packages.sprikn)(this)).spr_u06E9__u250B_();
         float recoveredValue3 = ((com.spire.presentation.packages.sprphja)(recoveredValue2)).spr_u2525__uFEFF__u2014_();
         double recoveredValue4 = (double)(recoveredValue3);
         double recoveredValue5 = (1.0D / recoveredValue4);
         double recoveredValue6 = com.spire.presentation.packages.sprrgga.spr_u2023__u203B__uFEFF__u2014_((double)(arg0));
         double recoveredValue7 = (recoveredValue5 * recoveredValue6);
         double recoveredValue8 = this.spr_u2026_;
         int recoveredValue9 = (recoveredValue8 > 0.0D ? 1 : recoveredValue8 == 0.0D ? 0 : -1);
         if (recoveredValue9 == 0) {
            com.spire.presentation.packages.sprphja recoveredValue10 = ((com.spire.presentation.packages.sprikn)(this)).spr_u06E9__u250B_();
            float recoveredValue11 = ((com.spire.presentation.packages.sprphja)(recoveredValue10)).spr_u222B__u00AC_();
            double recoveredValue12 = (double)(recoveredValue11);
            double recoveredValue13 = (1.0D / recoveredValue12);
            double recoveredValue14 = com.spire.presentation.packages.sprrgga.spr_u2513__u2042__uFEFF__u2014_((double)(arg0));
            double recoveredValue15 = (recoveredValue13 * recoveredValue14);
            double recoveredValue16 = com.spire.presentation.packages.sprrgga.spr_u233C__u203B__uFEFF__u2014_((double)(recoveredValue7), (double)(recoveredValue15));
            return (double)(recoveredValue16);
         } else {
            double recoveredValue17 = this.spr_u2026_;
            double recoveredValue18 = (recoveredValue17 / 2.0D);
            double recoveredValue19 = (1.0D / recoveredValue18);
            double recoveredValue20 = com.spire.presentation.packages.sprrgga.spr_u2513__u2042__uFEFF__u2014_((double)(arg0));
            double recoveredValue21 = (recoveredValue19 * recoveredValue20);
            double recoveredValue22 = com.spire.presentation.packages.sprrgga.spr_u233C__u203B__uFEFF__u2014_((double)(recoveredValue7), (double)(recoveredValue21));
            return (double)(recoveredValue22);
         }
      } else {
         double recoveredValue23 = this.spr_u201D_;
         double recoveredValue24 = (recoveredValue23 / 2.0D);
         double recoveredValue25 = (1.0D / recoveredValue24);
         double recoveredValue26 = com.spire.presentation.packages.sprrgga.spr_u2023__u203B__uFEFF__u2014_((double)(arg0));
         double recoveredValue27 = (recoveredValue25 * recoveredValue26);
         double recoveredValue28 = this.spr_u2026_;
         int recoveredValue29 = (recoveredValue28 > 0.0D ? 1 : recoveredValue28 == 0.0D ? 0 : -1);
         if (recoveredValue29 == 0) {
            com.spire.presentation.packages.sprphja recoveredValue30 = ((com.spire.presentation.packages.sprikn)(this)).spr_u06E9__u250B_();
            float recoveredValue31 = ((com.spire.presentation.packages.sprphja)(recoveredValue30)).spr_u222B__u00AC_();
            double recoveredValue32 = (double)(recoveredValue31);
            double recoveredValue33 = (1.0D / recoveredValue32);
            double recoveredValue34 = com.spire.presentation.packages.sprrgga.spr_u2513__u2042__uFEFF__u2014_((double)(arg0));
            double recoveredValue35 = (recoveredValue33 * recoveredValue34);
            double recoveredValue36 = com.spire.presentation.packages.sprrgga.spr_u233C__u203B__uFEFF__u2014_((double)(recoveredValue27), (double)(recoveredValue35));
            return (double)(recoveredValue36);
         } else {
            double recoveredValue37 = this.spr_u2026_;
            double recoveredValue38 = (recoveredValue37 / 2.0D);
            double recoveredValue39 = (1.0D / recoveredValue38);
            double recoveredValue40 = com.spire.presentation.packages.sprrgga.spr_u2513__u2042__uFEFF__u2014_((double)(arg0));
            double recoveredValue41 = (recoveredValue39 * recoveredValue40);
            double recoveredValue42 = com.spire.presentation.packages.sprrgga.spr_u233C__u203B__uFEFF__u2014_((double)(recoveredValue27), (double)(recoveredValue41));
            return (double)(recoveredValue42);
         }
      }
   }

   private void spr_u233A__u250B_(com.spire.presentation.packages.sprhjn arg0, double arg1, double arg2) {
      double recoveredValue0 = com.spire.presentation.packages.spryxp.spr_u2594__u2523_((double)(arg1));
      double recoveredValue1 = recoveredValue0;
      double recoveredValue2 = com.spire.presentation.packages.spryxp.spr_u2594__u2523_((double)(arg2));
      double recoveredValue3 = recoveredValue2;
      double recoveredValue4 = this.spr_u00AC__u250B_((double)(recoveredValue1));
      double recoveredValue5 = recoveredValue4;
      double recoveredValue6 = (recoveredValue1 + recoveredValue3);
      double recoveredValue7 = this.spr_u00AC__u250B_((double)(recoveredValue6));
      double recoveredValue8 = recoveredValue7;
      double recoveredValue9 = (recoveredValue7 - recoveredValue5);
      double recoveredValue10 = recoveredValue9;
      double recoveredValue11 = (recoveredValue9 / 2.0D);
      double recoveredValue12 = recoveredValue11;
      double recoveredValue13 = com.spire.presentation.packages.sprrgga.spr_u2023__u203B__uFEFF__u2014_((double)(recoveredValue10));
      double recoveredValue14 = com.spire.presentation.packages.sprrgga.spr_u251D__u2042__uFEFF__u2014_((double)(recoveredValue12));
      double recoveredValue15 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(recoveredValue14), (double)(2.0D));
      double recoveredValue16 = (3.0D * recoveredValue15);
      double recoveredValue17 = (4.0D + recoveredValue16);
      double recoveredValue18 = com.spire.presentation.packages.sprrgga.spr_u3004__u252D_((double)(recoveredValue17));
      double recoveredValue19 = (recoveredValue18 - 1.0D);
      double recoveredValue20 = (recoveredValue13 * recoveredValue19);
      double recoveredValue21 = (recoveredValue20 / 3.0D);
      double recoveredValue22 = recoveredValue21;
      com.spire.presentation.packages.sprsuja recoveredValue23 = this.spr_u2505__u250B_((double)(recoveredValue1));
      com.spire.presentation.packages.sprsuja recoveredValue24 = recoveredValue23;
      double recoveredValue25 = (recoveredValue1 + recoveredValue3);
      com.spire.presentation.packages.sprsuja recoveredValue26 = this.spr_u2505__u250B_((double)(recoveredValue25));
      com.spire.presentation.packages.sprsuja recoveredValue27 = recoveredValue26;
      com.spire.presentation.packages.sprsuja recoveredValue49 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue24)).spr_u2546__uFEFF__u2014_()))) - ((((recoveredValue22 * ((double)((((com.spire.presentation.packages.sprphja)((((com.spire.presentation.packages.sprikn)(this)).spr_u06E9__u250B_()))).spr_u222B__u00AC_()))))) * (com.spire.presentation.packages.sprrgga.spr_u2023__u203B__uFEFF__u2014_((double)(recoveredValue5)))))))))), (float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue24)).spr_u3181_()))) + ((((recoveredValue22 * ((double)((((com.spire.presentation.packages.sprphja)((((com.spire.presentation.packages.sprikn)(this)).spr_u06E9__u250B_()))).spr_u2525__uFEFF__u2014_()))))) * (com.spire.presentation.packages.sprrgga.spr_u2513__u2042__uFEFF__u2014_((double)(recoveredValue5)))))))))));
      com.spire.presentation.packages.sprsuja recoveredValue50 = recoveredValue49;
      com.spire.presentation.packages.sprsuja recoveredValue72 = new com.spire.presentation.packages.sprsuja((float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue27)).spr_u2546__uFEFF__u2014_()))) + ((((recoveredValue22 * ((double)((((com.spire.presentation.packages.sprphja)((((com.spire.presentation.packages.sprikn)(this)).spr_u06E9__u250B_()))).spr_u222B__u00AC_()))))) * (com.spire.presentation.packages.sprrgga.spr_u2023__u203B__uFEFF__u2014_((double)(recoveredValue8)))))))))), (float)(((float)(((((double)((((com.spire.presentation.packages.sprsuja)(recoveredValue27)).spr_u3181_()))) - ((((recoveredValue22 * ((double)((((com.spire.presentation.packages.sprphja)((((com.spire.presentation.packages.sprikn)(this)).spr_u06E9__u250B_()))).spr_u2525__uFEFF__u2014_()))))) * (com.spire.presentation.packages.sprrgga.spr_u2513__u2042__uFEFF__u2014_((double)(recoveredValue8)))))))))));
      com.spire.presentation.packages.sprsuja recoveredValue73 = recoveredValue72;
      ((com.spire.presentation.packages.sprhjn)(arg0)).spr_u2506__u250A_((com.spire.presentation.packages.sprsuja)(recoveredValue24), (com.spire.presentation.packages.sprsuja)(recoveredValue50), (com.spire.presentation.packages.sprsuja)(recoveredValue73), (com.spire.presentation.packages.sprsuja)(recoveredValue27));
      return;
   }
}
