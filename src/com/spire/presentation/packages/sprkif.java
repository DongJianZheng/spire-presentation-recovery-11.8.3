package com.spire.presentation.packages;

import java.io.IOException;

public class sprkif implements sprpn {
   private transient byte[] spr_u2026_;
   private static final long spr_u203C_ = 1L;
   private transient sprpuf spr_u201D_;
   private transient String spr_u2031_;

   private void spr_u258D__u222F_(sprvhm input) throws IOException {
      this.spr_u257F__u222F_((sprpuf)sprhyf.spr_u2536__u222F_(input));
   }

   private void spr_u257F__u222F_(sprpuf value) {
      this.spr_u201D_ = value;
      this.spr_u2031_ = sprkoe.spr_u2543__u201D_(value.spr_u25D1_().spr_u232D__uFEFF__u2014_());
   }

   @Override
   public spruxe spr_u2587__uFEFF__u2014_/* $VF was: spr▇﻿— */() {
      return spruxe.spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprkif) {
         sprkif sprkif = (sprkif)object;
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.getEncoded(), sprkif.getEncoded());
      } else {
         return false;
      }
   }

   public sprpuf spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u201D_;
   }

   public sprkif(sprpuf sprpuf) {
      this.spr_u257F__u222F_/* $VF was: spr╿∯ */(sprpuf);
   }

   @Override
   public final String getAlgorithm() {
      return this.spr_u2031_;
   }

   public sprkif(sprvhm sprvhm) throws IOException {
      this.spr_u258D__u222F_/* $VF was: spr▍∯ */(sprvhm);
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.getEncoded());
   }

   @Override
   public String getFormat() {
      return sprqkh.spr_u2156__u201C_/* $VF was: spr⅖“ */("j6\u0007(\u000b");
   }

   @Override
   public byte[] getEncoded() {
      if (this.spr_u2026_ == null) {
         this.spr_u2026_ = sprxbf.spr_u222F__u2242_/* $VF was: spr∯≂ */(this.spr_u201D_);
      }

      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2026_);
   }
}
