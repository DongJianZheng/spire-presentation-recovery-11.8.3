package com.spire.presentation.packages;

@sprila
public final class sprrwja {
   public static final String spr_u201D_ = "False";
   public static final String spr_u2031_ = "True";

   public static boolean spr_u2440__u2447__uFEFF__u2014_/* $VF was: spr⑀⑇﻿— */(boolean i, boolean j) {
      return i == j;
   }

   public static boolean spr_u2013__u2447__uFEFF__u2014_/* $VF was: spr–⑇﻿— */(String s, boolean[] aboolean) {
      aboolean[0] = false;
      if (s == null) {
         return false;
      }

      s = sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);

      try {
         aboolean[0] = spr_u251E__u2512_/* $VF was: spr┞┒ */(s);
         return true;
      } catch (sprrpha sprrpha) {
         return false;
      }
   }

   public static boolean spr_u2510__u2447__uFEFF__u2014_/* $VF was: spr┐⑇﻿— */(boolean i, Object object) {
      return object == null || object.getClass() != Boolean.class ? false : sprpkja.spr_u253F__u2018_/* $VF was: spr┿‘ */(object) == i;
   }

   public static String spr_u224B__u2447__uFEFF__u2014_/* $VF was: spr≋⑇﻿— */(boolean i, sprcta sprcta) {
      return spr_u2159__u215F_/* $VF was: spr⅙⅟ */((boolean)i);
   }

   public static String spr_u2159__u215F_/* $VF was: spr⅙⅟ */(boolean i) {
      return !i ? "False" : "True";
   }

   public static int spr_u250A__u2447__uFEFF__u2014_/* $VF was: spr┊⑇﻿— */(boolean i, Object object) {
      if (object == null) {
         return 1;
      } else if (object.getClass() != Boolean.class) {
         throw new sprquha(sprxgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("~a[fRw\u0011jB#_lE#P#sl^oTb_-"));
      } else {
         boolean flag = sprpkja.spr_u253F__u2018_/* $VF was: spr┿‘ */(object);
         if (i && !flag) {
            return 1;
         } else {
            return i == flag ? 0 : -1;
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 << 3 ^ 5;
      int l1 = 5 << 4 ^ 4 << 1;
      int i2 = (3 ^ 5) << 4 ^ 2 << 2 ^ 3;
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

   public static boolean spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      if (s == null) {
         throw new sprkyja("value");
      } else if (sprraia.spr_u322D__u20DF__u21C6__uFEFF__u2014_/* $VF was: spr㈭⃟⇆﻿— */(s = sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s), "True", true, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */())
         == 0) {
         return true;
      } else if (sprraia.spr_u322D__u20DF__u21C6__uFEFF__u2014_/* $VF was: spr㈭⃟⇆﻿— */(s, "False", true, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()) == 0) {
         return false;
      } else {
         throw new sprrpha(sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("vnLzE/I|\u0000aO{\u0000jQzIyAcEaT/T`\u0000jI{HjR/t}Ujs{RfNh\u0000`R/fnL|E\\T}IaG!"));
      }
   }

   public static int spr_u2539__u201C_/* $VF was: spr┹“ */() {
      return 3;
   }

   public static int spr_u25A7__u2446__uFEFF__u2014_/* $VF was: spr▧⑆﻿— */(boolean i, boolean j) {
      if (i == j) {
         return 0;
      } else {
         return !i ? -1 : 1;
      }
   }

   public static int spr_u250E__u2447__uFEFF__u2014_/* $VF was: spr┎⑇﻿— */(boolean i) {
      return i ? 1 : 0;
   }
}
