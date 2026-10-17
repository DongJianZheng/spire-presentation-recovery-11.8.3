package com.spire.presentation.packages;

public abstract class sprmas extends sprzbs {
   private sprgga spr_u2026_;
   private float spr_u203C_;
   private sprftr spr_u201D_;
   private spriyr spr_u2031_;

   public abstract sprgos spr_u2535__u2013_/* $VF was: spr┵– */();

   public sprmas(spriyr spriyr) throws Exception {
      this.spr_u2031_ = spriyr;
      this.spr_u203C_ = 0.01F;
      this.spr_u25A7__u2544_/* $VF was: spr▧╄ */();
      this.spr_u251A__u2545_/* $VF was: spr┚╅ */();
   }

   public float spr_u257E__u00AC_/* $VF was: spr╾¬ */() {
      return this.spr_u203C_;
   }

   public sprftr spr_u224B__u2018_/* $VF was: spr≋‘ */() {
      return this.spr_u201D_;
   }

   public void spr_u322F__u20E0__u2544_/* $VF was: spr㈯⃠╄ */(float f) {
      this.spr_u203C_ = f;
   }

   public sprgga spr_u250B__u00AC_/* $VF was: spr┋¬ */() {
      return this.spr_u2026_;
   }

   public spriyr spr_u25A5__u251F_/* $VF was: spr▥┟ */() {
      return this.spr_u2031_;
   }

   private void spr_u251A__u2545_() throws java.lang.Exception {
      com.spire.presentation.packages.sprqyr recoveredValue0 = com.spire.presentation.packages.sprqyr.spr_u232C__u2527_();
      com.spire.presentation.packages.sprftr recoveredValue1 = this.spr_u201D_;
      java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprftr)(recoveredValue1)).spr_uFEFF__u2014__u2544_();
      com.spire.presentation.packages.spriyr recoveredValue3 = ((com.spire.presentation.packages.sprmas)(this)).spr_u25A5__u251F_();
      boolean recoveredValue4 = ((com.spire.presentation.packages.spriyr)(recoveredValue3)).spr_u322B__u20E1__u2511_();
      com.spire.presentation.packages.spriyr recoveredValue5 = ((com.spire.presentation.packages.sprmas)(this)).spr_u25A5__u251F_();
      boolean recoveredValue6 = ((com.spire.presentation.packages.spriyr)(recoveredValue5)).spr_u2030__u2543_();
      com.spire.presentation.packages.sprgga recoveredValue7 = ((com.spire.presentation.packages.sprqyr)(recoveredValue0)).spr_u2506__u2543_((java.lang.String)(recoveredValue2), (boolean)(recoveredValue4), (boolean)(recoveredValue6));
      this.spr_u2026_ = recoveredValue7;
      return;
   }

   private void spr_u25A7__u2544_() {
      com.spire.presentation.packages.spriyr recoveredValue0 = ((com.spire.presentation.packages.sprmas)(this)).spr_u25A5__u251F_();
      com.spire.presentation.packages.sprftr recoveredValue1 = ((com.spire.presentation.packages.spriyr)(recoveredValue0)).spr_u2529__u2543_();
      this.spr_u201D_ = recoveredValue1;
      return;
   }
}
