package com.spire.presentation.packages;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprhvd {
   private static final int spr_u203C_ = 32768;
   private final InputStream spr_u201D_;
   private final sprtzd spr_u2031_;

   public sprhvd(sprtzd sprtzd, InputStream inputstream, int i) {
      this.spr_u2031_ = sprtzd;
      this.spr_u201D_ = new sprmod(new BufferedInputStream(inputstream, i));
   }

   public sprtzd spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u2031_;
   }

   public sprhvd(String s, InputStream inputstream, int i) {
      this(new sprtzd(s), inputstream, i);
   }

   public sprhvd(sprtzd sprtzd, InputStream inputstream) {
      this(sprtzd, inputstream, 32768);
   }

   public InputStream spr_u232D__u21A0_/* $VF was: spr⌭↠ */() {
      return this.spr_u201D_;
   }

   public sprhvd(String s, InputStream inputstream) {
      this(new sprtzd(s), inputstream, 32768);
   }

   public sprhvd(InputStream inputstream) {
      this(sprm.spr_u2503_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), inputstream, 32768);
   }

   public void spr_u252E__u21A1_/* $VF was: spr┮↡ */() throws IOException {
      sprbsa.spr_u252D__u201D_/* $VF was: spr┭” */(this.spr_u201D_);
      this.spr_u201D_.close();
   }
}
