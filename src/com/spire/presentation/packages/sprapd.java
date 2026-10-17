package com.spire.presentation.packages;

import java.security.Key;
import javax.crypto.Mac;

public class sprapd extends sprnwd {
   public sprapd(char[] achar) {
      super(achar);
   }

      public com.spire.presentation.packages.sprixd spr_u257F__uFEFF__u2014_(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.sprije arg1, byte[] arg2, byte[] arg3) throws com.spire.presentation.packages.sprlqd {
      java.security.Key recoveredValue0 = ((com.spire.presentation.packages.sprapd)(this)).spr_u2541__u21A1_((com.spire.presentation.packages.sprije)(arg0), (com.spire.presentation.packages.sprije)(arg1), (byte[])(arg2), (byte[])(arg3));
      java.security.Key recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprzxd recoveredValue2 = ((com.spire.presentation.packages.sprnwd)(this)).spr_u2026_;
      javax.crypto.Mac recoveredValue3 = ((com.spire.presentation.packages.sprzxd)(recoveredValue2)).spr_u233B__u21A0_((java.security.Key)(recoveredValue1), (com.spire.presentation.packages.sprije)(arg1));
      javax.crypto.Mac recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprixd recoveredValue8 = new com.spire.presentation.packages.sprixd((com.spire.presentation.packages.sprha)((new com.spire.presentation.packages.sprstd((com.spire.presentation.packages.sprapd)(this), (com.spire.presentation.packages.sprije)(arg1), (java.security.Key)(recoveredValue1), (javax.crypto.Mac)(recoveredValue4)))));
      return (com.spire.presentation.packages.sprixd)(recoveredValue8);
   }

}
