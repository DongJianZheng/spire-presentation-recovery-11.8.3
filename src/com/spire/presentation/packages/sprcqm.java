package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.Hashtable;

public class sprcqm {
   public int spr_u2031_ = 0;

   public sprcqm() {
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ (3 ^ 5) << 1;
      int k1 = 2 << 3 ^ 2 ^ 5;
      int l1 = 2 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public void spr_u257D__u21C7_/* $VF was: spr╽⇇ */(int i) {
      this.spr_u2031_ |= i;
   }

   public boolean spr_u233B__u21C6_/* $VF was: spr⌻⇆ */(int i) {
      return (this.spr_u2031_ & i) != 0;
   }

   public int spr_u2528__u21C7_/* $VF was: spr┨⇇ */() {
      return this.spr_u2031_;
   }

   public sprcqm(int i) {
      this.spr_u2031_ = i;
   }

   public String spr_u2508__u21C6_/* $VF was: spr┈⇆ */(Hashtable hashtable) {
      sprxqm sprxqm = new sprxqm(" ");
      Enumeration enumeration = hashtable.keys();

      while (enumeration.hasMoreElements()) {
         Integer integer = (Integer)enumeration.nextElement();
         if (this.spr_u233B__u21C6_/* $VF was: spr⌻⇆ */(integer)) {
            sprxqm.spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */((String)hashtable.get(integer));
         }
      }

      return sprxqm.toString();
   }
}
