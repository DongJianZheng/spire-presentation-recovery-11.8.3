package com.spire.presentation.packages;


import com.spire.presentation.packages.spraq;
import com.spire.presentation.packages.spraw;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprbvk;
import com.spire.presentation.packages.sprcom;
import com.spire.presentation.packages.sprdal;
import com.spire.presentation.packages.sprdki;
import com.spire.presentation.packages.sprdwk;
import com.spire.presentation.packages.sprfwk;
import com.spire.presentation.packages.sprgbj;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprkuh;
import com.spire.presentation.packages.sprmve;
import com.spire.presentation.packages.sprngj;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprrr;
import com.spire.presentation.packages.sprsci;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprvzy;
import com.spire.presentation.packages.sprwil;
import com.spire.presentation.packages.sprwlb;
import com.spire.presentation.packages.sprybl;
import java.io.ByteArrayInputStream;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.Key;
import java.security.KeyStoreException;
import java.security.KeyStoreSpi;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;

public class sproaj extends KeyStoreSpi implements spraw {
   public static final int spr_uFE3B_ = 3;
   public Hashtable spr_u203B_ = new Hashtable();
   private static final String spr_u00A7_ = "PBEWithSHAAnd3-KeyTripleDES-CBC";
   public SecureRandom spr_u2046_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
   public static final int spr_u2122_ = 1;
   private static final int spr_u2021_ = 20;
   public static final int spr_u2022_ = 2;
   public static final int spr_u00AE_ = 0;
   private static final int spr_u00A9_ = 2;
   private static final String spr_u2019_ = "PBEWithSHAAndTwofish-CBC";
   private static final int spr_u00B6_ = 1024;
   public static final int spr_u201C_ = 0;
   private static final int spr_u2018_ = 20;
   private final sprrr spr_u2020_ = new sprdki();
   public static final int spr_u2026_ = 1;
   public int spr_u203C_;
   public static final int spr_u201D_ = 4;
   public static final int spr_u2031_ = 2;

   @Override
   public void engineDeleteEntry(String s) throws KeyStoreException {
      if (this.spr_u203B_.get(s) != null) {
         this.spr_u203B_.remove(s);
      }
   }

   @Override
   public boolean engineIsCertificateEntry(String s) {
      sprgbj sprgbj;
      return (sprgbj = (sprgbj)this.spr_u203B_.get(s)) != null && sprgbj.spr_u2583_/* $VF was: spr▃ */() == 1;
   }

   @Override
   public Certificate engineGetCertificate(String s) {
      sprgbj sprgbj;
      if ((sprgbj = (sprgbj)this.spr_u203B_.get(s)) != null) {
         if (sprgbj.spr_u2583_/* $VF was: spr▃ */() == 1) {
            return (Certificate)sprgbj.spr_u2514__u2022_/* $VF was: spr└• */();
         }

         Certificate[] acertificate;
         if ((acertificate = sprgbj.spr_u2586__u2031_/* $VF was: spr▆‱ */()) != null) {
            return acertificate[0];
         }
      }

      return null;
   }

   @Override
   public void engineSetKeyEntry(String s, byte[] abyte, Certificate[] acertificate) throws KeyStoreException {
      this.spr_u203B_.put(s, new sprgbj(this, s, abyte, acertificate));
   }

   @Override
   public String engineGetCertificateAlias(Certificate certificate) {
      Enumeration enumeration = this.spr_u203B_.elements();

      while (enumeration.hasMoreElements()) {
         sprgbj sprgbj;
         if ((sprgbj = (sprgbj)enumeration.nextElement()).spr_u2514__u2022_/* $VF was: spr└• */() instanceof Certificate) {
            if (((Certificate)sprgbj.spr_u2514__u2022_/* $VF was: spr└• */()).equals(certificate)) {
               return sprgbj.spr_u257D__u2022_/* $VF was: spr╽• */();
            }
         } else {
            Certificate[] acertificate;
            if ((acertificate = sprgbj.spr_u2586__u2031_/* $VF was: spr▆‱ */()) != null && acertificate[0].equals(certificate)) {
               return sprgbj.spr_u257D__u2022_/* $VF was: spr╽• */();
            }
         }
      }

      return null;
   }

   @Override
   public boolean engineContainsAlias(String s) {
      return this.spr_u203B_.get(s) != null;
   }

   @Override
   public Enumeration engineAliases() {
      return this.spr_u203B_.keys();
   }

   @Override
   public int engineSize() {
      return this.spr_u203B_.size();
   }

   @Override
   public Date engineGetCreationDate(String s) {
      sprgbj sprgbj;
      return (sprgbj = (sprgbj)this.spr_u203B_.get(s)) != null ? sprgbj.spr_u2557__u2031_/* $VF was: spr╗‱ */() : null;
   }

   public void spr_u215F__u2031_(java.io.InputStream arg0) throws java.io.IOException {
      java.io.DataInputStream recoveredValue1 = new java.io.DataInputStream((java.io.InputStream)(arg0));
      java.io.DataInputStream recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((java.io.DataInputStream)(recoveredValue1)).read();
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(recoveredValue3);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 <= 0) {
            return;
         } else {
            java.lang.String recoveredValue8 = ((java.io.DataInputStream)(recoveredValue2)).readUTF();
            java.lang.String recoveredValue9 = recoveredValue8;
            java.util.Date recoveredValue12 = new java.util.Date((long)((((java.io.DataInputStream)(recoveredValue2)).readLong())));
            java.util.Date recoveredValue13 = recoveredValue12;
            int recoveredValue14 = ((java.io.DataInputStream)(recoveredValue2)).readInt();
            int recoveredValue15 = recoveredValue14;
            java.lang.Object recoveredValue16 = null;
            if (recoveredValue15 == 0) {
               switch (recoveredValue5) {
                  case 1: {
                  com.spire.presentation.packages.sproaj recoveredValue17 = (com.spire.presentation.packages.sproaj)(this);
                  looprecoveredValue18: while (true) {
                     if (0 != 0) {
                        com.spire.presentation.packages.sproaj recoveredValue19 = (com.spire.presentation.packages.sproaj)(recoveredValue17);
                        recoveredValue17 = recoveredValue19;
                        continue looprecoveredValue18;
                     } else {
                        java.security.cert.Certificate recoveredValue20 = recoveredValue17.spr_u2157__u2031_((java.io.DataInputStream)(recoveredValue2));
                        java.security.cert.Certificate recoveredValue21 = recoveredValue20;
                        java.util.Hashtable recoveredValue22 = ((com.spire.presentation.packages.sproaj)(recoveredValue17)).spr_u203B_;
                        com.spire.presentation.packages.sprgbj recoveredValue24 = new com.spire.presentation.packages.sprgbj((com.spire.presentation.packages.sproaj)(this), (java.lang.String)(recoveredValue9), (java.util.Date)(recoveredValue13), (int)(1), (java.lang.Object)(recoveredValue21));
                        java.lang.Object recoveredValue25 = ((java.util.Hashtable)(recoveredValue22)).put((java.lang.Object)(recoveredValue9), (java.lang.Object)(recoveredValue24));
                        int recoveredValue26 = ((java.io.DataInputStream)(recoveredValue2)).read();
                        int recoveredValue27 = recoveredValue26;
                        int recoveredValue28 = (int)(recoveredValue27);
                        int recoveredValue29 = (int)(recoveredValue26);
                        recoveredValue5 = recoveredValue28;
                        recoveredValue6 = recoveredValue29;
                        continue looprecoveredValue7;
                     }
                  }
                  }
                  case 2: {
                  java.security.Key recoveredValue30 = this.spr_u2531__u2031_((java.io.DataInputStream)(recoveredValue2));
                  java.security.Key recoveredValue31 = recoveredValue30;
                  java.util.Hashtable recoveredValue32 = ((com.spire.presentation.packages.sproaj)(this)).spr_u203B_;
                  com.spire.presentation.packages.sprgbj recoveredValue34 = new com.spire.presentation.packages.sprgbj((com.spire.presentation.packages.sproaj)(this), (java.lang.String)(recoveredValue9), (java.util.Date)(recoveredValue13), (int)(2), (java.lang.Object)(recoveredValue31), (java.security.cert.Certificate[])((java.security.cert.Certificate[])(recoveredValue16)));
                  java.lang.Object recoveredValue35 = ((java.util.Hashtable)(recoveredValue32)).put((java.lang.Object)(recoveredValue9), (java.lang.Object)(recoveredValue34));
                  int recoveredValue36 = ((java.io.DataInputStream)(recoveredValue2)).read();
                  int recoveredValue37 = recoveredValue36;
                  int recoveredValue38 = (int)(recoveredValue37);
                  int recoveredValue39 = (int)(recoveredValue36);
                  recoveredValue5 = recoveredValue38;
                  recoveredValue6 = recoveredValue39;
                  continue looprecoveredValue7;
                  }
                  case 3: case 4: {
                  int recoveredValue40 = ((java.io.DataInputStream)(recoveredValue2)).readInt();
                  byte[] recoveredValue41 = new byte[recoveredValue40];
                  byte[] recoveredValue42 = recoveredValue41;
                  ((java.io.DataInputStream)(recoveredValue2)).readFully((byte[])(recoveredValue41));
                  java.util.Hashtable recoveredValue43 = ((com.spire.presentation.packages.sproaj)(this)).spr_u203B_;
                  com.spire.presentation.packages.sprgbj recoveredValue45 = new com.spire.presentation.packages.sprgbj((com.spire.presentation.packages.sproaj)(this), (java.lang.String)(recoveredValue9), (java.util.Date)(recoveredValue13), (int)(recoveredValue5), (java.lang.Object)(recoveredValue42), (java.security.cert.Certificate[])((java.security.cert.Certificate[])(recoveredValue16)));
                  java.lang.Object recoveredValue46 = ((java.util.Hashtable)(recoveredValue43)).put((java.lang.Object)(recoveredValue9), (java.lang.Object)(recoveredValue45));
                  int recoveredValue47 = ((java.io.DataInputStream)(recoveredValue2)).read();
                  int recoveredValue48 = recoveredValue47;
                  int recoveredValue49 = (int)(recoveredValue48);
                  int recoveredValue50 = (int)(recoveredValue47);
                  recoveredValue5 = recoveredValue49;
                  recoveredValue6 = recoveredValue50;
                  continue looprecoveredValue7;
                  }
                  default: {
                  java.io.IOException recoveredValue54 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("\u001cR\"R&K'\u001c&^#Y*HiH0L,\u001c RiO=S;Yg"))))));
                  throw recoveredValue54;
                  }
               }
            } else {
               java.security.cert.Certificate[] recoveredValue55 = new java.security.cert.Certificate[recoveredValue15];
               java.security.cert.Certificate[] recoveredValue56 = recoveredValue55;
               int recoveredValue57 = 0;
               int recoveredValue58 = (int)(recoveredValue57);
               int recoveredValue59 = (int)(0);
               looprecoveredValue60: while (true) {
                  if (recoveredValue59 == recoveredValue15) {
                     switch (recoveredValue5) {
                        case 1: {
                        com.spire.presentation.packages.sproaj recoveredValue61 = (com.spire.presentation.packages.sproaj)(this);
                        looprecoveredValue62: while (true) {
                           if (0 != 0) {
                              com.spire.presentation.packages.sproaj recoveredValue63 = (com.spire.presentation.packages.sproaj)(recoveredValue61);
                              recoveredValue61 = recoveredValue63;
                              continue looprecoveredValue62;
                           } else {
                              java.security.cert.Certificate recoveredValue64 = recoveredValue61.spr_u2157__u2031_((java.io.DataInputStream)(recoveredValue2));
                              java.security.cert.Certificate recoveredValue65 = recoveredValue64;
                              java.util.Hashtable recoveredValue66 = ((com.spire.presentation.packages.sproaj)(recoveredValue61)).spr_u203B_;
                              com.spire.presentation.packages.sprgbj recoveredValue68 = new com.spire.presentation.packages.sprgbj((com.spire.presentation.packages.sproaj)(this), (java.lang.String)(recoveredValue9), (java.util.Date)(recoveredValue13), (int)(1), (java.lang.Object)(recoveredValue65));
                              java.lang.Object recoveredValue69 = ((java.util.Hashtable)(recoveredValue66)).put((java.lang.Object)(recoveredValue9), (java.lang.Object)(recoveredValue68));
                              int recoveredValue70 = ((java.io.DataInputStream)(recoveredValue2)).read();
                              int recoveredValue71 = recoveredValue70;
                              int recoveredValue72 = (int)(recoveredValue71);
                              int recoveredValue73 = (int)(recoveredValue70);
                              recoveredValue5 = recoveredValue72;
                              recoveredValue6 = recoveredValue73;
                              continue looprecoveredValue7;
                           }
                        }
                        }
                        case 2: {
                        java.security.Key recoveredValue74 = this.spr_u2531__u2031_((java.io.DataInputStream)(recoveredValue2));
                        java.security.Key recoveredValue75 = recoveredValue74;
                        java.util.Hashtable recoveredValue76 = ((com.spire.presentation.packages.sproaj)(this)).spr_u203B_;
                        com.spire.presentation.packages.sprgbj recoveredValue78 = new com.spire.presentation.packages.sprgbj((com.spire.presentation.packages.sproaj)(this), (java.lang.String)(recoveredValue9), (java.util.Date)(recoveredValue13), (int)(2), (java.lang.Object)(recoveredValue75), (java.security.cert.Certificate[])(recoveredValue56));
                        java.lang.Object recoveredValue79 = ((java.util.Hashtable)(recoveredValue76)).put((java.lang.Object)(recoveredValue9), (java.lang.Object)(recoveredValue78));
                        int recoveredValue80 = ((java.io.DataInputStream)(recoveredValue2)).read();
                        int recoveredValue81 = recoveredValue80;
                        int recoveredValue82 = (int)(recoveredValue81);
                        int recoveredValue83 = (int)(recoveredValue80);
                        recoveredValue5 = recoveredValue82;
                        recoveredValue6 = recoveredValue83;
                        continue looprecoveredValue7;
                        }
                        case 3: case 4: {
                        int recoveredValue84 = ((java.io.DataInputStream)(recoveredValue2)).readInt();
                        byte[] recoveredValue85 = new byte[recoveredValue84];
                        byte[] recoveredValue86 = recoveredValue85;
                        ((java.io.DataInputStream)(recoveredValue2)).readFully((byte[])(recoveredValue85));
                        java.util.Hashtable recoveredValue87 = ((com.spire.presentation.packages.sproaj)(this)).spr_u203B_;
                        com.spire.presentation.packages.sprgbj recoveredValue89 = new com.spire.presentation.packages.sprgbj((com.spire.presentation.packages.sproaj)(this), (java.lang.String)(recoveredValue9), (java.util.Date)(recoveredValue13), (int)(recoveredValue5), (java.lang.Object)(recoveredValue86), (java.security.cert.Certificate[])(recoveredValue56));
                        java.lang.Object recoveredValue90 = ((java.util.Hashtable)(recoveredValue87)).put((java.lang.Object)(recoveredValue9), (java.lang.Object)(recoveredValue89));
                        int recoveredValue91 = ((java.io.DataInputStream)(recoveredValue2)).read();
                        int recoveredValue92 = recoveredValue91;
                        int recoveredValue93 = (int)(recoveredValue92);
                        int recoveredValue94 = (int)(recoveredValue91);
                        recoveredValue5 = recoveredValue93;
                        recoveredValue6 = recoveredValue94;
                        continue looprecoveredValue7;
                        }
                        default: {
                        java.io.IOException recoveredValue98 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("\u001cR\"R&K'\u001c&^#Y*HiH0L,\u001c RiO=S;Yg"))))));
                        throw recoveredValue98;
                        }
                     }
                  } else {
                     java.security.cert.Certificate recoveredValue99 = this.spr_u2157__u2031_((java.io.DataInputStream)(recoveredValue2));
                     int recoveredValue100 = recoveredValue58 + (1);
                     ((java.lang.Object[])(recoveredValue56))[recoveredValue58] = recoveredValue99;
                     int recoveredValue101 = (int)(recoveredValue100);
                     int recoveredValue102 = (int)(recoveredValue100);
                     recoveredValue58 = recoveredValue101;
                     recoveredValue59 = recoveredValue102;
                     continue looprecoveredValue60;
                  }
               }
            }
         }
      }
   }

   public Cipher spr_u2528__u2022_/* $VF was: spr┨• */(String s, int i, char[] achar, byte[] abyte, int j) throws IOException {
      try {
         PBEKeySpec pbekeyspec = new PBEKeySpec(achar);
         SecretKeyFactory secretkeyfactory = this.spr_u2020_.spr_u25CD__uFEFF__u2014_/* $VF was: spr◍﻿— */(s);
         PBEParameterSpec pbeparameterspec = new PBEParameterSpec(abyte, j);
         Cipher cipher;
         (cipher = this.spr_u2020_.spr_u2121_/* $VF was: spr℡ */(s)).init(i, secretkeyfactory.generateSecret(pbekeyspec), pbeparameterspec);
         return cipher;
      } catch (Exception exception) {
         throw new IOException(
            new StringBuilder()
               .insert(0, sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("kq\\l\\#GmGwGbBj]j@d\u000epZl\\f\u000elH#EfW#]wAqK9\u000e"))
               .append(exception)
               .toString()
         );
      }
   }

   @Override
   public Key engineGetKey(String s, char[] achar) throws NoSuchAlgorithmException, UnrecoverableKeyException {
      sprgbj sprgbj;
      return (sprgbj = (sprgbj)this.spr_u203B_.get(s)) != null && sprgbj.spr_u2583_/* $VF was: spr▃ */() != 1 ? (Key)sprgbj.spr_u2594__u2022_/* $VF was: spr▔• */(achar) : null;
   }

   @Override
   public boolean engineIsKeyEntry(String s) {
      sprgbj sprgbj;
      return (sprgbj = (sprgbj)this.spr_u203B_.get(s)) != null && sprgbj.spr_u2583_/* $VF was: spr▃ */() != 1;
   }

   @Override
   public void engineStore(OutputStream outputstream, char[] achar) throws IOException {
      DataOutputStream dataoutputstream = new DataOutputStream(outputstream);
      byte[] abyte4 = new byte[20];
      boolean flag = true;
      byte[] abyte = abyte4;
      int i = 1024 + (this.spr_u2046_.nextInt() & 1023);
      this.spr_u2046_.nextBytes(abyte);
      dataoutputstream.writeInt(this.spr_u203C_);
      dataoutputstream.writeInt(abyte.length);
      dataoutputstream.write(abyte);
      dataoutputstream.writeInt(i);
      sprfwk sprfwk = new sprfwk(new sprwil());
      sprdwk sprdwk = new sprdwk(sprfwk);
      sprbvk sprbvk = new sprbvk(new sprwil());
      byte[] abyte1 = sprkuh.spr_u2042__u2030_/* $VF was: spr⁂‰ */(achar);
      sprbvk.spr_u2508__u2031_/* $VF was: spr┈‱ */(abyte1, abyte, i);
      if (this.spr_u203C_ < 2) {
         sprfwk.spr_u2547__u2013_/* $VF was: spr╇– */(sprbvk.spr_u257D__u2030_/* $VF was: spr╽‰ */(sprfwk.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()));
      } else {
         sprfwk.spr_u2547__u2013_/* $VF was: spr╇– */(sprbvk.spr_u257D__u2030_/* $VF was: spr╽‰ */(sprfwk.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() * 8));
      }

      int j;
      for (int k = j = 0; k != abyte1.length; k = j) {
         abyte1[j++] = 0;
      }

      this.spr_u215A__u2031_/* $VF was: spr⅚‱ */(new sprmve(dataoutputstream, sprdwk));
      byte[] abyte3 = new byte[sprfwk.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag1 = true;
      byte[] abyte2 = abyte3;
      sprfwk.spr_u257E_/* $VF was: spr╾ */(abyte3, 0);
      dataoutputstream.write(abyte2);
      dataoutputstream.close();
   }

   @Override
   public void spr_u2509__uFEFF__u2014_/* $VF was: spr┉﻿— */(SecureRandom securerandom) {
      this.spr_u2046_ = securerandom;
   }

   @Override
   public void engineSetCertificateEntry(String s, Certificate certificate) throws KeyStoreException {
      sprgbj sprgbj;
      if ((sprgbj = (sprgbj)this.spr_u203B_.get(s)) != null && sprgbj.spr_u2583_/* $VF was: spr▃ */() != 1) {
         throw new KeyStoreException(
            new StringBuilder()
               .insert(0, sprwlb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"Y0\u001c:H&N,\u001c(P;Y(X0\u001c!]:\u001c(\u001c\"Y0\u001c,R=N0\u001c>U=Ti]%U(Oi"))
               .append(s)
               .toString()
         );
      }

      this.spr_u203B_.put(s, new sprgbj(this, s, certificate));
   }

   @Override
   public void engineLoad(java.io.InputStream arg0, char[] arg1) throws java.io.IOException {
      java.util.Hashtable recoveredValue0 = ((com.spire.presentation.packages.sproaj)(this)).spr_u203B_;
      ((java.util.Hashtable)(recoveredValue0)).clear();
      if (!(arg0 != null)) {
         return;
      }
      java.io.DataInputStream recoveredValue2 = new java.io.DataInputStream((java.io.InputStream)(arg0));
      java.io.DataInputStream recoveredValue3 = recoveredValue2;
      int recoveredValue4 = ((java.io.DataInputStream)(recoveredValue2)).readInt();
      int recoveredValue5 = recoveredValue4;
      if (recoveredValue4 == 2) {
         int recoveredValue6 = ((java.io.DataInputStream)(recoveredValue3)).readInt();
         int recoveredValue7 = recoveredValue6;
         if (!(recoveredValue6 > 0)) {
            java.io.IOException recoveredValue11 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("\u0000R?]%U-\u001c:]%HiX,H,_=Y-"))))));
            throw recoveredValue11;
         }
         byte[] recoveredValue12 = new byte[recoveredValue7];
         byte[] recoveredValue13 = recoveredValue12;
         ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue13));
         int recoveredValue14 = ((java.io.DataInputStream)(recoveredValue3)).readInt();
         int recoveredValue15 = recoveredValue14;
         com.spire.presentation.packages.sprfwk recoveredValue19 = new com.spire.presentation.packages.sprfwk((com.spire.presentation.packages.sprgf)((new com.spire.presentation.packages.sprwil())));
         com.spire.presentation.packages.sprfwk recoveredValue20 = recoveredValue19;
         if (arg1 == null) {
            ((com.spire.presentation.packages.sproaj)(this)).spr_u215F__u2031_((java.io.InputStream)(recoveredValue3));
            int recoveredValue21 = ((com.spire.presentation.packages.sprfwk)(recoveredValue20)).spr_u2542__uFEFF__u2014_();
            byte[] recoveredValue22 = new byte[recoveredValue21];
            byte[] recoveredValue23 = recoveredValue22;
            ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue23));
            return;
         } else {
            int recoveredValue24 = arg1.length;
            if (recoveredValue24 == 0) {
               ((com.spire.presentation.packages.sproaj)(this)).spr_u215F__u2031_((java.io.InputStream)(recoveredValue3));
               int recoveredValue25 = ((com.spire.presentation.packages.sprfwk)(recoveredValue20)).spr_u2542__uFEFF__u2014_();
               byte[] recoveredValue26 = new byte[recoveredValue25];
               byte[] recoveredValue27 = recoveredValue26;
               ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue27));
               return;
            } else {
               byte[] recoveredValue28 = com.spire.presentation.packages.sprkuh.spr_u2042__u2030_((char[])(arg1));
               byte[] recoveredValue29 = recoveredValue28;
               com.spire.presentation.packages.sprbvk recoveredValue33 = new com.spire.presentation.packages.sprbvk((com.spire.presentation.packages.sprgf)((new com.spire.presentation.packages.sprwil())));
               com.spire.presentation.packages.sprbvk recoveredValue34 = recoveredValue33;
               ((com.spire.presentation.packages.sprkuh)(recoveredValue34)).spr_u2508__u2031_((byte[])(recoveredValue29), (byte[])(recoveredValue13), (int)(recoveredValue15));
               if (recoveredValue5 == 2) {
                  int recoveredValue35 = ((com.spire.presentation.packages.sprfwk)(recoveredValue20)).spr_u2542__uFEFF__u2014_();
                  int recoveredValue36 = (recoveredValue35 * 8);
                  com.spire.presentation.packages.sprbj recoveredValue37 = ((com.spire.presentation.packages.sprkuh)(recoveredValue34)).spr_u257D__u2030_((int)(recoveredValue36));
                  com.spire.presentation.packages.sprbj recoveredValue38 = recoveredValue37;
                  com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue29), (byte)((byte)(0)));
                  ((com.spire.presentation.packages.sprfwk)(recoveredValue20)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue38));
                  com.spire.presentation.packages.sprdal recoveredValue40 = new com.spire.presentation.packages.sprdal((java.io.InputStream)(recoveredValue3), (com.spire.presentation.packages.spraq)(recoveredValue20));
                  com.spire.presentation.packages.sprdal recoveredValue41 = recoveredValue40;
                  ((com.spire.presentation.packages.sproaj)(this)).spr_u215F__u2031_((java.io.InputStream)(recoveredValue41));
                  int recoveredValue42 = ((com.spire.presentation.packages.sprfwk)(recoveredValue20)).spr_u2542__uFEFF__u2014_();
                  byte[] recoveredValue43 = new byte[recoveredValue42];
                  byte[] recoveredValue44 = recoveredValue43;
                  int recoveredValue45 = ((com.spire.presentation.packages.sprfwk)(recoveredValue20)).spr_u257E_((byte[])(recoveredValue43), (int)(0));
                  int recoveredValue46 = ((com.spire.presentation.packages.sprfwk)(recoveredValue20)).spr_u2542__uFEFF__u2014_();
                  byte[] recoveredValue47 = new byte[recoveredValue46];
                  byte[] recoveredValue48 = recoveredValue47;
                  ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue48));
                  boolean recoveredValue49 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue44), (byte[])(recoveredValue48));
                  if (!((recoveredValue49 ? 1 : 0) != 0)) {
                     java.util.Hashtable recoveredValue50 = ((com.spire.presentation.packages.sproaj)(this)).spr_u203B_;
                     ((java.util.Hashtable)(recoveredValue50)).clear();
                     java.io.IOException recoveredValue54 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprvzy.spr_u2156__u201C_((java.lang.String)(("HKz}wAqK#GmZfIqGwW#MkK`E#HbGoKg\u0000"))))));
                     throw recoveredValue54;
                  }
                  return;
               } else {
                  int recoveredValue55 = ((com.spire.presentation.packages.sprfwk)(recoveredValue20)).spr_u2542__uFEFF__u2014_();
                  com.spire.presentation.packages.sprbj recoveredValue56 = ((com.spire.presentation.packages.sprkuh)(recoveredValue34)).spr_u257D__u2030_((int)(recoveredValue55));
                  com.spire.presentation.packages.sprbj recoveredValue57 = recoveredValue56;
                  com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue29), (byte)((byte)(0)));
                  ((com.spire.presentation.packages.sprfwk)(recoveredValue20)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue57));
                  com.spire.presentation.packages.sprdal recoveredValue59 = new com.spire.presentation.packages.sprdal((java.io.InputStream)(recoveredValue3), (com.spire.presentation.packages.spraq)(recoveredValue20));
                  com.spire.presentation.packages.sprdal recoveredValue60 = recoveredValue59;
                  ((com.spire.presentation.packages.sproaj)(this)).spr_u215F__u2031_((java.io.InputStream)(recoveredValue60));
                  int recoveredValue61 = ((com.spire.presentation.packages.sprfwk)(recoveredValue20)).spr_u2542__uFEFF__u2014_();
                  byte[] recoveredValue62 = new byte[recoveredValue61];
                  byte[] recoveredValue63 = recoveredValue62;
                  int recoveredValue64 = ((com.spire.presentation.packages.sprfwk)(recoveredValue20)).spr_u257E_((byte[])(recoveredValue62), (int)(0));
                  int recoveredValue65 = ((com.spire.presentation.packages.sprfwk)(recoveredValue20)).spr_u2542__uFEFF__u2014_();
                  byte[] recoveredValue66 = new byte[recoveredValue65];
                  byte[] recoveredValue67 = recoveredValue66;
                  ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue67));
                  boolean recoveredValue68 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue63), (byte[])(recoveredValue67));
                  if (!((recoveredValue68 ? 1 : 0) != 0)) {
                     java.util.Hashtable recoveredValue69 = ((com.spire.presentation.packages.sproaj)(this)).spr_u203B_;
                     ((java.util.Hashtable)(recoveredValue69)).clear();
                     java.io.IOException recoveredValue73 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprvzy.spr_u2156__u201C_((java.lang.String)(("HKz}wAqK#GmZfIqGwW#MkK`E#HbGoKg\u0000"))))));
                     throw recoveredValue73;
                  }
                  return;
               }
            }
         }
      } else {
         if (recoveredValue5 == 0) {
            int recoveredValue74 = ((java.io.DataInputStream)(recoveredValue3)).readInt();
            int recoveredValue75 = recoveredValue74;
            if (!(recoveredValue74 > 0)) {
               java.io.IOException recoveredValue79 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("\u0000R?]%U-\u001c:]%HiX,H,_=Y-"))))));
               throw recoveredValue79;
            }
            byte[] recoveredValue80 = new byte[recoveredValue75];
            byte[] recoveredValue81 = recoveredValue80;
            ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue81));
            int recoveredValue82 = ((java.io.DataInputStream)(recoveredValue3)).readInt();
            int recoveredValue83 = recoveredValue82;
            com.spire.presentation.packages.sprfwk recoveredValue87 = new com.spire.presentation.packages.sprfwk((com.spire.presentation.packages.sprgf)((new com.spire.presentation.packages.sprwil())));
            com.spire.presentation.packages.sprfwk recoveredValue88 = recoveredValue87;
            if (arg1 == null) {
               ((com.spire.presentation.packages.sproaj)(this)).spr_u215F__u2031_((java.io.InputStream)(recoveredValue3));
               int recoveredValue89 = ((com.spire.presentation.packages.sprfwk)(recoveredValue88)).spr_u2542__uFEFF__u2014_();
               byte[] recoveredValue90 = new byte[recoveredValue89];
               byte[] recoveredValue91 = recoveredValue90;
               ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue91));
               return;
            } else {
               int recoveredValue92 = arg1.length;
               if (recoveredValue92 == 0) {
                  ((com.spire.presentation.packages.sproaj)(this)).spr_u215F__u2031_((java.io.InputStream)(recoveredValue3));
                  int recoveredValue93 = ((com.spire.presentation.packages.sprfwk)(recoveredValue88)).spr_u2542__uFEFF__u2014_();
                  byte[] recoveredValue94 = new byte[recoveredValue93];
                  byte[] recoveredValue95 = recoveredValue94;
                  ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue95));
                  return;
               } else {
                  byte[] recoveredValue96 = com.spire.presentation.packages.sprkuh.spr_u2042__u2030_((char[])(arg1));
                  byte[] recoveredValue97 = recoveredValue96;
                  com.spire.presentation.packages.sprbvk recoveredValue101 = new com.spire.presentation.packages.sprbvk((com.spire.presentation.packages.sprgf)((new com.spire.presentation.packages.sprwil())));
                  com.spire.presentation.packages.sprbvk recoveredValue102 = recoveredValue101;
                  ((com.spire.presentation.packages.sprkuh)(recoveredValue102)).spr_u2508__u2031_((byte[])(recoveredValue97), (byte[])(recoveredValue81), (int)(recoveredValue83));
                  if (recoveredValue5 == 2) {
                     int recoveredValue103 = ((com.spire.presentation.packages.sprfwk)(recoveredValue88)).spr_u2542__uFEFF__u2014_();
                     int recoveredValue104 = (recoveredValue103 * 8);
                     com.spire.presentation.packages.sprbj recoveredValue105 = ((com.spire.presentation.packages.sprkuh)(recoveredValue102)).spr_u257D__u2030_((int)(recoveredValue104));
                     com.spire.presentation.packages.sprbj recoveredValue106 = recoveredValue105;
                     com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue97), (byte)((byte)(0)));
                     ((com.spire.presentation.packages.sprfwk)(recoveredValue88)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue106));
                     com.spire.presentation.packages.sprdal recoveredValue108 = new com.spire.presentation.packages.sprdal((java.io.InputStream)(recoveredValue3), (com.spire.presentation.packages.spraq)(recoveredValue88));
                     com.spire.presentation.packages.sprdal recoveredValue109 = recoveredValue108;
                     ((com.spire.presentation.packages.sproaj)(this)).spr_u215F__u2031_((java.io.InputStream)(recoveredValue109));
                     int recoveredValue110 = ((com.spire.presentation.packages.sprfwk)(recoveredValue88)).spr_u2542__uFEFF__u2014_();
                     byte[] recoveredValue111 = new byte[recoveredValue110];
                     byte[] recoveredValue112 = recoveredValue111;
                     int recoveredValue113 = ((com.spire.presentation.packages.sprfwk)(recoveredValue88)).spr_u257E_((byte[])(recoveredValue111), (int)(0));
                     int recoveredValue114 = ((com.spire.presentation.packages.sprfwk)(recoveredValue88)).spr_u2542__uFEFF__u2014_();
                     byte[] recoveredValue115 = new byte[recoveredValue114];
                     byte[] recoveredValue116 = recoveredValue115;
                     ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue116));
                     boolean recoveredValue117 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue112), (byte[])(recoveredValue116));
                     if (!((recoveredValue117 ? 1 : 0) != 0)) {
                        java.util.Hashtable recoveredValue118 = ((com.spire.presentation.packages.sproaj)(this)).spr_u203B_;
                        ((java.util.Hashtable)(recoveredValue118)).clear();
                        java.io.IOException recoveredValue122 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprvzy.spr_u2156__u201C_((java.lang.String)(("HKz}wAqK#GmZfIqGwW#MkK`E#HbGoKg\u0000"))))));
                        throw recoveredValue122;
                     }
                     return;
                  } else {
                     int recoveredValue123 = ((com.spire.presentation.packages.sprfwk)(recoveredValue88)).spr_u2542__uFEFF__u2014_();
                     com.spire.presentation.packages.sprbj recoveredValue124 = ((com.spire.presentation.packages.sprkuh)(recoveredValue102)).spr_u257D__u2030_((int)(recoveredValue123));
                     com.spire.presentation.packages.sprbj recoveredValue125 = recoveredValue124;
                     com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue97), (byte)((byte)(0)));
                     ((com.spire.presentation.packages.sprfwk)(recoveredValue88)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue125));
                     com.spire.presentation.packages.sprdal recoveredValue127 = new com.spire.presentation.packages.sprdal((java.io.InputStream)(recoveredValue3), (com.spire.presentation.packages.spraq)(recoveredValue88));
                     com.spire.presentation.packages.sprdal recoveredValue128 = recoveredValue127;
                     ((com.spire.presentation.packages.sproaj)(this)).spr_u215F__u2031_((java.io.InputStream)(recoveredValue128));
                     int recoveredValue129 = ((com.spire.presentation.packages.sprfwk)(recoveredValue88)).spr_u2542__uFEFF__u2014_();
                     byte[] recoveredValue130 = new byte[recoveredValue129];
                     byte[] recoveredValue131 = recoveredValue130;
                     int recoveredValue132 = ((com.spire.presentation.packages.sprfwk)(recoveredValue88)).spr_u257E_((byte[])(recoveredValue130), (int)(0));
                     int recoveredValue133 = ((com.spire.presentation.packages.sprfwk)(recoveredValue88)).spr_u2542__uFEFF__u2014_();
                     byte[] recoveredValue134 = new byte[recoveredValue133];
                     byte[] recoveredValue135 = recoveredValue134;
                     ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue135));
                     boolean recoveredValue136 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue131), (byte[])(recoveredValue135));
                     if (!((recoveredValue136 ? 1 : 0) != 0)) {
                        java.util.Hashtable recoveredValue137 = ((com.spire.presentation.packages.sproaj)(this)).spr_u203B_;
                        ((java.util.Hashtable)(recoveredValue137)).clear();
                        java.io.IOException recoveredValue141 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprvzy.spr_u2156__u201C_((java.lang.String)(("HKz}wAqK#GmZfIqGwW#MkK`E#HbGoKg\u0000"))))));
                        throw recoveredValue141;
                     }
                     return;
                  }
               }
            }
         } else {
            if (!(recoveredValue5 == 1)) {
               java.io.IOException recoveredValue145 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprvzy.spr_u2156__u201C_((java.lang.String)(("yqAmI#Xf\\pGl@#Ae\u000ehKz\u000epZl\\f\u0000"))))));
               throw recoveredValue145;
            }
            int recoveredValue146 = ((java.io.DataInputStream)(recoveredValue3)).readInt();
            int recoveredValue147 = recoveredValue146;
            if (!(recoveredValue146 > 0)) {
               java.io.IOException recoveredValue151 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("\u0000R?]%U-\u001c:]%HiX,H,_=Y-"))))));
               throw recoveredValue151;
            }
            byte[] recoveredValue152 = new byte[recoveredValue147];
            byte[] recoveredValue153 = recoveredValue152;
            ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue153));
            int recoveredValue154 = ((java.io.DataInputStream)(recoveredValue3)).readInt();
            int recoveredValue155 = recoveredValue154;
            com.spire.presentation.packages.sprfwk recoveredValue159 = new com.spire.presentation.packages.sprfwk((com.spire.presentation.packages.sprgf)((new com.spire.presentation.packages.sprwil())));
            com.spire.presentation.packages.sprfwk recoveredValue160 = recoveredValue159;
            if (arg1 == null) {
               ((com.spire.presentation.packages.sproaj)(this)).spr_u215F__u2031_((java.io.InputStream)(recoveredValue3));
               int recoveredValue161 = ((com.spire.presentation.packages.sprfwk)(recoveredValue160)).spr_u2542__uFEFF__u2014_();
               byte[] recoveredValue162 = new byte[recoveredValue161];
               byte[] recoveredValue163 = recoveredValue162;
               ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue163));
               return;
            } else {
               int recoveredValue164 = arg1.length;
               if (recoveredValue164 == 0) {
                  ((com.spire.presentation.packages.sproaj)(this)).spr_u215F__u2031_((java.io.InputStream)(recoveredValue3));
                  int recoveredValue165 = ((com.spire.presentation.packages.sprfwk)(recoveredValue160)).spr_u2542__uFEFF__u2014_();
                  byte[] recoveredValue166 = new byte[recoveredValue165];
                  byte[] recoveredValue167 = recoveredValue166;
                  ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue167));
                  return;
               } else {
                  byte[] recoveredValue168 = com.spire.presentation.packages.sprkuh.spr_u2042__u2030_((char[])(arg1));
                  byte[] recoveredValue169 = recoveredValue168;
                  com.spire.presentation.packages.sprbvk recoveredValue173 = new com.spire.presentation.packages.sprbvk((com.spire.presentation.packages.sprgf)((new com.spire.presentation.packages.sprwil())));
                  com.spire.presentation.packages.sprbvk recoveredValue174 = recoveredValue173;
                  ((com.spire.presentation.packages.sprkuh)(recoveredValue174)).spr_u2508__u2031_((byte[])(recoveredValue169), (byte[])(recoveredValue153), (int)(recoveredValue155));
                  if (recoveredValue5 == 2) {
                     int recoveredValue175 = ((com.spire.presentation.packages.sprfwk)(recoveredValue160)).spr_u2542__uFEFF__u2014_();
                     int recoveredValue176 = (recoveredValue175 * 8);
                     com.spire.presentation.packages.sprbj recoveredValue177 = ((com.spire.presentation.packages.sprkuh)(recoveredValue174)).spr_u257D__u2030_((int)(recoveredValue176));
                     com.spire.presentation.packages.sprbj recoveredValue178 = recoveredValue177;
                     com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue169), (byte)((byte)(0)));
                     ((com.spire.presentation.packages.sprfwk)(recoveredValue160)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue178));
                     com.spire.presentation.packages.sprdal recoveredValue180 = new com.spire.presentation.packages.sprdal((java.io.InputStream)(recoveredValue3), (com.spire.presentation.packages.spraq)(recoveredValue160));
                     com.spire.presentation.packages.sprdal recoveredValue181 = recoveredValue180;
                     ((com.spire.presentation.packages.sproaj)(this)).spr_u215F__u2031_((java.io.InputStream)(recoveredValue181));
                     int recoveredValue182 = ((com.spire.presentation.packages.sprfwk)(recoveredValue160)).spr_u2542__uFEFF__u2014_();
                     byte[] recoveredValue183 = new byte[recoveredValue182];
                     byte[] recoveredValue184 = recoveredValue183;
                     int recoveredValue185 = ((com.spire.presentation.packages.sprfwk)(recoveredValue160)).spr_u257E_((byte[])(recoveredValue183), (int)(0));
                     int recoveredValue186 = ((com.spire.presentation.packages.sprfwk)(recoveredValue160)).spr_u2542__uFEFF__u2014_();
                     byte[] recoveredValue187 = new byte[recoveredValue186];
                     byte[] recoveredValue188 = recoveredValue187;
                     ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue188));
                     boolean recoveredValue189 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue184), (byte[])(recoveredValue188));
                     if (!((recoveredValue189 ? 1 : 0) != 0)) {
                        java.util.Hashtable recoveredValue190 = ((com.spire.presentation.packages.sproaj)(this)).spr_u203B_;
                        ((java.util.Hashtable)(recoveredValue190)).clear();
                        java.io.IOException recoveredValue194 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprvzy.spr_u2156__u201C_((java.lang.String)(("HKz}wAqK#GmZfIqGwW#MkK`E#HbGoKg\u0000"))))));
                        throw recoveredValue194;
                     }
                     return;
                  } else {
                     int recoveredValue195 = ((com.spire.presentation.packages.sprfwk)(recoveredValue160)).spr_u2542__uFEFF__u2014_();
                     com.spire.presentation.packages.sprbj recoveredValue196 = ((com.spire.presentation.packages.sprkuh)(recoveredValue174)).spr_u257D__u2030_((int)(recoveredValue195));
                     com.spire.presentation.packages.sprbj recoveredValue197 = recoveredValue196;
                     com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue169), (byte)((byte)(0)));
                     ((com.spire.presentation.packages.sprfwk)(recoveredValue160)).spr_u2547__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue197));
                     com.spire.presentation.packages.sprdal recoveredValue199 = new com.spire.presentation.packages.sprdal((java.io.InputStream)(recoveredValue3), (com.spire.presentation.packages.spraq)(recoveredValue160));
                     com.spire.presentation.packages.sprdal recoveredValue200 = recoveredValue199;
                     ((com.spire.presentation.packages.sproaj)(this)).spr_u215F__u2031_((java.io.InputStream)(recoveredValue200));
                     int recoveredValue201 = ((com.spire.presentation.packages.sprfwk)(recoveredValue160)).spr_u2542__uFEFF__u2014_();
                     byte[] recoveredValue202 = new byte[recoveredValue201];
                     byte[] recoveredValue203 = recoveredValue202;
                     int recoveredValue204 = ((com.spire.presentation.packages.sprfwk)(recoveredValue160)).spr_u257E_((byte[])(recoveredValue202), (int)(0));
                     int recoveredValue205 = ((com.spire.presentation.packages.sprfwk)(recoveredValue160)).spr_u2542__uFEFF__u2014_();
                     byte[] recoveredValue206 = new byte[recoveredValue205];
                     byte[] recoveredValue207 = recoveredValue206;
                     ((java.io.DataInputStream)(recoveredValue3)).readFully((byte[])(recoveredValue207));
                     boolean recoveredValue208 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue203), (byte[])(recoveredValue207));
                     if (!((recoveredValue208 ? 1 : 0) != 0)) {
                        java.util.Hashtable recoveredValue209 = ((com.spire.presentation.packages.sproaj)(this)).spr_u203B_;
                        ((java.util.Hashtable)(recoveredValue209)).clear();
                        java.io.IOException recoveredValue213 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprvzy.spr_u2156__u201C_((java.lang.String)(("HKz}wAqK#GmZfIqGwW#MkK`E#HbGoKg\u0000"))))));
                        throw recoveredValue213;
                     }
                     return;
                  }
               }
            }
         }
      }
   }

   public void spr_u215A__u2031_/* $VF was: spr⅚‱ */(OutputStream outputstream) throws IOException {
      Enumeration enumeration = this.spr_u203B_.elements();
      DataOutputStream dataoutputstream = new DataOutputStream(outputstream);

      while (enumeration.hasMoreElements()) {
         sprgbj sprgbjx = (sprgbj)enumeration.nextElement();
         dataoutputstream.write(sprgbjx.spr_u2583_/* $VF was: spr▃ */());
         dataoutputstream.writeUTF(sprgbjx.spr_u257D__u2022_/* $VF was: spr╽• */());
         dataoutputstream.writeLong(sprgbjx.spr_u2557__u2031_/* $VF was: spr╗‱ */().getTime());
         Certificate[] acertificate;
         sprgbj sprgbjx__local332_17 = sprgbjx;
         if ((acertificate = sprgbjx__local332_17.spr_u2586__u2031_/* $VF was: spr▆‱ */()) == null) {
            dataoutputstream.writeInt(0);
         } else {
            dataoutputstream.writeInt(acertificate.length);

            int i;
            for (int j = i = 0; j != acertificate.length; j = i) {
               this.spr_u2013__u2022_/* $VF was: spr–• */(acertificate[i++], dataoutputstream);
            }

         }

         switch (sprgbjx__local332_17.spr_u2583_/* $VF was: spr▃ */()) {
            case 1:

               this.spr_u2013__u2022_/* $VF was: spr–• */((Certificate)sprgbjx__local332_17.spr_u2514__u2022_/* $VF was: spr└• */(), dataoutputstream);
               break;
            case 2:
               this.spr_u2540__u2022_/* $VF was: spr╀• */((Key)sprgbjx__local332_17.spr_u2514__u2022_/* $VF was: spr└• */(), dataoutputstream);
               break;
            case 3:
            case 4:
               byte[] abyte = (byte[])sprgbjx__local332_17.spr_u2514__u2022_/* $VF was: spr└• */();
               dataoutputstream.writeInt(abyte.length);
               dataoutputstream.write(abyte);
               break;
            default:
               throw new IOException(sprwlb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cR\"R&K'\u001c&^#Y*HiH0L,\u001c RiO=S;Yg"));
         }
      }

      dataoutputstream.write(0);
   }

   @Override
   public void engineSetKeyEntry(String s, Key key, char[] achar, Certificate[] acertificate) throws KeyStoreException {
      if (key instanceof PrivateKey) {
         if (acertificate == null) {
            throw new KeyStoreException(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("mA#Mf\\wGeG`OwK#MkOj@#Hl\\#^qGuOwK#EfW"));
         }

         if (key.getEncoded() == null) {
            this.spr_u203B_.put(s, new sprgbj(this, s, new Date(), 2, key, acertificate));
            return;
         }
      }

      try {
         this.spr_u203B_.put(s, new sprgbj(this, s, key, achar, acertificate));
      } catch (Exception exception) {
         throw new sprngj(exception.toString(), exception);
      }
   }

   public sproaj(int i) {
      this.spr_u203C_ = i;
   }

   @Override
   public Certificate[] engineGetCertificateChain(String s) {
      sprgbj sprgbj;
      return (sprgbj = (sprgbj)this.spr_u203B_.get(s)) != null ? sprgbj.spr_u2586__u2031_/* $VF was: spr▆‱ */() : null;
   }

   private /* synthetic */ Certificate spr_u2157__u2031_(DataInputStream arg0) throws IOException {
        DataInputStream dataInputStream = arg0;
        String string = dataInputStream.readUTF();
        byte[] byArray = new byte[dataInputStream.readInt()];
        dataInputStream.readFully(byArray);
        try {
            CertificateFactory certificateFactory = this.spr_u2020_.spr_u2587_(string);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
            return certificateFactory.generateCertificate(byteArrayInputStream);
        }
        catch (NoSuchProviderException noSuchProviderException) {
            throw new IOException(noSuchProviderException.toString());
        }
        catch (CertificateException certificateException) {
            throw new IOException(certificateException.toString());
        }
    }

   private /* synthetic */ void spr_u2013__u2022_(Certificate arg0, DataOutputStream arg1) throws IOException {
        try {
            byte[] byArray = arg0.getEncoded();
            DataOutputStream dataOutputStream = arg1;
            dataOutputStream.writeUTF(arg0.getType());
            dataOutputStream.writeInt(byArray.length);
            arg1.write(byArray);
            return;
        }
        catch (CertificateEncodingException certificateEncodingException) {
            throw new IOException(certificateEncodingException.toString());
        }
    }

   public static java.security.Key spr_u258C__u233E_(com.spire.presentation.packages.sproaj arg0, java.io.DataInputStream arg1) throws java.io.IOException {
      java.security.Key recoveredValue0 = arg0.spr_u2531__u2031_((java.io.DataInputStream)(arg1));
      return recoveredValue0;
   }

   public static void spr_u25A6__u233E_(com.spire.presentation.packages.sproaj arg0, java.security.Key arg1, java.io.DataOutputStream arg2) throws java.io.IOException {
      arg0.spr_u2540__u2022_((java.security.Key)(arg1), (java.io.DataOutputStream)(arg2));
      return;
   }

   private void spr_u2540__u2022_(java.security.Key arg0, java.io.DataOutputStream arg1) throws java.io.IOException {
      byte[] recoveredValue0 = ((java.security.Key)(arg0)).getEncoded();
      byte[] recoveredValue1 = recoveredValue0;
      if (!(recoveredValue0 != null)) {
         java.io.IOException recoveredValue5 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprvzy.spr_u2156__u201C_((java.lang.String)(("[mOaBf\u000ewA#]wAqK#KmMlJj@d\u000elH#^qAwK`ZfJ#EfW"))))));
         throw recoveredValue5;
      }
      boolean recoveredValue6 = ((java.lang.Object)(arg0) instanceof java.security.PrivateKey);
      if ((recoveredValue6 ? 1 : 0) == 0) {
         boolean recoveredValue7 = ((java.lang.Object)(arg0) instanceof java.security.PublicKey);
         if ((recoveredValue7 ? 1 : 0) == 0) {
            ((java.io.DataOutputStream)(arg1)).write((int)(2));
            java.lang.String recoveredValue8 = ((java.security.Key)(arg0)).getFormat();
            ((java.io.DataOutputStream)(arg1)).writeUTF((java.lang.String)(recoveredValue8));
            java.lang.String recoveredValue9 = ((java.security.Key)(arg0)).getAlgorithm();
            ((java.io.DataOutputStream)(arg1)).writeUTF((java.lang.String)(recoveredValue9));
            int recoveredValue10 = recoveredValue1.length;
            ((java.io.DataOutputStream)(arg1)).writeInt((int)(recoveredValue10));
            ((java.io.DataOutputStream)(arg1)).write((byte[])(recoveredValue1));
            return;
         } else {
            ((java.io.DataOutputStream)(arg1)).write((int)(1));
            java.lang.String recoveredValue11 = ((java.security.Key)(arg0)).getFormat();
            ((java.io.DataOutputStream)(arg1)).writeUTF((java.lang.String)(recoveredValue11));
            java.lang.String recoveredValue12 = ((java.security.Key)(arg0)).getAlgorithm();
            ((java.io.DataOutputStream)(arg1)).writeUTF((java.lang.String)(recoveredValue12));
            int recoveredValue13 = recoveredValue1.length;
            ((java.io.DataOutputStream)(arg1)).writeInt((int)(recoveredValue13));
            ((java.io.DataOutputStream)(arg1)).write((byte[])(recoveredValue1));
            return;
         }
      } else {
         ((java.io.DataOutputStream)(arg1)).write((int)(0));
         java.lang.String recoveredValue14 = ((java.security.Key)(arg0)).getFormat();
         ((java.io.DataOutputStream)(arg1)).writeUTF((java.lang.String)(recoveredValue14));
         java.lang.String recoveredValue15 = ((java.security.Key)(arg0)).getAlgorithm();
         ((java.io.DataOutputStream)(arg1)).writeUTF((java.lang.String)(recoveredValue15));
         int recoveredValue16 = recoveredValue1.length;
         ((java.io.DataOutputStream)(arg1)).writeInt((int)(recoveredValue16));
         ((java.io.DataOutputStream)(arg1)).write((byte[])(recoveredValue1));
         return;
      }
   }

   private java.security.Key spr_u2531__u2031_(java.io.DataInputStream arg0) throws java.io.IOException {
      int recoveredValue0 = ((java.io.DataInputStream)(arg0)).read();
      int recoveredValue1 = recoveredValue0;
      java.lang.String recoveredValue2 = ((java.io.DataInputStream)(arg0)).readUTF();
      java.lang.String recoveredValue3 = recoveredValue2;
      java.lang.String recoveredValue4 = ((java.io.DataInputStream)(arg0)).readUTF();
      java.lang.String recoveredValue5 = recoveredValue4;
      int recoveredValue6 = ((java.io.DataInputStream)(arg0)).readInt();
      byte[] recoveredValue7 = new byte[recoveredValue6];
      byte[] recoveredValue8 = recoveredValue7;
      ((java.io.DataInputStream)(arg0)).readFully((byte[])(recoveredValue7));
      java.lang.String recoveredValue9 = "Se@} \u0016";
      java.lang.String recoveredValue10 = com.spire.presentation.packages.sprvzy.spr_u2156__u201C_((java.lang.String)(recoveredValue9));
      boolean recoveredValue11 = ((java.lang.String)(recoveredValue3)).equals((java.lang.Object)(recoveredValue10));
      if ((recoveredValue11 ? 1 : 0) != 0) {
         java.security.spec.PKCS8EncodedKeySpec recoveredValue13 = new java.security.spec.PKCS8EncodedKeySpec((byte[])(recoveredValue8));
         java.security.spec.PKCS8EncodedKeySpec recoveredValue14 = recoveredValue13;
         switch ((int)(recoveredValue1)) {
            case 0: {
            byte[] recoveredValue15 = (byte[])(recoveredValue8);
            looprecoveredValue16: while (true) {
               try {
                  if (!(0 != 0)) {
                     com.spire.presentation.packages.sprcom recoveredValue17 = com.spire.presentation.packages.sprcom.spr_u2531__u201C_((java.lang.Object)(recoveredValue15));
                     java.security.PrivateKey recoveredValue18 = com.spire.presentation.packages.sprsci.spr_u2590__u222F_((com.spire.presentation.packages.sprcom)(recoveredValue17));
                     return (java.security.Key)(recoveredValue18);
                  }
                  byte[] recoveredValue19 = (byte[])(recoveredValue15);
                  recoveredValue15 = recoveredValue19;
                  continue looprecoveredValue16;
               } catch (java.lang.Exception recoveredValue20) {
                  java.io.IOException recoveredValue30 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("y1_,L=U&Ri_;Y(H R.\u001c\"Y0\u0006i"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue20)).toString())))))).toString())));
                  throw recoveredValue30;
               }
            }
            }
            case 1: {
            try {
               com.spire.presentation.packages.sprvhm recoveredValue31 = com.spire.presentation.packages.sprvhm.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
               java.security.PublicKey recoveredValue32 = com.spire.presentation.packages.sprsci.spr_u2440__u222F_((com.spire.presentation.packages.sprvhm)(recoveredValue31));
               return (java.security.Key)(recoveredValue32);
            } catch (java.lang.Exception recoveredValue33) {
               java.io.IOException recoveredValue43 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("y1_,L=U&Ri_;Y(H R.\u001c\"Y0\u0006i"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue33)).toString())))))).toString())));
               throw recoveredValue43;
            }
            }
            case 2: {
            try {
               com.spire.presentation.packages.sprrr recoveredValue44 = ((com.spire.presentation.packages.sproaj)(this)).spr_u2020_;
               javax.crypto.SecretKeyFactory recoveredValue45 = ((com.spire.presentation.packages.sprrr)(recoveredValue44)).spr_u25CD__uFEFF__u2014_((java.lang.String)(recoveredValue5));
               javax.crypto.SecretKey recoveredValue46 = ((javax.crypto.SecretKeyFactory)(recoveredValue45)).generateSecret((java.security.spec.KeySpec)(recoveredValue14));
               return (java.security.Key)(recoveredValue46);
            } catch (java.lang.Exception recoveredValue47) {
               java.io.IOException recoveredValue57 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("y1_,L=U&Ri_;Y(H R.\u001c\"Y0\u0006i"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue47)).toString())))))).toString())));
               throw recoveredValue57;
            }
            }
            default: {
            try {
               java.io.IOException recoveredValue69 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("\u0002Y0\u001c=E9Yi"))))))))).append((int)(recoveredValue1))))).append((java.lang.String)((com.spire.presentation.packages.sprvzy.spr_u2156__u201C_((java.lang.String)(("#@lZ#\\fMlImGpKg\u000f"))))))))).toString())));
               throw recoveredValue69;
            } catch (java.lang.Exception recoveredValue70) {
               java.io.IOException recoveredValue80 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("y1_,L=U&Ri_;Y(H R.\u001c\"Y0\u0006i"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue70)).toString())))))).toString())));
               throw recoveredValue80;
            }
            }
         }
      } else {
         java.lang.String recoveredValue81 = "\u0019w\noq";
         java.lang.String recoveredValue82 = com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(recoveredValue81));
         boolean recoveredValue83 = ((java.lang.String)(recoveredValue3)).equals((java.lang.Object)(recoveredValue82));
         if ((recoveredValue83 ? 1 : 0) == 0) {
            java.lang.String recoveredValue84 = "v-\u001b3\u0017";
            java.lang.String recoveredValue85 = com.spire.presentation.packages.sprvzy.spr_u2156__u201C_((java.lang.String)(recoveredValue84));
            boolean recoveredValue86 = ((java.lang.String)(recoveredValue3)).equals((java.lang.Object)(recoveredValue85));
            if ((recoveredValue86 ? 1 : 0) != 0) {
               java.security.spec.X509EncodedKeySpec recoveredValue88 = new java.security.spec.X509EncodedKeySpec((byte[])(recoveredValue8));
               java.security.spec.X509EncodedKeySpec recoveredValue89 = recoveredValue88;
               switch ((int)(recoveredValue1)) {
                  case 0: {
                  byte[] recoveredValue90 = (byte[])(recoveredValue8);
                  looprecoveredValue91: while (true) {
                     try {
                        if (!(0 != 0)) {
                           com.spire.presentation.packages.sprcom recoveredValue92 = com.spire.presentation.packages.sprcom.spr_u2531__u201C_((java.lang.Object)(recoveredValue90));
                           java.security.PrivateKey recoveredValue93 = com.spire.presentation.packages.sprsci.spr_u2590__u222F_((com.spire.presentation.packages.sprcom)(recoveredValue92));
                           return (java.security.Key)(recoveredValue93);
                        }
                        byte[] recoveredValue94 = (byte[])(recoveredValue90);
                        recoveredValue90 = recoveredValue94;
                        continue looprecoveredValue91;
                     } catch (java.lang.Exception recoveredValue95) {
                        java.io.IOException recoveredValue105 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("y1_,L=U&Ri_;Y(H R.\u001c\"Y0\u0006i"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue95)).toString())))))).toString())));
                        throw recoveredValue105;
                     }
                  }
                  }
                  case 1: {
                  try {
                     com.spire.presentation.packages.sprvhm recoveredValue106 = com.spire.presentation.packages.sprvhm.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
                     java.security.PublicKey recoveredValue107 = com.spire.presentation.packages.sprsci.spr_u2440__u222F_((com.spire.presentation.packages.sprvhm)(recoveredValue106));
                     return (java.security.Key)(recoveredValue107);
                  } catch (java.lang.Exception recoveredValue108) {
                     java.io.IOException recoveredValue118 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("y1_,L=U&Ri_;Y(H R.\u001c\"Y0\u0006i"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue108)).toString())))))).toString())));
                     throw recoveredValue118;
                  }
                  }
                  case 2: {
                  try {
                     com.spire.presentation.packages.sprrr recoveredValue119 = ((com.spire.presentation.packages.sproaj)(this)).spr_u2020_;
                     javax.crypto.SecretKeyFactory recoveredValue120 = ((com.spire.presentation.packages.sprrr)(recoveredValue119)).spr_u25CD__uFEFF__u2014_((java.lang.String)(recoveredValue5));
                     javax.crypto.SecretKey recoveredValue121 = ((javax.crypto.SecretKeyFactory)(recoveredValue120)).generateSecret((java.security.spec.KeySpec)(recoveredValue89));
                     return (java.security.Key)(recoveredValue121);
                  } catch (java.lang.Exception recoveredValue122) {
                     java.io.IOException recoveredValue132 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("y1_,L=U&Ri_;Y(H R.\u001c\"Y0\u0006i"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue122)).toString())))))).toString())));
                     throw recoveredValue132;
                  }
                  }
                  default: {
                  try {
                     java.io.IOException recoveredValue144 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("\u0002Y0\u001c=E9Yi"))))))))).append((int)(recoveredValue1))))).append((java.lang.String)((com.spire.presentation.packages.sprvzy.spr_u2156__u201C_((java.lang.String)(("#@lZ#\\fMlImGpKg\u000f"))))))))).toString())));
                     throw recoveredValue144;
                  } catch (java.lang.Exception recoveredValue145) {
                     java.io.IOException recoveredValue155 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("y1_,L=U&Ri_;Y(H R.\u001c\"Y0\u0006i"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue145)).toString())))))).toString())));
                     throw recoveredValue155;
                  }
                  }
               }
            } else {
               java.lang.String recoveredValue156 = "d|\fp";
               java.lang.String recoveredValue157 = com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(recoveredValue156));
               boolean recoveredValue158 = ((java.lang.String)(recoveredValue3)).equals((java.lang.Object)(recoveredValue157));
               if ((recoveredValue158 ? 1 : 0) == 0) {
                  java.lang.String recoveredValue159 = "|By";
                  java.lang.String recoveredValue160 = com.spire.presentation.packages.sprvzy.spr_u2156__u201C_((java.lang.String)(recoveredValue159));
                  boolean recoveredValue161 = ((java.lang.String)(recoveredValue3)).equals((java.lang.Object)(recoveredValue160));
                  if (!((recoveredValue161 ? 1 : 0) == 0)) {
                     javax.crypto.spec.SecretKeySpec recoveredValue163 = new javax.crypto.spec.SecretKeySpec((byte[])(recoveredValue8), (java.lang.String)(recoveredValue5));
                     return (java.security.Key)(recoveredValue163);
                  }
                  java.io.IOException recoveredValue175 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("\u0002Y0\u001c/S;Q(Hi"))))))))).append((java.lang.String)(recoveredValue3))))).append((java.lang.String)((com.spire.presentation.packages.sprvzy.spr_u2156__u201C_((java.lang.String)(("#@lZ#\\fMlImGpKg\u000f"))))))))).toString())));
                  throw recoveredValue175;
               } else {
                  java.security.spec.X509EncodedKeySpec recoveredValue177 = new java.security.spec.X509EncodedKeySpec((byte[])(recoveredValue8));
                  java.security.spec.X509EncodedKeySpec recoveredValue178 = recoveredValue177;
                  switch ((int)(recoveredValue1)) {
                     case 0: {
                     byte[] recoveredValue179 = (byte[])(recoveredValue8);
                     looprecoveredValue180: while (true) {
                        try {
                           if (!(0 != 0)) {
                              com.spire.presentation.packages.sprcom recoveredValue181 = com.spire.presentation.packages.sprcom.spr_u2531__u201C_((java.lang.Object)(recoveredValue179));
                              java.security.PrivateKey recoveredValue182 = com.spire.presentation.packages.sprsci.spr_u2590__u222F_((com.spire.presentation.packages.sprcom)(recoveredValue181));
                              return (java.security.Key)(recoveredValue182);
                           }
                           byte[] recoveredValue183 = (byte[])(recoveredValue179);
                           recoveredValue179 = recoveredValue183;
                           continue looprecoveredValue180;
                        } catch (java.lang.Exception recoveredValue184) {
                           java.io.IOException recoveredValue194 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("y1_,L=U&Ri_;Y(H R.\u001c\"Y0\u0006i"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue184)).toString())))))).toString())));
                           throw recoveredValue194;
                        }
                     }
                     }
                     case 1: {
                     try {
                        com.spire.presentation.packages.sprvhm recoveredValue195 = com.spire.presentation.packages.sprvhm.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
                        java.security.PublicKey recoveredValue196 = com.spire.presentation.packages.sprsci.spr_u2440__u222F_((com.spire.presentation.packages.sprvhm)(recoveredValue195));
                        return (java.security.Key)(recoveredValue196);
                     } catch (java.lang.Exception recoveredValue197) {
                        java.io.IOException recoveredValue207 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("y1_,L=U&Ri_;Y(H R.\u001c\"Y0\u0006i"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue197)).toString())))))).toString())));
                        throw recoveredValue207;
                     }
                     }
                     case 2: {
                     try {
                        com.spire.presentation.packages.sprrr recoveredValue208 = ((com.spire.presentation.packages.sproaj)(this)).spr_u2020_;
                        javax.crypto.SecretKeyFactory recoveredValue209 = ((com.spire.presentation.packages.sprrr)(recoveredValue208)).spr_u25CD__uFEFF__u2014_((java.lang.String)(recoveredValue5));
                        javax.crypto.SecretKey recoveredValue210 = ((javax.crypto.SecretKeyFactory)(recoveredValue209)).generateSecret((java.security.spec.KeySpec)(recoveredValue178));
                        return (java.security.Key)(recoveredValue210);
                     } catch (java.lang.Exception recoveredValue211) {
                        java.io.IOException recoveredValue221 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("y1_,L=U&Ri_;Y(H R.\u001c\"Y0\u0006i"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue211)).toString())))))).toString())));
                        throw recoveredValue221;
                     }
                     }
                     default: {
                     try {
                        java.io.IOException recoveredValue233 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("\u0002Y0\u001c=E9Yi"))))))))).append((int)(recoveredValue1))))).append((java.lang.String)((com.spire.presentation.packages.sprvzy.spr_u2156__u201C_((java.lang.String)(("#@lZ#\\fMlImGpKg\u000f"))))))))).toString())));
                        throw recoveredValue233;
                     } catch (java.lang.Exception recoveredValue234) {
                        java.io.IOException recoveredValue244 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("y1_,L=U&Ri_;Y(H R.\u001c\"Y0\u0006i"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue234)).toString())))))).toString())));
                        throw recoveredValue244;
                     }
                     }
                  }
               }
            }
         } else {
            java.security.spec.PKCS8EncodedKeySpec recoveredValue246 = new java.security.spec.PKCS8EncodedKeySpec((byte[])(recoveredValue8));
            java.security.spec.PKCS8EncodedKeySpec recoveredValue247 = recoveredValue246;
            switch ((int)(recoveredValue1)) {
               case 0: {
               byte[] recoveredValue248 = (byte[])(recoveredValue8);
               looprecoveredValue249: while (true) {
                  try {
                     if (!(0 != 0)) {
                        com.spire.presentation.packages.sprcom recoveredValue250 = com.spire.presentation.packages.sprcom.spr_u2531__u201C_((java.lang.Object)(recoveredValue248));
                        java.security.PrivateKey recoveredValue251 = com.spire.presentation.packages.sprsci.spr_u2590__u222F_((com.spire.presentation.packages.sprcom)(recoveredValue250));
                        return (java.security.Key)(recoveredValue251);
                     }
                     byte[] recoveredValue252 = (byte[])(recoveredValue248);
                     recoveredValue248 = recoveredValue252;
                     continue looprecoveredValue249;
                  } catch (java.lang.Exception recoveredValue253) {
                     java.io.IOException recoveredValue263 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("y1_,L=U&Ri_;Y(H R.\u001c\"Y0\u0006i"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue253)).toString())))))).toString())));
                     throw recoveredValue263;
                  }
               }
               }
               case 1: {
               try {
                  com.spire.presentation.packages.sprvhm recoveredValue264 = com.spire.presentation.packages.sprvhm.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
                  java.security.PublicKey recoveredValue265 = com.spire.presentation.packages.sprsci.spr_u2440__u222F_((com.spire.presentation.packages.sprvhm)(recoveredValue264));
                  return (java.security.Key)(recoveredValue265);
               } catch (java.lang.Exception recoveredValue266) {
                  java.io.IOException recoveredValue276 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("y1_,L=U&Ri_;Y(H R.\u001c\"Y0\u0006i"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue266)).toString())))))).toString())));
                  throw recoveredValue276;
               }
               }
               case 2: {
               try {
                  com.spire.presentation.packages.sprrr recoveredValue277 = ((com.spire.presentation.packages.sproaj)(this)).spr_u2020_;
                  javax.crypto.SecretKeyFactory recoveredValue278 = ((com.spire.presentation.packages.sprrr)(recoveredValue277)).spr_u25CD__uFEFF__u2014_((java.lang.String)(recoveredValue5));
                  javax.crypto.SecretKey recoveredValue279 = ((javax.crypto.SecretKeyFactory)(recoveredValue278)).generateSecret((java.security.spec.KeySpec)(recoveredValue247));
                  return (java.security.Key)(recoveredValue279);
               } catch (java.lang.Exception recoveredValue280) {
                  java.io.IOException recoveredValue290 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("y1_,L=U&Ri_;Y(H R.\u001c\"Y0\u0006i"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue280)).toString())))))).toString())));
                  throw recoveredValue290;
               }
               }
               default: {
               try {
                  java.io.IOException recoveredValue302 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("\u0002Y0\u001c=E9Yi"))))))))).append((int)(recoveredValue1))))).append((java.lang.String)((com.spire.presentation.packages.sprvzy.spr_u2156__u201C_((java.lang.String)(("#@lZ#\\fMlImGpKg\u000f"))))))))).toString())));
                  throw recoveredValue302;
               } catch (java.lang.Exception recoveredValue303) {
                  java.io.IOException recoveredValue313 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwlb.spr_u2156__u201C_((java.lang.String)(("y1_,L=U&Ri_;Y(H R.\u001c\"Y0\u0006i"))))))))).append((java.lang.String)((((java.lang.Exception)(recoveredValue303)).toString())))))).toString())));
                  throw recoveredValue313;
               }
               }
            }
         }
      }
   }
}
