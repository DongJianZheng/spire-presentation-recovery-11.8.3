package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbra;
import com.spire.presentation.packages.sprjra;
import com.spire.presentation.packages.sprlmb;
import com.spire.presentation.packages.sprnla;
import com.spire.presentation.packages.sprnsc;
import com.spire.presentation.packages.sprpna;
import com.spire.presentation.packages.sprtaca;
import com.spire.presentation.packages.sprv;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.util.Collection;

public class sprtla implements sprv {
   private sprlmb spr_u201D_;
   private Provider spr_u2031_;

   public static sprtla spr_u2544__u201C_/* $VF was: spr╄“ */(String s) throws sprbra {
      try {
         return spr_u251E__u201C_/* $VF was: spr┞“ */(
            sprjra.spr_u2517__u201C_/* $VF was: spr┗“ */(sprnsc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004Pl\\\u000f\u0011.\u0000=\b\f\u0004.\u00169\u0017"), s)
         );
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new sprbra(nosuchalgorithmexception.getMessage());
      }
   }

   public Provider spr_u250F__u201C_/* $VF was: spr┏“ */() {
      return this.spr_u2031_;
   }

   @Override
   public Collection spr_uFEFF__u2014_/* $VF was: spr﻿— */() throws sprpna {
      return this.spr_u201D_.spr_u201D__u2030_/* $VF was: spr”‰ */();
   }

   public static sprtla spr_u25A0__u2019_/* $VF was: spr■’ */(String s, Provider provider) throws sprbra {
      try {
         return spr_u251E__u201C_/* $VF was: spr┞“ */(
            sprjra.spr_u25A9__u201C_/* $VF was: spr▩“ */(sprtaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u0003w\u000f\u0014B5S&[\u0017W5E\"D"), s, provider)
         );
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new sprbra(nosuchalgorithmexception.getMessage());
      }
   }

   public static sprtla spr_u25CD__u201C_/* $VF was: spr◍“ */(String s, String s1) throws sprbra, NoSuchProviderException {
      return spr_u25A0__u2019_/* $VF was: spr■’ */(s, sprjra.spr_u252C__u201C_/* $VF was: spr┬“ */(s1));
   }

   public void spr_u252F__uFEFF__u2014_/* $VF was: spr┯﻿— */(byte[] abyte) {
      this.spr_u201D_.spr_u2514__u2030_/* $VF was: spr└‰ */(new ByteArrayInputStream(abyte));
   }

   @Override
   public Object spr_u00A7_/* $VF was: spr§ */() throws sprpna {
      return this.spr_u201D_.spr_u2243__u2031_/* $VF was: spr≃‱ */();
   }

   public void spr_u2584__u2019_/* $VF was: spr▄’ */(InputStream inputstream) {
      this.spr_u201D_.spr_u2514__u2030_/* $VF was: spr└‰ */(inputstream);
   }

   private static /* synthetic */ sprtla spr_u251E__u201C_(sprnla arg0) {
        sprlmb sprlmb2 = (sprlmb)arg0.spr_u2541__u201C_();
        return new sprtla(arg0.spr_u250F__u201C_(), sprlmb2);
    }

   private sprtla(java.security.Provider arg0, com.spire.presentation.packages.sprlmb arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
   }
}
