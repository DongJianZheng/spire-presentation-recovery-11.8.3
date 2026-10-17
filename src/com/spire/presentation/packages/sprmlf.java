package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PublicKey;

public class sprmlf implements PublicKey, sprum {
   private transient sprtvf spr_u201D_;
   private static final long spr_u2031_ = 1L;

   private void spr_u258D__u222F_(sprvhm input) throws IOException {
      this.spr_u201D_ = (sprtvf)sprhyf.spr_u2536__u222F_(input);
   }

   @Override
   public sprpbf spr_u2587__uFEFF__u2014_/* $VF was: spr▇﻿— */() {
      return sprpbf.spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */());
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprmlf) {
         sprmlf sprmlf = (sprmlf)object;
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */(), sprmlf.spr_u201D_.spr_u2018_/* $VF was: spr‘ */());
      } else {
         return false;
      }
   }

   @Override
   public final String getAlgorithm() {
      return sprrkp.spr_u2156__u201C_/* $VF was: spr⅖“ */("SP`WjZ");
   }

   public sprmlf(sprvhm sprvhm) throws IOException {
      this.spr_u258D__u222F_/* $VF was: spr▍∯ */(sprvhm);
   }

   public sprmlf(sprtvf sprtvf) {
      this.spr_u201D_ = sprtvf;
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
      return sprxlh.spr_u2156__u201C_/* $VF was: spr⅖“ */("?BR\\^");
   }

   public sprtvf spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u201D_;
   }
}
