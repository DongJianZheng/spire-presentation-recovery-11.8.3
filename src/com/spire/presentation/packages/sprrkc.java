package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprbne;
import com.spire.presentation.packages.sprbrb;
import com.spire.presentation.packages.sprcae;
import com.spire.presentation.packages.sprcge;
import com.spire.presentation.packages.sprcje;
import com.spire.presentation.packages.sprdbe;
import com.spire.presentation.packages.sprdce;
import com.spire.presentation.packages.sprfjb;
import com.spire.presentation.packages.sprgle;
import com.spire.presentation.packages.sprhge;
import com.spire.presentation.packages.sprhnc;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.spriwa;
import com.spire.presentation.packages.sprlqe;
import com.spire.presentation.packages.sprmee;
import com.spire.presentation.packages.sprmma;
import com.spire.presentation.packages.sprmra;
import com.spire.presentation.packages.sprok;
import com.spire.presentation.packages.sprooc;
import com.spire.presentation.packages.sprope;
import com.spire.presentation.packages.sprpge;
import com.spire.presentation.packages.sprqce;
import com.spire.presentation.packages.sprrf;
import com.spire.presentation.packages.sprszd;
import com.spire.presentation.packages.sprtie;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.spruhe;
import com.spire.presentation.packages.sprume;
import com.spire.presentation.packages.sprvva;
import com.spire.presentation.packages.sprvzy;
import com.spire.presentation.packages.sprwb;
import com.spire.presentation.packages.sprwge;
import com.spire.presentation.packages.sprwmb;
import com.spire.presentation.packages.sprx;
import com.spire.presentation.packages.sprzfe;
import com.spire.presentation.packages.sprzra;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.UnknownHostException;
import com.spire.presentation.charts.entity.ChartTextArea;
import java.io.ByteArrayOutputStream;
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

public class sprrkc extends X509Certificate implements sprwb {
   private sprwge spr_u2018_;
   private sprcge spr_u2020_;
   private sprwb spr_u2026_ = new sprooc();
   private boolean spr_u203C_;
   private int spr_u201D_;
   private boolean[] spr_u2031_;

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
         return sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(abyte, abyte1);
      } catch (CertificateEncodingException certificateencodingexception) {
         return false;
      }
   }

   @Override
   public Principal getIssuerDN() {
      try {
         return new sprfjb(spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2020_.spr_u2022_/* $VF was: spr• */().spr_u2018_/* $VF was: spr‘ */()));
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public Set getCriticalExtensionOIDs() {
      if (this.getVersion() == 3) {
         HashSet hashset = new HashSet();
         sprszd sprszd;
         if ((sprszd = this.spr_u2020_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u25A1__u201D_/* $VF was: spr□” */()) != null) {
            Enumeration enumeration = sprszd.spr_u201C__u21C7_/* $VF was: spr“⇇ */();

            while (enumeration.hasMoreElements()) {
               sprtzd sprtzd = (sprtzd)enumeration.nextElement();
               if (sprszd.spr_u2530__u201D_/* $VF was: spr┰” */(sprtzd).spr_u2013__u21C7_/* $VF was: spr–⇇ */()) {
                  hashset.add(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
               }
            }

            return hashset;
         }
      }

      return null;
   }

   @Override
   public byte[] getSignature() {
      return this.spr_u2020_.spr_u2046_/* $VF was: spr⁆ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = System.getProperty(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u0012l\u001e,\bg\u000bc\tc\u000fm\t"));
      stringbuffer.append(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e#u3s#\u000e#\u000e#\u000e#\u000e#xf\\pGl@9\u000e")).append(this.getVersion()).append(s);
      stringbuffer.append(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\"[\"[\"[\"[Q\u001ep\u0012c\u0017L\u000eo\u0019g\t8["))
         .append(this.getSerialNumber())
         .append(s);
      stringbuffer.append(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e#\u000e#\u000e#\u000e#\u000e#\u000e#\u000eJ]p[f\\G`9\u000e"))
         .append(this.getIssuerDN())
         .append(s);
      stringbuffer.append(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\"[\"[\"[\"[\"[Q\u000fc\tv[F\u001av\u001e8[")).append(this.getNotBefore()).append(s);
      stringbuffer.append(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e#\u000e#\u000e#\u000e#\u000e#\u000eEGmOo\u000eGOwK9\u000e"))
         .append(this.getNotAfter())
         .append(s);
      stringbuffer.append(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\"[\"[\"[\"[\"[\"(w\u0019h\u001ea\u000fF58[")).append(this.getSubjectDN()).append(s);
      stringbuffer.append(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e#\u000e#\u000e#\u000e#\u000e#\u000eS[aBjM#efW9\u000e")).append(this.getPublicKey()).append(s);
      stringbuffer.append(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\"(k\u001cl\u001av\u000ep\u001e\":n\u001cm\tk\u000fj\u00168["))
         .append(this.getSigAlgName())
         .append(s);
      byte[] abyte = this.getSignature();
      stringbuffer.append(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e#\u000e#\u000e#\u000e#\u000e#\u000e#}jImOw[qK9\u000e"))
         .append(new String(sprmma.spr_u233B__u201D_/* $VF was: spr⌻” */(abyte, 0, 20)))
         .append(s);
      byte b0 = 20;

      for (byte b1 = b0; b1 < abyte.length; b1 = b0) {
         if (b0 < abyte.length - 20) {
            stringbuffer.append(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\"[\"[\"[\"[\"[\"[\"[\"[\"[\"[\"["))
               .append(new String(sprmma.spr_u233B__u201D_/* $VF was: spr⌻” */(abyte, b0, 20)))
               .append(s);
         } else {
            stringbuffer.append(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e#\u000e#\u000e#\u000e#\u000e#\u000e#\u000e#\u000e#\u000e#\u000e#\u000e#\u000e"))
               .append(new String(sprmma.spr_u233B__u201D_/* $VF was: spr⌻” */(abyte, b0, abyte.length - b0)))
               .append(s);
         }

         b0 += 20;
      }

      sprszd sprszd;
      if ((sprszd = this.spr_u2020_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u25A1__u201D_/* $VF was: spr□” */()) != null) {
         Enumeration enumeration;
         if ((enumeration = sprszd.spr_u201C__u21C7_/* $VF was: spr“⇇ */()).hasMoreElements()) {
            stringbuffer.append(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"[\"[\"[\">z\u000fg\u0015q\u0012m\u0015qA\"q"));
         }

         while (enumeration.hasMoreElements()) {
            sprtzd sprtzd = (sprtzd)enumeration.nextElement();
            sprtie sprtie;
            if ((sprtie = sprszd.spr_u2530__u201D_/* $VF was: spr┰” */(sprtzd)).spr_u2512__u21AE_/* $VF was: spr┒↮ */() != null) {
               byte[] abyte1 = sprtie.spr_u2512__u21AE_/* $VF was: spr┒↮ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
               sprgle sprgle = new sprgle(abyte1);
               stringbuffer.append(
                     sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u000e#\u000e#\u000e#\u000e#\u000e#\u000e#\u000e#\u000e#\u000e#\u000e#\u000e#MqGwG`Oo\u0006")
                  )
                  .append(sprtie.spr_u2013__u21C7_/* $VF was: spr–⇇ */())
                  .append(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("+["));

               try {
                  if (sprtzd.equals(sprtie.spr_u2013_)) {
                     stringbuffer.append(sprwge.spr_u2531__u201C_/* $VF was: spr┱“ */(sprgle.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */())).append(s);
                  } else if (sprtzd.equals(sprtie.spr_u222E_)) {
                     stringbuffer.append(sprzfe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprgle.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */())).append(s);
                  } else if (sprtzd.equals(sprrf.spr_u2122_)) {
                     stringbuffer.append(new sprpge((sprmra)sprgle.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */())).append(s);
                  } else if (sprtzd.equals(sprrf.spr_u2026_)) {
                     stringbuffer.append(new sprhge((sprcae)sprgle.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */())).append(s);
                  } else if (sprtzd.equals(sprrf.spr_u00AE_)) {
                     stringbuffer.append(new sprdbe((sprcae)sprgle.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */())).append(s);
                  } else {
                     stringbuffer.append(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                     stringbuffer.append(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000euOo[f\u000e>\u000e"))
                        .append(sprcje.spr_u251D__u21C7_/* $VF was: spr┝⇇ */(sprgle.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()))
                        .append(s);
                  }
               } catch (Exception exception) {
                  stringbuffer.append(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                  stringbuffer.append(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("[t\u001an\u000eg[?["))
                     .append(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004)\u0004)\u0004"))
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
   public Collection getSubjectAlternativeNames() throws CertificateParsingException {
      return spr_u2030__u201C_/* $VF was: spr‰“ */(this.spr_u2521__u2030_/* $VF was: spr┡‰ */(sprtie.spr_u2122_.spr_u2539__u2018_/* $VF was: spr┹‘ */()));
   }

   @Override
   public Date getNotBefore() {
      return this.spr_u2020_.spr_u215C__u21A0_/* $VF was: spr⅜↠ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
   }

   @Override
   public void checkValidity(Date date) throws CertificateExpiredException, CertificateNotYetValidException {
      if (date.getTime() > this.getNotAfter().getTime()) {
         throw new CertificateExpiredException(
            new StringBuilder()
               .insert(0, ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018g\tv\u0012d\u0012a\u001av\u001e\"\u001ez\u000bk\tg\u001f\"\u0014l["))
               .append(this.spr_u2020_.spr_u3180__u21A0_/* $VF was: sprㆀ↠ */().spr_u215E__u21A0_/* $VF was: spr⅞↠ */())
               .toString()
         );
      }

      if (date.getTime() < this.getNotBefore().getTime()) {
         throw new CertificateNotYetValidException(
            new StringBuilder()
               .insert(0, sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Mf\\wGeG`OwK#@lZ#XbBjJ#ZjBo\u000e"))
               .append(this.spr_u2020_.spr_u215C__u21A0_/* $VF was: spr⅜↠ */().spr_u215E__u21A0_/* $VF was: spr⅞↠ */())
               .toString()
         );
      }
   }

   @Override
   public byte[] getTBSCertificate() throws CertificateEncodingException {
      try {
         return this.spr_u2020_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new CertificateEncodingException(ioexception.toString());
      }
   }

   @Override
   public boolean[] getKeyUsage() {
      return this.spr_u2031_;
   }

   @Override
   public void checkValidity() throws CertificateExpiredException, CertificateNotYetValidException {
      this.checkValidity(new Date());
   }

   @Override
   public final void verify(PublicKey publickey) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
      String s = sprhnc.spr_u2529__u2042_/* $VF was: spr┩⁂ */(this.spr_u2020_.spr_u2518__u203B_/* $VF was: spr┘※ */());

      Signature signature;
      sprrkc sprrkc;
      label14: {
         try {
            signature = Signature.getInstance(s, "BC");
         } catch (Exception exception) {
            signature = Signature.getInstance(s);
            sprrkc = this;
            break label14;
         }

         sprrkc = this;
      }

      sprrkc.spr_u257E__u2030_/* $VF was: spr╾‰ */(publickey, signature);
   }

   @Override
   public spra spr_u2523_/* $VF was: spr┣ */(sprtzd sprtzd) {
      return this.spr_u2026_.spr_u2523_/* $VF was: spr┣ */(sprtzd);
   }

   @Override
   public Enumeration spr_u2109_/* $VF was: spr℉ */() {
      return this.spr_u2026_.spr_u2109_/* $VF was: spr℉ */();
   }

   @Override
   public int getVersion() {
      return this.spr_u2020_.spr_u2546__u21AE_/* $VF was: spr╆↮ */();
   }

   @Override
   public Set getNonCriticalExtensionOIDs() {
      if (this.getVersion() == 3) {
         HashSet hashset = new HashSet();
         sprszd sprszd;
         if ((sprszd = this.spr_u2020_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u25A1__u201D_/* $VF was: spr□” */()) != null) {
            Enumeration enumeration = sprszd.spr_u201C__u21C7_/* $VF was: spr“⇇ */();

            while (enumeration.hasMoreElements()) {
               sprtzd sprtzd = (sprtzd)enumeration.nextElement();
               if (!sprszd.spr_u2530__u201D_/* $VF was: spr┰” */(sprtzd).spr_u2013__u21C7_/* $VF was: spr–⇇ */()) {
                  hashset.add(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
               }
            }

            return hashset;
         }
      }

      return null;
   }

   @Override
   public synchronized int hashCode() {
      boolean recoveredValue0 = this.spr_u203C_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         int recoveredValue1 = this.spr_u201D_;
         return (int)(recoveredValue1);
      } else {
         int recoveredValue2 = this.spr_u257C__u2030_();
         this.spr_u201D_ = recoveredValue2;
         this.spr_u203C_ = ((1 & 1) != 0);
         int recoveredValue3 = this.spr_u201D_;
         return (int)(recoveredValue3);
      }
   }

   @Override
   public final void verify(PublicKey publickey, String s) throws CertificateException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
      Signature signature = Signature.getInstance(sprhnc.spr_u2529__u2042_/* $VF was: spr┩⁂ */(this.spr_u2020_.spr_u2518__u203B_/* $VF was: spr┘※ */()), s);
      this.spr_u257E__u2030_/* $VF was: spr╾‰ */(publickey, signature);
   }

   @Override
   public X500Principal getSubjectX500Principal() {
      try {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         new sprope(bytearrayoutputstream).spr_u2158__u21C6_/* $VF was: spr⅘⇆ */(this.spr_u2020_.spr_u2019__u203B_/* $VF was: spr’※ */());
         return new X500Principal(bytearrayoutputstream.toByteArray());
      } catch (IOException ioexception) {
         throw new IllegalStateException(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\u001al\\v[g\u0015a\u0014f\u001e\"\u0012q\bw\u001ep[F5"));
      }
   }

   @Override
   public boolean[] getIssuerUniqueID() {
      sprmra sprmra;
      if ((sprmra = this.spr_u2020_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u253D__u21AE_/* $VF was: spr┽↮ */()) != null) {
         byte[] abyte;
         boolean[] aboolean1 = new boolean[(abyte = sprmra.spr_u00A7__u00AC_/* $VF was: spr§¬ */()).length * 8 - sprmra.spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */()];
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
   public Collection getIssuerAlternativeNames() throws CertificateParsingException {
      return spr_u2030__u201C_/* $VF was: spr‰“ */(this.spr_u2521__u2030_/* $VF was: spr┡‰ */(sprtie.spr_u2042_.spr_u2539__u2018_/* $VF was: spr┹‘ */()));
   }

   @Override
   public byte[] getEncoded() throws CertificateEncodingException {
      try {
         return this.spr_u2020_.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new CertificateEncodingException(ioexception.toString());
      }
   }

   @Override
   public Principal getSubjectDN() {
      return new sprfjb(spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2020_.spr_u2019__u203B_/* $VF was: spr’※ */().spr_u201C_/* $VF was: spr“ */()));
   }

   @Override
   public int getBasicConstraints() {
      if (this.spr_u2018_ != null) {
         if (this.spr_u2018_.spr_u2578__u21C7_/* $VF was: spr╸⇇ */()) {
            return this.spr_u2018_.spr_u2524__u21C6_/* $VF was: spr┤⇆ */() == null ? Integer.MAX_VALUE : this.spr_u2018_.spr_u2524__u21C6_/* $VF was: spr┤⇆ */().intValue();
         } else {
            return -1;
         }
      } else {
         return -1;
      }
   }

   @Override
   public String getSigAlgName() {
      Provider provider;
      String s;
      if ((provider = Security.getProvider("BC")) != null
         && (s = provider.getProperty(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u0017eUC\u0017k\u001aqUQ\u0012e\u0015c\u000fw\tgU") + this.getSigAlgOID()))
            != null) {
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
                        .insert(0, sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("BBd\u0000BBjOp\u0000PGd@bZv\\f\u0000"))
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
   public BigInteger getSerialNumber() {
      return this.spr_u2020_.spr_u00AC_/* $VF was: spr¬ */().spr_u2540_/* $VF was: spr╀ */();
   }

   @Override
   public PublicKey getPublicKey() {
      try {
         return sprbrb.spr_u322E__u20DE__u2046_/* $VF was: spr㈮⃞⁆ */(this.spr_u2020_.spr_u2503__u203B_/* $VF was: spr┃※ */());
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public byte[] getExtensionValue(String s) {
      sprszd sprszd;
      sprtie sprtie;
      if ((sprszd = this.spr_u2020_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u25A1__u201D_/* $VF was: spr□” */()) != null
         && (sprtie = sprszd.spr_u2530__u201D_/* $VF was: spr┰” */(new sprtzd(s))) != null) {
         try {
            return sprtie.spr_u2512__u21AE_/* $VF was: spr┒↮ */().spr_u2018_/* $VF was: spr‘ */();
         } catch (Exception exception) {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(0, ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\tp\u0014p[r\u001ap\bk\u0015e["))
                  .append(exception.toString())
                  .toString()
            );
         }
      } else {
         return null;
      }
   }

   @Override
   public byte[] getSigAlgParams() {
      if (this.spr_u2020_.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u25D1_/* $VF was: spr◑ */() != null) {
         try {
            return this.spr_u2020_.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u25D1_/* $VF was: spr◑ */().spr_u201C_/* $VF was: spr“ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
         } catch (IOException ioexception) {
            return null;
         }
      } else {
         return null;
      }
   }

   @Override
   public boolean[] getSubjectUniqueID() {
      sprmra sprmra;
      if ((sprmra = this.spr_u2020_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u2120__u21AE_/* $VF was: spr℠↮ */()) != null) {
         byte[] abyte;
         boolean[] aboolean1 = new boolean[(abyte = sprmra.spr_u00A7__u00AC_/* $VF was: spr§¬ */()).length * 8 - sprmra.spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */()];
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
   public void spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd sprtzd, spra spra) {
      this.spr_u2026_.spr_u2582__uFEFF__u2014_/* $VF was: spr▂﻿— */(sprtzd, spra);
   }

   @Override
   public Date getNotAfter() {
      return this.spr_u2020_.spr_u3180__u21A0_/* $VF was: sprㆀ↠ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
   }

   @Override
   public List getExtendedKeyUsage() throws CertificateParsingException {
      byte[] abyte;
      if ((abyte = this.spr_u2521__u2030_/* $VF was: spr┡‰ */("2.5.29.37")) != null) {
         try {
            sprbne sprbne = (sprbne)new sprgle(abyte).spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
            ArrayList arraylist = new ArrayList();

            int i;
            for (int j = i = 0; j != sprbne.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
               spra spra = sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i);
               i++;
               arraylist.add(((sprtzd)spra).spr_u2539__u2018_/* $VF was: spr┹‘ */());
            }

            return Collections.unmodifiableList(arraylist);
         } catch (Exception exception) {
            throw new CertificateParsingException(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Kq\\l\\#^qA`Kp]j@d\u000efVwKmJfJ#EfW#[pOdK#K{Zf@pGl@"));
         }
      } else {
         return null;
      }
   }

   @Override
   public boolean hasUnsupportedCriticalExtension() {
      sprszd sprszd;
      if (this.getVersion() == 3 && (sprszd = this.spr_u2020_.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u25A1__u201D_/* $VF was: spr□” */()) != null) {
         Enumeration enumeration = sprszd.spr_u201C__u21C7_/* $VF was: spr“⇇ */();

         label57:
         while (true) {
            for (Enumeration enumeration1 = enumeration; enumeration1.hasMoreElements(); enumeration1 = enumeration) {
               sprtzd sprtzd;
               String s;
               if ((s = (sprtzd = (sprtzd)enumeration.nextElement()).spr_u2539__u2018_/* $VF was: spr┹‘ */()).equals(sprwmb.spr_u2046_)
                  || s.equals(sprwmb.spr_u201C_)
                  || s.equals(sprwmb.spr_u2026_)
                  || s.equals(sprwmb.spr_u00AE_)
                  || s.equals(sprwmb.spr_u00B6_)
                  || s.equals(sprwmb.spr_u2022_)
                  || s.equals(sprwmb.spr_u2020_)
                  || s.equals(sprwmb.spr_uFE3B_)
                  || s.equals(sprwmb.spr_u201D_)
                  || s.equals(sprwmb.spr_u2122_)) {
                  continue label57;
               }

               if (!s.equals(sprwmb.spr_u203B_)) {
                  if (sprszd.spr_u2530__u201D_/* $VF was: spr┰” */(sprtzd).spr_u2013__u21C7_/* $VF was: spr–⇇ */()) {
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
   public X500Principal getIssuerX500Principal() {
      try {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         new sprope(bytearrayoutputstream).spr_u2158__u21C6_/* $VF was: spr⅘⇆ */(this.spr_u2020_.spr_u2022_/* $VF was: spr• */());
         return new X500Principal(bytearrayoutputstream.toByteArray());
      } catch (IOException ioexception) {
         throw new IllegalStateException(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\u001al\\v[g\u0015a\u0014f\u001e\"\u0012q\bw\u001ep[F5"));
      }
   }

   @Override
   public String getSigAlgOID() {
      return this.spr_u2020_.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }

   public sprrkc(sprcge sprcge) throws CertificateParsingException {
      this.spr_u2020_ = sprcge;

      try {
         byte[] abyte;
         if ((abyte = this.spr_u2521__u2030_/* $VF was: spr┡‰ */("2.5.29.19")) != null) {
            this.spr_u2018_ = sprwge.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte));
         }
      } catch (Exception exception1) {
         throw new CertificateParsingException(
            new StringBuilder()
               .insert(0, sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("Mb@mAw\u000e`Am]w\\vMw\u000eAOpG`ml@pZqOj@w]9\u000e"))
               .append(exception1)
               .toString()
         );
      }

      try {
         byte[] abyte1;
         if ((abyte1 = this.spr_u2521__u2030_/* $VF was: spr┡‰ */("2.5.29.15")) != null) {
            sprmra sprmra;
            byte[] abyte2;
            int i = (abyte2 = (sprmra = com.spire.presentation.packages.sprmra.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte1))).spr_u00A7__u00AC_/* $VF was: spr§¬ */()).length * 8
               - sprmra.spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */();
            boolean[] aboolean = new boolean[i < 9 ? 9 : i];
            boolean flag = true;
            this.spr_u2031_ = aboolean;

            int j;
            for (int k = j = 0; k != i; k = ++j) {
               this.spr_u2031_[j] = (abyte2[j / 8] & 128 >>> j % 8) != 0;
            }
         } else {
            this.spr_u2031_ = null;
         }
      } catch (Exception exception) {
         throw new CertificateParsingException(
            new StringBuilder()
               .insert(0, ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018c\u0015l\u0014v[a\u0014l\bv\tw\u0018v[I\u001e{.q\u001ae\u001e8["))
               .append(exception)
               .toString()
         );
      }
   }

   private byte[] spr_u2521__u2030_(String arg0) {
      sprszd var2;
      sprtie var3;
      return (var2 = this.spr_u2020_.spr_u232D__u21AE_().spr_u25A1__u201D_()) != null && (var3 = var2.spr_u2530__u201D_(new sprtzd(arg0))) != null ? var3.spr_u2512__u21AE_().spr_u222D__u21C6_() : null;
   }

   private static /* synthetic */ Collection spr_u2030__u201C_(byte[] arg0) throws CertificateParsingException {
        if (arg0 == null) {
            return null;
        }
        try {
            Enumeration enumeration;
            ArrayList arrayList = new ArrayList();
            Enumeration enumeration2 = enumeration = sprbne.spr_u2531__u201C_((Object)arg0).spr_u2532__u222B_();
            block11: while (enumeration2.hasMoreElements()) {
                ArrayList arrayList2;
                sprmee sprmee2 = sprmee.spr_u2531__u201C_(enumeration.nextElement());
                ArrayList<Object> arrayList3 = new ArrayList<Object>();
                sprmee sprmee3 = sprmee2;
                arrayList3.add(spriwa.spr_u2449__u201D_((int)sprmee3.spr_u2502__uFEFF__u2014_()));
                switch (sprmee3.spr_u2502__uFEFF__u2014_()) {
                    case 0: 
                    case 3: 
                    case 5: {
                        arrayList3.add(sprmee2.spr_u2018_());
                        arrayList2 = arrayList;
                        break;
                    }
                    case 4: {
                        arrayList3.add(spruhe.spr_u257E__u21C7_((sprok)sprqce.spr_u224C_, (Object)sprmee2.spr_u232D__uFEFF__u2014_()).toString());
                        arrayList2 = arrayList;
                        break;
                    }
                    case 1: 
                    case 2: 
                    case 6: {
                        arrayList3.add(((sprx)sprmee2.spr_u232D__uFEFF__u2014_()).spr_u2327_());
                        arrayList2 = arrayList;
                        break;
                    }
                    case 8: {
                        arrayList3.add(sprtzd.spr_u2531__u201C_((Object)sprmee2.spr_u232D__uFEFF__u2014_()).spr_u2539__u2018_());
                        arrayList2 = arrayList;
                        break;
                    }
                    case 7: {
                        String string;
                        byte[] byArray = sprlqe.spr_u2531__u201C_((Object)sprmee2.spr_u232D__uFEFF__u2014_()).spr_u222D__u21C6_();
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
                        throw new IOException(new StringBuilder().insert(0, sprvzy.spr_u2156__u201C_((String)"AOg\u000ewOd\u000em[nLf\\9\u000e")).append(sprmee2.spr_u2502__uFEFF__u2014_()).toString());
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
      com.spire.presentation.packages.sprcge recoveredValue0 = ((com.spire.presentation.packages.sprrkc)(this)).spr_u2020_;
      com.spire.presentation.packages.sprije recoveredValue1 = ((com.spire.presentation.packages.sprcge)(recoveredValue0)).spr_u2518__u203B_();
      com.spire.presentation.packages.sprcge recoveredValue2 = ((com.spire.presentation.packages.sprrkc)(this)).spr_u2020_;
      com.spire.presentation.packages.sprbee recoveredValue3 = ((com.spire.presentation.packages.sprcge)(recoveredValue2)).spr_u232D__u21AE_();
      com.spire.presentation.packages.sprije recoveredValue4 = ((com.spire.presentation.packages.sprbee)(recoveredValue3)).spr_u2046_();
      boolean recoveredValue5 = this.spr_u2536__u2030_((com.spire.presentation.packages.sprije)(recoveredValue1), (com.spire.presentation.packages.sprije)(recoveredValue4));
      if (!((recoveredValue5 ? 1 : 0) != 0)) {
         java.security.cert.CertificateException recoveredValue9 = new java.security.cert.CertificateException((java.lang.String)((com.spire.presentation.packages.sprvzy.spr_u2156__u201C_((java.lang.String)(("pGd@bZv\\f\u000ebBdAqGwFn\u000ej@#zA}#Mf\\w\u000emAw\u000epOnK#Op\u000el[wKq\u000e`KqZ"))))));
         throw recoveredValue9;
      }
      com.spire.presentation.packages.sprcge recoveredValue10 = ((com.spire.presentation.packages.sprrkc)(this)).spr_u2020_;
      com.spire.presentation.packages.sprije recoveredValue11 = ((com.spire.presentation.packages.sprcge)(recoveredValue10)).spr_u2518__u203B_();
      com.spire.presentation.packages.spra recoveredValue12 = ((com.spire.presentation.packages.sprije)(recoveredValue11)).spr_u25D1_();
      com.spire.presentation.packages.spra recoveredValue13 = recoveredValue12;
      com.spire.presentation.packages.sprhnc.spr_u203B__u2031_((java.security.Signature)(arg1), (com.spire.presentation.packages.spra)(recoveredValue13));
      ((java.security.Signature)(arg1)).initVerify((java.security.PublicKey)(arg0));
      byte[] recoveredValue14 = ((com.spire.presentation.packages.sprrkc)(this)).getTBSCertificate();
      ((java.security.Signature)(arg1)).update((byte[])(recoveredValue14));
      byte[] recoveredValue15 = ((com.spire.presentation.packages.sprrkc)(this)).getSignature();
      boolean recoveredValue16 = ((java.security.Signature)(arg1)).verify((byte[])(recoveredValue15));
      if (!((recoveredValue16 ? 1 : 0) != 0)) {
         java.security.SignatureException recoveredValue20 = new java.security.SignatureException((java.lang.String)((com.spire.presentation.charts.entity.ChartTextArea.spr_u2156__u201C_((java.lang.String)(("\u0018g\tv\u0012d\u0012a\u001av\u001e\"\u001fm\u001eq[l\u0014v[t\u001ep\u0012d\u0002\"\fk\u000fj[q\u000er\u000bn\u0012g\u001f\"\u0010g\u0002"))))));
         throw recoveredValue20;
      }
      return;
   }

   private boolean spr_u2536__u2030_(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.sprije arg1) {
      com.spire.presentation.packages.sprtzd recoveredValue0 = ((com.spire.presentation.packages.sprije)(arg0)).spr_u250F_();
      com.spire.presentation.packages.sprtzd recoveredValue1 = ((com.spire.presentation.packages.sprije)(arg1)).spr_u250F_();
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprtzd)(recoveredValue0)).equals((java.lang.Object)(recoveredValue1));
      if ((recoveredValue2 ? 1 : 0) != 0) {
         com.spire.presentation.packages.spra recoveredValue3 = ((com.spire.presentation.packages.sprije)(arg0)).spr_u25D1_();
         if (recoveredValue3 != null) {
            com.spire.presentation.packages.spra recoveredValue4 = ((com.spire.presentation.packages.sprije)(arg1)).spr_u25D1_();
            if (recoveredValue4 != null) {
               com.spire.presentation.packages.spra recoveredValue5 = ((com.spire.presentation.packages.sprije)(arg0)).spr_u25D1_();
               com.spire.presentation.packages.spra recoveredValue6 = ((com.spire.presentation.packages.sprije)(arg1)).spr_u25D1_();
               boolean recoveredValue7 = ((java.lang.Object)(recoveredValue5)).equals((java.lang.Object)(recoveredValue6));
               return recoveredValue7;
            } else {
               com.spire.presentation.packages.spra recoveredValue8 = ((com.spire.presentation.packages.sprije)(arg0)).spr_u25D1_();
               if (recoveredValue8 == null) {
                  return ((1 & 1) != 0);
               } else {
                  com.spire.presentation.packages.spra recoveredValue9 = ((com.spire.presentation.packages.sprije)(arg0)).spr_u25D1_();
                  com.spire.presentation.packages.sprume recoveredValue10 = com.spire.presentation.packages.sprume.spr_u201D_;
                  boolean recoveredValue11 = ((java.lang.Object)(recoveredValue9)).equals((java.lang.Object)(recoveredValue10));
                  if ((recoveredValue11 ? 1 : 0) != 0) {
                     return ((1 & 1) != 0);
                  } else {
                     return ((0 & 1) != 0);
                  }
               }
            }
         } else {
            com.spire.presentation.packages.spra recoveredValue12 = ((com.spire.presentation.packages.sprije)(arg1)).spr_u25D1_();
            if (recoveredValue12 == null) {
               return ((1 & 1) != 0);
            } else {
               com.spire.presentation.packages.spra recoveredValue13 = ((com.spire.presentation.packages.sprije)(arg1)).spr_u25D1_();
               com.spire.presentation.packages.sprume recoveredValue14 = com.spire.presentation.packages.sprume.spr_u201D_;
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
         byte[] recoveredValue1 = ((com.spire.presentation.packages.sprrkc)(this)).getEncoded();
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
