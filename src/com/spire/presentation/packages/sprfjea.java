package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdhea;
import com.spire.presentation.packages.spremy;
import com.spire.presentation.packages.sprpon;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.stream.ImageInputStream;

public class sprfjea extends InputStream {
   private long spr_u2026_;
   private ImageInputStream spr_u203C_;
   private long spr_u201D_;
   private final boolean spr_u2031_;

   @Override
   public void close() throws IOException {
      if (this.spr_u2031_) {
         this.spr_u203C_.seek(this.spr_u203C_.getStreamPosition() + this.spr_u201D_);
      }

      this.spr_u201D_ = 0L;
      this.spr_u203C_ = null;
   }

   

   @Override
   public void reset() throws IOException {
      long i = this.spr_u203C_.getStreamPosition() - this.spr_u2026_;
      this.spr_u203C_.seek(this.spr_u2026_);
      this.spr_u201D_ += i;
   }

   @Override
   public final int read(byte[] abyte) throws IOException {
      return this.read(abyte, 0, abyte.length);
   }

   

   @Override
   public int available() throws IOException {
      if (this.spr_u2031_) {
         return this.spr_u201D_ > 0L ? (int)Math.min(2147483647L, this.spr_u201D_) : 0;
      } else {
         return 0;
      }
   }

   @Override
   public int read() throws IOException {
      if (this.spr_u2031_ && this.spr_u201D_-- <= 0L) {
         this.spr_u201D_ = 0L;
         return -1;
      } else {
         return this.spr_u203C_.read();
      }
   }

   @Override
   public long skip(long i) throws IOException {
      long j = this.spr_u203C_.skipBytes(this.spr_u215C__u2122_/* $VF was: spr⅜™ */(i));
      this.spr_u201D_ -= j;
      return j;
   }

   @Override
   public void mark(int i) {
      try {
         this.spr_u2026_ = this.spr_u203C_.getStreamPosition();
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, sprpon.spr_u2156__u201C_/* $VF was: spr⅖“ */("Je|fm*ge}*{ohn)y}xlkd*yezc}cfd3*")).append(ioexception.getMessage()).toString(),
            ioexception
         );
      }
   }

   @Override
   public boolean markSupported() {
      return true;
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      if (this.spr_u2031_ && this.spr_u201D_ <= 0L) {
         return -1;
      }

      int k = this.spr_u203C_.read(abyte, i, (int)this.spr_u215C__u2122_/* $VF was: spr⅜™ */(j));
      if (this.spr_u2031_) {
         this.spr_u201D_ = k < 0 ? 0L : this.spr_u201D_ - k;
      }

      return k;
   }

   private /* synthetic */ long spr_u215C__u2122_(long arg0) {
        if (this.spr_u2031_ && this.spr_u201D_ < arg0) {
            return Math.max(this.spr_u201D_, 0L);
        }
        return Math.max(arg0, 0L);
    }


   public sprfjea(javax.imageio.stream.ImageInputStream arg0) {
      this((javax.imageio.stream.ImageInputStream)(arg0), (long)(-1L), (boolean)(((0 & 1) != 0)));
      return;
   }

   private sprfjea(javax.imageio.stream.ImageInputStream arg0, long arg1, boolean arg2) {
      java.lang.String recoveredValue0 = "stream";
      super();
      java.lang.Object recoveredValue1 = com.spire.presentation.packages.sprdhea.spr_u2042__u2121_((java.lang.Object)(arg0), (java.lang.String)(recoveredValue0));
      if ((arg2 ? 1 : 0) == 0) {
         java.lang.Long recoveredValue2 = java.lang.Long.valueOf((long)(arg1));
         java.lang.String recoveredValue3 = "=`?b%mq9q5k%ta";
         java.lang.String recoveredValue4 = com.spire.presentation.packages.spremy.spr_u2156__u201C_((java.lang.String)(recoveredValue3));
         java.lang.Object recoveredValue5 = com.spire.presentation.packages.sprdhea.spr_u2031__u2121_((boolean)(((1 & 1) != 0)), (java.lang.Object)(recoveredValue2), (java.lang.String)(recoveredValue4));
         this.spr_u203C_ = arg0;
         this.spr_u201D_ = arg1;
         this.spr_u2031_ = arg2;
         return;
      } else {
         int recoveredValue6 = (arg1 > 0L ? 1 : arg1 == 0L ? 0 : -1);
         if (recoveredValue6 < 0) {
            java.lang.Long recoveredValue7 = java.lang.Long.valueOf((long)(arg1));
            java.lang.String recoveredValue8 = "=`?b%mq9q5k%ta";
            java.lang.String recoveredValue9 = com.spire.presentation.packages.spremy.spr_u2156__u201C_((java.lang.String)(recoveredValue8));
            java.lang.Object recoveredValue10 = com.spire.presentation.packages.sprdhea.spr_u2031__u2121_((boolean)(((0 & 1) != 0)), (java.lang.Object)(recoveredValue7), (java.lang.String)(recoveredValue9));
            this.spr_u203C_ = arg0;
            this.spr_u201D_ = arg1;
            this.spr_u2031_ = arg2;
            return;
         } else {
            java.lang.Long recoveredValue11 = java.lang.Long.valueOf((long)(arg1));
            java.lang.String recoveredValue12 = "=`?b%mq9q5k%ta";
            java.lang.String recoveredValue13 = com.spire.presentation.packages.spremy.spr_u2156__u201C_((java.lang.String)(recoveredValue12));
            java.lang.Object recoveredValue14 = com.spire.presentation.packages.sprdhea.spr_u2031__u2121_((boolean)(((1 & 1) != 0)), (java.lang.Object)(recoveredValue11), (java.lang.String)(recoveredValue13));
            this.spr_u203C_ = arg0;
            this.spr_u201D_ = arg1;
            this.spr_u2031_ = arg2;
            return;
         }
      }
   }

   public sprfjea(javax.imageio.stream.ImageInputStream arg0, long arg1) {
      this((javax.imageio.stream.ImageInputStream)(arg0), (long)(arg1), (boolean)(((1 & 1) != 0)));
      return;
   }
}
