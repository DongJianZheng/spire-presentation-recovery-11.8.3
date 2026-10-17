package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class sprwvd {
   private Map spr_u201D_;
   private List spr_u2031_ = new ArrayList();

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.size();
   }

   public sprwvd(Collection collection) {
      this.spr_u201D_ = new HashMap();

      Iterator iterator;
      for (Iterator iterator1 = iterator = collection.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         sprpod sprpod;
         sprsrd sprsrd = (sprpod = (sprpod)iterator.next()).spr_u2546__u201D_/* $VF was: spr╆” */();
         ArrayList arraylist;
         if ((arraylist = (ArrayList)this.spr_u201D_.get(sprsrd)) == null) {
            arraylist = new ArrayList(1);
            this.spr_u201D_.put(sprsrd, arraylist);
         }

         arraylist.add(sprpod);
      }

      this.spr_u2031_ = new ArrayList(collection);
   }

   public Collection spr_u2591__u21A0_/* $VF was: spr░↠ */() {
      return new ArrayList(this.spr_u2031_);
   }

   public sprpod spr_u2594__uFEFF__u2014_/* $VF was: spr▔﻿— */(sprsrd sprsrd) {
      Collection collection;
      return (collection = this.spr_u2590__u21A0_/* $VF was: spr▐↠ */(sprsrd)).size() == 0 ? null : (sprpod)collection.iterator().next();
   }

   public Collection spr_u2590__u21A0_/* $VF was: spr▐↠ */(sprsrd sprsrd) {
      if (sprsrd.spr_u2022_/* $VF was: spr• */() != null && sprsrd.spr_u2509__u21A0_/* $VF was: spr┉↠ */() != null) {
         ArrayList arraylist1 = new ArrayList();
         Collection collection;
         if ((collection = this.spr_u2590__u21A0_/* $VF was: spr▐↠ */(new sprsrd(sprsrd.spr_u2022_/* $VF was: spr• */(), sprsrd.spr_u00AC_/* $VF was: spr¬ */()))) != null) {
            arraylist1.addAll(collection);
         }

         Collection collection1;
         if ((collection1 = this.spr_u2590__u21A0_/* $VF was: spr▐↠ */(new sprsrd(sprsrd.spr_u2509__u21A0_/* $VF was: spr┉↠ */()))) != null) {
            arraylist1.addAll(collection1);
         }

         return arraylist1;
      } else {
         ArrayList arraylist;
         return (arraylist = (ArrayList)this.spr_u201D_.get(sprsrd)) == null ? new ArrayList() : new ArrayList(arraylist);
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 3;
      int k1 = (3 ^ 5) << 4 ^ 1;
      int l1 = 5 << 3 ^ 3 ^ 5;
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
}
