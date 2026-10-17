package com.spire.presentation.packages;

public class sprhxf extends sprsag implements sprgf {
   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      byte[] abyte2 = new byte[32];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u222E__u2243_/* $VF was: spr∮≃ */(abyte1);
      spr_u250A__u2243_/* $VF was: spr┊≃ */(abyte1, 0, this.spr_u2026_, 0, abyte, i, 32);
      this.spr_u2504_/* $VF was: spr┄ */();
      return abyte.length;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      super.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return spraie.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002:8:!:\u0019vxn|");
   }

   public sprhxf(sprgxf sprgxf) {
      this.spr_u2031_ = sprgxf.spr_u2031_;
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (this.spr_u203C_ > 32 - j) {
         throw new IllegalArgumentException(
            sprwvd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "Z\u000eZ\u0000BAG\u000f^\u0014ZAM\u0000@\u000fA\u0015\u000e\u0003KAC\u000e\\\u0004\u000e\u0015F\u0000@A\u001dS\u000e\u0003W\u0015K\u0012"
            )
         );
      }

      System.arraycopy(abyte, i, this.spr_u2026_, this.spr_u203C_, j);
      this.spr_u203C_ += j;
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return 32;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      if (this.spr_u203C_ > 31) {
         throw new IllegalArgumentException(spraie.spr_u2156__u201C_/* $VF was: spr⅖“ */("/%/+7j2$+?/j8+5$4>{(>j6%)/{>3+5jhx{(\">>9"));
      }

      this.spr_u2026_[this.spr_u203C_++] = (byte)i;
   }
}
