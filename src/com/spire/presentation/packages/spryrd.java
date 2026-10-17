package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.Date;
import javax.security.auth.x500.X500Principal;

public class spryrd extends sprryd {
      public spryrd(java.security.cert.X509Certificate arg0, java.math.BigInteger arg1, java.util.Date arg2, java.util.Date arg3, com.spire.presentation.packages.spruhe arg4, java.security.PublicKey arg5) {
      javax.security.auth.x500.X500Principal recoveredValue0 = ((java.security.cert.X509Certificate)(arg0)).getSubjectX500Principal();
      byte[] recoveredValue1 = ((javax.security.auth.x500.X500Principal)(recoveredValue0)).getEncoded();
      com.spire.presentation.packages.spruhe recoveredValue2 = com.spire.presentation.packages.spruhe.spr_u2531__u201C_((java.lang.Object)(recoveredValue1));
      this((com.spire.presentation.packages.spruhe)(recoveredValue2), (java.math.BigInteger)(arg1), (java.util.Date)(arg2), (java.util.Date)(arg3), (com.spire.presentation.packages.spruhe)(arg4), (java.security.PublicKey)(arg5));
      return;
   }


      public spryrd(javax.security.auth.x500.X500Principal arg0, java.math.BigInteger arg1, java.util.Date arg2, java.util.Date arg3, javax.security.auth.x500.X500Principal arg4, java.security.PublicKey arg5) {
      byte[] recoveredValue0 = ((javax.security.auth.x500.X500Principal)(arg0)).getEncoded();
      com.spire.presentation.packages.spruhe recoveredValue1 = com.spire.presentation.packages.spruhe.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      byte[] recoveredValue2 = ((javax.security.auth.x500.X500Principal)(arg4)).getEncoded();
      com.spire.presentation.packages.spruhe recoveredValue3 = com.spire.presentation.packages.spruhe.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      byte[] recoveredValue4 = ((java.security.PublicKey)(arg5)).getEncoded();
      com.spire.presentation.packages.sprdce recoveredValue5 = com.spire.presentation.packages.sprdce.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
      super((com.spire.presentation.packages.spruhe)(recoveredValue1), (java.math.BigInteger)(arg1), (java.util.Date)(arg2), (java.util.Date)(arg3), (com.spire.presentation.packages.spruhe)(recoveredValue3), (com.spire.presentation.packages.sprdce)(recoveredValue5));
      return;
   }


   public spryrd spr_u2581__u2019_/* $VF was: spr▁’ */(sprtzd sprtzd, boolean i, X509Certificate x509certificate) throws CertificateEncodingException {
      this.spr_u222D__u21AE_/* $VF was: spr∭↮ */(sprtzd, (boolean)i, new spreyd(x509certificate));
      return this;
   }

      public spryrd(com.spire.presentation.packages.spruhe arg0, java.math.BigInteger arg1, com.spire.presentation.packages.spruzd arg2, com.spire.presentation.packages.spruzd arg3, com.spire.presentation.packages.spruhe arg4, java.security.PublicKey arg5) {
      byte[] recoveredValue0 = ((java.security.PublicKey)(arg5)).getEncoded();
      com.spire.presentation.packages.sprdce recoveredValue1 = com.spire.presentation.packages.sprdce.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      super((com.spire.presentation.packages.spruhe)(arg0), (java.math.BigInteger)(arg1), (com.spire.presentation.packages.spruzd)(arg2), (com.spire.presentation.packages.spruzd)(arg3), (com.spire.presentation.packages.spruhe)(arg4), (com.spire.presentation.packages.sprdce)(recoveredValue1));
      return;
   }


      public spryrd(com.spire.presentation.packages.spruhe arg0, java.math.BigInteger arg1, java.util.Date arg2, java.util.Date arg3, com.spire.presentation.packages.spruhe arg4, java.security.PublicKey arg5) {
      byte[] recoveredValue0 = ((java.security.PublicKey)(arg5)).getEncoded();
      com.spire.presentation.packages.sprdce recoveredValue1 = com.spire.presentation.packages.sprdce.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      super((com.spire.presentation.packages.spruhe)(arg0), (java.math.BigInteger)(arg1), (java.util.Date)(arg2), (java.util.Date)(arg3), (com.spire.presentation.packages.spruhe)(arg4), (com.spire.presentation.packages.sprdce)(recoveredValue1));
      return;
   }


      public spryrd(java.security.cert.X509Certificate arg0, java.math.BigInteger arg1, java.util.Date arg2, java.util.Date arg3, javax.security.auth.x500.X500Principal arg4, java.security.PublicKey arg5) {
      javax.security.auth.x500.X500Principal recoveredValue0 = ((java.security.cert.X509Certificate)(arg0)).getSubjectX500Principal();
      this((javax.security.auth.x500.X500Principal)(recoveredValue0), (java.math.BigInteger)(arg1), (java.util.Date)(arg2), (java.util.Date)(arg3), (javax.security.auth.x500.X500Principal)(arg4), (java.security.PublicKey)(arg5));
      return;
   }

}
