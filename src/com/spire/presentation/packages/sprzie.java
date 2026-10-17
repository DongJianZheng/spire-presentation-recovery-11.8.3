package com.spire.presentation.packages;

public class sprzie extends sprkra {
   private boolean spr_u201D_ ;
   private sproce[] spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();

      int i;
      for (int j = i = 0; j != this.spr_u2031_.length; j = i) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_[i++]);
      }

      return this.spr_u201D_ ? new sprjve(sprlre) : new sprhle(sprlre);
   }

   

   public static com.spire.presentation.packages.sprzie spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprzie);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprzie)(null);
         } else {
            com.spire.presentation.packages.sprzie recoveredValue3 = new com.spire.presentation.packages.sprzie((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprzie)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprzie recoveredValue4 = (com.spire.presentation.packages.sprzie)(arg0);
         return (com.spire.presentation.packages.sprzie)(recoveredValue4);
      }
   }

   public sproce[] spr_u2583__u21A0_/* $VF was: spr▃↠ */() {
      return this.spr_u2031_;
   }


   public sprzie(com.spire.presentation.packages.sproce[] arg0) {
      super();
      this.spr_u201D_ = ((1 & 1) != 0);
      this.spr_u2031_ = arg0;
      return;
   }

   private sprzie(com.spire.presentation.packages.sprbne arg0) {
      super();
      this.spr_u201D_ = ((1 & 1) != 0);
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      com.spire.presentation.packages.sproce[] recoveredValue1 = new com.spire.presentation.packages.sproce[recoveredValue0];
      this.spr_u2031_ = recoveredValue1;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         com.spire.presentation.packages.sproce[] recoveredValue6 = ((com.spire.presentation.packages.sprzie)(this)).spr_u2031_;
         int recoveredValue7 = recoveredValue6.length;
         if (recoveredValue4 == recoveredValue7) {
            boolean recoveredValue8 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprjve);
            this.spr_u201D_ = recoveredValue8;
            return;
         } else {
            com.spire.presentation.packages.sproce[] recoveredValue9 = ((com.spire.presentation.packages.sprzie)(this)).spr_u2031_;
            com.spire.presentation.packages.spra recoveredValue10 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue3));
            com.spire.presentation.packages.sproce recoveredValue11 = com.spire.presentation.packages.sproce.spr_u2531__u201C_((java.lang.Object)(recoveredValue10));
            int recoveredValue12 = recoveredValue3 + (1);
            ((java.lang.Object[])(recoveredValue9))[recoveredValue3] = recoveredValue11;
            int recoveredValue13 = (int)(recoveredValue12);
            int recoveredValue14 = (int)(recoveredValue12);
            recoveredValue3 = recoveredValue13;
            recoveredValue4 = recoveredValue14;
            continue looprecoveredValue5;
         }
      }
   }
}
