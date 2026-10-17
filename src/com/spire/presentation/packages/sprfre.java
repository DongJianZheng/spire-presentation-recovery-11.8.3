package com.spire.presentation.packages;


import com.spire.presentation.packages.sprese;
import com.spire.presentation.packages.sprfwe;
import com.spire.presentation.packages.sprgxha;
import com.spire.presentation.packages.sprhym;
import com.spire.presentation.packages.spriue;
import com.spire.presentation.packages.sprjth;
import com.spire.presentation.packages.sprpe;
import com.spire.presentation.packages.sprque;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.util.Collection;

public class sprfre implements sprpe {
   private Provider spr_u201D_;
   private sprjth spr_u2031_;

   @Override
   public Object spr_u00A7_/* $VF was: spr§ */() throws sprese {
      return this.spr_u2031_.spr_u2243__u2031_/* $VF was: spr≃‱ */();
   }

   public void spr_u252F__uFEFF__u2014_/* $VF was: spr┯﻿— */(byte[] abyte) {
      this.spr_u2031_.spr_u2514__u2030_/* $VF was: spr└‰ */(new ByteArrayInputStream(abyte));
   }

   public static sprfre spr_u25A0__u2019_/* $VF was: spr■’ */(String s, Provider provider) throws sprfwe {
      try {
         return spr_u250F__u222C_/* $VF was: spr┏∬ */(
            spriue.spr_u25A9__u201C_/* $VF was: spr▩“ */(sprgxha.spr_u2156__u201C_/* $VF was: spr⅖“ */("$)L%/h\u000ey\u001dq,}\u000eo\u0019n"), s, provider)
         );
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new sprfwe(nosuchalgorithmexception.getMessage());
      }
   }

   public void spr_u2584__u2019_/* $VF was: spr▄’ */(InputStream inputstream) {
      this.spr_u2031_.spr_u2514__u2030_/* $VF was: spr└‰ */(inputstream);
   }

   public static sprfre spr_u25CD__u201C_/* $VF was: spr◍“ */(String s, String s1) throws sprfwe, NoSuchProviderException {
      return spr_u25A0__u2019_/* $VF was: spr■’ */(s, spriue.spr_u252C__u201C_/* $VF was: spr┬“ */(s1));
   }

   @Override
   public Collection spr_uFEFF__u2014_/* $VF was: spr﻿— */() throws sprese {
      return this.spr_u2031_.spr_u201D__u2030_/* $VF was: spr”‰ */();
   }

   public static sprfre spr_u2544__u201C_/* $VF was: spr╄“ */(String s) throws sprfwe {
      try {
         return spr_u250F__u222C_/* $VF was: spr┏∬ */(spriue.spr_u2517__u201C_/* $VF was: spr┗“ */(sprhym.spr_u2156__u201C_/* $VF was: spr⅖“ */("0lX`;-\u001a<\t488\u001a*\r+"), s));
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new sprfwe(nosuchalgorithmexception.getMessage());
      }
   }

   public Provider spr_u250F__u201C_/* $VF was: spr┏“ */() {
      return this.spr_u201D_;
   }

   private static /* synthetic */ sprfre spr_u250F__u222C_(sprque arg0) {
        sprjth sprjth2 = (sprjth)arg0.spr_u2541__u201C_();
        return new sprfre(arg0.spr_u250F__u201C_(), sprjth2);
    }

   private sprfre(java.security.Provider arg0, com.spire.presentation.packages.sprjth arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
   }
}
