package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;

public class sprqab extends sprkcb implements sprm, sprs {
   private sprseb spr_u201D_;
   private sprlc spr_u2031_;

   @Override
   public void spr_u3004__u2020_/* $VF was: spr〄† */(Key key, AlgorithmParameterSpec algorithmparameterspec) throws InvalidKeyException, InvalidAlgorithmParameterException {
      sprhgb sprhgb = sprfeb.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201D_.spr_u2510_/* $VF was: spr┐ */(false, sprhgb);
      super.spr_u2020_ = this.spr_u201D_.spr_u2026_;
      super.spr_u2026_ = this.spr_u201D_.spr_u2020_;
   }

   @Override
   public int spr_u246B__u2046_/* $VF was: spr⑫⁆ */(Key key) throws InvalidKeyException {
      sprfbb sprfbb;
      sprqab sprqab;
      if (key instanceof PublicKey) {
         sprfbb = (sprfbb)sprfeb.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
         sprqab = this;
      } else {
         sprfbb = (sprfbb)sprfeb.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
         sprqab = this;
      }

      return sprqab.spr_u201D_.spr_u232B__u203B_/* $VF was: spr⌫※ */(sprfbb);
   }

   @Override
   public byte[] spr_u2509_/* $VF was: spr┉ */(byte[] abyte) throws IllegalBlockSizeException, BadPaddingException {
      Object object = null;

      try {
         return this.spr_u201D_.spr_u2509_/* $VF was: spr┉ */(abyte);
      } catch (Exception exception) {
         exception.printStackTrace();
         return (byte[])object;
      }
   }

   @Override
   public byte[] spr_u250B_/* $VF was: spr┋ */(byte[] abyte) throws IllegalBlockSizeException, BadPaddingException {
      Object object = null;

      try {
         return this.spr_u201D_.spr_u250B_/* $VF was: spr┋ */(abyte);
      } catch (Exception exception) {
         exception.printStackTrace();
         return (byte[])object;
      }
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("p`xoTf^fmH~P");
   }

   public sprqab(sprlc sprlc, sprseb sprseb) {
      this.spr_u2031_ = sprlc;
      this.spr_u201D_ = sprseb;
   }

   @Override
   public void spr_u2328__u2046_/* $VF was: spr⌨⁆ */(Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      sprhgb sprhgb = sprfeb.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
      spraed spraed = new spraed(sprhgb, securerandom);
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201D_.spr_u2510_/* $VF was: spr┐ */(true, spraed);
      super.spr_u2020_ = this.spr_u201D_.spr_u2026_;
      super.spr_u2026_ = this.spr_u201D_.spr_u2020_;
   }
}
