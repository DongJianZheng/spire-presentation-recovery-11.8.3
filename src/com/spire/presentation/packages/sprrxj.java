package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.MessageDigest;
import java.security.Signature;
import javax.crypto.Mac;

public class sprrxj {
   public static OutputStream spr_u250B__u2444_/* $VF was: spr┋⑄ */(Signature signature) {
      return new spreyj(signature);
   }

   public static OutputStream spr_u2546__u2440_/* $VF was: spr╆⑀ */(MessageDigest messagedigest) {
      return new sprjxj(messagedigest);
   }

   public static OutputStream spr_u2557__u2440_/* $VF was: spr╗⑀ */(Mac mac) {
      return new sprqxj(mac);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 5;
      int l1 = 4 << 4 ^ 5 << 1;
      int i2 = (3 ^ 5) << 3 ^ 1;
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
}
