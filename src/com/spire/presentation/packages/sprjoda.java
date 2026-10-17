package com.spire.presentation.packages;

public class sprjoda extends sprndda {
   public byte spr_u203C_;
   private sprhdda spr_u201D_ = sprhdda.spr_u00AC_;
   public boolean spr_u2031_ = false;

   @Override
   public int spr_u2509__u2019_/* $VF was: spr┉’ */(byte[] abyte, int i, int j) {
      return this.spr_u2538__u2019_/* $VF was: spr┸’ */(abyte, i, j, false);
   }

   @Override
   public int spr_u2533__u215C_/* $VF was: spr┳⅜ */(byte[] abyte, int i, int j, char[] achar, int k, boolean l) {
      if (abyte == null) {
         throw new sprkyja(sprueaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("k5})z"));
      }

      if (achar == null) {
         throw new sprkyja(sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("062, "));
      }

      if (i >= 0 && i <= abyte.length) {
         if (j >= 0 && i + j <= abyte.length) {
            if (k >= 0 && k <= achar.length) {
               int i1 = k;

               while (j-- > 0) {
                  byte b0 = abyte[i];
                  i++;
                  if (this.spr_u2031_) {
                     achar[k++] = this.spr_u2523__u215B_/* $VF was: spr┣⅛ */(this.spr_u203C_, b0);
                     this.spr_u2031_ = false;
                  } else if (((b0 & 255) <= 160 || (b0 & 255) >= 255) && (b0 & 255) != 142) {
                     int j1 = k;
                     char c0 = this.spr_u322F__u20E0__u215B_/* $VF was: spr㈯⃠⅛ */(b0);
                     k++;
                     achar[j1] = c0;
                  } else {
                     this.spr_u2031_ = true;
                     this.spr_u203C_ = b0;
                  }
               }

               if (l) {
                  if (this.spr_u2031_) {
                     achar[k++] = 12539;
                  }

                  this.spr_u2504_/* $VF was: spr┄ */();
               }

               return k - i1;
            } else {
               throw new sprawja(sprueaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("j$h>@\"m)q"));
            }
         } else {
            throw new sprawja(sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("1'';\u00101&0'"));
         }
      } else {
         throw new sprawja(sprueaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("k5})@\"m)q"));
      }
   }

   @Override
   public int spr_u2157__u215B_/* $VF was: spr⅗⅛ */(byte[] abyte, int i, int j, char[] achar, int k) {
      return this.spr_u2533__u215C_/* $VF was: spr┳⅜ */(abyte, i, j, achar, k, false);
   }

   @Override
   public int spr_u2538__u2019_/* $VF was: spr┸’ */(byte[] abyte, int i, int j, boolean k) {
      if (abyte == null) {
         throw new sprkyja(sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("1''; "));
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

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      super.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2031_ = false;
   }

   private char spr_u322F__u20E0__u215B_(byte arg0) {
      int recoveredValue0 = (arg0 & 255);
      if (recoveredValue0 > 128) {
         int recoveredValue1 = (arg0 & 255);
         if (recoveredValue1 != 160) {
            int recoveredValue2 = (arg0 & 255);
            if (recoveredValue2 != 255) {
               return (char)((char)12539);
            } else {
               return (char)((char)63731);
            }
         } else {
            return (char)((char)63728);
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
      com.spire.presentation.packages.sprhdda recoveredValue5 = ((com.spire.presentation.packages.sprjoda)(this)).spr_u201D_;
      int[] recoveredValue6 = ((com.spire.presentation.packages.sprhdda)(recoveredValue5)).spr_u2042_;
      int recoveredValue7 = recoveredValue6[recoveredValue4];
      char recoveredValue8 = (char)(recoveredValue7);
      return (char)(recoveredValue8);
   }
}
