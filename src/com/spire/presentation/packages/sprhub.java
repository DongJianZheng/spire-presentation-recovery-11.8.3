package com.spire.presentation.packages;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.DESedeKeySpec;
import javax.crypto.spec.SecretKeySpec;

public class sprhub extends sprcrb {
   public sprhub() {
      super(sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("G!P\u0001g\u0001"), null);
   }

   @Override
   public SecretKey engineGenerateSecret(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof DESedeKeySpec) {
         DESedeKeySpec desedekeyspec = (DESedeKeySpec)keyspec;
         return new SecretKeySpec(desedekeyspec.getKey(), sprtgka.spr_u2156__u201C_/* $VF was: spr⅖“ */("@YWy`y"));
      } else {
         return super.engineGenerateSecret(keyspec);
      }
   }

   @Override
   public KeySpec engineGetKeySpec(SecretKey secretkey, Class oclass) throws InvalidKeySpecException {
      if (oclass == null) {
         throw new InvalidKeySpecException(sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000ff\u001dP\u0014f\u0007#\u0014b\u0016b\tf\u0010f\u0016#\rpDm\u0011o\b"));
      }

      if (secretkey == null) {
         throw new InvalidKeySpecException(sprtgka.spr_u2156__u201C_/* $VF was: spr⅖“ */("wae$leneqahan$uw<jihp"));
      }

      if (SecretKeySpec.class.isAssignableFrom(oclass)) {
         return new SecretKeySpec(secretkey.getEncoded(), this.spr_u2031_);
      }

      if (DESedeKeySpec.class.isAssignableFrom(oclass)) {
         byte[] abyte = secretkey.getEncoded();

         try {
            if (abyte.length == 16) {
               byte[] abyte2 = new byte[24];
               boolean flag = true;
               byte[] abyte1 = abyte2;
               System.arraycopy(abyte, 0, abyte1, 0, 16);
               System.arraycopy(abyte, 0, abyte1, 16, 8);
               return new DESedeKeySpec(abyte1);
            } else {
               return new DESedeKeySpec(abyte);
            }
         } catch (Exception exception) {
            throw new InvalidKeySpecException(exception.toString());
         }
      } else {
         throw new InvalidKeySpecException(sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("-m\u0012b\bj\u0000#/f\u001dP\u0014f\u0007"));
      }
   }
}
