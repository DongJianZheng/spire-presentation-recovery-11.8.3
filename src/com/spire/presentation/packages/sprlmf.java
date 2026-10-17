package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PrivateKey;

public class sprlmf implements PrivateKey, sprum {
   private transient sprybg spr_u203C_;
   private transient spridn spr_u201D_;
   private static final long spr_u2031_ = 1L;

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprlmf) {
         sprlmf sprlmf = (sprlmf)object;
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u203C_.spr_u2018_/* $VF was: spr‘ */(), sprlmf.spr_u203C_.spr_u2018_/* $VF was: spr‘ */());
      } else {
         return false;
      }
   }

   @Override
   public byte[] getEncoded() {
      try {
         return sprwtf.spr_u2522__u222F_/* $VF was: spr┢∯ */(this.spr_u203C_, this.spr_u201D_).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u203C_.spr_u2018_/* $VF was: spr‘ */());
   }

   @Override
   public final String getAlgorithm() {
      return sprsrf.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\"`%j(");
   }

   public sprlmf(sprybg sprybg) {
      this.spr_u203C_ = sprybg;
   }

   @Override
   public String getFormat() {
      return sprqbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("`Cs[\u00130");
   }

   @Override
   public sprpbf spr_u2587__uFEFF__u2014_/* $VF was: spr▇﻿— */() {
      return sprpbf.spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(this.spr_u203C_.spr_u25D1_/* $VF was: spr◑ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   public sprybg spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u203C_;
   }

   public sprlmf(sprcom sprcom) throws IOException {
      this.spr_u2031__u2242_/* $VF was: spr‱≂ */(sprcom);
   }

   private void spr_u2031__u2242_(sprcom input) throws IOException {
         this.spr_u201D_ = input.spr_u2042_();
         this.spr_u203C_ = (sprybg)sprhcg.spr_u2588__u222F_(input);
      }

}
