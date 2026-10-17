package com.spire.presentation.packages;

public class spronda extends sprszca {
   @Override
   public char[] spr_u25A5__u215B_/* $VF was: spr▥⅛ */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new sprkyja(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("ie\u007fyx"));
      } else if (i < 0 || abyte.length <= i) {
         throw new sprawja(sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u0003\\\u001fa\u0014L\u001fP"));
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
         throw new sprawja(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("ie\u007fyHs~r\u007f"));
      }
   }

   @Override
   public int spr_u2503__u2018_/* $VF was: spr┃‘ */(int i) {
      if (i < 0) {
         throw new sprawja(sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u0003\\\u001fk\u0015]\u0014\\"));
      } else {
         return i + 1;
      }
   }

   @Override
   public sprhzca spr_u25A1__u215B_/* $VF was: spr□⅛ */() {
      return new sprcnda();
   }

   @Override
   public sprndda spr_u25A9__u215B_/* $VF was: spr▩⅛ */() {
      return new sprjoda();
   }

   @Override
   public int spr_u2555__u215C_/* $VF was: spr╕⅜ */(char[] achar, int i, int j, byte[] abyte, int k) {
      return this.spr_u25A1__u215B_/* $VF was: spr□⅛ */().spr_u2539__u215B_/* $VF was: spr┹⅛ */(achar, i, j, abyte, k, true);
   }

   @Override
   public int spr_u2018__u215C_/* $VF was: spr‘⅜ */(char[] achar, int i, int j) {
      if (achar == null) {
         throw new sprkyja(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("htjnx"));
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
         throw new sprkyja(sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u0003\\\u001f["));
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
   public byte[] spr_u2544__u215C_/* $VF was: spr╄⅜ */(char[] achar) {
      if (achar == null) {
         throw new sprkyja(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("htjnx"));
      } else {
         return this.spr_u2506__u215B_/* $VF was: spr┆⅛ */(achar, 0, achar.length);
      }
   }

   @Override
   public char[] spr_u2449__u215C_/* $VF was: spr⑉⅜ */(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja(sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u0003\\\u001f["));
      } else {
         return this.spr_u25A5__u215B_/* $VF was: spr▥⅛ */(abyte, 0, abyte.length);
      }
   }

   public spronda() {
      super(51932);
   }

   @Override
   public byte[] spr_u2506__u215B_/* $VF was: spr┆⅛ */(char[] achar, int i, int j) {
      if (achar == null) {
         throw new sprkyja(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("htjnx"));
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
            throw new sprawja(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("htjnHs~r\u007f"));
         }
      } else {
         throw new sprawja(sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u0012I\ba\u0014L\u001fP"));
      }
   }

   @Override
   public int spr_u21A1__u215B_/* $VF was: spr↡⅛ */(int i) {
      if (i < 0) {
         throw new sprawja(sprzyaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u0012I\bk\u0015]\u0014\\"));
      } else {
         return i * 2 + 2;
      }
   }

   @Override
   public int spr_u2157__u215B_/* $VF was: spr⅗⅛ */(byte[] abyte, int i, int j, char[] achar, int k) {
      return this.spr_u25A9__u215B_/* $VF was: spr▩⅛ */().spr_u2533__u215C_/* $VF was: spr┳⅜ */(abyte, i, j, achar, k, true);
   }
}
