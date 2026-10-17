package com.spire.presentation.packages;

public abstract class sprpnia {
   public abstract sprqsia spr_u203C__u2247__uFEFF__u2014_/* $VF was: spr‼≇﻿— */();

   public abstract sprnuia spr_u250E__u224C__uFEFF__u2014_/* $VF was: spr┎≌﻿— */();

   public abstract sprapia spr_u215A__u224C__uFEFF__u2014_/* $VF was: spr⅚≌﻿— */();

   public abstract sprxoia spr_u2556__u224C__uFEFF__u2014_/* $VF was: spr╖≌﻿— */();

   public abstract sprmnia spr_u2593__u224B__uFEFF__u2014_/* $VF was: spr▓≋﻿— */();

   public abstract String spr_u2022__u2247__uFEFF__u2014_/* $VF was: spr•≇﻿— */();

   public abstract boolean spr_u2538__u224C__uFEFF__u2014_/* $VF was: spr┸≌﻿— */();

   public abstract boolean spr_u2509__u224C__uFEFF__u2014_/* $VF was: spr┉≌﻿— */();

   public abstract sprmnia spr_u25A0__u224B__uFEFF__u2014_/* $VF was: spr■≋﻿— */();

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 2;
      int l1 = 3 << 3 ^ 3;
      int i2 = 4 << 4 ^ 2 << 2 ^ 1;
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

   public abstract sprcxia spr_u2103__u224B__uFEFF__u2014_/* $VF was: spr℃≋﻿— */();

   public abstract sprmnia spr_u2590__u224C__uFEFF__u2014_/* $VF was: spr▐≌﻿— */();

   public abstract spruxia spr_u2592__u224C__uFEFF__u2014_/* $VF was: spr▒≌﻿— */();
}
