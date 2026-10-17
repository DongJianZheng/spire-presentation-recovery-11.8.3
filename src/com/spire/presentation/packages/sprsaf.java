package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PublicKey;

public class sprsaf implements PublicKey, sprll {
   private transient sprlem spr_u203C_;
   private static final long spr_u201D_ = -5617456225328969766L;
   private transient sprgpf spr_u2031_;

   private void spr_u258D__u222F_(sprvhm input) throws IOException {
      this.spr_u2031_ = (sprgpf)sprhyf.spr_u2536__u222F_(input);
      this.spr_u203C_ = sprref.spr_u00A9__u2242_(this.spr_u2031_.spr_u2579__uFEFF__u2014_());
   }

   @Override
   public String spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */() {
      return sprref.spr_u00AC__u2242_/* $VF was: spr¬≂ */(this.spr_u203C_);
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (object instanceof sprsaf) {
         sprsaf sprsaf = (sprsaf)object;

         try {
            return this.spr_u203C_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprsaf.spr_u203C_)
               && sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */(), sprsaf.spr_u2031_.spr_u2018_/* $VF was: spr‘ */());
         } catch (IOException ioexception) {
            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   public String getFormat() {
      return sprzwq.spr_u2156__u201C_/* $VF was: spr⅖“ */("[q6o:");
   }

   @Override
   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

   @Override
   public byte[] getEncoded() {
      try {
         return sprrif.spr_u2535__u222F_/* $VF was: spr┵∯ */(this.spr_u2031_).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public int hashCode() {
      try {
         return this.spr_u203C_.hashCode() + 37 * sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */());
      } catch (IOException ioexception) {
         return this.spr_u203C_.hashCode();
      }
   }

   public sprsaf(sprlem sprlem, sprgpf sprgpf) {
      this.spr_u203C_ = sprlem;
      this.spr_u2031_ = sprgpf;
   }

   public sprbj spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u2031_;
   }

   public sprsaf(sprvhm sprvhm) throws IOException {
      this.spr_u258D__u222F_/* $VF was: spr▍∯ */(sprvhm);
   }

   @Override
   public final String getAlgorithm() {
      return sprxjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d9\u0016'");
   }
}
