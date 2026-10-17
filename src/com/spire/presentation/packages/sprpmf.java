package com.spire.presentation.packages;

import java.io.IOException;

public class sprpmf implements sprgk {
   private transient sprkdg spr_u2026_;
   private transient String spr_u203C_;
   private static final long spr_u201D_ = 1L;
   private transient byte[] spr_u2031_;

   private void spr_u258D__u222F_(sprvhm input) throws IOException {
      this.spr_u2121__u222E_((sprkdg)sprhyf.spr_u2536__u222F_(input));
   }

   private void spr_u2121__u222E_(sprkdg value) {
      this.spr_u2026_ = value;
      this.spr_u203C_ = sprkoe.spr_u2543__u201D_(value.spr_u25D1_().spr_u232D__uFEFF__u2014_());
   }

   @Override
   public byte[] getEncoded() {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = sprxbf.spr_u222F__u2242_/* $VF was: spr∯≂ */(this.spr_u2026_);
      }

      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   @Override
   public String getFormat() {
      return sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */("<BQ\\]");
   }

   @Override
   public final String getAlgorithm() {
      return this.spr_u203C_;
   }

   public sprpmf(sprvhm sprvhm) throws IOException {
      this.spr_u258D__u222F_/* $VF was: spr▍∯ */(sprvhm);
   }

   @Override
   public sprncf spr_u2587__uFEFF__u2014_/* $VF was: spr▇﻿— */() {
      return sprncf.spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(this.spr_u2026_.spr_u25D1_/* $VF was: spr◑ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   public sprpmf(sprkdg sprkdg) {
      this.spr_u2121__u222E_/* $VF was: spr℡∮ */(sprkdg);
   }

   public sprkdg spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u2026_;
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprpmf) {
         sprpmf sprpmf = (sprpmf)object;
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.getEncoded(), sprpmf.getEncoded());
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.getEncoded());
   }
}
