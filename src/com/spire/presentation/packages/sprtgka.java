package com.spire.presentation.packages;

public class sprtgka {
   private sprllia spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l = 1 << 3 ^ 2;
      int i1 = 3 << 3 ^ 4;
      int k1 = s.length();
      char[] achar1 = new char[k1];
      boolean flag = true;
      int j;
      int j1 = j = k1 - 1;
      char[] achar = achar1;
      byte b0 = 4;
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

   public sprtgka(sprllia sprllia) {
      this.spr_u2031_ = sprllia;
   }

   public sprllia spr_u258B__u2446__uFEFF__u2014_/* $VF was: spr▋⑆﻿— */() {
      return this.spr_u2031_;
   }
}
