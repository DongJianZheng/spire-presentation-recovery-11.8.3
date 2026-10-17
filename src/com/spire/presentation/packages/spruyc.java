package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class spruyc extends ByteArrayOutputStream {
   public final com.spire.presentation.packages.sprcad spr_u2031_;
   public void spr_u2556__uFE34_/* $VF was: spr╖︴ */(OutputStream outputstream) throws IOException {
      int i;
      sprzsc.spr_u253C__u2023_/* $VF was: spr┼‣ */(i = this.count - 2);
      sprzsc.spr_u2545__u2023_/* $VF was: spr╅‣ */(i, this.buf, 0);
      outputstream.write(this.buf, 0, this.count);
      this.buf = null;
   }

   public spruyc(sprcad sprcad) throws IOException {
      this.spr_u2031_ = sprcad;
      sprzsc.spr_u232E__u2023_/* $VF was: spr⌮‣ */(0, this);
   }
}
