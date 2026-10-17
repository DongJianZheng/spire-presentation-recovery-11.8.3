package com.spire.presentation.packages;

@sprtea
public class sprxjaa implements Cloneable {
   private String spr_u201C_;
   private String spr_u2018_;
   private sprfiaa spr_u2020_;
   private sprfiaa spr_u2026_;
   private sprfiaa spr_u203C_;
   private String spr_u201D_;
   private int spr_u2031_;

   public String spr_uFEFF__u2014__u2544_/* $VF was: spr﻿—╄ */() {
      return this.spr_u2018_;
   }

   public void spr_u2584__u25A9_/* $VF was: spr▄▩ */(sprfiaa sprfiaa) {
      this.spr_u2020_ = sprfiaa;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   public sprfiaa spr_u2476__u25A9_/* $VF was: spr⑶▩ */() {
      return this.spr_u2026_;
   }

   public void spr_u2503__u25A9_/* $VF was: spr┃▩ */(sprfiaa sprfiaa) {
      this.spr_u2026_ = sprfiaa;
   }

   public sprxjaa(String s, String s1) {
      this.spr_u215F__u257B_/* $VF was: spr⅟╻ */(s);
      this.spr_u322B__u20E1__u2543_/* $VF was: spr㈫⃡╃ */(s1);
   }

   public sprxjaa() {
   }

   public sprfiaa spr_u2328__u2579_/* $VF was: spr⌨╹ */() {
      return this.spr_u2020_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 3 << 2 ^ 3;
      int k1 = 4 << 4 ^ 3 << 2 ^ 3;
      int l1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u201D_ = s;
   }

   public void spr_u2585__u06E9_/* $VF was: spr▅۩ */(int i) {
      this.spr_u2031_ = i;
   }

   public void spr_u322B__u20E1__u2543_/* $VF was: spr㈫⃡╃ */(String s) {
      this.spr_u2018_ = s;
   }

   public int spr_u2122__u25A8_/* $VF was: spr™▨ */() {
      return sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(this.spr_u2018_).length();
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   public void spr_u25A8__u25A9_/* $VF was: spr▨▩ */(sprfiaa sprfiaa) {
      this.spr_u203C_ = sprfiaa;
   }

   public sprfiaa spr_u2595__u25A9_/* $VF was: spr▕▩ */() {
      return this.spr_u203C_;
   }

   public void spr_u215F__u257B_/* $VF was: spr⅟╻ */(String s) {
      this.spr_u201C_ = s;
   }

   @sprtea
   public sprxjaa spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprxjaa sprxjaa = (sprxjaa)this.spr_u201C__u2503_/* $VF was: spr“┃ */();
      if (this.spr_u2026_ != null) {
         sprxjaa.spr_u2026_ = this.spr_u2026_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      }

      if (this.spr_u203C_ != null) {
         sprxjaa.spr_u203C_ = this.spr_u203C_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      }

      if (this.spr_u2020_ != null) {
         sprxjaa.spr_u2020_ = this.spr_u2020_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      }

      return sprxjaa;
   }

   public String spr_u2247__u2506_/* $VF was: spr≇┆ */() {
      return this.spr_u201C_;
   }

   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2031_;
   }
}
