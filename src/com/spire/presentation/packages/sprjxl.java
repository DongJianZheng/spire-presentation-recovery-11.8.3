package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class sprjxl {
   private final sprjx spr_u201D_;
   private final sprmrl spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = (2 ^ 5) << 4 ^ 1;
      int k1 = (3 ^ 5) << 4 ^ 1;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 3;

      while (i1 >= 0) {
         int j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   public sprjxl(sprjx sprjx, sprjj sprjj) {
      this.spr_u201D_ = sprjx;
      this.spr_u2031_ = new sprmrl(sprjj);
   }

   public List spr_u2527__u2476_/* $VF was: spr┧⑶ */(String s) throws sprixl {
      sprnvl sprnvl = this.spr_u2031_.spr_u2500__u2476_/* $VF was: spr─⑶ */(s);
      List list = this.spr_u201D_.spr_u250D__u2013_/* $VF was: spr┍– */(sprnvl.spr_u2019__u2500_/* $VF was: spr’─ */()).spr_u2510__u2013_/* $VF was: spr┐– */();
      ArrayList arraylist = new ArrayList(list.size());

      for (Object __recoveredObject51 : list) { sprbtl sprbtl = (sprbtl)__recoveredObject51;
         if (sprnvl.spr_u2021_/* $VF was: spr‡ */(sprbtl)) {
            arraylist.add(sprbtl.spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */());
         }
      }

      return Collections.unmodifiableList(arraylist);
   }
}
