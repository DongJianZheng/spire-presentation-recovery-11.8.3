package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;

public class sprhpa {
   private static volatile boolean spr_u201D_;
   private static volatile boolean spr_u2031_;

   public static byte[] spr_u201D__u2020_/* $VF was: spr”† */(InputStream inputstream, int i) throws IOException {
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (inputstream.read(abyte) != abyte.length) {
         throw new IOException(sprerz.spr_u2156__u201C_/* $VF was: spr⅖“ */("&}\u001c2\r|\u0007g\u000fzHp\u0011f\raHf\u00072\u001aw\tvF"));
      } else {
         return abyte;
      }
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

   public static int[] spr_u2530__u2021_/* $VF was: spr┰‡ */(int i, int j, int k, SecureRandom securerandom) {
      Integer integer = spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(1);
      Integer integer1 = spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(-1);
      Integer integer2 = spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(0);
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

   public static sprd spr_u233A__u2020_/* $VF was: spr⌺† */(int i, int j, int k, boolean l, SecureRandom securerandom) {
      return l ? sproqa.spr_u2440__u2020_/* $VF was: spr⑀† */(i, j, k, securerandom) : sprwua.spr_u2440__u2020_/* $VF was: spr⑀† */(i, j, k, securerandom);
   }

   public static boolean spr_u250C__u2020_/* $VF was: spr┌† */() {
      if (!spr_u2031_) {
         String s = System.getProperty(sprlyja.spr_u2156__u201C_/* $VF was: spr⅖“ */(",]mO1M+"));
         String s1 = System.getProperty(sprerz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bg\u0006<\t`\u000bzFv\tf\t<\u0005}\fw\u0004"));
         spr_u201D_ = sprlyja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"C'\u0018w").equals(s)
            || sprerz.spr_u2156__u201C_/* $VF was: spr⅖“ */("jP$7$\\").equals(s)
            || sprlyja.spr_u2156__u201C_/* $VF was: spr⅖“ */("3^ \u0018w").equals(s)
            || sprerz.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\\").equals(s1);
         spr_u2031_ = true;
      }

      return spr_u201D_;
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

      return sprksa.spr_u222E__u2020_/* $VF was: spr∮† */(i, j).spr_u2031_;
   }
}
