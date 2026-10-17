package com.spire.presentation.packages;

import java.util.Vector;

public class sprhcm extends sprqqe {
   private sprtjm spr_u201D_;
   private sprszm spr_u2031_;

   

   

   public sprktm[] spr_u2447__u21AE_/* $VF was: spr⑇↮ */() {
      sprktm[] asprktm1 = new sprktm[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprktm[] asprktm = asprktm1;

      int i;
      for (int j = i = 0; j != this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         int k = i;
         sprktm sprktm = com.spire.presentation.packages.sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprktm[k] = sprktm;
      }

      return asprktm;
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      return new sprcen(sprrvm);
   }

   public sprtjm spr_u21A0__u21C7_/* $VF was: spr↠⇇ */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprhcm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprhcm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprhcm)(null);
         } else {
            com.spire.presentation.packages.sprhcm recoveredValue3 = new com.spire.presentation.packages.sprhcm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprhcm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprhcm recoveredValue4 = (com.spire.presentation.packages.sprhcm)(arg0);
         return (com.spire.presentation.packages.sprhcm)(recoveredValue4);
      }
   }

   private static com.spire.presentation.packages.sprrvm spr_u21C7__u21C7_(java.util.Vector arg0) {
      com.spire.presentation.packages.sprrvm recoveredValue2 = new com.spire.presentation.packages.sprrvm((int)((((java.util.Vector)(arg0)).size())));
      com.spire.presentation.packages.sprrvm recoveredValue3 = recoveredValue2;
      java.util.Enumeration recoveredValue4 = ((java.util.Vector)(arg0)).elements();
      java.util.Enumeration recoveredValue5 = recoveredValue4;
      java.util.Enumeration recoveredValue6 = (java.util.Enumeration)(recoveredValue4);
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((java.util.Enumeration)(recoveredValue6)).hasMoreElements();
         if ((recoveredValue8 ? 1 : 0) == 0) {
            return (com.spire.presentation.packages.sprrvm)(recoveredValue3);
         } else {
            java.lang.Object recoveredValue9 = ((java.util.Enumeration)(recoveredValue5)).nextElement();
            java.lang.Object recoveredValue10 = recoveredValue9;
            boolean recoveredValue11 = (recoveredValue9 instanceof java.math.BigInteger);
            if ((recoveredValue11 ? 1 : 0) == 0) {
               boolean recoveredValue12 = (recoveredValue10 instanceof java.lang.Integer);
               if ((recoveredValue12 ? 1 : 0) == 0) {
                  java.lang.IllegalArgumentException recoveredValue14 = new java.lang.IllegalArgumentException();
                  throw recoveredValue14;
               } else {
                  com.spire.presentation.packages.sprktm recoveredValue19 = new com.spire.presentation.packages.sprktm((long)(((long)((((java.lang.Integer)(((java.lang.Integer)(recoveredValue10)))).intValue())))));
                  com.spire.presentation.packages.sprktm recoveredValue20 = recoveredValue19;
                  ((com.spire.presentation.packages.sprrvm)(recoveredValue3)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue20));
                  java.util.Enumeration recoveredValue21 = (java.util.Enumeration)(recoveredValue5);
                  recoveredValue6 = recoveredValue21;
                  continue looprecoveredValue7;
               }
            } else {
               com.spire.presentation.packages.sprktm recoveredValue24 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)(((java.math.BigInteger)(recoveredValue10))));
               com.spire.presentation.packages.sprktm recoveredValue25 = recoveredValue24;
               ((com.spire.presentation.packages.sprrvm)(recoveredValue3)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue25));
               java.util.Enumeration recoveredValue26 = (java.util.Enumeration)(recoveredValue5);
               recoveredValue6 = recoveredValue26;
               continue looprecoveredValue7;
            }
         }
      }
   }


   public sprhcm(java.lang.String arg0, java.util.Vector arg1) {
      com.spire.presentation.packages.sprrvm recoveredValue0 = com.spire.presentation.packages.sprhcm.spr_u21C7__u21C7_((java.util.Vector)(arg1));
      this((java.lang.String)(arg0), (com.spire.presentation.packages.sprrvm)(recoveredValue0));
      return;
   }

   public sprhcm(com.spire.presentation.packages.sprtjm arg0, com.spire.presentation.packages.sprrvm arg1) {
      super();
      this.spr_u201D_ = arg0;
      com.spire.presentation.packages.sprcen recoveredValue1 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(arg1));
      this.spr_u2031_ = recoveredValue1;
      return;
   }

   public sprhcm(java.lang.String arg0, com.spire.presentation.packages.sprrvm arg1) {
      com.spire.presentation.packages.sprtjm recoveredValue1 = new com.spire.presentation.packages.sprtjm((java.lang.String)(arg0));
      this((com.spire.presentation.packages.sprtjm)(recoveredValue1), (com.spire.presentation.packages.sprrvm)(arg1));
      return;
   }

   private sprhcm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprcnx.spr_u2156__u201C_((java.lang.String)(("\u0007-!l6)49 \"&)e?,6 ve"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      com.spire.presentation.packages.sprco recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprtjm recoveredValue12 = com.spire.presentation.packages.sprtjm.spr_u2531__u201C_((java.lang.Object)(recoveredValue11));
      this.spr_u201D_ = recoveredValue12;
      com.spire.presentation.packages.sprco recoveredValue13 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprszm recoveredValue14 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
      this.spr_u2031_ = recoveredValue14;
      return;
   }
}
