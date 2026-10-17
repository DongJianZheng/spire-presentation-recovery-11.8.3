package com.spire.presentation.packages;

import java.io.IOException;

public class sprosf implements sprbk {
   private transient sprneg spr_u2026_;
   private transient spridn spr_u203C_;
   private transient String spr_u201D_;
   private static final long spr_u2031_ = 1L;

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprosf) {
         sprosf sprosf = (sprosf)object;
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.getEncoded(), sprosf.getEncoded());
      } else {
         return false;
      }
   }

   @Override
   public sprnm spr_u2157_/* $VF was: spr⅗ */() {
      return new sprcnf(this.spr_u2026_.spr_u2506__uFEFF__u2014_/* $VF was: spr┆﻿— */());
   }

   public sprosf(sprcom sprcom) throws IOException {
      this.spr_u2031__u2242_/* $VF was: spr‱≂ */(sprcom);
   }

   @Override
   public final String getAlgorithm() {
      return this.spr_u201D_;
   }

   @Override
   public byte[] getEncoded() {
      try {
         return sprwtf.spr_u2522__u222F_/* $VF was: spr┢∯ */(this.spr_u2026_, this.spr_u203C_).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public sprqbf spr_u2587__uFEFF__u2014_/* $VF was: spr▇﻿— */() {
      return sprqbf.spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(this.spr_u2026_.spr_u25D1_/* $VF was: spr◑ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   public sprneg spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u2026_;
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.getEncoded());
   }

   public sprosf(sprneg sprneg) {
      this.spr_u2026_ = sprneg;
      this.spr_u201D_ = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(sprneg.spr_u25D1_/* $VF was: spr◑ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   @Override
   public String getFormat() {
      return sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("#<0$PO");
   }

   private void spr_u2031__u2242_(sprcom input) throws IOException {
         this.spr_u203C_ = input.spr_u2042_();
         this.spr_u2026_ = (sprneg)sprhcg.spr_u2588__u222F_(input);
         this.spr_u201D_ = sprkoe.spr_u2543__u201D_(this.spr_u2026_.spr_u25D1_().spr_u232D__uFEFF__u2014_());
      }

}
