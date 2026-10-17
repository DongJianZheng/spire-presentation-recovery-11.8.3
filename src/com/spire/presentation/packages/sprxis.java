package com.spire.presentation.packages;

public final class sprxis extends sprjis {
   private double spr_u203C_;
   private sprwhs spr_u201D_ ;
   private double spr_u2031_;

   public sprwhs spr_u2157__u2547_/* $VF was: spr⅗╇ */() {
      return this.spr_u201D_;
   }

   public double spr_u215A__u2525_/* $VF was: spr⅚┥ */() {
      return this.spr_u203C_;
   }

   public double spr_u3181__u2506_/* $VF was: sprㆁ┆ */() {
      return this.spr_u2031_;
   }

   @Override
   public com.spire.presentation.packages.sprjis spr_u233E__u2544_() {
      com.spire.presentation.packages.sprxis recoveredValue1 = new com.spire.presentation.packages.sprxis((com.spire.presentation.packages.sprxis)(this));
      return (com.spire.presentation.packages.sprjis)(recoveredValue1);
   }

   public void spr_u253C__u2557_/* $VF was: spr┼╗ */(double d0) {
      if (d0 < 0.0) {
         throw new IllegalArgumentException(spreah.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\u0016.\u00161\u0012(\u0012.W2\u00161\u0012fW*\u00160\u00029"));
      }

      this.spr_u203C_ = d0;
   }

   public void spr_u2518__u2547_/* $VF was: spr┘╇ */(double d0) {
      if (d0 < 0.0) {
         throw new IllegalArgumentException(sprclg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u0017;\u0017$\u0013=\u0013;V'\u0017$\u0013sV?\u0017%\u0003,"));
      }

      this.spr_u2031_ = d0;
   }

   

   public void spr_u233A__u2557_/* $VF was: spr⌺╗ */(sprwhs sprwhs) {
      this.spr_u201D_ = sprwhs;
   }


   public sprxis() {
      super();
      com.spire.presentation.packages.sprwhs recoveredValue0 = com.spire.presentation.packages.sprwhs.spr_u2031_;
      this.spr_u201D_ = recoveredValue0;
      return;
   }

   private sprxis(com.spire.presentation.packages.sprxis arg0) {
      super();
      com.spire.presentation.packages.sprwhs recoveredValue0 = com.spire.presentation.packages.sprwhs.spr_u2031_;
      this.spr_u201D_ = recoveredValue0;
      double recoveredValue1 = ((com.spire.presentation.packages.sprxis)(arg0)).spr_u2031_;
      this.spr_u2031_ = recoveredValue1;
      double recoveredValue2 = ((com.spire.presentation.packages.sprxis)(arg0)).spr_u203C_;
      this.spr_u203C_ = recoveredValue2;
      com.spire.presentation.packages.sprwhs recoveredValue3 = ((com.spire.presentation.packages.sprxis)(arg0)).spr_u201D_;
      this.spr_u201D_ = recoveredValue3;
      return;
   }
}
