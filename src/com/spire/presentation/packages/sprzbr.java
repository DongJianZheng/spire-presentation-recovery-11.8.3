package com.spire.presentation.packages;

import java.io.EOFException;

public class sprzbr {
   private long spr_u203C_;
   private sprrbr spr_u201D_;
   private spreen spr_u2031_;

   public long spr_u25A6_/* $VF was: spr▦ */() throws Exception {
      return this.spr_u2031_.spr_u25A6_/* $VF was: spr▦ */();
   }

   public byte spr_u2532__u251E_/* $VF was: spr┲┞ */() throws Exception {
      int a;
      if ((a = this.spr_u2031_.spr_u2501__u00A9_/* $VF was: spr━© */()) == -1) {
         throw new EOFException();
      } else {
         return (byte)a;
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 3;
      int l1 = (2 ^ 5) << 3 ^ 3 ^ 5;
      int i2 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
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

   public sprzbr(sprrbr sprrbr, long i) throws Exception {
      this.spr_u2031_ = sprrbr.spr_u2545__u252D_/* $VF was: spr╅┭ */();
      this.spr_u201D_ = sprrbr;
      this.spr_u203C_ = i;
      this.spr_u233C__u252D_/* $VF was: spr⌼┭ */(0L);
   }

   public int spr_u25D1__u2538_/* $VF was: spr◑┸ */() throws Exception {
      byte[] abyte1 = new byte[2];
      boolean flag = true;
      byte[] abyte = abyte1;
      int a;
      if ((a = this.spr_u2031_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, 2)) != 0 && a >= 2) {
         return ((abyte[0] & 0xFF) << 8) + (abyte[1] & 0xFF);
      } else {
         throw new EOFException();
      }
   }

   public int spr_u3020__u2538_/* $VF was: spr〠┸ */(int i) throws Exception {
      int j = 0;
      int a;
      int i1 = a = i;

      while (true) {
         a--;
         if (i1 <= 0) {
            return j;
         }

         int l;
         j = (l = j << 8) | this.spr_u2532__u251E_/* $VF was: spr┲┞ */() & 255;
         i1 = a;
      }
   }

   public byte[] spr_u2046__u2514_/* $VF was: spr⁆└ */(int i) throws Exception {
      byte[] abyte2 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte2;
      int a;
      if ((a = this.spr_u25D1__u250D_/* $VF was: spr◑┍ */().spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, i)) != i) {
         abyte2 = new byte[a];
         flag = true;
         byte[] abyte1 = abyte2;
         System.arraycopy(abyte, 0, abyte1, 0, a);
         return abyte1;
      } else {
         return abyte;
      }
   }

   public long spr_u2554__u250C_/* $VF was: spr╔┌ */() throws Exception {
      return this.spr_u2031_.spr_u2031__u2013_/* $VF was: spr‱– */();
   }

   public byte spr_u2525__u2526_/* $VF was: spr┥┦ */() throws Exception {
      int a;
      if ((a = this.spr_u2031_.spr_u2501__u00A9_/* $VF was: spr━© */()) == -1) {
         throw new EOFException();
      } else {
         return (byte)a;
      }
   }

   public boolean spr_u2502__u252D_/* $VF was: spr│┭ */() throws Exception {
      return this.spr_u25A6_/* $VF was: spr▦ */() > this.spr_u2554__u250C_/* $VF was: spr╔┌ */() - 1L;
   }

   public void spr_u233C__u252D_/* $VF was: spr⌼┭ */(long i) throws Exception {
      this.spr_u2031_.spr_u2509__u2502_/* $VF was: spr┉│ */(i + this.spr_u203C_, 0);
   }

   public void spr_u215D__u2122_/* $VF was: spr⅝™ */() throws Exception {
      if (this.spr_u201D_.spr_u2013__u252C_/* $VF was: spr–┬ */()) {
         this.spr_u2031_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }
   }

   public int spr_u215B__u251E_/* $VF was: spr⅛┞ */() throws Exception {
      byte[] abyte1 = new byte[2];
      boolean flag = true;
      byte[] abyte = abyte1;
      int a;
      if ((a = this.spr_u2031_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, 2)) != 0 && a >= 2) {
         return ((abyte[0] & 0xFF) << 8) + (abyte[1] & 0xFF);
      } else {
         throw new EOFException();
      }
   }

   public spreen spr_u25D1__u250D_/* $VF was: spr◑┍ */() {
      return this.spr_u2031_;
   }
}
