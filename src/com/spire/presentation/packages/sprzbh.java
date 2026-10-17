package com.spire.presentation.packages;

public class sprzbh implements sprvm {
   private final sprgf spr_u203C_;
   private final byte[] spr_u201D_;
   private final sprvm spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u201D_);
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      this.spr_u2031_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprbj);
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public byte[] spr_u2511_/* $VF was: spr┑ */() throws sprmml, sprddl {
      this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(this.spr_u201D_, 0);
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u201D_, 0, this.spr_u201D_.length);
      return this.spr_u2031_.spr_u2511_/* $VF was: spr┑ */();
   }

   @Override
   public boolean spr_u2505_/* $VF was: spr┅ */(byte[] abyte) {
      this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(this.spr_u201D_, 0);
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u201D_, 0, this.spr_u201D_.length);
      return this.spr_u2031_.spr_u2505_/* $VF was: spr┅ */(abyte);
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u203C_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   public sprzbh(sprvm sprvm, sprgf sprgf) {
      this.spr_u2031_ = sprvm;
      this.spr_u203C_ = sprgf;
      byte[] abyte = new byte[sprgf.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      this.spr_u201D_ = abyte;
   }
}
