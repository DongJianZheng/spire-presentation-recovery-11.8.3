package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PrivateKey;

public class sprnlf implements PrivateKey, sprod {
   private transient spridn spr_u203C_;
   private transient sprxxf spr_u201D_;
   private static final long spr_u2031_ = 1L;

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */());
   }

   public sprnlf(sprxxf sprxxf) {
      this.spr_u201D_ = sprxxf;
   }

   @Override
   public String getFormat() {
      return sprwgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u001eI\u0006)m");
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprnlf) {
         sprnlf sprnlf = (sprnlf)object;
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */(), sprnlf.spr_u201D_.spr_u2018_/* $VF was: spr‘ */());
      } else {
         return false;
      }
   }

   public sprnlf(sprcom sprcom) throws IOException {
      this.spr_u2031__u2242_/* $VF was: spr‱≂ */(sprcom);
   }

   @Override
   public spruff spr_u2587__uFEFF__u2014_/* $VF was: spr▇﻿— */() {
      return spruff.spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   @Override
   public final String getAlgorithm() {
      return sprlhk.spr_u2156__u201C_/* $VF was: spr⅖“ */("nYrXl]rdMh");
   }

   public sprxxf spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u201D_;
   }

   @Override
   public byte[] getEncoded() {
      try {
         return sprwtf.spr_u2522__u222F_/* $VF was: spr┢∯ */(this.spr_u201D_, this.spr_u203C_).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   private void spr_u2031__u2242_(sprcom input) throws IOException {
         this.spr_u203C_ = input.spr_u2042_();
         this.spr_u201D_ = (sprxxf)sprhcg.spr_u2588__u222F_(input);
      }

}
