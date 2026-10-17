package com.spire.presentation.packages;

public final class spruas extends sprzbs {
   private char spr_u2026_;
   private sprgga spr_u203C_;
   private float spr_u201D_;
   private spriyr spr_u2031_;

   public sprgos spr_u2535__u2013_/* $VF was: spr┵– */() throws Exception {
      sprgos sprgos = new sprgos();

      try {
         if (sprmbka.spr_u215B__u2446__uFEFF__u2014_/* $VF was: spr⅛⑆﻿— */(this.spr_u2026_)) {
            return sprgos;
         }

         sprvzr sprvzr = new sprvzr(sprgos);
         sprsfa sprsfa = new sprpmq(sprvzr);
         double d0 = this.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u3004__u2013_/* $VF was: spr〄– */();
         double[] adouble = new double[6];
         boolean flag = true;
         adouble[0] = d0;
         adouble[1] = 0.0;
         adouble[2] = 0.0;
         adouble[3] = -d0;
         adouble[4] = 0.0;
         adouble[5] = 0.0;
         sprovq sprovq = new sprovq(adouble);
         sprsfa.spr_u2157__u00AE_/* $VF was: spr⅗® */(this.spr_u203C_, this.spr_u203C_.spr_u2122__u00AE_/* $VF was: spr™® */().spr_u2243__u00AE_/* $VF was: spr≃® */(this.spr_u2026_), sprovq);
         float a = (float)spr_u2013__u2545_/* $VF was: spr–╅ */();
         sprgos.spr_u2018__u2547_/* $VF was: spr‘╇ */();
         sprgos.spr_u2514__u2546_/* $VF was: spr└╆ */(a * 4.0F, a * 4.0F, false);
         sprgos.spr_u201D__u2546_/* $VF was: spr”╆ */();
         sprgos.spr_u2326__u2546_/* $VF was: spr⌦╆ */();
         sprgos.spr_u2514__u2546_/* $VF was: spr└╆ */(0.25, 0.25, false);
         sprgos.spr_u222F__u2546_/* $VF was: spr∯╆ */(this.spr_u25A8__u21A0_/* $VF was: spr▨↠ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), this.spr_u25A8__u21A0_/* $VF was: spr▨↠ */().spr_u3181_(), false);
         sprgos.spr_u201D__u2546_/* $VF was: spr”╆ */();
         return sprgos;
      } catch (Exception exception) {
         sprgos.spr_u215D__u2122_/* $VF was: spr⅝™ */();
         throw exception;
      }
   }

   public spruas(char i, spriyr spriyr, sprgga sprgga) {
      this.spr_u2026_ = (char)i;
      this.spr_u201D_ = 0.001F;
      this.spr_u2031_ = spriyr;
      this.spr_u203C_ = sprgga;
   }

   @Override
   public sprdxr spr_u215A__u2543_/* $VF was: spr⅚╃ */() {
      sprver a = this.spr_u203C_.spr_u2122__u00AE_/* $VF was: spr™® */().spr_u2243__u00AE_/* $VF was: spr≃® */(this.spr_u2026_);
      double ax = (
            this.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u3004__u2013_/* $VF was: spr〄– */()
               - this.spr_u203C_.spr_u246B__u00AE_/* $VF was: spr⑫® */().spr_u2591__u00AE_/* $VF was: spr░® */(this.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u3004__u2013_/* $VF was: spr〄– */())
         )
         * spr_u2013__u2545_/* $VF was: spr–╅ */();
      double d1 = this.spr_u203C_.spr_u246B__u00AE_/* $VF was: spr⑫® */().spr_u2446__u00AE_/* $VF was: spr⑆® */(a)
         * this.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u3004__u2013_/* $VF was: spr〄– */()
         / this.spr_u203C_.spr_u246B__u00AE_/* $VF was: spr⑫® */().spr_u2158__u00AE_/* $VF was: spr⅘® */()
         * spr_u2013__u2545_/* $VF was: spr–╅ */();
      return new sprdxr(d1, ax);
   }

   public spriyr spr_u25A5__u251F_/* $VF was: spr▥┟ */() {
      return this.spr_u2031_;
   }
}
