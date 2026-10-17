package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.SignatureException;

public class sprxya implements sprga {
   public final sprncb spr_u203C_;

   private sprije spr_u201D_;
   private sprqxa spr_u2031_;

   public sprxya(sprncb sprncb, sprije sprije, sprqxa sprqxa) {
      this.spr_u203C_ = sprncb;
      this.spr_u201D_ = sprije;
      this.spr_u2031_ = sprqxa;
   }

   @Override
   public boolean spr_u2519_/* $VF was: spr┙ */(byte[] abyte) {
      try {
         return this.spr_u2031_.spr_u2519_/* $VF was: spr┙ */(abyte);
      } catch (SignatureException signatureexception) {
         throw new sprzza(
            new StringBuilder()
               .insert(0, sprvan.spr_u2156__u201C_/* $VF was: spr⅖“ */("dFb[qJhQo\u001en\\u_hPhPf\u001erWfP`JtLd\u0004!"))
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      if (this.spr_u2031_ == null) {
         throw new IllegalStateException(
            spruuc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0007\f\u0003\u0000\u0017\u0000\u0014\u001bQ\u0007\u001e\u001dQ\u0000\u001f\u0000\u0005\u0000\u0010\u0005\u0018\u001a\u0014\r"
            )
         );
      } else {
         return this.spr_u2031_;
      }
   }

   @Override
   public sprije spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u201D_;
   }
}
