package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprkpp {
   public static byte[] spr_u2031_;

   public static String spr_u2157__u2523_/* $VF was: spr⅗┣ */(float[] afloat) {
      StringBuilder stringbuilder;
      sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder = new StringBuilder(afloat.length * 10), "[");
      boolean flag = true;
      float[] afloat1 = afloat;
      int i = afloat1.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         float f = afloat1[j];
         StringBuilder stringbuilder1;
         if (!flag) {
            stringbuilder1 = stringbuilder;
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017F"));
         } else {
            flag = false;
            stringbuilder1 = stringbuilder;
         }

         j++;
         stringbuilder1.append(f);
      }

      sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, "]");
      return stringbuilder.toString();
   }

   public static float[] spr_u2592__u2523_/* $VF was: spr▒┣ */(float[] afloat, int i) {
      float[] afloat2 = new float[i];
      boolean flag = true;
      float[] afloat1 = afloat2;
      if (i > afloat.length) {
         i = afloat.length;
      }

      System.arraycopy(afloat, 0, afloat1, 0, i);
      return afloat1;
   }

   public static String spr_u251B__u252B_/* $VF was: spr┛┫ */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         return sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("XMzT");
      }

      StringBuilder stringbuilder = new StringBuilder();

      for (int k = j; k > 0; k = --j) {
         String s = sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d\u000b\\cTFF");
         Object[] aobject = new Object[1];
         boolean flag = true;
         Byte obyte = abyte[i];
         i++;
         aobject[0] = obyte;
         sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder, s, aobject);
      }

      return stringbuilder.toString();
   }

   public static int spr_u2533__u2523_/* $VF was: spr┳┣ */(String[] astring, String s) {
      int i;
      for (int j = i = 0; j < astring.length; j = ++i) {
         if (sprznp.spr_u00A9__u252A_/* $VF was: spr©┪ */(astring[i], s)) {
            return i;
         }
      }

      return -1;
   }

   public static int spr_u2020__u252B_/* $VF was: spr†┫ */(char[] achar, int i, int j, char k) {
      int l = i;
      int i1 = i + j - 1;

      while (l <= i1) {
         int j1 = l + i1 >> 1;
         char c0;
         if ((c0 = achar[j1]) == k) {
            return j1;
         }

         if (c0 < k) {
            l = j1 + 1;
         } else {
            i1 = j1 - 1;
         }
      }

      return ~l;
   }

   public static void spr_u00A9__u252B_/* $VF was: spr©┫ */(sprwvn sprwvn) {
      if (sprwvn == null) {
         sprgpja.spr_u25CD__u250A_/* $VF was: spr◍┊ */(sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("XMzT"));
      } else if (sprwvn.size() <= 0) {
         sprgpja.spr_u25CD__u250A_/* $VF was: spr◍┊ */(sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */("#V\u0016O\u001f"));
      } else {
         int i;
         for (int j = i = 0; j < sprwvn.size(); j = i) {
            Object object = sprwvn.get(i);
            String s = sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("C&E6C'E");
            Object[] aobject = new Object[2];
            boolean flag = true;
            aobject[0] = i;
            aobject[1] = object == null ? "null" : object.toString();
            i++;
            sprgpja.spr_u25CD__u250A_/* $VF was: spr◍┊ */(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }
      }
   }

   public static int spr_u2328__u252B_/* $VF was: spr⌨┫ */(double[] adouble, int i, int j, double d0) {
      int k = i;
      int l = i + j - 1;

      while (k <= l) {
         int i1 = k + l >> 1;
         double d1;
         if ((d1 = adouble[i1]) == d0) {
            return i1;
         }

         if (d1 < d0) {
            k = i1 + 1;
         } else {
            l = i1 - 1;
         }
      }

      return ~k;
   }

   public static void spr_u2019__u252B_/* $VF was: spr’┫ */(byte[] abyte, byte[] abyte1) {
      int i = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(abyte.length, abyte1.length);

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         if (abyte[j] != abyte1[j]) {
            String s1 = sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "z\u0014I\u0007BFM\u0007W\u0013^\u0015\u001b\u0007I\u0003\u001b\u0002R\u0000]\u0003I\u0003U\u0012\u001b\u0007OFK\tH\u000fO\u000fT\b\u001bVC\u001d\u000b\\cTFJ\u001bVC\u001d\n\\cTFJ\u001bVC\u001d\t\\cTFH"
            );
            Object[] aobject1 = new Object[3];
            boolean flag1 = true;
            aobject1[0] = j;
            aobject1[1] = abyte[j];
            aobject1[2] = abyte1[j];
            throw new IllegalStateException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject1));
         }
      }

      if (abyte.length != abyte1.length) {
         String s = sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("ydJwA6TsVqL~K6Yd]6\\\u007f^p]d]xL,\u0018m\bk\u0018wVr\u0018m\tk\u0016");
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = abyte.length;
         aobject[1] = abyte1.length;
         throw new IllegalStateException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      }
   }

   public static String spr_u2532__u2523_/* $VF was: spr┲┣ */(byte[] abyte, int i, int j) {
      StringBuilder stringbuilder = new StringBuilder();
      int l = j;

      while (l > 0) {
         char c0 = (char)(abyte[i] & 0xFF);
         long k;
         StringBuilder stringbuilder1;
         if (((k = abyte[i] & 0xFF) & 4294967295L) <= 159L && (k & 4294967295L) >> 5 == 0L) {
            c0 = '.';
            stringbuilder1 = stringbuilder;
         } else {
            if (c0 > 127) {
               c0 = (char)((abyte[i] & 255) + 1040 - 128);
            }

            stringbuilder1 = stringbuilder;
         }

         stringbuilder1.append(c0);
         l = --j;
         i++;
      }

      return stringbuilder.toString();
   }

   public static int spr_u2554__u252B_/* $VF was: spr╔┫ */(String[] astring, int i, int j, String s) {
      int k = i;
      int l = i + j - 1;

      while (k <= l) {
         int i1 = (k + l) / 2;
         int j1;
         if ((j1 = sprznp.spr_u2583__u252A_/* $VF was: spr▃┪ */(astring[i1], s)) == 0) {
            return i1;
         }

         if (j1 < 0) {
            k = i1 + 1;
         } else {
            l = i1 - 1;
         }
      }

      return ~k;
   }

   public static int spr_u250C__u2523_/* $VF was: spr┌┣ */(long[] along, int i, int j, long k) {
      int l = i;
      int i1 = i + j - 1;

      while (l <= i1) {
         int j1 = l + i1 >> 1;
         long k1;
         if ((k1 = along[j1]) == k) {
            return j1;
         }

         if (k1 < k) {
            l = j1 + 1;
         } else {
            i1 = j1 - 1;
         }
      }

      return ~l;
   }

   public static int spr_u257B__u2523_/* $VF was: spr╻┣ */(short[] ashort, int i, int j, short k) {
      int l = i;
      int i1 = i + j - 1;

      while (l <= i1) {
         int j1 = l + i1 >> 1;
         short short1;
         if ((short1 = ashort[j1]) == k) {
            return j1;
         }

         if (short1 < k) {
            l = j1 + 1;
         } else {
            i1 = j1 - 1;
         }
      }

      return ~l;
   }

   public static boolean spr_u2514__u252B_/* $VF was: spr└┫ */(String[] astring, String s) {
      if (s == null) {
         String[] astring1 = astring;
         int i = astring.length;

         int j;
         for (int j1 = j = 0; j1 < i; j1 = ++j) {
            String s1;
            if ((s1 = astring1[j]) == null) {
               return true;
            }
         }
      } else {
         String[] astring2 = astring;
         int k = astring.length;

         int l;
         for (int i1 = l = 0; i1 < k; i1 = ++l) {
            String s2 = astring2[l];
            if (s.equals(s2)) {
               return true;
            }
         }
      }

      return false;
   }

   public static int[] spr_u2533__u252B_/* $VF was: spr┳┫ */(int[] aint, int i) {
      int[] aint2 = new int[i];
      boolean flag = true;
      int[] aint1 = aint2;
      if (i > aint.length) {
         i = aint.length;
      }

      System.arraycopy(aint, 0, aint1, 0, i);
      return aint1;
   }

   public static boolean spr_u25A1__u2523_/* $VF was: spr□┣ */(char[] achar, char[] achar1) {
      if (achar.length != achar1.length) {
         return false;
      }

      int i;
      for (int j = i = 0; j < achar.length; j = ++i) {
         if (achar[i] != achar1[i]) {
            return false;
         }
      }

      return true;
   }

   public static int spr_u215C__u2523_/* $VF was: spr⅜┣ */(String[] astring, String s) {
      return spr_u2554__u252B_/* $VF was: spr╔┫ */(astring, 0, astring.length, s);
   }

   public static byte[] spr_u232C__u252B_/* $VF was: spr⌬┫ */(sprlzia sprlzia) {
      byte[] abyte = sprlzia.spr_u21C7_/* $VF was: spr⇇ */();
      sprjgga.spr_u251A__u2042__uFEFF__u2014_/* $VF was: spr┚⁂﻿— */(abyte, 0, 4);
      sprjgga.spr_u251A__u2042__uFEFF__u2014_/* $VF was: spr┚⁂﻿— */(abyte, 4, 2);
      sprjgga.spr_u251A__u2042__uFEFF__u2014_/* $VF was: spr┚⁂﻿— */(abyte, 6, 2);
      return abyte;
   }

   public static boolean spr_u2514__u2021_/* $VF was: spr└‡ */(int[] aint, int i) {
      int[] aint1 = aint;
      int j = aint.length;

      int k;
      for (int i1 = k = 0; i1 < j; i1 = ++k) {
         int l = aint1[k];
         if (i == l) {
            return true;
         }
      }

      return false;
   }

   public static boolean spr_u2023__u252B_/* $VF was: spr‣┫ */(double[] adouble, double[] adouble1) {
      if (adouble.length != adouble1.length) {
         return false;
      }

      int i;
      for (int j = i = 0; j < adouble.length; j = ++i) {
         if (adouble[i] != adouble1[i]) {
            return false;
         }
      }

      return true;
   }

   public static int spr_u2593__u2523_/* $VF was: spr▓┣ */(byte[] abyte, int i, int j, byte k) {
      int l = i;
      int i1 = i + j - 1;

      while (l <= i1) {
         int j1 = l + i1 >> 1;
         byte b0;
         if ((b0 = abyte[j1]) == k) {
            return j1;
         }

         if ((b0 & 255) < (k & 0xFF)) {
            l = j1 + 1;
         } else {
            i1 = j1 - 1;
         }
      }

      return ~l;
   }

   public static void spr_u253A__u252B_/* $VF was: spr┺┫ */(short[] ashort, short[] ashort1) {
      int i = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(ashort.length, ashort1.length);

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         if (ashort[j] != ashort1[j]) {
            String s1 = sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "z\u0014I\u0007BFM\u0007W\u0013^\u0015\u001b\u0007I\u0003\u001b\u0002R\u0000]\u0003I\u0003U\u0012\u001b\u0007OFK\tH\u000fO\u000fT\b\u001bVC\u001d\u000b\\cTFJ\u001bVC\u001d\n\\cTFJ\u001bVC\u001d\t\\cTFH"
            );
            Object[] aobject1 = new Object[3];
            boolean flag1 = true;
            aobject1[0] = j;
            aobject1[1] = ashort[j];
            aobject1[2] = ashort1[j];
            throw new IllegalStateException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject1));
         }
      }

      if (ashort.length != ashort1.length) {
         String s = sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("ydJwA6TsVqL~K6Yd]6\\\u007f^p]d]xL,\u0018m\bk\u0018wVr\u0018m\tk\u0016");
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = ashort.length;
         aobject[1] = ashort1.length;
         throw new IllegalStateException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      }
   }

   public static boolean spr_u2542__u2523_/* $VF was: spr╂┣ */(Object[] aobject, Object object) {
      if (object == null) {
         Object[] aobject1 = aobject;
         int i = aobject.length;

         int j;
         for (int j1 = j = 0; j1 < i; j1 = ++j) {
            Object object1;
            if ((object1 = aobject1[j]) == null) {
               return true;
            }
         }
      } else {
         Object[] aobject2 = aobject;
         int k = aobject.length;

         int l;
         for (int i1 = l = 0; i1 < k; i1 = ++l) {
            Object object2 = aobject2[l];
            if (object.equals(object2)) {
               return true;
            }
         }
      }

      return false;
   }

   public static boolean spr_u2020__u222D_/* $VF was: spr†∭ */(byte[] abyte, byte i) {
      byte[] abyte1 = abyte;
      int j = abyte.length;

      int k;
      for (int l = k = 0; l < j; l = ++k) {
         byte b0 = abyte1[k];
         if (i == b0) {
            return true;
         }
      }

      return false;
   }

   public static String spr_u06E9__u252B_/* $VF was: spr۩┫ */(byte[] abyte, int i, int j) {
      StringBuilder stringbuilder = new StringBuilder();
      j -= i;
      int k = i;
      int l = 16;

      for (int i1 = k; i1 < j; i1 = k) {
         if (k + l > j) {
            l = j - k;
         }

         StringBuilder stringbuilder1 = sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, spr_u251B__u252B_/* $VF was: spr┛┫ */(abyte, k, l)), sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */("FGF")
         );
         String s = spr_u2532__u2523_/* $VF was: spr┲┣ */(abyte, k, l);
         k += 16;
         sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder1, s), "\n");
      }

      return stringbuilder.toString();
   }

   public static int spr_u2585__u2523_/* $VF was: spr▅┣ */(float[] afloat, int i, int j, float f) {
      int k = i;
      int l = i + j - 1;

      while (k <= l) {
         int i1 = k + l >> 1;
         float f1;
         if ((f1 = afloat[i1]) == f) {
            return i1;
         }

         if (f1 < f) {
            k = i1 + 1;
         } else {
            l = i1 - 1;
         }
      }

      return ~k;
   }

   public static boolean spr_u215E__u2523_/* $VF was: spr⅞┣ */(long[] along, long[] along1) {
      if (along == along1) {
         return true;
      }

      if (along != null && along1 != null) {
         if (along.length != along1.length) {
            return false;
         }

         int i;
         for (int j = i = 0; j < along.length; j = ++i) {
            if (along[i] != along1[i]) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static void spr_u2518__u2523_/* $VF was: spr┘┣ */(byte[] abyte, byte i, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < k; i1 = l) {
         int j1 = l + j;
         l++;
         abyte[j1] = (byte)i;
      }
   }

   public static byte[] spr_u3181__u2523_/* $VF was: sprㆁ┣ */(byte[] abyte, int i) {
      byte[] abyte2 = new byte[i];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      if (i > abyte.length) {
         i = abyte.length;
      }

      System.arraycopy(abyte, 0, abyte1, 0, i);
      return abyte1;
   }

   public static boolean spr_u2520__u252B_/* $VF was: spr┠┫ */(byte[] abyte, byte[] abyte1, int i) {
      if (abyte.length >= i && abyte1.length >= i) {
         int j;
         for (int k = j = 0; k < i; k = ++j) {
            if (abyte[j] != abyte1[j]) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean spr_u2102__u2523_/* $VF was: sprℂ┣ */(Object[] aobject, Object[] aobject1) {
      if (aobject == aobject1) {
         return true;
      }

      if (aobject != null && aobject1 != null) {
         if (aobject.length != aobject1.length) {
            return false;
         }

         int i;
         for (int j = i = 0; j < aobject.length; j = ++i) {
            if (aobject[i] != aobject1[i]) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   static {
      byte[] abyte = new byte[0];
      boolean flag = true;
      spr_u2031_ = abyte;
   }

   public static void spr_u252B__u252B_/* $VF was: spr┫┫ */(int i, byte[] abyte, int j) {
      int k;
      for (int l = k = 0; l < 4; l = k) {
         abyte[j + k] = (byte)i;
         k++;
         i >>= 8;
      }
   }

   public static boolean spr_u2547__u2523_/* $VF was: spr╇┣ */(byte[] abyte, byte[] abyte1) {
      if (abyte != null && abyte1 != null) {
         byte b0 = abyte1[0];
         int i = abyte.length;
         int j;
         if ((j = abyte1.length) > i) {
            return false;
         }

         int k;
         for (int l1 = k = 0; l1 < i; l1 = ++k) {
            if (abyte[k] == b0) {
               int l;
               int i1;
               if ((i1 = (l = k + 1) + j - 1) > i) {
                  return false;
               }

               int j1 = 1;

               for (int k1 = l; k1 < i1; j1++) {
                  if (abyte[l] != abyte1[j1]) {
                     return false;
                  }

                  k1 = ++l;
               }

               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static boolean spr_u250A__u2523_/* $VF was: spr┊┣ */(float[] afloat, float[] afloat1) {
      if (afloat.length != afloat1.length) {
         return false;
      }

      int i;
      for (int j = i = 0; j < afloat.length; j = ++i) {
         if (afloat[i] != afloat1[i]) {
            return false;
         }
      }

      return true;
   }

   public static boolean spr_u2521__u2523_/* $VF was: spr┡┣ */(byte[] abyte, byte[] abyte1) {
      if (abyte.length != abyte1.length) {
         return false;
      }

      int i;
      for (int j = i = 0; j < abyte.length; j = ++i) {
         if (abyte[i] != abyte1[i]) {
            return false;
         }
      }

      return true;
   }

   public static void spr_uFE34__u252B_/* $VF was: spr︴┫ */(int[] aint, int[] aint1) {
      int i = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(aint.length, aint1.length);

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         if (aint[j] != aint1[j]) {
            String s1 = sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "WJdYo\u0018`YzMsK6Yd]6\\\u007f^p]d]xL6Yb\u0018fWeQbQyV6\bnC&\u0002N\nk\u00146\bnC'\u0002N\nk\u00146\bnC$\u0002N\nk\u0016"
            );
            Object[] aobject1 = new Object[3];
            boolean flag1 = true;
            aobject1[0] = j;
            aobject1[1] = aint[j];
            aobject1[2] = aint1[j];
            throw new IllegalStateException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject1));
         }
      }

      if (aint.length != aint1.length) {
         String s = sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "'I\u0014Z\u001f\u001b\n^\b\\\u0012S\u0015\u001b\u0007I\u0003\u001b\u0002R\u0000]\u0003I\u0003U\u0012\u0001F@VFFZ\b_F@WFH"
         );
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = aint.length;
         aobject[1] = aint1.length;
         throw new IllegalStateException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      }
   }

   public static boolean spr_u2539__u2523_/* $VF was: spr┹┣ */(char[] achar, char i) {
      char[] achar1 = achar;
      int j = achar.length;

      int k;
      for (int l = k = 0; l < j; l = ++k) {
         char c0 = achar1[k];
         if (i == c0) {
            return true;
         }
      }

      return false;
   }

   public static boolean spr_u2501__u252B_/* $VF was: spr━┫ */(int[] aint, int[] aint1) {
      if (aint == aint1) {
         return true;
      }

      if (aint != null && aint1 != null) {
         if (aint.length != aint1.length) {
            return false;
         }

         int i;
         for (int j = i = 0; j < aint.length; j = ++i) {
            if (aint[i] != aint1[i]) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean spr_u2591__u2523_/* $VF was: spr░┣ */(byte[] abyte) {
      return abyte != null && abyte.length > 0;
   }

   public static String spr_u251D__u2523_/* $VF was: spr┝┣ */(String[] astring) {
      return spr_u21A1__u252B_/* $VF was: spr↡┫ */(astring) ? sprraia.spr_u25A1__u21C6__uFEFF__u2014_/* $VF was: spr□⇆﻿— */("", astring) : "";
   }

   public static void spr_u203B__u252B_/* $VF was: spr※┫ */(float[] afloat, float[] afloat1, float f) {
      int i = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(afloat.length, afloat1.length);

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         if (afloat[j] - afloat1[j] > f) {
            String s1 = sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "ydJwA6NwTc]e\u0018wJs\u0018rQp^sJsVb\u0018wL6HyK\u007fL\u007fWx\u0018m\bk\u00026C'E6Ne\u00166C$E6O\u007fL~\u0018r]zLw\u0018m\u000bk\u0016"
            );
            Object[] aobject1 = new Object[4];
            boolean flag1 = true;
            aobject1[0] = j;
            aobject1[1] = afloat[j];
            aobject1[2] = afloat1[j];
            aobject1[3] = f;
            throw new IllegalStateException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject1));
         }
      }

      if (afloat.length != afloat1.length) {
         String s = sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "'I\u0014Z\u001f\u001b\n^\b\\\u0012S\u0015\u001b\u0007I\u0003\u001b\u0002R\u0000]\u0003I\u0003U\u0012\u0001F@VFFZ\b_F@WFH"
         );
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = afloat.length;
         aobject[1] = afloat1.length;
         throw new IllegalStateException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      }
   }

   public static boolean spr_u21A1__u252B_/* $VF was: spr↡┫ */(String[] astring) {
      return astring != null && astring.length > 0;
   }

   public static void spr_u2514__u2523_/* $VF was: spr└┣ */(byte[] abyte, byte[] abyte1) {
      if (abyte.length != abyte1.length) {
         String s1 = sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("ydJwA6TsVqL~K6Yd]6\\\u007f^p]d]xL,\u0018m\bk\u0018wVr\u0018m\tk\u0016");
         Object[] aobject = new Object[2];
         boolean flag1 = true;
         aobject[0] = abyte.length;
         aobject[1] = abyte1.length;
         throw new IllegalStateException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject));
      }

      int i;
      for (int j = i = 0; j < abyte.length; j = ++i) {
         if (abyte[i] != abyte1[i]) {
            String s = sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "'I\u0014Z\u001f\u001b\u0010Z\nN\u0003HFZ\u0014^F_\u000f]\u0000^\u0014^\bOFZ\u0012\u001b\u0016T\u0015R\u0012R\tUF\u000b\u001e@V\u0001>\t\u001b\u0017F\u000b\u001e@W\u0001>\t\u001b\u001bVC\u001d\t\\cTFH"
            );
            Object[] aobject1 = new Object[3];
            boolean flag = true;
            aobject1[0] = i;
            aobject1[1] = abyte[i];
            aobject1[2] = abyte1[i];
            sprgpja.spr_u25CD__u250A_/* $VF was: spr◍┊ */(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject1));
         }
      }
   }

   public static boolean spr_u2551__u2523_/* $VF was: spr║┣ */(byte[] abyte, byte[] abyte1, int i) {
      int j;
      for (int k = j = 0; k < i; k = ++j) {
         if (abyte[j] != abyte1[j]) {
            return false;
         }
      }

      return true;
   }

   public static String spr_u252D__u2523_/* $VF was: spr┭┣ */(byte[] abyte) {
      return abyte == null ? sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("XMzT") : spr_u251B__u252B_/* $VF was: spr┛┫ */(abyte, 0, abyte.length);
   }

   public static double[] spr_u2527__u2523_/* $VF was: spr┧┣ */(double[] adouble, int i) {
      double[] adouble2 = new double[i];
      boolean flag = true;
      double[] adouble1 = adouble2;
      if (i > adouble.length) {
         i = adouble.length;
      }

      System.arraycopy(adouble, 0, adouble1, 0, i);
      return adouble1;
   }

   public static int spr_u257A__u252B_/* $VF was: spr╺┫ */(int[] aint, int i, int j, int k) {
      int l = i;
      int i1 = i + j - 1;

      while (l <= i1) {
         int j1 = l + i1 >> 1;
         int k1;
         if ((k1 = aint[j1]) == k) {
            return j1;
         }

         if (k1 < k) {
            l = j1 + 1;
         } else {
            i1 = j1 - 1;
         }
      }

      return ~l;
   }

   public static boolean spr_u2154__u2523_/* $VF was: spr⅔┣ */(short[] ashort, short[] ashort1) {
      if (ashort.length != ashort1.length) {
         return false;
      }

      int i;
      for (int j = i = 0; j < ashort.length; j = ++i) {
         if (ashort[i] != ashort1[i]) {
            return false;
         }
      }

      return true;
   }

   public static void spr_u253E__u252B_/* $VF was: spr┾┫ */(char[] achar, char[] achar1) {
      int i = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(achar.length, achar1.length);

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         if (achar[j] != achar1[j]) {
            String s1 = sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "z\u0014I\u0007BFM\u0007W\u0013^\u0015\u001b\u0007I\u0003\u001b\u0002R\u0000]\u0003I\u0003U\u0012\u001b\u0007OFK\tH\u000fO\u000fT\b\u001bVC\u001d\u000b\\cTFJ\u001bVC\u001d\n\\cTFJ\u001bVC\u001d\t\\cTFH"
            );
            Object[] aobject1 = new Object[3];
            boolean flag1 = true;
            aobject1[0] = j;
            aobject1[1] = achar[j];
            aobject1[2] = achar1[j];
            throw new IllegalStateException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject1));
         }
      }

      if (achar.length != achar1.length) {
         String s = sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("ydJwA6TsVqL~K6Yd]6\\\u007f^p]d]xL,\u0018m\bk\u0018wVr\u0018m\tk\u0016");
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = achar.length;
         aobject[1] = achar1.length;
         throw new IllegalStateException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      }
   }

   public static String spr_u322E__u20DE__u2523_/* $VF was: spr㈮⃞┣ */(Iterable iterable) {
      StringBuilder stringbuilder = new StringBuilder();
      if (iterable == null) {
         return sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u0013W\n");
      }

      Iterator iterator;
      for (Iterator iterator1 = iterator = iterable.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         Object object = iterator.next();
         sprghha.spr_u2589__u21C7__uFEFF__u2014_/* $VF was: spr▉⇇﻿— */(stringbuilder, object == null ? "null" : object.toString());
      }

      return stringbuilder.length() <= 0 ? sprmcm.spr_u2156__u201C_/* $VF was: spr⅖“ */("}{HbA") : stringbuilder.toString();
   }
}
