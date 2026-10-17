package com.spire.presentation.packages;

public class sprylha extends spruiha {
   private int spr_u2026_ = 128;
   private sprfnha[] spr_u203C_;
   private static final int spr_u201D_ = 128;
   private int spr_u2031_;

   public static boolean spr_u21AE__u21A0__uFEFF__u2014_/* $VF was: spr↮↠﻿— */(char[] achar, int i, char[] achar1, int j) {
      int k = i;
      int l = j + --k;

      while (achar[k] == achar1[l]) {
         k--;
         l--;
         if (k < 0) {
            return true;
         }
      }

      return false;
   }

   @Override
   public String spr_u2517__u21A1__uFEFF__u2014_/* $VF was: spr┗↡﻿— */(char[] achar, int i, int j) {
      if (j == 0) {
         return sprraia.spr_u201D_;
      }

      if (j < 0) {
         throw new sprawja(sprbva.spr_u2156__u201C_/* $VF was: spr⅖“ */("GJv\u0002_G}\u0002zQ3LvErVzTv"));
      }

      if (achar == null) {
         throw new sprdmia(sprakia.spr_u2156__u201C_/* $VF was: spr⅖“ */("=]\f\u0015\u0002P\u0010\u0015\u0000FI[\u001cY\u0005"));
      }

      if (0 <= i && i < achar.length && i + j <= achar.length) {
         int k = 0;
         int l = i + j;

         int i1;
         for (int j1 = i1 = i; j1 < l; j1 = i1) {
            k = (k << 5) - k + achar[i1++];
         }

         k &= Integer.MAX_VALUE;

         for (sprfnha sprfnha = this.spr_u203C_[k % this.spr_u2026_]; sprfnha != null; sprfnha = sprfnha.spr_u203C_) {
            if (sprfnha.spr_u2026_ == k && sprfnha.spr_u2020_ == j && spr_u21AE__u21A0__uFEFF__u2014_/* $VF was: spr↮↠﻿— */(sprfnha.spr_u2031_, sprfnha.spr_u2020_, achar, i)) {
               return sprfnha.spr_u201D_;
            }
         }

         return this.spr_u2449__u2529_/* $VF was: spr⑉┩ */(sprraia.spr_u3027__u21C6__uFEFF__u2014_/* $VF was: spr〧⇆﻿— */(achar, i, j), k);
      } else {
         throw new sprdeja(sprbva.spr_u2156__u201C_/* $VF was: spr⅖“ */("v{G3k}FvZ3K`\u0002|Wg\u0002|D3PrLtG="));
      }
   }

   public sprylha() {
      sprfnha[] asprfnha = new sprfnha[128];
      boolean flag = true;
      this.spr_u203C_ = asprfnha;
   }

   @Override
   public String spr_u2504__u21A0__uFEFF__u2014_/* $VF was: spr┄↠﻿— */(char[] achar, int i, int j) {
      if (j == 0) {
         return sprraia.spr_u201D_;
      }

      if (j < 0) {
         throw new sprawja(sprakia.spr_u2156__u201C_/* $VF was: spr⅖“ */("=]\f\u0015%P\u0007\u0015\u0000FI[\fR\bA\u0000C\f"));
      }

      if (achar == null) {
         throw new sprdmia(sprbva.spr_u2156__u201C_/* $VF was: spr⅖“ */("GJv\u0002xGj\u0002zQ3LfN\u007f"));
      }

      if (0 <= i && i < achar.length && j < achar.length) {
         int k = 0;
         int l = i + j;

         int i1;
         for (int j1 = i1 = i; j1 < l; j1 = i1) {
            k = (k << 5) - k + achar[i1++];
         }

         k &= Integer.MAX_VALUE;

         for (sprfnha sprfnha = this.spr_u203C_[k % this.spr_u2026_]; sprfnha != null; sprfnha = sprfnha.spr_u203C_) {
            if (sprfnha.spr_u2026_ == k && sprfnha.spr_u2020_ == j && spr_u21AE__u21A0__uFEFF__u2014_/* $VF was: spr↮↠﻿— */(sprfnha.spr_u2031_, sprfnha.spr_u2020_, achar, i)) {
               return sprfnha.spr_u201D_;
            }
         }

         return null;
      } else {
         throw new sprdeja(sprakia.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\u0001PI|\u0007Q\fMI\\\u001a\u0015\u0006@\u001d\u0015\u0006SIG\b[\u000ePG"));
      }
   }

   @Override
   public String spr_u251A_/* $VF was: spr┚ */(String s) {
      if (s == null) {
         throw new sprkyja("value");
      }

      int i;
      if ((i = s.length()) == 0) {
         return sprraia.spr_u201D_;
      }

      int j = 0;

      int k;
      for (int l = k = 0; l < i; l = k) {
         j = (j << 5) - j + s.charAt(k++);
      }

      j &= Integer.MAX_VALUE;

      for (sprfnha sprfnha = this.spr_u203C_[j % this.spr_u2026_]; sprfnha != null; sprfnha = sprfnha.spr_u203C_) {
         if (sprfnha.spr_u2026_ == j && sprfnha.spr_u2020_ == s.length() && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprfnha.spr_u201D_, s)) {
            return sprfnha.spr_u201D_;
         }
      }

      return null;
   }

   @Override
   public String spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(String s) {
      if (s == null) {
         throw new sprkyja("key");
      }

      int i;
      if ((i = s.length()) == 0) {
         return sprraia.spr_u201D_;
      }

      int j = 0;

      int k;
      for (int l = k = 0; l < i; l = k) {
         j = (j << 5) - j + s.charAt(k++);
      }

      j &= Integer.MAX_VALUE;

      for (sprfnha sprfnha = this.spr_u203C_[j % this.spr_u2026_]; sprfnha != null; sprfnha = sprfnha.spr_u203C_) {
         if (sprfnha.spr_u2026_ == j && sprfnha.spr_u2020_ == s.length() && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprfnha.spr_u201D_, s)) {
            return sprfnha.spr_u201D_;
         }
      }

      return this.spr_u2449__u2529_/* $VF was: spr⑉┩ */(s, j);
   }

   private String spr_u2449__u2529_(String arg0, int arg1) {
      int var3 = arg1 % this.spr_u2026_;
      this.spr_u203C_[var3] = new sprfnha(arg0, arg1, this.spr_u203C_[var3]);
      if (this.spr_u2031_++ == this.spr_u2026_) {
         this.spr_u2026_ <<= 1;
         int var4 = this.spr_u2026_ - 1;
         sprfnha[] var10000 = new sprfnha[this.spr_u2026_];
         boolean var10002 = true;
         sprfnha[] var5 = var10000;

         int var6;
         for(int var11 = var6 = 0; var11 < this.spr_u203C_.length; var11 = var6) {
            sprfnha var8;
            sprfnha var10;
            for(sprfnha var12 = var8 = this.spr_u203C_[var6]; var12 != null; var8 = var10) {
               int var9 = var8.spr_u2026_ & var4;
               var10 = var8.spr_u203C_;
               var8.spr_u203C_ = var5[var9];
               var12 = var10;
               var5[var9] = var8;
            }

            ++var6;
         }

         this.spr_u203C_ = var5;
      }

      return arg0;
   }
}
