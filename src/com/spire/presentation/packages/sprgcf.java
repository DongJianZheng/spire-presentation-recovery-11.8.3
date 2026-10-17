package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PrivateKey;

public class sprgcf implements PrivateKey, sprmj {
   private transient sprwag spr_u2026_;
   private transient spridn spr_u203C_;
   private static final long spr_u201D_ = 1L;
   private transient sprlem spr_u2031_;

   public sprbj spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u2026_;
   }

   @Override
   public byte[] spr_u2513__u2013_/* $VF was: spr┓– */() {
      return this.spr_u2026_.spr_u2513__u2013_/* $VF was: spr┓– */();
   }

   @Override
   public byte[] getEncoded() {
      try {
         sprcom sprcom;
         if (this.spr_u2026_.spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */() != null) {
            sprcom = sprwtf.spr_u2522__u222F_/* $VF was: spr┢∯ */(this.spr_u2026_, this.spr_u203C_);
         } else {
            sprddm sprddm = new sprddm(sprbn.spr_u2042_, new sprghg(new sprddm(this.spr_u2031_)));
            sprcom = new sprcom(sprddm, new sprfvg(this.spr_u2026_.spr_u2513__u2013_/* $VF was: spr┓– */()), this.spr_u203C_);
         }

         return sprcom.spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode() + 37 * sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2026_.spr_u2513__u2013_/* $VF was: spr┓– */());
   }

   @Override
   public final String getAlgorithm() {
      return sprlwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("6f-\u007f+u6\u001bW\u0003S");
   }

   public sprgcf(sprcom sprcom) throws IOException {
      this.spr_u2031__u2242_/* $VF was: spr‱≂ */(sprcom);
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprgcf) {
         sprgcf sprgcf = (sprgcf)object;
         return this.spr_u2031_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprgcf.spr_u2031_)
            && sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2026_.spr_u2513__u2013_/* $VF was: spr┓– */(), sprgcf.spr_u2026_.spr_u2513__u2013_/* $VF was: spr┓– */());
      } else {
         return false;
      }
   }

   @Override
   public String getFormat() {
      return sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("W0D($C");
   }

   public sprgcf(sprlem sprlem, sprwag sprwag) {
      this.spr_u2031_ = sprlem;
      this.spr_u2026_ = sprwag;
   }

   public sprlem spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */() {
      return this.spr_u2031_;
   }

   private void spr_u2031__u2242_(sprcom input) throws IOException {
         this.spr_u203C_ = input.spr_u2042_();
         this.spr_u2031_ = sprghg.spr_u2531__u201C_(input.spr_u25D1__u21C7_().spr_u25D1_()).spr_u2579__uFEFF__u2014_().spr_u250F_();
         this.spr_u2026_ = (sprwag)sprhcg.spr_u2588__u222F_(input);
      }

}
