package com.spire.presentation.packages;

import java.io.IOException;
import java.util.ArrayList;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.Principal;
import java.security.cert.CertSelector;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;

/** @deprecated */
public class sprnne implements CertSelector, sprhd {
   public final spryjm spr_u2031_;

   @Override
   public Object clone() {
      return new sprnne((sprszm)this.spr_u2031_.spr_u201C_/* $VF was: spr“ */());
   }

   public sprnne(X500Principal x500principal, BigInteger biginteger) {
      this(spriue.spr_u215C__u201C_/* $VF was: spr⅜“ */(x500principal), biginteger);
   }

   public sprnne(sprdzh sprdzh, BigInteger biginteger) {
      this.spr_u2031_ = new spryjm(new sprjhm(spraem.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprcen(new sprigm(sprdzh))), new sprktm(biginteger)));
   }

   public sprnne(sprszm sprszm) {
      this.spr_u2031_ = spryjm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm);
   }

   public String spr_u25A0__u201D_/* $VF was: spr■” */() {
      if (this.spr_u2031_.spr_u251D__u21AE_/* $VF was: spr┝↮ */() != null) {
         this.spr_u2031_.spr_u251D__u21AE_/* $VF was: spr┝↮ */().spr_u25A0__u201D_/* $VF was: spr■” */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
      }

      return null;
   }

   public Principal[] spr_u2022_/* $VF was: spr• */() {
      return this.spr_u2031_.spr_u2545__u21AE_/* $VF was: spr╅↮ */() != null
         ? this.spr_u2511__u222C_/* $VF was: spr┑∬ */(this.spr_u2031_.spr_u2545__u21AE_/* $VF was: spr╅↮ */().spr_u2022_/* $VF was: spr• */())
         : null;
   }

   public sprnne(X509Certificate x509certificate) throws CertificateParsingException {
      sprdzh sprdzh;
      try {
         sprdzh = sprwdi.spr_u2580__u2031_/* $VF was: spr▀‱ */(x509certificate);
      } catch (Exception exception) {
         throw new CertificateParsingException(exception.getMessage());
      }

      this.spr_u2031_ = new spryjm(new sprjhm(this.spr_u2509__u222C_/* $VF was: spr┉∬ */(sprdzh), new sprktm(x509certificate.getSerialNumber())));
   }

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      return !(object instanceof X509Certificate) ? false : this.match((Certificate)object);
   }

   public String spr_u2555__u2013_/* $VF was: spr╕– */() {
      return this.spr_u2031_.spr_u251D__u21AE_/* $VF was: spr┝↮ */() != null
         ? this.spr_u2031_.spr_u251D__u21AE_/* $VF was: spr┝↮ */().spr_u2555__u2013_/* $VF was: spr╕– */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */()
         : null;
   }

   @Override
   public boolean match(Certificate certificate) {
      if (!(certificate instanceof X509Certificate)) {
         return false;
      }

      X509Certificate x509certificate = (X509Certificate)certificate;

      try {
         if (this.spr_u2031_.spr_u2545__u21AE_/* $VF was: spr╅↮ */() != null) {
            return this.spr_u2031_.spr_u2545__u21AE_/* $VF was: spr╅↮ */().spr_u21A0__u21AE_/* $VF was: spr↠↮ */().spr_u2021__u232E_/* $VF was: spr‡⌮ */(x509certificate.getSerialNumber())
               && this.spr_u2517__u222C_/* $VF was: spr┗∬ */(
                  sprwdi.spr_u2580__u2031_/* $VF was: spr▀‱ */(x509certificate), this.spr_u2031_.spr_u2545__u21AE_/* $VF was: spr╅↮ */().spr_u2022_/* $VF was: spr• */()
               );
         }

         if (this.spr_u2031_.spr_u2508__u21AE_/* $VF was: spr┈↮ */() != null
            && this.spr_u2517__u222C_/* $VF was: spr┗∬ */(sprwdi.spr_u250A__u2022_/* $VF was: spr┊• */(x509certificate), this.spr_u2031_.spr_u2508__u21AE_/* $VF was: spr┈↮ */())) {
            return true;
         }

         if (this.spr_u2031_.spr_u251D__u21AE_/* $VF was: spr┝↮ */() != null) {
            MessageDigest messagedigest = null;

            try {
               messagedigest = MessageDigest.getInstance(this.spr_u2555__u2013_/* $VF was: spr╕– */(), "BC");
            } catch (Exception exception) {
               return false;
            }

            MessageDigest messagedigest1;
            switch (this.spr_u2526__u201D_/* $VF was: spr┦” */()) {
               case 0:
                  messagedigest1 = messagedigest;


                  messagedigest.update(certificate.getPublicKey().getEncoded());
                  break;
               case 1:
                  messagedigest.update(certificate.getEncoded());
               default:
                  messagedigest1 = messagedigest;
            }

            if (!sproze.spr_u2520__u201D_/* $VF was: spr┠” */(messagedigest1.digest(), this.spr_u2504__u201D_/* $VF was: spr┄” */())) {
               return false;
            }
         }

         return false;
      } catch (CertificateEncodingException certificateencodingexception) {
         return false;
      }
   }

   public sprnne(X500Principal x500principal) {
      this(spriue.spr_u215C__u201C_/* $VF was: spr⅜“ */(x500principal));
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof sprnne)) {
         return false;
      }

      sprnne sprnne = (sprnne)object;
      return this.spr_u2031_.equals(sprnne.spr_u2031_);
   }

   public Principal[] spr_u2529__u201D_/* $VF was: spr┩” */() {
      return this.spr_u2031_.spr_u2508__u21AE_/* $VF was: spr┈↮ */() != null ? this.spr_u2511__u222C_/* $VF was: spr┑∬ */(this.spr_u2031_.spr_u2508__u21AE_/* $VF was: spr┈↮ */()) : null;
   }

   public BigInteger spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u2031_.spr_u2545__u21AE_/* $VF was: spr╅↮ */() != null ? this.spr_u2031_.spr_u2545__u21AE_/* $VF was: spr╅↮ */().spr_u21A0__u21AE_/* $VF was: spr↠↮ */().spr_u2540_/* $VF was: spr╀ */() : null;
   }

   public int spr_u2526__u201D_/* $VF was: spr┦” */() {
      return this.spr_u2031_.spr_u251D__u21AE_/* $VF was: spr┝↮ */() != null ? this.spr_u2031_.spr_u251D__u21AE_/* $VF was: spr┝↮ */().spr_u2526__u201D_/* $VF was: spr┦” */().spr_u2122__u232E_/* $VF was: spr™⌮ */() : -1;
   }

   public byte[] spr_u2504__u201D_/* $VF was: spr┄” */() {
      return this.spr_u2031_.spr_u251D__u21AE_/* $VF was: spr┝↮ */() != null
         ? this.spr_u2031_.spr_u251D__u21AE_/* $VF was: spr┝↮ */().spr_u2504__u201D_/* $VF was: spr┄” */().spr_u00A7__u00AC_/* $VF was: spr§¬ */()
         : null;
   }

   public sprnne(sprdzh sprdzh) {
      this.spr_u2031_ = new spryjm(this.spr_u2509__u222C_/* $VF was: spr┉∬ */(sprdzh));
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   public sprnne(int i, String s, String s1, byte[] abyte) {
      this.spr_u2031_ = new spryjm(new sprefm(i, new sprlem(s1), new sprddm(new sprlem(s)), sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte)));
   }

   private java.security.Principal[] spr_u2511__u222C_(com.spire.presentation.packages.spraem arg0) {
      com.spire.presentation.packages.sprigm[] recoveredValue0 = ((com.spire.presentation.packages.spraem)(arg0)).spr_u2542__u2019_();
      java.lang.Object[] recoveredValue1 = this.spr_u2328__u222D_((com.spire.presentation.packages.sprigm[])(recoveredValue0));
      java.lang.Object[] recoveredValue2 = recoveredValue1;
      java.util.ArrayList recoveredValue4 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         int recoveredValue10 = recoveredValue2.length;
         if (recoveredValue8 == recoveredValue10) {
            int recoveredValue11 = ((java.util.List)(recoveredValue5)).size();
            java.security.Principal[] recoveredValue12 = new java.security.Principal[recoveredValue11];
            java.lang.Object[] recoveredValue13 = ((java.util.List)(recoveredValue5)).toArray((java.lang.Object[])(recoveredValue12));
            java.security.Principal[] recoveredValue14 = (java.security.Principal[])((java.lang.Object)(recoveredValue13));
            java.security.Principal[] recoveredValue15 = (java.security.Principal[])((java.lang.Object)(recoveredValue14));
            return (java.security.Principal[])(recoveredValue15);
         } else {
            java.lang.Object recoveredValue16 = recoveredValue2[recoveredValue7];
            boolean recoveredValue17 = ((java.lang.Object)(recoveredValue16) instanceof java.security.Principal);
            if ((recoveredValue17 ? 1 : 0) == 0) {
               int recoveredValue18 = recoveredValue7 + (1);
               int recoveredValue19 = (int)(recoveredValue18);
               int recoveredValue20 = (int)(recoveredValue18);
               recoveredValue7 = recoveredValue19;
               recoveredValue8 = recoveredValue20;
               continue looprecoveredValue9;
            } else {
               java.lang.Object recoveredValue21 = recoveredValue2[recoveredValue7];
               boolean recoveredValue22 = ((java.util.List)(recoveredValue5)).add((java.lang.Object)(recoveredValue21));
               int recoveredValue23 = recoveredValue7 + (1);
               int recoveredValue24 = (int)(recoveredValue23);
               int recoveredValue25 = (int)(recoveredValue23);
               recoveredValue7 = recoveredValue24;
               recoveredValue8 = recoveredValue25;
               continue looprecoveredValue9;
            }
         }
      }
   }

   private spraem spr_u2509__u222C_(sprdzh arg0) {
      return spraem.spr_u2531__u201C_(new sprcen(new sprigm(arg0)));
   }

   private boolean spr_u2517__u222C_(sprdzh arg0, spraem arg1) {
      sprigm[] var3 = arg1.spr_u2542__u2019_();

      int var4;
      for(int var10000 = var4 = 0; var10000 != var3.length; var10000 = var4) {
         sprigm var5;
         if ((var5 = var3[var4]).spr_u2502__uFEFF__u2014_() == 4) {
            try {
               if ((new sprdzh(var5.spr_u232D__uFEFF__u2014_().spr_u201C_().spr_u2018_())).equals(arg0)) {
                  return true;
               }
            } catch (IOException var7) {
            }
         }

         ++var4;
      }

      return false;
   }

   private java.lang.Object[] spr_u2328__u222D_(com.spire.presentation.packages.sprigm[] arg0) {
      java.util.ArrayList recoveredValue2 = new java.util.ArrayList((int)((arg0.length)));
      java.util.ArrayList recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = arg0.length;
         if (recoveredValue6 == recoveredValue8) {
            int recoveredValue9 = ((java.util.List)(recoveredValue3)).size();
            java.lang.Object[] recoveredValue10 = new java.lang.Object[recoveredValue9];
            java.lang.Object[] recoveredValue11 = ((java.util.List)(recoveredValue3)).toArray((java.lang.Object[])(recoveredValue10));
            return (java.lang.Object[])(recoveredValue11);
         } else {
            com.spire.presentation.packages.sprigm recoveredValue12 = arg0[recoveredValue5];
            int recoveredValue13 = ((com.spire.presentation.packages.sprigm)(recoveredValue12)).spr_u2502__uFEFF__u2014_();
            if (recoveredValue13 != 4) {
               int recoveredValue14 = recoveredValue5 + (1);
               int recoveredValue15 = (int)(recoveredValue14);
               int recoveredValue16 = (int)(recoveredValue14);
               recoveredValue5 = recoveredValue15;
               recoveredValue6 = recoveredValue16;
               continue looprecoveredValue7;
            } else {
               tryExitrecoveredValue17: {
         try {
                  javax.security.auth.x500.X500Principal recoveredValue23 = new javax.security.auth.x500.X500Principal((byte[])((((com.spire.presentation.packages.sprxgf)((((com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprigm)((arg0[recoveredValue5]))).spr_u232D__uFEFF__u2014_()))).spr_u201C_()))).spr_u2018_())));
                  boolean recoveredValue24 = ((java.util.List)(recoveredValue3)).add((java.lang.Object)(recoveredValue23));
                  
                  break tryExitrecoveredValue17;
               } catch (java.io.IOException recoveredValue26) {
                  java.lang.RuntimeException recoveredValue30 = new java.lang.RuntimeException((java.lang.String)((com.spire.presentation.packages.sprwgs.spr_u2156__u201C_((java.lang.String)(("\u0017f\u0011k\f'\u0013h\u0007j\u0010cUI\u0014j\u0010'\u001ae\u001fb\u0016s"))))));
                  throw recoveredValue30;
               }
               }
               int recoveredValue31 = recoveredValue5 + (1);
               int recoveredValue32 = (int)(recoveredValue31);
               int recoveredValue33 = (int)(recoveredValue31);
               recoveredValue5 = recoveredValue32;
               recoveredValue6 = recoveredValue33;
               continue looprecoveredValue7;
            }
         }
      }
   }
}
