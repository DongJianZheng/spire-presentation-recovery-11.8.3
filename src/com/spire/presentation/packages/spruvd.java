package com.spire.presentation.packages;

import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

public class spruvd extends sprkwd {
   public spruvd(SecretKey secretkey) {
      super(secretkey);
   }

      public com.spire.presentation.packages.sprixd spr_u2584_(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.sprije arg1, byte[] arg2) throws com.spire.presentation.packages.sprlqd {
      java.security.Key recoveredValue0 = ((com.spire.presentation.packages.spruvd)(this)).spr_u2541__u21A0_((com.spire.presentation.packages.sprije)(arg0), (com.spire.presentation.packages.sprije)(arg1), (byte[])(arg2));
      java.security.Key recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprzxd recoveredValue2 = ((com.spire.presentation.packages.sprkwd)(this)).spr_u203C_;
      javax.crypto.Cipher recoveredValue3 = ((com.spire.presentation.packages.sprzxd)(recoveredValue2)).spr_u222E__u21A0_((java.security.Key)(recoveredValue1), (com.spire.presentation.packages.sprije)(arg1));
      javax.crypto.Cipher recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprixd recoveredValue8 = new com.spire.presentation.packages.sprixd((com.spire.presentation.packages.sprfa)((new com.spire.presentation.packages.sprzrd((com.spire.presentation.packages.spruvd)(this), (com.spire.presentation.packages.sprije)(arg1), (javax.crypto.Cipher)(recoveredValue4)))));
      return (com.spire.presentation.packages.sprixd)(recoveredValue8);
   }

}
