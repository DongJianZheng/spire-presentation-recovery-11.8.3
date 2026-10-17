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

public class sprxpf extends sprnsf implements sprdl, sprhl {
   private sprdff spr_u203C_;
   private sprgf spr_u201D_;
   private ByteArrayOutputStream spr_u2031_ = new ByteArrayOutputStream();

   @Override
   public int spr_u215F__u2046_/* $VF was: spr⅟⁆ */(int i) {
      return 0;
   }

   @Override
   public byte[] spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u2031_.write(abyte, i, j);
      byte[] abyte1 = new byte[0];
      boolean flag = true;
      return abyte1;
   }

   @Override
   public byte[] spr_u2543__u2013_(byte[] arg0, int arg1, int arg2) throws javax.crypto.BadPaddingException {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprxpf)(this)).spr_u2449_((byte[])(arg0), (int)(arg1), (int)(arg2));
      java.io.ByteArrayOutputStream recoveredValue1 = ((com.spire.presentation.packages.sprxpf)(this)).spr_u2031_;
      byte[] recoveredValue2 = ((java.io.ByteArrayOutputStream)(recoveredValue1)).toByteArray();
      byte[] recoveredValue3 = recoveredValue2;
      java.io.ByteArrayOutputStream recoveredValue4 = ((com.spire.presentation.packages.sprxpf)(this)).spr_u2031_;
      ((java.io.ByteArrayOutputStream)(recoveredValue4)).reset();
      int recoveredValue5 = ((com.spire.presentation.packages.sprxkf)(this)).spr_u201D_;
      if (recoveredValue5 != 1) {
         int recoveredValue6 = ((com.spire.presentation.packages.sprxkf)(this)).spr_u201D_;
         if (recoveredValue6 != 2) {
            return (byte[])(null);
         } else {
            try {
               com.spire.presentation.packages.sprdff recoveredValue7 = ((com.spire.presentation.packages.sprxpf)(this)).spr_u203C_;
               byte[] recoveredValue8 = ((com.spire.presentation.packages.sprdff)(recoveredValue7)).spr_u2509_((byte[])(recoveredValue3));
               return (byte[])(recoveredValue8);
            } catch (com.spire.presentation.packages.sprull recoveredValue9) {
               javax.crypto.BadPaddingException recoveredValue12 = new javax.crypto.BadPaddingException((java.lang.String)((((com.spire.presentation.packages.sprull)(recoveredValue9)).getMessage())));
               throw recoveredValue12;
            }
         }
      } else {
         com.spire.presentation.packages.sprdff recoveredValue13 = ((com.spire.presentation.packages.sprxpf)(this)).spr_u203C_;
         byte[] recoveredValue14 = ((com.spire.presentation.packages.sprdff)(recoveredValue13)).spr_u250B_((byte[])(recoveredValue3));
         return (byte[])(recoveredValue14);
      }
   }

   public sprxpf(sprgf sprgf, sprdff sprdff) {
      this.spr_u201D_ = sprgf;
      this.spr_u203C_ = sprdff;
      this.spr_u2031_ = new ByteArrayOutputStream();
   }

   @Override
   public int spr_u2583__u2046_/* $VF was: spr▃⁆ */(int i) {
      return 0;
   }

   @Override
   public void spr_u2328__u2046_/* $VF was: spr⌨⁆ */(Key key, AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidKeyException, InvalidAlgorithmParameterException {
      spryye spryye = spryjf.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
      sprbgk sprbgk = new sprbgk(spryye, securerandom);
      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbgk);
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u0011T\u001ex\u0017r\u0017A\u001dx\u001ce\u0011y\u0017g\u0013}1x\u0002y\u0017c");
   }

   @Override
   public void spr_u3004__u2020_/* $VF was: spr〄† */(Key key, AlgorithmParameterSpec algorithmparameterspec) throws InvalidKeyException, InvalidAlgorithmParameterException {
      spryye spryye = spryjf.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, spryye);
   }

   @Override
   public int spr_u246B__u2046_/* $VF was: spr⑫⁆ */(Key key) throws InvalidKeyException {
      sprkze sprkze;
      sprxpf sprxpf;
      if (key instanceof PublicKey) {
         sprkze = (sprkze)spryjf.spr_u215A__u2046_/* $VF was: spr⅚⁆ */((PublicKey)key);
         sprxpf = this;
      } else {
         sprkze = (sprkze)spryjf.spr_u222B__u2046_/* $VF was: spr∫⁆ */((PrivateKey)key);
         sprxpf = this;
      }

      return sprxpf.spr_u203C_.spr_u2553__u222D_/* $VF was: spr╓∭ */(sprkze);
   }
}
