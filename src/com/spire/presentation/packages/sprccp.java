package com.spire.presentation.packages;

@sprtea
public class sprccp {
   private static double[] spr_u201D_;
   private static double[] spr_u2031_;

   @sprtea
   public static double[] spr_u2529__u2520_/* $VF was: spr┩┠ */(sprwbp sprwbp) {
      return spryxp.spr_u2516__u252B_/* $VF was: spr┖┫ */(spr_u201D_, spralp.spr_u201D__u2520_/* $VF was: spr”┠ */(sprwbp));
   }

      public static com.spire.presentation.packages.sprwbp spr_u252E__u2527_(com.spire.presentation.packages.sprwbp arg0, com.spire.presentation.packages.sprwbp arg1, double arg2) {
      int recoveredValue0 = (arg2 > 0.0D ? 1 : arg2 == 0.0D ? 0 : -1);
      if (!(recoveredValue0 != 0)) {
         return (com.spire.presentation.packages.sprwbp)(arg1);
      }
      int recoveredValue1 = (arg2 > 1.0D ? 1 : arg2 == 1.0D ? 0 : -1);
      if (!(recoveredValue1 != 0)) {
         return (com.spire.presentation.packages.sprwbp)(arg0);
      }
      double[] recoveredValue2 = com.spire.presentation.packages.sprccp.spr_u2529__u2520_((com.spire.presentation.packages.sprwbp)(arg0));
      double[] recoveredValue3 = recoveredValue2;
      double[] recoveredValue4 = com.spire.presentation.packages.sprccp.spr_u2529__u2520_((com.spire.presentation.packages.sprwbp)(arg1));
      double[] recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         if (recoveredValue8 >= 3) {
            com.spire.presentation.packages.sprwbp recoveredValue10 = com.spire.presentation.packages.sprccp.spr_u2521__u2527_((double[])(recoveredValue5));
            return (com.spire.presentation.packages.sprwbp)(recoveredValue10);
         } else {
            double recoveredValue11 = recoveredValue3[recoveredValue7];
            double recoveredValue12 = (recoveredValue11 * arg2);
            double recoveredValue13 = recoveredValue5[recoveredValue7];
            double recoveredValue14 = (1.0D - arg2);
            double recoveredValue15 = (recoveredValue13 * recoveredValue14);
            double recoveredValue16 = (recoveredValue12 + recoveredValue15);
            int recoveredValue17 = recoveredValue7 + (1);
            recoveredValue5[recoveredValue7] = recoveredValue16;
            int recoveredValue18 = (int)(recoveredValue17);
            int recoveredValue19 = (int)(recoveredValue17);
            recoveredValue7 = recoveredValue18;
            recoveredValue8 = recoveredValue19;
            continue looprecoveredValue9;
         }
      }
   }


   static {
      double[] adouble = new double[9];
      boolean flag = true;
      adouble[0] = 0.4360747;
      adouble[1] = 0.3850649;
      adouble[2] = 0.1430804;
      adouble[3] = 0.2225045;
      adouble[4] = 0.7168786;
      adouble[5] = 0.0606169;
      adouble[6] = 0.0139322;
      adouble[7] = 0.0971045;
      adouble[8] = 0.7141733;
      spr_u201D_ = adouble;
      adouble = new double[9];
      flag = true;
      adouble[0] = 3.1338561;
      adouble[1] = -1.6168667;
      adouble[2] = -0.4906146;
      adouble[3] = -0.9787684;
      adouble[4] = 1.9161415;
      adouble[5] = 0.033454;
      adouble[6] = 0.0719453;
      adouble[7] = -0.2289914;
      adouble[8] = 1.4052427;
      spr_u2031_ = adouble;
   }

   @sprtea
   public static sprwbp spr_u2521__u2527_/* $VF was: spr┡┧ */(double[] adouble) {
      return spralp.spr_u2535__u2520_/* $VF was: spr┵┠ */(spryxp.spr_u2516__u252B_/* $VF was: spr┖┫ */(spr_u2031_, adouble));
   }
}
