package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;

public class spruyj extends SignatureSpi {
   private sprtci spr_u2026_;
   private final sprrr spr_u203C_ = new sprdki();
   private final sprhpk spr_u201D_;
   private AlgorithmParameters spr_u2031_;

   public spruyj(sprhpk sprhpk) {
      this.spr_u201D_ = sprhpk;
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      return this.spr_u201D_.spr_u2505_/* $VF was: spr┅ */(abyte);
   }

   @Override
   public void engineSetParameter(AlgorithmParameterSpec algorithmparameterspec) throws InvalidAlgorithmParameterException {
      if (algorithmparameterspec instanceof sprtci) {
         this.spr_u2026_ = (sprtci)algorithmparameterspec;
      } else {
         throw new InvalidAlgorithmParameterException(
            sprlhca.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\f3\u001b\u007f1\u0012P\u000f\u0003-\u00032\u0007+\u0007-1/\u0007<B,\u0017/\u00120\u0010+\u0007;")
         );
      }
   }

   @Override
   public void engineUpdate(byte[] abyte, int i, int j) throws SignatureException {
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public void engineInitSign(PrivateKey privatekey) throws InvalidKeyException {
      sprbj sprbj = sprqpj.spr_u222B__u2046_/* $VF was: spr∫⁆ */(privatekey);
      if (this.appRandom != null) {
         sprbj = new sprbgk(sprbj, this.appRandom);
      }

      if (this.spr_u2026_ != null) {
         boolean flag = true;
         this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, new sprgnk(sprbj, this.spr_u2026_.spr_u2544__u00B6_/* $VF was: spr╄¶ */()));
      } else {
         this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
      }
   }

   @Override
   public void engineUpdate(byte i) throws SignatureException {
      this.spr_u201D_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public void engineInitVerify(PublicKey publickey) throws InvalidKeyException {
      sprbj sprbj = sprdbk.spr_u215A__u2046_/* $VF was: spr⅚⁆ */(publickey);
      if (this.spr_u2026_ != null) {
         sprbj = new sprgnk(sprbj, this.spr_u2026_.spr_u2544__u00B6_/* $VF was: spr╄¶ */());
      }

      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprbj);
   }

   @Override
   public void engineSetParameter(String s, Object object) {
      throw new UnsupportedOperationException(
         spryio.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u001dD\u001aM\u0016p\u0016W#B\u0001B\u001eF\u0007F\u0001\u0003\u0006M\u0000V\u0003S\u001cQ\u0007F\u0017")
      );
   }

   @Override
   public Object engineGetParameter(String s) {
      throw new UnsupportedOperationException(
         sprlhca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00071\u00056\f:%:\u0016\u000f\u0003-\u00032\u0007+\u0007-B*\f,\u0017/\u00120\u0010+\u0007;")
      );
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      try {
         return this.spr_u201D_.spr_u2511_/* $VF was: spr┑ */();
      } catch (sprmml sprmml) {
         throw new SignatureException(
            new StringBuilder()
               .insert(
                  0,
                  spryio.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u001dB\u0011O\u0016\u0003\u0007LS@\u0001F\u0012W\u0016\u0003\u0000J\u0014M\u0012W\u0006Q\u0016\u0019S")
               )
               .append(sprmml.getMessage())
               .toString()
         );
      }
   }

   @Override
   public AlgorithmParameters engineGetParameters() {
      spruyj spruyj;
      if (this.spr_u2031_ == null && this.spr_u2026_ != null) {
         try {
            this.spr_u2031_ = this.spr_u203C_.spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(sprlhca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f1\f"));
            this.spr_u2031_.init(this.spr_u2026_);
         } catch (Exception exception) {
            throw new RuntimeException(exception.toString());
         }

         spruyj = this;
      } else {
         spruyj = this;
      }

      return spruyj.spr_u2031_;
   }
}
