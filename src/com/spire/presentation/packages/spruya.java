package com.spire.presentation.packages;

import java.io.IOException;
import java.security.AlgorithmParameterGenerator;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;

public class spruya {
   private Cipher spr_u2013_;
   private AlgorithmParameterGenerator spr_uFEFF__u2014_;
   private SecretKeyFactory spr_u00AC_;
   public static final String spr_uFE3B_ = sprm.spr_u21AE_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   private SecretKey spr_u203B_;
   private char[] spr_u00A7_;
   private sprhn spr_u2046_ = new sprkvd();
   public static final String spr_u2122_ = sprm.spr_u246B_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u2021_ = sprm.spr_u251E_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u2022_ = sprm.spr_u201C_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u00AE_ = sprdg.spr_u2022_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   private AlgorithmParameters spr_u00A9_;
   private sprtzd spr_u2019_;
   public static final String spr_u00B6_ = sprm.spr_u2520_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   private SecureRandom spr_u201C_;
   public static final String spr_u2018_ = sprm.spr_u2513_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u2020_ = sprdg.spr_u224C_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u2026_ = sprm.spr_u2528_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public int spr_u203C_;
   public byte[] spr_u201D_;
   public static final String spr_u2031_ = sprdg.spr_u2019_.spr_u2539__u2018_/* $VF was: spr┹‘ */();

   public spruya(sprtzd sprtzd) {
      this.spr_u2019_ = sprtzd;
      this.spr_u203C_ = 2048;
   }

   public spruya spr_u2509__uFEFF__u2014_/* $VF was: spr┉﻿— */(SecureRandom securerandom) {
      this.spr_u201C_ = securerandom;
      return this;
   }

   public spruya spr_u222E__u203B_/* $VF was: spr∮※ */(char[] achar) {
      this.spr_u00A7_ = achar;
      return this;
   }

   public spruya spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2046_ = new spritd(provider);
      return this;
   }

   public sproa spr_u2535__u2013_/* $VF was: spr┵– */() throws sprfya {
      byte[] abyte = new byte[20];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      if (this.spr_u201C_ == null) {
         this.spr_u201C_ = new SecureRandom();
      }

      this.spr_u201C_.nextBytes(this.spr_u201D_);

      try {
         this.spr_u2013_ = this.spr_u2046_.spr_u2121_/* $VF was: spr℡ */(this.spr_u2019_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
         if (sprgza.spr_u2584__u2042_/* $VF was: spr▄⁂ */(this.spr_u2019_)) {
            this.spr_uFEFF__u2014_ = this.spr_u2046_.spr_u2122_/* $VF was: spr™ */(this.spr_u2019_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
         } else {
            this.spr_u00AC_ = this.spr_u2046_.spr_u25CD__uFEFF__u2014_/* $VF was: spr◍﻿— */(this.spr_u2019_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
         }
      } catch (GeneralSecurityException generalsecurityexception2) {
         throw new sprfya(
            this.spr_u2019_ + sprbfaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"WmM\"XtXkUc[n\\8\u0019") + generalsecurityexception2.getMessage(), generalsecurityexception2
         );
      }

      sprije sprije;
      if (sprgza.spr_u2584__u2042_/* $VF was: spr▄⁂ */(this.spr_u2019_)) {
         this.spr_u00A9_ = this.spr_uFEFF__u2014_.generateParameters();

         try {
            sprzje sprzjex = new sprzje(this.spr_u2019_, sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u00A9_.getEncoded()));
            sprzje sprzjex__local87_20 = new sprzje(sprm.spr_u2510_, new sprkee(this.spr_u201D_, this.spr_u203C_));
            sprlre sprlrexx = new sprlre();
            sprlrexx.spr_u2557__u222B_/* $VF was: spr╗∫ */(sprzjex__local87_20);
            sprlrexx.spr_u2557__u222B_/* $VF was: spr╗∫ */(sprzjex__local87_20);
            sprije = new sprije(sprm.spr_u2524_, sprgbe.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprpse(sprlrexx)));
         } catch (IOException ioexception) {
            throw new sprfya(ioexception.getMessage(), ioexception);
         }

         this.spr_u203B_ = sprgza.spr_u322E__u20DE__u2042_/* $VF was: spr㈮⃞⁂ */(this.spr_u2019_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), this.spr_u00A7_, this.spr_u201D_, this.spr_u203C_);

         try {
            this.spr_u2013_.init(1, this.spr_u203B_, this.spr_u00A9_);
         } catch (GeneralSecurityException generalsecurityexception1) {
            throw new sprfya(generalsecurityexception1.getMessage(), generalsecurityexception1);
         }
      } else {
         if (!sprgza.spr_u203B__u203B_/* $VF was: spr※※ */(this.spr_u2019_)) {
            throw new sprfya(
               new StringBuilder().insert(0, sprfap.spr_u2156__u201C_/* $VF was: spr⅖“ */("A]_][DZ\u0013U_S\\FZ@[Y\t\u0014")).append(this.spr_u2019_).toString(), null
            );
         }

         sprlre sprlrex;
         sprlre sprlrex__local111_17 = sprlrex = new sprlre();
         sprlrex__local111_17.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprlqe(this.spr_u201D_));
         sprlrex__local111_17.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprooe(this.spr_u203C_));
         sprije = new sprije(this.spr_u2019_, sprfbe.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprpse(sprlrex__local111_17)));

         try {
            PBEKeySpec pbekeyspec = new PBEKeySpec(this.spr_u00A7_);
            PBEParameterSpec pbeparameterspec = new PBEParameterSpec(this.spr_u201D_, this.spr_u203C_);
            this.spr_u203B_ = this.spr_u00AC_.generateSecret(pbekeyspec);
            this.spr_u2013_.init(1, this.spr_u203B_, pbeparameterspec);
         } catch (GeneralSecurityException generalsecurityexception) {
            throw new sprfya(generalsecurityexception.getMessage(), generalsecurityexception);
         }
      }

      return new sproab(this, sprije);
   }

   public spruya spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2046_ = new sprrwd(s);
      return this;
   }

   public spruya spr_u2517__u2042_/* $VF was: spr┗⁂ */(int i) {
      this.spr_u203C_ = i;
      return this;
   }

   public static javax.crypto.Cipher spr_u252E__u203B_(com.spire.presentation.packages.spruya arg0) {
      javax.crypto.Cipher recoveredValue0 = arg0.spr_u2013_;
      return recoveredValue0;
   }

   public static javax.crypto.SecretKey spr_u3020__u2042_(com.spire.presentation.packages.spruya arg0) {
      javax.crypto.SecretKey recoveredValue0 = arg0.spr_u203B_;
      return recoveredValue0;
   }
}
