package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PublicKey;

public class sprhrf implements PublicKey, sprod {
   private transient sprpwf spr_u201D_;
   private static final long spr_u2031_ = 1L;

   private void spr_u258D__u222F_(sprvhm input) throws IOException {
      this.spr_u201D_ = (sprpwf)sprhyf.spr_u2536__u222F_(input);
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
   public spruff spr_u2587__uFEFF__u2014_/* $VF was: spr▇﻿— */() {
      return spruff.spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */());
   }

   public sprpwf spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u201D_;
   }

   public sprhrf(sprvhm sprvhm) throws IOException {
      this.spr_u258D__u222F_/* $VF was: spr▍∯ */(sprvhm);
   }

   @Override
   public String getFormat() {
      return sprsvda.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u000e\u001f\u0010\u0013");
   }

   @Override
   public final String getAlgorithm() {
      return sprazaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d\u0006\u0001\u0007\u001f\u0002\u0001;>7");
   }

   public sprhrf(sprpwf sprpwf) {
      this.spr_u201D_ = sprpwf;
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprhrf) {
         sprhrf sprhrf = (sprhrf)object;
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */(), sprhrf.spr_u201D_.spr_u2018_/* $VF was: spr‘ */());
      } else {
         return false;
      }
   }
}
