package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprato {
   private float spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private sprwvn spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_ = Integer.MAX_VALUE;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4;
      int l1 = (3 ^ 5) << 4 ^ 3;
      int i2 = 3 << 3 ^ 2;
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

   public sprbyo spr_u2534_/* $VF was: spr┴ */(int i) {
      return i >= 0 && i < this.spr_u203C_.size() ? (sprbyo)this.spr_u203C_.get(i) : null;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u203C_.size();
   }

   public sprato() {
      this(1.0F);
   }

   public void spr_u2532__u251C_/* $VF was: spr┲├ */(int i, int j) {
      int k = sprnmp.spr_u2531__u2523_/* $VF was: spr┱┣ */(i * this.spr_u2018_);
      int l = sprnmp.spr_u2531__u2523_/* $VF was: spr┱┣ */(j * this.spr_u2018_);
      int i1 = k - this.spr_u2031_;
      int j1 = l - this.spr_u201D_;
      if (i1 != 0 || j1 != 0) {
         Iterator iterator;
         for (Iterator iterator1 = iterator = this.spr_u203C_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
            ((sprbyo)iterator.next()).spr_u3181__u251C_/* $VF was: sprㆁ├ */(i1, j1);
         }
      }
   }

   public void spr_u2500__u2524_/* $VF was: spr─┤ */(int i, int j, boolean k, boolean l, boolean i1) {
      int j1;
      int k1;
      sprato sprato;
      if (!i1) {
         j1 = sprnmp.spr_u2531__u2523_/* $VF was: spr┱┣ */(i * this.spr_u2018_);
         k1 = sprnmp.spr_u2531__u2523_/* $VF was: spr┱┣ */(j * this.spr_u2018_);
         sprato = this;
      } else {
         j1 = sprnmp.spr_u2531__u2523_/* $VF was: spr┱┣ */(i * this.spr_u2018_) - this.spr_u2020_;
         k1 = sprnmp.spr_u2531__u2523_/* $VF was: spr┱┣ */(j * this.spr_u2018_) - this.spr_u2026_;
         sprato = this;
      }

      sprato.spr_u2020_ += j1;
      this.spr_u2026_ += k1;
      sprbyo sprbyo = new sprbyo(j1, k1, this.spr_u2020_, this.spr_u2026_, (boolean)k, (boolean)l);
      if (this.spr_u2156__u2509_/* $VF was: spr⅖┉ */() == null || !this.spr_u2156__u2509_/* $VF was: spr⅖┉ */().spr_u2536__u2524_/* $VF was: spr┶┤ */() || !sprbyo.spr_u2536__u2524_/* $VF was: spr┶┤ */()) {
         this.spr_u2031_ = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(this.spr_u2020_, this.spr_u2031_);
         this.spr_u201D_ = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(this.spr_u2026_, this.spr_u201D_);
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u203C_, sprbyo);
      }
   }

   public sprato(float f) {
      this.spr_u201D_ = Integer.MAX_VALUE;
      this.spr_u203C_ = new sprwvn();
      this.spr_u2018_ = f;
   }

   private sprbyo spr_u2156__u2509_() {
      return this.spr_u2534_(this.spr_u203C_.size() - 1);
   }
}
