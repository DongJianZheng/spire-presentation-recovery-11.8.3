package com.spire.presentation.packages;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

@sprtea
public final class spreno {
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 1;

   public static Set<String> spr_u00A7__u2503_/* $VF was: spr§┃ */(int i) {
      HashSet hashset = new HashSet();
      if ((1 & i) == 1) {
         hashset.add(
            spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\b\u0001\t\u001d\u0010>\u0014\u001c\u00181\u001c\u00029\u0013\t\u0013;\u001b\u0011\u001e-\u0013\t\u001a")
         );
      }

      if ((2 & i) == 2) {
         hashset.add(sprdlg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Egufi\u007fJ{hwEsvVgfg^o|cBgfn"));
      }

      return hashset;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 3 << 1;
      int k1 = (3 ^ 5) << 4 ^ 2 << 1;
      int l1 = (3 ^ 5) << 4 ^ 2 ^ 5;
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

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 1:

            return spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\b\u0001\t\u001d\u0010>\u0014\u001c\u00181\u001c\u00029\u0013\t\u0013;\u001b\u0011\u001e-\u0013\t\u001a");
         case 2:
            return sprdlg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Egufi\u007fJ{hwEsvVgfg^o|cBgfn");
         default:
            return spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "(\u001c\u0016\u001c\u0012\u0005\u0013R>\u0007\u000e\u0006\u0012\u001f1\u001b\u0013\u0017>\u0013\r6\u001c\u0006\u001cR\u000b\u0013\u0011\u0007\u0018\\"
            );
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 1:

            return sprdlg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Egufi\u007fJ{hwEsvVgfgTo~jBgfn");
         case 2:
            return spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\b\u0001\t\u001d\u0010>\u0014\u001c\u00181\u001c\u00029\u0013\t\u00131\u001b\u0013\u0017-\u0013\t\u001a");
         default:
            return sprdlg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ghyh}q|&Qsar}k^o|cQgbBsrs&dg~sw(");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return new int[]{1, 2};
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\b\u0001\t\u001d\u0010>\u0014\u001c\u00181\u001c\u00029\u0013\t\u0013;\u001b\u0011\u001e-\u0013\t\u001a")
         .equals(s)) {
         return 1;
      } else if (sprdlg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Egufi\u007fJ{hwEsvVgfg^o|cBgfn").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(
            spriifa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "'\u0013\u0019\u0013\u001d\n\u001c]1\b\u0001\t\u001d\u0010>\u0014\u001c\u00181\u001c\u00029\u0013\t\u0013]\u001c\u001c\u001f\u0018\\"
            )
         );
      }
   }

   public static int spr_u3027__u2501_/* $VF was: spr〧━ */(Set<String> set) {
      int i = 0;

      Iterator iterator;
      for (Iterator iterator1 = iterator = set.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         String s = (String)iterator.next();
         i |= spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(s);
      }

      return i;
   }
}
