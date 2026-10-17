package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PublicKey;

public class sprrxe implements PublicKey, sprzj {
   private transient sprlem spr_u203C_;
   private transient sprvif spr_u201D_;
   private static final long spr_u2031_ = 3230324130542413475L;

   private void spr_u258D__u222F_(sprvhm input) throws IOException {
      this.spr_u201D_ = (sprvif)sprhyf.spr_u2536__u222F_(input);
      this.spr_u203C_ = sprref.spr_u00A9__u2242_(this.spr_u201D_.spr_u2579__uFEFF__u2014_());
   }

   public sprrxe(sprlem sprlem, sprvif sprvif) {
      this.spr_u203C_ = sprlem;
      this.spr_u201D_ = sprvif;
   }

   public sprrxe(sprvhm sprvhm) throws IOException {
      this.spr_u258D__u222F_/* $VF was: spr▍∯ */(sprvhm);
   }

   @Override
   public int hashCode() {
      return this.spr_u203C_.hashCode() + 37 * sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u201D_.spr_u21C7_/* $VF was: spr⇇ */());
   }

   @Override
   public String getFormat() {
      return sprndz.spr_u2156__u201C_/* $VF was: spr⅖“ */("us\u0018m\u0014");
   }

   @Override
   public int spr_u322E__u20DE__uFEFF__u2014_/* $VF was: spr㈮⃞﻿— */() {
      return this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */().spr_u322E__u20DE__uFEFF__u2014_/* $VF was: spr㈮⃞﻿— */();
   }

   @Override
   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

   public sprbj spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u201D_;
   }

   @Override
   public final String getAlgorithm() {
      return sprssa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\r\t\u0013\u0017\u0014");
   }

   @Override
   public String spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */() {
      return sprref.spr_u00AC__u2242_/* $VF was: spr¬≂ */(this.spr_u203C_);
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprrxe) {
         sprrxe sprrxe = (sprrxe)object;
         return this.spr_u203C_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrxe.spr_u203C_)
            && sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_.spr_u21C7_/* $VF was: spr⇇ */(), sprrxe.spr_u201D_.spr_u21C7_/* $VF was: spr⇇ */());
      } else {
         return false;
      }
   }

   @Override
   public byte[] getEncoded() {
      try {
         return sprrif.spr_u2535__u222F_/* $VF was: spr┵∯ */(this.spr_u201D_).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }
}
