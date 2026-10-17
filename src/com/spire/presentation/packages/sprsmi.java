package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;

public class sprsmi extends spraci {
   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      throw new InvalidAlgorithmParameterException(
         sprvzb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "C\u0017-\u000bx\b}\u0017\u007f\fh\u001c-9a\u001fb\nd\fe\u0015]\u0019\u007f\u0019`\u001dy\u001d\u007f+}\u001dnXk\u0017\u007fXN9^,8X}\u0019\u007f\u0019`\u001dy\u001d\u007fXj\u001dc\u001d\u007f\u0019y\u0011b\u0016#"
         )
      );
   }

   @Override
   public AlgorithmParameters engineGenerateParameters() {
      byte[] abyte1 = new byte[8];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      }

      this.spr_u203C_.nextBytes(abyte);

      try {
         AlgorithmParameters algorithmparameters = this.spr_u2157__u233C_/* $VF was: spr⅗⌼ */(sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cy\flj"));
         algorithmparameters.init(new IvParameterSpec(abyte));
         return algorithmparameters;
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }
   }
}
