package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprlgh extends sprqvg {
   public static final sprlgh spr_u201D_ = new sprlgh(BigInteger.ZERO);
   public static final sprlgh spr_u2031_ = new sprlgh(BigInteger.ONE);

   

   public void spr_u2122__u232D_/* $VF was: spr™⌭ */() {
      if (this.spr_u2540_/* $VF was: spr╀ */().compareTo(BigInteger.ZERO) < 0 || this.spr_u2540_/* $VF was: spr╀ */().compareTo(sprhdf.spr_u203C_) > 0) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprquo.spr_u2156__u201C_/* $VF was: spr⅖“ */("MARNHF@\u000fAAQBA]E[M@J\u000fRNHZA\u000f"))
               .append(this.spr_u2540_/* $VF was: spr╀ */())
               .toString()
         );
      }
   }

   public static com.spire.presentation.packages.sprlgh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprlgh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprlgh)(null);
         } else {
            com.spire.presentation.packages.sprlgh recoveredValue3 = new com.spire.presentation.packages.sprlgh((com.spire.presentation.packages.sprqvg)((com.spire.presentation.packages.sprqvg.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprlgh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprlgh recoveredValue4 = (com.spire.presentation.packages.sprlgh)(arg0);
         return (com.spire.presentation.packages.sprlgh)(recoveredValue4);
      }
   }


   public sprlgh(java.math.BigInteger arg0) {
      super((java.math.BigInteger)(arg0));
      ((com.spire.presentation.packages.sprlgh)(this)).spr_u2122__u232D_();
      return;
   }

   private sprlgh(com.spire.presentation.packages.sprqvg arg0) {
      java.math.BigInteger recoveredValue0 = ((com.spire.presentation.packages.sprqvg)(arg0)).spr_u2540_();
      this((java.math.BigInteger)(recoveredValue0));
      return;
   }
}
