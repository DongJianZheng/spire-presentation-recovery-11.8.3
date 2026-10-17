package com.spire.presentation.packages;

import java.security.SecureRandom;
import java.security.SecureRandomSpi;

public class spraaj extends SecureRandomSpi {
   private static final SecureRandom spr_u2031_ = sprvcj.spr_u2103__u233C_/* $VF was: spr℃⌼ */(false);

   @Override
   public void engineNextBytes(byte[] abyte) {
      spr_u2031_.nextBytes(abyte);
   }

   @Override
   public byte[] engineGenerateSeed(int i) {
      return spr_u2031_.generateSeed(i);
   }

   @Override
   public void engineSetSeed(byte[] abyte) {
      spr_u2031_.setSeed(abyte);
   }
}
