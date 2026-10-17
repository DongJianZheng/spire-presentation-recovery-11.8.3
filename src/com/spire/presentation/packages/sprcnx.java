package com.spire.presentation.packages;

import com.spire.presentation.TextFont;

@sprtea
public class sprcnx {
   private TextFont spr_u201C_;
   private TextFont spr_u2018_;
   private Integer spr_u2020_;
   private boolean spr_u2026_;
   private int spr_u203C_;
   private TextFont spr_u201D_;
   private int spr_u2031_ = 1;

   public void spr_u2584__u2584_/* $VF was: spr▄▄ */(TextFont textfont) {
      this.spr_u2018_ = textfont;
   }

   public Integer spr_u251C__u2585_/* $VF was: spr├▅ */() {
      return this.spr_u2020_;
   }

   public boolean spr_u2247__u2584_/* $VF was: spr≇▄ */() {
      return this.spr_u201C_.getFontName().contains(sprisda.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u0014"));
   }

   public boolean spr_u2440__u2584_/* $VF was: spr⑀▄ */() {
      return this.spr_u232B__u2585_/* $VF was: spr⌫▅ */() != null;
   }

   public int spr_u2554__u2584_/* $VF was: spr╔▄ */() {
      return this.spr_u203C_;
   }

   public void spr_u2019__u2585_/* $VF was: spr’▅ */() {
      this.spr_u2584__u2584_/* $VF was: spr▄▄ */(null);
   }

   public sprcnx(int i, TextFont textfont, Integer integer, boolean j) {
      this.spr_u203C_ = i;
      this.spr_u201C_ = textfont;
      this.spr_u2020_ = integer;
      this.spr_u246B__u2584_/* $VF was: spr⑫▄ */((boolean)j);
   }

   public void spr_u246B__u2584_/* $VF was: spr⑫▄ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   public void spr_u2013__u2585_/* $VF was: spr–▅ */(TextFont textfont) {
      this.spr_u201D_ = textfont;
   }

   public boolean spr_u2546__u2584_/* $VF was: spr╆▄ */() {
      return this.spr_u2595__u2584_/* $VF was: spr▕▄ */() != null;
   }

   public TextFont spr_u232B__u2585_/* $VF was: spr⌫▅ */() {
      return this.spr_u2018_;
   }

   public void spr_u253A__u2584_/* $VF was: spr┺▄ */(int i) {
      this.spr_u2031_ = i;
   }

   public int spr_u233C__u2584_/* $VF was: spr⌼▄ */() {
      return this.spr_u2031_;
   }

   public boolean spr_u224C__u2585_/* $VF was: spr≌▅ */() {
      return this.spr_u2026_;
   }

   public TextFont spr_u2595__u2584_/* $VF was: spr▕▄ */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l1 = 4 << 4 ^ 5;
      int i2 = 4 << 4 ^ (3 ^ 5) << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int j1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int k1 = 4;
      int l = j1;
      int i = l1;

      while (l >= 0) {
         int i1 = j;
         char c0 = s.charAt(j);
         j--;
         achar[i1] = (char)(c0 ^ i);
         if (j < 0) {
            break;
         }

         k1 = j--;
         achar[k1] = (char)(s.charAt(k1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public TextFont spr_u2022__u250D_/* $VF was: spr•┍ */() {
      if (this.spr_u2546__u2584_/* $VF was: spr╆▄ */()) {
         if (this.spr_u2031_ == 1) {
            return this.spr_u2595__u2584_/* $VF was: spr▕▄ */();
         }

         if (this.spr_u2031_ == 0) {
            throw new UnsupportedOperationException(spreqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("mD_BsB[OYII_SNVI"));
         }
      }

      if (this.spr_u2440__u2584_/* $VF was: spr⑀▄ */()) {
         spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(this.spr_u232B__u2585_/* $VF was: spr⌫▅ */() != null);
         return this.spr_u232B__u2585_/* $VF was: spr⌫▅ */();
      } else {
         return this.spr_u201C_;
      }
   }
}
