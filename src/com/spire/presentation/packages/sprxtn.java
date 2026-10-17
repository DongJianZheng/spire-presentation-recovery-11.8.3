package com.spire.presentation.packages;

@sprtea
public class sprxtn extends sprjun {
   private sprvkp spr_u201D_;
   private byte[] spr_u2031_;

   public sprxtn(spreen spreen, byte[] abyte) {
      this(spreen, abyte, 0, abyte.length);
   }

   @Override
   public void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) {
      byte[] abyte2 = new byte[sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(j, 4192)];
      boolean flag = true;
      byte[] abyte1 = abyte2;

      for (int l = j; l > 0; l = j) {
         int k = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(j, abyte1.length);
         this.spr_u201D_.spr_u2326__u244A_/* $VF was: spr⌦⑊ */(abyte, i, k, abyte1, 0);
         super.spr_u233C_/* $VF was: spr⌼ */().spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte1, 0, k);
         j -= k;
         i += k;
      }
   }

   @Override
   public void spr_u00AE__u2503_/* $VF was: spr®┃ */(byte i) {
      this.spr_u2031_[0] = (byte)i;
      this.spr_u215F__u00A9_/* $VF was: spr⅟© */(this.spr_u2031_, 0, 1);
   }

   public sprxtn(spreen spreen, byte[] abyte, int i, int j) {
      super(spreen);
      byte[] abyte1 = new byte[1];
      boolean flag = true;
      this.spr_u2031_ = abyte1;
      this.spr_u201D_ = new sprvkp();
      this.spr_u201D_.spr_u2153__u2520_/* $VF was: spr⅓┠ */(abyte, i, j);
   }
}
