package com.spire.presentation.packages;

import java.io.BufferedInputStream;
import java.io.InputStream;
import java.security.cert.CRL;
import java.util.ArrayList;
import java.util.Collection;

public class sprivh extends sprjth {
   private InputStream spr_u2026_;
   private static final sprcrh spr_u203C_ = new sprcrh(sprywh.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y\u0015V"));
   private int spr_u201D_;
   private spridn spr_u2031_ = null;

   @Override
   public void spr_u2514__u2030_/* $VF was: spr└‰ */(InputStream inputstream) {
      this.spr_u2026_ = inputstream;
      this.spr_u2031_ = null;
      this.spr_u201D_ = 0;
      if (!this.spr_u2026_.markSupported()) {
         this.spr_u2026_ = new BufferedInputStream(this.spr_u2026_);
      }
   }

   public sprivh() {
      this.spr_u201D_ = 0;
      this.spr_u2026_ = null;
   }

   @Override
   public java.lang.Object spr_u2243__u2031_() throws com.spire.presentation.packages.sprese {
      try {
         com.spire.presentation.packages.spridn recoveredValue0 = ((com.spire.presentation.packages.sprivh)(this)).spr_u2031_;
         if (!(recoveredValue0 == null)) {
            int recoveredValue1 = ((com.spire.presentation.packages.sprivh)(this)).spr_u201D_;
            com.spire.presentation.packages.spridn recoveredValue2 = ((com.spire.presentation.packages.sprivh)(this)).spr_u2031_;
            int recoveredValue3 = ((com.spire.presentation.packages.spridn)(recoveredValue2)).spr_u2339_();
            if (!(recoveredValue1 == recoveredValue3)) {
               java.security.cert.CRL recoveredValue4 = this.spr_u2515__u2030_();
               return (java.lang.Object)(recoveredValue4);
            }
            ((com.spire.presentation.packages.sprivh)(this)).spr_u2031_ = null;
            ((com.spire.presentation.packages.sprivh)(this)).spr_u201D_ = 0;
            return (java.lang.Object)(null);
         }
         java.io.InputStream recoveredValue5 = ((com.spire.presentation.packages.sprivh)(this)).spr_u2026_;
         ((java.io.InputStream)(recoveredValue5)).mark((int)(10));
         java.io.InputStream recoveredValue6 = ((com.spire.presentation.packages.sprivh)(this)).spr_u2026_;
         int recoveredValue7 = ((java.io.InputStream)(recoveredValue6)).read();
         int recoveredValue8 = recoveredValue7;
         if (!(recoveredValue7 != -1)) {
            return (java.lang.Object)(null);
         }
         if (!(recoveredValue8 == 48)) {
            java.io.InputStream recoveredValue9 = ((com.spire.presentation.packages.sprivh)(this)).spr_u2026_;
            ((java.io.InputStream)(recoveredValue9)).reset();
            java.io.InputStream recoveredValue10 = ((com.spire.presentation.packages.sprivh)(this)).spr_u2026_;
            java.security.cert.CRL recoveredValue11 = this.spr_u00AC__u2031_((java.io.InputStream)(recoveredValue10));
            return (java.lang.Object)(recoveredValue11);
         }
         java.io.InputStream recoveredValue12 = ((com.spire.presentation.packages.sprivh)(this)).spr_u2026_;
         ((java.io.InputStream)(recoveredValue12)).reset();
         java.io.InputStream recoveredValue13 = ((com.spire.presentation.packages.sprivh)(this)).spr_u2026_;
         java.security.cert.CRL recoveredValue14 = this.spr_u233E__u2030_((java.io.InputStream)(recoveredValue13));
         return (java.lang.Object)(recoveredValue14);
      } catch (java.lang.Exception recoveredValue15) {
         com.spire.presentation.packages.sprese recoveredValue18 = new com.spire.presentation.packages.sprese((java.lang.String)((((java.lang.Exception)(recoveredValue15)).toString())), (java.lang.Throwable)(recoveredValue15));
         throw recoveredValue18;
      }
   }

   @Override
   public Collection spr_u201D__u2030_/* $VF was: spr”‰ */() throws sprese {
      ArrayList arraylist = new ArrayList();
      sprivh sprivh = this;

      CRL crl;
      while ((crl = (CRL)sprivh.spr_u2243__u2031_/* $VF was: spr≃‱ */()) != null) {
         sprivh = this;
         arraylist.add(crl);
      }

      return arraylist;
   }

   private java.security.cert.CRL spr_u00AC__u2031_(java.io.InputStream arg0) throws java.io.IOException, java.security.cert.CRLException {
      com.spire.presentation.packages.sprcrh recoveredValue0 = com.spire.presentation.packages.sprivh.spr_u203C_;
      com.spire.presentation.packages.sprszm recoveredValue1 = ((com.spire.presentation.packages.sprcrh)(recoveredValue0)).spr_u2022__u2030_((java.io.InputStream)(arg0));
      com.spire.presentation.packages.sprszm recoveredValue2 = recoveredValue1;
      if (recoveredValue1 == null) {
         return (java.security.cert.CRL)(null);
      } else {
         com.spire.presentation.packages.sprhyh recoveredValue5 = new com.spire.presentation.packages.sprhyh((com.spire.presentation.packages.sprffm)((com.spire.presentation.packages.sprffm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2)))));
         return (java.security.cert.CRL)(recoveredValue5);
      }
   }

   private java.security.cert.CRL spr_u233E__u2030_(java.io.InputStream arg0) throws java.io.IOException, java.security.cert.CRLException {
      com.spire.presentation.packages.sprrzm recoveredValue1 = new com.spire.presentation.packages.sprrzm((java.io.InputStream)(arg0));
      com.spire.presentation.packages.sprxgf recoveredValue2 = ((com.spire.presentation.packages.sprrzm)(recoveredValue1)).spr_u2500__uFEFF__u2014_();
      com.spire.presentation.packages.sprszm recoveredValue3 = (com.spire.presentation.packages.sprszm)(recoveredValue2);
      com.spire.presentation.packages.sprszm recoveredValue4 = recoveredValue3;
      int recoveredValue5 = ((com.spire.presentation.packages.sprszm)(recoveredValue3)).spr_u2339_();
      if (recoveredValue5 <= 1) {
         com.spire.presentation.packages.sprhyh recoveredValue8 = new com.spire.presentation.packages.sprhyh((com.spire.presentation.packages.sprffm)((com.spire.presentation.packages.sprffm.spr_u2531__u201C_((java.lang.Object)(recoveredValue4)))));
         return (java.security.cert.CRL)(recoveredValue8);
      } else {
         com.spire.presentation.packages.sprco recoveredValue9 = ((com.spire.presentation.packages.sprszm)(recoveredValue4)).spr_u2026__u222B_((int)(0));
         boolean recoveredValue10 = (recoveredValue9 instanceof com.spire.presentation.packages.sprlem);
         if ((recoveredValue10 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprhyh recoveredValue13 = new com.spire.presentation.packages.sprhyh((com.spire.presentation.packages.sprffm)((com.spire.presentation.packages.sprffm.spr_u2531__u201C_((java.lang.Object)(recoveredValue4)))));
            return (java.security.cert.CRL)(recoveredValue13);
         } else {
            com.spire.presentation.packages.sprco recoveredValue14 = ((com.spire.presentation.packages.sprszm)(recoveredValue4)).spr_u2026__u222B_((int)(0));
            com.spire.presentation.packages.sprlem recoveredValue15 = com.spire.presentation.packages.sprdl.spr_u2326_;
            boolean recoveredValue16 = ((java.lang.Object)(recoveredValue14)).equals((java.lang.Object)(recoveredValue15));
            if ((recoveredValue16 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprhyh recoveredValue19 = new com.spire.presentation.packages.sprhyh((com.spire.presentation.packages.sprffm)((com.spire.presentation.packages.sprffm.spr_u2531__u201C_((java.lang.Object)(recoveredValue4)))));
               return (java.security.cert.CRL)(recoveredValue19);
            } else {
               com.spire.presentation.packages.sprqyl recoveredValue24 = new com.spire.presentation.packages.sprqyl((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(((com.spire.presentation.packages.sprnvm)((((com.spire.presentation.packages.sprszm)(recoveredValue4)).spr_u2026__u222B_((int)(1)))))), (boolean)(((1 & 1) != 0))))));
               com.spire.presentation.packages.spridn recoveredValue25 = ((com.spire.presentation.packages.sprqyl)(recoveredValue24)).spr_u2121__u201D_();
               ((com.spire.presentation.packages.sprivh)(this)).spr_u2031_ = recoveredValue25;
               java.security.cert.CRL recoveredValue26 = this.spr_u2515__u2030_();
               return (java.security.cert.CRL)(recoveredValue26);
            }
         }
      }
   }

   private java.security.cert.CRL spr_u2515__u2030_() throws java.security.cert.CRLException {
      com.spire.presentation.packages.spridn recoveredValue0 = ((com.spire.presentation.packages.sprivh)(this)).spr_u2031_;
      if (recoveredValue0 == null) {
         return (java.security.cert.CRL)(null);
      } else {
         int recoveredValue1 = ((com.spire.presentation.packages.sprivh)(this)).spr_u201D_;
         com.spire.presentation.packages.spridn recoveredValue2 = ((com.spire.presentation.packages.sprivh)(this)).spr_u2031_;
         int recoveredValue3 = ((com.spire.presentation.packages.spridn)(recoveredValue2)).spr_u2339_();
         if (!(recoveredValue1 < recoveredValue3)) {
            return (java.security.cert.CRL)(null);
         }
         com.spire.presentation.packages.spridn recoveredValue5;
         int recoveredValue6;
         int recoveredValue7;
         com.spire.presentation.packages.sprco recoveredValue8;
         com.spire.presentation.packages.sprffm recoveredValue9;
         com.spire.presentation.packages.sprhyh recoveredValue10 = new com.spire.presentation.packages.sprhyh((switch (0) { default -> {
            recoveredValue5 = ((com.spire.presentation.packages.sprivh)(this)).spr_u2031_;
            recoveredValue6 = ((com.spire.presentation.packages.sprivh)(this)).spr_u201D_;
            recoveredValue7 = (recoveredValue6 + 1);
            ((com.spire.presentation.packages.sprivh)(this)).spr_u201D_ = recoveredValue7;
            recoveredValue8 = ((com.spire.presentation.packages.spridn)(recoveredValue5)).spr_u2026__u222B_((int)(recoveredValue6));
            recoveredValue9 = com.spire.presentation.packages.sprffm.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
            yield (com.spire.presentation.packages.sprffm)(recoveredValue9);
         } }));
         return (java.security.cert.CRL)(recoveredValue10);
      }
   }
}
