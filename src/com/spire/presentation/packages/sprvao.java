package com.spire.presentation.packages;

@sprtea
public final class sprvao {
   public static final byte spr_u2019_ = 5;
   public static final byte spr_u00B6_ = 4;
   public static final byte spr_u201C_ = 0;
   public static final byte spr_u2018_ = 6;
   public static final byte spr_u2020_ = 2;
   public static final byte spr_u2026_ = 1;
   public static final byte spr_u203C_ = 3;
   public static final int spr_u201D_ = 8;
   public static final byte spr_u2031_ = 7;

   public static byte[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      byte[] abyte = new byte[8];
      boolean flag = true;
      abyte[0] = 0;
      abyte[1] = 1;
      abyte[2] = 2;
      abyte[3] = 3;
      abyte[4] = 4;
      abyte[5] = 5;
      abyte[6] = 6;
      abyte[7] = 7;
      return abyte;
   }

   public static byte spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u001fN\u001b]\u0016\\)G\u000fZ\u0019M").equals(s)) {
         return 0;
      } else if (sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\u0012 \b\u0007\u00028\u00027\u0013").equals(s)) {
         return 1;
      } else if (sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("7I\u0014]\u001bD<M\u001fL").equals(s)) {
         return 2;
      } else if (sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u00128\u0013=7!\u0015$\b'\u0002\u0000\u00155\u001e").equals(s)) {
         return 3;
      } else if (sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\nX\u001fZ9I\t[\u001f\\\u000eM").equals(s)) {
         return 4;
      } else if (sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("+;\u00101\u0015\u0017\u0006'\u00141\u0013 \u0002").equals(s)) {
         return 5;
      } else if (sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("?F\fM\u0016G\nM.Z\u001bQ").equals(s)) {
         return 6;
      } else if (sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("3<\u000e&\u0003\u0017\u0006'\u00141\u0013 \u0002").equals(s)) {
         return 7;
      } else {
         throw new IllegalArgumentException(sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0014C\u0014G\rFZe\u001fL\u0013I)G\u000fZ\u0019MZF\u001bE\u001f\u0006"));
      }
   }

   public static String spr_uFE34__u2503_/* $VF was: spr︴┃ */(byte i) {
      if (0 == i) {
         return sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("#1\u00015\u00128\u0013\u0007\b!\u00157\u0002");
      } else if (1 == i) {
         return sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(";]\u000eG)M\u0016M\u0019\\");
      } else if (2 == i) {
         return sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u0006:\u00125\u000b\u0012\u00021\u0003");
      } else if (3 == i) {
         return sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("7]\u0016\\\u0013x\u000fZ\nG\tM.Z\u001bQ");
      } else if (4 == i) {
         return sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2$\u00171\u0015\u0017\u0006'\u00141\u0013 \u0002");
      } else if (5 == i) {
         return sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0015_\u001fZ9I\t[\u001f\\\u000eM");
      } else if (6 == i) {
         return sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\t\"\u00028\b$\u0002\u0000\u00155\u001e");
      } else {
         return 7 == i
            ? sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u0012A\bL9I\t[\u001f\\\u000eM")
            : sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001\t?\t;\u0010:G\u0019\u00020\u000e54;\u0012&\u00041G\"\u00068\u00121I");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4;
      int k1 = 5 << 3;
      int l1 = 5 << 4 ^ 3 << 2 ^ 3;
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

   public static String spr_u2020__u2503_/* $VF was: spr†┃ */(byte i) {
      if (0 == i) {
         return sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u001fN\u001b]\u0016\\)G\u000fZ\u0019M");
      } else if (1 == i) {
         return sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\u0012 \b\u0007\u00028\u00027\u0013");
      } else if (2 == i) {
         return sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("7I\u0014]\u001bD<M\u001fL");
      } else if (3 == i) {
         return sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u00128\u0013=7!\u0015$\b'\u0002\u0000\u00155\u001e");
      } else if (4 == i) {
         return sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\nX\u001fZ9I\t[\u001f\\\u000eM");
      } else if (5 == i) {
         return sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("+;\u00101\u0015\u0017\u0006'\u00141\u0013 \u0002");
      } else if (6 == i) {
         return sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("?F\fM\u0016G\nM.Z\u001bQ");
      } else {
         return 7 == i
            ? sprpefa.spr_u2156__u201C_/* $VF was: spr⅖“ */("3<\u000e&\u0003\u0017\u0006'\u00141\u0013 \u0002")
            : sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("/F\u0011F\u0015_\u0014\b7M\u001eA\u001b{\u0015]\bK\u001f\b\fI\u0016]\u001f\u0006");
      }
   }
}
