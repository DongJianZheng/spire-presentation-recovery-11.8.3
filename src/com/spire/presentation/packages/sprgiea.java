package com.spire.presentation.packages;

public abstract class sprgiea extends sprtcea {
   private sprssea spr_u00A9_;
   public byte spr_u2019_;
   public sprckea[] spr_u00B6_;
   public boolean spr_u201C_ = true;
   public sprckea[] spr_u2018_;
   public sprckea[] spr_u2020_;
   private long spr_u2026_;
   private long spr_u203C_;
   public byte spr_u201D_ = 0;
   private sprmyea spr_u2031_;

   public void spr_u251D__u00AE__uFEFF__u2014_/* $VF was: spr┝®﻿— */(long i, long j) {
      this.spr_u203C_ = i;
      this.spr_u2026_ = j;
   }

   public sprckea[] spr_u2554__u00AE__uFEFF__u2014_/* $VF was: spr╔®﻿— */() {
      return this.spr_u2018_;
   }

   public sprmyea spr_u254B__u00AE__uFEFF__u2014_/* $VF was: spr╋®﻿— */(byte i, byte j) {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = sprmyea.spr_u2501__u00AE__uFEFF__u2014_/* $VF was: spr━®﻿— */(this.spr_u201D_, this.spr_u2019_, (byte)i, (byte)j);
      }

      return this.spr_u2031_;
   }

   public sprckea[] spr_u253F__u00A9__uFEFF__u2014_/* $VF was: spr┿©﻿— */() {
      if (this.spr_u00B6_ == null) {
         sprckea[] asprckea = new sprckea[this.spr_u201C_ ? this.spr_u201D_ & 0xFF : this.spr_u2019_ & 0xFF];
         boolean flag = true;
         this.spr_u00B6_ = asprckea;
      }

      return this.spr_u00B6_;
   }

   public boolean spr_u2533__u00AE__uFEFF__u2014_/* $VF was: spr┳®﻿— */() {
      return false;
   }

   public byte spr_u252A__u00AE__uFEFF__u2014_/* $VF was: spr┪®﻿— */() {
      return this.spr_u201D_;
   }

   public boolean spr_u2513__u00AE__uFEFF__u2014_/* $VF was: spr┓®﻿— */() {
      return this.spr_u201C_;
   }

   public sprmyea spr_u250A__u00AE__uFEFF__u2014_/* $VF was: spr┊®﻿— */() {
      return this.spr_u2031_;
   }

   public sprckea[] spr_u00AE__u00AE__uFEFF__u2014_/* $VF was: spr®®﻿— */() {
      return this.spr_u2020_;
   }

   public sprgiea() {
      this.spr_u2019_ = 0;
      this.spr_u203C_ = 1061109567L;
      this.spr_u2026_ = 1061109567L;
      this.spr_u2018_ = null;
      this.spr_u2031_ = null;
      this.spr_u2020_ = null;
      this.spr_u00A9_ = null;
      this.spr_u00B6_ = null;
   }

   public byte spr_u2157__u00A9__uFEFF__u2014_/* $VF was: spr⅗©﻿— */() {
      return this.spr_u2019_;
   }

   public sprssea spr_u253C__u00A9__uFEFF__u2014_/* $VF was: spr┼©﻿— */(float[] afloat) {
      if (this.spr_u00A9_ == null) {
         this.spr_u00A9_ = new sprssea(afloat);
      }

      return this.spr_u00A9_;
   }

   public sprckea[] spr_u250C__u00AE__uFEFF__u2014_/* $VF was: spr┌®﻿— */() {
      if (this.spr_u2018_ == null) {
         sprckea[] asprckea = new sprckea[!this.spr_u201C_ ? this.spr_u201D_ & 0xFF : this.spr_u2019_ & 0xFF];
         boolean flag = true;
         this.spr_u2018_ = asprckea;
      }

      return this.spr_u2018_;
   }

   public sprckea[] spr_u252C__u00A9__uFEFF__u2014_/* $VF was: spr┬©﻿— */() {
      if (this.spr_u2020_ == null) {
         sprckea[] asprckea = new sprckea[this.spr_u201C_ ? this.spr_u201D_ & 0xFF : this.spr_u2019_ & 0xFF];
         boolean flag = true;
         this.spr_u2020_ = asprckea;
      }

      return this.spr_u2020_;
   }

   public sprssea spr_u2517__u252E_/* $VF was: spr┗┮ */() {
      return this.spr_u00A9_;
   }

   public sprckea[] spr_u2013__u00AE__uFEFF__u2014_/* $VF was: spr–®﻿— */() {
      return this.spr_u00B6_;
   }
}
