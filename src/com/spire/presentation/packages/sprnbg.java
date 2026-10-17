package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprnbg implements sprii {
   private SecureRandom spr_u201D_;
   private sprnag spr_u2031_;

   @Override
   public sprsil spr_u2503_/* $VF was: spr┃ */() {
      sprtff sprtff;
      byte[] abyte6 = new byte[(sprtff = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u201D_).spr_u250F__u222E_/* $VF was: spr┏∮ */()];
      boolean flag1 = true;
      byte[] abyte = abyte6;
      this.spr_u201D_.nextBytes(abyte);
      spruuf spruuf = new sprhwf(sprtff).spr_u2242__u224B_/* $VF was: spr≂≋ */(abyte);
      byte[] abyte1 = spruuf.spr_u2031_;
      abyte6 = new byte[sprtff.spr_u21C6__u222E_/* $VF was: spr⇆∮ */()];
      flag1 = true;
      byte[] abyte2 = abyte6;
      byte[] abyte3;
      System.arraycopy(abyte3 = spruuf.spr_u201D_, 0, abyte2, 0, abyte3.length);
      byte[] abyte5 = new byte[sprtff.spr_u2109__u222D_/* $VF was: spr℉∭ */()];
      boolean flag = true;
      byte[] abyte4 = abyte5;
      this.spr_u201D_.nextBytes(abyte4);
      System.arraycopy(abyte4, 0, abyte2, sprtff.spr_u251B__u222D_/* $VF was: spr┛∭ */(), abyte4.length);
      return new sprsil(new sprsdg(this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */(), abyte1), new sprczf(this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */(), abyte2));
   }

   @Override
   public void spr_u253A_/* $VF was: spr┺ */(sprgye sprgye) {
      this.spr_u2031_ = (sprnag)sprgye;
      this.spr_u201D_ = sprgye.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
   }
}
