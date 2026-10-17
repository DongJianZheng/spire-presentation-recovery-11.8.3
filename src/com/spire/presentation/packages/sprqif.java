package com.spire.presentation.packages;

import java.io.IOException;

public class sprqif implements sprrn {
   private static final long spr_u201D_ = 1L;
   private transient spryvf spr_u2031_;

   private void spr_u258D__u222F_(sprvhm input) throws IOException {
      this.spr_u2031_ = (spryvf)sprhyf.spr_u2536__u222F_(input);
   }

   public sprbj spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u2031_;
   }

   @Override
   public String getFormat() {
      return sprzok.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y;4%8");
   }

   @Override
   public final String getAlgorithm() {
      return sprjdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("PP");
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_.spr_u2555__u224B_/* $VF was: spr╕≋ */());
   }

   @Override
   public byte[] spr_u2103__u2013_/* $VF was: spr℃– */() {
      return this.spr_u2031_.spr_u2555__u224B_/* $VF was: spr╕≋ */();
   }

   @Override
   public byte[] getEncoded() {
      try {
         return sprrif.spr_u2535__u222F_/* $VF was: spr┵∯ */(this.spr_u2031_).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   public sprqif(spryvf spryvf) {
      this.spr_u2031_ = spryvf;
   }

   public sprqif(sprvhm sprvhm) throws IOException {
      this.spr_u258D__u222F_/* $VF was: spr▍∯ */(sprvhm);
   }

   @Override
   public boolean equals(Object object) {
      if (object != null && object instanceof sprqif) {
         sprqif sprqif = (sprqif)object;
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_.spr_u2555__u224B_/* $VF was: spr╕≋ */(), sprqif.spr_u2031_.spr_u2555__u224B_/* $VF was: spr╕≋ */());
      } else {
         return false;
      }
   }
}
