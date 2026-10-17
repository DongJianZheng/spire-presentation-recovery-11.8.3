package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PublicKey;

public class sprzsf implements PublicKey, sprio {
   private transient sprhbg spr_u201D_;
   private static final long spr_u2031_ = 1L;

   private void spr_u258D__u222F_(sprvhm input) throws IOException {
      this.spr_u201D_ = (sprhbg)sprhyf.spr_u2536__u222F_(input);
   }

   @Override
   public byte[] getEncoded() {
      try {
         return sprrif.spr_u2535__u222F_/* $VF was: spr┵∯ */(this.spr_u201D_).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public String getFormat() {
      return sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\u0015S\u000b_");
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */());
   }

   public sprzsf(sprhbg sprhbg) {
      this.spr_u201D_ = sprhbg;
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprzsf) {
         sprzsf sprzsf = (sprzsf)object;
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */(), sprzsf.spr_u201D_.spr_u2018_/* $VF was: spr‘ */());
      } else {
         return false;
      }
   }

   public sprhbg spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u201D_;
   }

   @Override
   public final String getAlgorithm() {
      return sprcmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("sGoFqCozPv");
   }

   @Override
   public sprmbf spr_u2587__uFEFF__u2014_/* $VF was: spr▇﻿— */() {
      return sprmbf.spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   public sprzsf(sprvhm sprvhm) throws IOException {
      this.spr_u258D__u222F_/* $VF was: spr▍∯ */(sprvhm);
   }
}
