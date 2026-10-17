package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Iterator;

public class sprawha implements Iterable<sprxwha> {
   private ArrayList<sprxwha> spr_u2031_ = new ArrayList<>();

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = (3 ^ 5) << 3 ^ 2;
      int j1 = (3 ^ 5) << 4 ^ 2 ^ 5;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int j;
      int k1 = j = l1 - 1;
      char[] achar = achar1;
      byte b0 = 3;
      int k = k1;
      int i = i1;

      while (k >= 0) {
         j1 = j;
         int l = s.charAt(j);
         j--;
         achar[j1] = (char)(l ^ i);
         if (j < 0) {
            break;
         }

         l = j--;
         achar[l] = (char)(s.charAt(l) ^ b0);
         k = j;
      }

      return new String(achar);
   }

   @Override
   public Iterator<sprxwha> iterator() {
      return this.spr_u2031_.iterator();
   }

   public sprxwha spr_u2534_/* $VF was: spr┴ */(int i) {
      return this.spr_u2031_.get(i);
   }

   public void spr_u00AE__u222B__uFEFF__u2014_/* $VF was: spr®∫﻿— */(sprxwha sprxwha) {
      this.spr_u2031_.add(sprxwha);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }
}
