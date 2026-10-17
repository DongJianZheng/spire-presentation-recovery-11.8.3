package com.spire.presentation.packages;

import java.security.Provider;

public class sprqrg {
   private sprth spr_u203C_;
   private sprcyg spr_u201D_ = new sprcyg(new sprrul());
   private sprmrg spr_u2031_;

   public sprqrg() {
      this.spr_u2031_ = new sprmrg();
   }

   public sprqrg(sprth sprth) {
      this.spr_u203C_ = sprth;
   }

   public sprqrg spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u201D_ = new sprcyg(new sprkhi(provider));
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(provider);
      }

      return this;
   }

   public sprgwg spr_u2513_/* $VF was: spr┓ */(char[] achar) throws sprtqg {
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = this.spr_u2031_.spr_u2535__u2013_/* $VF was: spr┵– */();
      }

      return new sprtrg(this, achar, this.spr_u203C_);
   }

   public sprqrg spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u201D_ = new sprcyg(new sprxil(s));
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u253B__u2042_/* $VF was: spr┻⁂ */(s);
      }

      return this;
   }

   public static com.spire.presentation.packages.sprcyg spr_u2506__u2326_(com.spire.presentation.packages.sprqrg arg0) {
      com.spire.presentation.packages.sprcyg recoveredValue0 = arg0.spr_u201D_;
      return recoveredValue0;
   }
}
