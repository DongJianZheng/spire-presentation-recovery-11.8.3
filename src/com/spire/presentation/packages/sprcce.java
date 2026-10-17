package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprcce extends sprkra {
   private BigInteger spr_u201D_;
   private int spr_u2031_;

   public int spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprcce spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprcce);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprcce)(null);
         } else {
            com.spire.presentation.packages.sprcce recoveredValue3 = new com.spire.presentation.packages.sprcce((com.spire.presentation.packages.spryte)((com.spire.presentation.packages.spryte.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprcce)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprcce recoveredValue4 = (com.spire.presentation.packages.sprcce)(arg0);
         return (com.spire.presentation.packages.sprcce)(recoveredValue4);
      }
   }

   public BigInteger spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return new sprhse(false, this.spr_u2031_, new sprlqe(this.spr_u252A__u21C7_/* $VF was: spr┪⇇ */()));
   }

   private byte[] spr_u252A__u21C7_() {
      java.math.BigInteger recoveredValue0 = this.spr_u201D_;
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


   private sprcce(com.spire.presentation.packages.spryte arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.spryte)(arg0)).spr_u2502__uFEFF__u2014_();
      this.spr_u2031_ = recoveredValue0;
      java.math.BigInteger recoveredValue4 = new java.math.BigInteger((int)(1), (byte[])((((com.spire.presentation.packages.sprxue)((com.spire.presentation.packages.sprxue.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(arg0), (boolean)(((0 & 1) != 0)))))).spr_u222D__u21C6_())));
      this.spr_u201D_ = recoveredValue4;
      return;
   }

   public sprcce(int arg0, java.math.BigInteger arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }
}
