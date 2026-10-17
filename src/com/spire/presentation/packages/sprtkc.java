package com.spire.presentation.packages;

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
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

public class sprtkc extends X509CRL {
   private sproje spr_u2018_;
   private String spr_u2020_;
   private byte[] spr_u2026_;
   private boolean spr_u203C_;
   private int spr_u201D_;
   private boolean spr_u2031_ = false;

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = System.getProperty(sprrtea.spr_u2156__u201C_/* $VF was: spr⅖“ */("%D'Hg^,](_(Y&_"));
      stringbuffer.append(sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("VdVdVdVdVdVdVd !\u00047\u001f+\u0018~V")).append(this.getVersion()).append(s);
      stringbuffer.append(sprrtea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ri\ri\ri\ri\ri\ri\r\u0000^:X,_\rcs\r")).append(this.getIssuerDN()).append(s);
      stringbuffer.append(sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("VdVdVdVdVd\",\u001f7V1\u0006 \u00170\u0013~V")).append(this.getThisUpdate()).append(s);
      stringbuffer.append(sprrtea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ri\ri\ri\ri\ric,U=\r<]-L=Hs\r")).append(this.getNextUpdate()).append(s);
      stringbuffer.append(sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("Vd%-\u0011*\u00170\u00036\u0013d7(\u0011+\u0004-\u0002,\u001b~V"))
         .append(this.getSigAlgName())
         .append(s);
      byte[] abyte = this.getSignature();
      stringbuffer.append(sprrtea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ri\ri\ri\ri\ri\ri~ J'L=X;Hs\r"))
         .append(new String(sprmma.spr_u233B__u201D_/* $VF was: spr⌻” */(abyte, 0, 20)))
         .append(s);
      byte b0 = 20;

      for (byte b1 = b0; b1 < abyte.length; b1 = b0) {
         if (b0 < abyte.length - 20) {
            stringbuffer.append(sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("VdVdVdVdVdVdVdVdVdVdVdV"))
               .append(new String(sprmma.spr_u233B__u201D_/* $VF was: spr⌻” */(abyte, b0, 20)))
               .append(s);
         } else {
            stringbuffer.append(sprrtea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ri\ri\ri\ri\ri\ri\ri\ri\ri\ri\ri\r"))
               .append(new String(sprmma.spr_u233B__u201D_/* $VF was: spr⌻” */(abyte, b0, abyte.length - b0)))
               .append(s);
         }

         b0 += 20;
      }

      sprszd sprszd;
      if ((sprszd = this.spr_u2018_.spr_u257E__u21AE_/* $VF was: spr╾↮ */().spr_u25A1__u201D_/* $VF was: spr□” */()) != null) {
         Enumeration enumeration;
         if ((enumeration = sprszd.spr_u201C__u21C7_/* $VF was: spr“⇇ */()).hasMoreElements()) {
            stringbuffer.append(sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("VdVdVdVdVdV\u0001\u000e0\u0013*\u0005-\u0019*\u0005~V")).append(s);
         }

         while (enumeration.hasMoreElements()) {
            sprtzd sprtzd = (sprtzd)enumeration.nextElement();
            sprtie sprtie;
            if ((sprtie = sprszd.spr_u2530__u201D_/* $VF was: spr┰” */(sprtzd)).spr_u2512__u21AE_/* $VF was: spr┒↮ */() != null) {
               byte[] abyte1 = sprtie.spr_u2512__u21AE_/* $VF was: spr┒↮ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
               sprgle sprgle = new sprgle(abyte1);
               stringbuffer.append(sprrtea.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\ri\ri\ri\ri\ri\ri\ri\ri\ri\ri\riN;D=D*L%\u0005"))
                  .append(sprtie.spr_u2013__u21C7_/* $VF was: spr–⇇ */())
                  .append(sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("mV"));

               try {
                  if (sprtzd.equals(sprtie.spr_u2021_)) {
                     stringbuffer.append(new spraee(sprooe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprgle.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()).spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */()))
                        .append(s);
                  } else if (sprtzd.equals(sprtie.spr_u224B_)) {
                     stringbuffer.append(
                           new StringBuilder()
                              .insert(0, sprrtea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bL:Hin\u001bas\r"))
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
                     stringbuffer.append(sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("V2\u0017(\u0003!VyV"))
                        .append(sprcje.spr_u251D__u21C7_/* $VF was: spr┝⇇ */(sprgle.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()))
                        .append(s);
                  }
               } catch (Exception exception) {
                  stringbuffer.append(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */());
                  stringbuffer.append(sprrtea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r?L%X,\rt\r")).append(sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\n\\n\\")).append(s);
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
   public byte[] getSignature() {
      return this.spr_u2018_.spr_u2046_/* $VF was: spr⁆ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }

   // $VF: synthetic method
   private Set spr_u322F__u20E0__u2030_/* $VF was: spr㈯⃠‰ */() {
      Set var1 = new HashSet();
      Enumeration var2 = this.spr_u2018_.spr_u2524__u21AE_/* $VF was: spr┤↮ */();
      spruhe var3 = null;

      while (var2.hasMoreElements()) {
         sprege var4 = (sprege)var2.nextElement();
         sprcpc var5 = new sprcpc(var4, this.spr_u203C_, var3);
         var1.add(var5);
         sprtie var6;
         if (this.spr_u203C_ && var4.spr_u2536__u201D_/* $VF was: spr┶” */() && (var6 = var4.spr_u25A1__u201D_/* $VF was: spr□” */().spr_u2530__u201D_/* $VF was: spr┰” */(com.spire.presentation.packages.sprtie.spr_u203B_)) != null) {
            var3 = spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(
               spryee.spr_u2531__u201C_/* $VF was: spr┱“ */(var6.spr_u251E__u21AE_/* $VF was: spr┞↮ */()).spr_u2542__u2019_/* $VF was: spr╂’ */()[0].spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()
            );
         }
      }

      return var1;
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      } else if (!(object instanceof X509CRL)) {
         return false;
      } else if (object instanceof sprtkc) {
         sprtkc sprtkc = (sprtkc)object;
         return this.spr_u2031_ && sprtkc.spr_u2031_ && sprtkc.spr_u201D_ != this.spr_u201D_ ? false : this.spr_u2018_.equals(sprtkc.spr_u2018_);
      } else {
         return super.equals(object);
      }
   }

   @Override
   public byte[] getTBSCertList() throws CRLException {
      try {
         return this.spr_u2018_.spr_u257E__u21AE_/* $VF was: spr╾↮ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new CRLException(ioexception.toString());
      }
   }

   @Override
   public byte[] getSigAlgParams() {
      if (this.spr_u2026_ != null) {
         byte[] abyte1 = new byte[this.spr_u2026_.length];
         boolean flag = true;
         byte[] abyte = abyte1;
         System.arraycopy(this.spr_u2026_, 0, abyte, 0, abyte.length);
         return abyte;
      } else {
         return null;
      }
   }

   @Override
   public X509CRLEntry getRevokedCertificate(BigInteger biginteger) {
      Enumeration enumeration = this.spr_u2018_.spr_u2524__u21AE_/* $VF was: spr┤↮ */();
      spruhe spruhe = null;

      while (enumeration.hasMoreElements()) {
         sprege sprege = (sprege)enumeration.nextElement();
         if (biginteger.equals(sprege.spr_u2157__u21A0_/* $VF was: spr⅗↠ */().spr_u2540_/* $VF was: spr╀ */())) {
            return new sprcpc(sprege, this.spr_u203C_, spruhe);
         }

         sprtie sprtie;
         if (this.spr_u203C_ && sprege.spr_u2536__u201D_/* $VF was: spr┶” */() && (sprtie = sprege.spr_u25A1__u201D_/* $VF was: spr□” */().spr_u2530__u201D_/* $VF was: spr┰” */(com.spire.presentation.packages.sprtie.spr_u203B_)) != null) {
            spruhe = spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(
               spryee.spr_u2531__u201C_/* $VF was: spr┱“ */(sprtie.spr_u251E__u21AE_/* $VF was: spr┞↮ */()).spr_u2542__u2019_/* $VF was: spr╂’ */()[0].spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()
            );
         }
      }

      return null;
   }

   @Override
   public void verify(PublicKey publickey, String s) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
      if (!this.spr_u2018_.spr_u2518__u203B_/* $VF was: spr┘※ */().equals(this.spr_u2018_.spr_u257E__u21AE_/* $VF was: spr╾↮ */().spr_u2046_/* $VF was: spr⁆ */())) {
         throw new CRLException(
            sprrtea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aD.C(Y<_,\r(A.B;D=E$\r&Cin,_=D/D*L=H\u0005D:YiI&H:\r'B=\r$L=N!\r\u001do\u001an,_=a ^=\u0003")
         );
      }

      Signature signature;
      (s != null ? (signature = Signature.getInstance(this.getSigAlgName(), s)) : (signature = Signature.getInstance(this.getSigAlgName())))
         .initVerify(publickey);
      signature.update(this.getTBSCertList());
      if (!signature.verify(this.getSignature())) {
         throw new SignatureException(
            sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "5\u0016:d\u0012+\u00137V*\u00190V2\u00136\u001f\"\u000fd\u0001-\u0002,V7\u00034\u0006(\u001f!\u0012d\u00061\u0014(\u001f'V/\u0013=X"
            )
         );
      }
   }

   @Override
   public int hashCode() {
      if (!this.spr_u2031_) {
         this.spr_u2031_ = true;
         this.spr_u201D_ = super.hashCode();
      }

      return this.spr_u201D_;
   }

   public static boolean spr_u2506__u2030_/* $VF was: spr┆‰ */(X509CRL x509crl) throws CRLException {
      try {
         byte[] abyte;
         return (abyte = x509crl.getExtensionValue(sprtie.spr_u2020_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) != null
            && sprnge.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()).spr_u258A__u21AE_/* $VF was: spr▊↮ */();
      } catch (Exception exception) {
         throw new sprenc(sprrtea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fU*H9Y B'\r;H(I C.\r\u0000^:X C.i ^=_ O<Y B'}&D'Y"), exception);
      }
   }

   @Override
   public Set getRevokedCertificates() {
      Set set;
      return !(set = this.spr_u322F__u20E0__u2030_/* $VF was: spr㈯⃠‰ */()).isEmpty() ? Collections.unmodifiableSet(set) : null;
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

   public sprtkc(sproje sproje) throws CRLException {
      this.spr_u2018_ = sproje;

      try {
         this.spr_u2020_ = sprhnc.spr_u2529__u2042_/* $VF was: spr┩⁂ */(sproje.spr_u2518__u203B_/* $VF was: spr┘※ */());
         sprtkc sprtkc;
         if (sproje.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u25D1_/* $VF was: spr◑ */() != null) {
            sprtkc = this;
            this.spr_u2026_ = sproje.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u25D1_/* $VF was: spr◑ */().spr_u201C_/* $VF was: spr“ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
         } else {
            sprtkc = this;
            this.spr_u2026_ = null;
         }

         sprtkc.spr_u203C_ = spr_u2506__u2030_/* $VF was: spr┆‰ */(this);
      } catch (Exception exception) {
         throw new CRLException(
            new StringBuilder()
               .insert(0, sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007$\bV'\u0019*\u0002!\u00180\u0005d\u001f*\u0000%\u001a-\u0012~V"))
               .append(exception)
               .toString()
         );
      }
   }

   @Override
   public String getSigAlgName() {
      return this.spr_u2020_;
   }

   @Override
   public Date getNextUpdate() {
      return this.spr_u2018_.spr_u250B__u21A0_/* $VF was: spr┋↠ */() != null ? this.spr_u2018_.spr_u250B__u21A0_/* $VF was: spr┋↠ */().spr_u2557__u2031_/* $VF was: spr╗‱ */() : null;
   }

   @Override
   public int getVersion() {
      return this.spr_u2018_.spr_u2546__u21AE_/* $VF was: spr╆↮ */();
   }

   @Override
   public Date getThisUpdate() {
      return this.spr_u2018_.spr_u21C6__u21A0_/* $VF was: spr⇆↠ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
   }

   @Override
   public byte[] getEncoded() throws CRLException {
      try {
         return this.spr_u2018_.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new CRLException(ioexception.toString());
      }
   }

   @Override
   public Principal getIssuerDN() {
      return new sprfjb(spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2018_.spr_u2022_/* $VF was: spr• */().spr_u201C_/* $VF was: spr“ */()));
   }

   // $VF: synthetic method
   private Set spr_u253D__u201C_/* $VF was: spr┽“ */(boolean arg0) {
      sprszd var2;
      if (this.getVersion() == 2 && (var2 = this.spr_u2018_.spr_u257E__u21AE_/* $VF was: spr╾↮ */().spr_u25A1__u201D_/* $VF was: spr□” */()) != null) {
         Set var3 = new HashSet();
         Enumeration var4 = var2.spr_u201C__u21C7_/* $VF was: spr“⇇ */();

         while (var4.hasMoreElements()) {
            sprtzd var5 = (sprtzd)var4.nextElement();
            sprtie var6 = var2.spr_u2530__u201D_/* $VF was: spr┰” */(var5);
            if (arg0 == var6.spr_u2013__u21C7_/* $VF was: spr–⇇ */()) {
               var3.add(var5.spr_u2539__u2018_/* $VF was: spr┹‘ */());
            }
         }

         return var3;
      } else {
         return null;
      }
   }

   @Override
   public boolean isRevoked(Certificate certificate) {
      if (!certificate.getType().equals(sprrtea.spr_u2156__u201C_/* $VF was: spr⅖“ */("ug\u0018y\u0014"))) {
         throw new RuntimeException(
            sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cXqF}V\u0007$\bV1\u0005!\u0012d\u0001-\u0002,V*\u0019*V\u001cXqF}V\u0007\u00136\u0002")
         );
      }

      Enumeration enumeration = this.spr_u2018_.spr_u2524__u21AE_/* $VF was: spr┤↮ */();
      spruhe spruhexx = this.spr_u2018_.spr_u2022_/* $VF was: spr• */();
      if (enumeration.hasMoreElements()) {
         BigInteger biginteger = ((X509Certificate)certificate).getSerialNumber();

         while (enumeration.hasMoreElements()) {
            sprege sprege = com.spire.presentation.packages.sprege.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration.nextElement());
            sprtie sprtie;
            if (this.spr_u203C_ && sprege.spr_u2536__u201D_/* $VF was: spr┶” */() && (sprtie = sprege.spr_u25A1__u201D_/* $VF was: spr□” */().spr_u2530__u201D_/* $VF was: spr┰” */(com.spire.presentation.packages.sprtie.spr_u203B_)) != null
               )
             {
               spruhexx = spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(
                  spryee.spr_u2531__u201C_/* $VF was: spr┱“ */(sprtie.spr_u251E__u21AE_/* $VF was: spr┞↮ */()).spr_u2542__u2019_/* $VF was: spr╂’ */()[0].spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()
               );
            }

            if (sprege.spr_u2157__u21A0_/* $VF was: spr⅗↠ */().spr_u2540_/* $VF was: spr╀ */().equals(biginteger)) {
               spruhe certificateIssuer;
               if (certificate instanceof X509Certificate) {
                  certificateIssuer = spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(((X509Certificate)certificate).getIssuerX500Principal().getEncoded());
               } else {
                  try {
                     certificateIssuer = sprcge.spr_u2531__u201C_/* $VF was: spr┱“ */(certificate.getEncoded()).spr_u2022_/* $VF was: spr• */();
                  } catch (CertificateEncodingException certificateencodingexception) {
                     throw new RuntimeException(sprrtea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nL'C&Yi];B*H:^iN,_=D/D*L=H"));
                  }
               }

               if (!spruhexx.equals(certificateIssuer)) {
                  return false;
               }

               return true;
            }
         }
      }

      return false;
   }

   @Override
   public String getSigAlgOID() {
      return this.spr_u2018_.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }

   @Override
   public void verify(PublicKey publickey) throws CRLException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, SignatureException {
      this.verify(publickey, "BC");
   }

   @Override
   public X500Principal getIssuerX500Principal() {
      try {
         return new X500Principal(this.spr_u2018_.spr_u2022_/* $VF was: spr• */().spr_u2018_/* $VF was: spr‘ */());
      } catch (IOException ioexception) {
         throw new IllegalStateException(sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u0017*Q0V!\u0018'\u0019 \u0013d\u001f7\u00051\u00136V\u00008"));
      }
   }

   @Override
   public byte[] getExtensionValue(String s) {
      sprszd sprszd;
      sprtie sprtie;
      if ((sprszd = this.spr_u2018_.spr_u257E__u21AE_/* $VF was: spr╾↮ */().spr_u25A1__u201D_/* $VF was: spr□” */()) != null
         && (sprtie = sprszd.spr_u2530__u201D_/* $VF was: spr┰” */(new sprtzd(s))) != null) {
         try {
            return sprtie.spr_u2512__u21AE_/* $VF was: spr┒↮ */().spr_u2018_/* $VF was: spr‘ */();
         } catch (Exception exception) {
            throw new IllegalStateException(
               new StringBuilder().insert(0, sprrtea.spr_u2156__u201C_/* $VF was: spr⅖“ */(",_;B;\r9L;^ C.\r")).append(exception.toString()).toString()
            );
         }
      } else {
         return null;
      }
   }

   @Override
   public Set getCriticalExtensionOIDs() {
      return this.spr_u253D__u201C_/* $VF was: spr┽“ */(true);
   }

   @Override
   public Set getNonCriticalExtensionOIDs() {
      return this.spr_u253D__u201C_/* $VF was: spr┽“ */(false);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 3 ^ 3;
      int l1 = 5 << 4 ^ (2 ^ 5) << 1;
      int i2 = 5 << 4 ^ 2 << 2 ^ 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }
}
