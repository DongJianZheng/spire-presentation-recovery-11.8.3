package com.spire.presentation.packages;

@sprtea
public class sprvlp {
   private static final short spr_u2026_ = 253;
   private static final short spr_u203C_ = 253;
   private static final short spr_u201D_ = 255;
   private static final short spr_u2031_ = 254;

   @sprtea
   public static int spr_u2530__u251A_/* $VF was: spr┰┚ */(sprmzo sprmzo) {
      short short1;
      switch (short1 = (short)(sprmzo.spr_u2501__u00A9_/* $VF was: spr━© */() & 0xFF)) {
         case 253:

            return sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */();
         case 254:
            return (sprmzo.spr_u2501__u00A9_/* $VF was: spr━© */() & 0xFF) + 506;
         case 255:
            return (sprmzo.spr_u2501__u00A9_/* $VF was: spr━© */() & 0xFF) + 253;
         default:
            return short1;
      }
   }

   @sprtea
   public static void spr_u2593__u2526_/* $VF was: spr▓┦ */(int i, sprruo sprruo) {
      if (i < 253) {
         sprruo.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)i);
      } else if (i <= 508) {
         sprruo.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)-1);
         sprruo.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)(i - 253));
      } else if (i <= 761) {
         sprruo.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)-2);
         sprruo.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)(i - 506));
      } else {
         sprruo.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)-3);
         sprruo.spr_u251B__u2517_/* $VF was: spr┛┗ */(i);
      }
   }
}
