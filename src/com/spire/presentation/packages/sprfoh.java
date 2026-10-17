package com.spire.presentation.packages;

import java.security.cert.CertificateParsingException;

import java.io.BufferedInputStream;
import java.io.InputStream;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Collection;

/** @deprecated */
public class sprfoh extends sprjth {
   private int spr_u2026_;
   private static final sprcrh spr_u203C_ = new sprcrh("CERTIFICATE");
   private InputStream spr_u201D_;
   private spridn spr_u2031_ = null;

   public sprfoh() {
      this.spr_u2026_ = 0;
      this.spr_u201D_ = null;
   }

   @Override
   public Object spr_u2243__u2031_/* $VF was: spr≃‱ */() throws sprese {
      try {
         if (this.spr_u2031_ != null) {
            if (this.spr_u2026_ != this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()) {
               return this.spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */();
            }

            this.spr_u2031_ = null;
            this.spr_u2026_ = 0;
            return null;
         } else {
            this.spr_u201D_.mark(10);
            int i;
            if ((i = this.spr_u201D_.read()) == -1) {
               return null;
            } else if (i != 48) {
               this.spr_u201D_.reset();
               return this.spr_u251B__u2030_/* $VF was: spr┛‰ */(this.spr_u201D_);
            } else {
               this.spr_u201D_.reset();
               return this.spr_u2520__u2030_/* $VF was: spr┠‰ */(this.spr_u201D_);
            }
         }
      } catch (Exception exception) {
         throw new sprese(exception.toString(), exception);
      }
   }

   @Override
   public Collection spr_u201D__u2030_/* $VF was: spr”‰ */() throws sprese {
      ArrayList arraylist = new ArrayList();
      sprfoh sprfoh = this;

      Certificate certificate;
      while ((certificate = (Certificate)sprfoh.spr_u2243__u2031_/* $VF was: spr≃‱ */()) != null) {
         sprfoh = this;
         arraylist.add(certificate);
      }

      return arraylist;
   }

   @Override
   public void spr_u2514__u2030_/* $VF was: spr└‰ */(InputStream inputstream) {
      this.spr_u201D_ = inputstream;
      this.spr_u2031_ = null;
      this.spr_u2026_ = 0;
      if (!this.spr_u201D_.markSupported()) {
         this.spr_u201D_ = new BufferedInputStream(this.spr_u201D_);
      }
   }


       private /* synthetic */ Certificate spr_u2023__uFEFF__u2014_() throws CertificateParsingException {
        block2: {
            if (this.spr_u2031_ != null) {
                sprco sprco2;
                do {
                    sprfoh sprfoh2 = this;
                    if (sprfoh2.spr_u2026_ >= sprfoh2.spr_u2031_.spr_u2339_()) break block2;
                } while (!((sprco2 = this.spr_u2031_.spr_u2026__u222B_(this.spr_u2026_++)) instanceof sprszm));
                return new sprzth(sprndm.spr_u2531__u201C_(sprco2));
            }
        }
        return null;
    }

   private java.security.cert.Certificate spr_u251B__u2030_(java.io.InputStream arg0) throws java.io.IOException, java.security.cert.CertificateParsingException {
      com.spire.presentation.packages.sprcrh recoveredValue0 = com.spire.presentation.packages.sprfoh.spr_u203C_;
      com.spire.presentation.packages.sprszm recoveredValue1 = ((com.spire.presentation.packages.sprcrh)(recoveredValue0)).spr_u2022__u2030_((java.io.InputStream)(arg0));
      com.spire.presentation.packages.sprszm recoveredValue2 = recoveredValue1;
      if (recoveredValue1 == null) {
         return (java.security.cert.Certificate)(null);
      } else {
         com.spire.presentation.packages.sprzth recoveredValue5 = new com.spire.presentation.packages.sprzth((com.spire.presentation.packages.sprndm)((com.spire.presentation.packages.sprndm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2)))));
         return (java.security.cert.Certificate)(recoveredValue5);
      }
   }

   private java.security.cert.Certificate spr_u2520__u2030_(java.io.InputStream arg0) throws java.io.IOException, java.security.cert.CertificateParsingException {
      com.spire.presentation.packages.sprrzm recoveredValue1 = new com.spire.presentation.packages.sprrzm((java.io.InputStream)(arg0));
      com.spire.presentation.packages.sprxgf recoveredValue2 = ((com.spire.presentation.packages.sprrzm)(recoveredValue1)).spr_u2500__uFEFF__u2014_();
      com.spire.presentation.packages.sprszm recoveredValue3 = (com.spire.presentation.packages.sprszm)(recoveredValue2);
      com.spire.presentation.packages.sprszm recoveredValue4 = recoveredValue3;
      int recoveredValue5 = ((com.spire.presentation.packages.sprszm)(recoveredValue3)).spr_u2339_();
      if (recoveredValue5 <= 1) {
         com.spire.presentation.packages.sprzth recoveredValue8 = new com.spire.presentation.packages.sprzth((com.spire.presentation.packages.sprndm)((com.spire.presentation.packages.sprndm.spr_u2531__u201C_((java.lang.Object)(recoveredValue4)))));
         return (java.security.cert.Certificate)(recoveredValue8);
      } else {
         com.spire.presentation.packages.sprco recoveredValue9 = ((com.spire.presentation.packages.sprszm)(recoveredValue4)).spr_u2026__u222B_((int)(0));
         boolean recoveredValue10 = (recoveredValue9 instanceof com.spire.presentation.packages.sprlem);
         if ((recoveredValue10 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprzth recoveredValue13 = new com.spire.presentation.packages.sprzth((com.spire.presentation.packages.sprndm)((com.spire.presentation.packages.sprndm.spr_u2531__u201C_((java.lang.Object)(recoveredValue4)))));
            return (java.security.cert.Certificate)(recoveredValue13);
         } else {
            com.spire.presentation.packages.sprco recoveredValue14 = ((com.spire.presentation.packages.sprszm)(recoveredValue4)).spr_u2026__u222B_((int)(0));
            com.spire.presentation.packages.sprlem recoveredValue15 = com.spire.presentation.packages.sprdl.spr_u2326_;
            boolean recoveredValue16 = ((java.lang.Object)(recoveredValue14)).equals((java.lang.Object)(recoveredValue15));
            if ((recoveredValue16 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprzth recoveredValue19 = new com.spire.presentation.packages.sprzth((com.spire.presentation.packages.sprndm)((com.spire.presentation.packages.sprndm.spr_u2531__u201C_((java.lang.Object)(recoveredValue4)))));
               return (java.security.cert.Certificate)(recoveredValue19);
            } else {
               com.spire.presentation.packages.sprqyl recoveredValue24 = new com.spire.presentation.packages.sprqyl((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(((com.spire.presentation.packages.sprnvm)((((com.spire.presentation.packages.sprszm)(recoveredValue4)).spr_u2026__u222B_((int)(1)))))), (boolean)(((1 & 1) != 0))))));
               com.spire.presentation.packages.spridn recoveredValue25 = ((com.spire.presentation.packages.sprqyl)(recoveredValue24)).spr_u233B__u2021_();
               ((com.spire.presentation.packages.sprfoh)(this)).spr_u2031_ = recoveredValue25;
               java.security.cert.Certificate recoveredValue26 = this.spr_u2023__uFEFF__u2014_();
               return (java.security.cert.Certificate)(recoveredValue26);
            }
         }
      }
   }
}
