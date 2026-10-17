package com.spire.presentation.packages;

public class sprcnda extends sprhzca {
   private sprhdda spr_u2031_ = sprhdda.spr_u00AC_;

   @Override
   public int spr_u2539__u215B_/* $VF was: spr┹⅛ */(char[] achar, int i, int j, byte[] abyte, int k, boolean l) {
      if (achar == null) {
         throw new sprkyja(sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015,\u00176\u0005"));
      }

      if (abyte == null) {
         throw new sprkyja(sprhno.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016<\u0000 \u0007"));
      }

      if (i >= 0 && i <= achar.length) {
         if (j >= 0 && j <= achar.length - i) {
            if (k >= 0 && k <= abyte.length) {
               int i1 = i + j;
               int j1 = k;

               int k1;
               for (int k2 = k1 = i; k2 < i1; j--) {
                  byte[] abyte1;
                  int l1 = (abyte1 = this.spr_u251F__u215B_/* $VF was: spr┟⅛ */(achar[k1])).length;

                  int i2;
                  for (int j2 = i2 = 0; j2 < l1; j2 = i2) {
                     byte b0 = abyte1[i2];
                     int l2 = k++;
                     i2++;
                     abyte[l2] = b0;
                  }

                  k2 = ++k1;
               }

               if (l) {
                  this.spr_u2504_/* $VF was: spr┄ */();
               }

               return k - j1;
            } else {
               throw new sprawja(sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014=\u0002!?*\u0012!\u000e"));
            }
         } else {
            throw new sprawja(sprhno.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017-\u001577*\u0001+\u0000"));
         }
      } else {
         throw new sprawja(sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015,\u00176?*\u0012!\u000e"));
      }
   }

   @Override
   public int spr_u2509__u215C_/* $VF was: spr┉⅜ */(char[] achar, int i, int j, boolean k) {
      byte[] abyte1 = new byte[j * 2 + 2];
      boolean flag = true;
      byte[] abyte = abyte1;
      return this.spr_u2539__u215B_/* $VF was: spr┹⅛ */(achar, i, j, abyte, 0, (boolean)k);
   }

   private byte[] spr_u251F__u215B_(char arg0) {
      com.spire.presentation.packages.sprhdda recoveredValue0 = ((com.spire.presentation.packages.sprcnda)(this)).spr_u2031_;
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprhdda)(recoveredValue0)).spr_u2020_;
      int recoveredValue2 = (arg0 * 2);
      byte recoveredValue3 = recoveredValue1[recoveredValue2];
      byte recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprhdda recoveredValue5 = ((com.spire.presentation.packages.sprcnda)(this)).spr_u2031_;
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
