package com.spire.presentation.packages;

@sprtea
public class sprzjp {
   private spryfja spr_u201D_;
   private sprsop spr_u2031_ = new sprsop();

   @sprtea
   public com.spire.presentation.packages.sprlsja spr_u201D__u251F_(com.spire.presentation.packages.sprhhp arg0) {
      com.spire.presentation.packages.sprsop recoveredValue0 = this.spr_u2031_;
      com.spire.presentation.packages.sprfzo recoveredValue1 = ((com.spire.presentation.packages.sprhhp)(arg0)).spr_u251E__u2510_();
      com.spire.presentation.packages.spriep recoveredValue2 = ((com.spire.presentation.packages.sprfzo)(recoveredValue1)).spr_u2534__u00AE_();
      boolean recoveredValue3 = ((com.spire.presentation.packages.sprsop)(recoveredValue0)).spr_u2122__u00AC_((java.lang.Object)(recoveredValue2));
      if ((recoveredValue3 ? 1 : 0) == 0) {
         java.lang.String recoveredValue4 = ((com.spire.presentation.packages.sprhhp)(arg0)).spr_u2543__u250E_();
         com.spire.presentation.packages.sprlsja recoveredValue5 = this.spr_u2533__u251F_((java.lang.String)(recoveredValue4));
         return (com.spire.presentation.packages.sprlsja)(recoveredValue5);
      } else {
         com.spire.presentation.packages.sprfzo recoveredValue6 = ((com.spire.presentation.packages.sprhhp)(arg0)).spr_u251E__u2510_();
         com.spire.presentation.packages.spriep recoveredValue7 = ((com.spire.presentation.packages.sprfzo)(recoveredValue6)).spr_u2534__u00AE_();
         this.spr_u2326__u2527_((com.spire.presentation.packages.spriep)(recoveredValue7));
         java.lang.String recoveredValue8 = ((com.spire.presentation.packages.sprhhp)(arg0)).spr_u2543__u250E_();
         com.spire.presentation.packages.sprlsja recoveredValue9 = this.spr_u2533__u251F_((java.lang.String)(recoveredValue8));
         return (com.spire.presentation.packages.sprlsja)(recoveredValue9);
      }
   }

   @sprtea
   public sprzjp() {
      this.spr_u201D_ = new spryfja();
   }

   public void spr_u215D__u2122_/* $VF was: spr⅝™ */() {
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.dispose();
         this.spr_u201D_ = null;
      }
   }

   private void spr_u2326__u2527_(com.spire.presentation.packages.spriep arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprxgp);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         boolean recoveredValue1 = (arg0 instanceof com.spire.presentation.packages.sprhkp);
         if ((recoveredValue1 ? 1 : 0) == 0) {
            return;
         } else {
            com.spire.presentation.packages.sprhkp recoveredValue2 = (com.spire.presentation.packages.sprhkp)(arg0);
            this.spr_u00AE__u251F_((com.spire.presentation.packages.sprhkp)(recoveredValue2));
            return;
         }
      } else {
         com.spire.presentation.packages.spryfja recoveredValue3 = this.spr_u201D_;
         com.spire.presentation.packages.sprxgp recoveredValue4 = (com.spire.presentation.packages.sprxgp)(arg0);
         java.lang.String recoveredValue5 = ((com.spire.presentation.packages.sprxgp)(recoveredValue4)).spr_u2509__u2021_();
         ((com.spire.presentation.packages.spryfja)(recoveredValue3)).spr_u2155__u232D__uFEFF__u2014_((java.lang.String)(recoveredValue5));
         return;
      }
   }

   private void spr_u00AE__u251F_(com.spire.presentation.packages.sprhkp arg0) {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprhkp)(arg0)).spr_u2534__u00AE_();
      byte[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.spryfja recoveredValue2 = this.spr_u201D_;
      ((com.spire.presentation.packages.spryfja)(recoveredValue2)).spr_u25A7__u232C__uFEFF__u2014_((byte[])(recoveredValue1));
      return;
   }

   private com.spire.presentation.packages.sprlsja spr_u2533__u251F_(java.lang.String arg0) {
      com.spire.presentation.packages.spryfja recoveredValue0 = ((com.spire.presentation.packages.sprzjp)(this)).spr_u201D_;
      com.spire.presentation.packages.sprlsja[] recoveredValue1 = ((com.spire.presentation.packages.spryfja)(recoveredValue0)).spr_u2587__u232D__uFEFF__u2014_();
      com.spire.presentation.packages.sprlsja[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = recoveredValue1.length;
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         if (recoveredValue7 >= recoveredValue4) {
            return (com.spire.presentation.packages.sprlsja)(null);
         } else {
            com.spire.presentation.packages.sprlsja recoveredValue9 = recoveredValue2[recoveredValue6];
            com.spire.presentation.packages.sprlsja recoveredValue10 = recoveredValue9;
            java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprlsja)(recoveredValue9)).spr_u232D__uFEFF__u2014_();
            boolean recoveredValue12 = com.spire.presentation.packages.sprznp.spr_u00A9__u252A_((java.lang.String)(recoveredValue11), (java.lang.String)(arg0));
            if ((recoveredValue12 ? 1 : 0) == 0) {
               int recoveredValue13 = recoveredValue6 + (1);
               int recoveredValue14 = (int)(recoveredValue13);
               int recoveredValue15 = (int)(recoveredValue13);
               recoveredValue6 = recoveredValue14;
               recoveredValue7 = recoveredValue15;
               continue looprecoveredValue8;
            } else {
               return (com.spire.presentation.packages.sprlsja)(recoveredValue10);
            }
         }
      }
   }
}
