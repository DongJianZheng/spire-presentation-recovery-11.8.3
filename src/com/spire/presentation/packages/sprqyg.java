package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprqyg extends OutputStream {
   private sprgf spr_u2031_;

   @Override
   public void write(byte[] abyte) throws IOException {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
   }

   public sprqyg(sprgf sprgf) {
      this.spr_u2031_ = sprgf;
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public void write(int i) throws IOException {
      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }
}
