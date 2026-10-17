package com.spire.presentation.packages;

import java.util.Enumeration;

public class spruge extends sprkra {
   private sprbne spr_u201D_;
   private sprmee spr_u2031_;

   public static com.spire.presentation.packages.spruge spr_u2531__u201C_(java.lang.Object arg0) {
      if (arg0 == null) {
         com.spire.presentation.packages.spruge recoveredValue0 = (com.spire.presentation.packages.spruge)((java.lang.Object)(arg0));
         return (com.spire.presentation.packages.spruge)(recoveredValue0);
      } else {
         boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.spruge);
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.spruge recoveredValue2 = (com.spire.presentation.packages.spruge)((java.lang.Object)(arg0));
            return (com.spire.presentation.packages.spruge)(recoveredValue2);
         }
         boolean recoveredValue3 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprbne);
         if (!((recoveredValue3 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.spruge recoveredValue6 = new com.spire.presentation.packages.spruge((com.spire.presentation.packages.sprbne)(((com.spire.presentation.packages.sprbne)((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spruge)(recoveredValue6);
         }
         java.lang.IllegalArgumentException recoveredValue17 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spruna.spr_u2156__u201C_((java.lang.String)(("\u0006j\u0003c\bg\u0003&\u0000d\u0005c\frOo\u0001&\bc\u001bO\u0001u\u001bg\u0001e\n<O"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).toString())));
         throw recoveredValue17;
      }
   }

   public sprqde[] spr_u244A__u21C7_/* $VF was: spr⑊⇇ */() {
      sprqde[] asprqde1 = new sprqde[this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */()];
      int j = 1;
      sprqde[] asprqde = asprqde1;
      int i = 0;
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = this.spr_u201D_.spr_u2532__u222B_/* $VF was: spr┲∫ */();

      while (enumeration1.hasMoreElements()) {
         j = i;
         enumeration1 = enumeration;
         Object object = enumeration.nextElement();
         i++;
         asprqde[j] = sprqde.spr_u2531__u201C_/* $VF was: spr┱“ */(object);
      }

      return asprqde;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      if (this.spr_u2031_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      }

      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      return new sprpse(sprlre);
   }

   public sprmee spr_u2446__u21C7_/* $VF was: spr⑆⇇ */() {
      return this.spr_u2031_;
   }

   


   private spruge(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      switch (recoveredValue0) {
         case 1: {
         com.spire.presentation.packages.spruge recoveredValue1 = (com.spire.presentation.packages.spruge)(this);
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.spruge recoveredValue3 = (com.spire.presentation.packages.spruge)(recoveredValue1);
               recoveredValue1 = recoveredValue3;
               continue looprecoveredValue2;
            } else {
               com.spire.presentation.packages.spra recoveredValue4 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
               com.spire.presentation.packages.sprbne recoveredValue5 = com.spire.presentation.packages.sprpse.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
               ((com.spire.presentation.packages.spruge)(recoveredValue1)).spr_u201D_ = recoveredValue5;
               return;
            }
         }
         }
         case 2: {
         com.spire.presentation.packages.spra recoveredValue6 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprmee recoveredValue7 = com.spire.presentation.packages.sprmee.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
         this.spr_u2031_ = recoveredValue7;
         com.spire.presentation.packages.spra recoveredValue8 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprbne recoveredValue9 = com.spire.presentation.packages.sprpse.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
         this.spr_u201D_ = recoveredValue9;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue19 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprbtaa.spr_u2156__u201C_((java.lang.String)(("@)fhq-s=g&a-\";k2gr\""))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue19;
         }
      }
   }

   public spruge(com.spire.presentation.packages.sprmee arg0, com.spire.presentation.packages.sprbne arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }
}
