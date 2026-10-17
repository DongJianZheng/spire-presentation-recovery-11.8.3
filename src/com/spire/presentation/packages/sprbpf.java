package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PrivateKey;

public class sprbpf implements PrivateKey, sprio {
   private transient spridn spr_u203C_;
   private static final long spr_u201D_ = 1L;
   private transient sprmuf spr_u2031_;

   public sprmuf spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u2031_;
   }

   @Override
   public final String getAlgorithm() {
      return sprxik.spr_u2156__u201C_/* $VF was: spr⅖“ */("r)n(p-n\u0014Q\u0018");
   }

   @Override
   public sprmbf spr_u2587__uFEFF__u2014_/* $VF was: spr▇﻿— */() {
      return sprmbf.spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   @Override
   public byte[] getEncoded() {
      try {
         return sprwtf.spr_u2522__u222F_/* $VF was: spr┢∯ */(this.spr_u2031_, this.spr_u203C_).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   public sprbpf(sprcom sprcom) throws IOException {
      this.spr_u2031__u2242_/* $VF was: spr‱≂ */(sprcom);
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */());
   }

   public sprbpf(sprmuf sprmuf) {
      this.spr_u2031_ = sprmuf;
   }

   @Override
   public String getFormat() {
      return sprolj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\u007f\u000fgo\f");
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprbpf) {
         sprbpf sprbpf = (sprbpf)object;
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */(), sprbpf.spr_u2031_.spr_u2018_/* $VF was: spr‘ */());
      } else {
         return false;
      }
   }

   private void spr_u2031__u2242_(sprcom input) throws IOException {
         this.spr_u203C_ = input.spr_u2042_();
         this.spr_u2031_ = (sprmuf)sprhcg.spr_u2588__u222F_(input);
      }

}
