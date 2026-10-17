package com.spire.presentation.packages;

import java.util.Enumeration;

public class spreie extends sprkra {
   private sprxue spr_u203C_;
   private sprtce spr_u201D_;
   private sprxue spr_u2031_;

      public spreie(com.spire.presentation.packages.sprbne arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprtce recoveredValue5 = new com.spire.presentation.packages.sprtce((com.spire.presentation.packages.sprbne)(((com.spire.presentation.packages.sprbne)((java.lang.Object)((((java.util.Enumeration)(recoveredValue1)).nextElement()))))));
      this.spr_u201D_ = recoveredValue5;
      looprecoveredValue6: while (true) {
         boolean recoveredValue7 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
         if ((recoveredValue7 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue8 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            com.spire.presentation.packages.sprhse recoveredValue9 = (com.spire.presentation.packages.sprhse)((java.lang.Object)(recoveredValue8));
            com.spire.presentation.packages.sprhse recoveredValue10 = recoveredValue9;
            int recoveredValue11 = ((com.spire.presentation.packages.sprhse)(recoveredValue9)).spr_u2502__uFEFF__u2014_();
            if (recoveredValue11 != 0) {
               int recoveredValue12 = ((com.spire.presentation.packages.sprhse)(recoveredValue10)).spr_u2502__uFEFF__u2014_();
               if (recoveredValue12 != 2) {
                  continue looprecoveredValue6;
               } else {
                  com.spire.presentation.packages.sprvva recoveredValue13 = ((com.spire.presentation.packages.sprhse)(recoveredValue10)).spr_u2514__u2022_();
                  com.spire.presentation.packages.sprxue recoveredValue14 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue13));
                  this.spr_u2031_ = recoveredValue14;
                  continue looprecoveredValue6;
               }
            } else {
               com.spire.presentation.packages.sprvva recoveredValue15 = ((com.spire.presentation.packages.sprhse)(recoveredValue10)).spr_u2514__u2022_();
               com.spire.presentation.packages.sprxue recoveredValue16 = (com.spire.presentation.packages.sprxue)((java.lang.Object)(recoveredValue15));
               this.spr_u203C_ = recoveredValue16;
               continue looprecoveredValue6;
            }
         }
      }
   }


      public spreie(com.spire.presentation.packages.sprtce arg0, com.spire.presentation.packages.sprxue arg1, com.spire.presentation.packages.sprxue arg2) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u203C_ = arg1;
      this.spr_u2031_ = arg2;
      return;
   }


   public sprxue spr_u2440__u21AE_/* $VF was: spr⑀↮ */() {
      return this.spr_u203C_;
   }

   public sprtce spr_u252C__u21AE_/* $VF was: spr┬↮ */() {
      return this.spr_u201D_;
   }

   public sprxue spr_u2501__u21AE_/* $VF was: spr━↮ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      if (this.spr_u203C_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(0, this.spr_u203C_));
      }

      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(2, this.spr_u2031_));
      return new sprpse(sprlre);
   }
}
