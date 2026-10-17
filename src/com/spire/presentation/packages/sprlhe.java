package com.spire.presentation.packages;

public class sprlhe extends sprkra {
   private sprbfe[] spr_u201D_;
   private sprbfe[] spr_u2031_;

   public sprbfe[] spr_u2157__u21AE_/* $VF was: spr⅗↮ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      if (this.spr_u2031_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 0, new sprpse(this.spr_u2031_)));
      }

      if (this.spr_u201D_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 1, new sprpse(this.spr_u201D_)));
      }

      return new sprpse(sprlre);
   }

   public static com.spire.presentation.packages.sprlhe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprlhe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprlhe)(null);
         } else {
            com.spire.presentation.packages.sprlhe recoveredValue3 = new com.spire.presentation.packages.sprlhe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprlhe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprlhe recoveredValue4 = (com.spire.presentation.packages.sprlhe)(arg0);
         return (com.spire.presentation.packages.sprlhe)(recoveredValue4);
      }
   }

   public sprbfe[] spr_u2526__u21AE_/* $VF was: spr┦↮ */() {
      return this.spr_u201D_;
   }

   


   private sprlhe(com.spire.presentation.packages.sprbne arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      looprecoveredValue2: while (true) {
         boolean recoveredValue3 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
         if ((recoveredValue3 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            com.spire.presentation.packages.spryte recoveredValue5 = com.spire.presentation.packages.spryte.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
            com.spire.presentation.packages.spryte recoveredValue6 = recoveredValue5;
            int recoveredValue7 = ((com.spire.presentation.packages.spryte)(recoveredValue5)).spr_u2502__uFEFF__u2014_();
            switch (recoveredValue7) {
               case 0: {
               com.spire.presentation.packages.sprlhe recoveredValue8 = (com.spire.presentation.packages.sprlhe)(this);
               looprecoveredValue9: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprlhe recoveredValue10 = (com.spire.presentation.packages.sprlhe)(recoveredValue8);
                     recoveredValue8 = recoveredValue10;
                     continue looprecoveredValue9;
                  } else {
                     com.spire.presentation.packages.sprbne recoveredValue11 = com.spire.presentation.packages.sprbne.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue6), (boolean)(((0 & 1) != 0)));
                     com.spire.presentation.packages.sprbfe[] recoveredValue12 = recoveredValue8.spr_u2109__u21AE_((com.spire.presentation.packages.sprbne)(recoveredValue11));
                     ((com.spire.presentation.packages.sprlhe)(recoveredValue8)).spr_u2031_ = recoveredValue12;
                     continue looprecoveredValue2;
                  }
               }
               }
               case 1: {
               com.spire.presentation.packages.sprbne recoveredValue13 = com.spire.presentation.packages.sprbne.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue6), (boolean)(((0 & 1) != 0)));
               com.spire.presentation.packages.sprbfe[] recoveredValue14 = this.spr_u2109__u21AE_((com.spire.presentation.packages.sprbne)(recoveredValue13));
               this.spr_u201D_ = recoveredValue14;
               continue looprecoveredValue2;
               }
               default: {
               continue looprecoveredValue2;
               }
            }
         }
      }
   }

   public sprlhe(com.spire.presentation.packages.sprbfe[] arg0, com.spire.presentation.packages.sprbfe[] arg1) {
      super();
      if (arg0 == null) {
         if (arg1 == null) {
            return;
         } else {
            this.spr_u201D_ = arg1;
            return;
         }
      } else {
         this.spr_u2031_ = arg0;
         if (arg1 == null) {
            return;
         } else {
            this.spr_u201D_ = arg1;
            return;
         }
      }
   }

   private com.spire.presentation.packages.sprbfe[] spr_u2109__u21AE_(com.spire.presentation.packages.sprbne arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      com.spire.presentation.packages.sprbfe[] recoveredValue1 = new com.spire.presentation.packages.sprbfe[recoveredValue0];
      com.spire.presentation.packages.sprbfe[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = recoveredValue2.length;
         if (recoveredValue5 == recoveredValue7) {
            return (com.spire.presentation.packages.sprbfe[])(recoveredValue2);
         } else {
            com.spire.presentation.packages.spra recoveredValue8 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue4));
            com.spire.presentation.packages.sprbfe recoveredValue9 = com.spire.presentation.packages.sprbfe.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
            int recoveredValue10 = recoveredValue4 + (1);
            ((java.lang.Object[])(recoveredValue2))[recoveredValue4] = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue10);
            recoveredValue4 = recoveredValue11;
            recoveredValue5 = recoveredValue12;
            continue looprecoveredValue6;
         }
      }
   }
}
