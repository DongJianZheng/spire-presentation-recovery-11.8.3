package com.spire.presentation.packages;

import java.io.FileInputStream;

public class sprbim {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 2 << 2 ^ 3;
      int k1 = (3 ^ 5) << 4 ^ 2 << 1;
      int l1 = (2 ^ 5) << 4 ^ 1;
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

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void main(String[] astring) throws Exception {
      if (astring.length < 1) {
         System.out.println(sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("l(x<|a9\u001fl6i{Bvo\u00069=p7|5x6|"));
         System.exit(1);
      }

      boolean flag = false;
      int i = 0;
      if (astring.length > 1) {
         flag = sprlps.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fF").equals(astring[i]);
         i++;
      }

      FileInputStream fileinputstream = new FileInputStream(astring[i]);
      i++;

      try {
         sprrzm sprrzm = new sprrzm(fileinputstream);

         sprxgf sprxgf;
         while ((sprxgf = sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()) != null) {
            System.out.println(spregm.spr_u258A__u21C7_/* $VF was: spr▊⇇ */(sprxgf, flag));
         }
      } catch (Throwable throwable) {
         fileinputstream.close();
         throw throwable;
      }

      fileinputstream.close();
   }
}
