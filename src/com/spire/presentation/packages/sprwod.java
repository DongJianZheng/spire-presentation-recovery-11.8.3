package com.spire.presentation.packages;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprwod extends FilterInputStream {
   public final sprrqd spr_u2031_;

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      int k;
      if ((k = this.in.read(abyte, i, j)) >= 0) {
         sprrqd.spr_u258C__u21A1_/* $VF was: spr▌↡ */(this.spr_u2031_).spr_u233C_/* $VF was: spr⌼ */().write(abyte, i, k);
      }

      return k;
   }

   public sprwod(sprrqd sprrqd, InputStream inputstream) {
      super(inputstream);
      this.spr_u2031_ = sprrqd;
   }

   @Override
   public int read() throws IOException {
      int i;
      if ((i = this.in.read()) >= 0) {
         sprrqd.spr_u258C__u21A1_/* $VF was: spr▌↡ */(this.spr_u2031_).spr_u233C_/* $VF was: spr⌼ */().write(i);
      }

      return i;
   }
}
