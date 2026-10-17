package com.spire.presentation.packages;

public class sprrkm extends sprqqe implements sprlm {
   private final spraem spr_u201D_;
   private final sprhhm spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_ != null ? new sprycn(true, 0, this.spr_u2031_) : new sprycn(true, 1, this.spr_u201D_);
   }

   public spraem spr_u2022_/* $VF was: spr• */() {
      return this.spr_u201D_;
   }

   public sprhhm spr_u2516__u2501_/* $VF was: spr┖━ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprrkm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprrkm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprrkm)(null);
         } else {
            com.spire.presentation.packages.sprrkm recoveredValue3 = new com.spire.presentation.packages.sprrkm((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprrkm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprrkm recoveredValue4 = (com.spire.presentation.packages.sprrkm)(arg0);
         return (com.spire.presentation.packages.sprrkm)(recoveredValue4);
      }
   }

   


   private sprrkm(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      switch ((int)(recoveredValue0)) {
         case 0: {
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               continue looprecoveredValue1;
            } else {
               com.spire.presentation.packages.sprhhm recoveredValue2 = com.spire.presentation.packages.sprhhm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(((1 & 1) != 0)));
               this.spr_u2031_ = recoveredValue2;
               this.spr_u201D_ = null;
               return;
            }
         }
         }
         case 1: {
         this.spr_u2031_ = null;
         com.spire.presentation.packages.spraem recoveredValue3 = com.spire.presentation.packages.spraem.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(((1 & 1) != 0)));
         this.spr_u201D_ = recoveredValue3;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue13 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprylp.spr_u2156__u201C_((java.lang.String)(("\u001bg\u0005g\u0001~\u0000)\u001ah\t)"))))))))).append((int)((((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_())))))).toString())));
         throw recoveredValue13;
         }
      }
   }

   public sprrkm(com.spire.presentation.packages.sprhhm arg0, com.spire.presentation.packages.spraem arg1) {
      super();
      if (arg0 != null) {
         if (arg1 != null) {
            if (!(0 != 0)) {
               java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spruaf.spr_u2156__u201C_((java.lang.String)(("nn\u007fonu+c{i+hy'btxrnu+j~t\u007f'ib+tns"))))));
               throw recoveredValue3;
            }
            this.spr_u2031_ = arg0;
            this.spr_u201D_ = arg1;
            return;
         } else {
            if (!(0 != 1)) {
               java.lang.IllegalArgumentException recoveredValue7 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spruaf.spr_u2156__u201C_((java.lang.String)(("nn\u007fonu+c{i+hy'btxrnu+j~t\u007f'ib+tns"))))));
               throw recoveredValue7;
            }
            this.spr_u2031_ = arg0;
            this.spr_u201D_ = arg1;
            return;
         }
      } else {
         if (arg1 != null) {
            if (!(1 != 0)) {
               java.lang.IllegalArgumentException recoveredValue11 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spruaf.spr_u2156__u201C_((java.lang.String)(("nn\u007fonu+c{i+hy'btxrnu+j~t\u007f'ib+tns"))))));
               throw recoveredValue11;
            }
            this.spr_u2031_ = arg0;
            this.spr_u201D_ = arg1;
            return;
         } else {
            if (!(1 != 1)) {
               java.lang.IllegalArgumentException recoveredValue15 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.spruaf.spr_u2156__u201C_((java.lang.String)(("nn\u007fonu+c{i+hy'btxrnu+j~t\u007f'ib+tns"))))));
               throw recoveredValue15;
            }
            this.spr_u2031_ = arg0;
            this.spr_u201D_ = arg1;
            return;
         }
      }
   }
}
