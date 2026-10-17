package com.spire.presentation.packages;

public class spryie extends sprkra {
   public sprnhe spr_u203C_;
   public sprqee spr_u201D_;
   public spryee spr_u2031_;

   /** @deprecated */
   public spryie(sprbne sprbne) {
      if (sprbne.spr_u2339_/* $VF was: spr⌹ */() > 3) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprsjo.spr_u2156__u201C_/* $VF was: spr⅖“ */("O-il~)|9h\"n)-?d6hv-")).append(sprbne.spr_u2339_/* $VF was: spr⌹ */()).toString()
         );
      }

      int i = 0;
      if (!(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0) instanceof spryte)) {
         i++;
         this.spr_u2031_ = spryee.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
      }

      int j;
      for (int k = j = i; k != sprbne.spr_u2339_/* $VF was: spr⌹ */(); k = ++j) {
         spryte spryte;
         if ((spryte = com.spire.presentation.packages.spryte.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(j))).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 0) {
            this.spr_u203C_ = sprnhe.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, false);
         } else {
            if (spryte.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() != 1) {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, sprtwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u0001\u0002@\u0012\u0001\u0001@\b\u0015\u000b\u0002\u0003\u0012\\@"))
                     .append(spryte.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */())
                     .toString()
               );
            }

            this.spr_u201D_ = sprqee.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, false);
         }
      }
   }

   public spryie(spryee spryee, sprnhe sprnhe, sprqee sprqee) {
      this.spr_u2031_ = spryee;
      this.spr_u203C_ = sprnhe;
      this.spr_u201D_ = sprqee;
   }

   public sprnhe spr_u2545__u21AE_/* $VF was: spr╅↮ */() {
      return this.spr_u203C_;
   }

   public static spryie spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof spryie) {
         return (spryie)object;
      } else {
         return object != null ? new spryie(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public spryee spr_u2121__u21AE_/* $VF was: spr℡↮ */() {
      return this.spr_u2031_;
   }

   public spryie(spryee spryee, sprqee sprqee) {
      this(spryee, null, sprqee);
   }

   public static spryie spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public sprqee spr_u251D__u21AE_/* $VF was: spr┝↮ */() {
      return this.spr_u201D_;
   }

   public spryie(spryee spryee) {
      this(spryee, null, null);
   }

   public spryie(spryee spryee, sprnhe sprnhe) {
      this(spryee, sprnhe, null);
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      if (this.spr_u2031_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      }

      if (this.spr_u203C_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 0, this.spr_u203C_));
      }

      if (this.spr_u201D_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 1, this.spr_u201D_));
      }

      return new sprpse(sprlre);
   }
}
