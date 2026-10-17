package com.spire.presentation.packages;

import java.util.ArrayList;

public class spraml implements spryy {
   private sprekl spr_u00B6_;
   private byte[] spr_u201C_;
   private boolean spr_u2018_;
   private byte[] spr_u2020_;
   private byte[] spr_u2026_;
   private byte[] spr_u203C_;
   private static final int spr_u201D_ = 4;
   private ArrayList<byte[]> spr_u2031_;

   @Override
   public byte[] spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(byte[] abyte, int i, int j) throws sprull {
      if (this.spr_u2018_) {
         throw new IllegalStateException(sprpfm.spr_u2156__u201C_/* $VF was: spr⅖“ */("u3o|h9o|}3i|n2l.z,k5u;"));
      }

      if (j % this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() != 0) {
         throw new sprddl(
            new StringBuilder()
               .insert(0, sprokk.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u0004p\u0018f\u001a'\u000ef\u001efJj\u001ft\u001e'\bbJfJj\u001fk\u001en\u001ak\u000f'\u0005aJ"))
               .append(this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */())
               .append(sprpfm.spr_u2156__u201C_/* $VF was: spr⅖“ */(";>b(~/"))
               .toString()
         );
      }

      int k;
      int l = ((k = 2 * j / this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */()) - 1) * 6;
      byte[] abyte5 = new byte[j];
      byte b0 = 1;
      byte[] abyte1 = abyte5;
      System.arraycopy(abyte, i, abyte1, 0, j);
      byte[] abyte6 = new byte[this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2];
      boolean flag1 = true;
      byte[] abyte2 = abyte6;
      System.arraycopy(abyte1, 0, abyte2, 0, this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2);
      this.spr_u2031_.clear();
      int i1 = abyte1.length - this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2;
      int j1 = this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2;

      for (int j2 = i1; j2 != 0; j2 = i1) {
         abyte6 = new byte[this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2];
         flag1 = true;
         byte[] abyte3 = abyte6;
         System.arraycopy(abyte1, j1, abyte3, 0, this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2);
         this.spr_u2031_.add(abyte3);
         i1 -= this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2;
         j1 += this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2;
      }

      int l1;
      for (int k2 = l1 = 0; k2 < l; k2 = l1) {
         int l2 = 0;
         System.arraycopy(this.spr_u2031_.get(k - 2), 0, abyte1, 0, this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2);
         System.arraycopy(abyte2, 0, abyte1, this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2, this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2);
         this.spr_u25CD__u2446_/* $VF was: spr◍⑆ */(l - l1, this.spr_u2026_, 0);

         for (int k1 = 0; l2 < 4; l2 = k1) {
            int k3 = k1 + this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2;
            b0 = (byte)(abyte1[k3] ^ this.spr_u2026_[k1]);
            k1++;
            abyte1[k3] = b0;
         }

         this.spr_u00B6_.spr_u2543_/* $VF was: spr╃ */(abyte1, 0, abyte1, 0);
         System.arraycopy(abyte1, 0, abyte2, 0, this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2);
         int i2 = 2;

         for (int i3 = i2; i3 < k; i3 = i2) {
            Object object = this.spr_u2031_.get(k - i2 - 1);
            Object object1 = this.spr_u2031_.get(k - i2);
            int k4 = this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */();
            i2++;
            System.arraycopy(object, 0, object1, 0, k4 / 2);
         }

         int l3 = this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2;
         Object object2 = this.spr_u2031_.get(0);
         int j4 = this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */();
         l1++;
         System.arraycopy(abyte1, l3, object2, 0, j4 / 2);
      }

      System.arraycopy(abyte2, 0, abyte1, 0, this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2);
      j1 = this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2;

      for (int j3 = l1 = 0; j3 < k - 1; j3 = l1) {
         System.arraycopy(this.spr_u2031_.get(l1), 0, abyte1, j1, this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2);
         int i4 = this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */();
         l1++;
         j1 += i4 / 2;
      }

      System.arraycopy(abyte1, abyte1.length - this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */(), this.spr_u201C_, 0, this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */());
      abyte5 = new byte[abyte1.length - this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      byte[] abyte4 = abyte5;
      if (!sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201C_, this.spr_u203C_)) {
         throw new sprull(sprokk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\to\u000fd\u0001t\u001fjJa\u000bn\u0006b\u000e"));
      }

      System.arraycopy(abyte1, 0, abyte4, 0, abyte1.length - this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */());
      return abyte4;
   }

   public spraml(int i) {
      this.spr_u00B6_ = new sprekl(i);
      byte[] abyte3 = new byte[this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2];
      boolean flag3 = true;
      this.spr_u2020_ = abyte3;
      byte[] abyte2 = new byte[this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag1 = true;
      this.spr_u201C_ = abyte2;
      byte[] abyte1 = new byte[this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u203C_ = abyte1;
      this.spr_u2031_ = new ArrayList<>();
      byte[] abyte = new byte[4];
      boolean flag2 = true;
      this.spr_u2026_ = abyte;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprpfm.spr_u2156__u201C_/* $VF was: spr⅖“ */("_/o),j)hL.z,^2|5u9");
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (sprbj instanceof sprbgk) {
         sprbj = ((sprbgk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
      }

      this.spr_u2018_ = (boolean)i;
      if (sprbj instanceof sprtpk) {
         this.spr_u00B6_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprbj);
      } else {
         throw new IllegalArgumentException(
            sprokk.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0003i\u001cf\u0006n\u000e'\u001af\u0018f\u0007b\u001eb\u0018tJw\u000bt\u0019b\u000e'\u001ehJC\u0019s\u001f0\\5^P\u0018f\u001aB\u0004`\u0003i\u000f"
            )
         );
      }
   }

   @Override
   public byte[] spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(byte[] abyte, int i, int j) {
      if (!this.spr_u2018_) {
         throw new IllegalStateException(sprpfm.spr_u2156__u201C_/* $VF was: spr⅖“ */("u3o|h9o|}3i|l.z,k5u;"));
      }

      if (j % this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() != 0) {
         throw new sprddl(
            new StringBuilder()
               .insert(0, sprokk.spr_u2156__u201C_/* $VF was: spr⅖“ */("p\u0018f\u001a'\u000ef\u001efJj\u001ft\u001e'\bbJfJj\u001fk\u001en\u001ak\u000f'\u0005aJ"))
               .append(this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */())
               .append(sprpfm.spr_u2156__u201C_/* $VF was: spr⅖“ */(";>b(~/"))
               .toString()
         );
      }

      if (i + j > abyte.length) {
         throw new sprddl(sprokk.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u0004w\u001fsJe\u001fa\fb\u0018'\u001eh\u0005'\u0019o\u0005u\u001e"));
      }

      int k;
      int l = ((k = 2 * (1 + j / this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */())) - 1) * 6;
      byte[] abyte3 = new byte[j + this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */()];
      byte b0 = 1;
      byte[] abyte1 = abyte3;
      System.arraycopy(abyte, i, abyte1, 0, j);
      System.arraycopy(abyte1, 0, this.spr_u2020_, 0, this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2);
      this.spr_u2031_.clear();
      int i1 = abyte1.length - this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2;
      int j1 = this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2;

      for (int i2 = i1; i2 != 0; i2 = i1) {
         byte[] abyte4 = new byte[this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2];
         boolean flag = true;
         byte[] abyte2 = abyte4;
         System.arraycopy(abyte1, j1, abyte2, 0, this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2);
         this.spr_u2031_.add(abyte2);
         i1 -= this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2;
         j1 += this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2;
      }

      int l1;
      for (int j2 = l1 = 0; j2 < l; j2 = l1) {
         System.arraycopy(this.spr_u2020_, 0, abyte1, 0, this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2);
         System.arraycopy(this.spr_u2031_.get(0), 0, abyte1, this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2, this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2);
         this.spr_u00B6_.spr_u2543_/* $VF was: spr╃ */(abyte1, 0, abyte1, 0);
         this.spr_u25CD__u2446_/* $VF was: spr◍⑆ */(l1 + 1, this.spr_u2026_, 0);
         int k1 = 0;

         for (int k2 = k1; k2 < 4; k2 = k1) {
            int j3 = k1 + this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2;
            b0 = (byte)(abyte1[j3] ^ this.spr_u2026_[k1]);
            k1++;
            abyte1[j3] = b0;
         }

         System.arraycopy(abyte1, this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2, this.spr_u2020_, 0, this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2);

         for (int l2 = k1 = 2; l2 < k; l2 = k1) {
            Object object = this.spr_u2031_.get(k1 - 1);
            Object object1 = this.spr_u2031_.get(k1 - 2);
            int i4 = this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */();
            k1++;
            System.arraycopy(object, 0, object1, 0, i4 / 2);
         }

         Object object2 = this.spr_u2031_.get(k - 2);
         int l3 = this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */();
         l1++;
         System.arraycopy(abyte1, 0, object2, 0, l3 / 2);
      }

      System.arraycopy(this.spr_u2020_, 0, abyte1, 0, this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2);
      j1 = this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2;

      for (int i3 = l1 = 0; i3 < k - 1; i3 = l1) {
         System.arraycopy(this.spr_u2031_.get(l1), 0, abyte1, j1, this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */() / 2);
         int k3 = this.spr_u00B6_.spr_u257C_/* $VF was: spr╼ */();
         l1++;
         j1 += k3 / 2;
      }

      return abyte1;
   }

   private void spr_u25CD__u2446_(int arg0, byte[] arg1, int arg2) {
      arg1[arg2 + 3] = (byte)(arg0 >> 24);
      arg1[arg2 + 2] = (byte)(arg0 >> 16);
      arg1[arg2 + 1] = (byte)(arg0 >> 8);
      arg1[arg2] = (byte)arg0;
   }
}
