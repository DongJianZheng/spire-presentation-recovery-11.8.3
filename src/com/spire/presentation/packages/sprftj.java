package com.spire.presentation.packages;

import java.io.InputStream;
import java.io.OutputStream;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.KeyStore.PasswordProtection;
import java.security.KeyStore.ProtectionParameter;
import java.security.cert.X509Certificate;

public class sprftj {
   private spryck spr_u00A9_;
   private spryp spr_u2019_;
   private sprlak spr_u00B6_;
   private final OutputStream spr_u201C_;
   private X509Certificate[] spr_u2018_;
   private sprkek spr_u2020_;
   private final Key spr_u2026_;
   private sprdfk spr_u203C_ = new sprvpk()
      .spr_u2583__u2446_/* $VF was: spr▃⑆ */(16384)
      .spr_u222E__u2446_/* $VF was: spr∮⑆ */(64)
      .spr_u2586__u2446_/* $VF was: spr▆⑆ */(spripk.spr_u2018_)
      .spr_u2535__u2013_/* $VF was: spr┵– */();
   private final InputStream spr_u201D_;
   private final ProtectionParameter spr_u2031_;

   public sprftj() {
      this((OutputStream)null, (ProtectionParameter)null);
   }

   public sprftj(InputStream inputstream, ProtectionParameter protectionparameter) {
      this.spr_u00B6_ = sprlak.spr_u203C_;
      this.spr_u2020_ = sprkek.spr_u203C_;
      this.spr_u00A9_ = spryck.spr_u2018_;
      this.spr_u2018_ = null;
      this.spr_u201D_ = inputstream;
      this.spr_u201C_ = null;
      this.spr_u2031_ = protectionparameter;
      this.spr_u2026_ = null;
   }

   public sprftj spr_u2502__u2444_/* $VF was: spr│⑄ */(spryck spryck) {
      this.spr_u00A9_ = spryck;
      return this;
   }

   public sprftj(InputStream inputstream, char[] achar) {
      this(inputstream, new PasswordProtection(achar));
   }

   public sprftj(InputStream inputstream, spryp spryp) {
      this.spr_u00B6_ = sprlak.spr_u203C_;
      this.spr_u2020_ = sprkek.spr_u203C_;
      this.spr_u00A9_ = spryck.spr_u2018_;
      this.spr_u2018_ = null;
      this.spr_u201D_ = inputstream;
      this.spr_u201C_ = null;
      this.spr_u2031_ = null;
      this.spr_u2019_ = spryp;
      this.spr_u2026_ = null;
   }

   public spreek spr_u2535__u2013_/* $VF was: spr┵– */() {
      return new spreek(this, null);
   }

   public sprftj(InputStream inputstream, PublicKey publickey) {
      this.spr_u00B6_ = sprlak.spr_u203C_;
      this.spr_u2020_ = sprkek.spr_u203C_;
      this.spr_u00A9_ = spryck.spr_u2018_;
      this.spr_u2018_ = null;
      this.spr_u201D_ = inputstream;
      this.spr_u201C_ = null;
      this.spr_u2031_ = null;
      this.spr_u2026_ = publickey;
   }

   public sprftj spr_u2508__u2440_/* $VF was: spr┈⑀ */(X509Certificate[] ax509certificate) {
      X509Certificate[] ax509certificate2 = new X509Certificate[ax509certificate.length];
      boolean flag = true;
      X509Certificate[] ax509certificate1 = ax509certificate2;
      System.arraycopy(ax509certificate, 0, ax509certificate1, 0, ax509certificate1.length);
      this.spr_u2018_ = ax509certificate1;
      return this;
   }

   public sprftj(OutputStream outputstream, PrivateKey privatekey) {
      this.spr_u00B6_ = sprlak.spr_u203C_;
      this.spr_u2020_ = sprkek.spr_u203C_;
      this.spr_u00A9_ = spryck.spr_u2018_;
      this.spr_u2018_ = null;
      this.spr_u201D_ = null;
      this.spr_u201C_ = outputstream;
      this.spr_u2031_ = null;
      this.spr_u2026_ = privatekey;
   }

   public sprftj(OutputStream outputstream, ProtectionParameter protectionparameter) {
      this.spr_u00B6_ = sprlak.spr_u203C_;
      this.spr_u2020_ = sprkek.spr_u203C_;
      this.spr_u00A9_ = spryck.spr_u2018_;
      this.spr_u2018_ = null;
      this.spr_u201D_ = null;
      this.spr_u201C_ = outputstream;
      this.spr_u2031_ = protectionparameter;
      this.spr_u2026_ = null;
   }

   public sprftj(OutputStream outputstream, char[] achar) {
      this(outputstream, new PasswordProtection(achar));
   }

   public sprftj spr_u21A1__u2444_/* $VF was: spr↡⑄ */(sprlak sprlak) {
      this.spr_u00B6_ = sprlak;
      return this;
   }

   public sprftj spr_u25A0__u2440_/* $VF was: spr■⑀ */(sprkek sprkek) {
      this.spr_u2020_ = sprkek;
      return this;
   }

   public sprftj spr_u250D__u2444_/* $VF was: spr┍⑄ */(sprdfk sprdfk) {
      this.spr_u203C_ = sprdfk;
      return this;
   }

   public static com.spire.presentation.packages.spryck spr_u2247__u2444_(com.spire.presentation.packages.sprftj arg0) {
      com.spire.presentation.packages.spryck recoveredValue0 = arg0.spr_u00A9_;
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.spryp spr_u215C__u2440_(com.spire.presentation.packages.sprftj arg0) {
      com.spire.presentation.packages.spryp recoveredValue0 = arg0.spr_u2019_;
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprdfk spr_u322D__u20DF__u2440_(com.spire.presentation.packages.sprftj arg0) {
      com.spire.presentation.packages.sprdfk recoveredValue0 = arg0.spr_u203C_;
      return recoveredValue0;
   }

   public static java.security.KeyStore.ProtectionParameter spr_uFEFF__u2014__u2440_(com.spire.presentation.packages.sprftj arg0) {
      java.security.KeyStore.ProtectionParameter recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   public static java.security.cert.X509Certificate[] spr_u21C6__u2440_(com.spire.presentation.packages.sprftj arg0) {
      java.security.cert.X509Certificate[] recoveredValue0 = arg0.spr_u2018_;
      return recoveredValue0;
   }

   public static java.security.Key spr_u2102__u2440_(com.spire.presentation.packages.sprftj arg0) {
      java.security.Key recoveredValue0 = arg0.spr_u2026_;
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprlak spr_u250E__u2444_(com.spire.presentation.packages.sprftj arg0) {
      com.spire.presentation.packages.sprlak recoveredValue0 = arg0.spr_u00B6_;
      return recoveredValue0;
   }

   public static java.io.OutputStream spr_u253B__u2440_(com.spire.presentation.packages.sprftj arg0) {
      java.io.OutputStream recoveredValue0 = arg0.spr_u201C_;
      return recoveredValue0;
   }

   public static java.io.InputStream spr_u224C__u2440_(com.spire.presentation.packages.sprftj arg0) {
      java.io.InputStream recoveredValue0 = arg0.spr_u201D_;
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprkek spr_u25CF__u2440_(com.spire.presentation.packages.sprftj arg0) {
      com.spire.presentation.packages.sprkek recoveredValue0 = arg0.spr_u2020_;
      return recoveredValue0;
   }
}
