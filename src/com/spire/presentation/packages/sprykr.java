package com.spire.presentation.packages;

public class sprykr extends sprqtq {
      public int spr_u2440__u253E_(com.spire.presentation.packages.sprglr arg0, com.spire.presentation.packages.sprglr arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprglr)(arg0)).spr_u2502__u253C_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_u2502__u253C_();
      if (!(recoveredValue0 != recoveredValue1)) {
         int recoveredValue2 = ((com.spire.presentation.packages.sprglr)(arg0)).spr_u2046__u253E_();
         int recoveredValue3 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_u2046__u253E_();
         if (!(recoveredValue2 != recoveredValue3)) {
            return (int)(0);
         }
         int recoveredValue4 = ((com.spire.presentation.packages.sprglr)(arg0)).spr_u2046__u253E_();
         int recoveredValue5 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_u2046__u253E_();
         if (!(recoveredValue4 <= recoveredValue5)) {
            return (int)(1);
         }
         return (int)(-1);
      }
      int recoveredValue6 = ((com.spire.presentation.packages.sprglr)(arg0)).spr_u2502__u253C_();
      int recoveredValue7 = ((com.spire.presentation.packages.sprglr)(arg1)).spr_u2502__u253C_();
      if (!(recoveredValue6 <= recoveredValue7)) {
         return (int)(1);
      }
      return (int)(-1);
   }


   @Override
   public int compare(Object object, Object object1) {
      return object instanceof sprglr && object1 instanceof sprglr ? this.spr_u2440__u253E_/* $VF was: spr⑀┾ */((sprglr)object, (sprglr)object1) : 0;
   }
}
