package com.spire.presentation.packages;

public class sprvhq {
   public static String spr_u2018__u2530_/* $VF was: spr‘┰ */(String[] astring, String s) {
      int i;
      if ((i = astring.length) == 0) {
         return "";
      }

      StringBuilder stringbuilder;
      (stringbuilder = new StringBuilder()).append(astring[0]);
      int j = 1;

      for (int k = j; k < i; k = j) {
         stringbuilder.append(s).append(astring[j++]);
      }

      return stringbuilder.toString();
   }

   public static boolean spr_u253F__u2530_/* $VF was: spr┿┰ */(String[] astring, String s) {
      String[] astring1 = astring;
      int i = astring.length;

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         String s1 = astring1[j];
         if (s == null && s1 == null) {
            return true;
         }

         if (s != null && s.equalsIgnoreCase(s1)) {
            return true;
         }
      }

      return false;
   }
}
