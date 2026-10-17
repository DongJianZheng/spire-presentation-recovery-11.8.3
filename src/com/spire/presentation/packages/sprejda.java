package com.spire.presentation.packages;

public class sprejda extends sprndda {
   public byte spr_u203C_;
   public boolean spr_u201D_;
   private sprhdda spr_u2031_ = sprhdda.spr_u2030_;

   @Override
   public int spr_u2157__u215B_/* $VF was: spr⅗⅛ */(byte[] abyte, int i, int j, char[] achar, int k) {
      return this.spr_u2533__u215C_/* $VF was: spr┳⅜ */(abyte, i, j, achar, k, false);
   }

   @Override
   public int spr_u2533__u215C_/* $VF was: spr┳⅜ */(byte[] abyte, int i, int j, char[] achar, int k, boolean l) {
      if (abyte == null) {
         throw new sprkyja(sprthaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("+A=]:"));
      }

      if (achar == null) {
         throw new sprkyja(sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u0011A\u000bS"));
      }

      if (i >= 0 && i <= abyte.length) {
         if (j >= 0 && i + j <= abyte.length) {
            if (k >= 0 && k <= achar.length) {
               int i1 = k;

               while (j-- > 0) {
                  byte b0 = abyte[i];
                  i++;
                  if (this.spr_u201D_) {
                     achar[k++] = this.spr_u2523__u215B_/* $VF was: spr┣⅛ */(this.spr_u203C_, b0);
                     this.spr_u201D_ = false;
                  } else if ((b0 & 255) > 128 && (b0 & 255) < 255) {
                     this.spr_u201D_ = true;
                     this.spr_u203C_ = b0;
                  } else {
                     int j1 = k;
                     char c0 = this.spr_u322F__u20E0__u215B_/* $VF was: spr㈯⃠⅛ */(b0);
                     k++;
                     achar[j1] = c0;
                  }
               }

               if (l) {
                  if (this.spr_u201D_) {
                     achar[k++] = '?';
                  }

                  this.spr_u2504_/* $VF was: spr┄ */();
               }

               return k - i1;
            } else {
               throw new sprawja(sprthaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("*P(J\u0000V-]1"));
            }
         } else {
            throw new sprawja(sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0000T\u001cc\u0016U\u0017T"));
         }
      } else {
         throw new sprawja(sprthaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("+A=]\u0000V-]1"));
      }
   }

   @Override
   public int spr_u2538__u2019_/* $VF was: spr┸’ */(byte[] abyte, int i, int j, boolean k) {
      if (abyte == null) {
         throw new sprkyja(sprepaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0000T\u001cS"));
      }

      if (i >= 0 && i <= abyte.length) {
         if (j >= 0 && j <= abyte.length - i) {
            char[] achar1 = new char[j];
            boolean flag = true;
            char[] achar = achar1;
            return this.spr_u2533__u215C_/* $VF was: spr┳⅜ */(abyte, i, j, achar, 0, (boolean)k);
         } else {
            throw new sprawja("count");
         }
      } else {
         throw new sprawja("index");
      }
   }

   public sprejda() {
      this.spr_u201D_ = false;
   }

   @Override
   public int spr_u2509__u2019_/* $VF was: spr┉’ */(byte[] abyte, int i, int j) {
      return this.spr_u2538__u2019_/* $VF was: spr┸’ */(abyte, i, j, false);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      super.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201D_ = false;
   }

   private char spr_u322F__u20E0__u215B_(byte arg0) {
      int recoveredValue0 = (arg0 & 255);
      if (recoveredValue0 >= 128) {
         int recoveredValue1 = (arg0 & 255);
         if (recoveredValue1 != 128) {
            int recoveredValue2 = (arg0 & 255);
            if (recoveredValue2 != 255) {
               return (char)((char)63);
            } else {
               return (char)((char)63733);
            }
         } else {
            return (char)((char)8364);
         }
      } else {
         int recoveredValue3 = (arg0 & 255);
         char recoveredValue4 = (char)(recoveredValue3);
         return (char)(recoveredValue4);
      }
   }

   private char spr_u2523__u215B_(byte arg0, byte arg1) {
      int recoveredValue0 = (arg0 & 255);
      int recoveredValue1 = (recoveredValue0 << 8);
      int recoveredValue2 = (arg1 & 255);
      int recoveredValue3 = (recoveredValue1 | recoveredValue2);
      int recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprhdda recoveredValue5 = ((com.spire.presentation.packages.sprejda)(this)).spr_u2031_;
      int[] recoveredValue6 = ((com.spire.presentation.packages.sprhdda)(recoveredValue5)).spr_u2042_;
      int recoveredValue7 = recoveredValue6[recoveredValue4];
      char recoveredValue8 = (char)(recoveredValue7);
      return (char)(recoveredValue8);
   }
}
