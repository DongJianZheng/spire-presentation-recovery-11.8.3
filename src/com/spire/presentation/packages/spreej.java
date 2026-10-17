package com.spire.presentation.packages;


import com.spire.presentation.packages.spraw;
import com.spire.presentation.packages.sprcen;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprcom;
import com.spire.presentation.packages.sprcpm;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprdim;
import com.spire.presentation.packages.sprdki;
import com.spire.presentation.packages.sprdl;
import com.spire.presentation.packages.sprdzl;
import com.spire.presentation.packages.spregm;
import com.spire.presentation.packages.sprelm;
import com.spire.presentation.packages.sprerm;
import com.spire.presentation.packages.sprfcn;
import com.spire.presentation.packages.sprfdi;
import com.spire.presentation.packages.sprfqe;
import com.spire.presentation.packages.sprfvg;
import com.spire.presentation.packages.sprfwm;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprgt;
import com.spire.presentation.packages.sprhfd;
import com.spire.presentation.packages.sprhl;
import com.spire.presentation.packages.spridn;
import com.spire.presentation.packages.spritm;
import com.spire.presentation.packages.sprjcf;
import com.spire.presentation.packages.sprkam;
import com.spire.presentation.packages.sprkkk;
import com.spire.presentation.packages.sprkyz;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprllm;
import com.spire.presentation.packages.sprnyl;
import com.spire.presentation.packages.sprocn;
import com.spire.presentation.packages.sprof;
import com.spire.presentation.packages.sprolj;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sprow;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpdm;
import com.spire.presentation.packages.sprpej;
import com.spire.presentation.packages.sprpen;
import com.spire.presentation.packages.sprprh;
import com.spire.presentation.packages.sprqcn;
import com.spire.presentation.packages.sprqrm;
import com.spire.presentation.packages.sprrdm;
import com.spire.presentation.packages.sprrr;
import com.spire.presentation.packages.sprrvm;
import com.spire.presentation.packages.sprrzm;
import com.spire.presentation.packages.sprsci;
import com.spire.presentation.packages.sprscj;
import com.spire.presentation.packages.sprswh;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprtom;
import com.spire.presentation.packages.spruck;
import com.spire.presentation.packages.spruom;
import com.spire.presentation.packages.spruyi;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprvim;
import com.spire.presentation.packages.sprvom;
import com.spire.presentation.packages.sprwvj;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprybl;
import com.spire.presentation.packages.spryrm;
import com.spire.presentation.packages.sprysm;
import com.spire.presentation.packages.sprzej;
import com.spire.presentation.packages.sprzen;
import com.spire.presentation.packages.sprzne;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.util.HashSet;
import java.util.Set;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.Key;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchAlgorithmException;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.security.KeyStore.LoadStoreParameter;
import java.security.KeyStore.PasswordProtection;
import java.security.KeyStore.ProtectionParameter;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;

@sprtea
public class spreej extends KeyStoreSpi implements sprdl, sprhl, spraw {
   public static final int spr_u232C__uFEFF__u2014_ = 1;
   private sprlem spr_u2543_;
   private final sprrr spr_u258F_ ;
   private sprddm spr_u25D1_;
   private static final int spr_u2582__uFEFF__u2014_ = 20;
   private sprzej spr_u322F__u20E0_;
   public static final int spr_u2031__uFEFF__u2014_ = 0;
   public static final int spr_u2593_ = 3;
   private int spr_u2507__uFEFF__u2014_;
   private sprzej spr_u2579__uFEFF__u2014_;
   private sprlem spr_u258B__uFEFF__u2014_;
   public static final String spr_u2122_ = "com.spire.psmodel.security.pkcs12.max_it_count";
   public static final int spr_u2021_ = 2;
   public static final int spr_u2022_ = 4;
   public static final int spr_u00AE_ = 1;
   private static final int spr_u00A9_ = 51200;
   private sprzej spr_u2019_ ;
   public static final int spr_u00B6_ = 2;
   public SecureRandom spr_u201C_;
   private Hashtable spr_u2018_;
   private Hashtable spr_u2020_;
   public static final int spr_u2026_ = 0;
   private int spr_u203C_;
   private static final sprscj spr_u201D_ = new sprscj();
   private CertificateFactory spr_u2031_;

   @Override
   public Enumeration engineAliases() {
      Hashtable hashtable = new Hashtable();
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = this.spr_u2579__uFEFF__u2014_.spr_u233C__u2013_/* $VF was: spr⌼– */();

      while (enumeration1.hasMoreElements()) {
         enumeration1 = enumeration;
         hashtable.put(enumeration.nextElement(), sprkyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("(%94"));
      }

      enumeration = this.spr_u2019_.spr_u233C__u2013_/* $VF was: spr⌼– */();

      while (enumeration.hasMoreElements()) {
         String s = (String)enumeration.nextElement();
         if (hashtable.get(s) == null) {
            hashtable.put(s, "key");
         }
      }

      return hashtable.keys();
   }

   @Override
   public void engineSetKeyEntry(String s, Key key, char[] achar, Certificate[] acertificate) throws KeyStoreException {
      if (!(key instanceof PrivateKey)) {
         throw new KeyStoreException(
            sprhfd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "8g+\u007fY\u001eHH\u0007I\u001b\f\u0006C\u001c\f\u001bY\u0018\\\u0007^\u001c\f\u0006C\u0006\u00018^\u0001Z\tX\rg\rU\u001b"
            )
         );
      }

      if (key instanceof PrivateKey && acertificate == null) {
         throw new KeyStoreException(sprkyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("%/k#.2?)-)(!?%k##!\".k&$2k09)=!?%k+.9"));
      }

      if (this.spr_u2019_.spr_u251A_/* $VF was: spr┚ */(s) != null) {
         this.engineDeleteEntry(s);
      }

      this.spr_u2019_.spr_u2530__u2031_/* $VF was: spr┰‱ */(s, key);
      if (acertificate != null) {
         int j = 0;
         this.spr_u2579__uFEFF__u2014_.spr_u2530__u2031_/* $VF was: spr┰‱ */(s, acertificate[0]);

         for (int i = 0; j != acertificate.length; j = i) {
            this.spr_u2018_.put(new sprpej(this, acertificate[i].getPublicKey()), acertificate[i++]);
         }
      }
   }

   @Override
   public void engineDeleteEntry(String s) throws KeyStoreException {
      Certificate certificate;
      if ((certificate = (Certificate)this.spr_u2579__uFEFF__u2014_.spr_u252A__u00A9_/* $VF was: spr┪© */(s)) != null) {
         this.spr_u2018_.remove(new sprpej(this, certificate.getPublicKey()));
      }

      String s1;
      Certificate certificate1;
      if ((Key)this.spr_u2019_.spr_u252A__u00A9_/* $VF was: spr┪© */(s) != null
         && (s1 = (String)this.spr_u322F__u20E0_.spr_u252A__u00A9_/* $VF was: spr┪© */(s)) != null
         && (certificate1 = (Certificate)this.spr_u2020_.remove(s1)) != null) {
         this.spr_u2018_.remove(new sprpej(this, certificate1.getPublicKey()));
      }
   }

   @Override
   public void engineStore(java.security.KeyStore.LoadStoreParameter arg0) throws java.io.IOException, java.security.NoSuchAlgorithmException, java.security.cert.CertificateException {
      if (!(arg0 != null)) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(("\u000b\u0018M\u001aM\u0005\u000bHM\u001aKHO\tB\u0006C\u001c\f\nIHB\u001d@\u0004"))))));
         throw recoveredValue3;
      }
      boolean recoveredValue4 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprolj);
      if ((recoveredValue4 ? 1 : 0) != 0) {
         boolean recoveredValue5 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprolj);
         if ((recoveredValue5 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprolj recoveredValue12 = new com.spire.presentation.packages.sprolj((java.io.OutputStream)((((com.spire.presentation.packages.sprswh)(((com.spire.presentation.packages.sprswh)((java.lang.Object)(arg0))))).spr_u233C_())), (java.security.KeyStore.ProtectionParameter)((((java.security.KeyStore.LoadStoreParameter)(arg0)).getProtectionParameter())), (boolean)((((com.spire.presentation.packages.sprswh)(((com.spire.presentation.packages.sprswh)((java.lang.Object)(arg0))))).spr_u2447__u2031_())));
            com.spire.presentation.packages.sprolj recoveredValue13 = recoveredValue12;
            java.security.KeyStore.ProtectionParameter recoveredValue14 = ((java.security.KeyStore.LoadStoreParameter)(arg0)).getProtectionParameter();
            java.security.KeyStore.ProtectionParameter recoveredValue15 = recoveredValue14;
            if (recoveredValue14 != null) {
               boolean recoveredValue16 = ((java.lang.Object)(recoveredValue15) instanceof java.security.KeyStore.PasswordProtection);
               if ((recoveredValue16 ? 1 : 0) == 0) {
                  java.lang.IllegalArgumentException recoveredValue27 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(("b\u0007\f\u001bY\u0018\\\u0007^\u001c\f\u000eC\u001a\f\u0018^\u0007X\rO\u001cE\u0007BH\\\t^\tA\rX\r^HC\u000e\f\u001cU\u0018IH"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(recoveredValue15)).getClass()))).getName())))))).toString())));
                  throw recoveredValue27;
               } else {
                  java.security.KeyStore.PasswordProtection recoveredValue28 = (java.security.KeyStore.PasswordProtection)((java.lang.Object)(recoveredValue15));
                  char[] recoveredValue29 = ((java.security.KeyStore.PasswordProtection)(recoveredValue28)).getPassword();
                  char[] recoveredValue30 = recoveredValue29;
                  java.io.OutputStream recoveredValue31 = ((com.spire.presentation.packages.sprolj)(recoveredValue13)).spr_u233C_();
                  boolean recoveredValue32 = ((com.spire.presentation.packages.sprolj)(recoveredValue13)).spr_u2534__u2031_();
                  this.spr_u2021__u2022_((java.io.OutputStream)(recoveredValue31), (char[])(recoveredValue30), (boolean)(recoveredValue32));
                  return;
               }
            } else {
               java.lang.Object recoveredValue33 = null;
               java.io.OutputStream recoveredValue34 = ((com.spire.presentation.packages.sprolj)(recoveredValue13)).spr_u233C_();
               boolean recoveredValue35 = ((com.spire.presentation.packages.sprolj)(recoveredValue13)).spr_u2534__u2031_();
               this.spr_u2021__u2022_((java.io.OutputStream)(recoveredValue34), (char[])((char[])(recoveredValue33)), (boolean)(recoveredValue35));
               return;
            }
         } else {
            com.spire.presentation.packages.sprolj recoveredValue36 = (com.spire.presentation.packages.sprolj)((java.lang.Object)(arg0));
            com.spire.presentation.packages.sprolj recoveredValue37 = recoveredValue36;
            java.security.KeyStore.ProtectionParameter recoveredValue38 = ((java.security.KeyStore.LoadStoreParameter)(arg0)).getProtectionParameter();
            java.security.KeyStore.ProtectionParameter recoveredValue39 = recoveredValue38;
            if (recoveredValue38 != null) {
               boolean recoveredValue40 = ((java.lang.Object)(recoveredValue39) instanceof java.security.KeyStore.PasswordProtection);
               if ((recoveredValue40 ? 1 : 0) == 0) {
                  java.lang.IllegalArgumentException recoveredValue51 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(("b\u0007\f\u001bY\u0018\\\u0007^\u001c\f\u000eC\u001a\f\u0018^\u0007X\rO\u001cE\u0007BH\\\t^\tA\rX\r^HC\u000e\f\u001cU\u0018IH"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(recoveredValue39)).getClass()))).getName())))))).toString())));
                  throw recoveredValue51;
               } else {
                  java.security.KeyStore.PasswordProtection recoveredValue52 = (java.security.KeyStore.PasswordProtection)((java.lang.Object)(recoveredValue39));
                  char[] recoveredValue53 = ((java.security.KeyStore.PasswordProtection)(recoveredValue52)).getPassword();
                  char[] recoveredValue54 = recoveredValue53;
                  java.io.OutputStream recoveredValue55 = ((com.spire.presentation.packages.sprolj)(recoveredValue37)).spr_u233C_();
                  boolean recoveredValue56 = ((com.spire.presentation.packages.sprolj)(recoveredValue37)).spr_u2534__u2031_();
                  this.spr_u2021__u2022_((java.io.OutputStream)(recoveredValue55), (char[])(recoveredValue54), (boolean)(recoveredValue56));
                  return;
               }
            } else {
               java.lang.Object recoveredValue57 = null;
               java.io.OutputStream recoveredValue58 = ((com.spire.presentation.packages.sprolj)(recoveredValue37)).spr_u233C_();
               boolean recoveredValue59 = ((com.spire.presentation.packages.sprolj)(recoveredValue37)).spr_u2534__u2031_();
               this.spr_u2021__u2022_((java.io.OutputStream)(recoveredValue58), (char[])((char[])(recoveredValue57)), (boolean)(recoveredValue59));
               return;
            }
         }
      } else {
         boolean recoveredValue60 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprswh);
         if (!((recoveredValue60 ? 1 : 0) != 0)) {
            java.lang.IllegalArgumentException recoveredValue71 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprkyz.spr_u2156__u201C_((java.lang.String)(("\u000e$`85;0$2?`-/9`l0*2*-l`$&k420.`"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).toString())));
            throw recoveredValue71;
         }
         boolean recoveredValue72 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprolj);
         if ((recoveredValue72 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprolj recoveredValue79 = new com.spire.presentation.packages.sprolj((java.io.OutputStream)((((com.spire.presentation.packages.sprswh)(((com.spire.presentation.packages.sprswh)((java.lang.Object)(arg0))))).spr_u233C_())), (java.security.KeyStore.ProtectionParameter)((((java.security.KeyStore.LoadStoreParameter)(arg0)).getProtectionParameter())), (boolean)((((com.spire.presentation.packages.sprswh)(((com.spire.presentation.packages.sprswh)((java.lang.Object)(arg0))))).spr_u2447__u2031_())));
            com.spire.presentation.packages.sprolj recoveredValue80 = recoveredValue79;
            java.security.KeyStore.ProtectionParameter recoveredValue81 = ((java.security.KeyStore.LoadStoreParameter)(arg0)).getProtectionParameter();
            java.security.KeyStore.ProtectionParameter recoveredValue82 = recoveredValue81;
            if (recoveredValue81 != null) {
               boolean recoveredValue83 = ((java.lang.Object)(recoveredValue82) instanceof java.security.KeyStore.PasswordProtection);
               if ((recoveredValue83 ? 1 : 0) == 0) {
                  java.lang.IllegalArgumentException recoveredValue94 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(("b\u0007\f\u001bY\u0018\\\u0007^\u001c\f\u000eC\u001a\f\u0018^\u0007X\rO\u001cE\u0007BH\\\t^\tA\rX\r^HC\u000e\f\u001cU\u0018IH"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(recoveredValue82)).getClass()))).getName())))))).toString())));
                  throw recoveredValue94;
               } else {
                  java.security.KeyStore.PasswordProtection recoveredValue95 = (java.security.KeyStore.PasswordProtection)((java.lang.Object)(recoveredValue82));
                  char[] recoveredValue96 = ((java.security.KeyStore.PasswordProtection)(recoveredValue95)).getPassword();
                  char[] recoveredValue97 = recoveredValue96;
                  java.io.OutputStream recoveredValue98 = ((com.spire.presentation.packages.sprolj)(recoveredValue80)).spr_u233C_();
                  boolean recoveredValue99 = ((com.spire.presentation.packages.sprolj)(recoveredValue80)).spr_u2534__u2031_();
                  this.spr_u2021__u2022_((java.io.OutputStream)(recoveredValue98), (char[])(recoveredValue97), (boolean)(recoveredValue99));
                  return;
               }
            } else {
               java.lang.Object recoveredValue100 = null;
               java.io.OutputStream recoveredValue101 = ((com.spire.presentation.packages.sprolj)(recoveredValue80)).spr_u233C_();
               boolean recoveredValue102 = ((com.spire.presentation.packages.sprolj)(recoveredValue80)).spr_u2534__u2031_();
               this.spr_u2021__u2022_((java.io.OutputStream)(recoveredValue101), (char[])((char[])(recoveredValue100)), (boolean)(recoveredValue102));
               return;
            }
         } else {
            com.spire.presentation.packages.sprolj recoveredValue103 = (com.spire.presentation.packages.sprolj)((java.lang.Object)(arg0));
            com.spire.presentation.packages.sprolj recoveredValue104 = recoveredValue103;
            java.security.KeyStore.ProtectionParameter recoveredValue105 = ((java.security.KeyStore.LoadStoreParameter)(arg0)).getProtectionParameter();
            java.security.KeyStore.ProtectionParameter recoveredValue106 = recoveredValue105;
            if (recoveredValue105 != null) {
               boolean recoveredValue107 = ((java.lang.Object)(recoveredValue106) instanceof java.security.KeyStore.PasswordProtection);
               if ((recoveredValue107 ? 1 : 0) == 0) {
                  java.lang.IllegalArgumentException recoveredValue118 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(("b\u0007\f\u001bY\u0018\\\u0007^\u001c\f\u000eC\u001a\f\u0018^\u0007X\rO\u001cE\u0007BH\\\t^\tA\rX\r^HC\u000e\f\u001cU\u0018IH"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(recoveredValue106)).getClass()))).getName())))))).toString())));
                  throw recoveredValue118;
               } else {
                  java.security.KeyStore.PasswordProtection recoveredValue119 = (java.security.KeyStore.PasswordProtection)((java.lang.Object)(recoveredValue106));
                  char[] recoveredValue120 = ((java.security.KeyStore.PasswordProtection)(recoveredValue119)).getPassword();
                  char[] recoveredValue121 = recoveredValue120;
                  java.io.OutputStream recoveredValue122 = ((com.spire.presentation.packages.sprolj)(recoveredValue104)).spr_u233C_();
                  boolean recoveredValue123 = ((com.spire.presentation.packages.sprolj)(recoveredValue104)).spr_u2534__u2031_();
                  this.spr_u2021__u2022_((java.io.OutputStream)(recoveredValue122), (char[])(recoveredValue121), (boolean)(recoveredValue123));
                  return;
               }
            } else {
               java.lang.Object recoveredValue124 = null;
               java.io.OutputStream recoveredValue125 = ((com.spire.presentation.packages.sprolj)(recoveredValue104)).spr_u233C_();
               boolean recoveredValue126 = ((com.spire.presentation.packages.sprolj)(recoveredValue104)).spr_u2534__u2031_();
               this.spr_u2021__u2022_((java.io.OutputStream)(recoveredValue125), (char[])((char[])(recoveredValue124)), (boolean)(recoveredValue126));
               return;
            }
         }
      }
   }

   @Override
   public String engineGetCertificateAlias(Certificate certificate) {
      Enumeration enumeration = this.spr_u2579__uFEFF__u2014_.spr_u2543__u2031_/* $VF was: spr╃‱ */();
      Enumeration enumeration1 = this.spr_u2579__uFEFF__u2014_.spr_u233C__u2013_/* $VF was: spr⌼– */();

      while (enumeration.hasMoreElements()) {
         Certificate certificate1 = (Certificate)enumeration.nextElement();
         String s = (String)enumeration1.nextElement();
         if (certificate1.equals(certificate)) {
            return s;
         }
      }

      enumeration = this.spr_u2020_.elements();
      enumeration1 = this.spr_u2020_.keys();

      while (enumeration.hasMoreElements()) {
         Certificate certificate2 = (Certificate)enumeration.nextElement();
         String s1 = (String)enumeration1.nextElement();
         if (certificate2.equals(certificate)) {
            return s1;
         }
      }

      return null;
   }

   @Override
   public boolean engineIsCertificateEntry(String s) {
      return this.spr_u2579__uFEFF__u2014_.spr_u251A_/* $VF was: spr┚ */(s) != null && this.spr_u2019_.spr_u251A_/* $VF was: spr┚ */(s) == null;
   }

   @Override
   public void spr_u2509__uFEFF__u2014_/* $VF was: spr┉﻿— */(SecureRandom securerandom) {
      this.spr_u201C_ = securerandom;
   }

   @Override
   public Date engineGetCreationDate(String s) {
      if (s == null) {
         throw new NullPointerException(sprkyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("!')*3k}v`%5',"));
      } else {
         return this.spr_u2019_.spr_u251A_/* $VF was: spr┚ */(s) == null && this.spr_u2579__uFEFF__u2014_.spr_u251A_/* $VF was: spr┚ */(s) == null ? null : new Date();
      }
   }

   public byte[] spr_u257A__u233C_/* $VF was: spr╺⌼ */(String s, Key key, sprqrm sprqrm, char[] achar) throws IOException {
      PBEKeySpec pbekeyspec = new PBEKeySpec(achar);

      try {
         SecretKeyFactory secretkeyfactory = this.spr_u258F_.spr_u25CD__uFEFF__u2014_/* $VF was: spr◍﻿— */(s);
         PBEParameterSpec pbeparameterspec = new PBEParameterSpec(sprqrm.spr_u252A_/* $VF was: spr┪ */(), sprqrm.spr_u2243__u21C6_/* $VF was: spr≃⇆ */().intValue());
         Cipher cipher = this.spr_u258F_.spr_u2121_/* $VF was: spr℡ */(s);
         cipher.init(3, secretkeyfactory.generateSecret(pbekeyspec), pbeparameterspec);
         return cipher.wrap(key);
      } catch (Exception exception) {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprhfd.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u0010O\r\\\u001cE\u0007BHI\u0006O\u001aU\u0018X\u0001B\u000f\f\fM\u001cMH\u0001H"))
               .append(exception.toString())
               .toString()
         );
      }
   }

   @Override
   public void engineSetCertificateEntry(String s, Certificate certificate) throws KeyStoreException {
      if (this.spr_u2019_.spr_u251A_/* $VF was: spr┚ */(s) != null) {
         throw new KeyStoreException(
            new StringBuilder().insert(0, sprkyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014#%9%k)8`*` %2`..?22`<)?(k4#%k.*-.`")).append(s).append(".").toString()
         );
      }

      this.spr_u2579__uFEFF__u2014_.spr_u2530__u2031_/* $VF was: spr┰‱ */(s, certificate);
      this.spr_u2018_.put(new sprpej(this, certificate.getPublicKey()), certificate);
   }

   @Override
   public void engineSetKeyEntry(String s, byte[] abyte, Certificate[] acertificate) throws KeyStoreException {
      throw new RuntimeException(sprhfd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\\\r^\tX\u0001C\u0006\f\u0006C\u001c\f\u001bY\u0018\\\u0007^\u001cI\f"));
   }

   public PrivateKey spr_u201D__u233E_/* $VF was: spr”⌾ */(sprddm sprddm, byte[] abyte, char[] achar, boolean i) throws IOException {
      sprlem sprlem = sprddm.spr_u250F_/* $VF was: spr┏ */();

      try {
         if (sprlem.spr_u251D__u2500_/* $VF was: spr┝─ */(sprdl.spr_u2530__uFEFF__u2014_)) {
            sprqrm sprqrm = com.spire.presentation.packages.sprqrm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprddm.spr_u25D1_/* $VF was: spr◑ */());
            PBEParameterSpec pbeparameterspec = new PBEParameterSpec(
               sprqrm.spr_u252A_/* $VF was: spr┪ */(), this.spr_u2505__u233E_/* $VF was: spr┅⌾ */(sprqrm.spr_u2243__u21C6_/* $VF was: spr≃⇆ */())
            );
            Cipher cipher = this.spr_u258F_.spr_u2121_/* $VF was: spr℡ */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
            spruck spruck = new spruck(achar, (boolean)i);
            cipher.init(4, spruck, pbeparameterspec);
            return (PrivateKey)cipher.unwrap(abyte, "", 2);
         }

         if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u00B6_)) {
            return (PrivateKey)this.spr_u2534__u233E_/* $VF was: spr┴⌾ */(4, achar, sprddm).unwrap(abyte, "", 2);
         }
      } catch (Exception exception) {
         throw new IOException(
            new StringBuilder().insert(0, sprkyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("%3#.0?)$.k5%79!;0\".,`;2\"6*4.` %2`f`")).append(exception.toString()).toString()
         );
      }

      throw new IOException(
         new StringBuilder()
            .insert(
               0,
               sprhfd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\rT\u000bI\u0018X\u0001C\u0006\f\u001dB\u001f^\t\\\u0018E\u0006KH\\\u001aE\u001eM\u001cIHG\rUH\u0001HO\tB\u0006C\u001c\f\u001aI\u000bC\u000fB\u0001_\r\u0016H"
               )
            )
            .append(sprlem)
            .toString()
      );
   }

   @Override
   public boolean engineIsKeyEntry(String s) {
      return this.spr_u2019_.spr_u251A_/* $VF was: spr┚ */(s) != null;
   }

   @Override
   public boolean engineProbe(InputStream inputstream) throws IOException {
      return false;
   }

   public byte[] spr_u252B__u233E_/* $VF was: spr┫⌾ */(boolean i, sprddm sprddm, char[] achar, boolean j, byte[] abyte) throws IOException {
      sprlem sprlem = sprddm.spr_u250F_/* $VF was: spr┏ */();
      int k = i ? 1 : 2;
      if (sprlem.spr_u251D__u2500_/* $VF was: spr┝─ */(sprdl.spr_u2530__uFEFF__u2014_)) {
         sprqrm sprqrm = com.spire.presentation.packages.sprqrm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprddm.spr_u25D1_/* $VF was: spr◑ */());

         try {
            PBEParameterSpec pbeparameterspec = new PBEParameterSpec(sprqrm.spr_u252A_/* $VF was: spr┪ */(), sprqrm.spr_u2243__u21C6_/* $VF was: spr≃⇆ */().intValue());
            spruck spruck = new spruck(achar, (boolean)j);
            Cipher cipher = this.spr_u258F_.spr_u2121_/* $VF was: spr℡ */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
            cipher.init(k, spruck, pbeparameterspec);
            return cipher.doFinal(abyte);
         } catch (Exception exception) {
            throw new IOException(
               new StringBuilder().insert(0, sprkyz.spr_u2156__u201C_/* $VF was: spr⅖“ */(".8(%;4\"/%`/%(220?)%'k$*4*`f`")).append(exception.toString()).toString()
            );
         }
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprdl.spr_u00B6_)) {
         try {
            return this.spr_u2534__u233E_/* $VF was: spr┴⌾ */(k, achar, sprddm).doFinal(abyte);
         } catch (Exception exception1) {
            throw new IOException(
               new StringBuilder()
                  .insert(0, sprhfd.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u0010O\r\\\u001cE\u0007BHH\rO\u001aU\u0018X\u0001B\u000f\f\fM\u001cMH\u0001H"))
                  .append(exception1.toString())
                  .toString()
            );
         }
      } else {
         throw new IOException(new StringBuilder().insert(0, sprkyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("5%+%/<.k\u0010\t\u0005k!''$2\"4#-q`")).append(sprlem).toString());
      }
   }

   @Override
   public void engineLoad(java.io.InputStream arg0, char[] arg1) throws java.io.IOException {
      if (!(arg0 != null)) {
         return;
      }
      java.io.BufferedInputStream recoveredValue1 = new java.io.BufferedInputStream((java.io.InputStream)(arg0));
      java.io.BufferedInputStream recoveredValue2 = recoveredValue1;
      ((java.io.BufferedInputStream)(recoveredValue1)).mark((int)(10));
      int recoveredValue3 = ((java.io.BufferedInputStream)(recoveredValue1)).read();
      int recoveredValue4 = recoveredValue3;
      if (!(recoveredValue3 >= 0)) {
         java.io.EOFException recoveredValue8 = new java.io.EOFException((java.lang.String)((com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(("B\u0007\f\fM\u001cMHE\u0006\f\u0003I\u0011_\u001cC\u001aIH_\u001c^\rM\u0005"))))));
         throw recoveredValue8;
      }
      if (!(recoveredValue4 == 48)) {
         java.io.IOException recoveredValue12 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprkyz.spr_u2156__u201C_((java.lang.String)(("849%*-k$$%8`%/?`9%;2.3..?`*`\u001b\u000b\b\u0013zrk+.9k3?/9%"))))));
         throw recoveredValue12;
      }
      ((java.io.BufferedInputStream)(recoveredValue2)).reset();
      com.spire.presentation.packages.sprrzm recoveredValue14 = new com.spire.presentation.packages.sprrzm((java.io.InputStream)(recoveredValue2));
      com.spire.presentation.packages.sprrzm recoveredValue15 = recoveredValue14;
      com.spire.presentation.packages.sprysm recoveredValue25;
      tryExitrecoveredValue16: {
try {
         com.spire.presentation.packages.sprxgf recoveredValue17 = ((com.spire.presentation.packages.sprrzm)(recoveredValue15)).spr_u2500__uFEFF__u2014_();
         com.spire.presentation.packages.sprysm recoveredValue18 = com.spire.presentation.packages.sprysm.spr_u2531__u201C_((java.lang.Object)(recoveredValue17));
         com.spire.presentation.packages.sprysm recoveredValue19 = recoveredValue18;
         recoveredValue25 = (com.spire.presentation.packages.sprysm)(recoveredValue19);
         break tryExitrecoveredValue16;
      } catch (java.lang.Exception recoveredValue21) {
         java.io.IOException recoveredValue24 = new java.io.IOException((java.lang.String)((((java.lang.Exception)(recoveredValue21)).getMessage())));
         throw recoveredValue24;
      }
      }
      com.spire.presentation.packages.spruom recoveredValue26 = ((com.spire.presentation.packages.sprysm)(recoveredValue25)).spr_u250B__u21C7_();
      com.spire.presentation.packages.spruom recoveredValue27 = recoveredValue26;
      java.util.Vector recoveredValue29 = new java.util.Vector();
      java.util.Vector recoveredValue30 = recoveredValue29;
      int recoveredValue31 = 0;
      int recoveredValue32 = 0;
      com.spire.presentation.packages.sprcpm recoveredValue33 = ((com.spire.presentation.packages.sprysm)(recoveredValue25)).spr_u25A0__u21C7_();
      int recoveredValue109;
      joinrecoveredValue34: {
if (recoveredValue33 == null) {
         if (arg1 == null) {
            recoveredValue109 = (int)(recoveredValue32);
            break joinrecoveredValue34;
         } else {
            int recoveredValue36 = arg1.length;
            if (recoveredValue36 == 0) {
               recoveredValue109 = (int)(recoveredValue32);
               break joinrecoveredValue34;
            } else {
               java.lang.String recoveredValue38 = "\u000bC\u0005\u0002\u001b\\\u0001^\r\u0002\u0018_\u0005C\fI\u0004\u0002\u001bI\u000bY\u001aE\u001cUF\\\u0003O\u001b\u001dZ\u0002\u0001K\u0006C\u001aI7Y\u001bI\u0004I\u001b_7\\\t_\u001b[\f";
               java.lang.String recoveredValue39 = com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(recoveredValue38));
               boolean recoveredValue40 = com.spire.presentation.packages.sprjcf.spr_u2042__u222D_((java.lang.String)(recoveredValue39));
               if (!((recoveredValue40 ? 1 : 0) != 0)) {
                  java.io.IOException recoveredValue44 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprkyz.spr_u2156__u201C_((java.lang.String)((";!83</9$k3>0;,\"%/`-/9` %23?/9%k4#!?`//.3k.$4k2.1>)9%k/%%"))))));
                  throw recoveredValue44;
               }
               recoveredValue109 = (int)(recoveredValue32);
               break joinrecoveredValue34;
            }
         }
      } else {
         if (!(arg1 != null)) {
            java.lang.NullPointerException recoveredValue49 = new java.lang.NullPointerException((java.lang.String)((com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(("B\u0007\f\u0018M\u001b_\u001fC\u001aHH_\u001d\\\u0018@\u0001I\f\f\u001fD\rBHC\u0006IHI\u0010\\\rO\u001cI\f"))))));
            throw recoveredValue49;
         }
         com.spire.presentation.packages.sprcpm recoveredValue50 = ((com.spire.presentation.packages.sprysm)(recoveredValue25)).spr_u25A0__u21C7_();
         com.spire.presentation.packages.sprcpm recoveredValue51 = recoveredValue50;
         com.spire.presentation.packages.sprdim recoveredValue52 = ((com.spire.presentation.packages.sprcpm)(recoveredValue50)).spr_u2444_();
         com.spire.presentation.packages.sprdim recoveredValue53 = recoveredValue52;
         com.spire.presentation.packages.sprddm recoveredValue54 = ((com.spire.presentation.packages.sprdim)(recoveredValue53)).spr_u203B__u21AE_();
         ((com.spire.presentation.packages.spreej)(this)).spr_u25D1_ = recoveredValue54;
         byte[] recoveredValue55 = ((com.spire.presentation.packages.sprcpm)(recoveredValue50)).spr_u2501__u2031_();
         byte[] recoveredValue56 = recoveredValue55;
         java.math.BigInteger recoveredValue57 = ((com.spire.presentation.packages.sprcpm)(recoveredValue51)).spr_u25A7__u2030_();
         int recoveredValue58 = this.spr_u2505__u233E_((java.math.BigInteger)(recoveredValue57));
         ((com.spire.presentation.packages.spreej)(this)).spr_u2507__uFEFF__u2014_ = recoveredValue58;
         int recoveredValue59 = recoveredValue55.length;
         ((com.spire.presentation.packages.spreej)(this)).spr_u203C_ = recoveredValue59;
         com.spire.presentation.packages.sprco recoveredValue60 = ((com.spire.presentation.packages.spruom)(recoveredValue27)).spr_uFE34__uFEFF__u2014_();
         com.spire.presentation.packages.sproug recoveredValue61 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue60));
         byte[] recoveredValue62 = ((com.spire.presentation.packages.sproug)(recoveredValue61)).spr_u222D__u21C6_();
         byte[] recoveredValue63 = recoveredValue62;
         int recoveredValue104;
         byte[] recoveredValue105;
         byte[] recoveredValue106;
         tryExitrecoveredValue64: {
   tryExitrecoveredValue65: {
   try {
            com.spire.presentation.packages.sprddm recoveredValue66 = ((com.spire.presentation.packages.spreej)(this)).spr_u25D1_;
            com.spire.presentation.packages.sprlem recoveredValue67 = ((com.spire.presentation.packages.sprddm)(recoveredValue66)).spr_u250F_();
            int recoveredValue68 = ((com.spire.presentation.packages.spreej)(this)).spr_u2507__uFEFF__u2014_;
            byte[] recoveredValue69 = this.spr_u250B__u233E_((com.spire.presentation.packages.sprlem)(recoveredValue67), (byte[])(recoveredValue56), (int)(recoveredValue68), (char[])(arg1), (boolean)(((0 & 1) != 0)), (byte[])(recoveredValue63));
            byte[] recoveredValue70 = recoveredValue69;
            byte[] recoveredValue71 = ((com.spire.presentation.packages.sprdim)(recoveredValue53)).spr_u2525_();
            byte[] recoveredValue72 = recoveredValue71;
            boolean recoveredValue73 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue70), (byte[])(recoveredValue72));
            if ((recoveredValue73 ? 1 : 0) != 0) {
               
               break tryExitrecoveredValue65;
            } else {
               int recoveredValue75 = arg1.length;
               if (!(recoveredValue75 <= 0)) {
                  java.io.IOException recoveredValue79 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprkyz.spr_u2156__u201C_((java.lang.String)(("\u001b\u000b\b\u0013zrk+.9k3?/9%k-*#k)%6*,\"$kmk79/%'k0*387$2/`$2k#$295;4.$k&\",.n"))))));
                  throw recoveredValue79;
               }
               com.spire.presentation.packages.sprddm recoveredValue80 = ((com.spire.presentation.packages.spreej)(this)).spr_u25D1_;
               com.spire.presentation.packages.sprlem recoveredValue81 = ((com.spire.presentation.packages.sprddm)(recoveredValue80)).spr_u250F_();
               int recoveredValue82 = ((com.spire.presentation.packages.spreej)(this)).spr_u2507__uFEFF__u2014_;
               byte[] recoveredValue83 = this.spr_u250B__u233E_((com.spire.presentation.packages.sprlem)(recoveredValue81), (byte[])(recoveredValue56), (int)(recoveredValue82), (char[])(arg1), (boolean)(((1 & 1) != 0)), (byte[])(recoveredValue63));
               byte[] recoveredValue84 = recoveredValue83;
               boolean recoveredValue85 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue83), (byte[])(recoveredValue72));
               if (!((recoveredValue85 ? 1 : 0) != 0)) {
                  java.io.IOException recoveredValue89 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(("|#o;\u001dZ\f\u0003I\u0011\f\u001bX\u0007^\r\f\u0005M\u000b\f\u0001B\u001eM\u0004E\f\fE\f\u001f^\u0007B\u000f\f\u0018M\u001b_\u001fC\u001aHHC\u001a\f\u000bC\u001a^\u001d\\\u001cI\f\f\u000eE\u0004IF"))))));
                  throw recoveredValue89;
               }
               int recoveredValue90 = 1;
               recoveredValue104 = (int)(recoveredValue90);
   recoveredValue105 = (byte[])(recoveredValue84);
   recoveredValue106 = (byte[])(recoveredValue72);
               break tryExitrecoveredValue64;
            }
         } catch (java.io.IOException recoveredValue92) {
            throw recoveredValue92;
         } catch (java.lang.Exception recoveredValue93) {
            java.io.IOException recoveredValue103 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprkyz.spr_u2156__u201C_((java.lang.String)((".29/9`(/%3?2>#?)%'k\r\n\u0003q`"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue93)).toString())))))).toString())));
            throw recoveredValue103;
         }
         }
         recoveredValue109 = (int)(recoveredValue32);
         break joinrecoveredValue34;
   
         }
         recoveredValue109 = (int)(recoveredValue104);
         break joinrecoveredValue34;
      }
      }
      com.spire.presentation.packages.sprzej recoveredValue111 = new com.spire.presentation.packages.sprzej((com.spire.presentation.packages.sprgcj)(null));
      ((com.spire.presentation.packages.spreej)(this)).spr_u2019_ = recoveredValue111;
      com.spire.presentation.packages.sprzej recoveredValue113 = new com.spire.presentation.packages.sprzej((com.spire.presentation.packages.sprgcj)(null));
      ((com.spire.presentation.packages.spreej)(this)).spr_u322F__u20E0_ = recoveredValue113;
      com.spire.presentation.packages.sprlem recoveredValue114 = ((com.spire.presentation.packages.spruom)(recoveredValue27)).spr_u322C__u20DD__uFEFF__u2014_();
      com.spire.presentation.packages.sprlem recoveredValue115 = com.spire.presentation.packages.sprdl.spr_u224C_;
      boolean recoveredValue116 = ((com.spire.presentation.packages.sprlem)(recoveredValue114)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue115));
      if ((recoveredValue116 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprzej recoveredValue118 = new com.spire.presentation.packages.sprzej((com.spire.presentation.packages.sprgcj)(null));
         ((com.spire.presentation.packages.spreej)(this)).spr_u2579__uFEFF__u2014_ = recoveredValue118;
         java.util.Hashtable recoveredValue120 = new java.util.Hashtable();
         ((com.spire.presentation.packages.spreej)(this)).spr_u2018_ = recoveredValue120;
         java.util.Hashtable recoveredValue122 = new java.util.Hashtable();
         ((com.spire.presentation.packages.spreej)(this)).spr_u2020_ = recoveredValue122;
         int recoveredValue123 = 0;
         int recoveredValue124 = (int)(recoveredValue123);
         int recoveredValue125 = (int)(0);
         looprecoveredValue126: while (true) {
            int recoveredValue127 = ((java.util.Vector)(recoveredValue30)).size();
            if (recoveredValue125 == recoveredValue127) {
               return;
            } else {
               java.lang.Object recoveredValue128 = ((java.util.Vector)(recoveredValue30)).elementAt((int)(recoveredValue124));
               com.spire.presentation.packages.sprkam recoveredValue129 = (com.spire.presentation.packages.sprkam)((java.lang.Object)(recoveredValue128));
               com.spire.presentation.packages.sprkam recoveredValue130 = recoveredValue129;
               com.spire.presentation.packages.sprco recoveredValue131 = ((com.spire.presentation.packages.sprkam)(recoveredValue129)).spr_u252C__u203B_();
               com.spire.presentation.packages.sprtom recoveredValue132 = com.spire.presentation.packages.sprtom.spr_u2531__u201C_((java.lang.Object)(recoveredValue131));
               com.spire.presentation.packages.sprtom recoveredValue133 = recoveredValue132;
               com.spire.presentation.packages.sprlem recoveredValue134 = ((com.spire.presentation.packages.sprtom)(recoveredValue132)).spr_u2500__u21C6_();
               com.spire.presentation.packages.sprlem recoveredValue135 = com.spire.presentation.packages.sprdl.spr_u2449_;
               boolean recoveredValue136 = ((com.spire.presentation.packages.sprlem)(recoveredValue134)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue135));
               if (!((recoveredValue136 ? 1 : 0) != 0)) {
                  java.lang.RuntimeException recoveredValue146 = new java.lang.RuntimeException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(("y\u0006_\u001d\\\u0018C\u001aX\rHHO\r^\u001cE\u000eE\u000bM\u001cIHX\u0011\\\r\u0016H"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprtom)(recoveredValue133)).spr_u2500__u21C6_())))))).toString())));
                  throw recoveredValue146;
               }
               java.security.cert.Certificate recoveredValue162;
               java.io.ByteArrayInputStream recoveredValue163;
               tryExitrecoveredValue147: {
         try {
                  java.io.ByteArrayInputStream recoveredValue152 = new java.io.ByteArrayInputStream((byte[])((((com.spire.presentation.packages.sproug)(((com.spire.presentation.packages.sproug)((java.lang.Object)((((com.spire.presentation.packages.sprtom)(recoveredValue133)).spr_u2501__u21C7_())))))).spr_u222D__u21C6_())));
                  java.io.ByteArrayInputStream recoveredValue153 = recoveredValue152;
                  java.security.cert.CertificateFactory recoveredValue154 = ((com.spire.presentation.packages.spreej)(this)).spr_u2031_;
                  java.security.cert.Certificate recoveredValue155 = ((java.security.cert.CertificateFactory)(recoveredValue154)).generateCertificate((java.io.InputStream)(recoveredValue153));
                  java.security.cert.Certificate recoveredValue156 = recoveredValue155;
                  recoveredValue162 = (java.security.cert.Certificate)(recoveredValue156);
         recoveredValue163 = (java.io.ByteArrayInputStream)(recoveredValue153);
                  break tryExitrecoveredValue147;
               } catch (java.lang.Exception recoveredValue158) {
                  java.lang.RuntimeException recoveredValue161 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue158)).toString())));
                  throw recoveredValue161;
               }
               }
               java.lang.Object recoveredValue164 = null;
               java.lang.Object recoveredValue165 = null;
               com.spire.presentation.packages.spridn recoveredValue166 = ((com.spire.presentation.packages.sprkam)(recoveredValue130)).spr_u224B__u21C6_();
               if (recoveredValue166 == null) {
                  java.util.Hashtable recoveredValue167 = ((com.spire.presentation.packages.spreej)(this)).spr_u2018_;
                  com.spire.presentation.packages.sprpej recoveredValue170 = new com.spire.presentation.packages.sprpej((com.spire.presentation.packages.spreej)(this), (java.security.PublicKey)((((java.security.cert.Certificate)(recoveredValue162)).getPublicKey())));
                  java.lang.Object recoveredValue171 = ((java.util.Hashtable)(recoveredValue167)).put((java.lang.Object)(recoveredValue170), (java.lang.Object)(recoveredValue162));
                  joinrecoveredValue172: {
            if (recoveredValue31 == 0) {
                     joinrecoveredValue173: {
               if (recoveredValue164 == null) {
                        
                        break joinrecoveredValue173;
                     } else {
                        java.lang.String recoveredValue178 = new java.lang.String((byte[])((com.spire.presentation.packages.sprfqe.spr_u251C__u201D_((byte[])((((com.spire.presentation.packages.sproug)(recoveredValue164)).spr_u222D__u21C6_()))))));
                        java.lang.String recoveredValue179 = recoveredValue178;
                        java.util.Hashtable recoveredValue180 = ((com.spire.presentation.packages.spreej)(this)).spr_u2020_;
                        java.lang.Object recoveredValue181 = ((java.util.Hashtable)(recoveredValue180)).put((java.lang.Object)(recoveredValue179), (java.lang.Object)(recoveredValue162));
                        
                        break joinrecoveredValue173;
                     }
                     }
                     if (recoveredValue165 == null) {
                        
                        break joinrecoveredValue172;
                     } else {
                        com.spire.presentation.packages.sprzej recoveredValue184 = ((com.spire.presentation.packages.spreej)(this)).spr_u2579__uFEFF__u2014_;
                        ((com.spire.presentation.packages.sprzej)(recoveredValue184)).spr_u2530__u2031_((java.lang.String)((java.lang.String)(recoveredValue165)), (java.lang.Object)(recoveredValue162));
                        
                        break joinrecoveredValue172;
                     }
                  } else {
                     java.util.Hashtable recoveredValue186 = ((com.spire.presentation.packages.spreej)(this)).spr_u2020_;
                     boolean recoveredValue187 = ((java.util.Hashtable)(recoveredValue186)).isEmpty();
                     if ((recoveredValue187 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue172;
                     } else {
                        java.lang.String recoveredValue194 = new java.lang.String((byte[])((com.spire.presentation.packages.sprfqe.spr_u251C__u201D_((byte[])((((com.spire.presentation.packages.sprvim)((this.spr_u250F__u2022_((java.security.PublicKey)((((java.security.cert.Certificate)(recoveredValue162)).getPublicKey())))))).spr_u2589__u201C_()))))));
                        java.lang.String recoveredValue195 = recoveredValue194;
                        java.util.Hashtable recoveredValue196 = ((com.spire.presentation.packages.spreej)(this)).spr_u2020_;
                        java.lang.Object recoveredValue197 = ((java.util.Hashtable)(recoveredValue196)).put((java.lang.Object)(recoveredValue195), (java.lang.Object)(recoveredValue162));
                        com.spire.presentation.packages.sprzej recoveredValue198 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                        com.spire.presentation.packages.sprzej recoveredValue199 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                        java.lang.String recoveredValue200 = "Y\u0006A\t^\u0003I\f";
                        java.lang.String recoveredValue201 = com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(recoveredValue200));
                        java.lang.Object recoveredValue202 = ((com.spire.presentation.packages.sprzej)(recoveredValue199)).spr_u252A__u00A9_((java.lang.String)(recoveredValue201));
                        ((com.spire.presentation.packages.sprzej)(recoveredValue198)).spr_u2530__u2031_((java.lang.String)(recoveredValue195), (java.lang.Object)(recoveredValue202));
                        
                        break joinrecoveredValue172;
                     }
                  }
                  }
                  int recoveredValue204 = recoveredValue124 + (1);
                  int recoveredValue205 = (int)(recoveredValue204);
                  int recoveredValue206 = (int)(recoveredValue204);
                  recoveredValue124 = recoveredValue205;
                  recoveredValue125 = recoveredValue206;
                  continue looprecoveredValue126;
               } else {
                  com.spire.presentation.packages.spridn recoveredValue207 = ((com.spire.presentation.packages.sprkam)(recoveredValue130)).spr_u224B__u21C6_();
                  java.util.Enumeration recoveredValue208 = ((com.spire.presentation.packages.spridn)(recoveredValue207)).spr_u2532__u222B_();
                  java.util.Enumeration recoveredValue209 = recoveredValue208;
                  com.spire.presentation.packages.sproug recoveredValue210 = (com.spire.presentation.packages.sproug)((com.spire.presentation.packages.sproug)(recoveredValue164));
                  java.lang.String recoveredValue211 = (java.lang.String)((java.lang.String)(recoveredValue165));
                  looprecoveredValue212: while (true) {
                     java.util.Enumeration recoveredValue213 = (java.util.Enumeration)(recoveredValue209);
                     looprecoveredValue214: while (true) {
                        boolean recoveredValue215 = ((java.util.Enumeration)(recoveredValue213)).hasMoreElements();
                        if ((recoveredValue215 ? 1 : 0) == 0) {
                           java.util.Hashtable recoveredValue216 = ((com.spire.presentation.packages.spreej)(this)).spr_u2018_;
                           com.spire.presentation.packages.sprpej recoveredValue219 = new com.spire.presentation.packages.sprpej((com.spire.presentation.packages.spreej)(this), (java.security.PublicKey)((((java.security.cert.Certificate)(recoveredValue162)).getPublicKey())));
                           java.lang.Object recoveredValue220 = ((java.util.Hashtable)(recoveredValue216)).put((java.lang.Object)(recoveredValue219), (java.lang.Object)(recoveredValue162));
                           joinrecoveredValue221: {
                     if (recoveredValue31 == 0) {
                              joinrecoveredValue222: {
                        if (recoveredValue210 == null) {
                                 
                                 break joinrecoveredValue222;
                              } else {
                                 java.lang.String recoveredValue227 = new java.lang.String((byte[])((com.spire.presentation.packages.sprfqe.spr_u251C__u201D_((byte[])((((com.spire.presentation.packages.sproug)(recoveredValue210)).spr_u222D__u21C6_()))))));
                                 java.lang.String recoveredValue228 = recoveredValue227;
                                 java.util.Hashtable recoveredValue229 = ((com.spire.presentation.packages.spreej)(this)).spr_u2020_;
                                 java.lang.Object recoveredValue230 = ((java.util.Hashtable)(recoveredValue229)).put((java.lang.Object)(recoveredValue228), (java.lang.Object)(recoveredValue162));
                                 
                                 break joinrecoveredValue222;
                              }
                              }
                              if (recoveredValue211 == null) {
                                 
                                 break joinrecoveredValue221;
                              } else {
                                 com.spire.presentation.packages.sprzej recoveredValue233 = ((com.spire.presentation.packages.spreej)(this)).spr_u2579__uFEFF__u2014_;
                                 ((com.spire.presentation.packages.sprzej)(recoveredValue233)).spr_u2530__u2031_((java.lang.String)(recoveredValue211), (java.lang.Object)(recoveredValue162));
                                 
                                 break joinrecoveredValue221;
                              }
                           } else {
                              java.util.Hashtable recoveredValue235 = ((com.spire.presentation.packages.spreej)(this)).spr_u2020_;
                              boolean recoveredValue236 = ((java.util.Hashtable)(recoveredValue235)).isEmpty();
                              if ((recoveredValue236 ? 1 : 0) == 0) {
                                 
                                 break joinrecoveredValue221;
                              } else {
                                 java.lang.String recoveredValue243 = new java.lang.String((byte[])((com.spire.presentation.packages.sprfqe.spr_u251C__u201D_((byte[])((((com.spire.presentation.packages.sprvim)((this.spr_u250F__u2022_((java.security.PublicKey)((((java.security.cert.Certificate)(recoveredValue162)).getPublicKey())))))).spr_u2589__u201C_()))))));
                                 java.lang.String recoveredValue244 = recoveredValue243;
                                 java.util.Hashtable recoveredValue245 = ((com.spire.presentation.packages.spreej)(this)).spr_u2020_;
                                 java.lang.Object recoveredValue246 = ((java.util.Hashtable)(recoveredValue245)).put((java.lang.Object)(recoveredValue244), (java.lang.Object)(recoveredValue162));
                                 com.spire.presentation.packages.sprzej recoveredValue247 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                                 com.spire.presentation.packages.sprzej recoveredValue248 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                                 java.lang.String recoveredValue249 = "Y\u0006A\t^\u0003I\f";
                                 java.lang.String recoveredValue250 = com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(recoveredValue249));
                                 java.lang.Object recoveredValue251 = ((com.spire.presentation.packages.sprzej)(recoveredValue248)).spr_u252A__u00A9_((java.lang.String)(recoveredValue250));
                                 ((com.spire.presentation.packages.sprzej)(recoveredValue247)).spr_u2530__u2031_((java.lang.String)(recoveredValue244), (java.lang.Object)(recoveredValue251));
                                 
                                 break joinrecoveredValue221;
                              }
                           }
                           }
                           int recoveredValue253 = recoveredValue124 + (1);
                           int recoveredValue254 = (int)(recoveredValue253);
                           int recoveredValue255 = (int)(recoveredValue253);
                           recoveredValue124 = recoveredValue254;
                           recoveredValue125 = recoveredValue255;
                           continue looprecoveredValue126;
                        } else {
                           java.lang.Object recoveredValue256 = ((java.util.Enumeration)(recoveredValue209)).nextElement();
                           com.spire.presentation.packages.sprszm recoveredValue257 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue256));
                           com.spire.presentation.packages.sprszm recoveredValue258 = recoveredValue257;
                           com.spire.presentation.packages.sprco recoveredValue259 = ((com.spire.presentation.packages.sprszm)(recoveredValue257)).spr_u2026__u222B_((int)(0));
                           com.spire.presentation.packages.sprlem recoveredValue260 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue259));
                           com.spire.presentation.packages.sprlem recoveredValue261 = recoveredValue260;
                           com.spire.presentation.packages.sprco recoveredValue262 = ((com.spire.presentation.packages.sprszm)(recoveredValue257)).spr_u2026__u222B_((int)(1));
                           com.spire.presentation.packages.spridn recoveredValue263 = com.spire.presentation.packages.spridn.spr_u2531__u201C_((java.lang.Object)(recoveredValue262));
                           com.spire.presentation.packages.spridn recoveredValue264 = recoveredValue263;
                           int recoveredValue265 = ((com.spire.presentation.packages.spridn)(recoveredValue263)).spr_u2339_();
                           if (recoveredValue265 <= 0) {
                              com.spire.presentation.packages.sproug recoveredValue266 = (com.spire.presentation.packages.sproug)(recoveredValue210);
                              java.lang.String recoveredValue267 = (java.lang.String)(recoveredValue211);
                              recoveredValue210 = recoveredValue266;
                              recoveredValue211 = recoveredValue267;
                              continue looprecoveredValue212;
                           } else {
                              com.spire.presentation.packages.sprco recoveredValue268 = ((com.spire.presentation.packages.spridn)(recoveredValue264)).spr_u2026__u222B_((int)(0));
                              com.spire.presentation.packages.sprxgf recoveredValue269 = (com.spire.presentation.packages.sprxgf)((java.lang.Object)(recoveredValue268));
                              com.spire.presentation.packages.sprxgf recoveredValue270 = recoveredValue269;
                              java.lang.Object recoveredValue271 = null;
                              boolean recoveredValue272 = ((java.lang.Object)(recoveredValue162) instanceof com.spire.presentation.packages.sprof);
                              if ((recoveredValue272 ? 1 : 0) == 0) {
                                 com.spire.presentation.packages.sprlem recoveredValue273 = com.spire.presentation.packages.sprdl.spr_u233C_;
                                 boolean recoveredValue274 = ((com.spire.presentation.packages.sprlem)(recoveredValue261)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue273));
                                 if ((recoveredValue274 ? 1 : 0) == 0) {
                                    com.spire.presentation.packages.sprlem recoveredValue275 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                    boolean recoveredValue276 = ((com.spire.presentation.packages.sprlem)(recoveredValue261)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue275));
                                    if ((recoveredValue276 ? 1 : 0) == 0) {
                                       com.spire.presentation.packages.sproug recoveredValue277 = (com.spire.presentation.packages.sproug)(recoveredValue210);
                                       java.lang.String recoveredValue278 = (java.lang.String)(recoveredValue211);
                                       recoveredValue210 = recoveredValue277;
                                       recoveredValue211 = recoveredValue278;
                                       continue looprecoveredValue212;
                                    } else {
                                       com.spire.presentation.packages.sproug recoveredValue279 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue270));
                                       com.spire.presentation.packages.sproug recoveredValue280 = recoveredValue279;
                                       com.spire.presentation.packages.sproug recoveredValue281 = (com.spire.presentation.packages.sproug)(recoveredValue280);
                                       java.lang.String recoveredValue282 = (java.lang.String)(recoveredValue211);
                                       recoveredValue210 = recoveredValue281;
                                       recoveredValue211 = recoveredValue282;
                                       continue looprecoveredValue212;
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprfcn recoveredValue283 = (com.spire.presentation.packages.sprfcn)((java.lang.Object)(recoveredValue270));
                                    java.lang.String recoveredValue284 = ((com.spire.presentation.packages.sprfcn)(recoveredValue283)).spr_u2327_();
                                    java.lang.String recoveredValue285 = recoveredValue284;
                                    com.spire.presentation.packages.sproug recoveredValue286 = (com.spire.presentation.packages.sproug)(recoveredValue210);
                                    java.lang.String recoveredValue287 = (java.lang.String)(recoveredValue285);
                                    recoveredValue210 = recoveredValue286;
                                    recoveredValue211 = recoveredValue287;
                                    continue looprecoveredValue212;
                                 }
                              } else {
                                 com.spire.presentation.packages.sprof recoveredValue288 = (com.spire.presentation.packages.sprof)((java.lang.Object)(recoveredValue162));
                                 com.spire.presentation.packages.sprof recoveredValue289 = recoveredValue288;
                                 com.spire.presentation.packages.sprco recoveredValue290 = ((com.spire.presentation.packages.sprof)(recoveredValue288)).spr_u25CD__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue261));
                                 com.spire.presentation.packages.sprco recoveredValue291 = recoveredValue290;
                                 if (recoveredValue290 == null) {
                                    int recoveredValue292 = ((com.spire.presentation.packages.spridn)(recoveredValue264)).spr_u2339_();
                                    joinrecoveredValue293: {
                              if (recoveredValue292 <= 1) {
                                       ((com.spire.presentation.packages.sprof)(recoveredValue289)).spr_u215F__uFEFF__u2014_((com.spire.presentation.packages.sprlem)(recoveredValue261), (com.spire.presentation.packages.sprco)(recoveredValue270));
                                       
                                       break joinrecoveredValue293;
                                    } else {
                                       ((com.spire.presentation.packages.sprof)(recoveredValue289)).spr_u215F__uFEFF__u2014_((com.spire.presentation.packages.sprlem)(recoveredValue261), (com.spire.presentation.packages.sprco)(recoveredValue264));
                                       
                                       break joinrecoveredValue293;
                                    }
                                    }
                                    com.spire.presentation.packages.sprlem recoveredValue296 = com.spire.presentation.packages.sprdl.spr_u233C_;
                                    boolean recoveredValue297 = ((com.spire.presentation.packages.sprlem)(recoveredValue261)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue296));
                                    if ((recoveredValue297 ? 1 : 0) == 0) {
                                       com.spire.presentation.packages.sprlem recoveredValue298 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                       boolean recoveredValue299 = ((com.spire.presentation.packages.sprlem)(recoveredValue261)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue298));
                                       if ((recoveredValue299 ? 1 : 0) == 0) {
                                          com.spire.presentation.packages.sproug recoveredValue300 = (com.spire.presentation.packages.sproug)(recoveredValue210);
                                          java.lang.String recoveredValue301 = (java.lang.String)(recoveredValue211);
                                          recoveredValue210 = recoveredValue300;
                                          recoveredValue211 = recoveredValue301;
                                          continue looprecoveredValue212;
                                       } else {
                                          com.spire.presentation.packages.sproug recoveredValue302 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue270));
                                          com.spire.presentation.packages.sproug recoveredValue303 = recoveredValue302;
                                          com.spire.presentation.packages.sproug recoveredValue304 = (com.spire.presentation.packages.sproug)(recoveredValue303);
                                          java.lang.String recoveredValue305 = (java.lang.String)(recoveredValue211);
                                          recoveredValue210 = recoveredValue304;
                                          recoveredValue211 = recoveredValue305;
                                          continue looprecoveredValue212;
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprfcn recoveredValue306 = (com.spire.presentation.packages.sprfcn)((java.lang.Object)(recoveredValue270));
                                       java.lang.String recoveredValue307 = ((com.spire.presentation.packages.sprfcn)(recoveredValue306)).spr_u2327_();
                                       java.lang.String recoveredValue308 = recoveredValue307;
                                       com.spire.presentation.packages.sproug recoveredValue309 = (com.spire.presentation.packages.sproug)(recoveredValue210);
                                       java.lang.String recoveredValue310 = (java.lang.String)(recoveredValue308);
                                       recoveredValue210 = recoveredValue309;
                                       recoveredValue211 = recoveredValue310;
                                       continue looprecoveredValue212;
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprlem recoveredValue311 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                    boolean recoveredValue312 = ((com.spire.presentation.packages.sprlem)(recoveredValue261)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue311));
                                    if ((recoveredValue312 ? 1 : 0) == 0) {
                                       com.spire.presentation.packages.sprxgf recoveredValue313 = ((com.spire.presentation.packages.sprco)(recoveredValue291)).spr_u201C_();
                                       boolean recoveredValue314 = ((com.spire.presentation.packages.sprxgf)(recoveredValue313)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue270));
                                       if (!((recoveredValue314 ? 1 : 0) != 0)) {
                                          java.io.IOException recoveredValue318 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprkyz.spr_u2156__u201C_((java.lang.String)(("*4?%&0?`?/k!/$k%3)84\".,`*4?2\"\">4.`<)?(k$\"&-%9%%4k6*,>%"))))));
                                          throw recoveredValue318;
                                       }
                                       com.spire.presentation.packages.sprlem recoveredValue319 = com.spire.presentation.packages.sprdl.spr_u233C_;
                                       boolean recoveredValue320 = ((com.spire.presentation.packages.sprlem)(recoveredValue261)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue319));
                                       if ((recoveredValue320 ? 1 : 0) == 0) {
                                          com.spire.presentation.packages.sprlem recoveredValue321 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                          boolean recoveredValue322 = ((com.spire.presentation.packages.sprlem)(recoveredValue261)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue321));
                                          if ((recoveredValue322 ? 1 : 0) == 0) {
                                             com.spire.presentation.packages.sproug recoveredValue323 = (com.spire.presentation.packages.sproug)(recoveredValue210);
                                             java.lang.String recoveredValue324 = (java.lang.String)(recoveredValue211);
                                             recoveredValue210 = recoveredValue323;
                                             recoveredValue211 = recoveredValue324;
                                             continue looprecoveredValue212;
                                          } else {
                                             com.spire.presentation.packages.sproug recoveredValue325 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue270));
                                             com.spire.presentation.packages.sproug recoveredValue326 = recoveredValue325;
                                             com.spire.presentation.packages.sproug recoveredValue327 = (com.spire.presentation.packages.sproug)(recoveredValue326);
                                             java.lang.String recoveredValue328 = (java.lang.String)(recoveredValue211);
                                             recoveredValue210 = recoveredValue327;
                                             recoveredValue211 = recoveredValue328;
                                             continue looprecoveredValue212;
                                          }
                                       } else {
                                          com.spire.presentation.packages.sprfcn recoveredValue329 = (com.spire.presentation.packages.sprfcn)((java.lang.Object)(recoveredValue270));
                                          java.lang.String recoveredValue330 = ((com.spire.presentation.packages.sprfcn)(recoveredValue329)).spr_u2327_();
                                          java.lang.String recoveredValue331 = recoveredValue330;
                                          com.spire.presentation.packages.sproug recoveredValue332 = (com.spire.presentation.packages.sproug)(recoveredValue210);
                                          java.lang.String recoveredValue333 = (java.lang.String)(recoveredValue331);
                                          recoveredValue210 = recoveredValue332;
                                          recoveredValue211 = recoveredValue333;
                                          continue looprecoveredValue212;
                                       }
                                    } else {
                                       com.spire.presentation.packages.sproug recoveredValue334 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue270));
                                       byte[] recoveredValue335 = ((com.spire.presentation.packages.sproug)(recoveredValue334)).spr_u222D__u21C6_();
                                       java.lang.String recoveredValue336 = com.spire.presentation.packages.sprfqe.spr_u252A__u201D_((byte[])(recoveredValue335));
                                       java.lang.String recoveredValue337 = recoveredValue336;
                                       com.spire.presentation.packages.sprzej recoveredValue338 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                                       java.util.Hashtable recoveredValue339 = com.spire.presentation.packages.sprzej.spr_u2501__u233E_((com.spire.presentation.packages.sprzej)(recoveredValue338));
                                       boolean recoveredValue340 = ((java.util.Hashtable)(recoveredValue339)).containsKey((java.lang.Object)(recoveredValue337));
                                       if ((recoveredValue340 ? 1 : 0) != 0) {
                                          com.spire.presentation.packages.sprxgf recoveredValue341 = ((com.spire.presentation.packages.sprco)(recoveredValue291)).spr_u201C_();
                                          boolean recoveredValue342 = ((com.spire.presentation.packages.sprxgf)(recoveredValue341)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue270));
                                          if (!((recoveredValue342 ? 1 : 0) != 0)) {
                                             java.io.IOException recoveredValue346 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprkyz.spr_u2156__u201C_((java.lang.String)(("*4?%&0?`?/k!/$k%3)84\".,`*4?2\"\">4.`<)?(k$\"&-%9%%4k6*,>%"))))));
                                             throw recoveredValue346;
                                          }
                                          com.spire.presentation.packages.sprlem recoveredValue347 = com.spire.presentation.packages.sprdl.spr_u233C_;
                                          boolean recoveredValue348 = ((com.spire.presentation.packages.sprlem)(recoveredValue261)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue347));
                                          if ((recoveredValue348 ? 1 : 0) == 0) {
                                             com.spire.presentation.packages.sprlem recoveredValue349 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                             boolean recoveredValue350 = ((com.spire.presentation.packages.sprlem)(recoveredValue261)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue349));
                                             if ((recoveredValue350 ? 1 : 0) == 0) {
                                                com.spire.presentation.packages.sproug recoveredValue351 = (com.spire.presentation.packages.sproug)(recoveredValue210);
                                                java.lang.String recoveredValue352 = (java.lang.String)(recoveredValue211);
                                                recoveredValue210 = recoveredValue351;
                                                recoveredValue211 = recoveredValue352;
                                                continue looprecoveredValue212;
                                             } else {
                                                com.spire.presentation.packages.sproug recoveredValue353 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue270));
                                                com.spire.presentation.packages.sproug recoveredValue354 = recoveredValue353;
                                                com.spire.presentation.packages.sproug recoveredValue355 = (com.spire.presentation.packages.sproug)(recoveredValue354);
                                                java.lang.String recoveredValue356 = (java.lang.String)(recoveredValue211);
                                                recoveredValue210 = recoveredValue355;
                                                recoveredValue211 = recoveredValue356;
                                                continue looprecoveredValue212;
                                             }
                                          } else {
                                             com.spire.presentation.packages.sprfcn recoveredValue357 = (com.spire.presentation.packages.sprfcn)((java.lang.Object)(recoveredValue270));
                                             java.lang.String recoveredValue358 = ((com.spire.presentation.packages.sprfcn)(recoveredValue357)).spr_u2327_();
                                             java.lang.String recoveredValue359 = recoveredValue358;
                                             com.spire.presentation.packages.sproug recoveredValue360 = (com.spire.presentation.packages.sproug)(recoveredValue210);
                                             java.lang.String recoveredValue361 = (java.lang.String)(recoveredValue359);
                                             recoveredValue210 = recoveredValue360;
                                             recoveredValue211 = recoveredValue361;
                                             continue looprecoveredValue212;
                                          }
                                       } else {
                                          com.spire.presentation.packages.sprzej recoveredValue362 = ((com.spire.presentation.packages.spreej)(this)).spr_u322F__u20E0_;
                                          java.util.Hashtable recoveredValue363 = com.spire.presentation.packages.sprzej.spr_u2501__u233E_((com.spire.presentation.packages.sprzej)(recoveredValue362));
                                          boolean recoveredValue364 = ((java.util.Hashtable)(recoveredValue363)).containsKey((java.lang.Object)(recoveredValue337));
                                          if ((recoveredValue364 ? 1 : 0) != 0) {
                                             com.spire.presentation.packages.sprxgf recoveredValue365 = ((com.spire.presentation.packages.sprco)(recoveredValue291)).spr_u201C_();
                                             boolean recoveredValue366 = ((com.spire.presentation.packages.sprxgf)(recoveredValue365)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue270));
                                             if (!((recoveredValue366 ? 1 : 0) != 0)) {
                                                java.io.IOException recoveredValue370 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprkyz.spr_u2156__u201C_((java.lang.String)(("*4?%&0?`?/k!/$k%3)84\".,`*4?2\"\">4.`<)?(k$\"&-%9%%4k6*,>%"))))));
                                                throw recoveredValue370;
                                             }
                                             com.spire.presentation.packages.sprlem recoveredValue371 = com.spire.presentation.packages.sprdl.spr_u233C_;
                                             boolean recoveredValue372 = ((com.spire.presentation.packages.sprlem)(recoveredValue261)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue371));
                                             if ((recoveredValue372 ? 1 : 0) == 0) {
                                                com.spire.presentation.packages.sprlem recoveredValue373 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                                boolean recoveredValue374 = ((com.spire.presentation.packages.sprlem)(recoveredValue261)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue373));
                                                if ((recoveredValue374 ? 1 : 0) == 0) {
                                                   com.spire.presentation.packages.sproug recoveredValue375 = (com.spire.presentation.packages.sproug)(recoveredValue210);
                                                   java.lang.String recoveredValue376 = (java.lang.String)(recoveredValue211);
                                                   recoveredValue210 = recoveredValue375;
                                                   recoveredValue211 = recoveredValue376;
                                                   continue looprecoveredValue212;
                                                } else {
                                                   com.spire.presentation.packages.sproug recoveredValue377 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue270));
                                                   com.spire.presentation.packages.sproug recoveredValue378 = recoveredValue377;
                                                   com.spire.presentation.packages.sproug recoveredValue379 = (com.spire.presentation.packages.sproug)(recoveredValue378);
                                                   java.lang.String recoveredValue380 = (java.lang.String)(recoveredValue211);
                                                   recoveredValue210 = recoveredValue379;
                                                   recoveredValue211 = recoveredValue380;
                                                   continue looprecoveredValue212;
                                                }
                                             } else {
                                                com.spire.presentation.packages.sprfcn recoveredValue381 = (com.spire.presentation.packages.sprfcn)((java.lang.Object)(recoveredValue270));
                                                java.lang.String recoveredValue382 = ((com.spire.presentation.packages.sprfcn)(recoveredValue381)).spr_u2327_();
                                                java.lang.String recoveredValue383 = recoveredValue382;
                                                com.spire.presentation.packages.sproug recoveredValue384 = (com.spire.presentation.packages.sproug)(recoveredValue210);
                                                java.lang.String recoveredValue385 = (java.lang.String)(recoveredValue383);
                                                recoveredValue210 = recoveredValue384;
                                                recoveredValue211 = recoveredValue385;
                                                continue looprecoveredValue212;
                                             }
                                          } else {
                                             java.util.Enumeration recoveredValue386 = (java.util.Enumeration)(recoveredValue209);
                                             recoveredValue213 = recoveredValue386;
                                             continue looprecoveredValue214;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprco recoveredValue387 = ((com.spire.presentation.packages.spruom)(recoveredValue27)).spr_uFE34__uFEFF__u2014_();
         com.spire.presentation.packages.sproug recoveredValue388 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue387));
         com.spire.presentation.packages.sproug recoveredValue389 = recoveredValue388;
         byte[] recoveredValue390 = ((com.spire.presentation.packages.sproug)(recoveredValue388)).spr_u222D__u21C6_();
         com.spire.presentation.packages.sprelm recoveredValue391 = com.spire.presentation.packages.sprelm.spr_u2531__u201C_((java.lang.Object)(recoveredValue390));
         com.spire.presentation.packages.sprelm recoveredValue392 = recoveredValue391;
         com.spire.presentation.packages.spruom[] recoveredValue393 = ((com.spire.presentation.packages.sprelm)(recoveredValue391)).spr_u2583__u21A0_();
         com.spire.presentation.packages.spruom[] recoveredValue394 = recoveredValue393;
         int recoveredValue395 = 0;
         int recoveredValue397 = (int)(recoveredValue31);
         int recoveredValue398 = (int)(recoveredValue395);
         int recoveredValue399 = (int)(0);
         int recoveredValue865;
         loopExitrecoveredValue396: {
   looprecoveredValue400: while (true) {
            int recoveredValue401 = recoveredValue394.length;
            if (recoveredValue399 == recoveredValue401) {
               recoveredValue865 = (int)(recoveredValue397);
               break loopExitrecoveredValue396;
            } else {
               com.spire.presentation.packages.spruom recoveredValue403 = recoveredValue394[recoveredValue398];
               com.spire.presentation.packages.sprlem recoveredValue404 = ((com.spire.presentation.packages.spruom)(recoveredValue403)).spr_u322C__u20DD__uFEFF__u2014_();
               com.spire.presentation.packages.sprlem recoveredValue405 = com.spire.presentation.packages.sprdl.spr_u224C_;
               boolean recoveredValue406 = ((com.spire.presentation.packages.sprlem)(recoveredValue404)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue405));
               if ((recoveredValue406 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.spruom recoveredValue407 = recoveredValue394[recoveredValue398];
                  com.spire.presentation.packages.sprlem recoveredValue408 = ((com.spire.presentation.packages.spruom)(recoveredValue407)).spr_u322C__u20DD__uFEFF__u2014_();
                  com.spire.presentation.packages.sprlem recoveredValue409 = com.spire.presentation.packages.sprdl.spr_u2449__uFEFF__u2014_;
                  boolean recoveredValue410 = ((com.spire.presentation.packages.sprlem)(recoveredValue408)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue409));
                  if ((recoveredValue410 ? 1 : 0) == 0) {
                     java.io.PrintStream recoveredValue411 = java.lang.System.out;
                     java.lang.StringBuilder recoveredValue413 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue414 = "I\u0010X\u001aMH";
                     java.lang.String recoveredValue415 = com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(recoveredValue414));
                     java.lang.StringBuilder recoveredValue416 = ((java.lang.StringBuilder)(recoveredValue413)).insert((int)(0), (java.lang.String)(recoveredValue415));
                     com.spire.presentation.packages.spruom recoveredValue417 = recoveredValue394[recoveredValue398];
                     com.spire.presentation.packages.sprlem recoveredValue418 = ((com.spire.presentation.packages.spruom)(recoveredValue417)).spr_u322C__u20DD__uFEFF__u2014_();
                     java.lang.String recoveredValue419 = ((com.spire.presentation.packages.sprlem)(recoveredValue418)).spr_u2539__u2018_();
                     java.lang.StringBuilder recoveredValue420 = ((java.lang.StringBuilder)(recoveredValue416)).append((java.lang.String)(recoveredValue419));
                     java.lang.String recoveredValue421 = ((java.lang.StringBuilder)(recoveredValue420)).toString();
                     ((java.io.PrintStream)(recoveredValue411)).println((java.lang.String)(recoveredValue421));
                     java.io.PrintStream recoveredValue422 = java.lang.System.out;
                     java.lang.StringBuilder recoveredValue424 = new java.lang.StringBuilder();
                     java.lang.String recoveredValue425 = ".8?2*`";
                     java.lang.String recoveredValue426 = com.spire.presentation.packages.sprkyz.spr_u2156__u201C_((java.lang.String)(recoveredValue425));
                     java.lang.StringBuilder recoveredValue427 = ((java.lang.StringBuilder)(recoveredValue424)).insert((int)(0), (java.lang.String)(recoveredValue426));
                     com.spire.presentation.packages.spruom recoveredValue428 = recoveredValue394[recoveredValue398];
                     com.spire.presentation.packages.sprco recoveredValue429 = ((com.spire.presentation.packages.spruom)(recoveredValue428)).spr_uFE34__uFEFF__u2014_();
                     java.lang.String recoveredValue430 = com.spire.presentation.packages.spregm.spr_u251D__u21C7_((java.lang.Object)(recoveredValue429));
                     java.lang.StringBuilder recoveredValue431 = ((java.lang.StringBuilder)(recoveredValue427)).append((java.lang.String)(recoveredValue430));
                     java.lang.String recoveredValue432 = ((java.lang.StringBuilder)(recoveredValue431)).toString();
                     ((java.io.PrintStream)(recoveredValue422)).println((java.lang.String)(recoveredValue432));
                     int recoveredValue433 = recoveredValue398 + (1);
                     int recoveredValue434 = (int)(recoveredValue397);
                     int recoveredValue435 = (int)(recoveredValue433);
                     int recoveredValue436 = (int)(recoveredValue433);
                     recoveredValue397 = recoveredValue434;
                     recoveredValue398 = recoveredValue435;
                     recoveredValue399 = recoveredValue436;
                     continue looprecoveredValue400;
                  } else {
                     com.spire.presentation.packages.spruom recoveredValue437 = recoveredValue394[recoveredValue398];
                     com.spire.presentation.packages.sprco recoveredValue438 = ((com.spire.presentation.packages.spruom)(recoveredValue437)).spr_uFE34__uFEFF__u2014_();
                     com.spire.presentation.packages.sprerm recoveredValue439 = com.spire.presentation.packages.sprerm.spr_u2531__u201C_((java.lang.Object)(recoveredValue438));
                     com.spire.presentation.packages.sprerm recoveredValue440 = recoveredValue439;
                     com.spire.presentation.packages.sprddm recoveredValue441 = ((com.spire.presentation.packages.sprerm)(recoveredValue440)).spr_u2594__u21C7_();
                     com.spire.presentation.packages.sproug recoveredValue442 = ((com.spire.presentation.packages.sprerm)(recoveredValue440)).spr_uFE34__uFEFF__u2014_();
                     byte[] recoveredValue443 = ((com.spire.presentation.packages.sproug)(recoveredValue442)).spr_u222D__u21C6_();
                     byte[] recoveredValue444 = ((com.spire.presentation.packages.spreej)(this)).spr_u252B__u233E_((boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprddm)(recoveredValue441), (char[])(arg1), (boolean)(((recoveredValue109 & 1) != 0)), (byte[])(recoveredValue443));
                     byte[] recoveredValue445 = recoveredValue444;
                     com.spire.presentation.packages.sprszm recoveredValue446 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue444));
                     com.spire.presentation.packages.sprszm recoveredValue447 = recoveredValue446;
                     int recoveredValue448 = 0;
                     int recoveredValue449 = (int)(recoveredValue448);
                     int recoveredValue450 = (int)(0);
                     looprecoveredValue451: while (true) {
                        int recoveredValue452 = ((com.spire.presentation.packages.sprszm)(recoveredValue447)).spr_u2339_();
                        if (recoveredValue450 == recoveredValue452) {
                           int recoveredValue453 = recoveredValue398 + (1);
                           int recoveredValue454 = (int)(recoveredValue397);
                           int recoveredValue455 = (int)(recoveredValue453);
                           int recoveredValue456 = (int)(recoveredValue453);
                           recoveredValue397 = recoveredValue454;
                           recoveredValue398 = recoveredValue455;
                           recoveredValue399 = recoveredValue456;
                           continue looprecoveredValue400;
                        } else {
                           com.spire.presentation.packages.sprco recoveredValue457 = ((com.spire.presentation.packages.sprszm)(recoveredValue447)).spr_u2026__u222B_((int)(recoveredValue449));
                           com.spire.presentation.packages.sprkam recoveredValue458 = com.spire.presentation.packages.sprkam.spr_u2531__u201C_((java.lang.Object)(recoveredValue457));
                           com.spire.presentation.packages.sprkam recoveredValue459 = recoveredValue458;
                           com.spire.presentation.packages.sprlem recoveredValue460 = ((com.spire.presentation.packages.sprkam)(recoveredValue458)).spr_u258C__u21C7_();
                           com.spire.presentation.packages.sprlem recoveredValue461 = com.spire.presentation.packages.sprdl.spr_u250F_;
                           boolean recoveredValue462 = ((com.spire.presentation.packages.sprlem)(recoveredValue460)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue461));
                           if ((recoveredValue462 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.sprlem recoveredValue463 = ((com.spire.presentation.packages.sprkam)(recoveredValue459)).spr_u258C__u21C7_();
                              com.spire.presentation.packages.sprlem recoveredValue464 = com.spire.presentation.packages.sprdl.spr_u322B__u20E1_;
                              boolean recoveredValue465 = ((com.spire.presentation.packages.sprlem)(recoveredValue463)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue464));
                              if ((recoveredValue465 ? 1 : 0) == 0) {
                                 com.spire.presentation.packages.sprlem recoveredValue466 = ((com.spire.presentation.packages.sprkam)(recoveredValue459)).spr_u258C__u21C7_();
                                 com.spire.presentation.packages.sprlem recoveredValue467 = com.spire.presentation.packages.sprdl.spr_u250E_;
                                 boolean recoveredValue468 = ((com.spire.presentation.packages.sprlem)(recoveredValue466)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue467));
                                 if ((recoveredValue468 ? 1 : 0) == 0) {
                                    java.io.PrintStream recoveredValue469 = java.lang.System.out;
                                    java.lang.StringBuilder recoveredValue471 = new java.lang.StringBuilder();
                                    java.lang.String recoveredValue472 = "%349!k)%`..(220?%/\u0004*4*`";
                                    java.lang.String recoveredValue473 = com.spire.presentation.packages.sprkyz.spr_u2156__u201C_((java.lang.String)(recoveredValue472));
                                    java.lang.StringBuilder recoveredValue474 = ((java.lang.StringBuilder)(recoveredValue471)).insert((int)(0), (java.lang.String)(recoveredValue473));
                                    com.spire.presentation.packages.sprlem recoveredValue475 = ((com.spire.presentation.packages.sprkam)(recoveredValue459)).spr_u258C__u21C7_();
                                    java.lang.StringBuilder recoveredValue476 = ((java.lang.StringBuilder)(recoveredValue474)).append((java.lang.Object)(recoveredValue475));
                                    java.lang.String recoveredValue477 = ((java.lang.StringBuilder)(recoveredValue476)).toString();
                                    ((java.io.PrintStream)(recoveredValue469)).println((java.lang.String)(recoveredValue477));
                                    java.io.PrintStream recoveredValue478 = java.lang.System.out;
                                    java.lang.String recoveredValue479 = com.spire.presentation.packages.spregm.spr_u251D__u21C7_((java.lang.Object)(recoveredValue459));
                                    ((java.io.PrintStream)(recoveredValue478)).println((java.lang.String)(recoveredValue479));
                                    int recoveredValue480 = recoveredValue449 + (1);
                                    int recoveredValue481 = (int)(recoveredValue480);
                                    int recoveredValue482 = (int)(recoveredValue480);
                                    recoveredValue449 = recoveredValue481;
                                    recoveredValue450 = recoveredValue482;
                                    continue looprecoveredValue451;
                                 } else {
                                    com.spire.presentation.packages.sprco recoveredValue483 = ((com.spire.presentation.packages.sprkam)(recoveredValue459)).spr_u252C__u203B_();
                                    com.spire.presentation.packages.sprcom recoveredValue484 = com.spire.presentation.packages.sprcom.spr_u2531__u201C_((java.lang.Object)(recoveredValue483));
                                    com.spire.presentation.packages.sprcom recoveredValue485 = recoveredValue484;
                                    java.security.PrivateKey recoveredValue486 = com.spire.presentation.packages.sprsci.spr_u2590__u222F_((com.spire.presentation.packages.sprcom)(recoveredValue484));
                                    java.security.PrivateKey recoveredValue487 = recoveredValue486;
                                    com.spire.presentation.packages.sprof recoveredValue488 = (com.spire.presentation.packages.sprof)((java.lang.Object)(recoveredValue486));
                                    com.spire.presentation.packages.sprof recoveredValue489 = recoveredValue488;
                                    java.lang.Object recoveredValue490 = null;
                                    java.lang.Object recoveredValue491 = null;
                                    com.spire.presentation.packages.spridn recoveredValue492 = ((com.spire.presentation.packages.sprkam)(recoveredValue459)).spr_u224B__u21C6_();
                                    java.util.Enumeration recoveredValue493 = ((com.spire.presentation.packages.spridn)(recoveredValue492)).spr_u2532__u222B_();
                                    java.util.Enumeration recoveredValue494 = recoveredValue493;
                                    java.lang.String recoveredValue495 = (java.lang.String)((java.lang.String)(recoveredValue490));
                                    com.spire.presentation.packages.sproug recoveredValue496 = (com.spire.presentation.packages.sproug)((com.spire.presentation.packages.sproug)(recoveredValue491));
                                    looprecoveredValue497: while (true) {
                                       boolean recoveredValue498 = ((java.util.Enumeration)(recoveredValue494)).hasMoreElements();
                                       if ((recoveredValue498 ? 1 : 0) == 0) {
                                          java.lang.String recoveredValue502 = new java.lang.String((byte[])((com.spire.presentation.packages.sprfqe.spr_u251C__u201D_((byte[])((((com.spire.presentation.packages.sproug)(recoveredValue496)).spr_u222D__u21C6_()))))));
                                          java.lang.String recoveredValue503 = recoveredValue502;
                                          joinrecoveredValue504: {
                                    if (recoveredValue495 != null) {
                                             com.spire.presentation.packages.sprzej recoveredValue505 = ((com.spire.presentation.packages.spreej)(this)).spr_u322F__u20E0_;
                                             ((com.spire.presentation.packages.sprzej)(recoveredValue505)).spr_u2530__u2031_((java.lang.String)(recoveredValue495), (java.lang.Object)(recoveredValue503));
                                             
                                             break joinrecoveredValue504;
                                          } else {
                                             com.spire.presentation.packages.sprzej recoveredValue507 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                                             ((com.spire.presentation.packages.sprzej)(recoveredValue507)).spr_u2530__u2031_((java.lang.String)(recoveredValue503), (java.lang.Object)(recoveredValue487));
                                             
                                             break joinrecoveredValue504;
                                          }
                                          }
                                          int recoveredValue509 = recoveredValue449 + (1);
                                          int recoveredValue510 = (int)(recoveredValue509);
                                          int recoveredValue511 = (int)(recoveredValue509);
                                          recoveredValue449 = recoveredValue510;
                                          recoveredValue450 = recoveredValue511;
                                          continue looprecoveredValue451;
                                       } else {
                                          java.lang.Object recoveredValue512 = ((java.util.Enumeration)(recoveredValue494)).nextElement();
                                          com.spire.presentation.packages.sprszm recoveredValue513 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue512));
                                          com.spire.presentation.packages.sprszm recoveredValue514 = recoveredValue513;
                                          com.spire.presentation.packages.sprco recoveredValue515 = ((com.spire.presentation.packages.sprszm)(recoveredValue513)).spr_u2026__u222B_((int)(0));
                                          com.spire.presentation.packages.sprlem recoveredValue516 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue515));
                                          com.spire.presentation.packages.sprlem recoveredValue517 = recoveredValue516;
                                          com.spire.presentation.packages.sprco recoveredValue518 = ((com.spire.presentation.packages.sprszm)(recoveredValue513)).spr_u2026__u222B_((int)(1));
                                          com.spire.presentation.packages.spridn recoveredValue519 = com.spire.presentation.packages.spridn.spr_u2531__u201C_((java.lang.Object)(recoveredValue518));
                                          com.spire.presentation.packages.spridn recoveredValue520 = recoveredValue519;
                                          java.lang.Object recoveredValue521 = null;
                                          int recoveredValue522 = ((com.spire.presentation.packages.spridn)(recoveredValue520)).spr_u2339_();
                                          if (recoveredValue522 <= 0) {
                                             java.lang.String recoveredValue523 = (java.lang.String)(recoveredValue495);
                                             com.spire.presentation.packages.sproug recoveredValue524 = (com.spire.presentation.packages.sproug)(recoveredValue496);
                                             recoveredValue495 = recoveredValue523;
                                             recoveredValue496 = recoveredValue524;
                                             continue looprecoveredValue497;
                                          } else {
                                             com.spire.presentation.packages.sprco recoveredValue525 = ((com.spire.presentation.packages.spridn)(recoveredValue520)).spr_u2026__u222B_((int)(0));
                                             com.spire.presentation.packages.sprxgf recoveredValue526 = (com.spire.presentation.packages.sprxgf)((java.lang.Object)(recoveredValue525));
                                             com.spire.presentation.packages.sprxgf recoveredValue527 = recoveredValue526;
                                             com.spire.presentation.packages.sprco recoveredValue528 = ((com.spire.presentation.packages.sprof)(recoveredValue489)).spr_u25CD__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue517));
                                             com.spire.presentation.packages.sprco recoveredValue529 = recoveredValue528;
                                             if (recoveredValue528 == null) {
                                                ((com.spire.presentation.packages.sprof)(recoveredValue489)).spr_u215F__uFEFF__u2014_((com.spire.presentation.packages.sprlem)(recoveredValue517), (com.spire.presentation.packages.sprco)(recoveredValue527));
                                                com.spire.presentation.packages.sprlem recoveredValue530 = com.spire.presentation.packages.sprdl.spr_u233C_;
                                                boolean recoveredValue531 = ((com.spire.presentation.packages.sprlem)(recoveredValue517)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue530));
                                                if ((recoveredValue531 ? 1 : 0) == 0) {
                                                   com.spire.presentation.packages.sprlem recoveredValue532 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                                   boolean recoveredValue533 = ((com.spire.presentation.packages.sprlem)(recoveredValue517)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue532));
                                                   if ((recoveredValue533 ? 1 : 0) == 0) {
                                                      java.lang.String recoveredValue534 = (java.lang.String)(recoveredValue495);
                                                      com.spire.presentation.packages.sproug recoveredValue535 = (com.spire.presentation.packages.sproug)(recoveredValue496);
                                                      recoveredValue495 = recoveredValue534;
                                                      recoveredValue496 = recoveredValue535;
                                                      continue looprecoveredValue497;
                                                   } else {
                                                      com.spire.presentation.packages.sproug recoveredValue536 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue527));
                                                      com.spire.presentation.packages.sproug recoveredValue537 = recoveredValue536;
                                                      java.lang.String recoveredValue538 = (java.lang.String)(recoveredValue495);
                                                      com.spire.presentation.packages.sproug recoveredValue539 = (com.spire.presentation.packages.sproug)(recoveredValue537);
                                                      recoveredValue495 = recoveredValue538;
                                                      recoveredValue496 = recoveredValue539;
                                                      continue looprecoveredValue497;
                                                   }
                                                } else {
                                                   com.spire.presentation.packages.sprfcn recoveredValue540 = (com.spire.presentation.packages.sprfcn)((java.lang.Object)(recoveredValue527));
                                                   java.lang.String recoveredValue541 = ((com.spire.presentation.packages.sprfcn)(recoveredValue540)).spr_u2327_();
                                                   java.lang.String recoveredValue542 = recoveredValue541;
                                                   com.spire.presentation.packages.sprzej recoveredValue543 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                                                   ((com.spire.presentation.packages.sprzej)(recoveredValue543)).spr_u2530__u2031_((java.lang.String)(recoveredValue542), (java.lang.Object)(recoveredValue487));
                                                   java.lang.String recoveredValue544 = (java.lang.String)(recoveredValue542);
                                                   com.spire.presentation.packages.sproug recoveredValue545 = (com.spire.presentation.packages.sproug)(recoveredValue496);
                                                   recoveredValue495 = recoveredValue544;
                                                   recoveredValue496 = recoveredValue545;
                                                   continue looprecoveredValue497;
                                                }
                                             } else {
                                                com.spire.presentation.packages.sprxgf recoveredValue546 = ((com.spire.presentation.packages.sprco)(recoveredValue529)).spr_u201C_();
                                                boolean recoveredValue547 = ((com.spire.presentation.packages.sprxgf)(recoveredValue546)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue527));
                                                if (!((recoveredValue547 ? 1 : 0) != 0)) {
                                                   java.io.IOException recoveredValue551 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(("M\u001cX\rA\u0018XHX\u0007\f\tH\f\f\rT\u0001_\u001cE\u0006KHM\u001cX\u001aE\nY\u001cIH[\u0001X\u0000\f\fE\u000eJ\r^\rB\u001c\f\u001eM\u0004Y\r"))))));
                                                   throw recoveredValue551;
                                                }
                                                com.spire.presentation.packages.sprlem recoveredValue552 = com.spire.presentation.packages.sprdl.spr_u233C_;
                                                boolean recoveredValue553 = ((com.spire.presentation.packages.sprlem)(recoveredValue517)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue552));
                                                if ((recoveredValue553 ? 1 : 0) == 0) {
                                                   com.spire.presentation.packages.sprlem recoveredValue554 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                                   boolean recoveredValue555 = ((com.spire.presentation.packages.sprlem)(recoveredValue517)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue554));
                                                   if ((recoveredValue555 ? 1 : 0) == 0) {
                                                      java.lang.String recoveredValue556 = (java.lang.String)(recoveredValue495);
                                                      com.spire.presentation.packages.sproug recoveredValue557 = (com.spire.presentation.packages.sproug)(recoveredValue496);
                                                      recoveredValue495 = recoveredValue556;
                                                      recoveredValue496 = recoveredValue557;
                                                      continue looprecoveredValue497;
                                                   } else {
                                                      com.spire.presentation.packages.sproug recoveredValue558 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue527));
                                                      com.spire.presentation.packages.sproug recoveredValue559 = recoveredValue558;
                                                      java.lang.String recoveredValue560 = (java.lang.String)(recoveredValue495);
                                                      com.spire.presentation.packages.sproug recoveredValue561 = (com.spire.presentation.packages.sproug)(recoveredValue559);
                                                      recoveredValue495 = recoveredValue560;
                                                      recoveredValue496 = recoveredValue561;
                                                      continue looprecoveredValue497;
                                                   }
                                                } else {
                                                   com.spire.presentation.packages.sprfcn recoveredValue562 = (com.spire.presentation.packages.sprfcn)((java.lang.Object)(recoveredValue527));
                                                   java.lang.String recoveredValue563 = ((com.spire.presentation.packages.sprfcn)(recoveredValue562)).spr_u2327_();
                                                   java.lang.String recoveredValue564 = recoveredValue563;
                                                   com.spire.presentation.packages.sprzej recoveredValue565 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                                                   ((com.spire.presentation.packages.sprzej)(recoveredValue565)).spr_u2530__u2031_((java.lang.String)(recoveredValue564), (java.lang.Object)(recoveredValue487));
                                                   java.lang.String recoveredValue566 = (java.lang.String)(recoveredValue564);
                                                   com.spire.presentation.packages.sproug recoveredValue567 = (com.spire.presentation.packages.sproug)(recoveredValue496);
                                                   recoveredValue495 = recoveredValue566;
                                                   recoveredValue496 = recoveredValue567;
                                                   continue looprecoveredValue497;
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.sprco recoveredValue568 = ((com.spire.presentation.packages.sprkam)(recoveredValue459)).spr_u252C__u203B_();
                                 com.spire.presentation.packages.sprllm recoveredValue569 = com.spire.presentation.packages.sprllm.spr_u2531__u201C_((java.lang.Object)(recoveredValue568));
                                 com.spire.presentation.packages.sprllm recoveredValue570 = recoveredValue569;
                                 com.spire.presentation.packages.sprddm recoveredValue571 = ((com.spire.presentation.packages.sprllm)(recoveredValue570)).spr_u2594__u21C7_();
                                 byte[] recoveredValue572 = ((com.spire.presentation.packages.sprllm)(recoveredValue570)).spr_u06E9__u21C6_();
                                 java.security.PrivateKey recoveredValue573 = ((com.spire.presentation.packages.spreej)(this)).spr_u201D__u233E_((com.spire.presentation.packages.sprddm)(recoveredValue571), (byte[])(recoveredValue572), (char[])(arg1), (boolean)(((recoveredValue109 & 1) != 0)));
                                 java.security.PrivateKey recoveredValue574 = recoveredValue573;
                                 com.spire.presentation.packages.sprof recoveredValue575 = (com.spire.presentation.packages.sprof)((java.lang.Object)(recoveredValue573));
                                 com.spire.presentation.packages.sprof recoveredValue576 = recoveredValue575;
                                 java.lang.Object recoveredValue577 = null;
                                 java.lang.Object recoveredValue578 = null;
                                 com.spire.presentation.packages.spridn recoveredValue579 = ((com.spire.presentation.packages.sprkam)(recoveredValue459)).spr_u224B__u21C6_();
                                 java.util.Enumeration recoveredValue580 = ((com.spire.presentation.packages.spridn)(recoveredValue579)).spr_u2532__u222B_();
                                 java.util.Enumeration recoveredValue581 = recoveredValue580;
                                 java.lang.String recoveredValue582 = (java.lang.String)((java.lang.String)(recoveredValue577));
                                 com.spire.presentation.packages.sproug recoveredValue583 = (com.spire.presentation.packages.sproug)((com.spire.presentation.packages.sproug)(recoveredValue578));
                                 looprecoveredValue584: while (true) {
                                    boolean recoveredValue585 = ((java.util.Enumeration)(recoveredValue581)).hasMoreElements();
                                    if ((recoveredValue585 ? 1 : 0) == 0) {
                                       java.lang.String recoveredValue589 = new java.lang.String((byte[])((com.spire.presentation.packages.sprfqe.spr_u251C__u201D_((byte[])((((com.spire.presentation.packages.sproug)(recoveredValue583)).spr_u222D__u21C6_()))))));
                                       java.lang.String recoveredValue590 = recoveredValue589;
                                       joinrecoveredValue591: {
                                 if (recoveredValue582 != null) {
                                          com.spire.presentation.packages.sprzej recoveredValue592 = ((com.spire.presentation.packages.spreej)(this)).spr_u322F__u20E0_;
                                          ((com.spire.presentation.packages.sprzej)(recoveredValue592)).spr_u2530__u2031_((java.lang.String)(recoveredValue582), (java.lang.Object)(recoveredValue590));
                                          
                                          break joinrecoveredValue591;
                                       } else {
                                          com.spire.presentation.packages.sprzej recoveredValue594 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                                          ((com.spire.presentation.packages.sprzej)(recoveredValue594)).spr_u2530__u2031_((java.lang.String)(recoveredValue590), (java.lang.Object)(recoveredValue574));
                                          
                                          break joinrecoveredValue591;
                                       }
                                       }
                                       int recoveredValue596 = recoveredValue449 + (1);
                                       int recoveredValue597 = (int)(recoveredValue596);
                                       int recoveredValue598 = (int)(recoveredValue596);
                                       recoveredValue449 = recoveredValue597;
                                       recoveredValue450 = recoveredValue598;
                                       continue looprecoveredValue451;
                                    } else {
                                       java.lang.Object recoveredValue599 = ((java.util.Enumeration)(recoveredValue581)).nextElement();
                                       com.spire.presentation.packages.sprszm recoveredValue600 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue599));
                                       com.spire.presentation.packages.sprszm recoveredValue601 = recoveredValue600;
                                       com.spire.presentation.packages.sprco recoveredValue602 = ((com.spire.presentation.packages.sprszm)(recoveredValue600)).spr_u2026__u222B_((int)(0));
                                       com.spire.presentation.packages.sprlem recoveredValue603 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue602));
                                       com.spire.presentation.packages.sprlem recoveredValue604 = recoveredValue603;
                                       com.spire.presentation.packages.sprco recoveredValue605 = ((com.spire.presentation.packages.sprszm)(recoveredValue601)).spr_u2026__u222B_((int)(1));
                                       com.spire.presentation.packages.spridn recoveredValue606 = (com.spire.presentation.packages.spridn)((java.lang.Object)(recoveredValue605));
                                       com.spire.presentation.packages.spridn recoveredValue607 = recoveredValue606;
                                       java.lang.Object recoveredValue608 = null;
                                       int recoveredValue609 = ((com.spire.presentation.packages.spridn)(recoveredValue607)).spr_u2339_();
                                       if (recoveredValue609 <= 0) {
                                          com.spire.presentation.packages.sprlem recoveredValue610 = com.spire.presentation.packages.sprdl.spr_u233C_;
                                          boolean recoveredValue611 = ((com.spire.presentation.packages.sprlem)(recoveredValue604)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue610));
                                          if ((recoveredValue611 ? 1 : 0) == 0) {
                                             com.spire.presentation.packages.sprlem recoveredValue612 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                             boolean recoveredValue613 = ((com.spire.presentation.packages.sprlem)(recoveredValue604)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue612));
                                             if ((recoveredValue613 ? 1 : 0) == 0) {
                                                java.lang.String recoveredValue614 = (java.lang.String)(recoveredValue582);
                                                com.spire.presentation.packages.sproug recoveredValue615 = (com.spire.presentation.packages.sproug)(recoveredValue583);
                                                recoveredValue582 = recoveredValue614;
                                                recoveredValue583 = recoveredValue615;
                                                continue looprecoveredValue584;
                                             } else {
                                                com.spire.presentation.packages.sproug recoveredValue616 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue608));
                                                com.spire.presentation.packages.sproug recoveredValue617 = recoveredValue616;
                                                java.lang.String recoveredValue618 = (java.lang.String)(recoveredValue582);
                                                com.spire.presentation.packages.sproug recoveredValue619 = (com.spire.presentation.packages.sproug)(recoveredValue617);
                                                recoveredValue582 = recoveredValue618;
                                                recoveredValue583 = recoveredValue619;
                                                continue looprecoveredValue584;
                                             }
                                          } else {
                                             com.spire.presentation.packages.sprfcn recoveredValue620 = (com.spire.presentation.packages.sprfcn)((java.lang.Object)(recoveredValue608));
                                             java.lang.String recoveredValue621 = ((com.spire.presentation.packages.sprfcn)(recoveredValue620)).spr_u2327_();
                                             java.lang.String recoveredValue622 = recoveredValue621;
                                             com.spire.presentation.packages.sprzej recoveredValue623 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                                             ((com.spire.presentation.packages.sprzej)(recoveredValue623)).spr_u2530__u2031_((java.lang.String)(recoveredValue622), (java.lang.Object)(recoveredValue574));
                                             java.lang.String recoveredValue624 = (java.lang.String)(recoveredValue622);
                                             com.spire.presentation.packages.sproug recoveredValue625 = (com.spire.presentation.packages.sproug)(recoveredValue583);
                                             recoveredValue582 = recoveredValue624;
                                             recoveredValue583 = recoveredValue625;
                                             continue looprecoveredValue584;
                                          }
                                       } else {
                                          com.spire.presentation.packages.sprco recoveredValue626 = ((com.spire.presentation.packages.spridn)(recoveredValue607)).spr_u2026__u222B_((int)(0));
                                          com.spire.presentation.packages.sprxgf recoveredValue627 = (com.spire.presentation.packages.sprxgf)((java.lang.Object)(recoveredValue626));
                                          com.spire.presentation.packages.sprxgf recoveredValue628 = recoveredValue627;
                                          com.spire.presentation.packages.sprco recoveredValue629 = ((com.spire.presentation.packages.sprof)(recoveredValue576)).spr_u25CD__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue604));
                                          com.spire.presentation.packages.sprco recoveredValue630 = recoveredValue629;
                                          if (recoveredValue629 == null) {
                                             ((com.spire.presentation.packages.sprof)(recoveredValue576)).spr_u215F__uFEFF__u2014_((com.spire.presentation.packages.sprlem)(recoveredValue604), (com.spire.presentation.packages.sprco)(recoveredValue628));
                                             com.spire.presentation.packages.sprlem recoveredValue631 = com.spire.presentation.packages.sprdl.spr_u233C_;
                                             boolean recoveredValue632 = ((com.spire.presentation.packages.sprlem)(recoveredValue604)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue631));
                                             if ((recoveredValue632 ? 1 : 0) == 0) {
                                                com.spire.presentation.packages.sprlem recoveredValue633 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                                boolean recoveredValue634 = ((com.spire.presentation.packages.sprlem)(recoveredValue604)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue633));
                                                if ((recoveredValue634 ? 1 : 0) == 0) {
                                                   java.lang.String recoveredValue635 = (java.lang.String)(recoveredValue582);
                                                   com.spire.presentation.packages.sproug recoveredValue636 = (com.spire.presentation.packages.sproug)(recoveredValue583);
                                                   recoveredValue582 = recoveredValue635;
                                                   recoveredValue583 = recoveredValue636;
                                                   continue looprecoveredValue584;
                                                } else {
                                                   com.spire.presentation.packages.sproug recoveredValue637 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue628));
                                                   com.spire.presentation.packages.sproug recoveredValue638 = recoveredValue637;
                                                   java.lang.String recoveredValue639 = (java.lang.String)(recoveredValue582);
                                                   com.spire.presentation.packages.sproug recoveredValue640 = (com.spire.presentation.packages.sproug)(recoveredValue638);
                                                   recoveredValue582 = recoveredValue639;
                                                   recoveredValue583 = recoveredValue640;
                                                   continue looprecoveredValue584;
                                                }
                                             } else {
                                                com.spire.presentation.packages.sprfcn recoveredValue641 = (com.spire.presentation.packages.sprfcn)((java.lang.Object)(recoveredValue628));
                                                java.lang.String recoveredValue642 = ((com.spire.presentation.packages.sprfcn)(recoveredValue641)).spr_u2327_();
                                                java.lang.String recoveredValue643 = recoveredValue642;
                                                com.spire.presentation.packages.sprzej recoveredValue644 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                                                ((com.spire.presentation.packages.sprzej)(recoveredValue644)).spr_u2530__u2031_((java.lang.String)(recoveredValue643), (java.lang.Object)(recoveredValue574));
                                                java.lang.String recoveredValue645 = (java.lang.String)(recoveredValue643);
                                                com.spire.presentation.packages.sproug recoveredValue646 = (com.spire.presentation.packages.sproug)(recoveredValue583);
                                                recoveredValue582 = recoveredValue645;
                                                recoveredValue583 = recoveredValue646;
                                                continue looprecoveredValue584;
                                             }
                                          } else {
                                             com.spire.presentation.packages.sprxgf recoveredValue647 = ((com.spire.presentation.packages.sprco)(recoveredValue630)).spr_u201C_();
                                             boolean recoveredValue648 = ((com.spire.presentation.packages.sprxgf)(recoveredValue647)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue628));
                                             if (!((recoveredValue648 ? 1 : 0) != 0)) {
                                                java.io.IOException recoveredValue652 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprkyz.spr_u2156__u201C_((java.lang.String)(("*4?%&0?`?/k!/$k%3)84\".,`*4?2\"\">4.`<)?(k$\"&-%9%%4k6*,>%"))))));
                                                throw recoveredValue652;
                                             }
                                             com.spire.presentation.packages.sprlem recoveredValue653 = com.spire.presentation.packages.sprdl.spr_u233C_;
                                             boolean recoveredValue654 = ((com.spire.presentation.packages.sprlem)(recoveredValue604)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue653));
                                             if ((recoveredValue654 ? 1 : 0) == 0) {
                                                com.spire.presentation.packages.sprlem recoveredValue655 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                                boolean recoveredValue656 = ((com.spire.presentation.packages.sprlem)(recoveredValue604)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue655));
                                                if ((recoveredValue656 ? 1 : 0) == 0) {
                                                   java.lang.String recoveredValue657 = (java.lang.String)(recoveredValue582);
                                                   com.spire.presentation.packages.sproug recoveredValue658 = (com.spire.presentation.packages.sproug)(recoveredValue583);
                                                   recoveredValue582 = recoveredValue657;
                                                   recoveredValue583 = recoveredValue658;
                                                   continue looprecoveredValue584;
                                                } else {
                                                   com.spire.presentation.packages.sproug recoveredValue659 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue628));
                                                   com.spire.presentation.packages.sproug recoveredValue660 = recoveredValue659;
                                                   java.lang.String recoveredValue661 = (java.lang.String)(recoveredValue582);
                                                   com.spire.presentation.packages.sproug recoveredValue662 = (com.spire.presentation.packages.sproug)(recoveredValue660);
                                                   recoveredValue582 = recoveredValue661;
                                                   recoveredValue583 = recoveredValue662;
                                                   continue looprecoveredValue584;
                                                }
                                             } else {
                                                com.spire.presentation.packages.sprfcn recoveredValue663 = (com.spire.presentation.packages.sprfcn)((java.lang.Object)(recoveredValue628));
                                                java.lang.String recoveredValue664 = ((com.spire.presentation.packages.sprfcn)(recoveredValue663)).spr_u2327_();
                                                java.lang.String recoveredValue665 = recoveredValue664;
                                                com.spire.presentation.packages.sprzej recoveredValue666 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                                                ((com.spire.presentation.packages.sprzej)(recoveredValue666)).spr_u2530__u2031_((java.lang.String)(recoveredValue665), (java.lang.Object)(recoveredValue574));
                                                java.lang.String recoveredValue667 = (java.lang.String)(recoveredValue665);
                                                com.spire.presentation.packages.sproug recoveredValue668 = (com.spire.presentation.packages.sproug)(recoveredValue583);
                                                recoveredValue582 = recoveredValue667;
                                                recoveredValue583 = recoveredValue668;
                                                continue looprecoveredValue584;
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           } else {
                              ((java.util.Vector)(recoveredValue30)).addElement((java.lang.Object)(recoveredValue459));
                              int recoveredValue669 = recoveredValue449 + (1);
                              int recoveredValue670 = (int)(recoveredValue669);
                              int recoveredValue671 = (int)(recoveredValue669);
                              recoveredValue449 = recoveredValue670;
                              recoveredValue450 = recoveredValue671;
                              continue looprecoveredValue451;
                           }
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.spruom recoveredValue672 = recoveredValue394[recoveredValue398];
                  com.spire.presentation.packages.sprco recoveredValue673 = ((com.spire.presentation.packages.spruom)(recoveredValue672)).spr_uFE34__uFEFF__u2014_();
                  com.spire.presentation.packages.sproug recoveredValue674 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue673));
                  com.spire.presentation.packages.sproug recoveredValue675 = recoveredValue674;
                  byte[] recoveredValue676 = ((com.spire.presentation.packages.sproug)(recoveredValue674)).spr_u222D__u21C6_();
                  com.spire.presentation.packages.sprszm recoveredValue677 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue676));
                  com.spire.presentation.packages.sprszm recoveredValue678 = recoveredValue677;
                  int recoveredValue679 = 0;
                  int recoveredValue681 = (int)(recoveredValue397);
                  int recoveredValue682 = (int)(recoveredValue679);
                  int recoveredValue683 = (int)(0);
                  int recoveredValue860;
                  loopExitrecoveredValue680: {
            looprecoveredValue684: while (true) {
                     int recoveredValue685 = ((com.spire.presentation.packages.sprszm)(recoveredValue678)).spr_u2339_();
                     if (recoveredValue683 == recoveredValue685) {
                        recoveredValue860 = (int)(recoveredValue681);
                        break loopExitrecoveredValue680;
                     } else {
                        com.spire.presentation.packages.sprco recoveredValue687 = ((com.spire.presentation.packages.sprszm)(recoveredValue678)).spr_u2026__u222B_((int)(recoveredValue682));
                        com.spire.presentation.packages.sprkam recoveredValue688 = com.spire.presentation.packages.sprkam.spr_u2531__u201C_((java.lang.Object)(recoveredValue687));
                        com.spire.presentation.packages.sprkam recoveredValue689 = recoveredValue688;
                        com.spire.presentation.packages.sprlem recoveredValue690 = ((com.spire.presentation.packages.sprkam)(recoveredValue688)).spr_u258C__u21C7_();
                        com.spire.presentation.packages.sprlem recoveredValue691 = com.spire.presentation.packages.sprdl.spr_u322B__u20E1_;
                        boolean recoveredValue692 = ((com.spire.presentation.packages.sprlem)(recoveredValue690)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue691));
                        if ((recoveredValue692 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprlem recoveredValue693 = ((com.spire.presentation.packages.sprkam)(recoveredValue689)).spr_u258C__u21C7_();
                           com.spire.presentation.packages.sprlem recoveredValue694 = com.spire.presentation.packages.sprdl.spr_u250F_;
                           boolean recoveredValue695 = ((com.spire.presentation.packages.sprlem)(recoveredValue693)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue694));
                           joinrecoveredValue696: {
                     if ((recoveredValue695 ? 1 : 0) == 0) {
                              java.io.PrintStream recoveredValue697 = java.lang.System.out;
                              java.lang.StringBuilder recoveredValue699 = new java.lang.StringBuilder();
                              java.lang.String recoveredValue700 = "I\u0010X\u001aMHE\u0006\f\fM\u001cMH";
                              java.lang.String recoveredValue701 = com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(recoveredValue700));
                              java.lang.StringBuilder recoveredValue702 = ((java.lang.StringBuilder)(recoveredValue699)).insert((int)(0), (java.lang.String)(recoveredValue701));
                              com.spire.presentation.packages.sprlem recoveredValue703 = ((com.spire.presentation.packages.sprkam)(recoveredValue689)).spr_u258C__u21C7_();
                              java.lang.StringBuilder recoveredValue704 = ((java.lang.StringBuilder)(recoveredValue702)).append((java.lang.Object)(recoveredValue703));
                              java.lang.String recoveredValue705 = ((java.lang.StringBuilder)(recoveredValue704)).toString();
                              ((java.io.PrintStream)(recoveredValue697)).println((java.lang.String)(recoveredValue705));
                              java.io.PrintStream recoveredValue706 = java.lang.System.out;
                              java.lang.String recoveredValue707 = com.spire.presentation.packages.spregm.spr_u251D__u21C7_((java.lang.Object)(recoveredValue689));
                              ((java.io.PrintStream)(recoveredValue706)).println((java.lang.String)(recoveredValue707));
                              
                              break joinrecoveredValue696;
                           } else {
                              ((java.util.Vector)(recoveredValue30)).addElement((java.lang.Object)(recoveredValue689));
                              
                              break joinrecoveredValue696;
                           }
                           }
                           int recoveredValue710 = recoveredValue682 + (1);
                           int recoveredValue711 = (int)(recoveredValue681);
                           int recoveredValue712 = (int)(recoveredValue710);
                           int recoveredValue713 = (int)(recoveredValue710);
                           recoveredValue681 = recoveredValue711;
                           recoveredValue682 = recoveredValue712;
                           recoveredValue683 = recoveredValue713;
                           continue looprecoveredValue684;
                        } else {
                           com.spire.presentation.packages.sprco recoveredValue714 = ((com.spire.presentation.packages.sprkam)(recoveredValue689)).spr_u252C__u203B_();
                           com.spire.presentation.packages.sprllm recoveredValue715 = com.spire.presentation.packages.sprllm.spr_u2531__u201C_((java.lang.Object)(recoveredValue714));
                           com.spire.presentation.packages.sprllm recoveredValue716 = recoveredValue715;
                           com.spire.presentation.packages.sprddm recoveredValue717 = ((com.spire.presentation.packages.sprllm)(recoveredValue716)).spr_u2594__u21C7_();
                           byte[] recoveredValue718 = ((com.spire.presentation.packages.sprllm)(recoveredValue716)).spr_u06E9__u21C6_();
                           java.security.PrivateKey recoveredValue719 = ((com.spire.presentation.packages.spreej)(this)).spr_u201D__u233E_((com.spire.presentation.packages.sprddm)(recoveredValue717), (byte[])(recoveredValue718), (char[])(arg1), (boolean)(((recoveredValue109 & 1) != 0)));
                           java.security.PrivateKey recoveredValue720 = recoveredValue719;
                           java.lang.Object recoveredValue721 = null;
                           java.lang.Object recoveredValue722 = null;
                           com.spire.presentation.packages.spridn recoveredValue723 = ((com.spire.presentation.packages.sprkam)(recoveredValue689)).spr_u224B__u21C6_();
                           if (recoveredValue723 == null) {
                              int recoveredValue739;
                              joinrecoveredValue724: {
                        if (recoveredValue722 == null) {
                                 int recoveredValue725 = 1;
                                 com.spire.presentation.packages.sprzej recoveredValue726 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                                 java.lang.String recoveredValue727 = ">.&!9+.$";
                                 java.lang.String recoveredValue728 = com.spire.presentation.packages.sprkyz.spr_u2156__u201C_((java.lang.String)(recoveredValue727));
                                 ((com.spire.presentation.packages.sprzej)(recoveredValue726)).spr_u2530__u2031_((java.lang.String)(recoveredValue728), (java.lang.Object)(recoveredValue720));
                                 recoveredValue739 = (int)(recoveredValue725);
                                 break joinrecoveredValue724;
                              } else {
                                 java.lang.String recoveredValue733 = new java.lang.String((byte[])((com.spire.presentation.packages.sprfqe.spr_u251C__u201D_((byte[])((((com.spire.presentation.packages.sproug)(recoveredValue722)).spr_u222D__u21C6_()))))));
                                 java.lang.String recoveredValue734 = recoveredValue733;
                                 if (recoveredValue721 != null) {
                                    com.spire.presentation.packages.sprzej recoveredValue735 = ((com.spire.presentation.packages.spreej)(this)).spr_u322F__u20E0_;
                                    ((com.spire.presentation.packages.sprzej)(recoveredValue735)).spr_u2530__u2031_((java.lang.String)((java.lang.String)(recoveredValue721)), (java.lang.Object)(recoveredValue734));
                                    recoveredValue739 = (int)(recoveredValue681);
                                    break joinrecoveredValue724;
                                 } else {
                                    com.spire.presentation.packages.sprzej recoveredValue737 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                                    ((com.spire.presentation.packages.sprzej)(recoveredValue737)).spr_u2530__u2031_((java.lang.String)(recoveredValue734), (java.lang.Object)(recoveredValue720));
                                    recoveredValue739 = (int)(recoveredValue681);
                                    break joinrecoveredValue724;
                                 }
                              }
                              }
                              int recoveredValue740 = recoveredValue682 + (1);
                              int recoveredValue741 = (int)(recoveredValue739);
                              int recoveredValue742 = (int)(recoveredValue740);
                              int recoveredValue743 = (int)(recoveredValue740);
                              recoveredValue681 = recoveredValue741;
                              recoveredValue682 = recoveredValue742;
                              recoveredValue683 = recoveredValue743;
                              continue looprecoveredValue684;
                           } else {
                              com.spire.presentation.packages.spridn recoveredValue744 = ((com.spire.presentation.packages.sprkam)(recoveredValue689)).spr_u224B__u21C6_();
                              java.util.Enumeration recoveredValue745 = ((com.spire.presentation.packages.spridn)(recoveredValue744)).spr_u2532__u222B_();
                              java.util.Enumeration recoveredValue746 = recoveredValue745;
                              java.lang.String recoveredValue747 = (java.lang.String)((java.lang.String)(recoveredValue721));
                              com.spire.presentation.packages.sproug recoveredValue748 = (com.spire.presentation.packages.sproug)((com.spire.presentation.packages.sproug)(recoveredValue722));
                              looprecoveredValue749: while (true) {
                                 boolean recoveredValue750 = ((java.util.Enumeration)(recoveredValue746)).hasMoreElements();
                                 if ((recoveredValue750 ? 1 : 0) == 0) {
                                    int recoveredValue766;
                                    joinrecoveredValue751: {
                              if (recoveredValue748 == null) {
                                       int recoveredValue752 = 1;
                                       com.spire.presentation.packages.sprzej recoveredValue753 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                                       java.lang.String recoveredValue754 = ">.&!9+.$";
                                       java.lang.String recoveredValue755 = com.spire.presentation.packages.sprkyz.spr_u2156__u201C_((java.lang.String)(recoveredValue754));
                                       ((com.spire.presentation.packages.sprzej)(recoveredValue753)).spr_u2530__u2031_((java.lang.String)(recoveredValue755), (java.lang.Object)(recoveredValue720));
                                       recoveredValue766 = (int)(recoveredValue752);
                                       break joinrecoveredValue751;
                                    } else {
                                       java.lang.String recoveredValue760 = new java.lang.String((byte[])((com.spire.presentation.packages.sprfqe.spr_u251C__u201D_((byte[])((((com.spire.presentation.packages.sproug)(recoveredValue748)).spr_u222D__u21C6_()))))));
                                       java.lang.String recoveredValue761 = recoveredValue760;
                                       if (recoveredValue747 != null) {
                                          com.spire.presentation.packages.sprzej recoveredValue762 = ((com.spire.presentation.packages.spreej)(this)).spr_u322F__u20E0_;
                                          ((com.spire.presentation.packages.sprzej)(recoveredValue762)).spr_u2530__u2031_((java.lang.String)(recoveredValue747), (java.lang.Object)(recoveredValue761));
                                          recoveredValue766 = (int)(recoveredValue681);
                                          break joinrecoveredValue751;
                                       } else {
                                          com.spire.presentation.packages.sprzej recoveredValue764 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                                          ((com.spire.presentation.packages.sprzej)(recoveredValue764)).spr_u2530__u2031_((java.lang.String)(recoveredValue761), (java.lang.Object)(recoveredValue720));
                                          recoveredValue766 = (int)(recoveredValue681);
                                          break joinrecoveredValue751;
                                       }
                                    }
                                    }
                                    int recoveredValue767 = recoveredValue682 + (1);
                                    int recoveredValue768 = (int)(recoveredValue766);
                                    int recoveredValue769 = (int)(recoveredValue767);
                                    int recoveredValue770 = (int)(recoveredValue767);
                                    recoveredValue681 = recoveredValue768;
                                    recoveredValue682 = recoveredValue769;
                                    recoveredValue683 = recoveredValue770;
                                    continue looprecoveredValue684;
                                 } else {
                                    java.lang.Object recoveredValue771 = ((java.util.Enumeration)(recoveredValue746)).nextElement();
                                    com.spire.presentation.packages.sprszm recoveredValue772 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue771));
                                    com.spire.presentation.packages.sprszm recoveredValue773 = recoveredValue772;
                                    com.spire.presentation.packages.sprco recoveredValue774 = ((com.spire.presentation.packages.sprszm)(recoveredValue772)).spr_u2026__u222B_((int)(0));
                                    com.spire.presentation.packages.sprlem recoveredValue775 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue774));
                                    com.spire.presentation.packages.sprlem recoveredValue776 = recoveredValue775;
                                    com.spire.presentation.packages.sprco recoveredValue777 = ((com.spire.presentation.packages.sprszm)(recoveredValue773)).spr_u2026__u222B_((int)(1));
                                    com.spire.presentation.packages.spridn recoveredValue778 = (com.spire.presentation.packages.spridn)((java.lang.Object)(recoveredValue777));
                                    com.spire.presentation.packages.spridn recoveredValue779 = recoveredValue778;
                                    java.lang.Object recoveredValue780 = null;
                                    int recoveredValue781 = ((com.spire.presentation.packages.spridn)(recoveredValue779)).spr_u2339_();
                                    if (recoveredValue781 <= 0) {
                                       com.spire.presentation.packages.sprlem recoveredValue782 = com.spire.presentation.packages.sprdl.spr_u233C_;
                                       boolean recoveredValue783 = ((com.spire.presentation.packages.sprlem)(recoveredValue776)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue782));
                                       if ((recoveredValue783 ? 1 : 0) == 0) {
                                          com.spire.presentation.packages.sprlem recoveredValue784 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                          boolean recoveredValue785 = ((com.spire.presentation.packages.sprlem)(recoveredValue776)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue784));
                                          if ((recoveredValue785 ? 1 : 0) == 0) {
                                             java.lang.String recoveredValue786 = (java.lang.String)(recoveredValue747);
                                             com.spire.presentation.packages.sproug recoveredValue787 = (com.spire.presentation.packages.sproug)(recoveredValue748);
                                             recoveredValue747 = recoveredValue786;
                                             recoveredValue748 = recoveredValue787;
                                             continue looprecoveredValue749;
                                          } else {
                                             com.spire.presentation.packages.sproug recoveredValue788 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue780));
                                             com.spire.presentation.packages.sproug recoveredValue789 = recoveredValue788;
                                             java.lang.String recoveredValue790 = (java.lang.String)(recoveredValue747);
                                             com.spire.presentation.packages.sproug recoveredValue791 = (com.spire.presentation.packages.sproug)(recoveredValue789);
                                             recoveredValue747 = recoveredValue790;
                                             recoveredValue748 = recoveredValue791;
                                             continue looprecoveredValue749;
                                          }
                                       } else {
                                          com.spire.presentation.packages.sprfcn recoveredValue792 = (com.spire.presentation.packages.sprfcn)((java.lang.Object)(recoveredValue780));
                                          java.lang.String recoveredValue793 = ((com.spire.presentation.packages.sprfcn)(recoveredValue792)).spr_u2327_();
                                          java.lang.String recoveredValue794 = recoveredValue793;
                                          com.spire.presentation.packages.sprzej recoveredValue795 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                                          ((com.spire.presentation.packages.sprzej)(recoveredValue795)).spr_u2530__u2031_((java.lang.String)(recoveredValue794), (java.lang.Object)(recoveredValue720));
                                          java.lang.String recoveredValue796 = (java.lang.String)(recoveredValue794);
                                          com.spire.presentation.packages.sproug recoveredValue797 = (com.spire.presentation.packages.sproug)(recoveredValue748);
                                          recoveredValue747 = recoveredValue796;
                                          recoveredValue748 = recoveredValue797;
                                          continue looprecoveredValue749;
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprco recoveredValue798 = ((com.spire.presentation.packages.spridn)(recoveredValue779)).spr_u2026__u222B_((int)(0));
                                       com.spire.presentation.packages.sprxgf recoveredValue799 = (com.spire.presentation.packages.sprxgf)((java.lang.Object)(recoveredValue798));
                                       com.spire.presentation.packages.sprxgf recoveredValue800 = recoveredValue799;
                                       boolean recoveredValue801 = ((java.lang.Object)(recoveredValue720) instanceof com.spire.presentation.packages.sprof);
                                       if ((recoveredValue801 ? 1 : 0) == 0) {
                                          com.spire.presentation.packages.sprlem recoveredValue802 = com.spire.presentation.packages.sprdl.spr_u233C_;
                                          boolean recoveredValue803 = ((com.spire.presentation.packages.sprlem)(recoveredValue776)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue802));
                                          if ((recoveredValue803 ? 1 : 0) == 0) {
                                             com.spire.presentation.packages.sprlem recoveredValue804 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                             boolean recoveredValue805 = ((com.spire.presentation.packages.sprlem)(recoveredValue776)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue804));
                                             if ((recoveredValue805 ? 1 : 0) == 0) {
                                                java.lang.String recoveredValue806 = (java.lang.String)(recoveredValue747);
                                                com.spire.presentation.packages.sproug recoveredValue807 = (com.spire.presentation.packages.sproug)(recoveredValue748);
                                                recoveredValue747 = recoveredValue806;
                                                recoveredValue748 = recoveredValue807;
                                                continue looprecoveredValue749;
                                             } else {
                                                com.spire.presentation.packages.sproug recoveredValue808 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue800));
                                                com.spire.presentation.packages.sproug recoveredValue809 = recoveredValue808;
                                                java.lang.String recoveredValue810 = (java.lang.String)(recoveredValue747);
                                                com.spire.presentation.packages.sproug recoveredValue811 = (com.spire.presentation.packages.sproug)(recoveredValue809);
                                                recoveredValue747 = recoveredValue810;
                                                recoveredValue748 = recoveredValue811;
                                                continue looprecoveredValue749;
                                             }
                                          } else {
                                             com.spire.presentation.packages.sprfcn recoveredValue812 = (com.spire.presentation.packages.sprfcn)((java.lang.Object)(recoveredValue800));
                                             java.lang.String recoveredValue813 = ((com.spire.presentation.packages.sprfcn)(recoveredValue812)).spr_u2327_();
                                             java.lang.String recoveredValue814 = recoveredValue813;
                                             com.spire.presentation.packages.sprzej recoveredValue815 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                                             ((com.spire.presentation.packages.sprzej)(recoveredValue815)).spr_u2530__u2031_((java.lang.String)(recoveredValue814), (java.lang.Object)(recoveredValue720));
                                             java.lang.String recoveredValue816 = (java.lang.String)(recoveredValue814);
                                             com.spire.presentation.packages.sproug recoveredValue817 = (com.spire.presentation.packages.sproug)(recoveredValue748);
                                             recoveredValue747 = recoveredValue816;
                                             recoveredValue748 = recoveredValue817;
                                             continue looprecoveredValue749;
                                          }
                                       } else {
                                          com.spire.presentation.packages.sprof recoveredValue818 = (com.spire.presentation.packages.sprof)((java.lang.Object)(recoveredValue720));
                                          com.spire.presentation.packages.sprof recoveredValue819 = recoveredValue818;
                                          com.spire.presentation.packages.sprco recoveredValue820 = ((com.spire.presentation.packages.sprof)(recoveredValue818)).spr_u25CD__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue776));
                                          com.spire.presentation.packages.sprco recoveredValue821 = recoveredValue820;
                                          if (recoveredValue820 == null) {
                                             ((com.spire.presentation.packages.sprof)(recoveredValue819)).spr_u215F__uFEFF__u2014_((com.spire.presentation.packages.sprlem)(recoveredValue776), (com.spire.presentation.packages.sprco)(recoveredValue800));
                                             com.spire.presentation.packages.sprlem recoveredValue822 = com.spire.presentation.packages.sprdl.spr_u233C_;
                                             boolean recoveredValue823 = ((com.spire.presentation.packages.sprlem)(recoveredValue776)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue822));
                                             if ((recoveredValue823 ? 1 : 0) == 0) {
                                                com.spire.presentation.packages.sprlem recoveredValue824 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                                boolean recoveredValue825 = ((com.spire.presentation.packages.sprlem)(recoveredValue776)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue824));
                                                if ((recoveredValue825 ? 1 : 0) == 0) {
                                                   java.lang.String recoveredValue826 = (java.lang.String)(recoveredValue747);
                                                   com.spire.presentation.packages.sproug recoveredValue827 = (com.spire.presentation.packages.sproug)(recoveredValue748);
                                                   recoveredValue747 = recoveredValue826;
                                                   recoveredValue748 = recoveredValue827;
                                                   continue looprecoveredValue749;
                                                } else {
                                                   com.spire.presentation.packages.sproug recoveredValue828 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue800));
                                                   com.spire.presentation.packages.sproug recoveredValue829 = recoveredValue828;
                                                   java.lang.String recoveredValue830 = (java.lang.String)(recoveredValue747);
                                                   com.spire.presentation.packages.sproug recoveredValue831 = (com.spire.presentation.packages.sproug)(recoveredValue829);
                                                   recoveredValue747 = recoveredValue830;
                                                   recoveredValue748 = recoveredValue831;
                                                   continue looprecoveredValue749;
                                                }
                                             } else {
                                                com.spire.presentation.packages.sprfcn recoveredValue832 = (com.spire.presentation.packages.sprfcn)((java.lang.Object)(recoveredValue800));
                                                java.lang.String recoveredValue833 = ((com.spire.presentation.packages.sprfcn)(recoveredValue832)).spr_u2327_();
                                                java.lang.String recoveredValue834 = recoveredValue833;
                                                com.spire.presentation.packages.sprzej recoveredValue835 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                                                ((com.spire.presentation.packages.sprzej)(recoveredValue835)).spr_u2530__u2031_((java.lang.String)(recoveredValue834), (java.lang.Object)(recoveredValue720));
                                                java.lang.String recoveredValue836 = (java.lang.String)(recoveredValue834);
                                                com.spire.presentation.packages.sproug recoveredValue837 = (com.spire.presentation.packages.sproug)(recoveredValue748);
                                                recoveredValue747 = recoveredValue836;
                                                recoveredValue748 = recoveredValue837;
                                                continue looprecoveredValue749;
                                             }
                                          } else {
                                             com.spire.presentation.packages.sprxgf recoveredValue838 = ((com.spire.presentation.packages.sprco)(recoveredValue821)).spr_u201C_();
                                             boolean recoveredValue839 = ((com.spire.presentation.packages.sprxgf)(recoveredValue838)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue800));
                                             if (!((recoveredValue839 ? 1 : 0) != 0)) {
                                                java.io.IOException recoveredValue843 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(("M\u001cX\rA\u0018XHX\u0007\f\tH\f\f\rT\u0001_\u001cE\u0006KHM\u001cX\u001aE\nY\u001cIH[\u0001X\u0000\f\fE\u000eJ\r^\rB\u001c\f\u001eM\u0004Y\r"))))));
                                                throw recoveredValue843;
                                             }
                                             com.spire.presentation.packages.sprlem recoveredValue844 = com.spire.presentation.packages.sprdl.spr_u233C_;
                                             boolean recoveredValue845 = ((com.spire.presentation.packages.sprlem)(recoveredValue776)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue844));
                                             if ((recoveredValue845 ? 1 : 0) == 0) {
                                                com.spire.presentation.packages.sprlem recoveredValue846 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                                boolean recoveredValue847 = ((com.spire.presentation.packages.sprlem)(recoveredValue776)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue846));
                                                if ((recoveredValue847 ? 1 : 0) == 0) {
                                                   java.lang.String recoveredValue848 = (java.lang.String)(recoveredValue747);
                                                   com.spire.presentation.packages.sproug recoveredValue849 = (com.spire.presentation.packages.sproug)(recoveredValue748);
                                                   recoveredValue747 = recoveredValue848;
                                                   recoveredValue748 = recoveredValue849;
                                                   continue looprecoveredValue749;
                                                } else {
                                                   com.spire.presentation.packages.sproug recoveredValue850 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue800));
                                                   com.spire.presentation.packages.sproug recoveredValue851 = recoveredValue850;
                                                   java.lang.String recoveredValue852 = (java.lang.String)(recoveredValue747);
                                                   com.spire.presentation.packages.sproug recoveredValue853 = (com.spire.presentation.packages.sproug)(recoveredValue851);
                                                   recoveredValue747 = recoveredValue852;
                                                   recoveredValue748 = recoveredValue853;
                                                   continue looprecoveredValue749;
                                                }
                                             } else {
                                                com.spire.presentation.packages.sprfcn recoveredValue854 = (com.spire.presentation.packages.sprfcn)((java.lang.Object)(recoveredValue800));
                                                java.lang.String recoveredValue855 = ((com.spire.presentation.packages.sprfcn)(recoveredValue854)).spr_u2327_();
                                                java.lang.String recoveredValue856 = recoveredValue855;
                                                com.spire.presentation.packages.sprzej recoveredValue857 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                                                ((com.spire.presentation.packages.sprzej)(recoveredValue857)).spr_u2530__u2031_((java.lang.String)(recoveredValue856), (java.lang.Object)(recoveredValue720));
                                                java.lang.String recoveredValue858 = (java.lang.String)(recoveredValue856);
                                                com.spire.presentation.packages.sproug recoveredValue859 = (com.spire.presentation.packages.sproug)(recoveredValue748);
                                                recoveredValue747 = recoveredValue858;
                                                recoveredValue748 = recoveredValue859;
                                                continue looprecoveredValue749;
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
                  }
                  int recoveredValue861 = recoveredValue398 + (1);
                  int recoveredValue862 = (int)(recoveredValue860);
                  int recoveredValue863 = (int)(recoveredValue861);
                  int recoveredValue864 = (int)(recoveredValue861);
                  recoveredValue397 = recoveredValue862;
                  recoveredValue398 = recoveredValue863;
                  recoveredValue399 = recoveredValue864;
                  continue looprecoveredValue400;
               }
            }
         }
         }
         com.spire.presentation.packages.sprzej recoveredValue867 = new com.spire.presentation.packages.sprzej((com.spire.presentation.packages.sprgcj)(null));
         ((com.spire.presentation.packages.spreej)(this)).spr_u2579__uFEFF__u2014_ = recoveredValue867;
         java.util.Hashtable recoveredValue869 = new java.util.Hashtable();
         ((com.spire.presentation.packages.spreej)(this)).spr_u2018_ = recoveredValue869;
         java.util.Hashtable recoveredValue871 = new java.util.Hashtable();
         ((com.spire.presentation.packages.spreej)(this)).spr_u2020_ = recoveredValue871;
         int recoveredValue872 = 0;
         int recoveredValue873 = (int)(recoveredValue872);
         int recoveredValue874 = (int)(0);
         looprecoveredValue875: while (true) {
            int recoveredValue876 = ((java.util.Vector)(recoveredValue30)).size();
            if (recoveredValue874 == recoveredValue876) {
               return;
            } else {
               java.lang.Object recoveredValue877 = ((java.util.Vector)(recoveredValue30)).elementAt((int)(recoveredValue873));
               com.spire.presentation.packages.sprkam recoveredValue878 = (com.spire.presentation.packages.sprkam)((java.lang.Object)(recoveredValue877));
               com.spire.presentation.packages.sprkam recoveredValue879 = recoveredValue878;
               com.spire.presentation.packages.sprco recoveredValue880 = ((com.spire.presentation.packages.sprkam)(recoveredValue878)).spr_u252C__u203B_();
               com.spire.presentation.packages.sprtom recoveredValue881 = com.spire.presentation.packages.sprtom.spr_u2531__u201C_((java.lang.Object)(recoveredValue880));
               com.spire.presentation.packages.sprtom recoveredValue882 = recoveredValue881;
               com.spire.presentation.packages.sprlem recoveredValue883 = ((com.spire.presentation.packages.sprtom)(recoveredValue881)).spr_u2500__u21C6_();
               com.spire.presentation.packages.sprlem recoveredValue884 = com.spire.presentation.packages.sprdl.spr_u2449_;
               boolean recoveredValue885 = ((com.spire.presentation.packages.sprlem)(recoveredValue883)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue884));
               if (!((recoveredValue885 ? 1 : 0) != 0)) {
                  java.lang.RuntimeException recoveredValue895 = new java.lang.RuntimeException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(("y\u0006_\u001d\\\u0018C\u001aX\rHHO\r^\u001cE\u000eE\u000bM\u001cIHX\u0011\\\r\u0016H"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprtom)(recoveredValue882)).spr_u2500__u21C6_())))))).toString())));
                  throw recoveredValue895;
               }
               java.security.cert.Certificate recoveredValue911;
               java.io.ByteArrayInputStream recoveredValue912;
               tryExitrecoveredValue896: {
         try {
                  java.io.ByteArrayInputStream recoveredValue901 = new java.io.ByteArrayInputStream((byte[])((((com.spire.presentation.packages.sproug)(((com.spire.presentation.packages.sproug)((java.lang.Object)((((com.spire.presentation.packages.sprtom)(recoveredValue882)).spr_u2501__u21C7_())))))).spr_u222D__u21C6_())));
                  java.io.ByteArrayInputStream recoveredValue902 = recoveredValue901;
                  java.security.cert.CertificateFactory recoveredValue903 = ((com.spire.presentation.packages.spreej)(this)).spr_u2031_;
                  java.security.cert.Certificate recoveredValue904 = ((java.security.cert.CertificateFactory)(recoveredValue903)).generateCertificate((java.io.InputStream)(recoveredValue902));
                  java.security.cert.Certificate recoveredValue905 = recoveredValue904;
                  recoveredValue911 = (java.security.cert.Certificate)(recoveredValue905);
         recoveredValue912 = (java.io.ByteArrayInputStream)(recoveredValue902);
                  break tryExitrecoveredValue896;
               } catch (java.lang.Exception recoveredValue907) {
                  java.lang.RuntimeException recoveredValue910 = new java.lang.RuntimeException((java.lang.String)((((java.lang.Exception)(recoveredValue907)).toString())));
                  throw recoveredValue910;
               }
               }
               java.lang.Object recoveredValue913 = null;
               java.lang.Object recoveredValue914 = null;
               com.spire.presentation.packages.spridn recoveredValue915 = ((com.spire.presentation.packages.sprkam)(recoveredValue879)).spr_u224B__u21C6_();
               if (recoveredValue915 == null) {
                  java.util.Hashtable recoveredValue916 = ((com.spire.presentation.packages.spreej)(this)).spr_u2018_;
                  com.spire.presentation.packages.sprpej recoveredValue919 = new com.spire.presentation.packages.sprpej((com.spire.presentation.packages.spreej)(this), (java.security.PublicKey)((((java.security.cert.Certificate)(recoveredValue911)).getPublicKey())));
                  java.lang.Object recoveredValue920 = ((java.util.Hashtable)(recoveredValue916)).put((java.lang.Object)(recoveredValue919), (java.lang.Object)(recoveredValue911));
                  joinrecoveredValue921: {
            if (recoveredValue865 == 0) {
                     joinrecoveredValue922: {
               if (recoveredValue913 == null) {
                        
                        break joinrecoveredValue922;
                     } else {
                        java.lang.String recoveredValue927 = new java.lang.String((byte[])((com.spire.presentation.packages.sprfqe.spr_u251C__u201D_((byte[])((((com.spire.presentation.packages.sproug)(recoveredValue913)).spr_u222D__u21C6_()))))));
                        java.lang.String recoveredValue928 = recoveredValue927;
                        java.util.Hashtable recoveredValue929 = ((com.spire.presentation.packages.spreej)(this)).spr_u2020_;
                        java.lang.Object recoveredValue930 = ((java.util.Hashtable)(recoveredValue929)).put((java.lang.Object)(recoveredValue928), (java.lang.Object)(recoveredValue911));
                        
                        break joinrecoveredValue922;
                     }
                     }
                     if (recoveredValue914 == null) {
                        
                        break joinrecoveredValue921;
                     } else {
                        com.spire.presentation.packages.sprzej recoveredValue933 = ((com.spire.presentation.packages.spreej)(this)).spr_u2579__uFEFF__u2014_;
                        ((com.spire.presentation.packages.sprzej)(recoveredValue933)).spr_u2530__u2031_((java.lang.String)((java.lang.String)(recoveredValue914)), (java.lang.Object)(recoveredValue911));
                        
                        break joinrecoveredValue921;
                     }
                  } else {
                     java.util.Hashtable recoveredValue935 = ((com.spire.presentation.packages.spreej)(this)).spr_u2020_;
                     boolean recoveredValue936 = ((java.util.Hashtable)(recoveredValue935)).isEmpty();
                     if ((recoveredValue936 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue921;
                     } else {
                        java.lang.String recoveredValue943 = new java.lang.String((byte[])((com.spire.presentation.packages.sprfqe.spr_u251C__u201D_((byte[])((((com.spire.presentation.packages.sprvim)((this.spr_u250F__u2022_((java.security.PublicKey)((((java.security.cert.Certificate)(recoveredValue911)).getPublicKey())))))).spr_u2589__u201C_()))))));
                        java.lang.String recoveredValue944 = recoveredValue943;
                        java.util.Hashtable recoveredValue945 = ((com.spire.presentation.packages.spreej)(this)).spr_u2020_;
                        java.lang.Object recoveredValue946 = ((java.util.Hashtable)(recoveredValue945)).put((java.lang.Object)(recoveredValue944), (java.lang.Object)(recoveredValue911));
                        com.spire.presentation.packages.sprzej recoveredValue947 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                        com.spire.presentation.packages.sprzej recoveredValue948 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                        java.lang.String recoveredValue949 = "Y\u0006A\t^\u0003I\f";
                        java.lang.String recoveredValue950 = com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(recoveredValue949));
                        java.lang.Object recoveredValue951 = ((com.spire.presentation.packages.sprzej)(recoveredValue948)).spr_u252A__u00A9_((java.lang.String)(recoveredValue950));
                        ((com.spire.presentation.packages.sprzej)(recoveredValue947)).spr_u2530__u2031_((java.lang.String)(recoveredValue944), (java.lang.Object)(recoveredValue951));
                        
                        break joinrecoveredValue921;
                     }
                  }
                  }
                  int recoveredValue953 = recoveredValue873 + (1);
                  int recoveredValue954 = (int)(recoveredValue953);
                  int recoveredValue955 = (int)(recoveredValue953);
                  recoveredValue873 = recoveredValue954;
                  recoveredValue874 = recoveredValue955;
                  continue looprecoveredValue875;
               } else {
                  com.spire.presentation.packages.spridn recoveredValue956 = ((com.spire.presentation.packages.sprkam)(recoveredValue879)).spr_u224B__u21C6_();
                  java.util.Enumeration recoveredValue957 = ((com.spire.presentation.packages.spridn)(recoveredValue956)).spr_u2532__u222B_();
                  java.util.Enumeration recoveredValue958 = recoveredValue957;
                  com.spire.presentation.packages.sproug recoveredValue959 = (com.spire.presentation.packages.sproug)((com.spire.presentation.packages.sproug)(recoveredValue913));
                  java.lang.String recoveredValue960 = (java.lang.String)((java.lang.String)(recoveredValue914));
                  looprecoveredValue961: while (true) {
                     java.util.Enumeration recoveredValue962 = (java.util.Enumeration)(recoveredValue958);
                     looprecoveredValue963: while (true) {
                        boolean recoveredValue964 = ((java.util.Enumeration)(recoveredValue962)).hasMoreElements();
                        if ((recoveredValue964 ? 1 : 0) == 0) {
                           java.util.Hashtable recoveredValue965 = ((com.spire.presentation.packages.spreej)(this)).spr_u2018_;
                           com.spire.presentation.packages.sprpej recoveredValue968 = new com.spire.presentation.packages.sprpej((com.spire.presentation.packages.spreej)(this), (java.security.PublicKey)((((java.security.cert.Certificate)(recoveredValue911)).getPublicKey())));
                           java.lang.Object recoveredValue969 = ((java.util.Hashtable)(recoveredValue965)).put((java.lang.Object)(recoveredValue968), (java.lang.Object)(recoveredValue911));
                           joinrecoveredValue970: {
                     if (recoveredValue865 == 0) {
                              joinrecoveredValue971: {
                        if (recoveredValue959 == null) {
                                 
                                 break joinrecoveredValue971;
                              } else {
                                 java.lang.String recoveredValue976 = new java.lang.String((byte[])((com.spire.presentation.packages.sprfqe.spr_u251C__u201D_((byte[])((((com.spire.presentation.packages.sproug)(recoveredValue959)).spr_u222D__u21C6_()))))));
                                 java.lang.String recoveredValue977 = recoveredValue976;
                                 java.util.Hashtable recoveredValue978 = ((com.spire.presentation.packages.spreej)(this)).spr_u2020_;
                                 java.lang.Object recoveredValue979 = ((java.util.Hashtable)(recoveredValue978)).put((java.lang.Object)(recoveredValue977), (java.lang.Object)(recoveredValue911));
                                 
                                 break joinrecoveredValue971;
                              }
                              }
                              if (recoveredValue960 == null) {
                                 
                                 break joinrecoveredValue970;
                              } else {
                                 com.spire.presentation.packages.sprzej recoveredValue982 = ((com.spire.presentation.packages.spreej)(this)).spr_u2579__uFEFF__u2014_;
                                 ((com.spire.presentation.packages.sprzej)(recoveredValue982)).spr_u2530__u2031_((java.lang.String)(recoveredValue960), (java.lang.Object)(recoveredValue911));
                                 
                                 break joinrecoveredValue970;
                              }
                           } else {
                              java.util.Hashtable recoveredValue984 = ((com.spire.presentation.packages.spreej)(this)).spr_u2020_;
                              boolean recoveredValue985 = ((java.util.Hashtable)(recoveredValue984)).isEmpty();
                              if ((recoveredValue985 ? 1 : 0) == 0) {
                                 
                                 break joinrecoveredValue970;
                              } else {
                                 java.lang.String recoveredValue992 = new java.lang.String((byte[])((com.spire.presentation.packages.sprfqe.spr_u251C__u201D_((byte[])((((com.spire.presentation.packages.sprvim)((this.spr_u250F__u2022_((java.security.PublicKey)((((java.security.cert.Certificate)(recoveredValue911)).getPublicKey())))))).spr_u2589__u201C_()))))));
                                 java.lang.String recoveredValue993 = recoveredValue992;
                                 java.util.Hashtable recoveredValue994 = ((com.spire.presentation.packages.spreej)(this)).spr_u2020_;
                                 java.lang.Object recoveredValue995 = ((java.util.Hashtable)(recoveredValue994)).put((java.lang.Object)(recoveredValue993), (java.lang.Object)(recoveredValue911));
                                 com.spire.presentation.packages.sprzej recoveredValue996 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                                 com.spire.presentation.packages.sprzej recoveredValue997 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                                 java.lang.String recoveredValue998 = "Y\u0006A\t^\u0003I\f";
                                 java.lang.String recoveredValue999 = com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(recoveredValue998));
                                 java.lang.Object recoveredValue1000 = ((com.spire.presentation.packages.sprzej)(recoveredValue997)).spr_u252A__u00A9_((java.lang.String)(recoveredValue999));
                                 ((com.spire.presentation.packages.sprzej)(recoveredValue996)).spr_u2530__u2031_((java.lang.String)(recoveredValue993), (java.lang.Object)(recoveredValue1000));
                                 
                                 break joinrecoveredValue970;
                              }
                           }
                           }
                           int recoveredValue1002 = recoveredValue873 + (1);
                           int recoveredValue1003 = (int)(recoveredValue1002);
                           int recoveredValue1004 = (int)(recoveredValue1002);
                           recoveredValue873 = recoveredValue1003;
                           recoveredValue874 = recoveredValue1004;
                           continue looprecoveredValue875;
                        } else {
                           java.lang.Object recoveredValue1005 = ((java.util.Enumeration)(recoveredValue958)).nextElement();
                           com.spire.presentation.packages.sprszm recoveredValue1006 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue1005));
                           com.spire.presentation.packages.sprszm recoveredValue1007 = recoveredValue1006;
                           com.spire.presentation.packages.sprco recoveredValue1008 = ((com.spire.presentation.packages.sprszm)(recoveredValue1006)).spr_u2026__u222B_((int)(0));
                           com.spire.presentation.packages.sprlem recoveredValue1009 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue1008));
                           com.spire.presentation.packages.sprlem recoveredValue1010 = recoveredValue1009;
                           com.spire.presentation.packages.sprco recoveredValue1011 = ((com.spire.presentation.packages.sprszm)(recoveredValue1006)).spr_u2026__u222B_((int)(1));
                           com.spire.presentation.packages.spridn recoveredValue1012 = com.spire.presentation.packages.spridn.spr_u2531__u201C_((java.lang.Object)(recoveredValue1011));
                           com.spire.presentation.packages.spridn recoveredValue1013 = recoveredValue1012;
                           int recoveredValue1014 = ((com.spire.presentation.packages.spridn)(recoveredValue1012)).spr_u2339_();
                           if (recoveredValue1014 <= 0) {
                              com.spire.presentation.packages.sproug recoveredValue1015 = (com.spire.presentation.packages.sproug)(recoveredValue959);
                              java.lang.String recoveredValue1016 = (java.lang.String)(recoveredValue960);
                              recoveredValue959 = recoveredValue1015;
                              recoveredValue960 = recoveredValue1016;
                              continue looprecoveredValue961;
                           } else {
                              com.spire.presentation.packages.sprco recoveredValue1017 = ((com.spire.presentation.packages.spridn)(recoveredValue1013)).spr_u2026__u222B_((int)(0));
                              com.spire.presentation.packages.sprxgf recoveredValue1018 = (com.spire.presentation.packages.sprxgf)((java.lang.Object)(recoveredValue1017));
                              com.spire.presentation.packages.sprxgf recoveredValue1019 = recoveredValue1018;
                              java.lang.Object recoveredValue1020 = null;
                              boolean recoveredValue1021 = ((java.lang.Object)(recoveredValue911) instanceof com.spire.presentation.packages.sprof);
                              if ((recoveredValue1021 ? 1 : 0) == 0) {
                                 com.spire.presentation.packages.sprlem recoveredValue1022 = com.spire.presentation.packages.sprdl.spr_u233C_;
                                 boolean recoveredValue1023 = ((com.spire.presentation.packages.sprlem)(recoveredValue1010)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue1022));
                                 if ((recoveredValue1023 ? 1 : 0) == 0) {
                                    com.spire.presentation.packages.sprlem recoveredValue1024 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                    boolean recoveredValue1025 = ((com.spire.presentation.packages.sprlem)(recoveredValue1010)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue1024));
                                    if ((recoveredValue1025 ? 1 : 0) == 0) {
                                       com.spire.presentation.packages.sproug recoveredValue1026 = (com.spire.presentation.packages.sproug)(recoveredValue959);
                                       java.lang.String recoveredValue1027 = (java.lang.String)(recoveredValue960);
                                       recoveredValue959 = recoveredValue1026;
                                       recoveredValue960 = recoveredValue1027;
                                       continue looprecoveredValue961;
                                    } else {
                                       com.spire.presentation.packages.sproug recoveredValue1028 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue1019));
                                       com.spire.presentation.packages.sproug recoveredValue1029 = recoveredValue1028;
                                       com.spire.presentation.packages.sproug recoveredValue1030 = (com.spire.presentation.packages.sproug)(recoveredValue1029);
                                       java.lang.String recoveredValue1031 = (java.lang.String)(recoveredValue960);
                                       recoveredValue959 = recoveredValue1030;
                                       recoveredValue960 = recoveredValue1031;
                                       continue looprecoveredValue961;
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprfcn recoveredValue1032 = (com.spire.presentation.packages.sprfcn)((java.lang.Object)(recoveredValue1019));
                                    java.lang.String recoveredValue1033 = ((com.spire.presentation.packages.sprfcn)(recoveredValue1032)).spr_u2327_();
                                    java.lang.String recoveredValue1034 = recoveredValue1033;
                                    com.spire.presentation.packages.sproug recoveredValue1035 = (com.spire.presentation.packages.sproug)(recoveredValue959);
                                    java.lang.String recoveredValue1036 = (java.lang.String)(recoveredValue1034);
                                    recoveredValue959 = recoveredValue1035;
                                    recoveredValue960 = recoveredValue1036;
                                    continue looprecoveredValue961;
                                 }
                              } else {
                                 com.spire.presentation.packages.sprof recoveredValue1037 = (com.spire.presentation.packages.sprof)((java.lang.Object)(recoveredValue911));
                                 com.spire.presentation.packages.sprof recoveredValue1038 = recoveredValue1037;
                                 com.spire.presentation.packages.sprco recoveredValue1039 = ((com.spire.presentation.packages.sprof)(recoveredValue1037)).spr_u25CD__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue1010));
                                 com.spire.presentation.packages.sprco recoveredValue1040 = recoveredValue1039;
                                 if (recoveredValue1039 == null) {
                                    int recoveredValue1041 = ((com.spire.presentation.packages.spridn)(recoveredValue1013)).spr_u2339_();
                                    joinrecoveredValue1042: {
                              if (recoveredValue1041 <= 1) {
                                       ((com.spire.presentation.packages.sprof)(recoveredValue1038)).spr_u215F__uFEFF__u2014_((com.spire.presentation.packages.sprlem)(recoveredValue1010), (com.spire.presentation.packages.sprco)(recoveredValue1019));
                                       
                                       break joinrecoveredValue1042;
                                    } else {
                                       ((com.spire.presentation.packages.sprof)(recoveredValue1038)).spr_u215F__uFEFF__u2014_((com.spire.presentation.packages.sprlem)(recoveredValue1010), (com.spire.presentation.packages.sprco)(recoveredValue1013));
                                       
                                       break joinrecoveredValue1042;
                                    }
                                    }
                                    com.spire.presentation.packages.sprlem recoveredValue1045 = com.spire.presentation.packages.sprdl.spr_u233C_;
                                    boolean recoveredValue1046 = ((com.spire.presentation.packages.sprlem)(recoveredValue1010)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue1045));
                                    if ((recoveredValue1046 ? 1 : 0) == 0) {
                                       com.spire.presentation.packages.sprlem recoveredValue1047 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                       boolean recoveredValue1048 = ((com.spire.presentation.packages.sprlem)(recoveredValue1010)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue1047));
                                       if ((recoveredValue1048 ? 1 : 0) == 0) {
                                          com.spire.presentation.packages.sproug recoveredValue1049 = (com.spire.presentation.packages.sproug)(recoveredValue959);
                                          java.lang.String recoveredValue1050 = (java.lang.String)(recoveredValue960);
                                          recoveredValue959 = recoveredValue1049;
                                          recoveredValue960 = recoveredValue1050;
                                          continue looprecoveredValue961;
                                       } else {
                                          com.spire.presentation.packages.sproug recoveredValue1051 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue1019));
                                          com.spire.presentation.packages.sproug recoveredValue1052 = recoveredValue1051;
                                          com.spire.presentation.packages.sproug recoveredValue1053 = (com.spire.presentation.packages.sproug)(recoveredValue1052);
                                          java.lang.String recoveredValue1054 = (java.lang.String)(recoveredValue960);
                                          recoveredValue959 = recoveredValue1053;
                                          recoveredValue960 = recoveredValue1054;
                                          continue looprecoveredValue961;
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprfcn recoveredValue1055 = (com.spire.presentation.packages.sprfcn)((java.lang.Object)(recoveredValue1019));
                                       java.lang.String recoveredValue1056 = ((com.spire.presentation.packages.sprfcn)(recoveredValue1055)).spr_u2327_();
                                       java.lang.String recoveredValue1057 = recoveredValue1056;
                                       com.spire.presentation.packages.sproug recoveredValue1058 = (com.spire.presentation.packages.sproug)(recoveredValue959);
                                       java.lang.String recoveredValue1059 = (java.lang.String)(recoveredValue1057);
                                       recoveredValue959 = recoveredValue1058;
                                       recoveredValue960 = recoveredValue1059;
                                       continue looprecoveredValue961;
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprlem recoveredValue1060 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                    boolean recoveredValue1061 = ((com.spire.presentation.packages.sprlem)(recoveredValue1010)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue1060));
                                    if ((recoveredValue1061 ? 1 : 0) == 0) {
                                       com.spire.presentation.packages.sprxgf recoveredValue1062 = ((com.spire.presentation.packages.sprco)(recoveredValue1040)).spr_u201C_();
                                       boolean recoveredValue1063 = ((com.spire.presentation.packages.sprxgf)(recoveredValue1062)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue1019));
                                       if (!((recoveredValue1063 ? 1 : 0) != 0)) {
                                          java.io.IOException recoveredValue1067 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprkyz.spr_u2156__u201C_((java.lang.String)(("*4?%&0?`?/k!/$k%3)84\".,`*4?2\"\">4.`<)?(k$\"&-%9%%4k6*,>%"))))));
                                          throw recoveredValue1067;
                                       }
                                       com.spire.presentation.packages.sprlem recoveredValue1068 = com.spire.presentation.packages.sprdl.spr_u233C_;
                                       boolean recoveredValue1069 = ((com.spire.presentation.packages.sprlem)(recoveredValue1010)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue1068));
                                       if ((recoveredValue1069 ? 1 : 0) == 0) {
                                          com.spire.presentation.packages.sprlem recoveredValue1070 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                          boolean recoveredValue1071 = ((com.spire.presentation.packages.sprlem)(recoveredValue1010)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue1070));
                                          if ((recoveredValue1071 ? 1 : 0) == 0) {
                                             com.spire.presentation.packages.sproug recoveredValue1072 = (com.spire.presentation.packages.sproug)(recoveredValue959);
                                             java.lang.String recoveredValue1073 = (java.lang.String)(recoveredValue960);
                                             recoveredValue959 = recoveredValue1072;
                                             recoveredValue960 = recoveredValue1073;
                                             continue looprecoveredValue961;
                                          } else {
                                             com.spire.presentation.packages.sproug recoveredValue1074 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue1019));
                                             com.spire.presentation.packages.sproug recoveredValue1075 = recoveredValue1074;
                                             com.spire.presentation.packages.sproug recoveredValue1076 = (com.spire.presentation.packages.sproug)(recoveredValue1075);
                                             java.lang.String recoveredValue1077 = (java.lang.String)(recoveredValue960);
                                             recoveredValue959 = recoveredValue1076;
                                             recoveredValue960 = recoveredValue1077;
                                             continue looprecoveredValue961;
                                          }
                                       } else {
                                          com.spire.presentation.packages.sprfcn recoveredValue1078 = (com.spire.presentation.packages.sprfcn)((java.lang.Object)(recoveredValue1019));
                                          java.lang.String recoveredValue1079 = ((com.spire.presentation.packages.sprfcn)(recoveredValue1078)).spr_u2327_();
                                          java.lang.String recoveredValue1080 = recoveredValue1079;
                                          com.spire.presentation.packages.sproug recoveredValue1081 = (com.spire.presentation.packages.sproug)(recoveredValue959);
                                          java.lang.String recoveredValue1082 = (java.lang.String)(recoveredValue1080);
                                          recoveredValue959 = recoveredValue1081;
                                          recoveredValue960 = recoveredValue1082;
                                          continue looprecoveredValue961;
                                       }
                                    } else {
                                       com.spire.presentation.packages.sproug recoveredValue1083 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue1019));
                                       byte[] recoveredValue1084 = ((com.spire.presentation.packages.sproug)(recoveredValue1083)).spr_u222D__u21C6_();
                                       java.lang.String recoveredValue1085 = com.spire.presentation.packages.sprfqe.spr_u252A__u201D_((byte[])(recoveredValue1084));
                                       java.lang.String recoveredValue1086 = recoveredValue1085;
                                       com.spire.presentation.packages.sprzej recoveredValue1087 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                                       java.util.Hashtable recoveredValue1088 = com.spire.presentation.packages.sprzej.spr_u2501__u233E_((com.spire.presentation.packages.sprzej)(recoveredValue1087));
                                       boolean recoveredValue1089 = ((java.util.Hashtable)(recoveredValue1088)).containsKey((java.lang.Object)(recoveredValue1086));
                                       if ((recoveredValue1089 ? 1 : 0) != 0) {
                                          com.spire.presentation.packages.sprxgf recoveredValue1090 = ((com.spire.presentation.packages.sprco)(recoveredValue1040)).spr_u201C_();
                                          boolean recoveredValue1091 = ((com.spire.presentation.packages.sprxgf)(recoveredValue1090)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue1019));
                                          if (!((recoveredValue1091 ? 1 : 0) != 0)) {
                                             java.io.IOException recoveredValue1095 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprkyz.spr_u2156__u201C_((java.lang.String)(("*4?%&0?`?/k!/$k%3)84\".,`*4?2\"\">4.`<)?(k$\"&-%9%%4k6*,>%"))))));
                                             throw recoveredValue1095;
                                          }
                                          com.spire.presentation.packages.sprlem recoveredValue1096 = com.spire.presentation.packages.sprdl.spr_u233C_;
                                          boolean recoveredValue1097 = ((com.spire.presentation.packages.sprlem)(recoveredValue1010)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue1096));
                                          if ((recoveredValue1097 ? 1 : 0) == 0) {
                                             com.spire.presentation.packages.sprlem recoveredValue1098 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                             boolean recoveredValue1099 = ((com.spire.presentation.packages.sprlem)(recoveredValue1010)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue1098));
                                             if ((recoveredValue1099 ? 1 : 0) == 0) {
                                                com.spire.presentation.packages.sproug recoveredValue1100 = (com.spire.presentation.packages.sproug)(recoveredValue959);
                                                java.lang.String recoveredValue1101 = (java.lang.String)(recoveredValue960);
                                                recoveredValue959 = recoveredValue1100;
                                                recoveredValue960 = recoveredValue1101;
                                                continue looprecoveredValue961;
                                             } else {
                                                com.spire.presentation.packages.sproug recoveredValue1102 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue1019));
                                                com.spire.presentation.packages.sproug recoveredValue1103 = recoveredValue1102;
                                                com.spire.presentation.packages.sproug recoveredValue1104 = (com.spire.presentation.packages.sproug)(recoveredValue1103);
                                                java.lang.String recoveredValue1105 = (java.lang.String)(recoveredValue960);
                                                recoveredValue959 = recoveredValue1104;
                                                recoveredValue960 = recoveredValue1105;
                                                continue looprecoveredValue961;
                                             }
                                          } else {
                                             com.spire.presentation.packages.sprfcn recoveredValue1106 = (com.spire.presentation.packages.sprfcn)((java.lang.Object)(recoveredValue1019));
                                             java.lang.String recoveredValue1107 = ((com.spire.presentation.packages.sprfcn)(recoveredValue1106)).spr_u2327_();
                                             java.lang.String recoveredValue1108 = recoveredValue1107;
                                             com.spire.presentation.packages.sproug recoveredValue1109 = (com.spire.presentation.packages.sproug)(recoveredValue959);
                                             java.lang.String recoveredValue1110 = (java.lang.String)(recoveredValue1108);
                                             recoveredValue959 = recoveredValue1109;
                                             recoveredValue960 = recoveredValue1110;
                                             continue looprecoveredValue961;
                                          }
                                       } else {
                                          com.spire.presentation.packages.sprzej recoveredValue1111 = ((com.spire.presentation.packages.spreej)(this)).spr_u322F__u20E0_;
                                          java.util.Hashtable recoveredValue1112 = com.spire.presentation.packages.sprzej.spr_u2501__u233E_((com.spire.presentation.packages.sprzej)(recoveredValue1111));
                                          boolean recoveredValue1113 = ((java.util.Hashtable)(recoveredValue1112)).containsKey((java.lang.Object)(recoveredValue1086));
                                          if ((recoveredValue1113 ? 1 : 0) != 0) {
                                             com.spire.presentation.packages.sprxgf recoveredValue1114 = ((com.spire.presentation.packages.sprco)(recoveredValue1040)).spr_u201C_();
                                             boolean recoveredValue1115 = ((com.spire.presentation.packages.sprxgf)(recoveredValue1114)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue1019));
                                             if (!((recoveredValue1115 ? 1 : 0) != 0)) {
                                                java.io.IOException recoveredValue1119 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprkyz.spr_u2156__u201C_((java.lang.String)(("*4?%&0?`?/k!/$k%3)84\".,`*4?2\"\">4.`<)?(k$\"&-%9%%4k6*,>%"))))));
                                                throw recoveredValue1119;
                                             }
                                             com.spire.presentation.packages.sprlem recoveredValue1120 = com.spire.presentation.packages.sprdl.spr_u233C_;
                                             boolean recoveredValue1121 = ((com.spire.presentation.packages.sprlem)(recoveredValue1010)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue1120));
                                             if ((recoveredValue1121 ? 1 : 0) == 0) {
                                                com.spire.presentation.packages.sprlem recoveredValue1122 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                                boolean recoveredValue1123 = ((com.spire.presentation.packages.sprlem)(recoveredValue1010)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue1122));
                                                if ((recoveredValue1123 ? 1 : 0) == 0) {
                                                   com.spire.presentation.packages.sproug recoveredValue1124 = (com.spire.presentation.packages.sproug)(recoveredValue959);
                                                   java.lang.String recoveredValue1125 = (java.lang.String)(recoveredValue960);
                                                   recoveredValue959 = recoveredValue1124;
                                                   recoveredValue960 = recoveredValue1125;
                                                   continue looprecoveredValue961;
                                                } else {
                                                   com.spire.presentation.packages.sproug recoveredValue1126 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue1019));
                                                   com.spire.presentation.packages.sproug recoveredValue1127 = recoveredValue1126;
                                                   com.spire.presentation.packages.sproug recoveredValue1128 = (com.spire.presentation.packages.sproug)(recoveredValue1127);
                                                   java.lang.String recoveredValue1129 = (java.lang.String)(recoveredValue960);
                                                   recoveredValue959 = recoveredValue1128;
                                                   recoveredValue960 = recoveredValue1129;
                                                   continue looprecoveredValue961;
                                                }
                                             } else {
                                                com.spire.presentation.packages.sprfcn recoveredValue1130 = (com.spire.presentation.packages.sprfcn)((java.lang.Object)(recoveredValue1019));
                                                java.lang.String recoveredValue1131 = ((com.spire.presentation.packages.sprfcn)(recoveredValue1130)).spr_u2327_();
                                                java.lang.String recoveredValue1132 = recoveredValue1131;
                                                com.spire.presentation.packages.sproug recoveredValue1133 = (com.spire.presentation.packages.sproug)(recoveredValue959);
                                                java.lang.String recoveredValue1134 = (java.lang.String)(recoveredValue1132);
                                                recoveredValue959 = recoveredValue1133;
                                                recoveredValue960 = recoveredValue1134;
                                                continue looprecoveredValue961;
                                             }
                                          } else {
                                             java.util.Enumeration recoveredValue1135 = (java.util.Enumeration)(recoveredValue958);
                                             recoveredValue962 = recoveredValue1135;
                                             continue looprecoveredValue963;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public int engineSize() {
      Hashtable hashtable = new Hashtable();
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = this.spr_u2579__uFEFF__u2014_.spr_u233C__u2013_/* $VF was: spr⌼– */();

      while (enumeration1.hasMoreElements()) {
         enumeration1 = enumeration;
         hashtable.put(enumeration.nextElement(), sprhfd.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\r^\u001c"));
      }

      enumeration = this.spr_u2019_.spr_u233C__u2013_/* $VF was: spr⌼– */();

      while (enumeration.hasMoreElements()) {
         String s = (String)enumeration.nextElement();
         if (hashtable.get(s) == null) {
            hashtable.put(s, "key");
         }
      }

      return hashtable.size();
   }

   @Override
   public Key engineGetKey(String s, char[] achar) throws NoSuchAlgorithmException, UnrecoverableKeyException {
      if (s == null) {
         throw new IllegalArgumentException(sprkyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("%5',k!')*3k0*38%/`?/k'.4\u0000%2n"));
      } else {
         return (Key)this.spr_u2019_.spr_u251A_/* $VF was: spr┚ */(s);
      }
   }

   @Override
   public Certificate[] engineGetCertificateChain(String s) {
      if (s == null) {
         throw new IllegalArgumentException(sprkyz.spr_u2156__u201C_/* $VF was: spr⅖“ */(".>,'`*,\"!8`;!83.$k4$`,%?\u0003.2?)-)(!?%\b(*)%n"));
      }

      if (!this.engineIsKeyEntry(s)) {
         return null;
      }

      Certificate certificate;
      if ((certificate = this.engineGetCertificate(s)) == null) {
         return null;
      }

      Vector vector = new Vector();

      while (certificate != null) {
         X509Certificate x509certificate = (X509Certificate)certificate;
         Certificate certificate1 = null;
         byte[] abyte;
         if ((abyte = x509certificate.getExtensionValue(sprrdm.spr_u203B_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) != null) {
            byte[] abyte1 = sprzne.spr_u2531__u201C_/* $VF was: spr┱“ */(sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()).spr_u2589__u201C_/* $VF was: spr▉“ */();
            if (null != abyte1) {
               certificate1 = (Certificate)this.spr_u2018_.get(new sprpej(this, abyte1));
            }
         }

         Vector vector1;
         label74: {
            label88: {
               if (certificate1 == null) {
                  Principal principal = x509certificate.getIssuerDN();
                  Principal principal1 = x509certificate.getSubjectDN();
                  if (!principal.equals(principal1)) {
                     Enumeration enumeration = this.spr_u2018_.keys();

                     while (enumeration.hasMoreElements()) {
                        X509Certificate x509certificate1;
                        if ((x509certificate1 = (X509Certificate)this.spr_u2018_.get(enumeration.nextElement())).getSubjectDN().equals(principal)) {
                           try {
                              x509certificate.verify(x509certificate1.getPublicKey());
                              certificate1 = x509certificate1;
                              break label88;
                           } catch (Exception exception) {
                           }
                        }
                     }
                  }
               }

               vector1 = vector;
               break label74;
            }

            vector1 = vector;
         }

         if (vector1.contains(certificate)) {
            certificate = null;
         } else {
            vector.addElement(certificate);
            if (certificate1 != certificate) {
               certificate = certificate1;
            } else {
               certificate = null;
            }
         }
      }

      Certificate[] acertificate1 = new Certificate[vector.size()];
      boolean flag = true;
      Certificate[] acertificate = acertificate1;

      int i;
      for (int j = i = 0; j != acertificate.length; j = i) {
         int k = i;
         Certificate certificate2 = (Certificate)vector.elementAt(i);
         i++;
         acertificate[k] = certificate2;
      }

      return acertificate;
   }

   @Override
   public Certificate engineGetCertificate(String s) {
      if (s == null) {
         throw new IllegalArgumentException(
            sprhfd.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u001d@\u0004\f\t@\u0001M\u001b\f\u0018M\u001b_\rHHX\u0007\f\u000fI\u001co\r^\u001cE\u000eE\u000bM\u001cIF")
         );
      }

      Certificate certificate;
      if ((certificate = (Certificate)this.spr_u2579__uFEFF__u2014_.spr_u251A_/* $VF was: spr┚ */(s)) == null) {
         String s1;
         if ((s1 = (String)this.spr_u322F__u20E0_.spr_u251A_/* $VF was: spr┚ */(s)) != null) {
            return (Certificate)this.spr_u2020_.get(s1);
         }

         certificate = (Certificate)this.spr_u2020_.get(s);
      }

      return certificate;
   }

      public spreej(com.spire.presentation.packages.sprrr arg0, com.spire.presentation.packages.sprlem arg1, com.spire.presentation.packages.sprlem arg2) {
      super();
      com.spire.presentation.packages.sprdki recoveredValue1 = new com.spire.presentation.packages.sprdki();
      this.spr_u258F_ = recoveredValue1;
      com.spire.presentation.packages.sprzej recoveredValue3 = new com.spire.presentation.packages.sprzej((com.spire.presentation.packages.sprgcj)(null));
      this.spr_u2019_ = recoveredValue3;
      com.spire.presentation.packages.sprzej recoveredValue5 = new com.spire.presentation.packages.sprzej((com.spire.presentation.packages.sprgcj)(null));
      this.spr_u322F__u20E0_ = recoveredValue5;
      com.spire.presentation.packages.sprzej recoveredValue7 = new com.spire.presentation.packages.sprzej((com.spire.presentation.packages.sprgcj)(null));
      this.spr_u2579__uFEFF__u2014_ = recoveredValue7;
      java.util.Hashtable recoveredValue9 = new java.util.Hashtable();
      this.spr_u2018_ = recoveredValue9;
      java.util.Hashtable recoveredValue11 = new java.util.Hashtable();
      this.spr_u2020_ = recoveredValue11;
      java.security.SecureRandom recoveredValue12 = com.spire.presentation.packages.sprybl.spr_u21C6__uFEFF__u2014_();
      this.spr_u201C_ = recoveredValue12;
      com.spire.presentation.packages.sprddm recoveredValue16 = new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprgt.spr_u2020_)), (com.spire.presentation.packages.sprco)((com.spire.presentation.packages.sprpen.spr_u2031_)));
      this.spr_u25D1_ = recoveredValue16;
      this.spr_u2507__uFEFF__u2014_ = 102400;
      this.spr_u203C_ = 20;
      this.spr_u2543_ = arg1;
      this.spr_u258B__uFEFF__u2014_ = arg2;
      try {
         java.lang.String recoveredValue17 = "\u0018eu{y";
         java.lang.String recoveredValue18 = com.spire.presentation.packages.sprkyz.spr_u2156__u201C_((java.lang.String)(recoveredValue17));
         java.security.cert.CertificateFactory recoveredValue19 = ((com.spire.presentation.packages.sprrr)(arg0)).spr_u2587_((java.lang.String)(recoveredValue18));
         this.spr_u2031_ = recoveredValue19;
         return;
      } catch (java.lang.Exception recoveredValue20) {
         java.lang.IllegalArgumentException recoveredValue30 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(("O\tBOXHO\u001aI\tX\r\f\u000bI\u001aXHJ\tO\u001cC\u001aUH\u0001H"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue20)).toString())))))).toString())));
         throw recoveredValue30;
      }
   }


   @Override
   public void engineLoad(LoadStoreParameter loadstoreparameter) throws IOException, NoSuchAlgorithmException, CertificateException {
      if (loadstoreparameter == null) {
         this.engineLoad(null, null);
      } else if (loadstoreparameter instanceof sprwvj) {
         sprwvj sprwvj = (sprwvj)loadstoreparameter;
         this.engineLoad(sprwvj.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */(), spruyi.spr_u2593__u233E_/* $VF was: spr▓⌾ */(loadstoreparameter));
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprkyz.spr_u2156__u201C_/* $VF was: spr⅖“ */(".$`85;0$2?`-/9`l0*2*-l`$&k420.`"))
               .append(loadstoreparameter.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public boolean engineContainsAlias(String s) {
      return this.spr_u2579__uFEFF__u2014_.spr_u251A_/* $VF was: spr┚ */(s) != null || this.spr_u2019_.spr_u251A_/* $VF was: spr┚ */(s) != null;
   }

   @Override
   public void engineStore(java.io.OutputStream arg0, char[] arg1) throws java.io.IOException {
      this.spr_u2021__u2022_((java.io.OutputStream)(arg0), (char[])(arg1), (boolean)(((0 & 1) != 0)));
      return;
   }

   private /* synthetic */ int spr_u2505__u233E_(BigInteger arg0) {
        int n = arg0.intValue();
        if (n < 0) {
            throw new IllegalStateException(sprhfd.spr_u2156__u201C_((String)"B\rK\tX\u0001Z\r\f\u0001X\r^\tX\u0001C\u0006\f\u000bC\u001dB\u001c\f\u000eC\u001dB\f"));
        }
        BigInteger bigInteger = sprjcf.spr_u3027__u222C_((String)spr_u2122_);
        if (bigInteger != null && bigInteger.intValue() < n) {
            throw new IllegalStateException(new StringBuilder().insert(0, sprkyz.spr_u2156__u201C_((String)"\"4.2*4\"/%`(/>.?`")).append(n).append(sprhfd.spr_u2156__u201C_((String)"\f\u000f^\rM\u001cI\u001a\f\u001cD\tBH")).append(bigInteger.intValue()).toString());
        }
        return n;
    }

   private /* synthetic */ Cipher spr_u2534__u233E_(int arg0, char[] arg1, sprddm arg2) throws NoSuchAlgorithmException, InvalidKeySpecException, NoSuchPaddingException, InvalidKeyException, InvalidAlgorithmParameterException, NoSuchProviderException {
        spreej spreej2;
        SecretKey secretKey;
        spritm spritm2 = spritm.spr_u2531__u201C_((Object)arg2.spr_u25D1_());
        spryrm spryrm2 = spryrm.spr_u2531__u201C_((Object)spritm2.spr_u2540__u21C7_().spr_u25D1_());
        sprddm sprddm2 = sprddm.spr_u2531__u201C_((Object)spritm2.spr_u258F__u21C7_());
        SecretKeyFactory secretKeyFactory = this.spr_u258F_.spr_u25CD__uFEFF__u2014_(spritm2.spr_u2540__u21C7_().spr_u250F_().spr_u2539__u2018_());
        if (spryrm2.spr_u2122__u21C6_()) {
            secretKey = secretKeyFactory.generateSecret(new PBEKeySpec(arg1, spryrm2.spr_u2501__u2031_(), this.spr_u2505__u233E_(spryrm2.spr_u25A7__u2030_()), spr_u201D_.spr_u258A__u2013_(sprddm2)));
            spreej2 = this;
        } else {
            secretKey = secretKeyFactory.generateSecret((KeySpec)new sprfdi(arg1, spryrm2.spr_u2501__u2031_(), this.spr_u2505__u233E_(spryrm2.spr_u25A7__u2030_()), spr_u201D_.spr_u258A__u2013_(sprddm2), spryrm2.spr_u2243__u2022_()));
            spreej2 = this;
        }
        Cipher cipher = spreej2.spr_u258F_.spr_u2121_(spritm2.spr_u258F__u21C7_().spr_u250F_().spr_u2539__u2018_());
        sprco sprco2 = spritm2.spr_u258F__u21C7_().spr_u25D1_();
        if (sprco2 instanceof sproug) {
            Cipher cipher2 = cipher;
            cipher2.init(arg0, (Key)secretKey, new IvParameterSpec(sproug.spr_u2531__u201C_((Object)sprco2).spr_u222D__u21C6_()));
            return cipher2;
        }
        sprvom sprvom2 = sprvom.spr_u2531__u201C_((Object)sprco2);
        Cipher cipher3 = cipher;
        cipher3.init(arg0, (Key)secretKey, (AlgorithmParameterSpec)new sprprh(sprvom2.spr_u2153__u21C6_(), sprvom2.spr_u252A_()));
        return cipher3;
    }

   private /* synthetic */ byte[] spr_u250B__u233E_(sprlem arg0, byte[] arg1, int arg2, char[] arg3, boolean arg4, byte[] arg5) throws Exception {
        Mac mac;
        PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(arg1, arg2);
        Mac mac2 = mac = this.spr_u258F_.spr_u2516__uFEFF__u2014_(arg0.spr_u2539__u2018_());
        Mac mac3 = mac;
        mac2.init((Key)new spruck(arg3, arg4), pBEParameterSpec);
        mac2.update(arg5);
        return mac2.doFinal();
    }

   public static com.spire.presentation.packages.sprvim spr_u253F__u233E_(com.spire.presentation.packages.spreej arg0, java.security.PublicKey arg1) {
      com.spire.presentation.packages.sprvim recoveredValue0 = arg0.spr_u250F__u2022_((java.security.PublicKey)(arg1));
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprvim spr_u250F__u2022_(java.security.PublicKey arg0) {
      try {
         byte[] recoveredValue0 = ((java.security.PublicKey)(arg0)).getEncoded();
         com.spire.presentation.packages.sprvhm recoveredValue1 = com.spire.presentation.packages.sprvhm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
         com.spire.presentation.packages.sprvhm recoveredValue2 = recoveredValue1;
         com.spire.presentation.packages.sprvim recoveredValue5 = new com.spire.presentation.packages.sprvim((byte[])((com.spire.presentation.packages.spreej.spr_u2583__u233C_((com.spire.presentation.packages.sprvhm)(recoveredValue2)))));
         return (com.spire.presentation.packages.sprvim)(recoveredValue5);
      } catch (java.lang.Exception recoveredValue6) {
         java.lang.RuntimeException recoveredValue10 = new java.lang.RuntimeException((java.lang.String)((com.spire.presentation.packages.sprkyz.spr_u2156__u201C_((java.lang.String)((".29/9`(2.!?)%'k+.9"))))));
         throw recoveredValue10;
      }
   }

   private static byte[] spr_u2583__u233C_(com.spire.presentation.packages.sprvhm arg0) {
      com.spire.presentation.packages.sprgf recoveredValue0 = com.spire.presentation.packages.sprkkk.spr_u2500__u2446_();
      com.spire.presentation.packages.sprgf recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprgf)(recoveredValue0)).spr_u2522__uFEFF__u2014_();
      byte[] recoveredValue3 = new byte[recoveredValue2];
      byte[] recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprgbf recoveredValue5 = ((com.spire.presentation.packages.sprvhm)(arg0)).spr_u2153__u21A0_();
      byte[] recoveredValue6 = ((com.spire.presentation.packages.sprgbf)(recoveredValue5)).spr_u00A7__u00AC_();
      byte[] recoveredValue7 = recoveredValue6;
      int recoveredValue8 = recoveredValue7.length;
      ((com.spire.presentation.packages.sprgf)(recoveredValue0)).spr_u2449_((byte[])(recoveredValue7), (int)(0), (int)(recoveredValue8));
      int recoveredValue9 = ((com.spire.presentation.packages.sprgf)(recoveredValue1)).spr_u257E_((byte[])(recoveredValue4), (int)(0));
      return (byte[])(recoveredValue4);
   }

   private void spr_u2021__u2022_(java.io.OutputStream arg0, char[] arg1, boolean arg2) throws java.io.IOException {
      com.spire.presentation.packages.sprzej recoveredValue0 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprzej)(recoveredValue0)).spr_u2339_();
      if (recoveredValue1 != 0) {
         if (!(arg1 != null)) {
            java.lang.NullPointerException recoveredValue5 = new java.lang.NullPointerException((java.lang.String)((com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(("\u0006CH\\\t_\u001b[\u0007^\f\f\u001bY\u0018\\\u0004E\rHHJ\u0007^H|#o;\u000fY\u001eHg\rU;X\u0007^\r"))))));
            throw recoveredValue5;
         }
         com.spire.presentation.packages.sprrvm recoveredValue7 = new com.spire.presentation.packages.sprrvm();
         com.spire.presentation.packages.sprrvm recoveredValue8 = recoveredValue7;
         com.spire.presentation.packages.sprzej recoveredValue9 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
         java.util.Enumeration recoveredValue10 = ((com.spire.presentation.packages.sprzej)(recoveredValue9)).spr_u233C__u2013_();
         java.util.Enumeration recoveredValue11 = recoveredValue10;
         java.util.Enumeration recoveredValue12 = (java.util.Enumeration)(recoveredValue10);
         looprecoveredValue13: while (true) {
            boolean recoveredValue14 = ((java.util.Enumeration)(recoveredValue12)).hasMoreElements();
            if ((recoveredValue14 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprcen recoveredValue16 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue8));
               java.lang.String recoveredValue17 = "DER";
               byte[] recoveredValue18 = ((com.spire.presentation.packages.sprcen)(recoveredValue16)).spr_u2339__u201C_((java.lang.String)(recoveredValue17));
               byte[] recoveredValue19 = recoveredValue18;
               com.spire.presentation.packages.sprfwm recoveredValue21 = new com.spire.presentation.packages.sprfwm((byte[])(recoveredValue19));
               com.spire.presentation.packages.sprfwm recoveredValue22 = recoveredValue21;
               byte[] recoveredValue23 = new byte[20];
               byte[] recoveredValue24 = recoveredValue23;
               java.security.SecureRandom recoveredValue25 = ((com.spire.presentation.packages.spreej)(this)).spr_u201C_;
               ((java.security.SecureRandom)(recoveredValue25)).nextBytes((byte[])(recoveredValue24));
               com.spire.presentation.packages.sprrvm recoveredValue27 = new com.spire.presentation.packages.sprrvm();
               com.spire.presentation.packages.sprrvm recoveredValue28 = recoveredValue27;
               com.spire.presentation.packages.sprqrm recoveredValue30 = new com.spire.presentation.packages.sprqrm((byte[])(recoveredValue24), (int)(51200));
               com.spire.presentation.packages.sprqrm recoveredValue31 = recoveredValue30;
               com.spire.presentation.packages.sprddm recoveredValue35 = new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.spreej)(this)).spr_u258B__uFEFF__u2014_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprqrm)(recoveredValue31)).spr_u201C_())));
               com.spire.presentation.packages.sprddm recoveredValue36 = recoveredValue35;
               java.util.Hashtable recoveredValue38 = new java.util.Hashtable();
               java.util.Hashtable recoveredValue39 = recoveredValue38;
               com.spire.presentation.packages.sprzej recoveredValue40 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
               java.util.Enumeration recoveredValue41 = ((com.spire.presentation.packages.sprzej)(recoveredValue40)).spr_u233C__u2013_();
               java.util.Enumeration recoveredValue42 = recoveredValue41;
               java.util.Enumeration recoveredValue43 = (java.util.Enumeration)(recoveredValue41);
               looprecoveredValue44: while (true) {
                  boolean recoveredValue45 = ((java.util.Enumeration)(recoveredValue43)).hasMoreElements();
                  if ((recoveredValue45 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprzej recoveredValue46 = ((com.spire.presentation.packages.spreej)(this)).spr_u2579__uFEFF__u2014_;
                     java.util.Enumeration recoveredValue47 = ((com.spire.presentation.packages.sprzej)(recoveredValue46)).spr_u233C__u2013_();
                     java.util.Enumeration recoveredValue48 = recoveredValue47;
                     java.util.Enumeration recoveredValue49 = (java.util.Enumeration)(recoveredValue47);
                     looprecoveredValue50: while (true) {
                        boolean recoveredValue51 = ((java.util.Enumeration)(recoveredValue49)).hasMoreElements();
                        if ((recoveredValue51 ? 1 : 0) == 0) {
                           java.util.Set recoveredValue52 = this.spr_u222B__u233E_();
                           java.util.Set recoveredValue53 = recoveredValue52;
                           java.util.Hashtable recoveredValue54 = ((com.spire.presentation.packages.spreej)(this)).spr_u2018_;
                           java.util.Enumeration recoveredValue55 = ((java.util.Hashtable)(recoveredValue54)).keys();
                           java.util.Enumeration recoveredValue56 = recoveredValue55;
                           java.util.Enumeration recoveredValue57 = (java.util.Enumeration)(recoveredValue55);
                           looprecoveredValue58: while (true) {
                              boolean recoveredValue59 = ((java.util.Enumeration)(recoveredValue57)).hasMoreElements();
                              if ((recoveredValue59 ? 1 : 0) == 0) {
                                 com.spire.presentation.packages.sprcen recoveredValue61 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue28));
                                 java.lang.String recoveredValue62 = "DER";
                                 byte[] recoveredValue63 = ((com.spire.presentation.packages.sprcen)(recoveredValue61)).spr_u2339__u201C_((java.lang.String)(recoveredValue62));
                                 byte[] recoveredValue64 = recoveredValue63;
                                 byte[] recoveredValue65 = ((com.spire.presentation.packages.spreej)(this)).spr_u252B__u233E_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprddm)(recoveredValue36), (char[])(arg1), (boolean)(((0 & 1) != 0)), (byte[])(recoveredValue64));
                                 byte[] recoveredValue66 = recoveredValue65;
                                 com.spire.presentation.packages.sprerm recoveredValue71 = new com.spire.presentation.packages.sprerm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u224C_)), (com.spire.presentation.packages.sprddm)(recoveredValue36), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfwm((byte[])(recoveredValue66)))));
                                 com.spire.presentation.packages.sprerm recoveredValue72 = recoveredValue71;
                                 com.spire.presentation.packages.spruom[] recoveredValue73 = new com.spire.presentation.packages.spruom[2];
                                 com.spire.presentation.packages.spruom recoveredValue76 = new com.spire.presentation.packages.spruom((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u224C_)), (com.spire.presentation.packages.sprco)(recoveredValue22));
                                 ((java.lang.Object[])(recoveredValue73))[0] = recoveredValue76;
                                 com.spire.presentation.packages.spruom recoveredValue80 = new com.spire.presentation.packages.spruom((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u2449__uFEFF__u2014_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprerm)(recoveredValue72)).spr_u201C_())));
                                 ((java.lang.Object[])(recoveredValue73))[1] = recoveredValue80;
                                 com.spire.presentation.packages.spruom[] recoveredValue81 = recoveredValue73;
                                 com.spire.presentation.packages.sprelm recoveredValue83 = new com.spire.presentation.packages.sprelm((com.spire.presentation.packages.spruom[])(recoveredValue81));
                                 com.spire.presentation.packages.sprelm recoveredValue84 = recoveredValue83;
                                 java.lang.String recoveredValue90;
                                 joinrecoveredValue85: {
                           if ((arg2 ? 1 : 0) == 0) {
                                    java.lang.String recoveredValue86 = "BER";
                                    recoveredValue90 = (java.lang.String)(recoveredValue86);
                                    break joinrecoveredValue85;
                                 } else {
                                    java.lang.String recoveredValue88 = "DER";
                                    recoveredValue90 = (java.lang.String)(recoveredValue88);
                                    break joinrecoveredValue85;
                                 }
                                 }
                                 byte[] recoveredValue91 = ((com.spire.presentation.packages.sprelm)(recoveredValue83)).spr_u2339__u201C_((java.lang.String)(recoveredValue90));
                                 byte[] recoveredValue92 = recoveredValue91;
                                 com.spire.presentation.packages.spruom recoveredValue97 = new com.spire.presentation.packages.spruom((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u224C_)), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfwm((byte[])(recoveredValue92)))));
                                 com.spire.presentation.packages.spruom recoveredValue98 = recoveredValue97;
                                 int recoveredValue99 = ((com.spire.presentation.packages.spreej)(this)).spr_u203C_;
                                 byte[] recoveredValue100 = new byte[recoveredValue99];
                                 byte[] recoveredValue101 = recoveredValue100;
                                 java.security.SecureRandom recoveredValue102 = ((com.spire.presentation.packages.spreej)(this)).spr_u201C_;
                                 ((java.security.SecureRandom)(recoveredValue102)).nextBytes((byte[])(recoveredValue101));
                                 com.spire.presentation.packages.sprco recoveredValue103 = ((com.spire.presentation.packages.spruom)(recoveredValue98)).spr_uFE34__uFEFF__u2014_();
                                 com.spire.presentation.packages.sproug recoveredValue104 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue103));
                                 byte[] recoveredValue105 = ((com.spire.presentation.packages.sproug)(recoveredValue104)).spr_u222D__u21C6_();
                                 byte[] recoveredValue106 = recoveredValue105;
                                 com.spire.presentation.packages.sprcpm recoveredValue133;
                                 byte[] recoveredValue134;
                                 com.spire.presentation.packages.sprdim recoveredValue135;
                                 tryExitrecoveredValue107: {
                           try {
                                    com.spire.presentation.packages.sprddm recoveredValue108 = ((com.spire.presentation.packages.spreej)(this)).spr_u25D1_;
                                    com.spire.presentation.packages.sprlem recoveredValue109 = ((com.spire.presentation.packages.sprddm)(recoveredValue108)).spr_u250F_();
                                    int recoveredValue110 = ((com.spire.presentation.packages.spreej)(this)).spr_u2507__uFEFF__u2014_;
                                    byte[] recoveredValue111 = this.spr_u250B__u233E_((com.spire.presentation.packages.sprlem)(recoveredValue109), (byte[])(recoveredValue101), (int)(recoveredValue110), (char[])(arg1), (boolean)(((0 & 1) != 0)), (byte[])(recoveredValue106));
                                    byte[] recoveredValue112 = recoveredValue111;
                                    com.spire.presentation.packages.sprdim recoveredValue115 = new com.spire.presentation.packages.sprdim((com.spire.presentation.packages.sprddm)((((com.spire.presentation.packages.spreej)(this)).spr_u25D1_)), (byte[])(recoveredValue112));
                                    com.spire.presentation.packages.sprdim recoveredValue116 = recoveredValue115;
                                    com.spire.presentation.packages.sprcpm recoveredValue119 = new com.spire.presentation.packages.sprcpm((com.spire.presentation.packages.sprdim)(recoveredValue116), (byte[])(recoveredValue101), (int)((((com.spire.presentation.packages.spreej)(this)).spr_u2507__uFEFF__u2014_)));
                                    com.spire.presentation.packages.sprcpm recoveredValue120 = recoveredValue119;
                                    recoveredValue133 = (com.spire.presentation.packages.sprcpm)(recoveredValue120);
                           recoveredValue134 = (byte[])(recoveredValue112);
                           recoveredValue135 = (com.spire.presentation.packages.sprdim)(recoveredValue116);
                                    break tryExitrecoveredValue107;
                                 } catch (java.lang.Exception recoveredValue122) {
                                    java.io.IOException recoveredValue132 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(("I\u001a^\u0007^HO\u0007B\u001bX\u001aY\u000bX\u0001B\u000f\f%m+\u0016H"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue122)).toString())))))).toString())));
                                    throw recoveredValue132;
                                 }
                                 }
                                 com.spire.presentation.packages.sprysm recoveredValue137 = new com.spire.presentation.packages.sprysm((com.spire.presentation.packages.spruom)(recoveredValue98), (com.spire.presentation.packages.sprcpm)(recoveredValue133));
                                 com.spire.presentation.packages.sprysm recoveredValue138 = recoveredValue137;
                                 java.lang.String recoveredValue144;
                                 joinrecoveredValue139: {
                           if ((arg2 ? 1 : 0) == 0) {
                                    java.lang.String recoveredValue140 = "BER";
                                    recoveredValue144 = (java.lang.String)(recoveredValue140);
                                    break joinrecoveredValue139;
                                 } else {
                                    java.lang.String recoveredValue142 = "DER";
                                    recoveredValue144 = (java.lang.String)(recoveredValue142);
                                    break joinrecoveredValue139;
                                 }
                                 }
                                 ((com.spire.presentation.packages.sprysm)(recoveredValue137)).spr_u2512__u222D_((java.io.OutputStream)(arg0), (java.lang.String)(recoveredValue144));
                                 return;
                              } else {
                                 com.spire.presentation.packages.sprpej recoveredValue218;
                                 java.security.cert.Certificate recoveredValue219;
                                 com.spire.presentation.packages.sprtom recoveredValue220;
                                 com.spire.presentation.packages.sprrvm recoveredValue221;
                                 com.spire.presentation.packages.sprkam recoveredValue222;
                                 tryExitrecoveredValue145: {
                           tryExitrecoveredValue146: {
                           try {
                                    java.lang.Object recoveredValue147 = ((java.util.Enumeration)(recoveredValue56)).nextElement();
                                    com.spire.presentation.packages.sprpej recoveredValue148 = (com.spire.presentation.packages.sprpej)((java.lang.Object)(recoveredValue147));
                                    com.spire.presentation.packages.sprpej recoveredValue149 = recoveredValue148;
                                    java.util.Hashtable recoveredValue150 = ((com.spire.presentation.packages.spreej)(this)).spr_u2018_;
                                    java.lang.Object recoveredValue151 = ((java.util.Hashtable)(recoveredValue150)).get((java.lang.Object)(recoveredValue149));
                                    java.security.cert.Certificate recoveredValue152 = (java.security.cert.Certificate)((java.lang.Object)(recoveredValue151));
                                    java.security.cert.Certificate recoveredValue153 = recoveredValue152;
                                    boolean recoveredValue154 = ((java.util.Set)(recoveredValue53)).contains((java.lang.Object)(recoveredValue153));
                                    if ((recoveredValue154 ? 1 : 0) != 0) {
                                       java.lang.Object recoveredValue155 = ((java.util.Hashtable)(recoveredValue39)).get((java.lang.Object)(recoveredValue153));
                                       if (recoveredValue155 == null) {
                                          com.spire.presentation.packages.sprtom recoveredValue161 = new com.spire.presentation.packages.sprtom((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u2449_)), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])((((java.security.cert.Certificate)(recoveredValue153)).getEncoded()))))));
                                          com.spire.presentation.packages.sprtom recoveredValue162 = recoveredValue161;
                                          com.spire.presentation.packages.sprrvm recoveredValue164 = new com.spire.presentation.packages.sprrvm();
                                          com.spire.presentation.packages.sprrvm recoveredValue165 = recoveredValue164;
                                          boolean recoveredValue166 = ((java.lang.Object)(recoveredValue153) instanceof com.spire.presentation.packages.sprof);
                                          if ((recoveredValue166 ? 1 : 0) == 0) {
                                             com.spire.presentation.packages.sprkam recoveredValue172 = new com.spire.presentation.packages.sprkam((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u250F_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprtom)(recoveredValue162)).spr_u201C_())), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprrvm)(recoveredValue165)))));
                                             com.spire.presentation.packages.sprkam recoveredValue173 = recoveredValue172;
                                             ((com.spire.presentation.packages.sprrvm)(recoveredValue28)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue173));
                                             recoveredValue218 = (com.spire.presentation.packages.sprpej)(recoveredValue149);
                           recoveredValue219 = (java.security.cert.Certificate)(recoveredValue153);
                           recoveredValue220 = (com.spire.presentation.packages.sprtom)(recoveredValue162);
                           recoveredValue221 = (com.spire.presentation.packages.sprrvm)(recoveredValue165);
                           recoveredValue222 = (com.spire.presentation.packages.sprkam)(recoveredValue173);
                                             break tryExitrecoveredValue146;
                                          } else {
                                             com.spire.presentation.packages.sprof recoveredValue175 = (com.spire.presentation.packages.sprof)((java.lang.Object)(recoveredValue153));
                                             com.spire.presentation.packages.sprof recoveredValue176 = recoveredValue175;
                                             java.util.Enumeration recoveredValue177 = ((com.spire.presentation.packages.sprof)(recoveredValue175)).spr_u2109_();
                                             java.util.Enumeration recoveredValue178 = recoveredValue177;
                                             java.util.Enumeration recoveredValue179 = (java.util.Enumeration)(recoveredValue177);
                                             looprecoveredValue180: while (true) {
                                                boolean recoveredValue181 = ((java.util.Enumeration)(recoveredValue179)).hasMoreElements();
                                                if ((recoveredValue181 ? 1 : 0) == 0) {
                                                   com.spire.presentation.packages.sprkam recoveredValue187 = new com.spire.presentation.packages.sprkam((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u250F_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprtom)(recoveredValue162)).spr_u201C_())), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprrvm)(recoveredValue165)))));
                                                   com.spire.presentation.packages.sprkam recoveredValue188 = recoveredValue187;
                                                   ((com.spire.presentation.packages.sprrvm)(recoveredValue28)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue188));
                                                   recoveredValue218 = (com.spire.presentation.packages.sprpej)(recoveredValue149);
                           recoveredValue219 = (java.security.cert.Certificate)(recoveredValue153);
                           recoveredValue220 = (com.spire.presentation.packages.sprtom)(recoveredValue162);
                           recoveredValue221 = (com.spire.presentation.packages.sprrvm)(recoveredValue165);
                           recoveredValue222 = (com.spire.presentation.packages.sprkam)(recoveredValue188);
                                                   break tryExitrecoveredValue146;
                                                } else {
                                                   java.lang.Object recoveredValue190 = ((java.util.Enumeration)(recoveredValue178)).nextElement();
                                                   com.spire.presentation.packages.sprlem recoveredValue191 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue190));
                                                   com.spire.presentation.packages.sprlem recoveredValue192 = recoveredValue191;
                                                   com.spire.presentation.packages.sprlem recoveredValue193 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                                   boolean recoveredValue194 = ((com.spire.presentation.packages.sprlem)(recoveredValue191)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue193));
                                                   if ((recoveredValue194 ? 1 : 0) == 0) {
                                                      com.spire.presentation.packages.sprrvm recoveredValue196 = new com.spire.presentation.packages.sprrvm();
                                                      com.spire.presentation.packages.sprrvm recoveredValue197 = recoveredValue196;
                                                      ((com.spire.presentation.packages.sprrvm)(recoveredValue197)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue192));
                                                      com.spire.presentation.packages.sprocn recoveredValue200 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprof)(recoveredValue176)).spr_u25CD__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue192)))));
                                                      ((com.spire.presentation.packages.sprrvm)(recoveredValue197)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue200));
                                                      com.spire.presentation.packages.sprcen recoveredValue202 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue197));
                                                      ((com.spire.presentation.packages.sprrvm)(recoveredValue165)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue202));
                                                      java.util.Enumeration recoveredValue203 = (java.util.Enumeration)(recoveredValue178);
                                                      recoveredValue179 = recoveredValue203;
                                                      continue looprecoveredValue180;
                                                   } else {
                                                      java.util.Enumeration recoveredValue204 = (java.util.Enumeration)(recoveredValue178);
                                                      recoveredValue179 = recoveredValue204;
                                                      continue looprecoveredValue180;
                                                   }
                                                }
                                             }
                                          }
                                       } else {
                                          
                                          break tryExitrecoveredValue145;
                                       }
                                    } else {
                                       
                                       break tryExitrecoveredValue145;
                                    }
                                 } catch (java.security.cert.CertificateEncodingException recoveredValue207) {
                                    java.io.IOException recoveredValue217 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprkyz.spr_u2156__u201C_((java.lang.String)(("\u000e29/9`..(//)%'k#.2?)-)(!?%q`"))))))))).append((java.lang.String)((((java.security.cert.CertificateEncodingException)(recoveredValue207)).toString())))))).toString())));
                                    throw recoveredValue217;
                                 }
                                 }
                                 java.util.Enumeration recoveredValue223 = (java.util.Enumeration)(recoveredValue56);
                                 recoveredValue57 = recoveredValue223;
                                 continue looprecoveredValue58;
                           
                                 }
                                 java.util.Enumeration recoveredValue224 = (java.util.Enumeration)(recoveredValue56);
                                 recoveredValue57 = recoveredValue224;
                                 continue looprecoveredValue58;
                              }
                           }
                        } else {
                           java.lang.String recoveredValue252;
                           java.security.cert.Certificate recoveredValue253;
                           com.spire.presentation.packages.sprkam recoveredValue254;
                           tryExitrecoveredValue225: {
                     tryExitrecoveredValue226: {
                     try {
                              java.lang.Object recoveredValue227 = ((java.util.Enumeration)(recoveredValue48)).nextElement();
                              java.lang.String recoveredValue228 = (java.lang.String)((java.lang.Object)(recoveredValue227));
                              java.lang.String recoveredValue229 = recoveredValue228;
                              com.spire.presentation.packages.sprzej recoveredValue230 = ((com.spire.presentation.packages.spreej)(this)).spr_u2579__uFEFF__u2014_;
                              java.lang.Object recoveredValue231 = ((com.spire.presentation.packages.sprzej)(recoveredValue230)).spr_u251A_((java.lang.String)(recoveredValue229));
                              java.security.cert.Certificate recoveredValue232 = (java.security.cert.Certificate)((java.lang.Object)(recoveredValue231));
                              java.security.cert.Certificate recoveredValue233 = recoveredValue232;
                              com.spire.presentation.packages.sprzej recoveredValue234 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                              java.lang.Object recoveredValue235 = ((com.spire.presentation.packages.sprzej)(recoveredValue234)).spr_u251A_((java.lang.String)(recoveredValue229));
                              if (recoveredValue235 == null) {
                                 com.spire.presentation.packages.sprkam recoveredValue236 = this.spr_u250E__u233E_((java.lang.String)(recoveredValue229), (java.security.cert.Certificate)(recoveredValue233));
                                 com.spire.presentation.packages.sprkam recoveredValue237 = recoveredValue236;
                                 ((com.spire.presentation.packages.sprrvm)(recoveredValue28)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue237));
                                 java.lang.Object recoveredValue238 = ((java.util.Hashtable)(recoveredValue39)).put((java.lang.Object)(recoveredValue233), (java.lang.Object)(recoveredValue233));
                                 recoveredValue252 = (java.lang.String)(recoveredValue229);
                     recoveredValue253 = (java.security.cert.Certificate)(recoveredValue233);
                     recoveredValue254 = (com.spire.presentation.packages.sprkam)(recoveredValue237);
                                 break tryExitrecoveredValue226;
                              } else {
                                 
                                 break tryExitrecoveredValue225;
                              }
                           } catch (java.security.cert.CertificateEncodingException recoveredValue241) {
                              java.io.IOException recoveredValue251 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(("i\u001a^\u0007^HI\u0006O\u0007H\u0001B\u000f\f\u000bI\u001aX\u0001J\u0001O\tX\r\u0016H"))))))))).append((java.lang.String)((((java.security.cert.CertificateEncodingException)(recoveredValue241)).toString())))))).toString())));
                              throw recoveredValue251;
                           }
                           }
                           java.util.Enumeration recoveredValue255 = (java.util.Enumeration)(recoveredValue48);
                           recoveredValue49 = recoveredValue255;
                           continue looprecoveredValue50;
                     
                           }
                           java.util.Enumeration recoveredValue256 = (java.util.Enumeration)(recoveredValue48);
                           recoveredValue49 = recoveredValue256;
                           continue looprecoveredValue50;
                        }
                     }
                  } else {
                     java.lang.String recoveredValue396;
                     java.security.cert.Certificate recoveredValue397;
                     int recoveredValue398;
                     com.spire.presentation.packages.sprtom recoveredValue399;
                     com.spire.presentation.packages.sprrvm recoveredValue400;
                     com.spire.presentation.packages.sprkam recoveredValue401;
                     tryExitrecoveredValue257: {
               try {
                        java.lang.Object recoveredValue258 = ((java.util.Enumeration)(recoveredValue42)).nextElement();
                        java.lang.String recoveredValue259 = (java.lang.String)((java.lang.Object)(recoveredValue258));
                        java.lang.String recoveredValue260 = recoveredValue259;
                        java.security.cert.Certificate recoveredValue261 = ((com.spire.presentation.packages.spreej)(this)).engineGetCertificate((java.lang.String)(recoveredValue260));
                        java.security.cert.Certificate recoveredValue262 = recoveredValue261;
                        int recoveredValue263 = 0;
                        com.spire.presentation.packages.sprtom recoveredValue269 = new com.spire.presentation.packages.sprtom((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u2449_)), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])((((java.security.cert.Certificate)(recoveredValue262)).getEncoded()))))));
                        com.spire.presentation.packages.sprtom recoveredValue270 = recoveredValue269;
                        com.spire.presentation.packages.sprrvm recoveredValue272 = new com.spire.presentation.packages.sprrvm();
                        com.spire.presentation.packages.sprrvm recoveredValue273 = recoveredValue272;
                        boolean recoveredValue274 = ((java.lang.Object)(recoveredValue262) instanceof com.spire.presentation.packages.sprof);
                        if ((recoveredValue274 ? 1 : 0) == 0) {
                           joinrecoveredValue275: {
                     if (recoveredValue263 != 0) {
                              
                              break joinrecoveredValue275;
                           } else {
                              com.spire.presentation.packages.sprrvm recoveredValue278 = new com.spire.presentation.packages.sprrvm();
                              com.spire.presentation.packages.sprrvm recoveredValue279 = recoveredValue278;
                              com.spire.presentation.packages.sprlem recoveredValue280 = com.spire.presentation.packages.sprdl.spr_u2018_;
                              ((com.spire.presentation.packages.sprrvm)(recoveredValue279)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue280));
                              com.spire.presentation.packages.sprocn recoveredValue284 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((this.spr_u250F__u2022_((java.security.PublicKey)((((java.security.cert.Certificate)(recoveredValue262)).getPublicKey()))))));
                              ((com.spire.presentation.packages.sprrvm)(recoveredValue279)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue284));
                              com.spire.presentation.packages.sprcen recoveredValue286 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue279));
                              ((com.spire.presentation.packages.sprrvm)(recoveredValue273)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue286));
                              com.spire.presentation.packages.sprrvm recoveredValue288 = new com.spire.presentation.packages.sprrvm();
                              com.spire.presentation.packages.sprrvm recoveredValue289 = recoveredValue288;
                              com.spire.presentation.packages.sprlem recoveredValue290 = com.spire.presentation.packages.sprdl.spr_u233C_;
                              ((com.spire.presentation.packages.sprrvm)(recoveredValue288)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue290));
                              com.spire.presentation.packages.sprocn recoveredValue294 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprzen((java.lang.String)(recoveredValue260)))));
                              ((com.spire.presentation.packages.sprrvm)(recoveredValue288)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue294));
                              com.spire.presentation.packages.sprcen recoveredValue296 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue289));
                              ((com.spire.presentation.packages.sprrvm)(recoveredValue273)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue296));
                              
                              break joinrecoveredValue275;
                           }
                           }
                           com.spire.presentation.packages.sprkam recoveredValue303 = new com.spire.presentation.packages.sprkam((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u250F_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprtom)(recoveredValue270)).spr_u201C_())), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprrvm)(recoveredValue273)))));
                           com.spire.presentation.packages.sprkam recoveredValue304 = recoveredValue303;
                           ((com.spire.presentation.packages.sprrvm)(recoveredValue28)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue304));
                           java.lang.Object recoveredValue305 = ((java.util.Hashtable)(recoveredValue39)).put((java.lang.Object)(recoveredValue262), (java.lang.Object)(recoveredValue262));
                           recoveredValue396 = (java.lang.String)(recoveredValue260);
               recoveredValue397 = (java.security.cert.Certificate)(recoveredValue262);
               recoveredValue398 = (int)(recoveredValue263);
               recoveredValue399 = (com.spire.presentation.packages.sprtom)(recoveredValue270);
               recoveredValue400 = (com.spire.presentation.packages.sprrvm)(recoveredValue273);
               recoveredValue401 = (com.spire.presentation.packages.sprkam)(recoveredValue304);
                           break tryExitrecoveredValue257;
                        } else {
                           com.spire.presentation.packages.sprof recoveredValue307 = (com.spire.presentation.packages.sprof)((java.lang.Object)(recoveredValue262));
                           com.spire.presentation.packages.sprof recoveredValue308 = recoveredValue307;
                           com.spire.presentation.packages.sprlem recoveredValue309 = com.spire.presentation.packages.sprdl.spr_u233C_;
                           com.spire.presentation.packages.sprco recoveredValue310 = ((com.spire.presentation.packages.sprof)(recoveredValue307)).spr_u25CD__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue309));
                           com.spire.presentation.packages.sprfcn recoveredValue311 = (com.spire.presentation.packages.sprfcn)((java.lang.Object)(recoveredValue310));
                           com.spire.presentation.packages.sprfcn recoveredValue312 = recoveredValue311;
                           joinrecoveredValue313: {
                     if (recoveredValue311 == null) {
                              com.spire.presentation.packages.sprlem recoveredValue314 = com.spire.presentation.packages.sprdl.spr_u233C_;
                              com.spire.presentation.packages.sprzen recoveredValue316 = new com.spire.presentation.packages.sprzen((java.lang.String)(recoveredValue260));
                              ((com.spire.presentation.packages.sprof)(recoveredValue308)).spr_u215F__uFEFF__u2014_((com.spire.presentation.packages.sprlem)(recoveredValue314), (com.spire.presentation.packages.sprco)(recoveredValue316));
                              
                              break joinrecoveredValue313;
                           } else {
                              java.lang.String recoveredValue318 = ((com.spire.presentation.packages.sprfcn)(recoveredValue312)).spr_u2327_();
                              boolean recoveredValue319 = ((java.lang.String)(recoveredValue318)).equals((java.lang.Object)(recoveredValue260));
                              if ((recoveredValue319 ? 1 : 0) != 0) {
                                 
                                 break joinrecoveredValue313;
                              } else {
                                 com.spire.presentation.packages.sprlem recoveredValue321 = com.spire.presentation.packages.sprdl.spr_u233C_;
                                 com.spire.presentation.packages.sprzen recoveredValue323 = new com.spire.presentation.packages.sprzen((java.lang.String)(recoveredValue260));
                                 ((com.spire.presentation.packages.sprof)(recoveredValue308)).spr_u215F__uFEFF__u2014_((com.spire.presentation.packages.sprlem)(recoveredValue321), (com.spire.presentation.packages.sprco)(recoveredValue323));
                                 
                                 break joinrecoveredValue313;
                              }
                           }
                           }
                           com.spire.presentation.packages.sprlem recoveredValue325 = com.spire.presentation.packages.sprdl.spr_u2018_;
                           com.spire.presentation.packages.sprco recoveredValue326 = ((com.spire.presentation.packages.sprof)(recoveredValue308)).spr_u25CD__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue325));
                           joinrecoveredValue327: {
                     if (recoveredValue326 != null) {
                              
                              break joinrecoveredValue327;
                           } else {
                              com.spire.presentation.packages.sprlem recoveredValue329 = com.spire.presentation.packages.sprdl.spr_u2018_;
                              java.security.PublicKey recoveredValue330 = ((java.security.cert.Certificate)(recoveredValue262)).getPublicKey();
                              com.spire.presentation.packages.sprvim recoveredValue331 = this.spr_u250F__u2022_((java.security.PublicKey)(recoveredValue330));
                              ((com.spire.presentation.packages.sprof)(recoveredValue308)).spr_u215F__uFEFF__u2014_((com.spire.presentation.packages.sprlem)(recoveredValue329), (com.spire.presentation.packages.sprco)(recoveredValue331));
                              
                              break joinrecoveredValue327;
                           }
                           }
                           java.util.Enumeration recoveredValue333 = ((com.spire.presentation.packages.sprof)(recoveredValue308)).spr_u2109_();
                           java.util.Enumeration recoveredValue334 = recoveredValue333;
                           int recoveredValue335 = (int)(recoveredValue263);
                           java.util.Enumeration recoveredValue336 = (java.util.Enumeration)(recoveredValue333);
                           looprecoveredValue337: while (true) {
                              boolean recoveredValue338 = ((java.util.Enumeration)(recoveredValue336)).hasMoreElements();
                              if ((recoveredValue338 ? 1 : 0) == 0) {
                                 joinrecoveredValue339: {
                           if (recoveredValue335 != 0) {
                                    
                                    break joinrecoveredValue339;
                                 } else {
                                    com.spire.presentation.packages.sprrvm recoveredValue342 = new com.spire.presentation.packages.sprrvm();
                                    com.spire.presentation.packages.sprrvm recoveredValue343 = recoveredValue342;
                                    com.spire.presentation.packages.sprlem recoveredValue344 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                    ((com.spire.presentation.packages.sprrvm)(recoveredValue343)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue344));
                                    com.spire.presentation.packages.sprocn recoveredValue348 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((this.spr_u250F__u2022_((java.security.PublicKey)((((java.security.cert.Certificate)(recoveredValue262)).getPublicKey()))))));
                                    ((com.spire.presentation.packages.sprrvm)(recoveredValue343)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue348));
                                    com.spire.presentation.packages.sprcen recoveredValue350 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue343));
                                    ((com.spire.presentation.packages.sprrvm)(recoveredValue273)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue350));
                                    com.spire.presentation.packages.sprrvm recoveredValue352 = new com.spire.presentation.packages.sprrvm();
                                    com.spire.presentation.packages.sprrvm recoveredValue353 = recoveredValue352;
                                    com.spire.presentation.packages.sprlem recoveredValue354 = com.spire.presentation.packages.sprdl.spr_u233C_;
                                    ((com.spire.presentation.packages.sprrvm)(recoveredValue352)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue354));
                                    com.spire.presentation.packages.sprocn recoveredValue358 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprzen((java.lang.String)(recoveredValue260)))));
                                    ((com.spire.presentation.packages.sprrvm)(recoveredValue352)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue358));
                                    com.spire.presentation.packages.sprcen recoveredValue360 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue353));
                                    ((com.spire.presentation.packages.sprrvm)(recoveredValue273)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue360));
                                    
                                    break joinrecoveredValue339;
                                 }
                                 }
                                 com.spire.presentation.packages.sprkam recoveredValue367 = new com.spire.presentation.packages.sprkam((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u250F_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprtom)(recoveredValue270)).spr_u201C_())), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprrvm)(recoveredValue273)))));
                                 com.spire.presentation.packages.sprkam recoveredValue368 = recoveredValue367;
                                 ((com.spire.presentation.packages.sprrvm)(recoveredValue28)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue368));
                                 java.lang.Object recoveredValue369 = ((java.util.Hashtable)(recoveredValue39)).put((java.lang.Object)(recoveredValue262), (java.lang.Object)(recoveredValue262));
                                 recoveredValue396 = (java.lang.String)(recoveredValue260);
               recoveredValue397 = (java.security.cert.Certificate)(recoveredValue262);
               recoveredValue398 = (int)(recoveredValue335);
               recoveredValue399 = (com.spire.presentation.packages.sprtom)(recoveredValue270);
               recoveredValue400 = (com.spire.presentation.packages.sprrvm)(recoveredValue273);
               recoveredValue401 = (com.spire.presentation.packages.sprkam)(recoveredValue368);
                                 break tryExitrecoveredValue257;
                              } else {
                                 java.lang.Object recoveredValue371 = ((java.util.Enumeration)(recoveredValue334)).nextElement();
                                 com.spire.presentation.packages.sprlem recoveredValue372 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue371));
                                 com.spire.presentation.packages.sprlem recoveredValue373 = recoveredValue372;
                                 com.spire.presentation.packages.sprrvm recoveredValue375 = new com.spire.presentation.packages.sprrvm();
                                 com.spire.presentation.packages.sprrvm recoveredValue376 = recoveredValue375;
                                 ((com.spire.presentation.packages.sprrvm)(recoveredValue376)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue373));
                                 com.spire.presentation.packages.sprocn recoveredValue379 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprof)(recoveredValue308)).spr_u25CD__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue373)))));
                                 ((com.spire.presentation.packages.sprrvm)(recoveredValue376)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue379));
                                 com.spire.presentation.packages.sprcen recoveredValue381 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue376));
                                 ((com.spire.presentation.packages.sprrvm)(recoveredValue273)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue381));
                                 int recoveredValue382 = 1;
                                 int recoveredValue383 = (int)(recoveredValue382);
                                 java.util.Enumeration recoveredValue384 = (java.util.Enumeration)(recoveredValue334);
                                 recoveredValue335 = recoveredValue383;
                                 recoveredValue336 = recoveredValue384;
                                 continue looprecoveredValue337;
                              }
                           }
                        }
                     } catch (java.security.cert.CertificateEncodingException recoveredValue385) {
                        java.io.IOException recoveredValue395 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprkyz.spr_u2156__u201C_((java.lang.String)(("\u000e29/9`..(//)%'k#.2?)-)(!?%q`"))))))))).append((java.lang.String)((((java.security.cert.CertificateEncodingException)(recoveredValue385)).toString())))))).toString())));
                        throw recoveredValue395;
                     }
                     }
                     java.util.Enumeration recoveredValue402 = (java.util.Enumeration)(recoveredValue42);
                     recoveredValue43 = recoveredValue402;
                     continue looprecoveredValue44;
                  }
               }
            } else {
               byte[] recoveredValue403 = new byte[20];
               byte[] recoveredValue404 = recoveredValue403;
               java.security.SecureRandom recoveredValue405 = ((com.spire.presentation.packages.spreej)(this)).spr_u201C_;
               ((java.security.SecureRandom)(recoveredValue405)).nextBytes((byte[])(recoveredValue404));
               java.lang.Object recoveredValue406 = ((java.util.Enumeration)(recoveredValue11)).nextElement();
               java.lang.String recoveredValue407 = (java.lang.String)((java.lang.Object)(recoveredValue406));
               java.lang.String recoveredValue408 = recoveredValue407;
               com.spire.presentation.packages.sprzej recoveredValue409 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
               java.lang.Object recoveredValue410 = ((com.spire.presentation.packages.sprzej)(recoveredValue409)).spr_u251A_((java.lang.String)(recoveredValue408));
               java.security.PrivateKey recoveredValue411 = (java.security.PrivateKey)((java.lang.Object)(recoveredValue410));
               java.security.PrivateKey recoveredValue412 = recoveredValue411;
               com.spire.presentation.packages.sprqrm recoveredValue414 = new com.spire.presentation.packages.sprqrm((byte[])(recoveredValue404), (int)(51200));
               com.spire.presentation.packages.sprqrm recoveredValue415 = recoveredValue414;
               com.spire.presentation.packages.sprlem recoveredValue416 = ((com.spire.presentation.packages.spreej)(this)).spr_u2543_;
               java.lang.String recoveredValue417 = ((com.spire.presentation.packages.sprlem)(recoveredValue416)).spr_u2539__u2018_();
               byte[] recoveredValue418 = ((com.spire.presentation.packages.spreej)(this)).spr_u257A__u233C_((java.lang.String)(recoveredValue417), (java.security.Key)(recoveredValue412), (com.spire.presentation.packages.sprqrm)(recoveredValue415), (char[])(arg1));
               byte[] recoveredValue419 = recoveredValue418;
               com.spire.presentation.packages.sprddm recoveredValue423 = new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.spreej)(this)).spr_u2543_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprqrm)(recoveredValue415)).spr_u201C_())));
               com.spire.presentation.packages.sprddm recoveredValue424 = recoveredValue423;
               com.spire.presentation.packages.sprllm recoveredValue426 = new com.spire.presentation.packages.sprllm((com.spire.presentation.packages.sprddm)(recoveredValue424), (byte[])(recoveredValue419));
               com.spire.presentation.packages.sprllm recoveredValue427 = recoveredValue426;
               int recoveredValue428 = 0;
               com.spire.presentation.packages.sprrvm recoveredValue430 = new com.spire.presentation.packages.sprrvm();
               com.spire.presentation.packages.sprrvm recoveredValue431 = recoveredValue430;
               boolean recoveredValue432 = ((java.lang.Object)(recoveredValue412) instanceof com.spire.presentation.packages.sprof);
               if ((recoveredValue432 ? 1 : 0) == 0) {
                  joinrecoveredValue433: {
            if (recoveredValue428 != 0) {
                     
                     break joinrecoveredValue433;
                  } else {
                     com.spire.presentation.packages.sprrvm recoveredValue436 = new com.spire.presentation.packages.sprrvm();
                     com.spire.presentation.packages.sprrvm recoveredValue437 = recoveredValue436;
                     java.security.cert.Certificate recoveredValue438 = ((com.spire.presentation.packages.spreej)(this)).engineGetCertificate((java.lang.String)(recoveredValue408));
                     java.security.cert.Certificate recoveredValue439 = recoveredValue438;
                     com.spire.presentation.packages.sprlem recoveredValue440 = com.spire.presentation.packages.sprdl.spr_u2018_;
                     ((com.spire.presentation.packages.sprrvm)(recoveredValue437)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue440));
                     com.spire.presentation.packages.sprocn recoveredValue444 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((this.spr_u250F__u2022_((java.security.PublicKey)((((java.security.cert.Certificate)(recoveredValue439)).getPublicKey()))))));
                     ((com.spire.presentation.packages.sprrvm)(recoveredValue437)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue444));
                     com.spire.presentation.packages.sprcen recoveredValue446 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue437));
                     ((com.spire.presentation.packages.sprrvm)(recoveredValue431)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue446));
                     com.spire.presentation.packages.sprrvm recoveredValue448 = new com.spire.presentation.packages.sprrvm();
                     com.spire.presentation.packages.sprrvm recoveredValue449 = recoveredValue448;
                     com.spire.presentation.packages.sprlem recoveredValue450 = com.spire.presentation.packages.sprdl.spr_u233C_;
                     ((com.spire.presentation.packages.sprrvm)(recoveredValue448)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue450));
                     com.spire.presentation.packages.sprocn recoveredValue454 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprzen((java.lang.String)(recoveredValue408)))));
                     ((com.spire.presentation.packages.sprrvm)(recoveredValue448)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue454));
                     com.spire.presentation.packages.sprcen recoveredValue456 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue449));
                     ((com.spire.presentation.packages.sprrvm)(recoveredValue431)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue456));
                     
                     break joinrecoveredValue433;
                  }
                  }
                  com.spire.presentation.packages.sprkam recoveredValue463 = new com.spire.presentation.packages.sprkam((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u322B__u20E1_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprllm)(recoveredValue427)).spr_u201C_())), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprrvm)(recoveredValue431)))));
                  com.spire.presentation.packages.sprkam recoveredValue464 = recoveredValue463;
                  ((com.spire.presentation.packages.sprrvm)(recoveredValue8)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue464));
                  java.util.Enumeration recoveredValue465 = (java.util.Enumeration)(recoveredValue11);
                  recoveredValue12 = recoveredValue465;
                  continue looprecoveredValue13;
               } else {
                  com.spire.presentation.packages.sprof recoveredValue466 = (com.spire.presentation.packages.sprof)((java.lang.Object)(recoveredValue412));
                  com.spire.presentation.packages.sprof recoveredValue467 = recoveredValue466;
                  com.spire.presentation.packages.sprlem recoveredValue468 = com.spire.presentation.packages.sprdl.spr_u233C_;
                  com.spire.presentation.packages.sprco recoveredValue469 = ((com.spire.presentation.packages.sprof)(recoveredValue466)).spr_u25CD__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue468));
                  com.spire.presentation.packages.sprfcn recoveredValue470 = (com.spire.presentation.packages.sprfcn)((java.lang.Object)(recoveredValue469));
                  com.spire.presentation.packages.sprfcn recoveredValue471 = recoveredValue470;
                  joinrecoveredValue472: {
            if (recoveredValue470 == null) {
                     com.spire.presentation.packages.sprlem recoveredValue473 = com.spire.presentation.packages.sprdl.spr_u233C_;
                     com.spire.presentation.packages.sprzen recoveredValue475 = new com.spire.presentation.packages.sprzen((java.lang.String)(recoveredValue408));
                     ((com.spire.presentation.packages.sprof)(recoveredValue467)).spr_u215F__uFEFF__u2014_((com.spire.presentation.packages.sprlem)(recoveredValue473), (com.spire.presentation.packages.sprco)(recoveredValue475));
                     
                     break joinrecoveredValue472;
                  } else {
                     java.lang.String recoveredValue477 = ((com.spire.presentation.packages.sprfcn)(recoveredValue471)).spr_u2327_();
                     boolean recoveredValue478 = ((java.lang.String)(recoveredValue477)).equals((java.lang.Object)(recoveredValue408));
                     if ((recoveredValue478 ? 1 : 0) != 0) {
                        
                        break joinrecoveredValue472;
                     } else {
                        com.spire.presentation.packages.sprlem recoveredValue480 = com.spire.presentation.packages.sprdl.spr_u233C_;
                        com.spire.presentation.packages.sprzen recoveredValue482 = new com.spire.presentation.packages.sprzen((java.lang.String)(recoveredValue408));
                        ((com.spire.presentation.packages.sprof)(recoveredValue467)).spr_u215F__uFEFF__u2014_((com.spire.presentation.packages.sprlem)(recoveredValue480), (com.spire.presentation.packages.sprco)(recoveredValue482));
                        
                        break joinrecoveredValue472;
                     }
                  }
                  }
                  com.spire.presentation.packages.sprlem recoveredValue484 = com.spire.presentation.packages.sprdl.spr_u2018_;
                  com.spire.presentation.packages.sprco recoveredValue485 = ((com.spire.presentation.packages.sprof)(recoveredValue467)).spr_u25CD__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue484));
                  joinrecoveredValue486: {
            if (recoveredValue485 != null) {
                     
                     break joinrecoveredValue486;
                  } else {
                     java.security.cert.Certificate recoveredValue488 = ((com.spire.presentation.packages.spreej)(this)).engineGetCertificate((java.lang.String)(recoveredValue408));
                     java.security.cert.Certificate recoveredValue489 = recoveredValue488;
                     com.spire.presentation.packages.sprlem recoveredValue490 = com.spire.presentation.packages.sprdl.spr_u2018_;
                     java.security.PublicKey recoveredValue491 = ((java.security.cert.Certificate)(recoveredValue489)).getPublicKey();
                     com.spire.presentation.packages.sprvim recoveredValue492 = this.spr_u250F__u2022_((java.security.PublicKey)(recoveredValue491));
                     ((com.spire.presentation.packages.sprof)(recoveredValue467)).spr_u215F__uFEFF__u2014_((com.spire.presentation.packages.sprlem)(recoveredValue490), (com.spire.presentation.packages.sprco)(recoveredValue492));
                     
                     break joinrecoveredValue486;
                  }
                  }
                  java.util.Enumeration recoveredValue494 = ((com.spire.presentation.packages.sprof)(recoveredValue467)).spr_u2109_();
                  java.util.Enumeration recoveredValue495 = recoveredValue494;
                  int recoveredValue496 = (int)(recoveredValue428);
                  java.util.Enumeration recoveredValue497 = (java.util.Enumeration)(recoveredValue494);
                  looprecoveredValue498: while (true) {
                     boolean recoveredValue499 = ((java.util.Enumeration)(recoveredValue497)).hasMoreElements();
                     if ((recoveredValue499 ? 1 : 0) == 0) {
                        joinrecoveredValue500: {
                  if (recoveredValue496 != 0) {
                           
                           break joinrecoveredValue500;
                        } else {
                           com.spire.presentation.packages.sprrvm recoveredValue503 = new com.spire.presentation.packages.sprrvm();
                           com.spire.presentation.packages.sprrvm recoveredValue504 = recoveredValue503;
                           java.security.cert.Certificate recoveredValue505 = ((com.spire.presentation.packages.spreej)(this)).engineGetCertificate((java.lang.String)(recoveredValue408));
                           java.security.cert.Certificate recoveredValue506 = recoveredValue505;
                           com.spire.presentation.packages.sprlem recoveredValue507 = com.spire.presentation.packages.sprdl.spr_u2018_;
                           ((com.spire.presentation.packages.sprrvm)(recoveredValue504)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue507));
                           com.spire.presentation.packages.sprocn recoveredValue511 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((this.spr_u250F__u2022_((java.security.PublicKey)((((java.security.cert.Certificate)(recoveredValue506)).getPublicKey()))))));
                           ((com.spire.presentation.packages.sprrvm)(recoveredValue504)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue511));
                           com.spire.presentation.packages.sprcen recoveredValue513 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue504));
                           ((com.spire.presentation.packages.sprrvm)(recoveredValue431)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue513));
                           com.spire.presentation.packages.sprrvm recoveredValue515 = new com.spire.presentation.packages.sprrvm();
                           com.spire.presentation.packages.sprrvm recoveredValue516 = recoveredValue515;
                           com.spire.presentation.packages.sprlem recoveredValue517 = com.spire.presentation.packages.sprdl.spr_u233C_;
                           ((com.spire.presentation.packages.sprrvm)(recoveredValue515)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue517));
                           com.spire.presentation.packages.sprocn recoveredValue521 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprzen((java.lang.String)(recoveredValue408)))));
                           ((com.spire.presentation.packages.sprrvm)(recoveredValue515)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue521));
                           com.spire.presentation.packages.sprcen recoveredValue523 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue516));
                           ((com.spire.presentation.packages.sprrvm)(recoveredValue431)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue523));
                           
                           break joinrecoveredValue500;
                        }
                        }
                        com.spire.presentation.packages.sprkam recoveredValue530 = new com.spire.presentation.packages.sprkam((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u322B__u20E1_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprllm)(recoveredValue427)).spr_u201C_())), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprrvm)(recoveredValue431)))));
                        com.spire.presentation.packages.sprkam recoveredValue531 = recoveredValue530;
                        ((com.spire.presentation.packages.sprrvm)(recoveredValue8)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue531));
                        java.util.Enumeration recoveredValue532 = (java.util.Enumeration)(recoveredValue11);
                        recoveredValue12 = recoveredValue532;
                        continue looprecoveredValue13;
                     } else {
                        java.lang.Object recoveredValue533 = ((java.util.Enumeration)(recoveredValue495)).nextElement();
                        com.spire.presentation.packages.sprlem recoveredValue534 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue533));
                        com.spire.presentation.packages.sprlem recoveredValue535 = recoveredValue534;
                        com.spire.presentation.packages.sprrvm recoveredValue537 = new com.spire.presentation.packages.sprrvm();
                        com.spire.presentation.packages.sprrvm recoveredValue538 = recoveredValue537;
                        ((com.spire.presentation.packages.sprrvm)(recoveredValue538)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue535));
                        com.spire.presentation.packages.sprocn recoveredValue541 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprof)(recoveredValue467)).spr_u25CD__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue535)))));
                        ((com.spire.presentation.packages.sprrvm)(recoveredValue538)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue541));
                        int recoveredValue542 = 1;
                        com.spire.presentation.packages.sprcen recoveredValue544 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue538));
                        ((com.spire.presentation.packages.sprrvm)(recoveredValue431)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue544));
                        int recoveredValue545 = (int)(recoveredValue542);
                        java.util.Enumeration recoveredValue546 = (java.util.Enumeration)(recoveredValue495);
                        recoveredValue496 = recoveredValue545;
                        recoveredValue497 = recoveredValue546;
                        continue looprecoveredValue498;
                     }
                  }
               }
            }
         }
      } else {
         if (arg1 != null) {
            com.spire.presentation.packages.sprrvm recoveredValue548 = new com.spire.presentation.packages.sprrvm();
            com.spire.presentation.packages.sprrvm recoveredValue549 = recoveredValue548;
            com.spire.presentation.packages.sprzej recoveredValue550 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
            java.util.Enumeration recoveredValue551 = ((com.spire.presentation.packages.sprzej)(recoveredValue550)).spr_u233C__u2013_();
            java.util.Enumeration recoveredValue552 = recoveredValue551;
            java.util.Enumeration recoveredValue553 = (java.util.Enumeration)(recoveredValue551);
            looprecoveredValue554: while (true) {
               boolean recoveredValue555 = ((java.util.Enumeration)(recoveredValue553)).hasMoreElements();
               if ((recoveredValue555 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprcen recoveredValue557 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue549));
                  java.lang.String recoveredValue558 = "DER";
                  byte[] recoveredValue559 = ((com.spire.presentation.packages.sprcen)(recoveredValue557)).spr_u2339__u201C_((java.lang.String)(recoveredValue558));
                  byte[] recoveredValue560 = recoveredValue559;
                  com.spire.presentation.packages.sprfwm recoveredValue562 = new com.spire.presentation.packages.sprfwm((byte[])(recoveredValue560));
                  com.spire.presentation.packages.sprfwm recoveredValue563 = recoveredValue562;
                  byte[] recoveredValue564 = new byte[20];
                  byte[] recoveredValue565 = recoveredValue564;
                  java.security.SecureRandom recoveredValue566 = ((com.spire.presentation.packages.spreej)(this)).spr_u201C_;
                  ((java.security.SecureRandom)(recoveredValue566)).nextBytes((byte[])(recoveredValue565));
                  com.spire.presentation.packages.sprrvm recoveredValue568 = new com.spire.presentation.packages.sprrvm();
                  com.spire.presentation.packages.sprrvm recoveredValue569 = recoveredValue568;
                  com.spire.presentation.packages.sprqrm recoveredValue571 = new com.spire.presentation.packages.sprqrm((byte[])(recoveredValue565), (int)(51200));
                  com.spire.presentation.packages.sprqrm recoveredValue572 = recoveredValue571;
                  com.spire.presentation.packages.sprddm recoveredValue576 = new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.spreej)(this)).spr_u258B__uFEFF__u2014_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprqrm)(recoveredValue572)).spr_u201C_())));
                  com.spire.presentation.packages.sprddm recoveredValue577 = recoveredValue576;
                  java.util.Hashtable recoveredValue579 = new java.util.Hashtable();
                  java.util.Hashtable recoveredValue580 = recoveredValue579;
                  com.spire.presentation.packages.sprzej recoveredValue581 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                  java.util.Enumeration recoveredValue582 = ((com.spire.presentation.packages.sprzej)(recoveredValue581)).spr_u233C__u2013_();
                  java.util.Enumeration recoveredValue583 = recoveredValue582;
                  java.util.Enumeration recoveredValue584 = (java.util.Enumeration)(recoveredValue582);
                  looprecoveredValue585: while (true) {
                     boolean recoveredValue586 = ((java.util.Enumeration)(recoveredValue584)).hasMoreElements();
                     if ((recoveredValue586 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprzej recoveredValue587 = ((com.spire.presentation.packages.spreej)(this)).spr_u2579__uFEFF__u2014_;
                        java.util.Enumeration recoveredValue588 = ((com.spire.presentation.packages.sprzej)(recoveredValue587)).spr_u233C__u2013_();
                        java.util.Enumeration recoveredValue589 = recoveredValue588;
                        java.util.Enumeration recoveredValue590 = (java.util.Enumeration)(recoveredValue588);
                        looprecoveredValue591: while (true) {
                           boolean recoveredValue592 = ((java.util.Enumeration)(recoveredValue590)).hasMoreElements();
                           if ((recoveredValue592 ? 1 : 0) == 0) {
                              java.util.Set recoveredValue593 = this.spr_u222B__u233E_();
                              java.util.Set recoveredValue594 = recoveredValue593;
                              java.util.Hashtable recoveredValue595 = ((com.spire.presentation.packages.spreej)(this)).spr_u2018_;
                              java.util.Enumeration recoveredValue596 = ((java.util.Hashtable)(recoveredValue595)).keys();
                              java.util.Enumeration recoveredValue597 = recoveredValue596;
                              java.util.Enumeration recoveredValue598 = (java.util.Enumeration)(recoveredValue596);
                              looprecoveredValue599: while (true) {
                                 boolean recoveredValue600 = ((java.util.Enumeration)(recoveredValue598)).hasMoreElements();
                                 if ((recoveredValue600 ? 1 : 0) == 0) {
                                    com.spire.presentation.packages.sprcen recoveredValue602 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue569));
                                    java.lang.String recoveredValue603 = "DER";
                                    byte[] recoveredValue604 = ((com.spire.presentation.packages.sprcen)(recoveredValue602)).spr_u2339__u201C_((java.lang.String)(recoveredValue603));
                                    byte[] recoveredValue605 = recoveredValue604;
                                    byte[] recoveredValue606 = ((com.spire.presentation.packages.spreej)(this)).spr_u252B__u233E_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprddm)(recoveredValue577), (char[])(arg1), (boolean)(((0 & 1) != 0)), (byte[])(recoveredValue605));
                                    byte[] recoveredValue607 = recoveredValue606;
                                    com.spire.presentation.packages.sprerm recoveredValue612 = new com.spire.presentation.packages.sprerm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u224C_)), (com.spire.presentation.packages.sprddm)(recoveredValue577), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfwm((byte[])(recoveredValue607)))));
                                    com.spire.presentation.packages.sprerm recoveredValue613 = recoveredValue612;
                                    com.spire.presentation.packages.spruom[] recoveredValue614 = new com.spire.presentation.packages.spruom[2];
                                    com.spire.presentation.packages.spruom recoveredValue617 = new com.spire.presentation.packages.spruom((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u224C_)), (com.spire.presentation.packages.sprco)(recoveredValue563));
                                    ((java.lang.Object[])(recoveredValue614))[0] = recoveredValue617;
                                    com.spire.presentation.packages.spruom recoveredValue621 = new com.spire.presentation.packages.spruom((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u2449__uFEFF__u2014_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprerm)(recoveredValue613)).spr_u201C_())));
                                    ((java.lang.Object[])(recoveredValue614))[1] = recoveredValue621;
                                    com.spire.presentation.packages.spruom[] recoveredValue622 = recoveredValue614;
                                    com.spire.presentation.packages.sprelm recoveredValue624 = new com.spire.presentation.packages.sprelm((com.spire.presentation.packages.spruom[])(recoveredValue622));
                                    com.spire.presentation.packages.sprelm recoveredValue625 = recoveredValue624;
                                    java.lang.String recoveredValue631;
                                    joinrecoveredValue626: {
                              if ((arg2 ? 1 : 0) == 0) {
                                       java.lang.String recoveredValue627 = "BER";
                                       recoveredValue631 = (java.lang.String)(recoveredValue627);
                                       break joinrecoveredValue626;
                                    } else {
                                       java.lang.String recoveredValue629 = "DER";
                                       recoveredValue631 = (java.lang.String)(recoveredValue629);
                                       break joinrecoveredValue626;
                                    }
                                    }
                                    byte[] recoveredValue632 = ((com.spire.presentation.packages.sprelm)(recoveredValue624)).spr_u2339__u201C_((java.lang.String)(recoveredValue631));
                                    byte[] recoveredValue633 = recoveredValue632;
                                    com.spire.presentation.packages.spruom recoveredValue638 = new com.spire.presentation.packages.spruom((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u224C_)), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfwm((byte[])(recoveredValue633)))));
                                    com.spire.presentation.packages.spruom recoveredValue639 = recoveredValue638;
                                    int recoveredValue640 = ((com.spire.presentation.packages.spreej)(this)).spr_u203C_;
                                    byte[] recoveredValue641 = new byte[recoveredValue640];
                                    byte[] recoveredValue642 = recoveredValue641;
                                    java.security.SecureRandom recoveredValue643 = ((com.spire.presentation.packages.spreej)(this)).spr_u201C_;
                                    ((java.security.SecureRandom)(recoveredValue643)).nextBytes((byte[])(recoveredValue642));
                                    com.spire.presentation.packages.sprco recoveredValue644 = ((com.spire.presentation.packages.spruom)(recoveredValue639)).spr_uFE34__uFEFF__u2014_();
                                    com.spire.presentation.packages.sproug recoveredValue645 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue644));
                                    byte[] recoveredValue646 = ((com.spire.presentation.packages.sproug)(recoveredValue645)).spr_u222D__u21C6_();
                                    byte[] recoveredValue647 = recoveredValue646;
                                    com.spire.presentation.packages.sprcpm recoveredValue674;
                                    byte[] recoveredValue675;
                                    com.spire.presentation.packages.sprdim recoveredValue676;
                                    tryExitrecoveredValue648: {
                              try {
                                       com.spire.presentation.packages.sprddm recoveredValue649 = ((com.spire.presentation.packages.spreej)(this)).spr_u25D1_;
                                       com.spire.presentation.packages.sprlem recoveredValue650 = ((com.spire.presentation.packages.sprddm)(recoveredValue649)).spr_u250F_();
                                       int recoveredValue651 = ((com.spire.presentation.packages.spreej)(this)).spr_u2507__uFEFF__u2014_;
                                       byte[] recoveredValue652 = this.spr_u250B__u233E_((com.spire.presentation.packages.sprlem)(recoveredValue650), (byte[])(recoveredValue642), (int)(recoveredValue651), (char[])(arg1), (boolean)(((0 & 1) != 0)), (byte[])(recoveredValue647));
                                       byte[] recoveredValue653 = recoveredValue652;
                                       com.spire.presentation.packages.sprdim recoveredValue656 = new com.spire.presentation.packages.sprdim((com.spire.presentation.packages.sprddm)((((com.spire.presentation.packages.spreej)(this)).spr_u25D1_)), (byte[])(recoveredValue653));
                                       com.spire.presentation.packages.sprdim recoveredValue657 = recoveredValue656;
                                       com.spire.presentation.packages.sprcpm recoveredValue660 = new com.spire.presentation.packages.sprcpm((com.spire.presentation.packages.sprdim)(recoveredValue657), (byte[])(recoveredValue642), (int)((((com.spire.presentation.packages.spreej)(this)).spr_u2507__uFEFF__u2014_)));
                                       com.spire.presentation.packages.sprcpm recoveredValue661 = recoveredValue660;
                                       recoveredValue674 = (com.spire.presentation.packages.sprcpm)(recoveredValue661);
                              recoveredValue675 = (byte[])(recoveredValue653);
                              recoveredValue676 = (com.spire.presentation.packages.sprdim)(recoveredValue657);
                                       break tryExitrecoveredValue648;
                                    } catch (java.lang.Exception recoveredValue663) {
                                       java.io.IOException recoveredValue673 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(("I\u001a^\u0007^HO\u0007B\u001bX\u001aY\u000bX\u0001B\u000f\f%m+\u0016H"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue663)).toString())))))).toString())));
                                       throw recoveredValue673;
                                    }
                                    }
                                    com.spire.presentation.packages.sprysm recoveredValue678 = new com.spire.presentation.packages.sprysm((com.spire.presentation.packages.spruom)(recoveredValue639), (com.spire.presentation.packages.sprcpm)(recoveredValue674));
                                    com.spire.presentation.packages.sprysm recoveredValue679 = recoveredValue678;
                                    java.lang.String recoveredValue685;
                                    joinrecoveredValue680: {
                              if ((arg2 ? 1 : 0) == 0) {
                                       java.lang.String recoveredValue681 = "BER";
                                       recoveredValue685 = (java.lang.String)(recoveredValue681);
                                       break joinrecoveredValue680;
                                    } else {
                                       java.lang.String recoveredValue683 = "DER";
                                       recoveredValue685 = (java.lang.String)(recoveredValue683);
                                       break joinrecoveredValue680;
                                    }
                                    }
                                    ((com.spire.presentation.packages.sprysm)(recoveredValue678)).spr_u2512__u222D_((java.io.OutputStream)(arg0), (java.lang.String)(recoveredValue685));
                                    return;
                                 } else {
                                    com.spire.presentation.packages.sprpej recoveredValue759;
                                    java.security.cert.Certificate recoveredValue760;
                                    com.spire.presentation.packages.sprtom recoveredValue761;
                                    com.spire.presentation.packages.sprrvm recoveredValue762;
                                    com.spire.presentation.packages.sprkam recoveredValue763;
                                    tryExitrecoveredValue686: {
                              tryExitrecoveredValue687: {
                              try {
                                       java.lang.Object recoveredValue688 = ((java.util.Enumeration)(recoveredValue597)).nextElement();
                                       com.spire.presentation.packages.sprpej recoveredValue689 = (com.spire.presentation.packages.sprpej)((java.lang.Object)(recoveredValue688));
                                       com.spire.presentation.packages.sprpej recoveredValue690 = recoveredValue689;
                                       java.util.Hashtable recoveredValue691 = ((com.spire.presentation.packages.spreej)(this)).spr_u2018_;
                                       java.lang.Object recoveredValue692 = ((java.util.Hashtable)(recoveredValue691)).get((java.lang.Object)(recoveredValue690));
                                       java.security.cert.Certificate recoveredValue693 = (java.security.cert.Certificate)((java.lang.Object)(recoveredValue692));
                                       java.security.cert.Certificate recoveredValue694 = recoveredValue693;
                                       boolean recoveredValue695 = ((java.util.Set)(recoveredValue594)).contains((java.lang.Object)(recoveredValue694));
                                       if ((recoveredValue695 ? 1 : 0) != 0) {
                                          java.lang.Object recoveredValue696 = ((java.util.Hashtable)(recoveredValue580)).get((java.lang.Object)(recoveredValue694));
                                          if (recoveredValue696 == null) {
                                             com.spire.presentation.packages.sprtom recoveredValue702 = new com.spire.presentation.packages.sprtom((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u2449_)), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])((((java.security.cert.Certificate)(recoveredValue694)).getEncoded()))))));
                                             com.spire.presentation.packages.sprtom recoveredValue703 = recoveredValue702;
                                             com.spire.presentation.packages.sprrvm recoveredValue705 = new com.spire.presentation.packages.sprrvm();
                                             com.spire.presentation.packages.sprrvm recoveredValue706 = recoveredValue705;
                                             boolean recoveredValue707 = ((java.lang.Object)(recoveredValue694) instanceof com.spire.presentation.packages.sprof);
                                             if ((recoveredValue707 ? 1 : 0) == 0) {
                                                com.spire.presentation.packages.sprkam recoveredValue713 = new com.spire.presentation.packages.sprkam((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u250F_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprtom)(recoveredValue703)).spr_u201C_())), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprrvm)(recoveredValue706)))));
                                                com.spire.presentation.packages.sprkam recoveredValue714 = recoveredValue713;
                                                ((com.spire.presentation.packages.sprrvm)(recoveredValue569)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue714));
                                                recoveredValue759 = (com.spire.presentation.packages.sprpej)(recoveredValue690);
                              recoveredValue760 = (java.security.cert.Certificate)(recoveredValue694);
                              recoveredValue761 = (com.spire.presentation.packages.sprtom)(recoveredValue703);
                              recoveredValue762 = (com.spire.presentation.packages.sprrvm)(recoveredValue706);
                              recoveredValue763 = (com.spire.presentation.packages.sprkam)(recoveredValue714);
                                                break tryExitrecoveredValue687;
                                             } else {
                                                com.spire.presentation.packages.sprof recoveredValue716 = (com.spire.presentation.packages.sprof)((java.lang.Object)(recoveredValue694));
                                                com.spire.presentation.packages.sprof recoveredValue717 = recoveredValue716;
                                                java.util.Enumeration recoveredValue718 = ((com.spire.presentation.packages.sprof)(recoveredValue716)).spr_u2109_();
                                                java.util.Enumeration recoveredValue719 = recoveredValue718;
                                                java.util.Enumeration recoveredValue720 = (java.util.Enumeration)(recoveredValue718);
                                                looprecoveredValue721: while (true) {
                                                   boolean recoveredValue722 = ((java.util.Enumeration)(recoveredValue720)).hasMoreElements();
                                                   if ((recoveredValue722 ? 1 : 0) == 0) {
                                                      com.spire.presentation.packages.sprkam recoveredValue728 = new com.spire.presentation.packages.sprkam((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u250F_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprtom)(recoveredValue703)).spr_u201C_())), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprrvm)(recoveredValue706)))));
                                                      com.spire.presentation.packages.sprkam recoveredValue729 = recoveredValue728;
                                                      ((com.spire.presentation.packages.sprrvm)(recoveredValue569)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue729));
                                                      recoveredValue759 = (com.spire.presentation.packages.sprpej)(recoveredValue690);
                              recoveredValue760 = (java.security.cert.Certificate)(recoveredValue694);
                              recoveredValue761 = (com.spire.presentation.packages.sprtom)(recoveredValue703);
                              recoveredValue762 = (com.spire.presentation.packages.sprrvm)(recoveredValue706);
                              recoveredValue763 = (com.spire.presentation.packages.sprkam)(recoveredValue729);
                                                      break tryExitrecoveredValue687;
                                                   } else {
                                                      java.lang.Object recoveredValue731 = ((java.util.Enumeration)(recoveredValue719)).nextElement();
                                                      com.spire.presentation.packages.sprlem recoveredValue732 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue731));
                                                      com.spire.presentation.packages.sprlem recoveredValue733 = recoveredValue732;
                                                      com.spire.presentation.packages.sprlem recoveredValue734 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                                      boolean recoveredValue735 = ((com.spire.presentation.packages.sprlem)(recoveredValue732)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue734));
                                                      if ((recoveredValue735 ? 1 : 0) == 0) {
                                                         com.spire.presentation.packages.sprrvm recoveredValue737 = new com.spire.presentation.packages.sprrvm();
                                                         com.spire.presentation.packages.sprrvm recoveredValue738 = recoveredValue737;
                                                         ((com.spire.presentation.packages.sprrvm)(recoveredValue738)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue733));
                                                         com.spire.presentation.packages.sprocn recoveredValue741 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprof)(recoveredValue717)).spr_u25CD__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue733)))));
                                                         ((com.spire.presentation.packages.sprrvm)(recoveredValue738)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue741));
                                                         com.spire.presentation.packages.sprcen recoveredValue743 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue738));
                                                         ((com.spire.presentation.packages.sprrvm)(recoveredValue706)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue743));
                                                         java.util.Enumeration recoveredValue744 = (java.util.Enumeration)(recoveredValue719);
                                                         recoveredValue720 = recoveredValue744;
                                                         continue looprecoveredValue721;
                                                      } else {
                                                         java.util.Enumeration recoveredValue745 = (java.util.Enumeration)(recoveredValue719);
                                                         recoveredValue720 = recoveredValue745;
                                                         continue looprecoveredValue721;
                                                      }
                                                   }
                                                }
                                             }
                                          } else {
                                             
                                             break tryExitrecoveredValue686;
                                          }
                                       } else {
                                          
                                          break tryExitrecoveredValue686;
                                       }
                                    } catch (java.security.cert.CertificateEncodingException recoveredValue748) {
                                       java.io.IOException recoveredValue758 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprkyz.spr_u2156__u201C_((java.lang.String)(("\u000e29/9`..(//)%'k#.2?)-)(!?%q`"))))))))).append((java.lang.String)((((java.security.cert.CertificateEncodingException)(recoveredValue748)).toString())))))).toString())));
                                       throw recoveredValue758;
                                    }
                                    }
                                    java.util.Enumeration recoveredValue764 = (java.util.Enumeration)(recoveredValue597);
                                    recoveredValue598 = recoveredValue764;
                                    continue looprecoveredValue599;
                              
                                    }
                                    java.util.Enumeration recoveredValue765 = (java.util.Enumeration)(recoveredValue597);
                                    recoveredValue598 = recoveredValue765;
                                    continue looprecoveredValue599;
                                 }
                              }
                           } else {
                              java.lang.String recoveredValue793;
                              java.security.cert.Certificate recoveredValue794;
                              com.spire.presentation.packages.sprkam recoveredValue795;
                              tryExitrecoveredValue766: {
                        tryExitrecoveredValue767: {
                        try {
                                 java.lang.Object recoveredValue768 = ((java.util.Enumeration)(recoveredValue589)).nextElement();
                                 java.lang.String recoveredValue769 = (java.lang.String)((java.lang.Object)(recoveredValue768));
                                 java.lang.String recoveredValue770 = recoveredValue769;
                                 com.spire.presentation.packages.sprzej recoveredValue771 = ((com.spire.presentation.packages.spreej)(this)).spr_u2579__uFEFF__u2014_;
                                 java.lang.Object recoveredValue772 = ((com.spire.presentation.packages.sprzej)(recoveredValue771)).spr_u251A_((java.lang.String)(recoveredValue770));
                                 java.security.cert.Certificate recoveredValue773 = (java.security.cert.Certificate)((java.lang.Object)(recoveredValue772));
                                 java.security.cert.Certificate recoveredValue774 = recoveredValue773;
                                 com.spire.presentation.packages.sprzej recoveredValue775 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                                 java.lang.Object recoveredValue776 = ((com.spire.presentation.packages.sprzej)(recoveredValue775)).spr_u251A_((java.lang.String)(recoveredValue770));
                                 if (recoveredValue776 == null) {
                                    com.spire.presentation.packages.sprkam recoveredValue777 = this.spr_u250E__u233E_((java.lang.String)(recoveredValue770), (java.security.cert.Certificate)(recoveredValue774));
                                    com.spire.presentation.packages.sprkam recoveredValue778 = recoveredValue777;
                                    ((com.spire.presentation.packages.sprrvm)(recoveredValue569)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue778));
                                    java.lang.Object recoveredValue779 = ((java.util.Hashtable)(recoveredValue580)).put((java.lang.Object)(recoveredValue774), (java.lang.Object)(recoveredValue774));
                                    recoveredValue793 = (java.lang.String)(recoveredValue770);
                        recoveredValue794 = (java.security.cert.Certificate)(recoveredValue774);
                        recoveredValue795 = (com.spire.presentation.packages.sprkam)(recoveredValue778);
                                    break tryExitrecoveredValue767;
                                 } else {
                                    
                                    break tryExitrecoveredValue766;
                                 }
                              } catch (java.security.cert.CertificateEncodingException recoveredValue782) {
                                 java.io.IOException recoveredValue792 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprhfd.spr_u2156__u201C_((java.lang.String)(("i\u001a^\u0007^HI\u0006O\u0007H\u0001B\u000f\f\u000bI\u001aX\u0001J\u0001O\tX\r\u0016H"))))))))).append((java.lang.String)((((java.security.cert.CertificateEncodingException)(recoveredValue782)).toString())))))).toString())));
                                 throw recoveredValue792;
                              }
                              }
                              java.util.Enumeration recoveredValue796 = (java.util.Enumeration)(recoveredValue589);
                              recoveredValue590 = recoveredValue796;
                              continue looprecoveredValue591;
                        
                              }
                              java.util.Enumeration recoveredValue797 = (java.util.Enumeration)(recoveredValue589);
                              recoveredValue590 = recoveredValue797;
                              continue looprecoveredValue591;
                           }
                        }
                     } else {
                        java.lang.String recoveredValue937;
                        java.security.cert.Certificate recoveredValue938;
                        int recoveredValue939;
                        com.spire.presentation.packages.sprtom recoveredValue940;
                        com.spire.presentation.packages.sprrvm recoveredValue941;
                        com.spire.presentation.packages.sprkam recoveredValue942;
                        tryExitrecoveredValue798: {
                  try {
                           java.lang.Object recoveredValue799 = ((java.util.Enumeration)(recoveredValue583)).nextElement();
                           java.lang.String recoveredValue800 = (java.lang.String)((java.lang.Object)(recoveredValue799));
                           java.lang.String recoveredValue801 = recoveredValue800;
                           java.security.cert.Certificate recoveredValue802 = ((com.spire.presentation.packages.spreej)(this)).engineGetCertificate((java.lang.String)(recoveredValue801));
                           java.security.cert.Certificate recoveredValue803 = recoveredValue802;
                           int recoveredValue804 = 0;
                           com.spire.presentation.packages.sprtom recoveredValue810 = new com.spire.presentation.packages.sprtom((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u2449_)), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])((((java.security.cert.Certificate)(recoveredValue803)).getEncoded()))))));
                           com.spire.presentation.packages.sprtom recoveredValue811 = recoveredValue810;
                           com.spire.presentation.packages.sprrvm recoveredValue813 = new com.spire.presentation.packages.sprrvm();
                           com.spire.presentation.packages.sprrvm recoveredValue814 = recoveredValue813;
                           boolean recoveredValue815 = ((java.lang.Object)(recoveredValue803) instanceof com.spire.presentation.packages.sprof);
                           if ((recoveredValue815 ? 1 : 0) == 0) {
                              joinrecoveredValue816: {
                        if (recoveredValue804 != 0) {
                                 
                                 break joinrecoveredValue816;
                              } else {
                                 com.spire.presentation.packages.sprrvm recoveredValue819 = new com.spire.presentation.packages.sprrvm();
                                 com.spire.presentation.packages.sprrvm recoveredValue820 = recoveredValue819;
                                 com.spire.presentation.packages.sprlem recoveredValue821 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                 ((com.spire.presentation.packages.sprrvm)(recoveredValue820)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue821));
                                 com.spire.presentation.packages.sprocn recoveredValue825 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((this.spr_u250F__u2022_((java.security.PublicKey)((((java.security.cert.Certificate)(recoveredValue803)).getPublicKey()))))));
                                 ((com.spire.presentation.packages.sprrvm)(recoveredValue820)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue825));
                                 com.spire.presentation.packages.sprcen recoveredValue827 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue820));
                                 ((com.spire.presentation.packages.sprrvm)(recoveredValue814)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue827));
                                 com.spire.presentation.packages.sprrvm recoveredValue829 = new com.spire.presentation.packages.sprrvm();
                                 com.spire.presentation.packages.sprrvm recoveredValue830 = recoveredValue829;
                                 com.spire.presentation.packages.sprlem recoveredValue831 = com.spire.presentation.packages.sprdl.spr_u233C_;
                                 ((com.spire.presentation.packages.sprrvm)(recoveredValue829)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue831));
                                 com.spire.presentation.packages.sprocn recoveredValue835 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprzen((java.lang.String)(recoveredValue801)))));
                                 ((com.spire.presentation.packages.sprrvm)(recoveredValue829)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue835));
                                 com.spire.presentation.packages.sprcen recoveredValue837 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue830));
                                 ((com.spire.presentation.packages.sprrvm)(recoveredValue814)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue837));
                                 
                                 break joinrecoveredValue816;
                              }
                              }
                              com.spire.presentation.packages.sprkam recoveredValue844 = new com.spire.presentation.packages.sprkam((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u250F_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprtom)(recoveredValue811)).spr_u201C_())), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprrvm)(recoveredValue814)))));
                              com.spire.presentation.packages.sprkam recoveredValue845 = recoveredValue844;
                              ((com.spire.presentation.packages.sprrvm)(recoveredValue569)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue845));
                              java.lang.Object recoveredValue846 = ((java.util.Hashtable)(recoveredValue580)).put((java.lang.Object)(recoveredValue803), (java.lang.Object)(recoveredValue803));
                              recoveredValue937 = (java.lang.String)(recoveredValue801);
                  recoveredValue938 = (java.security.cert.Certificate)(recoveredValue803);
                  recoveredValue939 = (int)(recoveredValue804);
                  recoveredValue940 = (com.spire.presentation.packages.sprtom)(recoveredValue811);
                  recoveredValue941 = (com.spire.presentation.packages.sprrvm)(recoveredValue814);
                  recoveredValue942 = (com.spire.presentation.packages.sprkam)(recoveredValue845);
                              break tryExitrecoveredValue798;
                           } else {
                              com.spire.presentation.packages.sprof recoveredValue848 = (com.spire.presentation.packages.sprof)((java.lang.Object)(recoveredValue803));
                              com.spire.presentation.packages.sprof recoveredValue849 = recoveredValue848;
                              com.spire.presentation.packages.sprlem recoveredValue850 = com.spire.presentation.packages.sprdl.spr_u233C_;
                              com.spire.presentation.packages.sprco recoveredValue851 = ((com.spire.presentation.packages.sprof)(recoveredValue848)).spr_u25CD__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue850));
                              com.spire.presentation.packages.sprfcn recoveredValue852 = (com.spire.presentation.packages.sprfcn)((java.lang.Object)(recoveredValue851));
                              com.spire.presentation.packages.sprfcn recoveredValue853 = recoveredValue852;
                              joinrecoveredValue854: {
                        if (recoveredValue852 == null) {
                                 com.spire.presentation.packages.sprlem recoveredValue855 = com.spire.presentation.packages.sprdl.spr_u233C_;
                                 com.spire.presentation.packages.sprzen recoveredValue857 = new com.spire.presentation.packages.sprzen((java.lang.String)(recoveredValue801));
                                 ((com.spire.presentation.packages.sprof)(recoveredValue849)).spr_u215F__uFEFF__u2014_((com.spire.presentation.packages.sprlem)(recoveredValue855), (com.spire.presentation.packages.sprco)(recoveredValue857));
                                 
                                 break joinrecoveredValue854;
                              } else {
                                 java.lang.String recoveredValue859 = ((com.spire.presentation.packages.sprfcn)(recoveredValue853)).spr_u2327_();
                                 boolean recoveredValue860 = ((java.lang.String)(recoveredValue859)).equals((java.lang.Object)(recoveredValue801));
                                 if ((recoveredValue860 ? 1 : 0) != 0) {
                                    
                                    break joinrecoveredValue854;
                                 } else {
                                    com.spire.presentation.packages.sprlem recoveredValue862 = com.spire.presentation.packages.sprdl.spr_u233C_;
                                    com.spire.presentation.packages.sprzen recoveredValue864 = new com.spire.presentation.packages.sprzen((java.lang.String)(recoveredValue801));
                                    ((com.spire.presentation.packages.sprof)(recoveredValue849)).spr_u215F__uFEFF__u2014_((com.spire.presentation.packages.sprlem)(recoveredValue862), (com.spire.presentation.packages.sprco)(recoveredValue864));
                                    
                                    break joinrecoveredValue854;
                                 }
                              }
                              }
                              com.spire.presentation.packages.sprlem recoveredValue866 = com.spire.presentation.packages.sprdl.spr_u2018_;
                              com.spire.presentation.packages.sprco recoveredValue867 = ((com.spire.presentation.packages.sprof)(recoveredValue849)).spr_u25CD__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue866));
                              joinrecoveredValue868: {
                        if (recoveredValue867 != null) {
                                 
                                 break joinrecoveredValue868;
                              } else {
                                 com.spire.presentation.packages.sprlem recoveredValue870 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                 java.security.PublicKey recoveredValue871 = ((java.security.cert.Certificate)(recoveredValue803)).getPublicKey();
                                 com.spire.presentation.packages.sprvim recoveredValue872 = this.spr_u250F__u2022_((java.security.PublicKey)(recoveredValue871));
                                 ((com.spire.presentation.packages.sprof)(recoveredValue849)).spr_u215F__uFEFF__u2014_((com.spire.presentation.packages.sprlem)(recoveredValue870), (com.spire.presentation.packages.sprco)(recoveredValue872));
                                 
                                 break joinrecoveredValue868;
                              }
                              }
                              java.util.Enumeration recoveredValue874 = ((com.spire.presentation.packages.sprof)(recoveredValue849)).spr_u2109_();
                              java.util.Enumeration recoveredValue875 = recoveredValue874;
                              int recoveredValue876 = (int)(recoveredValue804);
                              java.util.Enumeration recoveredValue877 = (java.util.Enumeration)(recoveredValue874);
                              looprecoveredValue878: while (true) {
                                 boolean recoveredValue879 = ((java.util.Enumeration)(recoveredValue877)).hasMoreElements();
                                 if ((recoveredValue879 ? 1 : 0) == 0) {
                                    joinrecoveredValue880: {
                              if (recoveredValue876 != 0) {
                                       
                                       break joinrecoveredValue880;
                                    } else {
                                       com.spire.presentation.packages.sprrvm recoveredValue883 = new com.spire.presentation.packages.sprrvm();
                                       com.spire.presentation.packages.sprrvm recoveredValue884 = recoveredValue883;
                                       com.spire.presentation.packages.sprlem recoveredValue885 = com.spire.presentation.packages.sprdl.spr_u2018_;
                                       ((com.spire.presentation.packages.sprrvm)(recoveredValue884)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue885));
                                       com.spire.presentation.packages.sprocn recoveredValue889 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((this.spr_u250F__u2022_((java.security.PublicKey)((((java.security.cert.Certificate)(recoveredValue803)).getPublicKey()))))));
                                       ((com.spire.presentation.packages.sprrvm)(recoveredValue884)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue889));
                                       com.spire.presentation.packages.sprcen recoveredValue891 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue884));
                                       ((com.spire.presentation.packages.sprrvm)(recoveredValue814)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue891));
                                       com.spire.presentation.packages.sprrvm recoveredValue893 = new com.spire.presentation.packages.sprrvm();
                                       com.spire.presentation.packages.sprrvm recoveredValue894 = recoveredValue893;
                                       com.spire.presentation.packages.sprlem recoveredValue895 = com.spire.presentation.packages.sprdl.spr_u233C_;
                                       ((com.spire.presentation.packages.sprrvm)(recoveredValue893)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue895));
                                       com.spire.presentation.packages.sprocn recoveredValue899 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprzen((java.lang.String)(recoveredValue801)))));
                                       ((com.spire.presentation.packages.sprrvm)(recoveredValue893)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue899));
                                       com.spire.presentation.packages.sprcen recoveredValue901 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue894));
                                       ((com.spire.presentation.packages.sprrvm)(recoveredValue814)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue901));
                                       
                                       break joinrecoveredValue880;
                                    }
                                    }
                                    com.spire.presentation.packages.sprkam recoveredValue908 = new com.spire.presentation.packages.sprkam((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u250F_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprtom)(recoveredValue811)).spr_u201C_())), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprrvm)(recoveredValue814)))));
                                    com.spire.presentation.packages.sprkam recoveredValue909 = recoveredValue908;
                                    ((com.spire.presentation.packages.sprrvm)(recoveredValue569)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue909));
                                    java.lang.Object recoveredValue910 = ((java.util.Hashtable)(recoveredValue580)).put((java.lang.Object)(recoveredValue803), (java.lang.Object)(recoveredValue803));
                                    recoveredValue937 = (java.lang.String)(recoveredValue801);
                  recoveredValue938 = (java.security.cert.Certificate)(recoveredValue803);
                  recoveredValue939 = (int)(recoveredValue876);
                  recoveredValue940 = (com.spire.presentation.packages.sprtom)(recoveredValue811);
                  recoveredValue941 = (com.spire.presentation.packages.sprrvm)(recoveredValue814);
                  recoveredValue942 = (com.spire.presentation.packages.sprkam)(recoveredValue909);
                                    break tryExitrecoveredValue798;
                                 } else {
                                    java.lang.Object recoveredValue912 = ((java.util.Enumeration)(recoveredValue875)).nextElement();
                                    com.spire.presentation.packages.sprlem recoveredValue913 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue912));
                                    com.spire.presentation.packages.sprlem recoveredValue914 = recoveredValue913;
                                    com.spire.presentation.packages.sprrvm recoveredValue916 = new com.spire.presentation.packages.sprrvm();
                                    com.spire.presentation.packages.sprrvm recoveredValue917 = recoveredValue916;
                                    ((com.spire.presentation.packages.sprrvm)(recoveredValue917)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue914));
                                    com.spire.presentation.packages.sprocn recoveredValue920 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprof)(recoveredValue849)).spr_u25CD__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue914)))));
                                    ((com.spire.presentation.packages.sprrvm)(recoveredValue917)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue920));
                                    com.spire.presentation.packages.sprcen recoveredValue922 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue917));
                                    ((com.spire.presentation.packages.sprrvm)(recoveredValue814)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue922));
                                    int recoveredValue923 = 1;
                                    int recoveredValue924 = (int)(recoveredValue923);
                                    java.util.Enumeration recoveredValue925 = (java.util.Enumeration)(recoveredValue875);
                                    recoveredValue876 = recoveredValue924;
                                    recoveredValue877 = recoveredValue925;
                                    continue looprecoveredValue878;
                                 }
                              }
                           }
                        } catch (java.security.cert.CertificateEncodingException recoveredValue926) {
                           java.io.IOException recoveredValue936 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprkyz.spr_u2156__u201C_((java.lang.String)(("\u000e29/9`..(//)%'k#.2?)-)(!?%q`"))))))))).append((java.lang.String)((((java.security.cert.CertificateEncodingException)(recoveredValue926)).toString())))))).toString())));
                           throw recoveredValue936;
                        }
                        }
                        java.util.Enumeration recoveredValue943 = (java.util.Enumeration)(recoveredValue583);
                        recoveredValue584 = recoveredValue943;
                        continue looprecoveredValue585;
                     }
                  }
               } else {
                  byte[] recoveredValue944 = new byte[20];
                  byte[] recoveredValue945 = recoveredValue944;
                  java.security.SecureRandom recoveredValue946 = ((com.spire.presentation.packages.spreej)(this)).spr_u201C_;
                  ((java.security.SecureRandom)(recoveredValue946)).nextBytes((byte[])(recoveredValue945));
                  java.lang.Object recoveredValue947 = ((java.util.Enumeration)(recoveredValue552)).nextElement();
                  java.lang.String recoveredValue948 = (java.lang.String)((java.lang.Object)(recoveredValue947));
                  java.lang.String recoveredValue949 = recoveredValue948;
                  com.spire.presentation.packages.sprzej recoveredValue950 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
                  java.lang.Object recoveredValue951 = ((com.spire.presentation.packages.sprzej)(recoveredValue950)).spr_u251A_((java.lang.String)(recoveredValue949));
                  java.security.PrivateKey recoveredValue952 = (java.security.PrivateKey)((java.lang.Object)(recoveredValue951));
                  java.security.PrivateKey recoveredValue953 = recoveredValue952;
                  com.spire.presentation.packages.sprqrm recoveredValue955 = new com.spire.presentation.packages.sprqrm((byte[])(recoveredValue945), (int)(51200));
                  com.spire.presentation.packages.sprqrm recoveredValue956 = recoveredValue955;
                  com.spire.presentation.packages.sprlem recoveredValue957 = ((com.spire.presentation.packages.spreej)(this)).spr_u2543_;
                  java.lang.String recoveredValue958 = ((com.spire.presentation.packages.sprlem)(recoveredValue957)).spr_u2539__u2018_();
                  byte[] recoveredValue959 = ((com.spire.presentation.packages.spreej)(this)).spr_u257A__u233C_((java.lang.String)(recoveredValue958), (java.security.Key)(recoveredValue953), (com.spire.presentation.packages.sprqrm)(recoveredValue956), (char[])(arg1));
                  byte[] recoveredValue960 = recoveredValue959;
                  com.spire.presentation.packages.sprddm recoveredValue964 = new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.spreej)(this)).spr_u2543_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprqrm)(recoveredValue956)).spr_u201C_())));
                  com.spire.presentation.packages.sprddm recoveredValue965 = recoveredValue964;
                  com.spire.presentation.packages.sprllm recoveredValue967 = new com.spire.presentation.packages.sprllm((com.spire.presentation.packages.sprddm)(recoveredValue965), (byte[])(recoveredValue960));
                  com.spire.presentation.packages.sprllm recoveredValue968 = recoveredValue967;
                  int recoveredValue969 = 0;
                  com.spire.presentation.packages.sprrvm recoveredValue971 = new com.spire.presentation.packages.sprrvm();
                  com.spire.presentation.packages.sprrvm recoveredValue972 = recoveredValue971;
                  boolean recoveredValue973 = ((java.lang.Object)(recoveredValue953) instanceof com.spire.presentation.packages.sprof);
                  if ((recoveredValue973 ? 1 : 0) == 0) {
                     joinrecoveredValue974: {
               if (recoveredValue969 != 0) {
                        
                        break joinrecoveredValue974;
                     } else {
                        com.spire.presentation.packages.sprrvm recoveredValue977 = new com.spire.presentation.packages.sprrvm();
                        com.spire.presentation.packages.sprrvm recoveredValue978 = recoveredValue977;
                        java.security.cert.Certificate recoveredValue979 = ((com.spire.presentation.packages.spreej)(this)).engineGetCertificate((java.lang.String)(recoveredValue949));
                        java.security.cert.Certificate recoveredValue980 = recoveredValue979;
                        com.spire.presentation.packages.sprlem recoveredValue981 = com.spire.presentation.packages.sprdl.spr_u2018_;
                        ((com.spire.presentation.packages.sprrvm)(recoveredValue978)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue981));
                        com.spire.presentation.packages.sprocn recoveredValue985 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((this.spr_u250F__u2022_((java.security.PublicKey)((((java.security.cert.Certificate)(recoveredValue980)).getPublicKey()))))));
                        ((com.spire.presentation.packages.sprrvm)(recoveredValue978)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue985));
                        com.spire.presentation.packages.sprcen recoveredValue987 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue978));
                        ((com.spire.presentation.packages.sprrvm)(recoveredValue972)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue987));
                        com.spire.presentation.packages.sprrvm recoveredValue989 = new com.spire.presentation.packages.sprrvm();
                        com.spire.presentation.packages.sprrvm recoveredValue990 = recoveredValue989;
                        com.spire.presentation.packages.sprlem recoveredValue991 = com.spire.presentation.packages.sprdl.spr_u233C_;
                        ((com.spire.presentation.packages.sprrvm)(recoveredValue989)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue991));
                        com.spire.presentation.packages.sprocn recoveredValue995 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprzen((java.lang.String)(recoveredValue949)))));
                        ((com.spire.presentation.packages.sprrvm)(recoveredValue989)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue995));
                        com.spire.presentation.packages.sprcen recoveredValue997 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue990));
                        ((com.spire.presentation.packages.sprrvm)(recoveredValue972)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue997));
                        
                        break joinrecoveredValue974;
                     }
                     }
                     com.spire.presentation.packages.sprkam recoveredValue1004 = new com.spire.presentation.packages.sprkam((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u322B__u20E1_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprllm)(recoveredValue968)).spr_u201C_())), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprrvm)(recoveredValue972)))));
                     com.spire.presentation.packages.sprkam recoveredValue1005 = recoveredValue1004;
                     ((com.spire.presentation.packages.sprrvm)(recoveredValue549)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue1005));
                     java.util.Enumeration recoveredValue1006 = (java.util.Enumeration)(recoveredValue552);
                     recoveredValue553 = recoveredValue1006;
                     continue looprecoveredValue554;
                  } else {
                     com.spire.presentation.packages.sprof recoveredValue1007 = (com.spire.presentation.packages.sprof)((java.lang.Object)(recoveredValue953));
                     com.spire.presentation.packages.sprof recoveredValue1008 = recoveredValue1007;
                     com.spire.presentation.packages.sprlem recoveredValue1009 = com.spire.presentation.packages.sprdl.spr_u233C_;
                     com.spire.presentation.packages.sprco recoveredValue1010 = ((com.spire.presentation.packages.sprof)(recoveredValue1007)).spr_u25CD__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue1009));
                     com.spire.presentation.packages.sprfcn recoveredValue1011 = (com.spire.presentation.packages.sprfcn)((java.lang.Object)(recoveredValue1010));
                     com.spire.presentation.packages.sprfcn recoveredValue1012 = recoveredValue1011;
                     joinrecoveredValue1013: {
               if (recoveredValue1011 == null) {
                        com.spire.presentation.packages.sprlem recoveredValue1014 = com.spire.presentation.packages.sprdl.spr_u233C_;
                        com.spire.presentation.packages.sprzen recoveredValue1016 = new com.spire.presentation.packages.sprzen((java.lang.String)(recoveredValue949));
                        ((com.spire.presentation.packages.sprof)(recoveredValue1008)).spr_u215F__uFEFF__u2014_((com.spire.presentation.packages.sprlem)(recoveredValue1014), (com.spire.presentation.packages.sprco)(recoveredValue1016));
                        
                        break joinrecoveredValue1013;
                     } else {
                        java.lang.String recoveredValue1018 = ((com.spire.presentation.packages.sprfcn)(recoveredValue1012)).spr_u2327_();
                        boolean recoveredValue1019 = ((java.lang.String)(recoveredValue1018)).equals((java.lang.Object)(recoveredValue949));
                        if ((recoveredValue1019 ? 1 : 0) != 0) {
                           
                           break joinrecoveredValue1013;
                        } else {
                           com.spire.presentation.packages.sprlem recoveredValue1021 = com.spire.presentation.packages.sprdl.spr_u233C_;
                           com.spire.presentation.packages.sprzen recoveredValue1023 = new com.spire.presentation.packages.sprzen((java.lang.String)(recoveredValue949));
                           ((com.spire.presentation.packages.sprof)(recoveredValue1008)).spr_u215F__uFEFF__u2014_((com.spire.presentation.packages.sprlem)(recoveredValue1021), (com.spire.presentation.packages.sprco)(recoveredValue1023));
                           
                           break joinrecoveredValue1013;
                        }
                     }
                     }
                     com.spire.presentation.packages.sprlem recoveredValue1025 = com.spire.presentation.packages.sprdl.spr_u2018_;
                     com.spire.presentation.packages.sprco recoveredValue1026 = ((com.spire.presentation.packages.sprof)(recoveredValue1008)).spr_u25CD__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue1025));
                     joinrecoveredValue1027: {
               if (recoveredValue1026 != null) {
                        
                        break joinrecoveredValue1027;
                     } else {
                        java.security.cert.Certificate recoveredValue1029 = ((com.spire.presentation.packages.spreej)(this)).engineGetCertificate((java.lang.String)(recoveredValue949));
                        java.security.cert.Certificate recoveredValue1030 = recoveredValue1029;
                        com.spire.presentation.packages.sprlem recoveredValue1031 = com.spire.presentation.packages.sprdl.spr_u2018_;
                        java.security.PublicKey recoveredValue1032 = ((java.security.cert.Certificate)(recoveredValue1030)).getPublicKey();
                        com.spire.presentation.packages.sprvim recoveredValue1033 = this.spr_u250F__u2022_((java.security.PublicKey)(recoveredValue1032));
                        ((com.spire.presentation.packages.sprof)(recoveredValue1008)).spr_u215F__uFEFF__u2014_((com.spire.presentation.packages.sprlem)(recoveredValue1031), (com.spire.presentation.packages.sprco)(recoveredValue1033));
                        
                        break joinrecoveredValue1027;
                     }
                     }
                     java.util.Enumeration recoveredValue1035 = ((com.spire.presentation.packages.sprof)(recoveredValue1008)).spr_u2109_();
                     java.util.Enumeration recoveredValue1036 = recoveredValue1035;
                     int recoveredValue1037 = (int)(recoveredValue969);
                     java.util.Enumeration recoveredValue1038 = (java.util.Enumeration)(recoveredValue1035);
                     looprecoveredValue1039: while (true) {
                        boolean recoveredValue1040 = ((java.util.Enumeration)(recoveredValue1038)).hasMoreElements();
                        if ((recoveredValue1040 ? 1 : 0) == 0) {
                           joinrecoveredValue1041: {
                     if (recoveredValue1037 != 0) {
                              
                              break joinrecoveredValue1041;
                           } else {
                              com.spire.presentation.packages.sprrvm recoveredValue1044 = new com.spire.presentation.packages.sprrvm();
                              com.spire.presentation.packages.sprrvm recoveredValue1045 = recoveredValue1044;
                              java.security.cert.Certificate recoveredValue1046 = ((com.spire.presentation.packages.spreej)(this)).engineGetCertificate((java.lang.String)(recoveredValue949));
                              java.security.cert.Certificate recoveredValue1047 = recoveredValue1046;
                              com.spire.presentation.packages.sprlem recoveredValue1048 = com.spire.presentation.packages.sprdl.spr_u2018_;
                              ((com.spire.presentation.packages.sprrvm)(recoveredValue1045)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue1048));
                              com.spire.presentation.packages.sprocn recoveredValue1052 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((this.spr_u250F__u2022_((java.security.PublicKey)((((java.security.cert.Certificate)(recoveredValue1047)).getPublicKey()))))));
                              ((com.spire.presentation.packages.sprrvm)(recoveredValue1045)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue1052));
                              com.spire.presentation.packages.sprcen recoveredValue1054 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue1045));
                              ((com.spire.presentation.packages.sprrvm)(recoveredValue972)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue1054));
                              com.spire.presentation.packages.sprrvm recoveredValue1056 = new com.spire.presentation.packages.sprrvm();
                              com.spire.presentation.packages.sprrvm recoveredValue1057 = recoveredValue1056;
                              com.spire.presentation.packages.sprlem recoveredValue1058 = com.spire.presentation.packages.sprdl.spr_u233C_;
                              ((com.spire.presentation.packages.sprrvm)(recoveredValue1056)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue1058));
                              com.spire.presentation.packages.sprocn recoveredValue1062 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprzen((java.lang.String)(recoveredValue949)))));
                              ((com.spire.presentation.packages.sprrvm)(recoveredValue1056)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue1062));
                              com.spire.presentation.packages.sprcen recoveredValue1064 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue1057));
                              ((com.spire.presentation.packages.sprrvm)(recoveredValue972)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue1064));
                              
                              break joinrecoveredValue1041;
                           }
                           }
                           com.spire.presentation.packages.sprkam recoveredValue1071 = new com.spire.presentation.packages.sprkam((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u322B__u20E1_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprllm)(recoveredValue968)).spr_u201C_())), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprrvm)(recoveredValue972)))));
                           com.spire.presentation.packages.sprkam recoveredValue1072 = recoveredValue1071;
                           ((com.spire.presentation.packages.sprrvm)(recoveredValue549)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue1072));
                           java.util.Enumeration recoveredValue1073 = (java.util.Enumeration)(recoveredValue552);
                           recoveredValue553 = recoveredValue1073;
                           continue looprecoveredValue554;
                        } else {
                           java.lang.Object recoveredValue1074 = ((java.util.Enumeration)(recoveredValue1036)).nextElement();
                           com.spire.presentation.packages.sprlem recoveredValue1075 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue1074));
                           com.spire.presentation.packages.sprlem recoveredValue1076 = recoveredValue1075;
                           com.spire.presentation.packages.sprrvm recoveredValue1078 = new com.spire.presentation.packages.sprrvm();
                           com.spire.presentation.packages.sprrvm recoveredValue1079 = recoveredValue1078;
                           ((com.spire.presentation.packages.sprrvm)(recoveredValue1079)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue1076));
                           com.spire.presentation.packages.sprocn recoveredValue1082 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprof)(recoveredValue1008)).spr_u25CD__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue1076)))));
                           ((com.spire.presentation.packages.sprrvm)(recoveredValue1079)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue1082));
                           int recoveredValue1083 = 1;
                           com.spire.presentation.packages.sprcen recoveredValue1085 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue1079));
                           ((com.spire.presentation.packages.sprrvm)(recoveredValue972)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue1085));
                           int recoveredValue1086 = (int)(recoveredValue1083);
                           java.util.Enumeration recoveredValue1087 = (java.util.Enumeration)(recoveredValue1036);
                           recoveredValue1037 = recoveredValue1086;
                           recoveredValue1038 = recoveredValue1087;
                           continue looprecoveredValue1039;
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprzej recoveredValue1088 = ((com.spire.presentation.packages.spreej)(this)).spr_u2579__uFEFF__u2014_;
            java.util.Enumeration recoveredValue1089 = ((com.spire.presentation.packages.sprzej)(recoveredValue1088)).spr_u233C__u2013_();
            java.util.Enumeration recoveredValue1090 = recoveredValue1089;
            com.spire.presentation.packages.sprrvm recoveredValue1092 = new com.spire.presentation.packages.sprrvm();
            com.spire.presentation.packages.sprrvm recoveredValue1093 = recoveredValue1092;
            java.util.Enumeration recoveredValue1094 = (java.util.Enumeration)(recoveredValue1090);
            looprecoveredValue1095: while (true) {
               boolean recoveredValue1096 = ((java.util.Enumeration)(recoveredValue1094)).hasMoreElements();
               if ((recoveredValue1096 ? 1 : 0) == 0) {
                  if (!((arg2 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.spruom recoveredValue1104 = new com.spire.presentation.packages.spruom((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u224C_)), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])((((com.spire.presentation.packages.sprcen)((new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue1093))))).spr_u2018_()))))));
                     com.spire.presentation.packages.spruom recoveredValue1105 = recoveredValue1104;
                     com.spire.presentation.packages.sprysm recoveredValue1115 = new com.spire.presentation.packages.sprysm((com.spire.presentation.packages.spruom)((new com.spire.presentation.packages.spruom((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u224C_)), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])((((com.spire.presentation.packages.sprcen)((new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprco)(recoveredValue1105))))).spr_u2018_())))))))), (com.spire.presentation.packages.sprcpm)(null));
                     com.spire.presentation.packages.sprysm recoveredValue1116 = recoveredValue1115;
                     java.lang.String recoveredValue1117 = "DER";
                     ((com.spire.presentation.packages.sprysm)(recoveredValue1115)).spr_u2512__u222D_((java.io.OutputStream)(arg0), (java.lang.String)(recoveredValue1117));
                     return;
                  }
                  com.spire.presentation.packages.spruom recoveredValue1125 = new com.spire.presentation.packages.spruom((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u224C_)), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfwm((byte[])((((com.spire.presentation.packages.sprqcn)((new com.spire.presentation.packages.sprqcn((com.spire.presentation.packages.sprrvm)(recoveredValue1093))))).spr_u2018_()))))));
                  com.spire.presentation.packages.spruom recoveredValue1126 = recoveredValue1125;
                  com.spire.presentation.packages.sprysm recoveredValue1136 = new com.spire.presentation.packages.sprysm((com.spire.presentation.packages.spruom)((new com.spire.presentation.packages.spruom((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u224C_)), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfwm((byte[])((((com.spire.presentation.packages.sprqcn)((new com.spire.presentation.packages.sprqcn((com.spire.presentation.packages.sprco)(recoveredValue1126))))).spr_u2018_())))))))), (com.spire.presentation.packages.sprcpm)(null));
                  com.spire.presentation.packages.sprysm recoveredValue1137 = recoveredValue1136;
                  java.lang.String recoveredValue1138 = "BER";
                  ((com.spire.presentation.packages.sprysm)(recoveredValue1136)).spr_u2512__u222D_((java.io.OutputStream)(arg0), (java.lang.String)(recoveredValue1138));
                  return;
               } else {
                  java.lang.String recoveredValue1161;
                  java.security.cert.Certificate recoveredValue1162;
                  com.spire.presentation.packages.sprkam recoveredValue1163;
                  tryExitrecoveredValue1139: {
            try {
                     java.lang.Object recoveredValue1140 = ((java.util.Enumeration)(recoveredValue1090)).nextElement();
                     java.lang.String recoveredValue1141 = (java.lang.String)((java.lang.Object)(recoveredValue1140));
                     java.lang.String recoveredValue1142 = recoveredValue1141;
                     com.spire.presentation.packages.sprzej recoveredValue1143 = ((com.spire.presentation.packages.spreej)(this)).spr_u2579__uFEFF__u2014_;
                     java.lang.Object recoveredValue1144 = ((com.spire.presentation.packages.sprzej)(recoveredValue1143)).spr_u251A_((java.lang.String)(recoveredValue1142));
                     java.security.cert.Certificate recoveredValue1145 = (java.security.cert.Certificate)((java.lang.Object)(recoveredValue1144));
                     java.security.cert.Certificate recoveredValue1146 = recoveredValue1145;
                     com.spire.presentation.packages.sprkam recoveredValue1147 = this.spr_u250E__u233E_((java.lang.String)(recoveredValue1142), (java.security.cert.Certificate)(recoveredValue1146));
                     com.spire.presentation.packages.sprkam recoveredValue1148 = recoveredValue1147;
                     ((com.spire.presentation.packages.sprrvm)(recoveredValue1093)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue1148));
                     recoveredValue1161 = (java.lang.String)(recoveredValue1142);
            recoveredValue1162 = (java.security.cert.Certificate)(recoveredValue1146);
            recoveredValue1163 = (com.spire.presentation.packages.sprkam)(recoveredValue1148);
                     break tryExitrecoveredValue1139;
                  } catch (java.security.cert.CertificateEncodingException recoveredValue1150) {
                     java.io.IOException recoveredValue1160 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprkyz.spr_u2156__u201C_((java.lang.String)(("\u000e29/9`..(//)%'k#.2?)-)(!?%q`"))))))))).append((java.lang.String)((((java.security.cert.CertificateEncodingException)(recoveredValue1150)).toString())))))).toString())));
                     throw recoveredValue1160;
                  }
                  }
                  java.util.Enumeration recoveredValue1164 = (java.util.Enumeration)(recoveredValue1090);
                  recoveredValue1094 = recoveredValue1164;
                  continue looprecoveredValue1095;
               }
            }
         }
      }
   }

   private java.util.Set spr_u222B__u233E_() {
      java.util.HashSet recoveredValue1 = new java.util.HashSet();
      java.util.HashSet recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprzej recoveredValue3 = ((com.spire.presentation.packages.spreej)(this)).spr_u2019_;
      java.util.Enumeration recoveredValue4 = ((com.spire.presentation.packages.sprzej)(recoveredValue3)).spr_u233C__u2013_();
      java.util.Enumeration recoveredValue5 = recoveredValue4;
      looprecoveredValue6: while (true) {
         boolean recoveredValue7 = ((java.util.Enumeration)(recoveredValue5)).hasMoreElements();
         if ((recoveredValue7 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprzej recoveredValue8 = ((com.spire.presentation.packages.spreej)(this)).spr_u2579__uFEFF__u2014_;
            java.util.Enumeration recoveredValue9 = ((com.spire.presentation.packages.sprzej)(recoveredValue8)).spr_u233C__u2013_();
            java.util.Enumeration recoveredValue10 = recoveredValue9;
            java.util.Enumeration recoveredValue11 = (java.util.Enumeration)(recoveredValue9);
            looprecoveredValue12: while (true) {
               boolean recoveredValue13 = ((java.util.Enumeration)(recoveredValue11)).hasMoreElements();
               if ((recoveredValue13 ? 1 : 0) == 0) {
                  return (java.util.Set)(recoveredValue2);
               } else {
                  java.lang.Object recoveredValue14 = ((java.util.Enumeration)(recoveredValue10)).nextElement();
                  java.lang.String recoveredValue15 = (java.lang.String)((java.lang.Object)(recoveredValue14));
                  java.lang.String recoveredValue16 = recoveredValue15;
                  java.security.cert.Certificate recoveredValue17 = ((com.spire.presentation.packages.spreej)(this)).engineGetCertificate((java.lang.String)(recoveredValue16));
                  java.security.cert.Certificate recoveredValue18 = recoveredValue17;
                  boolean recoveredValue19 = ((java.util.Set)(recoveredValue2)).add((java.lang.Object)(recoveredValue18));
                  java.util.Enumeration recoveredValue20 = (java.util.Enumeration)(recoveredValue10);
                  recoveredValue11 = recoveredValue20;
                  continue looprecoveredValue12;
               }
            }
         } else {
            java.lang.Object recoveredValue21 = ((java.util.Enumeration)(recoveredValue5)).nextElement();
            java.lang.String recoveredValue22 = (java.lang.String)((java.lang.Object)(recoveredValue21));
            java.lang.String recoveredValue23 = recoveredValue22;
            java.security.cert.Certificate[] recoveredValue24 = ((com.spire.presentation.packages.spreej)(this)).engineGetCertificateChain((java.lang.String)(recoveredValue23));
            java.security.cert.Certificate[] recoveredValue25 = recoveredValue24;
            int recoveredValue26 = 0;
            int recoveredValue27 = (int)(recoveredValue26);
            int recoveredValue28 = (int)(0);
            looprecoveredValue29: while (true) {
               int recoveredValue30 = recoveredValue25.length;
               if (recoveredValue28 == recoveredValue30) {
                  continue looprecoveredValue6;
               } else {
                  int recoveredValue31 = recoveredValue27 + (1);
                  java.security.cert.Certificate recoveredValue32 = recoveredValue25[recoveredValue27];
                  boolean recoveredValue33 = ((java.util.Set)(recoveredValue2)).add((java.lang.Object)(recoveredValue32));
                  int recoveredValue34 = (int)(recoveredValue31);
                  int recoveredValue35 = (int)(recoveredValue31);
                  recoveredValue27 = recoveredValue34;
                  recoveredValue28 = recoveredValue35;
                  continue looprecoveredValue29;
               }
            }
         }
      }
   }

   private com.spire.presentation.packages.sprkam spr_u250E__u233E_(java.lang.String arg0, java.security.cert.Certificate arg1) throws java.security.cert.CertificateEncodingException {
      com.spire.presentation.packages.sprtom recoveredValue5 = new com.spire.presentation.packages.sprtom((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u2449_)), (com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprfvg((byte[])((((java.security.cert.Certificate)(arg1)).getEncoded()))))));
      com.spire.presentation.packages.sprtom recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprrvm recoveredValue8 = new com.spire.presentation.packages.sprrvm();
      com.spire.presentation.packages.sprrvm recoveredValue9 = recoveredValue8;
      int recoveredValue10 = 0;
      boolean recoveredValue11 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprof);
      if ((recoveredValue11 ? 1 : 0) == 0) {
         joinrecoveredValue12: {
   if (recoveredValue10 != 0) {
            
            break joinrecoveredValue12;
         } else {
            com.spire.presentation.packages.sprrvm recoveredValue15 = new com.spire.presentation.packages.sprrvm();
            com.spire.presentation.packages.sprrvm recoveredValue16 = recoveredValue15;
            com.spire.presentation.packages.sprlem recoveredValue17 = com.spire.presentation.packages.sprdl.spr_u233C_;
            ((com.spire.presentation.packages.sprrvm)(recoveredValue16)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue17));
            com.spire.presentation.packages.sprocn recoveredValue21 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprzen((java.lang.String)(arg0)))));
            ((com.spire.presentation.packages.sprrvm)(recoveredValue16)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue21));
            com.spire.presentation.packages.sprcen recoveredValue23 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue16));
            ((com.spire.presentation.packages.sprrvm)(recoveredValue9)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue23));
            
            break joinrecoveredValue12;
         }
         }
         boolean recoveredValue25 = ((java.lang.Object)(arg1) instanceof java.security.cert.X509Certificate);
         joinrecoveredValue26: {
   if ((recoveredValue25 ? 1 : 0) == 0) {
            
            break joinrecoveredValue26;
         } else {
            java.security.cert.X509Certificate recoveredValue28 = (java.security.cert.X509Certificate)((java.lang.Object)(arg1));
            byte[] recoveredValue29 = ((java.security.cert.X509Certificate)(recoveredValue28)).getTBSCertificate();
            com.spire.presentation.packages.sprdzl recoveredValue30 = com.spire.presentation.packages.sprdzl.spr_u2531__u201C_((java.lang.Object)(recoveredValue29));
            com.spire.presentation.packages.sprdzl recoveredValue31 = recoveredValue30;
            com.spire.presentation.packages.sprhgm recoveredValue32 = ((com.spire.presentation.packages.sprdzl)(recoveredValue30)).spr_u25A1__u201D_();
            com.spire.presentation.packages.sprhgm recoveredValue33 = recoveredValue32;
            if (recoveredValue32 == null) {
               com.spire.presentation.packages.sprrvm recoveredValue35 = new com.spire.presentation.packages.sprrvm();
               com.spire.presentation.packages.sprrvm recoveredValue36 = recoveredValue35;
               com.spire.presentation.packages.sprlem recoveredValue37 = com.spire.presentation.packages.sprow.spr_u2018_;
               ((com.spire.presentation.packages.sprrvm)(recoveredValue36)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue37));
               com.spire.presentation.packages.sprocn recoveredValue40 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((com.spire.presentation.packages.sprpdm.spr_u00A9_)));
               ((com.spire.presentation.packages.sprrvm)(recoveredValue36)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue40));
               com.spire.presentation.packages.sprcen recoveredValue42 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue36));
               ((com.spire.presentation.packages.sprrvm)(recoveredValue9)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue42));
               
               break joinrecoveredValue26;
            } else {
               com.spire.presentation.packages.sprlem recoveredValue44 = com.spire.presentation.packages.sprrdm.spr_u00AC_;
               com.spire.presentation.packages.sprrdm recoveredValue45 = ((com.spire.presentation.packages.sprhgm)(recoveredValue33)).spr_u2550__u222D_((com.spire.presentation.packages.sprlem)(recoveredValue44));
               com.spire.presentation.packages.sprrdm recoveredValue46 = recoveredValue45;
               if (recoveredValue45 == null) {
                  com.spire.presentation.packages.sprrvm recoveredValue48 = new com.spire.presentation.packages.sprrvm();
                  com.spire.presentation.packages.sprrvm recoveredValue49 = recoveredValue48;
                  com.spire.presentation.packages.sprlem recoveredValue50 = com.spire.presentation.packages.sprow.spr_u2018_;
                  ((com.spire.presentation.packages.sprrvm)(recoveredValue49)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue50));
                  com.spire.presentation.packages.sprocn recoveredValue53 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((com.spire.presentation.packages.sprpdm.spr_u00A9_)));
                  ((com.spire.presentation.packages.sprrvm)(recoveredValue49)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue53));
                  com.spire.presentation.packages.sprcen recoveredValue55 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue49));
                  ((com.spire.presentation.packages.sprrvm)(recoveredValue9)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue55));
                  
                  break joinrecoveredValue26;
               } else {
                  com.spire.presentation.packages.sprrvm recoveredValue57 = new com.spire.presentation.packages.sprrvm();
                  com.spire.presentation.packages.sprrvm recoveredValue58 = recoveredValue57;
                  com.spire.presentation.packages.sprlem recoveredValue59 = com.spire.presentation.packages.sprow.spr_u2018_;
                  ((com.spire.presentation.packages.sprrvm)(recoveredValue58)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue59));
                  com.spire.presentation.packages.sprocn recoveredValue64 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco[])((((com.spire.presentation.packages.sprnyl)((com.spire.presentation.packages.sprnyl.spr_u2531__u201C_((java.lang.Object)((((com.spire.presentation.packages.sprrdm)(recoveredValue46)).spr_u251E__u21AE_())))))).spr_u252E__u21AE_())));
                  ((com.spire.presentation.packages.sprrvm)(recoveredValue58)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue64));
                  com.spire.presentation.packages.sprcen recoveredValue66 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue58));
                  ((com.spire.presentation.packages.sprrvm)(recoveredValue9)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue66));
                  
                  break joinrecoveredValue26;
               }
            }
         }
         }
         com.spire.presentation.packages.sprkam recoveredValue73 = new com.spire.presentation.packages.sprkam((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u250F_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprtom)(recoveredValue6)).spr_u201C_())), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprrvm)(recoveredValue9)))));
         return (com.spire.presentation.packages.sprkam)(recoveredValue73);
      } else {
         com.spire.presentation.packages.sprof recoveredValue74 = (com.spire.presentation.packages.sprof)((java.lang.Object)(arg1));
         com.spire.presentation.packages.sprof recoveredValue75 = recoveredValue74;
         com.spire.presentation.packages.sprlem recoveredValue76 = com.spire.presentation.packages.sprdl.spr_u233C_;
         com.spire.presentation.packages.sprco recoveredValue77 = ((com.spire.presentation.packages.sprof)(recoveredValue74)).spr_u25CD__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue76));
         com.spire.presentation.packages.sprfcn recoveredValue78 = (com.spire.presentation.packages.sprfcn)((java.lang.Object)(recoveredValue77));
         com.spire.presentation.packages.sprfcn recoveredValue79 = recoveredValue78;
         joinrecoveredValue80: {
   if (recoveredValue78 == null) {
            if (arg0 == null) {
               
               break joinrecoveredValue80;
            } else {
               com.spire.presentation.packages.sprlem recoveredValue82 = com.spire.presentation.packages.sprdl.spr_u233C_;
               com.spire.presentation.packages.sprzen recoveredValue84 = new com.spire.presentation.packages.sprzen((java.lang.String)(arg0));
               ((com.spire.presentation.packages.sprof)(recoveredValue75)).spr_u215F__uFEFF__u2014_((com.spire.presentation.packages.sprlem)(recoveredValue82), (com.spire.presentation.packages.sprco)(recoveredValue84));
               
               break joinrecoveredValue80;
            }
         } else {
            java.lang.String recoveredValue86 = ((com.spire.presentation.packages.sprfcn)(recoveredValue79)).spr_u2327_();
            boolean recoveredValue87 = ((java.lang.String)(recoveredValue86)).equals((java.lang.Object)(arg0));
            if ((recoveredValue87 ? 1 : 0) != 0) {
               
               break joinrecoveredValue80;
            } else {
               if (arg0 == null) {
                  
                  break joinrecoveredValue80;
               } else {
                  com.spire.presentation.packages.sprlem recoveredValue90 = com.spire.presentation.packages.sprdl.spr_u233C_;
                  com.spire.presentation.packages.sprzen recoveredValue92 = new com.spire.presentation.packages.sprzen((java.lang.String)(arg0));
                  ((com.spire.presentation.packages.sprof)(recoveredValue75)).spr_u215F__uFEFF__u2014_((com.spire.presentation.packages.sprlem)(recoveredValue90), (com.spire.presentation.packages.sprco)(recoveredValue92));
                  
                  break joinrecoveredValue80;
               }
            }
         }
         }
         java.util.Enumeration recoveredValue94 = ((com.spire.presentation.packages.sprof)(recoveredValue75)).spr_u2109_();
         java.util.Enumeration recoveredValue95 = recoveredValue94;
         int recoveredValue96 = (int)(recoveredValue10);
         java.util.Enumeration recoveredValue97 = (java.util.Enumeration)(recoveredValue94);
         looprecoveredValue98: while (true) {
            boolean recoveredValue99 = ((java.util.Enumeration)(recoveredValue97)).hasMoreElements();
            if ((recoveredValue99 ? 1 : 0) == 0) {
               joinrecoveredValue100: {
         if (recoveredValue96 != 0) {
                  
                  break joinrecoveredValue100;
               } else {
                  com.spire.presentation.packages.sprrvm recoveredValue103 = new com.spire.presentation.packages.sprrvm();
                  com.spire.presentation.packages.sprrvm recoveredValue104 = recoveredValue103;
                  com.spire.presentation.packages.sprlem recoveredValue105 = com.spire.presentation.packages.sprdl.spr_u233C_;
                  ((com.spire.presentation.packages.sprrvm)(recoveredValue104)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue105));
                  com.spire.presentation.packages.sprocn recoveredValue109 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((new com.spire.presentation.packages.sprzen((java.lang.String)(arg0)))));
                  ((com.spire.presentation.packages.sprrvm)(recoveredValue104)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue109));
                  com.spire.presentation.packages.sprcen recoveredValue111 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue104));
                  ((com.spire.presentation.packages.sprrvm)(recoveredValue9)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue111));
                  
                  break joinrecoveredValue100;
               }
               }
               boolean recoveredValue113 = ((java.lang.Object)(arg1) instanceof java.security.cert.X509Certificate);
               joinrecoveredValue114: {
         if ((recoveredValue113 ? 1 : 0) == 0) {
                  
                  break joinrecoveredValue114;
               } else {
                  java.security.cert.X509Certificate recoveredValue116 = (java.security.cert.X509Certificate)((java.lang.Object)(arg1));
                  byte[] recoveredValue117 = ((java.security.cert.X509Certificate)(recoveredValue116)).getTBSCertificate();
                  com.spire.presentation.packages.sprdzl recoveredValue118 = com.spire.presentation.packages.sprdzl.spr_u2531__u201C_((java.lang.Object)(recoveredValue117));
                  com.spire.presentation.packages.sprdzl recoveredValue119 = recoveredValue118;
                  com.spire.presentation.packages.sprhgm recoveredValue120 = ((com.spire.presentation.packages.sprdzl)(recoveredValue118)).spr_u25A1__u201D_();
                  com.spire.presentation.packages.sprhgm recoveredValue121 = recoveredValue120;
                  if (recoveredValue120 == null) {
                     com.spire.presentation.packages.sprrvm recoveredValue123 = new com.spire.presentation.packages.sprrvm();
                     com.spire.presentation.packages.sprrvm recoveredValue124 = recoveredValue123;
                     com.spire.presentation.packages.sprlem recoveredValue125 = com.spire.presentation.packages.sprow.spr_u2018_;
                     ((com.spire.presentation.packages.sprrvm)(recoveredValue124)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue125));
                     com.spire.presentation.packages.sprocn recoveredValue128 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((com.spire.presentation.packages.sprpdm.spr_u00A9_)));
                     ((com.spire.presentation.packages.sprrvm)(recoveredValue124)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue128));
                     com.spire.presentation.packages.sprcen recoveredValue130 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue124));
                     ((com.spire.presentation.packages.sprrvm)(recoveredValue9)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue130));
                     
                     break joinrecoveredValue114;
                  } else {
                     com.spire.presentation.packages.sprlem recoveredValue132 = com.spire.presentation.packages.sprrdm.spr_u00AC_;
                     com.spire.presentation.packages.sprrdm recoveredValue133 = ((com.spire.presentation.packages.sprhgm)(recoveredValue121)).spr_u2550__u222D_((com.spire.presentation.packages.sprlem)(recoveredValue132));
                     com.spire.presentation.packages.sprrdm recoveredValue134 = recoveredValue133;
                     if (recoveredValue133 == null) {
                        com.spire.presentation.packages.sprrvm recoveredValue136 = new com.spire.presentation.packages.sprrvm();
                        com.spire.presentation.packages.sprrvm recoveredValue137 = recoveredValue136;
                        com.spire.presentation.packages.sprlem recoveredValue138 = com.spire.presentation.packages.sprow.spr_u2018_;
                        ((com.spire.presentation.packages.sprrvm)(recoveredValue137)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue138));
                        com.spire.presentation.packages.sprocn recoveredValue141 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((com.spire.presentation.packages.sprpdm.spr_u00A9_)));
                        ((com.spire.presentation.packages.sprrvm)(recoveredValue137)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue141));
                        com.spire.presentation.packages.sprcen recoveredValue143 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue137));
                        ((com.spire.presentation.packages.sprrvm)(recoveredValue9)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue143));
                        
                        break joinrecoveredValue114;
                     } else {
                        com.spire.presentation.packages.sprrvm recoveredValue145 = new com.spire.presentation.packages.sprrvm();
                        com.spire.presentation.packages.sprrvm recoveredValue146 = recoveredValue145;
                        com.spire.presentation.packages.sprlem recoveredValue147 = com.spire.presentation.packages.sprow.spr_u2018_;
                        ((com.spire.presentation.packages.sprrvm)(recoveredValue146)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue147));
                        com.spire.presentation.packages.sprocn recoveredValue152 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco[])((((com.spire.presentation.packages.sprnyl)((com.spire.presentation.packages.sprnyl.spr_u2531__u201C_((java.lang.Object)((((com.spire.presentation.packages.sprrdm)(recoveredValue134)).spr_u251E__u21AE_())))))).spr_u252E__u21AE_())));
                        ((com.spire.presentation.packages.sprrvm)(recoveredValue146)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue152));
                        com.spire.presentation.packages.sprcen recoveredValue154 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue146));
                        ((com.spire.presentation.packages.sprrvm)(recoveredValue9)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue154));
                        
                        break joinrecoveredValue114;
                     }
                  }
               }
               }
               com.spire.presentation.packages.sprkam recoveredValue161 = new com.spire.presentation.packages.sprkam((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u250F_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprtom)(recoveredValue6)).spr_u201C_())), (com.spire.presentation.packages.spridn)((new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprrvm)(recoveredValue9)))));
               return (com.spire.presentation.packages.sprkam)(recoveredValue161);
            } else {
               java.lang.Object recoveredValue162 = ((java.util.Enumeration)(recoveredValue95)).nextElement();
               com.spire.presentation.packages.sprlem recoveredValue163 = (com.spire.presentation.packages.sprlem)((java.lang.Object)(recoveredValue162));
               com.spire.presentation.packages.sprlem recoveredValue164 = recoveredValue163;
               com.spire.presentation.packages.sprlem recoveredValue165 = com.spire.presentation.packages.sprdl.spr_u2018_;
               boolean recoveredValue166 = ((com.spire.presentation.packages.sprlem)(recoveredValue163)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue165));
               if ((recoveredValue166 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprrvm recoveredValue168 = new com.spire.presentation.packages.sprrvm();
                  com.spire.presentation.packages.sprrvm recoveredValue169 = recoveredValue168;
                  ((com.spire.presentation.packages.sprrvm)(recoveredValue169)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue164));
                  com.spire.presentation.packages.sprocn recoveredValue172 = new com.spire.presentation.packages.sprocn((com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprof)(recoveredValue75)).spr_u25CD__u2013_((com.spire.presentation.packages.sprlem)(recoveredValue164)))));
                  ((com.spire.presentation.packages.sprrvm)(recoveredValue169)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue172));
                  com.spire.presentation.packages.sprcen recoveredValue174 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue169));
                  ((com.spire.presentation.packages.sprrvm)(recoveredValue9)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue174));
                  int recoveredValue175 = 1;
                  int recoveredValue176 = (int)(recoveredValue175);
                  java.util.Enumeration recoveredValue177 = (java.util.Enumeration)(recoveredValue95);
                  recoveredValue96 = recoveredValue176;
                  recoveredValue97 = recoveredValue177;
                  continue looprecoveredValue98;
               } else {
                  int recoveredValue178 = (int)(recoveredValue96);
                  java.util.Enumeration recoveredValue179 = (java.util.Enumeration)(recoveredValue95);
                  recoveredValue96 = recoveredValue178;
                  recoveredValue97 = recoveredValue179;
                  continue looprecoveredValue98;
               }
            }
         }
      }
   }
}
