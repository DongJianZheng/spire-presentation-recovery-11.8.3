package com.spire.presentation.packages;

public class sprrmz {
   public int spr_u2021_;
   private int spr_u2022_;
   public int spr_u00AE_;
   private int spr_u00A9_;
   private spremz[] spr_u2019_;
   private boolean spr_u00B6_;
   public String spr_u201C_;
   public String spr_u2018_;
   public boolean spr_u2020_;
   private int spr_u2026_;
   private String[] spr_u203C_;
   private spremz[] spr_u201D_;
   public int spr_u2031_;

   public static spremz[] spr_u3004__u2591_/* $VF was: spr〄░ */(sprrmz value) {
      return value.spr_u201D_;
   }

   public static boolean spr_u2556__u2591_(com.spire.presentation.packages.sprrmz arg0) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprrmz)(arg0)).spr_u00B6_;
      return recoveredValue0;
   }

   public static boolean spr_u2519__u2591_(com.spire.presentation.packages.sprrmz arg0, boolean arg1) {
      ((com.spire.presentation.packages.sprrmz)(arg0)).spr_u00B6_ = arg1;
      return arg1;
   }

   public int spr_u2502__u2591_/* $VF was: spr│░ */() {
      return this.spr_u00A9_;
   }

   public sprrmz(String s, String s1, int i, int j) {
      spremz[] aspremz = new spremz[8];
      boolean flag = true;
      this.spr_u201D_ = aspremz;
      aspremz = new spremz[8];
      flag = true;
      this.spr_u2019_ = aspremz;
      String[] astring = new String[8];
      flag = true;
      this.spr_u203C_ = astring;
      this.spr_u2022_ = 0;
      this.spr_u00A9_ = 0;
      this.spr_u2026_ = 0;
      this.spr_u2021_ = 0;
      this.spr_u2018_ = s;
      this.spr_u201C_ = s1;
      this.spr_u2031_ = i;
      this.spr_u00AE_ = j;
   }

   public spremz[] spr_u2157__u2590_/* $VF was: spr⅗▐ */() {
      return this.spr_u201D_;
   }

   public int spr_u2121__u2590_/* $VF was: spr℡▐ */() {
      return this.spr_u2022_;
   }

   public boolean spr_u21C7__u2592_/* $VF was: spr⇇▒ */(String s) {
      int a;
      for (int j = a = 0; j < this.spr_u2026_; j = ++a) {
         if (s == this.spr_u203C_[a] || s != null && s.equalsIgnoreCase(this.spr_u203C_[a])) {
            return true;
         }
      }

      return false;
   }

   public void spr_u2046__u2592_/* $VF was: spr⁆▒ */(String s, String s1) {
      if (this.spr_u00A9_ >= this.spr_u2019_.length) {
         spremz[] aspremz1 = new spremz[this.spr_u2019_.length + this.spr_u2019_.length / 2 + 8];
         boolean flag = true;
         spremz[] aspremz = aspremz1;

         int a;
         for (int j = a = 0; j < this.spr_u2019_.length; j = a) {
            int k = a;
            spremz spremz = this.spr_u2019_[a];
            a++;
            aspremz[k] = spremz;
         }

         this.spr_u2019_ = aspremz;
      }

      if ("*".equals(s1)) {
         s1 = null;
      }

      this.spr_u2019_[this.spr_u00A9_++] = new spremz(s, s1);
   }

   public String spr_u250E__u2591_/* $VF was: spr┎░ */(String s) {
      int a;
      for (int j = a = 0; j < this.spr_u2022_; j = ++a) {
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u201D_[a].spr_u2031_, s)) {
            return this.spr_u201D_[a].spr_u201D_;
         }
      }

      return null;
   }

   public void spr_u2157__u2591_/* $VF was: spr⅗░ */(String s) {
      if (this.spr_u2026_ >= this.spr_u203C_.length) {
         String[] astring1 = new String[this.spr_u203C_.length + this.spr_u203C_.length / 2 + 8];
         boolean flag = true;
         String[] astring = astring1;

         int a;
         for (int j = a = 0; j < this.spr_u201D_.length; j = a) {
            int k = a;
            String s1 = this.spr_u203C_[a];
            a++;
            astring[k] = s1;
         }

         this.spr_u203C_ = astring;
      }

      this.spr_u203C_[this.spr_u2026_++] = s;
   }

   public void spr_u2122__u2591_/* $VF was: spr™░ */(String s, String s1) {
      if (this.spr_u2022_ >= this.spr_u201D_.length) {
         spremz[] aspremz1 = new spremz[this.spr_u201D_.length + this.spr_u201D_.length / 2 + 8];
         boolean flag = true;
         spremz[] aspremz = aspremz1;

         int a;
         for (int j = a = 0; j < this.spr_u201D_.length; j = a) {
            int k = a;
            spremz spremz = this.spr_u201D_[a];
            a++;
            aspremz[k] = spremz;
         }

         this.spr_u201D_ = aspremz;
      }

      this.spr_u201D_[this.spr_u2022_++] = new spremz(s, s1);
   }

   public int spr_u258D__u2591_/* $VF was: spr▍░ */() {
      return this.spr_u2026_;
   }

   public boolean spr_u2550__u2591_/* $VF was: spr═░ */(String s, String s1) {
      int a;
      for (int j = a = 0; j < this.spr_u00A9_; j = ++a) {
         if (sprraia.spr_u322C__u20DD__u21C6__uFEFF__u2014_/* $VF was: spr㈬⃝⇆﻿— */(s, this.spr_u2019_[a].spr_u2031_, true) == 0
            && (this.spr_u2019_[a].spr_u201D_ == null || sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2019_[a].spr_u201D_, s1))) {
            return true;
         }
      }

      return false;
   }

   public sprrmz(String s, String s1) {
      spremz[] aspremz = new spremz[8];
      boolean flag = true;
      this.spr_u201D_ = aspremz;
      aspremz = new spremz[8];
      flag = true;
      this.spr_u2019_ = aspremz;
      String[] astring = new String[8];
      flag = true;
      this.spr_u203C_ = astring;
      this.spr_u2022_ = 0;
      this.spr_u00A9_ = 0;
      this.spr_u2026_ = 0;
      this.spr_u2021_ = 0;
      this.spr_u2018_ = s;
      this.spr_u201C_ = s1;
   }
}
