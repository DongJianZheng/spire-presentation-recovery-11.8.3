package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;

public class sprrzc implements sprpi {
   private sprzmd spr_u2031_;

   public sprrzc(sprzmd sprzmd) {
      this.spr_u2031_ = sprzmd;
   }

   @Override
   public sprhgb spr_u2328__uFEFF__u2014_/* $VF was: spr⌨﻿— */(InputStream inputstream) throws IOException {
      byte[] abyte1 = new byte[(this.spr_u2031_.spr_u2523__u2046_/* $VF was: spr┣⁆ */().bitLength() + 7) / 8];
      boolean flag = true;
      byte[] abyte = abyte1;
      inputstream.read(abyte, 0, abyte.length);
      return new sprmgd(new BigInteger(1, abyte), this.spr_u2031_);
   }
}
