package com.spire.presentation.packages;

public final class sprsis extends sprlfs {
   private double spr_u203C_;
   private double spr_u201D_;
   private double spr_u2031_;

   @Override
   public sprlfs spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprsis(this.spr_u203C_, this.spr_u2031_, this.spr_u201D_);
   }

   public void spr_u251C__u2557_/* $VF was: spr├╗ */(double d0) {
      this.spr_u201D_ = d0;
   }

   public void spr_u203C__u2557_/* $VF was: spr‼╗ */(double d0) {
      this.spr_u2031_ = d0;
   }

   public void spr_u3027__u2527_/* $VF was: spr〧┧ */(double d0) {
      if (d0 < 0.0) {
         throw new IllegalArgumentException(sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("0C\u0012C\rG\u0014G\u0012\u0002\u000eC\rGZ\u0002\u0016C\fW\u0005"));
      }

      this.spr_u203C_ = d0;
   }

   public double spr_u2502__u2520_/* $VF was: spr│┠ */() {
      return this.spr_u203C_;
   }

   public double spr_u2585__u2547_/* $VF was: spr▅╇ */() {
      return this.spr_u201D_;
   }

   public sprsis(double d0, double d1, double d2) {
      this.spr_u203C_ = d0;
      this.spr_u2031_ = d1;
      this.spr_u201D_ = d2;
   }

   public double spr_u258E__u2527_/* $VF was: spr▎┧ */() {
      return this.spr_u2031_;
   }
}
