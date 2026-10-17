package com.spire.presentation.packages;

public class sproor extends sprwvn {
   public com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprmpr> spr_u2541__u253C_() {
      com.spire.presentation.packages.sprvrx recoveredValue1 = new com.spire.presentation.packages.sprvrx();
      com.spire.presentation.packages.sprvrx recoveredValue2 = recoveredValue1;
      this.spr_u215F__u253F_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprmpr>)(recoveredValue2));
      return (com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprmpr>)((com.spire.presentation.packages.sprvrx)(recoveredValue2));
   }

   private void spr_u215F__u253F_(com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprmpr> arg0) {
      java.util.Iterator recoveredValue0 = ((java.lang.Iterable)(this)).iterator();
      java.util.Iterator recoveredValue1 = recoveredValue0;
      java.util.Iterator recoveredValue2 = (java.util.Iterator)(recoveredValue0);
      looprecoveredValue3: while (true) {
         boolean recoveredValue4 = ((java.util.Iterator)(recoveredValue2)).hasNext();
         if ((recoveredValue4 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue5 = ((java.util.Iterator)(recoveredValue1)).next();
            com.spire.presentation.packages.sprmpr recoveredValue6 = (com.spire.presentation.packages.sprmpr)(recoveredValue5);
            com.spire.presentation.packages.sprmpr recoveredValue7 = recoveredValue6;
            boolean recoveredValue8 = ((com.spire.presentation.packages.sprvrx)(arg0)).add((java.lang.Object)(recoveredValue7));
            com.spire.presentation.packages.sproor recoveredValue9 = ((com.spire.presentation.packages.sprmpr)(recoveredValue7)).spr_u21C7__u2018_();
            recoveredValue9.spr_u215F__u253F_((com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprmpr>)(arg0));
            java.util.Iterator recoveredValue10 = (java.util.Iterator)(recoveredValue1);
            recoveredValue2 = recoveredValue10;
            continue looprecoveredValue3;
         }
      }
   }
}
