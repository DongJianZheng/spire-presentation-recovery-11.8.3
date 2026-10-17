package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;

public class sprsrj extends SignatureSpi {
   private sprslk spr_u2031_;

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

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      sprkik sprkik = sprgij.spr_u25D1__u2031_/* $VF was: spr◑‱ */((RSAPrivateKey)privatekey);
      this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprkik);
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      sprkik sprkik = sprgij.spr_u233A__u2022_/* $VF was: spr⌺• */((RSAPublicKey)publickey);
      this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprkik);
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(
         sprnro.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u0005O\u0002F\u000e{\u000e\\;I\u0019I\u0006M\u001fM\u0019\b\u001eF\u0018]\u001bX\u0004Z\u001fM\u000f")
      );
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      return this.spr_u2031_.spr_u2505_/* $VF was: spr┅ */(abyte);
   }

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(sprarg.spr_u2156__u201C_/* $VF was: spr⅖“ */("NHLOECxC_vJTJKNRNT\u000bSEU^V[IYRNB"));
   }

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(
         sprnro.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u0005O\u0002F\u000e{\u000e\\;I\u0019I\u0006M\u001fM\u0019\b\u001eF\u0018]\u001bX\u0004Z\u001fM\u000f")
      );
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   public sprsrj(sprgf sprgf, sprwn sprwn) {
      this.spr_u2031_ = new sprslk(sprwn, sprgf, true);
   }
}
