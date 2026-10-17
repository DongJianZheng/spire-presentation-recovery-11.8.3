package com.spire.presentation.packages;

import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.Mac;
import javax.crypto.SecretKey;

public class sprdig {
   public static final sprddm spr_uFE3B_ = new sprddm(sprdl.spr_u250C__uFEFF__u2014_, sprpen.spr_u2031_);
   private int spr_u203B_;
   private sprddm spr_u00A7_;
   private byte[] spr_u2046_;
   public static final sprddm spr_u2122_ = new sprddm(sprwr.spr_u201C_);
   private spryrm spr_u2021_;
   private sprrr spr_u2022_ = new sprrul();
   public static final sprddm spr_u00AE_ = new sprddm(sprdl.spr_u2503_, sprpen.spr_u2031_);
   private int spr_u00A9_ = -1;
   public static final sprddm spr_u2019_ = new sprddm(sprwr.spr_u222C_);
   private static final sprmkg spr_u00B6_ = new sprmkg();
   private int spr_u201C_;
   private SecureRandom spr_u2018_;
   public static final sprddm spr_u2020_ = new sprddm(sprdl.spr_u2585_, sprpen.spr_u2031_);
   private sprddm spr_u2026_;
   public static final sprddm spr_u203C_ = new sprddm(sprwr.spr_uFEFF__u2014_);
   public static final sprddm spr_u201D_ = new sprddm(sprdl.spr_u2247_, sprpen.spr_u2031_);
   public static final sprddm spr_u2031_ = new sprddm(sprwr.spr_u203B_);

   public sprdig spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2022_ = new sprkhi(provider);
      return this;
   }

   public sprdig spr_u2583__u2327_/* $VF was: spr▃⌧ */(sprrr sprrr) {
      this.spr_u2022_ = sprrr;
      return this;
   }

   public sprdig spr_u215D__u21AE_/* $VF was: spr⅝↮ */(int i) {
      this.spr_u00A9_ = i;
      return this;
   }

   public sprsf spr_u2513_/* $VF was: spr┓ */(char[] achar) throws sprhjg {
      if (this.spr_u2018_ == null) {
         this.spr_u2018_ = new SecureRandom();
      }

      try {
         Mac mac;
         sprdig sprdig;
         label26: {
            mac = this.spr_u2022_.spr_u2516__uFEFF__u2014_/* $VF was: spr┖﻿— */(this.spr_u2026_.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */());
            if (this.spr_u2021_ == null) {
               if (this.spr_u2046_ == null) {
                  if (this.spr_u00A9_ < 0) {
                     this.spr_u00A9_ = mac.getMacLength();
                  }

                  sprdig = this;
                  byte[] abyte = new byte[this.spr_u00A9_];
                  boolean flag = true;
                  this.spr_u2046_ = abyte;
                  this.spr_u2018_.nextBytes(this.spr_u2046_);
                  break label26;
               }
            } else {
               this.spr_u2046_ = this.spr_u2021_.spr_u2501__u2031_/* $VF was: spr━‱ */();
               this.spr_u203B_ = sprhdf.spr_u253C__u222C_/* $VF was: spr┼∬ */(this.spr_u2021_.spr_u25A7__u2030_/* $VF was: spr▧‰ */());
               this.spr_u201C_ = sprhdf.spr_u253C__u222C_/* $VF was: spr┼∬ */(this.spr_u2021_.spr_u2513__u21C7_/* $VF was: spr┓⇇ */()) * 8;
            }

            sprdig = this;
         }

         SecretKey secretkey = sprdig.spr_u2022_
            .spr_u25CD__uFEFF__u2014_/* $VF was: spr◍﻿— */(sprwmr.spr_u2156__u201C_/* $VF was: spr⅖“ */("6E-C 5"))
            .generateSecret(new sprfdi(achar, this.spr_u2046_, this.spr_u203B_, this.spr_u201C_, this.spr_u00A7_));
         mac.init(secretkey);
         return new sprogg(this, mac, secretkey);
      } catch (Exception exception) {
         throw new sprhjg(
            new StringBuilder()
               .insert(0, sprpgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u000b`\u0007m\u0000!\u0011nEb\u0017d\u0004u\u0000!(@&!\u0006`\tb\u0010m\u0004u\ns_!"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }

   public sprdig spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2022_ = new sprxil(s);
      return this;
   }

   public sprdig spr_u254B__u2327_/* $VF was: spr╋⌧ */(sprddm sprddm) {
      this.spr_u00A7_ = sprddm;
      return this;
   }

   public sprdig spr_u25A0__u2328_/* $VF was: spr■⌨ */(byte[] abyte) {
      this.spr_u2046_ = abyte;
      return this;
   }

   public sprdig(String s, int i) {
      this(s, i, spr_u00B6_);
   }

   public sprdig spr_u2517__u2042_/* $VF was: spr┗⁂ */(int i) {
      this.spr_u203B_ = i;
      return this;
   }

   public sprdig spr_u2509__uFEFF__u2014_/* $VF was: spr┉﻿— */(SecureRandom securerandom) {
      this.spr_u2018_ = securerandom;
      return this;
   }

   public sprdig(String s, int i, sprcm sprcm) {
      this.spr_u203B_ = 8192;
      this.spr_u2021_ = null;
      this.spr_u00A7_ = spr_u201D_;
      this.spr_u2046_ = null;
      this.spr_u2026_ = sprcm.spr_u2524_/* $VF was: spr┤ */(s);
      this.spr_u201C_ = i;
   }

   public sprdig(sprtmm sprtmm) {
      this.spr_u203B_ = 8192;
      this.spr_u2021_ = null;
      this.spr_u00A7_ = spr_u201D_;
      this.spr_u2046_ = null;
      this.spr_u2026_ = sprtmm.spr_u322B__u20E1__u2500_/* $VF was: spr㈫⃡─ */();
      this.spr_u2021_ = spryrm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprtmm.spr_u2540__u21C7_/* $VF was: spr╀⇇ */().spr_u25D1_/* $VF was: spr◑ */());
   }

   public static com.spire.presentation.packages.sprddm spr_u21A1__u2327_(com.spire.presentation.packages.sprdig arg0) {
      com.spire.presentation.packages.sprddm recoveredValue0 = arg0.spr_u2026_;
      return recoveredValue0;
   }

   public static int spr_u232C__u2327_(com.spire.presentation.packages.sprdig arg0) {
      int recoveredValue0 = arg0.spr_u203B_;
      return recoveredValue0;
   }

   public static com.spire.presentation.packages.sprddm spr_u222C__u2327_(com.spire.presentation.packages.sprdig arg0) {
      com.spire.presentation.packages.sprddm recoveredValue0 = arg0.spr_u00A7_;
      return recoveredValue0;
   }

   public static byte[] spr_u2242__u2327_(com.spire.presentation.packages.sprdig arg0) {
      byte[] recoveredValue0 = arg0.spr_u2046_;
      return recoveredValue0;
   }

   public static int spr_u2155__u2327_(com.spire.presentation.packages.sprdig arg0) {
      int recoveredValue0 = arg0.spr_u201C_;
      return recoveredValue0;
   }
}
