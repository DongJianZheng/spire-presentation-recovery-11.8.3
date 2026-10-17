package com.spire.presentation.packages;

import java.io.IOException;

public class sprcpf implements sprne {
   private transient spridn spr_u2020_;
   private transient byte[] spr_u2026_;
   private static final long spr_u203C_ = 1L;
   private transient String spr_u201D_;
   private transient sprozf spr_u2031_;

   @Override
   public final String getAlgorithm() {
      return this.spr_u201D_;
   }

   @Override
   public sprgk spr_u2157_/* $VF was: spr⅗ */() {
      return new sprpmf(new sprkdg(this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */(), this.spr_u2031_.spr_u2157_/* $VF was: spr⅗ */()));
   }

   public sprozf spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprcpf) {
         sprcpf sprcpf = (sprcpf)object;
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.getEncoded(), sprcpf.getEncoded());
      } else {
         return false;
      }
   }

   @Override
   public sprncf spr_u2587__uFEFF__u2014_/* $VF was: spr▇﻿— */() {
      return sprncf.spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   @Override
   public byte[] getEncoded() {
      if (this.spr_u2026_ == null) {
         this.spr_u2026_ = sprxbf.spr_u251F__u222F_/* $VF was: spr┟∯ */(this.spr_u2031_, this.spr_u2020_);
      }

      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2026_);
   }

   public sprcpf(sprozf sprozf) {
      this.spr_u25A6__u222F_/* $VF was: spr▦∯ */(sprozf, null);
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.getEncoded());
   }

   @Override
   public String getFormat() {
      return sprciaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("0j#rC\u0019");
   }

   public sprcpf(sprcom sprcom) throws IOException {
      this.spr_u2031__u2242_/* $VF was: spr‱≂ */(sprcom);
   }

   private void spr_u2031__u2242_(sprcom input) throws IOException {
         this.spr_u25A6__u222F_((sprozf)sprhcg.spr_u2588__u222F_(input), input.spr_u2042_());
      }
   
      private void spr_u25A6__u222F_(sprozf key, spridn identifier) {
         this.spr_u2020_ = identifier;
         this.spr_u2031_ = key;
         this.spr_u201D_ = sprkoe.spr_u2543__u201D_(key.spr_u25D1_().spr_u232D__uFEFF__u2014_());
      }

}
