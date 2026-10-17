package com.spire.presentation.packages;

public class sprmoda extends sprszca {
   @Override
   public byte[] spr_u2506__u215B_/* $VF was: spr┆⅛ */(char[] achar, int i, int j) {
      if (achar == null) {
         throw new sprkyja(sprzeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t`\u000bz\u0019"));
      }

      if (i >= 0 && i <= achar.length) {
         if (j >= 0 && j <= achar.length - i) {
            byte[] abyte2 = new byte[j * 6];
            boolean flag = true;
            byte[] abyte = abyte2;
            int k;
            abyte2 = new byte[k = this.spr_u2555__u215C_/* $VF was: spr╕⅜ */(achar, i, j, abyte, 0)];
            flag = true;
            byte[] abyte1 = abyte2;
            System.arraycopy(abyte, 0, abyte1, 0, k);
            return abyte1;
         } else {
            throw new sprawja(sprzeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t`\u000bz)g\u001ff\u001e"));
         }
      } else {
         throw new sprawja(sprzuo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r8\u000f\"'>\n5\u0016"));
      }
   }

   @Override
   public int spr_u2503__u2018_/* $VF was: spr┃‘ */(int i) {
      if (i < 0) {
         throw new sprawja(sprzuo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f)\u001a5-?\u001b>\u001apRp^"));
      } else {
         return i + 1;
      }
   }

   @Override
   public int spr_u2509__u2019_/* $VF was: spr┉’ */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new sprkyja(sprzeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bq\u001em\u0019"));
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

   public sprmoda(int i) {
      super(i);
   }

   @Override
   public int spr_u2018__u215C_/* $VF was: spr‘⅜ */(char[] achar, int i, int j) {
      if (achar == null) {
         throw new sprkyja(sprzuo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r8\u000f\"\u001d"));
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
   public int spr_u2555__u215C_/* $VF was: spr╕⅜ */(char[] achar, int i, int j, byte[] abyte, int k) {
      return this.spr_u25A1__u215B_/* $VF was: spr□⅛ */().spr_u2539__u215B_/* $VF was: spr┹⅛ */(achar, i, j, abyte, k, true);
   }

   @Override
   public int spr_u21A1__u215B_/* $VF was: spr↡⅛ */(int i) {
      if (i < 0) {
         throw new sprawja(sprzeo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bq\u001em)g\u001ff\u001e(V(Z"));
      } else {
         return (i + 1) * 4;
      }
   }

   @Override
   public int spr_u2157__u215B_/* $VF was: spr⅗⅛ */(byte[] abyte, int i, int j, char[] achar, int k) {
      return this.spr_u25A9__u215B_/* $VF was: spr▩⅛ */().spr_u2533__u215C_/* $VF was: spr┳⅜ */(abyte, i, j, achar, k, true);
   }

   @Override
   public byte[] spr_u2544__u215C_/* $VF was: spr╄⅜ */(char[] achar) {
      if (achar == null) {
         throw new sprkyja(sprzuo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r8\u000f\"\u001d"));
      }

      byte[] abyte2 = new byte[achar.length * 6];
      boolean flag = true;
      byte[] abyte = abyte2;
      int i;
      abyte2 = new byte[i = this.spr_u2555__u215C_/* $VF was: spr╕⅜ */(achar, 0, achar.length, abyte, 0)];
      flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, 0, abyte1, 0, i);
      return abyte1;
   }
}
