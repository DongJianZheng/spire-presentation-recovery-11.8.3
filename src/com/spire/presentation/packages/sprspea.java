package com.spire.presentation.packages;

public class sprspea {
   public static byte spr_u253D__u00B6__uFEFF__u2014_/* $VF was: spr┽¶﻿— */(byte i, byte j, byte k) {
      int l;
      int i1 = sprrgga.spr_u2538__u224B_/* $VF was: spr┸≋ */((l = (i & 0xFF) + (j & 0xFF) - (k & 0xFF)) - (i & 0xFF));
      int j1 = sprrgga.spr_u2538__u224B_/* $VF was: spr┸≋ */(l - (j & 0xFF));
      int k1 = sprrgga.spr_u2538__u224B_/* $VF was: spr┸≋ */(l - (k & 0xFF));
      if (i1 <= j1 && i1 <= k1) {
         return (byte)i;
      } else {
         return (byte)(j1 <= k1 ? j : k);
      }
   }
}
