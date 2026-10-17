package com.spire.presentation.packages;

public class sprngda extends sprhzca {
   private boolean spr_u203C_;
   private sprhdda spr_u201D_;
   private boolean spr_u2031_ = true;

   @Override
   public int spr_u2539__u215B_/* $VF was: spr┹⅛ */(char[] achar, int i, int j, byte[] abyte, int k, boolean l) {
      if (achar == null) {
         throw new sprkyja(sprcmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("p2r(`"));
      }

      if (abyte == null) {
         throw new sprkyja(sprmln.spr_u2156__u201C_/* $VF was: spr⅖“ */(">{(g/"));
      }

      if (i >= 0 && i <= achar.length) {
         if (j >= 0 && j <= achar.length - i) {
            if (k >= 0 && k <= abyte.length) {
               int i1 = i + j;
               int j1 = k;

               int k1;
               for (int l1 = k1 = i; l1 < i1; j--) {
                  byte[] abyte1;
                  if ((abyte1 = this.spr_u251F__u215B_/* $VF was: spr┟⅛ */(achar[k1])).length == 2) {
                     if (this.spr_u2031_) {
                        if (this.spr_u203C_) {
                           abyte[k++] = 27;
                           abyte[k++] = 36;
                           abyte[k++] = 41;
                           abyte[k++] = 67;
                           this.spr_u203C_ = false;
                        }

                        abyte[k++] = 14;
                        this.spr_u2031_ = false;
                     }

                     abyte[k++] = abyte1[0];
                     abyte[k++] = abyte1[1];
                  } else {
                     if (!this.spr_u2031_) {
                        abyte[k++] = 15;
                        this.spr_u2031_ = true;
                     }

                     abyte[k++] = abyte1[0];
                  }

                  l1 = ++k1;
               }

               if (l) {
                  this.spr_u203C_ = true;
                  if (!this.spr_u2031_) {
                     abyte[k++] = 15;
                     this.spr_u2031_ = true;
                  }
               }

               return k - j1;
            } else {
               throw new sprawja(sprcmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("q#g?Z4w?k"));
            }
         } else {
            throw new sprawja(sprmln.spr_u2156__u201C_/* $VF was: spr⅖“ */("?j=p\u001fm)l("));
         }
      } else {
         throw new sprawja(sprcmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("p2r(Z4w?k"));
      }
   }

   public sprngda() {
      this.spr_u203C_ = true;
      this.spr_u201D_ = sprhdda.spr_u2023_;
   }

   @Override
   public int spr_u2509__u215C_/* $VF was: spr┉⅜ */(char[] achar, int i, int j, boolean k) {
      byte[] abyte1 = new byte[j * 3 + 8];
      boolean flag = true;
      byte[] abyte = abyte1;
      return this.spr_u2539__u215B_/* $VF was: spr┹⅛ */(achar, i, j, abyte, 0, (boolean)k);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      super.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_ = true;
      this.spr_u2031_ = true;
   }

   private byte[] spr_u251F__u215B_(char arg0) {
      com.spire.presentation.packages.sprhdda recoveredValue0 = ((com.spire.presentation.packages.sprngda)(this)).spr_u201D_;
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprhdda)(recoveredValue0)).spr_u2020_;
      int recoveredValue2 = (arg0 * 2);
      byte recoveredValue3 = recoveredValue1[recoveredValue2];
      byte recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprhdda recoveredValue5 = ((com.spire.presentation.packages.sprngda)(this)).spr_u201D_;
      byte[] recoveredValue6 = ((com.spire.presentation.packages.sprhdda)(recoveredValue5)).spr_u2020_;
      int recoveredValue7 = (arg0 * 2);
      int recoveredValue8 = (recoveredValue7 + 1);
      byte recoveredValue9 = recoveredValue6[recoveredValue8];
      byte recoveredValue10 = recoveredValue9;
      if (recoveredValue4 == 0) {
         byte[] recoveredValue11 = new byte[1];
         recoveredValue11[0] = recoveredValue10;
         return (byte[])(recoveredValue11);
      } else {
         byte[] recoveredValue12 = new byte[2];
         recoveredValue12[0] = recoveredValue4;
         recoveredValue12[1] = recoveredValue10;
         return (byte[])(recoveredValue12);
      }
   }
}
