package com.spire.presentation.packages;

@sprtea
public final class sprxun {
   public static final byte spr_u203C_ = 0;
   public static final int spr_u201D_ = 2;
   public static final byte spr_u2031_ = 1;

   public static String spr_u2020__u2503_/* $VF was: spr†┃ */(byte i) {
      if (0 == i) {
         return "Horizontal";
      } else {
         return 1 == i ? "Vertical" : sprgxha.spr_u2156__u201C_/* $VF was: spr⅖“ */(")r\u0017r\u0013k\u0012<+n\u0015h\u0015r\u001bQ\u0013x\u0019<\n}\u0010i\u00192");
      }
   }

   public static byte[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      byte[] abyte = new byte[2];
      boolean flag = true;
      abyte[0] = 0;
      abyte[1] = 1;
      return abyte;
   }

   public static String spr_uFE34__u2503_/* $VF was: spr︴┃ */(byte i) {
      if (0 == i) {
         return "Horizontal";
      } else {
         return 1 == i ? "Vertical" : sprefg.spr_u2156__u201C_/* $VF was: spr⅖“ */("xmFmBtC#zqDwDmJNBgH#[bAvH-");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3;
      int k1 = 5 << 4 ^ 3 << 2 ^ 3;
      int l1 = 4 << 3;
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

   public static byte spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Horizontal".equals(s)) {
         return 0;
      } else if ("Vertical".equals(s)) {
         return 1;
      } else {
         throw new IllegalArgumentException(sprgxha.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u0012w\u0012s\u000br\\K\u000eu\bu\u0012{1s\u0018y\\r\u001dq\u00192"));
      }
   }
}
