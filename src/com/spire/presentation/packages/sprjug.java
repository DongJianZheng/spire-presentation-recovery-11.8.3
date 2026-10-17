package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

public class sprjug {
   public static void spr_u2042__u232B_/* $VF was: spr⁂⌫ */(Cipher cipher, SecretKey secretkey, int i, byte[] abyte, int j, byte[] abyte1) throws InvalidKeyException, InvalidAlgorithmParameterException {
      if (spruji.spr_u2159__u233C_/* $VF was: spr⅙⌼ */()) {
         AlgorithmParameterSpec algorithmparameterspec;
         try {
            algorithmparameterspec = spruji.spr_u253D__u233E_/* $VF was: spr┽⌾ */(new sprsek(abyte, (j + 7) / 8).spr_u201C_/* $VF was: spr“ */());
         } catch (InvalidParameterSpecException invalidparameterspecexception) {
            throw new InvalidAlgorithmParameterException(invalidparameterspecexception.getMessage());
         }

         cipher.init(i, secretkey, algorithmparameterspec);
         cipher.update(abyte1);
      } else {
         sprnji sprnji = new sprnji(abyte, j, abyte1);
         cipher.init(i, secretkey, sprnji);
      }
   }
}
