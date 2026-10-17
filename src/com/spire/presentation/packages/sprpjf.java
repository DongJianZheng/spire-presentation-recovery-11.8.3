package com.spire.presentation.packages;

import java.io.IOException;

public class sprpjf implements sprtd {
   private transient String spr_u2020_;
   private static final long spr_u2026_ = 1L;
   private transient spridn spr_u203C_;
   private transient sprdwf spr_u201D_;
   private transient byte[] spr_u2031_;

   @Override
   public byte[] getEncoded() {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = sprxbf.spr_u251F__u222F_/* $VF was: spr┟∯ */(this.spr_u201D_, this.spr_u203C_);
      }

      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   @Override
   public spruxe spr_u2587__uFEFF__u2014_/* $VF was: spr▇﻿— */() {
      return spruxe.spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   @Override
   public String getFormat() {
      return sprshl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e=\r%mN");
   }

   @Override
   public final String getAlgorithm() {
      return this.spr_u2020_;
   }

   public sprpjf(sprdwf sprdwf) {
      this.spr_u2544__u222F_/* $VF was: spr╄∯ */(sprdwf, null);
   }

   public sprpjf(sprcom sprcom) throws IOException {
      this.spr_u2031__u2242_/* $VF was: spr‱≂ */(sprcom);
   }

   public sprdwf spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u201D_;
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.getEncoded());
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprpjf) {
         sprpjf sprpjf = (sprpjf)object;
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.getEncoded(), sprpjf.getEncoded());
      } else {
         return false;
      }
   }

   @Override
   public sprpn spr_u2157_/* $VF was: spr⅗ */() {
      return new sprkif(new sprpuf(this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */(), this.spr_u201D_.spr_u2157_/* $VF was: spr⅗ */()));
   }

   private void spr_u2031__u2242_(sprcom input) throws IOException {
         this.spr_u2544__u222F_((sprdwf)sprhcg.spr_u2588__u222F_(input), input.spr_u2042_());
      }
   
      private void spr_u2544__u222F_(sprdwf key, spridn identifier) {
         this.spr_u203C_ = identifier;
         this.spr_u201D_ = key;
         this.spr_u2020_ = sprkoe.spr_u2543__u201D_(key.spr_u25D1_().spr_u232D__uFEFF__u2014_());
      }

}
