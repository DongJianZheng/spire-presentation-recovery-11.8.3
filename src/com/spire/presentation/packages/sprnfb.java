package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;

public class sprnfb extends SignatureSpi {
   private sprvbb spr_u203C_;
   private SecureRandom spr_u201D_;
   private sprlc spr_u2031_;

   /** @deprecated */
   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(sprzto.spr_u2156__u201C_/* $VF was: spr⅖“ */("4I6N?B\u0002B%w0U0J4S4UqR?T$W!H#S4C"));
   }

   /** @deprecated */
   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(spryvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("d3f4o8R8u\r`/`0d)d/!(o.t-q2s)d9"));
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      sprhgb sprhgb = sprkfb.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */(false, sprhgb);
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      byte[] abyte1 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);

      try {
         return this.spr_u203C_.spr_u2476_/* $VF was: spr⑶ */(abyte);
      } catch (Exception exception) {
         throw new SignatureException(exception.toString());
      }
   }

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) {
      throw new UnsupportedOperationException(sprzto.spr_u2156__u201C_/* $VF was: spr⅖“ */("4I6N?B\u0002B%w0U0J4S4UqR?T$W!H#S4C"));
   }

   @Override
   public void engineInitSign(PrivateKey privatekey, SecureRandom securerandom) throws InvalidKeyException {
      this.spr_u201D_ = securerandom;
      this.engineInitSign(privatekey);
   }

   public sprnfb(sprlc sprlc, sprvbb sprvbb) {
      this.spr_u2031_ = sprlc;
      this.spr_u203C_ = sprvbb;
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      sprt sprt = sprkfb.spr_u222B__u2046_/* $VF was: spr∫⁆ */(privatekey);
      if (this.spr_u201D_ != null) {
         sprt = new spraed(sprt, this.spr_u201D_);
      }

      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */(true, sprt);
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      byte[] abyte2 = new byte[this.spr_u2031_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
      return this.spr_u203C_.spr_u2506_/* $VF was: spr┆ */(abyte1, abyte);
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }
}
