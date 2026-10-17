package com.spire.presentation.packages;

import java.security.Key;
import java.security.PrivateKey;
import javax.crypto.Cipher;

public class sprwtd extends sprtrd {
   public sprwtd(PrivateKey privatekey) {
      super(privatekey);
   }

      public com.spire.presentation.packages.sprixd spr_u2593__uFEFF__u2014_(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.sprije arg1, com.spire.presentation.packages.sprdce arg2, com.spire.presentation.packages.sprxue arg3, byte[] arg4) throws com.spire.presentation.packages.sprlqd {
      java.security.Key recoveredValue0 = ((com.spire.presentation.packages.sprwtd)(this)).spr_u3180__u21A1_((com.spire.presentation.packages.sprije)(arg0), (com.spire.presentation.packages.sprije)(arg1), (com.spire.presentation.packages.sprdce)(arg2), (com.spire.presentation.packages.sprxue)(arg3), (byte[])(arg4));
      java.security.Key recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprzxd recoveredValue2 = ((com.spire.presentation.packages.sprtrd)(this)).spr_u201D_;
      javax.crypto.Cipher recoveredValue3 = ((com.spire.presentation.packages.sprzxd)(recoveredValue2)).spr_u222E__u21A0_((java.security.Key)(recoveredValue1), (com.spire.presentation.packages.sprije)(arg1));
      javax.crypto.Cipher recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprixd recoveredValue8 = new com.spire.presentation.packages.sprixd((com.spire.presentation.packages.sprfa)((new com.spire.presentation.packages.spraxd((com.spire.presentation.packages.sprwtd)(this), (com.spire.presentation.packages.sprije)(arg1), (javax.crypto.Cipher)(recoveredValue4)))));
      return (com.spire.presentation.packages.sprixd)(recoveredValue8);
   }

}
