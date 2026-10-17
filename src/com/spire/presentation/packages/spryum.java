package com.spire.presentation.packages;

import java.util.Enumeration;

public class spryum extends sprqqe {
   private sprszm spr_u201D_;
   private sprigm spr_u2031_;

   

   public sprigm spr_u2446__u21C7_/* $VF was: spr⑆⇇ */() {
      return this.spr_u2031_;
   }

   public sprxlm[] spr_u244A__u21C7_/* $VF was: spr⑊⇇ */() {
      sprxlm[] asprxlm1 = new sprxlm[this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */()];
      int j = 1;
      sprxlm[] asprxlm = asprxlm1;
      int i = 0;
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = this.spr_u201D_.spr_u2532__u222B_/* $VF was: spr┲∫ */();

      while (enumeration1.hasMoreElements()) {
         j = i;
         enumeration1 = enumeration;
         Object object = enumeration.nextElement();
         i++;
         asprxlm[j] = sprxlm.spr_u2531__u201C_/* $VF was: spr┱“ */(object);
      }

      return asprxlm;
   }

   public static com.spire.presentation.packages.spryum spr_u2531__u201C_(java.lang.Object arg0) {
      if (arg0 == null) {
         com.spire.presentation.packages.spryum recoveredValue0 = (com.spire.presentation.packages.spryum)((java.lang.Object)(arg0));
         return (com.spire.presentation.packages.spryum)(recoveredValue0);
      } else {
         boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.spryum);
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.spryum recoveredValue2 = (com.spire.presentation.packages.spryum)((java.lang.Object)(arg0));
            return (com.spire.presentation.packages.spryum)(recoveredValue2);
         }
         boolean recoveredValue3 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprszm);
         if (!((recoveredValue3 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.spryum recoveredValue6 = new com.spire.presentation.packages.spryum((com.spire.presentation.packages.sprszm)(((com.spire.presentation.packages.sprszm)((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spryum)(recoveredValue6);
         }
         java.lang.IllegalArgumentException recoveredValue17 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprurr.spr_u2156__u201C_((java.lang.String)(("RcWj\\nW/TmQjX{\u001bfU/\\jOFU|OnUl^5\u001b"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).toString())));
         throw recoveredValue17;
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      if (this.spr_u2031_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      }

      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      return new sprcen(sprrvm);
   }


   public spryum(com.spire.presentation.packages.sprigm arg0, com.spire.presentation.packages.sprszm arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }

   private spryum(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      switch (recoveredValue0) {
         case 1: {
         com.spire.presentation.packages.spryum recoveredValue1 = (com.spire.presentation.packages.spryum)(this);
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.spryum recoveredValue3 = (com.spire.presentation.packages.spryum)(recoveredValue1);
               recoveredValue1 = recoveredValue3;
               continue looprecoveredValue2;
            } else {
               com.spire.presentation.packages.sprco recoveredValue4 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
               com.spire.presentation.packages.sprszm recoveredValue5 = com.spire.presentation.packages.sprcen.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
               ((com.spire.presentation.packages.spryum)(recoveredValue1)).spr_u201D_ = recoveredValue5;
               return;
            }
         }
         }
         case 2: {
         com.spire.presentation.packages.sprco recoveredValue6 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprigm recoveredValue7 = com.spire.presentation.packages.sprigm.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
         this.spr_u2031_ = recoveredValue7;
         com.spire.presentation.packages.sprco recoveredValue8 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprszm recoveredValue9 = com.spire.presentation.packages.sprcen.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
         this.spr_u201D_ = recoveredValue9;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue19 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjej.spr_u2156__u201C_((java.lang.String)(("Y>\u007f\u007fh:j*~1x:;,r%~e;"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue19;
         }
      }
   }
}
