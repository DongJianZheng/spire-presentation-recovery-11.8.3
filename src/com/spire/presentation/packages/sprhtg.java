package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public final class sprhtg implements sprbg {
   public final byte[] spr_u201C_;
   public final int spr_u2018_;
   public final int spr_u2020_;
   public final sprtpk spr_u2026_;
   public final byte[] spr_u203C_;
   public final int spr_u201D_;
   public final sprzu spr_u2031_;

   @Override
   public sprsm spr_u2153__uFEFF__u2014_/* $VF was: spr⅓﻿— */() {
      return new sprzvg();
   }

   public sprhtg(sprzu sprzu, sprtpk sprtpk, byte[] abyte, int i, int j, int k, byte[] abyte1) {
      this.spr_u2031_ = sprzu;
      this.spr_u2026_ = sprtpk;
      this.spr_u203C_ = abyte;
      this.spr_u2020_ = i;
      this.spr_u201D_ = j;
      this.spr_u2018_ = k;
      this.spr_u201C_ = abyte1;
   }

   @Override
   public InputStream spr_u2508_/* $VF was: spr┈ */(InputStream inputstream) {
      try {
         return new sprgsg(false, inputstream, this.spr_u2031_, this.spr_u2026_, this.spr_u203C_, this.spr_u2020_, this.spr_u201D_, this.spr_u2018_, this.spr_u201C_);
      } catch (IOException ioexception) {
         throw sprvhf.spr_u2530__u222C_/* $VF was: spr┰∬ */(
            new StringBuilder().insert(0, sprdxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("<N(B%EiT&\u0000&P,NiS=R,A$\u001ai")).append(ioexception.getMessage()).toString(),
            ioexception
         );
      }
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2031_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u257C_/* $VF was: spr╼ */();
   }
}
