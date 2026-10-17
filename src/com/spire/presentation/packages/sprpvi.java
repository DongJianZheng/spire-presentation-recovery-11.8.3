package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;

public class sprpvi extends spraci {
   private final int spr_u2031_;

   @Override
   public AlgorithmParameters engineGenerateParameters() {
      byte[] abyte1 = new byte[this.spr_u2031_];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      }

      this.spr_u203C_.nextBytes(abyte);

      try {
         AlgorithmParameters algorithmparameters = this.spr_u2157__u233C_/* $VF was: spr⅗⌼ */(sprgpa.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\fw\n\u0014i\u0011k"));
         algorithmparameters.init(new IvParameterSpec(abyte));
         return algorithmparameters;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }
   }

   public sprpvi(int i) {
      this.spr_u2031_ = i / 8;
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(
         sprdfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "/[AG\u0014D\u0011[\u0013@\u0004PAu\rS\u000eF\b@\tY1U\u0013U\fQ\u0015Q\u0013g\u0011Q\u0002\u0014\u0007[\u0013\u0014%g5aV\u0002S\u0000AD\u0000F\u0000Y\u0004@\u0004FAS\u0004Z\u0004F\u0000@\b[\u000f\u001a"
         )
      );
   }
}
