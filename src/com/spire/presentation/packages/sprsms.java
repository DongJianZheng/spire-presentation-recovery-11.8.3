package com.spire.presentation.packages;

public class sprsms extends sprqtq<sprogs> {
      public int spr_u2582__u2546_(com.spire.presentation.packages.sprogs arg0, com.spire.presentation.packages.sprogs arg1) {
      short recoveredValue0 = com.spire.presentation.packages.sprogs.spr_u2511__u2546_((com.spire.presentation.packages.sprogs)(arg0));
      short recoveredValue1 = com.spire.presentation.packages.sprogs.spr_u2511__u2546_((com.spire.presentation.packages.sprogs)(arg1));
      if (!(recoveredValue0 >= recoveredValue1)) {
         return (int)(-1);
      }
      short recoveredValue2 = com.spire.presentation.packages.sprogs.spr_u2511__u2546_((com.spire.presentation.packages.sprogs)(arg0));
      short recoveredValue3 = com.spire.presentation.packages.sprogs.spr_u2511__u2546_((com.spire.presentation.packages.sprogs)(arg1));
      if (!(recoveredValue2 <= recoveredValue3)) {
         return (int)(1);
      }
      return (int)(0);
   }


   @Override
   public int compare(sprogs left, sprogs right) {
      return this.spr_u2582__u2546_(left, right);
   }

   @Override
   public boolean equals(Object object) {
      return false;
   }
}
