package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;

public class sprvnj extends SignatureSpi {
   private sprhnk spr_u2031_;

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      return this.spr_u2031_.spr_u2505_/* $VF was: spr┅ */(abyte);
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      sprkik sprkik = sprgij.spr_u233A__u2022_/* $VF was: spr⌺• */((RSAPublicKey)publickey);
      this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprkik);
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(sprxko.spr_u2156__u201C_/* $VF was: spr⅖“ */("X'Z S,n,I\u0019\\;\\$X=X;\u001d<S:H9M&O=X-"));
   }

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("YH[ORCoCHv]T]KYRYT\u001cSRUIVLINRYB"));
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      sprkik sprkik = sprgij.spr_u25D1__u2031_/* $VF was: spr◑‱ */((RSAPrivateKey)privatekey);
      this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprkik);
   }

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(sprxko.spr_u2156__u201C_/* $VF was: spr⅖“ */("X'Z S,n,I\u0019\\;\\$X=X;\u001d<S:H9M&O=X-"));
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 4;
      int l1 = 5 << 4 ^ 2 << 1;
      int i2 = 1 << 3;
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

   public sprvnj(sprgf sprgf, sprwn sprwn) {
      this.spr_u2031_ = new sprhnk(sprwn, sprgf);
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
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }
}
