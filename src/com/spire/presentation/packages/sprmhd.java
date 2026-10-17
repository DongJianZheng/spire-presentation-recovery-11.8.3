package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdtr;
import com.spire.presentation.packages.sprln;
import com.spire.presentation.packages.sprolo;
import com.spire.presentation.packages.sprphd;
import com.spire.presentation.packages.sprpj;
import com.spire.presentation.packages.sprpjd;
import com.spire.presentation.packages.sprqed;
import com.spire.presentation.packages.sprqk;
import com.spire.presentation.packages.sprxdd;
import com.spire.presentation.packages.sprzra;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprmhd extends FilterInputStream {
   private sprqk spr_u2021_;
   private byte[] spr_u2022_;
   private int spr_u00AE_;
   private byte[] spr_u00A9_;
   private sprpj spr_u2019_;
   private int spr_u00B6_;
   private byte[] spr_u201C_;
   private sprxdd spr_u2018_;
   private long spr_u2020_;
   private sprln spr_u2026_;
   private int spr_u203C_;
   private boolean spr_u201D_;
   private static final int spr_u2031_ = 2048;

   @Override
   public int available() throws IOException {
      return this.spr_u203C_ - this.spr_u00AE_;
   }

   public sprmhd(InputStream inputstream, sprxdd sprxdd, int i) {
      super(inputstream);
      this.spr_u2018_ = sprxdd;
      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_u00A9_ = abyte;
      this.spr_u2026_ = sprxdd instanceof sprln ? (sprln)sprxdd : null;
   }

   @Override
   public void mark(int i) {
      this.in.mark(i);
      if (this.spr_u2026_ != null) {
         this.spr_u2020_ = this.spr_u2026_.spr_u25A6_/* $VF was: spr▦ */();
      }

      if (this.spr_u2022_ != null) {
         byte[] abyte = new byte[this.spr_u2022_.length];
         boolean flag = true;
         this.spr_u201C_ = abyte;
         System.arraycopy(this.spr_u2022_, 0, this.spr_u201C_, 0, this.spr_u2022_.length);
      }

      this.spr_u00B6_ = this.spr_u00AE_;
   }

   public sprmhd(InputStream inputstream, sprpj sprpj, int i) {
      super(inputstream);
      this.spr_u2019_ = sprpj;
      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_u00A9_ = abyte;
      this.spr_u2026_ = sprpj instanceof sprln ? (sprln)sprpj : null;
   }

   @Override
   public boolean markSupported() {
      return this.spr_u2026_ != null ? this.in.markSupported() : false;
   }

   @Override
   public int read(byte[] abyte) throws IOException {
      return this.read(abyte, 0, abyte.length);
   }

   @Override
   public void reset() throws IOException {
      if (this.spr_u2026_ == null) {
         throw new IOException(
            sprolo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "Z\u000fI\u000e\\\u0014\u0019\u000bL\u0015MFP\u000bI\n\\\u000b\\\bMFj\rP\u0016I\u000fW\u0001z\u000fI\u000e\\\u0014\u0019\u0012VF[\u0003\u0019\u0013J\u0003]FN\u000fM\u000e\u0019\u0014\\\u0015\\\u0012\u0011O"
            )
         );
      }

      this.in.reset();
      this.spr_u2026_.spr_u2156_/* $VF was: spr⅖ */(this.spr_u2020_);
      if (this.spr_u201C_ != null) {
         this.spr_u2022_ = this.spr_u201C_;
      }

      this.spr_u00AE_ = this.spr_u00B6_;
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
            if (!this.spr_u201D_) {
               this.spr_u2588__u2031_/* $VF was: spr█‱ */();
            }
         }
      }

      sprmhd sprmhd;
      if (!this.spr_u201D_) {
         sprmhd = this;
         this.spr_u2588__u2031_/* $VF was: spr█‱ */();
      } else {
         sprmhd = this;
      }

      sprmhd.spr_u203C_ = this.spr_u00AE_ = 0;
      this.spr_u00B6_ = 0;
      this.spr_u2020_ = 0L;
      if (this.spr_u201C_ != null) {
         sprzra.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u201C_, (byte)0);
         this.spr_u201C_ = null;
      }

      if (this.spr_u2022_ != null) {
         sprzra.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u2022_, (byte)0);
         this.spr_u2022_ = null;
      }

      sprzra.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u00A9_, (byte)0);
   }

   @Override
   public long skip(long i) throws IOException {
      if (i <= 0L) {
         return 0L;
      }

      if (this.spr_u2026_ != null) {
         int i1 = this.available();
         if (i <= i1) {
            this.spr_u00AE_ = (int)(this.spr_u00AE_ + i);
            return i;
         } else {
            this.spr_u00AE_ = this.spr_u203C_;
            long k = this.in.skip(i - i1);
            long l = this.spr_u2026_.spr_u21A1__uFEFF__u2014_/* $VF was: spr↡﻿— */(k);
            if (k != l) {
               throw new IOException(
                  new StringBuilder()
                     .insert(0, sprolo.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\bX\u0004U\u0003\u0019\u0012VFJ\rP\u0016\u0019\u0005P\u0016Q\u0003KF"))
                     .append(k)
                     .append(sprdtr.spr_u2156__u201C_/* $VF was: spr⅖“ */("NT\u0017B\u000bE@"))
                     .toString()
               );
            } else {
               return k + i1;
            }
         }
      } else {
         int j = (int)Math.min(i, this.available());
         this.spr_u00AE_ += j;
         return j;
      }
   }

   public sprmhd(InputStream inputstream, sprxdd sprxdd) {
      this(inputstream, sprxdd, 2048);
   }

   public sprmhd(InputStream inputstream, sprqk sprqk) {
      this(inputstream, sprqk, 2048);
   }

   public sprmhd(InputStream inputstream, sprpj sprpj) {
      this(inputstream, sprpj, 2048);
   }

   @Override
   public int read() throws IOException {
      return this.spr_u00AE_ >= this.spr_u203C_ && this.spr_u2444__u2022_/* $VF was: spr⑄• */() < 0 ? -1 : this.spr_u2022_[this.spr_u00AE_++] & 0xFF;
   }

   public sprmhd(InputStream inputstream, sprqk sprqk, int i) {
      super(inputstream);
      this.spr_u2021_ = sprqk;
      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_u00A9_ = abyte;
      this.spr_u2026_ = sprqk instanceof sprln ? (sprln)sprqk : null;
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      if (this.spr_u00AE_ >= this.spr_u203C_ && this.spr_u2444__u2022_/* $VF was: spr⑄• */() < 0) {
         return -1;
      }

      int k = Math.min(j, this.available());
      System.arraycopy(this.spr_u2022_, this.spr_u00AE_, abyte, i, k);
      this.spr_u00AE_ += k;
      return k;
   }

   private /* synthetic */ void spr_u2588__u2031_() throws IOException {
        try {
            this.spr_u201D_ = true;
            this.spr_u2542__uFE3C_(0, true);
            if (this.spr_u2018_ != null) {
                this.spr_u203C_ = this.spr_u2018_.spr_u257E_(this.spr_u2022_, 0);
                return;
            }
            if (this.spr_u2019_ != null) {
                this.spr_u203C_ = this.spr_u2019_.spr_u257E_(this.spr_u2022_, 0);
                return;
            }
            this.spr_u203C_ = 0;
            return;
        }
        catch (sprpjd sprpjd2) {
            throw new sprphd(sprolo.spr_u2156__u201C_((String)"#K\u0014V\u0014\u0019\u0000P\bX\nP\u0015P\b^FZ\u000fI\u000e\\\u0014"), (Throwable)sprpjd2);
        }
        catch (Exception exception) {
            throw new IOException(new StringBuilder().insert(0, sprdtr.spr_u2156__u201C_((String)"s\u001cD\u0001DNP\u0007X\u000fZ\u0007E\u0007X\t\u0016\r_\u001e^\u000bDN")).append(exception).toString());
        }
    }

   private /* synthetic */ int spr_u2444__u2022_() throws IOException {
        if (this.spr_u201D_) {
            return -1;
        }
        this.spr_u00AE_ = 0;
        this.spr_u203C_ = 0;
        while (this.spr_u203C_ == 0) {
            sprmhd sprmhd2 = this;
            int n = sprmhd2.in.read(sprmhd2.spr_u00A9_);
            if (n == -1) {
                sprmhd sprmhd3 = this;
                sprmhd3.spr_u2588__u2031_();
                if (sprmhd3.spr_u203C_ == 0) {
                    return -1;
                }
                return this.spr_u203C_;
            }
            try {
                sprmhd sprmhd4 = this;
                sprmhd4.spr_u2542__uFE3C_(n, false);
                if (sprmhd4.spr_u2018_ != null) {
                    sprmhd sprmhd5 = this;
                    this.spr_u203C_ = sprmhd5.spr_u2018_.spr_u257E__uFEFF__u2014_(sprmhd5.spr_u00A9_, 0, n, this.spr_u2022_, 0);
                    continue;
                }
                if (this.spr_u2019_ != null) {
                    sprmhd sprmhd6 = this;
                    this.spr_u203C_ = sprmhd6.spr_u2019_.spr_u257E__uFEFF__u2014_(sprmhd6.spr_u00A9_, 0, n, this.spr_u2022_, 0);
                    continue;
                }
                this.spr_u2021_.spr_u257E__uFEFF__u2014_(this.spr_u00A9_, 0, n, this.spr_u2022_, 0);
                this.spr_u203C_ = n;
            }
            catch (Exception exception) {
                throw new sprqed(sprdtr.spr_u2156__u201C_((String)"s\u001cD\u0001DNF\u001cY\rS\u001dE\u0007X\t\u0016\u001dB\u001cS\u000f[N"), (Throwable)exception);
            }
        }
        return this.spr_u203C_;
    }


   private /* synthetic */ void spr_u2542__uFE3C_(int arg0, boolean arg1) {
      int size = arg0;
      if (arg1) {
         if (this.spr_u2018_ != null) {
            size = this.spr_u2018_.spr_u2584__uFEFF__u2014_(arg0);
         } else if (this.spr_u2019_ != null) {
            size = this.spr_u2019_.spr_u2584__uFEFF__u2014_(arg0);
         }
      } else if (this.spr_u2018_ != null) {
         size = this.spr_u2018_.spr_u2538__uFEFF__u2014_(arg0);
      } else if (this.spr_u2019_ != null) {
         size = this.spr_u2019_.spr_u2538__uFEFF__u2014_(arg0);
      }
      if (this.spr_u2022_ == null || this.spr_u2022_.length < size) {
         this.spr_u2022_ = new byte[size];
      }
   }
}
