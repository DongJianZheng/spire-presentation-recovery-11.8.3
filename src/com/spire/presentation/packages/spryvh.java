package com.spire.presentation.packages;

import java.io.IOException;

import java.io.BufferedInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;

public class spryvh extends sprjth {
   private InputStream spr_u2026_;
   private spridn spr_u203C_ = null;
   private int spr_u201D_ = 0;
   private static final sprcrh spr_u2031_ = new sprcrh("ATTRIBUTE CERTIFICATE");

   @Override
   public Object spr_u2243__u2031_/* $VF was: spr≃‱ */() throws sprese {
      try {
         if (this.spr_u203C_ != null) {
            if (this.spr_u201D_ != this.spr_u203C_.spr_u2339_/* $VF was: spr⌹ */()) {
               return this.spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */();
            }

            this.spr_u203C_ = null;
            this.spr_u201D_ = 0;
            return null;
         } else {
            this.spr_u2026_.mark(10);
            int i;
            if ((i = this.spr_u2026_.read()) == -1) {
               return null;
            } else if (i != 48) {
               this.spr_u2026_.reset();
               return this.spr_u251B__u2030_/* $VF was: spr┛‰ */(this.spr_u2026_);
            } else {
               this.spr_u2026_.reset();
               return this.spr_u2520__u2030_/* $VF was: spr┠‰ */(this.spr_u2026_);
            }
         }
      } catch (Exception exception) {
         throw new sprese(exception.toString(), exception);
      }
   }

   @Override
   public Collection spr_u201D__u2030_/* $VF was: spr”‰ */() throws sprese {
      ArrayList arraylist = new ArrayList();
      spryvh spryvh = this;

      sprbd sprbd;
      while ((sprbd = (sprbd)spryvh.spr_u2243__u2031_/* $VF was: spr≃‱ */()) != null) {
         spryvh = this;
         arraylist.add(sprbd);
      }

      return arraylist;
   }

   @Override
   public void spr_u2514__u2030_/* $VF was: spr└‰ */(InputStream inputstream) {
      this.spr_u2026_ = inputstream;
      this.spr_u203C_ = null;
      this.spr_u201D_ = 0;
      if (!this.spr_u2026_.markSupported()) {
         this.spr_u2026_ = new BufferedInputStream(this.spr_u2026_);
      }
   }

   public spryvh() {
      this.spr_u2026_ = null;
   }


       private /* synthetic */ sprbd spr_u2023__uFEFF__u2014_() throws IOException {
        block2: {
            if (this.spr_u203C_ != null) {
                sprco sprco2;
                do {
                    spryvh spryvh2 = this;
                    if (spryvh2.spr_u201D_ >= spryvh2.spr_u203C_.spr_u2339_()) break block2;
                } while (!((sprco2 = this.spr_u203C_.spr_u2026__u222B_(this.spr_u201D_++)) instanceof sprnvm) || ((sprnvm)sprco2).spr_u2502__uFEFF__u2014_() != 2);
                return new sprkle(sprszm.spr_u250B__u222D_((sprnvm)sprco2, false).spr_u2018_());
            }
        }
        return null;
    }

   private com.spire.presentation.packages.sprbd spr_u251B__u2030_(java.io.InputStream arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprcrh recoveredValue0 = com.spire.presentation.packages.spryvh.spr_u2031_;
      com.spire.presentation.packages.sprszm recoveredValue1 = ((com.spire.presentation.packages.sprcrh)(recoveredValue0)).spr_u2022__u2030_((java.io.InputStream)(arg0));
      com.spire.presentation.packages.sprszm recoveredValue2 = recoveredValue1;
      if (recoveredValue1 == null) {
         return (com.spire.presentation.packages.sprbd)(null);
      } else {
         com.spire.presentation.packages.sprkle recoveredValue5 = new com.spire.presentation.packages.sprkle((byte[])((((com.spire.presentation.packages.sprszm)(recoveredValue2)).spr_u2018_())));
         return (com.spire.presentation.packages.sprbd)(recoveredValue5);
      }
   }

   private com.spire.presentation.packages.sprbd spr_u2520__u2030_(java.io.InputStream arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprrzm recoveredValue1 = new com.spire.presentation.packages.sprrzm((java.io.InputStream)(arg0));
      com.spire.presentation.packages.sprxgf recoveredValue2 = ((com.spire.presentation.packages.sprrzm)(recoveredValue1)).spr_u2500__uFEFF__u2014_();
      com.spire.presentation.packages.sprszm recoveredValue3 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      com.spire.presentation.packages.sprszm recoveredValue4 = recoveredValue3;
      int recoveredValue5 = ((com.spire.presentation.packages.sprszm)(recoveredValue3)).spr_u2339_();
      if (recoveredValue5 <= 1) {
         com.spire.presentation.packages.sprkle recoveredValue8 = new com.spire.presentation.packages.sprkle((byte[])((((com.spire.presentation.packages.sprszm)(recoveredValue4)).spr_u2018_())));
         return (com.spire.presentation.packages.sprbd)(recoveredValue8);
      } else {
         com.spire.presentation.packages.sprco recoveredValue9 = ((com.spire.presentation.packages.sprszm)(recoveredValue4)).spr_u2026__u222B_((int)(0));
         boolean recoveredValue10 = (recoveredValue9 instanceof com.spire.presentation.packages.sprlem);
         if ((recoveredValue10 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprkle recoveredValue13 = new com.spire.presentation.packages.sprkle((byte[])((((com.spire.presentation.packages.sprszm)(recoveredValue4)).spr_u2018_())));
            return (com.spire.presentation.packages.sprbd)(recoveredValue13);
         } else {
            com.spire.presentation.packages.sprco recoveredValue14 = ((com.spire.presentation.packages.sprszm)(recoveredValue4)).spr_u2026__u222B_((int)(0));
            com.spire.presentation.packages.sprlem recoveredValue15 = com.spire.presentation.packages.sprdl.spr_u2326_;
            boolean recoveredValue16 = ((java.lang.Object)(recoveredValue14)).equals((java.lang.Object)(recoveredValue15));
            if ((recoveredValue16 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprkle recoveredValue19 = new com.spire.presentation.packages.sprkle((byte[])((((com.spire.presentation.packages.sprszm)(recoveredValue4)).spr_u2018_())));
               return (com.spire.presentation.packages.sprbd)(recoveredValue19);
            } else {
               com.spire.presentation.packages.sprqyl recoveredValue24 = new com.spire.presentation.packages.sprqyl((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(((com.spire.presentation.packages.sprnvm)((((com.spire.presentation.packages.sprszm)(recoveredValue4)).spr_u2026__u222B_((int)(1)))))), (boolean)(((1 & 1) != 0))))));
               com.spire.presentation.packages.spridn recoveredValue25 = ((com.spire.presentation.packages.sprqyl)(recoveredValue24)).spr_u233B__u2021_();
               ((com.spire.presentation.packages.spryvh)(this)).spr_u203C_ = recoveredValue25;
               com.spire.presentation.packages.sprbd recoveredValue26 = this.spr_u2023__uFEFF__u2014_();
               return (com.spire.presentation.packages.sprbd)(recoveredValue26);
            }
         }
      }
   }
}
