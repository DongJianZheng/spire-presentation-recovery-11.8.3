package com.spire.presentation.packages;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

public class sprovja {
   public static void spr_u222C__u2446__uFEFF__u2014_/* $VF was: spr∬⑆﻿— */(ArrayList arraylist, Object[] aobject) {
      spr_u232D__u2444__uFEFF__u2014_/* $VF was: spr⌭⑄﻿— */(arraylist, aobject, 0);
   }

   public static void spr_u2584__u2444__uFEFF__u2014_/* $VF was: spr▄⑄﻿— */(ArrayList arraylist, byte[] abyte) {
      byte[] abyte1 = abyte;
      int i = abyte.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         arraylist.add(abyte1[j++]);
      }
   }

   public static <T> void spr_u2583__u2444__uFEFF__u2014_/* $VF was: spr▃⑄﻿— */(ArrayList<T> arraylist, sprucha<T> sprucha) {
      if (sprucha == null) {
         throw new sprkyja(sprqdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\\XCTA\\@Z]\u0015RGT@^P]A\u0013\\@\u0015]@_Y"));
      }

      if (arraylist.size() > 0) {
         sprvbga sprvbga = new sprvbga(sprucha);
         Collections.sort(arraylist, sprvbga);
      }
   }

   public static <T> ArrayList<T> spr_u2518__u2444__uFEFF__u2014_/* $VF was: spr┘⑄﻿— */(ArrayList<T> arraylist, sprdnx<T> sprdnx) {
      if (sprdnx == null) {
         throw new sprkyja(sprrpja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018$\u0001&\u001de\u00147\u00120\u0018 \u001b1U,\u0006e\u001b0\u0019)"));
      }

      ArrayList arraylist1 = new ArrayList();

      int i;
      for (int j = i = 0; j < arraylist.size(); j = ++i) {
         if (sprdnx.spr_u203B__u2585_/* $VF was: spr※▅ */(arraylist.get(i))) {
            arraylist1.add(arraylist.get(i));
         }
      }

      return arraylist1;
   }

   public static void spr_u322D__u20DF__u2444__uFEFF__u2014_/* $VF was: spr㈭⃟⑄﻿— */(ArrayList arraylist, char[] achar) {
      char[] achar1 = achar;
      int i = achar.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         arraylist.add(achar1[j++]);
      }
   }

   public static Object[] spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */(ArrayList arraylist, Class oclass) {
      Object[] aobject = (Object[])Array.newInstance(oclass, arraylist.size());
      return arraylist.toArray(aobject);
   }

   public static void spr_u2515__u2446__uFEFF__u2014_/* $VF was: spr┕⑆﻿— */(ArrayList arraylist, Collection collection) {
      arraylist.addAll(collection);
   }

   public static <T> T spr_u2533__u2444__uFEFF__u2014_(java.util.ArrayList<T> arg0, com.spire.presentation.packages.sprdnx<T> arg1) {
      if (!(arg1 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprqdaa.spr_u2156__u201C_((java.lang.String)(("^TGV[\u0015RGT@^P]A\u0013\\@\u0015]@_Y"))))));
         throw recoveredValue3;
      }
      java.util.Iterator recoveredValue4 = ((java.util.ArrayList)(arg0)).iterator();
      java.util.Iterator recoveredValue5 = recoveredValue4;
      looprecoveredValue6: while (true) {
         boolean recoveredValue7 = ((java.util.Iterator)(recoveredValue5)).hasNext();
         if ((recoveredValue7 ? 1 : 0) == 0) {
            return (T)((java.lang.Object)(null));
         } else {
            java.lang.Object recoveredValue8 = ((java.util.Iterator)(recoveredValue5)).next();
            java.lang.Object recoveredValue9 = recoveredValue8;
            boolean recoveredValue10 = ((com.spire.presentation.packages.sprdnx)(arg1)).spr_u203B__u2585_((java.lang.Object)(recoveredValue9));
            if ((recoveredValue10 ? 1 : 0) == 0) {
               continue looprecoveredValue6;
            } else {
               return (T)((java.lang.Object)(recoveredValue9));
            }
         }
      }
   }

   public static <T> int spr_u250E__u2446__uFEFF__u2014_/* $VF was: spr┎⑆﻿— */(ArrayList<T> arraylist, sprdnx<T> sprdnx) {
      return spr_u215D__u2444__uFEFF__u2014_/* $VF was: spr⅝⑄﻿— */(arraylist, 0, arraylist.size(), sprdnx);
   }

   public static short[] spr_u233A__u2446__uFEFF__u2014_/* $VF was: spr⌺⑆﻿— */(ArrayList arraylist) {
      short[] ashort1 = new short[arraylist.size()];
      short short1 = 1;
      short[] ashort = ashort1;

      int i;
      for (int j = i = 0; j < arraylist.size(); j = i) {
         int k = i;
         short1 = (Short)arraylist.get(i);
         i++;
         ashort[k] = short1;
      }

      return ashort;
   }

   public static void spr_u257C__u2444__uFEFF__u2014_/* $VF was: spr╼⑄﻿— */(ArrayList arraylist, int i, Collection collection) {
      arraylist.addAll(i, collection);
   }

   public static void spr_u2512__u2444__uFEFF__u2014_/* $VF was: spr┒⑄﻿— */(ArrayList arraylist, Object[] aobject) {
      arraylist.addAll(Arrays.asList(aobject));
   }

   public static void spr_u252E__u2444__uFEFF__u2014_/* $VF was: spr┮⑄﻿— */(ArrayList arraylist, int i, int j) {
      int k;
      for (int l = k = 0; l < j; l = k) {
         k++;
         arraylist.remove(i);
      }
   }

   public static void spr_u251B__u2446__uFEFF__u2014_/* $VF was: spr┛⑆﻿— */(ArrayList arraylist, int i, Object[] aobject, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < k; i1 = l) {
         int j1 = j + l;
         Object object = arraylist.get(i + l);
         l++;
         aobject[j1] = object;
      }
   }

   public static void spr_u232D__u2444__uFEFF__u2014_/* $VF was: spr⌭⑄﻿— */(ArrayList arraylist, Object[] aobject, int i) {
      spr_u251B__u2446__uFEFF__u2014_/* $VF was: spr┛⑆﻿— */(arraylist, 0, aobject, i, arraylist.size());
   }

   public static <T> int spr_u215D__u2444__uFEFF__u2014_/* $VF was: spr⅝⑄﻿— */(ArrayList<T> arraylist, int i, int j, sprdnx<T> sprdnx) {
      if (i > arraylist.size()) {
         throw new IllegalArgumentException(
            sprrpja.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u0007\"\u0000(\u0010+\u0001e\u001a0\u0001e\u001a#U7\u0014+\u0012 Oe\u00061\u00147\u0001\f\u001b!\u0010=")
         );
      }

      if (j >= 0 && i <= arraylist.size() - j) {
         if (sprdnx == null) {
            throw new sprkyja(sprrpja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018$\u0001&\u001de\u00147\u00120\u0018 \u001b1U,\u0006e\u001b0\u0019)"));
         }

         int k = i + j;

         int l;
         for (int i1 = l = i; i1 < k; i1 = ++l) {
            if (sprdnx.spr_u203B__u2585_/* $VF was: spr※▅ */(arraylist.get(l))) {
               return l;
            }
         }

         return -1;
      } else {
         throw new IllegalArgumentException(sprqdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("RGT@^P]A\u0013ZFA\u0013ZU\u0015AT]RV\u000f\u0013V\\@]A"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 3 ^ 1;
      int k1 = 4 << 3 ^ 2;
      int l1 = 4 << 4 ^ 3 << 2 ^ 3;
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

   public static void spr_u2521__u2444__uFEFF__u2014_/* $VF was: spr┡⑄﻿— */(ArrayList arraylist, int[] aint) {
      int[] aint1 = aint;
      int i = aint.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         arraylist.add(aint1[j++]);
      }
   }

   public static int spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn sprwvn, Object object) {
      sprwvn.spr_u3028__u00AC_/* $VF was: spr〨¬ */(object);
      return sprwvn.size() - 1;
   }

   public static int spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(ArrayList arraylist, Object object) {
      arraylist.add(object);
      return arraylist.size() - 1;
   }

   public static float[] spr_u2591__u2444__uFEFF__u2014_/* $VF was: spr░⑄﻿— */(ArrayList arraylist) {
      float[] afloat1 = new float[arraylist.size()];
      boolean flag = true;
      float[] afloat = afloat1;

      int i;
      for (int j = i = 0; j < arraylist.size(); j = i) {
         int k = i;
         float f = (Float)arraylist.get(i);
         i++;
         afloat[k] = f;
      }

      return afloat;
   }

   public static ArrayList spr_u252B__u2444__uFEFF__u2014_/* $VF was: spr┫⑄﻿— */(int[] aint) {
      ArrayList arraylist = new ArrayList(aint.length);

      int i;
      for (int j = i = 0; j < aint.length; j = i) {
         arraylist.add(aint[i++]);
      }

      return arraylist;
   }

   public static void spr_u3004__u2444__uFEFF__u2014_/* $VF was: spr〄⑄﻿— */(ArrayList arraylist, String[] astring) {
      arraylist.addAll(Arrays.asList(astring));
   }

   public static <T> boolean spr_u2590__u2444__uFEFF__u2014_/* $VF was: spr▐⑄﻿— */(ArrayList<T> arraylist, sprdnx<T> sprdnx) {
      return spr_u250E__u2446__uFEFF__u2014_/* $VF was: spr┎⑆﻿— */(arraylist, sprdnx) != -1;
   }

   public static java.util.ArrayList spr_u21AE__u2446__uFEFF__u2014_(java.lang.Object[] arg0) {
      java.util.ArrayList recoveredValue3 = new java.util.ArrayList((java.util.Collection)((new com.spire.presentation.packages.sprxxja((java.lang.Object[])(arg0), (com.spire.presentation.packages.sprygka)(null)))));
      return (java.util.ArrayList)(recoveredValue3);
   }

   public static ArrayList spr_u2545__u2444__uFEFF__u2014_/* $VF was: spr╅⑄﻿— */(Collection collection) {
      return new ArrayList(collection);
   }
}
