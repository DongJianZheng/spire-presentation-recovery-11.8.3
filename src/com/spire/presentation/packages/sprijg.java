package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.Signature;
import java.security.SignatureException;

public class sprijg implements sprge {
   private final sprddm spr_u203C_;
   public final OutputStream spr_u201D_;
   private final Signature spr_u2031_;

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u203C_;
   }

   @Override
   public boolean spr_u2519_/* $VF was: spr┙ */(byte[] abyte) {
      try {
         return this.spr_u2031_.verify(abyte);
      } catch (SignatureException signatureexception) {
         throw new sprtig(
            new StringBuilder()
               .insert(0, sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */(" r&o5~,e+**h1k,d,d\"*6c\"d$~0x 0e"))
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      if (this.spr_u201D_ == null) {
         throw new IllegalStateException(spropo.spr_u2156__u201C_/* $VF was: spr⅖“ */("a!e-q-r67*x07-y-c-v(~7r "));
      } else {
         return this.spr_u201D_;
      }
   }

   public sprijg(sprddm sprddm, Signature signature) {
      this.spr_u203C_ = sprddm;
      this.spr_u2031_ = signature;
      this.spr_u201D_ = sprrxj.spr_u250B__u2444_/* $VF was: spr┋⑄ */(signature);
   }
}
