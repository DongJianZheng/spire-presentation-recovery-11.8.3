package com.spire.presentation.packages;

public class sprkam extends sprqqe {
   private spridn spr_u203C_;
   private sprlem spr_u201D_;
   private sprco spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvmx;
      sprrvm sprrvmx__local11_14 = sprrvmx = new sprrvm(3);
      sprrvmx__local11_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvmx__local11_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(new spredn(true, 0, this.spr_u2031_));
      if (this.spr_u203C_ != null) {
         sprrvmx__local11_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      }

      return new sprfdn(sprrvmx__local11_14);
   }

   

   public static com.spire.presentation.packages.sprkam spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprkam);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprkam)(null);
         } else {
            com.spire.presentation.packages.sprkam recoveredValue3 = new com.spire.presentation.packages.sprkam((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprkam)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprkam recoveredValue4 = (com.spire.presentation.packages.sprkam)(arg0);
         return (com.spire.presentation.packages.sprkam)(recoveredValue4);
      }
   }

   public sprco spr_u252C__u203B_/* $VF was: spr┬※ */() {
      return this.spr_u2031_;
   }

   public sprlem spr_u258C__u21C7_/* $VF was: spr▌⇇ */() {
      return this.spr_u201D_;
   }

   public spridn spr_u224B__u21C6_/* $VF was: spr≋⇆ */() {
      return this.spr_u203C_;
   }

   


   public sprkam(com.spire.presentation.packages.sprlem arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      this.spr_u203C_ = null;
      return;
   }

   public sprkam(com.spire.presentation.packages.sprlem arg0, com.spire.presentation.packages.sprco arg1, com.spire.presentation.packages.spridn arg2) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      this.spr_u203C_ = arg2;
      return;
   }

   private sprkam(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprlem recoveredValue1 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.sprco recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprnvm recoveredValue3 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue2));
      com.spire.presentation.packages.sprqqe recoveredValue4 = ((com.spire.presentation.packages.sprnvm)(recoveredValue3)).spr_u2525__u2502_();
      this.spr_u2031_ = recoveredValue4;
      int recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue5 != 3) {
         return;
      } else {
         com.spire.presentation.packages.sprco recoveredValue6 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2));
         com.spire.presentation.packages.spridn recoveredValue7 = (com.spire.presentation.packages.spridn)((java.lang.Object)(recoveredValue6));
         this.spr_u203C_ = recoveredValue7;
         return;
      }
   }
}
