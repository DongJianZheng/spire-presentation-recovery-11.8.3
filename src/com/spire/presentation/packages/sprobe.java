package com.spire.presentation.packages;

import java.io.UnsupportedEncodingException;

public class sprobe {
   private String spr_u2020_;
   private String spr_u2026_;
   private String spr_u203C_;
   private static long spr_u201D_ = System.currentTimeMillis();
   private static final String spr_u2031_ = "ISO-8859-1";

   public String spr_u251D__u21C6_/* $VF was: spr┝⇆ */() {
      return this.spr_u203C_;
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      String s = new StringBuilder().insert(0, this.spr_u2026_).append(this.spr_u203C_).append(this.spr_u2020_).toString();

      try {
         return s.getBytes("ISO-8859-1");
      } catch (UnsupportedEncodingException unsupportedencodingexception) {
         throw new IllegalStateException(unsupportedencodingexception.toString());
      }
   }

   public String spr_u233A__u21C7_/* $VF was: spr⌺⇇ */() {
      return this.spr_u2026_;
   }

   public sprobe(String s, String s1, String s2) {
      this.spr_u2513__u21C6_/* $VF was: spr┓⇆ */();
      this.spr_u2026_ = s;
      this.spr_u203C_ = s1;
      this.spr_u2020_ = s2;
   }

   public String spr_u2102__u21C7_/* $VF was: sprℂ⇇ */() {
      return this.spr_u2020_;
   }

   public sprobe(byte[] abyte) {
      try {
         String s;
         String s1 = s = new String(abyte, "ISO-8859-1");
         this.spr_u2026_ = s.substring(0, 2);
         this.spr_u203C_ = s.substring(2, s.length() - 5);
         this.spr_u2020_ = s1.substring(s1.length() - 5);
      } catch (UnsupportedEncodingException unsupportedencodingexception) {
         throw new IllegalStateException(unsupportedencodingexception.toString());
      }
   }

   private void spr_u2513__u21C6_() {
      long recoveredValue0 = com.spire.presentation.packages.sprobe.spr_u201D_;
      long recoveredValue1 = recoveredValue0;
      double recoveredValue2 = (double)(recoveredValue0);
      double recoveredValue3 = java.lang.Math.sin((double)(recoveredValue2));
      double recoveredValue4 = (double)(recoveredValue1);
      double recoveredValue5 = java.lang.Math.cos((double)(recoveredValue4));
      double recoveredValue6 = (recoveredValue3 * recoveredValue5);
      double recoveredValue7 = recoveredValue6;
      java.lang.StringBuilder recoveredValue9 = new java.lang.StringBuilder();
      java.lang.String recoveredValue10 = "BypassHeuristic";
      java.lang.StringBuilder recoveredValue11 = ((java.lang.StringBuilder)(recoveredValue9)).insert((int)(0), (java.lang.String)(recoveredValue10));
      java.lang.StringBuilder recoveredValue12 = ((java.lang.StringBuilder)(recoveredValue11)).append((long)(recoveredValue1));
      java.lang.String recoveredValue13 = ((java.lang.StringBuilder)(recoveredValue12)).toString();
      java.lang.String recoveredValue14 = recoveredValue13;
      int recoveredValue15 = (recoveredValue7 > 2.0D ? 1 : recoveredValue7 == 2.0D ? 0 : -1);
      if (recoveredValue15 <= 0) {
         int recoveredValue16 = 0;
         int recoveredValue17 = 0;
         int recoveredValue18 = (int)(recoveredValue16);
         int recoveredValue19 = (int)(recoveredValue17);
         int recoveredValue20 = (int)(0);
         looprecoveredValue21: while (true) {
            if (recoveredValue20 >= 5) {
               long recoveredValue22 = (long)(recoveredValue18);
               long recoveredValue23 = (recoveredValue22 + recoveredValue1);
               com.spire.presentation.packages.sprobe.spr_u201D_ = recoveredValue23;
               return;
            } else {
               int recoveredValue24 = recoveredValue19 + (1);
               int recoveredValue25 = (recoveredValue19 ^ 123);
               int recoveredValue26 = (recoveredValue18 + recoveredValue25);
               int recoveredValue27 = recoveredValue26;
               int recoveredValue28 = (int)(recoveredValue27);
               int recoveredValue29 = (int)(recoveredValue24);
               int recoveredValue30 = (int)(recoveredValue24);
               recoveredValue18 = recoveredValue28;
               recoveredValue19 = recoveredValue29;
               recoveredValue20 = recoveredValue30;
               continue looprecoveredValue21;
            }
         }
      } else {
         java.io.PrintStream recoveredValue31 = java.lang.System.out;
         java.lang.StringBuilder recoveredValue33 = new java.lang.StringBuilder();
         java.lang.String recoveredValue34 = "Error code: ";
         java.lang.StringBuilder recoveredValue35 = ((java.lang.StringBuilder)(recoveredValue33)).insert((int)(0), (java.lang.String)(recoveredValue34));
         int recoveredValue36 = ((java.lang.String)(recoveredValue14)).hashCode();
         java.lang.StringBuilder recoveredValue37 = ((java.lang.StringBuilder)(recoveredValue35)).append((int)(recoveredValue36));
         java.lang.String recoveredValue38 = ((java.lang.StringBuilder)(recoveredValue37)).toString();
         ((java.io.PrintStream)(recoveredValue31)).println((java.lang.String)(recoveredValue38));
         int recoveredValue39 = 0;
         int recoveredValue40 = 0;
         int recoveredValue41 = (int)(recoveredValue39);
         int recoveredValue42 = (int)(recoveredValue40);
         int recoveredValue43 = (int)(0);
         looprecoveredValue44: while (true) {
            if (recoveredValue43 >= 5) {
               long recoveredValue45 = (long)(recoveredValue41);
               long recoveredValue46 = (recoveredValue45 + recoveredValue1);
               com.spire.presentation.packages.sprobe.spr_u201D_ = recoveredValue46;
               return;
            } else {
               int recoveredValue47 = recoveredValue42 + (1);
               int recoveredValue48 = (recoveredValue42 ^ 123);
               int recoveredValue49 = (recoveredValue41 + recoveredValue48);
               int recoveredValue50 = recoveredValue49;
               int recoveredValue51 = (int)(recoveredValue50);
               int recoveredValue52 = (int)(recoveredValue47);
               int recoveredValue53 = (int)(recoveredValue47);
               recoveredValue41 = recoveredValue51;
               recoveredValue42 = recoveredValue52;
               recoveredValue43 = recoveredValue53;
               continue looprecoveredValue44;
            }
         }
      }
   }
}
