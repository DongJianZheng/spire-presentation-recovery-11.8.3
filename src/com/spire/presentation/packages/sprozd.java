package com.spire.presentation.packages;

import java.util.Enumeration;

public class sprozd extends sprkra implements sprm {
   private sprere spr_u2018_;
   private sprere spr_u2020_;
   private sprere spr_u2026_;
   private sprooe spr_u203C_;
   private sprere spr_u201D_;
   private sproce spr_u2031_;

      public sprozd(com.spire.presentation.packages.sprooe arg0, com.spire.presentation.packages.sprere arg1, com.spire.presentation.packages.sproce arg2, com.spire.presentation.packages.sprere arg3, com.spire.presentation.packages.sprere arg4, com.spire.presentation.packages.sprere arg5) {
      super();
      this.spr_u203C_ = arg0;
      this.spr_u2018_ = arg1;
      this.spr_u2031_ = arg2;
      this.spr_u201D_ = arg3;
      this.spr_u2020_ = arg4;
      this.spr_u2026_ = arg5;
      return;
   }


   public sprere spr_u25A8__u21C7_/* $VF was: spr▨⇇ */() {
      return this.spr_u2018_;
   }

   public sproce spr_u2583__u21A0_/* $VF was: spr▃↠ */() {
      return this.spr_u2031_;
   }

   public sprooe spr_u201D_/* $VF was: spr” */() {
      return this.spr_u203C_;
   }

   public static sprozd spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprozd) {
         return (sprozd)object;
      } else {
         return object != null ? new sprozd(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

      public sprozd(com.spire.presentation.packages.sprbne arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.sprooe recoveredValue3 = (com.spire.presentation.packages.sprooe)((java.lang.Object)(recoveredValue2));
      this.spr_u203C_ = recoveredValue3;
      java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
      com.spire.presentation.packages.sprere recoveredValue5 = (com.spire.presentation.packages.sprere)((java.lang.Object)(recoveredValue4));
      this.spr_u2018_ = recoveredValue5;
      java.lang.Object recoveredValue6 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
      com.spire.presentation.packages.sproce recoveredValue7 = com.spire.presentation.packages.sproce.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
      this.spr_u2031_ = recoveredValue7;
      looprecoveredValue8: while (true) {
         boolean recoveredValue9 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
         if ((recoveredValue9 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue10 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            com.spire.presentation.packages.sprvva recoveredValue11 = (com.spire.presentation.packages.sprvva)((java.lang.Object)(recoveredValue10));
            com.spire.presentation.packages.sprvva recoveredValue12 = recoveredValue11;
            boolean recoveredValue13 = ((java.lang.Object)(recoveredValue11) instanceof com.spire.presentation.packages.spryte);
            if ((recoveredValue13 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprere recoveredValue14 = (com.spire.presentation.packages.sprere)((java.lang.Object)(recoveredValue12));
               this.spr_u2026_ = recoveredValue14;
               continue looprecoveredValue8;
            } else {
               com.spire.presentation.packages.spryte recoveredValue15 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue12));
               com.spire.presentation.packages.spryte recoveredValue16 = recoveredValue15;
               int recoveredValue17 = ((com.spire.presentation.packages.spryte)(recoveredValue15)).spr_u2502__uFEFF__u2014_();
               switch ((int)(recoveredValue17)) {
                  case 0: {
                  com.spire.presentation.packages.sprozd recoveredValue18 = (com.spire.presentation.packages.sprozd)(this);
                  looprecoveredValue19: while (true) {
                     if (0 != 0) {
                        com.spire.presentation.packages.sprozd recoveredValue20 = (com.spire.presentation.packages.sprozd)(recoveredValue18);
                        recoveredValue18 = recoveredValue20;
                        continue looprecoveredValue19;
                     } else {
                        com.spire.presentation.packages.sprere recoveredValue21 = com.spire.presentation.packages.sprere.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue16), (boolean)(((0 & 1) != 0)));
                        ((com.spire.presentation.packages.sprozd)(recoveredValue18)).spr_u201D_ = recoveredValue21;
                        continue looprecoveredValue8;
                     }
                  }
                  }
                  case 1: {
                  com.spire.presentation.packages.sprere recoveredValue22 = com.spire.presentation.packages.sprere.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue16), (boolean)(((0 & 1) != 0)));
                  this.spr_u2020_ = recoveredValue22;
                  continue looprecoveredValue8;
                  }
                  default: {
                  java.lang.IllegalArgumentException recoveredValue32 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprqvk.spr_u2156__u201C_((java.lang.String)(("4@*@.Y/\u000e5O&\u000e7O-[$\u000e"))))))))).append((int)((((com.spire.presentation.packages.spryte)(recoveredValue16)).spr_u2502__uFEFF__u2014_())))))).toString())));
                  throw recoveredValue32;
                  }
               }
            }
         }
      }
   }


   public sprere spr_u2121__u201D_/* $VF was: spr℡” */() {
      return this.spr_u2020_;
   }

   public sprere spr_u25A8__u21A1_/* $VF was: spr▨↡ */() {
      return this.spr_u2026_;
   }

   public sprere spr_u233B__u2021_/* $VF was: spr⌻‡ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrex;
      sprlre sprlrex__local89_14 = sprlrex = new sprlre();
      sprlrex__local89_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      sprlrex__local89_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2018_);
      sprlrex__local89_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      if (this.spr_u201D_ != null) {
         sprlrex__local89_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 0, this.spr_u201D_));
      }

      if (this.spr_u2020_ != null) {
         sprlrex__local89_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 1, this.spr_u2020_));
      }

      sprlrex__local89_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2026_);
      return new sprjve(sprlrex__local89_14);
   }
}
