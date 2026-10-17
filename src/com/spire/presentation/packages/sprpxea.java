package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Map;

public class sprpxea extends sprjsea {
   private Map<sprfyea, double[]> spr_u2031_ ;

      public sprpxea(com.spire.presentation.packages.spreen arg0, com.spire.presentation.packages.spreen arg1) {
      super((com.spire.presentation.packages.spreen)(arg0), (com.spire.presentation.packages.spreen)(arg1));
      java.util.HashMap recoveredValue1 = new java.util.HashMap();
      this.spr_u2031_ = (java.util.Map<com.spire.presentation.packages.sprfyea, double[]>)(recoveredValue1);
      return;
   }


   @Override
   public void spr_u201D__u00A7__uFEFF__u2014_(double[] arg0, double[] arg1) {
      com.spire.presentation.packages.sprfyea recoveredValue1 = new com.spire.presentation.packages.sprfyea((double[])(arg0), (com.spire.presentation.packages.sprmwea)(null));
      com.spire.presentation.packages.sprfyea recoveredValue2 = recoveredValue1;
      java.util.Map recoveredValue3 = this.spr_u2031_;
      java.lang.Object recoveredValue4 = ((java.util.Map)(recoveredValue3)).get((java.lang.Object)(recoveredValue2));
      double[] recoveredValue5 = (double[])(recoveredValue4);
      double[] recoveredValue6 = recoveredValue5;
      if (recoveredValue5 != null) {
         int recoveredValue7 = recoveredValue6.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue6), (int)(0), (java.lang.Object)(arg1), (int)(0), (int)(recoveredValue7));
         return;
      } else {
         super.spr_u201D__u00A7__uFEFF__u2014_((double[])(arg0), (double[])(arg1));
         int recoveredValue8 = arg1.length;
         double[] recoveredValue9 = new double[recoveredValue8];
         double[] recoveredValue10 = recoveredValue9;
         int recoveredValue11 = arg1.length;
         java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue10), (int)(0), (int)(recoveredValue11));
         java.util.Map recoveredValue12 = this.spr_u2031_;
         java.lang.Object recoveredValue13 = ((java.util.Map)(recoveredValue12)).put((java.lang.Object)(recoveredValue2), (java.lang.Object)(recoveredValue10));
         return;
      }
   }

   @Override
   public void spr_u203C__u2122__uFEFF__u2014_/* $VF was: spr‼™﻿— */(float[] afloat, float[] afloat1) {
      super.spr_u203C__u2122__uFEFF__u2014_/* $VF was: spr‼™﻿— */(afloat, afloat1);
   }

      public sprpxea() {
      super();
      java.util.HashMap recoveredValue1 = new java.util.HashMap();
      this.spr_u2031_ = (java.util.Map<com.spire.presentation.packages.sprfyea, double[]>)(recoveredValue1);
      return;
   }

}
