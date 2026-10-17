package com.spire.presentation.packages;

import java.util.Arrays;

public class sprfyea {
   public double[] spr_u2031_;

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      } else if (object != null && this.getClass() == object.getClass()) {
         sprfyea sprfyea = (sprfyea)object;
         return Arrays.equals(this.spr_u2031_, sprfyea.spr_u2031_);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode(this.spr_u2031_);
   }


   public sprfyea(double[] arg0, com.spire.presentation.packages.sprmwea arg1) {
      this((double[])(arg0));
      return;
   }

   private sprfyea(double[] arg0) {
      super();
      int recoveredValue0 = arg0.length;
      double[] recoveredValue1 = new double[recoveredValue0];
      this.spr_u2031_ = recoveredValue1;
      double[] recoveredValue2 = ((com.spire.presentation.packages.sprfyea)(this)).spr_u2031_;
      int recoveredValue3 = arg0.length;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue2), (int)(0), (int)(recoveredValue3));
      return;
   }
}
