package com.spire.presentation.packages;

import java.util.Set;
import org.w3c.dom.Element;

public final class sprsrca implements sprcja {
   public final sprgnca spr_u2031_;

   public sprsrca(sprgnca sprgnca) {
      this.spr_u2031_ = sprgnca;
   }

   @Override
   public void spr_u222B__u2026_(org.w3c.dom.Element arg0) {
      java.lang.String recoveredValue0 = ((org.w3c.dom.Element)(arg0)).getNodeName();
      java.lang.String[] recoveredValue1 = new java.lang.String[3];
      java.lang.String recoveredValue2 = "s}F{[kG}Wz";
      java.lang.String recoveredValue3 = com.spire.presentation.packages.sprbzo.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue3;
      java.lang.String recoveredValue4 = "StwhWluljhshu~";
      java.lang.String recoveredValue5 = com.spire.presentation.packages.sprjkg.spr_u2156__u201C_((java.lang.String)(recoveredValue4));
      ((java.lang.Object[])(recoveredValue1))[1] = recoveredValue5;
      java.lang.String recoveredValue6 = "bh@h_lFl@z";
      java.lang.String recoveredValue7 = com.spire.presentation.packages.sprbzo.spr_u2156__u201C_((java.lang.String)(recoveredValue6));
      ((java.lang.Object[])(recoveredValue1))[2] = recoveredValue7;
      int recoveredValue8 = com.spire.presentation.packages.sprzica.spr_u2022__u2157_((java.lang.String)(recoveredValue0), (java.lang.String[])(recoveredValue1));
      switch (recoveredValue8) {
         case 0: {
         org.w3c.dom.Element recoveredValue9 = (org.w3c.dom.Element)(arg0);
         looprecoveredValue10: while (true) {
            if (0 != 0) {
               org.w3c.dom.Element recoveredValue11 = (org.w3c.dom.Element)(recoveredValue9);
               recoveredValue9 = recoveredValue11;
               continue looprecoveredValue10;
            } else {
               java.util.Set recoveredValue12 = com.spire.presentation.packages.sprzica.spr_u233A__u2157_((org.w3c.dom.Element)(recoveredValue9));
               java.util.Set recoveredValue13 = recoveredValue12;
               com.spire.presentation.packages.sprgnca recoveredValue14 = ((com.spire.presentation.packages.sprsrca)(this)).spr_u2031_;
               int recoveredValue15 = ((java.util.Set)(recoveredValue13)).size();
               com.spire.presentation.packages.sprcmca[] recoveredValue16 = new com.spire.presentation.packages.sprcmca[recoveredValue15];
               java.lang.Object[] recoveredValue17 = ((java.util.Set)(recoveredValue13)).toArray((java.lang.Object[])(recoveredValue16));
               com.spire.presentation.packages.sprcmca[] recoveredValue18 = (com.spire.presentation.packages.sprcmca[])((java.lang.Object)(recoveredValue17));
               ((com.spire.presentation.packages.sprmjca)(recoveredValue14)).spr_u201D_ = recoveredValue18;
               return;
            }
         }
         }
         case 1: {
         java.util.Set recoveredValue19 = com.spire.presentation.packages.sprzica.spr_u322B__u20E1__u2157_((org.w3c.dom.Element)(arg0));
         java.util.Set recoveredValue20 = recoveredValue19;
         com.spire.presentation.packages.sprgnca recoveredValue21 = ((com.spire.presentation.packages.sprsrca)(this)).spr_u2031_;
         int recoveredValue22 = ((java.util.Set)(recoveredValue20)).size();
         java.lang.String[] recoveredValue23 = new java.lang.String[recoveredValue22];
         java.lang.Object[] recoveredValue24 = ((java.util.Set)(recoveredValue20)).toArray((java.lang.Object[])(recoveredValue23));
         java.lang.String[] recoveredValue25 = (java.lang.String[])((java.lang.Object)(recoveredValue24));
         ((com.spire.presentation.packages.sprgnca)(recoveredValue21)).spr_u201D_ = recoveredValue25;
         return;
         }
         case 2: {
         com.spire.presentation.packages.sprgnca recoveredValue26 = ((com.spire.presentation.packages.sprsrca)(this)).spr_u2031_;
         java.util.Set recoveredValue27 = com.spire.presentation.packages.sprzica.spr_u253A__u2158_((org.w3c.dom.Element)(arg0), (com.spire.presentation.packages.sprmjca)(recoveredValue26));
         java.util.Set recoveredValue28 = recoveredValue27;
         com.spire.presentation.packages.sprgnca recoveredValue29 = ((com.spire.presentation.packages.sprsrca)(this)).spr_u2031_;
         int recoveredValue30 = ((java.util.Set)(recoveredValue28)).size();
         com.spire.presentation.packages.sprpqca[] recoveredValue31 = new com.spire.presentation.packages.sprpqca[recoveredValue30];
         java.lang.Object[] recoveredValue32 = ((java.util.Set)(recoveredValue28)).toArray((java.lang.Object[])(recoveredValue31));
         com.spire.presentation.packages.sprpqca[] recoveredValue33 = (com.spire.presentation.packages.sprpqca[])((java.lang.Object)(recoveredValue32));
         ((com.spire.presentation.packages.sprmjca)(recoveredValue29)).spr_u2031_ = recoveredValue33;
         return;
         }
         default: {
         com.spire.presentation.packages.sprzica.spr_u2506__u2158_((org.w3c.dom.Element)(arg0));
         return;
         }
      }
   }
}
