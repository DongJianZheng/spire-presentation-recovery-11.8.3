package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PublicKey;

public class sprhtf implements PublicKey, sprsn {
   private static final long spr_u201D_ = 1L;
   private transient sprwig spr_u2031_;

   private void spr_u258D__u222F_(sprvhm input) throws IOException {
      this.spr_u2031_ = (sprwig)sprhyf.spr_u2536__u222F_(input);
   }

   public sprhtf(sprvhm sprvhm) throws IOException {
      this.spr_u258D__u222F_/* $VF was: spr▍∯ */(sprvhm);
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprhtf) {
         sprhtf sprhtf = (sprhtf)object;
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */(), sprhtf.spr_u2031_.spr_u2018_/* $VF was: spr‘ */());
      } else {
         return false;
      }
   }

   public sprhtf(sprwig sprwig) {
      this.spr_u2031_ = sprwig;
   }

   @Override
   public String getFormat() {
      return sprfzk.spr_u2156__u201C_/* $VF was: spr⅖“ */("=gPy\\");
   }

   @Override
   public byte[] getEncoded() {
      try {
         return sprrif.spr_u2535__u222F_/* $VF was: spr┵∯ */(this.spr_u2031_).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public sprwwe spr_u2587__uFEFF__u2014_/* $VF was: spr▇﻿— */() {
      return sprwwe.spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   @Override
   public final String getAlgorithm() {
      return sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003[\nW");
   }

   public sprwig spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u2031_;
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */());
   }
}
