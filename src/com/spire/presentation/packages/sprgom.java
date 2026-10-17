package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprgom extends sprqqe {
   private int spr_u201D_;
   private BigInteger spr_u2031_;

   public int spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() {
      return this.spr_u201D_;
   }

   

   public static com.spire.presentation.packages.sprgom spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprgom);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprgom)(null);
         } else {
            com.spire.presentation.packages.sprgom recoveredValue3 = new com.spire.presentation.packages.sprgom((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprgom)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprgom recoveredValue4 = (com.spire.presentation.packages.sprgom)(arg0);
         return (com.spire.presentation.packages.sprgom)(recoveredValue4);
      }
   }

   public BigInteger spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(false, this.spr_u201D_, new sprfvg(this.spr_u252A__u21C7_/* $VF was: spr┪⇇ */()));
   }

   private byte[] spr_u252A__u21C7_() {
      java.math.BigInteger recoveredValue0 = this.spr_u2031_;
      byte[] recoveredValue1 = ((java.math.BigInteger)(recoveredValue0)).toByteArray();
      byte[] recoveredValue2 = recoveredValue1;
      byte recoveredValue3 = recoveredValue1[0];
      if (recoveredValue3 != 0) {
         return (byte[])(recoveredValue2);
      } else {
         int recoveredValue4 = recoveredValue2.length;
         int recoveredValue5 = (recoveredValue4 - 1);
         byte[] recoveredValue6 = new byte[recoveredValue5];
         byte[] recoveredValue7 = recoveredValue6;
         int recoveredValue8 = recoveredValue7.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue2), (int)(1), (java.lang.Object)(recoveredValue7), (int)(0), (int)(recoveredValue8));
         return (byte[])(recoveredValue7);
      }
   }


   public sprgom(int arg0, java.math.BigInteger arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }

   private sprgom(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      this.spr_u201D_ = recoveredValue0;
      java.math.BigInteger recoveredValue4 = new java.math.BigInteger((int)(1), (byte[])((((com.spire.presentation.packages.sproug)((com.spire.presentation.packages.sproug.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(((0 & 1) != 0)))))).spr_u222D__u21C6_())));
      this.spr_u2031_ = recoveredValue4;
      return;
   }
}
