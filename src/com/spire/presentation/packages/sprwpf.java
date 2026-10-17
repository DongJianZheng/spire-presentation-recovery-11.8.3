package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PrivateKey;

public class sprwpf implements PrivateKey, spreo {
   private transient spridn spr_u203C_;
   private transient sprmag spr_u201D_;
   private static final long spr_u2031_ = 1L;

   public sprmag spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u201D_;
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */());
   }

   @Override
   public sprjaf spr_u2587__uFEFF__u2014_/* $VF was: spr▇﻿— */() {
      return sprjaf.spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprwpf) {
         sprwpf sprwpf = (sprwpf)object;
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */(), sprwpf.spr_u201D_.spr_u2018_/* $VF was: spr‘ */());
      } else {
         return false;
      }
   }

   @Override
   public byte[] getEncoded() {
      try {
         return sprwtf.spr_u2522__u222F_/* $VF was: spr┢∯ */(this.spr_u201D_, this.spr_u203C_).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   public sprwpf(sprcom sprcom) throws IOException {
      this.spr_u2031__u2242_/* $VF was: spr‱≂ */(sprcom);
   }

   @Override
   public String getFormat() {
      return sprkgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z^IF)-");
   }

   public sprwpf(sprmag sprmag) {
      this.spr_u201D_ = sprmag;
   }

   @Override
   public final String getAlgorithm() {
      return sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\nZ");
   }

   private void spr_u2031__u2242_(sprcom input) throws IOException {
         this.spr_u203C_ = input.spr_u2042_();
         this.spr_u201D_ = (sprmag)sprhcg.spr_u2588__u222F_(input);
      }

}
