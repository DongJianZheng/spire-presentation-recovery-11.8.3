package com.spire.presentation.packages;

public class sprreg {
   public final sprstf[] spr_u203C_;
   public final byte[] spr_u201D_;
   public final byte[] spr_u2031_;

   public sprreg(sprqag sprqag) {
      byte[] abyte1 = new byte[32];
      boolean flag2 = true;
      this.spr_u2031_ = abyte1;
      byte[] abyte = new byte[sprudg.spr_u2531__u2242_/* $VF was: spr┱≂ */(sprqag.spr_u2018_ * 2)];
      boolean flag1 = true;
      this.spr_u201D_ = abyte;
      sprstf[] asprstf1 = new sprstf[sprqag.spr_u2018_];
      boolean flag = true;
      this.spr_u203C_ = asprstf1;

      int i;
      for (int k = i = 0; k < this.spr_u203C_.length; k = i) {
         sprstf[] asprstf = this.spr_u203C_;
         int j = i;
         sprstf sprstf = new sprstf(sprqag);
         i++;
         asprstf[j] = sprstf;
      }
   }
}
