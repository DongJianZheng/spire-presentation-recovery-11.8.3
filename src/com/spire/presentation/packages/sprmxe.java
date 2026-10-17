package com.spire.presentation.packages;

import java.security.InvalidParameterException;
import java.security.spec.AlgorithmParameterSpec;

public class sprmxe implements AlgorithmParameterSpec {
   private int spr_u2018_;
   public static final int spr_u2020_ = 50;
   private int spr_u2026_;
   public static final int spr_u203C_ = 11;
   private int spr_u201D_;
   private int spr_u2031_;

   public int spr_u2103__u2020_/* $VF was: spr℃† */() {
      return this.spr_u201D_;
   }

   public sprmxe() {
      this(11, 50);
   }

   public sprmxe(int i) {
      if (i < 1) {
         throw new IllegalArgumentException(sprfhi.spr_u2156__u201C_/* $VF was: spr⅖“ */("=T/\u0011%X,Tv\\#B\"\u00114TvA9B?E?G3"));
      }

      sprmxe sprmxe = this;
      this.spr_u2031_ = 0;

      for (this.spr_u2026_ = 1; sprmxe.spr_u2026_ < i; this.spr_u2031_++) {
         sprmxe = this;
         this.spr_u2026_ <<= 1;
      }

      this.spr_u2018_ = this.spr_u2026_ >>> 1;
      this.spr_u2018_ = this.spr_u2018_ / this.spr_u2031_;
      this.spr_u201D_ = sprrgf.spr_u2026__u2020_/* $VF was: spr…† */(this.spr_u2031_);
   }

   public int spr_u2449__u2046_/* $VF was: spr⑉⁆ */() {
      return this.spr_u2018_;
   }

   public int spr_u21AE__u2042_/* $VF was: spr↮⁂ */() {
      return this.spr_u2031_;
   }

   public sprmxe(int i, int j) throws InvalidParameterException {
      if (i < 1) {
         throw new IllegalArgumentException(sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */("oQo\u0004q\u0005\"\u0013gQr\u001eq\u0018v\u0018t\u0014"));
      }

      if (i > 32) {
         throw new IllegalArgumentException(sprfhi.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\vX%\u0011\"^9\u0011:P$V3"));
      }

      this.spr_u2031_ = i;
      this.spr_u2026_ = 1 << i;
      if (j < 0) {
         throw new IllegalArgumentException(sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */("vQo\u0004q\u0005\"\u0013gQr\u001eq\u0018v\u0018t\u0014"));
      }

      if (j > this.spr_u2026_) {
         throw new IllegalArgumentException(sprfhi.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\u0011;D%EvS3\u0011:T%BvE>P8\u00118\u0011k\u0011do;"));
      }

      this.spr_u2018_ = j;
      this.spr_u201D_ = sprrgf.spr_u2026__u2020_/* $VF was: spr…† */(i);
   }

   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u2026_;
   }

   public sprmxe(int i, int j, int k) {
      this.spr_u2031_ = i;
      if (i < 1) {
         throw new IllegalArgumentException(sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */("oQo\u0004q\u0005\"\u0013gQr\u001eq\u0018v\u0018t\u0014"));
      }

      if (i > 32) {
         throw new IllegalArgumentException(sprfhi.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\\vX%\u0011\"^9\u0011:P$V3"));
      }

      this.spr_u2026_ = 1 << i;
      this.spr_u2018_ = j;
      if (j < 0) {
         throw new IllegalArgumentException(sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */("vQo\u0004q\u0005\"\u0013gQr\u001eq\u0018v\u0018t\u0014"));
      }

      if (j > this.spr_u2026_) {
         throw new IllegalArgumentException(sprfhi.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\u0011;D%EvS3\u0011:T%BvE>P8\u00118\u0011k\u0011do;"));
      }

      if (sprrgf.spr_u252F__u2021_/* $VF was: spr┯‡ */(k) == i && sprrgf.spr_u203B__u2020_/* $VF was: spr※† */(k)) {
         this.spr_u201D_ = k;
      } else {
         throw new IllegalArgumentException(
            sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "r\u001en\bl\u001eo\u0018c\u001d\"\u0018qQl\u001evQcQd\u0018g\u001dfQr\u001en\bl\u001eo\u0018c\u001d\"\u0017m\u0003\"6DY0/oX"
            )
         );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 3;
      int l1 = 1 << 3 ^ 3 ^ 5;
      int i2 = (3 ^ 5) << 4 ^ 4 << 1;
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
