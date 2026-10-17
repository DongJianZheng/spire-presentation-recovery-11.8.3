package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdbl;
import com.spire.presentation.packages.sprdfaa;
import java.security.GeneralSecurityException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.crypto.Cipher;

public class sprsvj extends FilterInputStream {
   private byte[] spr_u2018_;
   private int spr_u2020_;
   private final Cipher spr_u2026_;
   private boolean spr_u203C_;
   private final byte[] spr_u201D_;
   private int spr_u2031_;

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void close() throws IOException {
      boolean flag = false /* VF: Semaphore variable */;

      try {
         flag = true;
         this.in.close();
         flag = false;
      } finally {
         if (flag) {
            if (!this.spr_u203C_) {
               this.spr_u2588__u2031_/* $VF was: spr█‱ */();
            }
         }
      }

      sprsvj sprsvj;
      if (!this.spr_u203C_) {
         sprsvj = this;
         this.spr_u2588__u2031_/* $VF was: spr█‱ */();
      } else {
         sprsvj = this;
      }

      sprsvj.spr_u2020_ = this.spr_u2031_ = 0;
   }

   @Override
   public boolean markSupported() {
      return false;
   }

   @Override
   public long skip(long i) throws IOException {
      if (i <= 0L) {
         return 0L;
      }

      int j = (int)Math.min(i, this.available());
      this.spr_u2031_ += j;
      return j;
   }

   public sprsvj(InputStream inputstream, Cipher cipher) {
      super(inputstream);
      byte[] abyte = new byte[512];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      this.spr_u203C_ = false;
      this.spr_u2026_ = cipher;
   }

   @Override
   public void mark(int i) {
   }

   @Override
   public int available() throws IOException {
      return this.spr_u2020_ - this.spr_u2031_;
   }

   @Override
   public void reset() throws IOException {
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      if (this.spr_u2031_ >= this.spr_u2020_ && this.spr_u2444__u2022_/* $VF was: spr⑄• */() < 0) {
         return -1;
      }

      int k = Math.min(j, this.available());
      System.arraycopy(this.spr_u2018_, this.spr_u2031_, abyte, i, k);
      this.spr_u2031_ += k;
      return k;
   }

   @Override
   public int read() throws IOException {
      return this.spr_u2031_ >= this.spr_u2020_ && this.spr_u2444__u2022_/* $VF was: spr⑄• */() < 0 ? -1 : this.spr_u2018_[this.spr_u2031_++] & 0xFF;
   }

   private /* synthetic */ byte[] spr_u2588__u2031_() throws sprdbl {
        try {
            if (this.spr_u203C_) return null;
            this.spr_u203C_ = true;
            return this.spr_u2026_.doFinal();
        }
        catch (GeneralSecurityException generalSecurityException) {
            throw new sprdbl(sprdfaa.spr_u2156__u201C_((String)"q\u0013F\u000eFAR\bZ\u0000X\bG\bZ\u0006\u0014\u0002]\u0011\\\u0004F"), (Throwable)generalSecurityException);
        }
    }

   private /* synthetic */ int spr_u2444__u2022_() throws IOException {
        if (this.spr_u203C_) {
            return -1;
        }
        this.spr_u2031_ = 0;
        this.spr_u2020_ = 0;
        while (this.spr_u2020_ == 0) {
            sprsvj sprsvj2 = this;
            int n = sprsvj2.in.read(sprsvj2.spr_u201D_);
            if (n == -1) {
                sprsvj sprsvj3 = this;
                sprsvj3.spr_u2018_ = sprsvj3.spr_u2588__u2031_();
                if (sprsvj3.spr_u2018_ == null || this.spr_u2018_.length == 0) {
                    return -1;
                }
                this.spr_u2020_ = this.spr_u2018_.length;
                return this.spr_u2020_;
            }
            sprsvj sprsvj4 = this;
            this.spr_u2018_ = sprsvj4.spr_u2026_.update(this.spr_u201D_, 0, n);
            if (sprsvj4.spr_u2018_ == null) continue;
            this.spr_u2020_ = this.spr_u2018_.length;
        }
        return this.spr_u2020_;
    }
}
