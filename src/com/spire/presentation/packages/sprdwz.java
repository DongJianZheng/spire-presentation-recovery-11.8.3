package com.spire.presentation.packages;

@sprtea
public class sprdwz extends sprftz {
   @sprtea
   public static final char spr_u2031_ = '̂';

   @sprtea
   public char spr_u2242__u25CF_/* $VF was: spr≂● */() {
      return (Character)this.spr_u257E__u25D0_/* $VF was: spr╾◐ */(15040);
   }

   @sprtea
   @Override
   public int spr_u3181__u25D0_/* $VF was: sprㆁ◐ */() {
      return 2;
   }

   @sprtea
   public void spr_u250D__u25D0_/* $VF was: spr┍◐ */(char i) {
      int j = spr_u2534__u25D0_/* $VF was: spr┴◐ */((char)i);
      this.spr_u250B__u25D0_/* $VF was: spr┋◐ */(15040, Character.valueOf((char)j), j != 770);
   }


    private static  char spr_u2534__u25D0_(char value) {
        if (value < '\u0300') {
            char a = '\u0300';
            return '\u0300';
        }
        if (value > '\u036f' && value < '\u20d0') {
            char a = value < '\u121f' ? (char)'\u036f' : '\u20d0';
            return a;
        }
        if (value > '\u20ef') {
            char a = '\u20ef';
            return '\u20ef';
        }
        char a = value;
        return a;
    }
}
