package com.spire.presentation.packages;

public class spried extends sprded {
   @Override
   public byte[] spr_u258B__uFE3C_/* $VF was: spr▋︼ */() {
      byte[] abyte1 = new byte[this.spr_u201D_];
      boolean flag = true;
      byte[] abyte = abyte1;

      do {
         this.spr_u2031_.nextBytes(abyte);
         sprlhd.spr_u2509__u2030_/* $VF was: spr┉‰ */(abyte);
      } while (sprlhd.spr_u2122__uFE3C_/* $VF was: spr™︼ */(abyte, 0, abyte.length));

      return abyte;
   }

   @Override
   public void spr_u250D_/* $VF was: spr┍ */(sprccb sprccb) {
      this.spr_u2031_ = sprccb.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      this.spr_u201D_ = (sprccb.spr_u251B__u2046_/* $VF was: spr┛⁆ */() + 7) / 8;
      if (this.spr_u201D_ == 0 || this.spr_u201D_ == 21) {
         this.spr_u201D_ = 24;
      } else if (this.spr_u201D_ == 14) {
         this.spr_u201D_ = 16;
      } else {
         if (this.spr_u201D_ != 24 && this.spr_u201D_ != 16) {
            throw new IllegalArgumentException(sprned.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005^\u0012~%~ap$bav4h5;#~a*x)at3;p)y;#r5haw.u&5"));
         }
      }
   }
}
