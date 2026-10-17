package com.spire.presentation.packages;

import java.security.AccessController;

public class spruci {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3 ^ 3;
      int k1 = 3 ^ 5;
      int l1 = 5 << 4 ^ 3 << 1;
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

   public static java.lang.Class spr_u2023__u222F_(java.lang.Class arg0, java.lang.String arg1) {
      try {
         java.lang.ClassLoader recoveredValue0 = ((java.lang.Class)(arg0)).getClassLoader();
         java.lang.ClassLoader recoveredValue1 = recoveredValue0;
         if (!(recoveredValue0 == null)) {
            java.lang.Class recoveredValue2 = ((java.lang.ClassLoader)(recoveredValue1)).loadClass((java.lang.String)(arg1));
            return (java.lang.Class)(recoveredValue2);
         }
         com.spire.presentation.packages.sprgji recoveredValue4 = new com.spire.presentation.packages.sprgji((java.lang.String)(arg1));
         java.lang.Object recoveredValue5 = java.security.AccessController.doPrivileged((java.security.PrivilegedAction)(recoveredValue4));
         java.lang.Class recoveredValue6 = (java.lang.Class)((java.lang.Object)(recoveredValue5));
         return (java.lang.Class)(recoveredValue6);
      } catch (java.lang.ClassNotFoundException recoveredValue7) {
         return (java.lang.Class)(null);
      }
   }
}
