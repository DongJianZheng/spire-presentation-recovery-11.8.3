package com.spire.presentation.packages;

public class sprmwf extends sprsag implements sprgf {
   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      byte[] abyte2 = new byte[64];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u215E__u2242_/* $VF was: spr⅞≂ */(abyte1);
      spr_u250A__u2243_/* $VF was: spr┊≃ */(abyte1, 8, this.spr_u2026_, 8, abyte, i, 8);
      spr_u250A__u2243_/* $VF was: spr┊≃ */(abyte1, 24, this.spr_u2026_, 24, abyte, i + 8, 16);
      spr_u250A__u2243_/* $VF was: spr┊≃ */(abyte1, 48, this.spr_u2026_, 48, abyte, i + 24, 8);
      this.spr_u2504_/* $VF was: spr┄ */();
      return abyte1.length;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      if (this.spr_u203C_ > 63) {
         throw new IllegalArgumentException(
            spruin.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\nl\u0004tEq\u000bh\u0010lE{\u0004v\u000bw\u00118\u0007}Eu\nj\u00008\u0011p\u0004vE.Q8\u0007a\u0011}\u0016")
         );
      }

      this.spr_u2026_[this.spr_u203C_++] = (byte)i;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprvei.spr_u2156__u201C_/* $VF was: spr⅖“ */("N2t2m2U~3b4");
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      super.spr_u2504_/* $VF was: spr┄ */();
   }

   public sprmwf(sprgxf sprgxf) {
      this.spr_u201D_ = sprgxf.spr_u201D_;
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (this.spr_u203C_ > 64 - j) {
         throw new IllegalArgumentException(
            spruin.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\nl\u0004tEq\u000bh\u0010lE{\u0004v\u000bw\u00118\u0007}Eu\nj\u00008\u0011p\u0004vE.Q8\u0007a\u0011}\u0016")
         );
      }

      System.arraycopy(abyte, i, this.spr_u2026_, this.spr_u203C_, j);
      this.spr_u203C_ += j;
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return 32;
   }
}
