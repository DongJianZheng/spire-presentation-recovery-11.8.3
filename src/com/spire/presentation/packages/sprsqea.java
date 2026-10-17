package com.spire.presentation.packages;

public abstract class sprsqea extends sprjqea {
   private boolean spr_u201D_;
   private final int spr_u2031_;

   public static sprmnfa spr_u322D__u20DF__u2122__uFEFF__u2014_/* $VF was: spr㈭⃟™﻿— */(spryyea spryyea) {
      boolean flag = true;
      sprmnfa sprmnfa;
      (sprmnfa = new sprmnfa()).spr_u203C_ = true;

      boolean flag1;
      while (true) {
         sprdyea sprdyeax;
         if ((sprdyeax = spryyea.spr_u25CD__u2122__uFEFF__u2014_/* $VF was: spr◍™﻿— */(11, false).spr_u215C__u2530_/* $VF was: spr⅜┰ */()).spr_u203C_ == 2) {
            flag1 = flag = false;
            sprmnfa.spr_u201D_ = sprdyeax.spr_u201D_;
            sprmnfa.spr_u203C_ = false;
            break;
         }

         if (sprdyeax.spr_u203C_ != 0) {
            flag1 = flag = false;
            break;
         }

         if (spryyea.spr_u232C__u00A7__uFEFF__u2014_/* $VF was: spr⌬§﻿— */(11) == 0) {
            flag1 = flag;
            break;
         }

         spryyea.spr_u2109__u2122__uFEFF__u2014_/* $VF was: spr℉™﻿— */(1);
      }

      if (flag1) {
         while (true) {
            sprdyea sprdyea;
            if ((sprdyea = spryyea.spr_u25CD__u2122__uFEFF__u2014_/* $VF was: spr◍™﻿— */(8, false).spr_u215C__u2530_/* $VF was: spr⅜┰ */()).spr_u203C_ == 2) {
               flag1 = flag = false;
               sprmnfa.spr_u201D_ = sprdyea.spr_u201D_;
               sprmnfa.spr_u203C_ = false;
               break;
            }

            if (sprdyea.spr_u203C_ != 0) {
               flag1 = flag = false;
               break;
            }

            if (spryyea.spr_u232C__u00A7__uFEFF__u2014_/* $VF was: spr⌬§﻿— */(8) != 0) {
               flag1 = flag;
               break;
            }

            spryyea.spr_u2109__u2122__uFEFF__u2014_/* $VF was: spr℉™﻿— */(8);
         }

         if (flag1) {
            spryyea spryyeax = spryyea;

            while (spryyeax.spr_u232C__u00A7__uFEFF__u2014_/* $VF was: spr⌬§﻿— */(1) == 0) {
               spryyeax = spryyea;
               spryyea.spr_u2109__u2122__uFEFF__u2014_/* $VF was: spr℉™﻿— */(1);
            }

            spryyea.spr_u2109__u2122__uFEFF__u2014_/* $VF was: spr℉™﻿— */(1);
         }
      }

      return sprmnfa;
   }

   public int[] spr_u2512__u2122__uFEFF__u2014_/* $VF was: spr┒™﻿— */(sprcrfa sprcrfa) {
      int[] aint1 = new int[sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * sprcrfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()];
      boolean flag = true;
      int[] aint = aint1;
      this.spr_u201D_ = this.spr_u2031_ == sprcrfa.spr_u2580__u2509_/* $VF was: spr▀┉ */();
      ((sprjqea)this).spr_u201D_.spr_u258A__u2122__uFEFF__u2014_/* $VF was: spr▊™﻿— */(aint, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      this.spr_u222D__u00A7__uFEFF__u2014_/* $VF was: spr∭§﻿— */();
      return aint;
   }

   public abstract void spr_u222D__u00A7__uFEFF__u2014_/* $VF was: spr∭§﻿— */();

   public sprsqea(spryyea spryyea, sprnnea sprnnea, sprofea sprofea, sprcrfa sprcrfa) {
      super(spryyea, sprnnea, sprofea);
      this.spr_u2031_ = sprcrfa.spr_u2580__u2509_/* $VF was: spr▀┉ */();
   }

   public boolean spr_u201D__u2122__uFEFF__u2014_/* $VF was: spr”™﻿— */() {
      boolean flag = false;
      if (this.spr_u201D_ && ((sprjqea)this).spr_u2031_.spr_u2109__u00AE__uFEFF__u2014_/* $VF was: spr℉®﻿— */() == ((sprjqea)this).spr_u201D_.spr_u252F__u2122__uFEFF__u2014_/* $VF was: spr┯™﻿— */()) {
         int i = ((sprjqea)this).spr_u201D_.spr_u252F__u2122__uFEFF__u2014_/* $VF was: spr┯™﻿— */();
         ((sprjqea)this).spr_u2031_.spr_u2579__u2122__uFEFF__u2014_/* $VF was: spr╹™﻿— */(i);
         flag = true;
      }

      return flag;
   }
}
