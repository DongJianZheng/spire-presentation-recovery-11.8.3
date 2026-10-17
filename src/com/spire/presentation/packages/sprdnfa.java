package com.spire.presentation.packages;

import java.awt.image.ColorModel;
import java.awt.image.DataBufferByte;
import java.awt.image.WritableRaster;

public class sprdnfa extends sprqsfa {
   @Override
   public void spr_u2555__u201D__uFEFF__u2014_/* $VF was: spr╕”﻿— */() {
      byte[] abyte = ((DataBufferByte)this.getRaster().getDataBuffer()).getData();
      byte[] abyte1 = ((DataBufferByte)this.spr_u2031_.getRaster().getDataBuffer()).getData();

      byte b0;
      for (byte b1 = b0 = 0; b1 < abyte.length; b1 = b0) {
         abyte1[b0] = abyte[b0 + 3];
         abyte1[b0 + 1] = abyte[b0];
         abyte1[b0 + 2] = abyte[b0 + 1];
         int i = b0 + 3;
         byte b2 = abyte[b0 + 2];
         b0 += 4;
         abyte1[i] = b2;
      }
   }

   @Override
   public void spr_u3181__u201C__uFEFF__u2014_/* $VF was: sprㆁ“﻿— */() {
      byte[] abyte = ((DataBufferByte)this.getRaster().getDataBuffer()).getData();
      byte[] abyte1 = ((DataBufferByte)this.spr_u2031_.getRaster().getDataBuffer()).getData();

      byte b0;
      for (byte b1 = b0 = 0; b1 < abyte.length; b1 = b0) {
         abyte[b0] = abyte1[b0 + 1];
         abyte[b0 + 1] = abyte1[b0 + 2];
         abyte[b0 + 2] = abyte1[b0 + 3];
         int i = b0 + 3;
         byte b2 = abyte1[b0];
         b0 += 4;
         abyte[i] = b2;
      }
   }

   public sprdnfa(ColorModel colormodel, WritableRaster writableraster) {
      super(colormodel, writableraster, false, null, 6);
   }
}
