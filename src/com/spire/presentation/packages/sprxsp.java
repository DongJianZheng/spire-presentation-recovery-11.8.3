package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprxsp {
   private static final int spr_u2018_ = 57343;
   private static final int spr_u2020_ = 56319;
   private static final int spr_u2026_ = 1114111;
   private static final int spr_u203C_ = 65536;
   private static final int spr_u201D_ = 55296;
   private static final int spr_u2031_ = 56320;

   public static boolean spr_u258B__u252A_/* $VF was: spr▋┪ */(int i) {
      return 6144 <= i && i <= 6399;
   }

   public static String spr_u253A__u252A_/* $VF was: spr┺┪ */(int i) {
      if (!spr_u2510__u252A_/* $VF was: spr┐┪ */(i)) {
         throw new IllegalArgumentException(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u00140\u0014/\u00106\u00100U,\u0014/\u0010xU7\u0001$Fp6*\u00140"));
      } else if (spr_u2449__u252A_/* $VF was: spr⑉┪ */(i)) {
         char c0 = (char)((i - 65536) / 1024 + 55296);
         char c1 = (char)((i - 65536) % 1024 + 56320);
         char[] achar = new char[2];
         boolean flag = true;
         achar[0] = c0;
         achar[1] = c1;
         return new String(achar);
      } else {
         return sprraia.spr_u203C__u222B__uFEFF__u2014_/* $VF was: spr‼∫﻿— */((char)i, 1);
      }
   }

   public static boolean spr_u232D__u2523_/* $VF was: spr⌭┣ */(int i) {
      return 3584 <= i && i <= 3711;
   }

   public static int spr_u2512__u252A_/* $VF was: spr┒┪ */(int i) {
      if (!spr_u2510__u252A_/* $VF was: spr┐┪ */(i)) {
         throw new IllegalArgumentException(sprjsr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u0010)\u00106\u0014/\u0014)Q5\u00106\u0014aQ.\u0005=Bi23\u0010)"));
      } else {
         return spr_u2449__u252A_/* $VF was: spr⑉┪ */(i) ? 2 : 1;
      }
   }

   public static String spr_u00A9__u2523_/* $VF was: spr©┣ */(String s) {
      boolean flag = false;
      boolean flag1;
      int i;
      int l = i = 0;

      while (true) {
         if (l >= s.length()) {
            flag1 = flag;
            break;
         }

         if (sprvmp.spr_u2530__u252A_/* $VF was: spr┰┪ */(s.charAt(i)) != s.charAt(i)) {
            flag1 = flag = true;
            break;
         }

         l = ++i;
      }

      if (!flag1) {
         return s;
      }

      char[] achar1 = new char[s.length()];
      char c0 = '\u0001';
      char[] achar = achar1;

      int j;
      for (int k = j = 0; k < s.length(); k = j) {
         int i1 = j;
         c0 = sprvmp.spr_u2530__u252A_/* $VF was: spr┰┪ */(s.charAt(j));
         j++;
         achar[i1] = c0;
      }

      return new String(achar);
   }

   public static void spr_u2582__u252A_/* $VF was: spr▂┪ */(StringBuilder stringbuilder, int i) {
      if (!spr_u2510__u252A_/* $VF was: spr┐┪ */(i)) {
         throw new IllegalArgumentException(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u00140\u0014/\u00106\u00100U,\u0014/\u0010xU7\u0001$Fp6*\u00140"));
      }

      if (spr_u2449__u252A_/* $VF was: spr⑉┪ */(i)) {
         char c0 = (char)((i - 65536) / 1024 + 55296);
         char c1 = (char)((i - 65536) % 1024 + 56320);
         stringbuilder.append(c0);
         stringbuilder.append(c1);
      } else {
         stringbuilder.append((char)i);
      }
   }

   public static boolean spr_u00A7__u2523_/* $VF was: spr§┣ */(char i) {
      return i >= 55296 && i <= 56319;
   }

   public static boolean spr_u222D__u252A_/* $VF was: spr∭┪ */(int i) {
      return i >= 57344 && i <= 63743 || i >= 983040 && i <= 1048573 || i >= 1048576 && i <= 1114109;
   }

   public static int[] spr_u2541__u252A_/* $VF was: spr╁┪ */(String s) {
      if (sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s)) {
         int[] aint = new int[0];
         boolean flag = true;
         return aint;
      }

      sprtvp sprtvp = com.spire.presentation.packages.sprtvp.spr_u2022__u2521_/* $VF was: spr•┡ */();
      Iterator iterator;
      Iterator iterator1 = iterator = new sprcop(s).iterator();

      while (iterator1.hasNext()) {
         int i = (Integer)iterator.next();
         iterator1 = iterator;
         sprtvp.spr_u2554__u00B6_/* $VF was: spr╔¶ */(i);
      }

      return sprtvp.spr_u2584__u222B_/* $VF was: spr▄∫ */();
   }

   public static boolean spr_u2503__u252A_/* $VF was: spr┃┪ */(char i) {
      return i >= 56320 && i <= 57343;
   }

   public static boolean spr_u2109__u252A_/* $VF was: spr℉┪ */(char i) {
      return spr_u00A7__u2523_/* $VF was: spr§┣ */((char)i) || spr_u2503__u252A_/* $VF was: spr┃┪ */((char)i);
   }

   public static boolean spr_u2449__u252A_/* $VF was: spr⑉┪ */(int i) {
      return i >= 65536 && i <= 1114111;
   }

   public static boolean spr_u2157__u252A_/* $VF was: spr⅗┪ */(int i) {
      return 1536 <= i && i <= 1791 || 1872 <= i && i <= 1919 || 2208 <= i && i <= 2303 || 64336 <= i && i <= 65023 || 65136 <= i && i <= 65279;
   }

   public static int spr_u00B6__u2523_/* $VF was: spr¶┣ */(char i, char j) {
      if (!spr_u00A7__u2523_/* $VF was: spr§┣ */((char)i)) {
         throw new IllegalArgumentException(
            sprjsr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u0010)\u00106\u0014/\u0014)Q5\u00106\u0014aQ7\u0014:\u0015\b\u0004)\u00034\u0016:\u0005>")
         );
      } else if (!spr_u2503__u252A_/* $VF was: spr┃┪ */((char)j)) {
         throw new IllegalArgumentException(
            sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u00140\u0014/\u00106\u00100U,\u0014/\u0010xU6\u0014+\u0019\u0011\u00000\u0007-\u0012#\u0001'")
         );
      } else {
         return (i - 55296) * 1024 + (j - 56320) + 65536;
      }
   }

   public static boolean spr_u2510__u252A_/* $VF was: spr┐┪ */(int i) {
      return i >= 0 && i <= 1114111;
   }

   public static String spr_u215D__u252A_/* $VF was: spr⅝┪ */(int[] aint) {
      if (aint != null && aint.length >= 1) {
         StringBuilder stringbuilder = new StringBuilder();
         int[] aint1 = aint;
         int i = aint.length;

         int j;
         for (int k = j = 0; k < i; k = j) {
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, spr_u253A__u252A_/* $VF was: spr┺┪ */(aint1[j++]));
         }

         return stringbuilder.toString();
      } else {
         return "";
      }
   }

   public static boolean spr_u06E9__u2523_/* $VF was: spr۩┣ */(String s, int i) {
      if (s == null) {
         throw new NullPointerException("s");
      } else if (i >= 0 && i < s.length()) {
         return spr_u00A7__u2523_/* $VF was: spr§┣ */(s.charAt(i)) && i + 1 < s.length() && spr_u2503__u252A_/* $VF was: spr┃┪ */(s.charAt(i + 1));
      } else {
         throw new IllegalArgumentException(sprjsr.spr_u2156__u201C_/* $VF was: spr⅖“ */("!:\u0003:\u001c>\u0005>\u0003{\u001f:\u001c>K{\u00014\u00022\u00052\u001e5"));
      }
   }

   public static int spr_u2525__u252A_/* $VF was: spr┥┪ */(String s, int i) {
      if (s == null) {
         throw new NullPointerException("s");
      } else if (i < 0 || i >= s.length()) {
         throw new IllegalArgumentException(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("%#\u0007#\u0018'\u0001'\u0007b\u001b#\u0018'Ob\u0005-\u0006+\u0001+\u001a,"));
      } else {
         return spr_u06E9__u2523_/* $VF was: spr۩┣ */(s, i) ? spr_u00B6__u2523_/* $VF was: spr¶┣ */(s.charAt(i), s.charAt(i + 1)) : s.charAt(i);
      }
   }

   public static String spr_u257F__u252A_/* $VF was: spr╿┪ */(int[] aint, int i, int j) {
      if (aint == null || aint.length < 1) {
         return "";
      }

      if (i < 0 || i >= aint.length) {
         throw new IllegalArgumentException(sprjsr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u0010)\u00106\u0014/\u0014)Q5\u00106\u0014aQ(\u0005:\u0003/"));
      }

      if (j >= i && j <= aint.length) {
         StringBuilder stringbuilder = new StringBuilder();

         int k;
         for (int l = k = i; l < j; l = k) {
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, spr_u253A__u252A_/* $VF was: spr┺┪ */(aint[k++]));
         }

         return stringbuilder.toString();
      } else {
         throw new IllegalArgumentException(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u00140\u0014/\u00106\u00100U,\u0014/\u0010xU'\u001b&"));
      }
   }

   public static String spr_u3028__u2522_/* $VF was: spr〨┢ */(String s) {
      StringBuilder stringbuilder = new StringBuilder();
      Iterator iterator;
      Iterator iterator1 = iterator = new sprcop(s).iterator();

      while (true) {
         if (!iterator1.hasNext()) {
            break;
         }

         int i;
         if ((i = (Integer)iterator.next()) == 0) {
            break;
         }

         sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, spr_u253A__u252A_/* $VF was: spr┺┪ */(i));
         iterator1 = iterator;
      }

      return stringbuilder.toString();
   }
}
