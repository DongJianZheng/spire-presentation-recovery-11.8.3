package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

public class sprhsg extends InflaterInputStream {
   public final sprftg spr_u201D_;

   private boolean spr_u2031_;

   public sprhsg(sprftg sprftg, InputStream inputstream, Inflater inflater) {
      super(inputstream, inflater);
      this.spr_u201D_ = sprftg;
      this.spr_u2031_ = false;
   }

   @Override
   public void fill() throws IOException {
      if (this.spr_u2031_) {
         throw new EOFException(spraqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("l=\\+I6Z'\\7\u00196W7\u0019<_sc\u001aisP=I&MsJ'K6X>"));
      }

      this.len = this.in.read(this.buf, 0, this.buf.length);
      if (this.len == -1) {
         this.buf[0] = 0;
         this.len = 1;
         this.spr_u2031_ = true;
      }

      this.inf.setInput(this.buf, 0, this.len);
   }
}
