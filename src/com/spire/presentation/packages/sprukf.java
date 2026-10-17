package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PrivateKey;

public class sprukf implements PrivateKey, sprdf {
   private transient sprczf spr_u203C_;
   private static final long spr_u201D_ = 1L;
   private transient spridn spr_u2031_;

   @Override
   public final String getAlgorithm() {
      return sprgraa.spr_u2156__u201C_/* $VF was: spr⅖“ */("O`Sa");
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u203C_.spr_u2018_/* $VF was: spr‘ */());
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprukf) {
         sprukf sprukf = (sprukf)object;
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u203C_.spr_u2018_/* $VF was: spr‘ */(), sprukf.spr_u203C_.spr_u2018_/* $VF was: spr‘ */());
      } else {
         return false;
      }
   }

   public sprukf(sprcom sprcom) throws IOException {
      this.spr_u2031__u2242_/* $VF was: spr‱≂ */(sprcom);
   }

   @Override
   public sprccf spr_u2587__uFEFF__u2014_/* $VF was: spr▇﻿— */() {
      return sprccf.spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(this.spr_u203C_.spr_u25D1_/* $VF was: spr◑ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   public sprukf(sprczf sprczf) {
      this.spr_u203C_ = sprczf;
   }

   @Override
   public byte[] getEncoded() {
      try {
         return sprwtf.spr_u2522__u222F_/* $VF was: spr┢∯ */(this.spr_u203C_, this.spr_u2031_).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   public sprczf spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u203C_;
   }

   @Override
   public String getFormat() {
      return sprgraa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u007fBg\"\f");
   }

   private void spr_u2031__u2242_(sprcom input) throws IOException {
         this.spr_u2031_ = input.spr_u2042_();
         this.spr_u203C_ = (sprczf)sprhcg.spr_u2588__u222F_(input);
      }

}
