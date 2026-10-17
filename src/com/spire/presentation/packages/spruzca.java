package com.spire.presentation.packages;

public abstract class spruzca extends sprszca {
   @Override
   public int spr_u2018__u215C_/* $VF was: spr‘⅜ */(char[] achar, int i, int j) {
      if (achar == null) {
         throw new sprkyja(sprnvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("-)/3="));
      }

      if (i >= 0 && i <= achar.length) {
         if (j >= 0 && i + j <= achar.length) {
            int k = 0;
            sprhdda sprhdda = this.spr_u246B__u215C_/* $VF was: spr⑫⅜ */();

            while (j-- > 0) {
               char c0 = achar[i];
               i++;
               if (sprhdda.spr_u2020_[c0 * 2] == 0) {
                  k++;
               } else {
                  k += 2;
               }
            }

            return k;
         } else {
            throw new sprawja("count");
         }
      } else {
         throw new sprawja("index");
      }
   }

   public spruzca(int i) {
      super(i);
   }

   @Override
   public int spr_u2509__u2019_/* $VF was: spr┉’ */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new sprkyja(spryffa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fo\ts\u000e"));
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
   public int spr_u2555__u215C_/* $VF was: spr╕⅜ */(char[] achar, int i, int j, byte[] abyte, int k) {
      int l = i + j;
      sprhdda sprhdda = this.spr_u246B__u215C_/* $VF was: spr⑫⅜ */();
      int i1 = k;

      int j1;
      for (int l1 = j1 = i; l1 < l; l1 = j1) {
         char c0 = achar[j1];
         byte b0 = sprhdda.spr_u2020_[c0 * 2];
         byte b1 = sprhdda.spr_u2020_[c0 * 2 + 1];
         if (b0 != 0) {
            abyte[k++] = b0;
         }

         int k1 = k++;
         j1++;
         abyte[k1] = b1;
         j--;
      }

      return k - i1;
   }

   @Override
   public int spr_u2157__u215B_/* $VF was: spr⅗⅛ */(byte[] abyte, int i, int j, char[] achar, int k) {
      if (abyte == null) {
         throw new sprkyja(sprnvz.spr_u2156__u201C_/* $VF was: spr⅖“ */(",8:$="));
      }

      if (achar == null) {
         throw new sprkyja(spryffa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e~\u001cd\u000e"));
      }

      if (i >= 0 && i <= abyte.length) {
         if (j >= 0 && i + j <= abyte.length) {
            if (k >= 0 && k <= achar.length) {
               boolean flag = false;
               byte b0 = 0;
               byte b1 = 0;
               int l = 0;

               int i1;
               for (int i2 = i1 = i; i2 < i + j; i2 = ++i1) {
                  if (flag) {
                     b1 = abyte[i1];
                     int j1 = (b0 & 255) << 8 | b1 & 255;
                     int j2 = k++;
                     char c2 = (char)this.spr_u246B__u215C_/* $VF was: spr⑫⅜ */().spr_u2042_[j1];
                     l++;
                     achar[j2] = c2;
                     flag = false;
                  } else {
                     b0 = abyte[i1];
                     if (this.spr_u257F__u215B_/* $VF was: spr╿⅛ */()[b0 & 0xFF]) {
                        flag = true;
                     } else {
                        int k1 = k++;
                        char c0 = (char)this.spr_u246B__u215C_/* $VF was: spr⑫⅜ */().spr_u2042_[b0 & 0xFF];
                        l++;
                        achar[k1] = c0;
                     }
                  }
               }

               if (flag) {
                  int l1 = k++;
                  char c1 = (char)this.spr_u246B__u215C_/* $VF was: spr⑫⅜ */().spr_u2042_[b0 & 0xFF];
                  l++;
                  achar[l1] = c1;
               }

               return l;
            } else {
               throw new sprawja(sprnvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("-)/3\u0007/*$6"));
            }
         } else {
            throw new sprawja(spryffa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fo\ts>y\bx\t"));
         }
      } else {
         throw new sprawja(sprnvz.spr_u2156__u201C_/* $VF was: spr⅖“ */(",8:$\u0007/*$6"));
      }
   }

   public abstract boolean[] spr_u257F__u215B_/* $VF was: spr╿⅛ */();

   public abstract sprhdda spr_u246B__u215C_/* $VF was: spr⑫⅜ */();

   @Override
   public int spr_u2503__u2018_/* $VF was: spr┃‘ */(int i) {
      if (i < 0) {
         throw new sprawja(spryffa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fo\ts>y\bx\t"));
      } else {
         return i;
      }
   }

   @Override
   public int spr_u21A1__u215B_/* $VF was: spr↡⅛ */(int i) {
      if (i < 0) {
         throw new sprawja(sprnvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("-)/3\r.;/:"));
      } else {
         return i * 2;
      }
   }
}
