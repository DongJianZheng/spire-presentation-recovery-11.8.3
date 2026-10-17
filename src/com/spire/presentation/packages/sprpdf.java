package com.spire.presentation.packages;

import java.io.IOException;

public class sprpdf implements sprwg {
   private static final long spr_u201D_ = 1L;
   private transient sprjzf spr_u2031_;

   private void spr_u258D__u222F_(sprvhm input) throws IOException {
      this.spr_u2031_ = (sprjzf)sprhyf.spr_u2536__u222F_(input);
   }

   public sprbj spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u2031_;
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
   public final String getAlgorithm() {
      return sprdtr.spr_u2156__u201C_/* $VF was: spr⅖“ */("e>~'x-eE");
   }

   @Override
   public sprgef spr_u2587__uFEFF__u2014_/* $VF was: spr▇﻿— */() {
      return sprgef.spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */());
   }

   @Override
   public String getFormat() {
      return sprxan.spr_u2156__u201C_/* $VF was: spr⅖“ */("%AH_D");
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprpdf) {
         sprpdf sprpdf = (sprpdf)object;
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */(), sprpdf.spr_u2031_.spr_u2018_/* $VF was: spr‘ */());
      } else {
         return false;
      }
   }

   public sprpdf(sprjzf sprjzf) {
      this.spr_u2031_ = sprjzf;
   }

   public sprpdf(sprvhm sprvhm) throws IOException {
      this.spr_u258D__u222F_/* $VF was: spr▍∯ */(sprvhm);
   }
}
