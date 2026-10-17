package com.spire.presentation.packages;

public class sprgraa {
   public sprwvn spr_u2031_ = new sprwvn();

   public short spr_u2582__u3181_/* $VF was: spr▂ㆁ */(sprlvaa sprlvaa) throws Exception {
      sprlzia sprlzia = sprlvaa.spr_u2026_.spr_u2591__u25A4_/* $VF was: spr░▤ */();

      short a;
      for (short short2 = a = 0; short2 < this.spr_u2031_.size(); short2 = ++a) {
         sprlzia sprlziax = ((sprlvaa)this.spr_u2031_.get(a)).spr_u2026_.spr_u2591__u25A4_/* $VF was: spr░▤ */();
         if (sprlzia.equals(sprlziax)
            && sprlvaa.spr_u2026_.spr_u2501__u258A_/* $VF was: spr━▊ */() == ((sprlvaa)this.spr_u2031_.get(a)).spr_u2026_.spr_u2501__u258A_/* $VF was: spr━▊ */()
            && sprlvaa.spr_u2026_.spr_u2525__u2506_/* $VF was: spr┥┆ */() == ((sprlvaa)this.spr_u2031_.get(a)).spr_u2026_.spr_u2525__u2506_/* $VF was: spr┥┆ */()
            && sprlvaa.spr_u2026_.spr_u2523__u00A7_/* $VF was: spr┣§ */().length == ((sprlvaa)this.spr_u2031_.get(a)).spr_u2026_.spr_u2523__u00A7_/* $VF was: spr┣§ */().length
            && (
               !sprlzia.equals(sprlzia.spr_u2026_)
                  || spraqaa.spr_u2517__u25A5_/* $VF was: spr┗▥ */(sprlvaa.spr_u2026_.spr_u2523__u00A7_/* $VF was: spr┣§ */(), ((sprlvaa)this.spr_u2031_.get(a)).spr_u2026_.spr_u2523__u00A7_/* $VF was: spr┣§ */())
            )) {
            return a;
         }
      }

      return this.spr_u252F__u322E__u20DE_/* $VF was: spr┯㈮⃞ */(sprlvaa);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l = 3 << 3 ^ 5;
      int i1 = (3 ^ 5) << 3 ^ 4;
      int j1 = s.length();
      char[] achar1 = new char[j1];
      boolean flag = true;
      int j;
      j1 = j = j1 - 1;
      char[] achar = achar1;
      byte b0 = 1;
      l = j1;
      int i = i1;

      while (l >= 0) {
         i1 = j;
         int k = s.charAt(j);
         j--;
         achar[i1] = (char)(k ^ i);
         if (j < 0) {
            break;
         }

         k = j--;
         achar[k] = (char)(s.charAt(k) ^ b0);
         l = j;
      }

      return new String(achar);
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2031_.remove(i);
   }

   public sprlvaa spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprlvaa)this.spr_u2031_.get(i);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public short spr_u252F__u322E__u20DE_/* $VF was: spr┯㈮⃞ */(sprlvaa sprlvaa) {
      return (short)sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprlvaa);
   }

   public void spr_u2508__u3181_/* $VF was: spr┈ㆁ */(sprlvaa sprlvaa) {
      this.spr_u2031_.remove(sprlvaa);
   }
}
