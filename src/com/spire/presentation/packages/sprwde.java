package com.spire.presentation.packages;

public class sprwde extends sprkra {
   private sprtzd spr_u201D_;
   private sprmee[] spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrex = new sprlre();
      if (this.spr_u201D_ != null) {
         sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      }

      if (this.spr_u2031_ != null) {
         sprlre sprlrex__local15_17 = new sprlre();

         int i;
         for (int j = i = 0; j < this.spr_u2031_.length; j = i) {
            sprlrex__local15_17.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_[i++]);
         }

         sprlrex__local15_17.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprpse(sprlrex__local15_17));
      }

      return new sprpse(sprlrex);
   }

   

   public static com.spire.presentation.packages.sprwde spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprwde);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprwde)(null);
         } else {
            com.spire.presentation.packages.sprwde recoveredValue3 = new com.spire.presentation.packages.sprwde((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprwde)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprwde recoveredValue4 = (com.spire.presentation.packages.sprwde)(arg0);
         return (com.spire.presentation.packages.sprwde)(recoveredValue4);
      }
   }

   

   

   public sprtzd spr_u257D__u21AE_/* $VF was: spr╽↮ */() {
      return this.spr_u201D_;
   }

   public sprmee[] spr_u2019__u21C7_/* $VF was: spr’⇇ */() {
      return this.spr_u2031_;
   }


   public sprwde(com.spire.presentation.packages.sprmee[] arg0) {
      super();
      this.spr_u201D_ = null;
      this.spr_u2031_ = arg0;
      return;
   }

   public sprwde(com.spire.presentation.packages.sprtzd arg0, com.spire.presentation.packages.sprmee[] arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }

   public sprwde(com.spire.presentation.packages.sprtzd arg0) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = null;
      return;
   }

   private sprwde(com.spire.presentation.packages.sprbne arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (!(recoveredValue2 >= 1)) {
         java.lang.IllegalArgumentException recoveredValue6 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprpaf.spr_u2156__u201C_((java.lang.String)(("l^\"^`[gRvB\"Xl\u0011QToPlEkRqxlWmCoPvXm_"))))));
         throw recoveredValue6;
      }
      java.lang.Object recoveredValue7 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
      java.lang.Object recoveredValue8 = recoveredValue7;
      boolean recoveredValue9 = ((java.lang.Object)(recoveredValue7) instanceof com.spire.presentation.packages.sprtzd);
      if ((recoveredValue9 ? 1 : 0) == 0) {
         if (recoveredValue8 == null) {
            return;
         } else {
            com.spire.presentation.packages.sprbne recoveredValue10 = com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
            com.spire.presentation.packages.sprbne recoveredValue11 = recoveredValue10;
            int recoveredValue12 = ((com.spire.presentation.packages.sprbne)(recoveredValue11)).spr_u2339_();
            com.spire.presentation.packages.sprmee[] recoveredValue13 = new com.spire.presentation.packages.sprmee[recoveredValue12];
            this.spr_u2031_ = recoveredValue13;
            int recoveredValue14 = 0;
            int recoveredValue15 = (int)(recoveredValue14);
            int recoveredValue16 = (int)(0);
            looprecoveredValue17: while (true) {
               int recoveredValue18 = ((com.spire.presentation.packages.sprbne)(recoveredValue11)).spr_u2339_();
               if (recoveredValue16 >= recoveredValue18) {
                  return;
               } else {
                  com.spire.presentation.packages.sprmee[] recoveredValue19 = ((com.spire.presentation.packages.sprwde)(this)).spr_u2031_;
                  com.spire.presentation.packages.spra recoveredValue20 = ((com.spire.presentation.packages.sprbne)(recoveredValue11)).spr_u2026__u222B_((int)(recoveredValue15));
                  com.spire.presentation.packages.sprmee recoveredValue21 = com.spire.presentation.packages.sprmee.spr_u2531__u201C_((java.lang.Object)(recoveredValue20));
                  int recoveredValue22 = recoveredValue15 + (1);
                  ((java.lang.Object[])(recoveredValue19))[recoveredValue15] = recoveredValue21;
                  int recoveredValue23 = (int)(recoveredValue22);
                  int recoveredValue24 = (int)(recoveredValue22);
                  recoveredValue15 = recoveredValue23;
                  recoveredValue16 = recoveredValue24;
                  continue looprecoveredValue17;
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprtzd recoveredValue25 = com.spire.presentation.packages.sprtzd.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
         this.spr_u201D_ = recoveredValue25;
         boolean recoveredValue26 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
         if ((recoveredValue26 ? 1 : 0) == 0) {
            java.lang.Object recoveredValue27 = null;
            if (recoveredValue27 == null) {
               return;
            } else {
               com.spire.presentation.packages.sprbne recoveredValue28 = com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)((java.lang.Object)(recoveredValue27)));
               com.spire.presentation.packages.sprbne recoveredValue29 = recoveredValue28;
               int recoveredValue30 = ((com.spire.presentation.packages.sprbne)(recoveredValue29)).spr_u2339_();
               com.spire.presentation.packages.sprmee[] recoveredValue31 = new com.spire.presentation.packages.sprmee[recoveredValue30];
               this.spr_u2031_ = recoveredValue31;
               int recoveredValue32 = 0;
               int recoveredValue33 = (int)(recoveredValue32);
               int recoveredValue34 = (int)(0);
               looprecoveredValue35: while (true) {
                  int recoveredValue36 = ((com.spire.presentation.packages.sprbne)(recoveredValue29)).spr_u2339_();
                  if (recoveredValue34 >= recoveredValue36) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprmee[] recoveredValue37 = ((com.spire.presentation.packages.sprwde)(this)).spr_u2031_;
                     com.spire.presentation.packages.spra recoveredValue38 = ((com.spire.presentation.packages.sprbne)(recoveredValue29)).spr_u2026__u222B_((int)(recoveredValue33));
                     com.spire.presentation.packages.sprmee recoveredValue39 = com.spire.presentation.packages.sprmee.spr_u2531__u201C_((java.lang.Object)(recoveredValue38));
                     int recoveredValue40 = recoveredValue33 + (1);
                     ((java.lang.Object[])(recoveredValue37))[recoveredValue33] = recoveredValue39;
                     int recoveredValue41 = (int)(recoveredValue40);
                     int recoveredValue42 = (int)(recoveredValue40);
                     recoveredValue33 = recoveredValue41;
                     recoveredValue34 = recoveredValue42;
                     continue looprecoveredValue35;
                  }
               }
            }
         } else {
            java.lang.Object recoveredValue43 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            java.lang.Object recoveredValue44 = recoveredValue43;
            if (recoveredValue43 == null) {
               return;
            } else {
               com.spire.presentation.packages.sprbne recoveredValue45 = com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(recoveredValue44));
               com.spire.presentation.packages.sprbne recoveredValue46 = recoveredValue45;
               int recoveredValue47 = ((com.spire.presentation.packages.sprbne)(recoveredValue46)).spr_u2339_();
               com.spire.presentation.packages.sprmee[] recoveredValue48 = new com.spire.presentation.packages.sprmee[recoveredValue47];
               this.spr_u2031_ = recoveredValue48;
               int recoveredValue49 = 0;
               int recoveredValue50 = (int)(recoveredValue49);
               int recoveredValue51 = (int)(0);
               looprecoveredValue52: while (true) {
                  int recoveredValue53 = ((com.spire.presentation.packages.sprbne)(recoveredValue46)).spr_u2339_();
                  if (recoveredValue51 >= recoveredValue53) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprmee[] recoveredValue54 = ((com.spire.presentation.packages.sprwde)(this)).spr_u2031_;
                     com.spire.presentation.packages.spra recoveredValue55 = ((com.spire.presentation.packages.sprbne)(recoveredValue46)).spr_u2026__u222B_((int)(recoveredValue50));
                     com.spire.presentation.packages.sprmee recoveredValue56 = com.spire.presentation.packages.sprmee.spr_u2531__u201C_((java.lang.Object)(recoveredValue55));
                     int recoveredValue57 = recoveredValue50 + (1);
                     ((java.lang.Object[])(recoveredValue54))[recoveredValue50] = recoveredValue56;
                     int recoveredValue58 = (int)(recoveredValue57);
                     int recoveredValue59 = (int)(recoveredValue57);
                     recoveredValue50 = recoveredValue58;
                     recoveredValue51 = recoveredValue59;
                     continue looprecoveredValue52;
                  }
               }
            }
         }
      }
   }
}
