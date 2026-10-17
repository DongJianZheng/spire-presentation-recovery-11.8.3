package com.spire.presentation.packages;

public class spriija extends sprkdja {
   public sprxrda spr_u2020_ = new sprxrda(this, sprcsda.spr_u2501__u2122_/* $VF was: spr━™ */());
   public static final int spr_u2026_ = 1;
   public static sprgtja spr_u203C_ = new sprgtja(1960, 1, 28);
   private static final int[][] spr_u201D_ = sprcsda.spr_u2523__u215F_/* $VF was: spr┣⅟ */();
   public static sprgtja spr_u2031_;

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      spriija spriija = new spriija();
      spriija.spr_u322C__u20DD__u2326__uFEFF__u2014_/* $VF was: spr㈬⃝⌦﻿— */(this.spr_u2587__u2326__uFEFF__u2014_/* $VF was: spr▇⌦﻿— */());
      return spriija;
   }

   @Override
   public int spr_u258A__u232C__uFEFF__u2014_/* $VF was: spr▊⌬﻿— */(int i, int j) {
      return this.spr_u2020_.spr_u2542__u215F_/* $VF was: spr╂⅟ */(i, j);
   }

   @Override
   public int spr_u2520__u232C__uFEFF__u2014_/* $VF was: spr┠⌬﻿— */(int i, int j) {
      if (i >= 1960 && i <= 2049) {
         return spr_u201D_[i - 1960][j];
      } else {
         throw new sprawja("year");
      }
   }

   @Override
   public sprgtja spr_u2242__u232B__uFEFF__u2014_/* $VF was: spr≂⌫﻿— */() {
      return spr_u2031_;
   }

   static {
      sprgtja sprgtja = new sprgtja(2050, 1, 22, 23, 59, 59, 999);
      spr_u2031_ = new sprgtja(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() + 9999L);
   }

   @Override
   public int spr_u21AE__u232C__uFEFF__u2014_/* $VF was: spr↮⌬﻿— */() {
      return 2049;
   }

   @Override
   public sprgtja spr_u257F__u232B__uFEFF__u2014_/* $VF was: spr╿⌫﻿— */() {
      return spr_u203C_;
   }

   @Override
   public int spr_u2555__u215F_/* $VF was: spr╕⅟ */(sprgtja sprgtja) {
      return this.spr_u2020_.spr_u2555__u215F_/* $VF was: spr╕⅟ */(sprgtja);
   }

   @Override
   public int spr_u06E9__u232C__uFEFF__u2014_/* $VF was: spr۩⌬﻿— */(int i, sprgtja sprgtja) {
      return this.spr_u2020_.spr_u25A4__u215F_/* $VF was: spr▤⅟ */(i, sprgtja);
   }

   @Override
   public sprgtja spr_u2546__u232C__uFEFF__u2014_/* $VF was: spr╆⌬﻿— */() {
      return spr_u2031_;
   }

   @Override
   public int spr_u21C6__u232B__uFEFF__u2014_/* $VF was: spr⇆⌫﻿— */() {
      return 4;
   }

   @Override
   public int[] spr_u222B__u2326__uFEFF__u2014_/* $VF was: spr∫⌦﻿— */() {
      return this.spr_u2020_.spr_u2505__u2122_/* $VF was: spr┅™ */();
   }

   @Override
   public int spr_u2527__u232C__uFEFF__u2014_/* $VF was: spr┧⌬﻿— */() {
      return 1960;
   }

   @Override
   public sprgtja spr_u322D__u20DF__u2326__uFEFF__u2014_/* $VF was: spr㈭⃟⌦﻿— */() {
      return spr_u203C_;
   }

   @Override
   public int spr_u2587__u2326__uFEFF__u2014_/* $VF was: spr▇⌦﻿— */() {
      if (((sprwcja)this).spr_u2031_ == -1) {
         ((sprwcja)this).spr_u2031_ = 99;
      }

      return ((sprwcja)this).spr_u2031_;
   }
}
