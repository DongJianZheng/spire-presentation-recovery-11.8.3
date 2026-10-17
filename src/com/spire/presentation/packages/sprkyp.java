package com.spire.presentation.packages;

public class sprkyp {
   private String spr_u2020_;
   private long spr_u2026_;
   private String spr_u203C_;
   private String spr_u201D_;
   private byte[] spr_u2031_;

   public String spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u203C_;
   }

   public void spr_u322E__u20DE__u2531_/* $VF was: spr㈮⃞┱ */(long i) {
      this.spr_u2026_ = i;
   }

   public void spr_u233A__u00AE_/* $VF was: spr⌺® */(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   public byte[] spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u2031_;
   }

   public String spr_u2509__u2021_/* $VF was: spr┉‡ */() {
      return this.spr_u201D_;
   }

   public static sprkyp spr_u2247__u2530_/* $VF was: spr≇┰ */(String s, byte[] abyte, String s1) {
      return spr_u2476__u2531_/* $VF was: spr⑶┱ */(s, abyte, s1, null);
   }

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u2020_ = s;
   }

   public void spr_u233C__u251A_/* $VF was: spr⌼┚ */(String s) {
      this.spr_u203C_ = s;
   }

   public long spr_u2511__u2446_/* $VF was: spr┑⑆ */() {
      return this.spr_u2026_;
   }

   public static sprkyp spr_u2476__u2531_/* $VF was: spr⑶┱ */(String s, byte[] abyte, String s1, String s2) {
      int i = abyte.length;
      sprkyp sprkyp = new sprkyp();
      sprkyp.spr_u2327__u2505_/* $VF was: spr⌧┅ */(s1);
      sprkyp.spr_u233A__u00AE_/* $VF was: spr⌺® */(abyte);
      sprkyp.spr_u322E__u20DE__u2531_/* $VF was: spr㈮⃞┱ */(i);
      sprkyp.spr_u233C__u251A_/* $VF was: spr⌼┚ */(s2);
      sprkyp.spr_u2503__u00AC_/* $VF was: spr┃¬ */(s);
      return sprkyp;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2020_;
   }

   public void spr_u2327__u2505_/* $VF was: spr⌧┅ */(String s) {
      this.spr_u201D_ = s;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 3 << 1;
      int l1 = (2 ^ 5) << 3 ^ 5;
      int i2 = (2 ^ 5) << 4 ^ 2 << 1;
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
