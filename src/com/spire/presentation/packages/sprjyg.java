package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public final class sprjyg implements sprbg {
   public final sprzu spr_u201C_;
   public final byte[] spr_u2018_;
   public final int spr_u2020_;
   public final int spr_u2026_;
   public final int spr_u203C_;
   public final byte[] spr_u201D_;
   public final sprtpk spr_u2031_;

   public sprjyg(sprzu sprzu, sprtpk sprtpk, byte[] abyte, int i, int j, int k, byte[] abyte1) {
      this.spr_u201C_ = sprzu;
      this.spr_u2031_ = sprtpk;
      this.spr_u2018_ = abyte;
      this.spr_u2026_ = i;
      this.spr_u2020_ = j;
      this.spr_u203C_ = k;
      this.spr_u201D_ = abyte1;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u201C_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u257C_/* $VF was: spr╼ */();
   }

   @Override
   public InputStream spr_u2508_/* $VF was: spr┈ */(InputStream inputstream) {
      try {
         return new sprgsg(true, inputstream, this.spr_u201C_, this.spr_u2031_, this.spr_u2018_, this.spr_u2026_, this.spr_u2020_, this.spr_u203C_, this.spr_u201D_);
      } catch (IOException ioexception) {
         throw sprvhf.spr_u2530__u222C_/* $VF was: spr┰∬ */(
            new StringBuilder()
               .insert(0, sprvzs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d;\t7\u00040H!\u0007u\u0007%\r;H&\u001c'\r4\u0005oH"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   @Override
   public sprsm spr_u2153__uFEFF__u2014_/* $VF was: spr⅓﻿— */() {
      return new sprzvg();
   }
}
