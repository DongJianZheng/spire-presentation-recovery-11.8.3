package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprite extends sprkra {
   public static final sprite spr_u2020_ = new sprite(2);
   private sprune spr_u2026_;
   public static final sprite spr_u203C_ = new sprite(1);
   public static final sprite spr_u201D_ = new sprite(4);
   public static final sprite spr_u2031_ = new sprite(3);

   public BigInteger spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2026_.spr_u2540_/* $VF was: spr╀ */();
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2026_;
   }

   public static sprite spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprune.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public static com.spire.presentation.packages.sprite spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprite);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprite)(null);
         } else {
            com.spire.presentation.packages.sprite recoveredValue3 = new com.spire.presentation.packages.sprite((com.spire.presentation.packages.sprune)((com.spire.presentation.packages.sprune.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprite)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprite recoveredValue4 = (com.spire.presentation.packages.sprite)(arg0);
         return (com.spire.presentation.packages.sprite)(recoveredValue4);
      }
   }

   @Override
   public String toString() {
      int i = this.spr_u2026_.spr_u2540_/* $VF was: spr╀ */().intValue();
      return new StringBuilder()
         .insert(0, "")
         .append(i)
         .append(
            i == spr_u203C_.spr_u2540_/* $VF was: spr╀ */().intValue()
               ? sprzdq.spr_u2156__u201C_/* $VF was: spr⅖“ */("3aKf2")
               : (
                  i == spr_u2020_.spr_u2540_/* $VF was: spr╀ */().intValue()
                     ? sprxvh.spr_u2156__u201C_/* $VF was: spr⅖“ */(";F@T:")
                     : (
                        i == spr_u2031_.spr_u2540_/* $VF was: spr╀ */().intValue()
                           ? sprzdq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nMrPa2")
                           : (
                              i == spr_u201D_.spr_u2540_/* $VF was: spr╀ */().intValue()
                                 ? sprxvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("8PSCT:")
                                 : sprzdq.spr_u2156__u201C_/* $VF was: spr⅖“ */("$")
                           )
                     )
               )
         )
         .toString();
   }

   


   private sprite(com.spire.presentation.packages.sprune arg0) {
      super();
      this.spr_u2026_ = arg0;
      return;
   }

   public sprite(int arg0) {
      super();
      com.spire.presentation.packages.sprune recoveredValue1 = new com.spire.presentation.packages.sprune((int)(arg0));
      this.spr_u2026_ = recoveredValue1;
      return;
   }
}
