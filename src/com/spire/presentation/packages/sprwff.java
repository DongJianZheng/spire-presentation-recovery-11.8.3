package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprwff {
   private int[] spr_u2031_;

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      int i;
      int j = sproef.spr_u2154__u2021_/* $VF was: spr⅔‡ */((i = this.spr_u2031_.length) - 1);
      byte[] abyte1 = new byte[4 + i * j];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprfdf.spr_u2534__u2020_/* $VF was: spr┴† */(i, abyte, 0);

      int k;
      for (int l = k = 0; l < i; l = k) {
         int i1 = this.spr_u2031_[k];
         int j1 = k * j;
         k++;
         sprfdf.spr_u2594__u2021_/* $VF was: spr▔‡ */(i1, abyte, 4 + j1, j);
      }

      return abyte;
   }

   public sprwff(int i, SecureRandom securerandom) {
      if (i <= 0) {
         throw new IllegalArgumentException(sprtpa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\n\r\u0005\u0017\r\u001fD\u0017\u0001\u0015\u0003\u000f\f"));
      }

      int[] aint2 = new int[i];
      boolean flag = true;
      this.spr_u2031_ = aint2;
      int[] aint1 = new int[i];
      int k1 = 1;
      int[] aint = aint1;

      int j;
      for (int i1 = j = 0; i1 < i; i1 = j) {
         aint[j] = j++;
      }

      j = i;

      int k;
      for (int j1 = k = 0; j1 < i; j1 = k) {
         int l = sprfhf.spr_u258D__u2020_/* $VF was: spr▍† */(securerandom, j);
         j--;
         this.spr_u2031_[k] = aint[l];
         k1 = aint[j];
         k++;
         aint[l] = k1;
      }
   }

   public int[] spr_u322F__u20E0__u2021_/* $VF was: spr㈯⃠‡ */() {
      return sprydf.spr_u2247__u2021_/* $VF was: spr≇‡ */(this.spr_u2031_);
   }

   @Override
   public String toString() {
      String s = new StringBuilder().insert(0, "[").append(this.spr_u2031_[0]).toString();

      int i;
      for (int j = i = 1; j < this.spr_u2031_.length; j = i) {
         StringBuilder stringbuilder = new StringBuilder().insert(0, s).append(sprxrq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bn"));
         int k = this.spr_u2031_[i];
         i++;
         s = stringbuilder.append(k).toString();
      }

      return new StringBuilder().insert(0, s).append("]").toString();
   }

   @Override
   public int hashCode() {
      return sproze.spr_u215E__u201D_/* $VF was: spr⅞” */(this.spr_u2031_);
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprwff)) {
         return false;
      }

      sprwff sprwff = (sprwff)object;
      return sprydf.spr_u2529__u2020_/* $VF was: spr┩† */(this.spr_u2031_, sprwff.spr_u2031_);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 5;
      int k1 = 3 << 3 ^ 3;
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

   public sprwff spr_u2578__u222D_/* $VF was: spr╸∭ */(sprwff sprwff) {
      if (sprwff.spr_u2031_.length != this.spr_u2031_.length) {
         throw new IllegalArgumentException(sprtpa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u001e\n\u001c\u0010\u0013D\u0016\r\b\t\u001a\u0010\u0018\f"));
      }

      sprwff sprwffx = new sprwff(this.spr_u2031_.length);

      int i;
      for (int j = i = this.spr_u2031_.length - 1; j >= 0; j = i) {
         int k = i;
         int l = this.spr_u2031_[sprwff.spr_u2031_[i]];
         i--;
         sprwffx.spr_u2031_[k] = l;
      }

      return sprwffx;
   }

   public sprwff spr_u2586__u2021_/* $VF was: spr▆‡ */() {
      sprwff sprwff = new sprwff(this.spr_u2031_.length);

      int i;
      for (int j = i = this.spr_u2031_.length - 1; j >= 0; j = i) {
         sprwff.spr_u2031_[this.spr_u2031_[i]] = i--;
      }

      return sprwff;
   }

   public sprwff(byte[] abyte) {
      if (abyte.length <= 4) {
         throw new IllegalArgumentException(sprxrq.spr_u2156__u201C_/* $VF was: spr⅖“ */("^ A/['SnR T!S'Y)"));
      }

      int i;
      int j = sproef.spr_u2154__u2021_/* $VF was: spr⅔‡ */((i = sprfdf.spr_u251D__u2020_/* $VF was: spr┝† */(abyte, 0)) - 1);
      if (abyte.length != 4 + i * j) {
         throw new IllegalArgumentException(sprtpa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\n\r\u0005\u0017\r\u001fD\u001e\n\u0018\u000b\u001f\r\u0015\u0003"));
      }

      int[] aint1 = new int[i];
      boolean flag = true;
      this.spr_u2031_ = aint1;

      int k;
      for (int i1 = k = 0; i1 < i; i1 = k) {
         int[] aint = this.spr_u2031_;
         int l = k;
         int j1 = sprfdf.spr_u257E__u2021_/* $VF was: spr╾‡ */(abyte, 4 + k * j, j);
         k++;
         aint[l] = j1;
      }

      if (!this.spr_u253C__u2020_/* $VF was: spr┼† */(this.spr_u2031_)) {
         throw new IllegalArgumentException(sprxrq.spr_u2156__u201C_/* $VF was: spr⅖“ */("^ A/['SnR T!S'Y)"));
      }
   }

   public sprwff(int i) {
      if (i <= 0) {
         throw new IllegalArgumentException(sprtpa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\n\r\u0005\u0017\r\u001fD\u0017\u0001\u0015\u0003\u000f\f"));
      }

      int[] aint = new int[i];
      boolean flag = true;
      this.spr_u2031_ = aint;

      int j;
      for (int k = j = i - 1; k >= 0; k = j) {
         this.spr_u2031_[j] = j--;
      }
   }

   public sprwff(int[] aint) {
      if (!this.spr_u253C__u2020_/* $VF was: spr┼† */(aint)) {
         throw new IllegalArgumentException(sprxrq.spr_u2156__u201C_/* $VF was: spr⅖“ */("/E<V7\u0017'DnY!CnVnG+E#B:V:^!YnA+T:X<"));
      }

      this.spr_u2031_ = sprydf.spr_u2247__u2021_/* $VF was: spr≇‡ */(aint);
   }

   private boolean spr_u253C__u2020_(int[] arg0) {
      int var2;
      boolean[] var10000 = new boolean[var2 = arg0.length];
      boolean var10002 = true;
      boolean[] var3 = var10000;

      int var4;
      for(int var5 = var4 = 0; var5 < var2; var5 = var4) {
         if (arg0[var4] < 0 || arg0[var4] >= var2 || var3[arg0[var4]]) {
            return false;
         }

         int var10001 = arg0[var4];
         ++var4;
         var3[var10001] = true;
      }

      return true;
   }
}
