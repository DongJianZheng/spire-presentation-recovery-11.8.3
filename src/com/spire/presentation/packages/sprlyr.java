package com.spire.presentation.packages;

public final class sprlyr extends sprusr {
   private double spr_u201D_;
   private double spr_u2031_;

   public double spr_u2500__u2543_/* $VF was: spr─╃ */() {
      return this.spr_u2031_;
   }

   public void spr_u2528__u2543_/* $VF was: spr┨╃ */(double d0) {
      if (d0 <= 0.0) {
         throw new IllegalArgumentException(sprhna.spr_u2156__u201C_/* $VF was: spr⅖“ */("(r\nr\u0015v\fv\n3\u0016r\u0015vB3\u000er\u0014f\u001d"));
      }

      this.spr_u201D_ = d0;
   }

   @Override
   public sprusr spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprlyr(this.spr_u201D_, this.spr_u2031_);
   }

   public sprlyr(double d0, double d1) {
      this.spr_u201D_ = d0;
      this.spr_u2031_ = d1;
   }

   public void spr_u2513__u2544_/* $VF was: spr┓╄ */(double d0) {
      if (d0 <= 0.0) {
         throw new IllegalArgumentException(sprisga.spr_u2156__u201C_/* $VF was: spr⅖“ */("h=J=U9L9J|V=U9\u0002|N=T)]"));
      }

      this.spr_u2031_ = d0;
   }

   public double spr_u2518__u2544_/* $VF was: spr┘╄ */() {
      return this.spr_u201D_;
   }
}
