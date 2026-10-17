package com.spire.presentation.packages;

public class sprepfa {
   private double[] spr_u2031_;

   @Override
   public boolean equals(java.lang.Object arg0) {
      if (((java.lang.Object)(this)) != ((java.lang.Object)(arg0))) {
         if (arg0 == null) {
            return ((0 & 1) != 0);
         } else {
            com.spire.presentation.packages.sprvfia recoveredValue0 = com.spire.presentation.packages.sprriia.spr_u233E__u2022_((java.lang.Object)(this));
            com.spire.presentation.packages.sprvfia recoveredValue1 = com.spire.presentation.packages.sprriia.spr_u233E__u2022_((java.lang.Object)(arg0));
            if (((java.lang.Object)(recoveredValue0)) == ((java.lang.Object)(recoveredValue1))) {
               com.spire.presentation.packages.sprepfa recoveredValue2 = (com.spire.presentation.packages.sprepfa)(arg0);
               com.spire.presentation.packages.sprepfa recoveredValue3 = recoveredValue2;
               double[] recoveredValue4 = this.spr_u2031_;
               double[] recoveredValue5 = recoveredValue3.spr_u2031_;
               boolean recoveredValue6 = com.spire.presentation.packages.sprepfa.spr_u2449__u201C__uFEFF__u2014_((double[])(recoveredValue4), (double[])(recoveredValue5));
               return recoveredValue6;
            } else {
               return ((0 & 1) != 0);
            }
         }
      } else {
         return ((1 & 1) != 0);
      }
   }

   public static int spr_u2594__u2019__uFEFF__u2014_(double[] arg0) {
      if (arg0 != null) {
         int recoveredValue0 = 1;
         int recoveredValue1 = 0;
         int recoveredValue2 = (int)(recoveredValue0);
         int recoveredValue3 = (int)(recoveredValue1);
         int recoveredValue4 = (int)(0);
         looprecoveredValue5: while (true) {
            int recoveredValue6 = arg0.length;
            if (recoveredValue4 >= recoveredValue6) {
               return (int)(recoveredValue2);
            } else {
               double recoveredValue7 = arg0[recoveredValue3];
               long recoveredValue8 = com.spire.presentation.packages.sprtzja.spr_u2539__u2446__uFEFF__u2014_((double)(recoveredValue7));
               long recoveredValue9 = recoveredValue8;
               int recoveredValue10 = (31 * recoveredValue2);
               long recoveredValue11 = (recoveredValue9 >> 32);
               long recoveredValue12 = (recoveredValue9 ^ recoveredValue11);
               int recoveredValue13 = recoveredValue3 + (1);
               int recoveredValue14 = (int)(recoveredValue12);
               int recoveredValue15 = (recoveredValue10 + recoveredValue14);
               int recoveredValue16 = recoveredValue15;
               int recoveredValue17 = (int)(recoveredValue16);
               int recoveredValue18 = (int)(recoveredValue13);
               int recoveredValue19 = (int)(recoveredValue13);
               recoveredValue2 = recoveredValue17;
               recoveredValue3 = recoveredValue18;
               recoveredValue4 = recoveredValue19;
               continue looprecoveredValue5;
            }
         }
      } else {
         return (int)(0);
      }
   }

   public static boolean spr_u2449__u201C__uFEFF__u2014_(double[] arg0, double[] arg1) {
      if (((java.lang.Object)(arg0)) != ((java.lang.Object)(arg1))) {
         if (arg0 == null) {
            return ((0 & 1) != 0);
         } else {
            if (arg1 == null) {
               return ((0 & 1) != 0);
            } else {
               int recoveredValue0 = arg0.length;
               int recoveredValue1 = arg1.length;
               if (recoveredValue0 == recoveredValue1) {
                  int recoveredValue2 = 0;
                  int recoveredValue3 = (int)(recoveredValue2);
                  int recoveredValue4 = (int)(0);
                  looprecoveredValue5: while (true) {
                     int recoveredValue6 = arg0.length;
                     if (recoveredValue4 >= recoveredValue6) {
                        return ((1 & 1) != 0);
                     } else {
                        double recoveredValue7 = arg0[recoveredValue3];
                        long recoveredValue8 = com.spire.presentation.packages.sprtzja.spr_u2539__u2446__uFEFF__u2014_((double)(recoveredValue7));
                        double recoveredValue9 = arg1[recoveredValue3];
                        long recoveredValue10 = com.spire.presentation.packages.sprtzja.spr_u2539__u2446__uFEFF__u2014_((double)(recoveredValue9));
                        int recoveredValue11 = (recoveredValue8 > recoveredValue10 ? 1 : recoveredValue8 == recoveredValue10 ? 0 : -1);
                        if (recoveredValue11 == 0) {
                           int recoveredValue12 = recoveredValue3 + (1);
                           int recoveredValue13 = (int)(recoveredValue12);
                           int recoveredValue14 = (int)(recoveredValue12);
                           recoveredValue3 = recoveredValue13;
                           recoveredValue4 = recoveredValue14;
                           continue looprecoveredValue5;
                        } else {
                           return ((0 & 1) != 0);
                        }
                     }
                  }
               } else {
                  return ((0 & 1) != 0);
               }
            }
         }
      } else {
         return ((1 & 1) != 0);
      }
   }

   @Override
   public int hashCode() {
      double[] recoveredValue0 = this.spr_u2031_;
      int recoveredValue1 = com.spire.presentation.packages.sprepfa.spr_u2594__u2019__uFEFF__u2014_((double[])(recoveredValue0));
      return (int)(recoveredValue1);
   }

   


   public sprepfa(double[] arg0) {
      super();
      double[] recoveredValue0 = com.spire.presentation.packages.sprsmfa.spr_u233E__u201D__uFEFF__u2014_((double[])(arg0));
      this.spr_u2031_ = recoveredValue0;
      return;
   }
}
