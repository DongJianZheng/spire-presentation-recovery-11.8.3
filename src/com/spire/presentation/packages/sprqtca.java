package com.spire.presentation.packages;

public final class sprqtca {
   public static sprjeq spr_u00B6__u2159_/* $VF was: spr¶⅙ */(sprvfia sprvfia) {
      sprvvja sprvvja = spr_u2578__u2158_/* $VF was: spr╸⅘ */(sprvfia);
      int i = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprsxca.spr_u3180__u2158_/* $VF was: sprㆀ⅘ */() & 2147483647L, 11) % sprvvja.spr_u2031__u2013_/* $VF was: spr‱– */();
      return (sprjeq)sprvvja.spr_u2557__u2018_/* $VF was: spr╗‘ */(i);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4;
      int k1 = 5 << 4 ^ (2 ^ 5) << 1;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      int i1 = k;
      byte b0 = 5;

      while (i1 >= 0) {
         j1 = i;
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

   public static long spr_u2122__u2158_/* $VF was: spr™⅘ */(sprvfia sprvfia, String s) {
      if (!sprvfia.spr_u2042__u222F__uFEFF__u2014_/* $VF was: spr⁂∯﻿— */()) {
         throw new sprquha(
            sprquy.spr_u2156__u201C_/* $VF was: spr⅖“ */(";W\u0001\u0018\u0014VU]\u001bM\u0018]\u0007Y\u0001Q\u001aVUL\fH\u0010"),
            sprrdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(".e>f\u001fr;n")
         );
      } else if (s.length() > 0 && sprmbka.spr_u25A6__u252A_/* $VF was: spr▦┪ */(s.charAt(0)) && sprraia.spr_u2522__u21C6__uFEFF__u2014_/* $VF was: spr┢⇆﻿— */(s, ',') < 0) {
         s = sprraia.spr_u2551__u21C6__uFEFF__u2014_/* $VF was: spr║⇆﻿— */(s, '-', '_');
         return sprjeq.spr_u2447__u252F_/* $VF was: spr⑇┯ */(sprvfia, s, false);
      } else {
         throw new sprquha();
      }
   }

   public static sprvvja spr_u2578__u2158_/* $VF was: spr╸⅘ */(sprvfia sprvfia) {
      if (!sprvfia.spr_u2042__u222F__uFEFF__u2014_/* $VF was: spr⁂∯﻿— */()) {
         throw new sprquha(
            sprquy.spr_u2156__u201C_/* $VF was: spr⅖“ */(";W\u0001\u0018\u0014VU]\u001bM\u0018]\u0007Y\u0001Q\u001aVUL\fH\u0010"),
            sprrdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(".e>f\u001fr;n")
         );
      } else {
         return sprjeq.spr_u2500__u252F_/* $VF was: spr─┯ */(sprvfia);
      }
   }
}
