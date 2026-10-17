package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.SecureRandom;
import java.security.interfaces.DSAKey;
import java.security.interfaces.RSAKey;
import java.util.Collection;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.UnrecoverableKeyException;
import java.security.KeyStore.LoadStoreParameter;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.PKCS8EncodedKeySpec;
import java.text.ParseException;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

public class sprcej extends KeyStoreSpi {
   private PublicKey spr_uFE3B_;
   private static final BigInteger spr_u203B_ = BigInteger.valueOf(4L);
   private sprwpm spr_u00A7_;
   private final Map<String, PrivateKey> spr_u2046_;
   private static final Map<sprlem, String> spr_u2122_ = new HashMap<>();
   private sprddm spr_u2021_;
   private static final BigInteger spr_u2022_ = BigInteger.valueOf(3L);
   private Date spr_u00AE_;
   private Date spr_u00A9_;
   private spryp spr_u2019_;
   private static final BigInteger spr_u00B6_ = BigInteger.valueOf(2L);
   private static final BigInteger spr_u201C_ = BigInteger.valueOf(1L);
   private sprddm spr_u2018_;
   private static final BigInteger spr_u2020_ = BigInteger.valueOf(0L);
   private final Map<String, sprean> spr_u2026_ = new HashMap<>();
   private sprlem spr_u203C_;
   private final sprrr spr_u201D_;
   private static final Map<String, sprlem> spr_u2031_ = new HashMap<>();

   @Override
   public String engineGetCertificateAlias(Certificate certificate) {
      if (certificate == null) {
         return null;
      }

      byte[] abyte;
      try {
         abyte = certificate.getEncoded();
      } catch (CertificateEncodingException certificateencodingexception) {
         return null;
      }

      for (String s : this.spr_u2026_.keySet()) {
         sprean sprean;
         if ((sprean = this.spr_u2026_.get(s)).spr_u2583_/* $VF was: spr▃ */().equals(spr_u2020_)) {
            if (sproze.spr_u2520__u201D_/* $VF was: spr┠” */(sprean.spr_u2534__u00AE_/* $VF was: spr┴® */(), abyte)) {
               return s;
            }
         } else if (sprean.spr_u2583_/* $VF was: spr▃ */().equals(spr_u201C_) || sprean.spr_u2583_/* $VF was: spr▃ */().equals(spr_u2022_)) {
            try {
               if (sproze.spr_u2520__u201D_/* $VF was: spr┠” */(
                  sprkbn.spr_u2531__u201C_/* $VF was: spr┱“ */(sprean.spr_u2534__u00AE_/* $VF was: spr┴® */()).spr_u2586__u2031_/* $VF was: spr▆‱ */()[0]
                     .spr_u201C_/* $VF was: spr“ */()
                     .spr_u2018_/* $VF was: spr‘ */(),
                  abyte
               )) {
                  return s;
               }
            } catch (IOException ioexception) {
            }
         }
      }

      return null;
   }

   @Override
   public void engineDeleteEntry(String s) throws KeyStoreException {
      if (this.spr_u2026_.get(s) != null) {
         this.spr_u2046_.remove(s);
         this.spr_u2026_.remove(s);
         this.spr_u00A9_ = new Date();
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void engineStore(java.io.OutputStream arg0, char[] arg1) throws java.io.IOException, java.security.NoSuchAlgorithmException, java.security.cert.CertificateException {
      java.util.Date recoveredValue0 = ((com.spire.presentation.packages.sprcej)(this)).spr_u00AE_;
      if (!(recoveredValue0 != null)) {
         java.io.IOException recoveredValue4 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprqxn.spr_u2156__u201C_((java.lang.String)(("\r^?h2T4^fU)OfR(R2R'W/A#_"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprddm recoveredValue5 = ((com.spire.presentation.packages.sprcej)(this)).spr_u2021_;
      com.spire.presentation.packages.sprzcn recoveredValue6 = this.spr_u00AC__u233E_((com.spire.presentation.packages.sprddm)(recoveredValue5), (char[])(arg1));
      com.spire.presentation.packages.sprzcn recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprlem recoveredValue8 = com.spire.presentation.packages.sprow.spr_u2243_;
      com.spire.presentation.packages.sprwpm recoveredValue9 = ((com.spire.presentation.packages.sprcej)(this)).spr_u00A7_;
      com.spire.presentation.packages.sprlem recoveredValue10 = ((com.spire.presentation.packages.sprwpm)(recoveredValue9)).spr_u250F_();
      boolean recoveredValue11 = ((com.spire.presentation.packages.sprlem)(recoveredValue8)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue10));
      if ((recoveredValue11 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprwpm recoveredValue12 = ((com.spire.presentation.packages.sprcej)(this)).spr_u00A7_;
         com.spire.presentation.packages.sprco recoveredValue13 = ((com.spire.presentation.packages.sprwpm)(recoveredValue12)).spr_u25D1_();
         com.spire.presentation.packages.spryrm recoveredValue14 = com.spire.presentation.packages.spryrm.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
         com.spire.presentation.packages.spryrm recoveredValue15 = recoveredValue14;
         com.spire.presentation.packages.sprwpm recoveredValue16 = ((com.spire.presentation.packages.sprcej)(this)).spr_u00A7_;
         java.math.BigInteger recoveredValue17 = ((com.spire.presentation.packages.spryrm)(recoveredValue15)).spr_u2513__u21C7_();
         int recoveredValue18 = ((java.math.BigInteger)(recoveredValue17)).intValue();
         com.spire.presentation.packages.sprwpm recoveredValue19 = this.spr_u2021__u233E_((com.spire.presentation.packages.sprwpm)(recoveredValue16), (int)(recoveredValue18));
         ((com.spire.presentation.packages.sprcej)(this)).spr_u00A7_ = recoveredValue19;
         byte[] recoveredValue38;
         tryExitrecoveredValue20: {
   try {
            byte[] recoveredValue21 = ((com.spire.presentation.packages.sprzcn)(recoveredValue7)).spr_u2018_();
            com.spire.presentation.packages.sprddm recoveredValue22 = ((com.spire.presentation.packages.sprcej)(this)).spr_u2021_;
            com.spire.presentation.packages.sprwpm recoveredValue23 = ((com.spire.presentation.packages.sprcej)(this)).spr_u00A7_;
            byte[] recoveredValue24 = this.spr_u2541__u233C_((byte[])(recoveredValue21), (com.spire.presentation.packages.sprddm)(recoveredValue22), (com.spire.presentation.packages.sprwpm)(recoveredValue23), (char[])(arg1));
            byte[] recoveredValue25 = recoveredValue24;
            recoveredValue38 = (byte[])(recoveredValue25);
            break tryExitrecoveredValue20;
         } catch (java.security.NoSuchProviderException recoveredValue27) {
            java.io.IOException recoveredValue37 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprvsl.spr_u2156__u201C_((java.lang.String)(("L\u000eA\u0001@\u001b\u000f\fN\u0003L\u001aC\u000e[\n\u000f\u0002N\f\u0015O"))))))))).append((java.lang.String)((((java.security.NoSuchProviderException)(recoveredValue27)).getMessage())))))).toString())));
            throw recoveredValue37;
         }
         }
         com.spire.presentation.packages.sprnan recoveredValue46 = new com.spire.presentation.packages.sprnan((com.spire.presentation.packages.sprzcn)(recoveredValue7), (com.spire.presentation.packages.sprsym)((new com.spire.presentation.packages.sprsym((com.spire.presentation.packages.spruzm)((new com.spire.presentation.packages.spruzm((com.spire.presentation.packages.sprddm)((((com.spire.presentation.packages.sprcej)(this)).spr_u2021_)), (com.spire.presentation.packages.sprwpm)((((com.spire.presentation.packages.sprcej)(this)).spr_u00A7_)), (byte[])(recoveredValue38))))))));
         com.spire.presentation.packages.sprnan recoveredValue47 = recoveredValue46;
         byte[] recoveredValue48 = ((com.spire.presentation.packages.sprnan)(recoveredValue47)).spr_u2018_();
         ((java.io.OutputStream)(arg0)).write((byte[])(recoveredValue48));
         ((java.io.OutputStream)(arg0)).flush();
         return;
      } else {
         com.spire.presentation.packages.sprwpm recoveredValue49 = ((com.spire.presentation.packages.sprcej)(this)).spr_u00A7_;
         com.spire.presentation.packages.sprco recoveredValue50 = ((com.spire.presentation.packages.sprwpm)(recoveredValue49)).spr_u25D1_();
         com.spire.presentation.packages.sprqom recoveredValue51 = com.spire.presentation.packages.sprqom.spr_u2531__u201C_((java.lang.Object)(recoveredValue50));
         com.spire.presentation.packages.sprqom recoveredValue52 = recoveredValue51;
         com.spire.presentation.packages.sprwpm recoveredValue53 = ((com.spire.presentation.packages.sprcej)(this)).spr_u00A7_;
         java.math.BigInteger recoveredValue54 = ((com.spire.presentation.packages.sprqom)(recoveredValue52)).spr_u2513__u21C7_();
         int recoveredValue55 = ((java.math.BigInteger)(recoveredValue54)).intValue();
         com.spire.presentation.packages.sprwpm recoveredValue56 = this.spr_u2021__u233E_((com.spire.presentation.packages.sprwpm)(recoveredValue53), (int)(recoveredValue55));
         ((com.spire.presentation.packages.sprcej)(this)).spr_u00A7_ = recoveredValue56;
         byte[] recoveredValue75;
         tryExitrecoveredValue57: {
   try {
            byte[] recoveredValue58 = ((com.spire.presentation.packages.sprzcn)(recoveredValue7)).spr_u2018_();
            com.spire.presentation.packages.sprddm recoveredValue59 = ((com.spire.presentation.packages.sprcej)(this)).spr_u2021_;
            com.spire.presentation.packages.sprwpm recoveredValue60 = ((com.spire.presentation.packages.sprcej)(this)).spr_u00A7_;
            byte[] recoveredValue61 = this.spr_u2541__u233C_((byte[])(recoveredValue58), (com.spire.presentation.packages.sprddm)(recoveredValue59), (com.spire.presentation.packages.sprwpm)(recoveredValue60), (char[])(arg1));
            byte[] recoveredValue62 = recoveredValue61;
            recoveredValue75 = (byte[])(recoveredValue62);
            break tryExitrecoveredValue57;
         } catch (java.security.NoSuchProviderException recoveredValue64) {
            java.io.IOException recoveredValue74 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprvsl.spr_u2156__u201C_((java.lang.String)(("L\u000eA\u0001@\u001b\u000f\fN\u0003L\u001aC\u000e[\n\u000f\u0002N\f\u0015O"))))))))).append((java.lang.String)((((java.security.NoSuchProviderException)(recoveredValue64)).getMessage())))))).toString())));
            throw recoveredValue74;
         }
         }
         com.spire.presentation.packages.sprnan recoveredValue83 = new com.spire.presentation.packages.sprnan((com.spire.presentation.packages.sprzcn)(recoveredValue7), (com.spire.presentation.packages.sprsym)((new com.spire.presentation.packages.sprsym((com.spire.presentation.packages.spruzm)((new com.spire.presentation.packages.spruzm((com.spire.presentation.packages.sprddm)((((com.spire.presentation.packages.sprcej)(this)).spr_u2021_)), (com.spire.presentation.packages.sprwpm)((((com.spire.presentation.packages.sprcej)(this)).spr_u00A7_)), (byte[])(recoveredValue75))))))));
         com.spire.presentation.packages.sprnan recoveredValue84 = recoveredValue83;
         byte[] recoveredValue85 = ((com.spire.presentation.packages.sprnan)(recoveredValue84)).spr_u2018_();
         ((java.io.OutputStream)(arg0)).write((byte[])(recoveredValue85));
         ((java.io.OutputStream)(arg0)).flush();
         return;
      }
   }

   @Override
   public Enumeration<String> engineAliases() {
      Iterator iterator = new HashSet<>(this.spr_u2026_.keySet()).iterator();
      return new sprxej(this, iterator);
   }

   @Override
   public Key engineGetKey(String s, char[] achar) throws NoSuchAlgorithmException, UnrecoverableKeyException {
      sprean sprean;
      if ((sprean = this.spr_u2026_.get(s)) != null) {
         if (!sprean.spr_u2583_/* $VF was: spr▃ */().equals(spr_u201C_) && !sprean.spr_u2583_/* $VF was: spr▃ */().equals(spr_u2022_)) {
            if (!sprean.spr_u2583_/* $VF was: spr▃ */().equals(spr_u00B6_) && !sprean.spr_u2583_/* $VF was: spr▃ */().equals(spr_u203B_)) {
               throw new UnrecoverableKeyException(
                  new StringBuilder()
                     .insert(0, sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u0005}\rhfp#B\u0015O)I#\u001b3U'Y*^fO)\u001b4^%T0^4\u001b5^%I#OfP#Bf\u0013"))
                     .append(s)
                     .append(sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006U\u000f\u001bV\u001fJOA\u0000[O]\nL\u0000H\u0001F\u0015J\u000b"))
                     .toString()
               );
            }

            sprkcn sprkcn = com.spire.presentation.packages.sprkcn.spr_u2531__u201C_/* $VF was: spr┱“ */(sprean.spr_u2534__u00AE_/* $VF was: spr┴® */());

            try {
               sprafn sprafn = com.spire.presentation.packages.sprafn.spr_u2531__u201C_/* $VF was: spr┱“ */(
                  this.spr_u215C__u233C_/* $VF was: spr⅜⌼ */(
                     sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("<j,}*{0d*v0j!l=v?{&`!"), sprkcn.spr_u2586__u21A0_/* $VF was: spr▆↠ */(), achar, sprkcn.spr_u2540__u2502_/* $VF was: spr╀│ */()
                  )
               );
               return this.spr_u201D_
                  .spr_u25CD__uFEFF__u2014_/* $VF was: spr◍﻿— */(sprafn.spr_u2446__u2013_/* $VF was: spr⑆– */().spr_u2539__u2018_/* $VF was: spr┹‘ */())
                  .generateSecret(new SecretKeySpec(sprafn.spr_uFE3B__u2444_/* $VF was: spr︻⑄ */(), sprafn.spr_u2446__u2013_/* $VF was: spr⑆– */().spr_u2539__u2018_/* $VF was: spr┹‘ */()));
            } catch (Exception exception) {
               throw new UnrecoverableKeyException(
                  new StringBuilder()
                     .insert(0, sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u0005}\rhfp#B\u0015O)I#\u001b3U'Y*^fO)\u001b4^%T0^4\u001b5^%I#OfP#Bf\u0013"))
                     .append(s)
                     .append(sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u0015O"))
                     .append(exception.getMessage())
                     .toString()
               );
            }
         } else {
            PrivateKey privatekey;
            if ((privatekey = this.spr_u2046_.get(s)) != null) {
               return privatekey;
            }

            sprllm sprllm = com.spire.presentation.packages.sprllm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprkbn.spr_u2531__u201C_/* $VF was: spr┱“ */(sprean.spr_u2534__u00AE_/* $VF was: spr┴® */()).spr_u25A5__u2501_/* $VF was: spr▥━ */());

            try {
               sprcom sprcom = com.spire.presentation.packages.sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(
                  this.spr_u215C__u233C_/* $VF was: spr⅜⌼ */(
                     sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016i\u000fm\u0007o\u0003d\r~\u001fd\u0003u\u0005i\u001fk\u0012r\tu"),
                     sprllm.spr_u2594__u21C7_/* $VF was: spr▔⇇ */(),
                     achar,
                     sprllm.spr_u06E9__u21C6_/* $VF was: spr۩⇆ */()
                  )
               );
               KeyFactory keyfactory = this.spr_u201D_
                  .spr_u2158_/* $VF was: spr⅘ */(spr_u2528__u233E_/* $VF was: spr┨⌾ */(sprcom.spr_u25D1__u21C7_/* $VF was: spr◑⇇ */().spr_u250F_/* $VF was: spr┏ */()));
               PrivateKey privatekey1 = keyfactory.generatePrivate(new PKCS8EncodedKeySpec(sprcom.spr_u2018_/* $VF was: spr‘ */()));
               this.spr_u2046_.put(s, privatekey1);
               return privatekey1;
            } catch (Exception exception1) {
               throw new UnrecoverableKeyException(
                  new StringBuilder()
                     .insert(
                        0,
                        sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "m,i$|Od\nV<[\u0000]\n\u000f\u001aA\u000eM\u0003JO[\u0000\u000f\u001dJ\f@\u0019J\u001d\u000f\u001f]\u0006Y\u000e[\n\u000f\u0004J\u0016\u000fG"
                        )
                     )
                     .append(s)
                     .append(sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012|\u001b"))
                     .append(exception1.getMessage())
                     .toString()
               );
            }
         }
      } else {
         return null;
      }
   }

   @Override
   public void engineStore(LoadStoreParameter loadstoreparameter) throws CertificateException, NoSuchAlgorithmException, IOException {
      if (loadstoreparameter == null) {
         throw new IllegalArgumentException(sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("aK'I'V#O#Ia\u001b'I!\u001b%Z(U)OfY#\u001b(N*W"));
      }

      if (loadstoreparameter instanceof sprnwj) {
         sprnwj sprnwj = (sprnwj)loadstoreparameter;
         char[] achar2 = spruyi.spr_u2593__u233E_/* $VF was: spr▓⌾ */(loadstoreparameter);
         this.spr_u00A7_ = this.spr_u25A0__u233C_/* $VF was: spr■⌼ */(sprnwj.spr_u2023__u2444_/* $VF was: spr‣⑄ */(), 64);
         this.engineStore(sprnwj.spr_u233C_/* $VF was: spr⌼ */(), achar2);
      } else if (!(loadstoreparameter instanceof spreek)) {
         if (loadstoreparameter instanceof sprwvj) {
            sprwvj sprwvj = (sprwvj)loadstoreparameter;
            this.engineStore(sprwvj.spr_u233C_/* $VF was: spr⌼ */(), spruyi.spr_u2593__u233E_/* $VF was: spr▓⌾ */(loadstoreparameter));
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("U)\u001b5N6K)I2\u001b T4\u001baK'I'V#O#Ia\u001b)]fO?K#\u001b"))
                  .append(loadstoreparameter.getClass().getName())
                  .toString()
            );
         }
      } else {
         spreek spreekxx;
         if ((spreekxx = (spreek)loadstoreparameter).spr_u25A1__u2440_/* $VF was: spr□⑀ */() != null) {
            this.spr_u2018_ = this.spr_u2153__u233E_/* $VF was: spr⅓⌾ */(spreekxx.spr_u25A1__u2440_/* $VF was: spr□⑀ */(), spreekxx.spr_u2503__u2440_/* $VF was: spr┃⑀ */());
            this.spr_u00A7_ = this.spr_u25A0__u233C_/* $VF was: spr■⌼ */(spreekxx.spr_u2023__u2444_/* $VF was: spr‣⑄ */(), 64);
            spreek spreekx;
            if (spreekxx.spr_u2522__u2440_/* $VF was: spr┢⑀ */() == sprlak.spr_u203C_) {
               spreekx = spreekxx;
               this.spr_u203C_ = sprwr.spr_u2328_;
            } else {
               this.spr_u203C_ = sprwr.spr_u224B_;
               spreekx = spreekxx;
            }

            if (spreekx.spr_u258D__u2440_/* $VF was: spr▍⑀ */() == sprkek.spr_u203C_) {
               spreekx = spreekxx;
               this.spr_u2021_ = new sprddm(sprdl.spr_u2585_, sprpen.spr_u2031_);
            } else {
               this.spr_u2021_ = new sprddm(sprwr.spr_u201C_, sprpen.spr_u2031_);
               spreekx = spreekxx;
            }

            char[] achar1 = spruyi.spr_u2593__u233E_/* $VF was: spr▓⌾ */(spreekx);
            sprzcn sprzcn = this.spr_u00AC__u233E_/* $VF was: spr¬⌾ */(this.spr_u2018_, achar1);

            try {
               Signature signature;
               (signature = this.spr_u201D_.spr_u2588__uFEFF__u2014_/* $VF was: spr█﻿— */(this.spr_u2018_.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */()))
                  .initSign((PrivateKey)spreekxx.spr_u25A1__u2440_/* $VF was: spr□⑀ */());
               signature.update(sprzcn.spr_u2018_/* $VF was: spr‘ */());
               sprbcn sprbcn;
               X509Certificate[] ax509certificate;
               if ((ax509certificate = spreekxx.spr_u2506__u2440_/* $VF was: spr┆⑀ */()) != null) {
                  sprndm[] asprndm1 = new sprndm[ax509certificate.length];
                  boolean flag = true;
                  sprndm[] asprndm = asprndm1;

                  int i;
                  for (int j = i = 0; j != asprndm.length; j = i) {
                     int k = i;
                     sprndm sprndm = com.spire.presentation.packages.sprndm.spr_u2531__u201C_/* $VF was: spr┱“ */(ax509certificate[i].getEncoded());
                     i++;
                     asprndm[k] = sprndm;
                  }

                  sprbcn = new sprbcn(this.spr_u2018_, asprndm, signature.sign());
               } else {
                  sprbcn = new sprbcn(this.spr_u2018_, signature.sign());
               }

               sprnan sprnan = new sprnan(sprzcn, new sprsym(sprbcn));
               spreekxx.spr_u233C_/* $VF was: spr⌼ */().write(sprnan.spr_u2018_/* $VF was: spr‘ */());
               spreekxx.spr_u233C_/* $VF was: spr⌼ */().flush();
            } catch (GeneralSecurityException generalsecurityexception) {
               throw new IOException(
                  new StringBuilder()
                     .insert(0, sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u001d]\u0000]OL\u001dJ\u000e[\u0006A\b\u000f\u001cF\bA\u000e[\u001a]\n\u0015O"))
                     .append(generalsecurityexception.getMessage())
                     .toString(),
                  generalsecurityexception
               );
            }
         } else {
            char[] achar = spruyi.spr_u2593__u233E_/* $VF was: spr▓⌾ */(spreekxx);
            this.spr_u00A7_ = this.spr_u25A0__u233C_/* $VF was: spr■⌼ */(spreekxx.spr_u2023__u2444_/* $VF was: spr‣⑄ */(), 64);
            spreek spreekx;
            if (spreekxx.spr_u2522__u2440_/* $VF was: spr┢⑀ */() == sprlak.spr_u203C_) {
               spreekx = spreekxx;
               this.spr_u203C_ = sprwr.spr_u2328_;
            } else {
               this.spr_u203C_ = sprwr.spr_u224B_;
               spreekx = spreekxx;
            }

            sprcej sprcej;
            if (spreekx.spr_u258D__u2440_/* $VF was: spr▍⑀ */() == sprkek.spr_u203C_) {
               sprcej = this;
               this.spr_u2021_ = new sprddm(sprdl.spr_u2585_, sprpen.spr_u2031_);
            } else {
               sprcej = this;
               this.spr_u2021_ = new sprddm(sprwr.spr_u201C_, sprpen.spr_u2031_);
            }

            sprcej.engineStore(spreekxx.spr_u233C_/* $VF was: spr⌼ */(), achar);
         }
      }
   }

   public sprcej(sprrr sprrr) {
      this.spr_u2046_ = new HashMap<>();
      this.spr_u203C_ = sprwr.spr_u2328_;
      this.spr_u201D_ = sprrr;
   }

   @Override
   public void engineLoad(java.security.KeyStore.LoadStoreParameter arg0) throws java.security.cert.CertificateException, java.security.NoSuchAlgorithmException, java.io.IOException {
      if (!(arg0 != null)) {
         ((com.spire.presentation.packages.sprcej)(this)).engineLoad((java.io.InputStream)(null), (char[])(null));
         return;
      }
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.spreek);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprwvj);
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprwvj recoveredValue2 = (com.spire.presentation.packages.sprwvj)((java.lang.Object)(arg0));
            com.spire.presentation.packages.sprwvj recoveredValue3 = recoveredValue2;
            java.io.InputStream recoveredValue4 = ((com.spire.presentation.packages.sprwvj)(recoveredValue3)).spr_u2530__uFEFF__u2014_();
            char[] recoveredValue5 = com.spire.presentation.packages.spruyi.spr_u2593__u233E_((java.security.KeyStore.LoadStoreParameter)(arg0));
            ((com.spire.presentation.packages.sprcej)(this)).engineLoad((java.io.InputStream)(recoveredValue4), (char[])(recoveredValue5));
            return;
         }
         java.lang.IllegalArgumentException recoveredValue16 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprqxn.spr_u2156__u201C_((java.lang.String)(("U)\u001b5N6K)I2\u001b T4\u001baK'I'V#O#Ia\u001b)]fO?K#\u001b"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).toString())));
         throw recoveredValue16;
      } else {
         com.spire.presentation.packages.spreek recoveredValue17 = (com.spire.presentation.packages.spreek)((java.lang.Object)(arg0));
         com.spire.presentation.packages.spreek recoveredValue18 = recoveredValue17;
         char[] recoveredValue19 = com.spire.presentation.packages.spruyi.spr_u2593__u233E_((java.security.KeyStore.LoadStoreParameter)(recoveredValue17));
         char[] recoveredValue20 = recoveredValue19;
         com.spire.presentation.packages.sprdfk recoveredValue21 = ((com.spire.presentation.packages.spreek)(recoveredValue18)).spr_u2023__u2444_();
         com.spire.presentation.packages.sprwpm recoveredValue22 = this.spr_u25A0__u233C_((com.spire.presentation.packages.sprdfk)(recoveredValue21), (int)(64));
         ((com.spire.presentation.packages.sprcej)(this)).spr_u00A7_ = recoveredValue22;
         com.spire.presentation.packages.sprlak recoveredValue23 = ((com.spire.presentation.packages.spreek)(recoveredValue18)).spr_u2522__u2440_();
         com.spire.presentation.packages.sprlak recoveredValue24 = com.spire.presentation.packages.sprlak.spr_u203C_;
         if (((java.lang.Object)(recoveredValue23)) != ((java.lang.Object)(recoveredValue24))) {
            com.spire.presentation.packages.sprlem recoveredValue25 = com.spire.presentation.packages.sprwr.spr_u224B_;
            ((com.spire.presentation.packages.sprcej)(this)).spr_u203C_ = recoveredValue25;
            com.spire.presentation.packages.sprkek recoveredValue26 = ((com.spire.presentation.packages.spreek)(recoveredValue18)).spr_u258D__u2440_();
            com.spire.presentation.packages.sprkek recoveredValue27 = com.spire.presentation.packages.sprkek.spr_u203C_;
            if (((java.lang.Object)(recoveredValue26)) != ((java.lang.Object)(recoveredValue27))) {
               com.spire.presentation.packages.sprddm recoveredValue31 = new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprwr.spr_u201C_)), (com.spire.presentation.packages.sprco)((com.spire.presentation.packages.sprpen.spr_u2031_)));
               ((com.spire.presentation.packages.sprcej)(this)).spr_u2021_ = recoveredValue31;
               java.security.Key recoveredValue32 = ((com.spire.presentation.packages.spreek)(recoveredValue18)).spr_u25A1__u2440_();
               java.security.PublicKey recoveredValue33 = (java.security.PublicKey)((java.lang.Object)(recoveredValue32));
               ((com.spire.presentation.packages.sprcej)(this)).spr_uFE3B_ = recoveredValue33;
               com.spire.presentation.packages.spryp recoveredValue34 = ((com.spire.presentation.packages.spreek)(recoveredValue18)).spr_u3027__u2440_();
               ((com.spire.presentation.packages.sprcej)(this)).spr_u2019_ = recoveredValue34;
               java.security.PublicKey recoveredValue35 = ((com.spire.presentation.packages.sprcej)(this)).spr_uFE3B_;
               com.spire.presentation.packages.spryck recoveredValue36 = ((com.spire.presentation.packages.spreek)(recoveredValue18)).spr_u2503__u2440_();
               com.spire.presentation.packages.sprddm recoveredValue37 = this.spr_u2153__u233E_((java.security.Key)(recoveredValue35), (com.spire.presentation.packages.spryck)(recoveredValue36));
               ((com.spire.presentation.packages.sprcej)(this)).spr_u2018_ = recoveredValue37;
               com.spire.presentation.packages.sprddm recoveredValue38 = ((com.spire.presentation.packages.sprcej)(this)).spr_u2021_;
               com.spire.presentation.packages.sprddm recoveredValue39 = recoveredValue38;
               com.spire.presentation.packages.sprlem recoveredValue40 = ((com.spire.presentation.packages.sprcej)(this)).spr_u203C_;
               com.spire.presentation.packages.sprlem recoveredValue41 = recoveredValue40;
               java.io.InputStream recoveredValue42 = ((com.spire.presentation.packages.spreek)(recoveredValue18)).spr_u2530__uFEFF__u2014_();
               java.io.InputStream recoveredValue43 = recoveredValue42;
               ((com.spire.presentation.packages.sprcej)(this)).engineLoad((java.io.InputStream)(recoveredValue42), (char[])(recoveredValue20));
               if (recoveredValue43 == null) {
                  return;
               } else {
                  com.spire.presentation.packages.sprdfk recoveredValue44 = ((com.spire.presentation.packages.spreek)(recoveredValue18)).spr_u2023__u2444_();
                  com.spire.presentation.packages.sprwpm recoveredValue45 = ((com.spire.presentation.packages.sprcej)(this)).spr_u00A7_;
                  boolean recoveredValue46 = this.spr_u233A__u233E_((com.spire.presentation.packages.sprdfk)(recoveredValue44), (com.spire.presentation.packages.sprwpm)(recoveredValue45));
                  if ((recoveredValue46 ? 1 : 0) == 0) {
                     java.io.IOException recoveredValue50 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprvsl.spr_u2156__u201C_((java.lang.String)(("L\u0000A\tF\bZ\u001dN\u001bF\u0000AO_\u000e]\u000eB\n[\n]\u001c\u000f\u000b@OA\u0000[OB\u000e[\fGOJ\u0017F\u001c[\u0006A\b\u000f\u001c[\u0000]\n"))))));
                     throw recoveredValue50;
                  } else {
                     com.spire.presentation.packages.sprlem recoveredValue51 = ((com.spire.presentation.packages.sprcej)(this)).spr_u203C_;
                     boolean recoveredValue52 = ((com.spire.presentation.packages.sprlem)(recoveredValue41)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue51));
                     if (!((recoveredValue52 ? 1 : 0) != 0)) {
                        java.io.IOException recoveredValue56 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprvsl.spr_u2156__u201C_((java.lang.String)(("L\u0000A\tF\bZ\u001dN\u001bF\u0000AO_\u000e]\u000eB\n[\n]\u001c\u000f\u000b@OA\u0000[OB\u000e[\fGOJ\u0017F\u001c[\u0006A\b\u000f\u001c[\u0000]\n"))))));
                        throw recoveredValue56;
                     }
                     return;
                  }
               }
            } else {
               com.spire.presentation.packages.sprddm recoveredValue60 = new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u2585_)), (com.spire.presentation.packages.sprco)((com.spire.presentation.packages.sprpen.spr_u2031_)));
               ((com.spire.presentation.packages.sprcej)(this)).spr_u2021_ = recoveredValue60;
               java.security.Key recoveredValue61 = ((com.spire.presentation.packages.spreek)(recoveredValue18)).spr_u25A1__u2440_();
               java.security.PublicKey recoveredValue62 = (java.security.PublicKey)((java.lang.Object)(recoveredValue61));
               ((com.spire.presentation.packages.sprcej)(this)).spr_uFE3B_ = recoveredValue62;
               com.spire.presentation.packages.spryp recoveredValue63 = ((com.spire.presentation.packages.spreek)(recoveredValue18)).spr_u3027__u2440_();
               ((com.spire.presentation.packages.sprcej)(this)).spr_u2019_ = recoveredValue63;
               java.security.PublicKey recoveredValue64 = ((com.spire.presentation.packages.sprcej)(this)).spr_uFE3B_;
               com.spire.presentation.packages.spryck recoveredValue65 = ((com.spire.presentation.packages.spreek)(recoveredValue18)).spr_u2503__u2440_();
               com.spire.presentation.packages.sprddm recoveredValue66 = this.spr_u2153__u233E_((java.security.Key)(recoveredValue64), (com.spire.presentation.packages.spryck)(recoveredValue65));
               ((com.spire.presentation.packages.sprcej)(this)).spr_u2018_ = recoveredValue66;
               com.spire.presentation.packages.sprddm recoveredValue67 = ((com.spire.presentation.packages.sprcej)(this)).spr_u2021_;
               com.spire.presentation.packages.sprddm recoveredValue68 = recoveredValue67;
               com.spire.presentation.packages.sprlem recoveredValue69 = ((com.spire.presentation.packages.sprcej)(this)).spr_u203C_;
               com.spire.presentation.packages.sprlem recoveredValue70 = recoveredValue69;
               java.io.InputStream recoveredValue71 = ((com.spire.presentation.packages.spreek)(recoveredValue18)).spr_u2530__uFEFF__u2014_();
               java.io.InputStream recoveredValue72 = recoveredValue71;
               ((com.spire.presentation.packages.sprcej)(this)).engineLoad((java.io.InputStream)(recoveredValue71), (char[])(recoveredValue20));
               if (recoveredValue72 == null) {
                  return;
               } else {
                  com.spire.presentation.packages.sprdfk recoveredValue73 = ((com.spire.presentation.packages.spreek)(recoveredValue18)).spr_u2023__u2444_();
                  com.spire.presentation.packages.sprwpm recoveredValue74 = ((com.spire.presentation.packages.sprcej)(this)).spr_u00A7_;
                  boolean recoveredValue75 = this.spr_u233A__u233E_((com.spire.presentation.packages.sprdfk)(recoveredValue73), (com.spire.presentation.packages.sprwpm)(recoveredValue74));
                  if ((recoveredValue75 ? 1 : 0) == 0) {
                     java.io.IOException recoveredValue79 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprvsl.spr_u2156__u201C_((java.lang.String)(("L\u0000A\tF\bZ\u001dN\u001bF\u0000AO_\u000e]\u000eB\n[\n]\u001c\u000f\u000b@OA\u0000[OB\u000e[\fGOJ\u0017F\u001c[\u0006A\b\u000f\u001c[\u0000]\n"))))));
                     throw recoveredValue79;
                  } else {
                     com.spire.presentation.packages.sprlem recoveredValue80 = ((com.spire.presentation.packages.sprcej)(this)).spr_u203C_;
                     boolean recoveredValue81 = ((com.spire.presentation.packages.sprlem)(recoveredValue70)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue80));
                     if (!((recoveredValue81 ? 1 : 0) != 0)) {
                        java.io.IOException recoveredValue85 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprvsl.spr_u2156__u201C_((java.lang.String)(("L\u0000A\tF\bZ\u001dN\u001bF\u0000AO_\u000e]\u000eB\n[\n]\u001c\u000f\u000b@OA\u0000[OB\u000e[\fGOJ\u0017F\u001c[\u0006A\b\u000f\u001c[\u0000]\n"))))));
                        throw recoveredValue85;
                     }
                     return;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprlem recoveredValue86 = com.spire.presentation.packages.sprwr.spr_u2328_;
            ((com.spire.presentation.packages.sprcej)(this)).spr_u203C_ = recoveredValue86;
            com.spire.presentation.packages.sprkek recoveredValue87 = ((com.spire.presentation.packages.spreek)(recoveredValue18)).spr_u258D__u2440_();
            com.spire.presentation.packages.sprkek recoveredValue88 = com.spire.presentation.packages.sprkek.spr_u203C_;
            if (((java.lang.Object)(recoveredValue87)) != ((java.lang.Object)(recoveredValue88))) {
               com.spire.presentation.packages.sprddm recoveredValue92 = new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprwr.spr_u201C_)), (com.spire.presentation.packages.sprco)((com.spire.presentation.packages.sprpen.spr_u2031_)));
               ((com.spire.presentation.packages.sprcej)(this)).spr_u2021_ = recoveredValue92;
               java.security.Key recoveredValue93 = ((com.spire.presentation.packages.spreek)(recoveredValue18)).spr_u25A1__u2440_();
               java.security.PublicKey recoveredValue94 = (java.security.PublicKey)((java.lang.Object)(recoveredValue93));
               ((com.spire.presentation.packages.sprcej)(this)).spr_uFE3B_ = recoveredValue94;
               com.spire.presentation.packages.spryp recoveredValue95 = ((com.spire.presentation.packages.spreek)(recoveredValue18)).spr_u3027__u2440_();
               ((com.spire.presentation.packages.sprcej)(this)).spr_u2019_ = recoveredValue95;
               java.security.PublicKey recoveredValue96 = ((com.spire.presentation.packages.sprcej)(this)).spr_uFE3B_;
               com.spire.presentation.packages.spryck recoveredValue97 = ((com.spire.presentation.packages.spreek)(recoveredValue18)).spr_u2503__u2440_();
               com.spire.presentation.packages.sprddm recoveredValue98 = this.spr_u2153__u233E_((java.security.Key)(recoveredValue96), (com.spire.presentation.packages.spryck)(recoveredValue97));
               ((com.spire.presentation.packages.sprcej)(this)).spr_u2018_ = recoveredValue98;
               com.spire.presentation.packages.sprddm recoveredValue99 = ((com.spire.presentation.packages.sprcej)(this)).spr_u2021_;
               com.spire.presentation.packages.sprddm recoveredValue100 = recoveredValue99;
               com.spire.presentation.packages.sprlem recoveredValue101 = ((com.spire.presentation.packages.sprcej)(this)).spr_u203C_;
               com.spire.presentation.packages.sprlem recoveredValue102 = recoveredValue101;
               java.io.InputStream recoveredValue103 = ((com.spire.presentation.packages.spreek)(recoveredValue18)).spr_u2530__uFEFF__u2014_();
               java.io.InputStream recoveredValue104 = recoveredValue103;
               ((com.spire.presentation.packages.sprcej)(this)).engineLoad((java.io.InputStream)(recoveredValue103), (char[])(recoveredValue20));
               if (recoveredValue104 == null) {
                  return;
               } else {
                  com.spire.presentation.packages.sprdfk recoveredValue105 = ((com.spire.presentation.packages.spreek)(recoveredValue18)).spr_u2023__u2444_();
                  com.spire.presentation.packages.sprwpm recoveredValue106 = ((com.spire.presentation.packages.sprcej)(this)).spr_u00A7_;
                  boolean recoveredValue107 = this.spr_u233A__u233E_((com.spire.presentation.packages.sprdfk)(recoveredValue105), (com.spire.presentation.packages.sprwpm)(recoveredValue106));
                  if ((recoveredValue107 ? 1 : 0) == 0) {
                     java.io.IOException recoveredValue111 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprvsl.spr_u2156__u201C_((java.lang.String)(("L\u0000A\tF\bZ\u001dN\u001bF\u0000AO_\u000e]\u000eB\n[\n]\u001c\u000f\u000b@OA\u0000[OB\u000e[\fGOJ\u0017F\u001c[\u0006A\b\u000f\u001c[\u0000]\n"))))));
                     throw recoveredValue111;
                  } else {
                     com.spire.presentation.packages.sprlem recoveredValue112 = ((com.spire.presentation.packages.sprcej)(this)).spr_u203C_;
                     boolean recoveredValue113 = ((com.spire.presentation.packages.sprlem)(recoveredValue102)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue112));
                     if (!((recoveredValue113 ? 1 : 0) != 0)) {
                        java.io.IOException recoveredValue117 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprvsl.spr_u2156__u201C_((java.lang.String)(("L\u0000A\tF\bZ\u001dN\u001bF\u0000AO_\u000e]\u000eB\n[\n]\u001c\u000f\u000b@OA\u0000[OB\u000e[\fGOJ\u0017F\u001c[\u0006A\b\u000f\u001c[\u0000]\n"))))));
                        throw recoveredValue117;
                     }
                     return;
                  }
               }
            } else {
               com.spire.presentation.packages.sprddm recoveredValue121 = new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u2585_)), (com.spire.presentation.packages.sprco)((com.spire.presentation.packages.sprpen.spr_u2031_)));
               ((com.spire.presentation.packages.sprcej)(this)).spr_u2021_ = recoveredValue121;
               java.security.Key recoveredValue122 = ((com.spire.presentation.packages.spreek)(recoveredValue18)).spr_u25A1__u2440_();
               java.security.PublicKey recoveredValue123 = (java.security.PublicKey)((java.lang.Object)(recoveredValue122));
               ((com.spire.presentation.packages.sprcej)(this)).spr_uFE3B_ = recoveredValue123;
               com.spire.presentation.packages.spryp recoveredValue124 = ((com.spire.presentation.packages.spreek)(recoveredValue18)).spr_u3027__u2440_();
               ((com.spire.presentation.packages.sprcej)(this)).spr_u2019_ = recoveredValue124;
               java.security.PublicKey recoveredValue125 = ((com.spire.presentation.packages.sprcej)(this)).spr_uFE3B_;
               com.spire.presentation.packages.spryck recoveredValue126 = ((com.spire.presentation.packages.spreek)(recoveredValue18)).spr_u2503__u2440_();
               com.spire.presentation.packages.sprddm recoveredValue127 = this.spr_u2153__u233E_((java.security.Key)(recoveredValue125), (com.spire.presentation.packages.spryck)(recoveredValue126));
               ((com.spire.presentation.packages.sprcej)(this)).spr_u2018_ = recoveredValue127;
               com.spire.presentation.packages.sprddm recoveredValue128 = ((com.spire.presentation.packages.sprcej)(this)).spr_u2021_;
               com.spire.presentation.packages.sprddm recoveredValue129 = recoveredValue128;
               com.spire.presentation.packages.sprlem recoveredValue130 = ((com.spire.presentation.packages.sprcej)(this)).spr_u203C_;
               com.spire.presentation.packages.sprlem recoveredValue131 = recoveredValue130;
               java.io.InputStream recoveredValue132 = ((com.spire.presentation.packages.spreek)(recoveredValue18)).spr_u2530__uFEFF__u2014_();
               java.io.InputStream recoveredValue133 = recoveredValue132;
               ((com.spire.presentation.packages.sprcej)(this)).engineLoad((java.io.InputStream)(recoveredValue132), (char[])(recoveredValue20));
               if (recoveredValue133 == null) {
                  return;
               } else {
                  com.spire.presentation.packages.sprdfk recoveredValue134 = ((com.spire.presentation.packages.spreek)(recoveredValue18)).spr_u2023__u2444_();
                  com.spire.presentation.packages.sprwpm recoveredValue135 = ((com.spire.presentation.packages.sprcej)(this)).spr_u00A7_;
                  boolean recoveredValue136 = this.spr_u233A__u233E_((com.spire.presentation.packages.sprdfk)(recoveredValue134), (com.spire.presentation.packages.sprwpm)(recoveredValue135));
                  if ((recoveredValue136 ? 1 : 0) == 0) {
                     java.io.IOException recoveredValue140 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprvsl.spr_u2156__u201C_((java.lang.String)(("L\u0000A\tF\bZ\u001dN\u001bF\u0000AO_\u000e]\u000eB\n[\n]\u001c\u000f\u000b@OA\u0000[OB\u000e[\fGOJ\u0017F\u001c[\u0006A\b\u000f\u001c[\u0000]\n"))))));
                     throw recoveredValue140;
                  } else {
                     com.spire.presentation.packages.sprlem recoveredValue141 = ((com.spire.presentation.packages.sprcej)(this)).spr_u203C_;
                     boolean recoveredValue142 = ((com.spire.presentation.packages.sprlem)(recoveredValue131)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue141));
                     if (!((recoveredValue142 ? 1 : 0) != 0)) {
                        java.io.IOException recoveredValue146 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprvsl.spr_u2156__u201C_((java.lang.String)(("L\u0000A\tF\bZ\u001dN\u001bF\u0000AO_\u000e]\u000eB\n[\n]\u001c\u000f\u000b@OA\u0000[OB\u000e[\fGOJ\u0017F\u001c[\u0006A\b\u000f\u001c[\u0000]\n"))))));
                        throw recoveredValue146;
                     }
                     return;
                  }
               }
            }
         }
      }
   }

   @Override
   public boolean engineContainsAlias(String s) {
      if (s == null) {
         throw new NullPointerException(sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z*R'HfM'W3^fR5\u001b(N*W"));
      } else {
         return this.spr_u2026_.containsKey(s);
      }
   }

   static {
      spr_u2031_.put(sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("k*|*k*"), sprgt.spr_u2022_);
      spr_u2031_.put(sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u0014r\u0016w\u0003\u007f\u0003h"), sprgt.spr_u2022_);
      spr_u2031_.put(sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("{+j."), sprgt.spr_u2022_);
      spr_u2031_.put("HMACSHA1", sprdl.spr_u2526_);
      spr_u2031_.put(sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000ev\u0007x\u0015s\u0007\tt\u000f"), sprdl.spr_u250C__uFEFF__u2014_);
      spr_u2031_.put("HMACSHA256", sprdl.spr_u2247_);
      spr_u2031_.put("HMACSHA384", sprdl.spr_u2503_);
      spr_u2031_.put("HMACSHA512", sprdl.spr_u2585_);
      spr_u2031_.put(sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("|*j+"), sprgp.spr_u2031_);
      spr_u2031_.put(sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005z\u000b~\nw\u000fzh\nt\u0003"), sprsx.spr_u203C_);
      spr_u2031_.put(sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("l.b*c#f.\u0001^\u0016]"), sprsx.spr_u2026_);
      spr_u2031_.put(sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005z\u000b~\nw\u000fzh\ts\r"), sprsx.spr_u2031_);
      spr_u2031_.put(sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("n=f.\u0001^\u001dW"), sproo.spr_u2030_);
      spr_u2031_.put(sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007i\u000fzh\n\u007f\t"), sproo.spr_u00A9_);
      spr_u2031_.put(sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("n=f.\u0001]\u001aY"), sproo.spr_u00AC_);
      spr_u2122_.put(sprdl.spr_u252A_, "RSA");
      spr_u2122_.put(sprbr.spr_u21C6_, "EC");
      spr_u2122_.put(sprgt.spr_u2019_, sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002s"));
      spr_u2122_.put(sprdl.spr_u2509_, sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("k'"));
      spr_u2122_.put(sprbr.spr_u2339_, "DSA");
   }

   @Override
   public Date engineGetCreationDate(String s) {
      sprean sprean;
      if ((sprean = this.spr_u2026_.get(s)) != null) {
         try {
            return sprean.spr_u201D__u2503_/* $VF was: spr”┃ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
         } catch (ParseException parseexception) {
            return new Date();
         }
      } else {
         return null;
      }
   }

   @Override
   public void engineSetCertificateEntry(String s, Certificate certificate) throws KeyStoreException {
      sprean sprean = this.spr_u2026_.get(s);
      Date date;
      Date date1 = date = new Date();
      if (sprean != null) {
         if (!sprean.spr_u2583_/* $VF was: spr▃ */().equals(spr_u2020_)) {
            throw new KeyStoreException(
               new StringBuilder()
                  .insert(0, sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004x\u0000p\u0015\u001b\r^?h2T4^fZ*I#Z\"BfS'HfZfP#Bf^(O4BfL/O.\u001b'W/Z5\u001b"))
                  .append(s)
                  .toString()
            );
         }

         date = this.spr_u201C__u233E_/* $VF was: spr“⌾ */(sprean, date);
      }

      try {
         this.spr_u2026_.put(s, new sprean(spr_u2020_, s, date, date1, certificate.getEncoded(), null));
      } catch (CertificateEncodingException certificateencodingexception) {
         throw new sprihj(
            new StringBuilder()
               .insert(
                  0,
                  sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "-l)d<\u000f$J\u0016|\u001b@\u001dJOZ\u0001N\rC\n\u000f\u001b@OG\u000eA\u000bC\n\u000f\fJ\u001d[\u0006I\u0006L\u000e[\n\u0015O"
                  )
               )
               .append(certificateencodingexception.getMessage())
               .toString(),
            certificateencodingexception
         );
      }

      this.spr_u00A9_ = date1;
   }

   @Override
   public int engineSize() {
      return this.spr_u2026_.size();
   }

   @Override
   public Certificate engineGetCertificate(String s) {
      sprean sprean;
      if ((sprean = this.spr_u2026_.get(s)) != null) {
         if (sprean.spr_u2583_/* $VF was: spr▃ */().equals(spr_u201C_) || sprean.spr_u2583_/* $VF was: spr▃ */().equals(spr_u2022_)) {
            sprndm[] asprndm = sprkbn.spr_u2531__u201C_/* $VF was: spr┱“ */(sprean.spr_u2534__u00AE_/* $VF was: spr┴® */()).spr_u2586__u2031_/* $VF was: spr▆‱ */();
            return this.spr_u257E__u233E_/* $VF was: spr╾⌾ */(asprndm[0]);
         }

         if (sprean.spr_u2583_/* $VF was: spr▃ */().equals(spr_u2020_)) {
            return this.spr_u257E__u233E_/* $VF was: spr╾⌾ */(sprean.spr_u2534__u00AE_/* $VF was: spr┴® */());
         }
      }

      return null;
   }

   @Override
   public java.security.cert.Certificate[] engineGetCertificateChain(java.lang.String arg0) {
      java.util.Map recoveredValue0 = ((com.spire.presentation.packages.sprcej)(this)).spr_u2026_;
      java.lang.Object recoveredValue1 = ((java.util.Map)(recoveredValue0)).get((java.lang.Object)(arg0));
      com.spire.presentation.packages.sprean recoveredValue2 = (com.spire.presentation.packages.sprean)((java.lang.Object)(recoveredValue1));
      com.spire.presentation.packages.sprean recoveredValue3 = recoveredValue2;
      if (recoveredValue2 == null) {
         return (java.security.cert.Certificate[])(null);
      } else {
         java.math.BigInteger recoveredValue4 = ((com.spire.presentation.packages.sprean)(recoveredValue3)).spr_u2583_();
         java.math.BigInteger recoveredValue5 = com.spire.presentation.packages.sprcej.spr_u201C_;
         boolean recoveredValue6 = ((java.math.BigInteger)(recoveredValue4)).equals((java.lang.Object)(recoveredValue5));
         if ((recoveredValue6 ? 1 : 0) != 0) {
            byte[] recoveredValue7 = ((com.spire.presentation.packages.sprean)(recoveredValue3)).spr_u2534__u00AE_();
            com.spire.presentation.packages.sprkbn recoveredValue8 = com.spire.presentation.packages.sprkbn.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
            com.spire.presentation.packages.sprndm[] recoveredValue9 = ((com.spire.presentation.packages.sprkbn)(recoveredValue8)).spr_u2586__u2031_();
            com.spire.presentation.packages.sprndm[] recoveredValue10 = recoveredValue9;
            int recoveredValue11 = recoveredValue9.length;
            java.security.cert.X509Certificate[] recoveredValue12 = new java.security.cert.X509Certificate[recoveredValue11];
            java.security.cert.X509Certificate[] recoveredValue13 = recoveredValue12;
            int recoveredValue14 = 0;
            int recoveredValue15 = (int)(recoveredValue14);
            int recoveredValue16 = (int)(0);
            looprecoveredValue17: while (true) {
               int recoveredValue18 = recoveredValue13.length;
               if (recoveredValue16 == recoveredValue18) {
                  return (java.security.cert.Certificate[])(recoveredValue13);
               } else {
                  com.spire.presentation.packages.sprndm recoveredValue19 = recoveredValue10[recoveredValue15];
                  java.security.cert.Certificate recoveredValue20 = this.spr_u257E__u233E_((java.lang.Object)(recoveredValue19));
                  int recoveredValue21 = recoveredValue15 + (1);
                  ((java.lang.Object[])(recoveredValue13))[recoveredValue15] = recoveredValue20;
                  int recoveredValue22 = (int)(recoveredValue21);
                  int recoveredValue23 = (int)(recoveredValue21);
                  recoveredValue15 = recoveredValue22;
                  recoveredValue16 = recoveredValue23;
                  continue looprecoveredValue17;
               }
            }
         } else {
            java.math.BigInteger recoveredValue24 = ((com.spire.presentation.packages.sprean)(recoveredValue3)).spr_u2583_();
            java.math.BigInteger recoveredValue25 = com.spire.presentation.packages.sprcej.spr_u2022_;
            boolean recoveredValue26 = ((java.math.BigInteger)(recoveredValue24)).equals((java.lang.Object)(recoveredValue25));
            if ((recoveredValue26 ? 1 : 0) == 0) {
               return (java.security.cert.Certificate[])(null);
            } else {
               byte[] recoveredValue27 = ((com.spire.presentation.packages.sprean)(recoveredValue3)).spr_u2534__u00AE_();
               com.spire.presentation.packages.sprkbn recoveredValue28 = com.spire.presentation.packages.sprkbn.spr_u2531__u201C_((java.lang.Object)(recoveredValue27));
               com.spire.presentation.packages.sprndm[] recoveredValue29 = ((com.spire.presentation.packages.sprkbn)(recoveredValue28)).spr_u2586__u2031_();
               com.spire.presentation.packages.sprndm[] recoveredValue30 = recoveredValue29;
               int recoveredValue31 = recoveredValue29.length;
               java.security.cert.X509Certificate[] recoveredValue32 = new java.security.cert.X509Certificate[recoveredValue31];
               java.security.cert.X509Certificate[] recoveredValue33 = recoveredValue32;
               int recoveredValue34 = 0;
               int recoveredValue35 = (int)(recoveredValue34);
               int recoveredValue36 = (int)(0);
               looprecoveredValue37: while (true) {
                  int recoveredValue38 = recoveredValue33.length;
                  if (recoveredValue36 == recoveredValue38) {
                     return (java.security.cert.Certificate[])(recoveredValue33);
                  } else {
                     com.spire.presentation.packages.sprndm recoveredValue39 = recoveredValue30[recoveredValue35];
                     java.security.cert.Certificate recoveredValue40 = this.spr_u257E__u233E_((java.lang.Object)(recoveredValue39));
                     int recoveredValue41 = recoveredValue35 + (1);
                     ((java.lang.Object[])(recoveredValue33))[recoveredValue35] = recoveredValue40;
                     int recoveredValue42 = (int)(recoveredValue41);
                     int recoveredValue43 = (int)(recoveredValue41);
                     recoveredValue35 = recoveredValue42;
                     recoveredValue36 = recoveredValue43;
                     continue looprecoveredValue37;
                  }
               }
            }
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void engineLoad(java.io.InputStream arg0, char[] arg1) throws java.io.IOException, java.security.NoSuchAlgorithmException, java.security.cert.CertificateException {
      java.util.Map recoveredValue0 = ((com.spire.presentation.packages.sprcej)(this)).spr_u2026_;
      ((java.util.Map)(recoveredValue0)).clear();
      java.util.Map recoveredValue1 = ((com.spire.presentation.packages.sprcej)(this)).spr_u2046_;
      ((java.util.Map)(recoveredValue1)).clear();
      ((com.spire.presentation.packages.sprcej)(this)).spr_u00AE_ = null;
      ((com.spire.presentation.packages.sprcej)(this)).spr_u00A9_ = null;
      ((com.spire.presentation.packages.sprcej)(this)).spr_u2021_ = null;
      if (!(arg0 != null)) {
         java.util.Date recoveredValue3 = new java.util.Date();
         ((com.spire.presentation.packages.sprcej)(this)).spr_u00AE_ = recoveredValue3;
         ((com.spire.presentation.packages.sprcej)(this)).spr_u00A9_ = recoveredValue3;
         ((com.spire.presentation.packages.sprcej)(this)).spr_uFE3B_ = null;
         ((com.spire.presentation.packages.sprcej)(this)).spr_u2019_ = null;
         com.spire.presentation.packages.sprddm recoveredValue7 = new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprdl.spr_u2585_)), (com.spire.presentation.packages.sprco)((com.spire.presentation.packages.sprpen.spr_u2031_)));
         ((com.spire.presentation.packages.sprcej)(this)).spr_u2021_ = recoveredValue7;
         com.spire.presentation.packages.sprlem recoveredValue8 = com.spire.presentation.packages.sprdl.spr_u244A__uFEFF__u2014_;
         com.spire.presentation.packages.sprwpm recoveredValue9 = this.spr_u2553__u233C_((com.spire.presentation.packages.sprlem)(recoveredValue8), (int)(64));
         ((com.spire.presentation.packages.sprcej)(this)).spr_u00A7_ = recoveredValue9;
         return;
      }
      com.spire.presentation.packages.sprrzm recoveredValue11 = new com.spire.presentation.packages.sprrzm((java.io.InputStream)(arg0));
      com.spire.presentation.packages.sprrzm recoveredValue12 = recoveredValue11;
      com.spire.presentation.packages.sprnan recoveredValue22;
      tryExitrecoveredValue13: {
try {
         com.spire.presentation.packages.sprxgf recoveredValue14 = ((com.spire.presentation.packages.sprrzm)(recoveredValue12)).spr_u2500__uFEFF__u2014_();
         com.spire.presentation.packages.sprnan recoveredValue15 = com.spire.presentation.packages.sprnan.spr_u2531__u201C_((java.lang.Object)(recoveredValue14));
         com.spire.presentation.packages.sprnan recoveredValue16 = recoveredValue15;
         recoveredValue22 = (com.spire.presentation.packages.sprnan)(recoveredValue16);
         break tryExitrecoveredValue13;
      } catch (java.lang.Exception recoveredValue18) {
         java.io.IOException recoveredValue21 = new java.io.IOException((java.lang.String)((((java.lang.Exception)(recoveredValue18)).getMessage())));
         throw recoveredValue21;
      }
      }
      com.spire.presentation.packages.sprsym recoveredValue23 = ((com.spire.presentation.packages.sprnan)(recoveredValue22)).spr_u253F__u2502_();
      com.spire.presentation.packages.sprsym recoveredValue24 = recoveredValue23;
      int recoveredValue25 = ((com.spire.presentation.packages.sprsym)(recoveredValue23)).spr_u2583_();
      if (recoveredValue25 != 0) {
         int recoveredValue26 = ((com.spire.presentation.packages.sprsym)(recoveredValue24)).spr_u2583_();
         if (recoveredValue26 != 1) {
            java.io.IOException recoveredValue30 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprqxn.spr_u2156__u201C_((java.lang.String)(("y\u0005}\rhfp#B\u0015O)I#\u001b3U'Y*^fO)\u001b4^%T!U/A#\u001b/U2^!I/O?\u001b%S#X-\u0015"))))));
            throw recoveredValue30;
         } else {
            com.spire.presentation.packages.sprqqe recoveredValue31 = ((com.spire.presentation.packages.sprsym)(recoveredValue24)).spr_u253F__u2502_();
            com.spire.presentation.packages.sprbcn recoveredValue32 = com.spire.presentation.packages.sprbcn.spr_u2531__u201C_((java.lang.Object)(recoveredValue31));
            com.spire.presentation.packages.sprbcn recoveredValue33 = recoveredValue32;
            com.spire.presentation.packages.sprddm recoveredValue34 = ((com.spire.presentation.packages.sprbcn)(recoveredValue32)).spr_u2518__u203B_();
            com.spire.presentation.packages.sprddm recoveredValue35 = recoveredValue34;
            com.spire.presentation.packages.sprndm[] recoveredValue91;
            tryExitrecoveredValue36: {
      tryExitrecoveredValue37: {
      try {
               com.spire.presentation.packages.sprndm[] recoveredValue38 = ((com.spire.presentation.packages.sprbcn)(recoveredValue33)).spr_u233B__u2021_();
               com.spire.presentation.packages.sprndm[] recoveredValue39 = recoveredValue38;
               com.spire.presentation.packages.spryp recoveredValue40 = ((com.spire.presentation.packages.sprcej)(this)).spr_u2019_;
               if (recoveredValue40 == null) {
                  com.spire.presentation.packages.sprco recoveredValue41 = ((com.spire.presentation.packages.sprnan)(recoveredValue22)).spr_u2553__u2502_();
                  java.security.PublicKey recoveredValue42 = ((com.spire.presentation.packages.sprcej)(this)).spr_uFE3B_;
                  this.spr_u2026__u233E_((com.spire.presentation.packages.sprco)(recoveredValue41), (com.spire.presentation.packages.sprbcn)(recoveredValue33), (java.security.PublicKey)(recoveredValue42));
                  recoveredValue91 = (com.spire.presentation.packages.sprndm[])(recoveredValue39);
                  break tryExitrecoveredValue36;
               } else {
                  if (!(recoveredValue39 != null)) {
                     java.io.IOException recoveredValue47 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprqxn.spr_u2156__u201C_((java.lang.String)(("M'W/_'O)IfH6^%R R#_fY3OfU)\u001b%^4O/]%Z2^5\u001b/UfH2T4^"))))));
                     throw recoveredValue47;
                  }
                  com.spire.presentation.packages.sprrr recoveredValue48 = ((com.spire.presentation.packages.sprcej)(this)).spr_u201D_;
                  java.lang.String recoveredValue49 = "7\u0001Z\u001fV";
                  java.lang.String recoveredValue50 = com.spire.presentation.packages.sprvsl.spr_u2156__u201C_((java.lang.String)(recoveredValue49));
                  java.security.cert.CertificateFactory recoveredValue51 = ((com.spire.presentation.packages.sprrr)(recoveredValue48)).spr_u2587_((java.lang.String)(recoveredValue50));
                  java.security.cert.CertificateFactory recoveredValue52 = recoveredValue51;
                  int recoveredValue53 = recoveredValue39.length;
                  java.security.cert.X509Certificate[] recoveredValue54 = new java.security.cert.X509Certificate[recoveredValue53];
                  java.security.cert.X509Certificate[] recoveredValue55 = recoveredValue54;
                  int recoveredValue56 = 0;
                  int recoveredValue57 = (int)(recoveredValue56);
                  int recoveredValue58 = (int)(0);
                  looprecoveredValue59: while (true) {
                     int recoveredValue60 = recoveredValue55.length;
                     if (recoveredValue58 == recoveredValue60) {
                        com.spire.presentation.packages.spryp recoveredValue61 = ((com.spire.presentation.packages.sprcej)(this)).spr_u2019_;
                        boolean recoveredValue62 = ((com.spire.presentation.packages.spryp)(recoveredValue61)).spr_u322F__u20E0__uFEFF__u2014_((java.security.cert.X509Certificate[])(recoveredValue55));
                        if ((recoveredValue62 ? 1 : 0) == 0) {
                           java.io.IOException recoveredValue66 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprqxn.spr_u2156__u201C_((java.lang.String)(("%^4O/]/X'O#\u001b%S'R(\u001b/UfP#BfH2T4^fH/\\(Z2N4^fU)OfM'W/_"))))));
                           throw recoveredValue66;
                        } else {
                           com.spire.presentation.packages.sprco recoveredValue67 = ((com.spire.presentation.packages.sprnan)(recoveredValue22)).spr_u2553__u2502_();
                           java.security.cert.X509Certificate recoveredValue68 = recoveredValue55[0];
                           java.security.PublicKey recoveredValue69 = ((java.security.cert.X509Certificate)(recoveredValue68)).getPublicKey();
                           this.spr_u2026__u233E_((com.spire.presentation.packages.sprco)(recoveredValue67), (com.spire.presentation.packages.sprbcn)(recoveredValue33), (java.security.PublicKey)(recoveredValue69));
                           
                           break tryExitrecoveredValue37;
                        }
                     } else {
                        java.io.ByteArrayInputStream recoveredValue74 = new java.io.ByteArrayInputStream((byte[])((((com.spire.presentation.packages.sprndm)((recoveredValue39[recoveredValue57]))).spr_u2018_())));
                        java.security.cert.Certificate recoveredValue75 = ((java.security.cert.CertificateFactory)(recoveredValue52)).generateCertificate((java.io.InputStream)(recoveredValue74));
                        java.security.cert.X509Certificate recoveredValue76 = (java.security.cert.X509Certificate)((java.lang.Object)(recoveredValue75));
                        int recoveredValue77 = recoveredValue57 + (1);
                        ((java.lang.Object[])(recoveredValue55))[recoveredValue57] = recoveredValue76;
                        int recoveredValue78 = (int)(recoveredValue77);
                        int recoveredValue79 = (int)(recoveredValue77);
                        recoveredValue57 = recoveredValue78;
                        recoveredValue58 = recoveredValue79;
                        continue looprecoveredValue59;
                     }
                  }
               }
            } catch (java.security.GeneralSecurityException recoveredValue80) {
               java.io.IOException recoveredValue90 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprvsl.spr_u2156__u201C_((java.lang.String)(("\n]\u001d@\u001d\u000f\u0019J\u001dF\tV\u0006A\b\u000f\u001cF\bA\u000e[\u001a]\n\u0015O"))))))))).append((java.lang.String)((((java.security.GeneralSecurityException)(recoveredValue80)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue80));
               throw recoveredValue90;
            }
            }
            com.spire.presentation.packages.sprco recoveredValue92 = ((com.spire.presentation.packages.sprnan)(recoveredValue22)).spr_u2553__u2502_();
            com.spire.presentation.packages.sprco recoveredValue93 = recoveredValue92;
            boolean recoveredValue94 = ((java.lang.Object)(recoveredValue92) instanceof com.spire.presentation.packages.sprzcn);
            com.spire.presentation.packages.spraym recoveredValue111;
            joinrecoveredValue95: {
      if ((recoveredValue94 ? 1 : 0) == 0) {
               com.spire.presentation.packages.spraym recoveredValue96 = com.spire.presentation.packages.spraym.spr_u2531__u201C_((java.lang.Object)(recoveredValue93));
               com.spire.presentation.packages.spraym recoveredValue97 = recoveredValue96;
               recoveredValue111 = (com.spire.presentation.packages.spraym)(recoveredValue97);
               break joinrecoveredValue95;
            } else {
               com.spire.presentation.packages.sprzcn recoveredValue99 = (com.spire.presentation.packages.sprzcn)((java.lang.Object)(recoveredValue93));
               com.spire.presentation.packages.sprzcn recoveredValue100 = recoveredValue99;
               com.spire.presentation.packages.sprddm recoveredValue101 = ((com.spire.presentation.packages.sprzcn)(recoveredValue99)).spr_u2594__u21C7_();
               com.spire.presentation.packages.sprddm recoveredValue102 = recoveredValue101;
               java.lang.String recoveredValue103 = "|;`=j0j!l=v?{&`!";
               java.lang.String recoveredValue104 = com.spire.presentation.packages.sprvsl.spr_u2156__u201C_((java.lang.String)(recoveredValue103));
               com.spire.presentation.packages.sproug recoveredValue105 = ((com.spire.presentation.packages.sprzcn)(recoveredValue100)).spr_u2586__u222B_();
               byte[] recoveredValue106 = ((com.spire.presentation.packages.sproug)(recoveredValue105)).spr_u222D__u21C6_();
               byte[] recoveredValue107 = this.spr_u215C__u233C_((java.lang.String)(recoveredValue104), (com.spire.presentation.packages.sprddm)(recoveredValue102), (char[])(arg1), (byte[])(recoveredValue106));
               com.spire.presentation.packages.spraym recoveredValue108 = com.spire.presentation.packages.spraym.spr_u2531__u201C_((java.lang.Object)(recoveredValue107));
               com.spire.presentation.packages.spraym recoveredValue109 = recoveredValue108;
               recoveredValue111 = (com.spire.presentation.packages.spraym)(recoveredValue109);
               break joinrecoveredValue95;
            }
            }
            tryExitrecoveredValue112: {
      try {
               com.spire.presentation.packages.sprjfn recoveredValue113 = ((com.spire.presentation.packages.spraym)(recoveredValue111)).spr_u322B__u20E1__u2501_();
               java.util.Date recoveredValue114 = ((com.spire.presentation.packages.sprjfn)(recoveredValue113)).spr_u2557__u2031_();
               ((com.spire.presentation.packages.sprcej)(this)).spr_u00AE_ = recoveredValue114;
               com.spire.presentation.packages.sprjfn recoveredValue115 = ((com.spire.presentation.packages.spraym)(recoveredValue111)).spr_u201D__u2503_();
               java.util.Date recoveredValue116 = ((com.spire.presentation.packages.sprjfn)(recoveredValue115)).spr_u2557__u2031_();
               ((com.spire.presentation.packages.sprcej)(this)).spr_u00A9_ = recoveredValue116;
               
               break tryExitrecoveredValue112;
            } catch (java.text.ParseException recoveredValue118) {
               java.io.IOException recoveredValue122 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprqxn.spr_u2156__u201C_((java.lang.String)(("\u0004x\u0000p\u0015\u001b\r^?h2T4^fN(Z$W#\u001b2TfK'I5^fH2T4^f_'O'\u001b/U T4V'O/T(\u0015"))))));
               throw recoveredValue122;
            }
            }
            com.spire.presentation.packages.sprddm recoveredValue123 = ((com.spire.presentation.packages.spraym)(recoveredValue111)).spr_u2527__u2502_();
            boolean recoveredValue124 = ((com.spire.presentation.packages.sprddm)(recoveredValue123)).equals((java.lang.Object)(recoveredValue35));
            if (!((recoveredValue124 ? 1 : 0) != 0)) {
               java.io.IOException recoveredValue128 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprvsl.spr_u2156__u201C_((java.lang.String)(("m,i$|Od\nV<[\u0000]\n\u000f\u001c[\u0000]\nk\u000e[\u000e\u000f\u0006A\u001bJ\b]\u0006[\u0016\u000f\u000eC\b@\u001dF\u001bG\u0002\u000f\u000b@\n\\OA\u0000[OB\u000e[\fGO\\\u001b@\u001dJOF\u0001[\nH\u001dF\u001bVON\u0003H\u0000]\u0006[\u0007BA"))))));
               throw recoveredValue128;
            }
            com.spire.presentation.packages.sprbdn recoveredValue129 = ((com.spire.presentation.packages.spraym)(recoveredValue111)).spr_u3028__u2502_();
            java.util.Iterator recoveredValue130 = ((com.spire.presentation.packages.sprbdn)(recoveredValue129)).iterator();
            java.util.Iterator recoveredValue131 = recoveredValue130;
            java.util.Iterator recoveredValue132 = (java.util.Iterator)(recoveredValue130);
            looprecoveredValue133: while (true) {
               boolean recoveredValue134 = ((java.util.Iterator)(recoveredValue132)).hasNext();
               if ((recoveredValue134 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.lang.Object recoveredValue135 = ((java.util.Iterator)(recoveredValue131)).next();
                  com.spire.presentation.packages.sprean recoveredValue136 = com.spire.presentation.packages.sprean.spr_u2531__u201C_((java.lang.Object)(recoveredValue135));
                  com.spire.presentation.packages.sprean recoveredValue137 = recoveredValue136;
                  java.util.Map recoveredValue138 = ((com.spire.presentation.packages.sprcej)(this)).spr_u2026_;
                  java.lang.String recoveredValue139 = ((com.spire.presentation.packages.sprean)(recoveredValue137)).spr_u2503__u21AE_();
                  java.lang.Object recoveredValue140 = ((java.util.Map)(recoveredValue138)).put((java.lang.Object)(recoveredValue139), (java.lang.Object)(recoveredValue137));
                  java.util.Iterator recoveredValue141 = (java.util.Iterator)(recoveredValue131);
                  recoveredValue132 = recoveredValue141;
                  continue looprecoveredValue133;
               }
            }
      
            }
            com.spire.presentation.packages.sprco recoveredValue142 = ((com.spire.presentation.packages.sprnan)(recoveredValue22)).spr_u2553__u2502_();
            com.spire.presentation.packages.sprco recoveredValue143 = recoveredValue142;
            boolean recoveredValue144 = ((java.lang.Object)(recoveredValue142) instanceof com.spire.presentation.packages.sprzcn);
            com.spire.presentation.packages.spraym recoveredValue161;
            joinrecoveredValue145: {
      if ((recoveredValue144 ? 1 : 0) == 0) {
               com.spire.presentation.packages.spraym recoveredValue146 = com.spire.presentation.packages.spraym.spr_u2531__u201C_((java.lang.Object)(recoveredValue143));
               com.spire.presentation.packages.spraym recoveredValue147 = recoveredValue146;
               recoveredValue161 = (com.spire.presentation.packages.spraym)(recoveredValue147);
               break joinrecoveredValue145;
            } else {
               com.spire.presentation.packages.sprzcn recoveredValue149 = (com.spire.presentation.packages.sprzcn)((java.lang.Object)(recoveredValue143));
               com.spire.presentation.packages.sprzcn recoveredValue150 = recoveredValue149;
               com.spire.presentation.packages.sprddm recoveredValue151 = ((com.spire.presentation.packages.sprzcn)(recoveredValue149)).spr_u2594__u21C7_();
               com.spire.presentation.packages.sprddm recoveredValue152 = recoveredValue151;
               java.lang.String recoveredValue153 = "|;`=j0j!l=v?{&`!";
               java.lang.String recoveredValue154 = com.spire.presentation.packages.sprvsl.spr_u2156__u201C_((java.lang.String)(recoveredValue153));
               com.spire.presentation.packages.sproug recoveredValue155 = ((com.spire.presentation.packages.sprzcn)(recoveredValue150)).spr_u2586__u222B_();
               byte[] recoveredValue156 = ((com.spire.presentation.packages.sproug)(recoveredValue155)).spr_u222D__u21C6_();
               byte[] recoveredValue157 = this.spr_u215C__u233C_((java.lang.String)(recoveredValue154), (com.spire.presentation.packages.sprddm)(recoveredValue152), (char[])(arg1), (byte[])(recoveredValue156));
               com.spire.presentation.packages.spraym recoveredValue158 = com.spire.presentation.packages.spraym.spr_u2531__u201C_((java.lang.Object)(recoveredValue157));
               com.spire.presentation.packages.spraym recoveredValue159 = recoveredValue158;
               recoveredValue161 = (com.spire.presentation.packages.spraym)(recoveredValue159);
               break joinrecoveredValue145;
            }
            }
            tryExitrecoveredValue162: {
      try {
               com.spire.presentation.packages.sprjfn recoveredValue163 = ((com.spire.presentation.packages.spraym)(recoveredValue161)).spr_u322B__u20E1__u2501_();
               java.util.Date recoveredValue164 = ((com.spire.presentation.packages.sprjfn)(recoveredValue163)).spr_u2557__u2031_();
               ((com.spire.presentation.packages.sprcej)(this)).spr_u00AE_ = recoveredValue164;
               com.spire.presentation.packages.sprjfn recoveredValue165 = ((com.spire.presentation.packages.spraym)(recoveredValue161)).spr_u201D__u2503_();
               java.util.Date recoveredValue166 = ((com.spire.presentation.packages.sprjfn)(recoveredValue165)).spr_u2557__u2031_();
               ((com.spire.presentation.packages.sprcej)(this)).spr_u00A9_ = recoveredValue166;
               
               break tryExitrecoveredValue162;
            } catch (java.text.ParseException recoveredValue168) {
               java.io.IOException recoveredValue172 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprqxn.spr_u2156__u201C_((java.lang.String)(("\u0004x\u0000p\u0015\u001b\r^?h2T4^fN(Z$W#\u001b2TfK'I5^fH2T4^f_'O'\u001b/U T4V'O/T(\u0015"))))));
               throw recoveredValue172;
            }
            }
            com.spire.presentation.packages.sprddm recoveredValue173 = ((com.spire.presentation.packages.spraym)(recoveredValue161)).spr_u2527__u2502_();
            boolean recoveredValue174 = ((com.spire.presentation.packages.sprddm)(recoveredValue173)).equals((java.lang.Object)(recoveredValue35));
            if (!((recoveredValue174 ? 1 : 0) != 0)) {
               java.io.IOException recoveredValue178 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprvsl.spr_u2156__u201C_((java.lang.String)(("m,i$|Od\nV<[\u0000]\n\u000f\u001c[\u0000]\nk\u000e[\u000e\u000f\u0006A\u001bJ\b]\u0006[\u0016\u000f\u000eC\b@\u001dF\u001bG\u0002\u000f\u000b@\n\\OA\u0000[OB\u000e[\fGO\\\u001b@\u001dJOF\u0001[\nH\u001dF\u001bVON\u0003H\u0000]\u0006[\u0007BA"))))));
               throw recoveredValue178;
            }
            com.spire.presentation.packages.sprbdn recoveredValue179 = ((com.spire.presentation.packages.spraym)(recoveredValue161)).spr_u3028__u2502_();
            java.util.Iterator recoveredValue180 = ((com.spire.presentation.packages.sprbdn)(recoveredValue179)).iterator();
            java.util.Iterator recoveredValue181 = recoveredValue180;
            java.util.Iterator recoveredValue182 = (java.util.Iterator)(recoveredValue180);
            looprecoveredValue183: while (true) {
               boolean recoveredValue184 = ((java.util.Iterator)(recoveredValue182)).hasNext();
               if ((recoveredValue184 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.lang.Object recoveredValue185 = ((java.util.Iterator)(recoveredValue181)).next();
                  com.spire.presentation.packages.sprean recoveredValue186 = com.spire.presentation.packages.sprean.spr_u2531__u201C_((java.lang.Object)(recoveredValue185));
                  com.spire.presentation.packages.sprean recoveredValue187 = recoveredValue186;
                  java.util.Map recoveredValue188 = ((com.spire.presentation.packages.sprcej)(this)).spr_u2026_;
                  java.lang.String recoveredValue189 = ((com.spire.presentation.packages.sprean)(recoveredValue187)).spr_u2503__u21AE_();
                  java.lang.Object recoveredValue190 = ((java.util.Map)(recoveredValue188)).put((java.lang.Object)(recoveredValue189), (java.lang.Object)(recoveredValue187));
                  java.util.Iterator recoveredValue191 = (java.util.Iterator)(recoveredValue181);
                  recoveredValue182 = recoveredValue191;
                  continue looprecoveredValue183;
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprqqe recoveredValue192 = ((com.spire.presentation.packages.sprsym)(recoveredValue24)).spr_u253F__u2502_();
         com.spire.presentation.packages.spruzm recoveredValue193 = com.spire.presentation.packages.spruzm.spr_u2531__u201C_((java.lang.Object)(recoveredValue192));
         com.spire.presentation.packages.spruzm recoveredValue194 = recoveredValue193;
         com.spire.presentation.packages.sprddm recoveredValue195 = ((com.spire.presentation.packages.spruzm)(recoveredValue194)).spr_u2500__u21A0_();
         ((com.spire.presentation.packages.sprcej)(this)).spr_u2021_ = recoveredValue195;
         com.spire.presentation.packages.sprwpm recoveredValue196 = ((com.spire.presentation.packages.spruzm)(recoveredValue193)).spr_u2021__u2503_();
         ((com.spire.presentation.packages.sprcej)(this)).spr_u00A7_ = recoveredValue196;
         com.spire.presentation.packages.sprddm recoveredValue197 = ((com.spire.presentation.packages.sprcej)(this)).spr_u2021_;
         com.spire.presentation.packages.sprddm recoveredValue198 = recoveredValue197;
         tryExitrecoveredValue199: {
   try {
            com.spire.presentation.packages.sprco recoveredValue200 = ((com.spire.presentation.packages.sprnan)(recoveredValue22)).spr_u2553__u2502_();
            com.spire.presentation.packages.sprxgf recoveredValue201 = ((com.spire.presentation.packages.sprco)(recoveredValue200)).spr_u201C_();
            byte[] recoveredValue202 = ((com.spire.presentation.packages.sprxgf)(recoveredValue201)).spr_u2018_();
            this.spr_u224B__u233E_((byte[])(recoveredValue202), (com.spire.presentation.packages.spruzm)(recoveredValue194), (char[])(arg1));
            
            break tryExitrecoveredValue199;
         } catch (java.security.NoSuchProviderException recoveredValue204) {
            java.io.IOException recoveredValue207 = new java.io.IOException((java.lang.String)((((java.security.NoSuchProviderException)(recoveredValue204)).getMessage())));
            throw recoveredValue207;
         }
         }
         com.spire.presentation.packages.sprco recoveredValue208 = ((com.spire.presentation.packages.sprnan)(recoveredValue22)).spr_u2553__u2502_();
         com.spire.presentation.packages.sprco recoveredValue209 = recoveredValue208;
         boolean recoveredValue210 = ((java.lang.Object)(recoveredValue208) instanceof com.spire.presentation.packages.sprzcn);
         com.spire.presentation.packages.spraym recoveredValue227;
         joinrecoveredValue211: {
   if ((recoveredValue210 ? 1 : 0) == 0) {
            com.spire.presentation.packages.spraym recoveredValue212 = com.spire.presentation.packages.spraym.spr_u2531__u201C_((java.lang.Object)(recoveredValue209));
            com.spire.presentation.packages.spraym recoveredValue213 = recoveredValue212;
            recoveredValue227 = (com.spire.presentation.packages.spraym)(recoveredValue213);
            break joinrecoveredValue211;
         } else {
            com.spire.presentation.packages.sprzcn recoveredValue215 = (com.spire.presentation.packages.sprzcn)((java.lang.Object)(recoveredValue209));
            com.spire.presentation.packages.sprzcn recoveredValue216 = recoveredValue215;
            com.spire.presentation.packages.sprddm recoveredValue217 = ((com.spire.presentation.packages.sprzcn)(recoveredValue215)).spr_u2594__u21C7_();
            com.spire.presentation.packages.sprddm recoveredValue218 = recoveredValue217;
            java.lang.String recoveredValue219 = "|;`=j0j!l=v?{&`!";
            java.lang.String recoveredValue220 = com.spire.presentation.packages.sprvsl.spr_u2156__u201C_((java.lang.String)(recoveredValue219));
            com.spire.presentation.packages.sproug recoveredValue221 = ((com.spire.presentation.packages.sprzcn)(recoveredValue216)).spr_u2586__u222B_();
            byte[] recoveredValue222 = ((com.spire.presentation.packages.sproug)(recoveredValue221)).spr_u222D__u21C6_();
            byte[] recoveredValue223 = this.spr_u215C__u233C_((java.lang.String)(recoveredValue220), (com.spire.presentation.packages.sprddm)(recoveredValue218), (char[])(arg1), (byte[])(recoveredValue222));
            com.spire.presentation.packages.spraym recoveredValue224 = com.spire.presentation.packages.spraym.spr_u2531__u201C_((java.lang.Object)(recoveredValue223));
            com.spire.presentation.packages.spraym recoveredValue225 = recoveredValue224;
            recoveredValue227 = (com.spire.presentation.packages.spraym)(recoveredValue225);
            break joinrecoveredValue211;
         }
         }
         tryExitrecoveredValue228: {
   try {
            com.spire.presentation.packages.sprjfn recoveredValue229 = ((com.spire.presentation.packages.spraym)(recoveredValue227)).spr_u322B__u20E1__u2501_();
            java.util.Date recoveredValue230 = ((com.spire.presentation.packages.sprjfn)(recoveredValue229)).spr_u2557__u2031_();
            ((com.spire.presentation.packages.sprcej)(this)).spr_u00AE_ = recoveredValue230;
            com.spire.presentation.packages.sprjfn recoveredValue231 = ((com.spire.presentation.packages.spraym)(recoveredValue227)).spr_u201D__u2503_();
            java.util.Date recoveredValue232 = ((com.spire.presentation.packages.sprjfn)(recoveredValue231)).spr_u2557__u2031_();
            ((com.spire.presentation.packages.sprcej)(this)).spr_u00A9_ = recoveredValue232;
            
            break tryExitrecoveredValue228;
         } catch (java.text.ParseException recoveredValue234) {
            java.io.IOException recoveredValue238 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprqxn.spr_u2156__u201C_((java.lang.String)(("\u0004x\u0000p\u0015\u001b\r^?h2T4^fN(Z$W#\u001b2TfK'I5^fH2T4^f_'O'\u001b/U T4V'O/T(\u0015"))))));
            throw recoveredValue238;
         }
         }
         com.spire.presentation.packages.sprddm recoveredValue239 = ((com.spire.presentation.packages.spraym)(recoveredValue227)).spr_u2527__u2502_();
         boolean recoveredValue240 = ((com.spire.presentation.packages.sprddm)(recoveredValue239)).equals((java.lang.Object)(recoveredValue198));
         if (!((recoveredValue240 ? 1 : 0) != 0)) {
            java.io.IOException recoveredValue244 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprvsl.spr_u2156__u201C_((java.lang.String)(("m,i$|Od\nV<[\u0000]\n\u000f\u001c[\u0000]\nk\u000e[\u000e\u000f\u0006A\u001bJ\b]\u0006[\u0016\u000f\u000eC\b@\u001dF\u001bG\u0002\u000f\u000b@\n\\OA\u0000[OB\u000e[\fGO\\\u001b@\u001dJOF\u0001[\nH\u001dF\u001bVON\u0003H\u0000]\u0006[\u0007BA"))))));
            throw recoveredValue244;
         }
         com.spire.presentation.packages.sprbdn recoveredValue245 = ((com.spire.presentation.packages.spraym)(recoveredValue227)).spr_u3028__u2502_();
         java.util.Iterator recoveredValue246 = ((com.spire.presentation.packages.sprbdn)(recoveredValue245)).iterator();
         java.util.Iterator recoveredValue247 = recoveredValue246;
         java.util.Iterator recoveredValue248 = (java.util.Iterator)(recoveredValue246);
         looprecoveredValue249: while (true) {
            boolean recoveredValue250 = ((java.util.Iterator)(recoveredValue248)).hasNext();
            if ((recoveredValue250 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue251 = ((java.util.Iterator)(recoveredValue247)).next();
               com.spire.presentation.packages.sprean recoveredValue252 = com.spire.presentation.packages.sprean.spr_u2531__u201C_((java.lang.Object)(recoveredValue251));
               com.spire.presentation.packages.sprean recoveredValue253 = recoveredValue252;
               java.util.Map recoveredValue254 = ((com.spire.presentation.packages.sprcej)(this)).spr_u2026_;
               java.lang.String recoveredValue255 = ((com.spire.presentation.packages.sprean)(recoveredValue253)).spr_u2503__u21AE_();
               java.lang.Object recoveredValue256 = ((java.util.Map)(recoveredValue254)).put((java.lang.Object)(recoveredValue255), (java.lang.Object)(recoveredValue253));
               java.util.Iterator recoveredValue257 = (java.util.Iterator)(recoveredValue247);
               recoveredValue248 = recoveredValue257;
               continue looprecoveredValue249;
            }
         }
      }
   }

   @Override
   public boolean engineIsCertificateEntry(String s) {
      sprean sprean;
      return (sprean = this.spr_u2026_.get(s)) != null ? sprean.spr_u2583_/* $VF was: spr▃ */().equals(spr_u2020_) : false;
   }

   @Override
   public void engineSetKeyEntry(String s, byte[] abyte, Certificate[] acertificate) throws KeyStoreException {
      Date date;
      Date date1 = date = new Date();
      sprean sprean;
      if ((sprean = this.spr_u2026_.get(s)) != null) {
         date = this.spr_u201C__u233E_/* $VF was: spr“⌾ */(sprean, date);
      }

      sprcej sprcej;
      if (acertificate != null) {
         sprllm sprllm;
         try {
            sprllm = com.spire.presentation.packages.sprllm.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte);
         } catch (Exception exception1) {
            throw new sprihj(
               sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "-l)d<\u000f$J\u0016|\u001b@\u001dJO_\u001dF\u0019N\u001bJOD\nVOJ\u0001L\u0000K\u0006A\b\u000f\u0002Z\u001c[OM\n\u000f\u000eAOj\u0001L\u001dV\u001f[\nK?]\u0006Y\u000e[\nd\nV&A\t@A"
               ),
               exception1
            );
         }

         sprcej = this;

         try {
            sprcej.spr_u2046_.remove(s);
            this.spr_u2026_.put(s, new sprean(spr_u2022_, s, date, date1, this.spr_u3020__u233E_/* $VF was: spr〠⌾ */(sprllm, acertificate).spr_u2018_/* $VF was: spr‘ */(), null));
         } catch (Exception exception) {
            throw new sprihj(
               new StringBuilder()
                  .insert(0, sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004x\u0000p\u0015\u001b\r^?h2T4^f^>X#K2R)UfH2T4R(\\fK4T2^%O#_fK4R0Z2^fP#B|\u001b"))
                  .append(exception.toString())
                  .toString(),
               exception
            );
         }

         sprcej = this;
      } else {
         try {
            this.spr_u2026_.put(s, new sprean(spr_u203B_, s, date, date1, abyte, null));
         } catch (Exception exception2) {
            throw new sprihj(
               new StringBuilder()
                  .insert(
                     0,
                     sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "m,i$|Od\nV<[\u0000]\n\u000f\nW\fJ\u001f[\u0006@\u0001\u000f\u001c[\u0000]\u0006A\b\u000f\u001f]\u0000[\nL\u001bJ\u000b\u000f\u001f]\u0006Y\u000e[\n\u000f\u0004J\u0016\u0015O"
                     )
                  )
                  .append(exception2.toString())
                  .toString(),
               exception2
            );
         }

         sprcej = this;
      }

      sprcej.spr_u00A9_ = date1;
   }

   @Override
   public void engineSetKeyEntry(String s, Key key, char[] achar, Certificate[] acertificate) throws KeyStoreException {
      Date date;
      Date date1 = date = new Date();
      sprean sprean;
      if ((sprean = this.spr_u2026_.get(s)) != null) {
         date = this.spr_u201C__u233E_/* $VF was: spr“⌾ */(sprean, date);
      }

      this.spr_u2046_.remove(s);
      sprcej sprcej;
      if (key instanceof PrivateKey) {
         if (acertificate == null) {
            throw new KeyStoreException(
               sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "m,i$|Od\nV<[\u0000]\n\u000f\u001dJ\u001eZ\u0006]\n\\ONOL\n]\u001bF\tF\fN\u001bJOL\u0007N\u0006AOI\u0000]O_\u001dF\u0019N\u001bJOD\nVO\\\u001b@\u001dN\bJA"
               )
            );
         }

         try {
            byte[] abyte = key.getEncoded();
            sprwpm sprwpmxx;
            sprwpm sprwpmx = sprwpmxx = this.spr_u2553__u233C_/* $VF was: spr╓⌼ */(sprdl.spr_u244A__uFEFF__u2014_, 32);
            String s3 = sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016i\u000fm\u0007o\u0003d\r~\u001fd\u0003u\u0005i\u001fk\u0012r\tu");
            char[] achar2;
            if (achar != null) {
               achar2 = achar;
            } else {
               achar2 = new char[0];
               boolean flag1 = true;
            }

            byte[] abyte1 = this.spr_u2243__u233E_/* $VF was: spr≃⌾ */(sprwpmx, s3, achar2, 32);
            sprllm sprllm;
            if (this.spr_u203C_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u2328_)) {
               sprcej = this;
               Cipher cipher1 = this.spr_u3180__u233C_/* $VF was: sprㆀ⌼ */(sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */(".j<\u0000,l\"\u0000!@?N\u000bK\u0006A\b"), abyte1);
               byte[] abyte2 = cipher1.doFinal(abyte);
               AlgorithmParameters algorithmparameters = cipher1.getParameters();
               spritm spritmxx = new spritm(sprwpmxx, new sprbqm(sprwr.spr_u2328_, sprtnk.spr_u2531__u201C_/* $VF was: spr┱“ */(algorithmparameters.getEncoded())));
               sprllm = new sprllm(new sprddm(sprdl.spr_u00B6_, spritmxx), abyte2);
            } else {
               sprcej = this;
               byte[] abyte5 = this.spr_u3180__u233C_/* $VF was: sprㆀ⌼ */(sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007~\u0015p\u0011k"), abyte1).doFinal(abyte);
               spritm spritm = new spritm(sprwpmxx, new sprbqm(sprwr.spr_u224B_));
               sprllm = new sprllm(new sprddm(sprdl.spr_u00B6_, spritm), abyte5);
            }

            sprkbn sprkbn = sprcej.spr_u3020__u233E_/* $VF was: spr〠⌾ */(sprllm, acertificate);
            this.spr_u2026_.put(s, new sprean(spr_u201C_, s, date, date1, sprkbn.spr_u2018_/* $VF was: spr‘ */(), null));
         } catch (Exception exception) {
            throw new sprihj(
               new StringBuilder()
                  .insert(
                     0,
                     sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "m,i$|Od\nV<[\u0000]\n\u000f\nW\fJ\u001f[\u0006@\u0001\u000f\u001c[\u0000]\u0006A\b\u000f\u001f]\u0006Y\u000e[\n\u000f\u0004J\u0016\u0015O"
                     )
                  )
                  .append(exception.toString())
                  .toString(),
               exception
            );
         }

         sprcej = this;
      } else {
         if (!(key instanceof SecretKey)) {
            throw new KeyStoreException(sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u0005}\rhfp#B\u0015O)I#\u001b3U'Y*^fO)\u001b4^%T!U/A#\u001b-^?\u0015"));
         }

         if (acertificate != null) {
            throw new KeyStoreException(
               sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0004x\u0000p\u0015\u001b\r^?h2T4^fX'U(T2\u001b5O)I#\u001b%^4O/]/X'O#\u001b%S'R(\u001b1R2SfH#X4^2\u001b-^?\u0015"
               )
            );
         }

         try {
            byte[] abyte3 = key.getEncoded();
            sprwpm sprwpmx;
            sprwpm sprwpmx__local831_20 = sprwpmx = this.spr_u2553__u233C_/* $VF was: spr╓⌼ */(sprdl.spr_u244A__uFEFF__u2014_, 32);
            String s2 = sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("<j,}*{0d*v0j!l=v?{&`!");
            char[] achar1;
            if (achar != null) {
               achar1 = achar;
            } else {
               achar1 = new char[0];
               boolean flag = true;
            }

            byte[] abyte4 = this.spr_u2243__u233E_/* $VF was: spr≃⌾ */(sprwpmx__local831_20, s2, achar1, 32);
            String s1;
            sprafn sprafn;
            if ((s1 = sprkoe.spr_u2543__u201D_/* $VF was: spr╃” */(key.getAlgorithm())).indexOf(sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0003h")) > -1) {
               sprafn = new sprafn(sprwr.spr_u2018_, abyte3);
               sprcej = this;
            } else {
               sprlem sprlem;
               if ((sprlem = spr_u2031_.get(s1)) != null) {
                  sprafn = new sprafn(sprlem, abyte3);
                  sprcej = this;
               } else {
                  if ((sprlem = spr_u2031_.get(new StringBuilder().insert(0, s1).append(".").append(abyte3.length * 8).toString())) == null) {
                     throw new KeyStoreException(
                        new StringBuilder()
                           .insert(
                              0,
                              sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                                 "m,i$|Od\nV<[\u0000]\n\u000f\fN\u0001A\u0000[O]\nL\u0000H\u0001F\u0015JO\\\nL\u001dJ\u001b\u000f\u0004J\u0016\u000fG"
                              )
                           )
                           .append(s1)
                           .append(sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u001b T4\u001b5O)I'\\#\u0015"))
                           .toString()
                     );
                  }

                  sprafn = new sprafn(sprlem, abyte3);
                  sprcej = this;
               }
            }

            sprkcn sprkcn;
            if (sprcej.spr_u203C_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u2328_)) {
               Cipher cipher = this.spr_u3180__u233C_/* $VF was: sprㆀ⌼ */(sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */(".j<\u0000,l\"\u0000!@?N\u000bK\u0006A\b"), abyte4);
               byte[] abyte6 = cipher.doFinal(sprafn.spr_u2018_/* $VF was: spr‘ */());
               AlgorithmParameters algorithmparameters1 = cipher.getParameters();
               spritm spritmx = new spritm(sprwpmx__local831_20, new sprbqm(sprwr.spr_u2328_, sprtnk.spr_u2531__u201C_/* $VF was: spr┱“ */(algorithmparameters1.getEncoded())));
               sprkcn = new sprkcn(new sprddm(sprdl.spr_u00B6_, spritmx), abyte6);
               sprcej = this;
            } else {
               byte[] abyte7 = this.spr_u3180__u233C_/* $VF was: sprㆀ⌼ */(sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007~\u0015p\u0011k"), abyte4)
                  .doFinal(sprafn.spr_u2018_/* $VF was: spr‘ */());
               spritm spritmxxx = new spritm(sprwpmx__local831_20, new sprbqm(sprwr.spr_u224B_));
               sprkcn = new sprkcn(new sprddm(sprdl.spr_u00B6_, spritmxxx), abyte7);
               sprcej = this;
            }

            sprcej.spr_u2026_.put(s, new sprean(spr_u00B6_, s, date, date1, sprkcn.spr_u2018_/* $VF was: spr‘ */(), null));
         } catch (Exception exception1) {
            throw new sprihj(
               new StringBuilder()
                  .insert(
                     0,
                     sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "m,i$|Od\nV<[\u0000]\n\u000f\nW\fJ\u001f[\u0006@\u0001\u000f\u001c[\u0000]\u0006A\b\u000f\u001f]\u0006Y\u000e[\n\u000f\u0004J\u0016\u0015O"
                     )
                  )
                  .append(exception1.toString())
                  .toString(),
               exception1
            );
         }

         sprcej = this;
      }

      sprcej.spr_u00A9_ = date1;
   }

   @Override
   public boolean engineIsKeyEntry(String s) {
      sprean sprean;
      BigInteger biginteger;
      return (sprean = this.spr_u2026_.get(s)) != null
         ? (biginteger = sprean.spr_u2583_/* $VF was: spr▃ */()).equals(spr_u201C_) || biginteger.equals(spr_u00B6_) || biginteger.equals(spr_u2022_) || biginteger.equals(spr_u203B_)
         : false;
   }

   private sprwpm spr_u25A0__u233C_(sprdfk arg0, int arg1) {
      if (sprow.spr_u2243_.spr_u2327__u222E_(arg0.spr_u250F_())) {
         sprmfk var6;
         byte[] var8 = new byte[(var6 = (sprmfk)arg0).spr_u233E__u21C7_()];
         boolean var9 = true;
         byte[] var7 = var8;
         this.spr_u2508__u233E_().nextBytes(var7);
         sprqom var5 = new sprqom(var7, var6.spr_u2591__u233C_(), var6.spr_u257C_(), var6.spr_u252C__u233E_(), arg1);
         return new sprwpm(sprow.spr_u2243_, var5);
      } else {
         spripk var3;
         byte[] var10000 = new byte[(var3 = (spripk)arg0).spr_u233E__u21C7_()];
         boolean var10002 = true;
         byte[] var4 = var10000;
         this.spr_u2508__u233E_().nextBytes(var4);
         return new sprwpm(sprdl.spr_u244A__uFEFF__u2014_, new spryrm(var4, var3.spr_u25A7__u2030_(), arg1, var3.spr_u258E__u2444_()));
      }
   }

   private Cipher spr_u3180__u233C_(String arg0, byte[] arg1) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, NoSuchProviderException {
      Cipher var10000 = this.spr_u201D_.spr_u2121_(arg0);
      boolean var10005 = true;
      var10000.init(1, new SecretKeySpec(arg1, sprqxn.spr_u2156__u201C_("z\u0003h")));
      return var10000;
   }

   private byte[] spr_u215C__u233C_(String arg0, sprddm arg1, char[] arg2, byte[] arg3) throws IOException {
      if (!arg1.spr_u250F_().spr_u2327__u222E_(sprdl.spr_u00B6_)) {
         throw new IOException(sprqxn.spr_u2156__u201C_("y\u0005}\rhfp#B\u0015O)I#\u001b%Z(U)OfI#X)\\(R<^fK4T2^%O/T(\u001b'W!T4R2S+\u0015"));
      } else {
         spritm var5;
         sprbqm var6 = (var5 = spritm.spr_u2531__u201C_(arg1.spr_u25D1_())).spr_u258F__u21C7_();

         try {
            Cipher var7;
            AlgorithmParameters var8;
            sprcej var10000;
            if (var6.spr_u250F_().spr_u2327__u222E_(sprwr.spr_u2328_)) {
               var10000 = this;
               var7 = this.spr_u201D_.spr_u2121_(sprvsl.spr_u2156__u201C_(".j<\u0000,l\"\u0000!@?N\u000bK\u0006A\b"));
               var8 = this.spr_u201D_.spr_u258F__uFEFF__u2014_(sprqxn.spr_u2156__u201C_("x\u0005v"));
               sprtnk var9 = sprtnk.spr_u2531__u201C_(var6.spr_u25D1_());
               var8.init(var9.spr_u2018_());
            } else {
               if (!var6.spr_u250F_().spr_u2327__u222E_(sprwr.spr_u224B_)) {
                  throw new IOException(sprqxn.spr_u2156__u201C_("\u0004x\u0000p\u0015\u001b\r^?h2T4^fX'U(T2\u001b4^%T!U/A#\u001b6I)O#X2R)Uf^(X4B6O/T(\u001b'W!T4R2S+\u0015"));
               }

               var10000 = this;
               var7 = this.spr_u201D_.spr_u2121_(sprvsl.spr_u2156__u201C_("n*|$x?"));
               var8 = null;
            }

            sprwpm var10001 = var5.spr_u2540__u21C7_();
            char[] var10003;
            if (arg2 != null) {
               var10003 = arg2;
            } else {
               var10003 = new char[0];
               boolean var10005 = true;
            }

            byte[] var13 = var10000.spr_u2243__u233E_(var10001, arg0, var10003, 32);
            boolean var10006 = true;
            var7.init(2, new SecretKeySpec(var13, sprvsl.spr_u2156__u201C_(".j<")), var8);
            byte[] var10 = var7.doFinal(arg3);
            return var10;
         } catch (IOException var11) {
            throw var11;
         } catch (Exception var12) {
            throw new IOException(var12.toString());
         }
      }
   }

   private Date spr_u201C__u233E_(sprean arg0, Date arg1) {
      try {
         arg1 = arg0.spr_u322B__u20E1__u2501_().spr_u2557__u2031_();
         return arg1;
      } catch (ParseException var4) {
         return arg1;
      }
   }

   private Certificate spr_u257E__u233E_(Object arg0) {
      if (this.spr_u201D_ != null) {
         try {
            CertificateFactory var2 = this.spr_u201D_.spr_u2587_(sprqxn.spr_u2156__u201C_("ch\u000ev\u0002"));
            return var2.generateCertificate(new ByteArrayInputStream(sprndm.spr_u2531__u201C_(arg0).spr_u2018_()));
         } catch (Exception var3) {
            return null;
         }
      } else {
         try {
            return CertificateFactory.getInstance(sprvsl.spr_u2156__u201C_("7\u0001Z\u001fV")).generateCertificate(new ByteArrayInputStream(sprndm.spr_u2531__u201C_(arg0).spr_u2018_()));
         } catch (Exception var4) {
            return null;
         }
      }
   }

   private sprwpm spr_u2553__u233C_(sprlem arg0, int arg1) {
      byte[] var10000 = new byte[64];
      boolean var10002 = true;
      byte[] var3 = var10000;
      this.spr_u2508__u233E_().nextBytes(var3);
      if (sprdl.spr_u244A__uFEFF__u2014_.spr_u2327__u222E_(arg0)) {
         return new sprwpm(sprdl.spr_u244A__uFEFF__u2014_, new spryrm(var3, 51200, arg1, new sprddm(sprdl.spr_u2585_, sprpen.spr_u2031_)));
      } else {
         throw new IllegalStateException((new StringBuilder()).insert(0, sprqxn.spr_u2156__u201C_("3U-U)L(\u001b\"^4R0Z2R)UfZ*\\)I/O.V|\u001b")).append(arg0).toString());
      }
   }

   private SecureRandom spr_u2508__u233E_() {
      return sprybl.spr_u21C6__uFEFF__u2014_();
   }

   private sprzcn spr_u00AC__u233E_(sprddm arg0, char[] arg1) throws IOException, NoSuchAlgorithmException {
      Collection var10000 = this.spr_u2026_.values();
      sprean[] var10001 = new sprean[this.spr_u2026_.size()];
      boolean var10003 = true;
      sprean[] var3 = (sprean[])var10000.toArray(var10001);
      sprwpm var4;
      sprwpm var20 = var4 = this.spr_u2021__u233E_(this.spr_u00A7_, 32);
      String var10002 = sprvsl.spr_u2156__u201C_("|;`=j0j!l=v?{&`!");
      char[] var21;
      if (arg1 != null) {
         var21 = arg1;
      } else {
         var21 = new char[0];
         boolean var10005 = true;
      }

      byte[] var5 = this.spr_u2243__u233E_(var20, var10002, var21, 32);
      spraym var6 = new spraym(arg0, this.spr_u00AE_, this.spr_u00A9_, new sprbdn(var3), (String)null);

      try {
         sprzcn var7;
         if (this.spr_u203C_.spr_u2327__u222E_(sprwr.spr_u2328_)) {
            Cipher var19 = this.spr_u3180__u233C_(sprqxn.spr_u2156__u201C_("z\u0003hix\u0005viu)k'_\"R(\\"), var5);
            byte[] var9 = var19.doFinal(var6.spr_u2018_());
            AlgorithmParameters var10 = var19.getParameters();
            spritm var11 = new spritm(var4, new sprbqm(sprwr.spr_u2328_, sprtnk.spr_u2531__u201C_(var10.getEncoded())));
            var7 = new sprzcn(new sprddm(sprdl.spr_u00B6_, var11), var9);
         } else {
            byte[] var17 = this.spr_u3180__u233C_(sprvsl.spr_u2156__u201C_("n*|$x?"), var5).doFinal(var6.spr_u2018_());
            spritm var18 = new spritm(var4, new sprbqm(sprwr.spr_u224B_));
            var7 = new sprzcn(new sprddm(sprdl.spr_u00B6_, var18), var17);
         }

         return var7;
      } catch (NoSuchPaddingException var12) {
         throw new NoSuchAlgorithmException(var12.toString());
      } catch (BadPaddingException var13) {
         throw new IOException(var13.toString());
      } catch (IllegalBlockSizeException var14) {
         throw new IOException(var14.toString());
      } catch (InvalidKeyException var15) {
         throw new IOException(var15.toString());
      } catch (NoSuchProviderException var16) {
         throw new IOException(var16.toString());
      }
   }

   private sprwpm spr_u2021__u233E_(sprwpm arg0, int arg1) {
      if (sprow.spr_u2243_.spr_u2327__u222E_(arg0.spr_u250F_())) {
         sprqom var6;
         byte[] var9 = new byte[(var6 = sprqom.spr_u2531__u201C_(arg0.spr_u25D1_())).spr_u2501__u2031_().length];
         boolean var10 = true;
         byte[] var7 = var9;
         this.spr_u2508__u233E_().nextBytes(var7);
         sprqom var8 = new sprqom(var7, var6.spr_u2591__u233C_(), var6.spr_u257C_(), var6.spr_u252C__u233E_(), BigInteger.valueOf((long)arg1));
         return new sprwpm(sprow.spr_u2243_, var8);
      } else {
         spryrm var3;
         byte[] var10000 = new byte[(var3 = spryrm.spr_u2531__u201C_(arg0.spr_u25D1_())).spr_u2501__u2031_().length];
         boolean var10002 = true;
         byte[] var4 = var10000;
         this.spr_u2508__u233E_().nextBytes(var4);
         spryrm var5 = new spryrm(var4, var3.spr_u25A7__u2030_().intValue(), arg1, var3.spr_u2243__u2022_());
         return new sprwpm(sprdl.spr_u244A__uFEFF__u2014_, var5);
      }
   }

   private sprddm spr_u2153__u233E_(Key arg0, spryck arg1) throws IOException {
      if (arg0 == null) {
         return null;
      } else {
         if (arg0 instanceof sprzg) {
            if (arg1 == spryck.spr_u2018_) {
               return new sprddm(sprbr.spr_u232D_);
            }

            if (arg1 == spryck.spr_u2026_) {
               return new sprddm(sprwr.spr_u2022_);
            }
         }

         if (arg0 instanceof DSAKey) {
            if (arg1 == spryck.spr_u2020_) {
               return new sprddm(sprwr.spr_u250A_);
            }

            if (arg1 == spryck.spr_u203C_) {
               return new sprddm(sprwr.spr_u2507_);
            }
         }

         if (arg0 instanceof RSAKey) {
            if (arg1 == spryck.spr_u201D_) {
               return new sprddm(sprdl.spr_u2339_, sprpen.spr_u2031_);
            }

            if (arg1 == spryck.spr_u2031_) {
               return new sprddm(sprwr.spr_u2504_, sprpen.spr_u2031_);
            }
         }

         throw new IOException(sprqxn.spr_u2156__u201C_("N(P(T1UfH/\\(Z2N4^fZ*\\)I/O.V"));
      }
   }

   private void spr_u2026__u233E_(sprco arg0, sprbcn arg1, PublicKey arg2) throws GeneralSecurityException, IOException {
      Signature var4 = this.spr_u201D_.spr_u2588__uFEFF__u2014_(arg1.spr_u2518__u203B_().spr_u250F_().spr_u2539__u2018_());
      var4.initVerify(arg2);
      var4.update(arg0.spr_u201C_().spr_u2339__u201C_("DER"));
      if (!var4.verify(arg1.spr_u2046_().spr_u222D__u21C6_())) {
         throw new IOException(sprvsl.spr_u2156__u201C_("m,i$|Od\nV<[\u0000]\n\u000f\f@\u001d]\u001a_\u001bJ\u000b\u0015O\\\u0006H\u0001N\u001bZ\u001dJOL\u000eC\fZ\u0003N\u001bF\u0000AOI\u000eF\u0003J\u000b"));
      }
   }

   private byte[] spr_u2243__u233E_(sprwpm arg0, String arg1, char[] arg2, int arg3) throws IOException {
      byte[] var5 = sprkuh.spr_u2042__u2030_(arg2);
      byte[] var6 = sprkuh.spr_u2042__u2030_(arg1.toCharArray());
      int var7 = arg3;
      if (sprow.spr_u2243_.spr_u2327__u222E_(arg0.spr_u250F_())) {
         sprqom var10;
         byte[] var12;
         if ((var10 = sprqom.spr_u2531__u201C_(arg0.spr_u25D1_())).spr_u2513__u21C7_() != null) {
            var12 = var5;
            var7 = var10.spr_u2513__u21C7_().intValue();
         } else {
            if (arg3 == -1) {
               throw new IOException(sprvsl.spr_u2156__u201C_("A\u0000\u000f\u0004J\u0016c\nA\b[\u0007\u000f\t@\u001aA\u000b\u000f\u0006AO|\f]\u0016_\u001b\u007f\u000e]\u000eB\u001c"));
            }

            var12 = var5;
         }

         return sprlxk.spr_u2102__uFE3B_(sproze.spr_u2339__u2021_(var12, var6), var10.spr_u2501__u2031_(), var10.spr_u2591__u233C_().intValue(), var10.spr_u257C_().intValue(), var10.spr_u257C_().intValue(), var7);
      } else if (arg0.spr_u250F_().spr_u2327__u222E_(sprdl.spr_u244A__uFEFF__u2014_)) {
         spryrm var8;
         spryrm var10000;
         if ((var8 = spryrm.spr_u2531__u201C_(arg0.spr_u25D1_())).spr_u2513__u21C7_() != null) {
            var10000 = var8;
            var7 = var8.spr_u2513__u21C7_().intValue();
         } else {
            if (arg3 == -1) {
               throw new IOException(sprqxn.spr_u2156__u201C_("(TfP#B\n^(\\2Sf])N(_fR(\u001b\u0016Y-_ \t\u0016Z4Z+H"));
            }

            var10000 = var8;
         }

         if (var10000.spr_u2243__u2022_().spr_u250F_().spr_u2327__u222E_(sprdl.spr_u2585_)) {
            sprnrk var11 = new sprnrk(new sprocl());
            var11.spr_u2508__u2031_(sproze.spr_u2339__u2021_(var5, var6), var8.spr_u2501__u2031_(), var8.spr_u25A7__u2030_().intValue());
            return ((sprtpk)var11.spr_u2122__u2031_(var7 * 8)).spr_u2447_();
         } else if (var8.spr_u2243__u2022_().spr_u250F_().spr_u2327__u222E_(sprwr.spr_u201C_)) {
            sprnrk var9 = new sprnrk(new sprzfl(512));
            var9.spr_u2508__u2031_(sproze.spr_u2339__u2021_(var5, var6), var8.spr_u2501__u2031_(), var8.spr_u25A7__u2030_().intValue());
            return ((sprtpk)var9.spr_u2122__u2031_(var7 * 8)).spr_u2447_();
         } else {
            throw new IOException((new StringBuilder()).insert(0, sprvsl.spr_u2156__u201C_("-l)d<\u000f$J\u0016|\u001b@\u001dJU\u000f\u001aA\u001dJ\f@\bA\u0006U\nKOb.lO\u007f-d+\u000f?})\u0015O")).append(var8.spr_u2243__u2022_().spr_u250F_()).toString());
         }
      } else {
         throw new IOException(sprqxn.spr_u2156__u201C_("\u0004x\u0000p\u0015\u001b\r^?h2T4^|\u001b3U4^%T!U/A#_fv\u0007xfk\u0004p\u0002\u0015"));
      }
   }


    private static  String spr_u2528__u233E_(sprlem arg0) {
        String string = spr_u2122_.get(arg0);
        if (string != null) {
            return string;
        }
        return arg0.spr_u2539__u2018_();
    }

   private void spr_u224B__u233E_(byte[] arg0, com.spire.presentation.packages.spruzm arg1, char[] arg2) throws java.security.NoSuchAlgorithmException, java.io.IOException, java.security.NoSuchProviderException {
      com.spire.presentation.packages.sprddm recoveredValue0 = ((com.spire.presentation.packages.spruzm)(arg1)).spr_u2500__u21A0_();
      com.spire.presentation.packages.sprwpm recoveredValue1 = ((com.spire.presentation.packages.spruzm)(arg1)).spr_u2021__u2503_();
      byte[] recoveredValue2 = this.spr_u2541__u233C_((byte[])(arg0), (com.spire.presentation.packages.sprddm)(recoveredValue0), (com.spire.presentation.packages.sprwpm)(recoveredValue1), (char[])(arg2));
      byte[] recoveredValue3 = ((com.spire.presentation.packages.spruzm)(arg1)).spr_u2444_();
      boolean recoveredValue4 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue2), (byte[])(recoveredValue3));
      if (!((recoveredValue4 ? 1 : 0) != 0)) {
         java.io.IOException recoveredValue8 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprvsl.spr_u2156__u201C_((java.lang.String)(("m,i$|Od\nV<[\u0000]\n\u000f\f@\u001d]\u001a_\u001bJ\u000b\u0015Ob.lOL\u000eC\fZ\u0003N\u001bF\u0000AOI\u000eF\u0003J\u000b"))))));
         throw recoveredValue8;
      }
      return;
   }

   private boolean spr_u233A__u233E_(com.spire.presentation.packages.sprdfk arg0, com.spire.presentation.packages.sprwpm arg1) {
      com.spire.presentation.packages.sprlem recoveredValue0 = ((com.spire.presentation.packages.sprdfk)(arg0)).spr_u250F_();
      com.spire.presentation.packages.sprlem recoveredValue1 = ((com.spire.presentation.packages.sprwpm)(arg1)).spr_u250F_();
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprlem)(recoveredValue0)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue1));
      if ((recoveredValue2 ? 1 : 0) != 0) {
         com.spire.presentation.packages.sprlem recoveredValue3 = com.spire.presentation.packages.sprow.spr_u2243_;
         com.spire.presentation.packages.sprlem recoveredValue4 = ((com.spire.presentation.packages.sprwpm)(arg1)).spr_u250F_();
         boolean recoveredValue5 = ((com.spire.presentation.packages.sprlem)(recoveredValue3)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue4));
         if ((recoveredValue5 ? 1 : 0) == 0) {
            boolean recoveredValue6 = (arg0 instanceof com.spire.presentation.packages.spripk);
            if ((recoveredValue6 ? 1 : 0) != 0) {
               com.spire.presentation.packages.spripk recoveredValue7 = (com.spire.presentation.packages.spripk)(arg0);
               com.spire.presentation.packages.spripk recoveredValue8 = recoveredValue7;
               com.spire.presentation.packages.sprco recoveredValue9 = ((com.spire.presentation.packages.sprwpm)(arg1)).spr_u25D1_();
               com.spire.presentation.packages.spryrm recoveredValue10 = com.spire.presentation.packages.spryrm.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
               com.spire.presentation.packages.spryrm recoveredValue11 = recoveredValue10;
               int recoveredValue12 = ((com.spire.presentation.packages.spripk)(recoveredValue8)).spr_u233E__u21C7_();
               byte[] recoveredValue13 = ((com.spire.presentation.packages.spryrm)(recoveredValue11)).spr_u2501__u2031_();
               int recoveredValue14 = recoveredValue13.length;
               if (recoveredValue12 != recoveredValue14) {
                  return ((0 & 1) != 0);
               } else {
                  int recoveredValue15 = ((com.spire.presentation.packages.spripk)(recoveredValue8)).spr_u25A7__u2030_();
                  java.math.BigInteger recoveredValue16 = ((com.spire.presentation.packages.spryrm)(recoveredValue11)).spr_u25A7__u2030_();
                  int recoveredValue17 = ((java.math.BigInteger)(recoveredValue16)).intValue();
                  if (recoveredValue15 == recoveredValue17) {
                     return ((1 & 1) != 0);
                  } else {
                     return ((0 & 1) != 0);
                  }
               }
            } else {
               return ((0 & 1) != 0);
            }
         } else {
            boolean recoveredValue18 = (arg0 instanceof com.spire.presentation.packages.sprmfk);
            if ((recoveredValue18 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprmfk recoveredValue19 = (com.spire.presentation.packages.sprmfk)(arg0);
               com.spire.presentation.packages.sprmfk recoveredValue20 = recoveredValue19;
               com.spire.presentation.packages.sprco recoveredValue21 = ((com.spire.presentation.packages.sprwpm)(arg1)).spr_u25D1_();
               com.spire.presentation.packages.sprqom recoveredValue22 = com.spire.presentation.packages.sprqom.spr_u2531__u201C_((java.lang.Object)(recoveredValue21));
               com.spire.presentation.packages.sprqom recoveredValue23 = recoveredValue22;
               int recoveredValue24 = ((com.spire.presentation.packages.sprmfk)(recoveredValue20)).spr_u233E__u21C7_();
               byte[] recoveredValue25 = ((com.spire.presentation.packages.sprqom)(recoveredValue23)).spr_u2501__u2031_();
               int recoveredValue26 = recoveredValue25.length;
               if (recoveredValue24 != recoveredValue26) {
                  return ((0 & 1) != 0);
               } else {
                  int recoveredValue27 = ((com.spire.presentation.packages.sprmfk)(recoveredValue20)).spr_u257C_();
                  java.math.BigInteger recoveredValue28 = ((com.spire.presentation.packages.sprqom)(recoveredValue23)).spr_u257C_();
                  int recoveredValue29 = ((java.math.BigInteger)(recoveredValue28)).intValue();
                  if (recoveredValue27 != recoveredValue29) {
                     return ((0 & 1) != 0);
                  } else {
                     int recoveredValue30 = ((com.spire.presentation.packages.sprmfk)(recoveredValue20)).spr_u2591__u233C_();
                     java.math.BigInteger recoveredValue31 = ((com.spire.presentation.packages.sprqom)(recoveredValue23)).spr_u2591__u233C_();
                     int recoveredValue32 = ((java.math.BigInteger)(recoveredValue31)).intValue();
                     if (recoveredValue30 != recoveredValue32) {
                        return ((0 & 1) != 0);
                     } else {
                        int recoveredValue33 = ((com.spire.presentation.packages.sprmfk)(recoveredValue20)).spr_u252C__u233E_();
                        java.math.BigInteger recoveredValue34 = ((com.spire.presentation.packages.sprqom)(recoveredValue23)).spr_u252C__u233E_();
                        int recoveredValue35 = ((java.math.BigInteger)(recoveredValue34)).intValue();
                        if (recoveredValue33 == recoveredValue35) {
                           return ((1 & 1) != 0);
                        } else {
                           return ((0 & 1) != 0);
                        }
                     }
                  }
               }
            } else {
               return ((0 & 1) != 0);
            }
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   private com.spire.presentation.packages.sprkbn spr_u3020__u233E_(com.spire.presentation.packages.sprllm arg0, java.security.cert.Certificate[] arg1) throws java.security.cert.CertificateEncodingException {
      int recoveredValue0 = arg1.length;
      com.spire.presentation.packages.sprndm[] recoveredValue1 = new com.spire.presentation.packages.sprndm[recoveredValue0];
      com.spire.presentation.packages.sprndm[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = arg1.length;
         if (recoveredValue5 == recoveredValue7) {
            com.spire.presentation.packages.sprkbn recoveredValue9 = new com.spire.presentation.packages.sprkbn((com.spire.presentation.packages.sprllm)(arg0), (com.spire.presentation.packages.sprndm[])(recoveredValue2));
            return (com.spire.presentation.packages.sprkbn)(recoveredValue9);
         } else {
            java.security.cert.Certificate recoveredValue10 = arg1[recoveredValue4];
            byte[] recoveredValue11 = ((java.security.cert.Certificate)(recoveredValue10)).getEncoded();
            com.spire.presentation.packages.sprndm recoveredValue12 = com.spire.presentation.packages.sprndm.spr_u2531__u201C_((java.lang.Object)(recoveredValue11));
            int recoveredValue13 = recoveredValue4 + (1);
            ((java.lang.Object[])(recoveredValue2))[recoveredValue4] = recoveredValue12;
            int recoveredValue14 = (int)(recoveredValue13);
            int recoveredValue15 = (int)(recoveredValue13);
            recoveredValue4 = recoveredValue14;
            recoveredValue5 = recoveredValue15;
            continue looprecoveredValue6;
         }
      }
   }

   private byte[] spr_u2541__u233C_(byte[] arg0, com.spire.presentation.packages.sprddm arg1, com.spire.presentation.packages.sprwpm arg2, char[] arg3) throws java.security.NoSuchAlgorithmException, java.io.IOException, java.security.NoSuchProviderException {
      com.spire.presentation.packages.sprlem recoveredValue0 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u250F_();
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprlem)(recoveredValue0)).spr_u2539__u2018_();
      java.lang.String recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprrr recoveredValue3 = ((com.spire.presentation.packages.sprcej)(this)).spr_u201D_;
      javax.crypto.Mac recoveredValue4 = ((com.spire.presentation.packages.sprrr)(recoveredValue3)).spr_u2516__uFEFF__u2014_((java.lang.String)(recoveredValue2));
      javax.crypto.Mac recoveredValue5 = recoveredValue4;
      tryExitrecoveredValue6: {
try {
         java.lang.String recoveredValue8;
         java.lang.String recoveredValue9;
         char[] recoveredValue14;
         byte[] recoveredValue15;
         javax.crypto.spec.SecretKeySpec recoveredValue16 = new javax.crypto.spec.SecretKeySpec((switch (0) { default -> {
            recoveredValue8 = "&a;j(}&{6p,g*l$";
            recoveredValue9 = com.spire.presentation.packages.sprvsl.spr_u2156__u201C_((java.lang.String)(recoveredValue8));
            joinrecoveredValue10: {
   if (arg3 == null) {
            char[] recoveredValue11 = new char[0];
            recoveredValue14 = (char[])(recoveredValue11);
            break joinrecoveredValue10;
         } else {
            recoveredValue14 = (char[])(arg3);
            break joinrecoveredValue10;
         }
         }
            recoveredValue15 = this.spr_u2243__u233E_((com.spire.presentation.packages.sprwpm)(arg2), (java.lang.String)(recoveredValue9), (char[])(recoveredValue14), (int)(-1));
            yield (byte[])(recoveredValue15);
         } }), (java.lang.String)(recoveredValue2));
         ((javax.crypto.Mac)(recoveredValue5)).init((java.security.Key)(recoveredValue16));
         
         break tryExitrecoveredValue6;
      } catch (java.security.InvalidKeyException recoveredValue18) {
         java.io.IOException recoveredValue28 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprqxn.spr_u2156__u201C_((java.lang.String)(("x'U(T2\u001b5^2\u001b3Kfv\u0007xfX'W%N*Z2R)U|\u001b"))))))))).append((java.lang.String)((((java.security.InvalidKeyException)(recoveredValue18)).getMessage())))))).toString())));
         throw recoveredValue28;
      }
      }
      byte[] recoveredValue29 = ((javax.crypto.Mac)(recoveredValue5)).doFinal((byte[])(arg0));
      return (byte[])(recoveredValue29);
   }
}
