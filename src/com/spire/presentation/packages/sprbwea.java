package com.spire.presentation.packages;

public class sprbwea extends sprxvea {
   @Override
   public byte[] spr_u2476__u00B6__uFEFF__u2014_/* $VF was: spr⑶¶﻿— */(byte[] abyte) {
      sprpdja sprpdja = new sprpdja();

      try {
         byte b0;
         for (byte b1 = b0 = 0; b1 < abyte.length; b1 = b0) {
            double d0 = sprrgga.spr_u2547__u2042__uFEFF__u2014_/* $VF was: spr╇⁂﻿— */((((abyte[b0] & 255) << 8) + (abyte[b0 + 1] & 255)) * 255 / 65535.0 + 0.5);
            b0 += 2;
            sprpdja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)d0);
         }

         return sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      } finally {
         if (sprpdja != null) {
            sprpdja.dispose();
         }
      }
   }

   public sprbwea(int i, int j) {
      super(i, j, false);
   }
}
