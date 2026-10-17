package com.spire.presentation.packages;

public abstract class sprklga {
   public String spr_u201C_;
   private int spr_u2018_;
   public String spr_u2020_;
   private sprnrga spr_u2026_;
   private sprwvn spr_u203C_;
   private String spr_u201D_;
   private spramha spr_u2031_;

   public spramha spr_u2578__u2023__uFEFF__u2014_/* $VF was: spr╸‣﻿— */() {
      return this.spr_u2031_;
   }

   public int spr_u2440__u00AC_/* $VF was: spr⑀¬ */() {
      return this.spr_u2018_;
   }

   public void spr_u2503__u2023__uFEFF__u2014_/* $VF was: spr┃‣﻿— */(sprwvn sprwvn) {
      this.spr_u203C_ = sprwvn;
   }

   public String spr_u2447_/* $VF was: spr⑇ */() {
      return this.spr_u201D_;
   }

   public void spr_u2328__u251E_/* $VF was: spr⌨┞ */(int i) {
      this.spr_u2018_ = i;
   }

   public void spr_u252F__u2022__uFEFF__u2014_/* $VF was: spr┯•﻿— */(String s) {
      this.spr_u2020_ = s;
   }

   public String spr_u2247__u2022__uFEFF__u2014_/* $VF was: spr≇•﻿— */() {
      return this.spr_u201C_;
   }

   public void spr_u257F__u2023__uFEFF__u2014_/* $VF was: spr╿‣﻿— */(sprnrga sprnrga) {
      this.spr_u2026_ = sprnrga;
   }

   public sprklga() {
   }

   public void spr_u2247__u2023__uFEFF__u2014_/* $VF was: spr≇‣﻿— */(String s) {
      this.spr_u201D_ = s;
   }

   public sprnrga spr_u257A__u2444_/* $VF was: spr╺⑄ */() {
      return this.spr_u2026_;
   }

   public sprklga(String s, String s1) {
      this.spr_u201C_ = s;
      this.spr_u2020_ = s1;
   }

   public sprwvn spr_u2546__u2022__uFEFF__u2014_/* $VF was: spr╆•﻿— */() {
      return this.spr_u203C_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4;
      int k1 = 5 << 3 ^ 1;
      int l1 = 4 << 4 ^ 1 << 1;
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

   @sprrra
   public String spr_u2327__u2023__uFEFF__u2014_/* $VF was: spr⌧‣﻿— */() {
      return this.spr_u201C_;
   }

   public String spr_u257B__u2513_/* $VF was: spr╻┓ */() {
      return this.spr_u2020_;
   }

   public void spr_u21C7__u2023__uFEFF__u2014_/* $VF was: spr⇇‣﻿— */(spramha spramha) {
      this.spr_u2031_ = spramha;
   }
}
