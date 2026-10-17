package com.spire.presentation.packages;

import java.util.Vector;

public class spruce extends sprkra {
   private sprbne spr_u201D_;
   private sprpee spr_u2031_;

   public sprooe[] spr_u2447__u21AE_/* $VF was: spr⑇↮ */() {
      sprooe[] asprooe1 = new sprooe[this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprooe[] asprooe = asprooe1;

      int i;
      for (int j = i = 0; j != this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         int k = i;
         sprooe sprooe = com.spire.presentation.packages.sprooe.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprooe[k] = sprooe;
      }

      return asprooe;
   }

   public static com.spire.presentation.packages.spruce spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.spruce);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.spruce)(null);
         } else {
            com.spire.presentation.packages.spruce recoveredValue3 = new com.spire.presentation.packages.spruce((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spruce)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spruce recoveredValue4 = (com.spire.presentation.packages.spruce)(arg0);
         return (com.spire.presentation.packages.spruce)(recoveredValue4);
      }
   }

   public sprpee spr_u21A0__u21C7_/* $VF was: spr↠⇇ */() {
      return this.spr_u2031_;
   }

   

   

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      return new sprpse(sprlre);
   }

   private static com.spire.presentation.packages.sprlre spr_u21C7__u21C7_(java.util.Vector arg0) {
      com.spire.presentation.packages.sprlre recoveredValue1 = new com.spire.presentation.packages.sprlre();
      com.spire.presentation.packages.sprlre recoveredValue2 = recoveredValue1;
      java.util.Enumeration recoveredValue3 = ((java.util.Vector)(arg0)).elements();
      java.util.Enumeration recoveredValue4 = recoveredValue3;
      java.util.Enumeration recoveredValue5 = (java.util.Enumeration)(recoveredValue3);
      looprecoveredValue6: while (true) {
         boolean recoveredValue7 = ((java.util.Enumeration)(recoveredValue5)).hasMoreElements();
         if ((recoveredValue7 ? 1 : 0) == 0) {
            return (com.spire.presentation.packages.sprlre)(recoveredValue2);
         } else {
            java.lang.Object recoveredValue8 = ((java.util.Enumeration)(recoveredValue4)).nextElement();
            java.lang.Object recoveredValue9 = recoveredValue8;
            boolean recoveredValue10 = (recoveredValue8 instanceof java.math.BigInteger);
            if ((recoveredValue10 ? 1 : 0) == 0) {
               boolean recoveredValue11 = (recoveredValue9 instanceof java.lang.Integer);
               if ((recoveredValue11 ? 1 : 0) == 0) {
                  java.lang.IllegalArgumentException recoveredValue13 = new java.lang.IllegalArgumentException();
                  throw recoveredValue13;
               } else {
                  com.spire.presentation.packages.sprooe recoveredValue18 = new com.spire.presentation.packages.sprooe((long)(((long)((((java.lang.Integer)(((java.lang.Integer)(recoveredValue9)))).intValue())))));
                  com.spire.presentation.packages.sprooe recoveredValue19 = recoveredValue18;
                  ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue19));
                  java.util.Enumeration recoveredValue20 = (java.util.Enumeration)(recoveredValue4);
                  recoveredValue5 = recoveredValue20;
                  continue looprecoveredValue6;
               }
            } else {
               com.spire.presentation.packages.sprooe recoveredValue23 = new com.spire.presentation.packages.sprooe((java.math.BigInteger)(((java.math.BigInteger)(recoveredValue9))));
               com.spire.presentation.packages.sprooe recoveredValue24 = recoveredValue23;
               ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue24));
               java.util.Enumeration recoveredValue25 = (java.util.Enumeration)(recoveredValue4);
               recoveredValue5 = recoveredValue25;
               continue looprecoveredValue6;
            }
         }
      }
   }


   public spruce(java.lang.String arg0, com.spire.presentation.packages.sprlre arg1) {
      com.spire.presentation.packages.sprpee recoveredValue1 = new com.spire.presentation.packages.sprpee((java.lang.String)(arg0));
      this((com.spire.presentation.packages.sprpee)(recoveredValue1), (com.spire.presentation.packages.sprlre)(arg1));
      return;
   }

   public spruce(java.lang.String arg0, java.util.Vector arg1) {
      com.spire.presentation.packages.sprlre recoveredValue0 = com.spire.presentation.packages.spruce.spr_u21C7__u21C7_((java.util.Vector)(arg1));
      this((java.lang.String)(arg0), (com.spire.presentation.packages.sprlre)(recoveredValue0));
      return;
   }

   public spruce(com.spire.presentation.packages.sprpee arg0, com.spire.presentation.packages.sprlre arg1) {
      super();
      this.spr_u2031_ = arg0;
      com.spire.presentation.packages.sprpse recoveredValue1 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.sprlre)(arg1));
      this.spr_u201D_ = recoveredValue1;
      return;
   }

   private spruce(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprsvh.spr_u2156__u201C_((java.lang.String)(("$\u0014\u0002U\u0015\u0010\u0017\u0000\u0003\u001b\u0005\u0010F\u0006\u000f\u000f\u0003OF"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      com.spire.presentation.packages.spra recoveredValue11 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprpee recoveredValue12 = com.spire.presentation.packages.sprpee.spr_u2531__u201C_((java.lang.Object)(recoveredValue11));
      this.spr_u2031_ = recoveredValue12;
      com.spire.presentation.packages.spra recoveredValue13 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprbne recoveredValue14 = com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
      this.spr_u201D_ = recoveredValue14;
      return;
   }
}
