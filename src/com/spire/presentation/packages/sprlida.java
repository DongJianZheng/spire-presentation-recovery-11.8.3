package com.spire.presentation.packages;

public final class sprlida {
   private sprnqha spr_u2026_ = new sprnqha();
   private String spr_u203C_ = sprraia.spr_u201D_;
   private sprkvda spr_u201D_;
   private sprezha spr_u2031_;

   public void spr_u257E__u215B_/* $VF was: spr╾⅛ */() {
      if (this.spr_u2031_ == null) {
         this.spr_u201D_ = null;
      } else {
         spraxda spraxda = new spraxda(this.spr_u2031_.spr_u00AC__u222D__uFEFF__u2014_/* $VF was: spr¬∭﻿— */());
         this.spr_u201D_ = new sprkvda(spraxda.spr_u244A__u215F_/* $VF was: spr⑊⅟ */().spr_u251B__u2022_/* $VF was: spr┛• */());
         this.spr_u201D_.spr_u2158__u215E_/* $VF was: spr⅘⅞ */(spraxda.spr_u244A__u215F_/* $VF was: spr⑊⅟ */().spr_u2593__u215E_/* $VF was: spr▓⅞ */(false).spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      }
   }

   public void spr_u250E__u215C_/* $VF was: spr┎⅜ */(sprnqha sprnqha) {
      this.spr_u2026_ = sprnqha;
   }

   public void spr_u2503__u215C_/* $VF was: spr┃⅜ */(String s) {
      this.spr_u203C_ = s;
   }

   public sprkvda spr_u251C__u215C_/* $VF was: spr├⅜ */() {
      return this.spr_u201D_;
   }

   public String spr_u2587__u215B_/* $VF was: spr▇⅛ */() {
      return this.spr_u203C_;
   }

   public sprnqha spr_u233B__u2021_/* $VF was: spr⌻‡ */() {
      return this.spr_u2026_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 1;
      int l1 = (3 ^ 5) << 3 ^ 1;
      int i2 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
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

   public void spr_u2539__u215C_/* $VF was: spr┹⅜ */(sprezha sprezha) {
      this.spr_u2031_ = sprezha;
      this.spr_u257E__u215B_/* $VF was: spr╾⅛ */();
   }

   public sprezha spr_u2501__u215C_/* $VF was: spr━⅜ */() {
      return this.spr_u2031_;
   }
}
