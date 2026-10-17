package com.spire.presentation.packages;

import java.security.Signature;

import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SignatureException;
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
import java.net.UnknownHostException;

public abstract class sprgoj extends X509Certificate implements sprtw {
   public boolean[] spr_u2018_;
   public String spr_u2020_;
   public sprrr spr_u2026_;
   public sprbcm spr_u203C_;
   public byte[] spr_u201D_;
   public sprndm spr_u2031_;

   @Override
   public boolean hasUnsupportedCriticalExtension() {
      sprhgm sprhgm;
      if (this.getVersion() == 3 && (sprhgm = this.spr_u2031_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u25A1__u201D_/* $VF was: spr□” */()) != null) {
         Enumeration enumeration = sprhgm.spr_u201C__u21C7_/* $VF was: spr“⇇ */();

         label57:
         while (true) {
            for (Enumeration enumeration1 = enumeration; enumeration1.hasMoreElements(); enumeration1 = enumeration) {
               sprlem sprlem;
               if ((sprlem = (sprlem)enumeration.nextElement()).spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrdm.spr_u2013_)
                  || sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrdm.spr_u21A0_)
                  || sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrdm.spr_u2023_)
                  || sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrdm.spr_uFEFF__u2014_)
                  || sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrdm.spr_u2046_)
                  || sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrdm.spr_uFE3B_)
                  || sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrdm.spr_u2031_)
                  || sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrdm.spr_u2042_)
                  || sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrdm.spr_u232C_)
                  || sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrdm.spr_u00A7_)) {
                  continue label57;
               }

               if (!sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrdm.spr_uFE34_)) {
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
   public byte[] getTBSCertificate() throws CertificateEncodingException {
      try {
         return this.spr_u2031_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new CertificateEncodingException(ioexception.toString());
      }
   }

   @Override
   public boolean[] getKeyUsage() {
      return sproze.spr_u2501__u222D_/* $VF was: spr━∭ */(this.spr_u2018_);
   }

   @Override
   public List getExtendedKeyUsage() throws CertificateParsingException {
      byte[] abyte = spr_u3181__u233E_/* $VF was: sprㆁ⌾ */(this.spr_u2031_, "2.5.29.37");
      if (null == abyte) {
         return null;
      }

      try {
         sprszm sprszm = com.spire.presentation.packages.sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte));
         ArrayList arraylist = new ArrayList();

         int i;
         for (int j = i = 0; j != sprszm.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
            sprco sprco = sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i);
            i++;
            arraylist.add(((sprlem)sprco).spr_u2539__u2018_/* $VF was: spr┹‘ */());
         }

         return Collections.unmodifiableList(arraylist);
      } catch (Exception exception) {
         throw new CertificateParsingException(sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("F|QaQ.S|LmF}PgMi\u0003k[zF`GkG.HkZ.V}BiF.FvWkM}JaM"));
      }
   }

   @Override
   public void checkValidity(Date date) throws CertificateExpiredException, CertificateNotYetValidException {
      if (date.getTime() > this.getNotAfter().getTime()) {
         throw new CertificateExpiredException(
            new StringBuilder()
               .insert(0, sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u0004&\u0015=\u0007=\u00025\u00151A1\u0019$\b&\u00040A;\u000ft"))
               .append(this.spr_u2031_.spr_u3180__u21A0_/* $VF was: sprㆀ↠ */().spr_u215E__u21A0_/* $VF was: spr⅞↠ */())
               .toString()
         );
      }

      if (date.getTime() < this.getNotBefore().getTime()) {
         throw new CertificateNotYetValidException(
            new StringBuilder()
               .insert(0, sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("@kQzJhJmBzF.MaW.UoOgG.WgOb\u0003"))
               .append(this.spr_u2031_.spr_u215C__u21A0_/* $VF was: spr⅜↠ */().spr_u215E__u21A0_/* $VF was: spr⅞↠ */())
               .toString()
         );
      }
   }

   @Override
   public Collection getIssuerAlternativeNames() throws CertificateParsingException {
      return spr_u2521__u233E_/* $VF was: spr┡⌾ */(this.spr_u2031_, sprrdm.spr_u201D_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
   }

   @Override
   public sprnbm spr_u232C__u2013_/* $VF was: spr⌬– */() {
      return this.spr_u2031_.spr_u2019__u203B_/* $VF was: spr’※ */();
   }

   @Override
   public final void verify(PublicKey publickey) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
      this.spr_u2531__u233E_/* $VF was: spr┱⌾ */(publickey, new sprdmj(this));
   }

   @Override
   public String getSigAlgOID() {
      return this.spr_u2031_.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }

   @Override
   public sprdzl spr_u2156__uFEFF__u2014_/* $VF was: spr⅖﻿— */() {
      return this.spr_u2031_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */();
   }

   @Override
   public Date getNotBefore() {
      return this.spr_u2031_.spr_u215C__u21A0_/* $VF was: spr⅜↠ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
   }

   @Override
   public Collection getSubjectAlternativeNames() throws CertificateParsingException {
      return spr_u2521__u233E_/* $VF was: spr┡⌾ */(this.spr_u2031_, sprrdm.spr_u00A7_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
   }

   public static sproug spr_u322B__u20E1__u233C_/* $VF was: spr㈫⃡⌼ */(sprndm sprndm, String s) {
      sprhgm sprhgm = sprndm.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u25A1__u201D_/* $VF was: spr□” */();
      if (null != sprhgm) {
         sprrdm sprrdm = sprhgm.spr_u2550__u222D_/* $VF was: spr═∭ */(new sprlem(s));
         if (null != sprrdm) {
            return sprrdm.spr_u2512__u21AE_/* $VF was: spr┒↮ */();
         }
      }

      return null;
   }

   @Override
   public final void verify(PublicKey publickey, String s) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
      this.spr_u2531__u233E_/* $VF was: spr┱⌾ */(publickey, new sprvij(this, s));
   }

   @Override
   public X500Principal getIssuerX500Principal() {
      try {
         byte[] abyte = this.spr_u2031_.spr_u2022_/* $VF was: spr• */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
         return new X500Principal(abyte);
      } catch (IOException ioexception) {
         throw new IllegalStateException(sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("mB`\u0004z\u0003kMmLjF.J}P{F|\u0003Jm"));
      }
   }

   @Override
   public String getSigAlgName() {
      return this.spr_u2020_;
   }

   @Override
   public boolean[] getSubjectUniqueID() {
      sprgbf sprgbf;
      if ((sprgbf = this.spr_u2031_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u2120__u21AE_/* $VF was: spr℠↮ */()) != null) {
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

   public sprgoj(sprrr sprrr, sprndm sprndm, sprbcm sprbcm, boolean[] aboolean, String s, byte[] abyte) {
      this.spr_u2026_ = sprrr;
      this.spr_u2031_ = sprndm;
      this.spr_u203C_ = sprbcm;
      this.spr_u2018_ = aboolean;
      this.spr_u2020_ = s;
      this.spr_u201D_ = abyte;
   }

   public static byte[] spr_u3181__u233E_/* $VF was: sprㆁ⌾ */(sprndm sprndm, String s) {
      sproug sproug = spr_u322B__u20E1__u233C_/* $VF was: spr㈫⃡⌼ */(sprndm, s);
      return null != sproug ? sproug.spr_u222D__u21C6_/* $VF was: spr∭⇆ */() : null;
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      stringbuffer.append(sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("tA\u000fQ\tAtAtAtAtA\u0002\u0004&\u0012=\u000e:[t")).append(this.getVersion()).append(s);
      stringbuffer.append(sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003.\u0003.\u0003.\u0003.\u0003]F|JoO@VcAkQ4\u0003")).append(this.getSerialNumber()).append(s);
      stringbuffer.append(sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("tAtAtAtAtAtAt('\u0012!\u0004&%\u001a[t")).append(this.getIssuerDN()).append(s);
      stringbuffer.append(sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003.\u0003.\u0003.\u0003.\u0003.\u0003]WoQz\u0003JBzF4\u0003"))
         .append(this.getNotBefore())
         .append(s);
      stringbuffer.append(sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("tAtAtAtAtAt'=\u000f5\rt%5\u00151[t")).append(this.getNotAfter()).append(s);
      stringbuffer.append(sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003.\u0003.\u0003.\u0003.\u0003.\u0003.p{AdFmWJm4\u0003")).append(this.getSubjectDN()).append(s);
      stringbuffer.append(sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("tAtAtAtAtAt1!\u00038\b7A\u001f\u0004-[t")).append(this.getPublicKey()).append(s);
      stringbuffer.append(sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003.pgD`BzV|F.bbDaQgWfN4\u0003")).append(this.getSigAlgName()).append(s);
      sprcrj.spr_u215E__u233C_/* $VF was: spr⅞⌼ */(this.getSignature(), stringbuffer, s);
      sprhgm sprhgm = this.spr_u2031_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u25A1__u201D_/* $VF was: spr□” */();
      if (sprhgm != null) {
         Enumeration enumeration;
         if ((enumeration = sprhgm.spr_u201C__u21C7_/* $VF was: spr“⇇ */()).hasMoreElements()) {
            stringbuffer.append(sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("AtAtAtA\u0011\u0019 \u0004:\u0012=\u000e:\u0012nA^"));
         }

         while (enumeration.hasMoreElements()) {
            sprlem sprlem = (sprlem)enumeration.nextElement();
            sprrdm sprrdm;
            if ((sprrdm = sprhgm.spr_u2550__u222D_/* $VF was: spr═∭ */(sprlem)).spr_u2512__u21AE_/* $VF was: spr┒↮ */() != null) {
               byte[] abyte = sprrdm.spr_u2512__u21AE_/* $VF was: spr┒↮ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
               sprrzm sprrzm = new sprrzm(abyte);
               stringbuffer.append(
                     sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\u0003.\u0003.\u0003.\u0003.\u0003.\u0003.\u0003.\u0003.\u0003.\u0003.\u0003.@|JzJmBb\u000b")
                  )
                  .append(sprrdm.spr_u2013__u21C7_/* $VF was: spr–⇇ */())
                  .append(sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ht"));

               try {
                  if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrdm.spr_u232C_)) {
                     stringbuffer.append(sprbcm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */())).append(s);
                  } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrdm.spr_u2013_)) {
                     stringbuffer.append(sprfam.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */())).append(s);
                  } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprow.spr_u00AC_)) {
                     stringbuffer.append(new sprunm(sprgbf.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()))).append(s);
                  } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprow.spr_u232B_)) {
                     stringbuffer.append(new sprnqm(sprupm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()))).append(s);
                  } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprow.spr_u2023_)) {
                     stringbuffer.append(new sprkkm(sprupm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()))).append(s);
                  } else {
                     stringbuffer.append(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                     stringbuffer.append(sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003xBbVk\u00033\u0003"))
                        .append(spregm.spr_u251D__u21C7_/* $VF was: spr┝⇇ */(sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()))
                        .append(s);
                  }
               } catch (Exception exception) {
                  stringbuffer.append(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                  stringbuffer.append(sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u00175\r!\u0004t\\t"))
                     .append(sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t$\t$\t"))
                     .append(s);
               }
            } else {
               stringbuffer.append(s);
            }
         }
      }

      return stringbuffer.toString();
   }

   @Override
   public final void verify(PublicKey publickey, Provider provider) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
      try {
         this.spr_u2531__u233E_/* $VF was: spr┱⌾ */(publickey, new sprjjj(this, provider));
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new NoSuchAlgorithmException(
            new StringBuilder()
               .insert(0, sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011&\u000e\"\b0\u0004&A=\u0012'\u00141[t"))
               .append(nosuchproviderexception.getMessage())
               .toString()
         );
      }
   }

   @Override
   public byte[] getSigAlgParams() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   @Override
   public sprnbm spr_u203B__u00AC_/* $VF was: spr※¬ */() {
      return this.spr_u2031_.spr_u2022_/* $VF was: spr• */();
   }

   @Override
   public BigInteger getSerialNumber() {
      return this.spr_u2031_.spr_u00AC_/* $VF was: spr¬ */().spr_u2540_/* $VF was: spr╀ */();
   }

   @Override
   public boolean[] getIssuerUniqueID() {
      sprgbf sprgbf;
      if ((sprgbf = this.spr_u2031_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u253D__u21AE_/* $VF was: spr┽↮ */()) != null) {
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
   public int getBasicConstraints() {
      if (this.spr_u203C_ != null && this.spr_u203C_.spr_u2578__u21C7_/* $VF was: spr╸⇇ */()) {
         sprktm sprktm;
         return (sprktm = this.spr_u203C_.spr_u252B__u2500_/* $VF was: spr┫─ */()) == null ? Integer.MAX_VALUE : sprktm.spr_u253B__u2500_/* $VF was: spr┻─ */();
      } else {
         return -1;
      }
   }

   @Override
   public void checkValidity() throws CertificateExpiredException, CertificateNotYetValidException {
      this.checkValidity(new Date());
   }

   @Override
   public Principal getSubjectDN() {
      return new sprdzh(this.spr_u2031_.spr_u2019__u203B_/* $VF was: spr’※ */());
   }

   @Override
   public Set getCriticalExtensionOIDs() {
      if (this.getVersion() == 3) {
         HashSet hashset = new HashSet();
         sprhgm sprhgm;
         if ((sprhgm = this.spr_u2031_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u25A1__u201D_/* $VF was: spr□” */()) != null) {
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
   public X500Principal getSubjectX500Principal() {
      try {
         byte[] abyte = this.spr_u2031_.spr_u2019__u203B_/* $VF was: spr’※ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
         return new X500Principal(abyte);
      } catch (IOException ioexception) {
         throw new IllegalStateException(sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("@oM)W.F`@aGk\u0003}VlIk@z\u0003Jm"));
      }
   }

   @Override
   public int getVersion() {
      return this.spr_u2031_.spr_u2546__u21AE_/* $VF was: spr╆↮ */();
   }

   @Override
   public PublicKey getPublicKey() {
      try {
         return sprsci.spr_u2440__u222F_/* $VF was: spr⑀∯ */(this.spr_u2031_.spr_u2503__u203B_/* $VF was: spr┃※ */());
      } catch (IOException ioexception) {
         throw sprvhf.spr_u2530__u222C_/* $VF was: spr┰∬ */(
            new StringBuilder()
               .insert(0, sprxxda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00075\b8\u00040A \u000et\u00131\u0002;\u00171\u0013t\u0011!\u00038\b7A?\u0004-[t"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   @Override
   public Set getNonCriticalExtensionOIDs() {
      if (this.getVersion() == 3) {
         HashSet hashset = new HashSet();
         sprhgm sprhgm;
         if ((sprhgm = this.spr_u2031_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u25A1__u201D_/* $VF was: spr□” */()) != null) {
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
   public Principal getIssuerDN() {
      return new sprdzh(this.spr_u2031_.spr_u2022_/* $VF was: spr• */());
   }

   @Override
   public Date getNotAfter() {
      return this.spr_u2031_.spr_u3180__u21A0_/* $VF was: sprㆀ↠ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
   }

   @Override
   public byte[] getExtensionValue(String s) {
      sproug sproug = spr_u322B__u20E1__u233C_/* $VF was: spr㈫⃡⌼ */(this.spr_u2031_, s);
      if (null != sproug) {
         try {
            return sproug.spr_u2018_/* $VF was: spr‘ */();
         } catch (Exception exception) {
            throw sprvhf.spr_u2530__u222C_/* $VF was: spr┰∬ */(
               new StringBuilder().insert(0, sprwyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("kQ|L|\u0003~B|PgMi\u0003")).append(exception.getMessage()).toString(), exception
            );
         }
      } else {
         return null;
      }
   }

   @Override
   public byte[] getSignature() {
      return this.spr_u2031_.spr_u2046_/* $VF was: spr⁆ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
   }

   private static java.util.Collection spr_u2521__u233E_(com.spire.presentation.packages.sprndm arg0, java.lang.String arg1) throws java.security.cert.CertificateParsingException {
      byte[] recoveredValue0 = com.spire.presentation.packages.sprgoj.spr_u3181__u233E_((com.spire.presentation.packages.sprndm)(arg0), (java.lang.String)(arg1));
      byte[] recoveredValue1 = recoveredValue0;
      if (!(recoveredValue0 != null)) {
         return (java.util.Collection)(null);
      }
      java.util.ArrayList recoveredValue86;
      java.util.Enumeration recoveredValue87;
      java.util.ArrayList recoveredValue88;
      java.util.Enumeration recoveredValue89;
      tryExitrecoveredValue2: {
tryExitrecoveredValue3: {
try {
         java.util.ArrayList recoveredValue5 = new java.util.ArrayList();
         java.util.ArrayList recoveredValue6 = recoveredValue5;
         com.spire.presentation.packages.sprszm recoveredValue7 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue1));
         java.util.Enumeration recoveredValue8 = ((com.spire.presentation.packages.sprszm)(recoveredValue7)).spr_u2532__u222B_();
         java.util.Enumeration recoveredValue9 = recoveredValue8;
         java.util.Enumeration recoveredValue10 = (java.util.Enumeration)(recoveredValue8);
         looprecoveredValue11: while (true) {
            boolean recoveredValue12 = ((java.util.Enumeration)(recoveredValue10)).hasMoreElements();
            if ((recoveredValue12 ? 1 : 0) == 0) {
               int recoveredValue13 = ((java.util.Collection)(recoveredValue6)).size();
               if (!(recoveredValue13 != 0)) {
                  recoveredValue86 = (java.util.ArrayList)(recoveredValue6);
recoveredValue87 = (java.util.Enumeration)(recoveredValue9);
                  break tryExitrecoveredValue2;
               }
               recoveredValue88 = (java.util.ArrayList)(recoveredValue6);
recoveredValue89 = (java.util.Enumeration)(recoveredValue9);
               break tryExitrecoveredValue3;
            } else {
               java.lang.Object recoveredValue16 = ((java.util.Enumeration)(recoveredValue9)).nextElement();
               com.spire.presentation.packages.sprigm recoveredValue17 = com.spire.presentation.packages.sprigm.spr_u2531__u201C_((java.lang.Object)(recoveredValue16));
               com.spire.presentation.packages.sprigm recoveredValue18 = recoveredValue17;
               java.util.ArrayList recoveredValue20 = new java.util.ArrayList();
               java.util.ArrayList recoveredValue21 = recoveredValue20;
               int recoveredValue22 = ((com.spire.presentation.packages.sprigm)(recoveredValue18)).spr_u2502__uFEFF__u2014_();
               java.lang.Integer recoveredValue23 = com.spire.presentation.packages.spruaf.spr_u2449__u201D_((int)(recoveredValue22));
               boolean recoveredValue24 = ((java.util.List)(recoveredValue20)).add((java.lang.Object)(recoveredValue23));
               int recoveredValue25 = ((com.spire.presentation.packages.sprigm)(recoveredValue18)).spr_u2502__uFEFF__u2014_();
               switch ((int)(recoveredValue25)) {
                  case 0: case 3: case 5: {
                  java.util.ArrayList recoveredValue26 = (java.util.ArrayList)(recoveredValue21);
                  looprecoveredValue27: while (true) {
                     if (0 != 0) {
                        java.util.ArrayList recoveredValue28 = (java.util.ArrayList)(recoveredValue26);
                        recoveredValue26 = recoveredValue28;
                        continue looprecoveredValue27;
                     } else {
                        byte[] recoveredValue29 = ((com.spire.presentation.packages.sprigm)(recoveredValue18)).spr_u2018_();
                        boolean recoveredValue30 = ((java.util.List)(recoveredValue26)).add((java.lang.Object)(recoveredValue29));
                        java.util.List recoveredValue31 = java.util.Collections.unmodifiableList((java.util.List)(recoveredValue21));
                        boolean recoveredValue32 = ((java.util.Collection)(recoveredValue6)).add((java.lang.Object)(recoveredValue31));
                        java.util.Enumeration recoveredValue33 = (java.util.Enumeration)(recoveredValue9);
                        recoveredValue10 = recoveredValue33;
                        continue looprecoveredValue11;
                     }
                  }
                  }
                  case 1: case 2: case 6: {
                  com.spire.presentation.packages.sprco recoveredValue34 = ((com.spire.presentation.packages.sprigm)(recoveredValue18)).spr_u232D__uFEFF__u2014_();
                  com.spire.presentation.packages.sprml recoveredValue35 = (com.spire.presentation.packages.sprml)((java.lang.Object)(recoveredValue34));
                  java.lang.String recoveredValue36 = ((com.spire.presentation.packages.sprml)(recoveredValue35)).spr_u2327_();
                  boolean recoveredValue37 = ((java.util.List)(recoveredValue21)).add((java.lang.Object)(recoveredValue36));
                  java.util.List recoveredValue38 = java.util.Collections.unmodifiableList((java.util.List)(recoveredValue21));
                  boolean recoveredValue39 = ((java.util.Collection)(recoveredValue6)).add((java.lang.Object)(recoveredValue38));
                  java.util.Enumeration recoveredValue40 = (java.util.Enumeration)(recoveredValue9);
                  recoveredValue10 = recoveredValue40;
                  continue looprecoveredValue11;
                  }
                  case 4: {
                  com.spire.presentation.packages.spruu recoveredValue41 = com.spire.presentation.packages.sprkdm.spr_u233A_;
                  com.spire.presentation.packages.sprco recoveredValue42 = ((com.spire.presentation.packages.sprigm)(recoveredValue18)).spr_u232D__uFEFF__u2014_();
                  com.spire.presentation.packages.sprnbm recoveredValue43 = com.spire.presentation.packages.sprnbm.spr_u2531__u2500_((com.spire.presentation.packages.spruu)(recoveredValue41), (java.lang.Object)(recoveredValue42));
                  java.lang.String recoveredValue44 = ((com.spire.presentation.packages.sprnbm)(recoveredValue43)).toString();
                  boolean recoveredValue45 = ((java.util.List)(recoveredValue21)).add((java.lang.Object)(recoveredValue44));
                  java.util.List recoveredValue46 = java.util.Collections.unmodifiableList((java.util.List)(recoveredValue21));
                  boolean recoveredValue47 = ((java.util.Collection)(recoveredValue6)).add((java.lang.Object)(recoveredValue46));
                  java.util.Enumeration recoveredValue48 = (java.util.Enumeration)(recoveredValue9);
                  recoveredValue10 = recoveredValue48;
                  continue looprecoveredValue11;
                  }
                  case 7: {
                  com.spire.presentation.packages.sprco recoveredValue49 = ((com.spire.presentation.packages.sprigm)(recoveredValue18)).spr_u232D__uFEFF__u2014_();
                  com.spire.presentation.packages.sproug recoveredValue50 = com.spire.presentation.packages.sprfvg.spr_u2531__u201C_((java.lang.Object)(recoveredValue49));
                  byte[] recoveredValue51 = ((com.spire.presentation.packages.sproug)(recoveredValue50)).spr_u222D__u21C6_();
                  byte[] recoveredValue52 = recoveredValue51;
                  java.lang.String recoveredValue60;
                  tryExitrecoveredValue53: {
            try {
                     java.net.InetAddress recoveredValue54 = java.net.InetAddress.getByAddress((byte[])(recoveredValue52));
                     java.lang.String recoveredValue55 = ((java.net.InetAddress)(recoveredValue54)).getHostAddress();
                     java.lang.String recoveredValue56 = recoveredValue55;
                     recoveredValue60 = (java.lang.String)(recoveredValue56);
                     break tryExitrecoveredValue53;
                  } catch (java.net.UnknownHostException recoveredValue58) {
                     java.util.Enumeration recoveredValue59 = (java.util.Enumeration)(recoveredValue9);
                     recoveredValue10 = recoveredValue59;
                     continue looprecoveredValue11;
                  }
                  }
                  boolean recoveredValue61 = ((java.util.List)(recoveredValue21)).add((java.lang.Object)(recoveredValue60));
                  java.util.List recoveredValue62 = java.util.Collections.unmodifiableList((java.util.List)(recoveredValue21));
                  boolean recoveredValue63 = ((java.util.Collection)(recoveredValue6)).add((java.lang.Object)(recoveredValue62));
                  java.util.Enumeration recoveredValue64 = (java.util.Enumeration)(recoveredValue9);
                  recoveredValue10 = recoveredValue64;
                  continue looprecoveredValue11;
                  }
                  case 8: {
                  com.spire.presentation.packages.sprco recoveredValue65 = ((com.spire.presentation.packages.sprigm)(recoveredValue18)).spr_u232D__uFEFF__u2014_();
                  com.spire.presentation.packages.sprlem recoveredValue66 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue65));
                  java.lang.String recoveredValue67 = ((com.spire.presentation.packages.sprlem)(recoveredValue66)).spr_u2539__u2018_();
                  boolean recoveredValue68 = ((java.util.List)(recoveredValue21)).add((java.lang.Object)(recoveredValue67));
                  java.util.List recoveredValue69 = java.util.Collections.unmodifiableList((java.util.List)(recoveredValue21));
                  boolean recoveredValue70 = ((java.util.Collection)(recoveredValue6)).add((java.lang.Object)(recoveredValue69));
                  java.util.Enumeration recoveredValue71 = (java.util.Enumeration)(recoveredValue9);
                  recoveredValue10 = recoveredValue71;
                  continue looprecoveredValue11;
                  }
                  default: {
                  java.io.IOException recoveredValue81 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprxxda.spr_u2156__u201C_((java.lang.String)(("#5\u0005t\u00155\u0006t\u000f!\f6\u0004&[t"))))))))).append((int)((((com.spire.presentation.packages.sprigm)(recoveredValue18)).spr_u2502__uFEFF__u2014_())))))).toString())));
                  throw recoveredValue81;
                  }
               }
            }
         }
      } catch (java.lang.Exception recoveredValue82) {
         java.security.cert.CertificateParsingException recoveredValue85 = new java.security.cert.CertificateParsingException((java.lang.String)((((java.lang.Exception)(recoveredValue82)).getMessage())));
         throw recoveredValue85;
      }
      }
      try {
         java.util.Collection recoveredValue90 = java.util.Collections.unmodifiableCollection((java.util.Collection)(recoveredValue88));
         return (java.util.Collection)(recoveredValue90);
      } catch (java.lang.Exception recoveredValue91) {
         java.security.cert.CertificateParsingException recoveredValue94 = new java.security.cert.CertificateParsingException((java.lang.String)((((java.lang.Exception)(recoveredValue91)).getMessage())));
         throw recoveredValue94;
      }

      }
      return (java.util.Collection)((java.util.Collection)(null));

   }

   private void spr_u2531__u233E_(java.security.PublicKey arg0, com.spire.presentation.packages.sprkp arg1) throws java.security.cert.CertificateException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.SignatureException, java.security.NoSuchProviderException {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprwbk);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprndm recoveredValue1 = ((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_;
         com.spire.presentation.packages.sprddm recoveredValue2 = ((com.spire.presentation.packages.sprndm)(recoveredValue1)).spr_u2518__u203B_();
         boolean recoveredValue3 = com.spire.presentation.packages.sprcrj.spr_u3181__u233C_((com.spire.presentation.packages.sprddm)(recoveredValue2));
         if ((recoveredValue3 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprndm recoveredValue4 = ((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_;
            com.spire.presentation.packages.sprddm recoveredValue5 = ((com.spire.presentation.packages.sprndm)(recoveredValue4)).spr_u2518__u203B_();
            java.lang.String recoveredValue6 = com.spire.presentation.packages.sprcrj.spr_u2528__u2327_((com.spire.presentation.packages.sprddm)(recoveredValue5));
            java.lang.String recoveredValue7 = recoveredValue6;
            java.security.Signature recoveredValue8 = ((com.spire.presentation.packages.sprkp)(arg1)).spr_u2588__uFEFF__u2014_((java.lang.String)(recoveredValue7));
            java.security.Signature recoveredValue9 = recoveredValue8;
            boolean recoveredValue10 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprwbk);
            if (!((recoveredValue10 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.sprwbk recoveredValue11 = (com.spire.presentation.packages.sprwbk)((java.lang.Object)(arg0));
               java.util.List recoveredValue12 = ((com.spire.presentation.packages.sprwbk)(recoveredValue11)).spr_u2339__u232B_();
               java.util.List recoveredValue13 = recoveredValue12;
               int recoveredValue14 = 0;
               int recoveredValue15 = (int)(recoveredValue14);
               int recoveredValue16 = (int)(0);
               looprecoveredValue17: while (true) {
                  int recoveredValue18 = ((java.util.List)(recoveredValue13)).size();
                  if (!(recoveredValue16 == recoveredValue18)) {
                     try {
                        java.lang.Object recoveredValue19 = ((java.util.List)(recoveredValue13)).get((int)(recoveredValue15));
                        java.security.PublicKey recoveredValue20 = (java.security.PublicKey)((java.lang.Object)(recoveredValue19));
                        com.spire.presentation.packages.sprndm recoveredValue21 = ((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_;
                        com.spire.presentation.packages.sprddm recoveredValue22 = ((com.spire.presentation.packages.sprndm)(recoveredValue21)).spr_u2518__u203B_();
                        com.spire.presentation.packages.sprco recoveredValue23 = ((com.spire.presentation.packages.sprddm)(recoveredValue22)).spr_u25D1_();
                        byte[] recoveredValue24 = ((com.spire.presentation.packages.sprgoj)(this)).getSignature();
                        this.spr_u253F__u233C_((java.security.PublicKey)(recoveredValue20), (java.security.Signature)(recoveredValue9), (com.spire.presentation.packages.sprco)(recoveredValue23), (byte[])(recoveredValue24));
                        return;
                     } catch (java.security.InvalidKeyException recoveredValue25) {
                        int recoveredValue26 = recoveredValue15 + (1);
                        int recoveredValue27 = (int)(recoveredValue26);
                        int recoveredValue28 = (int)(recoveredValue26);
                        recoveredValue15 = recoveredValue27;
                        recoveredValue16 = recoveredValue28;
                        continue looprecoveredValue17;
                     }
                  }
                  java.security.InvalidKeyException recoveredValue32 = new java.security.InvalidKeyException((java.lang.String)((com.spire.presentation.packages.sprxxda.spr_u2156__u201C_((java.lang.String)((":\u000et\f5\u00157\t=\u000f3A'\b3\u000f5\u0015!\u00131A2\u000e!\u000f0"))))));
                  throw recoveredValue32;
               }
            }
            com.spire.presentation.packages.sprndm recoveredValue33 = ((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_;
            com.spire.presentation.packages.sprddm recoveredValue34 = ((com.spire.presentation.packages.sprndm)(recoveredValue33)).spr_u2518__u203B_();
            com.spire.presentation.packages.sprco recoveredValue35 = ((com.spire.presentation.packages.sprddm)(recoveredValue34)).spr_u25D1_();
            byte[] recoveredValue36 = ((com.spire.presentation.packages.sprgoj)(this)).getSignature();
            this.spr_u253F__u233C_((java.security.PublicKey)(arg0), (java.security.Signature)(recoveredValue9), (com.spire.presentation.packages.sprco)(recoveredValue35), (byte[])(recoveredValue36));
            return;
         } else {
            com.spire.presentation.packages.sprndm recoveredValue37 = ((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_;
            com.spire.presentation.packages.sprddm recoveredValue38 = ((com.spire.presentation.packages.sprndm)(recoveredValue37)).spr_u2518__u203B_();
            com.spire.presentation.packages.sprco recoveredValue39 = ((com.spire.presentation.packages.sprddm)(recoveredValue38)).spr_u25D1_();
            com.spire.presentation.packages.sprszm recoveredValue40 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue39));
            com.spire.presentation.packages.sprszm recoveredValue41 = recoveredValue40;
            com.spire.presentation.packages.sprndm recoveredValue42 = ((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_;
            com.spire.presentation.packages.sprgbf recoveredValue43 = ((com.spire.presentation.packages.sprndm)(recoveredValue42)).spr_u2046_();
            com.spire.presentation.packages.sprgbf recoveredValue44 = com.spire.presentation.packages.sprgbf.spr_u2531__u201C_((java.lang.Object)(recoveredValue43));
            byte[] recoveredValue45 = ((com.spire.presentation.packages.sprgbf)(recoveredValue44)).spr_u00A7__u00AC_();
            com.spire.presentation.packages.sprszm recoveredValue46 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue45));
            com.spire.presentation.packages.sprszm recoveredValue47 = recoveredValue46;
            int recoveredValue48 = 0;
            int recoveredValue49 = 0;
            int recoveredValue50 = (int)(recoveredValue48);
            int recoveredValue51 = (int)(recoveredValue49);
            int recoveredValue52 = (int)(0);
            looprecoveredValue53: while (true) {
               int recoveredValue54 = ((com.spire.presentation.packages.sprszm)(recoveredValue47)).spr_u2339_();
               if (recoveredValue52 == recoveredValue54) {
                  if (!(recoveredValue50 != 0)) {
                     java.security.InvalidKeyException recoveredValue58 = new java.security.InvalidKeyException((java.lang.String)((com.spire.presentation.packages.sprwyy.spr_u2156__u201C_((java.lang.String)(("Ma\u0003cBz@fJ`D.HkZ.EaV`G"))))));
                     throw recoveredValue58;
                  }
                  return;
               } else {
                  com.spire.presentation.packages.sprco recoveredValue59 = ((com.spire.presentation.packages.sprszm)(recoveredValue41)).spr_u2026__u222B_((int)(recoveredValue51));
                  com.spire.presentation.packages.sprddm recoveredValue60 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue59));
                  com.spire.presentation.packages.sprddm recoveredValue61 = recoveredValue60;
                  java.lang.String recoveredValue62 = com.spire.presentation.packages.sprcrj.spr_u2528__u2327_((com.spire.presentation.packages.sprddm)(recoveredValue60));
                  java.lang.String recoveredValue63 = recoveredValue62;
                  java.lang.Object recoveredValue64 = null;
                  int recoveredValue65 = (int)(recoveredValue50);
                  int recoveredValue93;
                  java.security.Signature recoveredValue94;
                  tryExitrecoveredValue66: {
            try {
                     java.security.Signature recoveredValue67 = ((com.spire.presentation.packages.sprkp)(arg1)).spr_u2588__uFEFF__u2014_((java.lang.String)(recoveredValue63));
                     java.security.Signature recoveredValue68 = recoveredValue67;
                     com.spire.presentation.packages.sprco recoveredValue69 = ((com.spire.presentation.packages.sprddm)(recoveredValue61)).spr_u25D1_();
                     com.spire.presentation.packages.sprco recoveredValue70 = ((com.spire.presentation.packages.sprszm)(recoveredValue47)).spr_u2026__u222B_((int)(recoveredValue51));
                     com.spire.presentation.packages.sprgbf recoveredValue71 = com.spire.presentation.packages.sprgbf.spr_u2531__u201C_((java.lang.Object)(recoveredValue70));
                     byte[] recoveredValue72 = ((com.spire.presentation.packages.sprgbf)(recoveredValue71)).spr_u00A7__u00AC_();
                     this.spr_u253F__u233C_((java.security.PublicKey)(arg0), (java.security.Signature)(recoveredValue68), (com.spire.presentation.packages.sprco)(recoveredValue69), (byte[])(recoveredValue72));
                     int recoveredValue73 = 1;
                     recoveredValue65 = (int)(recoveredValue73);
                     recoveredValue93 = (int)(recoveredValue73);
            recoveredValue94 = (java.security.Signature)(recoveredValue68);
                     break tryExitrecoveredValue66;
                  } catch (java.security.InvalidKeyException recoveredValue75) {
                     int recoveredValue76 = recoveredValue65;
                     if (!(recoveredValue64 == null)) {
                        throw (java.lang.RuntimeException)(recoveredValue64);
                     }
                     int recoveredValue77 = recoveredValue51 + (1);
                     int recoveredValue78 = (int)(recoveredValue76);
                     int recoveredValue79 = (int)(recoveredValue77);
                     int recoveredValue80 = (int)(recoveredValue77);
                     recoveredValue50 = recoveredValue78;
                     recoveredValue51 = recoveredValue79;
                     recoveredValue52 = recoveredValue80;
                     continue looprecoveredValue53;
                  } catch (java.security.NoSuchAlgorithmException recoveredValue81) {
                     int recoveredValue82 = recoveredValue65;
                     if (!(recoveredValue64 == null)) {
                        throw (java.lang.RuntimeException)(recoveredValue64);
                     }
                     int recoveredValue83 = recoveredValue51 + (1);
                     int recoveredValue84 = (int)(recoveredValue82);
                     int recoveredValue85 = (int)(recoveredValue83);
                     int recoveredValue86 = (int)(recoveredValue83);
                     recoveredValue50 = recoveredValue84;
                     recoveredValue51 = recoveredValue85;
                     recoveredValue52 = recoveredValue86;
                     continue looprecoveredValue53;
                  } catch (java.security.SignatureException recoveredValue87) {
                     int recoveredValue88 = recoveredValue65;
                     if (!(recoveredValue87 == null)) {
                        throw recoveredValue87;
                     }
                     int recoveredValue89 = recoveredValue51 + (1);
                     int recoveredValue90 = (int)(recoveredValue88);
                     int recoveredValue91 = (int)(recoveredValue89);
                     int recoveredValue92 = (int)(recoveredValue89);
                     recoveredValue50 = recoveredValue90;
                     recoveredValue51 = recoveredValue91;
                     recoveredValue52 = recoveredValue92;
                     continue looprecoveredValue53;
                  }
                  }
                  if (!(recoveredValue64 == null)) {
                     throw (java.lang.RuntimeException)(recoveredValue64);
                  }
                  int recoveredValue95 = recoveredValue51 + (1);
                  int recoveredValue96 = (int)(recoveredValue93);
                  int recoveredValue97 = (int)(recoveredValue95);
                  int recoveredValue98 = (int)(recoveredValue95);
                  recoveredValue50 = recoveredValue96;
                  recoveredValue51 = recoveredValue97;
                  recoveredValue52 = recoveredValue98;
                  continue looprecoveredValue53;
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprndm recoveredValue99 = ((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_;
         com.spire.presentation.packages.sprddm recoveredValue100 = ((com.spire.presentation.packages.sprndm)(recoveredValue99)).spr_u2518__u203B_();
         boolean recoveredValue101 = com.spire.presentation.packages.sprcrj.spr_u3181__u233C_((com.spire.presentation.packages.sprddm)(recoveredValue100));
         if ((recoveredValue101 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprndm recoveredValue102 = ((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_;
            com.spire.presentation.packages.sprddm recoveredValue103 = ((com.spire.presentation.packages.sprndm)(recoveredValue102)).spr_u2518__u203B_();
            boolean recoveredValue104 = com.spire.presentation.packages.sprcrj.spr_u3181__u233C_((com.spire.presentation.packages.sprddm)(recoveredValue103));
            if ((recoveredValue104 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprndm recoveredValue105 = ((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_;
               com.spire.presentation.packages.sprddm recoveredValue106 = ((com.spire.presentation.packages.sprndm)(recoveredValue105)).spr_u2518__u203B_();
               java.lang.String recoveredValue107 = com.spire.presentation.packages.sprcrj.spr_u2528__u2327_((com.spire.presentation.packages.sprddm)(recoveredValue106));
               java.lang.String recoveredValue108 = recoveredValue107;
               java.security.Signature recoveredValue109 = ((com.spire.presentation.packages.sprkp)(arg1)).spr_u2588__uFEFF__u2014_((java.lang.String)(recoveredValue108));
               java.security.Signature recoveredValue110 = recoveredValue109;
               boolean recoveredValue111 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprwbk);
               if (!((recoveredValue111 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprwbk recoveredValue112 = (com.spire.presentation.packages.sprwbk)((java.lang.Object)(arg0));
                  java.util.List recoveredValue113 = ((com.spire.presentation.packages.sprwbk)(recoveredValue112)).spr_u2339__u232B_();
                  java.util.List recoveredValue114 = recoveredValue113;
                  int recoveredValue115 = 0;
                  int recoveredValue116 = (int)(recoveredValue115);
                  int recoveredValue117 = (int)(0);
                  looprecoveredValue118: while (true) {
                     int recoveredValue119 = ((java.util.List)(recoveredValue114)).size();
                     if (!(recoveredValue117 == recoveredValue119)) {
                        try {
                           java.lang.Object recoveredValue120 = ((java.util.List)(recoveredValue114)).get((int)(recoveredValue116));
                           java.security.PublicKey recoveredValue121 = (java.security.PublicKey)((java.lang.Object)(recoveredValue120));
                           com.spire.presentation.packages.sprndm recoveredValue122 = ((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_;
                           com.spire.presentation.packages.sprddm recoveredValue123 = ((com.spire.presentation.packages.sprndm)(recoveredValue122)).spr_u2518__u203B_();
                           com.spire.presentation.packages.sprco recoveredValue124 = ((com.spire.presentation.packages.sprddm)(recoveredValue123)).spr_u25D1_();
                           byte[] recoveredValue125 = ((com.spire.presentation.packages.sprgoj)(this)).getSignature();
                           this.spr_u253F__u233C_((java.security.PublicKey)(recoveredValue121), (java.security.Signature)(recoveredValue110), (com.spire.presentation.packages.sprco)(recoveredValue124), (byte[])(recoveredValue125));
                           return;
                        } catch (java.security.InvalidKeyException recoveredValue126) {
                           int recoveredValue127 = recoveredValue116 + (1);
                           int recoveredValue128 = (int)(recoveredValue127);
                           int recoveredValue129 = (int)(recoveredValue127);
                           recoveredValue116 = recoveredValue128;
                           recoveredValue117 = recoveredValue129;
                           continue looprecoveredValue118;
                        }
                     }
                     java.security.InvalidKeyException recoveredValue133 = new java.security.InvalidKeyException((java.lang.String)((com.spire.presentation.packages.sprxxda.spr_u2156__u201C_((java.lang.String)((":\u000et\f5\u00157\t=\u000f3A'\b3\u000f5\u0015!\u00131A2\u000e!\u000f0"))))));
                     throw recoveredValue133;
                  }
               }
               com.spire.presentation.packages.sprndm recoveredValue134 = ((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_;
               com.spire.presentation.packages.sprddm recoveredValue135 = ((com.spire.presentation.packages.sprndm)(recoveredValue134)).spr_u2518__u203B_();
               com.spire.presentation.packages.sprco recoveredValue136 = ((com.spire.presentation.packages.sprddm)(recoveredValue135)).spr_u25D1_();
               byte[] recoveredValue137 = ((com.spire.presentation.packages.sprgoj)(this)).getSignature();
               this.spr_u253F__u233C_((java.security.PublicKey)(arg0), (java.security.Signature)(recoveredValue110), (com.spire.presentation.packages.sprco)(recoveredValue136), (byte[])(recoveredValue137));
               return;
            } else {
               com.spire.presentation.packages.sprndm recoveredValue138 = ((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_;
               com.spire.presentation.packages.sprddm recoveredValue139 = ((com.spire.presentation.packages.sprndm)(recoveredValue138)).spr_u2518__u203B_();
               com.spire.presentation.packages.sprco recoveredValue140 = ((com.spire.presentation.packages.sprddm)(recoveredValue139)).spr_u25D1_();
               com.spire.presentation.packages.sprszm recoveredValue141 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue140));
               com.spire.presentation.packages.sprszm recoveredValue142 = recoveredValue141;
               com.spire.presentation.packages.sprndm recoveredValue143 = ((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_;
               com.spire.presentation.packages.sprgbf recoveredValue144 = ((com.spire.presentation.packages.sprndm)(recoveredValue143)).spr_u2046_();
               com.spire.presentation.packages.sprgbf recoveredValue145 = com.spire.presentation.packages.sprgbf.spr_u2531__u201C_((java.lang.Object)(recoveredValue144));
               byte[] recoveredValue146 = ((com.spire.presentation.packages.sprgbf)(recoveredValue145)).spr_u00A7__u00AC_();
               com.spire.presentation.packages.sprszm recoveredValue147 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue146));
               com.spire.presentation.packages.sprszm recoveredValue148 = recoveredValue147;
               int recoveredValue149 = 0;
               int recoveredValue150 = 0;
               int recoveredValue151 = (int)(recoveredValue149);
               int recoveredValue152 = (int)(recoveredValue150);
               int recoveredValue153 = (int)(0);
               looprecoveredValue154: while (true) {
                  int recoveredValue155 = ((com.spire.presentation.packages.sprszm)(recoveredValue148)).spr_u2339_();
                  if (recoveredValue153 == recoveredValue155) {
                     if (!(recoveredValue151 != 0)) {
                        java.security.InvalidKeyException recoveredValue159 = new java.security.InvalidKeyException((java.lang.String)((com.spire.presentation.packages.sprwyy.spr_u2156__u201C_((java.lang.String)(("Ma\u0003cBz@fJ`D.HkZ.EaV`G"))))));
                        throw recoveredValue159;
                     }
                     return;
                  } else {
                     com.spire.presentation.packages.sprco recoveredValue160 = ((com.spire.presentation.packages.sprszm)(recoveredValue142)).spr_u2026__u222B_((int)(recoveredValue152));
                     com.spire.presentation.packages.sprddm recoveredValue161 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue160));
                     com.spire.presentation.packages.sprddm recoveredValue162 = recoveredValue161;
                     java.lang.String recoveredValue163 = com.spire.presentation.packages.sprcrj.spr_u2528__u2327_((com.spire.presentation.packages.sprddm)(recoveredValue161));
                     java.lang.String recoveredValue164 = recoveredValue163;
                     java.lang.Object recoveredValue165 = null;
                     int recoveredValue166 = (int)(recoveredValue151);
                     int recoveredValue194;
                     java.security.Signature recoveredValue195;
                     tryExitrecoveredValue167: {
               try {
                        java.security.Signature recoveredValue168 = ((com.spire.presentation.packages.sprkp)(arg1)).spr_u2588__uFEFF__u2014_((java.lang.String)(recoveredValue164));
                        java.security.Signature recoveredValue169 = recoveredValue168;
                        com.spire.presentation.packages.sprco recoveredValue170 = ((com.spire.presentation.packages.sprddm)(recoveredValue162)).spr_u25D1_();
                        com.spire.presentation.packages.sprco recoveredValue171 = ((com.spire.presentation.packages.sprszm)(recoveredValue148)).spr_u2026__u222B_((int)(recoveredValue152));
                        com.spire.presentation.packages.sprgbf recoveredValue172 = com.spire.presentation.packages.sprgbf.spr_u2531__u201C_((java.lang.Object)(recoveredValue171));
                        byte[] recoveredValue173 = ((com.spire.presentation.packages.sprgbf)(recoveredValue172)).spr_u00A7__u00AC_();
                        this.spr_u253F__u233C_((java.security.PublicKey)(arg0), (java.security.Signature)(recoveredValue169), (com.spire.presentation.packages.sprco)(recoveredValue170), (byte[])(recoveredValue173));
                        int recoveredValue174 = 1;
                        recoveredValue166 = (int)(recoveredValue174);
                        recoveredValue194 = (int)(recoveredValue174);
               recoveredValue195 = (java.security.Signature)(recoveredValue169);
                        break tryExitrecoveredValue167;
                     } catch (java.security.InvalidKeyException recoveredValue176) {
                        int recoveredValue177 = recoveredValue166;
                        if (!(recoveredValue165 == null)) {
                           throw (java.lang.RuntimeException)(recoveredValue165);
                        }
                        int recoveredValue178 = recoveredValue152 + (1);
                        int recoveredValue179 = (int)(recoveredValue177);
                        int recoveredValue180 = (int)(recoveredValue178);
                        int recoveredValue181 = (int)(recoveredValue178);
                        recoveredValue151 = recoveredValue179;
                        recoveredValue152 = recoveredValue180;
                        recoveredValue153 = recoveredValue181;
                        continue looprecoveredValue154;
                     } catch (java.security.NoSuchAlgorithmException recoveredValue182) {
                        int recoveredValue183 = recoveredValue166;
                        if (!(recoveredValue165 == null)) {
                           throw (java.lang.RuntimeException)(recoveredValue165);
                        }
                        int recoveredValue184 = recoveredValue152 + (1);
                        int recoveredValue185 = (int)(recoveredValue183);
                        int recoveredValue186 = (int)(recoveredValue184);
                        int recoveredValue187 = (int)(recoveredValue184);
                        recoveredValue151 = recoveredValue185;
                        recoveredValue152 = recoveredValue186;
                        recoveredValue153 = recoveredValue187;
                        continue looprecoveredValue154;
                     } catch (java.security.SignatureException recoveredValue188) {
                        int recoveredValue189 = recoveredValue166;
                        if (!(recoveredValue188 == null)) {
                           throw recoveredValue188;
                        }
                        int recoveredValue190 = recoveredValue152 + (1);
                        int recoveredValue191 = (int)(recoveredValue189);
                        int recoveredValue192 = (int)(recoveredValue190);
                        int recoveredValue193 = (int)(recoveredValue190);
                        recoveredValue151 = recoveredValue191;
                        recoveredValue152 = recoveredValue192;
                        recoveredValue153 = recoveredValue193;
                        continue looprecoveredValue154;
                     }
                     }
                     if (!(recoveredValue165 == null)) {
                        throw (java.lang.RuntimeException)(recoveredValue165);
                     }
                     int recoveredValue196 = recoveredValue152 + (1);
                     int recoveredValue197 = (int)(recoveredValue194);
                     int recoveredValue198 = (int)(recoveredValue196);
                     int recoveredValue199 = (int)(recoveredValue196);
                     recoveredValue151 = recoveredValue197;
                     recoveredValue152 = recoveredValue198;
                     recoveredValue153 = recoveredValue199;
                     continue looprecoveredValue154;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprwbk recoveredValue200 = (com.spire.presentation.packages.sprwbk)((java.lang.Object)(arg0));
            java.util.List recoveredValue201 = ((com.spire.presentation.packages.sprwbk)(recoveredValue200)).spr_u2339__u232B_();
            java.util.List recoveredValue202 = recoveredValue201;
            com.spire.presentation.packages.sprndm recoveredValue203 = ((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_;
            com.spire.presentation.packages.sprddm recoveredValue204 = ((com.spire.presentation.packages.sprndm)(recoveredValue203)).spr_u2518__u203B_();
            com.spire.presentation.packages.sprco recoveredValue205 = ((com.spire.presentation.packages.sprddm)(recoveredValue204)).spr_u25D1_();
            com.spire.presentation.packages.sprszm recoveredValue206 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue205));
            com.spire.presentation.packages.sprszm recoveredValue207 = recoveredValue206;
            com.spire.presentation.packages.sprndm recoveredValue208 = ((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_;
            com.spire.presentation.packages.sprgbf recoveredValue209 = ((com.spire.presentation.packages.sprndm)(recoveredValue208)).spr_u2046_();
            com.spire.presentation.packages.sprgbf recoveredValue210 = com.spire.presentation.packages.sprgbf.spr_u2531__u201C_((java.lang.Object)(recoveredValue209));
            byte[] recoveredValue211 = ((com.spire.presentation.packages.sprgbf)(recoveredValue210)).spr_u00A7__u00AC_();
            com.spire.presentation.packages.sprszm recoveredValue212 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue211));
            com.spire.presentation.packages.sprszm recoveredValue213 = recoveredValue212;
            int recoveredValue214 = 0;
            int recoveredValue215 = 0;
            int recoveredValue216 = (int)(recoveredValue214);
            int recoveredValue217 = (int)(recoveredValue215);
            int recoveredValue218 = (int)(0);
            looprecoveredValue219: while (true) {
               int recoveredValue220 = ((java.util.List)(recoveredValue202)).size();
               if (recoveredValue218 == recoveredValue220) {
                  if (!(recoveredValue216 != 0)) {
                     java.security.InvalidKeyException recoveredValue224 = new java.security.InvalidKeyException((java.lang.String)((com.spire.presentation.packages.sprxxda.spr_u2156__u201C_((java.lang.String)((":\u000et\f5\u00157\t=\u000f3A?\u0004-A2\u000e!\u000f0"))))));
                     throw recoveredValue224;
                  }
                  return;
               } else {
                  java.lang.Object recoveredValue225 = ((java.util.List)(recoveredValue202)).get((int)(recoveredValue217));
                  if (recoveredValue225 != null) {
                     com.spire.presentation.packages.sprco recoveredValue226 = ((com.spire.presentation.packages.sprszm)(recoveredValue207)).spr_u2026__u222B_((int)(recoveredValue217));
                     com.spire.presentation.packages.sprddm recoveredValue227 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue226));
                     com.spire.presentation.packages.sprddm recoveredValue228 = recoveredValue227;
                     java.lang.String recoveredValue229 = com.spire.presentation.packages.sprcrj.spr_u2528__u2327_((com.spire.presentation.packages.sprddm)(recoveredValue227));
                     java.lang.String recoveredValue230 = recoveredValue229;
                     java.security.Signature recoveredValue231 = ((com.spire.presentation.packages.sprkp)(arg1)).spr_u2588__uFEFF__u2014_((java.lang.String)(recoveredValue230));
                     java.security.Signature recoveredValue232 = recoveredValue231;
                     java.lang.Object recoveredValue233 = null;
                     int recoveredValue234 = (int)(recoveredValue216);
                     int recoveredValue250;
                     tryExitrecoveredValue235: {
               try {
                        java.lang.Object recoveredValue236 = ((java.util.List)(recoveredValue202)).get((int)(recoveredValue217));
                        java.security.PublicKey recoveredValue237 = (java.security.PublicKey)((java.lang.Object)(recoveredValue236));
                        com.spire.presentation.packages.sprco recoveredValue238 = ((com.spire.presentation.packages.sprddm)(recoveredValue228)).spr_u25D1_();
                        com.spire.presentation.packages.sprco recoveredValue239 = ((com.spire.presentation.packages.sprszm)(recoveredValue213)).spr_u2026__u222B_((int)(recoveredValue217));
                        com.spire.presentation.packages.sprgbf recoveredValue240 = com.spire.presentation.packages.sprgbf.spr_u2531__u201C_((java.lang.Object)(recoveredValue239));
                        byte[] recoveredValue241 = ((com.spire.presentation.packages.sprgbf)(recoveredValue240)).spr_u00A7__u00AC_();
                        this.spr_u253F__u233C_((java.security.PublicKey)(recoveredValue237), (java.security.Signature)(recoveredValue232), (com.spire.presentation.packages.sprco)(recoveredValue238), (byte[])(recoveredValue241));
                        int recoveredValue242 = 1;
                        recoveredValue234 = (int)(recoveredValue242);
                        recoveredValue250 = (int)(recoveredValue242);
                        break tryExitrecoveredValue235;
                     } catch (java.security.SignatureException recoveredValue244) {
                        int recoveredValue245 = recoveredValue234;
                        if (!(recoveredValue244 == null)) {
                           throw recoveredValue244;
                        }
                        int recoveredValue246 = recoveredValue217 + (1);
                        int recoveredValue247 = (int)(recoveredValue245);
                        int recoveredValue248 = (int)(recoveredValue246);
                        int recoveredValue249 = (int)(recoveredValue246);
                        recoveredValue216 = recoveredValue247;
                        recoveredValue217 = recoveredValue248;
                        recoveredValue218 = recoveredValue249;
                        continue looprecoveredValue219;
                     }
                     }
                     if (!(recoveredValue233 == null)) {
                        throw (java.lang.RuntimeException)(recoveredValue233);
                     }
                     int recoveredValue251 = recoveredValue217 + (1);
                     int recoveredValue252 = (int)(recoveredValue250);
                     int recoveredValue253 = (int)(recoveredValue251);
                     int recoveredValue254 = (int)(recoveredValue251);
                     recoveredValue216 = recoveredValue252;
                     recoveredValue217 = recoveredValue253;
                     recoveredValue218 = recoveredValue254;
                     continue looprecoveredValue219;
                  } else {
                     int recoveredValue255 = recoveredValue217 + (1);
                     int recoveredValue256 = (int)(recoveredValue216);
                     int recoveredValue257 = (int)(recoveredValue255);
                     int recoveredValue258 = (int)(recoveredValue255);
                     recoveredValue216 = recoveredValue256;
                     recoveredValue217 = recoveredValue257;
                     recoveredValue218 = recoveredValue258;
                     continue looprecoveredValue219;
                  }
               }
            }
         }
      }
   }

   private void spr_u253F__u233C_(java.security.PublicKey arg0, java.security.Signature arg1, com.spire.presentation.packages.sprco arg2, byte[] arg3) throws java.security.cert.CertificateException, java.security.NoSuchAlgorithmException, java.security.SignatureException, java.security.InvalidKeyException {
      com.spire.presentation.packages.sprndm recoveredValue0 = ((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_;
      com.spire.presentation.packages.sprddm recoveredValue1 = ((com.spire.presentation.packages.sprndm)(recoveredValue0)).spr_u2518__u203B_();
      com.spire.presentation.packages.sprndm recoveredValue2 = ((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_;
      com.spire.presentation.packages.sprdzl recoveredValue3 = ((com.spire.presentation.packages.sprndm)(recoveredValue2)).spr_u232D__u21AE_();
      com.spire.presentation.packages.sprddm recoveredValue4 = ((com.spire.presentation.packages.sprdzl)(recoveredValue3)).spr_u2046_();
      boolean recoveredValue5 = this.spr_u222D__u233C_((com.spire.presentation.packages.sprddm)(recoveredValue1), (com.spire.presentation.packages.sprddm)(recoveredValue4));
      if (!((recoveredValue5 ? 1 : 0) != 0)) {
         java.security.cert.CertificateException recoveredValue9 = new java.security.cert.CertificateException((java.lang.String)((com.spire.presentation.packages.sprwyy.spr_u2156__u201C_((java.lang.String)(("}JiMoW{Qk\u0003oOiL|JzKc\u0003gM.wLp.@kQz\u0003`Lz\u0003}BcF.B}\u0003aVzF|\u0003mF|W"))))));
         throw recoveredValue9;
      }
      com.spire.presentation.packages.sprcrj.spr_u21C6__u233C_((java.security.Signature)(arg1), (com.spire.presentation.packages.sprco)(arg2));
      ((java.security.Signature)(arg1)).initVerify((java.security.PublicKey)(arg0));
      java.io.BufferedOutputStream recoveredValue23;
      tryExitrecoveredValue10: {
try {
         java.io.BufferedOutputStream recoveredValue13 = new java.io.BufferedOutputStream((java.io.OutputStream)((com.spire.presentation.packages.sprrxj.spr_u250B__u2444_((java.security.Signature)(arg1)))), (int)(512));
         java.io.BufferedOutputStream recoveredValue14 = recoveredValue13;
         com.spire.presentation.packages.sprndm recoveredValue15 = ((com.spire.presentation.packages.sprgoj)(this)).spr_u2031_;
         com.spire.presentation.packages.sprdzl recoveredValue16 = ((com.spire.presentation.packages.sprndm)(recoveredValue15)).spr_u232D__u21AE_();
         java.lang.String recoveredValue17 = "DER";
         ((com.spire.presentation.packages.sprdzl)(recoveredValue16)).spr_u2512__u222D_((java.io.OutputStream)(recoveredValue14), (java.lang.String)(recoveredValue17));
         ((java.io.OutputStream)(recoveredValue14)).close();
         recoveredValue23 = (java.io.BufferedOutputStream)(recoveredValue14);
         break tryExitrecoveredValue10;
      } catch (java.io.IOException recoveredValue19) {
         java.security.cert.CertificateEncodingException recoveredValue22 = new java.security.cert.CertificateEncodingException((java.lang.String)((((java.io.IOException)(recoveredValue19)).toString())));
         throw recoveredValue22;
      }
      }
      boolean recoveredValue24 = ((java.security.Signature)(arg1)).verify((byte[])(arg3));
      if (!((recoveredValue24 ? 1 : 0) != 0)) {
         java.security.SignatureException recoveredValue28 = new java.security.SignatureException((java.lang.String)((com.spire.presentation.packages.sprxxda.spr_u2156__u201C_((java.lang.String)(("7\u0004&\u0015=\u0007=\u00025\u00151A0\u000e1\u0012t\u000f;\u0015t\u00171\u0013=\u0007-A#\b \tt\u0012!\u0011$\r=\u00040A?\u0004-"))))));
         throw recoveredValue28;
      }
      return;
   }

   private boolean spr_u222D__u233C_(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sprddm arg1) {
      com.spire.presentation.packages.sprlem recoveredValue0 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u250F_();
      com.spire.presentation.packages.sprlem recoveredValue1 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u250F_();
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprlem)(recoveredValue0)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue1));
      if (!((recoveredValue2 ? 1 : 0) != 0)) {
         return ((0 & 1) != 0);
      }
      java.lang.String recoveredValue3 = "@aN P~J|F S}NaGkO Pk@{QgWw\rv\u0016>\u001a BbOaTQBlPkMz|kR{Jx|@vBo";
      java.lang.String recoveredValue4 = com.spire.presentation.packages.sprwyy.spr_u2156__u201C_((java.lang.String)(recoveredValue3));
      boolean recoveredValue5 = com.spire.presentation.packages.sprjcf.spr_u2042__u222D_((java.lang.String)(recoveredValue4));
      if ((recoveredValue5 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprco recoveredValue6 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_();
         if (!(recoveredValue6 == null)) {
            com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_();
            com.spire.presentation.packages.sprco recoveredValue8 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u25D1_();
            boolean recoveredValue9 = ((java.lang.Object)(recoveredValue7)).equals((java.lang.Object)(recoveredValue8));
            return recoveredValue9;
         }
         com.spire.presentation.packages.sprco recoveredValue10 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u25D1_();
         if (!(recoveredValue10 == null)) {
            com.spire.presentation.packages.sprco recoveredValue11 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u25D1_();
            com.spire.presentation.packages.sprco recoveredValue12 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_();
            boolean recoveredValue13 = ((java.lang.Object)(recoveredValue11)).equals((java.lang.Object)(recoveredValue12));
            return recoveredValue13;
         }
         return ((1 & 1) != 0);
      } else {
         com.spire.presentation.packages.sprco recoveredValue14 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_();
         if (!(recoveredValue14 != null)) {
            com.spire.presentation.packages.sprco recoveredValue15 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u25D1_();
            if (recoveredValue15 == null) {
               return ((1 & 1) != 0);
            } else {
               com.spire.presentation.packages.sprco recoveredValue16 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u25D1_();
               com.spire.presentation.packages.sprpen recoveredValue17 = com.spire.presentation.packages.sprpen.spr_u2031_;
               boolean recoveredValue18 = ((java.lang.Object)(recoveredValue16)).equals((java.lang.Object)(recoveredValue17));
               if (!((recoveredValue18 ? 1 : 0) != 0)) {
                  return ((0 & 1) != 0);
               }
               return ((1 & 1) != 0);
            }
         }
         com.spire.presentation.packages.sprco recoveredValue19 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u25D1_();
         if (!(recoveredValue19 != null)) {
            com.spire.presentation.packages.sprco recoveredValue20 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_();
            if (recoveredValue20 == null) {
               return ((1 & 1) != 0);
            } else {
               com.spire.presentation.packages.sprco recoveredValue21 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_();
               com.spire.presentation.packages.sprpen recoveredValue22 = com.spire.presentation.packages.sprpen.spr_u2031_;
               boolean recoveredValue23 = ((java.lang.Object)(recoveredValue21)).equals((java.lang.Object)(recoveredValue22));
               if (!((recoveredValue23 ? 1 : 0) != 0)) {
                  return ((0 & 1) != 0);
               }
               return ((1 & 1) != 0);
            }
         }
         com.spire.presentation.packages.sprco recoveredValue24 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_();
         if (!(recoveredValue24 == null)) {
            com.spire.presentation.packages.sprco recoveredValue25 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_();
            com.spire.presentation.packages.sprco recoveredValue26 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u25D1_();
            boolean recoveredValue27 = ((java.lang.Object)(recoveredValue25)).equals((java.lang.Object)(recoveredValue26));
            return recoveredValue27;
         }
         com.spire.presentation.packages.sprco recoveredValue28 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u25D1_();
         if (!(recoveredValue28 == null)) {
            com.spire.presentation.packages.sprco recoveredValue29 = ((com.spire.presentation.packages.sprddm)(arg1)).spr_u25D1_();
            com.spire.presentation.packages.sprco recoveredValue30 = ((com.spire.presentation.packages.sprddm)(arg0)).spr_u25D1_();
            boolean recoveredValue31 = ((java.lang.Object)(recoveredValue29)).equals((java.lang.Object)(recoveredValue30));
            return recoveredValue31;
         }
         return ((1 & 1) != 0);
      }
   }
}
