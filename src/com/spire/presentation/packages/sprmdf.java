package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;

public class sprmdf {
   private static volatile boolean spr_u201D_;
   private static volatile boolean spr_u2031_;

   public static boolean spr_u250C__u2020_/* $VF was: spr┌† */() {
      if (!spr_u2031_) {
         String s = System.getProperty(sprfsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("V]\u0017OKMQ"));
         String s1 = System.getProperty(spraxo.spr_u2156__u201C_/* $VF was: spr⅖“ */("&j;14m6w{{4k418p1z9"));
         spr_u201D_ = sprfsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("XC]\u0018\r").equals(s)
            || spraxo.spr_u2156__u201C_/* $VF was: spr⅖“ */("gm)\n)a").equals(s)
            || sprfsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("I^Z\u0018\r").equals(s)
            || spraxo.spr_u2156__u201C_/* $VF was: spr⅖“ */(")a").equals(s1);
         spr_u2031_ = true;
      }

      return spr_u201D_;
   }

   public static int spr_u25A1__u2020_/* $VF was: spr□† */(int i, int j, int k) {
      int l = 1;

      int i1;
      for (int j1 = i1 = 0; j1 < j; j1 = i1) {
         j1 = l * i;
         i1++;
         l = j1 % k;
      }

      return l;
   }

   public static spral spr_u233A__u2020_/* $VF was: spr⌺† */(int i, int j, int k, boolean l, SecureRandom securerandom) {
      return l ? sprsxe.spr_u2440__u2020_/* $VF was: spr⑀† */(i, j, k, securerandom) : sprchf.spr_u2440__u2020_/* $VF was: spr⑀† */(i, j, k, securerandom);
   }

   public static long spr_u3027__u201D_/* $VF was: spr〧” */(long i, int j, long k) {
      long l = 1L;

      int i1;
      for (int k1 = i1 = 0; k1 < j; k1 = i1) {
         long j1 = l * i;
         i1++;
         l = j1 % k;
      }

      return l;
   }

   public static int spr_u2030__u201D_/* $VF was: spr‰” */(int i, int j) {
      if ((i = i % j) < 0) {
         i += j;
      }

      return sprfef.spr_u222E__u2020_/* $VF was: spr∮† */(i, j).spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ (2 ^ 5) << 1;
      int l1 = 4 << 3 ^ 2 ^ 5;
      int i2 = 5 << 3;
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

   public static int[] spr_u2530__u2021_/* $VF was: spr┰‡ */(int i, int j, int k, SecureRandom securerandom) {
      Integer integer = spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(1);
      Integer integer1 = spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(-1);
      Integer integer2 = spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(0);
      ArrayList arraylist = new ArrayList();

      int l;
      for (int l1 = l = 0; l1 < j; l1 = l) {
         l++;
         arraylist.add(integer);
      }

      for (int j1 = l = 0; j1 < k; j1 = l) {
         l++;
         arraylist.add(integer1);
      }

      ArrayList arraylist1 = arraylist;

      while (arraylist1.size() < i) {
         arraylist1 = arraylist;
         arraylist.add(integer2);
      }

      Collections.shuffle(arraylist, securerandom);
      int[] aint1 = new int[i];
      int j2 = 1;
      int[] aint = aint1;

      int i1;
      for (int k1 = i1 = 0; k1 < i; k1 = i1) {
         int i2 = i1;
         j2 = (Integer)arraylist.get(i1);
         i1++;
         aint[i2] = j2;
      }

      return aint;
   }

   public static byte[] spr_u201D__u2020_/* $VF was: spr”† */(InputStream inputstream, int i) throws IOException {
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (inputstream.read(abyte) != abyte.length) {
         throw new IOException(sprfsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("wAM\u000e\\@V[^F\u0019L@Z\\]\u0019ZV\u000eKKXJ\u0017"));
      } else {
         return abyte;
      }
   }
}
