package com.spire.presentation.packages;

public abstract class sprkxca extends sprszca {
   public static byte[] spr_u203C_;
   public static byte[] spr_u201D_;
   public static byte[] spr_u2031_;

   public abstract byte spr_u2444__u215C_/* $VF was: spr⑄⅜ */(char c0);

   @Override
   public int spr_u2018__u215C_/* $VF was: spr‘⅜ */(char[] achar, int i, int j) {
      if (achar == null) {
         throw new sprkyja(sprhyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n8\b\"\u001a"));
      }

      if (i >= 0 && i <= achar.length) {
         if (j >= 0 && j <= achar.length - i) {
            return Math.min(achar.length - i, j);
         } else {
            throw new sprawja(sprhyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n8\b\"*?\u001c>\u001d"));
         }
      } else {
         throw new sprawja(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("&b$x\fd!o="));
      }
   }

   @Override
   public int spr_u2157__u215B_/* $VF was: spr⅗⅛ */(byte[] abyte, int i, int j, char[] achar, int k) {
      if (abyte == null) {
         throw new sprkyja(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("'s1o6"));
      }

      if (achar == null) {
         throw new sprkyja(sprhyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n8\b\"\u001a"));
      }

      if (i >= 0 && i <= abyte.length) {
         if (j < 0 || j > abyte.length - i) {
            throw new sprawja(sprhyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b)\u001d5*?\u001c>\u001d"));
         }

         if (k < 0 || k > achar.length) {
            throw new sprawja(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("&b$x\fd!o="));
         }

         if (achar.length - k < j) {
            throw new sprquha(sprhyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n8\b\" >\r5\u0011"));
         }

         int l;
         int i1 = l = j;

         while (true) {
            l--;
            if (i1 <= 0) {
               return j;
            }

            int j1 = k++;
            char c0 = this.spr_u252E__u215B_/* $VF was: spr┮⅛ */(abyte[i]);
            i++;
            achar[j1] = c0;
            i1 = l;
         }
      } else {
         throw new sprawja(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("'s1o\fd!o="));
      }
   }

   @Override
   public int spr_u2509__u2019_/* $VF was: spr┉’ */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new sprkyja(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("'s1o6"));
      }

      if (i >= 0 && i <= abyte.length) {
         if (j >= 0 && j <= abyte.length - i) {
            return j;
         } else {
            throw new sprawja("count");
         }
      } else {
         throw new sprawja("index");
      }
   }

   @Override
   public int spr_u2555__u215C_/* $VF was: spr╕⅜ */(char[] achar, int i, int j, byte[] abyte, int k) {
      if (achar == null) {
         throw new sprkyja(sprhyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n8\b\"\u001a"));
      }

      if (abyte == null) {
         throw new sprkyja(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("'s1o6"));
      }

      if (i >= 0 && i <= achar.length) {
         if (j < 0 || j > achar.length - i) {
            throw new sprawja(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("&b$x\u0006e0d1"));
         }

         if (k < 0 || k > abyte.length) {
            throw new sprawja(sprhyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b)\u001d5 >\r5\u0011"));
         }

         if (abyte.length - k < j) {
            throw new sprquha(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("'s1o\fd!o="));
         }

         int l;
         int i1 = l = j;

         while (true) {
            l--;
            if (i1 <= 0) {
               return j;
            }

            int j1 = k++;
            byte b0 = this.spr_u2444__u215C_/* $VF was: spr⑄⅜ */(achar[i]);
            i++;
            abyte[j1] = b0;
            i1 = l;
         }
      } else {
         throw new sprawja(sprhyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n8\b\" >\r5\u0011"));
      }
   }

   @Override
   public int spr_u2503__u2018_/* $VF was: spr┃‘ */(int i) {
      if (i < 0) {
         throw new sprawja(sprhyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b)\u001d5*?\u001c>\u001d"));
      } else {
         return i;
      }
   }

   @Override
   public int spr_u21A1__u215B_/* $VF was: spr↡⅛ */(int i) {
      if (i < 0) {
         throw new sprawja(sprrmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("&b$x\u0006e0d1"));
      } else {
         return i + 1;
      }
   }

   public abstract char spr_u252E__u215B_/* $VF was: spr┮⅛ */(byte b0);

   @Override
   public boolean spr_u2242__u215C_/* $VF was: spr≂⅜ */(int i) {
      if (i != 1) {
         return false;
      }

      if (spr_u2031_ == null) {
         byte[] abyte2 = new byte[8192];
         boolean flag1 = true;
         spr_u2031_ = abyte2;
      }

      if (spr_u203C_ == null) {
         byte[] abyte = new byte[8192];
         boolean flag = true;
         spr_u203C_ = abyte;
      }

      if (spr_u201D_ == null) {
         byte[] abyte1 = new byte[256];
         byte b1 = 1;
         spr_u201D_ = abyte1;
         int j;
         synchronized (spr_u201D_) {
            for (int k = j = 0; k < 256; k = j) {
               int l = j;
               b1 = (byte)j;
               j++;
               spr_u201D_[l] = b1;
            }
         }
      }

      byte b0 = (byte)(1 << this.spr_u2533__u2506_/* $VF was: spr┳┆ */() % 8);
      if ((spr_u203C_[this.spr_u2533__u2506_/* $VF was: spr┳┆ */() / 8] & b0) == 0) {
         sprszca sprszca = (sprszca)this.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
         sprszca.spr_u2526__u215C_/* $VF was: spr┦⅜ */(new sprzaia(""));
         String s = sprszca.spr_u2532__u2518_/* $VF was: spr┲┘ */(spr_u201D_);
         spr_u203C_[this.spr_u2533__u2506_/* $VF was: spr┳┆ */() / 8] |= b0;
      }

      return (spr_u2031_[this.spr_u2533__u2506_/* $VF was: spr┳┆ */() / 8] & b0) == 0;
   }

   @Override
   public boolean spr_u224C__u215C_/* $VF was: spr≌⅜ */() {
      return true;
   }

   public sprkxca(int i) {
      super(i);
   }
}
