package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.SignatureException;

public class sprbtc implements spryc {
   public final sprxsc spr_u203C_;
   public final sprtzd spr_u201D_;
   public final spruwc spr_u2031_;

   public sprbtc(spruwc spruwc, sprtzd sprtzd, sprxsc sprxsc) {
      this.spr_u2031_ = spruwc;
      this.spr_u201D_ = sprtzd;
      this.spr_u203C_ = sprxsc;
   }

   @Override
   public sprtzd spr_u257D__uFEFF__u2014_/* $VF was: spr╽﻿— */() {
      return this.spr_u201D_;
   }

   @Override
   public boolean spr_u2519_/* $VF was: spr┙ */(byte[] abyte) {
      try {
         if (this.spr_u201D_.spr_uFE3B__u21C7_/* $VF was: spr︻⇇ */(sprmg.spr_u2022_)) {
            try {
               byte[] abyte1 = spruwc.spr_u2446__u2022_/* $VF was: spr⑆• */(abyte);
               return this.spr_u203C_.spr_u2519_/* $VF was: spr┙ */(abyte1);
            } catch (Exception exception) {
               return false;
            }
         } else {
            return this.spr_u203C_.spr_u2519_/* $VF was: spr┙ */(abyte);
         }
      } catch (SignatureException signatureexception) {
         throw new sprzza(
            new StringBuilder()
               .insert(
                  0,
                  sproyh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fn\u0019s\nb\u0013y\u00146\u0015t\u000ew\u0013x\u0013x\u001d6\t\u007f\u001dx\u001bb\u000fd\u001f,Z")
               )
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u203C_;
   }
}
