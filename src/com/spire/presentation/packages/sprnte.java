package com.spire.presentation.packages;

public class sprnte extends sprkra implements sprgl {
   private spra spr_u2046_;
   private sprtzd spr_u2122_;

   /** @deprecated */
   public sprnte(sprbne sprbne) {
      if (sprbne.spr_u2339_/* $VF was: spr⌹ */() >= 1 && sprbne.spr_u2339_/* $VF was: spr⌹ */() <= 2) {
         this.spr_u2122_ = (sprtzd)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0);
         if (sprbne.spr_u2339_/* $VF was: spr⌹ */() > 1) {
            spryte spryte;
            if (!(spryte = (spryte)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(1)).spr_u2546__u222B_/* $VF was: spr╆∫ */() || spryte.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() != 0) {
               throw new IllegalArgumentException(sprhno.spr_u2156__u201C_/* $VF was: spr⅖“ */("6$\u0010e\u0000$\u0013e\u0012*\u0006eS&\u001b+\u0000 \u001a1S"));
            }

            this.spr_u2046_ = spryte.spr_u2514__u2022_/* $VF was: spr└• */();
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("CBe\u0003rFpVdMbF!PhYd\u0019!"))
               .append(sprbne.spr_u2339_/* $VF was: spr⌹ */())
               .toString()
         );
      }
   }

   public static sprnte spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2122_);
      if (this.spr_u2046_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprdpe(0, this.spr_u2046_));
      }

      return new sprjve(sprlre);
   }

   public static sprnte spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprnte) {
         return (sprnte)object;
      } else {
         return object != null ? new sprnte(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public spra spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */() {
      return this.spr_u2046_;
   }

   public sprtzd spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u2122_;
   }

   public sprnte(sprtzd sprtzd, spra spra) {
      this.spr_u2122_ = sprtzd;
      this.spr_u2046_ = spra;
   }
}
