package com.spire.presentation.packages;

public class sprhvea {
   private final int[] spr_u2031_;

   public int spr_u2521__u2122__uFEFF__u2014_/* $VF was: spr┡™﻿— */(int i) {
      int j = this.spr_u2031_.length;
      int k = 0;

      while (j - k > 1) {
         int l = j + k >> 1;
         if (i == this.spr_u2031_[l]) {
            return l;
         }

         if (i < this.spr_u2031_[l]) {
            j = l;
         } else {
            k = l;
         }
      }

      return k;
   }

   public sprhvea(int i, int j, int k) {
      super();
      int j1 = 0;
      int[] aint = new int[j + 1];
      boolean flag = true;
      this.spr_u2031_ = aint;

      for (int l = 0; j1 < j; j1 = l) {
         int k1 = l + 1;
         int i1 = this.spr_u2031_[l] + k;
         l++;
         this.spr_u2031_[k1] = i1;
      }

      this.spr_u2031_[this.spr_u2031_.length - 1] = i;
   }

   public int spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return this.spr_u2031_[i];
   }

   public int spr_u2554__u2122__uFEFF__u2014_/* $VF was: spr╔™﻿— */() {
      return this.spr_u2031_.length;
   }
}
