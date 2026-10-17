package com.spire.presentation.packages;

public class sprazaa {
   private long spr_u2026_;
   private long spr_u203C_;
   private byte[] spr_u201D_;
   private sprwtha spr_u2031_ = new spriaia();

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 1 << 1;
      int l1 = 5 << 4 ^ 5;
      int i2 = 5 << 4 ^ 3;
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

   public spryxaa spr_u257F__u25A5_/* $VF was: spr╿▥ */(int i) {
      byte[] abyte = this.spr_u250D__u25A5_/* $VF was: spr┍▥ */(i);
      return new spryxaa(abyte);
   }

   public void spr_u215D__u2122_/* $VF was: spr⅝™ */() {
      this.spr_u2031_ = null;
   }

   public sprazaa(String s, byte[] abyte, long i) {
      byte[] abyte1 = sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */().spr_u2557__u2513_/* $VF was: spr╗┓ */(s);
      byte[] abyte3 = new byte[abyte.length + abyte1.length];
      boolean flag = true;
      byte[] abyte2 = abyte3;
      System.arraycopy(abyte, 0, abyte2, 0, abyte.length);
      System.arraycopy(abyte1, 0, abyte2, abyte.length, abyte1.length);
      this.spr_u201D_ = this.spr_u2031_.spr_u2518__u215C_/* $VF was: spr┘⅜ */(abyte2);
      long j = (i & 4294967295L) / 8L;
      if ((i & 4294967295L) == 40L) {
         j = 16L;
      }

      this.spr_u203C_ = j;
      this.spr_u2026_ = i;
   }

   public byte[] spr_u250D__u25A5_/* $VF was: spr┍▥ */(int i) {
      byte[] abyte = sprtzja.spr_u2243__u2447__uFEFF__u2014_/* $VF was: spr≃⑇﻿— */(i);
      byte[] abyte4 = new byte[this.spr_u201D_.length + 4];
      boolean flag = true;
      byte[] abyte1 = abyte4;
      System.arraycopy(this.spr_u201D_, 0, abyte1, 0, this.spr_u201D_.length);
      System.arraycopy(abyte, 0, abyte1, this.spr_u201D_.length, abyte.length);
      byte[] a = this.spr_u2031_.spr_u2518__u215C_/* $VF was: spr┘⅜ */(abyte1);
      byte[] abyte5 = new byte[(int)(this.spr_u203C_ & 4294967295L)];
      boolean flag1 = true;
      byte[] abyte3 = abyte5;
      System.arraycopy(a, 0, abyte3, 0, (int)(this.spr_u203C_ & 4294967295L));
      int ax;
      if ((this.spr_u2026_ & 4294967295L) == 40L) {
         for (int k = ax = 5; k < abyte3.length; k = ax) {
            abyte3[ax++] = 0;
         }
      }

      return abyte3;
   }
}
