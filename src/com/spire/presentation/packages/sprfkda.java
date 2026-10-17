package com.spire.presentation.packages;

public class sprfkda extends sprhzca {
   private sprhdda spr_u201D_ = sprhdda.spr_u224B_;
   private boolean spr_u2031_ = false;

   @Override
   public int spr_u2539__u215B_/* $VF was: spr┹⅛ */(char[] achar, int i, int j, byte[] abyte, int k, boolean l) {
      if (achar == null) {
         throw new sprkyja(sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("z3x)j"));
      }

      if (abyte == null) {
         throw new sprkyja(sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\b0\u00147"));
      }

      if (i >= 0 && i <= achar.length) {
         if (j >= 0 && j <= achar.length - i) {
            if (k >= 0 && k <= abyte.length) {
               int i1 = i + j;
               int j1 = k;

               int k1;
               for (int k4 = k1 = i; k4 < i1; j--) {
                  char c0;
                  byte[] abyte1;
                  if ((abyte1 = this.spr_u251F__u215B_/* $VF was: spr┟⅛ */(c0 = achar[k1])).length == 2) {
                     if (c0 == '~') {
                        if (this.spr_u2031_) {
                           abyte[k++] = 126;
                           abyte[k++] = 125;
                           this.spr_u2031_ = false;
                        }

                        byte[] abyte4 = abyte1;
                        int k2 = abyte1.length;

                        int i3;
                        for (int l3 = i3 = 0; l3 < k2; l3 = i3) {
                           byte b2 = abyte4[i3];
                           int j4 = k++;
                           i3++;
                           abyte[j4] = b2;
                        }
                     } else {
                        if (!this.spr_u2031_) {
                           abyte[k++] = 126;
                           abyte[k++] = 123;
                           this.spr_u2031_ = true;
                        }

                        byte[] abyte3 = abyte1;
                        int j2 = abyte1.length;

                        int l2;
                        for (int k3 = l2 = 0; k3 < j2; k3 = l2) {
                           byte b1 = abyte3[l2];
                           int i4 = k++;
                           l2++;
                           abyte[i4] = b1;
                        }
                     }
                  } else {
                     if (this.spr_u2031_) {
                        abyte[k++] = 126;
                        abyte[k++] = 125;
                        this.spr_u2031_ = false;
                     }

                     byte[] abyte2 = abyte1;
                     int l1 = abyte1.length;

                     int i2;
                     for (int j3 = i2 = 0; j3 < l1; j3 = i2) {
                        byte b0 = abyte2[i2];
                        int l4 = k++;
                        i2++;
                        abyte[l4] = b0;
                     }
                  }

                  k4 = ++k1;
               }

               if (l) {
                  if (this.spr_u2031_) {
                     abyte[k++] = 126;
                     abyte[k++] = 125;
                  }

                  this.spr_u2504_/* $VF was: spr┄ */();
               }

               return k - j1;
            } else {
               throw new sprawja(sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\"m>P5}>a"));
            }
         } else {
            throw new sprawja(sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u0019%\u0003\u0007\u001e1\u001f0"));
         }
      } else {
         throw new sprawja(sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("z3x)P5}>a"));
      }
   }

   @Override
   public int spr_u2509__u215C_/* $VF was: spr┉⅜ */(char[] achar, int i, int j, boolean k) {
      byte[] abyte1 = new byte[j * 4 + 6];
      boolean flag = true;
      byte[] abyte = abyte1;
      return this.spr_u2539__u215B_/* $VF was: spr┹⅛ */(achar, i, j, abyte, 0, (boolean)k);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      super.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2031_ = false;
   }

   private byte[] spr_u251F__u215B_(char arg0) {
      com.spire.presentation.packages.sprhdda recoveredValue0 = ((com.spire.presentation.packages.sprfkda)(this)).spr_u201D_;
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprhdda)(recoveredValue0)).spr_u2020_;
      int recoveredValue2 = (arg0 * 2);
      byte recoveredValue3 = recoveredValue1[recoveredValue2];
      byte recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprhdda recoveredValue5 = ((com.spire.presentation.packages.sprfkda)(this)).spr_u201D_;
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
