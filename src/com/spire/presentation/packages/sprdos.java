package com.spire.presentation.packages;

public class sprdos extends sprqtq<sprgvja> {
   private sprdos() {
      super();
   }

   public sprdos(spriks unused) {
      this();
   }

      public int spr_u2156__u2545_(com.spire.presentation.packages.sprgvja arg0, com.spire.presentation.packages.sprgvja arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprgvja)(arg0)).spr_u2546__uFEFF__u2014_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprgvja)(arg1)).spr_u2546__uFEFF__u2014_();
      if (!(recoveredValue0 >= recoveredValue1)) {
         return (int)(-1);
      }
      int recoveredValue2 = ((com.spire.presentation.packages.sprgvja)(arg0)).spr_u2546__uFEFF__u2014_();
      int recoveredValue3 = ((com.spire.presentation.packages.sprgvja)(arg1)).spr_u2546__uFEFF__u2014_();
      if (!(recoveredValue2 <= recoveredValue3)) {
         return (int)(1);
      }
      int recoveredValue4 = ((com.spire.presentation.packages.sprgvja)(arg0)).spr_u3181_();
      int recoveredValue5 = ((com.spire.presentation.packages.sprgvja)(arg1)).spr_u3181_();
      if (!(recoveredValue4 >= recoveredValue5)) {
         return (int)(-1);
      }
      int recoveredValue6 = ((com.spire.presentation.packages.sprgvja)(arg0)).spr_u3181_();
      int recoveredValue7 = ((com.spire.presentation.packages.sprgvja)(arg1)).spr_u3181_();
      if (!(recoveredValue6 <= recoveredValue7)) {
         return (int)(1);
      }
      return (int)(0);
   }


   @Override
   public int compare(sprgvja left, sprgvja right) {
      return this.spr_u2156__u2545_(left, right);
   }
}
