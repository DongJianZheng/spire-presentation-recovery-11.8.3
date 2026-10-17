package com.spire.presentation.packages;

@sprtea
public class sprxxx implements sprjha {
   private sprney spr_u203C_;
   private int spr_u201D_;
   private sprvfy spr_u2031_;

   public int spr_u203C__u2508_/* $VF was: spr‼┈ */() {
      return this.spr_u201D_;
   }

   public sprvfy spr_u25A8__u2586_/* $VF was: spr▨▆ */() {
      return this.spr_u2031_;
   }

   public sprney spr_u2122__u2586_/* $VF was: spr™▆ */() {
      return this.spr_u203C_;
   }

   public void spr_u2546__u2510_/* $VF was: spr╆┐ */(int i) {
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((i & 65535) < 5);
      if ((i & 65535) >= 5) {
         throw new IllegalArgumentException(spreqm.spr_u2156__u201C_/* $VF was: spr⅖“ */("Fxdx{|b|d9xx{|,9z|`|z9uxx>b9t|6tyks9bqww6,8"));
      }

      this.spr_u201D_ = i;
   }

   public sprxxx() {
      this.spr_u2546__u2510_/* $VF was: spr╆┐ */(0);
      this.spr_u2031_ = new sprvfy();
      this.spr_u203C_ = new sprney();
   }

   public sprxxx(int i) {
      this();
      this.spr_u2546__u2510_/* $VF was: spr╆┐ */(i);
   }

   @sprtea
   public int spr_u2042__u2586_/* $VF was: spr⁂▆ */(short i) {
      int j = i >= 5 ? 2 : 0;
      return j + this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */() + this.spr_u203C_.spr_u2339_/* $VF was: spr⌹ */();
   }

   @Override
   public String toString() {
      StringBuilder a;
      sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a = new StringBuilder(), sprjzh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eR2C\u0007V9C/E\u0019C3[/{/A/[p\u0017"));
      sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(a, this.spr_u2031_.toString());
      sprghha.spr_u201C__u21C6__uFEFF__u2014_/* $VF was: spr“⇆﻿— */(a, this.spr_u203C_);
      return a.toString().replace("\n", spreqm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c96"));
   }

   public void spr_u2510__u2586_/* $VF was: spr┐▆ */(sprxxx sprxxx) {
      this.spr_u2031_.spr_u252A__u2586_/* $VF was: spr┪▆ */(sprxxx.spr_u2031_);
      this.spr_u203C_.spr_u257B__u2586_/* $VF was: spr╻▆ */(sprxxx.spr_u203C_);
   }

   @sprtea
   public void spr_u2590__u2586_/* $VF was: spr▐▆ */(sprfgja sprfgja, int i, short j) throws Exception {
      if (j >= 5) {
         sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(this.spr_u201D_);
      }

      this.spr_u2031_.spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja);
      this.spr_u203C_.spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja);
   }

   @sprtea
   public void spr_u25A2__u2585_/* $VF was: spr▢▅ */(sprujo sprujo, short i) throws Exception {
      if (i >= 5) {
         this.spr_u201D_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
      }

      this.spr_u2031_.spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo);
      this.spr_u203C_.spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo);
   }

   public void spr_u2593__u2586_/* $VF was: spr▓▆ */(sprxxx sprxxx) {
      this.spr_u2031_.spr_u2503__u2586_/* $VF was: spr┃▆ */(sprxxx.spr_u2031_);
      this.spr_u203C_.spr_u2440__u2586_/* $VF was: spr⑀▆ */(sprxxx.spr_u203C_);
   }
}
