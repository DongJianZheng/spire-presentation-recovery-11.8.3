package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprexa extends OutputStream {
   private sprta spr_u2031_;

   @Override
   public void write(byte[] abyte) throws IOException {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
   }

   public boolean spr_u2519_/* $VF was: spr┙ */(byte[] abyte) {
      return this.spr_u2031_.spr_u2505_/* $VF was: spr┅ */(abyte);
   }

   public sprexa(sprta sprta) {
      this.spr_u2031_ = sprta;
   }

   @Override
   public void write(int i) throws IOException {
      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   public byte[] spr_u2046_/* $VF was: spr⁆ */() throws sprvmd {
      return this.spr_u2031_.spr_u2511_/* $VF was: spr┑ */();
   }
}
