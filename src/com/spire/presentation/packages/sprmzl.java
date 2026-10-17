package com.spire.presentation.packages;

public class sprmzl extends sprqqe {
   private sproug spr_u2026_;
   private sprupm spr_u203C_;
   private sprcem spr_u201D_;
   private sprddm spr_u2031_;

   public sproug spr_u2523__u21AE_/* $VF was: spr┣↮ */() {
      return this.spr_u2026_;
   }

   public static com.spire.presentation.packages.sprmzl spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprmzl);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprmzl)(null);
         } else {
            com.spire.presentation.packages.sprmzl recoveredValue3 = new com.spire.presentation.packages.sprmzl((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprmzl)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprmzl recoveredValue4 = (com.spire.presentation.packages.sprmzl)(arg0);
         return (com.spire.presentation.packages.sprmzl)(recoveredValue4);
      }
   }

   

   public sprcem spr_u2595__u21AE_/* $VF was: spr▕↮ */() {
      return this.spr_u201D_;
   }

   public sprupm spr_u250A__u2501_/* $VF was: spr┊━ */() {
      return this.spr_u203C_;
   }

   

   /** @deprecated */
   public sprnrm spr_u3020__u21AE_/* $VF was: spr〠↮ */() {
      return null != this.spr_u203C_ && !(this.spr_u203C_ instanceof sprnrm) ? new sprnrm(this.spr_u203C_.spr_u2327_/* $VF was: spr⌧ */(), false) : (sprnrm)this.spr_u203C_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvmx;
      sprrvm sprrvmx__local51_14 = sprrvmx = new sprrvm(4);
      sprrvmx__local51_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvmx__local51_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      sprrvmx__local51_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2026_);
      if (this.spr_u203C_ != null) {
         sprrvmx__local51_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      }

      return new sprcen(sprrvmx__local51_14);
   }

   public sprddm spr_u2541__u2013_/* $VF was: spr╁– */() {
      return this.spr_u2031_;
   }


   public sprmzl(com.spire.presentation.packages.sprcem arg0, com.spire.presentation.packages.sprddm arg1, com.spire.presentation.packages.sproug arg2, com.spire.presentation.packages.sprupm arg3) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      this.spr_u2026_ = arg2;
      this.spr_u203C_ = arg3;
      return;
   }

   public sprmzl(com.spire.presentation.packages.sprcem arg0, com.spire.presentation.packages.sprddm arg1, com.spire.presentation.packages.sproug arg2) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      this.spr_u2026_ = arg2;
      this.spr_u203C_ = null;
      return;
   }

   private sprmzl(com.spire.presentation.packages.sprszm arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.sprcem recoveredValue3 = com.spire.presentation.packages.sprcem.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u201D_ = recoveredValue3;
      java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
      com.spire.presentation.packages.sprddm recoveredValue5 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
      this.spr_u2031_ = recoveredValue5;
      java.lang.Object recoveredValue6 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
      com.spire.presentation.packages.sproug recoveredValue7 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
      this.spr_u2026_ = recoveredValue7;
      boolean recoveredValue8 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
      if ((recoveredValue8 ? 1 : 0) == 0) {
         return;
      } else {
         java.lang.Object recoveredValue9 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
         com.spire.presentation.packages.sprupm recoveredValue10 = com.spire.presentation.packages.sprupm.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
         this.spr_u203C_ = recoveredValue10;
         return;
      }
   }
}
