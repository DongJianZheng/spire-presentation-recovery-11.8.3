package com.spire.presentation.packages;

import java.io.BufferedInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;

public class sprrjb extends sprlmb {
   private InputStream spr_u2031_ = null;

   @Override
   public Object spr_u2243__u2031_/* $VF was: spr≃‱ */() throws sprpna {
      try {
         this.spr_u2031_.mark(10);
         if (this.spr_u2031_.read() == -1) {
            return null;
         }

         this.spr_u2031_.reset();
         return this.spr_u322E__u20DE__u2030_/* $VF was: spr㈮⃞‰ */(this.spr_u2031_);
      } catch (Exception exception) {
         throw new sprpna(exception.toString(), exception);
      }
   }

   @Override
   public Collection spr_u201D__u2030_/* $VF was: spr”‰ */() throws sprpna {
      ArrayList arraylist = new ArrayList();
      sprrjb sprrjb = this;

      sprava sprava;
      while ((sprava = (sprava)sprrjb.spr_u2243__u2031_/* $VF was: spr≃‱ */()) != null) {
         sprrjb = this;
         arraylist.add(sprava);
      }

      return arraylist;
   }

   @Override
   public void spr_u2514__u2030_/* $VF was: spr└‰ */(InputStream inputstream) {
      this.spr_u2031_ = inputstream;
      if (!this.spr_u2031_.markSupported()) {
         this.spr_u2031_ = new BufferedInputStream(this.spr_u2031_);
      }
   }

   private com.spire.presentation.packages.sprava spr_u322E__u20DE__u2030_(java.io.InputStream arg0) throws java.io.IOException, java.security.cert.CertificateParsingException {
      com.spire.presentation.packages.sprgle recoveredValue1 = new com.spire.presentation.packages.sprgle((java.io.InputStream)(arg0));
      com.spire.presentation.packages.sprvva recoveredValue2 = ((com.spire.presentation.packages.sprgle)(recoveredValue1)).spr_u2500__uFEFF__u2014_();
      com.spire.presentation.packages.sprbne recoveredValue3 = (com.spire.presentation.packages.sprbne)(recoveredValue2);
      com.spire.presentation.packages.sprrae recoveredValue4 = com.spire.presentation.packages.sprrae.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
      com.spire.presentation.packages.sprrae recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprava recoveredValue7 = new com.spire.presentation.packages.sprava((com.spire.presentation.packages.sprrae)(recoveredValue5));
      return (com.spire.presentation.packages.sprava)(recoveredValue7);
   }
}
