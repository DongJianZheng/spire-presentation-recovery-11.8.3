package com.spire.presentation.packages;

public final class sprqnja {
   private int spr_u201C_;
   private short spr_u2018_;
   private short spr_u2020_;
   private short spr_u2026_;
   private int spr_u203C_;
   private short spr_u201D_;
   private short spr_u2031_;

   public void spr_u253E__u2587_/* $VF was: spr┾▇ */(int i) {
      this.spr_u203C_ = i;
   }

   public short spr_u25A6__u233A__uFEFF__u2014_/* $VF was: spr▦⌺﻿— */() {
      return this.spr_u2031_;
   }

   public int spr_u2019__u233A__uFEFF__u2014_/* $VF was: spr’⌺﻿— */() {
      return this.spr_u201C_;
   }

   public void spr_u253D__u2339__uFEFF__u2014_/* $VF was: spr┽⌹﻿— */(int i) {
      this.spr_u201C_ = i;
   }

   public void spr_u2046__u233A__uFEFF__u2014_/* $VF was: spr⁆⌺﻿— */(short i) {
      this.spr_u2031_ = (short)i;
   }

   public short spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u201D_;
   }

   public short spr_u2158__u2538_/* $VF was: spr⅘┸ */() {
      return this.spr_u2018_;
   }

   public void spr_u25A4__u2339__uFEFF__u2014_/* $VF was: spr▤⌹﻿— */(short i) {
      this.spr_u201D_ = (short)i;
   }

   public void spr_u2581__u2339__uFEFF__u2014_/* $VF was: spr▁⌹﻿— */(short i) {
      this.spr_u2018_ = (short)i;
   }

   public void spr_u25A9__u2543_/* $VF was: spr▩╃ */(short i) {
      this.spr_u2020_ = (short)i;
   }

   public short spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2020_;
   }

   public short spr_u3020__u233A__uFEFF__u2014_/* $VF was: spr〠⌺﻿— */() {
      return this.spr_u2026_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = (2 ^ 5) << 4 ^ 3;
      int j1 = (2 ^ 5) << 3 ^ 4;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int j;
      int k1 = j = l1 - 1;
      char[] achar = achar1;
      byte b0 = 5;
      int k = k1;
      int i = i1;

      while (k >= 0) {
         j1 = j;
         int l = s.charAt(j);
         j--;
         achar[j1] = (char)(l ^ i);
         if (j < 0) {
            break;
         }

         l = j--;
         achar[l] = (char)(s.charAt(l) ^ b0);
         k = j;
      }

      return new String(achar);
   }

   public sprqnja(sprqufa sprqufa) {
      this.spr_u201D_ = sprqufa.spr_u251F__u2020__uFEFF__u2014_/* $VF was: spr┟†﻿— */();
      this.spr_u2020_ = sprqufa.spr_u201D_/* $VF was: spr” */();
      this.spr_u203C_ = sprqufa.spr_u2520__u2021__uFEFF__u2014_/* $VF was: spr┠‡﻿— */();
      this.spr_u2018_ = sprqufa.spr_u2158__u2538_/* $VF was: spr⅘┸ */();
      this.spr_u201C_ = sprqufa.spr_u250B__u2021__uFEFF__u2014_/* $VF was: spr┋‡﻿— */();
      this.spr_u2026_ = sprqufa.spr_u2522__u2021__uFEFF__u2014_/* $VF was: spr┢‡﻿— */();
      this.spr_u2031_ = sprqufa.spr_uFE34__u2020__uFEFF__u2014_/* $VF was: spr︴†﻿— */();
   }

   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return this.spr_u203C_;
   }

   public void spr_u25A5__u233A__uFEFF__u2014_/* $VF was: spr▥⌺﻿— */(short i) {
      this.spr_u2026_ = (short)i;
   }
}
