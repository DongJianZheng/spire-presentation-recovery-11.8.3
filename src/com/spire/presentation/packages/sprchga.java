package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprchga extends OutputStream {
   @Override
   public synchronized void write(int i) throws IOException {
      sprvsca.spr_u2524__u00AE_/* $VF was: spr┤® */(String.valueOf(i));
   }

   @Override
   public synchronized void write(byte[] abyte, int i, int j) throws IOException {
      sprvsca.spr_u2524__u00AE_/* $VF was: spr┤® */(new String(abyte, i, j));
   }

   @Override
   public void write(byte[] abyte) throws IOException {
      sprvsca.spr_u2524__u00AE_/* $VF was: spr┤® */(new String(abyte));
   }

   public sprchga(com.spire.presentation.packages.sprryfa arg0) {
      this();
   }

   private sprchga() {
      super();
   }
}
