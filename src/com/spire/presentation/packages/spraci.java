package com.spire.presentation.packages;

import java.security.AlgorithmParameterGeneratorSpi;
import java.security.AlgorithmParameters;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;

public abstract class spraci extends AlgorithmParameterGeneratorSpi {
   public SecureRandom spr_u203C_;
   public int spr_u201D_;
   private final sprrr spr_u2031_ = new sprdki();

   public final AlgorithmParameters spr_u2157__u233C_/* $VF was: spr⅗⌼ */(String s) throws NoSuchAlgorithmException, NoSuchProviderException {
      return this.spr_u2031_.spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */(s);
   }

   public spraci() {
      this.spr_u201D_ = 1024;
   }

   @Override
   public void engineInit(int i, SecureRandom securerandom) {
      this.spr_u201D_ = i;
      this.spr_u203C_ = securerandom;
   }
}
