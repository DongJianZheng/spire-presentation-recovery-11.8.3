package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;

public class sprtei extends spraci {
   @Override
   public AlgorithmParameters engineGenerateParameters() {
      byte[] abyte1 = new byte[16];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      }

      this.spr_u203C_.nextBytes(abyte);

      try {
         AlgorithmParameters algorithmparameters = this.spr_u2157__u233C_/* $VF was: spr⅗⌼ */(sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("]i9"));
         algorithmparameters.init(new IvParameterSpec(abyte));
         return algorithmparameters;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(
         sprjze.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "7LYP\fS\tL\u000bW\u001cGYb\u0015D\u0016Q\u0010W\u0011N)B\u000bB\u0014F\rF\u000bp\tF\u001a\u0003\u001fL\u000b\u0003+`O\u0003\tB\u000bB\u0014F\rF\u000b\u0003\u001eF\u0017F\u000bB\rJ\u0016MW"
         )
      );
   }
}
