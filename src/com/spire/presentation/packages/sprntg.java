package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.InflaterInputStream;

public class sprntg extends InflaterInputStream {
   public final sprftg spr_u2031_;

   private boolean spr_u201D_;

   @Override
   public void fill() throws IOException {
      if (this.spr_u201D_) {
         throw new EOFException(sprsey.spr_u2156__u201C_/* $VF was: spr⅖“ */("{&K0^-M<K,\u000e-@,\u000e'Hht\u0001~hG&^=Zh]<\\-O%"));
      }

      this.len = this.in.read(this.buf, 0, this.buf.length);
      if (this.len == -1) {
         this.buf[0] = 0;
         this.len = 1;
         this.spr_u201D_ = true;
      }

      this.inf.setInput(this.buf, 0, this.len);
   }

   public sprntg(sprftg sprftg, InputStream inputstream) {
      super(inputstream);
      this.spr_u2031_ = sprftg;
      this.spr_u201D_ = false;
   }
}
