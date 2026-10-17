package com.spire.presentation.packages;

public final class sprnzha {
   private sprgtja spr_u00B6_;
   private sprfoha spr_u201C_ = new sprfoha();
   private int spr_u2018_;
   private sprgbia spr_u2020_;
   private sprvaia spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private sprgbia spr_u2031_;

   public void spr_u215E__u222C__uFEFF__u2014_/* $VF was: spr⅞∬﻿— */(sprgtja sprgtja) {
      sprgtja.spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(this.spr_u00B6_);
   }

   public sprgbia spr_u2554__u222C__uFEFF__u2014_/* $VF was: spr╔∬﻿— */() {
      return this.spr_u2020_;
   }

   public sprvaia spr_u21AE__u222D__uFEFF__u2014_/* $VF was: spr↮∭﻿— */() {
      return this.spr_u2026_;
   }

   public int spr_u215C__u222B__uFEFF__u2014_/* $VF was: spr⅜∫﻿— */() {
      return this.spr_u201D_;
   }

   public void spr_u215D__u222B__uFEFF__u2014_/* $VF was: spr⅝∫﻿— */(int i) {
      if (i >= 0 && i <= 2) {
         this.spr_u2018_ = i;
      } else {
         throw new sprquha(spropo.spr_u2156__u201C_/* $VF was: spr⅖“ */("E!a+t%c-x*Q(v#"));
      }
   }

   public sprnzha() {
      this.spr_u00B6_ = new sprgtja();
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   public sprfoha spr_u2018__u222D__uFEFF__u2014_/* $VF was: spr‘∭﻿— */() {
      return this.spr_u201C_;
   }

   public int spr_u2510__u222C__uFEFF__u2014_/* $VF was: spr┐∬﻿— */() {
      return this.spr_u203C_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l = (3 ^ 5) << 4;
      int i1 = (2 ^ 5) << 4 ^ 2 << 1;
      int k1 = s.length();
      char[] achar1 = new char[k1];
      boolean flag = true;
      int j;
      int j1 = j = k1 - 1;
      char[] achar = achar1;
      byte b0 = 5;
      l = j1;
      int i = i1;

      while (l >= 0) {
         i1 = j;
         int k = s.charAt(j);
         j--;
         achar[i1] = (char)(k ^ i);
         if (j < 0) {
            break;
         }

         k = j--;
         achar[k] = (char)(s.charAt(k) ^ b0);
         l = j;
      }

      return new String(achar);
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2020_ = new sprgbia();
      this.spr_u2031_ = new sprgbia();
      this.spr_u2026_ = new sprvaia();
      this.spr_u2018_ = 2;
      this.spr_u201D_ = 1;
      sprfoha.spr_u201D_.spr_uFE3B__u21C6__uFEFF__u2014_/* $VF was: spr︻⇆﻿— */(this.spr_u201C_);
      this.spr_u203C_ = 0;
      sprgtja.spr_u250E__u2523_/* $VF was: spr┎┣ */().spr_u2328__u2440__uFEFF__u2014_/* $VF was: spr⌨⑀﻿— */(this.spr_u00B6_);
   }

   public void spr_u2154__u222C__uFEFF__u2014_/* $VF was: spr⅔∬﻿— */(int i) {
      if ((i | 4095) != 4095) {
         throw new sprquha(sprrxj.spr_u2156__u201C_/* $VF was: spr⅖“ */("CTgXsXvPaXz_S]tVf"));
      }

      this.spr_u203C_ = i;
   }

   public sprgbia spr_uFE3C__u222C__uFEFF__u2014_/* $VF was: spr︼∬﻿— */() {
      return this.spr_u2031_;
   }

   public sprgtja spr_u2018__u222C__uFEFF__u2014_/* $VF was: spr‘∬﻿— */() {
      return this.spr_u00B6_;
   }

   public int spr_u2532__u222C__uFEFF__u2014_/* $VF was: spr┲∬﻿— */() {
      return this.spr_u2018_;
   }

   public void spr_u2545__u222C__uFEFF__u2014_/* $VF was: spr╅∬﻿— */(sprfoha sprfoha) {
      sprfoha.spr_uFE3B__u21C6__uFEFF__u2014_/* $VF was: spr︻⇆﻿— */(this.spr_u201C_);
   }

   public void spr_u2159__u222C__uFEFF__u2014_/* $VF was: spr⅙∬﻿— */(int i) {
      if (i >= 0 && i <= 2) {
         this.spr_u201D_ = i;
      } else {
         throw new sprquha(spropo.spr_u2156__u201C_/* $VF was: spr⅖“ */("E!a+t%c-x*Z+s!"));
      }
   }
}
