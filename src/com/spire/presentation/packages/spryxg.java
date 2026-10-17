package com.spire.presentation.packages;

import java.security.SecureRandom;

public class spryxg {
   private sprsm spr_u2026_;
   private int spr_u203C_ = 96;
   private SecureRandom spr_u201D_;
   private int spr_u2031_;

   public spryxg spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u201D_ = securerandom;
      return this;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ (3 ^ 5) << 1;
      int l1 = 1 << 3 ^ 2;
      int i2 = 1 << 3 ^ 2 ^ 5;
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

   public spryxg(int i, sprsm sprsm, int j) {
      this.spr_u2031_ = i;
      this.spr_u2026_ = sprsm;
      if (j >= 0 && j <= 255) {
         this.spr_u203C_ = j;
      } else {
         throw new IllegalArgumentException(
            sprzgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u0019shW^V_\u0018]YGMN\u0018DM_KB\\N\u0018D^\u000bJJVL]\u000b\b\u000bLD\u0018\u0019\r\u001e\u0016")
         );
      }
   }

   public spryxg(int i) {
      this(i, new sprzvg());
   }

   public spryxg(int i, int j) {
      this(i, new sprzvg(), j);
   }

   public sprysg spr_u2513_/* $VF was: spr┓ */(char[] achar) {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new SecureRandom();
      }

      return new sprgxg(this, this.spr_u2031_, this.spr_u2026_, this.spr_u203C_, this.spr_u201D_, achar);
   }

   public spryxg(int i, sprsm sprsm) {
      this(i, sprsm, 96);
   }
}
