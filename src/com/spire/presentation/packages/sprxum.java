package com.spire.presentation.packages;

public class sprxum extends sprqqe {
   private sprlem spr_u203C_;
   private sprlem spr_u201D_;
   private sprlem spr_u2031_;

   public static sprxum spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   public static com.spire.presentation.packages.sprxum spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprxum);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprxum)(null);
         } else {
            com.spire.presentation.packages.sprxum recoveredValue3 = new com.spire.presentation.packages.sprxum((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprxum)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprxum recoveredValue4 = (com.spire.presentation.packages.sprxum)(arg0);
         return (com.spire.presentation.packages.sprxum)(recoveredValue4);
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvmx;
      sprrvm sprrvmx__local23_14 = sprrvmx = new sprrvm(3);
      sprrvmx__local23_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      sprrvmx__local23_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      if (this.spr_u2031_ != null) {
         sprrvmx__local23_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      }

      return new sprcen(sprrvmx__local23_14);
   }

   public sprlem spr_u25D1__u222B_/* $VF was: spr◑∫ */() {
      return this.spr_u203C_;
   }

   

   public sprlem spr_u2153__u21C6_/* $VF was: spr⅓⇆ */() {
      return this.spr_u2031_;
   }

   public sprlem spr_u2444__u222B_/* $VF was: spr⑄∫ */() {
      return this.spr_u201D_;
   }

   


   public sprxum(com.spire.presentation.packages.sprlem arg0, com.spire.presentation.packages.sprlem arg1, com.spire.presentation.packages.sprlem arg2) {
      super();
      this.spr_u203C_ = arg0;
      this.spr_u201D_ = arg1;
      this.spr_u2031_ = arg2;
      return;
   }

   private sprxum(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprlem recoveredValue1 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue0));
      this.spr_u203C_ = recoveredValue1;
      com.spire.presentation.packages.sprco recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprlem recoveredValue3 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue2));
      this.spr_u201D_ = recoveredValue3;
      int recoveredValue4 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue4 <= 2) {
         return;
      } else {
         com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2));
         com.spire.presentation.packages.sprlem recoveredValue6 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue5));
         this.spr_u2031_ = recoveredValue6;
         return;
      }
   }

   public sprxum(com.spire.presentation.packages.sprlem arg0, com.spire.presentation.packages.sprlem arg1) {
      super();
      this.spr_u203C_ = arg0;
      this.spr_u201D_ = arg1;
      this.spr_u2031_ = null;
      return;
   }
}
