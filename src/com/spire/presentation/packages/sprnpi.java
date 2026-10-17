package com.spire.presentation.packages;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.DESedeKeySpec;
import javax.crypto.spec.SecretKeySpec;

public class sprnpi extends sprodi {
   @Override
   public SecretKey engineGenerateSecret(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof DESedeKeySpec) {
         DESedeKeySpec desedekeyspec = (DESedeKeySpec)keyspec;
         return new SecretKeySpec(desedekeyspec.getKey(), sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012L\u0005l2l"));
      } else {
         return super.engineGenerateSecret(keyspec);
      }
   }

   public sprnpi() {
      super(spridr.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\u00019!\u000e!"), null);
   }

   @Override
   public KeySpec engineGetKeySpec(SecretKey secretkey, Class oclass) throws InvalidKeySpecException {
      if (oclass == null) {
         throw new InvalidKeySpecException(sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("b3p\u0005y3jvy7{7d3}3{v`%)8|:e"));
      }

      if (secretkey == null) {
         throw new InvalidKeySpecException(spridr.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u000f=J4\u000b6\u000b)\u000f0\u000f6J-\u0019d\u00041\u0006("));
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
         throw new InvalidKeySpecException(sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("@8\u007f7e?mvB3p\u0005y3j"));
      }
   }
}
