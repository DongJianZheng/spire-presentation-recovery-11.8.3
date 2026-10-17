package com.spire.presentation.packages;

@sprtea
public class sprion extends sprvjn implements sprcz {
   private float spr_u2020_;
   private float spr_u2026_;
   private static final float spr_u203C_ = 45.0F;
   private sprphja spr_u201D_;
   private sprsuja spr_u2031_;

   public sprsuja spr_u3004__u2509_/* $VF was: spr〄┉ */() {
      return this.spr_u252D__u250A_/* $VF was: spr┭┊ */((float)spryxp.spr_u2594__u2523_/* $VF was: spr▔┣ */(this.spr_u00A9__u250B_/* $VF was: spr©┋ */()));
   }

   public void spr_u232B__u2509_/* $VF was: spr⌫┉ */(sprphja sprphja) {
      this.spr_u201D_ = sprphja;
   }

   public spriln[] spr_u2536__u250A_/* $VF was: spr┶┊ */() {
      float f = 45.0F;
      if (this.spr_u2533__u250B_/* $VF was: spr┳┋ */() < 0.0F) {
         f = -f;
      }

      int i;
      spriln[] aspriln1 = new spriln[i = Math.min((int)(this.spr_u2533__u250B_/* $VF was: spr┳┋ */() / f) + 1, 8)];
      boolean flag = true;
      spriln[] aspriln = aspriln1;
      float f1 = this.spr_u00A9__u250B_/* $VF was: spr©┋ */();

      int j;
      for (int k = j = 0; k < i; k = j) {
         float f2 = sprrgga.spr_u250E__u2042__uFEFF__u2014_/* $VF was: spr┎⁂﻿— */(f)
            * Math.min(Math.abs(f), Math.abs(this.spr_u00A9__u250B_/* $VF was: spr©┋ */() + this.spr_u2533__u250B_/* $VF was: spr┳┋ */() - f1));
         aspriln[j] = this.spr_u251D__u250A_/* $VF was: spr┝┊ */(f1, f2);
         j++;
         f1 += f2;
      }

      return aspriln;
   }

   public void spr_u2590__u250A_/* $VF was: spr▐┊ */(float f) {
      this.spr_u2020_ = f;
   }

   public float spr_u00A9__u250B_/* $VF was: spr©┋ */() {
      return this.spr_u2020_;
   }

   public sprsuja spr_u25A8__u21A0_/* $VF was: spr▨↠ */() {
      return this.spr_u2031_;
   }

   public void spr_u2540__u250A_/* $VF was: spr╀┊ */(sprsuja sprsuja) {
      this.spr_u2031_ = sprsuja;
   }

   @Override
   public void spr_u2591__u2509_/* $VF was: spr░┉ */(sprsmn sprsmn) {
      sprsmn.spr_u253C__u2507_/* $VF was: spr┼┇ */(this);
   }

   public sprsuja spr_u2525__u250A_/* $VF was: spr┥┊ */() {
      return this.spr_u252D__u250A_/* $VF was: spr┭┊ */((float)spryxp.spr_u2594__u2523_/* $VF was: spr▔┣ */(this.spr_u00A9__u250B_/* $VF was: spr©┋ */() + this.spr_u2533__u250B_/* $VF was: spr┳┋ */()));
   }

   public float spr_u2533__u250B_/* $VF was: spr┳┋ */() {
      return this.spr_u2026_;
   }

   @Override
   public sprvjn spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprion sprion = new sprion();
      sprion.spr_u2031_ = new sprsuja(this.spr_u2031_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), this.spr_u2031_.spr_u3181_());
      sprion.spr_u201D_ = new sprphja(this.spr_u201D_);
      sprion.spr_u2020_ = this.spr_u2020_;
      sprion.spr_u2026_ = this.spr_u2026_;
      return sprion;
   }

   public void spr_u258D__u250A_/* $VF was: spr▍┊ */(float f) {
      this.spr_u2026_ = f;
   }

   public sprphja spr_u252F__u2013_/* $VF was: spr┯– */() {
      return this.spr_u201D_;
   }

   public sprsuja spr_u250F__u232E_/* $VF was: spr┏⌮ */() {
      return new sprsuja(
         this.spr_u25A8__u21A0_/* $VF was: spr▨↠ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + this.spr_u06E9__u250B_/* $VF was: spr۩┋ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
         this.spr_u25A8__u21A0_/* $VF was: spr▨↠ */().spr_u3181_() + this.spr_u06E9__u250B_/* $VF was: spr۩┋ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
      );
   }

   @Override
   public sprvjn spr_u2547__u2509_/* $VF was: spr╇┉ */() {
      return this.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
   }

   public sprphja spr_u06E9__u250B_/* $VF was: spr۩┋ */() {
      return new sprphja(
         this.spr_u252F__u2013_/* $VF was: spr┯– */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0F, this.spr_u252F__u2013_/* $VF was: spr┯– */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2.0F
      );
   }

   private sprsuja spr_u252D__u250A_(float arg0) {
      float var2 = this.spr_u2578__u250A_(arg0);
      return new sprsuja(this.spr_u250F__u232E_().spr_u2546__uFEFF__u2014_() + this.spr_u06E9__u250B_().spr_u222B__u00AC_() * (float)Math.cos((double)var2), this.spr_u250F__u232E_().spr_u3181_() - this.spr_u06E9__u250B_().spr_u2525__uFEFF__u2014_() * (float)Math.sin((double)var2));
   }

   private float spr_u2578__u250A_(float arg0) {
      com.spire.presentation.packages.sprphja recoveredValue0 = ((com.spire.presentation.packages.sprion)(this)).spr_u06E9__u250B_();
      float recoveredValue1 = ((com.spire.presentation.packages.sprphja)(recoveredValue0)).spr_u2525__uFEFF__u2014_();
      float recoveredValue2 = (1.0F / recoveredValue1);
      double recoveredValue3 = (double)(recoveredValue2);
      double recoveredValue4 = (double)(arg0);
      double recoveredValue5 = java.lang.Math.sin((double)(recoveredValue4));
      double recoveredValue6 = (recoveredValue3 * recoveredValue5);
      com.spire.presentation.packages.sprphja recoveredValue7 = ((com.spire.presentation.packages.sprion)(this)).spr_u06E9__u250B_();
      float recoveredValue8 = ((com.spire.presentation.packages.sprphja)(recoveredValue7)).spr_u222B__u00AC_();
      float recoveredValue9 = (1.0F / recoveredValue8);
      double recoveredValue10 = (double)(recoveredValue9);
      double recoveredValue11 = (double)(arg0);
      double recoveredValue12 = java.lang.Math.cos((double)(recoveredValue11));
      double recoveredValue13 = (recoveredValue10 * recoveredValue12);
      double recoveredValue14 = java.lang.Math.atan2((double)(recoveredValue6), (double)(recoveredValue13));
      float recoveredValue15 = (float)(recoveredValue14);
      return (float)(recoveredValue15);
   }

   private com.spire.presentation.packages.spriln spr_u251D__u250A_(float arg0, float arg1) {
      float recoveredValue0 = (arg0 + arg1);
      double recoveredValue1 = (double)(recoveredValue0);
      double recoveredValue2 = com.spire.presentation.packages.spryxp.spr_u2594__u2523_((double)(recoveredValue1));
      float recoveredValue3 = (float)(recoveredValue2);
      float recoveredValue4 = recoveredValue3;
      double recoveredValue5 = (double)(arg0);
      double recoveredValue6 = com.spire.presentation.packages.spryxp.spr_u2594__u2523_((double)(recoveredValue5));
      float recoveredValue7 = (float)(recoveredValue6);
      float recoveredValue8 = recoveredValue7;
      float recoveredValue9 = this.spr_u2578__u250A_((float)(recoveredValue8));
      float recoveredValue10 = recoveredValue9;
      float recoveredValue11 = this.spr_u2578__u250A_((float)(recoveredValue4));
      float recoveredValue12 = recoveredValue11;
      float recoveredValue13 = (recoveredValue11 - recoveredValue10);
      float recoveredValue14 = recoveredValue13;
      float recoveredValue15 = (recoveredValue13 / 2.0F);
      float recoveredValue16 = recoveredValue15;
      double recoveredValue17 = (double)(recoveredValue14);
      double recoveredValue18 = java.lang.Math.sin((double)(recoveredValue17));
      double recoveredValue19 = (double)(recoveredValue16);
      double recoveredValue20 = java.lang.Math.tan((double)(recoveredValue19));
      double recoveredValue21 = java.lang.Math.pow((double)(recoveredValue20), (double)(2.0D));
      double recoveredValue22 = (3.0D * recoveredValue21);
      double recoveredValue23 = (4.0D + recoveredValue22);
      double recoveredValue24 = java.lang.Math.sqrt((double)(recoveredValue23));
      double recoveredValue25 = (recoveredValue24 - 1.0D);
      double recoveredValue26 = (recoveredValue18 * recoveredValue25);
      double recoveredValue27 = (recoveredValue26 / 3.0D);
      float recoveredValue28 = (float)(recoveredValue27);
      float recoveredValue29 = recoveredValue28;
      com.spire.presentation.packages.spriln recoveredValue31 = new com.spire.presentation.packages.spriln();
      com.spire.presentation.packages.spriln recoveredValue32 = recoveredValue31;
      com.spire.presentation.packages.sprsuja recoveredValue33 = this.spr_u252D__u250A_((float)(recoveredValue8));
      ((com.spire.presentation.packages.spriln)(recoveredValue32)).spr_u250C__u2509_((com.spire.presentation.packages.sprsuja)(recoveredValue33));
      com.spire.presentation.packages.sprsuja recoveredValue34 = this.spr_u252D__u250A_((float)(recoveredValue4));
      ((com.spire.presentation.packages.spriln)(recoveredValue32)).spr_u21C7__u250A_((com.spire.presentation.packages.sprsuja)(recoveredValue34));
      com.spire.presentation.packages.sprsuja recoveredValue56 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.spriln)(recoveredValue32)).spr_u3004__u2509_()))).spr_u2546__uFEFF__u2014_()) - ((((recoveredValue29 * (((com.spire.presentation.packages.sprphja)((((com.spire.presentation.packages.sprion)(this)).spr_u06E9__u250B_()))).spr_u222B__u00AC_()))) * ((float)((java.lang.Math.sin((double)(((double)(recoveredValue10)))))))))))), (float)((((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.spriln)(recoveredValue32)).spr_u3004__u2509_()))).spr_u3181_()) - ((((recoveredValue29 * (((com.spire.presentation.packages.sprphja)((((com.spire.presentation.packages.sprion)(this)).spr_u06E9__u250B_()))).spr_u2525__uFEFF__u2014_()))) * ((float)((java.lang.Math.cos((double)(((double)(recoveredValue10)))))))))))));
      ((com.spire.presentation.packages.spriln)(recoveredValue31)).spr_u2551__u250A_((com.spire.presentation.packages.sprsuja)(recoveredValue56));
      com.spire.presentation.packages.sprsuja recoveredValue78 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.spriln)(recoveredValue32)).spr_u2525__u250A_()))).spr_u2546__uFEFF__u2014_()) + ((((recoveredValue29 * (((com.spire.presentation.packages.sprphja)((((com.spire.presentation.packages.sprion)(this)).spr_u06E9__u250B_()))).spr_u222B__u00AC_()))) * ((float)((java.lang.Math.sin((double)(((double)(recoveredValue12)))))))))))), (float)((((((com.spire.presentation.packages.sprsuja)((((com.spire.presentation.packages.spriln)(recoveredValue32)).spr_u2525__u250A_()))).spr_u3181_()) + ((((recoveredValue29 * (((com.spire.presentation.packages.sprphja)((((com.spire.presentation.packages.sprion)(this)).spr_u06E9__u250B_()))).spr_u2525__uFEFF__u2014_()))) * ((float)((java.lang.Math.cos((double)(((double)(recoveredValue12)))))))))))));
      ((com.spire.presentation.packages.spriln)(recoveredValue32)).spr_u2529__u250B_((com.spire.presentation.packages.sprsuja)(recoveredValue78));
      return (com.spire.presentation.packages.spriln)(recoveredValue31);
   }
}
