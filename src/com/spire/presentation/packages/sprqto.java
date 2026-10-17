package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprqto implements sprht {
   private spruq spr_u2026_;
   private sprcx spr_u203C_;
   private sprwvn spr_u201D_;
   private sprwvn spr_u2031_ = new sprwvn();

   @Override
   public void spr_u258D__u00AC_/* $VF was: spr▍¬ */(spryr spryr) {
      int i;
      for (int j = i = 0; j < this.spr_u2031_.size(); j = i) {
         sprpq sprpq = (sprpq)this.spr_u2031_.get(i);
         double d0 = this.spr_u201C__u2516_/* $VF was: spr“┖ */(i);
         spryr.spr_u3181__u00AC_/* $VF was: sprㆁ¬ */(
            sprpq,
            this.spr_u2535__u00A9_/* $VF was: spr┵© */().spr_u2553__u00AC_/* $VF was: spr╓¬ */().spr_u2542__u00AC_/* $VF was: spr╂¬ */(),
            d0,
            this.spr_u2535__u00A9_/* $VF was: spr┵© */().spr_u2553__u00AC_/* $VF was: spr╓¬ */().spr_u2534__u00A9_/* $VF was: spr┴© */(),
            this.spr_u215F__u2515_/* $VF was: spr⅟┕ */(i++)
         );
      }
   }

   @Override
   public sprvjn spr_u215C__u00AC_/* $VF was: spr⅜¬ */() {
      sprmrn sprmrn = new sprmrn();
      Iterator iterator = this.spr_u2031_.iterator();

      while (iterator.hasNext()) {
         sprpq sprpq;
         if ((sprpq = (sprpq)iterator.next()).spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
            sprmrn.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprpq.spr_u215C__u00AC_/* $VF was: spr⅜¬ */());
         }
      }

      return sprmrn;
   }

   @Override
   public void spr_u2516__u00A9_/* $VF was: spr┖© */(double d0) {
      this.spr_u201D_ = new sprfvo(this.spr_u203C_).spr_u201D__u2516_/* $VF was: spr”┖ */(this.spr_u2535__u00A9_/* $VF was: spr┵© */());
      sprmx sprmx = this.spr_u203C_.spr_u2541__u00AC_/* $VF was: spr╁¬ */();
      spraap spraap = new spraap(this.spr_u2535__u00A9_/* $VF was: spr┵© */().spr_u2553__u00AC_/* $VF was: spr╓¬ */(), d0);
      this.spr_u2031_ = sprmx.spr_u00A9__u00A9_/* $VF was: spr©© */(this.spr_u201D_, spraap);
   }

   public sprqto(spruq spruq, sprcx sprcx) {
      this.spr_u2026_ = spruq;
      this.spr_u203C_ = sprcx;
   }

   public sprwvn spr_u257C__u2519_/* $VF was: spr╼┙ */() {
      return this.spr_u2031_;
   }

   @Override
   public spruq spr_u2535__u00A9_/* $VF was: spr┵© */() {
      return this.spr_u2026_;
   }

   public sprwvn spr_u25D0__u2519_/* $VF was: spr◐┙ */() {
      return this.spr_u201D_;
   }

   private int spr_u215F__u2515_(int arg0) {
      com.spire.presentation.packages.sprwvn recoveredValue0 = this.spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprwvn)(recoveredValue0)).size();
      int recoveredValue2 = (recoveredValue1 - 1);
      if (arg0 != recoveredValue2) {
         com.spire.presentation.packages.spruq recoveredValue3 = ((com.spire.presentation.packages.sprqto)(this)).spr_u2535__u00A9_();
         com.spire.presentation.packages.sprfw recoveredValue4 = ((com.spire.presentation.packages.spruq)(recoveredValue3)).spr_u2553__u00AC_();
         int recoveredValue5 = ((com.spire.presentation.packages.sprfw)(recoveredValue4)).spr_u2526__u00AC_();
         return (int)(recoveredValue5);
      } else {
         com.spire.presentation.packages.spruq recoveredValue6 = ((com.spire.presentation.packages.sprqto)(this)).spr_u2535__u00A9_();
         com.spire.presentation.packages.sprfw recoveredValue7 = ((com.spire.presentation.packages.spruq)(recoveredValue6)).spr_u2553__u00AC_();
         int recoveredValue8 = ((com.spire.presentation.packages.sprfw)(recoveredValue7)).spr_u2526__u00AC_();
         if (recoveredValue8 != 3) {
            com.spire.presentation.packages.spruq recoveredValue9 = ((com.spire.presentation.packages.sprqto)(this)).spr_u2535__u00A9_();
            com.spire.presentation.packages.sprfw recoveredValue10 = ((com.spire.presentation.packages.spruq)(recoveredValue9)).spr_u2553__u00AC_();
            int recoveredValue11 = ((com.spire.presentation.packages.sprfw)(recoveredValue10)).spr_u2526__u00AC_();
            return (int)(recoveredValue11);
         } else {
            return (int)(0);
         }
      }
   }

   private double spr_u201C__u2516_(int arg0) {
      if (arg0 == 0) {
         com.spire.presentation.packages.spruq recoveredValue0 = ((com.spire.presentation.packages.sprqto)(this)).spr_u2535__u00A9_();
         com.spire.presentation.packages.sprfw recoveredValue1 = ((com.spire.presentation.packages.spruq)(recoveredValue0)).spr_u2553__u00AC_();
         double recoveredValue2 = ((com.spire.presentation.packages.sprfw)(recoveredValue1)).spr_u2507__u00A9_();
         int recoveredValue3 = (recoveredValue2 > 0.0D ? 1 : recoveredValue2 == 0.0D ? 0 : -1);
         if (recoveredValue3 < 0) {
            return (double)(0.0D);
         } else {
            com.spire.presentation.packages.spruq recoveredValue4 = ((com.spire.presentation.packages.sprqto)(this)).spr_u2535__u00A9_();
            com.spire.presentation.packages.sprfw recoveredValue5 = ((com.spire.presentation.packages.spruq)(recoveredValue4)).spr_u2553__u00AC_();
            double recoveredValue6 = ((com.spire.presentation.packages.sprfw)(recoveredValue5)).spr_u21AE__u00A9_();
            com.spire.presentation.packages.spruq recoveredValue7 = ((com.spire.presentation.packages.sprqto)(this)).spr_u2535__u00A9_();
            com.spire.presentation.packages.sprfw recoveredValue8 = ((com.spire.presentation.packages.spruq)(recoveredValue7)).spr_u2553__u00AC_();
            double recoveredValue9 = ((com.spire.presentation.packages.sprfw)(recoveredValue8)).spr_u2507__u00A9_();
            double recoveredValue10 = (recoveredValue6 + recoveredValue9);
            return (double)(recoveredValue10);
         }
      } else {
         com.spire.presentation.packages.spruq recoveredValue11 = ((com.spire.presentation.packages.sprqto)(this)).spr_u2535__u00A9_();
         com.spire.presentation.packages.sprfw recoveredValue12 = ((com.spire.presentation.packages.spruq)(recoveredValue11)).spr_u2553__u00AC_();
         double recoveredValue13 = ((com.spire.presentation.packages.sprfw)(recoveredValue12)).spr_u21AE__u00A9_();
         return (double)(recoveredValue13);
      }
   }
}
