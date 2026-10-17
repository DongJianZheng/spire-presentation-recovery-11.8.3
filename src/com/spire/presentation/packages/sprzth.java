package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbcm;
import com.spire.presentation.packages.sprbdd;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprdzh;
import com.spire.presentation.packages.spregm;
import com.spire.presentation.packages.sprfam;
import com.spire.presentation.packages.sprfqe;
import com.spire.presentation.packages.sprfvg;
import com.spire.presentation.packages.sprgbf;
import com.spire.presentation.packages.sprhgm;
import com.spire.presentation.packages.sprigm;
import com.spire.presentation.packages.sprkdm;
import com.spire.presentation.packages.sprkkm;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sprkph;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprml;
import com.spire.presentation.packages.sprmuh;
import com.spire.presentation.packages.sprnbm;
import com.spire.presentation.packages.sprndm;
import com.spire.presentation.packages.sprnqm;
import com.spire.presentation.packages.sprof;
import com.spire.presentation.packages.sprow;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpen;
import com.spire.presentation.packages.sprrdm;
import com.spire.presentation.packages.sprrzm;
import com.spire.presentation.packages.sprsci;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprtlj;
import com.spire.presentation.packages.spruaf;
import com.spire.presentation.packages.sprunm;
import com.spire.presentation.packages.sprupm;
import com.spire.presentation.packages.spruu;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprxxy;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Security;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

/** @deprecated */
public class sprzth extends X509Certificate implements sprof {
   private sprof spr_u2018_ = new sprtlj();
   private boolean[] spr_u2020_;
   private sprndm spr_u2026_;
   private int spr_u203C_;
   private boolean spr_u201D_;
   private sprbcm spr_u2031_;

   @Override
   public byte[] getSignature() {
      return this.spr_u2026_.spr_u2046_/* $VF was: spr⁆ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
   }

   @Override
   public Collection getSubjectAlternativeNames() throws CertificateParsingException {
      return spr_u2030__u201C_/* $VF was: spr‰“ */(this.spr_u2521__u2030_/* $VF was: spr┡‰ */(sprrdm.spr_u00A7_.spr_u2539__u2018_/* $VF was: spr┹‘ */()));
   }

   @Override
   public Collection getIssuerAlternativeNames() throws CertificateParsingException {
      return spr_u2030__u201C_/* $VF was: spr‰“ */(this.spr_u2521__u2030_/* $VF was: spr┡‰ */(sprrdm.spr_u201D_.spr_u2539__u2018_/* $VF was: spr┹‘ */()));
   }

   @Override
   public int getBasicConstraints() {
      if (this.spr_u2031_ != null && this.spr_u2031_.spr_u2578__u21C7_/* $VF was: spr╸⇇ */()) {
         sprktm sprktm;
         return (sprktm = this.spr_u2031_.spr_u252B__u2500_/* $VF was: spr┫─ */()) == null ? Integer.MAX_VALUE : sprktm.spr_u253B__u2500_/* $VF was: spr┻─ */();
      } else {
         return -1;
      }
   }

   @Override
   public BigInteger getSerialNumber() {
      return this.spr_u2026_.spr_u00AC_/* $VF was: spr¬ */().spr_u2540_/* $VF was: spr╀ */();
   }

   @Override
   public byte[] getEncoded() throws CertificateEncodingException {
      try {
         return this.spr_u2026_.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new CertificateEncodingException(ioexception.toString());
      }
   }

   @Override
   public X500Principal getSubjectX500Principal() {
      try {
         return new X500Principal(this.spr_u2026_.spr_u2019__u203B_/* $VF was: spr’※ */().spr_u2018_/* $VF was: spr‘ */());
      } catch (IOException ioexception) {
         throw new IllegalStateException(sprxxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f7rqhvy8\u007f9x3<?o%i3nvX\u0018"));
      }
   }

   @Override
   public boolean[] getSubjectUniqueID() {
      sprgbf sprgbf;
      if ((sprgbf = this.spr_u2026_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u2120__u21AE_/* $VF was: spr℠↮ */()) != null) {
         byte[] abyte;
         boolean[] aboolean1 = new boolean[(abyte = sprgbf.spr_u00A7__u00AC_/* $VF was: spr§¬ */()).length * 8 - sprgbf.spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */()];
         boolean flag = true;
         boolean[] aboolean = aboolean1;

         int i;
         for (int j = i = 0; j != aboolean.length; j = ++i) {
            aboolean[i] = (abyte[i / 8] & 128 >>> i % 8) != 0;
         }

         return aboolean;
      } else {
         return null;
      }
   }

   @Override
   public synchronized int hashCode() {
      boolean recoveredValue0 = this.spr_u201D_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         int recoveredValue1 = this.spr_u203C_;
         return (int)(recoveredValue1);
      } else {
         int recoveredValue2 = this.spr_u257C__u2030_();
         this.spr_u203C_ = recoveredValue2;
         this.spr_u201D_ = ((1 & 1) != 0);
         int recoveredValue3 = this.spr_u203C_;
         return (int)(recoveredValue3);
      }
   }

   @Override
   public byte[] getSigAlgParams() {
      if (this.spr_u2026_.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u25D1_/* $VF was: spr◑ */() != null) {
         try {
            return this.spr_u2026_.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u25D1_/* $VF was: spr◑ */().spr_u201C_/* $VF was: spr“ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
         } catch (IOException ioexception) {
            return null;
         }
      } else {
         return null;
      }
   }

   @Override
   public final void verify(PublicKey publickey, String s) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
      String s1 = sprkph.spr_u2528__u2327_/* $VF was: spr┨⌧ */(this.spr_u2026_.spr_u2518__u203B_/* $VF was: spr┘※ */());
      Signature signature;
      sprzth sprzth;
      if (s != null) {
         signature = Signature.getInstance(s1, s);
         sprzth = this;
      } else {
         signature = Signature.getInstance(s1);
         sprzth = this;
      }

      sprzth.spr_u257E__u2030_/* $VF was: spr╾‰ */(publickey, signature);
   }

   @Override
   public Principal getSubjectDN() {
      return new sprdzh(this.spr_u2026_.spr_u2019__u203B_/* $VF was: spr’※ */());
   }

   @Override
   public void checkValidity() throws CertificateExpiredException, CertificateNotYetValidException {
      this.checkValidity(new Date());
   }

   @Override
   public boolean[] getKeyUsage() {
      return this.spr_u2020_;
   }

   @Override
   public String getSigAlgOID() {
      return this.spr_u2026_.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }

   @Override
   public void checkValidity(Date date) throws CertificateExpiredException, CertificateNotYetValidException {
      if (date.getTime() > this.getNotAfter().getTime()) {
         throw new CertificateExpiredException(
            new StringBuilder()
               .insert(0, sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007!\u00160\r\"\r'\u00050\u0001d\u0001<\u0014-\u0016!\u0000d\u000b*D"))
               .append(this.spr_u2026_.spr_u3180__u21A0_/* $VF was: sprㆀ↠ */().spr_u215E__u21A0_/* $VF was: spr⅞↠ */())
               .toString()
         );
      }

      if (date.getTime() < this.getNotBefore().getTime()) {
         throw new CertificateNotYetValidException(
            new StringBuilder()
               .insert(0, sprxxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("5y$h?z?\u007f7h3<8s\"< }:u2<\"u:pv"))
               .append(this.spr_u2026_.spr_u215C__u21A0_/* $VF was: spr⅜↠ */().spr_u215E__u21A0_/* $VF was: spr⅞↠ */())
               .toString()
         );
      }
   }

   @Override
   public sprco spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem sprlem) {
      return this.spr_u2018_.spr_u25CD__u2013_/* $VF was: spr◍– */(sprlem);
   }

   @Override
   public final void verify(PublicKey publickey, Provider provider) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
      String s = sprkph.spr_u2528__u2327_/* $VF was: spr┨⌧ */(this.spr_u2026_.spr_u2518__u203B_/* $VF was: spr┘※ */());
      Signature signature;
      sprzth sprzth;
      if (provider != null) {
         signature = Signature.getInstance(s, provider);
         sprzth = this;
      } else {
         signature = Signature.getInstance(s);
         sprzth = this;
      }

      sprzth.spr_u257E__u2030_/* $VF was: spr╾‰ */(publickey, signature);
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u2018_.spr_u2109_/* $VF was: spr℉ */();
   }

   @Override
   public PublicKey getPublicKey() {
      try {
         return sprsci.spr_u2440__u222F_/* $VF was: spr⑀∯ */(this.spr_u2026_.spr_u2503__u203B_/* $VF was: spr┃※ */());
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public Principal getIssuerDN() {
      return new sprdzh(this.spr_u2026_.spr_u2022_/* $VF was: spr• */());
   }

   @Override
   public final void verify(PublicKey publickey) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
      String s = sprkph.spr_u2528__u2327_/* $VF was: spr┨⌧ */(this.spr_u2026_.spr_u2518__u203B_/* $VF was: spr┘※ */());

      Signature signature;
      sprzth sprzth;
      label14: {
         try {
            signature = Signature.getInstance(s, "BC");
         } catch (Exception exception) {
            signature = Signature.getInstance(s);
            sprzth = this;
            break label14;
         }

         sprzth = this;
      }

      sprzth.spr_u257E__u2030_/* $VF was: spr╾‰ */(publickey, signature);
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      stringbuffer.append(sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("Dd?t9dDdDdDdDd2!\u00167\r+\n~D")).append(this.getVersion()).append(s);
      stringbuffer.append(sprxxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("v<v<v<v<vO3n?}:R#q4y$&v")).append(this.getSerialNumber()).append(s);
      stringbuffer.append(sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("DdDdDdDdDdDdD\r\u00177\u0011!\u0016\u0000*~D")).append(this.getIssuerDN()).append(s);
      stringbuffer.append(sprxxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("v<v<v<v<v<vO\"}$hvX7h3&v")).append(this.getNotBefore()).append(s);
      stringbuffer.append(sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("DdDdDdDdDdD\u0002\r*\u0005(D\u0000\u00050\u0001~D")).append(this.getNotAfter()).append(s);
      stringbuffer.append(sprxxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("v<v<v<v<v<v<\u0005i4v3\u007f\"X\u0018&v")).append(this.getSubjectDN()).append(s);
      stringbuffer.append(sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("DdDdDdDdDdD\u0014\u0011&\b-\u0007d/!\u001d~D")).append(this.getPublicKey()).append(s);
      stringbuffer.append(sprxxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("v<\u0005u1r7h#n3<\u0017p1s$u\"t;&v")).append(this.getSigAlgName()).append(s);
      byte[] abyte = this.getSignature();
      stringbuffer.append(sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("DdDdDdDdDdDd7-\u0003*\u00050\u00116\u0001~D"))
         .append(new String(sprfqe.spr_u233B__u201D_/* $VF was: spr⌻” */(abyte, 0, 20)))
         .append(s);
      byte b0 = 20;

      for (byte b1 = b0; b1 < abyte.length; b1 = b0) {
         if (b0 < abyte.length - 20) {
            stringbuffer.append(sprxxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("v<v<v<v<v<v<v<v<v<v<v<v"))
               .append(new String(sprfqe.spr_u233B__u201D_/* $VF was: spr⌻” */(abyte, b0, 20)))
               .append(s);
         } else {
            stringbuffer.append(sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("DdDdDdDdDdDdDdDdDdDdDdD"))
               .append(new String(sprfqe.spr_u233B__u201D_/* $VF was: spr⌻” */(abyte, b0, abyte.length - b0)))
               .append(s);
         }

         b0 += 20;
      }

      sprhgm sprhgm;
      if ((sprhgm = this.spr_u2026_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u25A1__u201D_/* $VF was: spr□” */()) != null) {
         Enumeration enumeration;
         if ((enumeration = sprhgm.spr_u201C__u21C7_/* $VF was: spr“⇇ */()).hasMoreElements()) {
            stringbuffer.append(sprxxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("<v<v<v<\u0013d\"y8o?s8ol<\\"));
         }

         while (enumeration.hasMoreElements()) {
            sprlem sprlem = (sprlem)enumeration.nextElement();
            sprrdm sprrdm;
            if ((sprrdm = sprhgm.spr_u2550__u222D_/* $VF was: spr═∭ */(sprlem)).spr_u2512__u21AE_/* $VF was: spr┒↮ */() != null) {
               byte[] abyte1 = sprrdm.spr_u2512__u21AE_/* $VF was: spr┒↮ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
               sprrzm sprrzm = new sprrzm(abyte1);
               stringbuffer.append(sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("dDdDdDdDdDdDdDdDdDdDdDd\u00076\r0\r'\u0005(L"))
                  .append(sprrdm.spr_u2013__u21C7_/* $VF was: spr–⇇ */())
                  .append(sprxxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("5v"));

               try {
                  if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrdm.spr_u232C_)) {
                     stringbuffer.append(sprbcm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */())).append(s);
                  } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrdm.spr_u2013_)) {
                     stringbuffer.append(sprfam.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */())).append(s);
                  } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprow.spr_u00AC_)) {
                     stringbuffer.append(new sprunm((sprgbf)sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */())).append(s);
                  } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprow.spr_u232B_)) {
                     stringbuffer.append(new sprnqm((sprupm)sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */())).append(s);
                  } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprow.spr_u2023_)) {
                     stringbuffer.append(new sprkkm((sprupm)sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */())).append(s);
                  } else {
                     stringbuffer.append(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                     stringbuffer.append(sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("D2\u0005(\u0011!DyD"))
                        .append(spregm.spr_u251D__u21C7_/* $VF was: spr┝⇇ */(sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()))
                        .append(s);
                  }
               } catch (Exception exception) {
                  stringbuffer.append(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                  stringbuffer.append(sprxxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("vj7p#yv!v")).append(sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("NnNnN")).append(s);
               }
            } else {
               stringbuffer.append(s);
            }
         }
      }

      return stringbuffer.toString();
   }

   public sprzth(sprndm sprndm) throws CertificateParsingException {
      this.spr_u2026_ = sprndm;

      try {
         byte[] abyte;
         if ((abyte = this.spr_u2521__u2030_/* $VF was: spr┡‰ */("2.5.29.19")) != null) {
            this.spr_u2031_ = sprbcm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte));
         }
      } catch (Exception exception1) {
         throw new CertificateParsingException(
            new StringBuilder()
               .insert(0, sprxxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("5}8r9hv\u007f9r%h$i5hv^7o?\u007f\u0015s8o\"n7u8h%&v"))
               .append(exception1)
               .toString()
         );
      }

      try {
         byte[] abyte1;
         if ((abyte1 = this.spr_u2521__u2030_/* $VF was: spr┡‰ */("2.5.29.15")) != null) {
            sprgbf sprgbf;
            byte[] abyte2;
            int i = (abyte2 = (sprgbf = com.spire.presentation.packages.sprgbf.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte1))).spr_u00A7__u00AC_/* $VF was: spr§¬ */()).length * 8
               - sprgbf.spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */();
            boolean[] aboolean = new boolean[i < 9 ? 9 : i];
            boolean flag = true;
            this.spr_u2020_ = aboolean;

            int j;
            for (int k = j = 0; k != i; k = ++j) {
               this.spr_u2020_[j] = (abyte2[j / 8] & 128 >>> j % 8) != 0;
            }
         } else {
            this.spr_u2020_ = null;
         }
      } catch (Exception exception) {
         throw new CertificateParsingException(
            new StringBuilder()
               .insert(0, sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007%\n*\u000b0D'\u000b*\u00170\u00161\u00070D\u000f\u0001=17\u0005#\u0001~D"))
               .append(exception)
               .toString()
         );
      }
   }

   @Override
   public X500Principal getIssuerX500Principal() {
      try {
         return new X500Principal(this.spr_u2026_.spr_u2022_/* $VF was: spr• */().spr_u2018_/* $VF was: spr‘ */());
      } catch (IOException ioexception) {
         throw new IllegalStateException(sprxxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f7rqhvy8\u007f9x3<?o%i3nvX\u0018"));
      }
   }

   @Override
   public Date getNotBefore() {
      return this.spr_u2026_.spr_u215C__u21A0_/* $VF was: spr⅜↠ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof Certificate)) {
         return false;
      }

      Certificate certificate = (Certificate)object;

      try {
         byte[] abyte = this.getEncoded();
         byte[] abyte1 = certificate.getEncoded();
         return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(abyte, abyte1);
      } catch (CertificateEncodingException certificateencodingexception) {
         return false;
      }
   }

   @Override
   public int getVersion() {
      return this.spr_u2026_.spr_u2546__u21AE_/* $VF was: spr╆↮ */();
   }

   @Override
   public List getExtendedKeyUsage() throws CertificateParsingException {
      byte[] abyte;
      if ((abyte = this.spr_u2521__u2030_/* $VF was: spr┡‰ */("2.5.29.37")) != null) {
         try {
            sprszm sprszm = (sprszm)new sprrzm(abyte).spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
            ArrayList arraylist = new ArrayList();

            int i;
            for (int j = i = 0; j != sprszm.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
               sprco sprco = sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i);
               i++;
               arraylist.add(((sprlem)sprco).spr_u2539__u2018_/* $VF was: spr┹‘ */());
            }

            return Collections.unmodifiableList(arraylist);
         } catch (Exception exception) {
            throw new CertificateParsingException(
               sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u00016\u0016+\u0016d\u00146\u000b'\u00017\u0017-\n#D!\u001c0\u0001*\u0000!\u0000d\u000f!\u001dd\u00117\u0005#\u0001d\u0001<\u0010!\n7\r+\n"
               )
            );
         }
      } else {
         return null;
      }
   }

   @Override
   public byte[] getTBSCertificate() throws CertificateEncodingException {
      try {
         return this.spr_u2026_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new CertificateEncodingException(ioexception.toString());
      }
   }

   @Override
   public Set getCriticalExtensionOIDs() {
      if (this.getVersion() == 3) {
         HashSet hashset = new HashSet();
         sprhgm sprhgm;
         if ((sprhgm = this.spr_u2026_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u25A1__u201D_/* $VF was: spr□” */()) != null) {
            Enumeration enumeration = sprhgm.spr_u201C__u21C7_/* $VF was: spr“⇇ */();

            while (enumeration.hasMoreElements()) {
               sprlem sprlem = (sprlem)enumeration.nextElement();
               if (sprhgm.spr_u2550__u222D_/* $VF was: spr═∭ */(sprlem).spr_u2013__u21C7_/* $VF was: spr–⇇ */()) {
                  hashset.add(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
               }
            }

            return hashset;
         }
      }

      return null;
   }

   @Override
   public void spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem sprlem, sprco sprco) {
      this.spr_u2018_.spr_u215F__uFEFF__u2014_/* $VF was: spr⅟﻿— */(sprlem, sprco);
   }

   @Override
   public String getSigAlgName() {
      Provider provider;
      String s;
      if ((provider = Security.getProvider("BC")) != null
         && (s = provider.getProperty(sprxxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("]:{x]:u7oxO?{8}\"i$yx") + this.getSigAlgOID())) != null) {
         return s;
      }

      Provider[] aprovider = Security.getProviders();

      int i;
      for (int j = i = 0; j != aprovider.length; j = ++i) {
         String s1;
         if ((
               s1 = aprovider[i]
                  .getProperty(
                     new StringBuilder()
                        .insert(0, sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005\b#J\u0005\b-\u00057J\u0017\r#\n%\u00101\u0016!J"))
                        .append(this.getSigAlgOID())
                        .toString()
                  )
            )
            != null) {
            return s1;
         }
      }

      return this.getSigAlgOID();
   }

   @Override
   public boolean[] getIssuerUniqueID() {
      sprgbf sprgbf;
      if ((sprgbf = this.spr_u2026_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u253D__u21AE_/* $VF was: spr┽↮ */()) != null) {
         byte[] abyte;
         boolean[] aboolean1 = new boolean[(abyte = sprgbf.spr_u00A7__u00AC_/* $VF was: spr§¬ */()).length * 8 - sprgbf.spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */()];
         boolean flag = true;
         boolean[] aboolean = aboolean1;

         int i;
         for (int j = i = 0; j != aboolean.length; j = ++i) {
            aboolean[i] = (abyte[i / 8] & 128 >>> i % 8) != 0;
         }

         return aboolean;
      } else {
         return null;
      }
   }

   @Override
   public Set getNonCriticalExtensionOIDs() {
      if (this.getVersion() == 3) {
         HashSet hashset = new HashSet();
         sprhgm sprhgm;
         if ((sprhgm = this.spr_u2026_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u25A1__u201D_/* $VF was: spr□” */()) != null) {
            Enumeration enumeration = sprhgm.spr_u201C__u21C7_/* $VF was: spr“⇇ */();

            while (enumeration.hasMoreElements()) {
               sprlem sprlem = (sprlem)enumeration.nextElement();
               if (!sprhgm.spr_u2550__u222D_/* $VF was: spr═∭ */(sprlem).spr_u2013__u21C7_/* $VF was: spr–⇇ */()) {
                  hashset.add(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
               }
            }

            return hashset;
         }
      }

      return null;
   }

   @Override
   public boolean hasUnsupportedCriticalExtension() {
      sprhgm sprhgm;
      if (this.getVersion() == 3 && (sprhgm = this.spr_u2026_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u25A1__u201D_/* $VF was: spr□” */()) != null) {
         Enumeration enumeration = sprhgm.spr_u201C__u21C7_/* $VF was: spr“⇇ */();

         label57:
         while (true) {
            for (Enumeration enumeration1 = enumeration; enumeration1.hasMoreElements(); enumeration1 = enumeration) {
               sprlem sprlem;
               String s;
               if ((s = (sprlem = (sprlem)enumeration.nextElement()).spr_u2539__u2018_/* $VF was: spr┹‘ */()).equals(sprmuh.spr_u2018_)
                  || s.equals(sprmuh.spr_u203C_)
                  || s.equals(sprmuh.spr_u00AC_)
                  || s.equals(sprmuh.spr_u2021_)
                  || s.equals(sprmuh.spr_u00A7_)
                  || s.equals(sprmuh.spr_u2019_)
                  || s.equals(sprmuh.spr_u00B6_)
                  || s.equals(sprmuh.spr_u2031_)
                  || s.equals(sprmuh.spr_u2046_)
                  || s.equals(sprmuh.spr_u2122_)) {
                  continue label57;
               }

               if (!s.equals(sprmuh.spr_u203B_)) {
                  if (sprhgm.spr_u2550__u222D_/* $VF was: spr═∭ */(sprlem).spr_u2013__u21C7_/* $VF was: spr–⇇ */()) {
                     return true;
                  }
                  continue label57;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   public Date getNotAfter() {
      return this.spr_u2026_.spr_u3180__u21A0_/* $VF was: sprㆀ↠ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
   }

   @Override
   public byte[] getExtensionValue(String s) {
      sprhgm sprhgm;
      sprrdm sprrdm;
      if ((sprhgm = this.spr_u2026_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u25A1__u201D_/* $VF was: spr□” */()) != null
         && (sprrdm = sprhgm.spr_u2550__u222D_/* $VF was: spr═∭ */(new sprlem(s))) != null) {
         try {
            return sprrdm.spr_u2512__u21AE_/* $VF was: spr┒↮ */().spr_u2018_/* $VF was: spr‘ */();
         } catch (Exception exception) {
            throw new IllegalStateException(
               new StringBuilder().insert(0, sprxxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("y$n9nvl7n%u8{v")).append(exception.toString()).toString()
            );
         }
      } else {
         return null;
      }
   }

   private byte[] spr_u2521__u2030_(String arg0) {
      sprhgm var2;
      sprrdm var3;
      return (var2 = this.spr_u2026_.spr_u232D__u21AE_().spr_u25A1__u201D_()) != null && (var3 = var2.spr_u2550__u222D_(new sprlem(arg0))) != null ? var3.spr_u2512__u21AE_().spr_u222D__u21C6_() : null;
   }

   private static /* synthetic */ Collection spr_u2030__u201C_(byte[] arg0) throws CertificateParsingException {
        if (arg0 == null) {
            return null;
        }
        try {
            Enumeration enumeration;
            ArrayList arrayList = new ArrayList();
            Enumeration enumeration2 = enumeration = sprszm.spr_u2531__u201C_((Object)arg0).spr_u2532__u222B_();
            block11: while (enumeration2.hasMoreElements()) {
                ArrayList arrayList2;
                sprigm sprigm2 = sprigm.spr_u2531__u201C_(enumeration.nextElement());
                ArrayList<Object> arrayList3 = new ArrayList<Object>();
                sprigm sprigm3 = sprigm2;
                arrayList3.add(spruaf.spr_u2449__u201D_((int)sprigm3.spr_u2502__uFEFF__u2014_()));
                switch (sprigm3.spr_u2502__uFEFF__u2014_()) {
                    case 0: 
                    case 3: 
                    case 5: {
                        arrayList3.add(sprigm2.spr_u2018_());
                        arrayList2 = arrayList;
                        break;
                    }
                    case 4: {
                        arrayList3.add(sprnbm.spr_u2531__u2500_((spruu)sprkdm.spr_u233A_, (Object)sprigm2.spr_u232D__uFEFF__u2014_()).toString());
                        arrayList2 = arrayList;
                        break;
                    }
                    case 1: 
                    case 2: 
                    case 6: {
                        arrayList3.add(((sprml)sprigm2.spr_u232D__uFEFF__u2014_()).spr_u2327_());
                        arrayList2 = arrayList;
                        break;
                    }
                    case 8: {
                        arrayList3.add(sprlem.spr_u2531__u201C_((Object)sprigm2.spr_u232D__uFEFF__u2014_()).spr_u2539__u2018_());
                        arrayList2 = arrayList;
                        break;
                    }
                    case 7: {
                        String string;
                        byte[] byArray = sprfvg.spr_u2531__u201C_((Object)sprigm2.spr_u232D__uFEFF__u2014_()).spr_u222D__u21C6_();
                        try {
                            string = InetAddress.getByAddress(byArray).getHostAddress();
                        }
                        catch (UnknownHostException unknownHostException) {
                            enumeration2 = enumeration;
                            continue block11;
                        }
                        arrayList3.add(string);
                        arrayList2 = arrayList;
                        break;
                    }
                    default: {
                        throw new IOException(new StringBuilder().insert(0, sprbdd.spr_u2156__u201C_((String)"\u0006\u0005 D0\u0005#D*\u0011)\u0006!\u0016~D")).append(sprigm2.spr_u2502__uFEFF__u2014_()).toString());
                    }
                }
                arrayList2.add(Collections.unmodifiableList(arrayList3));
                enumeration2 = enumeration;
            }
            if (arrayList.size() == 0) {
                return null;
            }
            return Collections.unmodifiableCollection(arrayList);
        }
        catch (Exception exception) {
            throw new CertificateParsingException(exception.getMessage());
        }
    }


       private void spr_u257E__u2030_(java.security.PublicKey arg0, java.security.Signature arg1) throws java.security.cert.CertificateException, java.security.NoSuchAlgorithmException, java.security.SignatureException, java.security.InvalidKeyException {
      com.spire.presentation.packages.sprndm recoveredValue0 = ((com.spire.presentation.packages.sprzth)(this)).spr_u2026_;
      com.spire.presentation.packages.sprddm recoveredValue1 = ((com.spire.presentation.packages.sprndm)(recoveredValue0)).spr_u2518__u203B_();
      com.spire.presentation.packages.sprndm recoveredValue2 = ((com.spire.presentation.packages.sprzth)(this)).spr_u2026_;
      com.spire.presentation.packages.sprdzl recoveredValue3 = ((com.spire.presentation.packages.sprndm)(recoveredValue2)).spr_u232D__u21AE_();
      com.spire.presentation.packages.sprddm recoveredValue4 = ((com.spire.presentation.packages.sprdzl)(recoveredValue3)).spr_u2046_();
      boolean recoveredValue5 = this.spr_u222D__u233C_((com.spire.presentation.packages.sprddm)(recoveredValue1), (com.spire.presentation.packages.sprddm)(recoveredValue4));
      if (!((recoveredValue5 ? 1 : 0) != 0)) {
         java.security.cert.CertificateException recoveredValue9 = new java.security.cert.CertificateException((java.lang.String)((com.spire.presentation.packages.sprxxy.spr_u2156__u201C_((java.lang.String)(("o?{8}\"i$yv}:{9n?h>qvu8<\u0002^\u0005<5y$hvr9hvo7q3<7ovs#h3nv\u007f3n\""))))));
         throw recoveredValue9;
      }
      com.spire.presentation.packages.sprndm recoveredValue10 = ((com.spire.presentation.packages.sprzth)(this)).spr_u2026_;
      com.spire.presentation.packages.sprddm recoveredValue11 = ((com.spire.presentation.packages.sprndm)(recoveredValue10)).spr_u2518__u203B_();
      com.spire.presentation.packages.sprco recoveredValue12 = ((com.spire.presentation.packages.sprddm)(recoveredValue11)).spr_u25D1_();
      com.spire.presentation.packages.sprco recoveredValue13 = recoveredValue12;
      com.spire.presentation.packages.sprkph.spr_u21C6__u233C_((java.security.Signature)(arg1), (com.spire.presentation.packages.sprco)(recoveredValue13));
      ((java.security.Signature)(arg1)).initVerify((java.security.PublicKey)(arg0));
      byte[] recoveredValue14 = ((com.spire.presentation.packages.sprzth)(this)).getTBSCertificate();
      ((java.security.Signature)(arg1)).update((byte[])(recoveredValue14));
      byte[] recoveredValue15 = ((com.spire.presentation.packages.sprzth)(this)).getSignature();
      boolean recoveredValue16 = ((java.security.Signature)(arg1)).verify((byte[])(recoveredValue15));
      if (!((recoveredValue16 ? 1 : 0) != 0)) {
         java.security.SignatureException recoveredValue20 = new java.security.SignatureException((java.lang.String)((com.spire.presentation.packages.sprbdd.spr_u2156__u201C_((java.lang.String)(("\u0007!\u00160\r\"\r'\u00050\u0001d\u0000+\u00017D*\u000b0D2\u00016\r\"\u001dd\u0013-\u0010,D7\u00114\u0014(\r!\u0000d\u000f!\u001d"))))));
         throw recoveredValue20;
      }
      return;
   }

   private boolean spr_u222D__u233C_(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sprddm arg1) {
      com.spire.presentation.packages.sprlem recoveredValue0 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u250F_();
      com.spire.presentation.packages.sprlem recoveredValue1 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u250F_();
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprlem)(recoveredValue0)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue1));
      if ((recoveredValue2 ? 1 : 0) != 0) {
         com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_();
         if (recoveredValue3 != null) {
            com.spire.presentation.packages.sprco recoveredValue4 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u25D1_();
            if (recoveredValue4 != null) {
               com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_();
               com.spire.presentation.packages.sprco recoveredValue6 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u25D1_();
               boolean recoveredValue7 = ((java.lang.Object)(recoveredValue5)).equals((java.lang.Object)(recoveredValue6));
               return recoveredValue7;
            } else {
               com.spire.presentation.packages.sprco recoveredValue8 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_();
               if (recoveredValue8 == null) {
                  return ((1 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprco recoveredValue9 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_();
                  com.spire.presentation.packages.sprpen recoveredValue10 = com.spire.presentation.packages.sprpen.spr_u2031_;
                  boolean recoveredValue11 = ((java.lang.Object)(recoveredValue9)).equals((java.lang.Object)(recoveredValue10));
                  if ((recoveredValue11 ? 1 : 0) != 0) {
                     return ((1 & 1) != 0);
                  } else {
                     return ((0 & 1) != 0);
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprco recoveredValue12 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u25D1_();
            if (recoveredValue12 == null) {
               return ((1 & 1) != 0);
            } else {
               com.spire.presentation.packages.sprco recoveredValue13 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u25D1_();
               com.spire.presentation.packages.sprpen recoveredValue14 = com.spire.presentation.packages.sprpen.spr_u2031_;
               boolean recoveredValue15 = ((java.lang.Object)(recoveredValue13)).equals((java.lang.Object)(recoveredValue14));
               if ((recoveredValue15 ? 1 : 0) != 0) {
                  return ((1 & 1) != 0);
               } else {
                  return ((0 & 1) != 0);
               }
            }
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   private int spr_u257C__u2030_() {
      try {
         int recoveredValue0 = 0;
         byte[] recoveredValue1 = ((com.spire.presentation.packages.sprzth)(this)).getEncoded();
         byte[] recoveredValue2 = recoveredValue1;
         int recoveredValue3 = 1;
         int recoveredValue4 = (int)(recoveredValue0);
         int recoveredValue5 = (int)(recoveredValue3);
         int recoveredValue6 = (int)(1);
         looprecoveredValue7: while (true) {
            int recoveredValue8 = recoveredValue2.length;
            if (recoveredValue6 >= recoveredValue8) {
               return (int)(recoveredValue4);
            } else {
               byte recoveredValue9 = recoveredValue2[recoveredValue5];
               int recoveredValue10 = recoveredValue5 + (1);
               int recoveredValue11 = (recoveredValue9 * recoveredValue5);
               int recoveredValue12 = (recoveredValue4 + recoveredValue11);
               int recoveredValue13 = recoveredValue12;
               int recoveredValue14 = (int)(recoveredValue13);
               int recoveredValue15 = (int)(recoveredValue10);
               int recoveredValue16 = (int)(recoveredValue10);
               recoveredValue4 = recoveredValue14;
               recoveredValue5 = recoveredValue15;
               recoveredValue6 = recoveredValue16;
               continue looprecoveredValue7;
            }
         }
      } catch (java.security.cert.CertificateEncodingException recoveredValue17) {
         return (int)(0);
      }
   }
}
