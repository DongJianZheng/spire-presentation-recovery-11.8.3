package com.spire.presentation.packages;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;

public class sprnab extends BufferedReader {
   private static final String spr_u201D_ = "-----BEGIN ";
   private static final String spr_u2031_ = "-----END ";

   public sprpva spr_u06E9__u203B_/* $VF was: spr۩※ */() throws IOException {
      String s;
      String s2 = s = this.readLine();

      while (s2 != null && !s.startsWith("-----BEGIN ")) {
         s2 = s = this.readLine();
      }

      if (s != null) {
         s2 = s.substring("-----BEGIN ".length());
         int i = s2.indexOf(45);
         String s1 = s2.substring(0, i);
         if (i > 0) {
            return this.spr_u2504__u203B_/* $VF was: spr┄※ */(s1);
         }
      }

      return null;
   }

   public sprnab(Reader reader) {
      super(reader);
   }

   private com.spire.presentation.packages.sprpva spr_u2504__u203B_(java.lang.String arg0) throws java.io.IOException {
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
      com.spire.presentation.packages.sprnab recoveredValue13 = (com.spire.presentation.packages.sprnab)(this);
      looprecoveredValue14: while (true) {
         java.lang.String recoveredValue15 = ((com.spire.presentation.packages.sprnab)(recoveredValue13)).readLine();
         java.lang.String recoveredValue16 = recoveredValue15;
         if (recoveredValue15 == null) {
            if (!(recoveredValue16 != null)) {
               java.io.IOException recoveredValue25 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(recoveredValue6))))).append((java.lang.String)((com.spire.presentation.packages.sprjmo.spr_u2156__u201C_((java.lang.String)(("*@eZ*He[dJ"))))))))).toString())));
               throw recoveredValue25;
            }
            com.spire.presentation.packages.sprpva recoveredValue29 = new com.spire.presentation.packages.sprpva((java.lang.String)(arg0), (java.util.List)(recoveredValue12), (byte[])((com.spire.presentation.packages.spryqa.spr_u250A__u201D_((java.lang.String)((((java.lang.StringBuffer)(recoveredValue9)).toString()))))));
            return (com.spire.presentation.packages.sprpva)(recoveredValue29);
         } else {
            java.lang.String recoveredValue30 = ":";
            int recoveredValue31 = ((java.lang.String)(recoveredValue16)).indexOf((java.lang.String)(recoveredValue30));
            if (recoveredValue31 < 0) {
               int recoveredValue32 = ((java.lang.String)(recoveredValue16)).indexOf((java.lang.String)(recoveredValue6));
               if (recoveredValue32 == -1) {
                  java.lang.String recoveredValue33 = ((java.lang.String)(recoveredValue16)).trim();
                  java.lang.StringBuffer recoveredValue34 = ((java.lang.StringBuffer)(recoveredValue9)).append((java.lang.String)(recoveredValue33));
                  com.spire.presentation.packages.sprnab recoveredValue35 = (com.spire.presentation.packages.sprnab)(this);
                  recoveredValue13 = recoveredValue35;
                  continue looprecoveredValue14;
               } else {
                  if (!(recoveredValue16 != null)) {
                     java.io.IOException recoveredValue44 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)(recoveredValue6))))).append((java.lang.String)((com.spire.presentation.packages.sprjmo.spr_u2156__u201C_((java.lang.String)(("*@eZ*He[dJ"))))))))).toString())));
                     throw recoveredValue44;
                  }
                  com.spire.presentation.packages.sprpva recoveredValue48 = new com.spire.presentation.packages.sprpva((java.lang.String)(arg0), (java.util.List)(recoveredValue12), (byte[])((com.spire.presentation.packages.spryqa.spr_u250A__u201D_((java.lang.String)((((java.lang.StringBuffer)(recoveredValue9)).toString()))))));
                  return (com.spire.presentation.packages.sprpva)(recoveredValue48);
               }
            } else {
               int recoveredValue49 = ((java.lang.String)(recoveredValue16)).indexOf((int)(58));
               int recoveredValue50 = recoveredValue49;
               java.lang.String recoveredValue51 = ((java.lang.String)(recoveredValue16)).substring((int)(0), (int)(recoveredValue50));
               java.lang.String recoveredValue52 = recoveredValue51;
               int recoveredValue53 = (recoveredValue50 + 1);
               java.lang.String recoveredValue54 = ((java.lang.String)(recoveredValue16)).substring((int)(recoveredValue53));
               java.lang.String recoveredValue55 = ((java.lang.String)(recoveredValue54)).trim();
               java.lang.String recoveredValue56 = recoveredValue55;
               com.spire.presentation.packages.sprgoa recoveredValue58 = new com.spire.presentation.packages.sprgoa((java.lang.String)(recoveredValue52), (java.lang.String)(recoveredValue56));
               boolean recoveredValue59 = ((java.util.List)(recoveredValue12)).add((java.lang.Object)(recoveredValue58));
               com.spire.presentation.packages.sprnab recoveredValue60 = (com.spire.presentation.packages.sprnab)(this);
               recoveredValue13 = recoveredValue60;
               continue looprecoveredValue14;
            }
         }
      }
   }
}
