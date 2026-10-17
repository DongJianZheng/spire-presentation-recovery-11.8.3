package com.spire.presentation.packages;

public abstract class sprdkea {
   private sprcmfa spr_u2020_;
   private sprvna spr_u2026_;
   private boolean spr_u203C_;
   private sprxfea spr_u201D_;
   private sprcgea spr_u2031_;

   public void spr_u2592__u00AE__uFEFF__u2014_/* $VF was: spr▒®﻿— */(sprxfea sprxfea) {
      this.spr_u201D_ = sprxfea;
   }

   public sprxfea spr_u257A__u2444_/* $VF was: spr╺⑄ */() {
      return this.spr_u201D_;
   }

   public void spr_u25A8__u00A9__uFEFF__u2014_/* $VF was: spr▨©﻿— */(sprcgea sprcgea) {
      this.spr_u2031_ = sprcgea;
   }

   public sprdkea() {
   }

   public sprvna spr_u2579__u2512_/* $VF was: spr╹┒ */() {
      return this.spr_u2026_;
   }

   public void spr_u2526__u00AE__uFEFF__u2014_/* $VF was: spr┦®﻿— */(sprcmfa sprcmfa) {
      this.spr_u2020_ = sprcmfa;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3;
      int l1 = 3 << 3 ^ 5;
      int i2 = 2 << 3 ^ 1;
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

   public sprcgea spr_u2556__u00AE__uFEFF__u2014_/* $VF was: spr╖®﻿— */() {
      return this.spr_u2031_;
   }

   public void spr_u00A7__u00AE__uFEFF__u2014_/* $VF was: spr§®﻿— */(sprvna sprvna) {
      this.spr_u2026_ = sprvna;
   }

   public sprcmfa spr_u322D__u20DF__u00A9__uFEFF__u2014_/* $VF was: spr㈭⃟©﻿— */() {
      return this.spr_u2020_;
   }

   public sprdkea(sprdkea sprdkea) {
      if (sprdkea == null) {
         throw new sprkyja(spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018B\u0010H\u0014`\u0001[\u0018@\u001f\\"));
      }

      this.spr_u203C_ = sprdkea.spr_u203C_;
      this.spr_u2026_ = sprdkea.spr_u2026_;
   }
}
