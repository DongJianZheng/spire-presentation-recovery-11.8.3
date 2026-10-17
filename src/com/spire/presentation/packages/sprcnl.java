package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.PublicKey;
import java.util.Date;
import javax.security.auth.x500.X500Principal;

public class sprcnl extends sprjnl {
      public sprcnl(javax.security.auth.x500.X500Principal arg0, java.math.BigInteger arg1, java.util.Date arg2, java.util.Date arg3, javax.security.auth.x500.X500Principal arg4, java.security.PublicKey arg5) {
      byte[] recoveredValue0 = ((javax.security.auth.x500.X500Principal)(arg0)).getEncoded();
      com.spire.presentation.packages.sprnbm recoveredValue1 = com.spire.presentation.packages.sprnbm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      byte[] recoveredValue2 = ((javax.security.auth.x500.X500Principal)(arg4)).getEncoded();
      com.spire.presentation.packages.sprnbm recoveredValue3 = com.spire.presentation.packages.sprnbm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      byte[] recoveredValue4 = ((java.security.PublicKey)(arg5)).getEncoded();
      com.spire.presentation.packages.sprvhm recoveredValue5 = com.spire.presentation.packages.sprvhm.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
      super((com.spire.presentation.packages.sprnbm)(recoveredValue1), (java.math.BigInteger)(arg1), (java.util.Date)(arg2), (java.util.Date)(arg3), (com.spire.presentation.packages.sprnbm)(recoveredValue3), (com.spire.presentation.packages.sprvhm)(recoveredValue5));
      return;
   }


      public sprcnl(com.spire.presentation.packages.sprnbm arg0, java.math.BigInteger arg1, java.util.Date arg2, java.util.Date arg3, com.spire.presentation.packages.sprnbm arg4, java.security.PublicKey arg5) {
      byte[] recoveredValue0 = ((java.security.PublicKey)(arg5)).getEncoded();
      com.spire.presentation.packages.sprvhm recoveredValue1 = com.spire.presentation.packages.sprvhm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      super((com.spire.presentation.packages.sprnbm)(arg0), (java.math.BigInteger)(arg1), (java.util.Date)(arg2), (java.util.Date)(arg3), (com.spire.presentation.packages.sprnbm)(arg4), (com.spire.presentation.packages.sprvhm)(recoveredValue1));
      return;
   }

}
