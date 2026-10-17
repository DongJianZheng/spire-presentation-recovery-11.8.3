package com.spire.presentation.packages;

public class sprgrl {
   private sprqtm spr_u2026_;
   private sprigm spr_u203C_;
   private sprvhm spr_u201D_;
   private sprptm spr_u2031_;

   public sprgrl(sprptm sprptm) {
      this.spr_u2031_ = sprptm;
   }

   public sprgrl spr_u252B__u2476_/* $VF was: spr┫⑶ */(sprigm sprigm) {
      this.spr_u203C_ = sprigm;
      return this;
   }

   public sprgrl spr_u2156__u2476_/* $VF was: spr⅖⑶ */(sprqul sprqul, char[] achar) throws sprcsl {
      this.spr_u2026_ = sprqul.spr_u233A__u2476_/* $VF was: spr⌺⑶ */(achar, this.spr_u201D_);
      return this;
   }

   public spraqm spr_u215A__u2328_/* $VF was: spr⅚⌨ */(sprcf sprcf) {
      if (this.spr_u203C_ != null && this.spr_u2026_ != null) {
         throw new IllegalStateException(sprtig.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\"h&%\"k'%3p!i*f\b`:H\u0002Fcf\"k-j7%!j7mcg&%0`7+"));
      }

      sprfrm sprfrm;
      if (this.spr_u2031_ != null) {
         sprfrm = null;
         sprhxl.spr_u2243__u2500_/* $VF was: spr≃─ */(this.spr_u2031_, sprcf.spr_u233C_/* $VF was: spr⌼ */());
      } else if (this.spr_u203C_ != null) {
         sprhxl.spr_u2243__u2500_/* $VF was: spr≃─ */(sprfrm = new sprfrm(this.spr_u203C_, this.spr_u201D_), sprcf.spr_u233C_/* $VF was: spr⌼ */());
      } else {
         sprhxl.spr_u2243__u2500_/* $VF was: spr≃─ */(sprfrm = new sprfrm(this.spr_u2026_, this.spr_u201D_), sprcf.spr_u233C_/* $VF was: spr⌼ */());
      }

      return new spraqm(sprfrm, sprcf.spr_u250C_/* $VF was: spr┌ */(), new sprdye(sprcf.spr_u2046_/* $VF was: spr⁆ */()));
   }

   public sprgrl(sprvhm sprvhm) {
      this.spr_u201D_ = sprvhm;
   }
}
