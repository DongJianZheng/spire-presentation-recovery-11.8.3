package com.spire.presentation.packages;

import java.security.SecureRandom;

public class spryle extends SecureRandom {
   public int spr_u201D_;
   public byte[] spr_u2031_;

   @Override
   public void nextBytes(byte[] abyte) {
      System.arraycopy(this.spr_u2031_, this.spr_u201D_, abyte, 0, abyte.length);
      this.spr_u201D_ += abyte.length;
   }

   public spryle() {
      super(null, new sprqle());
      Object object = null;
      this.spr_u2031_ = sprfqe.spr_u250A__u201D_/* $VF was: spr┊” */(sprjgka.spr_u2156__u201C_/* $VF was: spr⅖“ */("RrRqRpRw\u0004%\u0004%\u0004%\u0004%RvRuRtR{SrSrSrSr"));
      this.spr_u201D_ = 0;
   }
}
