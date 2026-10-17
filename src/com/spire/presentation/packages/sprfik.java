package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.SignatureException;

public class sprfik implements sprzo {
   public final sprbik spr_u203C_;
   public final spraok spr_u201D_;
   public final sprlem spr_u2031_;

   @Override
   public boolean spr_u2519_/* $VF was: spr┙ */(byte[] abyte) {
      try {
         if (this.spr_u2031_.spr_u251D__u2500_/* $VF was: spr┝─ */(sprws.spr_u00A7_)) {
            try {
               byte[] abyte1 = spraok.spr_u2446__u2022_/* $VF was: spr⑆• */(abyte);
               return this.spr_u203C_.spr_u2519_/* $VF was: spr┙ */(abyte1);
            } catch (Exception exception) {
               return false;
            }
         } else {
            return this.spr_u203C_.spr_u2519_/* $VF was: spr┙ */(abyte);
         }
      } catch (SignatureException signatureexception) {
         throw new sprtig(
            new StringBuilder()
               .insert(0, sprlrc.spr_u2156__u201C_/* $VF was: spr⅖“ */(")K/V<G%\\\"\u0013#Q8R%]%]+\u0013?Z+]-G9A)\tl"))
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }

   public sprfik(spraok spraok, sprlem sprlem, sprbik sprbik) {
      this.spr_u201D_ = spraok;
      this.spr_u2031_ = sprlem;
      this.spr_u203C_ = sprbik;
   }

   @Override
   public sprlem spr_u257D__uFEFF__u2014_/* $VF was: spr╽﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u203C_;
   }
}
