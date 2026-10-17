package com.spire.presentation.packages;

import java.util.Iterator;

public class sprtpda extends sprcqda {
   public final sprjfda spr_u2031_;

      public com.spire.presentation.packages.sprezha spr_u2326__u215D_(com.spire.presentation.packages.sprnqha arg0, com.spire.presentation.packages.sprezha arg1, java.lang.String arg2, com.spire.presentation.packages.sprnqha arg3) {
      java.lang.Object recoveredValue0 = null;
      com.spire.presentation.packages.sprjfda recoveredValue1 = ((com.spire.presentation.packages.sprtpda)(this)).spr_u2031_;
      java.util.List recoveredValue2 = com.spire.presentation.packages.sprjfda.spr_u215E__u215D_((com.spire.presentation.packages.sprjfda)(recoveredValue1));
      java.util.Iterator recoveredValue3 = ((java.util.List)(recoveredValue2)).iterator();
      java.util.Iterator recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprezha recoveredValue5 = (com.spire.presentation.packages.sprezha)((com.spire.presentation.packages.sprezha)(recoveredValue0));
      java.util.Iterator recoveredValue6 = (java.util.Iterator)(recoveredValue3);
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((java.util.Iterator)(recoveredValue6)).hasNext();
         if ((recoveredValue8 ? 1 : 0) == 0) {
            return (com.spire.presentation.packages.sprezha)(recoveredValue5);
         } else {
            java.lang.Object recoveredValue9 = ((java.util.Iterator)(recoveredValue4)).next();
            com.spire.presentation.packages.sprcqda recoveredValue10 = (com.spire.presentation.packages.sprcqda)((java.lang.Object)(recoveredValue9));
            com.spire.presentation.packages.sprezha recoveredValue11 = ((com.spire.presentation.packages.sprcqda)(recoveredValue10)).spr_u2326__u215D_((com.spire.presentation.packages.sprnqha)(arg0), (com.spire.presentation.packages.sprezha)(arg1), (java.lang.String)(arg2), (com.spire.presentation.packages.sprnqha)(arg3));
            com.spire.presentation.packages.sprezha recoveredValue12 = recoveredValue11;
            com.spire.presentation.packages.sprezha recoveredValue13 = (com.spire.presentation.packages.sprezha)(recoveredValue12);
            java.util.Iterator recoveredValue14 = (java.util.Iterator)(recoveredValue4);
            recoveredValue5 = recoveredValue13;
            recoveredValue6 = recoveredValue14;
            continue looprecoveredValue7;
         }
      }
   }


   public sprtpda(sprjfda sprjfda) {
      this.spr_u2031_ = sprjfda;
   }
}
