package com.spire.presentation.packages;

@sprtea
public class sprghp extends sprpln {
   private sprwbp spr_u2031_;

   @Override
   public void spr_u2328__u250A_/* $VF was: spr⌨┊ */(sprtt sprtt) {
      this.spr_u2031_ = sprtt.spr_u2502__u00AC_/* $VF was: spr│¬ */(this.spr_u2031_);
   }

   public void spr_u2532__u2509_/* $VF was: spr┲┉ */(sprwbp sprwbp) {
      if (sprwbp == null) {
         throw new NullPointerException("value");
      }

      this.spr_u2031_ = sprwbp;
   }

   @Override
   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u2031_.spr_u2026__u00A9_/* $VF was: spr…© */() == 0;
   }

   public sprghp(sprwbp sprwbp) {
      super(0);
      this.spr_u2532__u2509_/* $VF was: spr┲┉ */(sprwbp);
   }

   public sprwbp spr_u224C__u00B6_/* $VF was: spr≌¶ */() {
      return this.spr_u2031_;
   }
}
