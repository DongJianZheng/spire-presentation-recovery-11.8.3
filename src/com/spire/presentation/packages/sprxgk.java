package com.spire.presentation.packages;

public class sprxgk {
   private final sprhp spr_u2020_;
   private final sprug<sprtpl> spr_u2026_;
   private final long spr_u203C_;
   private final sprcom spr_u201D_;
   private final sprvnk spr_u2031_;

   public sprxgk(sprug<sprtpl> sprug, long i, sprvnk sprvnk, sprhp sprhp, sprcom sprcom) {
      this.spr_u2026_ = sprug;
      this.spr_u203C_ = i;
      this.spr_u2031_ = sprvnk;
      this.spr_u2020_ = sprhp;
      this.spr_u201D_ = sprcom;
   }

   public Object spr_u3020__uFEFF__u2014_/* $VF was: spr〠﻿— */() {
      return this.spr_u2020_.spr_u3020__uFEFF__u2014_/* $VF was: spr〠﻿— */();
   }

   public boolean spr_u2581__u2444_/* $VF was: spr▁⑄ */() {
      return this.spr_u203C_ < System.currentTimeMillis();
   }

   public sprcom spr_u2508__u203B_/* $VF was: spr┈※ */() {
      return this.spr_u201D_;
   }

   public sprhp spr_u257A__u2444_/* $VF was: spr╺⑄ */() {
      return this.spr_u2020_;
   }

   public boolean spr_u253D__u2018_/* $VF was: spr┽‘ */() {
      return this.spr_u2031_ == null;
   }

   public long spr_u2020_/* $VF was: spr† */() {
      return this.spr_u203C_;
   }

   public sprvnk spr_u251A__u2444_/* $VF was: spr┚⑄ */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = (3 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int k1 = (3 ^ 5) << 3 ^ 1;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 3;

      while (i1 >= 0) {
         int j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   public sprug<sprtpl> spr_u2522__u2446_/* $VF was: spr┢⑆ */() {
      return this.spr_u2026_;
   }

   public sprxgk(sprug<sprtpl> sprug, long i, sprvnk sprvnk, sprhp sprhp) {
      this.spr_u2026_ = sprug;
      this.spr_u203C_ = i;
      this.spr_u2031_ = sprvnk;
      this.spr_u2020_ = sprhp;
      this.spr_u201D_ = null;
   }
}
