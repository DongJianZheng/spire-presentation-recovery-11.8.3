package com.spire.presentation.packages;

public class sprnoda {
   private byte spr_u201D_;
   private byte spr_u2031_;

   public sprnoda(byte i, byte j) {
      this.spr_u201D_ = (byte)i;
      this.spr_u2031_ = (byte)j;
   }

   public static String spr_u2517__u215D_/* $VF was: spr┗⅝ */(byte i) {
      return sprbfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("i'Xo\\:I'X!I&^.I&R!\u001d OoY*^=D?I&R!\u001d'\\<\u001d)\\&Q*Ya");
   }

   public boolean spr_u2156__u215D_/* $VF was: spr⅖⅝ */() {
      return this.spr_u2525__u215D_/* $VF was: spr┥⅝ */() && this.spr_u2031_ == 0;
   }

   public byte spr_u203C__u2508_/* $VF was: spr‼┈ */() {
      return this.spr_u201D_;
   }

   public String spr_u2546__u2022_/* $VF was: spr╆• */() {
      return spr_u2517__u215D_/* $VF was: spr┗⅝ */(this.spr_u2031_);
   }

   public byte spr_u2517__u00A9_/* $VF was: spr┗© */() {
      return this.spr_u2031_;
   }

   public boolean spr_u2525__u215D_/* $VF was: spr┥⅝ */() {
      return this.spr_u201D_ == 1;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 3 << 2 ^ 1;
      int l1 = (2 ^ 5) << 3 ^ 5;
      int i2 = 2 << 3 ^ 2;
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

   public sprnoda(byte i) {
      this.spr_u322E__u20DE__u215D_/* $VF was: spr㈮⃞⅝ */();
      this.spr_u2031_ = (byte)i;
   }

   private void spr_u322E__u20DE__u215D_() {
      byte recoveredValue0 = ((com.spire.presentation.packages.sprnoda)(this)).spr_u2031_;
      switch (recoveredValue0) {
         case 0: case 90: case 100: {
         com.spire.presentation.packages.sprnoda recoveredValue1 = (com.spire.presentation.packages.sprnoda)(this);
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprnoda recoveredValue3 = (com.spire.presentation.packages.sprnoda)(recoveredValue1);
               recoveredValue1 = recoveredValue3;
               continue looprecoveredValue2;
            } else {
               ((com.spire.presentation.packages.sprnoda)(recoveredValue1)).spr_u201D_ = (byte)(1);
               return;
            }
         }
         }
         case 1: case 2: case 3: case 4: case 5: case 6: case 7: case 8: case 9: case 10: case 11: case 12: case 13: case 14: case 15: case 16: case 17: case 18: case 19: case 20: case 21: case 22: case 23: case 24: case 25: case 26: case 27: case 28: case 29: case 30: case 31: case 32: case 33: case 34: case 35: case 36: case 37: case 38: case 39: case 40: case 41: case 42: case 43: case 44: case 45: case 46: case 47: case 48: case 49: case 50: case 51: case 52: case 53: case 54: case 55: case 56: case 57: case 58: case 59: case 60: case 61: case 62: case 63: case 64: case 65: case 66: case 67: case 68: case 69: case 70: case 71: case 72: case 73: case 74: case 75: case 76: case 77: case 78: case 79: case 80: case 81: case 82: case 83: case 84: case 85: case 86: case 87: case 88: case 89: case 91: case 92: case 93: case 94: case 95: case 96: case 97: case 98: case 99: default: {
         ((com.spire.presentation.packages.sprnoda)(this)).spr_u201D_ = (byte)(2);
         return;
         }
      }
   }
}
