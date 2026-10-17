package com.spire.presentation.packages;

import java.net.HttpURLConnection;
import java.net.URL;

public class sprckz {
   private static final String spr_u203C_ = "data:";
   private sprvts spr_u201D_ = new sprvts();
   private static final String spr_u2031_ = "base64";

   public String spr_u2339__u2595_/* $VF was: spr⌹▕ */(String s, String s1) {
      try {
         return s != null ? new sprspga(new sprspga(s), s1).toString() : new sprspga(s1).toString();
      } catch (Exception exception) {
         return null;
      }
   }

   public spreen spr_u257F__u2595_/* $VF was: spr╿▕ */(String s) throws Exception {
      if (s.length() > "data:".length() && "data:".equals(s.substring(0, 0 + "data:".length()).toLowerCase())) {
         int i = 0;
         int k = "data:".length();
         int j1 = k;

         while (j1 < s.length() && s.charAt(k) != ',' && s.charAt(k) != ';') {
            j1 = ++k;
         }

         while (k < s.length() && s.charAt(k) == ';') {
            j1 = ++k;

            while (j1 < s.length() && s.charAt(k) <= ' ') {
               j1 = ++k;
            }

            int a = k;
            j1 = k;

            while (j1 < s.length() && s.charAt(k) != ',' && s.charAt(k) != ';') {
               j1 = ++k;
            }

            int l = k;

            for (int i1 = a; i1 < l && s.charAt(l - 1) <= ' '; l--) {
               i1 = a;
            }

            if ("base64".equals(s.substring(a, a + (l - a)).toLowerCase())) {
               i = 1;
            }
         }

         if (k < s.length() && s.charAt(k) == ',') {
            k++;
            if (i != 0) {
               return new sprpdja(sprpkja.spr_u2550__u2444__uFEFF__u2014_/* $VF was: spr═⑄﻿— */(s.substring(k)));
            }

            return new sprpdja(sprwuia.spr_u2153__u2327__uFEFF__u2014_/* $VF was: spr⅓⌧﻿— */(s.substring(k)));
         }
      }

      try {
         if (s.startsWith("http")) {
            HttpURLConnection httpurlconnection = (HttpURLConnection)new URL(s).openConnection();
            httpurlconnection.setRequestMethod("GET");
            httpurlconnection.setConnectTimeout(10000);
            return spreen.spr_u2591__u2501_/* $VF was: spr░━ */(httpurlconnection.getInputStream());
         } else {
            return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
               this.spr_u201D_
                  .spr_u3020__u2557_/* $VF was: spr〠╗ */(new sprspga(s), "", sprvfia.spr_u233A__u222F__uFEFF__u2014_/* $VF was: spr⌺∯﻿— */(sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("4i\u0015x\u0006p"))),
               spreen.class
            );
         }
      } catch (UnsupportedOperationException unsupportedoperationexception) {
         return null;
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int l1 = (2 ^ 5) << 4 ^ 3 << 1;
      int i2 = (2 ^ 5) << 3 ^ 4;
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
