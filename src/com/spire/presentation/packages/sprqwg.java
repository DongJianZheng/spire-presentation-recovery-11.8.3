package com.spire.presentation.packages;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;

public class sprqwg extends BufferedReader {
   private static final String spr_u201D_ = "-----END ";
   private static final String spr_u2031_ = "-----BEGIN ";

   public sprqwg(Reader reader) {
      super(reader);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 3 ^ 2 ^ 5;
      int k1 = 5 << 4 ^ 2 ^ 5;
      int l1 = 2 << 3 ^ 2;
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

   public sprcle spr_u06E9__u203B_/* $VF was: spr۩※ */() throws IOException {
      String s;
      String s2 = s = this.readLine();

      while (s2 != null && !s.startsWith("-----BEGIN ")) {
         s2 = s = this.readLine();
      }

      int i;
      if (s != null && (i = (s = s.substring("-----BEGIN ".length())).indexOf(45)) > 0 && s.endsWith("-----") && s.length() - i == 5) {
         String s1 = s.substring(0, i);
         return this.spr_u2504__u203B_/* $VF was: spr┄※ */(s1);
      } else {
         return null;
      }
   }

   private com.spire.presentation.packages.sprcle spr_u2504__u203B_(java.lang.String arg0) throws java.io.IOException {
      java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
      java.lang.String recoveredValue2 = "-----END ";
      java.lang.StringBuilder recoveredValue3 = ((java.lang.StringBuilder)(recoveredValue1)).insert((int)(0), (java.lang.String)(recoveredValue2));
      java.lang.StringBuilder recoveredValue4 = ((java.lang.StringBuilder)(recoveredValue3)).append((java.lang.String)(arg0));
      java.lang.String recoveredValue5 = ((java.lang.StringBuilder)(recoveredValue4)).toString();
      java.lang.String recoveredValue6 = recoveredValue5;
      java.lang.StringBuffer recoveredValue8 = new java.lang.StringBuffer();
      java.lang.StringBuffer recoveredValue9 = recoveredValue8;
      java.util.ArrayList recoveredValue11 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue12 = recoveredValue11;
      com.spire.presentation.packages.sprqwg recoveredValue13 = (com.spire.presentation.packages.sprqwg)(this);
      looprecoveredValue14: while (true) {
         java.lang.String recoveredValue15 = ((com.spire.presentation.packages.sprqwg)(recoveredValue13)).readLine();
         java.lang.String recoveredValue16 = recoveredValue15;
         if (recoveredValue15 == null) {
            if (!(recoveredValue16 != null)) {
               java.io.IOException recoveredValue25 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(recoveredValue6))))).append((java.lang.String)((com.spire.presentation.packages.sprkpr.spr_u2156__u201C_((java.lang.String)(("8jwp8bwqv`"))))))))).toString())));
               throw recoveredValue25;
            }
            com.spire.presentation.packages.sprcle recoveredValue29 = new com.spire.presentation.packages.sprcle((java.lang.String)(arg0), (java.util.List)(recoveredValue12), (byte[])((com.spire.presentation.packages.sprtue.spr_u250A__u201D_((java.lang.String)((((java.lang.StringBuffer)(recoveredValue9)).toString()))))));
            return (com.spire.presentation.packages.sprcle)(recoveredValue29);
         } else {
            int recoveredValue30 = ((java.lang.String)(recoveredValue16)).indexOf((int)(58));
            int recoveredValue31 = recoveredValue30;
            if (recoveredValue30 < 0) {
               int recoveredValue32 = ((java.lang.String)(recoveredValue16)).indexOf((java.lang.String)(recoveredValue6));
               if (recoveredValue32 == -1) {
                  java.lang.String recoveredValue33 = ((java.lang.String)(recoveredValue16)).trim();
                  java.lang.StringBuffer recoveredValue34 = ((java.lang.StringBuffer)(recoveredValue9)).append((java.lang.String)(recoveredValue33));
                  com.spire.presentation.packages.sprqwg recoveredValue35 = (com.spire.presentation.packages.sprqwg)(this);
                  recoveredValue13 = recoveredValue35;
                  continue looprecoveredValue14;
               } else {
                  if (!(recoveredValue16 != null)) {
                     java.io.IOException recoveredValue44 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(recoveredValue6))))).append((java.lang.String)((com.spire.presentation.packages.sprkpr.spr_u2156__u201C_((java.lang.String)(("8jwp8bwqv`"))))))))).toString())));
                     throw recoveredValue44;
                  }
                  com.spire.presentation.packages.sprcle recoveredValue48 = new com.spire.presentation.packages.sprcle((java.lang.String)(arg0), (java.util.List)(recoveredValue12), (byte[])((com.spire.presentation.packages.sprtue.spr_u250A__u201D_((java.lang.String)((((java.lang.StringBuffer)(recoveredValue9)).toString()))))));
                  return (com.spire.presentation.packages.sprcle)(recoveredValue48);
               }
            } else {
               java.lang.String recoveredValue49 = ((java.lang.String)(recoveredValue16)).substring((int)(0), (int)(recoveredValue31));
               java.lang.String recoveredValue50 = recoveredValue49;
               int recoveredValue51 = (recoveredValue31 + 1);
               java.lang.String recoveredValue52 = ((java.lang.String)(recoveredValue16)).substring((int)(recoveredValue51));
               java.lang.String recoveredValue53 = ((java.lang.String)(recoveredValue52)).trim();
               java.lang.String recoveredValue54 = recoveredValue53;
               com.spire.presentation.packages.sprqme recoveredValue56 = new com.spire.presentation.packages.sprqme((java.lang.String)(recoveredValue50), (java.lang.String)(recoveredValue54));
               boolean recoveredValue57 = ((java.util.List)(recoveredValue12)).add((java.lang.Object)(recoveredValue56));
               com.spire.presentation.packages.sprqwg recoveredValue58 = (com.spire.presentation.packages.sprqwg)(this);
               recoveredValue13 = recoveredValue58;
               continue looprecoveredValue14;
            }
         }
      }
   }
}
