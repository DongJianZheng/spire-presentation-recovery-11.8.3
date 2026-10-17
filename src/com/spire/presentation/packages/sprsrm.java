package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprsrm extends sprqqe {
   private final sprszm spr_u203C_;
   private final sprddm spr_u201D_;
   private final sprktm spr_u2031_;

   

   public byte[][] spr_uFEFF__u2014__u2501_/* $VF was: spr﻿—━ */() {
      byte[][] abyte2 = new byte[this.spr_u203C_.spr_u2339_/* $VF was: spr⌹ */()][];
      boolean flag = true;
      byte[][] abyte = abyte2;

      int i;
      for (int j = i = 0; j != abyte.length; j = i) {
         int k = i;
         byte[] abyte1 = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u203C_.spr_u2026__u222B_/* $VF was: spr…∫ */(i)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
         i++;
         abyte[k] = abyte1;
      }

      return abyte;
   }

   public BigInteger spr_u2556__u2501_/* $VF was: spr╖━ */() {
      return this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(3);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      return new sprcen(sprrvm);
   }

   public sprddm spr_u2541__u2013_/* $VF was: spr╁– */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprsrm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprsrm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprsrm)(null);
         } else {
            com.spire.presentation.packages.sprsrm recoveredValue3 = new com.spire.presentation.packages.sprsrm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprsrm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprsrm recoveredValue4 = (com.spire.presentation.packages.sprsrm)(arg0);
         return (com.spire.presentation.packages.sprsrm)(recoveredValue4);
      }
   }


   public sprsrm(java.math.BigInteger arg0, com.spire.presentation.packages.sprddm arg1, byte[][] arg2) {
      super();
      com.spire.presentation.packages.sprktm recoveredValue1 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)(arg0));
      this.spr_u2031_ = recoveredValue1;
      this.spr_u201D_ = arg1;
      com.spire.presentation.packages.sprrvm recoveredValue4 = new com.spire.presentation.packages.sprrvm((int)((arg2.length)));
      com.spire.presentation.packages.sprrvm recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         int recoveredValue10 = arg2.length;
         if (recoveredValue8 == recoveredValue10) {
            com.spire.presentation.packages.sprcen recoveredValue12 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue5));
            this.spr_u203C_ = recoveredValue12;
            return;
         } else {
            byte[] recoveredValue14;
            int recoveredValue15;
            byte[] recoveredValue16;
            com.spire.presentation.packages.sprfvg recoveredValue17 = new com.spire.presentation.packages.sprfvg((switch (0) { default -> {
               recoveredValue14 = arg2[recoveredValue7];
               recoveredValue15 = recoveredValue7 + (1);
               recoveredValue16 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(recoveredValue14));
               yield (byte[])(recoveredValue16);
            } }));
            ((com.spire.presentation.packages.sprrvm)(recoveredValue5)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue17));
            int recoveredValue18 = (int)(recoveredValue15);
            int recoveredValue19 = (int)(recoveredValue15);
            recoveredValue7 = recoveredValue18;
            recoveredValue8 = recoveredValue19;
            continue looprecoveredValue9;
         }
      }
   }

   private sprsrm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 3)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprnvc.spr_u2156__u201C_((java.lang.String)(("7L=M,P;A*\u0002-G/W;L=G~Q7X;"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprktm recoveredValue6 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      this.spr_u2031_ = recoveredValue6;
      com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprddm recoveredValue8 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      this.spr_u201D_ = recoveredValue8;
      com.spire.presentation.packages.sprco recoveredValue9 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2));
      com.spire.presentation.packages.sprszm recoveredValue10 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
      this.spr_u203C_ = recoveredValue10;
      return;
   }
}
