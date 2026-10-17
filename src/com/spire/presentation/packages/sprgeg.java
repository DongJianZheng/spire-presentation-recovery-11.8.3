package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprgeg implements sprii {
   private int spr_u201C_;
   private sprvxf spr_u2018_;
   private sprdbg spr_u2020_;
   private SecureRandom spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   @Override
   public sprsil spr_u2503_/* $VF was: spr┃ */() {
      byte[] abyte4 = new byte[this.spr_u2031_];
      boolean flag1 = true;
      byte[] abyte = abyte4;
      byte[] abyte3 = new byte[this.spr_u201D_];
      boolean flag = true;
      byte[] abyte1 = abyte3;
      byte[][] abyte2 = this.spr_u2018_.spr_u2591__u224C_/* $VF was: spr░≌ */(abyte, 0, abyte1, 0);
      sprbbg sprbbg = this.spr_u2020_.spr_u25D1_/* $VF was: spr◑ */();
      sprdwf sprdwf = new sprdwf(sprbbg, abyte2[1], abyte2[2], abyte2[3], abyte2[0]);
      sprpuf sprpuf = new sprpuf(sprbbg, abyte2[0]);
      return new sprsil(sprpuf, sprdwf);
   }

   @Override
   public void spr_u253A_/* $VF was: spr┺ */(sprgye sprgye) {
      this.spr_u2020_ = (sprdbg)sprgye;
      this.spr_u2026_ = sprgye.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      this.spr_u203C_ = ((sprdbg)sprgye).spr_u25D1_/* $VF was: spr◑ */().spr_u2538__u224C_/* $VF was: spr┸≌ */();
      this.spr_u201C_ = ((sprdbg)sprgye).spr_u25D1_/* $VF was: spr◑ */().spr_u232C__u224C_/* $VF was: spr⌬≌ */();
      this.spr_u2018_ = new sprvxf(this.spr_u203C_, this.spr_u201C_, this.spr_u2026_);
      int i = 1 << this.spr_u203C_;
      byte b0 = 8;
      sprgeg sprgeg;
      if (i == 1024) {
         b0 = 5;
         sprgeg = this;
      } else if (i != 256 && i != 512) {
         if (i == 64 || i == 128) {
            b0 = 7;
         }

         sprgeg = this;
      } else {
         b0 = 6;
         sprgeg = this;
      }

      sprgeg.spr_u2031_ = 1 + 14 * i / 8;
      this.spr_u201D_ = 1 + 2 * b0 * i / 8 + i;
   }
}
