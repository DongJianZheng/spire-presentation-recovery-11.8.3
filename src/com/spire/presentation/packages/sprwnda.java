package com.spire.presentation.packages;

public class sprwnda extends sprytca {
   @Override
   public int spr_u21A1__u215B_/* $VF was: spr↡⅛ */(int i) {
      long j = i + 1L;
      if (this.spr_u201D_.spr_u2155__u2515_/* $VF was: spr⅕┕ */() > 1) {
         j *= this.spr_u201D_.spr_u2155__u2515_/* $VF was: spr⅕┕ */();
      }

      if ((j = j * 4L) > 2147483647L) {
         throw new sprawja(
            sprmvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("G)E3g.Q/P"),
            sprjuaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0003\u0001%\u0006/\u0016,\u0007\r\u00066<$!#\u001d%\u0016\u001d4'\u0007\u0000\n6\u0016\u0001\u001c7\u001d6<4\u00160\u0015.\u001c5"
            )
         );
      } else {
         return (int)j;
      }
   }

   @Override
   public void spr_u233B__u215A_/* $VF was: spr⌻⅚ */(sprtuca sprtuca, char i) {
      if (i >= 0 && i <= 127) {
         this.spr_u2446__u215C_/* $VF was: spr⑆⅜ */(sprtuca, (char)i);
      } else if (i > 42182 && i < 57344) {
         if (i >= 42183 && i <= 55295) {
            int j1 = i - 21827;
            this.spr_u2541__u215B_/* $VF was: spr╁⅛ */(sprtuca, j1);
         }
      } else {
         int j;
         if ((j = this.spr_u251B__u215B_/* $VF was: spr┛⅛ */((char)i)) == 65533) {
            this.spr_u2518__u215B_/* $VF was: spr┘⅛ */(sprtuca, (char)i, sprtuca.spr_u2020_ - 1);
         }

         int k = (j & 0xFF00) >> 8;
         int l = j & 0xFF;
         if (k > 128) {
            this.spr_u2590__u215B_/* $VF was: spr▐⅛ */(sprtuca, k, l);
         } else {
            int i1 = (k - 32) * 256 + l;
            sprwnda sprwnda;
            if (i >= 57344 && i < 63744) {
               i1 += 33469;
               sprwnda = this;
            } else {
               if (i >= 63744) {
                  i1 += 37801;
               }

               sprwnda = this;
            }

            sprwnda.spr_u2541__u215B_/* $VF was: spr╁⅛ */(sprtuca, i1);
         }
      }
   }

   public sprwnda(sprwko sprwko) {
      super(sprwko);
   }

   @Override
   public void spr_u250C__u215C_/* $VF was: spr┌⅜ */(sprtuca sprtuca, char i, char j) {
      int k = Character.toCodePoint((char)i, (char)j) + 123464;
      this.spr_u2541__u215B_/* $VF was: spr╁⅛ */(sprtuca, k);
   }

   @Override
   public void spr_u203C__u215C_/* $VF was: spr‼⅜ */(sprtuca sprtuca, int i) {
      if (sprmbka.spr_u2109__u252A_/* $VF was: spr℉┪ */((char)i)) {
         this.spr_u2520__u215A_/* $VF was: spr┠⅚ */(sprtuca, (char)i);
      } else {
         this.spr_u233B__u215A_/* $VF was: spr⌻⅚ */(sprtuca, (char)i);
      }
   }

   private void spr_u2541__u215B_(com.spire.presentation.packages.sprtuca arg0, int arg1) {
      int recoveredValue0 = (arg1 % 10);
      int recoveredValue1 = (recoveredValue0 + 48);
      byte recoveredValue2 = (byte)(recoveredValue1);
      byte recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (arg1 / 10);
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (recoveredValue4 % 126);
      int recoveredValue7 = (recoveredValue6 + 129);
      byte recoveredValue8 = (byte)(recoveredValue7);
      byte recoveredValue9 = recoveredValue8;
      int recoveredValue10 = (recoveredValue5 / 126);
      int recoveredValue11 = recoveredValue10;
      int recoveredValue12 = (recoveredValue10 % 10);
      int recoveredValue13 = (recoveredValue12 + 48);
      byte recoveredValue14 = (byte)(recoveredValue13);
      byte recoveredValue15 = recoveredValue14;
      int recoveredValue16 = (recoveredValue11 / 10);
      int recoveredValue17 = (recoveredValue16 + 129);
      byte recoveredValue18 = (byte)(recoveredValue17);
      byte recoveredValue19 = recoveredValue18;
      ((com.spire.presentation.packages.sprtuca)(arg0)).spr_u25A0__u215B_((byte)(recoveredValue19));
      ((com.spire.presentation.packages.sprtuca)(arg0)).spr_u25A0__u215B_((byte)(recoveredValue15));
      ((com.spire.presentation.packages.sprtuca)(arg0)).spr_u25A0__u215B_((byte)(recoveredValue9));
      ((com.spire.presentation.packages.sprtuca)(arg0)).spr_u25A0__u215B_((byte)(recoveredValue3));
      return;
   }

   private void spr_u2590__u215B_(com.spire.presentation.packages.sprtuca arg0, int arg1, int arg2) {
      byte recoveredValue0 = (byte)(arg1);
      ((com.spire.presentation.packages.sprtuca)(arg0)).spr_u25A0__u215B_((byte)(recoveredValue0));
      byte recoveredValue2 = (byte)(arg2);
      ((com.spire.presentation.packages.sprtuca)(arg0)).spr_u25A0__u215B_((byte)(recoveredValue2));
      return;
   }

   private void spr_u2446__u215C_(com.spire.presentation.packages.sprtuca arg0, char arg1) {
      byte recoveredValue0 = (byte)(arg1);
      ((com.spire.presentation.packages.sprtuca)(arg0)).spr_u25A0__u215B_((byte)(recoveredValue0));
      return;
   }

   private int spr_u251B__u215B_(char arg0) {
      short[] recoveredValue0 = com.spire.presentation.packages.sprsyca.spr_u2019_;
      short[] recoveredValue1 = recoveredValue0;
      java.lang.String[] recoveredValue2 = com.spire.presentation.packages.sprsyca.spr_u2046_;
      int recoveredValue3 = (arg0 & 65280);
      int recoveredValue4 = (recoveredValue3 >> 8);
      short recoveredValue5 = recoveredValue1[recoveredValue4];
      int recoveredValue6 = (recoveredValue5 << 8);
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = (recoveredValue6 >> 12);
      java.lang.String recoveredValue9 = recoveredValue2[recoveredValue8];
      int recoveredValue10 = (recoveredValue7 & 4095);
      int recoveredValue11 = (arg0 & 255);
      int recoveredValue12 = (recoveredValue10 + recoveredValue11);
      char recoveredValue13 = ((java.lang.String)(recoveredValue9)).charAt((int)(recoveredValue12));
      return (int)(recoveredValue13);
   }
}
