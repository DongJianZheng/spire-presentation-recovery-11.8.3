package com.spire.presentation.packages;

import java.security.Key;
import java.security.PrivateKey;
import javax.crypto.Mac;

public class sprysd extends sprhyd {
   public sprysd(PrivateKey privatekey) {
      super(privatekey);
   }

      public com.spire.presentation.packages.sprixd spr_u2584_(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.sprije arg1, byte[] arg2) throws com.spire.presentation.packages.sprlqd {
      java.security.Key recoveredValue0 = ((com.spire.presentation.packages.sprysd)(this)).spr_u2541__u21A0_((com.spire.presentation.packages.sprije)(arg0), (com.spire.presentation.packages.sprije)(arg1), (byte[])(arg2));
      java.security.Key recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprzxd recoveredValue2 = ((com.spire.presentation.packages.sprhyd)(this)).spr_u2020_;
      javax.crypto.Mac recoveredValue3 = ((com.spire.presentation.packages.sprzxd)(recoveredValue2)).spr_u233B__u21A0_((java.security.Key)(recoveredValue1), (com.spire.presentation.packages.sprije)(arg1));
      javax.crypto.Mac recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprixd recoveredValue8 = new com.spire.presentation.packages.sprixd((com.spire.presentation.packages.sprha)((new com.spire.presentation.packages.sprssd((com.spire.presentation.packages.sprysd)(this), (com.spire.presentation.packages.sprije)(arg1), (java.security.Key)(recoveredValue1), (javax.crypto.Mac)(recoveredValue4)))));
      return (com.spire.presentation.packages.sprixd)(recoveredValue8);
   }

}
