package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.Signature;
import java.security.SignatureException;

public class sprweb implements sprqa {
   public final sprlfb spr_u203C_;
   public final java.security.Signature spr_u201D_;

   private sprdxa spr_u2031_;

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u2031_;
   }

   public sprweb(sprlfb sprlfb, Signature signature) {
      this.spr_u203C_ = sprlfb;
      this.spr_u201D_ = signature;
      this.spr_u2031_ = new sprdxa(this.spr_u203C_, this.spr_u201D_);
   }

   @Override
   public sprije spr_u250C_/* $VF was: spr┌ */() {
      return sprlfb.spr_u253A__u2042_/* $VF was: spr┺⁂ */(this.spr_u203C_);
   }

   @Override
   public byte[] spr_u2046_/* $VF was: spr⁆ */() {
      try {
         return this.spr_u2031_.spr_u2046_/* $VF was: spr⁆ */();
      } catch (SignatureException signatureexception) {
         throw new sprzza(
            new StringBuilder()
               .insert(0, sprpfm.spr_u2156__u201C_/* $VF was: spr⅖“ */("9c?~,o5t2;3y(z5u5u;;/r;u=o)i9!|"))
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }
}
