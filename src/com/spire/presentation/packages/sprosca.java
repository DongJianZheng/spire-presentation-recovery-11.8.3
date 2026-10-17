package com.spire.presentation.packages;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;

public class sprosca {
   public static final boolean spr_u2031_ = !sprosca.class.desiredAssertionStatus();

   public static List<Class> spr_u2503__u2159_/* $VF was: spr┃⅙ */(String s) throws ClassNotFoundException, IOException {
      ClassLoader classloader = Thread.currentThread().getContextClassLoader();
      if (!spr_u2031_ && classloader == null) {
         throw new AssertionError();
      }

      String s1 = s.replace('.', '/');
      Enumeration enumeration = classloader.getResources(s1);
      ArrayList arraylist = new ArrayList();
      Enumeration enumeration1 = enumeration;

      while (enumeration1.hasMoreElements()) {
         String s2 = URLDecoder.decode(((URL)enumeration.nextElement()).getFile(), "UTF-8");
         enumeration1 = enumeration;
         arraylist.add(new File(s2));
      }

      ArrayList arraylist1 = new ArrayList();
      Iterator iterator;
      Iterator iterator1 = iterator = arraylist.iterator();

      while (iterator1.hasNext()) {
         File file1 = (File)iterator.next();
         iterator1 = iterator;
         arraylist1.addAll(spr_u21C6__u2159_/* $VF was: spr⇆⅙ */(file1, s));
      }

      return arraylist1;
   }

   public static List<Class> spr_u21C6__u2159_/* $VF was: spr⇆⅙ */(File file1, String s) throws ClassNotFoundException {
      ArrayList arraylist = new ArrayList();
      if (!file1.exists()) {
         return arraylist;
      }

      File[] afile;
      int i = (afile = file1.listFiles()).length;

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         File file2;
         File file3 = file2 = afile[j];
         String s1 = file3.getName();
         if (file3.isDirectory()) {
            if (!spr_u2031_ && s1.contains(".")) {
               throw new AssertionError();
            }

            arraylist.addAll(spr_u21C6__u2159_/* $VF was: spr⇆⅙ */(file2, s + "." + s1));
         } else if (s1.endsWith(sprspq.spr_u2156__u201C_/* $VF was: spr⅖“ */("UL\u0017N\b\\")) && !s1.contains(sprvse.spr_u2156__u201C_/* $VF was: spr⅖“ */("?"))) {
            Class oclass;
            label37: {
               try {
                  oclass = Class.forName(new StringBuilder().insert(0, s).append('.').append(s1.substring(0, s1.length() - 6)).toString());
               } catch (ExceptionInInitializerError exceptionininitializererror) {
                  oclass = Class.forName(
                     new StringBuilder().insert(0, s).append('.').append(s1.substring(0, s1.length() - 6)).toString(),
                     false,
                     Thread.currentThread().getContextClassLoader()
                  );
                  break label37;
               }

            }

            arraylist.add(oclass);
         }
      }

      return arraylist;
   }
}
