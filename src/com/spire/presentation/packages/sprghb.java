package com.spire.presentation.packages;

import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;

public class sprghb {
   private sprhn spr_u2020_ = new sprkvd();
   private sprtzd spr_u2026_;
   private sprtzd spr_u203C_;
   private SecureRandom spr_u201D_;
   private sprba spr_u2031_ = sprsya.spr_u201D_;

   public sprghb(sprtzd sprtzd) {
      if (this.spr_u203B__u203B_/* $VF was: spr※※ */(sprtzd)) {
         this.spr_u203C_ = sprtzd;
         this.spr_u2026_ = sprtzd;
      } else {
         this.spr_u203C_ = sprm.spr_u2524_;
         this.spr_u2026_ = sprtzd;
      }
   }

   public sproa spr_u2513_/* $VF was: spr┓ */(char[] achar) throws sprfya {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new SecureRandom();
      }

      byte[] abyte1 = new byte[20];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u201D_.nextBytes(abyte);

      try {
         Cipher cipher;
         sprije sprije;
         if (this.spr_u203C_.spr_uFE3B__u21C7_/* $VF was: spr︻⇇ */(sprm.spr_u2525_)) {
            PBEKeySpec pbekeyspec = new PBEKeySpec(achar);
            SecretKeyFactory secretkeyfactory = this.spr_u2020_.spr_u25CD__uFEFF__u2014_/* $VF was: spr◍﻿— */(this.spr_u203C_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
            PBEParameterSpec pbeparameterspec = new PBEParameterSpec(abyte, 1024);
            SecretKey secretkey = secretkeyfactory.generateSecret(pbekeyspec);
            (cipher = this.spr_u2020_.spr_u2121_/* $VF was: spr℡ */(this.spr_u203C_.spr_u2539__u2018_/* $VF was: spr┹‘ */())).init(1, secretkey, pbeparameterspec);
            sprije = new sprije(this.spr_u203C_, new sprfbe(abyte, 1024));
         } else {
            if (!this.spr_u203C_.equals(sprm.spr_u2524_)) {
               throw new sprfya(sprqlfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("AqFzWpSq]lQ{\u0014~Xx[m]k\\r"));
            }

            SecretKey secretkey1 = this.spr_u2020_
               .spr_u25CD__uFEFF__u2014_/* $VF was: spr◍﻿— */(sprm.spr_u2510_.spr_u2539__u2018_/* $VF was: spr┹‘ */())
               .generateSecret(new PBEKeySpec(achar, abyte, 1024, this.spr_u2031_.spr_u250E_/* $VF was: spr┎ */(new sprije(this.spr_u2026_))));
            (cipher = this.spr_u2020_.spr_u2121_/* $VF was: spr℡ */(this.spr_u2026_.spr_u2539__u2018_/* $VF was: spr┹‘ */())).init(1, secretkey1, this.spr_u201D_);
            sprgbe sprgbe = new sprgbe(
               new sprzje(sprm.spr_u2510_, new sprkee(abyte, 1024)), new sprlfe(this.spr_u2026_, sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(cipher.getParameters().getEncoded()))
            );
            sprije = new sprije(this.spr_u203C_, sprgbe);
         }

         return new sprrxa(this, sprije, cipher, achar);
      } catch (Exception exception) {
         throw new sprfya(
            new StringBuilder()
               .insert(0, sprmln.spr_u2156__u201C_/* $VF was: spr⅖“ */("w2c>n9\"(m|a.g=v9\"\u0013w(r)v\u0019l?p%r(m.8|"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 4 << 4 ^ 2 << 2 ^ 3;
      int k1 = (2 ^ 5) << 4 ^ 3;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 3;

      while (i1 >= 0) {
         int j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   public sprghb spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2020_ = new spritd(provider);
      return this;
   }

   public sprghb spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2020_ = new sprrwd(s);
      return this;
   }

   public sprghb spr_u2586__u2042_/* $VF was: spr▆⁂ */(sprba sprba) {
      this.spr_u2031_ = sprba;
      return this;
   }


    public static boolean spr_u25CF__u2042_(com.spire.presentation.packages.sprghb arg0, com.spire.presentation.packages.sprtzd arg1) {
      boolean recoveredValue0 = arg0.spr_u203B__u203B_((com.spire.presentation.packages.sprtzd)(arg1));
      return recoveredValue0;
   }

   private boolean spr_u203B__u203B_(com.spire.presentation.packages.sprtzd arg0) {
      com.spire.presentation.packages.sprtzd recoveredValue0 = com.spire.presentation.packages.sprm.spr_u2525_;
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprtzd)(arg0)).spr_uFE3B__u21C7_((com.spire.presentation.packages.sprtzd)(recoveredValue0));
      if ((recoveredValue1 ? 1 : 0) != 0) {
         return ((1 & 1) != 0);
      } else {
         com.spire.presentation.packages.sprtzd recoveredValue2 = com.spire.presentation.packages.sprfm.spr_u201C_;
         boolean recoveredValue3 = ((com.spire.presentation.packages.sprtzd)(arg0)).spr_uFE3B__u21C7_((com.spire.presentation.packages.sprtzd)(recoveredValue2));
         if ((recoveredValue3 ? 1 : 0) != 0) {
            return ((1 & 1) != 0);
         } else {
            com.spire.presentation.packages.sprtzd recoveredValue4 = com.spire.presentation.packages.sprfm.spr_u2020_;
            boolean recoveredValue5 = ((com.spire.presentation.packages.sprtzd)(arg0)).spr_uFE3B__u21C7_((com.spire.presentation.packages.sprtzd)(recoveredValue4));
            if ((recoveredValue5 ? 1 : 0) == 0) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         }
      }
   }
}
