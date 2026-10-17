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

public class sprltf extends sprhqf implements sprdl, sprhl {
   private spreff spr_u2031_;

   @Override
   public void spr_u3004__u2020_/* $VF was: spr〄† */(Key key, AlgorithmParameterSpec algorithmparameterspec) throws InvalidKeyException, InvalidAlgorithmParameterException {
      spryye spryye = sprppf.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
      this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, spryye);
      super.spr_u2026_ = this.spr_u2031_.spr_u2026_;
      super.spr_u2020_ = this.spr_u2031_.spr_u2031_;
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return sprlya.spr_u2156__u201C_/* $VF was: spr⅖“ */("KWCXoQeQV\u007fEg");
   }

   @Override
   public int spr_u246B__u2046_/* $VF was: spr⑫⁆ */(Key key) throws InvalidKeyException {
      sprvcf sprvcf;
      sprltf sprltf;
      if (key instanceof PublicKey) {
         sprvcf = (sprvcf)sprppf.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
         sprltf = this;
      } else {
         sprvcf = (sprvcf)sprppf.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
         sprltf = this;
      }

      return sprltf.spr_u2031_.spr_u253A__u222E_/* $VF was: spr┺∮ */(sprvcf);
   }

   @Override
   public byte[] spr_u2509_/* $VF was: spr┉ */(byte[] abyte) throws IllegalBlockSizeException, BadPaddingException {
      Object object = null;

      try {
         return this.spr_u2031_.spr_u2509_/* $VF was: spr┉ */(abyte);
      } catch (Exception exception) {
         throw new IllegalBlockSizeException(exception.getMessage());
      }
   }

   public sprltf(spreff spreff) {
      this.spr_u2031_ = spreff;
   }

   @Override
   public byte[] spr_u250B_/* $VF was: spr┋ */(byte[] abyte) throws IllegalBlockSizeException, BadPaddingException {
      Object object = null;

      try {
         return this.spr_u2031_.spr_u250B_/* $VF was: spr┋ */(abyte);
      } catch (Exception exception) {
         throw new IllegalBlockSizeException(exception.getMessage());
      }
   }

   @Override
   public void spr_u2328__u2046_/* $VF was: spr⌨⁆ */(Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      spryye spryye = sprppf.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
      sprbgk sprbgk = new sprbgk(spryye, securerandom);
      this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbgk);
      super.spr_u2026_ = this.spr_u2031_.spr_u2026_;
      super.spr_u2020_ = this.spr_u2031_.spr_u2031_;
   }
}
