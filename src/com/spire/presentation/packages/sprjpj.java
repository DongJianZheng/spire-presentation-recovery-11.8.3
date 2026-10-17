package com.spire.presentation.packages;


import com.spire.presentation.packages.spraem;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprcrj;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprdzh;
import com.spire.presentation.packages.spregm;
import com.spire.presentation.packages.sprffm;
import com.spire.presentation.packages.sprgbf;
import com.spire.presentation.packages.sprhgm;
import com.spire.presentation.packages.sprijj;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sprkp;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprnbm;
import com.spire.presentation.packages.sprndm;
import com.spire.presentation.packages.spronj;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpim;
import com.spire.presentation.packages.sprrcm;
import com.spire.presentation.packages.sprrdm;
import com.spire.presentation.packages.sprrr;
import com.spire.presentation.packages.sprrxj;
import com.spire.presentation.packages.sprrzm;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprvcm;
import com.spire.presentation.packages.sprvnj;
import com.spire.presentation.packages.sprvzl;
import com.spire.presentation.packages.sprvzs;
import com.spire.presentation.packages.sprwbk;
import com.spire.presentation.packages.sprwzl;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprxmj;
import com.spire.presentation.packages.sprxnj;
import java.io.BufferedOutputStream;
import java.io.OutputStream;
import java.security.Signature;
import java.util.HashSet;
import java.util.List;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.cert.CRLException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

public abstract class sprjpj extends X509CRL {
   public String spr_u2020_;
   public sprffm spr_u2026_;
   public sprrr spr_u203C_;
   public boolean spr_u201D_;
   public byte[] spr_u2031_;

   @Override
   public void verify(PublicKey publickey) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
      this.spr_u2531__u233E_/* $VF was: spr┱⌾ */(publickey, new sprijj(this));
   }

   @Override
   public String getSigAlgOID() {
      return this.spr_u2026_.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }

   @Override
   public byte[] getTBSCertList() throws CRLException {
      try {
         return this.spr_u2026_.spr_u257E__u21AE_/* $VF was: spr╾↮ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new CRLException(ioexception.toString());
      }
   }

   @Override
   public Date getNextUpdate() {
      sprrcm sprrcm = this.spr_u2026_.spr_u250B__u21A0_/* $VF was: spr┋↠ */();
      return null == sprrcm ? null : sprrcm.spr_u2557__u2031_/* $VF was: spr╗‱ */();
   }

   @Override
   public Set getCriticalExtensionOIDs() {
      return this.spr_u253D__u201C_/* $VF was: spr┽“ */(true);
   }

   @Override
   public X509CRLEntry getRevokedCertificate(BigInteger biginteger) {
      Enumeration enumeration = this.spr_u2026_.spr_u2524__u21AE_/* $VF was: spr┤↮ */();
      sprnbm sprnbm = null;

      while (enumeration.hasMoreElements()) {
         sprpim sprpim;
         if ((sprpim = (sprpim)enumeration.nextElement()).spr_u2157__u21A0_/* $VF was: spr⅗↠ */().spr_u2021__u232E_/* $VF was: spr‡⌮ */(biginteger)) {
            return new spronj(sprpim, this.spr_u201D_, sprnbm);
         }

         sprrdm sprrdm;
         if (this.spr_u201D_ && sprpim.spr_u2536__u201D_/* $VF was: spr┶” */() && (sprrdm = sprpim.spr_u25A1__u201D_/* $VF was: spr□” */().spr_u2550__u222D_/* $VF was: spr═∭ */(com.spire.presentation.packages.sprrdm.spr_u201C_)) != null) {
            sprnbm = sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(
               spraem.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrdm.spr_u251E__u21AE_/* $VF was: spr┞↮ */()).spr_u2542__u2019_/* $VF was: spr╂’ */()[0].spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()
            );
         }
      }

      return null;
   }

   @Override
   public void verify(PublicKey publickey, Provider provider) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
      try {
         this.spr_u2531__u233E_/* $VF was: spr┱⌾ */(publickey, new sprxmj(this, provider));
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new NoSuchAlgorithmException(
            new StringBuilder().insert(0, sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("x^gZaHm^(E{_}I2\f")).append(nosuchproviderexception.getMessage()).toString()
         );
      }
   }

   @Override
   public X500Principal getIssuerX500Principal() {
      try {
         return new X500Principal(this.spr_u2026_.spr_u2022_/* $VF was: spr• */().spr_u2018_/* $VF was: spr‘ */());
      } catch (IOException ioexception) {
         throw new IllegalStateException(sprvzs.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\t;O!H0\u00066\u00071\ru\u0001&\u001b \r'H\u0011&"));
      }
   }

   @Override
   public byte[] getSigAlgParams() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public sprjpj(sprrr sprrr, sprffm sprffm, String s, byte[] abyte, boolean i) {
      this.spr_u203C_ = sprrr;
      this.spr_u2026_ = sprffm;
      this.spr_u2020_ = s;
      this.spr_u2031_ = abyte;
      this.spr_u201D_ = (boolean)i;
   }

   @Override
   public Set getNonCriticalExtensionOIDs() {
      return this.spr_u253D__u201C_/* $VF was: spr┽“ */(false);
   }

   @Override
   public boolean hasUnsupportedCriticalExtension() {
      Set set;
      if ((set = this.getCriticalExtensionOIDs()) == null) {
         return false;
      }

      set.remove(sprrdm.spr_uFE3B_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      set.remove(sprrdm.spr_u2031_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      return !set.isEmpty();
   }

   public static byte[] spr_u2539__u233E_/* $VF was: spr┹⌾ */(sprffm sprffm, String s) {
      sproug sproug = spr_uFE3B__u233E_/* $VF was: spr︻⌾ */(sprffm, s);
      return null != sproug ? sproug.spr_u222D__u21C6_/* $VF was: spr∭⇆ */() : null;
   }

   @Override
   public Date getThisUpdate() {
      return this.spr_u2026_.spr_u21C6__u21A0_/* $VF was: spr⇆↠ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
   }

   @Override
   public Principal getIssuerDN() {
      return new sprdzh(sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2026_.spr_u2022_/* $VF was: spr• */().spr_u201C_/* $VF was: spr“ */()));
   }

   @Override
   public java.util.Set getRevokedCertificates() {
      java.util.Set recoveredValue0 = this.spr_u322F__u20E0__u2030_();
      java.util.Set recoveredValue1 = recoveredValue0;
      boolean recoveredValue2 = ((java.util.Set)(recoveredValue0)).isEmpty();
      if ((recoveredValue2 ? 1 : 0) != 0) {
         return (java.util.Set)(null);
      } else {
         java.util.Set recoveredValue3 = java.util.Collections.unmodifiableSet((java.util.Set)(recoveredValue1));
         return (java.util.Set)(recoveredValue3);
      }
   }

   @Override
   public byte[] getSignature() {
      return this.spr_u2026_.spr_u2046_/* $VF was: spr⁆ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
   }

   @Override
   public String getSigAlgName() {
      return this.spr_u2020_;
   }

   public static sproug spr_uFE3B__u233E_/* $VF was: spr︻⌾ */(sprffm sprffm, String s) {
      sprhgm sprhgm = sprffm.spr_u257E__u21AE_/* $VF was: spr╾↮ */().spr_u25A1__u201D_/* $VF was: spr□” */();
      if (null != sprhgm) {
         sprrdm sprrdm = sprhgm.spr_u2550__u222D_/* $VF was: spr═∭ */(new sprlem(s));
         if (null != sprrdm) {
            return sprrdm.spr_u2512__u21AE_/* $VF was: spr┒↮ */();
         }
      }

      return null;
   }

   @Override
   public int getVersion() {
      return this.spr_u2026_.spr_u2546__u21AE_/* $VF was: spr╆↮ */();
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      stringbuffer.append(sprvzs.spr_u2156__u201C_/* $VF was: spr⅖“ */("HuHuHuHuHuHuHu>0\u001a&\u0001:\u0006oH")).append(this.getVersion()).append(s);
      stringbuffer.append(sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f(\f(\f(\f(\f(\f(\fA_{Ym^Lb2\f")).append(this.getIssuerDN()).append(s);
      stringbuffer.append(sprvzs.spr_u2156__u201C_/* $VF was: spr⅖“ */("HuHuHuHuHu<=\u0001&H \u00181\t!\roH")).append(this.getThisUpdate()).append(s);
      stringbuffer.append(sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f(\f(\f(\f(\f(bmT|\f}\\lM|I2\f")).append(this.getNextUpdate()).append(s);
      stringbuffer.append(sprvzs.spr_u2156__u201C_/* $VF was: spr⅖“ */("Hu;<\u000f;\t!\u001d'\ru)9\u000f:\u001a<\u001c=\u0005oH")).append(this.getSigAlgName()).append(s);
      sprcrj.spr_u215E__u233C_/* $VF was: spr⅞⌼ */(this.getSignature(), stringbuffer, s);
      sprhgm sprhgm = this.spr_u2026_.spr_u257E__u21AE_/* $VF was: spr╾↮ */().spr_u25A1__u201D_/* $VF was: spr□” */();
      if (sprhgm != null) {
         Enumeration enumeration;
         if ((enumeration = sprhgm.spr_u201C__u21C7_/* $VF was: spr“⇇ */()).hasMoreElements()) {
            stringbuffer.append(sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f(\f(\f(\f(\f(\fMT|If_aCf_2\f")).append(s);
         }

         while (enumeration.hasMoreElements()) {
            sprlem sprlem = (sprlem)enumeration.nextElement();
            sprrdm sprrdm;
            if ((sprrdm = sprhgm.spr_u2550__u222D_/* $VF was: spr═∭ */(sprlem)).spr_u2512__u21AE_/* $VF was: spr┒↮ */() != null) {
               byte[] abyte = sprrdm.spr_u2512__u21AE_/* $VF was: spr┒↮ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
               sprrzm sprrzm = new sprrzm(abyte);
               stringbuffer.append(sprvzs.spr_u2156__u201C_/* $VF was: spr⅖“ */("uHuHuHuHuHuHuHuHuHuHuHu\u000b'\u0001!\u00016\t9@"))
                  .append(sprrdm.spr_u2013__u21C7_/* $VF was: spr–⇇ */())
                  .append(sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\f"));

               try {
                  if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrdm.spr_u2326_)) {
                     stringbuffer.append(new sprvzl(sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()).spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */()))
                        .append(s);
                  } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrdm.spr_u2031_)) {
                     stringbuffer.append(
                           new StringBuilder()
                              .insert(0, sprvzs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\t&\ru+\u0007$oH"))
                              .append(new sprvzl(sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()).spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */()))
                              .toString()
                        )
                        .append(s);
                  } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrdm.spr_uFE3B_)) {
                     stringbuffer.append(sprwzl.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */())).append(s);
                  } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrdm.spr_u2046_)) {
                     stringbuffer.append(sprvcm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */())).append(s);
                  } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrdm.spr_u2243_)) {
                     stringbuffer.append(sprvcm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */())).append(s);
                  } else {
                     stringbuffer.append(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                     stringbuffer.append(sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f~MdYm\f5\f"))
                        .append(spregm.spr_u251D__u21C7_/* $VF was: spr┝⇇ */(sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()))
                        .append(s);
                  }
               } catch (Exception exception) {
                  stringbuffer.append(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                  stringbuffer.append(sprvzs.spr_u2156__u201C_/* $VF was: spr⅖“ */("H#\t9\u001d0HhH"))
                     .append(sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\"\u0006\"\u0006"))
                     .append(s);
               }
            } else {
               stringbuffer.append(s);
            }
         }
      }

      Set set;
      if ((set = this.getRevokedCertificates()) != null) {
         Iterator iterator;
         Iterator iterator1 = iterator = set.iterator();

         while (iterator1.hasNext()) {
            iterator1 = iterator;
            stringbuffer.append(iterator.next());
            stringbuffer.append(s);
         }
      }

      return stringbuffer.toString();
   }

   @Override
   public byte[] getExtensionValue(String s) {
      sproug sproug = spr_uFE3B__u233E_/* $VF was: spr︻⌾ */(this.spr_u2026_, s);
      if (null != sproug) {
         try {
            return sproug.spr_u2018_/* $VF was: spr‘ */();
         } catch (Exception exception) {
            throw new IllegalStateException(
               new StringBuilder().insert(0, sprvzs.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u001a'\u0007'H%\t'\u001b<\u00062H")).append(exception.toString()).toString()
            );
         }
      } else {
         return null;
      }
   }

   @Override
   public void verify(PublicKey publickey, String s) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
      this.spr_u2531__u233E_/* $VF was: spr┱⌾ */(publickey, new sprxnj(this, s));
   }

   @Override
   public boolean isRevoked(Certificate certificate) {
      if (!certificate.getType().equals(sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("t&\u00198\u0015"))) {
         throw new IllegalArgumentException(sprvzs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rF`XlH\u0016:\u0019H \u001b0\fu\u001f<\u001c=H;\u0007;H\rF`XlH\u0016\r'\u001c"));
      }

      Enumeration enumeration = this.spr_u2026_.spr_u2524__u21AE_/* $VF was: spr┤↮ */();
      sprnbm sprnbmxx = this.spr_u2026_.spr_u2022_/* $VF was: spr• */();
      if (enumeration.hasMoreElements()) {
         BigInteger biginteger = ((X509Certificate)certificate).getSerialNumber();

         while (enumeration.hasMoreElements()) {
            sprpim sprpim = com.spire.presentation.packages.sprpim.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration.nextElement());
            sprrdm sprrdm;
            if (this.spr_u201D_ && sprpim.spr_u2536__u201D_/* $VF was: spr┶” */() && (sprrdm = sprpim.spr_u25A1__u201D_/* $VF was: spr□” */().spr_u2550__u222D_/* $VF was: spr═∭ */(com.spire.presentation.packages.sprrdm.spr_u201C_)) != null
               )
             {
               sprnbmxx = sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(
                  spraem.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrdm.spr_u251E__u21AE_/* $VF was: spr┞↮ */()).spr_u2542__u2019_/* $VF was: spr╂’ */()[0].spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()
               );
            }

            if (sprpim.spr_u2157__u21A0_/* $VF was: spr⅗↠ */().spr_u2021__u232E_/* $VF was: spr‡⌮ */(biginteger)) {
               sprnbm sprnbmxx__local304_23;
               sprnbm sprnbmx;
               if (certificate instanceof X509Certificate) {
                  sprnbmxx__local304_23 = sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(((X509Certificate)certificate).getIssuerX500Principal().getEncoded());
                  sprnbmx = sprnbmxx__local304_23;
               } else {
                  try {
                     sprnbmxx__local304_23 = sprndm.spr_u2531__u201C_/* $VF was: spr┱“ */(certificate.getEncoded()).spr_u2022_/* $VF was: spr• */();
                  } catch (CertificateEncodingException certificateencodingexception) {
                     throw new IllegalArgumentException(
                        new StringBuilder()
                           .insert(0, sprvnj.spr_u2156__u201C_/* $VF was: spr⅖“ */("KMfBgX(\\zCkI{_(Om^|EnEkM|I2\f"))
                           .append(certificateencodingexception.getMessage())
                           .toString()
                     );
                  }

                  sprnbmx = sprnbmxx__local304_23;
               }

               if (!sprnbmx.equals(sprnbmxx__local304_23)) {
                  return false;
               }

               return true;
            }
         }
      }

      return false;
   }

   private void spr_u2531__u233E_(java.security.PublicKey arg0, com.spire.presentation.packages.sprkp arg1) throws java.security.cert.CRLException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.SignatureException, java.security.NoSuchProviderException {
      com.spire.presentation.packages.sprffm recoveredValue0 = ((com.spire.presentation.packages.sprjpj)(this)).spr_u2026_;
      com.spire.presentation.packages.sprddm recoveredValue1 = ((com.spire.presentation.packages.sprffm)(recoveredValue0)).spr_u2518__u203B_();
      com.spire.presentation.packages.sprffm recoveredValue2 = ((com.spire.presentation.packages.sprjpj)(this)).spr_u2026_;
      com.spire.presentation.packages.sprtfm recoveredValue3 = ((com.spire.presentation.packages.sprffm)(recoveredValue2)).spr_u257E__u21AE_();
      com.spire.presentation.packages.sprddm recoveredValue4 = ((com.spire.presentation.packages.sprtfm)(recoveredValue3)).spr_u2046_();
      boolean recoveredValue5 = ((com.spire.presentation.packages.sprddm)(recoveredValue1)).equals((java.lang.Object)(recoveredValue4));
      if (!((recoveredValue5 ? 1 : 0) != 0)) {
         java.security.cert.CRLException recoveredValue9 = new java.security.cert.CRLException((java.lang.String)((com.spire.presentation.packages.sprvnj.spr_u2156__u201C_((java.lang.String)(("[EoBiX}^m\fi@oCzE|De\fgB(om^|EnEkM|IDE{X(HgI{\ffC|\feM|O`\f\\n[om^|`a_|\u0002"))))));
         throw recoveredValue9;
      }
      boolean recoveredValue10 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprwbk);
      if ((recoveredValue10 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprffm recoveredValue11 = ((com.spire.presentation.packages.sprjpj)(this)).spr_u2026_;
         com.spire.presentation.packages.sprddm recoveredValue12 = ((com.spire.presentation.packages.sprffm)(recoveredValue11)).spr_u2518__u203B_();
         boolean recoveredValue13 = com.spire.presentation.packages.sprcrj.spr_u3181__u233C_((com.spire.presentation.packages.sprddm)(recoveredValue12));
         if ((recoveredValue13 ? 1 : 0) == 0) {
            java.lang.String recoveredValue14 = ((com.spire.presentation.packages.sprjpj)(this)).getSigAlgName();
            java.security.Signature recoveredValue15 = ((com.spire.presentation.packages.sprkp)(arg1)).spr_u2588__uFEFF__u2014_((java.lang.String)(recoveredValue14));
            java.security.Signature recoveredValue16 = recoveredValue15;
            byte[] recoveredValue17 = ((com.spire.presentation.packages.sprjpj)(this)).spr_u2031_;
            if (!(recoveredValue17 != null)) {
               byte[] recoveredValue18 = ((com.spire.presentation.packages.sprjpj)(this)).getSignature();
               this.spr_u253F__u233C_((java.security.PublicKey)(arg0), (java.security.Signature)(recoveredValue16), (com.spire.presentation.packages.sprco)(null), (byte[])(recoveredValue18));
               return;
            }
            try {
               byte[] recoveredValue19 = ((com.spire.presentation.packages.sprjpj)(this)).spr_u2031_;
               com.spire.presentation.packages.sprxgf recoveredValue20 = com.spire.presentation.packages.sprxgf.spr_u25D1__u2019_((byte[])(recoveredValue19));
               byte[] recoveredValue21 = ((com.spire.presentation.packages.sprjpj)(this)).getSignature();
               this.spr_u253F__u233C_((java.security.PublicKey)(arg0), (java.security.Signature)(recoveredValue16), (com.spire.presentation.packages.sprco)(recoveredValue20), (byte[])(recoveredValue21));
               return;
            } catch (java.io.IOException recoveredValue22) {
               java.security.SignatureException recoveredValue32 = new java.security.SignatureException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprvzs.spr_u2156__u201C_((java.lang.String)(("6\t;\u0006:\u001cu\f0\u000b:\f0H&\u00012\u00064\u001c \u001a0H%\t'\t8\r!\r'\u001boH"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue22)).getMessage())))))).toString())));
               throw recoveredValue32;
            }
         } else {
            com.spire.presentation.packages.sprffm recoveredValue33 = ((com.spire.presentation.packages.sprjpj)(this)).spr_u2026_;
            com.spire.presentation.packages.sprddm recoveredValue34 = ((com.spire.presentation.packages.sprffm)(recoveredValue33)).spr_u2518__u203B_();
            com.spire.presentation.packages.sprco recoveredValue35 = ((com.spire.presentation.packages.sprddm)(recoveredValue34)).spr_u25D1_();
            com.spire.presentation.packages.sprszm recoveredValue36 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue35));
            com.spire.presentation.packages.sprszm recoveredValue37 = recoveredValue36;
            com.spire.presentation.packages.sprffm recoveredValue38 = ((com.spire.presentation.packages.sprjpj)(this)).spr_u2026_;
            com.spire.presentation.packages.sprgbf recoveredValue39 = ((com.spire.presentation.packages.sprffm)(recoveredValue38)).spr_u2046_();
            com.spire.presentation.packages.sprgbf recoveredValue40 = com.spire.presentation.packages.sprgbf.spr_u2531__u201C_((java.lang.Object)(recoveredValue39));
            byte[] recoveredValue41 = ((com.spire.presentation.packages.sprgbf)(recoveredValue40)).spr_u00A7__u00AC_();
            com.spire.presentation.packages.sprszm recoveredValue42 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue41));
            com.spire.presentation.packages.sprszm recoveredValue43 = recoveredValue42;
            int recoveredValue44 = 0;
            int recoveredValue45 = 0;
            int recoveredValue46 = (int)(recoveredValue44);
            int recoveredValue47 = (int)(recoveredValue45);
            int recoveredValue48 = (int)(0);
            looprecoveredValue49: while (true) {
               int recoveredValue50 = ((com.spire.presentation.packages.sprszm)(recoveredValue43)).spr_u2339_();
               if (recoveredValue48 == recoveredValue50) {
                  if (!(recoveredValue46 != 0)) {
                     java.security.InvalidKeyException recoveredValue54 = new java.security.InvalidKeyException((java.lang.String)((com.spire.presentation.packages.sprvnj.spr_u2156__u201C_((java.lang.String)(("Bg\feM|O`EfK(GmU(JgYfH"))))));
                     throw recoveredValue54;
                  }
                  return;
               } else {
                  com.spire.presentation.packages.sprco recoveredValue55 = ((com.spire.presentation.packages.sprszm)(recoveredValue37)).spr_u2026__u222B_((int)(recoveredValue47));
                  com.spire.presentation.packages.sprddm recoveredValue56 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue55));
                  com.spire.presentation.packages.sprddm recoveredValue57 = recoveredValue56;
                  java.lang.String recoveredValue58 = com.spire.presentation.packages.sprcrj.spr_u2528__u2327_((com.spire.presentation.packages.sprddm)(recoveredValue56));
                  java.lang.String recoveredValue59 = recoveredValue58;
                  java.lang.Object recoveredValue60 = null;
                  int recoveredValue61 = (int)(recoveredValue46);
                  int recoveredValue89;
                  java.security.Signature recoveredValue90;
                  tryExitrecoveredValue62: {
            try {
                     java.security.Signature recoveredValue63 = ((com.spire.presentation.packages.sprkp)(arg1)).spr_u2588__uFEFF__u2014_((java.lang.String)(recoveredValue59));
                     java.security.Signature recoveredValue64 = recoveredValue63;
                     com.spire.presentation.packages.sprco recoveredValue65 = ((com.spire.presentation.packages.sprddm)(recoveredValue57)).spr_u25D1_();
                     com.spire.presentation.packages.sprco recoveredValue66 = ((com.spire.presentation.packages.sprszm)(recoveredValue43)).spr_u2026__u222B_((int)(recoveredValue47));
                     com.spire.presentation.packages.sprgbf recoveredValue67 = com.spire.presentation.packages.sprgbf.spr_u2531__u201C_((java.lang.Object)(recoveredValue66));
                     byte[] recoveredValue68 = ((com.spire.presentation.packages.sprgbf)(recoveredValue67)).spr_u00A7__u00AC_();
                     this.spr_u253F__u233C_((java.security.PublicKey)(arg0), (java.security.Signature)(recoveredValue64), (com.spire.presentation.packages.sprco)(recoveredValue65), (byte[])(recoveredValue68));
                     int recoveredValue69 = 1;
                     recoveredValue61 = (int)(recoveredValue69);
                     recoveredValue89 = (int)(recoveredValue69);
            recoveredValue90 = (java.security.Signature)(recoveredValue64);
                     break tryExitrecoveredValue62;
                  } catch (java.security.InvalidKeyException recoveredValue71) {
                     int recoveredValue72 = recoveredValue61;
                     if (!(recoveredValue60 == null)) {
                        throw (java.lang.RuntimeException)(recoveredValue60);
                     }
                     int recoveredValue73 = recoveredValue47 + (1);
                     int recoveredValue74 = (int)(recoveredValue72);
                     int recoveredValue75 = (int)(recoveredValue73);
                     int recoveredValue76 = (int)(recoveredValue73);
                     recoveredValue46 = recoveredValue74;
                     recoveredValue47 = recoveredValue75;
                     recoveredValue48 = recoveredValue76;
                     continue looprecoveredValue49;
                  } catch (java.security.NoSuchAlgorithmException recoveredValue77) {
                     int recoveredValue78 = recoveredValue61;
                     if (!(recoveredValue60 == null)) {
                        throw (java.lang.RuntimeException)(recoveredValue60);
                     }
                     int recoveredValue79 = recoveredValue47 + (1);
                     int recoveredValue80 = (int)(recoveredValue78);
                     int recoveredValue81 = (int)(recoveredValue79);
                     int recoveredValue82 = (int)(recoveredValue79);
                     recoveredValue46 = recoveredValue80;
                     recoveredValue47 = recoveredValue81;
                     recoveredValue48 = recoveredValue82;
                     continue looprecoveredValue49;
                  } catch (java.security.SignatureException recoveredValue83) {
                     int recoveredValue84 = recoveredValue61;
                     if (!(recoveredValue83 == null)) {
                        throw recoveredValue83;
                     }
                     int recoveredValue85 = recoveredValue47 + (1);
                     int recoveredValue86 = (int)(recoveredValue84);
                     int recoveredValue87 = (int)(recoveredValue85);
                     int recoveredValue88 = (int)(recoveredValue85);
                     recoveredValue46 = recoveredValue86;
                     recoveredValue47 = recoveredValue87;
                     recoveredValue48 = recoveredValue88;
                     continue looprecoveredValue49;
                  }
                  }
                  if (!(recoveredValue60 == null)) {
                     throw (java.lang.RuntimeException)(recoveredValue60);
                  }
                  int recoveredValue91 = recoveredValue47 + (1);
                  int recoveredValue92 = (int)(recoveredValue89);
                  int recoveredValue93 = (int)(recoveredValue91);
                  int recoveredValue94 = (int)(recoveredValue91);
                  recoveredValue46 = recoveredValue92;
                  recoveredValue47 = recoveredValue93;
                  recoveredValue48 = recoveredValue94;
                  continue looprecoveredValue49;
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprffm recoveredValue95 = ((com.spire.presentation.packages.sprjpj)(this)).spr_u2026_;
         com.spire.presentation.packages.sprddm recoveredValue96 = ((com.spire.presentation.packages.sprffm)(recoveredValue95)).spr_u2518__u203B_();
         boolean recoveredValue97 = com.spire.presentation.packages.sprcrj.spr_u3181__u233C_((com.spire.presentation.packages.sprddm)(recoveredValue96));
         if ((recoveredValue97 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprffm recoveredValue98 = ((com.spire.presentation.packages.sprjpj)(this)).spr_u2026_;
            com.spire.presentation.packages.sprddm recoveredValue99 = ((com.spire.presentation.packages.sprffm)(recoveredValue98)).spr_u2518__u203B_();
            boolean recoveredValue100 = com.spire.presentation.packages.sprcrj.spr_u3181__u233C_((com.spire.presentation.packages.sprddm)(recoveredValue99));
            if ((recoveredValue100 ? 1 : 0) == 0) {
               java.lang.String recoveredValue101 = ((com.spire.presentation.packages.sprjpj)(this)).getSigAlgName();
               java.security.Signature recoveredValue102 = ((com.spire.presentation.packages.sprkp)(arg1)).spr_u2588__uFEFF__u2014_((java.lang.String)(recoveredValue101));
               java.security.Signature recoveredValue103 = recoveredValue102;
               byte[] recoveredValue104 = ((com.spire.presentation.packages.sprjpj)(this)).spr_u2031_;
               if (!(recoveredValue104 != null)) {
                  byte[] recoveredValue105 = ((com.spire.presentation.packages.sprjpj)(this)).getSignature();
                  this.spr_u253F__u233C_((java.security.PublicKey)(arg0), (java.security.Signature)(recoveredValue103), (com.spire.presentation.packages.sprco)(null), (byte[])(recoveredValue105));
                  return;
               }
               try {
                  byte[] recoveredValue106 = ((com.spire.presentation.packages.sprjpj)(this)).spr_u2031_;
                  com.spire.presentation.packages.sprxgf recoveredValue107 = com.spire.presentation.packages.sprxgf.spr_u25D1__u2019_((byte[])(recoveredValue106));
                  byte[] recoveredValue108 = ((com.spire.presentation.packages.sprjpj)(this)).getSignature();
                  this.spr_u253F__u233C_((java.security.PublicKey)(arg0), (java.security.Signature)(recoveredValue103), (com.spire.presentation.packages.sprco)(recoveredValue107), (byte[])(recoveredValue108));
                  return;
               } catch (java.io.IOException recoveredValue109) {
                  java.security.SignatureException recoveredValue119 = new java.security.SignatureException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprvzs.spr_u2156__u201C_((java.lang.String)(("6\t;\u0006:\u001cu\f0\u000b:\f0H&\u00012\u00064\u001c \u001a0H%\t'\t8\r!\r'\u001boH"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue109)).getMessage())))))).toString())));
                  throw recoveredValue119;
               }
            } else {
               com.spire.presentation.packages.sprffm recoveredValue120 = ((com.spire.presentation.packages.sprjpj)(this)).spr_u2026_;
               com.spire.presentation.packages.sprddm recoveredValue121 = ((com.spire.presentation.packages.sprffm)(recoveredValue120)).spr_u2518__u203B_();
               com.spire.presentation.packages.sprco recoveredValue122 = ((com.spire.presentation.packages.sprddm)(recoveredValue121)).spr_u25D1_();
               com.spire.presentation.packages.sprszm recoveredValue123 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue122));
               com.spire.presentation.packages.sprszm recoveredValue124 = recoveredValue123;
               com.spire.presentation.packages.sprffm recoveredValue125 = ((com.spire.presentation.packages.sprjpj)(this)).spr_u2026_;
               com.spire.presentation.packages.sprgbf recoveredValue126 = ((com.spire.presentation.packages.sprffm)(recoveredValue125)).spr_u2046_();
               com.spire.presentation.packages.sprgbf recoveredValue127 = com.spire.presentation.packages.sprgbf.spr_u2531__u201C_((java.lang.Object)(recoveredValue126));
               byte[] recoveredValue128 = ((com.spire.presentation.packages.sprgbf)(recoveredValue127)).spr_u00A7__u00AC_();
               com.spire.presentation.packages.sprszm recoveredValue129 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue128));
               com.spire.presentation.packages.sprszm recoveredValue130 = recoveredValue129;
               int recoveredValue131 = 0;
               int recoveredValue132 = 0;
               int recoveredValue133 = (int)(recoveredValue131);
               int recoveredValue134 = (int)(recoveredValue132);
               int recoveredValue135 = (int)(0);
               looprecoveredValue136: while (true) {
                  int recoveredValue137 = ((com.spire.presentation.packages.sprszm)(recoveredValue130)).spr_u2339_();
                  if (recoveredValue135 == recoveredValue137) {
                     if (!(recoveredValue133 != 0)) {
                        java.security.InvalidKeyException recoveredValue141 = new java.security.InvalidKeyException((java.lang.String)((com.spire.presentation.packages.sprvnj.spr_u2156__u201C_((java.lang.String)(("Bg\feM|O`EfK(GmU(JgYfH"))))));
                        throw recoveredValue141;
                     }
                     return;
                  } else {
                     com.spire.presentation.packages.sprco recoveredValue142 = ((com.spire.presentation.packages.sprszm)(recoveredValue124)).spr_u2026__u222B_((int)(recoveredValue134));
                     com.spire.presentation.packages.sprddm recoveredValue143 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue142));
                     com.spire.presentation.packages.sprddm recoveredValue144 = recoveredValue143;
                     java.lang.String recoveredValue145 = com.spire.presentation.packages.sprcrj.spr_u2528__u2327_((com.spire.presentation.packages.sprddm)(recoveredValue143));
                     java.lang.String recoveredValue146 = recoveredValue145;
                     java.lang.Object recoveredValue147 = null;
                     int recoveredValue148 = (int)(recoveredValue133);
                     int recoveredValue176;
                     java.security.Signature recoveredValue177;
                     tryExitrecoveredValue149: {
               try {
                        java.security.Signature recoveredValue150 = ((com.spire.presentation.packages.sprkp)(arg1)).spr_u2588__uFEFF__u2014_((java.lang.String)(recoveredValue146));
                        java.security.Signature recoveredValue151 = recoveredValue150;
                        com.spire.presentation.packages.sprco recoveredValue152 = ((com.spire.presentation.packages.sprddm)(recoveredValue144)).spr_u25D1_();
                        com.spire.presentation.packages.sprco recoveredValue153 = ((com.spire.presentation.packages.sprszm)(recoveredValue130)).spr_u2026__u222B_((int)(recoveredValue134));
                        com.spire.presentation.packages.sprgbf recoveredValue154 = com.spire.presentation.packages.sprgbf.spr_u2531__u201C_((java.lang.Object)(recoveredValue153));
                        byte[] recoveredValue155 = ((com.spire.presentation.packages.sprgbf)(recoveredValue154)).spr_u00A7__u00AC_();
                        this.spr_u253F__u233C_((java.security.PublicKey)(arg0), (java.security.Signature)(recoveredValue151), (com.spire.presentation.packages.sprco)(recoveredValue152), (byte[])(recoveredValue155));
                        int recoveredValue156 = 1;
                        recoveredValue148 = (int)(recoveredValue156);
                        recoveredValue176 = (int)(recoveredValue156);
               recoveredValue177 = (java.security.Signature)(recoveredValue151);
                        break tryExitrecoveredValue149;
                     } catch (java.security.InvalidKeyException recoveredValue158) {
                        int recoveredValue159 = recoveredValue148;
                        if (!(recoveredValue147 == null)) {
                           throw (java.lang.RuntimeException)(recoveredValue147);
                        }
                        int recoveredValue160 = recoveredValue134 + (1);
                        int recoveredValue161 = (int)(recoveredValue159);
                        int recoveredValue162 = (int)(recoveredValue160);
                        int recoveredValue163 = (int)(recoveredValue160);
                        recoveredValue133 = recoveredValue161;
                        recoveredValue134 = recoveredValue162;
                        recoveredValue135 = recoveredValue163;
                        continue looprecoveredValue136;
                     } catch (java.security.NoSuchAlgorithmException recoveredValue164) {
                        int recoveredValue165 = recoveredValue148;
                        if (!(recoveredValue147 == null)) {
                           throw (java.lang.RuntimeException)(recoveredValue147);
                        }
                        int recoveredValue166 = recoveredValue134 + (1);
                        int recoveredValue167 = (int)(recoveredValue165);
                        int recoveredValue168 = (int)(recoveredValue166);
                        int recoveredValue169 = (int)(recoveredValue166);
                        recoveredValue133 = recoveredValue167;
                        recoveredValue134 = recoveredValue168;
                        recoveredValue135 = recoveredValue169;
                        continue looprecoveredValue136;
                     } catch (java.security.SignatureException recoveredValue170) {
                        int recoveredValue171 = recoveredValue148;
                        if (!(recoveredValue170 == null)) {
                           throw recoveredValue170;
                        }
                        int recoveredValue172 = recoveredValue134 + (1);
                        int recoveredValue173 = (int)(recoveredValue171);
                        int recoveredValue174 = (int)(recoveredValue172);
                        int recoveredValue175 = (int)(recoveredValue172);
                        recoveredValue133 = recoveredValue173;
                        recoveredValue134 = recoveredValue174;
                        recoveredValue135 = recoveredValue175;
                        continue looprecoveredValue136;
                     }
                     }
                     if (!(recoveredValue147 == null)) {
                        throw (java.lang.RuntimeException)(recoveredValue147);
                     }
                     int recoveredValue178 = recoveredValue134 + (1);
                     int recoveredValue179 = (int)(recoveredValue176);
                     int recoveredValue180 = (int)(recoveredValue178);
                     int recoveredValue181 = (int)(recoveredValue178);
                     recoveredValue133 = recoveredValue179;
                     recoveredValue134 = recoveredValue180;
                     recoveredValue135 = recoveredValue181;
                     continue looprecoveredValue136;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprwbk recoveredValue182 = (com.spire.presentation.packages.sprwbk)((java.lang.Object)(arg0));
            java.util.List recoveredValue183 = ((com.spire.presentation.packages.sprwbk)(recoveredValue182)).spr_u2339__u232B_();
            java.util.List recoveredValue184 = recoveredValue183;
            com.spire.presentation.packages.sprffm recoveredValue185 = ((com.spire.presentation.packages.sprjpj)(this)).spr_u2026_;
            com.spire.presentation.packages.sprddm recoveredValue186 = ((com.spire.presentation.packages.sprffm)(recoveredValue185)).spr_u2518__u203B_();
            com.spire.presentation.packages.sprco recoveredValue187 = ((com.spire.presentation.packages.sprddm)(recoveredValue186)).spr_u25D1_();
            com.spire.presentation.packages.sprszm recoveredValue188 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue187));
            com.spire.presentation.packages.sprszm recoveredValue189 = recoveredValue188;
            com.spire.presentation.packages.sprffm recoveredValue190 = ((com.spire.presentation.packages.sprjpj)(this)).spr_u2026_;
            com.spire.presentation.packages.sprgbf recoveredValue191 = ((com.spire.presentation.packages.sprffm)(recoveredValue190)).spr_u2046_();
            com.spire.presentation.packages.sprgbf recoveredValue192 = com.spire.presentation.packages.sprgbf.spr_u2531__u201C_((java.lang.Object)(recoveredValue191));
            byte[] recoveredValue193 = ((com.spire.presentation.packages.sprgbf)(recoveredValue192)).spr_u00A7__u00AC_();
            com.spire.presentation.packages.sprszm recoveredValue194 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue193));
            com.spire.presentation.packages.sprszm recoveredValue195 = recoveredValue194;
            int recoveredValue196 = 0;
            int recoveredValue197 = 0;
            int recoveredValue198 = (int)(recoveredValue196);
            int recoveredValue199 = (int)(recoveredValue197);
            int recoveredValue200 = (int)(0);
            looprecoveredValue201: while (true) {
               int recoveredValue202 = ((java.util.List)(recoveredValue184)).size();
               if (recoveredValue200 == recoveredValue202) {
                  if (!(recoveredValue198 != 0)) {
                     java.security.InvalidKeyException recoveredValue206 = new java.security.InvalidKeyException((java.lang.String)((com.spire.presentation.packages.sprvzs.spr_u2156__u201C_((java.lang.String)(("\u0006:H8\t!\u000b=\u0001;\u000fu\u00030\u0011u\u000e:\u001d;\f"))))));
                     throw recoveredValue206;
                  }
                  return;
               } else {
                  java.lang.Object recoveredValue207 = ((java.util.List)(recoveredValue184)).get((int)(recoveredValue199));
                  if (recoveredValue207 != null) {
                     com.spire.presentation.packages.sprco recoveredValue208 = ((com.spire.presentation.packages.sprszm)(recoveredValue189)).spr_u2026__u222B_((int)(recoveredValue199));
                     com.spire.presentation.packages.sprddm recoveredValue209 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue208));
                     com.spire.presentation.packages.sprddm recoveredValue210 = recoveredValue209;
                     java.lang.String recoveredValue211 = com.spire.presentation.packages.sprcrj.spr_u2528__u2327_((com.spire.presentation.packages.sprddm)(recoveredValue209));
                     java.lang.String recoveredValue212 = recoveredValue211;
                     java.security.Signature recoveredValue213 = ((com.spire.presentation.packages.sprkp)(arg1)).spr_u2588__uFEFF__u2014_((java.lang.String)(recoveredValue212));
                     java.security.Signature recoveredValue214 = recoveredValue213;
                     java.lang.Object recoveredValue215 = null;
                     int recoveredValue216 = (int)(recoveredValue198);
                     int recoveredValue232;
                     tryExitrecoveredValue217: {
               try {
                        java.lang.Object recoveredValue218 = ((java.util.List)(recoveredValue184)).get((int)(recoveredValue199));
                        java.security.PublicKey recoveredValue219 = (java.security.PublicKey)((java.lang.Object)(recoveredValue218));
                        com.spire.presentation.packages.sprco recoveredValue220 = ((com.spire.presentation.packages.sprddm)(recoveredValue210)).spr_u25D1_();
                        com.spire.presentation.packages.sprco recoveredValue221 = ((com.spire.presentation.packages.sprszm)(recoveredValue195)).spr_u2026__u222B_((int)(recoveredValue199));
                        com.spire.presentation.packages.sprgbf recoveredValue222 = com.spire.presentation.packages.sprgbf.spr_u2531__u201C_((java.lang.Object)(recoveredValue221));
                        byte[] recoveredValue223 = ((com.spire.presentation.packages.sprgbf)(recoveredValue222)).spr_u00A7__u00AC_();
                        this.spr_u253F__u233C_((java.security.PublicKey)(recoveredValue219), (java.security.Signature)(recoveredValue214), (com.spire.presentation.packages.sprco)(recoveredValue220), (byte[])(recoveredValue223));
                        int recoveredValue224 = 1;
                        recoveredValue216 = (int)(recoveredValue224);
                        recoveredValue232 = (int)(recoveredValue224);
                        break tryExitrecoveredValue217;
                     } catch (java.security.SignatureException recoveredValue226) {
                        int recoveredValue227 = recoveredValue216;
                        if (!(recoveredValue226 == null)) {
                           throw recoveredValue226;
                        }
                        int recoveredValue228 = recoveredValue199 + (1);
                        int recoveredValue229 = (int)(recoveredValue227);
                        int recoveredValue230 = (int)(recoveredValue228);
                        int recoveredValue231 = (int)(recoveredValue228);
                        recoveredValue198 = recoveredValue229;
                        recoveredValue199 = recoveredValue230;
                        recoveredValue200 = recoveredValue231;
                        continue looprecoveredValue201;
                     }
                     }
                     if (!(recoveredValue215 == null)) {
                        throw (java.lang.RuntimeException)(recoveredValue215);
                     }
                     int recoveredValue233 = recoveredValue199 + (1);
                     int recoveredValue234 = (int)(recoveredValue232);
                     int recoveredValue235 = (int)(recoveredValue233);
                     int recoveredValue236 = (int)(recoveredValue233);
                     recoveredValue198 = recoveredValue234;
                     recoveredValue199 = recoveredValue235;
                     recoveredValue200 = recoveredValue236;
                     continue looprecoveredValue201;
                  } else {
                     int recoveredValue237 = recoveredValue199 + (1);
                     int recoveredValue238 = (int)(recoveredValue198);
                     int recoveredValue239 = (int)(recoveredValue237);
                     int recoveredValue240 = (int)(recoveredValue237);
                     recoveredValue198 = recoveredValue238;
                     recoveredValue199 = recoveredValue239;
                     recoveredValue200 = recoveredValue240;
                     continue looprecoveredValue201;
                  }
               }
            }
         }
      }
   }

   private /* synthetic */ Set spr_u253D__u201C_(boolean arg0) {
        sprhgm sprhgm2;
        if (this.getVersion() == 2 && (sprhgm2 = this.spr_u2026_.spr_u257E__u21AE_().spr_u25A1__u201D_()) != null) {
            HashSet<String> hashSet = new HashSet<String>();
            Enumeration enumeration = sprhgm2.spr_u201C__u21C7_();
            while (enumeration.hasMoreElements()) {
                sprlem sprlem2 = (sprlem)enumeration.nextElement();
                sprrdm sprrdm2 = sprhgm2.spr_u2550__u222D_(sprlem2);
                if (arg0 != sprrdm2.spr_u2013__u21C7_()) continue;
                hashSet.add(sprlem2.spr_u2539__u2018_());
            }
            return hashSet;
        }
        return null;
    }

   private /* synthetic */ void spr_u253F__u233C_(PublicKey arg0, Signature arg1, sprco arg2, byte[] arg3) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CRLException {
        if (arg2 != null) {
            sprcrj.spr_u21C6__u233C_((Signature)arg1, (sprco)arg2);
        }
        arg1.initVerify(arg0);
        try {
            BufferedOutputStream bufferedOutputStream;
            BufferedOutputStream bufferedOutputStream2 = bufferedOutputStream = new BufferedOutputStream(sprrxj.spr_u250B__u2444_((Signature)arg1), 512);
            this.spr_u2026_.spr_u257E__u21AE_().spr_u2512__u222D_((OutputStream)bufferedOutputStream2, "DER");
            ((OutputStream)bufferedOutputStream2).close();
        }
        catch (IOException iOException) {
            throw new CRLException(iOException.toString());
        }
        if (!arg1.verify(arg3)) {
            throw new SignatureException(sprvnj.spr_u2156__u201C_((String)"oZ`(HgI{\ffC|\f~IzEnU([aX`\f{Yx\\dEmH(\\}NdEk\fcIq\u0002"));
        }
    }

   private java.util.Set spr_u322F__u20E0__u2030_() {
      java.util.HashSet recoveredValue1 = new java.util.HashSet();
      java.util.HashSet recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprffm recoveredValue3 = ((com.spire.presentation.packages.sprjpj)(this)).spr_u2026_;
      java.util.Enumeration recoveredValue4 = ((com.spire.presentation.packages.sprffm)(recoveredValue3)).spr_u2524__u21AE_();
      java.util.Enumeration recoveredValue5 = recoveredValue4;
      java.lang.Object recoveredValue6 = null;
      com.spire.presentation.packages.sprnbm recoveredValue7 = (com.spire.presentation.packages.sprnbm)((com.spire.presentation.packages.sprnbm)(recoveredValue6));
      looprecoveredValue8: while (true) {
         boolean recoveredValue9 = ((java.util.Enumeration)(recoveredValue5)).hasMoreElements();
         if ((recoveredValue9 ? 1 : 0) == 0) {
            return (java.util.Set)(recoveredValue2);
         } else {
            java.lang.Object recoveredValue10 = ((java.util.Enumeration)(recoveredValue5)).nextElement();
            com.spire.presentation.packages.sprpim recoveredValue11 = (com.spire.presentation.packages.sprpim)(recoveredValue10);
            com.spire.presentation.packages.sprpim recoveredValue12 = recoveredValue11;
            com.spire.presentation.packages.spronj recoveredValue15 = new com.spire.presentation.packages.spronj((com.spire.presentation.packages.sprpim)(recoveredValue12), (boolean)((((com.spire.presentation.packages.sprjpj)(this)).spr_u201D_)), (com.spire.presentation.packages.sprnbm)(recoveredValue7));
            com.spire.presentation.packages.spronj recoveredValue16 = recoveredValue15;
            boolean recoveredValue17 = ((java.util.Set)(recoveredValue2)).add((java.lang.Object)(recoveredValue16));
            boolean recoveredValue18 = ((com.spire.presentation.packages.sprjpj)(this)).spr_u201D_;
            if ((recoveredValue18 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprnbm recoveredValue19 = (com.spire.presentation.packages.sprnbm)(recoveredValue7);
               recoveredValue7 = recoveredValue19;
               continue looprecoveredValue8;
            } else {
               boolean recoveredValue20 = ((com.spire.presentation.packages.sprpim)(recoveredValue12)).spr_u2536__u201D_();
               if ((recoveredValue20 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprnbm recoveredValue21 = (com.spire.presentation.packages.sprnbm)(recoveredValue7);
                  recoveredValue7 = recoveredValue21;
                  continue looprecoveredValue8;
               } else {
                  com.spire.presentation.packages.sprhgm recoveredValue22 = ((com.spire.presentation.packages.sprpim)(recoveredValue12)).spr_u25A1__u201D_();
                  com.spire.presentation.packages.sprlem recoveredValue23 = com.spire.presentation.packages.sprrdm.spr_u201C_;
                  com.spire.presentation.packages.sprrdm recoveredValue24 = ((com.spire.presentation.packages.sprhgm)(recoveredValue22)).spr_u2550__u222D_((com.spire.presentation.packages.sprlem)(recoveredValue23));
                  com.spire.presentation.packages.sprrdm recoveredValue25 = recoveredValue24;
                  if (recoveredValue24 == null) {
                     com.spire.presentation.packages.sprnbm recoveredValue26 = (com.spire.presentation.packages.sprnbm)(recoveredValue7);
                     recoveredValue7 = recoveredValue26;
                     continue looprecoveredValue8;
                  } else {
                     com.spire.presentation.packages.sprco recoveredValue27 = ((com.spire.presentation.packages.sprrdm)(recoveredValue25)).spr_u251E__u21AE_();
                     com.spire.presentation.packages.spraem recoveredValue28 = com.spire.presentation.packages.spraem.spr_u2531__u201C_((java.lang.Object)(recoveredValue27));
                     com.spire.presentation.packages.sprigm[] recoveredValue29 = ((com.spire.presentation.packages.spraem)(recoveredValue28)).spr_u2542__u2019_();
                     com.spire.presentation.packages.sprigm recoveredValue30 = recoveredValue29[0];
                     com.spire.presentation.packages.sprco recoveredValue31 = ((com.spire.presentation.packages.sprigm)(recoveredValue30)).spr_u232D__uFEFF__u2014_();
                     com.spire.presentation.packages.sprnbm recoveredValue32 = com.spire.presentation.packages.sprnbm.spr_u2531__u201C_((java.lang.Object)(recoveredValue31));
                     com.spire.presentation.packages.sprnbm recoveredValue33 = recoveredValue32;
                     com.spire.presentation.packages.sprnbm recoveredValue34 = (com.spire.presentation.packages.sprnbm)(recoveredValue33);
                     recoveredValue7 = recoveredValue34;
                     continue looprecoveredValue8;
                  }
               }
            }
         }
      }
   }
}
