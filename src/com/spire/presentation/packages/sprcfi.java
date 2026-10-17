package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;

public class sprcfi extends spraci {
   @Override
   public AlgorithmParameters engineGenerateParameters() {
      byte[] abyte1 = new byte[32];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      }

      this.spr_u203C_.nextBytes(abyte);

      try {
         AlgorithmParameters algorithmparameters = this.spr_u2157__u233C_/* $VF was: spr⅗⌼ */(spridr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u0002%\t%\u0006v"));
         algorithmparameters.init(new IvParameterSpec(abyte));
         return algorithmparameters;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(
         sprpcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("oR\u0001NTMQRSIDY\u0001|MZNOHIIPq\\S\\LXUXSnQXB\u001dGRS\u001drU@^@Q\u0013\u001dQ\\S\\LXUXS\u001dFXOXS\\UTNS\u000f")
      );
   }
}
