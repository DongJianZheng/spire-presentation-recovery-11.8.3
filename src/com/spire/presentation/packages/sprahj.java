package com.spire.presentation.packages;

public class sprahj extends sprcej {
   public sprahj() {
      super(new sprrul());
   }

   public java.lang.String engineGetCertificateAlias(java.security.cert.Certificate arg0) {
      java.lang.String recoveredValue0 = super.engineGetCertificateAlias((java.security.cert.Certificate)(arg0));
      return (java.lang.String)(recoveredValue0);
   }

   public boolean engineIsCertificateEntry(java.lang.String arg0) {
      boolean recoveredValue0 = super.engineIsCertificateEntry((java.lang.String)(arg0));
      return recoveredValue0;
   }

   public void engineDeleteEntry(java.lang.String arg0) throws java.security.KeyStoreException {
      super.engineDeleteEntry((java.lang.String)(arg0));
      return;
   }

   public int engineSize() {
      int recoveredValue0 = super.engineSize();
      return (int)(recoveredValue0);
   }

   public java.security.Key engineGetKey(java.lang.String arg0, char[] arg1) throws java.security.NoSuchAlgorithmException, java.security.UnrecoverableKeyException {
      java.security.Key recoveredValue0 = super.engineGetKey((java.lang.String)(arg0), (char[])(arg1));
      return (java.security.Key)(recoveredValue0);
   }

   public void engineSetKeyEntry(java.lang.String arg0, java.security.Key arg1, char[] arg2, java.security.cert.Certificate[] arg3) throws java.security.KeyStoreException {
      super.engineSetKeyEntry((java.lang.String)(arg0), (java.security.Key)(arg1), (char[])(arg2), (java.security.cert.Certificate[])(arg3));
      return;
   }

   public void engineSetKeyEntry(java.lang.String arg0, byte[] arg1, java.security.cert.Certificate[] arg2) throws java.security.KeyStoreException {
      super.engineSetKeyEntry((java.lang.String)(arg0), (byte[])(arg1), (java.security.cert.Certificate[])(arg2));
      return;
   }

   public void engineStore(java.io.OutputStream arg0, char[] arg1) throws java.io.IOException, java.security.NoSuchAlgorithmException, java.security.cert.CertificateException {
      super.engineStore((java.io.OutputStream)(arg0), (char[])(arg1));
      return;
   }

   public void engineLoad(java.io.InputStream arg0, char[] arg1) throws java.io.IOException, java.security.NoSuchAlgorithmException, java.security.cert.CertificateException {
      super.engineLoad((java.io.InputStream)(arg0), (char[])(arg1));
      return;
   }

   public java.util.Enumeration engineAliases() {
      java.util.Enumeration recoveredValue0 = super.engineAliases();
      return (java.util.Enumeration)(recoveredValue0);
   }

   public void engineLoad(java.security.KeyStore.LoadStoreParameter arg0) throws java.security.cert.CertificateException, java.security.NoSuchAlgorithmException, java.io.IOException {
      super.engineLoad((java.security.KeyStore.LoadStoreParameter)(arg0));
      return;
   }

   public java.security.cert.Certificate engineGetCertificate(java.lang.String arg0) {
      java.security.cert.Certificate recoveredValue0 = super.engineGetCertificate((java.lang.String)(arg0));
      return (java.security.cert.Certificate)(recoveredValue0);
   }

   public java.util.Date engineGetCreationDate(java.lang.String arg0) {
      java.util.Date recoveredValue0 = super.engineGetCreationDate((java.lang.String)(arg0));
      return (java.util.Date)(recoveredValue0);
   }

   public java.security.cert.Certificate[] engineGetCertificateChain(java.lang.String arg0) {
      java.security.cert.Certificate[] recoveredValue0 = super.engineGetCertificateChain((java.lang.String)(arg0));
      return (java.security.cert.Certificate[])(recoveredValue0);
   }

   public boolean engineIsKeyEntry(java.lang.String arg0) {
      boolean recoveredValue0 = super.engineIsKeyEntry((java.lang.String)(arg0));
      return recoveredValue0;
   }

   public boolean engineContainsAlias(java.lang.String arg0) {
      boolean recoveredValue0 = super.engineContainsAlias((java.lang.String)(arg0));
      return recoveredValue0;
   }

   public void engineSetCertificateEntry(java.lang.String arg0, java.security.cert.Certificate arg1) throws java.security.KeyStoreException {
      super.engineSetCertificateEntry((java.lang.String)(arg0), (java.security.cert.Certificate)(arg1));
      return;
   }

   public void engineStore(java.security.KeyStore.LoadStoreParameter arg0) throws java.security.cert.CertificateException, java.security.NoSuchAlgorithmException, java.io.IOException {
      super.engineStore((java.security.KeyStore.LoadStoreParameter)(arg0));
      return;
   }

}
