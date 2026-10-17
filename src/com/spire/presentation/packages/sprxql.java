package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprxql extends OutputStream {
   private sprzu spr_u2031_;

   @Override
   public void write(int i) throws IOException {
      this.spr_u2031_.spr_u2555_/* $VF was: spr╕ */((byte)i);
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u2031_.spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(abyte, i, j);
   }

   public sprxql(sprzu sprzu) {
      this.spr_u2031_ = sprzu;
   }
}
