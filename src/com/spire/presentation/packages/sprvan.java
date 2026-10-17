package com.spire.presentation.packages;

import java.io.IOException;

public abstract class sprvan {
   public static String spr_u2594__u2501_/* $VF was: spr▔━ */(sprnvm sprnvm) {
      return spr_u224C__u2502_/* $VF was: spr≌│ */(sprnvm.spr_u251D__u2013_/* $VF was: spr┝– */(), sprnvm.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */());
   }

   public static sprco spr_u2447__u2502_/* $VF was: spr⑇│ */(sprju sprju, int i, boolean j, int k) throws IOException {
      return spr_u2446__u2502_/* $VF was: spr⑆│ */(sprju, 128, i, (boolean)j, k);
   }

   public static sprco spr_u21A1__u2503_/* $VF was: spr↡┃ */(sprju sprju, int i, int j) throws IOException {
      return !sprju.spr_u2476__u2013_/* $VF was: spr⑶– */(i, j) ? null : sprju.spr_u251E__u2013_/* $VF was: spr┞– */();
   }

   public static sprnvm spr_u3020__u2501_/* $VF was: spr〠━ */(sprnvm sprnvm, int i) {
      return spr_u244A__u2502_/* $VF was: spr⑊│ */(sprnvm, 128, i);
   }

   public static sprco spr_u2476__u2502_/* $VF was: spr⑶│ */(sprju sprju, int i, int j, boolean k, int l) throws IOException {
      return !sprju.spr_u2476__u2013_/* $VF was: spr⑶– */(i, j) ? null : sprju.spr_u3027__uFEFF__u2014_/* $VF was: spr〧﻿— */((boolean)k, l);
   }

   public static sprnvm spr_u215A__u2501_/* $VF was: spr⅚━ */(sprnvm sprnvm, int i, int j) {
      if (!sprnvm.spr_u2476__u2013_/* $VF was: spr⑶– */(i, j)) {
         String s = spr_u224C__u2502_/* $VF was: spr≌│ */(i, j);
         String s1 = spr_u2594__u2501_/* $VF was: spr▔━ */(sprnvm);
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, spruwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("d{QfBwDg\u0001"))
               .append(s)
               .append(sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bQZB\u001bGNQ\u001bCTPUA\u001b"))
               .append(s1)
               .toString()
         );
      } else {
         return sprnvm;
      }
   }

   public static sprju spr_u203B__u2503_/* $VF was: spr※┃ */(sprju sprju, int i, int j, int k, int l) throws IOException {
      return spr_u2524__u2502_/* $VF was: spr┤│ */(sprju, i, j).spr_u201C__u2013_/* $VF was: spr“– */(k, l);
   }

   public static sprco spr_u2554__u2502_/* $VF was: spr╔│ */(sprju sprju, int i) throws IOException {
      return spr_uFE3B__u2503_/* $VF was: spr︻┃ */(sprju, 128, i);
   }

   public static sprxgf spr_u203C__u2502_/* $VF was: spr‼│ */(sprnvm sprnvm, int i, boolean j, int k) {
      return spr_u258A__u2502_/* $VF was: spr▊│ */(sprnvm, 128, i, (boolean)j, k);
   }

   public static sprqqe spr_u2158__u2501_/* $VF was: spr⅘━ */(sprnvm sprnvm, int i) {
      return spr_u00AC__u2503_/* $VF was: spr¬┃ */(sprnvm, 128, i);
   }

   public static sprju spr_u322F__u20E0__u2502_/* $VF was: spr㈯⃠│ */(sprju sprju, int i, int j) throws IOException {
      return !sprju.spr_u2476__u2013_/* $VF was: spr⑶– */(i, j) ? null : sprju.spr_u2553__u2013_/* $VF was: spr╓– */();
   }

   public static sprnvm spr_u244A__u2502_/* $VF was: spr⑊│ */(sprnvm sprnvm, int i, int j) {
      return spr_u215A__u2501_/* $VF was: spr⅚━ */(sprnvm, i, j).spr_u251E__u2502_/* $VF was: spr┞│ */();
   }

   public static sprju spr_u25A0__u2501_/* $VF was: spr■━ */(sprju sprju, int i, int j, int k) throws IOException {
      return spr_u2122__u2501_/* $VF was: spr™━ */(sprju, 128, i, j, k);
   }

   public static sprnvm spr_u2327__u2502_/* $VF was: spr⌧│ */(sprnvm sprnvm, int i, int j, int k) {
      return spr_u2533__u2502_/* $VF was: spr┳│ */(sprnvm, 128, i, j, k);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 3 << 3 ^ 3;
      int k1 = (2 ^ 5) << 3 ^ 3 ^ 5;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 1;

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

   public static sprqqe spr_u00AC__u2503_/* $VF was: spr¬┃ */(sprnvm sprnvm, int i, int j) {
      return !sprnvm.spr_u2476__u2013_/* $VF was: spr⑶– */(i, j) ? null : sprnvm.spr_u2525__u2502_/* $VF was: spr┥│ */();
   }

   public static sprqqe spr_u2242__u2502_/* $VF was: spr≂│ */(sprnvm sprnvm, int i, int j) {
      return spr_u215A__u2501_/* $VF was: spr⅚━ */(sprnvm, i, j).spr_u2525__u2502_/* $VF was: spr┥│ */();
   }

   public static sprco spr_u222E__u2502_/* $VF was: spr∮│ */(sprju sprju, int i) throws IOException {
      return spr_u21A1__u2503_/* $VF was: spr↡┃ */(sprju, 128, i);
   }

   public static sprju spr_u2013__u2503_/* $VF was: spr–┃ */(sprju sprju, int i, int j) throws IOException {
      return spr_u2524__u2502_/* $VF was: spr┤│ */(sprju, i, j).spr_u2553__u2013_/* $VF was: spr╓– */();
   }

   public static sprju spr_u2524__u2502_/* $VF was: spr┤│ */(sprju sprju, int i, int j) {
      if (!sprju.spr_u2476__u2013_/* $VF was: spr⑶– */(i, j)) {
         String s = spr_u224C__u2502_/* $VF was: spr≌│ */(i, j);
         String s1 = spr_u2519__u2502_/* $VF was: spr┙│ */(sprju);
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, spruwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("d{QfBwDg\u0001"))
               .append(s)
               .append(sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bQZB\u001bGNQ\u001bCTPUA\u001b"))
               .append(s1)
               .toString()
         );
      } else {
         return sprju;
      }
   }

   public static sprnvm spr_u2159__u2502_/* $VF was: spr⅙│ */(sprnvm sprnvm, int i) {
      return spr_u2555__u2502_/* $VF was: spr╕│ */(sprnvm, 128, i);
   }

   public static sprju spr_u246B__u2502_/* $VF was: spr⑫│ */(sprju sprju, int i) throws IOException {
      return spr_u322F__u20E0__u2502_/* $VF was: spr㈯⃠│ */(sprju, 128, i);
   }

   public static sprnvm spr_u215B__u2502_/* $VF was: spr⅛│ */(sprnvm sprnvm, int i, int j, int k, int l) {
      return !sprnvm.spr_u2476__u2013_/* $VF was: spr⑶– */(i, j) ? null : sprnvm.spr_u25CD__u2502_/* $VF was: spr◍│ */(k, l);
   }

   public static String spr_u2519__u2502_/* $VF was: spr┙│ */(sprju sprju) {
      return spr_u224C__u2502_/* $VF was: spr≌│ */(sprju.spr_u251D__u2013_/* $VF was: spr┝– */(), sprju.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */());
   }

   public static sprnvm spr_u322B__u20E1__u2502_/* $VF was: spr㈫⃡│ */(sprnvm sprnvm, int i, int j, int k) {
      return spr_u215B__u2502_/* $VF was: spr⅛│ */(sprnvm, 128, i, j, k);
   }

   public static sprnvm spr_u2533__u2502_/* $VF was: spr┳│ */(sprnvm sprnvm, int i, int j, int k, int l) {
      return spr_u215A__u2501_/* $VF was: spr⅚━ */(sprnvm, i, j).spr_u25CD__u2502_/* $VF was: spr◍│ */(k, l);
   }

   public static sprxgf spr_u2122__u2502_/* $VF was: spr™│ */(sprnvm sprnvm, int i, int j, boolean k, int l) {
      return spr_u215A__u2501_/* $VF was: spr⅚━ */(sprnvm, i, j).spr_u25A4__u2501_/* $VF was: spr▤━ */((boolean)k, l);
   }

   public static sprxgf spr_u258A__u2502_/* $VF was: spr▊│ */(sprnvm sprnvm, int i, int j, boolean k, int l) {
      return !sprnvm.spr_u2476__u2013_/* $VF was: spr⑶– */(i, j) ? null : sprnvm.spr_u25A4__u2501_/* $VF was: spr▤━ */((boolean)k, l);
   }

   public static sprnvm spr_u2555__u2502_/* $VF was: spr╕│ */(sprnvm sprnvm, int i, int j) {
      return !sprnvm.spr_u2476__u2013_/* $VF was: spr⑶– */(i, j) ? null : sprnvm.spr_u251E__u2502_/* $VF was: spr┞│ */();
   }

   public static sprqqe spr_u2523__u2502_/* $VF was: spr┣│ */(sprnvm sprnvm, int i) {
      return spr_u2242__u2502_/* $VF was: spr≂│ */(sprnvm, 128, i);
   }

   public static String spr_u2542__u2502_/* $VF was: spr╂│ */(sprvxm sprvxm) {
      return spr_u224C__u2502_/* $VF was: spr≌│ */(sprvxm.spr_u251D__u2013_/* $VF was: spr┝– */(), sprvxm.spr_u2155__u2502_/* $VF was: spr⅕│ */());
   }

   public static String spr_u224C__u2502_/* $VF was: spr≌│ */(int i, int j) {
      switch (i) {
         case 64:
            return new StringBuilder().insert(0, spruwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("zBqSmJbBuJnM\u0001")).append(j).append("]").toString();
         case 128:
            return new StringBuilder().insert(0, sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("`ftko`cq\u001b")).append(j).append("]").toString();
         case 192:
            return new StringBuilder().insert(0, spruwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("zSsJwBuF\u0001")).append(j).append("]").toString();
         default:
            return new StringBuilder().insert(0, sprukq.spr_u2156__u201C_/* $VF was: spr⅖“ */("`pulm`ivzi\u001b")).append(j).append("]").toString();
      }
   }

   public static sprco spr_u257C__u2502_/* $VF was: spr╼│ */(sprju sprju, int i, boolean j, int k) throws IOException {
      return spr_u2476__u2502_/* $VF was: spr⑶│ */(sprju, 128, i, (boolean)j, k);
   }

   public static sprxgf spr_u2019__u2502_/* $VF was: spr’│ */(sprnvm sprnvm, int i, boolean j, int k) {
      return spr_u2122__u2502_/* $VF was: spr™│ */(sprnvm, 128, i, (boolean)j, k);
   }

   public static sprco spr_uFE3B__u2503_/* $VF was: spr︻┃ */(sprju sprju, int i, int j) throws IOException {
      return spr_u2524__u2502_/* $VF was: spr┤│ */(sprju, i, j).spr_u251E__u2013_/* $VF was: spr┞– */();
   }

   public static sprju spr_u2546__u2502_/* $VF was: spr╆│ */(sprju sprju, int i, int j, int k) throws IOException {
      return spr_u203B__u2503_/* $VF was: spr※┃ */(sprju, 128, i, j, k);
   }

   public static sprco spr_u2446__u2502_/* $VF was: spr⑆│ */(sprju sprju, int i, int j, boolean k, int l) throws IOException {
      return spr_u2524__u2502_/* $VF was: spr┤│ */(sprju, i, j).spr_u3027__uFEFF__u2014_/* $VF was: spr〧﻿— */((boolean)k, l);
   }

   public static sprju spr_u2122__u2501_/* $VF was: spr™━ */(sprju sprju, int i, int j, int k, int l) throws IOException {
      return !sprju.spr_u2476__u2013_/* $VF was: spr⑶– */(i, j) ? null : sprju.spr_u201C__u2013_/* $VF was: spr“– */(k, l);
   }

   public static sprju spr_u2030__u2503_/* $VF was: spr‰┃ */(sprju sprju, int i) throws IOException {
      return spr_u2013__u2503_/* $VF was: spr–┃ */(sprju, 128, i);
   }
}
