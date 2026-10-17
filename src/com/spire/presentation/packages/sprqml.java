package com.spire.presentation.packages;

import java.security.Key;
import java.security.PrivateKey;
import javax.crypto.Mac;

public class sprqml extends sprrhl {
      public com.spire.presentation.packages.sprmtl spr_u2046__u00AC_(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sprddm arg1, com.spire.presentation.packages.sprvhm arg2, com.spire.presentation.packages.sproug arg3, byte[] arg4) throws com.spire.presentation.packages.sprlyl {
      java.security.Key recoveredValue0 = ((com.spire.presentation.packages.sprqml)(this)).spr_u257E__u246B_((com.spire.presentation.packages.sprddm)(arg0), (com.spire.presentation.packages.sprddm)(arg1), (com.spire.presentation.packages.sprvhm)(arg2), (com.spire.presentation.packages.sproug)(arg3), (byte[])(arg4));
      java.security.Key recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprdul recoveredValue2 = ((com.spire.presentation.packages.sprrhl)(this)).spr_u201D_;
      javax.crypto.Mac recoveredValue3 = ((com.spire.presentation.packages.sprdul)(recoveredValue2)).spr_u2013__u246B_((java.security.Key)(recoveredValue1), (com.spire.presentation.packages.sprddm)(arg1));
      javax.crypto.Mac recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprmtl recoveredValue8 = new com.spire.presentation.packages.sprmtl((com.spire.presentation.packages.sprsf)((new com.spire.presentation.packages.sprldl((com.spire.presentation.packages.sprqml)(this), (com.spire.presentation.packages.sprddm)(arg1), (java.security.Key)(recoveredValue1), (javax.crypto.Mac)(recoveredValue4)))));
      return (com.spire.presentation.packages.sprmtl)(recoveredValue8);
   }


   public sprqml(PrivateKey privatekey) {
      super(privatekey);
   }
}
