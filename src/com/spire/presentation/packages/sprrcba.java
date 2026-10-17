package com.spire.presentation.packages;

public class sprrcba {
   private sprheba spr_u203B_;
   private int spr_u00A7_;
   private int spr_u2046_;
   public boolean spr_u2122_;
   public boolean spr_u2021_;
   public boolean spr_u2022_;
   private int spr_u00AE_ = 96;
   private sprwdba spr_u00A9_;
   public boolean spr_u2019_;
   private boolean spr_u00B6_;
   private boolean spr_u201C_;
   public boolean spr_u2018_;
   private boolean spr_u2020_;
   private sprzaka spr_u2026_;
   private sprclja spr_u203C_;
   private spribba spr_u201D_;
   public boolean spr_u2031_;

   public sprclja spr_u2525__u2506_/* $VF was: spr┥┆ */() {
      return this.spr_u203C_;
   }

   public void spr_u253E__u322B__u20E1_/* $VF was: spr┾㈫⃡ */(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   public void spr_u2520__u322D__u20DF_/* $VF was: spr┠㈭⃟ */(int i) {
      if (i >= 0 && i <= 100) {
         this.spr_u00A7_ = i;
      } else {
         throw new IllegalArgumentException(sprbeq.spr_u2156__u201C_/* $VF was: spr⅖“ */("C~a~~zgza?}~~z)?e~\u007fjv?`w|j\u007f{3}v?qzghvz}?#?rqw?\"/#"));
      }
   }

   public boolean spr_u2247__u322B__u20E1_/* $VF was: spr≇㈫⃡ */() {
      return this.spr_u2020_;
   }

   public boolean spr_u2517__u322B__u20E1_/* $VF was: spr┗㈫⃡ */() {
      return this.spr_u00B6_;
   }

   public void spr_u25A8__u322B__u20E1_/* $VF was: spr▨㈫⃡ */(sprwdba sprwdba) {
      this.spr_u00A9_ = sprwdba;
      this.spr_u253D__u322F__u20E0_/* $VF was: spr┽㈯⃠ */(sprclja.spr_u2013__u222F__uFEFF__u2014_/* $VF was: spr–∯﻿— */());
   }

   public void spr_u2594__u322F__u20E0_/* $VF was: spr▔㈯⃠ */(sprheba sprheba) {
      this.spr_u2021_ = true;
      this.spr_u203B_ = sprheba;
   }

   public void spr_u2587__u322F__u20E0_/* $VF was: spr▇㈯⃠ */(boolean i) {
      this.spr_u201C_ = (boolean)i;
   }

   public void spr_u244A__u322B__u20E1_/* $VF was: spr⑊㈫⃡ */(sprzaka sprzaka) {
      this.spr_u2026_ = sprzaka;
   }

   public void spr_u25A6__u322F__u20E0_/* $VF was: spr▦㈯⃠ */(spribba spribba) {
      this.spr_u2031_ = true;
      this.spr_u201D_ = spribba;
   }

   public int spr_u2544__u250F_/* $VF was: spr╄┏ */() {
      return this.spr_u2046_;
   }

   public int spr_u3027__u2506_/* $VF was: spr〧┆ */() {
      return this.spr_u00A7_;
   }

   public boolean spr_uFEFF__u2014__u322B__u20E1_/* $VF was: spr﻿—㈫⃡ */() {
      return this.spr_u2018_;
   }

   public void spr_u322C__u20DD__u322F__u20E0_/* $VF was: spr㈬⃝㈯⃠ */(int i) {
      this.spr_u2019_ = true;
      this.spr_u00AE_ = i;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 2 ^ 5;
      int l1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int i2 = 3 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public sprwdba spr_u201D__u322B__u20E1_/* $VF was: spr”㈫⃡ */() {
      return this.spr_u00A9_;
   }

   public void spr_u2327__u322B__u20E1_/* $VF was: spr⌧㈫⃡ */(boolean i) {
      this.spr_u00B6_ = (boolean)i;
   }

   public void spr_u2533__u322B__u20E1_/* $VF was: spr┳㈫⃡ */(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   public void spr_u2587__u322B__u20E1_/* $VF was: spr▇㈫⃡ */(int i) {
      this.spr_u2019_ = true;
      this.spr_u2046_ = i;
   }

   public sprheba spr_u222C__u322B__u20E1_/* $VF was: spr∬㈫⃡ */() {
      return this.spr_u203B_;
   }

   public sprzaka spr_u2580__u322F__u20E0_/* $VF was: spr▀㈯⃠ */() {
      return this.spr_u2026_;
   }

   public void spr_u253D__u322F__u20E0_/* $VF was: spr┽㈯⃠ */(sprclja sprclja) {
      this.spr_u203C_ = sprclja;
      this.spr_u2122_ = true;
   }

   public int spr_u2026__u2513_/* $VF was: spr…┓ */() {
      return this.spr_u00AE_;
   }

   public boolean spr_u2524__u322B__u20E1_/* $VF was: spr┤㈫⃡ */() {
      return this.spr_u201C_;
   }

   public sprrcba() {
      this.spr_u2046_ = 96;
      this.spr_u203B_ = sprheba.spr_u2018_;
      this.spr_u201D_ = spribba.spr_u2031_;
      this.spr_u00A7_ = 100;
      this.spr_u203C_ = sprclja.spr_u25A8__u233A__uFEFF__u2014_/* $VF was: spr▨⌺﻿— */();
      this.spr_u201C_ = false;
      this.spr_u00B6_ = true;
      this.spr_u2019_ = false;
      this.spr_u2031_ = false;
      this.spr_u2021_ = false;
      this.spr_u2122_ = false;
      this.spr_u2022_ = false;
      this.spr_u00A9_ = sprwdba.spr_u00B6_;
      this.spr_u2026_ = null;
      this.spr_u2018_ = true;
      this.spr_u2020_ = false;
   }

   public spribba spr_u2593__u322B__u20E1_/* $VF was: spr▓㈫⃡ */() {
      return this.spr_u201D_;
   }
}
