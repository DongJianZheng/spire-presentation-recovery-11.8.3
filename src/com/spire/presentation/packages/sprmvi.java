package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;

public class sprmvi extends spraci {
   public RC2ParameterSpec spr_u2031_ = null;

   @Override
   public AlgorithmParameters engineGenerateParameters() {
      if (this.spr_u2031_ == null) {
         byte[] abyte1 = new byte[8];
         boolean flag = true;
         byte[] abyte = abyte1;
         if (this.spr_u203C_ == null) {
            this.spr_u203C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
         }

         this.spr_u203C_.nextBytes(abyte);

         try {
            AlgorithmParameters algorithmparameters1 = this.spr_u2157__u233C_/* $VF was: spr⅗⌼ */("RC2");
            algorithmparameters1.init(new IvParameterSpec(abyte));
            return algorithmparameters1;
         } catch (Exception exception) {
            throw new RuntimeException(exception.getMessage());
         }
      } else {
         try {
            AlgorithmParameters algorithmparameters;
            (algorithmparameters = this.spr_u2157__u233C_/* $VF was: spr⅗⌼ */("RC2")).init(this.spr_u2031_);
            return algorithmparameters;
         } catch (Exception exception1) {
            throw new RuntimeException(exception1.getMessage());
         }
      }
   }

   @Override
   public void engineInit(AlgorithmParameterSpec algorithmparameterspec, SecureRandom securerandom) throws InvalidAlgorithmParameterException {
      if (algorithmparameterspec instanceof RC2ParameterSpec) {
         this.spr_u2031_ = (RC2ParameterSpec)algorithmparameterspec;
      } else {
         throw new InvalidAlgorithmParameterException(
            sprujaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "%%K9\u001e:\u001b%\u0019>\u000e.K\u000b\u0007-\u00048\u0002>\u0003';+\u0019+\u0006/\u001f/\u0019\u0019\u001b/\bj\r%\u0019j9\tYj\u001b+\u0019+\u0006/\u001f/\u0019j\f/\u0005/\u0019+\u001f#\u0004$E"
            )
         );
      }
   }
}
