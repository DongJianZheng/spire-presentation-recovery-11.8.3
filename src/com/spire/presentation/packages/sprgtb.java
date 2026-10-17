package com.spire.presentation.packages;


import com.spire.presentation.packages.spraee;
import com.spire.presentation.packages.sprcge;
import com.spire.presentation.packages.sprcje;
import com.spire.presentation.packages.sprefe;
import com.spire.presentation.packages.sprege;
import com.spire.presentation.packages.sprfjb;
import com.spire.presentation.packages.sprfkb;
import com.spire.presentation.packages.sprgle;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.sprmma;
import com.spire.presentation.packages.sprnge;
import com.spire.presentation.packages.sprnpb;
import com.spire.presentation.packages.sproje;
import com.spire.presentation.packages.sprooe;
import com.spire.presentation.packages.sprszd;
import com.spire.presentation.packages.sprtie;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.spruhe;
import com.spire.presentation.packages.spruqb;
import com.spire.presentation.packages.sprvhb;
import com.spire.presentation.packages.sprwmb;
import com.spire.presentation.packages.sprxue;
import com.spire.presentation.packages.spryee;
import java.util.HashSet;
import com.spire.presentation.ShapeAlignmentEnum;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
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

public class sprgtb extends X509CRL {
   private String spr_u2018_;
   private byte[] spr_u2020_;
   private boolean spr_u2026_;
   private boolean spr_u203C_ = false;
   private int spr_u201D_;
   private sproje spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 3 << 3 ^ 5;
      int k1 = (2 ^ 5) << 4 ^ 5 << 1;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 3;

      while (i1 >= 0) {
         int j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   public static boolean spr_u2506__u2030_/* $VF was: spr┆‰ */(X509CRL x509crl) throws CRLException {
      try {
         byte[] abyte;
         return (abyte = x509crl.getExtensionValue(sprtie.spr_u2020_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) != null
            && sprnge.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()).spr_u258A__u21AE_/* $VF was: spr▊↮ */();
      } catch (Exception exception) {
         throw new sprfkb(ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("ssUnF\u007f_dX+DnWo_eQ+\u007fxE~_eQO_xBy_iC\u007f_dX[YbX\u007f"), exception);
      }
   }

   @Override
   public Principal getIssuerDN() {
      return new sprfjb(spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2022_/* $VF was: spr• */().spr_u201C_/* $VF was: spr“ */()));
   }

   @Override
   public int getVersion() {
      return this.spr_u2031_.spr_u2546__u21AE_/* $VF was: spr╆↮ */();
   }

   @Override
   public String getSigAlgName() {
      return this.spr_u2018_;
   }

   @Override
   public void verify(PublicKey publickey) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
      this.verify(publickey, "BC");
   }

   @Override
   public Set getCriticalExtensionOIDs() {
      return this.spr_u253D__u201C_/* $VF was: spr┽“ */(true);
   }

   @Override
   public Date getThisUpdate() {
      return this.spr_u2031_.spr_u21C6__u21A0_/* $VF was: spr⇆↠ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
   }

   @Override
   public Date getNextUpdate() {
      return this.spr_u2031_.spr_u250B__u21A0_/* $VF was: spr┋↠ */() != null ? this.spr_u2031_.spr_u250B__u21A0_/* $VF was: spr┋↠ */().spr_u2557__u2031_/* $VF was: spr╗‱ */() : null;
   }

   @Override
   public boolean hasUnsupportedCriticalExtension() {
      Set set;
      if ((set = this.getCriticalExtensionOIDs()) == null) {
         return false;
      }

      set.remove(sprwmb.spr_u2022_);
      set.remove(sprwmb.spr_u2020_);
      return !set.isEmpty();
   }

   @Override
   public byte[] getEncoded() throws CRLException {
      try {
         return this.spr_u2031_.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new CRLException(ioexception.toString());
      }
   }

   @Override
   public byte[] getTBSCertList() throws CRLException {
      try {
         return this.spr_u2031_.spr_u257E__u21AE_/* $VF was: spr╾↮ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new CRLException(ioexception.toString());
      }
   }

   @Override
   public byte[] getSignature() {
      return this.spr_u2031_.spr_u2046_/* $VF was: spr⁆ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }

   @Override
   public X509CRLEntry getRevokedCertificate(BigInteger biginteger) {
      Enumeration enumeration = this.spr_u2031_.spr_u2524__u21AE_/* $VF was: spr┤↮ */();
      spruhe spruhe = null;

      while (enumeration.hasMoreElements()) {
         sprege sprege = (sprege)enumeration.nextElement();
         if (biginteger.equals(sprege.spr_u2157__u21A0_/* $VF was: spr⅗↠ */().spr_u2540_/* $VF was: spr╀ */())) {
            return new spruqb(sprege, this.spr_u2026_, spruhe);
         }

         sprtie sprtie;
         if (this.spr_u2026_ && sprege.spr_u2536__u201D_/* $VF was: spr┶” */() && (sprtie = sprege.spr_u25A1__u201D_/* $VF was: spr□” */().spr_u2530__u201D_/* $VF was: spr┰” */(com.spire.presentation.packages.sprtie.spr_u203B_)) != null) {
            spruhe = spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(
               spryee.spr_u2531__u201C_/* $VF was: spr┱“ */(sprtie.spr_u251E__u21AE_/* $VF was: spr┞↮ */()).spr_u2542__u2019_/* $VF was: spr╂’ */()[0].spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()
            );
         }
      }

      return null;
   }

   @Override
   public String getSigAlgOID() {
      return this.spr_u2031_.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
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
   public int hashCode() {
      if (!this.spr_u203C_) {
         this.spr_u203C_ = true;
         this.spr_u201D_ = super.hashCode();
      }

      return this.spr_u201D_;
   }

   @Override
   public Set getNonCriticalExtensionOIDs() {
      return this.spr_u253D__u201C_/* $VF was: spr┽“ */(false);
   }

   @Override
   public void verify(PublicKey publickey, String s) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
      if (!this.spr_u2031_.spr_u2518__u203B_/* $VF was: spr┘※ */().equals(this.spr_u2031_.spr_u257E__u21AE_/* $VF was: spr╾↮ */().spr_u2046_/* $VF was: spr⁆ */())) {
         throw new CRLException(
            sprvhb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "v\u000bB\fD\u0016P\u0010@BD\u000eB\rW\u000bQ\nHBJ\f\u0005!@\u0010Q\u000bC\u000bF\u0003Q\u0007i\u000bV\u0016\u0005\u0006J\u0007VBK\rQBH\u0003Q\u0001MBq v!@\u0010Q.L\u0011QL"
            )
         );
      }

      Signature signature;
      (s != null ? (signature = Signature.getInstance(this.getSigAlgName(), s)) : (signature = Signature.getInstance(this.getSigAlgName())))
         .initVerify(publickey);
      signature.update(this.getTBSCertList());
      if (!signature.verify(this.getSignature())) {
         throw new SignatureException(ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("HdG\u0016oYnE+XdB+@nDbPr\u0016|_\u007f^+E~F{ZbSo\u0016{CiZbU+]nO%"));
      }
   }

   @Override
   public boolean isRevoked(Certificate certificate) {
      if (!certificate.getType().equals(sprvhb.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u000bW\u0015["))) {
         throw new RuntimeException(ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("n%\u0003;\u000f+uYz+CxSo\u0016|_\u007f^+XdX+n%\u0003;\u000f+unD\u007f"));
      }

      Enumeration enumeration = this.spr_u2031_.spr_u2524__u21AE_/* $VF was: spr┤↮ */();
      spruhe spruhexx = this.spr_u2031_.spr_u2022_/* $VF was: spr• */();
      if (enumeration != null) {
         BigInteger biginteger = ((X509Certificate)certificate).getSerialNumber();

         while (enumeration.hasMoreElements()) {
            sprege sprege = com.spire.presentation.packages.sprege.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration.nextElement());
            sprtie sprtie;
            if (this.spr_u2026_ && sprege.spr_u2536__u201D_/* $VF was: spr┶” */() && (sprtie = sprege.spr_u25A1__u201D_/* $VF was: spr□” */().spr_u2530__u201D_/* $VF was: spr┰” */(com.spire.presentation.packages.sprtie.spr_u203B_)) != null
               )
             {
               spruhexx = spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(
                  spryee.spr_u2531__u201C_/* $VF was: spr┱“ */(sprtie.spr_u251E__u21AE_/* $VF was: spr┞↮ */()).spr_u2542__u2019_/* $VF was: spr╂’ */()[0].spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()
               );
            }

            if (sprege.spr_u2157__u21A0_/* $VF was: spr⅗↠ */().spr_u2540_/* $VF was: spr╀ */().equals(biginteger)) {
               spruhe spruhexx__local234_23;
               spruhe spruhex;
               if (certificate instanceof X509Certificate) {
                  spruhexx__local234_23 = spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(((X509Certificate)certificate).getIssuerX500Principal().getEncoded());
                  spruhex = spruhexx__local234_23;
               } else {
                  try {
                     spruhexx__local234_23 = sprcge.spr_u2531__u201C_/* $VF was: spr┱“ */(certificate.getEncoded()).spr_u2022_/* $VF was: spr• */();
                  } catch (CertificateEncodingException certificateencodingexception) {
                     throw new RuntimeException(
                        sprvhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0003K\fJ\u0016\u0005\u0012W\rF\u0007V\u0011\u0005\u0001@\u0010Q\u000bC\u000bF\u0003Q\u0007")
                     );
                  }

                  spruhex = spruhexx__local234_23;
               }

               if (!spruhex.equals(spruhexx__local234_23)) {
                  return false;
               }

               return true;
            }
         }
      }

      return false;
   }

   @Override
   public byte[] getExtensionValue(String s) {
      sprszd sprszd;
      sprtie sprtie;
      if ((sprszd = this.spr_u2031_.spr_u257E__u21AE_/* $VF was: spr╾↮ */().spr_u25A1__u201D_/* $VF was: spr□” */()) != null
         && (sprtie = sprszd.spr_u2530__u201D_/* $VF was: spr┰” */(new sprtzd(s))) != null) {
         try {
            return sprtie.spr_u2512__u21AE_/* $VF was: spr┒↮ */().spr_u2018_/* $VF was: spr‘ */();
         } catch (Exception exception) {
            throw new IllegalStateException(
               new StringBuilder().insert(0, ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("SyDdD+FjDx_eQ+")).append(exception.toString()).toString()
            );
         }
      } else {
         return null;
      }
   }

   public sprgtb(sproje sproje) throws CRLException {
      this.spr_u2031_ = sproje;

      try {
         this.spr_u2018_ = sprnpb.spr_u2529__u2042_/* $VF was: spr┩⁂ */(sproje.spr_u2518__u203B_/* $VF was: spr┘※ */());
         sprgtb sprgtb;
         if (sproje.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u25D1_/* $VF was: spr◑ */() != null) {
            sprgtb = this;
            this.spr_u2020_ = sproje.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u25D1_/* $VF was: spr◑ */().spr_u201C_/* $VF was: spr“ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
         } else {
            sprgtb = this;
            this.spr_u2020_ = null;
         }

         sprgtb.spr_u2026_ = spr_u2506__u2030_/* $VF was: spr┆‰ */(this);
      } catch (Exception exception) {
         throw new CRLException(
            new StringBuilder()
               .insert(0, sprvhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("f0iBF\rK\u0016@\fQ\u0011\u0005\u000bK\u0014D\u000eL\u0006\u001fB"))
               .append(exception)
               .toString()
         );
      }
   }

   @Override
   public X500Principal getIssuerX500Principal() {
      try {
         return new X500Principal(this.spr_u2031_.spr_u2022_/* $VF was: spr• */().spr_u2018_/* $VF was: spr‘ */());
      } catch (IOException ioexception) {
         throw new IllegalStateException(ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("UjX,B+SeUdRn\u0016bExCnD+rE"));
      }
   }

   @Override
   public byte[] getSigAlgParams() {
      if (this.spr_u2020_ != null) {
         byte[] abyte1 = new byte[this.spr_u2020_.length];
         boolean flag = true;
         byte[] abyte = abyte1;
         System.arraycopy(this.spr_u2020_, 0, abyte, 0, abyte.length);
         return abyte;
      } else {
         return null;
      }
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof X509CRL)) {
         return false;
      } else if (object instanceof sprgtb) {
         sprgtb sprgtb = (sprgtb)object;
         return this.spr_u203C_ && sprgtb.spr_u203C_ && sprgtb.spr_u201D_ != this.spr_u201D_ ? false : this.spr_u2031_.equals(sprgtb.spr_u2031_);
      } else {
         return super.equals(object);
      }
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = System.getProperty(sprvhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u000bK\u0007\u000b\u0011@\u0012D\u0010D\u0016J\u0010"));
      stringbuffer.append(ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u0016+\u0016+\u0016+\u0016+\u0016+\u0016+\u0016]SyEbYe\f+"))
         .append(this.getVersion())
         .append(s);
      stringbuffer.append(sprvhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0005B\u0005B\u0005B\u0005B\u0005B\u0005Bl\u0011V\u0017@\u0010a,\u001fB"))
         .append(this.getIssuerDN())
         .append(s);
      stringbuffer.append(ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u0016+\u0016+\u0016+\u0016+\u0016_^bE+C{RjBn\f+"))
         .append(this.getThisUpdate())
         .append(s);
      stringbuffer.append(sprvhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0005B\u0005B\u0005B\u0005B\u0005,@\u001aQBP\u0012A\u0003Q\u0007\u001fB"))
         .append(this.getNextUpdate())
         .append(s);
      stringbuffer.append(ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u0016X_lXjB~Dn\u0016JZlYy_\u007f^f\f+")).append(this.getSigAlgName()).append(s);
      byte[] abyte = this.getSignature();
      stringbuffer.append(sprvhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0005B\u0005B\u0005B\u0005B\u0005B\u00051L\u0005K\u0003Q\u0017W\u0007\u001fB"))
         .append(new String(sprmma.spr_u233B__u201D_/* $VF was: spr⌻” */(abyte, 0, 20)))
         .append(s);
      byte b0 = 20;

      for (byte b1 = b0; b1 < abyte.length; b1 = b0) {
         if (b0 < abyte.length - 20) {
            stringbuffer.append(ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u0016+\u0016+\u0016+\u0016+\u0016+\u0016+\u0016+\u0016+\u0016+\u0016+\u0016+"))
               .append(new String(sprmma.spr_u233B__u201D_/* $VF was: spr⌻” */(abyte, b0, 20)))
               .append(s);
         } else {
            stringbuffer.append(sprvhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0005B\u0005B\u0005B\u0005B\u0005B\u0005B\u0005B\u0005B\u0005B\u0005B\u0005B"))
               .append(new String(sprmma.spr_u233B__u201D_/* $VF was: spr⌻” */(abyte, b0, abyte.length - b0)))
               .append(s);
         }

         b0 += 20;
      }

      sprszd sprszd;
      if ((sprszd = this.spr_u2031_.spr_u257E__u21AE_/* $VF was: spr╾↮ */().spr_u25A1__u201D_/* $VF was: spr□” */()) != null) {
         Enumeration enumeration;
         if ((enumeration = sprszd.spr_u201C__u21C7_/* $VF was: spr“⇇ */()).hasMoreElements()) {
            stringbuffer.append(ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u0016+\u0016+\u0016+\u0016+\u0016+ssBnXx_dXx\f+")).append(s);
         }

         while (enumeration.hasMoreElements()) {
            sprtzd sprtzd = (sprtzd)enumeration.nextElement();
            sprtie sprtie;
            if ((sprtie = sprszd.spr_u2530__u201D_/* $VF was: spr┰” */(sprtzd)).spr_u2512__u21AE_/* $VF was: spr┒↮ */() != null) {
               byte[] abyte1 = sprtie.spr_u2512__u21AE_/* $VF was: spr┒↮ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
               sprgle sprgle = new sprgle(abyte1);
               stringbuffer.append(
                     sprvhb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0005B\u0005B\u0005B\u0005B\u0005B\u0005B\u0005B\u0005B\u0005B\u0005B\u0005B\u0005\u0001W\u000bQ\u000bF\u0003IJ"
                     )
                  )
                  .append(sprtie.spr_u2013__u21C7_/* $VF was: spr–⇇ */())
                  .append(ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f+"));

               try {
                  if (sprtzd.equals(sprtie.spr_u2021_)) {
                     stringbuffer.append(new spraee(sprooe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprgle.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()).spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */()))
                        .append(s);
                  } else if (sprtzd.equals(sprtie.spr_u224B_)) {
                     stringbuffer.append(
                           new StringBuilder()
                              .insert(0, sprvhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0003V\u0007\u0005!w.\u001fB"))
                              .append(new spraee(sprooe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprgle.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()).spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */()))
                              .toString()
                        )
                        .append(s);
                  } else if (sprtzd.equals(sprtie.spr_u2020_)) {
                     stringbuffer.append(sprnge.spr_u2531__u201C_/* $VF was: spr┱“ */(sprgle.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */())).append(s);
                  } else if (sprtzd.equals(sprtie.spr_uFE34_)) {
                     stringbuffer.append(sprefe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprgle.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */())).append(s);
                  } else if (sprtzd.equals(sprtie.spr_u2046_)) {
                     stringbuffer.append(sprefe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprgle.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */())).append(s);
                  } else {
                     stringbuffer.append(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                     stringbuffer.append(ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("+@jZ~S+\u000b+"))
                        .append(sprcje.spr_u251D__u21C7_/* $VF was: spr┝⇇ */(sprgle.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()))
                        .append(s);
                  }
               } catch (Exception exception) {
                  stringbuffer.append(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                  stringbuffer.append(sprvhb.spr_u2156__u201C_/* $VF was: spr⅖“ */("BS\u0003I\u0017@B\u0018B"))
                     .append(ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u001c!\u001c!"))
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

   private /* synthetic */ Set spr_u253D__u201C_(boolean arg0) {
        sprszd sprszd2;
        if (this.getVersion() == 2 && (sprszd2 = this.spr_u2031_.spr_u257E__u21AE_().spr_u25A1__u201D_()) != null) {
            HashSet<String> hashSet = new HashSet<String>();
            Enumeration enumeration = sprszd2.spr_u201C__u21C7_();
            while (enumeration.hasMoreElements()) {
                sprtzd sprtzd2 = (sprtzd)enumeration.nextElement();
                sprtie sprtie2 = sprszd2.spr_u2530__u201D_(sprtzd2);
                if (arg0 != sprtie2.spr_u2013__u21C7_()) continue;
                hashSet.add(sprtzd2.spr_u2539__u2018_());
            }
            return hashSet;
        }
        return null;
    }

   private java.util.Set spr_u322F__u20E0__u2030_() {
      java.util.HashSet recoveredValue1 = new java.util.HashSet();
      java.util.HashSet recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sproje recoveredValue3 = ((com.spire.presentation.packages.sprgtb)(this)).spr_u2031_;
      java.util.Enumeration recoveredValue4 = ((com.spire.presentation.packages.sproje)(recoveredValue3)).spr_u2524__u21AE_();
      java.util.Enumeration recoveredValue5 = recoveredValue4;
      java.lang.Object recoveredValue6 = null;
      com.spire.presentation.packages.spruhe recoveredValue7 = (com.spire.presentation.packages.spruhe)((com.spire.presentation.packages.spruhe)(recoveredValue6));
      looprecoveredValue8: while (true) {
         boolean recoveredValue9 = ((java.util.Enumeration)(recoveredValue5)).hasMoreElements();
         if ((recoveredValue9 ? 1 : 0) == 0) {
            return (java.util.Set)(recoveredValue2);
         } else {
            java.lang.Object recoveredValue10 = ((java.util.Enumeration)(recoveredValue5)).nextElement();
            com.spire.presentation.packages.sprege recoveredValue11 = (com.spire.presentation.packages.sprege)(recoveredValue10);
            com.spire.presentation.packages.sprege recoveredValue12 = recoveredValue11;
            com.spire.presentation.packages.spruqb recoveredValue15 = new com.spire.presentation.packages.spruqb((com.spire.presentation.packages.sprege)(recoveredValue12), (boolean)((((com.spire.presentation.packages.sprgtb)(this)).spr_u2026_)), (com.spire.presentation.packages.spruhe)(recoveredValue7));
            com.spire.presentation.packages.spruqb recoveredValue16 = recoveredValue15;
            boolean recoveredValue17 = ((java.util.Set)(recoveredValue2)).add((java.lang.Object)(recoveredValue16));
            boolean recoveredValue18 = ((com.spire.presentation.packages.sprgtb)(this)).spr_u2026_;
            if ((recoveredValue18 ? 1 : 0) == 0) {
               com.spire.presentation.packages.spruhe recoveredValue19 = (com.spire.presentation.packages.spruhe)(recoveredValue7);
               recoveredValue7 = recoveredValue19;
               continue looprecoveredValue8;
            } else {
               boolean recoveredValue20 = ((com.spire.presentation.packages.sprege)(recoveredValue12)).spr_u2536__u201D_();
               if ((recoveredValue20 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.spruhe recoveredValue21 = (com.spire.presentation.packages.spruhe)(recoveredValue7);
                  recoveredValue7 = recoveredValue21;
                  continue looprecoveredValue8;
               } else {
                  com.spire.presentation.packages.sprszd recoveredValue22 = ((com.spire.presentation.packages.sprege)(recoveredValue12)).spr_u25A1__u201D_();
                  com.spire.presentation.packages.sprtzd recoveredValue23 = com.spire.presentation.packages.sprtie.spr_u203B_;
                  com.spire.presentation.packages.sprtie recoveredValue24 = ((com.spire.presentation.packages.sprszd)(recoveredValue22)).spr_u2530__u201D_((com.spire.presentation.packages.sprtzd)(recoveredValue23));
                  com.spire.presentation.packages.sprtie recoveredValue25 = recoveredValue24;
                  if (recoveredValue24 == null) {
                     com.spire.presentation.packages.spruhe recoveredValue26 = (com.spire.presentation.packages.spruhe)(recoveredValue7);
                     recoveredValue7 = recoveredValue26;
                     continue looprecoveredValue8;
                  } else {
                     com.spire.presentation.packages.spra recoveredValue27 = ((com.spire.presentation.packages.sprtie)(recoveredValue25)).spr_u251E__u21AE_();
                     com.spire.presentation.packages.spryee recoveredValue28 = com.spire.presentation.packages.spryee.spr_u2531__u201C_((java.lang.Object)(recoveredValue27));
                     com.spire.presentation.packages.sprmee[] recoveredValue29 = ((com.spire.presentation.packages.spryee)(recoveredValue28)).spr_u2542__u2019_();
                     com.spire.presentation.packages.sprmee recoveredValue30 = recoveredValue29[0];
                     com.spire.presentation.packages.spra recoveredValue31 = ((com.spire.presentation.packages.sprmee)(recoveredValue30)).spr_u232D__uFEFF__u2014_();
                     com.spire.presentation.packages.spruhe recoveredValue32 = com.spire.presentation.packages.spruhe.spr_u2531__u201C_((java.lang.Object)(recoveredValue31));
                     com.spire.presentation.packages.spruhe recoveredValue33 = recoveredValue32;
                     com.spire.presentation.packages.spruhe recoveredValue34 = (com.spire.presentation.packages.spruhe)(recoveredValue33);
                     recoveredValue7 = recoveredValue34;
                     continue looprecoveredValue8;
                  }
               }
            }
         }
      }
   }
}
