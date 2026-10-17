package com.spire.presentation.packages;

public class sprlke extends sprkra {
   private sprpde spr_u201D_;
   private sprpce spr_u2031_;

   public static com.spire.presentation.packages.sprlke spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprlke);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprlke)(null);
         } else {
            com.spire.presentation.packages.sprlke recoveredValue3 = new com.spire.presentation.packages.sprlke((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprlke)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprlke recoveredValue4 = (com.spire.presentation.packages.sprlke)(arg0);
         return (com.spire.presentation.packages.sprlke)(recoveredValue4);
      }
   }

   public sprpce spr_u3180__u21C7_/* $VF was: sprㆀ⇇ */() {
      return this.spr_u2031_;
   }

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_.spr_u201C_/* $VF was: spr“ */());
      if (null != this.spr_u2031_) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_.spr_u201C_/* $VF was: spr“ */());
      }

      return new sprpse(sprlre);
   }

   public sprpde spr_u253F__u21C6_/* $VF was: spr┿⇆ */() {
      return this.spr_u201D_;
   }

   


   private sprlke(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue0 < 1) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprdso.spr_u2156__u201C_((java.lang.String)((".w\b6\u001fs\u001dc\tx\u000fsLe\u0005l\t,L"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      } else {
         int recoveredValue11 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
         if (!(recoveredValue11 <= 2)) {
            java.lang.IllegalArgumentException recoveredValue21 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprdso.spr_u2156__u201C_((java.lang.String)((".w\b6\u001fs\u001dc\tx\u000fsLe\u0005l\t,L"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
            throw recoveredValue21;
         }
         com.spire.presentation.packages.spra recoveredValue22 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprpde recoveredValue23 = com.spire.presentation.packages.sprpde.spr_u2531__u201C_((java.lang.Object)(recoveredValue22));
         this.spr_u201D_ = recoveredValue23;
         int recoveredValue24 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
         if (recoveredValue24 <= 1) {
            return;
         } else {
            com.spire.presentation.packages.spra recoveredValue25 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
            com.spire.presentation.packages.sprpce recoveredValue26 = com.spire.presentation.packages.sprpce.spr_u2531__u201C_((java.lang.Object)(recoveredValue25));
            this.spr_u2031_ = recoveredValue26;
            return;
         }
      }
   }

   public sprlke(com.spire.presentation.packages.sprpde arg0, com.spire.presentation.packages.sprpce arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }

   public sprlke(com.spire.presentation.packages.sprpde arg0) {
      this((com.spire.presentation.packages.sprpde)(arg0), (com.spire.presentation.packages.sprpce)(null));
      return;
   }
}
