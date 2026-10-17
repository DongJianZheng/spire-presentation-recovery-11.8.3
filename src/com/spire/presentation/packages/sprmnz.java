package com.spire.presentation.packages;

public class sprmnz extends sprzmz {
   public static String spr_u2018_ = "urn:oasis:names:tc:opendocument:xmlns:presentation:1.0";
   public static String spr_u2020_ = "urn:oasis:names:tc:opendocument:xmlns:style:1.0";
   private sprokz spr_u2026_;
   public static String spr_u203C_ = "notes";
   private sprqqz spr_u201D_;
   public static String spr_u2031_ = "urn:oasis:names:tc:opendocument:xmlns:drawing:1.0";

   public String spr_u2524__u2593_/* $VF was: spr┤▓ */() {
      return this.spr_u258B__u253B_/* $VF was: spr▋┻ */("use-date-time-name", spr_u2018_);
   }

   public void spr_u2120__u2592_/* $VF was: spr℠▒ */(String s) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("use-header-name", spr_u2018_, s);
   }

   public sprmnz(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   public sprokz spr_u2155__u2516_/* $VF was: spr⅕┖ */() {
      return this.spr_u2026_;
   }

   public sprqqz spr_u2527__u2593_/* $VF was: spr┧▓ */() {
      return this.spr_u201D_;
   }

   public void spr_u25CD__u2592_/* $VF was: spr◍▒ */(sprqqz sprqqz) {
      this.spr_u201D_ = sprqqz;
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("page-layout-name", spr_u2020_, sprqqz.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   public String spr_u222C__u2593_/* $VF was: spr∬▓ */() {
      return this.spr_u258B__u253B_/* $VF was: spr▋┻ */("use-footer-name", spr_u2018_);
   }

   public void spr_u257B__u2592_/* $VF was: spr╻▒ */(String s) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("use-footer-name", spr_u2018_, s);
   }

   public void spr_u2555__u2592_/* $VF was: spr╕▒ */(String s) {
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("use-date-time-name", spr_u2018_, s);
   }

   public String spr_u2545__u2592_/* $VF was: spr╅▒ */() {
      return this.spr_u258B__u253B_/* $VF was: spr▋┻ */("style-name", spr_u2031_);
   }

   public String spr_u251D__u2593_/* $VF was: spr┝▓ */() {
      return this.spr_u258B__u253B_/* $VF was: spr▋┻ */("use-header-name", spr_u2018_);
   }

   public void spr_u2154__u2591_/* $VF was: spr⅔░ */(sprokz sprokz) {
      this.spr_u2026_ = sprokz;
      this.spr_u252E__u253B_/* $VF was: spr┮┻ */("style-name", spr_u2031_, sprokz.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   public String spr_u2578__u2592_/* $VF was: spr╸▒ */() {
      return this.spr_u258A__u253B_/* $VF was: spr▊┻ */("page-layout-name", spr_u2020_, "");
   }
}
