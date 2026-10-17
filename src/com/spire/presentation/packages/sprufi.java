package com.spire.presentation.packages;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

public final class sprufi extends spreki {
   public sprufi() {
      super(sprehaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000j\u0007\u0017em\u0010`"));
   }

   @Override
   public SecretKey engineGenerateSecret(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof sprdei) {
         return new SecretKeySpec(spradi.spr_u215A__u233E_/* $VF was: spr⅚⌾ */((sprdei)keyspec), this.spr_u2031_);
      } else {
         throw new InvalidKeySpecException(sprbhi.spr_u2156__u201C_/* $VF was: spr⅖“ */(")i\u0016f\fn\u0004'+b\u0019T\u0010b\u0003"));
      }
   }
}
