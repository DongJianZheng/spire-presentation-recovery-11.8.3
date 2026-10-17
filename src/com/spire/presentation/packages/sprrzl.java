package com.spire.presentation.packages;

public class sprrzl extends sprqqe implements sprjw, spros {
   public sprco spr_u2021_;
   public sprlem spr_u2022_;

   public sprlem spr_u251F__u21AE_/* $VF was: spr┟↮ */() {
      return this.spr_u2022_;
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(2)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2022_);
      if (this.spr_u2021_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2021_);
      }

      return new sprcen(sprrvm);
   }

   public static com.spire.presentation.packages.sprrzl spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprrzl);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprrzl)(null);
         } else {
            com.spire.presentation.packages.sprrzl recoveredValue3 = new com.spire.presentation.packages.sprrzl((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprrzl)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprrzl recoveredValue4 = (com.spire.presentation.packages.sprrzl)(arg0);
         return (com.spire.presentation.packages.sprrzl)(recoveredValue4);
      }
   }

   public sprco spr_u322E__u20DE__u21A0_/* $VF was: spr㈮⃞↠ */() {
      return this.spr_u2021_;
   }

   


   public sprrzl(com.spire.presentation.packages.sprlem arg0) {
      super();
      this.spr_u2022_ = arg0;
      this.spr_u2021_ = null;
      return;
   }

   private sprrzl(com.spire.presentation.packages.sprszm arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.sprlem recoveredValue3 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u2022_ = recoveredValue3;
      boolean recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
      if ((recoveredValue4 ? 1 : 0) == 0) {
         return;
      } else {
         java.lang.Object recoveredValue5 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
         com.spire.presentation.packages.sprco recoveredValue6 = (com.spire.presentation.packages.sprco)((java.lang.Object)(recoveredValue5));
         this.spr_u2021_ = recoveredValue6;
         return;
      }
   }

   public sprrzl(com.spire.presentation.packages.sprlem arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u2022_ = arg0;
      this.spr_u2021_ = arg1;
      return;
   }
}
