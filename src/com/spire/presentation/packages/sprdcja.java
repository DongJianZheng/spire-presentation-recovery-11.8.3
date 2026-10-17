package com.spire.presentation.packages;

public class sprdcja extends sprkdja {
   public static sprgtja spr_u2020_ = new sprgtja(918, 2, 14);
   public static sprgtja spr_u2026_;
   public static int spr_u203C_ = 1;
   private static final int[][] spr_u2031_ = sprcsda.spr_u2502__u2122_/* $VF was: spr│™ */();

   @Override
   public int spr_u2520__u232C__uFEFF__u2014_/* $VF was: spr┠⌬﻿— */(int i, int j) {
      if (i >= 918 && i <= 2050) {
         return spr_u2031_[i - 918][j];
      } else {
         throw new sprawja("year");
      }
   }

   @Override
   public sprgtja spr_u2546__u232C__uFEFF__u2014_/* $VF was: spr╆⌬﻿— */() {
      return spr_u2026_;
   }

   @Override
   public int[] spr_u222B__u2326__uFEFF__u2014_/* $VF was: spr∫⌦﻿— */() {
      return new int[]{1};
   }

   @Override
   public sprgtja spr_u257F__u232B__uFEFF__u2014_/* $VF was: spr╿⌫﻿— */() {
      return spr_u2020_;
   }

   static {
      sprgtja sprgtja = new sprgtja(2051, 2, 10, 23, 59, 59, 999);
      spr_u2026_ = new sprgtja(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() + 9999L);
   }

   @Override
   public int spr_u21C6__u232B__uFEFF__u2014_/* $VF was: spr⇆⌫﻿— */() {
      return 1;
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprdcja sprdcja = new sprdcja();
      sprdcja.spr_u322C__u20DD__u2326__uFEFF__u2014_/* $VF was: spr㈬⃝⌦﻿— */(this.spr_u2587__u2326__uFEFF__u2014_/* $VF was: spr▇⌦﻿— */());
      return sprdcja;
   }

   @Override
   public int spr_u2587__u2326__uFEFF__u2014_/* $VF was: spr▇⌦﻿— */() {
      if (((sprwcja)this).spr_u2031_ == -1) {
         ((sprwcja)this).spr_u2031_ = 4362;
      }

      return ((sprwcja)this).spr_u2031_;
   }

   @Override
   public sprgtja spr_u2242__u232B__uFEFF__u2014_/* $VF was: spr≂⌫﻿— */() {
      return spr_u2026_;
   }

   @Override
   public sprgtja spr_u322D__u20DF__u2326__uFEFF__u2014_/* $VF was: spr㈭⃟⌦﻿— */() {
      return spr_u2020_;
   }

   @Override
   public int spr_u2527__u232C__uFEFF__u2014_/* $VF was: spr┧⌬﻿— */() {
      return 918;
   }

   @Override
   public int spr_u21AE__u232C__uFEFF__u2014_/* $VF was: spr↮⌬﻿— */() {
      return 2050;
   }

   @Override
   public int spr_u06E9__u232C__uFEFF__u2014_/* $VF was: spr۩⌬﻿— */(int i, sprgtja sprgtja) {
      return i;
   }

   @Override
   public int spr_u258A__u232C__uFEFF__u2014_/* $VF was: spr▊⌬﻿— */(int i, int j) {
      if (j != 0 && j != 1) {
         throw new sprawja("era");
      } else if (i >= 918 && i <= 2050) {
         return i;
      } else {
         throw new sprawja("year");
      }
   }

   @Override
   public int spr_u2555__u215F_/* $VF was: spr╕⅟ */(sprgtja sprgtja) {
      super.spr_u252A__u232B__uFEFF__u2014_/* $VF was: spr┪⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */());
      return 1;
   }
}
