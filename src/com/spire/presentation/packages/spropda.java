package com.spire.presentation.packages;

public class spropda extends sprszca {
   @Override
   public sprndda spr_u25A9__u215B_/* $VF was: spr▩⅛ */() {
      return new sprejda();
   }

   @Override
   public char[] spr_u25A5__u215B_/* $VF was: spr▥⅛ */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new sprkyja(sprheb.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0005>\u00199"));
      } else if (i < 0 || abyte.length <= i) {
         throw new sprawja(sprnuba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a9\f%1.\u001c%\u0000"));
      } else if (j >= 0 && abyte.length >= i + j) {
         char[] achar3 = new char[this.spr_u2503__u2018_/* $VF was: spr┃‘ */(j)];
         boolean flag1 = true;
         char[] achar = achar3;
         int k;
         char[] achar2 = new char[k = this.spr_u2157__u215B_/* $VF was: spr⅗⅛ */(abyte, i, j, achar, 0)];
         boolean flag = true;
         char[] achar1 = achar2;
         System.arraycopy(achar, 0, achar1, 0, k);
         return achar1;
      } else {
         throw new sprawja(sprheb.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0005>\u0019\t\u0013?\u0012>"));
      }
   }

   public spropda() {
      super(51936);
   }

   @Override
   public sprhzca spr_u25A1__u215B_/* $VF was: spr□⅛ */() {
      return new sprwhda();
   }

   @Override
   public int spr_u2503__u2018_/* $VF was: spr┃‘ */(int i) {
      if (i < 0) {
         throw new sprawja(sprnuba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a9\f%;/\r.\f"));
      } else {
         return i + 1;
      }
   }

   @Override
   public char[] spr_u2449__u215C_/* $VF was: spr⑉⅜ */(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja(sprheb.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0005>\u00199"));
      } else {
         return this.spr_u25A5__u215B_/* $VF was: spr▥⅛ */(abyte, 0, abyte.length);
      }
   }

   @Override
   public int spr_u2018__u215C_/* $VF was: spr‘⅜ */(char[] achar, int i, int j) {
      if (achar == null) {
         throw new sprkyja(sprnuba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b(\u00192\u000b"));
      }

      if (i >= 0 && i <= achar.length) {
         if (j >= 0 && j <= achar.length - i) {
            return this.spr_u25A1__u215B_/* $VF was: spr□⅛ */().spr_u2509__u215C_/* $VF was: spr┉⅜ */(achar, i, j, true);
         } else {
            throw new sprawja("count");
         }
      } else {
         throw new sprawja("index");
      }
   }

   @Override
   public int spr_u2509__u2019_/* $VF was: spr┉’ */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new sprkyja(sprheb.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0005>\u00199"));
      }

      if (i >= 0 && i <= abyte.length) {
         if (j >= 0 && i + j <= abyte.length) {
            return this.spr_u25A9__u215B_/* $VF was: spr▩⅛ */().spr_u2538__u2019_/* $VF was: spr┸’ */(abyte, i, j, true);
         } else {
            throw new sprawja("count");
         }
      } else {
         throw new sprawja("index");
      }
   }

   @Override
   public int spr_u21A1__u215B_/* $VF was: spr↡⅛ */(int i) {
      if (i < 0) {
         throw new sprawja(sprnuba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b(\u00192;/\r.\f"));
      } else {
         return i * 2 + 2;
      }
   }

   @Override
   public byte[] spr_u2506__u215B_/* $VF was: spr┆⅛ */(char[] achar, int i, int j) {
      if (achar == null) {
         throw new sprkyja(sprheb.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u0014+\u000e9"));
      }

      if (i >= 0 && i <= achar.length) {
         if (j >= 0 && j <= achar.length - i) {
            byte[] abyte3 = new byte[this.spr_u21A1__u215B_/* $VF was: spr↡⅛ */(j)];
            boolean flag1 = true;
            byte[] abyte = abyte3;
            int k;
            byte[] abyte2 = new byte[k = this.spr_u2555__u215C_/* $VF was: spr╕⅜ */(achar, i, j, abyte, 0)];
            boolean flag = true;
            byte[] abyte1 = abyte2;
            System.arraycopy(abyte, 0, abyte1, 0, k);
            return abyte1;
         } else {
            throw new sprawja(sprheb.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u0014+\u000e\t\u0013?\u0012>"));
         }
      } else {
         throw new sprawja(sprnuba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b(\u001921.\u001c%\u0000"));
      }
   }

   @Override
   public int spr_u2555__u215C_/* $VF was: spr╕⅜ */(char[] achar, int i, int j, byte[] abyte, int k) {
      return this.spr_u25A1__u215B_/* $VF was: spr□⅛ */().spr_u2539__u215B_/* $VF was: spr┹⅛ */(achar, i, j, abyte, k, true);
   }

   @Override
   public byte[] spr_u2544__u215C_/* $VF was: spr╄⅜ */(char[] achar) {
      if (achar == null) {
         throw new sprkyja(sprnuba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b(\u00192\u000b"));
      } else {
         return this.spr_u2506__u215B_/* $VF was: spr┆⅛ */(achar, 0, achar.length);
      }
   }

   @Override
   public int spr_u2157__u215B_/* $VF was: spr⅗⅛ */(byte[] abyte, int i, int j, char[] achar, int k) {
      return this.spr_u25A9__u215B_/* $VF was: spr▩⅛ */().spr_u2533__u215C_/* $VF was: spr┳⅜ */(abyte, i, j, achar, k, true);
   }
}
