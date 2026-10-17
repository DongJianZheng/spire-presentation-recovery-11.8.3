package com.spire.presentation.packages;

public class sprsdm extends sprqqe {
   public sprhmm spr_u201D_;
   public sprlvm spr_u2031_;

   public sprhmm spr_u2591__u201D_/* $VF was: spr░” */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprsdm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprsdm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprsdm)(null);
         } else {
            com.spire.presentation.packages.sprsdm recoveredValue3 = new com.spire.presentation.packages.sprsdm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprsdm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprsdm recoveredValue4 = (com.spire.presentation.packages.sprsdm)(arg0);
         return (com.spire.presentation.packages.sprsdm)(recoveredValue4);
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(2)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      if (this.spr_u2031_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      }

      return new sprcen(sprrvm);
   }

   

   public sprlvm spr_u250A__u2021_/* $VF was: spr┊‡ */() {
      return this.spr_u2031_;
   }


   private sprsdm(com.spire.presentation.packages.sprszm arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.sprhmm recoveredValue3 = com.spire.presentation.packages.sprhmm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u201D_ = recoveredValue3;
      boolean recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
      if ((recoveredValue4 ? 1 : 0) == 0) {
         return;
      } else {
         java.lang.Object recoveredValue5 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
         com.spire.presentation.packages.sprlvm recoveredValue6 = com.spire.presentation.packages.sprlvm.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         this.spr_u2031_ = recoveredValue6;
         return;
      }
   }

   public sprsdm(com.spire.presentation.packages.sprhmm arg0, com.spire.presentation.packages.sprlvm arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }
}
