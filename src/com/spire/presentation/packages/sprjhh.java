package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprjhh implements spril {
   public final sprshh spr_u201D_;
   public final int spr_u2031_;

   @Override
   public InputStream spr_u2018__u00AC_/* $VF was: spr‘¬ */(sprfhh sprfhh, InputStream inputstream) throws IOException {
      if (this.spr_u2031_ == 0) {
         OutputStream outputstream = this.spr_u201D_.spr_u2502__u233A_/* $VF was: spr│⌺ */();
         sprfhh.spr_u253E__u233A_/* $VF was: spr┾⌺ */(outputstream);
         outputstream.write(13);
         outputstream.write(10);
         return new sprdoe(inputstream, new sprgjh(sprshh.spr_u2546__u233A_/* $VF was: spr╆⌺ */(this.spr_u201D_), sprfhh, outputstream));
      } else {
         return inputstream;
      }
   }

   public sprjhh(sprshh sprshh, int i) {
      this.spr_u201D_ = sprshh;
      this.spr_u2031_ = i;
   }
}
