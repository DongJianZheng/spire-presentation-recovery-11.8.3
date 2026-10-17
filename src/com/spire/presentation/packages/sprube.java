package com.spire.presentation.packages;

public class sprube extends sprkra {
   private sprxee spr_u203C_;
   private sprffe spr_u201D_;
   private sprhbe spr_u2031_;

   public sprffe spr_u250B__u21C6_/* $VF was: spr┋⇆ */() {
      return this.spr_u201D_;
   }

   public sprhbe spr_u2501__u21C6_/* $VF was: spr━⇆ */() {
      return this.spr_u2031_;
   }

   public sprxee spr_u257B__u21C7_/* $VF was: spr╻⇇ */() {
      return this.spr_u203C_;
   }

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      if (null != this.spr_u2031_) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 0, this.spr_u2031_.spr_u201C_/* $VF was: spr“ */()));
      }

      if (null != this.spr_u201D_) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 1, this.spr_u201D_.spr_u201C_/* $VF was: spr“ */()));
      }

      if (null != this.spr_u203C_) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(true, 2, this.spr_u203C_.spr_u201C_/* $VF was: spr“ */()));
      }

      return new sprpse(sprlre);
   }

   public static com.spire.presentation.packages.sprube spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprube);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprube)(null);
         } else {
            com.spire.presentation.packages.sprube recoveredValue3 = new com.spire.presentation.packages.sprube((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprube)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprube recoveredValue4 = (com.spire.presentation.packages.sprube)(arg0);
         return (com.spire.presentation.packages.sprube)(recoveredValue4);
      }
   }


   private sprube(com.spire.presentation.packages.sprbne arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      looprecoveredValue2: while (true) {
         boolean recoveredValue3 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
         if ((recoveredValue3 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            com.spire.presentation.packages.sprhse recoveredValue5 = (com.spire.presentation.packages.sprhse)((java.lang.Object)(recoveredValue4));
            com.spire.presentation.packages.sprhse recoveredValue6 = recoveredValue5;
            int recoveredValue7 = ((com.spire.presentation.packages.sprhse)(recoveredValue5)).spr_u2502__uFEFF__u2014_();
            switch (recoveredValue7) {
               case 0: {
               com.spire.presentation.packages.sprube recoveredValue8 = (com.spire.presentation.packages.sprube)(this);
               looprecoveredValue9: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprube recoveredValue10 = (com.spire.presentation.packages.sprube)(recoveredValue8);
                     recoveredValue8 = recoveredValue10;
                     continue looprecoveredValue9;
                  } else {
                     com.spire.presentation.packages.sprvva recoveredValue11 = ((com.spire.presentation.packages.sprhse)(recoveredValue6)).spr_u2514__u2022_();
                     com.spire.presentation.packages.sprhbe recoveredValue12 = com.spire.presentation.packages.sprhbe.spr_u2531__u201C_((java.lang.Object)(recoveredValue11));
                     ((com.spire.presentation.packages.sprube)(recoveredValue8)).spr_u2031_ = recoveredValue12;
                     continue looprecoveredValue2;
                  }
               }
               }
               case 1: {
               com.spire.presentation.packages.sprvva recoveredValue13 = ((com.spire.presentation.packages.sprhse)(recoveredValue6)).spr_u2514__u2022_();
               com.spire.presentation.packages.sprffe recoveredValue14 = com.spire.presentation.packages.sprffe.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
               this.spr_u201D_ = recoveredValue14;
               continue looprecoveredValue2;
               }
               case 2: {
               com.spire.presentation.packages.sprvva recoveredValue15 = ((com.spire.presentation.packages.sprhse)(recoveredValue6)).spr_u2514__u2022_();
               com.spire.presentation.packages.sprxee recoveredValue16 = com.spire.presentation.packages.sprxee.spr_u2531__u201C_((java.lang.Object)(recoveredValue15));
               this.spr_u203C_ = recoveredValue16;
               continue looprecoveredValue2;
               }
               default: {
               java.lang.IllegalArgumentException recoveredValue20 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdih.spr_u2156__u201C_((java.lang.String)(("KHNAEEN\u0004VEE"))))));
               throw recoveredValue20;
               }
            }
         }
      }
   }

   public sprube(com.spire.presentation.packages.sprhbe arg0, com.spire.presentation.packages.sprffe arg1, com.spire.presentation.packages.sprxee arg2) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      this.spr_u203C_ = arg2;
      return;
   }
}
