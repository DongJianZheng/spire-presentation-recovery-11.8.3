package com.spire.presentation.packages;

import java.awt.image.DataBuffer;
import java.awt.image.DataBufferByte;
import java.awt.image.DataBufferDouble;
import java.awt.image.DataBufferFloat;
import java.awt.image.DataBufferInt;
import java.awt.image.DataBufferShort;
import java.awt.image.DataBufferUShort;

public class sprrtfa {
   public byte[] spr_u2327__u201D__uFEFF__u2014_/* $VF was: spr⌧”﻿— */(DataBuffer databuffer) {
      return databuffer instanceof DataBufferByte ? ((DataBufferByte)databuffer).getData() : null;
   }

   public double[] spr_u2557__u201D__uFEFF__u2014_/* $VF was: spr╗”﻿— */(DataBuffer databuffer) {
      return databuffer instanceof DataBufferDouble ? ((DataBufferDouble)databuffer).getData() : null;
   }

   public Object spr_u244A__u201D__uFEFF__u2014_/* $VF was: spr⑊”﻿— */(DataBuffer databuffer) {
      if (databuffer instanceof DataBufferByte) {
         return ((DataBufferByte)databuffer).getData();
      } else if (databuffer instanceof DataBufferUShort) {
         return ((DataBufferUShort)databuffer).getData();
      } else if (databuffer instanceof DataBufferShort) {
         return ((DataBufferShort)databuffer).getData();
      } else if (databuffer instanceof DataBufferInt) {
         return ((DataBufferInt)databuffer).getData();
      } else if (databuffer instanceof DataBufferFloat) {
         return ((DataBufferFloat)databuffer).getData();
      } else if (databuffer instanceof DataBufferDouble) {
         return ((DataBufferDouble)databuffer).getData();
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprgon.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u000f<\u00134]\u0017\u001c'\u001cs?&\u001b5\u0018!]'\u0004#\u0018sGs]"))
               .append(databuffer.getClass())
               .toString()
         );
      }
   }

   public float[] spr_u2447__u201D__uFEFF__u2014_/* $VF was: spr⑇”﻿— */(DataBuffer databuffer) {
      return databuffer instanceof DataBufferFloat ? ((DataBufferFloat)databuffer).getData() : null;
   }

   public short[] spr_u2593__u201D__uFEFF__u2014_/* $VF was: spr▓”﻿— */(DataBuffer databuffer) {
      return databuffer instanceof DataBufferShort ? ((DataBufferShort)databuffer).getData() : null;
   }

   public int[] spr_u25A7__u201C__uFEFF__u2014_/* $VF was: spr▧“﻿— */(DataBuffer databuffer) {
      return databuffer instanceof DataBufferInt ? ((DataBufferInt)databuffer).getData() : null;
   }

   public short[] spr_u233A__u201D__uFEFF__u2014_/* $VF was: spr⌺”﻿— */(DataBuffer databuffer) {
      return databuffer instanceof DataBufferUShort ? ((DataBufferUShort)databuffer).getData() : null;
   }
}
