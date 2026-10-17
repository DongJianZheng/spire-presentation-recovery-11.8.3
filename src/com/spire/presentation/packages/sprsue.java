package com.spire.presentation.packages;

public class sprsue extends sprkra {
   private sprbne spr_u201D_;
   private sprbne spr_u2031_;

   public static com.spire.presentation.packages.sprsue spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprsue);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprsue)(null);
         } else {
            com.spire.presentation.packages.sprsue recoveredValue3 = new com.spire.presentation.packages.sprsue((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprsue)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprsue recoveredValue4 = (com.spire.presentation.packages.sprsue)(arg0);
         return (com.spire.presentation.packages.sprsue)(recoveredValue4);
      }
   }

   public sprtne[] spr_u215C__u222B_/* $VF was: spr⅜∫ */() {
      if (this.spr_u2031_ == null) {
         return null;
      }

      sprtne[] asprtne1 = new sprtne[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprtne[] asprtne = asprtne1;

      int i;
      for (int j = i = 0; j != asprtne.length; j = i) {
         int k = i;
         sprtne sprtne = com.spire.presentation.packages.sprtne.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprtne[k] = sprtne;
      }

      return asprtne;
   }

   public sprdte[] spr_u2502__uFE34_/* $VF was: spr│︴ */() {
      sprdte[] asprdte1 = new sprdte[this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprdte[] asprdte = asprdte1;

      int i;
      for (int j = i = 0; j != asprdte.length; j = i) {
         int k = i;
         sprdte sprdte = com.spire.presentation.packages.sprdte.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprdte[k] = sprdte;
      }

      return asprdte;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      if (this.spr_u2031_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 1, this.spr_u2031_));
      }

      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      return new sprpse(sprlre);
   }

   


   private sprsue(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = 0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue1 <= 1) {
         com.spire.presentation.packages.spra recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue0));
         com.spire.presentation.packages.sprbne recoveredValue3 = com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
         this.spr_u201D_ = recoveredValue3;
         return;
      } else {
         com.spire.presentation.packages.spra recoveredValue4 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue0));
         com.spire.presentation.packages.spryte recoveredValue5 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue4));
         int recoveredValue6 = recoveredValue0 + (1);
         com.spire.presentation.packages.sprbne recoveredValue7 = com.spire.presentation.packages.sprbne.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue5), (boolean)(((1 & 1) != 0)));
         this.spr_u2031_ = recoveredValue7;
         com.spire.presentation.packages.spra recoveredValue8 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue6));
         com.spire.presentation.packages.sprbne recoveredValue9 = com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
         this.spr_u201D_ = recoveredValue9;
         return;
      }
   }

   public sprsue(com.spire.presentation.packages.sprtne[] arg0, com.spire.presentation.packages.sprdte[] arg1) {
      super();
      if (!(arg1 != null)) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spryym.spr_u2156__u201C_((java.lang.String)(("Ru\u0010t\u0005h\u001bt\u0010 Ud\u0014i\u001bh\u0001'\u0017bUi\u0000k\u0019"))))));
         throw recoveredValue3;
      }
      if (arg0 == null) {
         com.spire.presentation.packages.sprlre recoveredValue5 = new com.spire.presentation.packages.sprlre();
         com.spire.presentation.packages.sprlre recoveredValue6 = recoveredValue5;
         int recoveredValue7 = 0;
         int recoveredValue8 = (int)(recoveredValue7);
         int recoveredValue9 = (int)(0);
         looprecoveredValue10: while (true) {
            int recoveredValue11 = arg1.length;
            if (recoveredValue9 >= recoveredValue11) {
               com.spire.presentation.packages.sprpse recoveredValue13 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.sprlre)(recoveredValue6));
               this.spr_u201D_ = recoveredValue13;
               return;
            } else {
               int recoveredValue14 = recoveredValue8 + (1);
               com.spire.presentation.packages.sprdte recoveredValue15 = arg1[recoveredValue8];
               ((com.spire.presentation.packages.sprlre)(recoveredValue6)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue15));
               int recoveredValue16 = (int)(recoveredValue14);
               int recoveredValue17 = (int)(recoveredValue14);
               recoveredValue8 = recoveredValue16;
               recoveredValue9 = recoveredValue17;
               continue looprecoveredValue10;
            }
         }
      } else {
         com.spire.presentation.packages.sprlre recoveredValue19 = new com.spire.presentation.packages.sprlre();
         com.spire.presentation.packages.sprlre recoveredValue20 = recoveredValue19;
         int recoveredValue21 = 0;
         int recoveredValue22 = (int)(recoveredValue21);
         int recoveredValue23 = (int)(0);
         looprecoveredValue24: while (true) {
            int recoveredValue25 = arg0.length;
            if (recoveredValue23 >= recoveredValue25) {
               com.spire.presentation.packages.sprpse recoveredValue27 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.sprlre)(recoveredValue20));
               this.spr_u2031_ = recoveredValue27;
               com.spire.presentation.packages.sprlre recoveredValue29 = new com.spire.presentation.packages.sprlre();
               com.spire.presentation.packages.sprlre recoveredValue30 = recoveredValue29;
               int recoveredValue31 = 0;
               int recoveredValue32 = (int)(recoveredValue31);
               int recoveredValue33 = (int)(0);
               looprecoveredValue34: while (true) {
                  int recoveredValue35 = arg1.length;
                  if (recoveredValue33 >= recoveredValue35) {
                     com.spire.presentation.packages.sprpse recoveredValue37 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.sprlre)(recoveredValue30));
                     this.spr_u201D_ = recoveredValue37;
                     return;
                  } else {
                     int recoveredValue38 = recoveredValue32 + (1);
                     com.spire.presentation.packages.sprdte recoveredValue39 = arg1[recoveredValue32];
                     ((com.spire.presentation.packages.sprlre)(recoveredValue30)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue39));
                     int recoveredValue40 = (int)(recoveredValue38);
                     int recoveredValue41 = (int)(recoveredValue38);
                     recoveredValue32 = recoveredValue40;
                     recoveredValue33 = recoveredValue41;
                     continue looprecoveredValue34;
                  }
               }
            } else {
               int recoveredValue42 = recoveredValue22 + (1);
               com.spire.presentation.packages.sprtne recoveredValue43 = arg0[recoveredValue22];
               ((com.spire.presentation.packages.sprlre)(recoveredValue20)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue43));
               int recoveredValue44 = (int)(recoveredValue42);
               int recoveredValue45 = (int)(recoveredValue42);
               recoveredValue22 = recoveredValue44;
               recoveredValue23 = recoveredValue45;
               continue looprecoveredValue24;
            }
         }
      }
   }
}
