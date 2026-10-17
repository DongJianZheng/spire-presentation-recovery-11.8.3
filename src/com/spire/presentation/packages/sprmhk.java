package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprmhk implements sprrs {
   private final boolean spr_u2031_;

   @Override
   public spryye spr_u2328__uFEFF__u2014_/* $VF was: spr⌨﻿— */(InputStream inputstream) throws IOException {
      int i = this.spr_u2031_ ? 32 : 56;
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprkqe.spr_u2542__u201D_/* $VF was: spr╂” */(inputstream, abyte, 0, abyte.length);
      return this.spr_u2031_ ? new sprwgk(abyte, 0) : new sprlnk(abyte, 0);
   }

   public sprmhk(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }
}
