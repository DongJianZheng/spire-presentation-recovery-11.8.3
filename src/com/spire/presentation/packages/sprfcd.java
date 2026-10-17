package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class sprfcd extends ByteArrayOutputStream {
   public final com.spire.presentation.packages.sprkxc spr_u2031_;
   public void spr_u232D__u2023_/* $VF was: spr⌭‣ */() throws IOException {
      int i;
      sprzsc.spr_u222B__u2023_/* $VF was: spr∫‣ */(i = this.count - 4);
      sprzsc.spr_u258B__u2023_/* $VF was: spr▋‣ */(i, this.buf, 1);
      this.spr_u2031_.spr_u252C__u2023_/* $VF was: spr┬‣ */(this.buf, 0, this.count);
      this.buf = null;
   }

   public sprfcd(sprkxc sprkxc, short i, int j) throws IOException {
      super(j + 4);
      this.spr_u2031_ = sprkxc;
      sprzsc.spr_u2159__u2023_/* $VF was: spr⅙‣ */((short)i, this);
      this.count += 3;
   }

   public sprfcd(sprkxc sprkxc, short i) throws IOException {
      this(sprkxc, (short)i, 60);
   }
}
