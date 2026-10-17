package com.spire.presentation.packages;

public class sprstda {
   private sprzwda spr_u2018_;
   private String spr_u2020_;
   private sprzwda spr_u2026_;
   private sprzwda spr_u203C_;
   private sprzwda spr_u201D_;
   private sprzwda spr_u2031_;

   public sprzwda spr_u2505__u215D_/* $VF was: spr┅⅝ */(String s, boolean i) {
      if (s == null) {
         throw new sprkyja(sprixl.spr_u2156__u201C_/* $VF was: spr⅖“ */("<O I*u.V*"));
      }

      String s1 = sprazia.spr_u2023__u2326__uFEFF__u2014_/* $VF was: spr‣⌦﻿— */(this.spr_u2020_, s);
      return !i && !sprsyia.spr_u2547__u2516_/* $VF was: spr╇┖ */(s1) ? null : new sprzwda(s1, true);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      if (this.spr_u2026_ != null) {
         this.spr_u2026_.spr_u222D_/* $VF was: spr∭ */();
      }

      this.spr_u2026_ = null;
      if (this.spr_u2018_ != null) {
         this.spr_u2018_.spr_u222D_/* $VF was: spr∭ */();
      }

      this.spr_u2018_ = null;
      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u222D_/* $VF was: spr∭ */();
      }

      this.spr_u203C_ = null;
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u222D_/* $VF was: spr∭ */();
      }

      this.spr_u2031_ = null;
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u222D_/* $VF was: spr∭ */();
      }

      this.spr_u201D_ = null;
   }

   public sprzwda spr_u322F__u20E0__u215C_/* $VF was: spr㈯⃠⅜ */() {
      if (this.spr_u203C_ == null) {
         String s = sprazia.spr_u2023__u2326__uFEFF__u2014_/* $VF was: spr‣⌦﻿— */(this.spr_u2020_, "CA");
         this.spr_u203C_ = new sprzwda(s, true);
      }

      return this.spr_u203C_;
   }

   public sprzwda spr_u2534__u215D_/* $VF was: spr┴⅝ */() {
      if (this.spr_u2018_ == null) {
         String s = sprazia.spr_u2023__u2326__uFEFF__u2014_/* $VF was: spr‣⌦﻿— */(this.spr_u2020_, "AddressBook");
         this.spr_u2018_ = new sprzwda(s, false);
      }

      return this.spr_u2018_;
   }

   public sprstda(String s) {
      this.spr_u2020_ = s;
   }

   public sprzwda spr_u322D__u20DF__u215C_/* $VF was: spr㈭⃟⅜ */() {
      if (this.spr_u2031_ == null) {
         String s = sprazia.spr_u2023__u2326__uFEFF__u2014_/* $VF was: spr‣⌦﻿— */(this.spr_u2020_, "Trust");
         this.spr_u2031_ = new sprzwda(s, true);
      }

      return this.spr_u2031_;
   }

   public sprzwda spr_u215C__u215C_/* $VF was: spr⅜⅜ */() {
      if (this.spr_u201D_ == null) {
         String s = sprazia.spr_u2023__u2326__uFEFF__u2014_/* $VF was: spr‣⌦﻿— */(this.spr_u2020_, "Disallowed");
         this.spr_u201D_ = new sprzwda(s, false);
      }

      return this.spr_u201D_;
   }

   public sprzwda spr_u2156__u215C_/* $VF was: spr⅖⅜ */() {
      if (this.spr_u2026_ == null) {
         String s = sprazia.spr_u2023__u2326__uFEFF__u2014_/* $VF was: spr‣⌦﻿— */(this.spr_u2020_, "My");
         this.spr_u2026_ = new sprzwda(s, false);
      }

      return this.spr_u2026_;
   }
}
