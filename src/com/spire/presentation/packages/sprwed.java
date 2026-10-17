package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprwed {
   public int spr_u201D_;
   public SecureRandom spr_u2031_;

   public byte[] spr_u258B__uFE3C_/* $VF was: spr▋︼ */() {
      byte[] abyte1 = new byte[this.spr_u201D_];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2031_.nextBytes(abyte);
      return abyte;
   }

   public void spr_u250D_/* $VF was: spr┍ */(sprccb sprccb) {
      this.spr_u2031_ = sprccb.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      this.spr_u201D_ = (sprccb.spr_u251B__u2046_/* $VF was: spr┛⁆ */() + 7) / 8;
   }
}
