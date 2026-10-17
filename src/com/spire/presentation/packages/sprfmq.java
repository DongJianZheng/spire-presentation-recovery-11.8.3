package com.spire.presentation.packages;

public abstract class sprfmq implements spryaa {
   private boolean spr_u00B6_;
   private double spr_u201C_;
   private sprovq spr_u2018_;
   private sprtar spr_u2020_;
   public spralq spr_u2026_ = new spralq();
   public sprlkq spr_u203C_ = new sprlkq();
   private long spr_u201D_;
   private double spr_u2031_;

   @Override
   public double spr_u2446__u00AE_/* $VF was: spr⑆® */(sprver sprver) {
      return this.spr_u2026_.containsKey(sprver) ? ((sprqsq)this.spr_u2026_.get(sprver)).spr_u201D_ : 0.0;
   }

   @Override
   public double spr_u25A9__u00AE_/* $VF was: spr▩® */() {
      return 0.0;
   }

   @Override
   public boolean spr_u251E__u00AE_/* $VF was: spr┞® */() {
      return this.spr_u00B6_;
   }

   public void spr_u2326__u252E_/* $VF was: spr⌦┮ */(sprtar sprtar) {
      this.spr_u2020_ = sprtar;
   }

   @Override
   public double spr_u2525__u00AE_/* $VF was: spr┥® */(double d0) {
      return this.spr_u258F__u00AE_/* $VF was: spr▏® */() / (this.spr_u2158__u00AE_/* $VF was: spr⅘® */() & 4294967295L) * d0;
   }

   @Override
   public double spr_u2526__u00AE_/* $VF was: spr┦® */() {
      return this.spr_u2031_;
   }

      public double spr_u2529__u00AE_(com.spire.presentation.packages.sprver arg0, com.spire.presentation.packages.sprver arg1) {
      com.spire.presentation.packages.sprlkq recoveredValue0 = ((com.spire.presentation.packages.sprfmq)(this)).spr_u203C_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprfmq)(this)).spr_u2506__u252E_((com.spire.presentation.packages.sprver)(arg0));
      com.spire.presentation.packages.spralq recoveredValue2 = ((com.spire.presentation.packages.sprlkq)(recoveredValue0)).spr_u2534_((int)(recoveredValue1));
      com.spire.presentation.packages.spralq recoveredValue3 = recoveredValue2;
      if (recoveredValue2 == null) {
         return (double)(0.0D);
      } else {
         int recoveredValue4 = ((com.spire.presentation.packages.sprfmq)(this)).spr_u2506__u252E_((com.spire.presentation.packages.sprver)(arg1));
         int recoveredValue5 = recoveredValue4;
         java.lang.Integer recoveredValue6 = java.lang.Integer.valueOf((int)(recoveredValue4));
         boolean recoveredValue7 = ((com.spire.presentation.packages.spralq)(recoveredValue3)).containsKey((java.lang.Object)(recoveredValue6));
         if (!((recoveredValue7 ? 1 : 0) == 0)) {
            java.lang.Integer recoveredValue8 = java.lang.Integer.valueOf((int)(recoveredValue5));
            java.lang.Object recoveredValue9 = ((com.spire.presentation.packages.spralq)(recoveredValue3)).get((java.lang.Object)(recoveredValue8));
            com.spire.presentation.packages.sprtnq recoveredValue10 = (com.spire.presentation.packages.sprtnq)((java.lang.Object)(recoveredValue9));
            double recoveredValue11 = ((com.spire.presentation.packages.sprtnq)(recoveredValue10)).spr_u2031_;
            return (double)(recoveredValue11);
         }
         return (double)(0.0D);
      }
   }


   @Override
   public sprtar spr_u215D__u00A9_/* $VF was: spr⅝© */(sprver sprver) {
      sprtar sprtar = null;
      if (this.spr_u2026_.containsKey(sprver)) {
         sprtar = ((sprqsq)this.spr_u2026_.get(sprver)).spr_u2031_;
      }

      if (sprtar == null) {
         sprtar = this.spr_u2476__u00AE_/* $VF was: spr⑶® */();
      }

      return sprtar;
   }

   @Override
   public double spr_u258F__u00AE_/* $VF was: spr▏® */() {
      return this.spr_u25A9__u00AE_/* $VF was: spr▩® */();
   }

   public abstract int spr_u2506__u252E_/* $VF was: spr┆┮ */(sprver sprver);

   public void spr_u253B__u252E_/* $VF was: spr┻┮ */(sprver sprver, double d0, sprtar sprtar) {
      sprqsq a = new sprqsq();
      a.spr_u201D_ = d0;
      a.spr_u2031_ = sprtar;
      this.spr_u2026_.put(sprver, a);
   }

   @Override
   public double spr_u25CD__u00AE_/* $VF was: spr◍® */(double d0) {
      return this.spr_u2247__u00AE_/* $VF was: spr≇® */() / (this.spr_u2158__u00AE_/* $VF was: spr⅘® */() & 4294967295L) * d0;
   }

   @Override
   public sprovq spr_u222E__u00AE_/* $VF was: spr∮® */() {
      return this.spr_u2018_;
   }

   @Override
   public long spr_u2158__u00AE_/* $VF was: spr⅘® */() {
      return this.spr_u201D_;
   }

   @Override
   public double spr_u2591__u00AE_/* $VF was: spr░® */(double d0) {
      return this.spr_u2526__u00AE_/* $VF was: spr┦® */() / (this.spr_u2158__u00AE_/* $VF was: spr⅘® */() & 4294967295L) * d0;
   }

   @Override
   public sprtar spr_u2476__u00AE_/* $VF was: spr⑶® */() {
      return this.spr_u2020_;
   }

   @Override
   public double spr_u257E__u00AE_/* $VF was: spr╾® */(double d0) {
      return this.spr_u215E__u00A9_/* $VF was: spr⅞© */() / (this.spr_u2158__u00AE_/* $VF was: spr⅘® */() & 4294967295L) * d0;
   }

   @Override
   public void spr_u2521__u00AE_/* $VF was: spr┡® */(double d0) {
      this.spr_u2031_ = d0;
   }

   @Override
   public double spr_u2247__u00AE_/* $VF was: spr≇® */() {
      return this.spr_u201C_;
   }

   @Override
   public void spr_u2154__u00A9_/* $VF was: spr⅔© */(long i) {
      this.spr_u201D_ = i;
   }

   @Override
   public double spr_u232D__u00AE_/* $VF was: spr⌭® */(double d0) {
      return this.spr_u2154__u00AE_/* $VF was: spr⅔® */() / (this.spr_u2158__u00AE_/* $VF was: spr⅘® */() & 4294967295L) * d0;
   }

   public void spr_u251F__u252E_/* $VF was: spr┟┮ */(sprovq sprovq) {
      this.spr_u2018_ = sprovq;
   }

      public void spr_u2584__u252E_(com.spire.presentation.packages.sprver arg0, com.spire.presentation.packages.sprver arg1, double arg2) {
      com.spire.presentation.packages.sprtnq recoveredValue1 = new com.spire.presentation.packages.sprtnq();
      com.spire.presentation.packages.sprtnq recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprfmq)(this)).spr_u2506__u252E_((com.spire.presentation.packages.sprver)(arg1));
      ((com.spire.presentation.packages.sprtnq)(recoveredValue2)).spr_u201D_ = recoveredValue3;
      ((com.spire.presentation.packages.sprtnq)(recoveredValue2)).spr_u2031_ = arg2;
      com.spire.presentation.packages.sprlkq recoveredValue4 = ((com.spire.presentation.packages.sprfmq)(this)).spr_u203C_;
      int recoveredValue5 = ((com.spire.presentation.packages.sprfmq)(this)).spr_u2506__u252E_((com.spire.presentation.packages.sprver)(arg0));
      ((com.spire.presentation.packages.sprlkq)(recoveredValue4)).spr_u2553__u252F_((int)(recoveredValue5), (com.spire.presentation.packages.sprtnq)(recoveredValue2));
      return;
   }


   @Override
   public double spr_u2154__u00AE_/* $VF was: spr⅔® */() {
      return this.spr_u2247__u00AE_/* $VF was: spr≇® */();
   }

   public void spr_u2515__u252E_/* $VF was: spr┕┮ */(boolean i) {
      this.spr_u00B6_ = (boolean)i;
   }

   @Override
   public void spr_u222F__u00AE_/* $VF was: spr∯® */(double d0) {
      this.spr_u201C_ = d0;
   }

   public void spr_u2501__u252E_/* $VF was: spr━┮ */() {
   }

   @Override
   public double spr_u215E__u00A9_/* $VF was: spr⅞© */() {
      return this.spr_u2526__u00AE_/* $VF was: spr┦® */();
   }
}
