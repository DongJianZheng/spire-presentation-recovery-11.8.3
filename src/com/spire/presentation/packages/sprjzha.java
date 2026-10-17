package com.spire.presentation.packages;

@sprrsa
public class sprjzha extends sprkxca {
   public static final int spr_u2031_ = 20127;

   @Override
   public byte spr_u2444__u215C_/* $VF was: spr⑄⅜ */(char i) {
      return i <= 127 ? (byte)i : 63;
   }

   @Override
   public char spr_u252E__u215B_/* $VF was: spr┮⅛ */(byte i) {
      return (i & 0xFF) <= 127 ? (char)(i & 0xFF) : '?';
   }

   public sprjzha() {
      super(20127);
   }
}
