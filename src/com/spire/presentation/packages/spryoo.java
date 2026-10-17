package com.spire.presentation.packages;

@sprtea
public class spryoo implements sprmx {
   public double spr_u2018_;
   public double spr_u2020_;
   public int spr_u2026_;
   public sprwvn spr_u203C_;
   public sprwvn spr_u201D_;
   public int spr_u2031_;

   public boolean spr_u25A4__u2514_/* $VF was: spr▤└ */(double d0) {
      return this.spr_u2018_ + d0 > this.spr_u2020_;
   }

   @Override
   public sprwvn spr_u00A9__u00A9_/* $VF was: spr©© */(sprwvn sprwvn, sprrz sprrz) {
      spryoo spryoo = this;
      this.spr_u3028__u250F_/* $VF was: spr〨┏ */(sprwvn);

      while (spryoo.spr_u2031_ < this.spr_u201D_.size()) {
         this.spr_u2020_ = sprrz.spr_u2514__u00A9_/* $VF was: spr└© */();
         if (!this.spr_u257A__u250F_/* $VF was: spr╺┏ */() && !this.spr_u258A__u250F_/* $VF was: spr▊┏ */()) {
            this.spr_u25A0__u2513_/* $VF was: spr■┓ */();
         }

         spryoo = this;
         this.spr_u322F__u20E0__u250F_/* $VF was: spr㈯⃠┏ */();
      }

      return this.spr_u203C_;
   }

   public boolean spr_u257A__u250F_/* $VF was: spr╺┏ */() {
      for (spryoo spryoo = this; spryoo.spr_u2031_ < this.spr_u201D_.size(); this.spr_u2031_++) {
         sprkr sprkrx;
         sprkr sprkrx__local37_16 = sprkrx = (sprkr)this.spr_u201D_.get(this.spr_u2031_);
         this.spr_u2018_ = this.spr_u2018_ + sprkrx__local37_16.spr_u254B__u00AC_/* $VF was: spr╋¬ */();
         if (sprkrx__local37_16.spr_u2583_/* $VF was: spr▃ */() == 2) {
            this.spr_u2031_++;
            return true;
         }

         if (sprkrx__local37_16.spr_u2583_/* $VF was: spr▃ */() != 1) {
            this.spr_u2031_++;
            return false;
         }

         spryoo = this;
      }

      return false;
   }

   public void spr_u3028__u250F_/* $VF was: spr〨┏ */(sprwvn sprwvn) {
      this.spr_u203C_ = new sprwvn();
      this.spr_u201D_ = sprwvn;
      this.spr_u2026_ = 0;
      this.spr_u2031_ = 0;
      this.spr_u2018_ = 0.0;
   }

   public boolean spr_u258A__u250F_/* $VF was: spr▊┏ */() {
      for (spryoo spryoo = this; spryoo.spr_u2031_ < this.spr_u201D_.size(); this.spr_u2031_++) {
         sprkr sprkr;
         if ((sprkr = (sprkr)this.spr_u201D_.get(this.spr_u2031_)).spr_u2583_/* $VF was: spr▃ */() == 2) {
            this.spr_u2031_++;
            return true;
         }

         if (this.spr_u25A4__u2514_/* $VF was: spr▤└ */(sprkr.spr_u254B__u00AC_/* $VF was: spr╋¬ */())) {
            return false;
         }

         spryoo = this;
         this.spr_u2018_ = this.spr_u2018_ + sprkr.spr_u254B__u00AC_/* $VF was: spr╋¬ */();
      }

      return false;
   }

   public void spr_u25A0__u2513_/* $VF was: spr■┓ */() {
      for (spryoo spryoo = this; spryoo.spr_u2031_ < this.spr_u201D_.size(); this.spr_u2031_++) {
         sprkr sprkr;
         if ((sprkr = (sprkr)this.spr_u201D_.get(this.spr_u2031_)).spr_u2583_/* $VF was: spr▃ */() != 1) {
            return;
         }

         spryoo = this;
         this.spr_u2018_ = this.spr_u2018_ + sprkr.spr_u254B__u00AC_/* $VF was: spr╋¬ */();
      }
   }

   private void spr_u322F__u20E0__u250F_() {
      com.spire.presentation.packages.sprssp recoveredValue2 = new com.spire.presentation.packages.sprssp((com.spire.presentation.packages.sprwvn)((this.spr_u201D_)));
      com.spire.presentation.packages.sprssp recoveredValue3 = recoveredValue2;
      int recoveredValue4 = this.spr_u2026_;
      ((com.spire.presentation.packages.sprssp)(recoveredValue3)).spr_u2020__u2522_((int)(recoveredValue4));
      int recoveredValue5 = this.spr_u2031_;
      ((com.spire.presentation.packages.sprssp)(recoveredValue3)).spr_u252F__u2529_((int)(recoveredValue5));
      com.spire.presentation.packages.sprdqo recoveredValue7 = new com.spire.presentation.packages.sprdqo((com.spire.presentation.packages.sprssp)(recoveredValue3));
      com.spire.presentation.packages.sprdqo recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprwvn recoveredValue9 = this.spr_u203C_;
      int recoveredValue10 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue9), (java.lang.Object)(recoveredValue8));
      int recoveredValue11 = this.spr_u2031_;
      this.spr_u2026_ = recoveredValue11;
      this.spr_u2018_ = 0.0D;
      return;
   }
}
