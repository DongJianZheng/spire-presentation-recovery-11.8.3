package com.spire.presentation.packages;

public class sprbge extends sprkra {
   private sprooe spr_u203C_;
   private sprrpe spr_u201D_;
   private sprcae spr_u2031_;

   public static com.spire.presentation.packages.sprbge spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprbge);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprbge)(null);
         } else {
            com.spire.presentation.packages.sprbge recoveredValue3 = new com.spire.presentation.packages.sprbge((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprbge)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprbge recoveredValue4 = (com.spire.presentation.packages.sprbge)(arg0);
         return (com.spire.presentation.packages.sprbge)(recoveredValue4);
      }
   }

   public sprooe spr_u251F__u21C6_/* $VF was: spr┟⇆ */() {
      return this.spr_u203C_;
   }

   public sprrpe spr_u2533__u21C6_/* $VF was: spr┳⇆ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      if (this.spr_u2031_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 0, this.spr_u2031_));
      }

      if (this.spr_u203C_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 1, this.spr_u203C_));
      }

      if (this.spr_u201D_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 2, this.spr_u201D_));
      }

      return new sprpse(sprlre);
   }

   public sprcae spr_u25CD__u21C7_/* $VF was: spr◍⇇ */() {
      return this.spr_u2031_;
   }


   private sprbge(com.spire.presentation.packages.sprbne arg0) {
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
            switch (recoveredValue7) {
               case 0: {
               com.spire.presentation.packages.sprbge recoveredValue8 = (com.spire.presentation.packages.sprbge)(this);
               looprecoveredValue9: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprbge recoveredValue10 = (com.spire.presentation.packages.sprbge)(recoveredValue8);
                     recoveredValue8 = recoveredValue10;
                     continue looprecoveredValue9;
                  } else {
                     com.spire.presentation.packages.sprcae recoveredValue11 = com.spire.presentation.packages.sprcae.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue6), (boolean)(((1 & 1) != 0)));
                     ((com.spire.presentation.packages.sprbge)(recoveredValue8)).spr_u2031_ = recoveredValue11;
                     continue looprecoveredValue2;
                  }
               }
               }
               case 1: {
               com.spire.presentation.packages.sprooe recoveredValue12 = com.spire.presentation.packages.sprooe.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue6), (boolean)(((1 & 1) != 0)));
               this.spr_u203C_ = recoveredValue12;
               continue looprecoveredValue2;
               }
               case 2: {
               com.spire.presentation.packages.sprrpe recoveredValue13 = com.spire.presentation.packages.sprrpe.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue6), (boolean)(((1 & 1) != 0)));
               this.spr_u201D_ = recoveredValue13;
               continue looprecoveredValue2;
               }
               default: {
               java.lang.IllegalArgumentException recoveredValue23 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjej.spr_u2156__u201C_((java.lang.String)(("*u4u0l1;+z8;1n2y:ie;"))))))))).append((int)((((com.spire.presentation.packages.spryte)(recoveredValue6)).spr_u2502__uFEFF__u2014_())))))).toString())));
               throw recoveredValue23;
               }
            }
         }
      }
   }
}
