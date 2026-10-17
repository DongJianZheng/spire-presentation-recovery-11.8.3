package com.spire.presentation.packages;

public class sprxmfa implements sprfwa {
   private final sprvrx<sprovfa> spr_u2031_ ;

   public int[] spr_u2157__u2019__uFEFF__u2014_/* $VF was: spr⅗’﻿— */(int i) {
      this.spr_u2031_.sort(new sprglfa(null));
      int[] aint1 = new int[i];
      int j1 = 1;
      int[] aint = aint1;
      int j = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(i, this.spr_u2031_.size());

      int k;
      for (int l = k = 0; l < j; l = k) {
         int i1 = k;
         j1 = this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(k).spr_u201D_;
         k++;
         aint[i1] = j1;
      }

      return aint;
   }

   @Override
   public void spr_u25A0__u2018_/* $VF was: spr■‘ */(sprcrfa sprcrfa, int[] aint, sprkrfa sprkrfa, sprkrfa sprkrfa2) {
      int i;
      for (int l = i = 0; l < aint.length; l = ++i) {
         int j = aint[i];
         sprovfa sprovfa = new sprovfa(null);
         sprovfa.spr_u201D_ = j;
         sprovfa.spr_u2031_ = 1;
         int k;
         if ((k = this.spr_u2031_.spr_u233C__u250D_/* $VF was: spr⌼┍ */(sprovfa, sprovfa)) < 0) {
            this.spr_u2031_.spr_u2328__u00A9_/* $VF was: spr⌨© */(~k, sprovfa);
         } else {
            this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(k).spr_u2031_++;
         }
      }
   }


   private sprxmfa() {
      super();
      com.spire.presentation.packages.sprvrx recoveredValue1 = new com.spire.presentation.packages.sprvrx();
      this.spr_u2031_ = (com.spire.presentation.packages.sprvrx<com.spire.presentation.packages.sprovfa>)(recoveredValue1);
      return;
   }

   public sprxmfa(com.spire.presentation.packages.sprtnfa arg0) {
      this();
      return;
   }
}
