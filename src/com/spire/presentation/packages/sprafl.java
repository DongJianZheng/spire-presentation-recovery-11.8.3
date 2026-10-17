package com.spire.presentation.packages;

import java.security.Key;
import java.security.PrivateKey;
import javax.crypto.Mac;

public class sprafl extends sprkel {
   public sprafl(PrivateKey privatekey) {
      super(privatekey);
   }

      public com.spire.presentation.packages.sprmtl spr_u2533__u2013_(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sprddm arg1, byte[] arg2) throws com.spire.presentation.packages.sprlyl {
      java.security.Key recoveredValue0 = ((com.spire.presentation.packages.sprafl)(this)).spr_u2519__u246B_((com.spire.presentation.packages.sprddm)(arg0), (com.spire.presentation.packages.sprddm)(arg1), (byte[])(arg2));
      java.security.Key recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprdul recoveredValue2 = ((com.spire.presentation.packages.sprkel)(this)).spr_u2020_;
      javax.crypto.Mac recoveredValue3 = ((com.spire.presentation.packages.sprdul)(recoveredValue2)).spr_u2013__u246B_((java.security.Key)(recoveredValue1), (com.spire.presentation.packages.sprddm)(arg1));
      javax.crypto.Mac recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprmtl recoveredValue8 = new com.spire.presentation.packages.sprmtl((com.spire.presentation.packages.sprsf)((new com.spire.presentation.packages.sprofl((com.spire.presentation.packages.sprafl)(this), (com.spire.presentation.packages.sprddm)(arg1), (java.security.Key)(recoveredValue1), (javax.crypto.Mac)(recoveredValue4)))));
      return (com.spire.presentation.packages.sprmtl)(recoveredValue8);
   }

}
