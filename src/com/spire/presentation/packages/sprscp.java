package com.spire.presentation.packages;

@sprtea
public class sprscp extends sprflp {
   private byte[] spr_u2031_;

   @Override
   public void spr_u258C__u2526_/* $VF was: spr▌┦ */(sprsjp sprsjp) {
      sprsjp.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u2031_);
   }

   @Override
   public int spr_u2545__u251E_/* $VF was: spr╅┞ */(int i) {
      return i;
   }

   public static sprscp spr_uFE34__u2526_/* $VF was: spr︴┦ */(sprbhp sprbhp) {
      sprscp sprscpx;
      sprscp sprscpx__local19_14 = sprscpx = new sprscp();
      long i = sprbhp.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      int j = spr_u222D__u2526_/* $VF was: spr∭┦ */(sprbhp);
      sprbhp.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(i);
      sprscpx__local19_14.spr_u2031_ = sprbhp.spr_u2046__u2514_/* $VF was: spr⁆└ */(j);
      return sprscpx__local19_14;
   }

   @Override
   public int spr_u2557__u2514_/* $VF was: spr╗└ */() {
      return this.spr_u2031_.length;
   }

   private static int spr_u222D__u2526_(com.spire.presentation.packages.sprbhp arg0) {
      com.spire.presentation.packages.spreen recoveredValue0 = ((com.spire.presentation.packages.sprbhp)(arg0)).spr_u251A__u250B_();
      long recoveredValue1 = ((com.spire.presentation.packages.spreen)(recoveredValue0)).spr_u25A6_();
      long recoveredValue2 = recoveredValue1;
      short recoveredValue3 = ((com.spire.presentation.packages.sprbhp)(arg0)).spr_u2532__u251E_();
      short recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (recoveredValue3 & 127);
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = (recoveredValue4 & 128);
      if (recoveredValue7 == 0) {
         int recoveredValue8 = 0;
         int recoveredValue9 = com.spire.presentation.packages.sprscp.spr_u2159__u251E_((com.spire.presentation.packages.sprbhp)(arg0), (int)(recoveredValue6));
         int recoveredValue10 = recoveredValue9;
         if (recoveredValue8 == 0) {
            return (int)(recoveredValue10);
         } else {
            com.spire.presentation.packages.spreen recoveredValue11 = ((com.spire.presentation.packages.sprbhp)(arg0)).spr_u251A__u250B_();
            long recoveredValue12 = (long)(recoveredValue10);
            long recoveredValue13 = (recoveredValue2 + recoveredValue12);
            ((com.spire.presentation.packages.spreen)(recoveredValue11)).spr_u25CF__u2501_((long)(recoveredValue13));
            int recoveredValue14 = com.spire.presentation.packages.sprscp.spr_u2556__u2526_((com.spire.presentation.packages.sprbhp)(arg0));
            int recoveredValue15 = (recoveredValue10 + recoveredValue14);
            int recoveredValue16 = recoveredValue15;
            return (int)(recoveredValue16);
         }
      } else {
         int recoveredValue17 = 1;
         int recoveredValue18 = com.spire.presentation.packages.sprscp.spr_u2159__u251E_((com.spire.presentation.packages.sprbhp)(arg0), (int)(recoveredValue6));
         int recoveredValue19 = recoveredValue18;
         if (recoveredValue17 == 0) {
            return (int)(recoveredValue19);
         } else {
            com.spire.presentation.packages.spreen recoveredValue20 = ((com.spire.presentation.packages.sprbhp)(arg0)).spr_u251A__u250B_();
            long recoveredValue21 = (long)(recoveredValue19);
            long recoveredValue22 = (recoveredValue2 + recoveredValue21);
            ((com.spire.presentation.packages.spreen)(recoveredValue20)).spr_u25CF__u2501_((long)(recoveredValue22));
            int recoveredValue23 = com.spire.presentation.packages.sprscp.spr_u2556__u2526_((com.spire.presentation.packages.sprbhp)(arg0));
            int recoveredValue24 = (recoveredValue19 + recoveredValue23);
            int recoveredValue25 = recoveredValue24;
            return (int)(recoveredValue25);
         }
      }
   }

   private static int spr_u2556__u2526_(com.spire.presentation.packages.sprbhp arg0) {
      short recoveredValue0 = ((com.spire.presentation.packages.sprbhp)(arg0)).spr_u2532__u251E_();
      short recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (recoveredValue1 * 3);
      int recoveredValue3 = (1 + recoveredValue2);
      return (int)(recoveredValue3);
   }

   private static int spr_u2159__u251E_(com.spire.presentation.packages.sprbhp arg0, int arg1) {
      switch (arg1) {
         case 0: {
         com.spire.presentation.packages.sprbhp recoveredValue0 = (com.spire.presentation.packages.sprbhp)(arg0);
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprbhp recoveredValue2 = (com.spire.presentation.packages.sprbhp)(recoveredValue0);
               recoveredValue0 = recoveredValue2;
               continue looprecoveredValue1;
            } else {
               int recoveredValue3 = com.spire.presentation.packages.sprscp.spr_u2539__u2526_((com.spire.presentation.packages.sprbhp)(recoveredValue0));
               return (int)(recoveredValue3);
            }
         }
         }
         case 1: {
         int recoveredValue4 = com.spire.presentation.packages.sprscp.spr_u2550__u251E_((com.spire.presentation.packages.sprbhp)(arg0));
         return (int)(recoveredValue4);
         }
         default: {
         java.lang.IllegalStateException recoveredValue8 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprhhb.spr_u2156__u201C_((java.lang.String)(("MXsXwAv\u0016[p^\u0016}X{Y|_vQ8PwDuWl\u0018"))))));
         throw recoveredValue8;
         }
      }
   }

   private static int spr_u2539__u2526_(com.spire.presentation.packages.sprbhp arg0) {
      short recoveredValue0 = ((com.spire.presentation.packages.sprbhp)(arg0)).spr_u2532__u251E_();
      short recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (2 + recoveredValue1);
      return (int)(recoveredValue2);
   }

   private static int spr_u2550__u251E_(com.spire.presentation.packages.sprbhp arg0) {
      short recoveredValue0 = ((com.spire.presentation.packages.sprbhp)(arg0)).spr_u2532__u251E_();
      int recoveredValue1 = (recoveredValue0 * 2);
      int recoveredValue2 = (2 + recoveredValue1);
      return (int)(recoveredValue2);
   }
}
