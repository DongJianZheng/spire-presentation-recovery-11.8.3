package com.spire.presentation.packages;

import java.util.Comparator;

public final class spruzr implements Comparator {
      public int spr_u3181__u2545_(com.spire.presentation.packages.sprwur arg0, com.spire.presentation.packages.sprwur arg1) {
      double recoveredValue0 = ((com.spire.presentation.packages.sprwur)(arg0)).spr_u2157__u2545_();
      double recoveredValue1 = ((com.spire.presentation.packages.sprwur)(arg1)).spr_u2157__u2545_();
      int recoveredValue2 = (recoveredValue0 > recoveredValue1 ? 1 : recoveredValue0 == recoveredValue1 ? 0 : -1);
      if (!(recoveredValue2 != 0)) {
         return (int)(0);
      }
      double recoveredValue3 = ((com.spire.presentation.packages.sprwur)(arg0)).spr_u2157__u2545_();
      double recoveredValue4 = ((com.spire.presentation.packages.sprwur)(arg1)).spr_u2157__u2545_();
      int recoveredValue5 = (recoveredValue3 > recoveredValue4 ? 1 : recoveredValue3 == recoveredValue4 ? 0 : -1);
      if (!(recoveredValue5 <= 0)) {
         return (int)(1);
      }
      return (int)(-1);
   }


   @Override
   public int compare(Object object, Object object1) {
      return 0;
   }
}
