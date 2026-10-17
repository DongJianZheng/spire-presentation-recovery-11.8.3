package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PrivateKey;

public class sprvlf implements PrivateKey, sprgd {
   private static final long spr_u203C_ = 1L;
   private transient sprtdg spr_u201D_;
   private transient spridn spr_u2031_;

   @Override
   public String getFormat() {
      return spryth.spr_u2156__u201C_/* $VF was: spr⅖“ */("AWRO2$");
   }

   public sprvlf(sprcom sprcom) throws IOException {
      this.spr_u2031__u2242_/* $VF was: spr‱≂ */(sprcom);
   }

   public sprvlf(sprtdg sprtdg) {
      this.spr_u201D_ = sprtdg;
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprvlf) {
         sprvlf sprvlf = (sprvlf)object;
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */(), sprvlf.spr_u201D_.spr_u2018_/* $VF was: spr‘ */());
      } else {
         return false;
      }
   }

   public sprtdg spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprmhf spr_u2587__uFEFF__u2014_/* $VF was: spr▇﻿— */() {
      return sprmhf.spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   @Override
   public byte[] getEncoded() {
      try {
         return sprwtf.spr_u2522__u222F_/* $VF was: spr┢∯ */(this.spr_u201D_, this.spr_u2031_).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public final String getAlgorithm() {
      return sprdbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("n^GHG");
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */());
   }

   private void spr_u2031__u2242_(sprcom input) throws IOException {
         this.spr_u2031_ = input.spr_u2042_();
         this.spr_u201D_ = (sprtdg)sprhcg.spr_u2588__u222F_(input);
      }

}
