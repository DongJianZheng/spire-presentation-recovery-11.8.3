package com.spire.presentation.packages;

public final class sprczr extends sprztr {
   private sprftr spr_u2018_;
   private double spr_u2020_;
   private String spr_u2026_;
   private spriyr spr_u203C_;
   private double spr_u201D_;
   private sprgga spr_u2031_;

   public spriyr spr_u25A5__u251F_/* $VF was: spr▥┟ */() {
      return this.spr_u203C_;
   }

   @Override
   public sprdxr spr_u215A__u2543_/* $VF was: spr⅚╃ */() {
      return new sprdxr(this.spr_u201D_, this.spr_u2020_);
   }

   public String spr_u2523__u00AC_/* $VF was: spr┣¬ */() {
      return this.spr_u2026_;
   }

   public char spr_u215A__u2544_() {
      java.lang.String recoveredValue0 = this.spr_u2026_;
      java.lang.String recoveredValue1 = this.spr_u2026_;
      int recoveredValue2 = ((java.lang.String)(recoveredValue1)).length();
      int recoveredValue3 = (recoveredValue2 - 1);
      char recoveredValue4 = ((java.lang.String)(recoveredValue0)).charAt((int)(recoveredValue3));
      char recoveredValue5 = recoveredValue4;
      java.lang.String recoveredValue6 = this.spr_u2026_;
      int recoveredValue7 = ((java.lang.String)(recoveredValue6)).length();
      if (recoveredValue7 <= 1) {
         com.spire.presentation.packages.spruas recoveredValue11 = new com.spire.presentation.packages.spruas((char)(recoveredValue5), (com.spire.presentation.packages.spriyr)((((com.spire.presentation.packages.sprczr)(this)).spr_u25A5__u251F_())), (com.spire.presentation.packages.sprgga)((this.spr_u2031_)));
         com.spire.presentation.packages.spruas recoveredValue12 = recoveredValue11;
         com.spire.presentation.packages.sprdxr recoveredValue13 = ((com.spire.presentation.packages.spruas)(recoveredValue11)).spr_u215A__u2543_();
         double recoveredValue14 = ((com.spire.presentation.packages.sprdxr)(recoveredValue13)).spr_u2018__u2544_();
         double recoveredValue15 = recoveredValue14;
         double recoveredValue16 = this.spr_u201D_;
         double recoveredValue17 = (recoveredValue16 - recoveredValue15);
         this.spr_u201D_ = recoveredValue17;
         java.lang.String recoveredValue18 = this.spr_u2026_;
         java.lang.String recoveredValue19 = this.spr_u2026_;
         int recoveredValue20 = ((java.lang.String)(recoveredValue19)).length();
         int recoveredValue21 = (recoveredValue20 - 1);
         int recoveredValue22 = (0 + recoveredValue21);
         java.lang.String recoveredValue23 = ((java.lang.String)(recoveredValue18)).substring((int)(0), (int)(recoveredValue22));
         this.spr_u2026_ = recoveredValue23;
         return (char)(recoveredValue5);
      } else {
         java.lang.String recoveredValue24 = this.spr_u2026_;
         java.lang.String recoveredValue25 = this.spr_u2026_;
         int recoveredValue26 = ((java.lang.String)(recoveredValue25)).length();
         int recoveredValue27 = (recoveredValue26 - 2);
         char recoveredValue28 = ((java.lang.String)(recoveredValue24)).charAt((int)(recoveredValue27));
         char recoveredValue29 = recoveredValue28;
         double recoveredValue30 = this.spr_u222C__u2545_((char)(recoveredValue28), (char)(recoveredValue5));
         double recoveredValue31 = recoveredValue30;
         double recoveredValue32 = this.spr_u201D_;
         double recoveredValue33 = (recoveredValue32 - recoveredValue31);
         this.spr_u201D_ = recoveredValue33;
         com.spire.presentation.packages.spruas recoveredValue37 = new com.spire.presentation.packages.spruas((char)(recoveredValue5), (com.spire.presentation.packages.spriyr)((((com.spire.presentation.packages.sprczr)(this)).spr_u25A5__u251F_())), (com.spire.presentation.packages.sprgga)((this.spr_u2031_)));
         com.spire.presentation.packages.spruas recoveredValue38 = recoveredValue37;
         com.spire.presentation.packages.sprdxr recoveredValue39 = ((com.spire.presentation.packages.spruas)(recoveredValue37)).spr_u215A__u2543_();
         double recoveredValue40 = ((com.spire.presentation.packages.sprdxr)(recoveredValue39)).spr_u2018__u2544_();
         double recoveredValue41 = recoveredValue40;
         double recoveredValue42 = this.spr_u201D_;
         double recoveredValue43 = (recoveredValue42 - recoveredValue41);
         this.spr_u201D_ = recoveredValue43;
         java.lang.String recoveredValue44 = this.spr_u2026_;
         java.lang.String recoveredValue45 = this.spr_u2026_;
         int recoveredValue46 = ((java.lang.String)(recoveredValue45)).length();
         int recoveredValue47 = (recoveredValue46 - 1);
         int recoveredValue48 = (0 + recoveredValue47);
         java.lang.String recoveredValue49 = ((java.lang.String)(recoveredValue44)).substring((int)(0), (int)(recoveredValue48));
         this.spr_u2026_ = recoveredValue49;
         return (char)(recoveredValue5);
      }
   }

   public void spr_u2535__u2013_/* $VF was: spr┵– */() {
      double d0 = 0.0;

      int a;
      for (int k = a = 0; k < this.spr_u2026_.length(); k = a) {
         int j = this.spr_u2026_.charAt(a);
         if (a > 0) {
            double d1 = this.spr_u222C__u2545_/* $VF was: spr∬╅ */(this.spr_u2026_.charAt(a - 1), (char)j);
            d0 += d1;
         }

         spruas ax = new spruas((char)j, this.spr_u25A5__u251F_/* $VF was: spr▥┟ */(), this.spr_u2031_);
         ax.spr_u2556__u2544_/* $VF was: spr╖╄ */(new spryxr(d0, 0.0));
         this.spr_u2525__u2544_/* $VF was: spr┥╄ */(ax);
         sprdxr sprdxr = ax.spr_u215A__u2543_/* $VF was: spr⅚╃ */();
         a++;
         d0 += sprdxr.spr_u2018__u2544_/* $VF was: spr‘╄ */();
      }
   }

   public sprczr(spriyr spriyr, sprdxr sprdxr) throws Exception {
      this.spr_u203C_ = spriyr.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
      this.spr_u25A7__u2544_/* $VF was: spr▧╄ */();
      this.spr_u251A__u2545_/* $VF was: spr┚╅ */();
      this.spr_u201D_ = 0.0;
      this.spr_u2020_ = (
            this.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u3004__u2013_/* $VF was: spr〄– */()
               - this.spr_u2031_.spr_u246B__u00AE_/* $VF was: spr⑫® */().spr_u2591__u00AE_/* $VF was: spr░® */(this.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u3004__u2013_/* $VF was: spr〄– */())
         )
         * spr_u2013__u2545_/* $VF was: spr–╅ */();
      this.spr_u2026_ = "";
   }

   public void spr_u258D__u2544_/* $VF was: spr▍╄ */(char i) {
      if (this.spr_u2026_.length() > 0) {
         double a = this.spr_u222C__u2545_/* $VF was: spr∬╅ */(this.spr_u2026_.charAt(this.spr_u2026_.length() - 1), (char)i);
         this.spr_u201D_ += a;
      }

      double d1 = new spruas((char)i, this.spr_u25A5__u251F_/* $VF was: spr▥┟ */(), this.spr_u2031_).spr_u215A__u2543_/* $VF was: spr⅚╃ */().spr_u2018__u2544_/* $VF was: spr‘╄ */();
      this.spr_u201D_ = this.spr_u201D_ + (d1 + this.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u215B__u00AC_/* $VF was: spr⅛¬ */());
      this.spr_u2026_ = this.spr_u2026_ + i;
   }

   private double spr_u222C__u2545_(char ch1, char ch2) {
      sprver a = this.spr_u2031_.spr_u2122__u00AE_().spr_u2243__u00AE_((char)ch1);
      sprver a__local83_14 = this.spr_u2031_.spr_u2122__u00AE_().spr_u2243__u00AE_((char)ch2);
      return this.spr_u2031_.spr_u246B__u00AE_().spr_u2529__u00AE_(a__local83_14, a__local83_14) * this.spr_u25A5__u251F_().spr_u3004__u2013_() / (double)this.spr_u2031_.spr_u246B__u00AE_().spr_u2158__u00AE_() * spr_u2013__u2545_();
   }

   private void spr_u25A7__u2544_() {
      com.spire.presentation.packages.spriyr recoveredValue0 = ((com.spire.presentation.packages.sprczr)(this)).spr_u25A5__u251F_();
      com.spire.presentation.packages.sprftr recoveredValue1 = ((com.spire.presentation.packages.spriyr)(recoveredValue0)).spr_u2529__u2543_();
      this.spr_u2018_ = recoveredValue1;
      return;
   }

   private void spr_u251A__u2545_() throws java.lang.Exception {
      com.spire.presentation.packages.sprqyr recoveredValue0 = com.spire.presentation.packages.sprqyr.spr_u232C__u2527_();
      com.spire.presentation.packages.sprftr recoveredValue1 = this.spr_u2018_;
      java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprftr)(recoveredValue1)).spr_uFEFF__u2014__u2544_();
      com.spire.presentation.packages.spriyr recoveredValue3 = ((com.spire.presentation.packages.sprczr)(this)).spr_u25A5__u251F_();
      boolean recoveredValue4 = ((com.spire.presentation.packages.spriyr)(recoveredValue3)).spr_u322B__u20E1__u2511_();
      com.spire.presentation.packages.spriyr recoveredValue5 = ((com.spire.presentation.packages.sprczr)(this)).spr_u25A5__u251F_();
      boolean recoveredValue6 = ((com.spire.presentation.packages.spriyr)(recoveredValue5)).spr_u2030__u2543_();
      com.spire.presentation.packages.sprgga recoveredValue7 = ((com.spire.presentation.packages.sprqyr)(recoveredValue0)).spr_u2506__u2543_((java.lang.String)(recoveredValue2), (boolean)(recoveredValue4), (boolean)(recoveredValue6));
      this.spr_u2031_ = recoveredValue7;
      return;
   }
}
