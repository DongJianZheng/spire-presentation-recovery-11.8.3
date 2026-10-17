package com.spire.presentation.packages;

import java.io.IOException;
import java.security.AlgorithmParameterGenerator;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

public class sprzig {
   public static final String spr_u2013_ = sprwr.spr_u2503_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   private SecretKey spr_uFEFF__u2014_;
   private char[] spr_u00AC_;
   public static final String spr_uFE3B_ = sprdl.spr_u252F_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u203B_ = sprdl.spr_u203C_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u00A7_ = sprwr.spr_uFE3C_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u2046_ = sprdl.spr_u21AE_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u2122_ = sprdl.spr_u21C7_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   private sprrr spr_u2021_ = new sprrul();
   private sprlem spr_u2022_;
   public static final String spr_u00AE_ = sprwr.spr_u232D_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public static final String spr_u00A9_ = sprdl.spr_u2013_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   private Cipher spr_u2019_;
   public byte[] spr_u00B6_;
   private AlgorithmParameters spr_u201C_;
   private sprddm spr_u2018_ = new sprddm(sprdl.spr_u2526_, sprpen.spr_u2031_);
   private AlgorithmParameterGenerator spr_u2020_;
   public static final String spr_u2026_ = sprdl.spr_u232E_.spr_u2539__u2018_/* $VF was: spr┹‘ */();
   public int spr_u203C_;
   private SecureRandom spr_u201D_;
   public static final String spr_u2031_ = sprdl.spr_u222F__uFEFF__u2014_.spr_u2539__u2018_/* $VF was: spr┹‘ */();

   public sprzig spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2021_ = new sprkhi(provider);
      return this;
   }

   public sprzig spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2021_ = new sprxil(s);
      return this;
   }

   public sprzig spr_u25D1__u2328_/* $VF was: spr◑⌨ */(sprddm sprddm) {
      this.spr_u2018_ = sprddm;
      return this;
   }

   public sprzig spr_u2509__uFEFF__u2014_/* $VF was: spr┉﻿— */(SecureRandom securerandom) {
      this.spr_u201D_ = securerandom;
      return this;
   }

   public sprzig spr_u2517__u2042_/* $VF was: spr┗⁂ */(int i) {
      this.spr_u203C_ = i;
      return this;
   }

   public sprzig(sprlem sprlem) {
      this.spr_u2022_ = sprlem;
      this.spr_u203C_ = 2048;
   }

   /** @deprecated */
   public sprzig spr_u222E__u203B_/* $VF was: spr∮※ */(char[] achar) {
      this.spr_u00AC_ = achar;
      return this;
   }

   public sprzig spr_u2503__u2030_/* $VF was: spr┃‰ */(char[] achar) {
      this.spr_u00AC_ = achar;
      return this;
   }

   public sprmh spr_u2535__u2013_/* $VF was: spr┵– */() throws sprhjg {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new SecureRandom();
      }

      try {
         this.spr_u2019_ = this.spr_u2021_.spr_u2121_/* $VF was: spr℡ */(sprmgg.spr_u2524__u232B_/* $VF was: spr┤⌫ */(this.spr_u2022_));
         if (sprmgg.spr_u244A__u2326_/* $VF was: spr⑊⌦ */(this.spr_u2022_)) {
            this.spr_u2020_ = this.spr_u2021_.spr_u2122_/* $VF was: spr™ */(this.spr_u2022_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
         }
      } catch (GeneralSecurityException generalsecurityexception2) {
         throw new sprhjg(this.spr_u2022_ + sprewi.spr_u2156__u201C_/* $VF was: spr⅖“ */(":3u):<l<s1{?v8 }") + generalsecurityexception2.getMessage(), generalsecurityexception2);
      }

      sprddm sprddm;
      if (sprmgg.spr_u244A__u2326_/* $VF was: spr⑊⌦ */(this.spr_u2022_)) {
         byte[] abyte1 = new byte[sprmgg.spr_u258D__u2327_/* $VF was: spr▍⌧ */(this.spr_u2018_.spr_u250F_/* $VF was: spr┏ */())];
         boolean flag1 = true;
         this.spr_u00B6_ = abyte1;
         this.spr_u201D_.nextBytes(this.spr_u00B6_);
         this.spr_u201C_ = this.spr_u2020_.generateParameters();

         try {
            sprbqm sprbqm = new sprbqm(this.spr_u2022_, sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u201C_.getEncoded()));
            sprwpm sprwpm = new sprwpm(sprdl.spr_u244A__uFEFF__u2014_, new spryrm(this.spr_u00B6_, this.spr_u203C_, this.spr_u2018_));
            sprrvm sprrvmxx = new sprrvm();
            sprrvmxx.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprwpm);
            sprrvmxx.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprbqm);
            sprddm = new sprddm(sprdl.spr_u00B6_, spritm.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprcen(sprrvmxx)));
         } catch (IOException ioexception) {
            throw new sprhjg(ioexception.getMessage(), ioexception);
         }

         sprzig sprzig = this;

         try {
            if (sprmgg.spr_u25CF__u2326_/* $VF was: spr●⌦ */(sprzig.spr_u2018_)) {
               this.spr_uFEFF__u2014_ = sprmgg.spr_u253E__u2326_/* $VF was: spr┾⌦ */(this.spr_u2021_, this.spr_u2022_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), this.spr_u00AC_, this.spr_u00B6_, this.spr_u203C_);
               sprzig = this;
            } else {
               this.spr_uFEFF__u2014_ = sprmgg.spr_u252B__u2326_/* $VF was: spr┫⌦ */(this.spr_u2021_, this.spr_u2022_.spr_u2539__u2018_/* $VF was: spr┹‘ */(), this.spr_u00AC_, this.spr_u00B6_, this.spr_u203C_, this.spr_u2018_);
               sprzig = this;
            }

            sprzig.spr_u2019_.init(1, this.spr_uFEFF__u2014_, this.spr_u201C_);
         } catch (GeneralSecurityException generalsecurityexception1) {
            throw new sprhjg(generalsecurityexception1.getMessage(), generalsecurityexception1);
         }
      } else {
         if (!sprmgg.spr_u2589__u2327_/* $VF was: spr▉⌧ */(this.spr_u2022_)) {
            throw new sprhjg(new StringBuilder().insert(0, sprisga.spr_u2156__u201C_/* $VF was: spr⅖“ */("M2S2W+V|Y0_3J5L4Uf\u0018")).append(this.spr_u2022_).toString(), null);
         }

         sprrvm sprrvmx;
         sprrvm sprrvmx__local130_17 = sprrvmx = new sprrvm();
         byte[] abyte = new byte[20];
         boolean flag = true;
         this.spr_u00B6_ = abyte;
         this.spr_u201D_.nextBytes(this.spr_u00B6_);
         sprrvmx__local130_17.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(this.spr_u00B6_));
         sprrvmx__local130_17.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u203C_));
         sprddm = new sprddm(this.spr_u2022_, sprqrm.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprcen(sprrvmx__local130_17)));

         try {
            this.spr_u2019_.init(1, new sprcwj(this.spr_u00AC_, this.spr_u00B6_, this.spr_u203C_));
         } catch (GeneralSecurityException generalsecurityexception) {
            throw new sprhjg(generalsecurityexception.getMessage(), generalsecurityexception);
         }
      }

      return new sprhlg(this, sprddm);
   }

   public static javax.crypto.SecretKey spr_u253D__u2326_(com.spire.presentation.packages.sprzig arg0) {
      javax.crypto.SecretKey recoveredValue0 = arg0.spr_uFEFF__u2014_;
      return recoveredValue0;
   }

   public static javax.crypto.Cipher spr_u2122__u2326_(com.spire.presentation.packages.sprzig arg0) {
      javax.crypto.Cipher recoveredValue0 = arg0.spr_u2019_;
      return recoveredValue0;
   }
}
