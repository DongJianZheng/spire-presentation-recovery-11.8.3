package com.spire.presentation.packages;

public class sprxme extends sprkra {
   private sprxue spr_u201D_;
   private sprvqe spr_u2031_;

   public static com.spire.presentation.packages.sprxme spr_u2531__u201C_(java.lang.Object arg0) {
      if (arg0 == null) {
         com.spire.presentation.packages.sprxme recoveredValue0 = (com.spire.presentation.packages.sprxme)((java.lang.Object)(arg0));
         return (com.spire.presentation.packages.sprxme)(recoveredValue0);
      } else {
         boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprxme);
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprxme recoveredValue2 = (com.spire.presentation.packages.sprxme)((java.lang.Object)(arg0));
            return (com.spire.presentation.packages.sprxme)(recoveredValue2);
         }
         boolean recoveredValue3 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprbne);
         if (!((recoveredValue3 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprxme recoveredValue6 = new com.spire.presentation.packages.sprxme((com.spire.presentation.packages.sprbne)(((com.spire.presentation.packages.sprbne)((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprxme)(recoveredValue6);
         }
         java.lang.IllegalArgumentException recoveredValue17 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprljn.spr_u2156__u201C_((java.lang.String)(("9^\u0006Q\u001cY\u0014\u0010=a&E\u0003U\u0002{\u0015I\u0019^\u0017}\u0011D\u0015B\u0019Q\u001c\nP"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).toString())));
         throw recoveredValue17;
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      if (this.spr_u201D_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 0, this.spr_u201D_));
      }

      return new sprpse(sprlre);
   }

   public static sprxme spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public sprvqe spr_u2541__uFEFF__u2014_/* $VF was: spr╁﻿— */() {
      return this.spr_u2031_;
   }

   

   public sprxue spr_u3180__u222B_/* $VF was: sprㆀ∫ */() {
      return this.spr_u201D_;
   }


   public sprxme(com.spire.presentation.packages.sprvqe arg0, com.spire.presentation.packages.sprxue arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }

   private sprxme(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprvqe recoveredValue1 = com.spire.presentation.packages.sprvqe.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue2 <= 1) {
         return;
      } else {
         com.spire.presentation.packages.spra recoveredValue3 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.spryte recoveredValue4 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue3));
         com.spire.presentation.packages.sprxue recoveredValue5 = com.spire.presentation.packages.sprxue.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue4), (boolean)(((1 & 1) != 0)));
         this.spr_u201D_ = recoveredValue5;
         return;
      }
   }
}
