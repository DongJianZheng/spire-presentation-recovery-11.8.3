package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;

public class sprwpk implements sprrs {
   private sprwsk spr_u2031_;

   public sprwpk(sprwsk sprwsk) {
      this.spr_u2031_ = sprwsk;
   }

   @Override
   public spryye spr_u2328__uFEFF__u2014_/* $VF was: spr⌨﻿— */(InputStream inputstream) throws IOException {
      byte[] abyte1 = new byte[(this.spr_u2031_.spr_u2523__u2046_/* $VF was: spr┣⁆ */().bitLength() + 7) / 8];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprkqe.spr_u2542__u201D_/* $VF was: spr╂” */(inputstream, abyte, 0, abyte.length);
      return new sprryk(new BigInteger(1, abyte), this.spr_u2031_);
   }
}
