package com.spire.presentation.packages;

public class sprels extends sprqtq<sprqhs> {
      public int spr_u322F__u20E0__u2545_(com.spire.presentation.packages.sprqhs arg0, com.spire.presentation.packages.sprqhs arg1) {
      double recoveredValue0 = com.spire.presentation.packages.sprqhs.spr_u21C6__u2546_((com.spire.presentation.packages.sprqhs)(arg0));
      double recoveredValue1 = com.spire.presentation.packages.sprqhs.spr_u21C6__u2546_((com.spire.presentation.packages.sprqhs)(arg1));
      int recoveredValue2 = (recoveredValue0 < recoveredValue1 ? -1 : recoveredValue0 == recoveredValue1 ? 0 : 1);
      if (!(recoveredValue2 >= 0)) {
         return (int)(-1);
      }
      double recoveredValue3 = com.spire.presentation.packages.sprqhs.spr_u21C6__u2546_((com.spire.presentation.packages.sprqhs)(arg0));
      double recoveredValue4 = com.spire.presentation.packages.sprqhs.spr_u21C6__u2546_((com.spire.presentation.packages.sprqhs)(arg1));
      int recoveredValue5 = (recoveredValue3 > recoveredValue4 ? 1 : recoveredValue3 == recoveredValue4 ? 0 : -1);
      if (!(recoveredValue5 <= 0)) {
         return (int)(1);
      }
      double recoveredValue6 = com.spire.presentation.packages.sprqhs.spr_u2527__u2546_((com.spire.presentation.packages.sprqhs)(arg0));
      double recoveredValue7 = com.spire.presentation.packages.sprqhs.spr_u2527__u2546_((com.spire.presentation.packages.sprqhs)(arg1));
      int recoveredValue8 = (recoveredValue6 < recoveredValue7 ? -1 : recoveredValue6 == recoveredValue7 ? 0 : 1);
      if (!(recoveredValue8 >= 0)) {
         return (int)(-1);
      }
      double recoveredValue9 = com.spire.presentation.packages.sprqhs.spr_u2527__u2546_((com.spire.presentation.packages.sprqhs)(arg0));
      double recoveredValue10 = com.spire.presentation.packages.sprqhs.spr_u2527__u2546_((com.spire.presentation.packages.sprqhs)(arg1));
      int recoveredValue11 = (recoveredValue9 > recoveredValue10 ? 1 : recoveredValue9 == recoveredValue10 ? 0 : -1);
      if (!(recoveredValue11 <= 0)) {
         return (int)(1);
      }
      return (int)(0);
   }


   @Override
   public int compare(sprqhs left, sprqhs right) {
      return this.spr_u322F__u20E0__u2545_(left, right);
   }
}
