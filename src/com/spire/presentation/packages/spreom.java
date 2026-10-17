package com.spire.presentation.packages;

public class spreom extends sprqqe {
   private sprddm spr_u203C_;
   private final sprgbf spr_u201D_;
   private sprjsm spr_u2031_;

   public sprddm spr_u2520__u222B_/* $VF was: spr┠∫ */() {
      return this.spr_u203C_;
   }

   

   

   public sprjsm spr_u2500__u21C6_/* $VF was: spr─⇆ */() {
      return this.spr_u2031_;
   }

   public sprgbf spr_u2595__u21C6_/* $VF was: spr▕⇆ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(3);
      this.spr_u25CD__u2500_/* $VF was: spr◍─ */(sprrvm, 0, this.spr_u203C_);
      this.spr_u25CD__u2500_/* $VF was: spr◍─ */(sprrvm, 1, this.spr_u2031_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      return new sprcen(sprrvm);
   }

   public static com.spire.presentation.packages.spreom spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.spreom);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.spreom)(null);
         } else {
            com.spire.presentation.packages.spreom recoveredValue3 = new com.spire.presentation.packages.spreom((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spreom)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spreom recoveredValue4 = (com.spire.presentation.packages.spreom)(arg0);
         return (com.spire.presentation.packages.spreom)(recoveredValue4);
      }
   }

   private void spr_u25CD__u2500_(sprrvm arg0, int arg1, sprco arg2) {
      if (arg2 != null) {
         arg0.spr_u2153__u2502_(new sprycn(true, arg1, arg2));
      }

   }


   private spreom(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      int recoveredValue1 = (recoveredValue0 - 1);
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue1));
      com.spire.presentation.packages.sprgbf recoveredValue4 = com.spire.presentation.packages.sprgbf.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
      this.spr_u201D_ = recoveredValue4;
      int recoveredValue5 = recoveredValue2 + (-1);
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(recoveredValue5);
      looprecoveredValue9: while (true) {
         if (recoveredValue8 < 0) {
            return;
         } else {
            com.spire.presentation.packages.sprco recoveredValue10 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue7));
            com.spire.presentation.packages.sprnvm recoveredValue11 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue10));
            com.spire.presentation.packages.sprnvm recoveredValue12 = recoveredValue11;
            int recoveredValue13 = ((com.spire.presentation.packages.sprnvm)(recoveredValue11)).spr_u2502__uFEFF__u2014_();
            if (recoveredValue13 != 0) {
               com.spire.presentation.packages.sprjsm recoveredValue14 = com.spire.presentation.packages.sprjsm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue12), (boolean)(((1 & 1) != 0)));
               this.spr_u2031_ = recoveredValue14;
               int recoveredValue15 = recoveredValue7 + (-1);
               int recoveredValue16 = (int)(recoveredValue15);
               int recoveredValue17 = (int)(recoveredValue15);
               recoveredValue7 = recoveredValue16;
               recoveredValue8 = recoveredValue17;
               continue looprecoveredValue9;
            } else {
               com.spire.presentation.packages.sprddm recoveredValue18 = com.spire.presentation.packages.sprddm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue12), (boolean)(((1 & 1) != 0)));
               this.spr_u203C_ = recoveredValue18;
               int recoveredValue19 = recoveredValue7 + (-1);
               int recoveredValue20 = (int)(recoveredValue19);
               int recoveredValue21 = (int)(recoveredValue19);
               recoveredValue7 = recoveredValue20;
               recoveredValue8 = recoveredValue21;
               continue looprecoveredValue9;
            }
         }
      }
   }

   public spreom(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sprjsm arg1, byte[] arg2) {
      com.spire.presentation.packages.sprdye recoveredValue1 = new com.spire.presentation.packages.sprdye((byte[])(arg2));
      this((com.spire.presentation.packages.sprddm)(arg0), (com.spire.presentation.packages.sprjsm)(arg1), (com.spire.presentation.packages.sprdye)(recoveredValue1));
      return;
   }

   public spreom(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sprjsm arg1, com.spire.presentation.packages.sprdye arg2) {
      super();
      this.spr_u203C_ = arg0;
      this.spr_u2031_ = arg1;
      this.spr_u201D_ = arg2;
      return;
   }
}
