package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.PublicKey;
import java.util.Date;
import javax.security.auth.x500.X500Principal;

public class sprkud extends sprywd {
      public sprkud(com.spire.presentation.packages.spruhe arg0, java.math.BigInteger arg1, java.util.Date arg2, java.util.Date arg3, com.spire.presentation.packages.spruhe arg4, java.security.PublicKey arg5) {
      byte[] recoveredValue0 = ((java.security.PublicKey)(arg5)).getEncoded();
      com.spire.presentation.packages.sprdce recoveredValue1 = com.spire.presentation.packages.sprdce.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      super((com.spire.presentation.packages.spruhe)(arg0), (java.math.BigInteger)(arg1), (java.util.Date)(arg2), (java.util.Date)(arg3), (com.spire.presentation.packages.spruhe)(arg4), (com.spire.presentation.packages.sprdce)(recoveredValue1));
      return;
   }


      public sprkud(javax.security.auth.x500.X500Principal arg0, java.math.BigInteger arg1, java.util.Date arg2, java.util.Date arg3, javax.security.auth.x500.X500Principal arg4, java.security.PublicKey arg5) {
      byte[] recoveredValue0 = ((javax.security.auth.x500.X500Principal)(arg0)).getEncoded();
      com.spire.presentation.packages.spruhe recoveredValue1 = com.spire.presentation.packages.spruhe.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      byte[] recoveredValue2 = ((javax.security.auth.x500.X500Principal)(arg4)).getEncoded();
      com.spire.presentation.packages.spruhe recoveredValue3 = com.spire.presentation.packages.spruhe.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      byte[] recoveredValue4 = ((java.security.PublicKey)(arg5)).getEncoded();
      com.spire.presentation.packages.sprdce recoveredValue5 = com.spire.presentation.packages.sprdce.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
      super((com.spire.presentation.packages.spruhe)(recoveredValue1), (java.math.BigInteger)(arg1), (java.util.Date)(arg2), (java.util.Date)(arg3), (com.spire.presentation.packages.spruhe)(recoveredValue3), (com.spire.presentation.packages.sprdce)(recoveredValue5));
      return;
   }

}
