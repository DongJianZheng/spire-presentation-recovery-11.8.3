package com.spire.presentation.packages;

public class sprzbn extends sprqqe {
   private final sprigm spr_u2026_;
   private final sprdim spr_u203C_;
   private spraem spr_u201D_;
   private sprnbm spr_u2031_;

   public sprigm spr_u2440__u2502_/* $VF was: spr⑀│ */() {
      return this.spr_u2026_;
   }

   public sprnbm spr_u2517__u2502_/* $VF was: spr┗│ */() {
      return this.spr_u2031_;
   }

   public sprdim spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u203C_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvmx;
      sprrvm sprrvmx__local24_14 = sprrvmx = new sprrvm(4);
      sprrvmx__local24_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      sprrvmx__local24_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2026_);
      if (this.spr_u2031_ != null) {
         sprrvmx__local24_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 0, this.spr_u2031_));
      }

      if (this.spr_u201D_ != null) {
         sprrvmx__local24_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 1, this.spr_u201D_));
      }

      return new sprcen(sprrvmx__local24_14);
   }

   

   public static com.spire.presentation.packages.sprzbn spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprzbn);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprzbn)(null);
         } else {
            com.spire.presentation.packages.sprzbn recoveredValue3 = new com.spire.presentation.packages.sprzbn((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprzbn)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprzbn recoveredValue4 = (com.spire.presentation.packages.sprzbn)(arg0);
         return (com.spire.presentation.packages.sprzbn)(recoveredValue4);
      }
   }

   public spraem spr_u2504__u2446_/* $VF was: spr┄⑆ */() {
      return this.spr_u201D_;
   }

   


   private sprzbn(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprdim recoveredValue1 = com.spire.presentation.packages.sprdim.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u203C_ = recoveredValue1;
      com.spire.presentation.packages.sprco recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprigm recoveredValue3 = com.spire.presentation.packages.sprigm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u2026_ = recoveredValue3;
      int recoveredValue4 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue4 <= 2) {
         return;
      } else {
         int recoveredValue5 = 2;
         int recoveredValue6 = (int)(recoveredValue5);
         int recoveredValue7 = (int)(2);
         looprecoveredValue8: while (true) {
            int recoveredValue9 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
            if (recoveredValue7 == recoveredValue9) {
               return;
            } else {
               com.spire.presentation.packages.sprco recoveredValue10 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue6));
               com.spire.presentation.packages.sprnvm recoveredValue11 = com.spire.presentation.packages.sprnvm.spr_u2531__u201C_((java.lang.Object)(recoveredValue10));
               com.spire.presentation.packages.sprnvm recoveredValue12 = recoveredValue11;
               int recoveredValue13 = ((com.spire.presentation.packages.sprnvm)(recoveredValue11)).spr_u2502__uFEFF__u2014_();
               switch (recoveredValue13) {
                  case 0: {
                  com.spire.presentation.packages.sprzbn recoveredValue14 = (com.spire.presentation.packages.sprzbn)(this);
                  looprecoveredValue15: while (true) {
                     if (0 != 0) {
                        com.spire.presentation.packages.sprzbn recoveredValue16 = (com.spire.presentation.packages.sprzbn)(recoveredValue14);
                        recoveredValue14 = recoveredValue16;
                        continue looprecoveredValue15;
                     } else {
                        com.spire.presentation.packages.sprnbm recoveredValue17 = com.spire.presentation.packages.sprnbm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue12), (boolean)(((0 & 1) != 0)));
                        ((com.spire.presentation.packages.sprzbn)(recoveredValue14)).spr_u2031_ = recoveredValue17;
                        int recoveredValue18 = recoveredValue6 + (1);
                        int recoveredValue19 = (int)(recoveredValue18);
                        int recoveredValue20 = (int)(recoveredValue18);
                        recoveredValue6 = recoveredValue19;
                        recoveredValue7 = recoveredValue20;
                        continue looprecoveredValue8;
                     }
                  }
                  }
                  case 1: {
                  com.spire.presentation.packages.spraem recoveredValue21 = com.spire.presentation.packages.spraem.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue12), (boolean)(((0 & 1) != 0)));
                  this.spr_u201D_ = recoveredValue21;
                  int recoveredValue22 = recoveredValue6 + (1);
                  int recoveredValue23 = (int)(recoveredValue22);
                  int recoveredValue24 = (int)(recoveredValue22);
                  recoveredValue6 = recoveredValue23;
                  recoveredValue7 = recoveredValue24;
                  continue looprecoveredValue8;
                  }
                  default: {
                  java.lang.IllegalArgumentException recoveredValue28 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprmhba.spr_u2156__u201C_((java.lang.String)(("p+n+j2keq$bel+%1d\"b aec,`)a"))))));
                  throw recoveredValue28;
                  }
               }
            }
         }
      }
   }

   public sprzbn(com.spire.presentation.packages.sprdim arg0, com.spire.presentation.packages.sprigm arg1) {
      this((com.spire.presentation.packages.sprdim)(arg0), (com.spire.presentation.packages.sprigm)(arg1), (com.spire.presentation.packages.sprnbm)(null), (com.spire.presentation.packages.spraem)(null));
      return;
   }

   public sprzbn(com.spire.presentation.packages.sprdim arg0, com.spire.presentation.packages.sprigm arg1, com.spire.presentation.packages.sprnbm arg2, com.spire.presentation.packages.spraem arg3) {
      super();
      this.spr_u203C_ = arg0;
      this.spr_u2026_ = arg1;
      this.spr_u2031_ = arg2;
      this.spr_u201D_ = arg3;
      return;
   }
}
