package com.spire.presentation.packages;

public class sprhuf implements sprgm {
   private byte[] spr_u201D_;
   private sprvxf spr_u2031_;

   @Override
   public boolean spr_u2506_/* $VF was: spr┆ */(byte[] abyte, byte[] abyte1) {
      if (abyte1[0] != (byte)(48 + this.spr_u2031_.spr_u2020_)) {
         return false;
      }

      byte[] abyte4 = new byte[this.spr_u2031_.spr_u201D_];
      boolean flag = true;
      byte[] abyte2 = abyte4;
      abyte4 = new byte[abyte1.length - this.spr_u2031_.spr_u201D_ - 1];
      flag = true;
      byte[] abyte3 = abyte4;
      System.arraycopy(abyte1, 1, abyte2, 0, this.spr_u2031_.spr_u201D_);
      System.arraycopy(abyte1, this.spr_u2031_.spr_u201D_ + 1, abyte3, 0, abyte1.length - this.spr_u2031_.spr_u201D_ - 1);
      return this.spr_u2031_.spr_u251A__u224C_/* $VF was: spr┚≌ */(false, abyte3, abyte2, abyte, this.spr_u201D_, 0) == 0;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (i) {
         if (sprbj instanceof sprbgk) {
            sprdwf sprdwf = (sprdwf)((sprbgk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
            this.spr_u201D_ = sprdwf.spr_u2018_/* $VF was: spr‘ */();
            this.spr_u2031_ = new sprvxf(
               sprdwf.spr_u25D1_/* $VF was: spr◑ */().spr_u2538__u224C_/* $VF was: spr┸≌ */(),
               sprdwf.spr_u25D1_/* $VF was: spr◑ */().spr_u232C__u224C_/* $VF was: spr⌬≌ */(),
               ((sprbgk)sprbj).spr_u257D__u2046_/* $VF was: spr╽⁆ */()
            );
         } else {
            sprdwf sprdwfx = (sprdwf)sprbj;
            this.spr_u201D_ = ((sprdwf)sprbj).spr_u2018_/* $VF was: spr‘ */();
            this.spr_u2031_ = new sprvxf(
               sprdwfx.spr_u25D1_/* $VF was: spr◑ */().spr_u2538__u224C_/* $VF was: spr┸≌ */(),
               sprdwfx.spr_u25D1_/* $VF was: spr◑ */().spr_u232C__u224C_/* $VF was: spr⌬≌ */(),
               sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */()
            );
         }
      } else {
         sprpuf sprpuf = (sprpuf)sprbj;
         this.spr_u201D_ = sprpuf.spr_u2507__u2046_/* $VF was: spr┇⁆ */();
         this.spr_u2031_ = new sprvxf(
            sprpuf.spr_u25D1_/* $VF was: spr◑ */().spr_u2538__u224C_/* $VF was: spr┸≌ */(),
            sprpuf.spr_u25D1_/* $VF was: spr◑ */().spr_u232C__u224C_/* $VF was: spr⌬≌ */(),
            sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */()
         );
      }
   }

   @Override
   public byte[] spr_u2476_/* $VF was: spr⑶ */(byte[] abyte) {
      byte[] abyte2 = new byte[this.spr_u2031_.spr_u2031_];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      return this.spr_u2031_.spr_u250E__u2247_/* $VF was: spr┎≇ */(false, abyte1, abyte, 0, abyte.length, this.spr_u201D_, 0);
   }
}
