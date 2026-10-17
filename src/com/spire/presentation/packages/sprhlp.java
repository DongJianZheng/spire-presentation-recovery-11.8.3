package com.spire.presentation.packages;

@sprtea
public class sprhlp extends sprpln {
   private int spr_u203C_;
   private sprwbp spr_u201D_;
   private sprwbp spr_u2031_;

      public sprhlp(int arg0, com.spire.presentation.packages.sprwbp arg1, com.spire.presentation.packages.sprwbp arg2) {
      super((int)(1));
      ((com.spire.presentation.packages.sprhlp)(this)).spr_u258C__u2527_((int)(arg0));
      ((com.spire.presentation.packages.sprhlp)(this)).spr_u2520__u2517_((com.spire.presentation.packages.sprwbp)(arg1));
      ((com.spire.presentation.packages.sprhlp)(this)).spr_u2547__u2518_((com.spire.presentation.packages.sprwbp)(arg2));
      return;
   }


   public void spr_u258C__u2527_/* $VF was: spr▌┧ */(int i) {
      this.spr_u203C_ = i;
   }

   public void spr_u2520__u2517_/* $VF was: spr┠┗ */(sprwbp sprwbp) {
      if (sprwbp == null) {
         throw new NullPointerException("value");
      }

      this.spr_u2031_ = sprwbp;
   }

   public int spr_u2158__u2527_/* $VF was: spr⅘┧ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2328__u250A_/* $VF was: spr⌨┊ */(sprtt sprtt) {
      this.spr_u2031_ = sprtt.spr_u2502__u00AC_/* $VF was: spr│¬ */(this.spr_u2031_);
      this.spr_u201D_ = sprtt.spr_u2502__u00AC_/* $VF was: spr│¬ */(this.spr_u201D_);
   }

   public sprwbp spr_u203C__u2026_/* $VF was: spr‼… */() {
      return this.spr_u2031_;
   }

   public void spr_u2547__u2518_/* $VF was: spr╇┘ */(sprwbp sprwbp) {
      if (sprwbp == null) {
         throw new NullPointerException("value");
      }

      this.spr_u201D_ = sprwbp;
   }

   public sprwbp spr_u253B__u2026_/* $VF was: spr┻… */() {
      return this.spr_u201D_;
   }
}
