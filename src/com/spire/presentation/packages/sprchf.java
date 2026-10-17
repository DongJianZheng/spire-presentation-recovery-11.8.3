package com.spire.presentation.packages;


import com.spire.presentation.packages.spral;
import com.spire.presentation.packages.sprcxe;
import com.spire.presentation.packages.sprhgf;
import com.spire.presentation.packages.sprmdf;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprssy;
import com.spire.presentation.packages.sprudda;
import java.security.SecureRandom;

public class sprchf extends sprhgf implements spral {
   public sprchf(int i) {
      super(i);
      this.spr_uFE3C__u2020_/* $VF was: spr︼† */();
   }

   @Override
   public sprhgf spr_u222E__uFEFF__u2014_/* $VF was: spr∮﻿— */(sprhgf sprhgf, int i) {
      if (i == 2048) {
         sprhgf sprhgfx;
         (sprhgfx = (sprhgf)sprhgf.clone()).spr_u2557__u2020_/* $VF was: spr╗† */(2048);
         return new sprcxe(sprhgfx).spr_u257B__u222D_/* $VF was: spr╻∭ */(this).spr_u2247_/* $VF was: spr≇ */();
      } else {
         return super.spr_u222E__uFEFF__u2014_/* $VF was: spr∮﻿— */(sprhgf, i);
      }
   }

   @Override
   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u201D_.length;
   }

   public static sprchf spr_u2440__u2020_/* $VF was: spr⑀† */(int i, int j, int k, SecureRandom securerandom) {
      int[] aint = sprmdf.spr_u2530__u2021_/* $VF was: spr┰‡ */(i, j, k, securerandom);
      return new sprchf(aint);
   }

   public static sprchf spr_u00AE__u2020_/* $VF was: spr®† */(int i, SecureRandom securerandom) {
      sprchf sprchf = new sprchf(i);

      int j;
      for (int k = j = 0; k < i; k = j) {
         int[] aint = sprchf.spr_u201D_;
         int l = j;
         int i1 = securerandom.nextInt(3) - 1;
         j++;
         aint[l] = i1;
      }

      return sprchf;
   }

   public sprchf(int[] aint) {
      super(aint);
      this.spr_uFE3C__u2020_/* $VF was: spr︼† */();
   }

   @Override
   public int[] spr_u232D_/* $VF was: spr⌭ */() {
      int i;
      int[] aint1 = new int[i = this.spr_u201D_.length];
      boolean flag = true;
      int[] aint = aint1;
      int j = 0;

      int k;
      for (int l = k = 0; l < i; l = ++k) {
         if (this.spr_u201D_[k] == 1) {
            aint[j++] = k;
         }
      }

      return sproze.spr_u250E__u2021_/* $VF was: spr┎‡ */(aint, j);
   }

   public sprchf(sprhgf sprhgf) {
      this(sprhgf.spr_u201D_);
   }

   @Override
   public int[] spr_u224B_/* $VF was: spr≋ */() {
      int i;
      int[] aint1 = new int[i = this.spr_u201D_.length];
      boolean flag = true;
      int[] aint = aint1;
      int j = 0;

      int k;
      for (int l = k = 0; l < i; l = ++k) {
         if (this.spr_u201D_[k] == -1) {
            aint[j++] = k;
         }
      }

      return sproze.spr_u250E__u2021_/* $VF was: spr┎‡ */(aint, j);
   }

   private /* synthetic */ void spr_uFE3C__u2020_() {
        int n;
        int n2 = n = 0;
        while (n2 != this.spr_u201D_.length) {
            int n3 = this.spr_u201D_[n];
            if (n3 < -1 || n3 > 1) {
                throw new IllegalStateException(new StringBuilder().insert(0, sprssy.spr_u2156__u201C_((String)"*Z\u000fS\u0004W\u000f\u0016\u0015W\u000fC\u0006\fC")).append(n3).append(sprudda.spr_u2156__u201C_((String)"\u0003}B(\\)\u000f?J}@3J}@;\u000f&\u0002l\u0003}\u001fq\u000flR")).toString());
            }
            n2 = ++n;
        }
    }
}
