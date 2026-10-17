package com.spire.presentation.packages;


import com.spire.presentation.packages.spraem;
import com.spire.presentation.packages.sprbyh;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprdzh;
import com.spire.presentation.packages.spregm;
import com.spire.presentation.packages.sprffm;
import com.spire.presentation.packages.sprfqe;
import com.spire.presentation.packages.sprhgm;
import com.spire.presentation.packages.sprizda;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sprkph;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprmuh;
import com.spire.presentation.packages.sprnbm;
import com.spire.presentation.packages.sprndm;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sprpim;
import com.spire.presentation.packages.sprrdm;
import com.spire.presentation.packages.sprrwja;
import com.spire.presentation.packages.sprrzm;
import com.spire.presentation.packages.sprsth;
import com.spire.presentation.packages.sprvcm;
import com.spire.presentation.packages.sprvzl;
import com.spire.presentation.packages.sprwzl;
import com.spire.presentation.packages.sprxgf;
import java.util.HashSet;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;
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

/** @deprecated */
public class sprhyh extends X509CRL {
   private int spr_u2018_;
   private boolean spr_u2020_ = false;
   private sprffm spr_u2026_;
   private String spr_u203C_;
   private byte[] spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public int hashCode() {
      if (!this.spr_u2020_) {
         this.spr_u2020_ = true;
         this.spr_u2018_ = super.hashCode();
      }

      return this.spr_u2018_;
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
   public void verify(PublicKey publickey, String s) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
      Signature signature;
      sprhyh sprhyh;
      if (s != null) {
         sprhyh = this;
         signature = Signature.getInstance(this.getSigAlgName(), s);
      } else {
         sprhyh = this;
         signature = Signature.getInstance(this.getSigAlgName());
      }

      sprhyh.spr_u201D__u233C_/* $VF was: spr”⌼ */(publickey, signature);
   }

   @Override
   public void verify(PublicKey publickey) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
      Signature signature;
      sprhyh sprhyh;
      label13: {
         try {
            signature = Signature.getInstance(this.getSigAlgName(), "BC");
         } catch (Exception exception) {
            sprhyh = this;
            signature = Signature.getInstance(this.getSigAlgName());
            break label13;
         }

         sprhyh = this;
      }

      sprhyh.spr_u201D__u233C_/* $VF was: spr”⌼ */(publickey, signature);
   }

   @Override
   public int getVersion() {
      return this.spr_u2026_.spr_u2546__u21AE_/* $VF was: spr╆↮ */();
   }

   @Override
   public byte[] getSigAlgParams() {
      if (this.spr_u201D_ != null) {
         byte[] abyte1 = new byte[this.spr_u201D_.length];
         boolean flag = true;
         byte[] abyte = abyte1;
         System.arraycopy(this.spr_u201D_, 0, abyte, 0, abyte.length);
         return abyte;
      } else {
         return null;
      }
   }

   @Override
   public boolean hasUnsupportedCriticalExtension() {
      Set set;
      if ((set = this.getCriticalExtensionOIDs()) == null) {
         return false;
      }

      set.remove(sprmuh.spr_u2019_);
      set.remove(sprmuh.spr_u00B6_);
      return !set.isEmpty();
   }

   @Override
   public boolean isRevoked(Certificate certificate) {
      if (!certificate.getType().equals(sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("EE([$"))) {
         throw new RuntimeException(sprizda.spr_u2156__u201C_/* $VF was: spr⅖“ */("Zn7p;`A\u0012N`w3g$\"7k4j`l/l`Zn7p;`A%p4"));
      }

      Enumeration enumeration = this.spr_u2026_.spr_u2524__u21AE_/* $VF was: spr┤↮ */();
      sprnbm sprnbmxx = this.spr_u2026_.spr_u2022_/* $VF was: spr• */();
      if (enumeration != null) {
         BigInteger biginteger = ((X509Certificate)certificate).getSerialNumber();

         while (enumeration.hasMoreElements()) {
            sprpim sprpim = com.spire.presentation.packages.sprpim.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration.nextElement());
            sprrdm sprrdm;
            if (this.spr_u2031_ && sprpim.spr_u2536__u201D_/* $VF was: spr┶” */() && (sprrdm = sprpim.spr_u25A1__u201D_/* $VF was: spr□” */().spr_u2550__u222D_/* $VF was: spr═∭ */(com.spire.presentation.packages.sprrdm.spr_u201C_)) != null
               )
             {
               sprnbmxx = sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(
                  spraem.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrdm.spr_u251E__u21AE_/* $VF was: spr┞↮ */()).spr_u2542__u2019_/* $VF was: spr╂’ */()[0].spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()
               );
            }

            if (sprpim.spr_u2157__u21A0_/* $VF was: spr⅗↠ */().spr_u2021__u232E_/* $VF was: spr‡⌮ */(biginteger)) {
               sprnbm sprnbmxx__local138_23;
               sprnbm sprnbmx;
               if (certificate instanceof X509Certificate) {
                  sprnbmxx__local138_23 = sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(((X509Certificate)certificate).getIssuerX500Principal().getEncoded());
                  sprnbmx = sprnbmxx__local138_23;
               } else {
                  try {
                     sprnbmxx__local138_23 = sprndm.spr_u2531__u201C_/* $VF was: spr┱“ */(certificate.getEncoded()).spr_u2022_/* $VF was: spr• */();
                  } catch (CertificateEncodingException certificateencodingexception) {
                     throw new RuntimeException(sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("(|\u0005s\u0004iKm\u0019r\bx\u0018nK~\u000eo\u001ft\rt\b|\u001fx"));
                  }

                  sprnbmx = sprnbmxx__local138_23;
               }

               if (!sprnbmx.equals(sprnbmxx__local138_23)) {
                  return false;
               }

               return true;
            }
         }
      }

      return false;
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
   public Principal getIssuerDN() {
      return new sprdzh(sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2026_.spr_u2022_/* $VF was: spr• */().spr_u201C_/* $VF was: spr“ */()));
   }

   @Override
   public Date getThisUpdate() {
      return this.spr_u2026_.spr_u21C6__u21A0_/* $VF was: spr⇆↠ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
   }

   @Override
   public String getSigAlgOID() {
      return this.spr_u2026_.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }

   public static boolean spr_u2506__u2030_/* $VF was: spr┆‰ */(X509CRL x509crl) throws CRLException {
      try {
         byte[] abyte;
         return (abyte = x509crl.getExtensionValue(sprrdm.spr_uFE3B_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) != null
            && sprwzl.spr_u2531__u201C_/* $VF was: spr┱“ */(sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()).spr_u258A__u21AE_/* $VF was: spr▊↮ */();
      } catch (Exception exception) {
         throw new sprbyh(sprizda.spr_u2156__u201C_/* $VF was: spr⅖“ */("G8a%r4k/l`p%c$k.e`K3q5k.e\u0004k3v2k\"w4k/l\u0010m)l4"), exception);
      }
   }

   @Override
   public Set getNonCriticalExtensionOIDs() {
      return this.spr_u253D__u201C_/* $VF was: spr┽“ */(false);
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      stringbuffer.append(sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("=K=K=K=K=K=K=KK\u000eo\u0018t\u0004sQ=")).append(this.getVersion()).append(s);
      stringbuffer.append(sprizda.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\"`\"`\"`\"`\"`\"`K3q5g2F\u000e8`")).append(this.getIssuerDN()).append(s);
      stringbuffer.append(sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("=K=K=K=K=KI\u0003t\u0018=\u001em\u000f|\u001fxQ=")).append(this.getThisUpdate()).append(s);
      stringbuffer.append(sprizda.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\"`\"`\"`\"`\"\u000eg8v`w0f!v%8`")).append(this.getNextUpdate()).append(s);
      stringbuffer.append(sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("=KN\u0002z\u0005|\u001fh\u0019xK\\\u0007z\u0004o\u0002i\u0003pQ="))
         .append(this.getSigAlgName())
         .append(s);
      byte[] abyte = this.getSignature();
      stringbuffer.append(sprizda.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\"`\"`\"`\"`\"`\"\u0013k'l!v5p%8`"))
         .append(new String(sprfqe.spr_u233B__u201D_/* $VF was: spr⌻” */(abyte, 0, 20)))
         .append(s);
      byte b0 = 20;

      for (byte b1 = b0; b1 < abyte.length; b1 = b0) {
         if (b0 < abyte.length - 20) {
            stringbuffer.append(sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("=K=K=K=K=K=K=K=K=K=K=K="))
               .append(new String(sprfqe.spr_u233B__u201D_/* $VF was: spr⌻” */(abyte, b0, 20)))
               .append(s);
         } else {
            stringbuffer.append(sprizda.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\"`\"`\"`\"`\"`\"`\"`\"`\"`\"`\"`"))
               .append(new String(sprfqe.spr_u233B__u201D_/* $VF was: spr⌻” */(abyte, b0, abyte.length - b0)))
               .append(s);
         }

         b0 += 20;
      }

      sprhgm sprhgm;
      if ((sprhgm = this.spr_u2026_.spr_u257E__u21AE_/* $VF was: spr╾↮ */().spr_u25A1__u201D_/* $VF was: spr□” */()) != null) {
         Enumeration enumeration;
         if ((enumeration = sprhgm.spr_u201C__u21C7_/* $VF was: spr“⇇ */()).hasMoreElements()) {
            stringbuffer.append(sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("=K=K=K=K=K=.e\u001fx\u0005n\u0002r\u0005nQ=")).append(s);
         }

         while (enumeration.hasMoreElements()) {
            sprlem sprlem = (sprlem)enumeration.nextElement();
            sprrdm sprrdm;
            if ((sprrdm = sprhgm.spr_u2550__u222D_/* $VF was: spr═∭ */(sprlem)).spr_u2512__u21AE_/* $VF was: spr┒↮ */() != null) {
               byte[] abyte1 = sprrdm.spr_u2512__u21AE_/* $VF was: spr┒↮ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
               sprrzm sprrzm = new sprrzm(abyte1);
               stringbuffer.append(sprizda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"`\"`\"`\"`\"`\"`\"`\"`\"`\"`\"`\"#p)v)a!nh"))
                  .append(sprrdm.spr_u2013__u21C7_/* $VF was: spr–⇇ */())
                  .append(sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("B="));

               try {
                  if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrdm.spr_u2326_)) {
                     stringbuffer.append(new sprvzl(sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()).spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */()))
                        .append(s);
                  } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrdm.spr_u2031_)) {
                     stringbuffer.append(
                           new StringBuilder()
                              .insert(0, sprizda.spr_u2156__u201C_/* $VF was: spr⅖“ */("@!q%\"\u0003P\f8`"))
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
                     stringbuffer.append(sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u001d|\u0007h\u000e=V="))
                        .append(spregm.spr_u251D__u21C7_/* $VF was: spr┝⇇ */(sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()))
                        .append(s);
                  }
               } catch (Exception exception) {
                  stringbuffer.append(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                  stringbuffer.append(sprizda.spr_u2156__u201C_/* $VF was: spr⅖“ */("`t!n5g`?`")).append(sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("7A7A7")).append(s);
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
      sprhgm sprhgm;
      sprrdm sprrdm;
      if ((sprhgm = this.spr_u2026_.spr_u257E__u21AE_/* $VF was: spr╾↮ */().spr_u25A1__u201D_/* $VF was: spr□” */()) != null
         && (sprrdm = sprhgm.spr_u2550__u222D_/* $VF was: spr═∭ */(new sprlem(s))) != null) {
         try {
            return sprrdm.spr_u2512__u21AE_/* $VF was: spr┒↮ */().spr_u2018_/* $VF was: spr‘ */();
         } catch (Exception exception) {
            throw new IllegalStateException(
               new StringBuilder().insert(0, sprizda.spr_u2156__u201C_/* $VF was: spr⅖“ */("g2p/p`r!p3k.e`")).append(exception.toString()).toString()
            );
         }
      } else {
         return null;
      }
   }

   @Override
   public X509CRLEntry getRevokedCertificate(BigInteger biginteger) {
      Enumeration enumeration = this.spr_u2026_.spr_u2524__u21AE_/* $VF was: spr┤↮ */();
      sprnbm sprnbm = null;

      while (enumeration.hasMoreElements()) {
         sprpim sprpim;
         if ((sprpim = (sprpim)enumeration.nextElement()).spr_u2157__u21A0_/* $VF was: spr⅗↠ */().spr_u2021__u232E_/* $VF was: spr‡⌮ */(biginteger)) {
            return new sprsth(sprpim, this.spr_u2031_, sprnbm);
         }

         sprrdm sprrdm;
         if (this.spr_u2031_ && sprpim.spr_u2536__u201D_/* $VF was: spr┶” */() && (sprrdm = sprpim.spr_u25A1__u201D_/* $VF was: spr□” */().spr_u2550__u222D_/* $VF was: spr═∭ */(com.spire.presentation.packages.sprrdm.spr_u201C_)) != null) {
            sprnbm = sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(
               spraem.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrdm.spr_u251E__u21AE_/* $VF was: spr┞↮ */()).spr_u2542__u2019_/* $VF was: spr╂’ */()[0].spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()
            );
         }
      }

      return null;
   }

   public sprhyh(sprffm sprffm) throws CRLException {
      this.spr_u2026_ = sprffm;

      try {
         this.spr_u203C_ = sprkph.spr_u2528__u2327_/* $VF was: spr┨⌧ */(sprffm.spr_u2518__u203B_/* $VF was: spr┘※ */());
         sprhyh sprhyh;
         if (sprffm.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u25D1_/* $VF was: spr◑ */() != null) {
            sprhyh = this;
            this.spr_u201D_ = sprffm.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u25D1_/* $VF was: spr◑ */().spr_u201C_/* $VF was: spr“ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
         } else {
            sprhyh = this;
            this.spr_u201D_ = null;
         }

         sprhyh.spr_u2031_ = spr_u2506__u2030_/* $VF was: spr┆‰ */(this);
      } catch (Exception exception) {
         throw new CRLException(
            new StringBuilder().insert(0, sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("(O'=\br\u0005i\u000es\u001fnKt\u0005k\nq\u0002yQ=")).append(exception).toString()
         );
      }
   }

   @Override
   public byte[] getEncoded() throws CRLException {
      try {
         return this.spr_u2026_.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new CRLException(ioexception.toString());
      }
   }

   @Override
   public Set getCriticalExtensionOIDs() {
      return this.spr_u253D__u201C_/* $VF was: spr┽“ */(true);
   }

   @Override
   public void verify(PublicKey publickey, Provider provider) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
      Signature signature;
      sprhyh sprhyh;
      if (provider != null) {
         sprhyh = this;
         signature = Signature.getInstance(this.getSigAlgName(), provider);
      } else {
         sprhyh = this;
         signature = Signature.getInstance(this.getSigAlgName());
      }

      sprhyh.spr_u201D__u233C_/* $VF was: spr”⌼ */(publickey, signature);
   }

   @Override
   public Date getNextUpdate() {
      return this.spr_u2026_.spr_u250B__u21A0_/* $VF was: spr┋↠ */() != null ? this.spr_u2026_.spr_u250B__u21A0_/* $VF was: spr┋↠ */().spr_u2557__u2031_/* $VF was: spr╗‱ */() : null;
   }

   @Override
   public String getSigAlgName() {
      return this.spr_u203C_;
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof X509CRL)) {
         return false;
      } else if (object instanceof sprhyh) {
         sprhyh sprhyh = (sprhyh)object;
         return this.spr_u2020_ && sprhyh.spr_u2020_ && sprhyh.spr_u2018_ != this.spr_u2018_ ? false : this.spr_u2026_.equals(sprhyh.spr_u2026_);
      } else {
         return super.equals(object);
      }
   }

   @Override
   public X500Principal getIssuerX500Principal() {
      try {
         return new X500Principal(this.spr_u2026_.spr_u2022_/* $VF was: spr• */().spr_u2018_/* $VF was: spr‘ */());
      } catch (IOException ioexception) {
         throw new IllegalStateException(sprizda.spr_u2156__u201C_/* $VF was: spr⅖“ */("a!lgv`g.a/f%\")q3w%p`F\u000e"));
      }
   }

   @Override
   public byte[] getSignature() {
      return this.spr_u2026_.spr_u2046_/* $VF was: spr⁆ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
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

   private /* synthetic */ void spr_u201D__u233C_(PublicKey arg0, Signature arg1) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        if (!this.spr_u2026_.spr_u2518__u203B_().equals((Object)this.spr_u2026_.spr_u257E__u21AE_().spr_u2046_())) {
            throw new CRLException(sprrwja.spr_u2156__u201C_((String)"8t\fs\ni\u001eo\u000e=\nq\fr\u0019t\u001fu\u0006=\u0004sK^\u000eo\u001ft\rt\b|\u001fx't\u0018iKy\u0004x\u0018=\u0005r\u001f=\u0006|\u001f~\u0003=?_8^\u000eo\u001fQ\u0002n\u001f3"));
        }
        Signature signature = arg1;
        sprhyh sprhyh2 = this;
        arg1.initVerify(arg0);
        signature.update(sprhyh2.getTBSCertList());
        if (!signature.verify(sprhyh2.getSignature())) {
            throw new SignatureException(sprizda.spr_u2156__u201C_((String)"\u0003P\f\"$m%q`l/v`t%p)d9\"7k4j`q5r0n)g$\"0w\"n)a`i%{n"));
        }
    }

   private java.util.Set spr_u322F__u20E0__u2030_() {
      java.util.HashSet recoveredValue1 = new java.util.HashSet();
      java.util.HashSet recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprffm recoveredValue3 = ((com.spire.presentation.packages.sprhyh)(this)).spr_u2026_;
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
            com.spire.presentation.packages.sprsth recoveredValue15 = new com.spire.presentation.packages.sprsth((com.spire.presentation.packages.sprpim)(recoveredValue12), (boolean)((((com.spire.presentation.packages.sprhyh)(this)).spr_u2031_)), (com.spire.presentation.packages.sprnbm)(recoveredValue7));
            com.spire.presentation.packages.sprsth recoveredValue16 = recoveredValue15;
            boolean recoveredValue17 = ((java.util.Set)(recoveredValue2)).add((java.lang.Object)(recoveredValue16));
            boolean recoveredValue18 = ((com.spire.presentation.packages.sprhyh)(this)).spr_u2031_;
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
