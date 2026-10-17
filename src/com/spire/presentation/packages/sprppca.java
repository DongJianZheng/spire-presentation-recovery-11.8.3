package com.spire.presentation.packages;

import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.Date;

public class sprppca implements spruca {
   public spryfz spr_u00B6_;
   private sprgtja spr_u201C_;
   private PrivateKey spr_u2018_;
   private boolean spr_u2020_ = true;
   private sprdkca spr_u2026_;
   private X509Certificate spr_u203C_;
   private spritha spr_u201D_;
   private String spr_u2031_;

   public sprppca(X509Certificate x509certificate, PrivateKey privatekey, String s, Date date, Boolean obool) {
      this.spr_u00B6_ = null;
      this.spr_u203C_ = x509certificate;
      this.spr_u2018_ = privatekey;
      this.spr_u2031_ = s;
      this.spr_u201C_ = sprgtja.spr_u2021__u2444__uFEFF__u2014_/* $VF was: spr‡⑄﻿— */(date);
      this.spr_u2020_ = obool;
   }

   @Override
   public void spr_u253C__u2026_/* $VF was: spr┼… */(Date date) {
      this.spr_u201C_ = sprgtja.spr_u2021__u2444__uFEFF__u2014_/* $VF was: spr‡⑄﻿— */(date);
   }

   @Override
   public Date spr_u250E__u2026_/* $VF was: spr┎… */() {
      return sprgtja.spr_u2503__u2440__uFEFF__u2014_/* $VF was: spr┃⑀﻿— */(this.spr_u201C_);
   }

   public sprgtja spr_u258B__u2157_/* $VF was: spr▋⅗ */() {
      return this.spr_u201C_;
   }

   @Override
   public void spr_u00AC__u2018_/* $VF was: spr¬‘ */(Boolean obool) {
      this.spr_u2020_ = obool;
   }

   public void spr_u222D__u2157_/* $VF was: spr∭⅗ */(X509Certificate x509certificate) {
      this.spr_u203C_ = x509certificate;
   }

   @Override
   public spritha spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */() {
      return this.spr_u201D_;
   }

   @Override
   public String spr_u2122__u2018_/* $VF was: spr™‘ */() {
      return this.spr_u2031_;
   }

   public void spr_u201C__u2158_/* $VF was: spr“⅘ */(sprqkz sprqkz, int i, sprdpz sprdpz) {
   }

   public PrivateKey spr_u25D1__u2042_/* $VF was: spr◑⁂ */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u232D__u2018_/* $VF was: spr⌭‘ */(spritha spritha) {
      this.spr_u201D_ = spritha;
   }

   public X509Certificate spr_u2514__u2157_/* $VF was: spr└⅗ */() {
      return this.spr_u203C_;
   }

   @Override
   public Boolean spr_u2046__u2026_/* $VF was: spr⁆… */() {
      return this.spr_u2020_;
   }

   public void spr_u2502__u2157_/* $VF was: spr│⅗ */(sprhdn sprhdn, int i, sprdpz sprdpz) {
   }

   @Override
   public void spr_u251B__u2026_/* $VF was: spr┛… */(String s) {
      this.spr_u2031_ = s;
   }

   public sprdkca spr_u215E__u2157_/* $VF was: spr⅞⅗ */() {
      if (this.spr_u2026_ == null) {
         this.spr_u2026_ = new sprdkca(this.spr_u201D_);
      }

      return this.spr_u2026_;
   }

   public void spr_u21A0__u2158_/* $VF was: spr↠⅘ */(PrivateKey privatekey) {
      this.spr_u2018_ = privatekey;
   }

   public sprppca(X509Certificate x509certificate, PrivateKey privatekey, String s, Date date) {
      this.spr_u00B6_ = null;
      this.spr_u203C_ = x509certificate;
      this.spr_u2018_ = privatekey;
      this.spr_u2031_ = s;
      this.spr_u201C_ = sprgtja.spr_u2021__u2444__uFEFF__u2014_/* $VF was: spr‡⑄﻿— */(date);
   }
}
