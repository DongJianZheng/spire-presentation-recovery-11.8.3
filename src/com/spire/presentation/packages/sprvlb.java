package com.spire.presentation.packages;

import java.io.BufferedInputStream;
import java.io.InputStream;
import java.security.cert.CRL;
import java.util.ArrayList;
import java.util.Collection;

public class sprvlb extends sprlmb {
   private static final sprjmb spr_u2026_ = new sprjmb(sprjxl.spr_u2156__u201C_/* $VF was: spr⅖“ */("@3O"));
   private sprere spr_u203C_ = null;
   private int spr_u201D_ = 0;
   private InputStream spr_u2031_ = null;

   @Override
   public Collection spr_u201D__u2030_/* $VF was: spr”‰ */() throws sprpna {
      ArrayList arraylist = new ArrayList();
      sprvlb sprvlb = this;

      CRL crl;
      while ((crl = (CRL)sprvlb.spr_u2243__u2031_/* $VF was: spr≃‱ */()) != null) {
         sprvlb = this;
         arraylist.add(crl);
      }

      return arraylist;
   }

   @Override
   public java.lang.Object spr_u2243__u2031_() throws com.spire.presentation.packages.sprpna {
      try {
         com.spire.presentation.packages.sprere recoveredValue0 = ((com.spire.presentation.packages.sprvlb)(this)).spr_u203C_;
         if (!(recoveredValue0 == null)) {
            int recoveredValue1 = ((com.spire.presentation.packages.sprvlb)(this)).spr_u201D_;
            com.spire.presentation.packages.sprere recoveredValue2 = ((com.spire.presentation.packages.sprvlb)(this)).spr_u203C_;
            int recoveredValue3 = ((com.spire.presentation.packages.sprere)(recoveredValue2)).spr_u2339_();
            if (!(recoveredValue1 == recoveredValue3)) {
               java.security.cert.CRL recoveredValue4 = this.spr_u2515__u2030_();
               return (java.lang.Object)(recoveredValue4);
            }
            ((com.spire.presentation.packages.sprvlb)(this)).spr_u203C_ = null;
            ((com.spire.presentation.packages.sprvlb)(this)).spr_u201D_ = 0;
            return (java.lang.Object)(null);
         }
         java.io.InputStream recoveredValue5 = ((com.spire.presentation.packages.sprvlb)(this)).spr_u2031_;
         ((java.io.InputStream)(recoveredValue5)).mark((int)(10));
         java.io.InputStream recoveredValue6 = ((com.spire.presentation.packages.sprvlb)(this)).spr_u2031_;
         int recoveredValue7 = ((java.io.InputStream)(recoveredValue6)).read();
         int recoveredValue8 = recoveredValue7;
         if (!(recoveredValue7 != -1)) {
            return (java.lang.Object)(null);
         }
         if (!(recoveredValue8 == 48)) {
            java.io.InputStream recoveredValue9 = ((com.spire.presentation.packages.sprvlb)(this)).spr_u2031_;
            ((java.io.InputStream)(recoveredValue9)).reset();
            java.io.InputStream recoveredValue10 = ((com.spire.presentation.packages.sprvlb)(this)).spr_u2031_;
            java.security.cert.CRL recoveredValue11 = this.spr_u00AC__u2031_((java.io.InputStream)(recoveredValue10));
            return (java.lang.Object)(recoveredValue11);
         }
         java.io.InputStream recoveredValue12 = ((com.spire.presentation.packages.sprvlb)(this)).spr_u2031_;
         ((java.io.InputStream)(recoveredValue12)).reset();
         java.io.InputStream recoveredValue13 = ((com.spire.presentation.packages.sprvlb)(this)).spr_u2031_;
         java.security.cert.CRL recoveredValue14 = this.spr_u233E__u2030_((java.io.InputStream)(recoveredValue13));
         return (java.lang.Object)(recoveredValue14);
      } catch (java.lang.Exception recoveredValue15) {
         com.spire.presentation.packages.sprpna recoveredValue18 = new com.spire.presentation.packages.sprpna((java.lang.String)((((java.lang.Exception)(recoveredValue15)).toString())), (java.lang.Throwable)(recoveredValue15));
         throw recoveredValue18;
      }
   }

   @Override
   public void spr_u2514__u2030_/* $VF was: spr└‰ */(InputStream inputstream) {
      this.spr_u2031_ = inputstream;
      this.spr_u203C_ = null;
      this.spr_u201D_ = 0;
      if (!this.spr_u2031_.markSupported()) {
         this.spr_u2031_ = new BufferedInputStream(this.spr_u2031_);
      }
   }

   private java.security.cert.CRL spr_u00AC__u2031_(java.io.InputStream arg0) throws java.io.IOException, java.security.cert.CRLException {
      com.spire.presentation.packages.sprjmb recoveredValue0 = com.spire.presentation.packages.sprvlb.spr_u2026_;
      com.spire.presentation.packages.sprbne recoveredValue1 = ((com.spire.presentation.packages.sprjmb)(recoveredValue0)).spr_u2022__u2030_((java.io.InputStream)(arg0));
      com.spire.presentation.packages.sprbne recoveredValue2 = recoveredValue1;
      if (recoveredValue1 == null) {
         return (java.security.cert.CRL)(null);
      } else {
         com.spire.presentation.packages.sprgtb recoveredValue5 = new com.spire.presentation.packages.sprgtb((com.spire.presentation.packages.sproje)((com.spire.presentation.packages.sproje.spr_u2531__u201C_((java.lang.Object)(recoveredValue2)))));
         return (java.security.cert.CRL)(recoveredValue5);
      }
   }

   private java.security.cert.CRL spr_u233E__u2030_(java.io.InputStream arg0) throws java.io.IOException, java.security.cert.CRLException {
      com.spire.presentation.packages.sprgle recoveredValue1 = new com.spire.presentation.packages.sprgle((java.io.InputStream)(arg0));
      com.spire.presentation.packages.sprvva recoveredValue2 = ((com.spire.presentation.packages.sprgle)(recoveredValue1)).spr_u2500__uFEFF__u2014_();
      com.spire.presentation.packages.sprbne recoveredValue3 = (com.spire.presentation.packages.sprbne)(recoveredValue2);
      com.spire.presentation.packages.sprbne recoveredValue4 = recoveredValue3;
      int recoveredValue5 = ((com.spire.presentation.packages.sprbne)(recoveredValue3)).spr_u2339_();
      if (recoveredValue5 <= 1) {
         com.spire.presentation.packages.sprgtb recoveredValue8 = new com.spire.presentation.packages.sprgtb((com.spire.presentation.packages.sproje)((com.spire.presentation.packages.sproje.spr_u2531__u201C_((java.lang.Object)(recoveredValue4)))));
         return (java.security.cert.CRL)(recoveredValue8);
      } else {
         com.spire.presentation.packages.spra recoveredValue9 = ((com.spire.presentation.packages.sprbne)(recoveredValue4)).spr_u2026__u222B_((int)(0));
         boolean recoveredValue10 = (recoveredValue9 instanceof com.spire.presentation.packages.sprtzd);
         if ((recoveredValue10 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprgtb recoveredValue13 = new com.spire.presentation.packages.sprgtb((com.spire.presentation.packages.sproje)((com.spire.presentation.packages.sproje.spr_u2531__u201C_((java.lang.Object)(recoveredValue4)))));
            return (java.security.cert.CRL)(recoveredValue13);
         } else {
            com.spire.presentation.packages.spra recoveredValue14 = ((com.spire.presentation.packages.sprbne)(recoveredValue4)).spr_u2026__u222B_((int)(0));
            com.spire.presentation.packages.sprtzd recoveredValue15 = com.spire.presentation.packages.sprm.spr_u2500_;
            boolean recoveredValue16 = ((java.lang.Object)(recoveredValue14)).equals((java.lang.Object)(recoveredValue15));
            if ((recoveredValue16 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprgtb recoveredValue19 = new com.spire.presentation.packages.sprgtb((com.spire.presentation.packages.sproje)((com.spire.presentation.packages.sproje.spr_u2531__u201C_((java.lang.Object)(recoveredValue4)))));
               return (java.security.cert.CRL)(recoveredValue19);
            } else {
               com.spire.presentation.packages.sprozd recoveredValue24 = new com.spire.presentation.packages.sprozd((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(((com.spire.presentation.packages.spryte)((((com.spire.presentation.packages.sprbne)(recoveredValue4)).spr_u2026__u222B_((int)(1)))))), (boolean)(((1 & 1) != 0))))));
               com.spire.presentation.packages.sprere recoveredValue25 = ((com.spire.presentation.packages.sprozd)(recoveredValue24)).spr_u2121__u201D_();
               ((com.spire.presentation.packages.sprvlb)(this)).spr_u203C_ = recoveredValue25;
               java.security.cert.CRL recoveredValue26 = this.spr_u2515__u2030_();
               return (java.security.cert.CRL)(recoveredValue26);
            }
         }
      }
   }

   private java.security.cert.CRL spr_u2515__u2030_() throws java.security.cert.CRLException {
      com.spire.presentation.packages.sprere recoveredValue0 = ((com.spire.presentation.packages.sprvlb)(this)).spr_u203C_;
      if (recoveredValue0 == null) {
         return (java.security.cert.CRL)(null);
      } else {
         int recoveredValue1 = ((com.spire.presentation.packages.sprvlb)(this)).spr_u201D_;
         com.spire.presentation.packages.sprere recoveredValue2 = ((com.spire.presentation.packages.sprvlb)(this)).spr_u203C_;
         int recoveredValue3 = ((com.spire.presentation.packages.sprere)(recoveredValue2)).spr_u2339_();
         if (!(recoveredValue1 < recoveredValue3)) {
            return (java.security.cert.CRL)(null);
         }
         com.spire.presentation.packages.sprere recoveredValue5;
         int recoveredValue6;
         int recoveredValue7;
         com.spire.presentation.packages.spra recoveredValue8;
         com.spire.presentation.packages.sproje recoveredValue9;
         com.spire.presentation.packages.sprgtb recoveredValue10 = new com.spire.presentation.packages.sprgtb((switch (0) { default -> {
            recoveredValue5 = ((com.spire.presentation.packages.sprvlb)(this)).spr_u203C_;
            recoveredValue6 = ((com.spire.presentation.packages.sprvlb)(this)).spr_u201D_;
            recoveredValue7 = (recoveredValue6 + 1);
            ((com.spire.presentation.packages.sprvlb)(this)).spr_u201D_ = recoveredValue7;
            recoveredValue8 = ((com.spire.presentation.packages.sprere)(recoveredValue5)).spr_u2026__u222B_((int)(recoveredValue6));
            recoveredValue9 = com.spire.presentation.packages.sproje.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
            yield (com.spire.presentation.packages.sproje)(recoveredValue9);
         } }));
         return (java.security.cert.CRL)(recoveredValue10);
      }
   }
}
