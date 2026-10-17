package com.spire.presentation.packages;

import java.io.File;
import java.util.Collection;
import java.util.Vector;

public class sprsyia {
   public static boolean spr_u2511__u232B__uFEFF__u2014_/* $VF was: spr┑⌫﻿— */(String s) {
      return "/".equals(s) ? true : s.length() == 3 && sprraia.spr_u2586__u21C6__uFEFF__u2014_/* $VF was: spr▆⇆﻿— */(s, sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ck"));
   }

   public static void spr_u2589__u2326__uFEFF__u2014_/* $VF was: spr▉⌦﻿— */(String s, String s1, Collection<String> collection) {
      String[] astring;
      int i = (astring = spr_u252F__u2326__uFEFF__u2014_/* $VF was: spr┯⌦﻿— */(s, s1)).length;

      int j;
      for (int l = j = 0; l < i; l = j) {
         String s2 = astring[j];
         j++;
         collection.add(s2);
      }

      i = (astring = spr_u2444__u2326__uFEFF__u2014_/* $VF was: spr⑄⌦﻿— */(s)).length;

      for (int k = j = 0; k < i; k = j) {
         String s3;
         String s4 = s3 = astring[j];
         j++;
         spr_u2589__u2326__uFEFF__u2014_/* $VF was: spr▉⌦﻿— */(s4, s1, collection);
      }
   }

   public static String[] spr_u2550__u2326__uFEFF__u2014_/* $VF was: spr═⌦﻿— */(String s, String s1, int i) {
      if (s == null) {
         throw new sprkyja("path");
      }

      if (i == 0) {
         return spr_u252F__u2326__uFEFF__u2014_/* $VF was: spr┯⌦﻿— */(s, s1);
      }

      Vector vector = new Vector();
      spr_u2589__u2326__uFEFF__u2014_/* $VF was: spr▉⌦﻿— */(s, s1, vector);
      String[] astring = new String[vector.size()];
      boolean flag = true;
      return (java.lang.String[])vector.toArray(astring);
   }

   public static boolean spr_u2547__u2516_/* $VF was: spr╇┖ */(String s) {
      return s != null && s.length() != 0 ? new File(s).isDirectory() : false;
   }

   public static String[] spr_u2018__u2326__uFEFF__u2014_/* $VF was: spr‘⌦﻿— */(String s) {
      if (s == null) {
         throw new sprkyja("path");
      } else {
         return spr_u252F__u2326__uFEFF__u2014_/* $VF was: spr┯⌦﻿— */(s, sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z4Z"));
      }
   }

   public static String[] spr_u2444__u2326__uFEFF__u2014_/* $VF was: spr⑄⌦﻿— */(String s) {
      return spr_u250F__u2326__uFEFF__u2014_/* $VF was: spr┏⌦﻿— */(s, "*");
   }

   public static String spr_u251C__u2326__uFEFF__u2014_/* $VF was: spr├⌦﻿— */() {
      File file1 = new File(".");
      return new File(file1.getAbsolutePath()).getParent();
   }

   public static sprigja spr_u2503__u232B__uFEFF__u2014_/* $VF was: spr┃⌫﻿— */(String s) {
      if (s == null) {
         throw new sprkyja("path");
      }

      if (spr_u2511__u232B__uFEFF__u2014_/* $VF was: spr┑⌫﻿— */(s)) {
         return null;
      }

      String s1;
      if ((s1 = sprazia.spr_u2026__u2326__uFEFF__u2014_/* $VF was: spr…⌦﻿— */(s)) == null || s1.length() == 0) {
         s1 = spr_u251C__u2326__uFEFF__u2014_/* $VF was: spr├⌦﻿— */();
      }

      return new sprigja(s1);
   }

   public static void spr_u2121__u2327__uFEFF__u2014_/* $VF was: spr℡⌧﻿— */(String s, String s1, Collection<String> collection) {
      String[] astring;
      int i = (astring = spr_u2444__u2326__uFEFF__u2014_/* $VF was: spr⑄⌦﻿— */(s)).length;

      int j;
      for (int l = j = 0; l < i; l = j) {
         String s2 = astring[j];
         j++;
         collection.add(s2);
      }

      i = (astring = spr_u2444__u2326__uFEFF__u2014_/* $VF was: spr⑄⌦﻿— */(s)).length;

      for (int k = j = 0; k < i; k = j) {
         String s3;
         String s4 = s3 = astring[j];
         j++;
         spr_u2121__u2327__uFEFF__u2014_/* $VF was: spr℡⌧﻿— */(s4, s1, collection);
      }
   }

   public static void spr_u2327__u2326__uFEFF__u2014_/* $VF was: spr⌧⌦﻿— */(String s, boolean i) {
      File file1 = new File(s);
      if (i) {
         spr_u2022__u2326__uFEFF__u2014_/* $VF was: spr•⌦﻿— */(file1);
      } else {
         spr_u222F__u2326__uFEFF__u2014_/* $VF was: spr∯⌦﻿— */(s);
      }
   }

   public static String[] spr_u250F__u2326__uFEFF__u2014_/* $VF was: spr┏⌦﻿— */(String s, String s1) {
      if (s == null) {
         throw new sprkyja("path");
      }

      File file1 = new File(s);
      spracja spracja = new spracja(s1, false);
      String[] astring2 = new String[0];
      boolean flag = true;
      String[] astring = astring2;
      String[] astring1;
      if ((astring1 = file1.list(spracja)) != null) {
         astring2 = new String[astring1.length];
         flag = true;
         astring = astring2;

         int i;
         for (int j = i = 0; j < astring.length; j = i) {
            String s2 = file1.getAbsolutePath();
            int k = i;
            String s3 = sprazia.spr_u2023__u2326__uFEFF__u2014_/* $VF was: spr‣⌦﻿— */(s2, astring1[i]);
            i++;
            astring[k] = s3;
         }
      }

      return astring;
   }

   public static void spr_u215E__u2327__uFEFF__u2014_/* $VF was: spr⅞⌧﻿— */(String s, String s1) {
      if (s == null) {
         throw new sprkyja(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("DIBTTCsOEhVKR"));
      }

      if (sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).equals(sprraia.spr_u201D_)) {
         throw new sprquha(
            sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u001fo\u0002y\u0015^\u0019h>{\u001d\u007fPs\u0003:\u0015w\u0000n\t"),
            sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("DIBTTCsOEhVKR")
         );
      }

      if (s1 == null) {
         throw new sprkyja(sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\u007f\u0003n4s\u0002T\u0011w\u0015"));
      }

      if (sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s1).equals(sprraia.spr_u201D_)) {
         throw new sprquha(
            sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("BRUCb^TyGZC\u0017OD\u0006RKGRN"), sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\u007f\u0003n4s\u0002T\u0011w\u0015")
         );
      }

      if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, s1)) {
         throw new sprwdda(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("uXSEER\u0006VHS\u0006SCDR^HVR^IY\u0006GGCN\u0017KBUC\u0006UC\u0017B^@QCECYR\u0019"));
      }

      if (new File(s1).exists()) {
         String[] astring = new String[2];
         boolean flag = true;
         astring[0] = s1;
         astring[1] = sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u0011v\u0002\u007f\u0011~\t:\u0015b\u0019i\u0004i^");
         throw new sprwdda(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
      }

      if (!spr_u2547__u2516_/* $VF was: spr╇┖ */(s) && !sprbhja.spr_u2547__u2516_/* $VF was: spr╇┖ */(s)) {
         String[] astring1 = new String[2];
         boolean flag1 = true;
         astring1[0] = s;
         astring1[1] = sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017BXCD\u0006YIC\u0006R^^UC");
         throw new sprnfja(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring1));
      }

      File file1 = new File(s);
      if (!file1.renameTo(new File(s1))) {
         throw new sprwdda(sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */("6s\u001c\u007fPy\u0011tWnPx\u0015:\u001du\u0006\u007f\u0014"));
      }
   }

   public static String[] spr_u2031__u232B__uFEFF__u2014_/* $VF was: spr‱⌫﻿— */(String s) {
      if (s == null) {
         throw new sprkyja("path");
      } else {
         return new File(s).list();
      }
   }

   public static String[] spr_u252F__u2326__uFEFF__u2014_/* $VF was: spr┯⌦﻿— */(String s, String s1) {
      if (s == null) {
         throw new sprkyja("path");
      }

      File file1 = new File(s);
      spracja spracja = new spracja(s1, true);
      String[] astring2 = new String[0];
      boolean flag = true;
      String[] astring = astring2;
      String[] astring1;
      if ((astring1 = file1.list(spracja)) != null) {
         astring2 = new String[astring1.length];
         flag = true;
         astring = astring2;

         int i;
         for (int j = i = 0; j < astring.length; j = i) {
            String s2 = file1.getAbsolutePath();
            int k = i;
            String s3 = sprazia.spr_u2023__u2326__uFEFF__u2014_/* $VF was: spr‣⌦﻿— */(s2, astring1[i]);
            i++;
            astring[k] = s3;
         }
      }

      return astring;
   }

   public static String[] spr_u25D0__u2326__uFEFF__u2014_/* $VF was: spr◐⌦﻿— */(String s, String s1) {
      if (s == null) {
         throw new sprkyja("path");
      } else {
         return spr_u2031__u232B__uFEFF__u2014_/* $VF was: spr‱⌫﻿— */(s);
      }
   }

   public static void spr_u222F__u2326__uFEFF__u2014_/* $VF was: spr∯⌦﻿— */(String s) {
      if (s == null || sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).equals(sprraia.spr_u201D_)) {
         throw new sprkyja("path");
      }

      File file1;
      if (!(file1 = new File(s)).exists()) {
         throw new sprnfja(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("sOECTRXTN\u0006@GD\u0006YIC\u0006QIBHS"));
      }

      if (!file1.isDirectory()) {
         throw new sprwdda(
            sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u0011h\u0017\u007f\u0004:\u0000{\u0004rPs\u0003:\u001eu\u0004:\u0014s\u0002\u007f\u0013n\u001fh\t")
         );
      }

      if (!file1.delete()) {
         throw new sprwdda(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("sOECTRXTN\u0006@GD\u0006YIC\u0006SC[CCCS"));
      }
   }

   public static void spr_u2022__u2326__uFEFF__u2014_/* $VF was: spr•⌦﻿— */(File file1) {
      if (file1.isDirectory()) {
         File[] afile;
         int i = (afile = file1.listFiles()).length;

         int j;
         for (int k = j = 0; k < i; k = ++j) {
            File file2;
            if ((file2 = afile[j]).isDirectory()) {
               spr_u2022__u2326__uFEFF__u2014_/* $VF was: spr•⌦﻿— */(file2);
            } else {
               file2.delete();
            }
         }
      }

      file1.delete();
   }

   public static String[] spr_u21A1__u2326__uFEFF__u2014_/* $VF was: spr↡⌦﻿— */(String s, String s1, int i) {
      if (s == null) {
         throw new sprkyja("path");
      }

      if (i == 0) {
         return spr_u250F__u2326__uFEFF__u2014_/* $VF was: spr┏⌦﻿— */(s, s1);
      }

      Vector vector = new Vector();
      spr_u2121__u2327__uFEFF__u2014_/* $VF was: spr℡⌧﻿— */(s, s1, vector);
      String[] astring = new String[vector.size()];
      boolean flag = true;
      return (java.lang.String[])vector.toArray(astring);
   }

   public static sprigja spr_u3181__u2326__uFEFF__u2014_/* $VF was: sprㆁ⌦﻿— */(String s) {
      if (s == null) {
         throw new sprkyja("path");
      } else if (s.length() == 0) {
         throw new sprquha(sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */(" {\u0004rPs\u0003:\u0015w\u0000n\t"));
      } else if (sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() == 0) {
         throw new sprquha(sprrgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("xH[_\u0017D[GYM\u0017E_GEGTRRTD\u0006^H\u0017VVR_"));
      } else {
         File file1;
         if (!(file1 = new File(s)).mkdirs() && (!file1.isDirectory() || !file1.exists())) {
            throw new sprwdda(
               sprebda.spr_u2156__u201C_/* $VF was: spr⅖“ */("4s\u0002\u007f\u0013n\u001fh\tS\u001e|\u001f:\u0007{\u0003:\u001eu\u0004:\u0013h\u0015{\u0004\u007f\u0014")
            );
         } else {
            return new sprigja(s, true);
         }
      }
   }
}
