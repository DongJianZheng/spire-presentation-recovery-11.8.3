package com.spire.presentation.packages;

import java.util.Comparator;

public abstract class sprujha {
   public abstract void spr_u25CF__u21A0__uFEFF__u2014_/* $VF was: spr●↠﻿— */(sprdsa sprdsa);

   public abstract String spr_u252F__u21AE__uFEFF__u2014_/* $VF was: spr┯↮﻿— */();

   public abstract int spr_u246B__u2018_/* $VF was: spr⑫‘ */();

   public static sprujha spr_u253D__u21AE__uFEFF__u2014_/* $VF was: spr┽↮﻿— */(String s, sprdsa sprdsa) {
      return spr_u222B__u21AE__uFEFF__u2014_/* $VF was: spr∫↮﻿— */(s, sprdsa, null);
   }

   public abstract void spr_u2328__u21AE__uFEFF__u2014_/* $VF was: spr⌨↮﻿— */(Object object, int i, int j, String s, int k);

   public static sprujha spr_u222B__u21AE__uFEFF__u2014_/* $VF was: spr∫↮﻿— */(String s, sprdsa sprdsa, sprowa sprowa) {
      sprfzga sprfzga = new sprfzga(sprowa);
      sprqjha sprqjha = new sprqjha(s, sprfzga.spr_u252F__u203B__uFEFF__u2014_/* $VF was: spr┯※﻿— */(s));
      sprqjha.spr_u25CF__u21A0__uFEFF__u2014_/* $VF was: spr●↠﻿— */(sprdsa);
      return sprqjha;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 3 ^ 5;
      int l1 = 5 << 4 ^ 2 << 1;
      int i2 = 5 << 4 ^ 1;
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

   public abstract sprujha spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();

   public abstract void spr_u25D0__u21A0__uFEFF__u2014_/* $VF was: spr◐↠﻿— */(sprpiga sprpiga);

   public static sprujha spr_u252F__u203B__uFEFF__u2014_/* $VF was: spr┯※﻿— */(String s) {
      return spr_u222B__u21AE__uFEFF__u2014_/* $VF was: spr∫↮﻿— */(s, null, null);
   }

   public abstract void spr_u2523__u21AE__uFEFF__u2014_/* $VF was: spr┣↮﻿— */(Object object, Comparator comparator);
}
