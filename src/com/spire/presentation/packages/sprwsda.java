package com.spire.presentation.packages;

import java.io.InputStream;

public final class sprwsda extends InputStream {
   public spreen spr_u2031_;

   @Override
   public long skip(long i) {
      long j = this.spr_u2031_.spr_u25A6_/* $VF was: spr▦ */();
      return this.spr_u2031_.spr_u2509__u2502_/* $VF was: spr┉│ */(i, 1) - j;
   }

   @Override
   public void close() {
      this.spr_u2031_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   @Override
   public int read(byte[] abyte, int i, int j) {
      if (j == 0) {
         return 0;
      }

      int k;
      return (k = this.spr_u2031_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, j)) == 0 ? -1 : k;
   }

   @Override
   public int available() {
      return (int)(this.spr_u2031_.spr_u2031__u2013_/* $VF was: spr‱– */() - this.spr_u2031_.spr_u25A6_/* $VF was: spr▦ */());
   }

   public sprwsda(spreen spreen) {
      this.spr_u2031_ = spreen;
   }

   @Override
   public int read() {
      return this.spr_u2031_.spr_u2501__u00A9_/* $VF was: spr━© */();
   }
}
