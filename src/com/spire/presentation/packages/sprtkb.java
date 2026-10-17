package com.spire.presentation.packages;

import java.io.IOException;

import java.io.BufferedInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;

public class sprtkb extends sprlmb {
   private static final sprjmb spr_u2026_ = new sprjmb("ATTRIBUTE CERTIFICATE");
   private sprere spr_u203C_ = null;
   private int spr_u201D_ = 0;
   private InputStream spr_u2031_ = null;

   @Override
   public void spr_u2514__u2030_/* $VF was: spr└‰ */(InputStream inputstream) {
      this.spr_u2031_ = inputstream;
      this.spr_u203C_ = null;
      this.spr_u201D_ = 0;
      if (!this.spr_u2031_.markSupported()) {
         this.spr_u2031_ = new BufferedInputStream(this.spr_u2031_);
      }
   }

   @Override
   public Object spr_u2243__u2031_/* $VF was: spr≃‱ */() throws sprpna {
      try {
         if (this.spr_u203C_ != null) {
            if (this.spr_u201D_ != this.spr_u203C_.spr_u2339_/* $VF was: spr⌹ */()) {
               return this.spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */();
            }

            this.spr_u203C_ = null;
            this.spr_u201D_ = 0;
            return null;
         } else {
            this.spr_u2031_.mark(10);
            int i;
            if ((i = this.spr_u2031_.read()) == -1) {
               return null;
            } else if (i != 48) {
               this.spr_u2031_.reset();
               return this.spr_u251B__u2030_/* $VF was: spr┛‰ */(this.spr_u2031_);
            } else {
               this.spr_u2031_.reset();
               return this.spr_u2520__u2030_/* $VF was: spr┠‰ */(this.spr_u2031_);
            }
         }
      } catch (Exception exception) {
         throw new sprpna(exception.toString(), exception);
      }
   }

   @Override
   public Collection spr_u201D__u2030_/* $VF was: spr”‰ */() throws sprpna {
      ArrayList arraylist = new ArrayList();
      sprtkb sprtkb = this;

      sprz sprz;
      while ((sprz = (sprz)sprtkb.spr_u2243__u2031_/* $VF was: spr≃‱ */()) != null) {
         sprtkb = this;
         arraylist.add(sprz);
      }

      return arraylist;
   }


       private /* synthetic */ sprz spr_u2023__uFEFF__u2014_() throws IOException {
        block2: {
            if (this.spr_u203C_ != null) {
                spra spra2;
                do {
                    sprtkb sprtkb2 = this;
                    if (sprtkb2.spr_u201D_ >= sprtkb2.spr_u203C_.spr_u2339_()) break block2;
                } while (!((spra2 = this.spr_u203C_.spr_u2026__u222B_(this.spr_u201D_++)) instanceof spryte) || ((spryte)spra2).spr_u2502__uFEFF__u2014_() != 2);
                return new sprfra(sprbne.spr_u2516__u201C_((spryte)spra2, false).spr_u2018_());
            }
        }
        return null;
    }

   private com.spire.presentation.packages.sprz spr_u251B__u2030_(java.io.InputStream arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprjmb recoveredValue0 = com.spire.presentation.packages.sprtkb.spr_u2026_;
      com.spire.presentation.packages.sprbne recoveredValue1 = ((com.spire.presentation.packages.sprjmb)(recoveredValue0)).spr_u2022__u2030_((java.io.InputStream)(arg0));
      com.spire.presentation.packages.sprbne recoveredValue2 = recoveredValue1;
      if (recoveredValue1 == null) {
         return (com.spire.presentation.packages.sprz)(null);
      } else {
         com.spire.presentation.packages.sprfra recoveredValue5 = new com.spire.presentation.packages.sprfra((byte[])((((com.spire.presentation.packages.sprbne)(recoveredValue2)).spr_u2018_())));
         return (com.spire.presentation.packages.sprz)(recoveredValue5);
      }
   }

   private com.spire.presentation.packages.sprz spr_u2520__u2030_(java.io.InputStream arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprgle recoveredValue1 = new com.spire.presentation.packages.sprgle((java.io.InputStream)(arg0));
      com.spire.presentation.packages.sprvva recoveredValue2 = ((com.spire.presentation.packages.sprgle)(recoveredValue1)).spr_u2500__uFEFF__u2014_();
      com.spire.presentation.packages.sprbne recoveredValue3 = (com.spire.presentation.packages.sprbne)(recoveredValue2);
      com.spire.presentation.packages.sprbne recoveredValue4 = recoveredValue3;
      int recoveredValue5 = ((com.spire.presentation.packages.sprbne)(recoveredValue3)).spr_u2339_();
      if (recoveredValue5 <= 1) {
         com.spire.presentation.packages.sprfra recoveredValue8 = new com.spire.presentation.packages.sprfra((byte[])((((com.spire.presentation.packages.sprbne)(recoveredValue4)).spr_u2018_())));
         return (com.spire.presentation.packages.sprz)(recoveredValue8);
      } else {
         com.spire.presentation.packages.spra recoveredValue9 = ((com.spire.presentation.packages.sprbne)(recoveredValue4)).spr_u2026__u222B_((int)(0));
         boolean recoveredValue10 = (recoveredValue9 instanceof com.spire.presentation.packages.sprtzd);
         if ((recoveredValue10 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprfra recoveredValue13 = new com.spire.presentation.packages.sprfra((byte[])((((com.spire.presentation.packages.sprbne)(recoveredValue4)).spr_u2018_())));
            return (com.spire.presentation.packages.sprz)(recoveredValue13);
         } else {
            com.spire.presentation.packages.spra recoveredValue14 = ((com.spire.presentation.packages.sprbne)(recoveredValue4)).spr_u2026__u222B_((int)(0));
            com.spire.presentation.packages.sprtzd recoveredValue15 = com.spire.presentation.packages.sprm.spr_u2500_;
            boolean recoveredValue16 = ((java.lang.Object)(recoveredValue14)).equals((java.lang.Object)(recoveredValue15));
            if ((recoveredValue16 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprfra recoveredValue19 = new com.spire.presentation.packages.sprfra((byte[])((((com.spire.presentation.packages.sprbne)(recoveredValue4)).spr_u2018_())));
               return (com.spire.presentation.packages.sprz)(recoveredValue19);
            } else {
               com.spire.presentation.packages.sprozd recoveredValue24 = new com.spire.presentation.packages.sprozd((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(((com.spire.presentation.packages.spryte)((((com.spire.presentation.packages.sprbne)(recoveredValue4)).spr_u2026__u222B_((int)(1)))))), (boolean)(((1 & 1) != 0))))));
               com.spire.presentation.packages.sprere recoveredValue25 = ((com.spire.presentation.packages.sprozd)(recoveredValue24)).spr_u233B__u2021_();
               ((com.spire.presentation.packages.sprtkb)(this)).spr_u203C_ = recoveredValue25;
               com.spire.presentation.packages.sprz recoveredValue26 = this.spr_u2023__uFEFF__u2014_();
               return (com.spire.presentation.packages.sprz)(recoveredValue26);
            }
         }
      }
   }
}
