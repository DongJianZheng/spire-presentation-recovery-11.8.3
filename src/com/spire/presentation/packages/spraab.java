package com.spire.presentation.packages;

import java.security.Signature;
import java.security.SignatureException;

public class spraab extends sprxya implements spria {
   private Signature spr_u2031_;

   @Override
   public boolean spr_u2517_/* $VF was: spr┗ */(byte[] abyte, byte[] abyte1) {
      try {
         this.spr_u2031_.update(abyte);
         return this.spr_u2031_.verify(abyte1);
      } catch (SignatureException signatureexception) {
         throw new sprzza(
            new StringBuilder()
               .insert(0, sprlxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("%B#_0N)U.\u001a/X4[)T)T'\u001a2[7\u001a3S'T!N5H%\u0000`"))
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }

   

   public final com.spire.presentation.packages.sprncb spr_u203C_;

   public spraab(com.spire.presentation.packages.sprncb arg0, com.spire.presentation.packages.sprije arg1, com.spire.presentation.packages.sprqxa arg2, java.security.Signature arg3) {
      this.spr_u203C_ = arg0;
      super((com.spire.presentation.packages.sprncb)(arg0), (com.spire.presentation.packages.sprije)(arg1), (com.spire.presentation.packages.sprqxa)(arg2));
      this.spr_u2031_ = arg3;
      return;
   }
}
