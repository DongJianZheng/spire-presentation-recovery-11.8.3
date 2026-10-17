package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PublicKey;

public class sprlbf implements PublicKey, sprue {
   private static final long spr_u201D_ = 1L;
   private transient sprlvf spr_u2031_;

   private void spr_u258D__u222F_(sprvhm input) throws IOException {
      this.spr_u2031_ = (sprlvf)sprhyf.spr_u2536__u222F_(input);
   }

   @Override
   public final String getAlgorithm() {
      return sprvei.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u0012D\u0016T");
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprlbf) {
         sprlbf sprlbf = (sprlbf)object;
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */(), sprlbf.spr_u2031_.spr_u2018_/* $VF was: spr‘ */());
      } else {
         return false;
      }
   }

   public sprlbf(sprlvf sprlvf) {
      this.spr_u2031_ = sprlvf;
   }

   public sprlbf(sprvhm sprvhm) throws IOException {
      this.spr_u258D__u222F_/* $VF was: spr▍∯ */(sprvhm);
   }

   @Override
   public String getFormat() {
      return sprxno.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u0000T\u001eX");
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */());
   }

   @Override
   public byte[] getEncoded() {
      try {
         return sprrif.spr_u2535__u222F_/* $VF was: spr┵∯ */(this.spr_u2031_).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   public sprlvf spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprvdf spr_u2587__uFEFF__u2014_/* $VF was: spr▇﻿— */() {
      return sprvdf.spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }
}
