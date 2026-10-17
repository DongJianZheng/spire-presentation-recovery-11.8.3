package com.spire.presentation.packages;

import java.io.OutputStream;

public final class sprjeb implements sprha {
   public final sprfbe spr_u2026_;
   public final sprced spr_u203C_;
   public final sprtzd spr_u201D_;
   public final char[] spr_u2031_;

   @Override
   public sprije spr_u250C_/* $VF was: spr┌ */() {
      return new sprije(this.spr_u201D_, this.spr_u2026_);
   }

   public sprjeb(sprtzd sprtzd, sprfbe sprfbe, sprced sprced, char[] achar) {
      this.spr_u201D_ = sprtzd;
      this.spr_u2026_ = sprfbe;
      this.spr_u203C_ = sprced;
      this.spr_u2031_ = achar;
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return new sprzhd(this.spr_u203C_);
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      byte[] abyte1 = new byte[this.spr_u203C_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u203C_.spr_u257E_/* $VF was: spr╾ */(abyte, 0);
      return abyte;
   }

   @Override
   public spreya spr_u2447_/* $VF was: spr⑇ */() {
      return new spreya(this.spr_u250C_/* $VF was: spr┌ */(), sprbyca.spr_u2042__u2030_/* $VF was: spr⁂‰ */(this.spr_u2031_));
   }
}
