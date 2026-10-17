package com.spire.presentation.packages;

public class sprydn extends sprqqe {
   private final sprgbf spr_u203C_;
   private final sprddm spr_u201D_;
   private final sprigm spr_u2031_;

   

   public sprddm spr_u2520__u222B_/* $VF was: spr┠∫ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm();
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      return new sprcen(sprrvm);
   }

   public sprigm spr_u2528__u2502_/* $VF was: spr┨│ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprydn spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprydn);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprydn)(null);
         } else {
            com.spire.presentation.packages.sprydn recoveredValue3 = new com.spire.presentation.packages.sprydn((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprydn)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprydn recoveredValue4 = (com.spire.presentation.packages.sprydn)(arg0);
         return (com.spire.presentation.packages.sprydn)(recoveredValue4);
      }
   }

   public sprgbf spr_u2595__u21C6_/* $VF was: spr▕⇆ */() {
      return this.spr_u203C_;
   }


   public sprydn(com.spire.presentation.packages.sprigm arg0, com.spire.presentation.packages.sprddm arg1, byte[] arg2) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      com.spire.presentation.packages.sprdye recoveredValue1 = new com.spire.presentation.packages.sprdye((byte[])(arg2));
      this.spr_u203C_ = recoveredValue1;
      return;
   }

   private sprydn(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 != 3)) {
         com.spire.presentation.packages.sprco recoveredValue1 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprigm recoveredValue2 = com.spire.presentation.packages.sprigm.spr_u2531__u201C_((java.lang.Object)(recoveredValue1));
         this.spr_u2031_ = recoveredValue2;
         com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprddm recoveredValue4 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
         this.spr_u201D_ = recoveredValue4;
         com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2));
         com.spire.presentation.packages.sprgbf recoveredValue6 = com.spire.presentation.packages.sprgbf.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         this.spr_u203C_ = recoveredValue6;
         return;
      }
      java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprrcy.spr_u2156__u201C_((java.lang.String)(("\"\u001a<\u001a8\u00039T$\u0011&\u00012\u001a4\u0011"))))));
      throw recoveredValue10;
   }
}
