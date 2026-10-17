package com.spire.presentation.packages;

import java.security.spec.EncodedKeySpec;

public class sprubi extends EncodedKeySpec {
   private final String spr_u2031_;

   @Override
   public String getFormat() {
      return this.spr_u2031_;
   }

   public sprubi(byte[] abyte) {
      super(abyte);
      if (abyte[0] == 48) {
         this.spr_u2031_ = "ASN.1";
      } else if (abyte[0] == 111) {
         this.spr_u2031_ = "OpenSSH";
      } else {
         throw new IllegalArgumentException(sprdlca.spr_u2156__u201C_/* $VF was: spr⅖“ */("kSuSqJp\u001d|DjX>Xp^qYwSy"));
      }
   }
}
