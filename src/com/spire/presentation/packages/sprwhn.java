package com.spire.presentation.packages;

@sprtea
public class sprwhn {
      public static com.spire.presentation.packages.sprikn spr_u21A0__u250B_(com.spire.presentation.packages.sprgeja arg0, com.spire.presentation.packages.sprsuja arg1, com.spire.presentation.packages.sprsuja arg2) {
      com.spire.presentation.packages.sprikn recoveredValue0 = com.spire.presentation.packages.sprwhn.spr_u2326__u250A_((com.spire.presentation.packages.sprgeja)(arg0), (com.spire.presentation.packages.sprsuja)(arg1), (com.spire.presentation.packages.sprsuja)(arg2), (int)(2));
      return (com.spire.presentation.packages.sprikn)(recoveredValue0);
   }


      public static com.spire.presentation.packages.sprikn spr_u2326__u250A_(com.spire.presentation.packages.sprgeja arg0, com.spire.presentation.packages.sprsuja arg1, com.spire.presentation.packages.sprsuja arg2, int arg3) {
      com.spire.presentation.packages.sprphja recoveredValue5 = new com.spire.presentation.packages.sprphja((float)((((((com.spire.presentation.packages.sprgeja)(arg0)).spr_u222B__u00AC_()) / 2.0F))), (float)((((((com.spire.presentation.packages.sprgeja)(arg0)).spr_u2525__uFEFF__u2014_()) / 2.0F))));
      com.spire.presentation.packages.sprphja recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprsuja recoveredValue14 = new com.spire.presentation.packages.sprsuja((float)((((((com.spire.presentation.packages.sprgeja)(arg0)).spr_u2546__uFEFF__u2014_()) + (((com.spire.presentation.packages.sprphja)(recoveredValue6)).spr_u222B__u00AC_())))), (float)((((((com.spire.presentation.packages.sprgeja)(arg0)).spr_u3181_()) + (((com.spire.presentation.packages.sprphja)(recoveredValue6)).spr_u2525__uFEFF__u2014_())))));
      com.spire.presentation.packages.sprsuja recoveredValue15 = recoveredValue14;
      float recoveredValue16 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_();
      float recoveredValue17 = ((com.spire.presentation.packages.sprsuja)(recoveredValue15)).spr_u3181_();
      float recoveredValue18 = (recoveredValue16 - recoveredValue17);
      double recoveredValue19 = (double)(recoveredValue18);
      float recoveredValue20 = ((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue21 = ((com.spire.presentation.packages.sprsuja)(recoveredValue15)).spr_u2546__uFEFF__u2014_();
      float recoveredValue22 = (recoveredValue20 - recoveredValue21);
      double recoveredValue23 = (double)(recoveredValue22);
      double recoveredValue24 = com.spire.presentation.packages.sprrgga.spr_u233C__u203B__uFEFF__u2014_((double)(recoveredValue19), (double)(recoveredValue23));
      double recoveredValue25 = recoveredValue24;
      float recoveredValue26 = ((com.spire.presentation.packages.sprsuja)(arg2)).spr_u3181_();
      float recoveredValue27 = ((com.spire.presentation.packages.sprsuja)(recoveredValue15)).spr_u3181_();
      float recoveredValue28 = (recoveredValue26 - recoveredValue27);
      double recoveredValue29 = (double)(recoveredValue28);
      float recoveredValue30 = ((com.spire.presentation.packages.sprsuja)(arg2)).spr_u2546__uFEFF__u2014_();
      float recoveredValue31 = ((com.spire.presentation.packages.sprsuja)(recoveredValue15)).spr_u2546__uFEFF__u2014_();
      float recoveredValue32 = (recoveredValue30 - recoveredValue31);
      double recoveredValue33 = (double)(recoveredValue32);
      double recoveredValue34 = com.spire.presentation.packages.sprrgga.spr_u233C__u203B__uFEFF__u2014_((double)(recoveredValue29), (double)(recoveredValue33));
      double recoveredValue35 = recoveredValue34;
      double recoveredValue36 = com.spire.presentation.packages.sprwhn.spr_u2440__u250A_((double)(recoveredValue25), (double)(recoveredValue35), (int)(arg3));
      double recoveredValue37 = recoveredValue36;
      double recoveredValue38 = com.spire.presentation.packages.spryxp.spr_u258B__u2523_((double)(recoveredValue25));
      double recoveredValue39 = recoveredValue38;
      com.spire.presentation.packages.sprikn recoveredValue41 = new com.spire.presentation.packages.sprikn((com.spire.presentation.packages.sprgeja)(arg0), (double)(recoveredValue39), (double)(recoveredValue37));
      return (com.spire.presentation.packages.sprikn)(recoveredValue41);
   }


   private static double spr_u2440__u250A_(double arg0, double arg1, int arg2) {
      double recoveredValue0 = com.spire.presentation.packages.sprwhn.spr_u222D__u250B_((double)(arg0), (double)(arg1), (int)(arg2));
      double recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (recoveredValue0 > 0.0D ? 1 : recoveredValue0 == 0.0D ? 0 : -1);
      if (recoveredValue2 != 0) {
         if (arg2 != 2) {
            double recoveredValue3 = com.spire.presentation.packages.spryxp.spr_u258B__u2523_((double)(recoveredValue1));
            return (double)(recoveredValue3);
         } else {
            double recoveredValue4 = com.spire.presentation.packages.sprwhn.spr_u2509__u250B_((double)(recoveredValue1));
            double recoveredValue5 = recoveredValue4;
            double recoveredValue6 = com.spire.presentation.packages.spryxp.spr_u258B__u2523_((double)(recoveredValue5));
            return (double)(recoveredValue6);
         }
      } else {
         return (double)(360.0D);
      }
   }

   private static double spr_u2509__u250B_(double arg0) {
      int recoveredValue0 = (arg0 > 3.141592653589793D ? 1 : arg0 == 3.141592653589793D ? 0 : -1);
      if (recoveredValue0 <= 0) {
         int recoveredValue1 = (arg0 < -3.141592653589793D ? -1 : arg0 == -3.141592653589793D ? 0 : 1);
         if (recoveredValue1 >= 0) {
            return (double)(arg0);
         } else {
            double recoveredValue2 = (arg0 + 6.283185307179586D);
            double recoveredValue3 = recoveredValue2;
            return (double)(recoveredValue3);
         }
      } else {
         double recoveredValue4 = (arg0 - 6.283185307179586D);
         double recoveredValue5 = recoveredValue4;
         return (double)(recoveredValue4);
      }
   }

   private static double spr_u222D__u250B_(double arg0, double arg1, int arg2) {
      switch (arg2) {
         case 0: {
         double recoveredValue0 = (double)(arg1);
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               double recoveredValue2 = (double)(recoveredValue0);
               recoveredValue0 = recoveredValue2;
               continue looprecoveredValue1;
            } else {
               int recoveredValue3 = (recoveredValue0 < arg0 ? -1 : recoveredValue0 == arg0 ? 0 : 1);
               if (recoveredValue3 >= 0) {
                  double recoveredValue4 = (arg1 - arg0);
                  return (double)(recoveredValue4);
               } else {
                  double recoveredValue5 = (arg1 + 6.283185307179586D);
                  double recoveredValue6 = recoveredValue5;
                  double recoveredValue7 = (recoveredValue5 - arg0);
                  return (double)(recoveredValue7);
               }
            }
         }
         }
         case 1: {
         int recoveredValue8 = (arg1 > arg0 ? 1 : arg1 == arg0 ? 0 : -1);
         if (recoveredValue8 <= 0) {
            double recoveredValue9 = (arg1 - arg0);
            return (double)(recoveredValue9);
         } else {
            double recoveredValue10 = (arg0 + 6.283185307179586D);
            double recoveredValue11 = recoveredValue10;
            double recoveredValue12 = (arg1 - recoveredValue11);
            return (double)(recoveredValue12);
         }
         }
         default: {
         double recoveredValue13 = (arg1 - arg0);
         return (double)(recoveredValue13);
         }
      }
   }
}
