package com.spire.presentation.packages;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.Key;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.KeyStore.LoadStoreParameter;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.util.Date;
import java.util.Enumeration;

public class sprhhj extends KeyStoreSpi {
   private final sprwdj spr_u2026_;
   private final KeyStoreSpi spr_u203C_;
   public static final String spr_u201D_ = "keystore.type.compat";
   private KeyStoreSpi spr_u2031_;

   @Override
   public boolean engineIsCertificateEntry(String s) {
      return this.spr_u2031_.engineIsCertificateEntry(s);
   }

   @Override
   public void engineStore(LoadStoreParameter loadstoreparameter) throws IOException, NoSuchAlgorithmException, CertificateException {
      this.spr_u2031_.engineStore(loadstoreparameter);
   }

   @Override
   public void engineLoad(InputStream inputstream, char[] achar) throws IOException, NoSuchAlgorithmException, CertificateException {
      if (inputstream == null) {
         this.spr_u2031_ = this.spr_u203C_;
         this.spr_u2031_.engineLoad(null, achar);
      } else {
         sprhhj sprhhj;
         if (!sprjcf.spr_u2042__u222D_/* $VF was: spr⁂∭ */("keystore.type.compat") && this.spr_u203C_ instanceof spreej) {
            sprhhj = this;
            this.spr_u2031_ = this.spr_u203C_;
         } else {
            if (!inputstream.markSupported()) {
               inputstream = new BufferedInputStream(inputstream);
            }

            inputstream.mark(8);
            InputStream inputstream1;
            if (this.spr_u2026_.engineProbe(inputstream)) {
               inputstream1 = inputstream;
               this.spr_u2031_ = this.spr_u2026_;
            } else {
               this.spr_u2031_ = this.spr_u203C_;
               inputstream1 = inputstream;
            }

            inputstream1.reset();
            sprhhj = this;
         }

         sprhhj.spr_u2031_.engineLoad(inputstream, achar);
      }
   }

   @Override
   public boolean engineContainsAlias(String s) {
      return this.spr_u2031_.engineContainsAlias(s);
   }

   @Override
   public Date engineGetCreationDate(String s) {
      return this.spr_u2031_.engineGetCreationDate(s);
   }

   @Override
   public void engineSetKeyEntry(String s, Key key, char[] achar, Certificate[] acertificate) throws KeyStoreException {
      this.spr_u2031_.engineSetKeyEntry(s, key, achar, acertificate);
   }

   @Override
   public void engineSetKeyEntry(String s, byte[] abyte, Certificate[] acertificate) throws KeyStoreException {
      this.spr_u2031_.engineSetKeyEntry(s, abyte, acertificate);
   }

   @Override
   public boolean engineProbe(InputStream inputstream) throws IOException {
      return this.spr_u2031_ instanceof spreej ? ((spreej)this.spr_u2031_).engineProbe(inputstream) : false;
   }

   @Override
   public int engineSize() {
      return this.spr_u2031_.engineSize();
   }

   @Override
   public String engineGetCertificateAlias(Certificate certificate) {
      return this.spr_u2031_.engineGetCertificateAlias(certificate);
   }

   public sprhhj(sprrr sprrr, KeyStoreSpi keystorespi) {
      this.spr_u2026_ = new sprwdj(sprrr);
      this.spr_u203C_ = keystorespi;
      this.spr_u2031_ = keystorespi;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 1;
      int l1 = (3 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int i2 = (3 ^ 5) << 4 ^ 2 << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   @Override
   public void engineStore(OutputStream outputstream, char[] achar) throws IOException, NoSuchAlgorithmException, CertificateException {
      this.spr_u2031_.engineStore(outputstream, achar);
   }

   @Override
   public Certificate engineGetCertificate(String s) {
      return this.spr_u2031_.engineGetCertificate(s);
   }

   @Override
   public Key engineGetKey(String s, char[] achar) throws NoSuchAlgorithmException, UnrecoverableKeyException {
      return this.spr_u2031_.engineGetKey(s, achar);
   }

   @Override
   public boolean engineIsKeyEntry(String s) {
      return this.spr_u2031_.engineIsKeyEntry(s);
   }

   @Override
   public Certificate[] engineGetCertificateChain(String s) {
      return this.spr_u2031_.engineGetCertificateChain(s);
   }

   @Override
   public Enumeration<String> engineAliases() {
      return this.spr_u2031_.engineAliases();
   }

   @Override
   public void engineDeleteEntry(String s) throws KeyStoreException {
      this.spr_u2031_.engineDeleteEntry(s);
   }

   @Override
   public void engineSetCertificateEntry(String s, Certificate certificate) throws KeyStoreException {
      this.spr_u2031_.engineSetCertificateEntry(s, certificate);
   }

   @Override
   public void engineLoad(LoadStoreParameter loadstoreparameter) throws IOException, NoSuchAlgorithmException, CertificateException {
      this.spr_u2031_.engineLoad(loadstoreparameter);
   }
}
