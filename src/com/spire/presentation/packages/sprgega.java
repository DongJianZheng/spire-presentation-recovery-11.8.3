package com.spire.presentation.packages;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;

public class sprgega extends CharsetDecoder {
   public final sprydga spr_u2031_;

   @Override
   public CoderResult decodeLoop(ByteBuffer bytebuffer, CharBuffer charbuffer) {
      int[] aint = this.spr_u2031_.spr_u201D_;
      int j;
      int k = j = bytebuffer.remaining();

      while (true) {
         j--;
         if (k <= 0) {
            return CoderResult.UNDERFLOW;
         }

         if (charbuffer.remaining() < 1) {
            return CoderResult.OVERFLOW;
         }

         int i;
         if ((i = aint[bytebuffer.get() & 0xFF]) == -1) {
            ((Buffer)bytebuffer).position(bytebuffer.position() - 1);
            return CoderResult.malformedForLength(1);
         }

         charbuffer.put((char)i);
         k = j;
      }
   }

   public sprgega(sprydga sprydga, Charset charset) {
      super(charset, 1.0F, 1.0F);
      this.spr_u2031_ = sprydga;
   }
}
