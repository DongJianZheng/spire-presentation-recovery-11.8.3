package com.spire.presentation.packages;

import java.io.IOException;
import java.io.Writer;

public final class sprizp extends Writer {
   private final Appendable spr_u201D_;
   private final sprfyp spr_u2031_ = new sprfyp();

   @Override
   public void write(char[] achar, int i, int j) throws IOException {
      this.spr_u2031_.spr_u2031_ = achar;
      this.spr_u201D_.append(this.spr_u2031_, i, i + j);
   }

   @Override
   public void flush() {
   }

   @Override
   public void close() {
   }

   public sprizp(Appendable appendable) {
      this.spr_u201D_ = appendable;
   }

   @Override
   public void write(int i) throws IOException {
      this.spr_u201D_.append((char)i);
   }
}
