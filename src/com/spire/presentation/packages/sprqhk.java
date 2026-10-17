package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprqhk extends OutputStream {
   public final sprgf spr_u201D_;
   public final sprunk spr_u2031_;

   @Override
   public void write(byte[] abyte) throws IOException {
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
   }

   @Override
   public void write(int i) throws IOException {
      this.spr_u201D_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u201D_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   public sprqhk(sprunk sprunk, sprgf sprgf) {
      this.spr_u2031_ = sprunk;
      this.spr_u201D_ = sprgf;
   }
}
