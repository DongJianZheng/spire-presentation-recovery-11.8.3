package com.spire.presentation.packages;

@sprtea
public class spraio extends sprcgo {
   @Override
   public int spr_u2505__u2515_/* $VF was: spr┅┕ */(int i) {
      return 1;
   }

   @Override
   public String spr_u2532__u2518_/* $VF was: spr┲┘ */(byte[] abyte) {
      StringBuilder stringbuilder = new StringBuilder(abyte.length);

      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         int k = abyte[i] & 255;
         i++;
         stringbuilder.append((char)(k + 61440));
      }

      return stringbuilder.toString();
   }

   @Override
   public String spr_u2536__u2515_/* $VF was: spr┶┕ */(byte[] abyte) {
      return sprszca.spr_u2545__u215C_/* $VF was: spr╅⅜ */(1252).spr_u2532__u2518_/* $VF was: spr┲┘ */(abyte);
   }
}
