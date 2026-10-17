package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.Vector;

public class sprcbe extends sprkra {
   private Vector spr_u2031_ ;

   public static com.spire.presentation.packages.sprcbe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprcbe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprcbe)(null);
         } else {
            com.spire.presentation.packages.sprcbe recoveredValue3 = new com.spire.presentation.packages.sprcbe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprcbe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprcbe recoveredValue4 = (com.spire.presentation.packages.sprcbe)(arg0);
         return (com.spire.presentation.packages.sprcbe)(recoveredValue4);
      }
   }

   

   public Vector spr_u2042_/* $VF was: spr⁂ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();

      Enumeration enumeration;
      for (Enumeration enumeration1 = enumeration = this.spr_u2031_.elements(); enumeration1.hasMoreElements(); enumeration1 = enumeration) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */((sprxde)enumeration.nextElement());
      }

      return new sprpse(sprlre);
   }


   public sprcbe(java.util.Vector arg0) {
      super();
      java.util.Vector recoveredValue1 = new java.util.Vector();
      this.spr_u2031_ = recoveredValue1;
      java.util.Enumeration recoveredValue2 = ((java.util.Vector)(arg0)).elements();
      java.util.Enumeration recoveredValue3 = recoveredValue2;
      java.util.Enumeration recoveredValue4 = (java.util.Enumeration)(recoveredValue2);
      looprecoveredValue5: while (true) {
         boolean recoveredValue6 = ((java.util.Enumeration)(recoveredValue4)).hasMoreElements();
         if ((recoveredValue6 ? 1 : 0) == 0) {
            return;
         } else {
            java.util.Vector recoveredValue7 = ((com.spire.presentation.packages.sprcbe)(this)).spr_u2031_;
            java.lang.Object recoveredValue8 = ((java.util.Enumeration)(recoveredValue3)).nextElement();
            ((java.util.Vector)(recoveredValue7)).addElement((java.lang.Object)(recoveredValue8));
            java.util.Enumeration recoveredValue9 = (java.util.Enumeration)(recoveredValue3);
            recoveredValue4 = recoveredValue9;
            continue looprecoveredValue5;
         }
      }
   }

   private sprcbe(com.spire.presentation.packages.sprbne arg0) {
      super();
      java.util.Vector recoveredValue1 = new java.util.Vector();
      this.spr_u2031_ = recoveredValue1;
      java.util.Enumeration recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue3 = recoveredValue2;
      java.util.Enumeration recoveredValue4 = (java.util.Enumeration)(recoveredValue2);
      looprecoveredValue5: while (true) {
         boolean recoveredValue6 = ((java.util.Enumeration)(recoveredValue4)).hasMoreElements();
         if ((recoveredValue6 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue7 = ((java.util.Enumeration)(recoveredValue3)).nextElement();
            com.spire.presentation.packages.sprbne recoveredValue8 = com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
            com.spire.presentation.packages.sprbne recoveredValue9 = recoveredValue8;
            java.util.Vector recoveredValue10 = ((com.spire.presentation.packages.sprcbe)(this)).spr_u2031_;
            com.spire.presentation.packages.sprxde recoveredValue11 = com.spire.presentation.packages.sprxde.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
            ((java.util.Vector)(recoveredValue10)).addElement((java.lang.Object)(recoveredValue11));
            java.util.Enumeration recoveredValue12 = (java.util.Enumeration)(recoveredValue3);
            recoveredValue4 = recoveredValue12;
            continue looprecoveredValue5;
         }
      }
   }
}
