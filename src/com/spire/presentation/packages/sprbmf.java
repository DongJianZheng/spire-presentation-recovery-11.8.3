package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PublicKey;

public class sprbmf implements PublicKey, sprgd {
   private static final long spr_u201D_ = 1L;
   private transient sprmzf spr_u2031_;

   private void spr_u258D__u222F_(sprvhm input) throws IOException {
      this.spr_u2031_ = (sprmzf)sprhyf.spr_u2536__u222F_(input);
   }

   @Override
   public byte[] getEncoded() {
      try {
         return sprrif.spr_u2535__u222F_/* $VF was: spr┵∯ */(this.spr_u2031_).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   public sprmzf spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u2031_;
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */());
   }

   @Override
   public String getFormat() {
      return sprhhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("n6\u0003(\u000f");
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprbmf) {
         sprbmf sprbmf = (sprbmf)object;
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */(), sprbmf.spr_u2031_.spr_u2018_/* $VF was: spr‘ */());
      } else {
         return false;
      }
   }

   public sprbmf(sprvhm sprvhm) throws IOException {
      this.spr_u258D__u222F_/* $VF was: spr▍∯ */(sprvhm);
   }

   public sprbmf(sprmzf sprmzf) {
      this.spr_u2031_ = sprmzf;
   }

   @Override
   public sprmhf spr_u2587__uFEFF__u2014_/* $VF was: spr▇﻿— */() {
      return sprmhf.spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   @Override
   public final String getAlgorithm() {
      return sprxuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZLsZs");
   }
}
