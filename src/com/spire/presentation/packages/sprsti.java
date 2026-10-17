package com.spire.presentation.packages;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.SecretKeySpec;

public class sprsti extends sprodi {
   @Override
   public KeySpec engineGetKeySpec(SecretKey secretkey, Class oclass) throws InvalidKeySpecException {
      if (oclass == null) {
         throw new InvalidKeySpecException(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("<..\u0018'.4k'*%*:.#.%k>8w%\"';"));
      }

      if (secretkey == null) {
         throw new InvalidKeySpecException(sprosda.spr_u2156__u201C_/* $VF was: spr⅖“ */("WnE+LjNjQnHnN+Ux\u001ceIgP"));
      }

      if (SecretKeySpec.class.isAssignableFrom(oclass)) {
         return new SecretKeySpec(secretkey.getEncoded(), this.spr_u2031_);
      }

      if (DESKeySpec.class.isAssignableFrom(oclass)) {
         byte[] abyte = secretkey.getEncoded();

         try {
            return new DESKeySpec(abyte);
         } catch (Exception exception) {
            throw new InvalidKeySpecException(exception.toString());
         }
      } else {
         throw new InvalidKeySpecException(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e%!*;\"3k\u001c..\u0018'.4"));
      }
   }

   public sprsti() {
      super("DES", null);
   }

   @Override
   public SecretKey engineGenerateSecret(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof DESKeySpec) {
         DESKeySpec deskeyspec = (DESKeySpec)keyspec;
         return new SecretKeySpec(deskeyspec.getKey(), "DES");
      } else {
         return super.engineGenerateSecret(keyspec);
      }
   }
}
