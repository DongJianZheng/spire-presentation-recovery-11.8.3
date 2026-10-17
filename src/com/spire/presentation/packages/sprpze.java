package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PublicKey;

public class sprpze implements PublicKey, sprmj {
   private transient sprryf spr_u203C_;
   private transient sprlem spr_u201D_;
   private static final long spr_u2031_ = 1L;

   private void spr_u258D__u222F_(sprvhm input) throws IOException {
      this.spr_u201D_ = sprghg.spr_u2531__u201C_(input.spr_u250F_().spr_u25D1_())
         .spr_u2579__uFEFF__u2014_()
         .spr_u250F_();
      this.spr_u203C_ = (sprryf)sprhyf.spr_u2536__u222F_(input);
   }

   @Override
   public String getFormat() {
      return sprxqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fIrW~");
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprpze) {
         sprpze sprpze = (sprpze)object;
         return this.spr_u201D_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprpze.spr_u201D_)
            && sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u203C_.spr_u2513__u2013_/* $VF was: spr┓– */(), sprpze.spr_u203C_.spr_u2513__u2013_/* $VF was: spr┓– */());
      } else {
         return false;
      }
   }

   public sprpze(sprvhm sprvhm) throws IOException {
      this.spr_u258D__u222F_/* $VF was: spr▍∯ */(sprvhm);
   }

   public sprlem spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */() {
      return this.spr_u201D_;
   }

   public sprbj spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u203C_;
   }

   public sprpze(sprlem sprlem, sprryf sprryf) {
      this.spr_u201D_ = sprlem;
      this.spr_u203C_ = sprryf;
   }

   @Override
   public byte[] spr_u2513__u2013_/* $VF was: spr┓– */() {
      return this.spr_u203C_.spr_u2513__u2013_/* $VF was: spr┓– */();
   }

   @Override
   public byte[] getEncoded() {
      try {
         sprvhm sprvhm;
         if (this.spr_u203C_.spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */() != null) {
            sprvhm = sprrif.spr_u2535__u222F_/* $VF was: spr┵∯ */(this.spr_u203C_);
         } else {
            sprddm sprddm = new sprddm(sprbn.spr_u2042_, new sprghg(new sprddm(this.spr_u201D_)));
            sprvhm = new sprvhm(sprddm, this.spr_u203C_.spr_u2513__u2013_/* $VF was: spr┓– */());
         }

         return sprvhm.spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public int hashCode() {
      return this.spr_u201D_.hashCode() + 37 * sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u203C_.spr_u2513__u2013_/* $VF was: spr┓– */());
   }

   @Override
   public final String getAlgorithm() {
      return sprjkg.spr_u2156__u201C_/* $VF was: spr⅖“ */("^WENCD^*?2;");
   }
}
