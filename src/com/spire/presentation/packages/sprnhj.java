package com.spire.presentation.packages;

import java.security.cert.CertificateEncodingException;

@sprtea
public class sprnhj extends sprgoj {
   private final byte[] spr_u203C_;
   private final CertificateEncodingException spr_u2031_;

   @Override
   public byte[] getEncoded() throws CertificateEncodingException {
      if (null != this.spr_u2031_) {
         throw this.spr_u2031_;
      } else if (null == this.spr_u203C_) {
         throw new CertificateEncodingException();
      } else {
         return this.spr_u203C_;
      }
   }

   


   public sprnhj(com.spire.presentation.packages.sprrr arg0, com.spire.presentation.packages.sprndm arg1, com.spire.presentation.packages.sprbcm arg2, boolean[] arg3, java.lang.String arg4, byte[] arg5, byte[] arg6, java.security.cert.CertificateEncodingException arg7) {
      super((com.spire.presentation.packages.sprrr)(arg0), (com.spire.presentation.packages.sprndm)(arg1), (com.spire.presentation.packages.sprbcm)(arg2), (boolean[])(arg3), (java.lang.String)(arg4), (byte[])(arg5));
      this.spr_u203C_ = arg6;
      this.spr_u2031_ = arg7;
      return;
   }

   public java.util.Collection getSubjectAlternativeNames() throws java.security.cert.CertificateParsingException {
      java.util.Collection recoveredValue0 = super.getSubjectAlternativeNames();
      return (java.util.Collection)(recoveredValue0);
   }

   public java.lang.String getSigAlgName() {
      java.lang.String recoveredValue0 = super.getSigAlgName();
      return (java.lang.String)(recoveredValue0);
   }

   public boolean[] getSubjectUniqueID() {
      boolean[] recoveredValue0 = super.getSubjectUniqueID();
      return (boolean[])(recoveredValue0);
   }

   public java.util.Set getNonCriticalExtensionOIDs() {
      java.util.Set recoveredValue0 = super.getNonCriticalExtensionOIDs();
      return (java.util.Set)(recoveredValue0);
   }

   public java.lang.String getSigAlgOID() {
      java.lang.String recoveredValue0 = super.getSigAlgOID();
      return (java.lang.String)(recoveredValue0);
   }

   public int getVersion() {
      int recoveredValue0 = super.getVersion();
      return (int)(recoveredValue0);
   }

   public java.util.Date getNotAfter() {
      java.util.Date recoveredValue0 = super.getNotAfter();
      return (java.util.Date)(recoveredValue0);
   }

   public void checkValidity() throws java.security.cert.CertificateExpiredException, java.security.cert.CertificateNotYetValidException {
      super.checkValidity();
      return;
   }

   public java.util.Date getNotBefore() {
      java.util.Date recoveredValue0 = super.getNotBefore();
      return (java.util.Date)(recoveredValue0);
   }

   public java.security.Principal getIssuerDN() {
      java.security.Principal recoveredValue0 = super.getIssuerDN();
      return (java.security.Principal)(recoveredValue0);
   }

   public javax.security.auth.x500.X500Principal getIssuerX500Principal() {
      javax.security.auth.x500.X500Principal recoveredValue0 = super.getIssuerX500Principal();
      return (javax.security.auth.x500.X500Principal)(recoveredValue0);
   }

   public java.util.Collection getIssuerAlternativeNames() throws java.security.cert.CertificateParsingException {
      java.util.Collection recoveredValue0 = super.getIssuerAlternativeNames();
      return (java.util.Collection)(recoveredValue0);
   }

   public void checkValidity(java.util.Date arg0) throws java.security.cert.CertificateExpiredException, java.security.cert.CertificateNotYetValidException {
      super.checkValidity((java.util.Date)(arg0));
      return;
   }

   public byte[] getSigAlgParams() {
      byte[] recoveredValue0 = super.getSigAlgParams();
      return (byte[])(recoveredValue0);
   }

   public java.security.PublicKey getPublicKey() {
      java.security.PublicKey recoveredValue0 = super.getPublicKey();
      return (java.security.PublicKey)(recoveredValue0);
   }

   public java.lang.String toString() {
      java.lang.String recoveredValue0 = super.toString();
      return (java.lang.String)(recoveredValue0);
   }

   public boolean[] getKeyUsage() {
      boolean[] recoveredValue0 = super.getKeyUsage();
      return (boolean[])(recoveredValue0);
   }

   public byte[] getTBSCertificate() throws java.security.cert.CertificateEncodingException {
      byte[] recoveredValue0 = super.getTBSCertificate();
      return (byte[])(recoveredValue0);
   }

   public java.security.Principal getSubjectDN() {
      java.security.Principal recoveredValue0 = super.getSubjectDN();
      return (java.security.Principal)(recoveredValue0);
   }

   public com.spire.presentation.packages.sprdzl spr_u2156__uFEFF__u2014_() {
      com.spire.presentation.packages.sprdzl recoveredValue0 = super.spr_u2156__uFEFF__u2014_();
      return (com.spire.presentation.packages.sprdzl)(recoveredValue0);
   }

   public boolean hasUnsupportedCriticalExtension() {
      boolean recoveredValue0 = super.hasUnsupportedCriticalExtension();
      return recoveredValue0;
   }

   public byte[] getExtensionValue(java.lang.String arg0) {
      byte[] recoveredValue0 = super.getExtensionValue((java.lang.String)(arg0));
      return (byte[])(recoveredValue0);
   }

   public byte[] getSignature() {
      byte[] recoveredValue0 = super.getSignature();
      return (byte[])(recoveredValue0);
   }

   public com.spire.presentation.packages.sprnbm spr_u203B__u00AC_() {
      com.spire.presentation.packages.sprnbm recoveredValue0 = super.spr_u203B__u00AC_();
      return (com.spire.presentation.packages.sprnbm)(recoveredValue0);
   }

   public com.spire.presentation.packages.sprnbm spr_u232C__u2013_() {
      com.spire.presentation.packages.sprnbm recoveredValue0 = super.spr_u232C__u2013_();
      return (com.spire.presentation.packages.sprnbm)(recoveredValue0);
   }

   public int getBasicConstraints() {
      int recoveredValue0 = super.getBasicConstraints();
      return (int)(recoveredValue0);
   }

   public java.util.Set getCriticalExtensionOIDs() {
      java.util.Set recoveredValue0 = super.getCriticalExtensionOIDs();
      return (java.util.Set)(recoveredValue0);
   }

   public javax.security.auth.x500.X500Principal getSubjectX500Principal() {
      javax.security.auth.x500.X500Principal recoveredValue0 = super.getSubjectX500Principal();
      return (javax.security.auth.x500.X500Principal)(recoveredValue0);
   }

   public java.math.BigInteger getSerialNumber() {
      java.math.BigInteger recoveredValue0 = super.getSerialNumber();
      return (java.math.BigInteger)(recoveredValue0);
   }

   public java.util.List getExtendedKeyUsage() throws java.security.cert.CertificateParsingException {
      java.util.List recoveredValue0 = super.getExtendedKeyUsage();
      return (java.util.List)(recoveredValue0);
   }

   public boolean[] getIssuerUniqueID() {
      boolean[] recoveredValue0 = super.getIssuerUniqueID();
      return (boolean[])(recoveredValue0);
   }

}
