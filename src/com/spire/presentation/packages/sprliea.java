package com.spire.presentation.packages;

import java.io.FilterInputStream;
import java.io.IOException;
import javax.imageio.stream.ImageInputStream;

public class sprliea extends FilterInputStream {
   private final ImageInputStream spr_u2031_;

   @Override
   public synchronized void reset() throws IOException {
      this.spr_u2031_.reset();
   }

   @Override
   public boolean markSupported() {
      return true;
   }

   public sprliea(ImageInputStream imageinputstream) {
      super(null);
      this.spr_u2031_ = imageinputstream;
   }

   @Override
   public void close() throws IOException {
      this.spr_u2031_.close();
   }

   @Override
   public int read() throws IOException {
      return this.spr_u2031_.read();
   }

   @Override
   public synchronized void mark(int i) {
      this.spr_u2031_.mark();
   }

   @Override
   public int available() throws IOException {
      return this.spr_u2031_.isCached() ? (int)Math.min(2147483647L, this.spr_u2031_.length() - this.spr_u2031_.getStreamPosition()) : 0;
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      return this.spr_u2031_.read(abyte, i, j);
   }

   @Override
   public long skip(long i) throws IOException {
      return this.spr_u2031_.skipBytes(i);
   }
}
