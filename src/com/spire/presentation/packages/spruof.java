package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PrivateKey;

public class spruof implements PrivateKey, sprxh {
   private static final long spr_u203C_ = 1L;
   private transient spridn spr_u201D_;
   private transient sprfhg spr_u2031_;

   @Override
   public byte[] getEncoded() {
      try {
         return sprwtf.spr_u2522__u222F_/* $VF was: spr┢∯ */(this.spr_u2031_, this.spr_u201D_).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public sprehf spr_u2587__uFEFF__u2014_/* $VF was: spr▇﻿— */() {
      return sprehf.spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   @Override
   public String getFormat() {
      return spryeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("$m7uW\u001e");
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */());
   }

   public spruof(sprfhg sprfhg) {
      this.spr_u2031_ = sprfhg;
   }

   @Override
   public final String getAlgorithm() {
      return sprsno.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u007fiw");
   }

   public sprfhg spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof spruof) {
         spruof spruof = (spruof)object;
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */(), spruof.spr_u2031_.spr_u2018_/* $VF was: spr‘ */());
      } else {
         return false;
      }
   }

   public spruof(sprcom sprcom) throws IOException {
      this.spr_u2031__u2242_/* $VF was: spr‱≂ */(sprcom);
   }

   private void spr_u2031__u2242_(sprcom input) throws IOException {
         this.spr_u201D_ = input.spr_u2042_();
         this.spr_u2031_ = (sprfhg)sprhcg.spr_u2588__u222F_(input);
      }

}
