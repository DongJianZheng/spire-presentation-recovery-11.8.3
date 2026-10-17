package com.spire.presentation.packages;

import java.io.IOException;

public class sprcnf implements sprnm {
   private transient sprkeg spr_u2026_;
   private static final long spr_u203C_ = 1L;
   private transient String spr_u201D_;
   private transient byte[] spr_u2031_;

   private void spr_u258D__u222F_(sprvhm input) throws IOException {
      this.spr_u322F__u20E0__u222F_((sprkeg)sprhyf.spr_u2536__u222F_(input));
   }

   private void spr_u322F__u20E0__u222F_(sprkeg value) {
      this.spr_u2026_ = value;
      this.spr_u201D_ = sprkoe.spr_u2543__u201D_(value.spr_u25D1_().spr_u232D__uFEFF__u2014_());
   }

   @Override
   public sprqbf spr_u2587__uFEFF__u2014_/* $VF was: spr▇﻿— */() {
      return sprqbf.spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(this.spr_u2026_.spr_u25D1_/* $VF was: spr◑ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.getEncoded());
   }

   public sprkeg spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u2026_;
   }

   public sprcnf(sprvhm sprvhm) throws IOException {
      this.spr_u258D__u222F_/* $VF was: spr▍∯ */(sprvhm);
   }

   @Override
   public String getFormat() {
      return sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u0000\\\u001eP");
   }

   @Override
   public byte[] getEncoded() {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = sprxbf.spr_u222F__u2242_/* $VF was: spr∯≂ */(this.spr_u2026_);
      }

      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   @Override
   public final String getAlgorithm() {
      return this.spr_u201D_;
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprcnf) {
         sprcnf sprcnf = (sprcnf)object;
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.getEncoded(), sprcnf.getEncoded());
      } else {
         return false;
      }
   }

   public sprcnf(sprkeg sprkeg) {
      this.spr_u322F__u20E0__u222F_/* $VF was: spr㈯⃠∯ */(sprkeg);
   }
}
