package com.spire.presentation.packages;

import java.util.Iterator;

public class sprdfq {
   private sprfrq spr_u203C_;
   private spryuq spr_u201D_ = new spryuq();
   private sprqxq spr_u2031_;

   public void spr_u254B__u252F_/* $VF was: spr╋┯ */(double[][] adouble, double[][] adouble1) {
      int a;
      int ax;
      for (int j1 = a = 0; j1 < adouble.length; j1 = ++a) {
         for (int k = ax = 0; k < adouble[a].length; k = ++ax) {
            if (ax % 2 == 0) {
               adouble[a][ax] = adouble[a][ax] + this.spr_u25A9__u2530_/* $VF was: spr▩┰ */().spr_u2550__u2538_/* $VF was: spr═┸ */();
            }
         }
      }

      for (int l = a = 0; l < adouble1.length; l = ++a) {
         for (int i1 = ax = 0; i1 < adouble1[a].length; i1 = ++ax) {
            if (ax % 2 == 0) {
               adouble1[a][ax] = adouble1[a][ax] + this.spr_u25A9__u2530_/* $VF was: spr▩┰ */().spr_u2156__u2538_/* $VF was: spr⅖┸ */();
            }
         }
      }

      sprjbq sprjbq = new sprjbq(adouble, adouble1);
      this.spr_u201D_.spr_u2588__u252D_/* $VF was: spr█┭ */(sprjbq);
   }

   public void spr_u2018__u252F_/* $VF was: spr‘┯ */(double d0, double d1) {
      this.spr_u25A9__u2530_/* $VF was: spr▩┰ */().spr_u2243__u2539_/* $VF was: spr≃┹ */(d0);
      this.spr_u25A9__u2530_/* $VF was: spr▩┰ */().spr_u232E__u2538_/* $VF was: spr⌮┸ */(d1);
   }

   public void spr_u2527__u252F_/* $VF was: spr┧┯ */(double d0, double d1) {
      this.spr_u201D_.spr_u2588__u252D_/* $VF was: spr█┭ */(new sprmbq(d0 + this.spr_u25A9__u2530_/* $VF was: spr▩┰ */().spr_u2550__u2538_/* $VF was: spr═┸ */(), d1));
   }

   public void spr_u2529__u252F_/* $VF was: spr┩┯ */(double d0, double d1) {
      this.spr_u201D_.spr_u2588__u252D_/* $VF was: spr█┭ */(new spryaq(d0 + this.spr_u25A9__u2530_/* $VF was: spr▩┰ */().spr_u2156__u2538_/* $VF was: spr⅖┸ */(), d1));
   }

   public void spr_u252B__u252F_/* $VF was: spr┫┯ */() {
      this.spr_u25A9__u2530_/* $VF was: spr▩┰ */().spr_u2555__u2538_/* $VF was: spr╕┸ */().spr_u2592__u252C_/* $VF was: spr▒┬ */(this.spr_u201D_);
      this.spr_u201D_ = new spryuq();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 1;
      int l1 = 5 << 3 ^ 3 ^ 5;
      int i2 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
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

   public void spr_u2582__u252F_/* $VF was: spr▂┯ */(sprtqq sprtqq) {
      sprvlq a;
      (a = new sprvlq(sprtqq.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprtqq.spr_u3181_())).spr_u257D__u00A9_/* $VF was: spr╽© */(this.spr_u201D_);
      this.spr_u25A9__u2530_/* $VF was: spr▩┰ */().spr_u233C__u224B_/* $VF was: spr⌼≋ */().spr_u251E__u250F_/* $VF was: spr┞┏ */().spr_u2593__u252D_/* $VF was: spr▓┭ */(a);
   }

   public void spr_u2446__u252F_/* $VF was: spr⑆┯ */(double d0, double d1) {
      this.spr_u25A9__u2530_/* $VF was: spr▩┰ */().spr_u2122__u2538_/* $VF was: spr™┸ */(d0);
      this.spr_u25A9__u2530_/* $VF was: spr▩┰ */().spr_u2546__u2538_/* $VF was: spr╆┸ */(d1);
   }

   public void spr_u2579__u252F_/* $VF was: spr╹┯ */(sprlqq sprlqq, double d0, double d1) {
      Iterator a;
      Iterator iterator1 = a = sprlqq.spr_u251E__u250F_/* $VF was: spr┞┏ */().iterator();

      while (iterator1.hasNext()) {
         sprcla ax = ((sprcla)a.next()).spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
         iterator1 = a;
         ax.spr_u00A9__u00AE_/* $VF was: spr©® */(d0, d1);
         this.spr_u25A9__u2530_/* $VF was: spr▩┰ */().spr_u233C__u224B_/* $VF was: spr⌼≋ */().spr_u251E__u250F_/* $VF was: spr┞┏ */().spr_u2593__u252D_/* $VF was: spr▓┭ */(ax);
      }
   }

   public sprqxq spr_u25A9__u2530_/* $VF was: spr▩┰ */() {
      return this.spr_u2031_;
   }

   public sprdfq(sprqxq sprqxq) {
      this.spr_u203C_ = new sprfrq();
      this.spr_u2031_ = sprqxq;
      sprqxq.spr_u2120__u2538_/* $VF was: spr℠┸ */(1000);
   }

   public void spr_u2578__u252F_/* $VF was: spr╸┯ */(sprlqq sprlqq) {
      Iterator a;
      Iterator iterator1 = a = sprlqq.spr_u251E__u250F_/* $VF was: spr┞┏ */().iterator();

      while (iterator1.hasNext()) {
         sprcla ax = (sprcla)a.next();
         iterator1 = a;
         this.spr_u25A9__u2530_/* $VF was: spr▩┰ */().spr_u233C__u224B_/* $VF was: spr⌼≋ */().spr_u251E__u250F_/* $VF was: spr┞┏ */().spr_u2593__u252D_/* $VF was: spr▓┭ */(ax);
      }
   }

   public void spr_u00A7__u252E_/* $VF was: spr§┮ */(sprhuq sprhuq) {
      sprgnq a;
      (a = new sprgnq(sprhuq.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprhuq.spr_u3181_())).spr_u257D__u00A9_/* $VF was: spr╽© */(this.spr_u201D_);
      this.spr_u25A9__u2530_/* $VF was: spr▩┰ */().spr_u233C__u224B_/* $VF was: spr⌼≋ */().spr_u251E__u250F_/* $VF was: spr┞┏ */().spr_u2593__u252D_/* $VF was: spr▓┭ */(a);
   }

   public void spr_u251E__u252F_/* $VF was: spr┞┯ */() {
      if (this.spr_u201D_ != null) {
         this.spr_u25A9__u2530_/* $VF was: spr▩┰ */().spr_u2555__u2538_/* $VF was: spr╕┸ */().spr_u2592__u252C_/* $VF was: spr▒┬ */(this.spr_u201D_);
      }

      this.spr_u201D_ = null;
   }

   public void spr_u2535__u252F_/* $VF was: spr┵┯ */(sprenq sprenq) {
      sprdpq a;
      (a = new sprdpq(
            sprenq.spr_u25A2__uFE3B_/* $VF was: spr▢︻ */(),
            sprenq.spr_u2528__uFE3C_/* $VF was: spr┨︼ */(),
            sprenq.spr_u252B__uFE3C_/* $VF was: spr┫︼ */(),
            sprenq.spr_u2584__uFE3B_/* $VF was: spr▄︻ */(),
            sprenq.spr_u2525__u252C_/* $VF was: spr┥┬ */(),
            sprenq.spr_u201C__u252C_/* $VF was: spr“┬ */()
         ))
         .spr_u257D__u00A9_/* $VF was: spr╽© */(this.spr_u201D_);
      this.spr_u25A9__u2530_/* $VF was: spr▩┰ */().spr_u233C__u224B_/* $VF was: spr⌼≋ */().spr_u251E__u250F_/* $VF was: spr┞┏ */().spr_u2593__u252D_/* $VF was: spr▓┭ */(a);
   }

   public void spr_u25CF__u2530_/* $VF was: spr●┰ */(sprvuq sprvuq) {
      sprhtq a;
      (a = new sprhtq(sprvuq.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprvuq.spr_u3181_())).spr_u257D__u00A9_/* $VF was: spr╽© */(this.spr_u201D_);
      this.spr_u25A9__u2530_/* $VF was: spr▩┰ */().spr_u233C__u224B_/* $VF was: spr⌼≋ */().spr_u251E__u250F_/* $VF was: spr┞┏ */().spr_u2593__u252D_/* $VF was: spr▓┭ */(a);
   }
}
