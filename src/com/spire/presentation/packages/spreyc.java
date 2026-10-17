package com.spire.presentation.packages;

public class spreyc {
   public static final String spr_u00B6_ = "key expansion";
   public static final String spr_u201C_ = "client EAP encryption";
   public static final String spr_u2018_ = "master secret";
   public static final String spr_u2020_ = "ttls keying material";
   public static final String spr_u2026_ = "EXTRACTOR-dtls_srtp";
   public static final String spr_u203C_ = "ttls challenge";
   public static final String spr_u201D_ = "client finished";
   public static final String spr_u2031_ = "server finished";

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 1 << 3 ^ 3;
      int k1 = (2 ^ 5) << 3 ^ 5;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 3;

      while (i1 >= 0) {
         int j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }
}
