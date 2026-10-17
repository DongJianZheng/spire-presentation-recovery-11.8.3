package com.spire.presentation.packages;

import java.security.cert.CertificateParsingException;

import java.io.InputStream;
import java.io.PushbackInputStream;
import java.security.cert.CRL;
import java.security.cert.CRLException;
import java.security.cert.CertPath;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactorySpi;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class sprpqc extends CertificateFactorySpi {
   private static final sprqpc spr_u00B6_ = new sprqpc(sprawha.spr_u2156__u201C_/* $VF was: spr⅖“ */("qQ~"));
   private InputStream spr_u201C_;
   private sprere spr_u2018_ = null;
   private int spr_u2020_ = 0;
   private InputStream spr_u2026_;
   private int spr_u203C_;
   private static final sprqpc spr_u201D_ = new sprqpc("CERTIFICATE");
   private sprere spr_u2031_;

   @Override
   public CertPath engineGenerateCertPath(List list) throws CertificateException {
      Iterator iterator = list.iterator();

      while (iterator.hasNext()) {
         Object object;
         if ((object = iterator.next()) != null && !(object instanceof X509Certificate)) {
            throw new CertificateException(
               new StringBuilder()
                  .insert(0, sprawha.spr_u2156__u201C_/* $VF was: spr⅖“ */("^jAw\u0012`]mFb[mA#\\l\\#j6\u0002:qf@w[e[`SwW#]aXfQw\u0012tZj^f\u0012`@fSw[mU#qf@wbbFk8"))
                  .append(object.toString())
                  .toString()
            );
         }
      }

      return new sprikc(list);
   }

   public sprpqc() {
      this.spr_u201C_ = null;
      this.spr_u2031_ = null;
      this.spr_u203C_ = 0;
      this.spr_u2026_ = null;
   }

   public CRL spr_u258B__u2031_/* $VF was: spr▋‱ */(sproje sproje) throws CRLException {
      return new sprtkc(sproje);
   }

   @Override
   public CertPath engineGenerateCertPath(InputStream inputstream, String s) throws CertificateException {
      return new sprikc(inputstream, s);
   }

   @Override
   public CertPath engineGenerateCertPath(InputStream inputstream) throws CertificateException {
      return this.engineGenerateCertPath(inputstream, sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */("6P\u000fk\u0007O\u000e"));
   }

   @Override
   public Collection engineGenerateCRLs(InputStream inputstream) throws CRLException {
      ArrayList arraylist = new ArrayList();
      sprpqc sprpqc = this;

      CRL crl;
      while ((crl = sprpqc.engineGenerateCRL(inputstream)) != null) {
         sprpqc = this;
         arraylist.add(crl);
      }

      return arraylist;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public java.security.cert.CRL engineGenerateCRL(java.io.InputStream arg0) throws java.security.cert.CRLException {
      java.io.InputStream recoveredValue0 = ((com.spire.presentation.packages.sprpqc)(this)).spr_u2026_;
      if (recoveredValue0 != null) {
         java.io.InputStream recoveredValue1 = ((com.spire.presentation.packages.sprpqc)(this)).spr_u2026_;
         joinrecoveredValue2: {
   if (((java.lang.Object)(recoveredValue1)) == ((java.lang.Object)(arg0))) {
            
            break joinrecoveredValue2;
         } else {
            ((com.spire.presentation.packages.sprpqc)(this)).spr_u2026_ = arg0;
            ((com.spire.presentation.packages.sprpqc)(this)).spr_u2031_ = null;
            ((com.spire.presentation.packages.sprpqc)(this)).spr_u203C_ = 0;
            
            break joinrecoveredValue2;
         }
         }
         try {
            com.spire.presentation.packages.sprere recoveredValue5 = ((com.spire.presentation.packages.sprpqc)(this)).spr_u2031_;
            if (!(recoveredValue5 == null)) {
               int recoveredValue6 = ((com.spire.presentation.packages.sprpqc)(this)).spr_u203C_;
               com.spire.presentation.packages.sprere recoveredValue7 = ((com.spire.presentation.packages.sprpqc)(this)).spr_u2031_;
               int recoveredValue8 = ((com.spire.presentation.packages.sprere)(recoveredValue7)).spr_u2339_();
               if (!(recoveredValue6 == recoveredValue8)) {
                  java.security.cert.CRL recoveredValue9 = this.spr_u2515__u2030_();
                  return (java.security.cert.CRL)(recoveredValue9);
               }
               ((com.spire.presentation.packages.sprpqc)(this)).spr_u2031_ = null;
               ((com.spire.presentation.packages.sprpqc)(this)).spr_u203C_ = 0;
               return (java.security.cert.CRL)(null);
            }
            java.io.PushbackInputStream recoveredValue11 = new java.io.PushbackInputStream((java.io.InputStream)(arg0));
            java.io.PushbackInputStream recoveredValue12 = recoveredValue11;
            int recoveredValue13 = ((java.io.PushbackInputStream)(recoveredValue11)).read();
            int recoveredValue14 = recoveredValue13;
            if (!(recoveredValue13 != -1)) {
               return (java.security.cert.CRL)(null);
            }
            ((java.io.PushbackInputStream)(recoveredValue12)).unread((int)(recoveredValue14));
            if (!(recoveredValue14 == 48)) {
               java.security.cert.CRL recoveredValue15 = this.spr_u00AC__u2031_((java.io.InputStream)(recoveredValue12));
               return (java.security.cert.CRL)(recoveredValue15);
            }
            com.spire.presentation.packages.sprgle recoveredValue17 = new com.spire.presentation.packages.sprgle((java.io.InputStream)(recoveredValue12), (boolean)(((1 & 1) != 0)));
            java.security.cert.CRL recoveredValue18 = this.spr_u258D__u2031_((com.spire.presentation.packages.sprgle)(recoveredValue17));
            return (java.security.cert.CRL)(recoveredValue18);
         } catch (java.security.cert.CRLException recoveredValue19) {
            throw recoveredValue19;
         } catch (java.lang.Exception recoveredValue20) {
            java.security.cert.CRLException recoveredValue23 = new java.security.cert.CRLException((java.lang.String)((((java.lang.Exception)(recoveredValue20)).toString())));
            throw recoveredValue23;
         }
      } else {
         ((com.spire.presentation.packages.sprpqc)(this)).spr_u2026_ = arg0;
         ((com.spire.presentation.packages.sprpqc)(this)).spr_u2031_ = null;
         ((com.spire.presentation.packages.sprpqc)(this)).spr_u203C_ = 0;
         try {
            com.spire.presentation.packages.sprere recoveredValue24 = ((com.spire.presentation.packages.sprpqc)(this)).spr_u2031_;
            if (!(recoveredValue24 == null)) {
               int recoveredValue25 = ((com.spire.presentation.packages.sprpqc)(this)).spr_u203C_;
               com.spire.presentation.packages.sprere recoveredValue26 = ((com.spire.presentation.packages.sprpqc)(this)).spr_u2031_;
               int recoveredValue27 = ((com.spire.presentation.packages.sprere)(recoveredValue26)).spr_u2339_();
               if (!(recoveredValue25 == recoveredValue27)) {
                  java.security.cert.CRL recoveredValue28 = this.spr_u2515__u2030_();
                  return (java.security.cert.CRL)(recoveredValue28);
               }
               ((com.spire.presentation.packages.sprpqc)(this)).spr_u2031_ = null;
               ((com.spire.presentation.packages.sprpqc)(this)).spr_u203C_ = 0;
               return (java.security.cert.CRL)(null);
            }
            java.io.PushbackInputStream recoveredValue30 = new java.io.PushbackInputStream((java.io.InputStream)(arg0));
            java.io.PushbackInputStream recoveredValue31 = recoveredValue30;
            int recoveredValue32 = ((java.io.PushbackInputStream)(recoveredValue30)).read();
            int recoveredValue33 = recoveredValue32;
            if (!(recoveredValue32 != -1)) {
               return (java.security.cert.CRL)(null);
            }
            ((java.io.PushbackInputStream)(recoveredValue31)).unread((int)(recoveredValue33));
            if (!(recoveredValue33 == 48)) {
               java.security.cert.CRL recoveredValue34 = this.spr_u00AC__u2031_((java.io.InputStream)(recoveredValue31));
               return (java.security.cert.CRL)(recoveredValue34);
            }
            com.spire.presentation.packages.sprgle recoveredValue36 = new com.spire.presentation.packages.sprgle((java.io.InputStream)(recoveredValue31), (boolean)(((1 & 1) != 0)));
            java.security.cert.CRL recoveredValue37 = this.spr_u258D__u2031_((com.spire.presentation.packages.sprgle)(recoveredValue36));
            return (java.security.cert.CRL)(recoveredValue37);
         } catch (java.security.cert.CRLException recoveredValue38) {
            throw recoveredValue38;
         } catch (java.lang.Exception recoveredValue39) {
            java.security.cert.CRLException recoveredValue42 = new java.security.cert.CRLException((java.lang.String)((((java.lang.Exception)(recoveredValue39)).toString())));
            throw recoveredValue42;
         }
      }
   }

   @Override
   public Iterator engineGetCertPathEncodings() {
      return sprikc.spr_u2031_.iterator();
   }

   @Override
   public Collection engineGenerateCertificates(InputStream inputstream) throws CertificateException {
      ArrayList arraylist = new ArrayList();
      sprpqc sprpqc = this;

      Certificate certificate;
      while ((certificate = sprpqc.engineGenerateCertificate(inputstream)) != null) {
         sprpqc = this;
         arraylist.add(certificate);
      }

      return arraylist;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public Certificate engineGenerateCertificate(InputStream inputstream) throws CertificateException {
      sprpqc sprpqc;
      if (this.spr_u201C_ == null) {
         sprpqc = this;
         this.spr_u201C_ = inputstream;
         this.spr_u2018_ = null;
         this.spr_u2020_ = 0;
      } else {
         if (this.spr_u201C_ != inputstream) {
            this.spr_u201C_ = inputstream;
            this.spr_u2018_ = null;
            this.spr_u2020_ = 0;
         }

         try {
            sprpqc = this;
         } catch (Exception exception3) {
            throw new sprwhc(this, exception3);
         }
      }

      label64: {
         try {
            if (sprpqc.spr_u2018_ != null) {
               if (this.spr_u2020_ == this.spr_u2018_.spr_u2339_/* $VF was: spr⌹ */()) {
                  break label64;
               }

               return this.spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */();
            }
         } catch (Exception exception5) {
            throw new sprwhc(this, exception5);
         }

         PushbackInputStream pushbackinputstream;
         int i;
         try {
            if ((i = (pushbackinputstream = new PushbackInputStream(inputstream)).read()) == -1) {
               return null;
            }
         } catch (Exception exception2) {
            throw new sprwhc(this, exception2);
         }

         try {
            pushbackinputstream.unread(i);
            if (i != 48) {
               return this.spr_u251B__u2030_/* $VF was: spr┛‰ */(pushbackinputstream);
            }
         } catch (Exception exception4) {
            throw new sprwhc(this, exception4);
         }

         try {
            return this.spr_u2539__u2031_/* $VF was: spr┹‱ */(new sprgle(pushbackinputstream));
         } catch (Exception exception1) {
            throw new sprwhc(this, exception1);
         }
      }

      try {
         this.spr_u2018_ = null;
         this.spr_u2020_ = 0;
         return null;
      } catch (Exception exception) {
         throw new sprwhc(this, exception);
      }
   }


       private /* synthetic */ Certificate spr_u2023__uFEFF__u2014_() throws CertificateParsingException {
        block2: {
            if (this.spr_u2018_ != null) {
                spra spra2;
                do {
                    sprpqc sprpqc2 = this;
                    if (sprpqc2.spr_u2020_ >= sprpqc2.spr_u2018_.spr_u2339_()) break block2;
                } while (!((spra2 = this.spr_u2018_.spr_u2026__u222B_(this.spr_u2020_++)) instanceof sprbne));
                return new sprrkc(sprcge.spr_u2531__u201C_(spra2));
            }
        }
        return null;
    }

   private java.security.cert.CRL spr_u2515__u2030_() throws java.security.cert.CRLException {
      com.spire.presentation.packages.sprere recoveredValue0 = this.spr_u2031_;
      if (recoveredValue0 == null) {
         return (java.security.cert.CRL)(null);
      } else {
         int recoveredValue1 = this.spr_u203C_;
         com.spire.presentation.packages.sprere recoveredValue2 = this.spr_u2031_;
         int recoveredValue3 = ((com.spire.presentation.packages.sprere)(recoveredValue2)).spr_u2339_();
         if (recoveredValue1 < recoveredValue3) {
            com.spire.presentation.packages.sprere recoveredValue4 = this.spr_u2031_;
            int recoveredValue5 = this.spr_u203C_;
            int recoveredValue6 = (recoveredValue5 + 1);
            this.spr_u203C_ = recoveredValue6;
            com.spire.presentation.packages.spra recoveredValue7 = ((com.spire.presentation.packages.sprere)(recoveredValue4)).spr_u2026__u222B_((int)(recoveredValue5));
            com.spire.presentation.packages.sproje recoveredValue8 = com.spire.presentation.packages.sproje.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
            java.security.cert.CRL recoveredValue9 = ((com.spire.presentation.packages.sprpqc)(this)).spr_u258B__u2031_((com.spire.presentation.packages.sproje)(recoveredValue8));
            return (java.security.cert.CRL)(recoveredValue9);
         } else {
            return (java.security.cert.CRL)(null);
         }
      }
   }

   private java.security.cert.CRL spr_u00AC__u2031_(java.io.InputStream arg0) throws java.io.IOException, java.security.cert.CRLException {
      com.spire.presentation.packages.sprqpc recoveredValue0 = com.spire.presentation.packages.sprpqc.spr_u00B6_;
      com.spire.presentation.packages.sprbne recoveredValue1 = ((com.spire.presentation.packages.sprqpc)(recoveredValue0)).spr_u2022__u2030_((java.io.InputStream)(arg0));
      com.spire.presentation.packages.sprbne recoveredValue2 = recoveredValue1;
      if (recoveredValue1 == null) {
         return (java.security.cert.CRL)(null);
      } else {
         com.spire.presentation.packages.sproje recoveredValue3 = com.spire.presentation.packages.sproje.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
         java.security.cert.CRL recoveredValue4 = ((com.spire.presentation.packages.sprpqc)(this)).spr_u258B__u2031_((com.spire.presentation.packages.sproje)(recoveredValue3));
         return (java.security.cert.CRL)(recoveredValue4);
      }
   }

   private java.security.cert.Certificate spr_u251B__u2030_(java.io.InputStream arg0) throws java.io.IOException, java.security.cert.CertificateParsingException {
      com.spire.presentation.packages.sprqpc recoveredValue0 = com.spire.presentation.packages.sprpqc.spr_u201D_;
      com.spire.presentation.packages.sprbne recoveredValue1 = ((com.spire.presentation.packages.sprqpc)(recoveredValue0)).spr_u2022__u2030_((java.io.InputStream)(arg0));
      com.spire.presentation.packages.sprbne recoveredValue2 = recoveredValue1;
      if (recoveredValue1 == null) {
         return (java.security.cert.Certificate)(null);
      } else {
         com.spire.presentation.packages.sprrkc recoveredValue5 = new com.spire.presentation.packages.sprrkc((com.spire.presentation.packages.sprcge)((com.spire.presentation.packages.sprcge.spr_u2531__u201C_((java.lang.Object)(recoveredValue2)))));
         return (java.security.cert.Certificate)(recoveredValue5);
      }
   }

   private java.security.cert.Certificate spr_u2539__u2031_(com.spire.presentation.packages.sprgle arg0) throws java.io.IOException, java.security.cert.CertificateParsingException {
      com.spire.presentation.packages.sprvva recoveredValue0 = ((com.spire.presentation.packages.sprgle)(arg0)).spr_u2500__uFEFF__u2014_();
      com.spire.presentation.packages.sprbne recoveredValue1 = (com.spire.presentation.packages.sprbne)(recoveredValue0);
      com.spire.presentation.packages.sprbne recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprbne)(recoveredValue1)).spr_u2339_();
      if (recoveredValue3 <= 1) {
         com.spire.presentation.packages.sprrkc recoveredValue6 = new com.spire.presentation.packages.sprrkc((com.spire.presentation.packages.sprcge)((com.spire.presentation.packages.sprcge.spr_u2531__u201C_((java.lang.Object)(recoveredValue2)))));
         return (java.security.cert.Certificate)(recoveredValue6);
      } else {
         com.spire.presentation.packages.spra recoveredValue7 = ((com.spire.presentation.packages.sprbne)(recoveredValue2)).spr_u2026__u222B_((int)(0));
         boolean recoveredValue8 = (recoveredValue7 instanceof com.spire.presentation.packages.sprtzd);
         if ((recoveredValue8 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprrkc recoveredValue11 = new com.spire.presentation.packages.sprrkc((com.spire.presentation.packages.sprcge)((com.spire.presentation.packages.sprcge.spr_u2531__u201C_((java.lang.Object)(recoveredValue2)))));
            return (java.security.cert.Certificate)(recoveredValue11);
         } else {
            com.spire.presentation.packages.spra recoveredValue12 = ((com.spire.presentation.packages.sprbne)(recoveredValue2)).spr_u2026__u222B_((int)(0));
            com.spire.presentation.packages.sprtzd recoveredValue13 = com.spire.presentation.packages.sprm.spr_u2500_;
            boolean recoveredValue14 = ((java.lang.Object)(recoveredValue12)).equals((java.lang.Object)(recoveredValue13));
            if ((recoveredValue14 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprrkc recoveredValue17 = new com.spire.presentation.packages.sprrkc((com.spire.presentation.packages.sprcge)((com.spire.presentation.packages.sprcge.spr_u2531__u201C_((java.lang.Object)(recoveredValue2)))));
               return (java.security.cert.Certificate)(recoveredValue17);
            } else {
               com.spire.presentation.packages.spra recoveredValue18 = ((com.spire.presentation.packages.sprbne)(recoveredValue2)).spr_u2026__u222B_((int)(1));
               com.spire.presentation.packages.spryte recoveredValue19 = (com.spire.presentation.packages.spryte)(recoveredValue18);
               com.spire.presentation.packages.sprbne recoveredValue20 = com.spire.presentation.packages.sprbne.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue19), (boolean)(((1 & 1) != 0)));
               com.spire.presentation.packages.sprozd recoveredValue21 = com.spire.presentation.packages.sprozd.spr_u2531__u201C_((java.lang.Object)(recoveredValue20));
               com.spire.presentation.packages.sprere recoveredValue22 = ((com.spire.presentation.packages.sprozd)(recoveredValue21)).spr_u233B__u2021_();
               ((com.spire.presentation.packages.sprpqc)(this)).spr_u2018_ = recoveredValue22;
               java.security.cert.Certificate recoveredValue23 = this.spr_u2023__uFEFF__u2014_();
               return (java.security.cert.Certificate)(recoveredValue23);
            }
         }
      }
   }

   private java.security.cert.CRL spr_u258D__u2031_(com.spire.presentation.packages.sprgle arg0) throws java.io.IOException, java.security.cert.CRLException {
      com.spire.presentation.packages.sprvva recoveredValue0 = ((com.spire.presentation.packages.sprgle)(arg0)).spr_u2500__uFEFF__u2014_();
      com.spire.presentation.packages.sprbne recoveredValue1 = (com.spire.presentation.packages.sprbne)(recoveredValue0);
      com.spire.presentation.packages.sprbne recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprbne)(recoveredValue1)).spr_u2339_();
      if (recoveredValue3 <= 1) {
         com.spire.presentation.packages.sproje recoveredValue4 = com.spire.presentation.packages.sproje.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
         java.security.cert.CRL recoveredValue5 = ((com.spire.presentation.packages.sprpqc)(this)).spr_u258B__u2031_((com.spire.presentation.packages.sproje)(recoveredValue4));
         return (java.security.cert.CRL)(recoveredValue5);
      } else {
         com.spire.presentation.packages.spra recoveredValue6 = ((com.spire.presentation.packages.sprbne)(recoveredValue2)).spr_u2026__u222B_((int)(0));
         boolean recoveredValue7 = (recoveredValue6 instanceof com.spire.presentation.packages.sprtzd);
         if ((recoveredValue7 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sproje recoveredValue8 = com.spire.presentation.packages.sproje.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
            java.security.cert.CRL recoveredValue9 = ((com.spire.presentation.packages.sprpqc)(this)).spr_u258B__u2031_((com.spire.presentation.packages.sproje)(recoveredValue8));
            return (java.security.cert.CRL)(recoveredValue9);
         } else {
            com.spire.presentation.packages.spra recoveredValue10 = ((com.spire.presentation.packages.sprbne)(recoveredValue2)).spr_u2026__u222B_((int)(0));
            com.spire.presentation.packages.sprtzd recoveredValue11 = com.spire.presentation.packages.sprm.spr_u2500_;
            boolean recoveredValue12 = ((java.lang.Object)(recoveredValue10)).equals((java.lang.Object)(recoveredValue11));
            if ((recoveredValue12 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sproje recoveredValue13 = com.spire.presentation.packages.sproje.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
               java.security.cert.CRL recoveredValue14 = ((com.spire.presentation.packages.sprpqc)(this)).spr_u258B__u2031_((com.spire.presentation.packages.sproje)(recoveredValue13));
               return (java.security.cert.CRL)(recoveredValue14);
            } else {
               com.spire.presentation.packages.spra recoveredValue15 = ((com.spire.presentation.packages.sprbne)(recoveredValue2)).spr_u2026__u222B_((int)(1));
               com.spire.presentation.packages.spryte recoveredValue16 = (com.spire.presentation.packages.spryte)(recoveredValue15);
               com.spire.presentation.packages.sprbne recoveredValue17 = com.spire.presentation.packages.sprbne.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue16), (boolean)(((1 & 1) != 0)));
               com.spire.presentation.packages.sprozd recoveredValue18 = com.spire.presentation.packages.sprozd.spr_u2531__u201C_((java.lang.Object)(recoveredValue17));
               com.spire.presentation.packages.sprere recoveredValue19 = ((com.spire.presentation.packages.sprozd)(recoveredValue18)).spr_u2121__u201D_();
               ((com.spire.presentation.packages.sprpqc)(this)).spr_u2031_ = recoveredValue19;
               java.security.cert.CRL recoveredValue20 = this.spr_u2515__u2030_();
               return (java.security.cert.CRL)(recoveredValue20);
            }
         }
      }
   }
}
