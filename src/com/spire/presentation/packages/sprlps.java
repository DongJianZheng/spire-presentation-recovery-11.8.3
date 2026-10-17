package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprlps {
   public static sproau spr_u25A7__u2556_/* $VF was: spr▧╖ */(sprncu sprncu, String s) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      sproau a;
      if ((a = spr_u322D__u20DF__u2556_/* $VF was: spr㈭⃟╖ */(sprncu, s)) == null) {
         a = sprncu.spr_u2529__u254B_/* $VF was: spr┩╋ */().spr_u322F__u20E0__u00AE_/* $VF was: spr㈯⃠® */();
         a.spr_u2540__u2555_/* $VF was: spr╀╕ */(
            sprztf.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\u0017^\u0002\u001c\u0013D\u0012\u0016\u000eYE")
               + s
               + spreqm.spr_u2156__u201C_/* $VF was: spr⅖“ */("49ntzwe#f$4qbmf#96ez~|{xe7yiswntz\u007fyk{xbj8vd~9id|e|xmwm\u007fvxtz6$)&/9twpx;(%9i,|nm(")
         );
      }

      return a;
   }

   public static sprywq spr_u2593__u2557_/* $VF was: spr▓╗ */(sprncu sprncu, String s) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (sprncu == null) {
         return null;
      }

      sproau[] a;
      int i = (a = sprncu.spr_u233A__u2550_/* $VF was: spr⌺═ */()).length;

      int ax;
      for (int k = ax = 0; k < i; k = ++ax) {
         sproau axx;
         sprkgr axxx;
         if ((axxx = (axx = a[ax]).spr_u2046__u2512_/* $VF was: spr⁆┒ */().spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u2042_/* $VF was: spr⁂ */().spr_u00B6__u06E9__uFEFF__u2014_/* $VF was: spr¶۩﻿— */("uri"))
               != null
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(axxx.spr_u2540_/* $VF was: spr╀ */(), s)) {
            return axx.spr_u2046__u2512_/* $VF was: spr⁆┒ */();
         }
      }

      return null;
   }

   public static sprpiu spr_u322D__u20DF__u2556_/* $VF was: spr㈭⃟╖ */(sprncu sprncu, String s) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (sprncu == null) {
         return null;
      }

      sproau[] a;
      int i = (a = sprncu.spr_u233A__u2550_/* $VF was: spr⌺═ */()).length;

      int ax;
      for (int k = ax = 0; k < i; k = ++ax) {
         sproau axx;
         sprkgr axxx;
         if ((axxx = (axx = a[ax]).spr_u2046__u2512_/* $VF was: spr⁆┒ */().spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u2042_/* $VF was: spr⁂ */().spr_u00B6__u06E9__uFEFF__u2014_/* $VF was: spr¶۩﻿— */("uri"))
               != null
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(axxx.spr_u2540_/* $VF was: spr╀ */(), s)) {
            return (sprpiu)axx;
         }
      }

      return null;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3 ^ 3;
      int k1 = (3 ^ 5) << 3;
      int l1 = (3 ^ 5) << 3 ^ 2;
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
