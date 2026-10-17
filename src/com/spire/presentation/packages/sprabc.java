package com.spire.presentation.packages;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.SecretKeySpec;

public class sprabc extends sprcrb {
   @Override
   public SecretKey engineGenerateSecret(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof DESKeySpec) {
         DESKeySpec deskeyspec = (DESKeySpec)keyspec;
         return new SecretKeySpec(deskeyspec.getKey(), "DES");
      } else {
         return super.engineGenerateSecret(keyspec);
      }
   }

   @Override
   public KeySpec engineGetKeySpec(SecretKey secretkey, Class oclass) throws InvalidKeySpecException {
      if (oclass == null) {
         throw new InvalidKeySpecException(sprttl.spr_u2156__u201C_/* $VF was: spr⅖“ */("lv~@wvd3wrurjvsvu3n`'}r\u007fk"));
      }

      if (secretkey == null) {
         throw new InvalidKeySpecException(sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0003!F(\u0007*\u00075\u0003,\u0003*F1\u0015x\b-\n4"));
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
         throw new InvalidKeySpecException(sprttl.spr_u2156__u201C_/* $VF was: spr⅖“ */("N}qrkzc3Lv~@wvd"));
      }
   }

   public sprabc() {
      super("DES", null);
   }
}
