package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;

public class sprmif extends sprnsf implements sprdl, sprhl {
   private ByteArrayOutputStream spr_u203C_;
   private sprcbf spr_u201D_;
   private sprgf spr_u2031_;

   @Override
   public void spr_u3004__u2020_/* $VF was: spr〄† */(Key key, AlgorithmParameterSpec algorithmparameterspec) throws InvalidKeyException, InvalidAlgorithmParameterException {
      spryye spryye = spryjf.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, spryye);
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return sprcoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("9Y1V\u001d_\u0017_2O\u001eS\u0007[\u001fS7S\u0004R\u0011H");
   }

   @Override
   public void spr_u2328__u2046_/* $VF was: spr⌨⁆ */(Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      spryye spryye = spryjf.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
      sprbgk sprbgk = new sprbgk(spryye, securerandom);
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbgk);
   }

   @Override
   public int spr_u215F__u2046_/* $VF was: spr⅟⁆ */(int i) {
      return 0;
   }

   public sprmif(sprgf sprgf, sprcbf sprcbf) {
      this.spr_u2031_ = sprgf;
      this.spr_u201D_ = sprcbf;
      this.spr_u203C_ = new ByteArrayOutputStream();
   }

   @Override
   public byte[] spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u203C_.write(abyte, i, j);
      byte[] abyte1 = new byte[0];
      boolean flag = true;
      return abyte1;
   }

   @Override
   public int spr_u246B__u2046_/* $VF was: spr⑫⁆ */(Key key) throws InvalidKeyException {
      sprkze sprkze;
      sprmif sprmif;
      if (key instanceof PublicKey) {
         sprkze = (sprkze)spryjf.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
         sprmif = this;
      } else {
         sprkze = (sprkze)spryjf.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
         sprmif = this;
      }

      return sprmif.spr_u201D_.spr_u2553__u222D_/* $VF was: spr╓∭ */(sprkze);
   }

   @Override
   public int spr_u2583__u2046_/* $VF was: spr▃⁆ */(int i) {
      return 0;
   }

   @Override
   public byte[] spr_u2543__u2013_(byte[] arg0, int arg1, int arg2) throws javax.crypto.BadPaddingException {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprmif)(this)).spr_u2449_((byte[])(arg0), (int)(arg1), (int)(arg2));
      java.io.ByteArrayOutputStream recoveredValue1 = ((com.spire.presentation.packages.sprmif)(this)).spr_u203C_;
      byte[] recoveredValue2 = ((java.io.ByteArrayOutputStream)(recoveredValue1)).toByteArray();
      byte[] recoveredValue3 = recoveredValue2;
      java.io.ByteArrayOutputStream recoveredValue4 = ((com.spire.presentation.packages.sprmif)(this)).spr_u203C_;
      ((java.io.ByteArrayOutputStream)(recoveredValue4)).reset();
      int recoveredValue5 = ((com.spire.presentation.packages.sprxkf)(this)).spr_u201D_;
      if (!(recoveredValue5 != 1)) {
         com.spire.presentation.packages.sprcbf recoveredValue6 = ((com.spire.presentation.packages.sprmif)(this)).spr_u201D_;
         byte[] recoveredValue7 = ((com.spire.presentation.packages.sprcbf)(recoveredValue6)).spr_u250B_((byte[])(recoveredValue3));
         return (byte[])(recoveredValue7);
      }
      int recoveredValue8 = ((com.spire.presentation.packages.sprxkf)(this)).spr_u201D_;
      if (!(recoveredValue8 != 2)) {
         try {
            com.spire.presentation.packages.sprcbf recoveredValue9 = ((com.spire.presentation.packages.sprmif)(this)).spr_u201D_;
            byte[] recoveredValue10 = ((com.spire.presentation.packages.sprcbf)(recoveredValue9)).spr_u2509_((byte[])(recoveredValue3));
            return (byte[])(recoveredValue10);
         } catch (com.spire.presentation.packages.sprull recoveredValue11) {
            javax.crypto.BadPaddingException recoveredValue14 = new javax.crypto.BadPaddingException((java.lang.String)((((com.spire.presentation.packages.sprull)(recoveredValue11)).getMessage())));
            throw recoveredValue14;
         }
      }
      java.lang.IllegalStateException recoveredValue18 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprzye.spr_u2156__u201C_((java.lang.String)(("=]#]'D&\u0013%\\,VhZ&\u0013,\\\u000eZ&R$"))))));
      throw recoveredValue18;
   }
}
