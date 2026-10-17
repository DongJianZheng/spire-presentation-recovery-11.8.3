package com.spire.presentation.packages;

import java.security.cert.CertificateParsingException;

import java.io.BufferedInputStream;
import java.io.InputStream;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Collection;

public class sprjtb extends sprlmb {
   private sprere spr_u2026_ = null;
   private InputStream spr_u203C_;
   private static final sprjmb spr_u201D_ = new sprjmb("CERTIFICATE");
   private int spr_u2031_ = 0;

   @Override
   public Collection spr_u201D__u2030_/* $VF was: spr”‰ */() throws sprpna {
      ArrayList arraylist = new ArrayList();
      sprjtb sprjtb = this;

      Certificate certificate;
      while ((certificate = (Certificate)sprjtb.spr_u2243__u2031_/* $VF was: spr≃‱ */()) != null) {
         sprjtb = this;
         arraylist.add(certificate);
      }

      return arraylist;
   }

   @Override
   public Object spr_u2243__u2031_/* $VF was: spr≃‱ */() throws sprpna {
      try {
         if (this.spr_u2026_ != null) {
            if (this.spr_u2031_ != this.spr_u2026_.spr_u2339_/* $VF was: spr⌹ */()) {
               return this.spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */();
            }

            this.spr_u2026_ = null;
            this.spr_u2031_ = 0;
            return null;
         } else {
            this.spr_u203C_.mark(10);
            int i;
            if ((i = this.spr_u203C_.read()) == -1) {
               return null;
            } else if (i != 48) {
               this.spr_u203C_.reset();
               return this.spr_u251B__u2030_/* $VF was: spr┛‰ */(this.spr_u203C_);
            } else {
               this.spr_u203C_.reset();
               return this.spr_u2520__u2030_/* $VF was: spr┠‰ */(this.spr_u203C_);
            }
         }
      } catch (Exception exception) {
         throw new sprpna(exception.toString(), exception);
      }
   }

   @Override
   public void spr_u2514__u2030_/* $VF was: spr└‰ */(InputStream inputstream) {
      this.spr_u203C_ = inputstream;
      this.spr_u2026_ = null;
      this.spr_u2031_ = 0;
      if (!this.spr_u203C_.markSupported()) {
         this.spr_u203C_ = new BufferedInputStream(this.spr_u203C_);
      }
   }

   public sprjtb() {
      this.spr_u203C_ = null;
   }


       private /* synthetic */ Certificate spr_u2023__uFEFF__u2014_() throws CertificateParsingException {
        block2: {
            if (this.spr_u2026_ != null) {
                spra spra2;
                do {
                    sprjtb sprjtb2 = this;
                    if (sprjtb2.spr_u2031_ >= sprjtb2.spr_u2026_.spr_u2339_()) break block2;
                } while (!((spra2 = this.spr_u2026_.spr_u2026__u222B_(this.spr_u2031_++)) instanceof sprbne));
                return new sprbnb(sprcge.spr_u2531__u201C_(spra2));
            }
        }
        return null;
    }

   private java.security.cert.Certificate spr_u251B__u2030_(java.io.InputStream arg0) throws java.io.IOException, java.security.cert.CertificateParsingException {
      com.spire.presentation.packages.sprjmb recoveredValue0 = com.spire.presentation.packages.sprjtb.spr_u201D_;
      com.spire.presentation.packages.sprbne recoveredValue1 = ((com.spire.presentation.packages.sprjmb)(recoveredValue0)).spr_u2022__u2030_((java.io.InputStream)(arg0));
      com.spire.presentation.packages.sprbne recoveredValue2 = recoveredValue1;
      if (recoveredValue1 == null) {
         return (java.security.cert.Certificate)(null);
      } else {
         com.spire.presentation.packages.sprbnb recoveredValue5 = new com.spire.presentation.packages.sprbnb((com.spire.presentation.packages.sprcge)((com.spire.presentation.packages.sprcge.spr_u2531__u201C_((java.lang.Object)(recoveredValue2)))));
         return (java.security.cert.Certificate)(recoveredValue5);
      }
   }

   private java.security.cert.Certificate spr_u2520__u2030_(java.io.InputStream arg0) throws java.io.IOException, java.security.cert.CertificateParsingException {
      com.spire.presentation.packages.sprgle recoveredValue1 = new com.spire.presentation.packages.sprgle((java.io.InputStream)(arg0));
      com.spire.presentation.packages.sprvva recoveredValue2 = ((com.spire.presentation.packages.sprgle)(recoveredValue1)).spr_u2500__uFEFF__u2014_();
      com.spire.presentation.packages.sprbne recoveredValue3 = (com.spire.presentation.packages.sprbne)(recoveredValue2);
      com.spire.presentation.packages.sprbne recoveredValue4 = recoveredValue3;
      int recoveredValue5 = ((com.spire.presentation.packages.sprbne)(recoveredValue3)).spr_u2339_();
      if (recoveredValue5 <= 1) {
         com.spire.presentation.packages.sprbnb recoveredValue8 = new com.spire.presentation.packages.sprbnb((com.spire.presentation.packages.sprcge)((com.spire.presentation.packages.sprcge.spr_u2531__u201C_((java.lang.Object)(recoveredValue4)))));
         return (java.security.cert.Certificate)(recoveredValue8);
      } else {
         com.spire.presentation.packages.spra recoveredValue9 = ((com.spire.presentation.packages.sprbne)(recoveredValue4)).spr_u2026__u222B_((int)(0));
         boolean recoveredValue10 = (recoveredValue9 instanceof com.spire.presentation.packages.sprtzd);
         if ((recoveredValue10 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprbnb recoveredValue13 = new com.spire.presentation.packages.sprbnb((com.spire.presentation.packages.sprcge)((com.spire.presentation.packages.sprcge.spr_u2531__u201C_((java.lang.Object)(recoveredValue4)))));
            return (java.security.cert.Certificate)(recoveredValue13);
         } else {
            com.spire.presentation.packages.spra recoveredValue14 = ((com.spire.presentation.packages.sprbne)(recoveredValue4)).spr_u2026__u222B_((int)(0));
            com.spire.presentation.packages.sprtzd recoveredValue15 = com.spire.presentation.packages.sprm.spr_u2500_;
            boolean recoveredValue16 = ((java.lang.Object)(recoveredValue14)).equals((java.lang.Object)(recoveredValue15));
            if ((recoveredValue16 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprbnb recoveredValue19 = new com.spire.presentation.packages.sprbnb((com.spire.presentation.packages.sprcge)((com.spire.presentation.packages.sprcge.spr_u2531__u201C_((java.lang.Object)(recoveredValue4)))));
               return (java.security.cert.Certificate)(recoveredValue19);
            } else {
               com.spire.presentation.packages.sprozd recoveredValue24 = new com.spire.presentation.packages.sprozd((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(((com.spire.presentation.packages.spryte)((((com.spire.presentation.packages.sprbne)(recoveredValue4)).spr_u2026__u222B_((int)(1)))))), (boolean)(((1 & 1) != 0))))));
               com.spire.presentation.packages.sprere recoveredValue25 = ((com.spire.presentation.packages.sprozd)(recoveredValue24)).spr_u233B__u2021_();
               ((com.spire.presentation.packages.sprjtb)(this)).spr_u2026_ = recoveredValue25;
               java.security.cert.Certificate recoveredValue26 = this.spr_u2023__uFEFF__u2014_();
               return (java.security.cert.Certificate)(recoveredValue26);
            }
         }
      }
   }
}
