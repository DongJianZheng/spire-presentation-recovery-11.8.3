package com.spire.presentation.packages;

public abstract class sproyda extends sprnwda {
   @Override
   public int spr_u2500__u2121_/* $VF was: spr─℡ */(int i) {
      return i;
   }

   public sproyda(sprvkja sprvkja, sprehea sprehea) {
      super(sprvkja, sprehea);
   }

   public byte[] spr_u246B__u2121_/* $VF was: spr⑫℡ */(byte i) {
      byte[] abyte1 = new byte[2];
      boolean flag = true;
      byte[] abyte = abyte1;
      int j;
      if ((j = sprpdga.spr_u215B__u00AC__uFEFF__u2014_/* $VF was: spr⅛¬﻿— */((byte)i)) > 255) {
         abyte[0] = (byte)(j & 0xFF);
         abyte[1] = (byte)(j >> 8 & 0xFF);
         return abyte;
      } else {
         abyte[0] = (byte)(j & 0xFF);
         abyte[1] = 0;
         return abyte;
      }
   }
}
