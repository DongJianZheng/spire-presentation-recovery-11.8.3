package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public abstract class sprkah implements sprcl {
   public sprsm spr_u2026_;
   public sprhxg spr_u203C_;
   public InputStream spr_u201D_;
   public sprxam spr_u2031_;

   public int spr_u201D_/* $VF was: spr” */() {
      throw new UnsupportedOperationException(sprtwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("6p,?+j(o7m,z<?u?7i=m*v<zxm=n-v*z<"));
   }

   public InputStream spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */() {
      return this.spr_u2031_.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */();
   }

   public boolean spr_u3020__u232B_/* $VF was: spr〠⌫ */() {
      return this.spr_u2031_ instanceof sproam;
   }

   public int spr_u250F_/* $VF was: spr┏ */() {
      throw new UnsupportedOperationException(sprnzja.spr_u2156__u201C_/* $VF was: spr⅖“ */("WyM6JcIfVdMs]6\u00146V`\\dK\u007f]s\u0019d\\gL\u007fKs]"));
   }

   public sprkah(sprxam sprxam) {
      this.spr_u2031_ = sprxam;
   }

   public boolean spr_u2508__u2042_/* $VF was: spr┈⁂ */() throws sprtqg, IOException {
      if (!this.spr_u3020__u232B_/* $VF was: spr〠⌫ */()) {
         throw new sprtqg(sprtwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("<~,~xq7kxv6k=x*v,fxo*p,z;k={v"));
      }

      sprkah sprkah = this;

      while (sprkah.spr_u201D_.read() >= 0) {
         sprkah = this;
      }

      int[] aint = this.spr_u203C_.spr_u2155__u232C_/* $VF was: spr⅕⌬ */();
      OutputStream outputstream = this.spr_u2026_.spr_u233C_/* $VF was: spr⌼ */();
      outputstream.write((byte)aint[0]);
      outputstream.write((byte)aint[1]);
      byte[] abyte;
      byte[] abyte2 = new byte[(abyte = this.spr_u2026_.spr_u2525_/* $VF was: spr┥ */()).length];
      byte b0 = 1;
      byte[] abyte1 = abyte2;

      int i;
      for (int j = i = 0; j != abyte1.length; j = i) {
         int k = i;
         b0 = (byte)aint[i + 2];
         i++;
         abyte1[k] = b0;
      }

      return sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(abyte, abyte1);
   }
}
