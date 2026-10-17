package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Enumeration;

public class sprzsd {
   private sprrve spr_u2031_;

   public sprzsd(sprrve sprrve) {
      this.spr_u2031_ = sprrve;
   }

   public spro spr_u2121__u201D_/* $VF was: spr℡” */() {
      sprere sprere;
      if ((sprere = this.spr_u2031_.spr_u2121__u201D_/* $VF was: spr℡” */()) != null) {
         ArrayList arraylist = new ArrayList(sprere.spr_u2339_/* $VF was: spr⌹ */());
         Enumeration enumeration = sprere.spr_u2532__u222B_/* $VF was: spr┲∫ */();

         while (enumeration.hasMoreElements()) {
            sprvva sprvva;
            if ((sprvva = ((spra)enumeration.nextElement()).spr_u201C_/* $VF was: spr“ */()) instanceof sprbne) {
               arraylist.add(new spreud(sproje.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva)));
            }
         }

         return new sprltd(arraylist);
      } else {
         return new sprltd(new ArrayList());
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int l1 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
      int i2 = (2 ^ 5) << 3;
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

   public spro spr_u233B__u2021_/* $VF was: spr⌻‡ */() {
      sprere sprere;
      if ((sprere = this.spr_u2031_.spr_u233B__u2021_/* $VF was: spr⌻‡ */()) != null) {
         ArrayList arraylist = new ArrayList(sprere.spr_u2339_/* $VF was: spr⌹ */());
         Enumeration enumeration = sprere.spr_u2532__u222B_/* $VF was: spr┲∫ */();

         while (enumeration.hasMoreElements()) {
            sprvva sprvva;
            if ((sprvva = ((spra)enumeration.nextElement()).spr_u201C_/* $VF was: spr“ */()) instanceof sprbne) {
               arraylist.add(new sprcyd(sprcge.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva)));
            }
         }

         return new sprltd(arraylist);
      } else {
         return new sprltd(new ArrayList());
      }
   }

   public sprrve spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u2031_;
   }
}
