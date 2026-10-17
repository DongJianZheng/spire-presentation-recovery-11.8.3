package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.Hashtable;

public class sprjde extends sprkra {
   public sprbne spr_u2031_ ;

   /** @deprecated */
   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   

   public static com.spire.presentation.packages.sprjde spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprjde);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprjde)(null);
         } else {
            com.spire.presentation.packages.sprjde recoveredValue3 = new com.spire.presentation.packages.sprjde((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprjde)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprjde recoveredValue4 = (com.spire.presentation.packages.sprjde)(arg0);
         return (com.spire.presentation.packages.sprjde)(recoveredValue4);
      }
   }

   


   public sprjde(java.util.Hashtable arg0) {
      super();
      this.spr_u2031_ = null;
      com.spire.presentation.packages.sprlre recoveredValue1 = new com.spire.presentation.packages.sprlre();
      com.spire.presentation.packages.sprlre recoveredValue2 = recoveredValue1;
      java.util.Enumeration recoveredValue3 = ((java.util.Hashtable)(arg0)).keys();
      java.util.Enumeration recoveredValue4 = recoveredValue3;
      java.util.Enumeration recoveredValue5 = (java.util.Enumeration)(recoveredValue3);
      looprecoveredValue6: while (true) {
         boolean recoveredValue7 = ((java.util.Enumeration)(recoveredValue5)).hasMoreElements();
         if ((recoveredValue7 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprpse recoveredValue9 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.sprlre)(recoveredValue2));
            this.spr_u2031_ = recoveredValue9;
            return;
         } else {
            java.lang.Object recoveredValue10 = ((java.util.Enumeration)(recoveredValue4)).nextElement();
            java.lang.String recoveredValue11 = (java.lang.String)((java.lang.Object)(recoveredValue10));
            java.lang.String recoveredValue12 = recoveredValue11;
            java.lang.Object recoveredValue13 = ((java.util.Hashtable)(arg0)).get((java.lang.Object)(recoveredValue12));
            java.lang.String recoveredValue14 = (java.lang.String)((java.lang.Object)(recoveredValue13));
            java.lang.String recoveredValue15 = recoveredValue14;
            com.spire.presentation.packages.sprlre recoveredValue17 = new com.spire.presentation.packages.sprlre();
            com.spire.presentation.packages.sprlre recoveredValue18 = recoveredValue17;
            com.spire.presentation.packages.sprtzd recoveredValue20 = new com.spire.presentation.packages.sprtzd((java.lang.String)(recoveredValue12));
            ((com.spire.presentation.packages.sprlre)(recoveredValue18)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue20));
            com.spire.presentation.packages.sprtzd recoveredValue22 = new com.spire.presentation.packages.sprtzd((java.lang.String)(recoveredValue15));
            ((com.spire.presentation.packages.sprlre)(recoveredValue18)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue22));
            com.spire.presentation.packages.sprpse recoveredValue24 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.sprlre)(recoveredValue18));
            ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue24));
            java.util.Enumeration recoveredValue25 = (java.util.Enumeration)(recoveredValue4);
            recoveredValue5 = recoveredValue25;
            continue looprecoveredValue6;
         }
      }
   }

   public sprjde(com.spire.presentation.packages.sprece[] arg0, com.spire.presentation.packages.sprece[] arg1) {
      super();
      this.spr_u2031_ = null;
      com.spire.presentation.packages.sprlre recoveredValue1 = new com.spire.presentation.packages.sprlre();
      com.spire.presentation.packages.sprlre recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = arg0.length;
         if (recoveredValue5 == recoveredValue7) {
            com.spire.presentation.packages.sprpse recoveredValue9 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.sprlre)(recoveredValue2));
            this.spr_u2031_ = recoveredValue9;
            return;
         } else {
            com.spire.presentation.packages.sprlre recoveredValue11 = new com.spire.presentation.packages.sprlre();
            com.spire.presentation.packages.sprlre recoveredValue12 = recoveredValue11;
            com.spire.presentation.packages.sprece recoveredValue13 = arg0[recoveredValue4];
            ((com.spire.presentation.packages.sprlre)(recoveredValue12)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue13));
            com.spire.presentation.packages.sprece recoveredValue14 = arg1[recoveredValue4];
            ((com.spire.presentation.packages.sprlre)(recoveredValue12)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue14));
            int recoveredValue16;
            com.spire.presentation.packages.sprpse recoveredValue17 = new com.spire.presentation.packages.sprpse((switch (0) { default -> {
               recoveredValue16 = recoveredValue4 + (1);
               yield (com.spire.presentation.packages.sprlre)(recoveredValue12);
            } }));
            ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue17));
            int recoveredValue18 = (int)(recoveredValue16);
            int recoveredValue19 = (int)(recoveredValue16);
            recoveredValue4 = recoveredValue18;
            recoveredValue5 = recoveredValue19;
            continue looprecoveredValue6;
         }
      }
   }

   private sprjde(com.spire.presentation.packages.sprbne arg0) {
      super();
      this.spr_u2031_ = null;
      this.spr_u2031_ = arg0;
      return;
   }

   public sprjde(com.spire.presentation.packages.sprece arg0, com.spire.presentation.packages.sprece arg1) {
      super();
      this.spr_u2031_ = null;
      com.spire.presentation.packages.sprlre recoveredValue1 = new com.spire.presentation.packages.sprlre();
      com.spire.presentation.packages.sprlre recoveredValue2 = recoveredValue1;
      ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(arg0));
      ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(arg1));
      com.spire.presentation.packages.sprpse recoveredValue6 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.sprlre)(recoveredValue2)))));
      this.spr_u2031_ = recoveredValue6;
      return;
   }
}
