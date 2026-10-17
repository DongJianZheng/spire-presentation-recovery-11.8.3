package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;

public class sprwqc extends SignatureSpi {
   private sprwzc spr_u2031_;

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      sprmtc sprmtc = spremc.spr_u25D1__u2031_/* $VF was: spr◑‱ */((RSAPrivateKey)privatekey);
      this.spr_u2031_.spr_u2510_/* $VF was: spr┐ */(true, sprmtc);
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("98;?23\u000f3(\u0006=$=;9\"9$|#2%)&,9.\"92"));
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(
         sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u007f\u0015x\u001ct!t\u0006A\u0013c\u0013|\u0017e\u0017cRd\u001cb\u0007a\u0002~\u0000e\u0017u")
      );
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      try {
         return this.spr_u2031_.spr_u2511_/* $VF was: spr┑ */();
      } catch (Exception exception) {
         throw new SignatureException(exception.toString());
      }
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      sprmtc sprmtc = spremc.spr_u233A__u2022_/* $VF was: spr⌺• */((RSAPublicKey)publickey);
      this.spr_u2031_.spr_u2510_/* $VF was: spr┐ */(false, sprmtc);
   }

   public sprwqc(sprlc sprlc, sprh sprh) {
      this.spr_u2031_ = new sprwzc(sprh, sprlc, true);
   }

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(sprhsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("98;?23\u000f3(\u0006=$=;9\"9$|#2%)&,9.\"92"));
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      return this.spr_u2031_.spr_u2505_/* $VF was: spr┅ */(abyte);
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 ^ 5;
      int l1 = (2 ^ 5) << 4 ^ 3 << 1;
      int i2 = 5 << 3 ^ 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }
}
