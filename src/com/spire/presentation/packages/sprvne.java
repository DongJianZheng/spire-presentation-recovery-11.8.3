package com.spire.presentation.packages;

public class sprvne extends sprkra {
   private spruzd spr_u201D_;
   private spruzd spr_u2031_;

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      if (this.spr_u201D_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 0, this.spr_u201D_));
      }

      if (this.spr_u2031_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 1, this.spr_u2031_));
      }

      return new sprpse(sprlre);
   }

   public spruzd spr_u00A9_/* $VF was: spr© */() {
      return this.spr_u2031_;
   }

   public spruzd spr_u2020_/* $VF was: spr† */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprvne spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprvne);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprvne)(null);
         } else {
            com.spire.presentation.packages.sprvne recoveredValue3 = new com.spire.presentation.packages.sprvne((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprvne)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprvne recoveredValue4 = (com.spire.presentation.packages.sprvne)(arg0);
         return (com.spire.presentation.packages.sprvne)(recoveredValue4);
      }
   }


   public sprvne(com.spire.presentation.packages.spruzd arg0, com.spire.presentation.packages.spruzd arg1) {
      super();
      if (arg0 != null) {
         this.spr_u201D_ = arg0;
         this.spr_u2031_ = arg1;
         return;
      } else {
         if (!(arg1 != null)) {
            java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprlrl.spr_u2156__u201C_((java.lang.String)(("@\t\u0001\u0011D\u001cR\t\u0001\u0012O\u0018\u0001\u0012G]O\u0012U?D\u001bN\u000fDRO\u0012U<G\tD\u000f\u0001\u0010T\u000eU]O\u0012U]C\u0018\u0001\u0013T\u0011MS"))))));
            throw recoveredValue3;
         }
         this.spr_u201D_ = arg0;
         this.spr_u2031_ = arg1;
         return;
      }
   }

   private sprvne(com.spire.presentation.packages.sprbne arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      looprecoveredValue2: while (true) {
         boolean recoveredValue3 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
         if ((recoveredValue3 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            com.spire.presentation.packages.spryte recoveredValue5 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue4));
            com.spire.presentation.packages.spryte recoveredValue6 = recoveredValue5;
            int recoveredValue7 = ((com.spire.presentation.packages.spryte)(recoveredValue5)).spr_u2502__uFEFF__u2014_();
            if (recoveredValue7 != 0) {
               com.spire.presentation.packages.spruzd recoveredValue8 = com.spire.presentation.packages.spruzd.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue6), (boolean)(((1 & 1) != 0)));
               this.spr_u2031_ = recoveredValue8;
               continue looprecoveredValue2;
            } else {
               com.spire.presentation.packages.spruzd recoveredValue9 = com.spire.presentation.packages.spruzd.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue6), (boolean)(((1 & 1) != 0)));
               this.spr_u201D_ = recoveredValue9;
               continue looprecoveredValue2;
            }
         }
      }
   }
}
