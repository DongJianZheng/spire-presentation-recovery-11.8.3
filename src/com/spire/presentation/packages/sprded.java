package com.spire.presentation.packages;

public class sprded extends sprwed {
   @Override
   public byte[] spr_u258B__uFE3C_/* $VF was: spr▋︼ */() {
      byte[] abyte1 = new byte[8];
      boolean flag = true;
      byte[] abyte = abyte1;

      do {
         this.spr_u2031_.nextBytes(abyte);
         sprtdd.spr_u2509__u2030_/* $VF was: spr┉‰ */(abyte);
      } while (sprtdd.spr_u2545__uFE3C_/* $VF was: spr╅︼ */(abyte, 0));

      return abyte;
   }

   @Override
   public void spr_u250D_/* $VF was: spr┍ */(sprccb sprccb) {
      super.spr_u250D_/* $VF was: spr┍ */(sprccb);
      if (this.spr_u201D_ == 0 || this.spr_u201D_ == 7) {
         this.spr_u201D_ = 8;
      } else {
         if (this.spr_u201D_ != 8) {
            throw new IllegalArgumentException(sprxnc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005f\u0012\u0003*F8\u0003,V2WaA$\u0003w\u0017aA(W2\u0003-L/Do"));
         }
      }
   }
}
