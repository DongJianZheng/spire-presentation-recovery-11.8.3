package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Collection;
import java.util.Collections;

public class sprotd extends sprltd {
   public sprotd(Collection collection) throws IOException {
      super(spr_u2540__u21AE_/* $VF was: spr╀↮ */(collection));
   }

   public sprotd(sprz sprz) throws IOException {
      this(Collections.singletonList(sprz));
   }

   private static java.util.Collection spr_u2540__u21AE_(java.util.Collection arg0) throws java.io.IOException {
      java.util.ArrayList recoveredValue2 = new java.util.ArrayList((int)((((java.util.Collection)(arg0)).size())));
      java.util.ArrayList recoveredValue3 = recoveredValue2;
      java.util.Iterator recoveredValue4 = ((java.util.Collection)(arg0)).iterator();
      java.util.Iterator recoveredValue5 = recoveredValue4;
      looprecoveredValue6: while (true) {
         boolean recoveredValue7 = ((java.util.Iterator)(recoveredValue5)).hasNext();
         if ((recoveredValue7 ? 1 : 0) == 0) {
            return (java.util.Collection)(recoveredValue3);
         } else {
            java.lang.Object recoveredValue8 = ((java.util.Iterator)(recoveredValue5)).next();
            java.lang.Object recoveredValue9 = recoveredValue8;
            boolean recoveredValue10 = (recoveredValue8 instanceof com.spire.presentation.packages.sprz);
            if ((recoveredValue10 ? 1 : 0) == 0) {
               boolean recoveredValue11 = ((java.util.List)(recoveredValue3)).add((java.lang.Object)(recoveredValue9));
               continue looprecoveredValue6;
            } else {
               com.spire.presentation.packages.sprz recoveredValue12 = (com.spire.presentation.packages.sprz)(recoveredValue9);
               com.spire.presentation.packages.sprz recoveredValue13 = recoveredValue12;
               com.spire.presentation.packages.sprftd recoveredValue15 = new com.spire.presentation.packages.sprftd((com.spire.presentation.packages.sprz)(recoveredValue13));
               boolean recoveredValue16 = ((java.util.List)(recoveredValue3)).add((java.lang.Object)(recoveredValue15));
               continue looprecoveredValue6;
            }
         }
      }
   }
}
