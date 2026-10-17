package com.spire.presentation.packages;

public abstract class sprqsia {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 3 ^ 2 ^ 5;
      int l1 = (2 ^ 5) << 3 ^ 2 ^ 5;
      int i2 = 5 << 4 ^ 5;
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

   public abstract boolean spr_u25A6__u224B__uFEFF__u2014_/* $VF was: spr▦≋﻿— */();

   public abstract boolean spr_u2156__u224C__uFEFF__u2014_/* $VF was: spr⅖≌﻿— */();

   public abstract boolean spr_u203C__u224C__uFEFF__u2014_/* $VF was: spr‼≌﻿— */();

   public abstract int spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();

   public abstract int spr_u252C__u224C__uFEFF__u2014_/* $VF was: spr┬≌﻿— */();

   public abstract boolean spr_u215A__u224B__uFEFF__u2014_/* $VF was: spr⅚≋﻿— */();

   public abstract boolean spr_u25A4__u224B__uFEFF__u2014_/* $VF was: spr▤≋﻿— */();
}
