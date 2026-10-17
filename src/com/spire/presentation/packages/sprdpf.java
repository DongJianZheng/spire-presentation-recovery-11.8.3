package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PublicKey;

public class sprdpf implements PublicKey, sprxe {
   private transient sprodg spr_u201D_;
   private static final long spr_u2031_ = -5617456225328969766L;

   private void spr_u258D__u222F_(sprvhm input) throws IOException {
      this.spr_u201D_ = (sprodg)sprhyf.spr_u2536__u222F_(input);
   }

   @Override
   public byte[] getEncoded() {
      try {
         return sprrif.spr_u2535__u222F_/* $VF was: spr┵∯ */(this.spr_u201D_).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public final String getAlgorithm() {
      return sprmpd.spr_u2156__u201C_/* $VF was: spr⅖“ */("ci|");
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (object instanceof sprdpf) {
         sprdpf sprdpf = (sprdpf)object;

         try {
            return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */(), sprdpf.spr_u201D_.spr_u2018_/* $VF was: spr‘ */());
         } catch (IOException ioexception) {
            return false;
         }
      } else {
         return false;
      }
   }

   public sprdpf(sprodg sprodg) {
      this.spr_u201D_ = sprodg;
   }

   public sprdpf(sprvhm sprvhm) throws IOException {
      this.spr_u258D__u222F_/* $VF was: spr▍∯ */(sprvhm);
   }

   public sprbj spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u201D_;
   }

   @Override
   public String getFormat() {
      return sprvuca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018!u?y");
   }

   @Override
   public int hashCode() {
      try {
         return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */());
      } catch (IOException ioexception) {
         return -1;
      }
   }

   @Override
   public int spr_u2153__u2013_/* $VF was: spr⅓– */() {
      return this.spr_u201D_ instanceof sprbxf ? 1 : ((sprldg)this.spr_u201D_).spr_u2535__uFE3C_/* $VF was: spr┵︼ */();
   }
}
