package com.spire.presentation.packages;

public final class sprqufa {
   public short spr_u201C_;
   public int spr_u2018_;
   public byte[] spr_u2020_;
   public int spr_u2026_;
   public short spr_u203C_ = 1;
   public short spr_u201D_;
   public short spr_u2031_ = 768;

   public short spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_;
   }

   public short spr_u251F__u2020__uFEFF__u2014_/* $VF was: spr┟†﻿— */() {
      return this.spr_u203C_;
   }

   public short spr_uFE34__u2020__uFEFF__u2014_/* $VF was: spr︴†﻿— */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 2;
      int k1 = 5 << 4 ^ 3 << 2 ^ 3;
      int l1 = (3 ^ 5) << 4 ^ (3 ^ 5) << 1;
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

   public int spr_u2520__u2021__uFEFF__u2014_/* $VF was: spr┠‡﻿— */() {
      return this.spr_u2026_;
   }

   public short spr_u2522__u2021__uFEFF__u2014_/* $VF was: spr┢‡﻿— */() {
      return this.spr_u201C_;
   }

   public int spr_u2542__u2020__uFEFF__u2014_/* $VF was: spr╂†﻿— */(byte[] abyte, int i) throws sprrofa {
      int j = i;
      int l = i + 2;
      this.spr_u203C_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      if (this.spr_u203C_ >= 1 && this.spr_u203C_ <= 2) {
         i = l + 2;
         short short1 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, l);
         if (short1 < 9) {
            throw new sprrofa(sprdcz.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u0003Y\u001eYQY\u0014J\u0015B\u001fLQ|<m9N\u0010O\u0014Y_"));
         }

         int i1 = i + 2;
         this.spr_u2031_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
         i = i1 + 4;
         this.spr_u2026_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i1);
         int j1 = i + 2;
         this.spr_u201C_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
         i = j1 + 4;
         this.spr_u2018_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, j1);
         i += 2;
         int k = short1 * 2;
         if (i - j < k) {
            byte[] abyte1 = new byte[k - i + j];
            boolean flag = true;
            this.spr_u2020_ = abyte1;
            System.arraycopy(abyte, i, this.spr_u2020_, 0, this.spr_u2020_.length);
         }

         return k;
      } else {
         throw new sprrofa(sprwdga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bP<M<\u0002<G/F'L)\u0002\u0019o\bj+C*G<\f"));
      }
   }

   public int spr_u250B__u2021__uFEFF__u2014_/* $VF was: spr┋‡﻿— */() {
      return this.spr_u2018_;
   }

   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, this.spr_u203C_);
      i = j + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, j, this.spr_u2158__u2538_/* $VF was: spr⅘┸ */());
      int k = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, this.spr_u2031_);
      i = k + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, k, this.spr_u2026_);
      int l = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, this.spr_u201C_);
      i = l + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, l, this.spr_u2018_);
      int i1 = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)0);
      if (this.spr_u2020_ != null) {
         System.arraycopy(this.spr_u2020_, 0, abyte, i1, this.spr_u2020_.length);
         i1 += this.spr_u2020_.length;
      }

      return i1;
   }

   public short spr_u2158__u2538_/* $VF was: spr⅘┸ */() {
      return (short)(9 + (this.spr_u2020_ != null ? this.spr_u2020_.length / 2 : 0));
   }

   public int spr_u2158__u2021__uFEFF__u2014_/* $VF was: spr⅘‡﻿— */() {
      return this.spr_u2520__u2021__uFEFF__u2014_/* $VF was: spr┠‡﻿— */() + this.spr_u2158__u2538_/* $VF was: spr⅘┸ */();
   }

   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return 18 + (this.spr_u2020_ != null ? this.spr_u2020_.length : 0);
   }
}
