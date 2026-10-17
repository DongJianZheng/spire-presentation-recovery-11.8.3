package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;

public class sprzwd implements sprha {
   public final byte[] spr_u2026_;
   public final sprgse spr_u201D_;
   public final sprsxd spr_u2031_;

   public ByteArrayOutputStream spr_u203C_;

   @Override
   public spreya spr_u2447_/* $VF was: spr⑇ */() {
      return new spreya(this.spr_u250C_/* $VF was: spr┌ */(), this.spr_u2026_);
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      try {
         return sprsxd.spr_u2018__u21AE_/* $VF was: spr‘↮ */(this.spr_u2031_).spr_u258E__uFEFF__u2014_/* $VF was: spr▎﻿— */(this.spr_u2026_, this.spr_u203C_.toByteArray());
      } catch (sprzod sprzod) {
         throw new sprzza(
            new StringBuilder()
               .insert(0, sprokk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u007f\tb\u001as\u0003h\u0004'\tf\u0006d\u001fk\u000bs\u0003i\r'\u0007f\t=J"))
               .append(sprzod.getMessage())
               .toString(),
            sprzod
         );
      }
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u203C_;
   }

   @Override
   public sprije spr_u250C_/* $VF was: spr┌ */() {
      return new sprije(sprsd.spr_u2046_, this.spr_u201D_);
   }

   public sprzwd(sprsxd sprsxd, sprgse sprgse, byte[] abyte) {
      this.spr_u2031_ = sprsxd;
      this.spr_u201D_ = sprgse;
      this.spr_u2026_ = abyte;
      this.spr_u203C_ = new ByteArrayOutputStream();
   }
}
