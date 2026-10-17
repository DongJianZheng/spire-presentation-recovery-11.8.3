package com.spire.presentation.packages;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;

public class sprsxfa extends CharsetEncoder {
   public final sprydga spr_u2031_;

   public sprsxfa(sprydga sprydga, Charset charset) {
      super(charset, 1.0F, 1.0F);
      this.spr_u2031_ = sprydga;
   }

   @Override
   public CoderResult encodeLoop(CharBuffer charbuffer, ByteBuffer bytebuffer) {
      int[][] aint = this.spr_u2031_.spr_u2031_;
      int j;
      int k = j = charbuffer.remaining();

      while (true) {
         j--;
         if (k <= 0) {
            return CoderResult.UNDERFLOW;
         }

         if (bytebuffer.remaining() < 1) {
            return CoderResult.OVERFLOW;
         }

         char c0 = charbuffer.get();
         int[] aint1;
         int i = (aint1 = aint[c0 >>> '\b']) == null ? -1 : aint1[c0 & 0xFF];
         if (i == -1) {
            ((Buffer)charbuffer).position(charbuffer.position() - 1);
            return CoderResult.unmappableForLength(1);
         }

         bytebuffer.put((byte)(i & 0xFF));
         k = j;
      }
   }
}
