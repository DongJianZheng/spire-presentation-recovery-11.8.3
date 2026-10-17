package com.spire.presentation.packages;

public class sprqse extends sprkra implements sprkj {
   private sprtne spr_u201D_;
   private sprkte spr_u2031_;

   public static com.spire.presentation.packages.sprqse spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprqse);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         boolean recoveredValue1 = (arg0 instanceof com.spire.presentation.packages.spryte);
         if ((recoveredValue1 ? 1 : 0) == 0) {
            return (com.spire.presentation.packages.sprqse)(null);
         } else {
            com.spire.presentation.packages.sprqse recoveredValue4 = new com.spire.presentation.packages.sprqse((com.spire.presentation.packages.spryte)(((com.spire.presentation.packages.spryte)(arg0))));
            return (com.spire.presentation.packages.sprqse)(recoveredValue4);
         }
      } else {
         com.spire.presentation.packages.sprqse recoveredValue5 = (com.spire.presentation.packages.sprqse)(arg0);
         return (com.spire.presentation.packages.sprqse)(recoveredValue5);
      }
   }

   public sprkte spr_u2023__u222B_/* $VF was: spr‣∫ */() {
      return this.spr_u2031_;
   }

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u201D_ != null ? new sprhse(true, 0, this.spr_u201D_) : new sprhse(true, 1, this.spr_u2031_);
   }

   public sprtne spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */() {
      return this.spr_u201D_;
   }

   


   private sprqse(com.spire.presentation.packages.spryte arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.spryte)(arg0)).spr_u2502__uFEFF__u2014_();
      if (!(recoveredValue0 != 0)) {
         com.spire.presentation.packages.sprvva recoveredValue1 = ((com.spire.presentation.packages.spryte)(arg0)).spr_u2514__u2022_();
         com.spire.presentation.packages.sprtne recoveredValue2 = com.spire.presentation.packages.sprtne.spr_u2531__u201C_((java.lang.Object)(recoveredValue1));
         this.spr_u201D_ = recoveredValue2;
         return;
      }
      int recoveredValue3 = ((com.spire.presentation.packages.spryte)(arg0)).spr_u2502__uFEFF__u2014_();
      if (!(recoveredValue3 != 1)) {
         com.spire.presentation.packages.sprvva recoveredValue4 = ((com.spire.presentation.packages.spryte)(arg0)).spr_u2514__u2022_();
         com.spire.presentation.packages.sprkte recoveredValue5 = com.spire.presentation.packages.sprkte.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
         this.spr_u2031_ = recoveredValue5;
         return;
      }
      java.lang.IllegalArgumentException recoveredValue15 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spruna.spr_u2156__u201C_((java.lang.String)(("\u001ah\u0004h\u0000q\u0001&\u001bg\b<O"))))))))).append((int)((((com.spire.presentation.packages.spryte)(arg0)).spr_u2502__uFEFF__u2014_())))))).toString())));
      throw recoveredValue15;
   }

   public sprqse(com.spire.presentation.packages.sprkte arg0) {
      super();
      if (!(arg0 != null)) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtbz.spr_u2156__u201C_((java.lang.String)(("\u000e(G.[4Y9L)j([9\u000emJ,G#F9\t/LmG8E!"))))));
         throw recoveredValue3;
      }
      this.spr_u2031_ = arg0;
      return;
   }

   public sprqse(com.spire.presentation.packages.sprtne arg0) {
      super();
      if (!(arg0 != null)) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spruna.spr_u2156__u201C_((java.lang.String)(("!\fc\u001dr\u0006`\u0006e\u000er\n!Oe\u000eh\u0001i\u001b&\rcOh\u001aj\u0003"))))));
         throw recoveredValue3;
      }
      this.spr_u201D_ = arg0;
      return;
   }
}
