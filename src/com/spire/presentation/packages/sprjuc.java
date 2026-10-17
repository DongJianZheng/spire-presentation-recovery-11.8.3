package com.spire.presentation.packages;


import com.spire.presentation.packages.sprmwd;
import com.spire.presentation.packages.sprphd;
import java.security.GeneralSecurityException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.crypto.Cipher;

public class sprjuc extends FilterInputStream {
   private int spr_u2018_;
   private int spr_u2020_;
   private boolean spr_u2026_;
   private final Cipher spr_u203C_;
   private final byte[] spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public int read() throws IOException {
      return this.spr_u2018_ >= this.spr_u2020_ && this.spr_u2444__u2022_/* $VF was: spr⑄• */() < 0 ? -1 : this.spr_u2031_[this.spr_u2018_++] & 0xFF;
   }

   @Override
   public long skip(long i) throws IOException {
      if (i <= 0L) {
         return 0L;
      }

      int j = (int)Math.min(i, this.available());
      this.spr_u2018_ += j;
      return j;
   }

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
            if (!this.spr_u2026_) {
               this.spr_u2588__u2031_/* $VF was: spr█‱ */();
            }
         }
      }

      sprjuc sprjuc;
      if (!this.spr_u2026_) {
         sprjuc = this;
         this.spr_u2588__u2031_/* $VF was: spr█‱ */();
      } else {
         sprjuc = this;
      }

      sprjuc.spr_u2020_ = this.spr_u2018_ = 0;
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      if (this.spr_u2018_ >= this.spr_u2020_ && this.spr_u2444__u2022_/* $VF was: spr⑄• */() < 0) {
         return -1;
      }

      int k = Math.min(j, this.available());
      System.arraycopy(this.spr_u2031_, this.spr_u2018_, abyte, i, k);
      this.spr_u2018_ += k;
      return k;
   }

   @Override
   public boolean markSupported() {
      return false;
   }

   @Override
   public void mark(int i) {
   }

   @Override
   public int available() throws IOException {
      return this.spr_u2020_ - this.spr_u2018_;
   }

   @Override
   public void reset() throws IOException {
   }

   public sprjuc(InputStream inputstream, Cipher cipher) {
      super(inputstream);
      byte[] abyte = new byte[512];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      this.spr_u2026_ = false;
      this.spr_u203C_ = cipher;
   }

   private /* synthetic */ int spr_u2444__u2022_() throws IOException {
        if (this.spr_u2026_) {
            return -1;
        }
        this.spr_u2018_ = 0;
        this.spr_u2020_ = 0;
        while (this.spr_u2020_ == 0) {
            sprjuc sprjuc2 = this;
            int n = sprjuc2.in.read(sprjuc2.spr_u201D_);
            if (n == -1) {
                sprjuc sprjuc3 = this;
                sprjuc3.spr_u2031_ = sprjuc3.spr_u2588__u2031_();
                if (sprjuc3.spr_u2031_ == null || this.spr_u2031_.length == 0) {
                    return -1;
                }
                this.spr_u2020_ = this.spr_u2031_.length;
                return this.spr_u2020_;
            }
            sprjuc sprjuc4 = this;
            this.spr_u2031_ = sprjuc4.spr_u203C_.update(this.spr_u201D_, 0, n);
            if (sprjuc4.spr_u2031_ == null) continue;
            this.spr_u2020_ = this.spr_u2031_.length;
        }
        return this.spr_u2020_;
    }

   private /* synthetic */ byte[] spr_u2588__u2031_() throws sprphd {
        try {
            this.spr_u2026_ = true;
            return this.spr_u203C_.doFinal();
        }
        catch (GeneralSecurityException generalSecurityException) {
            throw new sprphd(sprmwd.spr_u2156__u201C_((String)"\u0018q/l/#;j3b1j.j3d}`4s5f/"), (Throwable)generalSecurityException);
        }
    }
}
