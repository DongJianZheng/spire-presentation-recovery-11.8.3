package com.spire.presentation.packages;

import java.security.Key;
import javax.crypto.Cipher;

public class sprrml extends spradl {
      public com.spire.presentation.packages.sprmtl spr_u253C__u2013_(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sprddm arg1, byte[] arg2, byte[] arg3) throws com.spire.presentation.packages.sprlyl {
      java.security.Key recoveredValue0 = ((com.spire.presentation.packages.sprrml)(this)).spr_u2031__u246B_((com.spire.presentation.packages.sprddm)(arg0), (com.spire.presentation.packages.sprddm)(arg1), (byte[])(arg2), (byte[])(arg3));
      java.security.Key recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprdul recoveredValue2 = ((com.spire.presentation.packages.spradl)(this)).spr_u201D_;
      javax.crypto.Cipher recoveredValue3 = ((com.spire.presentation.packages.sprdul)(recoveredValue2)).spr_u2553__u246B_((java.security.Key)(recoveredValue1), (com.spire.presentation.packages.sprddm)(arg1));
      javax.crypto.Cipher recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprmtl recoveredValue8 = new com.spire.presentation.packages.sprmtl((com.spire.presentation.packages.sprfj)((new com.spire.presentation.packages.sprxgl((com.spire.presentation.packages.sprrml)(this), (com.spire.presentation.packages.sprddm)(arg1), (javax.crypto.Cipher)(recoveredValue4)))));
      return (com.spire.presentation.packages.sprmtl)(recoveredValue8);
   }


   public sprrml(char[] achar) {
      super(achar);
   }
}
