package com.spire.presentation.packages;

public class sprmom extends sprqqe {
   public sprivm spr_u201D_;
   public sprlom spr_u2031_;

   public static com.spire.presentation.packages.sprmom spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprmom);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprmom)(null);
         } else {
            com.spire.presentation.packages.sprmom recoveredValue3 = new com.spire.presentation.packages.sprmom((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprmom)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprmom recoveredValue4 = (com.spire.presentation.packages.sprmom)(arg0);
         return (com.spire.presentation.packages.sprmom)(recoveredValue4);
      }
   }

   public sprivm spr_u2529__u21C6_/* $VF was: spr┩⇆ */() {
      return this.spr_u201D_;
   }

   public sprlom spr_u252C__u21C7_/* $VF was: spr┬⇇ */() {
      return this.spr_u2031_;
   }

   public static sprmom spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(2)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      if (this.spr_u2031_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 0, this.spr_u2031_));
      }

      return new sprcen(sprrvm);
   }


   public sprmom(com.spire.presentation.packages.sprivm arg0, com.spire.presentation.packages.sprlom arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }

   private sprmom(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprivm recoveredValue1 = com.spire.presentation.packages.sprivm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue2 != 2) {
         return;
      } else {
         com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprnvm recoveredValue4 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue3));
         com.spire.presentation.packages.sprlom recoveredValue5 = com.spire.presentation.packages.sprlom.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue4), (boolean)(((1 & 1) != 0)));
         this.spr_u2031_ = recoveredValue5;
         return;
      }
   }
}
