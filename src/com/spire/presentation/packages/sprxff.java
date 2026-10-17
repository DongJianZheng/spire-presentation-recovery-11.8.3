package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PrivateKey;

public class sprxff implements PrivateKey, sprlg {
   private static final long spr_u203C_ = 1L;
   private transient spridn spr_u201D_;
   private transient sprcvf spr_u2031_;

   public sprxff(sprcvf sprcvf) {
      this.spr_u2031_ = sprcvf;
   }

   public sprxff(sprcom sprcom) throws IOException {
      this.spr_u2031__u2242_/* $VF was: spr‱≂ */(sprcom);
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */());
   }

   public sprcvf spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u2031_;
   }

   @Override
   public String getFormat() {
      return sprarg.spr_u2156__u201C_/* $VF was: spr⅖“ */("{mhu\b\u001e");
   }

   @Override
   public sprwg spr_u2157_/* $VF was: spr⅗ */() {
      return new sprpdf(new sprjzf(this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */(), this.spr_u2031_.spr_u2157_/* $VF was: spr⅗ */()));
   }

   @Override
   public sprgef spr_u2587__uFEFF__u2014_/* $VF was: spr▇﻿— */() {
      return sprgef.spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   @Override
   public byte[] getEncoded() {
      try {
         return sprwtf.spr_u2522__u222F_/* $VF was: spr┢∯ */(this.spr_u2031_, this.spr_u201D_).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public final String getAlgorithm() {
      return sprhgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("#M8T>^#6");
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprxff) {
         sprxff sprxff = (sprxff)object;
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */(), sprxff.spr_u2031_.spr_u2018_/* $VF was: spr‘ */());
      } else {
         return false;
      }
   }

   private void spr_u2031__u2242_(sprcom input) throws IOException {
         this.spr_u201D_ = input.spr_u2042_();
         this.spr_u2031_ = (sprcvf)sprhcg.spr_u2588__u222F_(input);
      }

}
