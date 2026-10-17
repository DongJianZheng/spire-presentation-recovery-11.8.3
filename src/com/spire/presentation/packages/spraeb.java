package com.spire.presentation.packages;

import java.security.SecureRandom;

public class spraeb extends sprgxa {
   private SecureRandom spr_u203C_;
   private sprnld spr_u201D_;
   private spryn spr_u2031_;

   public spraeb spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u203C_ = securerandom;
      return this;
   }

   @Override
   public byte[] spr_u251B_/* $VF was: spr┛ */(spreya spreya) throws sprmfb {
      byte[] abyte = sprvza.spr_u2514__u203B_/* $VF was: spr└※ */(spreya);
      spraeb spraeb;
      if (this.spr_u203C_ == null) {
         spraeb = this;
         this.spr_u2031_.spr_u2510_/* $VF was: spr┐ */(true, this.spr_u201D_);
      } else {
         spraeb = this;
         boolean flag = true;
         this.spr_u2031_.spr_u2510_/* $VF was: spr┐ */(true, new spraed(this.spr_u201D_, this.spr_u203C_));
      }

      return spraeb.spr_u2031_.spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(abyte, 0, abyte.length);
   }

   public spraeb(sprije sprije, spryn spryn, sprnld sprnld) {
      super(sprije);
      this.spr_u2031_ = spryn;
      this.spr_u201D_ = sprnld;
   }
}
