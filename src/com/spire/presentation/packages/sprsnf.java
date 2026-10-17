package com.spire.presentation.packages;

import java.io.IOException;

public class sprsnf implements sprah {
   private transient String spr_u2020_;
   private transient spridn spr_u2026_;
   private static final long spr_u203C_ = 1L;
   private transient byte[] spr_u201D_;
   private transient sprxfg spr_u2031_;

   public sprsnf(sprxfg sprxfg) {
      this.spr_uFE3C__u2242_/* $VF was: spr︼≂ */(sprxfg, null);
   }

   public sprsnf(sprcom sprcom) throws IOException {
      this.spr_u2031__u2242_/* $VF was: spr‱≂ */(sprcom);
   }

   @Override
   public String getFormat() {
      return sprjnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f1\u001c)|B");
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprsnf) {
         sprsnf sprsnf = (sprsnf)object;
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.getEncoded(), sprsnf.getEncoded());
      } else {
         return false;
      }
   }

   @Override
   public sprqe spr_u2157_/* $VF was: spr⅗ */() {
      return new spraif(this.spr_u2031_.spr_u2506__uFEFF__u2014_/* $VF was: spr┆﻿— */());
   }

   public sprxfg spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u2031_;
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.getEncoded());
   }

   @Override
   public spribf spr_u2587__uFEFF__u2014_/* $VF was: spr▇﻿— */() {
      return spribf.spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   @Override
   public byte[] getEncoded() {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = sprxbf.spr_u251F__u222F_/* $VF was: spr┟∯ */(this.spr_u2031_, this.spr_u2026_);
      }

      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   @Override
   public final String getAlgorithm() {
      return this.spr_u2020_;
   }

   private void spr_u2031__u2242_(sprcom input) throws IOException {
         this.spr_uFE3C__u2242_((sprxfg)sprhcg.spr_u2588__u222F_(input), input.spr_u2042_());
      }
   
      private void spr_uFE3C__u2242_(sprxfg key, spridn identifier) {
         this.spr_u2026_ = identifier;
         this.spr_u2031_ = key;
         this.spr_u2020_ = sprkoe.spr_u2543__u201D_(key.spr_u25D1_().spr_u232D__uFEFF__u2014_());
      }

}
