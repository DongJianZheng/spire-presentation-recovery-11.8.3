package com.spire.presentation.packages;

public class sprxpy extends sprnqy {
      public static boolean spr_u2156__u258A_(com.spire.presentation.packages.sprxpy arg0, com.spire.presentation.packages.sprxpy arg1) {
      if (arg0 != null) {
         int recoveredValue0 = ((java.lang.Object)(arg0)).hashCode();
         int recoveredValue1 = ((java.lang.Object)(arg1)).hashCode();
         if (!(recoveredValue0 != recoveredValue1)) {
            return ((1 & 1) != 0);
         }
         if (!(arg0 != null)) {
            return ((0 & 1) != 0);
         }
         if (!(arg1 != null)) {
            return ((0 & 1) != 0);
         }
         boolean recoveredValue2 = ((com.spire.presentation.packages.sprxpy)(arg0)).spr_u257B__u258A_((com.spire.presentation.packages.sprxpy)(arg1));
         return recoveredValue2;
      } else {
         if (arg1 == null) {
            return ((1 & 1) != 0);
         } else {
            int recoveredValue3 = ((java.lang.Object)(arg0)).hashCode();
            int recoveredValue4 = ((java.lang.Object)(arg1)).hashCode();
            if (!(recoveredValue3 != recoveredValue4)) {
               return ((1 & 1) != 0);
            }
            if (!(arg0 != null)) {
               return ((0 & 1) != 0);
            }
            if (!(arg1 != null)) {
               return ((0 & 1) != 0);
            }
            boolean recoveredValue5 = ((com.spire.presentation.packages.sprxpy)(arg0)).spr_u257B__u258A_((com.spire.presentation.packages.sprxpy)(arg1));
            return recoveredValue5;
         }
      }
   }


      public static boolean spr_u222C__u258B_(com.spire.presentation.packages.sprxpy arg0, com.spire.presentation.packages.sprxpy arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprxpy.spr_u2156__u258A_((com.spire.presentation.packages.sprxpy)(arg0), (com.spire.presentation.packages.sprxpy)(arg1));
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


   public sprxpy(int i, boolean j, long k) {
      super(i, (boolean)j, k);
   }

   public boolean spr_u257B__u258A_/* $VF was: spr╻▊ */(sprxpy sprxpy) {
      return this.getClass() == sprxpy.getClass() && this.spr_u2540_/* $VF was: spr╀ */() == sprxpy.spr_u2540_/* $VF was: spr╀ */();
   }

   public sprxpy(int i, long j) {
      super(i, j);
   }
}
