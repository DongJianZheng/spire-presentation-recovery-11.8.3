package com.spire.presentation.packages;

public final class sproqfa implements sprvna {
   private final sprvna spr_u201D_;
   private final sprrqfa spr_u2031_;

   @Override
   public int spr_u00A9__u2019_/* $VF was: spr©’ */(int i) {
      return this.spr_u2031_.spr_u00A9__u2019_/* $VF was: spr©’ */(i);
   }

   public sproqfa(sprvna sprvna) {
      sproqfa sproqfa;
      if (sprvna.spr_u322F__u20E0__u2018_/* $VF was: spr㈯⃠‘ */() <= 256) {
         sproqfa = this;
         this.spr_u2031_ = new sprcvfa(sprvna);
      } else if (sprvna.spr_u322F__u20E0__u2018_/* $VF was: spr㈯⃠‘ */() <= 65536) {
         sproqfa = this;
         this.spr_u2031_ = new sprhsfa(sprvna);
      } else {
         sproqfa = this;
         this.spr_u2031_ = new sprnsfa(sprvna);
      }

      this.spr_u201D_ = sprvna;
   }

   @Override
   public int spr_u322F__u20E0__u2018_/* $VF was: spr㈯⃠‘ */() {
      return this.spr_u201D_.spr_u322F__u20E0__u2018_/* $VF was: spr㈯⃠‘ */();
   }

   @Override
   public sprmqja[] spr_u2510__u2013_/* $VF was: spr┐– */() {
      return this.spr_u201D_.spr_u2510__u2013_/* $VF was: spr┐– */();
   }

   @Override
   public int spr_u2536__u2018_/* $VF was: spr┶‘ */(sprmqja sprmqja) {
      return this.spr_u2536__u2018_/* $VF was: spr┶‘ */(sprmqja);
   }

   @Override
   public sprmqja spr_u2508__u2018_/* $VF was: spr┈‘ */(int i) {
      return this.spr_u201D_.spr_u2508__u2018_/* $VF was: spr┈‘ */(i);
   }

   @Override
   public int spr_u2554__u2018_/* $VF was: spr╔‘ */(int i) {
      return this.spr_u201D_.spr_u2554__u2018_/* $VF was: spr╔‘ */(i);
   }

   @Override
   public int[] spr_u2557__u2019_/* $VF was: spr╗’ */() {
      return this.spr_u201D_.spr_u2557__u2019_/* $VF was: spr╗’ */();
   }

   @Override
   public boolean spr_u2586__u2018_/* $VF was: spr▆‘ */() {
      return this.spr_u201D_.spr_u2586__u2018_/* $VF was: spr▆‘ */();
   }
}
