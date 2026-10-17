package com.spire.presentation.packages;

public class sprinq {
   private spreen spr_u201D_;
   private sprrbr spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ (2 ^ 5) << 1;
      int l1 = (2 ^ 5) << 4 ^ 5;
      int i2 = 3 << 3 ^ 4;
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

   public short spr_u2592__u2503_/* $VF was: spr▒┃ */() {
      return (short)(this.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535 & 65535);
   }

   public sprgtja spr_u2529__u252E_/* $VF was: spr┩┮ */() {
      return this.spr_u322E__u20DE__u252E_/* $VF was: spr㈮⃞┮ */(false);
   }

   public long spr_u00AC__u2518_/* $VF was: spr¬┘ */() {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;
      int a;
      if ((a = this.spr_u201D_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, 4)) != 0 && a >= 4) {
         long ax = ((abyte[0] & 255) << 24) + ((abyte[1] & 255) << 16) + ((abyte[2] & 255) << 8) + ((abyte[3] & 255) << 0) & 4294967295L;
         byte[] object = null;
         return ax;
      } else {
         throw new sprmdja();
      }
   }

   public int spr_u201C__u2514_/* $VF was: spr“└ */() {
      byte[] abyte1 = new byte[2];
      boolean flag = true;
      byte[] abyte = abyte1;
      int a;
      if ((a = this.spr_u201D_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, 2)) != 0 && a >= 2) {
         return ((abyte[0] & 0xFF) << 8) + (abyte[1] & 0xFF);
      } else {
         throw new sprmdja();
      }
   }

   public int spr_u258F__u252E_/* $VF was: spr▏┮ */() {
      return this.spr_u201C__u2514_/* $VF was: spr“└ */();
   }

   public long spr_u2554__u250C_/* $VF was: spr╔┌ */() {
      return this.spr_u201D_.spr_u2031__u2013_/* $VF was: spr‱– */();
   }

   public byte spr_u2501__u00A9_/* $VF was: spr━© */() {
      int a;
      if ((a = this.spr_u201D_.spr_u2501__u00A9_/* $VF was: spr━© */()) == -1) {
         throw new sprmdja();
      } else {
         return (byte)a;
      }
   }

   public long spr_u2019__u2518_/* $VF was: spr’┘ */() {
      byte[] abyte1 = new byte[8];
      boolean flag = true;
      byte[] abyte = abyte1;
      int a;
      if ((a = this.spr_u201D_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, 8)) != 0 && a >= 8) {
         return ((long)(abyte[0] & 0xFF) << 56)
            + ((long)(abyte[1] & 0xFF) << 48)
            + ((long)(abyte[2] & 0xFF) << 40)
            + ((long)(abyte[3] & 0xFF) << 32)
            + ((long)(abyte[4] & 0xFF) << 24)
            + ((long)(abyte[5] & 0xFF) << 16)
            + ((long)(abyte[6] & 0xFF) << 8)
            + ((long)(abyte[7] & 0xFF) << 0);
      } else {
         throw new sprmdja();
      }
   }

   public double spr_u232C__u252D_/* $VF was: spr⌬┭ */() {
      short a;
      return ((a = this.spr_u2592__u2503_/* $VF was: spr▒┃ */()) >> 14) + (a & 16383) / 16384.0;
   }

   public byte[] spr_u2046__u2514_/* $VF was: spr⁆└ */(int i) {
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u222F__u252E_/* $VF was: spr∯┮ */(i, abyte, 0);
      return abyte;
   }

   public sprinq(sprrbr sprrbr) {
      this.spr_u201D_ = sprrbr.spr_u2545__u252D_/* $VF was: spr╅┭ */();
      this.spr_u2031_ = sprrbr;
   }

   public String spr_u21AE__u252D_/* $VF was: spr↮┭ */(int i) {
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      int a;
      if ((a = this.spr_u201D_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, i)) != 0 && a >= i) {
         return sprszca.spr_u2536__u215B_/* $VF was: spr┶⅛ */().spr_u2532__u2518_/* $VF was: spr┲┘ */(abyte);
      } else {
         throw new sprmdja();
      }
   }

   public long spr_u25A6_/* $VF was: spr▦ */() {
      return this.spr_u201D_.spr_u25A6_/* $VF was: spr▦ */();
   }

   public void spr_u222F__u252E_/* $VF was: spr∯┮ */(int i, byte[] abyte, int j) {
      if (this.spr_u201D_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, j, i) == -1) {
         throw new sprmdja();
      }
   }

   public byte spr_u232B__u252E_/* $VF was: spr⌫┮ */() {
      int a;
      if ((a = this.spr_u201D_.spr_u2501__u00A9_/* $VF was: spr━© */()) < 0) {
         throw new sprmdja();
      } else {
         return (byte)a;
      }
   }

   public short spr_u2022__u252E_/* $VF was: spr•┮ */() {
      return this.spr_u2592__u2503_/* $VF was: spr▒┃ */();
   }

   public String spr_u2242__u252D_/* $VF was: spr≂┭ */(int i, String s, boolean j) {
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (i != 0) {
         int k = this.spr_u201D_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, i);
         if (!j && (k == 0 || k < i)) {
            throw new sprmdja();
         }
      }

      return sprszca.spr_u3181__u252E_/* $VF was: sprㆁ┮ */(s).spr_u2532__u2518_/* $VF was: spr┲┘ */(abyte);
   }

   public boolean spr_u2502__u252D_/* $VF was: spr│┭ */() {
      return this.spr_u25A6_/* $VF was: spr▦ */() > this.spr_u2554__u250C_/* $VF was: spr╔┌ */() - 1L;
   }

   public String spr_uFE3C__u252D_/* $VF was: spr︼┭ */(int i, String s) {
      return this.spr_u2242__u252D_/* $VF was: spr≂┭ */(i, s, false);
   }

   public float spr_u2555__u252E_/* $VF was: spr╕┮ */() {
      float f = 0.0F;
      return (float)this.spr_u2592__u2503_/* $VF was: spr▒┃ */() + (this.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535) / 65536;
   }

   public byte spr_u2159__u252E_/* $VF was: spr⅙┮ */() {
      byte a;
      return (byte)(((a = this.spr_u232B__u252E_/* $VF was: spr⌫┮ */()) & 255) < 127 ? a & 0xFF : (a & 255) - 256);
   }

   @sprtea
   public void spr_u215D__u2122_/* $VF was: spr⅝™ */() {
      if (this.spr_u2031_.spr_u2013__u252C_/* $VF was: spr–┬ */()) {
         this.spr_u201D_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }
   }

   public byte spr_u253B__u2514_/* $VF was: spr┻└ */() {
      int a;
      if ((a = this.spr_u201D_.spr_u2501__u00A9_/* $VF was: spr━© */()) == -1) {
         throw new sprmdja();
      } else {
         return (byte)a;
      }
   }

   public sprgtja spr_u322E__u20DE__u252E_/* $VF was: spr㈮⃞┮ */(boolean i) {
      long j = this.spr_u2019__u2518_/* $VF was: spr’┘ */();
      sprgtja sprgtja = new sprgtja(1904, 1, 1);

      try {
         return sprgtja.spr_u25A0__u233E__uFEFF__u2014_/* $VF was: spr■⌾﻿— */(j);
      } catch (IllegalArgumentException illegalargumentexception) {
         if (!i) {
            throw illegalargumentexception;
         }
      } catch (Exception exception) {
      }

      return sprgtja;
   }

   public int spr_u232C__u2503_/* $VF was: spr⌬┃ */() {
      return (int)(this.spr_u00AC__u2518_/* $VF was: spr¬┘ */() & 4294967295L & 4294967295L);
   }

   public void spr_u233C__u252D_/* $VF was: spr⌼┭ */(long i) {
      this.spr_u201D_.spr_u2509__u2502_/* $VF was: spr┉│ */(i, 0);
   }
}
