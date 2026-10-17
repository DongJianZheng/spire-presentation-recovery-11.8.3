package com.spire.presentation.packages;

public class sprtiha {
   public spralq spr_u2018_;
   private sprriha spr_u2020_;
   public spralq spr_u2026_;
   private sprtcka spr_u203C_ = new sprtcka();
   private boolean spr_u201D_;
   public spralq spr_u2031_;

   public sprtcka spr_u21A0__u21A0__uFEFF__u2014_/* $VF was: spr↠↠﻿— */() {
      return this.spr_u203C_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 ^ 5;
      int l1 = (3 ^ 5) << 4 ^ 5;
      int i2 = (3 ^ 5) << 3 ^ 4;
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

   public boolean spr_u257C__u21A1__uFEFF__u2014_/* $VF was: spr╼↡﻿— */() {
      return this.spr_u201D_;
   }

   public sprtiha(sprriha sprriha, boolean i) {
      this.spr_u2020_ = sprriha;
      this.spr_u201D_ = (boolean)i;
      if (i) {
         this.spr_u2026_ = new spralq();
         this.spr_u2018_ = new spralq();
         this.spr_u2031_ = new spralq();
      }
   }

   public sprriha spr_u2591__u21A1__uFEFF__u2014_/* $VF was: spr░↡﻿— */() {
      return this.spr_u2020_;
   }
}
