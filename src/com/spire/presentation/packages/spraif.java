package com.spire.presentation.packages;

import java.io.IOException;

public class spraif implements sprqe {
   private static final long spr_u2026_ = 1L;
   private transient byte[] spr_u203C_;
   private transient String spr_u201D_;
   private transient sprpig spr_u2031_;

   private void spr_u258D__u222F_(sprvhm input) throws IOException {
      this.spr_u00A7__u2242_((sprpig)sprhyf.spr_u2536__u222F_(input));
   }

   private void spr_u00A7__u2242_(sprpig value) {
      this.spr_u2031_ = value;
      this.spr_u201D_ = sprkoe.spr_u2543__u201D_(value.spr_u25D1_().spr_u232D__uFEFF__u2014_());
   }

   public spraif(sprpig sprpig) {
      this.spr_u00A7__u2242_/* $VF was: spr§≂ */(sprpig);
   }

   public spraif(sprvhm sprvhm) throws IOException {
      this.spr_u258D__u222F_/* $VF was: spr▍∯ */(sprvhm);
   }

   @Override
   public String getFormat() {
      return sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("S2>,2");
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof spraif) {
         spraif spraif = (spraif)object;
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.getEncoded(), spraif.getEncoded());
      } else {
         return false;
      }
   }

   @Override
   public spribf spr_u2587__uFEFF__u2014_/* $VF was: spr▇﻿— */() {
      return spribf.spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   public sprpig spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u2031_;
   }

   @Override
   public final String getAlgorithm() {
      return this.spr_u201D_;
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.getEncoded());
   }

   @Override
   public byte[] getEncoded() {
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = sprxbf.spr_u222F__u2242_/* $VF was: spr∯≂ */(this.spr_u2031_);
      }

      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }
}
