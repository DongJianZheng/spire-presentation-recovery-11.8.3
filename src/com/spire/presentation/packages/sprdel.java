package com.spire.presentation.packages;

import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import javax.crypto.Cipher;

public class sprdel extends sprufl {
   public sprdel(PrivateKey privatekey, sprdjl sprdjl) throws IOException {
      super(privatekey, spr_u2524__u246B_/* $VF was: spr┤⑫ */(sprdjl));
   }

      public com.spire.presentation.packages.sprmtl spr_u2533__u2013_(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sprddm arg1, byte[] arg2) throws com.spire.presentation.packages.sprlyl {
      java.security.Key recoveredValue0 = ((com.spire.presentation.packages.sprdel)(this)).spr_u2519__u246B_((com.spire.presentation.packages.sprddm)(arg0), (com.spire.presentation.packages.sprddm)(arg1), (byte[])(arg2));
      java.security.Key recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprdul recoveredValue2 = ((com.spire.presentation.packages.sprufl)(this)).spr_u2018_;
      javax.crypto.Cipher recoveredValue3 = ((com.spire.presentation.packages.sprdul)(recoveredValue2)).spr_u2553__u246B_((java.security.Key)(recoveredValue1), (com.spire.presentation.packages.sprddm)(arg1));
      javax.crypto.Cipher recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprmtl recoveredValue8 = new com.spire.presentation.packages.sprmtl((com.spire.presentation.packages.sprfj)((new com.spire.presentation.packages.sprlkl((com.spire.presentation.packages.sprdel)(this), (com.spire.presentation.packages.sprddm)(arg1), (javax.crypto.Cipher)(recoveredValue4)))));
      return (com.spire.presentation.packages.sprmtl)(recoveredValue8);
   }

}
