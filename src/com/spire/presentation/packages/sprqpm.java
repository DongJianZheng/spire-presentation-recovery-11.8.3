package com.spire.presentation.packages;

public class sprqpm extends sprqqe {
   private sprjfn spr_u203C_;
   private sprupm spr_u201D_;
   private sprktm spr_u2031_;

   public sprjfn spr_u2533__u21C6_/* $VF was: spr┳⇆ */() {
      return this.spr_u203C_;
   }

   /** @deprecated */
   public sprnrm spr_u25CD__u21C7_/* $VF was: spr◍⇇ */() {
      return null != this.spr_u201D_ && !(this.spr_u201D_ instanceof sprnrm) ? new sprnrm(this.spr_u201D_.spr_u2327_/* $VF was: spr⌧ */(), false) : (sprnrm)this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprqpm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprqpm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprqpm)(null);
         } else {
            com.spire.presentation.packages.sprqpm recoveredValue3 = new com.spire.presentation.packages.sprqpm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprqpm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprqpm recoveredValue4 = (com.spire.presentation.packages.sprqpm)(arg0);
         return (com.spire.presentation.packages.sprqpm)(recoveredValue4);
      }
   }

   public sprktm spr_u251F__u21C6_/* $VF was: spr┟⇆ */() {
      return this.spr_u2031_;
   }

   public sprupm spr_u252A__u2501_/* $VF was: spr┪━ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(3);
      if (this.spr_u201D_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 0, this.spr_u201D_));
      }

      if (this.spr_u2031_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 1, this.spr_u2031_));
      }

      if (this.spr_u203C_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 2, this.spr_u203C_));
      }

      return new sprcen(sprrvm);
   }


   private sprqpm(com.spire.presentation.packages.sprszm arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      looprecoveredValue2: while (true) {
         boolean recoveredValue3 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
         if ((recoveredValue3 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            com.spire.presentation.packages.sprnvm recoveredValue5 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue4));
            com.spire.presentation.packages.sprnvm recoveredValue6 = recoveredValue5;
            int recoveredValue7 = ((com.spire.presentation.packages.sprnvm)(recoveredValue5)).spr_u2502__uFEFF__u2014_();
            switch (recoveredValue7) {
               case 0: {
               com.spire.presentation.packages.sprqpm recoveredValue8 = (com.spire.presentation.packages.sprqpm)(this);
               looprecoveredValue9: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprqpm recoveredValue10 = (com.spire.presentation.packages.sprqpm)(recoveredValue8);
                     recoveredValue8 = recoveredValue10;
                     continue looprecoveredValue9;
                  } else {
                     com.spire.presentation.packages.sprupm recoveredValue11 = com.spire.presentation.packages.sprupm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue6), (boolean)(((1 & 1) != 0)));
                     ((com.spire.presentation.packages.sprqpm)(recoveredValue8)).spr_u201D_ = recoveredValue11;
                     continue looprecoveredValue2;
                  }
               }
               }
               case 1: {
               com.spire.presentation.packages.sprktm recoveredValue12 = com.spire.presentation.packages.sprktm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue6), (boolean)(((1 & 1) != 0)));
               this.spr_u2031_ = recoveredValue12;
               continue looprecoveredValue2;
               }
               case 2: {
               com.spire.presentation.packages.sprjfn recoveredValue13 = com.spire.presentation.packages.sprjfn.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue6), (boolean)(((1 & 1) != 0)));
               this.spr_u203C_ = recoveredValue13;
               continue looprecoveredValue2;
               }
               default: {
               java.lang.IllegalArgumentException recoveredValue23 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjjo.spr_u2156__u201C_((java.lang.String)(("S\u000fM\u000fI\u0016HAR\u0000AAH\u0014K\u0003C\u0013\u001cA"))))))))).append((int)((((com.spire.presentation.packages.sprnvm)(recoveredValue6)).spr_u2502__uFEFF__u2014_())))))).toString())));
               throw recoveredValue23;
               }
            }
         }
      }
   }
}
