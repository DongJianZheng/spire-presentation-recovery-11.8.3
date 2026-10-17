package com.spire.presentation.packages;

import java.io.OutputStream;

public final class sprgng implements sprsf {
   public final sprlem spr_u2026_;
   public final char[] spr_u203C_;
   public final sprfwk spr_u201D_;
   public final sprqrm spr_u2031_;

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return new sprddm(this.spr_u2026_, this.spr_u2031_);
   }

   public sprgng(sprlem sprlem, sprqrm sprqrm, sprfwk sprfwk, char[] achar) {
      this.spr_u2026_ = sprlem;
      this.spr_u2031_ = sprqrm;
      this.spr_u201D_ = sprfwk;
      this.spr_u203C_ = achar;
   }

   @Override
   public sprnfg spr_u2447_/* $VF was: spr⑇ */() {
      return new sprnfg(this.spr_u250C_/* $VF was: spr┌ */(), sprbvk.spr_u2042__u2030_/* $VF was: spr⁂‰ */(this.spr_u203C_));
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      byte[] abyte1 = new byte[this.spr_u201D_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u201D_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      return abyte;
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return new sprdwk(this.spr_u201D_);
   }
}
