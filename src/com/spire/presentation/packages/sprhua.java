package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprhua {
   private static final boolean[] spr_u00B6_;
   private static final short[] spr_u201C_;
   private static final int[] spr_u2018_;
   private static SecureRandom spr_u2020_ = new SecureRandom();
   private int[] spr_u2026_;
   private int spr_u203C_;
   private static final int[] spr_u201D_;
   private int spr_u2031_;

   public void spr_u224B__u2046_/* $VF was: spr≋⁆ */(int i) throws RuntimeException {
      if (i < 0 || i > this.spr_u2031_ - 1) {
         throw new RuntimeException();
      }

      if (i <= this.spr_u2031_ - 1) {
         this.spr_u2026_[i >>> 5] = this.spr_u2026_[i >>> 5] & ~spr_u201D_[i & 31];
      }
   }

   public sprhua(int i) {
      int j = i;
      if (i < 1) {
         j = 1;
      }

      this.spr_u203C_ = (j - 1 >> 5) + 1;
      int[] aint = new int[this.spr_u203C_];
      boolean flag = true;
      this.spr_u2026_ = aint;
      this.spr_u2031_ = j;
   }

   public void spr_u3020__u2020_/* $VF was: spr〠† */(int i) throws RuntimeException {
      if (i < 0 || i > this.spr_u2031_ - 1) {
         throw new RuntimeException();
      }

      if (i <= this.spr_u2031_ - 1) {
         this.spr_u2026_[i >>> 5] = this.spr_u2026_[i >>> 5] ^ spr_u201D_[i & 31];
      }
   }

   public boolean spr_u224C_/* $VF was: spr≌ */() {
      int i;
      for (int j = i = 1; j < this.spr_u203C_; j = ++i) {
         if (this.spr_u2026_[i] != 0) {
            return false;
         }
      }

      return this.spr_u2026_[0] == 1;
   }

   public void spr_u2122__u2046_/* $VF was: spr™⁆ */(sprhua sprhua, int i) {
      if (i == 0) {
         this.spr_u2023__u2042_/* $VF was: spr‣⁂ */(sprhua);
      } else {
         this.spr_u21A1__u2046_/* $VF was: spr↡⁆ */(sprhua.spr_u2031_ + i);
         int k = i >>> 5;

         int j;
         for (int l = j = sprhua.spr_u203C_ - 1; l >= 0; l = j) {
            if (j + k + 1 < this.spr_u203C_ && (i & 31) != 0) {
               this.spr_u2026_[j + k + 1] = this.spr_u2026_[j + k + 1] ^ sprhua.spr_u2026_[j] >>> 32 - (i & 31);
            }

            int i1 = j + k;
            int j1 = this.spr_u2026_[j + k] ^ sprhua.spr_u2026_[j] << (i & 31);
            j--;
            this.spr_u2026_[i1] = j1;
         }
      }
   }

   public void spr_u232E__u2046_/* $VF was: spr⌮⁆ */() {
      int i;
      for (int j = i = 0; j < this.spr_u203C_; j = i) {
         this.spr_u2026_[i++] = -1;
      }

      this.spr_u233B__u2046_/* $VF was: spr⌻⁆ */();
   }

   public sprhua spr_u2536__u2046_/* $VF was: spr┶⁆ */(sprhua sprhua) throws RuntimeException {
      sprhua sprhuax = new sprhua(this.spr_u2031_);
      sprhua sprhuaxx = new sprhua(this);
      sprhua sprhuaxxx;
      if ((sprhuaxxx = new sprhua(sprhua)).spr_u21AE_/* $VF was: spr↮ */()) {
         throw new RuntimeException();
      }

      sprhuaxx.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();
      sprhuaxxx.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();
      if (sprhuaxx.spr_u2031_ < sprhuaxxx.spr_u2031_) {
         return new sprhua(0);
      }

      int i = sprhuaxx.spr_u2031_ - sprhuaxxx.spr_u2031_;
      int j = i;
      sprhuax.spr_u21A1__u2046_/* $VF was: spr↡⁆ */(i + 1);

      while (j >= 0) {
         sprhua sprhuaxxxx = sprhuaxxx.spr_u252A__u2021_/* $VF was: spr┪‡ */(i);
         sprhuaxx.spr_u2020__u2046_/* $VF was: spr†⁆ */(sprhuaxxxx);
         sprhuaxx.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();
         sprhuax.spr_u3020__u2020_/* $VF was: spr〠† */(i);
         j = i = sprhuaxx.spr_u2031_ - sprhuaxxx.spr_u2031_;
      }

      return sprhuax;
   }

   public void spr_u2535__u2046_/* $VF was: spr┵⁆ */() {
      if ((this.spr_u2031_ & 31) == 0) {
         this.spr_u2031_++;
         this.spr_u203C_++;
         if (this.spr_u203C_ > this.spr_u2026_.length) {
            int[] aint1 = new int[this.spr_u203C_];
            boolean flag = true;
            int[] aint = aint1;
            System.arraycopy(this.spr_u2026_, 0, aint, 0, this.spr_u2026_.length);
            this.spr_u2026_ = null;
            this.spr_u2026_ = aint;
         }

         int i;
         for (int k1 = i = this.spr_u203C_ - 1; k1 >= 1; k1 = i) {
            this.spr_u2026_[i] = this.spr_u2026_[i] | this.spr_u2026_[i - 1] >>> 31;
            int l = i - 1;
            int l1 = this.spr_u2026_[i - 1] << 1;
            i--;
            this.spr_u2026_[l] = l1;
         }
      } else {
         this.spr_u2031_++;

         int j;
         for (int k = j = this.spr_u203C_ - 1; k >= 1; k = j) {
            this.spr_u2026_[j] = this.spr_u2026_[j] << 1;
            int i1 = j;
            int j1 = this.spr_u2026_[j] | this.spr_u2026_[j - 1] >>> 31;
            j--;
            this.spr_u2026_[i1] = j1;
         }

         this.spr_u2026_[0] = this.spr_u2026_[0] << 1;
      }
   }

   public sprhua spr_u3028__u2046_/* $VF was: spr〨⁆ */(sprhua sprhua) {
      int i;
      this.spr_u21A1__u2046_/* $VF was: spr↡⁆ */(i = Math.max(this.spr_u2031_, sprhua.spr_u2031_));
      sprhua.spr_u21A1__u2046_/* $VF was: spr↡⁆ */(i);
      return this.spr_u2539__u2046_/* $VF was: spr┹⁆ */(sprhua);
   }

   public sprhua(int i, BigInteger biginteger) {
      int j = i;
      if (i < 1) {
         j = 1;
      }

      this.spr_u203C_ = (j - 1 >> 5) + 1;
      int[] aint = new int[this.spr_u203C_];
      boolean flag1 = true;
      this.spr_u2026_ = aint;
      this.spr_u2031_ = j;
      byte[] abyte;
      if ((abyte = biginteger.toByteArray())[0] == 0) {
         byte[] abyte2 = new byte[abyte.length - 1];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         System.arraycopy(abyte, 1, abyte1, 0, abyte1.length);
         abyte = abyte1;
      }

      int j1 = abyte.length & 3;
      int l = (abyte.length - 1 >> 2) + 1;

      int k;
      for (int k1 = k = 0; k1 < j1; k1 = k) {
         int l2 = l - 1;
         int j2 = this.spr_u2026_[l - 1] | (abyte[k] & 255) << (j1 - 1 - k << 3);
         k++;
         this.spr_u2026_[l2] = j2;
      }

      int i1 = 0;

      for (int l1 = k = 0; l1 <= abyte.length - 4 >> 2; l1 = k) {
         i1 = abyte.length - 1 - (k << 2);
         this.spr_u2026_[k] = abyte[i1] & 255;
         this.spr_u2026_[k] = this.spr_u2026_[k] | abyte[i1 - 1] << 8 & 0xFF00;
         this.spr_u2026_[k] = this.spr_u2026_[k] | abyte[i1 - 2] << 16 & 0xFF0000;
         int i2 = k;
         int k2 = this.spr_u2026_[k] | abyte[i1 - 3] << 24 & 0xFF000000;
         k++;
         this.spr_u2026_[i2] = k2;
      }

      if ((this.spr_u2031_ & 31) != 0) {
         this.spr_u2026_[this.spr_u203C_ - 1] = this.spr_u2026_[this.spr_u203C_ - 1] & spr_u2018_[this.spr_u2031_ & 31];
      }

      this.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();
   }

   @Override
   public Object clone() {
      return new sprhua(this);
   }

   public void spr_u2542__u2020_/* $VF was: spr╂† */() {
      this.spr_u3020__u2020_/* $VF was: spr〠† */(0);
   }

   public sprhua(int i, String s) {
      int j = i;
      if (i < 1) {
         j = 1;
      }

      this.spr_u203C_ = (j - 1 >> 5) + 1;
      int[] aint = new int[this.spr_u203C_];
      boolean flag = true;
      this.spr_u2026_ = aint;
      this.spr_u2031_ = j;
      if (s.equalsIgnoreCase(sprywa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001R\tX"))) {
         this.spr_u2530__u2020_/* $VF was: spr┰† */();
      } else if (s.equalsIgnoreCase(sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fj\u0015"))) {
         this.spr_u25A5__u2021_/* $VF was: spr▥‡ */();
      } else if (s.equalsIgnoreCase(sprywa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tV\u0015S\u0014Z"))) {
         this.spr_u3180__u2020_/* $VF was: sprㆀ† */();
      } else if (s.equalsIgnoreCase("X")) {
         this.spr_u2526__u2046_/* $VF was: spr┦⁆ */();
      } else if (s.equalsIgnoreCase(sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011h\u001c"))) {
         this.spr_u232E__u2046_/* $VF was: spr⌮⁆ */();
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprywa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ee)x)-{P\u001d%\u000bx7n5x6~:{{`:d{t:{7r?7.d2y<7"))
               .append(s)
               .append(sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00041WpR1H%Aq"))
               .toString()
         );
      }
   }

   public sprhua[] spr_u00B6__u2046_/* $VF was: spr¶⁆ */(sprhua sprhua) throws RuntimeException {
      sprhua[] asprhua1 = new sprhua[2];
      boolean flag = true;
      sprhua[] asprhua = asprhua1;
      sprhua sprhuax = new sprhua(this.spr_u2031_);
      sprhua sprhuaxx = new sprhua(this);
      sprhua sprhuaxxx;
      if ((sprhuaxxx = new sprhua(sprhua)).spr_u21AE_/* $VF was: spr↮ */()) {
         throw new RuntimeException();
      }

      sprhuaxx.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();
      sprhuaxxx.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();
      if (sprhuaxx.spr_u2031_ < sprhuaxxx.spr_u2031_) {
         boolean flag1 = false;
         asprhua[0] = new sprhua(0);
         asprhua[1] = sprhuaxx;
         return asprhua;
      }

      int i = sprhuaxx.spr_u2031_ - sprhuaxxx.spr_u2031_;
      int j = i;
      sprhuax.spr_u21A1__u2046_/* $VF was: spr↡⁆ */(i + 1);

      while (j >= 0) {
         sprhua sprhuaxxxx = sprhuaxxx.spr_u252A__u2021_/* $VF was: spr┪‡ */(i);
         sprhuaxx.spr_u2020__u2046_/* $VF was: spr†⁆ */(sprhuaxxxx);
         sprhuaxx.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();
         sprhuax.spr_u3020__u2020_/* $VF was: spr〠† */(i);
         j = i = sprhuaxx.spr_u2031_ - sprhuaxxx.spr_u2031_;
      }

      asprhua[0] = sprhuax;
      asprhua[1] = sprhuaxx;
      return asprhua;
   }

   public void spr_u2530__u2020_/* $VF was: spr┰† */() {
      int i;
      for (int j = i = 0; j < this.spr_u203C_; j = i) {
         this.spr_u2026_[i++] = 0;
      }
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_ + this.spr_u2026_.hashCode();
   }

   public sprhua spr_u252A__u2021_/* $VF was: spr┪‡ */(int i) {
      sprhua sprhua = new sprhua(this.spr_u2031_ + i, this.spr_u2026_);
      if (i >= 32) {
         sprhua.spr_u2021__u2046_/* $VF was: spr‡⁆ */(i >>> 5);
      }

      int j;
      if ((j = i & 31) != 0) {
         int k;
         for (int l = k = sprhua.spr_u203C_ - 1; l >= 1; l = k) {
            sprhua.spr_u2026_[k] = sprhua.spr_u2026_[k] << j;
            int i1 = k;
            int j1 = sprhua.spr_u2026_[k] | sprhua.spr_u2026_[k - 1] >>> 32 - j;
            k--;
            sprhua.spr_u2026_[i1] = j1;
         }

         sprhua.spr_u2026_[0] = sprhua.spr_u2026_[0] << j;
      }

      return sprhua;
   }

   public void spr_u253F__u2020_/* $VF was: spr┿† */(SecureRandom securerandom) {
      int i;
      for (int j = i = 0; j < this.spr_u203C_; j = i) {
         int[] aint = this.spr_u2026_;
         int k = i;
         int l = securerandom.nextInt();
         i++;
         aint[k] = l;
      }

      this.spr_u233B__u2046_/* $VF was: spr⌻⁆ */();
   }

   public void spr_u2023__u2042_/* $VF was: spr‣⁂ */(sprhua sprhua) {
      this.spr_u21A1__u2046_/* $VF was: spr↡⁆ */(sprhua.spr_u2031_);
      this.spr_u25A8__u2046_/* $VF was: spr▨⁆ */(sprhua);
   }

   public void spr_u2526__u2046_/* $VF was: spr┦⁆ */() {
      int i;
      for (int j = i = 1; j < this.spr_u203C_; j = i) {
         this.spr_u2026_[i++] = 0;
      }

      this.spr_u2026_[0] = 2;
   }

   public sprhua spr_u2042__u2042_/* $VF was: spr⁂⁂ */(sprhua sprhua) {
      return this.spr_u06E9__u2046_/* $VF was: spr۩⁆ */(sprhua);
   }

   public String spr_u2243_/* $VF was: spr≃ */(int i) {
      char[] achar1 = new char[16];
      boolean flag = true;
      achar1[0] = '0';
      achar1[1] = '1';
      achar1[2] = '2';
      achar1[3] = '3';
      achar1[4] = '4';
      achar1[5] = '5';
      achar1[6] = '6';
      achar1[7] = '7';
      achar1[8] = '8';
      achar1[9] = '9';
      achar1[10] = 'a';
      achar1[11] = 'b';
      achar1[12] = 'c';
      achar1[13] = 'd';
      achar1[14] = 'e';
      achar1[15] = 'f';
      char[] achar = achar1;
      String[] astring1 = new String[16];
      flag = true;
      astring1[0] = sprywa.spr_u2156__u201C_/* $VF was: spr⅖“ */("k'k'");
      astring1[1] = sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014`\u0014a");
      astring1[2] = sprywa.spr_u2156__u201C_/* $VF was: spr⅖“ */("k'j'");
      astring1[3] = sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014`\u0015a");
      astring1[4] = sprywa.spr_u2156__u201C_/* $VF was: spr⅖“ */("k&k'");
      astring1[5] = sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014a\u0014a");
      astring1[6] = sprywa.spr_u2156__u201C_/* $VF was: spr⅖“ */("k&j'");
      astring1[7] = sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014a\u0015a");
      astring1[8] = "1000";
      astring1[9] = sprywa.spr_u2156__u201C_/* $VF was: spr⅖“ */("j'k&");
      astring1[10] = sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015`\u0015`");
      astring1[11] = sprywa.spr_u2156__u201C_/* $VF was: spr⅖“ */("j'j&");
      astring1[12] = sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015a\u0014`");
      astring1[13] = sprywa.spr_u2156__u201C_/* $VF was: spr⅖“ */("j&k&");
      astring1[14] = sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015a\u0015`");
      astring1[15] = sprywa.spr_u2156__u201C_/* $VF was: spr⅖“ */("j&j&");
      String[] astring = astring1;
      String s = new String();
      int j;
      if (i == 16) {
         for (int k = j = this.spr_u203C_ - 1; k >= 0; k = j) {
            s = new StringBuilder().insert(0, s).append(achar[this.spr_u2026_[j] >>> 28 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[this.spr_u2026_[j] >>> 24 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[this.spr_u2026_[j] >>> 20 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[this.spr_u2026_[j] >>> 16 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[this.spr_u2026_[j] >>> 12 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[this.spr_u2026_[j] >>> 8 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[this.spr_u2026_[j] >>> 4 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(achar[this.spr_u2026_[j] & 15]).toString();
            StringBuilder stringbuilder = new StringBuilder().insert(0, s);
            j--;
            s = stringbuilder.append(" ").toString();
         }
      } else {
         for (int l = j = this.spr_u203C_ - 1; l >= 0; l = j) {
            s = new StringBuilder().insert(0, s).append(astring[this.spr_u2026_[j] >>> 28 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(astring[this.spr_u2026_[j] >>> 24 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(astring[this.spr_u2026_[j] >>> 20 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(astring[this.spr_u2026_[j] >>> 16 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(astring[this.spr_u2026_[j] >>> 12 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(astring[this.spr_u2026_[j] >>> 8 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(astring[this.spr_u2026_[j] >>> 4 & 15]).toString();
            s = new StringBuilder().insert(0, s).append(astring[this.spr_u2026_[j] & 15]).toString();
            StringBuilder stringbuilder1 = new StringBuilder().insert(0, s);
            j--;
            s = stringbuilder1.append(" ").toString();
         }
      }

      return s;
   }

   public boolean spr_u250C__u2046_/* $VF was: spr┌⁆ */(sprhua sprhua) throws RuntimeException {
      boolean flag = false;
      if (this.spr_u2031_ != sprhua.spr_u2031_) {
         throw new RuntimeException();
      }

      int i;
      for (int k = i = 0; k < this.spr_u203C_; k = i) {
         int j = this.spr_u2026_[i] & sprhua.spr_u2026_[i];
         boolean flag1;
         boolean flag2 = (flag1 = flag ^ spr_u00B6_[j & 0xFF]) ^ spr_u00B6_[j >>> 8 & 0xFF] ^ spr_u00B6_[j >>> 16 & 0xFF];
         int l = j >>> 24 & 0xFF;
         i++;
         flag = flag2 ^ spr_u00B6_[l];
      }

      return flag;
   }

   public sprhua spr_u25A7__u2046_/* $VF was: spr▧⁆ */() {
      sprhua sprhua = new sprhua(this.spr_u2031_ - 1);
      int j = 0;
      System.arraycopy(this.spr_u2026_, 0, sprhua.spr_u2026_, 0, sprhua.spr_u203C_);

      for (int i = 0; j <= sprhua.spr_u203C_ - 2; j = i) {
         sprhua.spr_u2026_[i] = sprhua.spr_u2026_[i] >>> 1;
         int k = i;
         int l = sprhua.spr_u2026_[i] | sprhua.spr_u2026_[i + 1] << 31;
         i++;
         sprhua.spr_u2026_[k] = l;
      }

      sprhua.spr_u2026_[sprhua.spr_u203C_ - 1] = sprhua.spr_u2026_[sprhua.spr_u203C_ - 1] >>> 1;
      if (sprhua.spr_u203C_ < this.spr_u203C_) {
         sprhua.spr_u2026_[sprhua.spr_u203C_ - 1] = sprhua.spr_u2026_[sprhua.spr_u203C_ - 1] | this.spr_u2026_[sprhua.spr_u203C_] << 31;
      }

      return sprhua;
   }

   public sprhua spr_u2444__u2046_/* $VF was: spr⑄⁆ */(sprhua sprhua) throws RuntimeException {
      sprhua sprhuax = new sprhua(this);
      sprhua sprhuaxx;
      if ((sprhuaxx = new sprhua(sprhua)).spr_u21AE_/* $VF was: spr↮ */()) {
         throw new RuntimeException();
      }

      sprhuax.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();
      sprhuaxx.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();
      if (sprhuax.spr_u2031_ < sprhuaxx.spr_u2031_) {
         return sprhuax;
      }

      int i;
      for (int j = i = sprhuax.spr_u2031_ - sprhuaxx.spr_u2031_; j >= 0; j = i = sprhuax.spr_u2031_ - sprhuaxx.spr_u2031_) {
         sprhua sprhuaxxx = sprhuaxx.spr_u252A__u2021_/* $VF was: spr┪‡ */(i);
         sprhuax.spr_u2020__u2046_/* $VF was: spr†⁆ */(sprhuaxxx);
         sprhuax.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();
      }

      return sprhuax;
   }

   public void spr_u2585__u2020_/* $VF was: spr▅† */() {
      if (!this.spr_u21AE_/* $VF was: spr↮ */()) {
         if (this.spr_u2026_.length >= this.spr_u203C_ << 1) {
            int j;
            for (int l = j = this.spr_u203C_ - 1; l >= 0; l = j) {
               this.spr_u2026_[(j << 1) + 1] = spr_u201C_[(this.spr_u2026_[j] & 0xFF0000) >>> 16] | spr_u201C_[(this.spr_u2026_[j] & 0xFF000000) >>> 24] << 16;
               int i1 = j << 1;
               int j1 = spr_u201C_[this.spr_u2026_[j] & 0xFF] | spr_u201C_[(this.spr_u2026_[j] & 0xFF00) >>> 8] << 16;
               j--;
               this.spr_u2026_[i1] = j1;
            }

            this.spr_u203C_ <<= 1;
            this.spr_u2031_ = (this.spr_u2031_ << 1) - 1;
         } else {
            int[] aint1 = new int[this.spr_u203C_ << 1];
            int l1 = 1;
            int[] aint = aint1;

            int i;
            for (int k = i = 0; k < this.spr_u203C_; k = i) {
               aint[i << 1] = spr_u201C_[this.spr_u2026_[i] & 0xFF] | spr_u201C_[(this.spr_u2026_[i] & 0xFF00) >>> 8] << 16;
               int k1 = (i << 1) + 1;
               l1 = spr_u201C_[(this.spr_u2026_[i] & 0xFF0000) >>> 16] | spr_u201C_[(this.spr_u2026_[i] & 0xFF000000) >>> 24] << 16;
               i++;
               aint[k1] = l1;
            }

            this.spr_u2026_ = null;
            this.spr_u2026_ = aint;
            this.spr_u203C_ <<= 1;
            this.spr_u2031_ = (this.spr_u2031_ << 1) - 1;
         }
      }
   }

   public boolean spr_u232D__u2042_/* $VF was: spr⌭⁂ */() {
      if (this.spr_u21AE_/* $VF was: spr↮ */()) {
         return false;
      }

      sprhua sprhuaxxx;
      sprhua sprhuax = sprhuaxxx = new sprhua(this);
      sprhuax.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();
      int i = sprhuax.spr_u2031_ - 1;
      sprhua sprhuaxx = new sprhua(sprhuaxxx.spr_u2031_, "X");

      int j;
      for (int k = j = 1; k <= i >> 1; k = ++j) {
         sprhuaxx.spr_u2585__u2020_/* $VF was: spr▅† */();
         sprhuaxx = sprhuaxx.spr_u2444__u2046_/* $VF was: spr⑄⁆ */(sprhuaxxx);
         sprhua sprhuacheck;
         if ((sprhuacheck = sprhuaxx.spr_u2502__u2046_/* $VF was: spr│⁆ */(new sprhua(32, "X"))).spr_u21AE_/* $VF was: spr↮ */()) {
            return false;
         }

         if (!sprhuaxxx.spr_u215B__u2046_/* $VF was: spr⅛⁆ */(sprhuacheck).spr_u224C_/* $VF was: spr≌ */()) {
            return false;
         }
      }

      return true;
   }

   public void spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */() {
      sprhua sprhua = this;

      int i;
      for (i = this.spr_u203C_ - 1; sprhua.spr_u2026_[i] == 0 && i > 0; i--) {
         sprhua = this;
      }

      int k = this.spr_u2026_[i];
      int j = 0;

      for (int l = k; l != 0; l = k) {
         j++;
         k >>>= 1;
      }

      this.spr_u2031_ = (i << 5) + j;
      this.spr_u203C_ = i + 1;
   }

   public boolean spr_u21AE_/* $VF was: spr↮ */() {
      if (this.spr_u2031_ == 0) {
         return true;
      }

      int i;
      for (int j = i = 0; j < this.spr_u203C_; j = ++i) {
         if (this.spr_u2026_[i] != 0) {
            return false;
         }
      }

      return true;
   }

   public int spr_u2046__u2046_/* $VF was: spr⁆⁆ */(int i) {
      if (i >= 0 && i <= this.spr_u2031_ - 1) {
         return (this.spr_u2026_[i >>> 5] & spr_u201D_[i & 31]) != 0 ? 1 : 0;
      } else {
         return 0;
      }
   }

   public sprhua(sprhua sprhua) {
      this.spr_u2031_ = sprhua.spr_u2031_;
      this.spr_u203C_ = sprhua.spr_u203C_;
      this.spr_u2026_ = sprhva.spr_u2247__u2021_/* $VF was: spr≇‡ */(sprhua.spr_u2026_);
   }

   public BigInteger spr_u222E_/* $VF was: spr∮ */() {
      if (this.spr_u2031_ != 0 && !this.spr_u21AE_/* $VF was: spr↮ */()) {
         return new BigInteger(1, this.spr_u21C7_/* $VF was: spr⇇ */());
      }

      byte[] abyte = new byte[0];
      boolean flag = true;
      return new BigInteger(0, abyte);
   }

   public void spr_u21A1__u2046_/* $VF was: spr↡⁆ */(int i) {
      if (this.spr_u2031_ < i) {
         int j = ((this.spr_u2031_ = i) - 1 >>> 5) + 1;
         if (this.spr_u203C_ < j) {
            if (this.spr_u2026_.length < j) {
               int[] aint1 = new int[j];
               boolean flag = true;
               int[] aint = aint1;
               System.arraycopy(this.spr_u2026_, 0, aint, 0, this.spr_u203C_);
               this.spr_u203C_ = j;
               this.spr_u2026_ = null;
               this.spr_u2026_ = aint1;
            } else {
               int k;
               for (int l = k = this.spr_u203C_; l < j; l = k) {
                  this.spr_u2026_[k++] = 0;
               }

               this.spr_u203C_ = j;
            }
         }
      }
   }

   public sprhua spr_u2556__u2021_/* $VF was: spr╖‡ */() {
      sprhua sprhua = new sprhua(this);
      sprhua.spr_u2542__u2020_/* $VF was: spr╂† */();
      return sprhua;
   }

   public void spr_u25A5__u2021_/* $VF was: spr▥‡ */() {
      int i;
      for (int j = i = 1; j < this.spr_u203C_; j = i) {
         this.spr_u2026_[i++] = 0;
      }

      this.spr_u2026_[0] = 1;
   }

   public void spr_u2541__u2046_/* $VF was: spr╁⁆ */(int i, int j) {
      int l = i >>> 5;
      int j1 = 32 - (i & 31);
      int i1 = i - j >>> 5;
      int k1 = 32 - (i - j & 31);
      int i2 = (i << 1) - 2 >>> 5;
      int j2 = l;

      int k;
      for (int l2 = k = i2; l2 > j2; l2 = k) {
         long l1 = this.spr_u2026_[k] & 4294967295L;
         this.spr_u2026_[k - l - 1] = this.spr_u2026_[k - l - 1] ^ (int)(l1 << j1);
         this.spr_u2026_[k - l] = (int)(this.spr_u2026_[k - l] ^ l1 >>> 32 - j1);
         this.spr_u2026_[k - i1 - 1] = this.spr_u2026_[k - i1 - 1] ^ (int)(l1 << k1);
         this.spr_u2026_[k - i1] = (int)(this.spr_u2026_[k - i1] ^ l1 >>> 32 - k1);
         this.spr_u2026_[k--] = 0;
      }

      long k2 = this.spr_u2026_[j2] & 4294967295L & 4294967295L << (i & 31);
      this.spr_u2026_[0] = (int)(this.spr_u2026_[0] ^ k2 >>> 32 - j1);
      if (j2 - i1 - 1 >= 0) {
         this.spr_u2026_[j2 - i1 - 1] = this.spr_u2026_[j2 - i1 - 1] ^ (int)(k2 << k1);
      }

      this.spr_u2026_[j2 - i1] = (int)(this.spr_u2026_[j2 - i1] ^ k2 >>> 32 - k1);
      this.spr_u2026_[j2] = this.spr_u2026_[j2] & spr_u2018_[i & 31];
      this.spr_u203C_ = (i - 1 >>> 5) + 1;
      this.spr_u2031_ = i;
   }

   public int spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u2031_;
   }

   public void spr_u2013__u2042_/* $VF was: spr–⁂ */(int i, int[] aint) {
      int k = i >>> 5;
      int k1 = 32 - (i & 31);
      int l = i - aint[0] >>> 5;
      int l1 = 32 - (i - aint[0] & 31);
      int i1 = i - aint[1] >>> 5;
      int i2 = 32 - (i - aint[1] & 31);
      int j1 = i - aint[2] >>> 5;
      int j2 = 32 - (i - aint[2] & 31);
      int l2 = (i << 1) - 2 >>> 5;
      int i3 = k;

      int j;
      for (int k3 = j = l2; k3 > i3; k3 = j) {
         long k2 = this.spr_u2026_[j] & 4294967295L;
         this.spr_u2026_[j - k - 1] = this.spr_u2026_[j - k - 1] ^ (int)(k2 << k1);
         this.spr_u2026_[j - k] = (int)(this.spr_u2026_[j - k] ^ k2 >>> 32 - k1);
         this.spr_u2026_[j - l - 1] = this.spr_u2026_[j - l - 1] ^ (int)(k2 << l1);
         this.spr_u2026_[j - l] = (int)(this.spr_u2026_[j - l] ^ k2 >>> 32 - l1);
         this.spr_u2026_[j - i1 - 1] = this.spr_u2026_[j - i1 - 1] ^ (int)(k2 << i2);
         this.spr_u2026_[j - i1] = (int)(this.spr_u2026_[j - i1] ^ k2 >>> 32 - i2);
         this.spr_u2026_[j - j1 - 1] = this.spr_u2026_[j - j1 - 1] ^ (int)(k2 << j2);
         this.spr_u2026_[j - j1] = (int)(this.spr_u2026_[j - j1] ^ k2 >>> 32 - j2);
         this.spr_u2026_[j--] = 0;
      }

      long j3 = this.spr_u2026_[i3] & 4294967295L & 4294967295L << (i & 31);
      this.spr_u2026_[0] = (int)(this.spr_u2026_[0] ^ j3 >>> 32 - k1);
      if (i3 - l - 1 >= 0) {
         this.spr_u2026_[i3 - l - 1] = this.spr_u2026_[i3 - l - 1] ^ (int)(j3 << l1);
      }

      this.spr_u2026_[i3 - l] = (int)(this.spr_u2026_[i3 - l] ^ j3 >>> 32 - l1);
      if (i3 - i1 - 1 >= 0) {
         this.spr_u2026_[i3 - i1 - 1] = this.spr_u2026_[i3 - i1 - 1] ^ (int)(j3 << i2);
      }

      this.spr_u2026_[i3 - i1] = (int)(this.spr_u2026_[i3 - i1] ^ j3 >>> 32 - i2);
      if (i3 - j1 - 1 >= 0) {
         this.spr_u2026_[i3 - j1 - 1] = this.spr_u2026_[i3 - j1 - 1] ^ (int)(j3 << j2);
      }

      this.spr_u2026_[i3 - j1] = (int)(this.spr_u2026_[i3 - j1] ^ j3 >>> 32 - j2);
      this.spr_u2026_[i3] = this.spr_u2026_[i3] & spr_u2018_[i & 31];
      this.spr_u203C_ = (i - 1 >>> 5) + 1;
      this.spr_u2031_ = i;
   }

   public sprhua spr_u244A__u2046_/* $VF was: spr⑊⁆ */(sprhua sprhua) {
      sprhua sprhuax = new sprhua(Math.max(this.spr_u2031_, sprhua.spr_u2031_) << 1);
      sprhua[] asprhua1 = new sprhua[32];
      boolean flag = true;
      sprhua[] asprhua = asprhua1;
      int l = 1;
      boolean flag1 = false;
      asprhua[0] = new sprhua(this);

      for (int i = 1; l <= 31; l = i) {
         int l1 = i;
         sprhua sprhuaxx = asprhua[i - 1].spr_u258A__u2046_/* $VF was: spr▊⁆ */();
         i++;
         asprhua[l1] = sprhuaxx;
      }

      int k;
      for (int i1 = k = 0; i1 < sprhua.spr_u203C_; i1 = ++k) {
         int j;
         for (int j1 = j = 0; j1 <= 31; j1 = ++j) {
            if ((sprhua.spr_u2026_[k] & spr_u201D_[j]) != 0) {
               sprhuax.spr_u25A8__u2046_/* $VF was: spr▨⁆ */(asprhua[j]);
            }
         }

         for (int k1 = j = 0; k1 <= 31; k1 = j) {
            asprhua[j++].spr_u2046__u2042_/* $VF was: spr⁆⁂ */();
         }
      }

      return sprhuax;
   }

   public sprhua spr_u06E9__u2046_/* $VF was: spr۩⁆ */(sprhua sprhua) {
      int j = Math.min(this.spr_u203C_, sprhua.spr_u203C_);
      sprhua sprhuax;
      if (this.spr_u2031_ >= sprhua.spr_u2031_) {
         sprhuax = new sprhua(this);

         int i;
         for (int k1 = i = 0; k1 < j; k1 = i) {
            int l1 = i;
            int i2 = sprhuax.spr_u2026_[i] ^ sprhua.spr_u2026_[i];
            i++;
            sprhuax.spr_u2026_[l1] = i2;
         }
      } else {
         sprhuax = new sprhua(sprhua);

         int k;
         for (int l = k = 0; l < j; l = k) {
            int i1 = k;
            int j1 = sprhuax.spr_u2026_[k] ^ this.spr_u2026_[k];
            k++;
            sprhuax.spr_u2026_[i1] = j1;
         }
      }

      sprhuax.spr_u233B__u2046_/* $VF was: spr⌻⁆ */();
      return sprhuax;
   }

   public void spr_u25A8__u2046_/* $VF was: spr▨⁆ */(sprhua sprhua) {
      int i;
      for (int j = i = 0; j < Math.min(this.spr_u203C_, sprhua.spr_u203C_); j = i) {
         int k = i;
         int l = this.spr_u2026_[i] ^ sprhua.spr_u2026_[i];
         i++;
         this.spr_u2026_[k] = l;
      }

      this.spr_u233B__u2046_/* $VF was: spr⌻⁆ */();
   }

   public void spr_u2020__u2046_/* $VF was: spr†⁆ */(sprhua sprhua) {
      this.spr_u21A1__u2046_/* $VF was: spr↡⁆ */(sprhua.spr_u2031_);
      this.spr_u25A8__u2046_/* $VF was: spr▨⁆ */(sprhua);
   }

   @Override
   public boolean equals(Object object) {
      if (object != null && object instanceof sprhua) {
         sprhua sprhua = (sprhua)object;
         if (this.spr_u2031_ != sprhua.spr_u2031_) {
            return false;
         }

         int i;
         for (int j = i = 0; j < this.spr_u203C_; j = ++i) {
            if (this.spr_u2026_[i] != sprhua.spr_u2026_[i]) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public void spr_u2046__u2042_/* $VF was: spr⁆⁂ */() {
      this.spr_u203C_++;
      this.spr_u2031_ += 32;
      if (this.spr_u203C_ > this.spr_u2026_.length) {
         int[] aint1 = new int[this.spr_u203C_];
         boolean flag = true;
         int[] aint = aint1;
         System.arraycopy(this.spr_u2026_, 0, aint, 1, this.spr_u203C_ - 1);
         this.spr_u2026_ = null;
         this.spr_u2026_ = aint;
      } else {
         int i;
         for (int j = i = this.spr_u203C_ - 1; j >= 1; j = i) {
            int k = i;
            int l = this.spr_u2026_[i - 1];
            i--;
            this.spr_u2026_[k] = l;
         }

         this.spr_u2026_[0] = 0;
      }
   }

   public void spr_u3180__u2020_/* $VF was: sprㆀ† */() {
      int i;
      for (int j = i = 0; j < this.spr_u203C_; j = i) {
         int[] aint = this.spr_u2026_;
         int k = i;
         int l = spr_u2020_.nextInt();
         i++;
         aint[k] = l;
      }

      this.spr_u233B__u2046_/* $VF was: spr⌻⁆ */();
   }

   public byte[] spr_u21C7_/* $VF was: spr⇇ */() {
      int i;
      int j = (i = (this.spr_u2031_ - 1 >> 3) + 1) & 3;
      byte[] abyte1 = new byte[i];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int l;
      for (int j1 = l = 0; j1 < i >> 2; j1 = l) {
         int k;
         int i2 = k = i - (l << 2) - 1;
         abyte[k] = (byte)(this.spr_u2026_[l] & 0xFF);
         abyte[k - 1] = (byte)((this.spr_u2026_[l] & 0xFF00) >>> 8);
         abyte[k - 2] = (byte)((this.spr_u2026_[l] & 0xFF0000) >>> 16);
         i2 -= 3;
         b0 = (byte)((this.spr_u2026_[l] & 0xFF000000) >>> 24);
         l++;
         abyte[i2] = b0;
      }

      for (int k1 = l = 0; k1 < j; k1 = l) {
         int i1 = j - l - 1 << 3;
         int l1 = l;
         b0 = (byte)((this.spr_u2026_[this.spr_u203C_ - 1] & 255 << i1) >>> i1);
         l++;
         abyte[l1] = b0;
      }

      return abyte;
   }

   public int[] spr_u25A4__u2046_/* $VF was: spr▤⁆ */() {
      int[] aint1 = new int[this.spr_u203C_];
      boolean flag = true;
      int[] aint = aint1;
      System.arraycopy(this.spr_u2026_, 0, aint, 0, this.spr_u203C_);
      return aint;
   }

   public void spr_u233A__u2046_/* $VF was: spr⌺⁆ */(int i) throws RuntimeException {
      if (i < 0 || i > this.spr_u2031_ - 1) {
         throw new RuntimeException();
      }

      if (i <= this.spr_u2031_ - 1) {
         this.spr_u2026_[i >>> 5] = this.spr_u2026_[i >>> 5] | spr_u201D_[i & 31];
      }
   }

   public sprhua(int i, int[] aint) {
      int j = i;
      if (i < 1) {
         j = 1;
      }

      this.spr_u203C_ = (j - 1 >> 5) + 1;
      int[] aint1 = new int[this.spr_u203C_];
      boolean flag = true;
      this.spr_u2026_ = aint1;
      this.spr_u2031_ = j;
      int k = Math.min(this.spr_u203C_, aint.length);
      System.arraycopy(aint, 0, this.spr_u2026_, 0, k);
      this.spr_u233B__u2046_/* $VF was: spr⌻⁆ */();
   }

   public void spr_u2551__u2020_/* $VF was: spr║† */() {
      if (!this.spr_u21AE_/* $VF was: spr↮ */()) {
         int[] aint1 = new int[this.spr_u203C_ << 1];
         boolean flag = true;
         int[] aint = aint1;

         int i;
         for (int i1 = i = this.spr_u203C_ - 1; i1 >= 0; i1 = --i) {
            int j = this.spr_u2026_[i];
            byte b0 = 1;

            int k;
            for (int l = k = 0; l < 16; l = k) {
               if ((j & 1) != 0) {
                  aint[i << 1] = aint[i << 1] | b0;
               }

               if ((j & 65536) != 0) {
                  aint[(i << 1) + 1] = aint[(i << 1) + 1] | b0;
               }

               b0 <<= 2;
               k++;
               j >>>= 1;
            }
         }

         this.spr_u2026_ = null;
         this.spr_u2026_ = aint;
         this.spr_u203C_ = aint.length;
         this.spr_u2031_ = (this.spr_u2031_ << 1) - 1;
      }
   }

   static {
      boolean[] aint = new boolean[256];
      boolean flag = true;
      aint[0] = false;
      aint[1] = true;
      aint[2] = true;
      aint[3] = false;
      aint[4] = true;
      aint[5] = false;
      aint[6] = false;
      aint[7] = true;
      aint[8] = true;
      aint[9] = false;
      aint[10] = false;
      aint[11] = true;
      aint[12] = false;
      aint[13] = true;
      aint[14] = true;
      aint[15] = false;
      aint[16] = true;
      aint[17] = false;
      aint[18] = false;
      aint[19] = true;
      aint[20] = false;
      aint[21] = true;
      aint[22] = true;
      aint[23] = false;
      aint[24] = false;
      aint[25] = true;
      aint[26] = true;
      aint[27] = false;
      aint[28] = true;
      aint[29] = false;
      aint[30] = false;
      aint[31] = true;
      aint[32] = true;
      aint[33] = false;
      aint[34] = false;
      aint[35] = true;
      aint[36] = false;
      aint[37] = true;
      aint[38] = true;
      aint[39] = false;
      aint[40] = false;
      aint[41] = true;
      aint[42] = true;
      aint[43] = false;
      aint[44] = true;
      aint[45] = false;
      aint[46] = false;
      aint[47] = true;
      aint[48] = false;
      aint[49] = true;
      aint[50] = true;
      aint[51] = false;
      aint[52] = true;
      aint[53] = false;
      aint[54] = false;
      aint[55] = true;
      aint[56] = true;
      aint[57] = false;
      aint[58] = false;
      aint[59] = true;
      aint[60] = false;
      aint[61] = true;
      aint[62] = true;
      aint[63] = false;
      aint[64] = true;
      aint[65] = false;
      aint[66] = false;
      aint[67] = true;
      aint[68] = false;
      aint[69] = true;
      aint[70] = true;
      aint[71] = false;
      aint[72] = false;
      aint[73] = true;
      aint[74] = true;
      aint[75] = false;
      aint[76] = true;
      aint[77] = false;
      aint[78] = false;
      aint[79] = true;
      aint[80] = false;
      aint[81] = true;
      aint[82] = true;
      aint[83] = false;
      aint[84] = true;
      aint[85] = false;
      aint[86] = false;
      aint[87] = true;
      aint[88] = true;
      aint[89] = false;
      aint[90] = false;
      aint[91] = true;
      aint[92] = false;
      aint[93] = true;
      aint[94] = true;
      aint[95] = false;
      aint[96] = false;
      aint[97] = true;
      aint[98] = true;
      aint[99] = false;
      aint[100] = true;
      aint[101] = false;
      aint[102] = false;
      aint[103] = true;
      aint[104] = true;
      aint[105] = false;
      aint[106] = false;
      aint[107] = true;
      aint[108] = false;
      aint[109] = true;
      aint[110] = true;
      aint[111] = false;
      aint[112] = true;
      aint[113] = false;
      aint[114] = false;
      aint[115] = true;
      aint[116] = false;
      aint[117] = true;
      aint[118] = true;
      aint[119] = false;
      aint[120] = false;
      aint[121] = true;
      aint[122] = true;
      aint[123] = false;
      aint[124] = true;
      aint[125] = false;
      aint[126] = false;
      aint[127] = true;
      aint[128] = true;
      aint[129] = false;
      aint[130] = false;
      aint[131] = true;
      aint[132] = false;
      aint[133] = true;
      aint[134] = true;
      aint[135] = false;
      aint[136] = false;
      aint[137] = true;
      aint[138] = true;
      aint[139] = false;
      aint[140] = true;
      aint[141] = false;
      aint[142] = false;
      aint[143] = true;
      aint[144] = false;
      aint[145] = true;
      aint[146] = true;
      aint[147] = false;
      aint[148] = true;
      aint[149] = false;
      aint[150] = false;
      aint[151] = true;
      aint[152] = true;
      aint[153] = false;
      aint[154] = false;
      aint[155] = true;
      aint[156] = false;
      aint[157] = true;
      aint[158] = true;
      aint[159] = false;
      aint[160] = false;
      aint[161] = true;
      aint[162] = true;
      aint[163] = false;
      aint[164] = true;
      aint[165] = false;
      aint[166] = false;
      aint[167] = true;
      aint[168] = true;
      aint[169] = false;
      aint[170] = false;
      aint[171] = true;
      aint[172] = false;
      aint[173] = true;
      aint[174] = true;
      aint[175] = false;
      aint[176] = true;
      aint[177] = false;
      aint[178] = false;
      aint[179] = true;
      aint[180] = false;
      aint[181] = true;
      aint[182] = true;
      aint[183] = false;
      aint[184] = false;
      aint[185] = true;
      aint[186] = true;
      aint[187] = false;
      aint[188] = true;
      aint[189] = false;
      aint[190] = false;
      aint[191] = true;
      aint[192] = false;
      aint[193] = true;
      aint[194] = true;
      aint[195] = false;
      aint[196] = true;
      aint[197] = false;
      aint[198] = false;
      aint[199] = true;
      aint[200] = true;
      aint[201] = false;
      aint[202] = false;
      aint[203] = true;
      aint[204] = false;
      aint[205] = true;
      aint[206] = true;
      aint[207] = false;
      aint[208] = true;
      aint[209] = false;
      aint[210] = false;
      aint[211] = true;
      aint[212] = false;
      aint[213] = true;
      aint[214] = true;
      aint[215] = false;
      aint[216] = false;
      aint[217] = true;
      aint[218] = true;
      aint[219] = false;
      aint[220] = true;
      aint[221] = false;
      aint[222] = false;
      aint[223] = true;
      aint[224] = true;
      aint[225] = false;
      aint[226] = false;
      aint[227] = true;
      aint[228] = false;
      aint[229] = true;
      aint[230] = true;
      aint[231] = false;
      aint[232] = false;
      aint[233] = true;
      aint[234] = true;
      aint[235] = false;
      aint[236] = true;
      aint[237] = false;
      aint[238] = false;
      aint[239] = true;
      aint[240] = false;
      aint[241] = true;
      aint[242] = true;
      aint[243] = false;
      aint[244] = true;
      aint[245] = false;
      aint[246] = false;
      aint[247] = true;
      aint[248] = true;
      aint[249] = false;
      aint[250] = false;
      aint[251] = true;
      aint[252] = false;
      aint[253] = true;
      aint[254] = true;
      aint[255] = false;
      spr_u00B6_ = (boolean[])aint;
      short[] ashort = new short[256];
      flag = true;
      ashort[0] = 0;
      ashort[1] = 1;
      ashort[2] = 4;
      ashort[3] = 5;
      ashort[4] = 16;
      ashort[5] = 17;
      ashort[6] = 20;
      ashort[7] = 21;
      ashort[8] = 64;
      ashort[9] = 65;
      ashort[10] = 68;
      ashort[11] = 69;
      ashort[12] = 80;
      ashort[13] = 81;
      ashort[14] = 84;
      ashort[15] = 85;
      ashort[16] = 256;
      ashort[17] = 257;
      ashort[18] = 260;
      ashort[19] = 261;
      ashort[20] = 272;
      ashort[21] = 273;
      ashort[22] = 276;
      ashort[23] = 277;
      ashort[24] = 320;
      ashort[25] = 321;
      ashort[26] = 324;
      ashort[27] = 325;
      ashort[28] = 336;
      ashort[29] = 337;
      ashort[30] = 340;
      ashort[31] = 341;
      ashort[32] = 1024;
      ashort[33] = 1025;
      ashort[34] = 1028;
      ashort[35] = 1029;
      ashort[36] = 1040;
      ashort[37] = 1041;
      ashort[38] = 1044;
      ashort[39] = 1045;
      ashort[40] = 1088;
      ashort[41] = 1089;
      ashort[42] = 1092;
      ashort[43] = 1093;
      ashort[44] = 1104;
      ashort[45] = 1105;
      ashort[46] = 1108;
      ashort[47] = 1109;
      ashort[48] = 1280;
      ashort[49] = 1281;
      ashort[50] = 1284;
      ashort[51] = 1285;
      ashort[52] = 1296;
      ashort[53] = 1297;
      ashort[54] = 1300;
      ashort[55] = 1301;
      ashort[56] = 1344;
      ashort[57] = 1345;
      ashort[58] = 1348;
      ashort[59] = 1349;
      ashort[60] = 1360;
      ashort[61] = 1361;
      ashort[62] = 1364;
      ashort[63] = 1365;
      ashort[64] = 4096;
      ashort[65] = 4097;
      ashort[66] = 4100;
      ashort[67] = 4101;
      ashort[68] = 4112;
      ashort[69] = 4113;
      ashort[70] = 4116;
      ashort[71] = 4117;
      ashort[72] = 4160;
      ashort[73] = 4161;
      ashort[74] = 4164;
      ashort[75] = 4165;
      ashort[76] = 4176;
      ashort[77] = 4177;
      ashort[78] = 4180;
      ashort[79] = 4181;
      ashort[80] = 4352;
      ashort[81] = 4353;
      ashort[82] = 4356;
      ashort[83] = 4357;
      ashort[84] = 4368;
      ashort[85] = 4369;
      ashort[86] = 4372;
      ashort[87] = 4373;
      ashort[88] = 4416;
      ashort[89] = 4417;
      ashort[90] = 4420;
      ashort[91] = 4421;
      ashort[92] = 4432;
      ashort[93] = 4433;
      ashort[94] = 4436;
      ashort[95] = 4437;
      ashort[96] = 5120;
      ashort[97] = 5121;
      ashort[98] = 5124;
      ashort[99] = 5125;
      ashort[100] = 5136;
      ashort[101] = 5137;
      ashort[102] = 5140;
      ashort[103] = 5141;
      ashort[104] = 5184;
      ashort[105] = 5185;
      ashort[106] = 5188;
      ashort[107] = 5189;
      ashort[108] = 5200;
      ashort[109] = 5201;
      ashort[110] = 5204;
      ashort[111] = 5205;
      ashort[112] = 5376;
      ashort[113] = 5377;
      ashort[114] = 5380;
      ashort[115] = 5381;
      ashort[116] = 5392;
      ashort[117] = 5393;
      ashort[118] = 5396;
      ashort[119] = 5397;
      ashort[120] = 5440;
      ashort[121] = 5441;
      ashort[122] = 5444;
      ashort[123] = 5445;
      ashort[124] = 5456;
      ashort[125] = 5457;
      ashort[126] = 5460;
      ashort[127] = 5461;
      ashort[128] = 16384;
      ashort[129] = 16385;
      ashort[130] = 16388;
      ashort[131] = 16389;
      ashort[132] = 16400;
      ashort[133] = 16401;
      ashort[134] = 16404;
      ashort[135] = 16405;
      ashort[136] = 16448;
      ashort[137] = 16449;
      ashort[138] = 16452;
      ashort[139] = 16453;
      ashort[140] = 16464;
      ashort[141] = 16465;
      ashort[142] = 16468;
      ashort[143] = 16469;
      ashort[144] = 16640;
      ashort[145] = 16641;
      ashort[146] = 16644;
      ashort[147] = 16645;
      ashort[148] = 16656;
      ashort[149] = 16657;
      ashort[150] = 16660;
      ashort[151] = 16661;
      ashort[152] = 16704;
      ashort[153] = 16705;
      ashort[154] = 16708;
      ashort[155] = 16709;
      ashort[156] = 16720;
      ashort[157] = 16721;
      ashort[158] = 16724;
      ashort[159] = 16725;
      ashort[160] = 17408;
      ashort[161] = 17409;
      ashort[162] = 17412;
      ashort[163] = 17413;
      ashort[164] = 17424;
      ashort[165] = 17425;
      ashort[166] = 17428;
      ashort[167] = 17429;
      ashort[168] = 17472;
      ashort[169] = 17473;
      ashort[170] = 17476;
      ashort[171] = 17477;
      ashort[172] = 17488;
      ashort[173] = 17489;
      ashort[174] = 17492;
      ashort[175] = 17493;
      ashort[176] = 17664;
      ashort[177] = 17665;
      ashort[178] = 17668;
      ashort[179] = 17669;
      ashort[180] = 17680;
      ashort[181] = 17681;
      ashort[182] = 17684;
      ashort[183] = 17685;
      ashort[184] = 17728;
      ashort[185] = 17729;
      ashort[186] = 17732;
      ashort[187] = 17733;
      ashort[188] = 17744;
      ashort[189] = 17745;
      ashort[190] = 17748;
      ashort[191] = 17749;
      ashort[192] = 20480;
      ashort[193] = 20481;
      ashort[194] = 20484;
      ashort[195] = 20485;
      ashort[196] = 20496;
      ashort[197] = 20497;
      ashort[198] = 20500;
      ashort[199] = 20501;
      ashort[200] = 20544;
      ashort[201] = 20545;
      ashort[202] = 20548;
      ashort[203] = 20549;
      ashort[204] = 20560;
      ashort[205] = 20561;
      ashort[206] = 20564;
      ashort[207] = 20565;
      ashort[208] = 20736;
      ashort[209] = 20737;
      ashort[210] = 20740;
      ashort[211] = 20741;
      ashort[212] = 20752;
      ashort[213] = 20753;
      ashort[214] = 20756;
      ashort[215] = 20757;
      ashort[216] = 20800;
      ashort[217] = 20801;
      ashort[218] = 20804;
      ashort[219] = 20805;
      ashort[220] = 20816;
      ashort[221] = 20817;
      ashort[222] = 20820;
      ashort[223] = 20821;
      ashort[224] = 21504;
      ashort[225] = 21505;
      ashort[226] = 21508;
      ashort[227] = 21509;
      ashort[228] = 21520;
      ashort[229] = 21521;
      ashort[230] = 21524;
      ashort[231] = 21525;
      ashort[232] = 21568;
      ashort[233] = 21569;
      ashort[234] = 21572;
      ashort[235] = 21573;
      ashort[236] = 21584;
      ashort[237] = 21585;
      ashort[238] = 21588;
      ashort[239] = 21589;
      ashort[240] = 21760;
      ashort[241] = 21761;
      ashort[242] = 21764;
      ashort[243] = 21765;
      ashort[244] = 21776;
      ashort[245] = 21777;
      ashort[246] = 21780;
      ashort[247] = 21781;
      ashort[248] = 21824;
      ashort[249] = 21825;
      ashort[250] = 21828;
      ashort[251] = 21829;
      ashort[252] = 21840;
      ashort[253] = 21841;
      ashort[254] = 21844;
      ashort[255] = 21845;
      spr_u201C_ = ashort;
      int[] aint2 = new int[33];
      flag = true;
      aint2[0] = 0;
      aint2[1] = 1;
      aint2[2] = 3;
      aint2[3] = 7;
      aint2[4] = 15;
      aint2[5] = 31;
      aint2[6] = 63;
      aint2[7] = 127;
      aint2[8] = 255;
      aint2[9] = 511;
      aint2[10] = 1023;
      aint2[11] = 2047;
      aint2[12] = 4095;
      aint2[13] = 8191;
      aint2[14] = 16383;
      aint2[15] = 32767;
      aint2[16] = 65535;
      aint2[17] = 131071;
      aint2[18] = 262143;
      aint2[19] = 524287;
      aint2[20] = 1048575;
      aint2[21] = 2097151;
      aint2[22] = 4194303;
      aint2[23] = 8388607;
      aint2[24] = 16777215;
      aint2[25] = 33554431;
      aint2[26] = 67108863;
      aint2[27] = 134217727;
      aint2[28] = 268435455;
      aint2[29] = 536870911;
      aint2[30] = 1073741823;
      aint2[31] = Integer.MAX_VALUE;
      aint2[32] = -1;
      spr_u2018_ = aint2;
      spr_u201D_ = new int[]{
      1,
      2,
      4,
      8,
      16,
      32,
      64,
      128,
      256,
      512,
      1024,
      2048,
      4096,
      8192,
      16384,
      32768,
      65536,
      131072,
      262144,
      524288,
      1048576,
      2097152,
      4194304,
      8388608,
      16777216,
      33554432,
      67108864,
      134217728,
      268435456,
      536870912,
      1073741824,
      Integer.MIN_VALUE,
      0
   };
   }

   public sprhua spr_u2502__u2046_/* $VF was: spr│⁆ */(sprhua sprhua) {
      return this.spr_u06E9__u2046_/* $VF was: spr۩⁆ */(sprhua);
   }

   public sprhua(int i, byte[] abyte) {
      int j = i;
      if (i < 1) {
         j = 1;
      }

      this.spr_u203C_ = (j - 1 >> 5) + 1;
      int[] aint = new int[this.spr_u203C_];
      boolean flag = true;
      this.spr_u2026_ = aint;
      this.spr_u2031_ = j;
      int i1 = Math.min((abyte.length - 1 >> 2) + 1, this.spr_u203C_);

      int k;
      for (int l1 = k = 0; l1 < i1 - 1; l1 = k) {
         int l = abyte.length - (k << 2) - 1;
         this.spr_u2026_[k] = abyte[l] & 255;
         this.spr_u2026_[k] = this.spr_u2026_[k] | abyte[l - 1] << 8 & 0xFF00;
         this.spr_u2026_[k] = this.spr_u2026_[k] | abyte[l - 2] << 16 & 0xFF0000;
         int i2 = k;
         int j2 = this.spr_u2026_[k] | abyte[l - 3] << 24 & 0xFF000000;
         k++;
         this.spr_u2026_[i2] = j2;
      }

      k = i1 - 1;
      int j1;
      int k1 = j1 = abyte.length - (k << 2) - 1;
      this.spr_u2026_[k] = abyte[j1] & 255;
      if (k1 > 0) {
         this.spr_u2026_[k] = this.spr_u2026_[k] | abyte[j1 - 1] << 8 & 0xFF00;
      }

      if (j1 > 1) {
         this.spr_u2026_[k] = this.spr_u2026_[k] | abyte[j1 - 2] << 16 & 0xFF0000;
      }

      if (j1 > 2) {
         this.spr_u2026_[k] = this.spr_u2026_[k] | abyte[j1 - 3] << 24 & 0xFF000000;
      }

      this.spr_u233B__u2046_/* $VF was: spr⌻⁆ */();
      this.spr_u322B__u20E1__u2046_/* $VF was: spr㈫⃡⁆ */();
   }

   public void spr_u2525__u2046_/* $VF was: spr┥⁆ */() {
      int j = 0;
      this.spr_u2031_--;
      this.spr_u203C_ = (this.spr_u2031_ - 1 >>> 5) + 1;

      for (int i = 0; j <= this.spr_u203C_ - 2; j = i) {
         this.spr_u2026_[i] = this.spr_u2026_[i] >>> 1;
         int k = i;
         int l = this.spr_u2026_[i] | this.spr_u2026_[i + 1] << 31;
         i++;
         this.spr_u2026_[k] = l;
      }

      this.spr_u2026_[this.spr_u203C_ - 1] = this.spr_u2026_[this.spr_u203C_ - 1] >>> 1;
      if ((this.spr_u2031_ & 31) == 0) {
         this.spr_u2026_[this.spr_u203C_ - 1] = this.spr_u2026_[this.spr_u203C_ - 1] | this.spr_u2026_[this.spr_u203C_] << 31;
      }
   }

   public sprhua spr_u215B__u2046_/* $VF was: spr⅛⁆ */(sprhua sprhua) throws RuntimeException {
      if (this.spr_u21AE_/* $VF was: spr↮ */() && sprhua.spr_u21AE_/* $VF was: spr↮ */()) {
         throw new ArithmeticException(sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */("f?P8\u0004?T5V1J4WpK6\u00047G4\u00045U%E<\u0004*A\"K~"));
      }

      if (this.spr_u21AE_/* $VF was: spr↮ */()) {
         return new sprhua(sprhua);
      }

      if (sprhua.spr_u21AE_/* $VF was: spr↮ */()) {
         return new sprhua(this);
      }

      sprhua sprhuax = new sprhua(this);
      sprhua sprhuaxx;
      sprhua sprhuaxxx = sprhuaxx = new sprhua(sprhua);

      while (!sprhuaxxx.spr_u21AE_/* $VF was: spr↮ */()) {
         sprhua sprhuaxxxx = sprhuax.spr_u2444__u2046_/* $VF was: spr⑄⁆ */(sprhuaxx);
         sprhuax = sprhuaxx;
         sprhuaxxx = sprhuaxx = sprhuaxxxx;
      }

      return sprhuax;
   }

   public boolean spr_u2444__u2020_/* $VF was: spr⑄† */(int i) {
      return i >= 0 && i <= this.spr_u2031_ - 1 ? (this.spr_u2026_[i >>> 5] & spr_u201D_[i & 31]) != 0 : false;
   }

   public sprhua spr_u258A__u2046_/* $VF was: spr▊⁆ */() {
      sprhua sprhua;
      int i;
      for (int j = i = (sprhua = new sprhua(this.spr_u2031_ + 1, this.spr_u2026_)).spr_u203C_ - 1; j >= 1; j = i) {
         sprhua.spr_u2026_[i] = sprhua.spr_u2026_[i] << 1;
         int k = i;
         int l = sprhua.spr_u2026_[i] | sprhua.spr_u2026_[i - 1] >>> 31;
         i--;
         sprhua.spr_u2026_[k] = l;
      }

      sprhua.spr_u2026_[0] = sprhua.spr_u2026_[0] << 1;
      return sprhua;
   }

   public sprhua(int i, SecureRandom securerandom) {
      int j = i;
      if (i < 1) {
         j = 1;
      }

      this.spr_u203C_ = (j - 1 >> 5) + 1;
      int[] aint = new int[this.spr_u203C_];
      boolean flag = true;
      this.spr_u2026_ = aint;
      this.spr_u2031_ = j;
      this.spr_u253F__u2020_/* $VF was: spr┿† */(securerandom);
   }


   private void spr_u2021__u2046_(int arg0) {
      if (this.spr_u203C_ <= this.spr_u2026_.length) {
         int var2;
         for (int var10000 = var2 = this.spr_u203C_ - 1; var10000 >= arg0; var10000 = var2) {
            int var10001 = var2;
            int var10002 = this.spr_u2026_[var2 - arg0];
            var2--;
            this.spr_u2026_[var10001] = var10002;
         }

         for (int var5 = var2 = 0; var5 < arg0; var5 = var2) {
            this.spr_u2026_[var2++] = 0;
         }
      } else {
         int[] var10003 = new int[this.spr_u203C_];
         boolean var10005 = true;
         int[] var4 = var10003;
         System.arraycopy(this.spr_u2026_, 0, var4, arg0, this.spr_u203C_ - arg0);
         this.spr_u2026_ = null;
         this.spr_u2026_ = var4;
      }
   }

   private static int[] spr_u222D__u2046_(int[] arg0, int[] arg1) {
      int[] var10000 = new int[16];
      boolean var10002 = true;
      int[] var2 = var10000;
      var10000 = new int[4];
      var10002 = true;
      int[] var3 = var10000;
      System.arraycopy(arg0, 0, var3, 0, Math.min(4, arg0.length));
      var10000 = new int[4];
      var10002 = true;
      int[] var4 = var10000;
      if (arg0.length > 4) {
         System.arraycopy(arg0, 4, var4, 0, Math.min(4, arg0.length - 4));
      }

      var10000 = new int[4];
      var10002 = true;
      int[] var5 = var10000;
      System.arraycopy(arg1, 0, var5, 0, Math.min(4, arg1.length));
      var10000 = new int[4];
      var10002 = true;
      int[] var6 = var10000;
      if (arg1.length > 4) {
         System.arraycopy(arg1, 4, var6, 0, Math.min(4, arg1.length - 4));
      }

      label49: {
         if (var4[3] == 0 && var4[2] == 0 && var6[3] == 0 && var6[2] == 0) {
            if (var4[1] != 0 || var6[1] != 0) {
               var10000 = var4;
               int[] var10 = spr_u203B__u2046_(var4, var6);
               var2[11] ^= var10[3];
               var2[10] ^= var10[2];
               var2[9] ^= var10[1];
               var2[8] ^= var10[0];
               var2[7] ^= var10[3];
               var2[6] ^= var10[2];
               var2[5] ^= var10[1];
               var2[4] ^= var10[0];
               break label49;
            }

            if (var4[0] != 0 || var6[0] != 0) {
               var10000 = var4;
               int[] var9 = spr_u2582__u2046_(var4[0], var6[0]);
               var2[9] ^= var9[1];
               var2[8] ^= var9[0];
               var2[5] ^= var9[1];
               var2[4] ^= var9[0];
               break label49;
            }
         } else {
            int[] var7 = spr_u2543__u2046_(var4, var6);
            var2[15] ^= var7[7];
            var2[14] ^= var7[6];
            var2[13] ^= var7[5];
            var2[12] ^= var7[4];
            var2[11] ^= var7[3] ^ var7[7];
            var2[10] ^= var7[2] ^ var7[6];
            var2[9] ^= var7[1] ^ var7[5];
            var2[8] ^= var7[0] ^ var7[4];
            var2[7] ^= var7[3];
            var2[6] ^= var7[2];
            var2[5] ^= var7[1];
            var2[4] ^= var7[0];
         }

         var10000 = var4;
      }

      var10000[0] ^= var3[0];
      var4[1] ^= var3[1];
      var4[2] ^= var3[2];
      var4[3] ^= var3[3];
      var6[0] ^= var5[0];
      var6[1] ^= var5[1];
      var6[2] ^= var5[2];
      var6[3] ^= var5[3];
      int[] var11 = spr_u2543__u2046_(var4, var6);
      var2[11] ^= var11[7];
      var2[10] ^= var11[6];
      var2[9] ^= var11[5];
      var2[8] ^= var11[4];
      var2[7] ^= var11[3];
      var2[6] ^= var11[2];
      var2[5] ^= var11[1];
      var2[4] ^= var11[0];
      int[] var8 = spr_u2543__u2046_(var3, var5);
      var2[11] ^= var8[7];
      var2[10] ^= var8[6];
      var2[9] ^= var8[5];
      var2[8] ^= var8[4];
      var2[7] ^= var8[3] ^ var8[7];
      var2[6] ^= var8[2] ^ var8[6];
      var2[5] ^= var8[1] ^ var8[5];
      var2[4] ^= var8[0] ^ var8[4];
      var2[3] ^= var8[3];
      var2[2] ^= var8[2];
      var2[1] ^= var8[1];
      var2[0] ^= var8[0];
      return var2;
   }

   private sprhua spr_u251F__u2046_(int arg0) {
      int var2 = Math.min(arg0, this.spr_u203C_ - arg0);
      sprhua var3 = new sprhua(var2 << 5);
      if (this.spr_u203C_ >= arg0) {
         System.arraycopy(this.spr_u2026_, arg0, var3.spr_u2026_, 0, var2);
      }

      return var3;
   }

   private static int[] spr_u2543__u2046_(int[] arg0, int[] arg1) {
      int[] var10000 = new int[8];
      boolean var10002 = true;
      int[] var2 = var10000;
      var10000 = new int[2];
      var10002 = true;
      int[] var3 = var10000;
      System.arraycopy(arg0, 0, var3, 0, Math.min(2, arg0.length));
      var10000 = new int[2];
      var10002 = true;
      int[] var4 = var10000;
      if (arg0.length > 2) {
         System.arraycopy(arg0, 2, var4, 0, Math.min(2, arg0.length - 2));
      }

      var10000 = new int[2];
      var10002 = true;
      int[] var5 = var10000;
      System.arraycopy(arg1, 0, var5, 0, Math.min(2, arg1.length));
      var10000 = new int[2];
      var10002 = true;
      int[] var6 = var10000;
      if (arg1.length > 2) {
         System.arraycopy(arg1, 2, var6, 0, Math.min(2, arg1.length - 2));
      }

      label51: {
         if (var4[1] == 0 && var6[1] == 0) {
            if (var4[0] != 0 || var6[0] != 0) {
               var10000 = var4;
               int[] var8 = spr_u2582__u2046_(var4[0], var6[0]);
               var2[5] ^= var8[1];
               var2[4] ^= var8[0];
               var2[3] ^= var8[1];
               var2[2] ^= var8[0];
               break label51;
            }
         } else {
            int[] var7 = spr_u203B__u2046_(var4, var6);
            var2[7] ^= var7[3];
            var2[6] ^= var7[2];
            var2[5] ^= var7[1] ^ var7[3];
            var2[4] ^= var7[0] ^ var7[2];
            var2[3] ^= var7[1];
            var2[2] ^= var7[0];
         }

         var10000 = var4;
      }

      var10000[0] ^= var3[0];
      var4[1] ^= var3[1];
      var6[0] ^= var5[0];
      var6[1] ^= var5[1];
      if (var4[1] == 0 && var6[1] == 0) {
         int[] var10 = spr_u2582__u2046_(var4[0], var6[0]);
         var10000 = var3;
         var2[3] ^= var10[1];
         var2[2] ^= var10[0];
      } else {
         int[] var9 = spr_u203B__u2046_(var4, var6);
         var10000 = var3;
         var2[5] ^= var9[3];
         var2[4] ^= var9[2];
         var2[3] ^= var9[1];
         var2[2] ^= var9[0];
      }

      if (var10000[1] == 0 && var5[1] == 0) {
         int[] var12 = spr_u2582__u2046_(var3[0], var5[0]);
         var2[3] ^= var12[1];
         var2[2] ^= var12[0];
         var2[1] ^= var12[1];
         var2[0] ^= var12[0];
         return var2;
      } else {
         int[] var11 = spr_u203B__u2046_(var3, var5);
         var2[5] ^= var11[3];
         var2[4] ^= var11[2];
         var2[3] ^= var11[1] ^ var11[3];
         var2[2] ^= var11[0] ^ var11[2];
         var2[1] ^= var11[1];
         var2[0] ^= var11[0];
         return var2;
      }
   }

   private static int[] spr_u2533__u2046_(int[] arg0, int[] arg1) {
      int[] var10000 = new int[32];
      boolean var10002 = true;
      int[] var2 = var10000;
      var10000 = new int[8];
      var10002 = true;
      int[] var3 = var10000;
      System.arraycopy(arg0, 0, var3, 0, Math.min(8, arg0.length));
      var10000 = new int[8];
      var10002 = true;
      int[] var4 = var10000;
      if (arg0.length > 8) {
         System.arraycopy(arg0, 8, var4, 0, Math.min(8, arg0.length - 8));
      }

      var10000 = new int[8];
      var10002 = true;
      int[] var5 = var10000;
      System.arraycopy(arg1, 0, var5, 0, Math.min(8, arg1.length));
      var10000 = new int[8];
      var10002 = true;
      int[] var6 = var10000;
      if (arg1.length > 8) {
         System.arraycopy(arg1, 8, var6, 0, Math.min(8, arg1.length - 8));
      }

      int[] var7 = spr_u222D__u2046_(var4, var6);
      var2[31] ^= var7[15];
      var2[30] ^= var7[14];
      var2[29] ^= var7[13];
      var2[28] ^= var7[12];
      var2[27] ^= var7[11];
      var2[26] ^= var7[10];
      var2[25] ^= var7[9];
      var2[24] ^= var7[8];
      var2[23] ^= var7[7] ^ var7[15];
      var2[22] ^= var7[6] ^ var7[14];
      var2[21] ^= var7[5] ^ var7[13];
      var2[20] ^= var7[4] ^ var7[12];
      var2[19] ^= var7[3] ^ var7[11];
      var2[18] ^= var7[2] ^ var7[10];
      var2[17] ^= var7[1] ^ var7[9];
      var2[16] ^= var7[0] ^ var7[8];
      var2[15] ^= var7[7];
      var2[14] ^= var7[6];
      var2[13] ^= var7[5];
      var2[12] ^= var7[4];
      var2[11] ^= var7[3];
      var2[10] ^= var7[2];
      var2[9] ^= var7[1];
      var2[8] ^= var7[0];
      var4[0] ^= var3[0];
      var4[1] ^= var3[1];
      var4[2] ^= var3[2];
      var4[3] ^= var3[3];
      var4[4] ^= var3[4];
      var4[5] ^= var3[5];
      var4[6] ^= var3[6];
      var4[7] ^= var3[7];
      var6[0] ^= var5[0];
      var6[1] ^= var5[1];
      var6[2] ^= var5[2];
      var6[3] ^= var5[3];
      var6[4] ^= var5[4];
      var6[5] ^= var5[5];
      var6[6] ^= var5[6];
      var6[7] ^= var5[7];
      int[] var8 = spr_u222D__u2046_(var4, var6);
      var2[23] ^= var8[15];
      var2[22] ^= var8[14];
      var2[21] ^= var8[13];
      var2[20] ^= var8[12];
      var2[19] ^= var8[11];
      var2[18] ^= var8[10];
      var2[17] ^= var8[9];
      var2[16] ^= var8[8];
      var2[15] ^= var8[7];
      var2[14] ^= var8[6];
      var2[13] ^= var8[5];
      var2[12] ^= var8[4];
      var2[11] ^= var8[3];
      var2[10] ^= var8[2];
      var2[9] ^= var8[1];
      var2[8] ^= var8[0];
      int[] var9 = spr_u222D__u2046_(var3, var5);
      var2[23] ^= var9[15];
      var2[22] ^= var9[14];
      var2[21] ^= var9[13];
      var2[20] ^= var9[12];
      var2[19] ^= var9[11];
      var2[18] ^= var9[10];
      var2[17] ^= var9[9];
      var2[16] ^= var9[8];
      var2[15] ^= var9[7] ^ var9[15];
      var2[14] ^= var9[6] ^ var9[14];
      var2[13] ^= var9[5] ^ var9[13];
      var2[12] ^= var9[4] ^ var9[12];
      var2[11] ^= var9[3] ^ var9[11];
      var2[10] ^= var9[2] ^ var9[10];
      var2[9] ^= var9[1] ^ var9[9];
      var2[8] ^= var9[0] ^ var9[8];
      var2[7] ^= var9[7];
      var2[6] ^= var9[6];
      var2[5] ^= var9[5];
      var2[4] ^= var9[4];
      var2[3] ^= var9[3];
      var2[2] ^= var9[2];
      var2[1] ^= var9[1];
      var2[0] ^= var9[0];
      return var2;
   }

   private sprhua spr_u2539__u2046_(sprhua arg0) {
      sprhua var2 = new sprhua(this.spr_u2031_ << 1);
      if (this.spr_u2031_ <= 32) {
         var2.spr_u2026_ = spr_u2582__u2046_(this.spr_u2026_[0], arg0.spr_u2026_[0]);
         return var2;
      } else if (this.spr_u2031_ <= 64) {
         var2.spr_u2026_ = spr_u203B__u2046_(this.spr_u2026_, arg0.spr_u2026_);
         return var2;
      } else if (this.spr_u2031_ <= 128) {
         var2.spr_u2026_ = spr_u2543__u2046_(this.spr_u2026_, arg0.spr_u2026_);
         return var2;
      } else if (this.spr_u2031_ <= 256) {
         var2.spr_u2026_ = spr_u222D__u2046_(this.spr_u2026_, arg0.spr_u2026_);
         return var2;
      } else if (this.spr_u2031_ <= 512) {
         var2.spr_u2026_ = spr_u2533__u2046_(this.spr_u2026_, arg0.spr_u2026_);
         return var2;
      } else {
         int var3 = sprzma.spr_u258E__u2020_(this.spr_u2031_ - 1);
         int var11;
         sprhua var4 = this.spr_u25D0__u2046_(((var11 = spr_u201D_[var3]) - 1 >> 5) + 1);
         sprhua var5 = this.spr_u251F__u2046_((var11 - 1 >> 5) + 1);
         sprhua var6 = arg0.spr_u25D0__u2046_((var11 - 1 >> 5) + 1);
         sprhua var7 = arg0.spr_u251F__u2046_((var11 - 1 >> 5) + 1);
         sprhua var8 = var5.spr_u2539__u2046_(var7);
         sprhua var9 = var4.spr_u2539__u2046_(var6);
         var4.spr_u2023__u2042_(var5);
         var6.spr_u2023__u2042_(var7);
         sprhua var10 = var4.spr_u2539__u2046_(var6);
         var2.spr_u2122__u2046_(var8, var11 << 1);
         var2.spr_u2122__u2046_(var8, var11);
         var2.spr_u2122__u2046_(var10, var11);
         var2.spr_u2122__u2046_(var9, var11);
         var2.spr_u2023__u2042_(var9);
         return var2;
      }
   }

   private void spr_u233B__u2046_() {
      if ((this.spr_u2031_ & 31) != 0) {
         this.spr_u2026_[this.spr_u203C_ - 1] = this.spr_u2026_[this.spr_u203C_ - 1] & spr_u2018_[this.spr_u2031_ & 31];
      }
   }

   private sprhua spr_u25D0__u2046_(int arg0) {
      sprhua var2 = new sprhua(arg0 << 5);
      System.arraycopy(this.spr_u2026_, 0, var2.spr_u2026_, 0, Math.min(arg0, this.spr_u203C_));
      return var2;
   }

   private static int[] spr_u2582__u2046_(int arg0, int arg1) {
      int[] var10000 = new int[2];
      boolean var10002 = true;
      int[] var2 = var10000;
      if (arg0 != 0 && arg1 != 0) {
         long var3;
         var3 = (var3 = arg1) & 4294967295L;
         long var6 = 0L;

         int var5;
         for (int var9 = var5 = 1; var9 <= 32; var9 = var5) {
            if ((arg0 & spr_u201D_[var5 - 1]) != 0) {
               var6 ^= var3;
            }

            var5++;
            var3 <<= 1;
         }

         var2[1] = (int)(var6 >>> 32);
         var2[0] = (int)(var6 & 4294967295L);
         return var2;
      } else {
         return var2;
      }
   }

   private static int[] spr_u203B__u2046_(int[] arg0, int[] arg1) {
      int[] var10000 = new int[4];
      boolean var10002 = true;
      int[] var2 = var10000;
      int var3 = arg0[0];
      int var4 = 0;
      if (arg0.length > 1) {
         var4 = arg0[1];
      }

      int var5 = arg1[0];
      int var6 = 0;
      if (arg1.length > 1) {
         var6 = arg1[1];
      }

      if (var4 != 0 || var6 != 0) {
         int[] var7 = spr_u2582__u2046_(var4, var6);
         var2[3] ^= var7[1];
         var2[2] ^= var7[0] ^ var7[1];
         var2[1] ^= var7[0];
      }

      int[] var9 = spr_u2582__u2046_(var3 ^ var4, var5 ^ var6);
      var2[2] ^= var9[1];
      var2[1] ^= var9[0];
      int[] var8 = spr_u2582__u2046_(var3, var5);
      var2[2] ^= var8[1];
      var2[1] ^= var8[0] ^ var8[1];
      var2[0] ^= var8[0];
      return var2;
   }
}
