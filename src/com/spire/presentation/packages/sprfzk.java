package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdbl;
import com.spire.presentation.packages.sprft;
import com.spire.presentation.packages.sprirk;
import com.spire.presentation.packages.sprosc;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprull;
import com.spire.presentation.packages.sprvv;
import com.spire.presentation.packages.sprwzk;
import com.spire.presentation.packages.sprxhj;
import com.spire.presentation.packages.sprzu;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprfzk extends FilterInputStream {
   private sprzu spr_u2021_;
   private int spr_u2022_;
   private boolean spr_u00AE_;
   private sprft spr_u00A9_;
   private int spr_u2019_;
   private sprvv spr_u00B6_;
   private byte[] spr_u201C_;
   private sprirk spr_u2018_;
   private static final int spr_u2020_ = 2048;
   private int spr_u2026_;
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private long spr_u2031_;

   public sprfzk(InputStream inputstream, sprirk sprirk, int i) {
      super(inputstream);
      this.spr_u2018_ = sprirk;
      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      this.spr_u00A9_ = sprirk instanceof sprft ? (sprft)sprirk : null;
   }

   @Override
   public int read() throws IOException {
      return this.spr_u2019_ >= this.spr_u2022_ && this.spr_u2444__u2022_/* $VF was: spr⑄• */() < 0 ? -1 : this.spr_u201C_[this.spr_u2019_++] & 0xFF;
   }

   public sprfzk(InputStream inputstream, sprvv sprvv) {
      this(inputstream, sprvv, 2048);
   }

   @Override
   public int available() throws IOException {
      return this.spr_u2022_ - this.spr_u2019_;
   }

   @Override
   public int read(byte[] abyte) throws IOException {
      return this.read(abyte, 0, abyte.length);
   }

   @Override
   public void reset() throws IOException {
      if (this.spr_u00A9_ == null) {
         throw new IOException(
            sprxhj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ",\u001b?\u001a*\u0000o\u001f:\u0001;R&\u001f?\u001e*\u001f*\u001c;R\u001c\u0019&\u0002?\u001b!\u0015\f\u001b?\u001a*\u0000o\u0006 R-\u0017o\u0007<\u0017+R8\u001b;\u001ao\u0000*\u0001*\u0006g["
            )
         );
      }

      this.in.reset();
      this.spr_u00A9_.spr_u2156_/* $VF was: spr⅖ */(this.spr_u2031_);
      if (this.spr_u203C_ != null) {
         this.spr_u201C_ = this.spr_u203C_;
      }

      this.spr_u2019_ = this.spr_u2026_;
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
            if (!this.spr_u00AE_) {
               this.spr_u2588__u2031_/* $VF was: spr█‱ */();
            }
         }
      }

      sprfzk sprfzk;
      if (!this.spr_u00AE_) {
         sprfzk = this;
         this.spr_u2588__u2031_/* $VF was: spr█‱ */();
      } else {
         sprfzk = this;
      }

      sprfzk.spr_u2022_ = this.spr_u2019_ = 0;
      this.spr_u2026_ = 0;
      this.spr_u2031_ = 0L;
      if (this.spr_u203C_ != null) {
         sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u203C_, (byte)0);
         this.spr_u203C_ = null;
      }

      if (this.spr_u201C_ != null) {
         sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u201C_, (byte)0);
         this.spr_u201C_ = null;
      }

      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u201D_, (byte)0);
   }

   @Override
   public boolean markSupported() {
      return this.spr_u00A9_ != null ? this.in.markSupported() : false;
   }

   public sprfzk(InputStream inputstream, sprvv sprvv, int i) {
      super(inputstream);
      this.spr_u00B6_ = sprvv;
      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      this.spr_u00A9_ = sprvv instanceof sprft ? (sprft)sprvv : null;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 5;
      int l1 = (3 ^ 5) << 3 ^ 3;
      int i2 = 4 << 4 ^ 2 << 2 ^ 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   @Override
   public void mark(int i) {
      this.in.mark(i);
      if (this.spr_u00A9_ != null) {
         this.spr_u2031_ = this.spr_u00A9_.spr_u25A6_/* $VF was: spr▦ */();
      }

      if (this.spr_u201C_ != null) {
         byte[] abyte = new byte[this.spr_u201C_.length];
         boolean flag = true;
         this.spr_u203C_ = abyte;
         System.arraycopy(this.spr_u201C_, 0, this.spr_u203C_, 0, this.spr_u201C_.length);
      }

      this.spr_u2026_ = this.spr_u2019_;
   }

   public sprfzk(InputStream inputstream, sprirk sprirk) {
      this(inputstream, sprirk, 2048);
   }

   @Override
   public long skip(long i) throws IOException {
      if (i <= 0L) {
         return 0L;
      }

      if (this.spr_u00A9_ != null) {
         int i1 = this.available();
         if (i <= i1) {
            this.spr_u2019_ = (int)(this.spr_u2019_ + i);
            return i;
         } else {
            this.spr_u2019_ = this.spr_u2022_;
            long k = this.in.skip(i - i1);
            long l = this.spr_u00A9_.spr_u21A1__uFEFF__u2014_/* $VF was: spr↡﻿— */(k);
            if (k != l) {
               throw new IOException(
                  new StringBuilder()
                     .insert(0, sprosc.spr_u2156__u201C_/* $VF was: spr⅖“ */("6D\u0002H\u000fOC^\f\n\u0010A\nZCI\nZ\u000bO\u0011\n"))
                     .append(k)
                     .append(sprxhj.spr_u2156__u201C_/* $VF was: spr⅖“ */("R-\u000b;\u0017<\\"))
                     .toString()
               );
            } else {
               return k + i1;
            }
         }
      } else {
         int j = (int)Math.min(i, this.available());
         this.spr_u2019_ += j;
         return j;
      }
   }

   public sprfzk(InputStream inputstream, sprzu sprzu, int i) {
      super(inputstream);
      this.spr_u2021_ = sprzu;
      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      this.spr_u00A9_ = sprzu instanceof sprft ? (sprft)sprzu : null;
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      if (this.spr_u2019_ >= this.spr_u2022_ && this.spr_u2444__u2022_/* $VF was: spr⑄• */() < 0) {
         return -1;
      }

      int k = Math.min(j, this.available());
      System.arraycopy(this.spr_u201C_, this.spr_u2019_, abyte, i, k);
      this.spr_u2019_ += k;
      return k;
   }

   public sprfzk(InputStream inputstream, sprzu sprzu) {
      this(inputstream, sprzu, 2048);
   }

   private /* synthetic */ int spr_u2444__u2022_() throws IOException {
        if (this.spr_u00AE_) {
            return -1;
        }
        this.spr_u2019_ = 0;
        this.spr_u2022_ = 0;
        while (this.spr_u2022_ == 0) {
            sprfzk sprfzk2 = this;
            int n = sprfzk2.in.read(sprfzk2.spr_u201D_);
            if (n == -1) {
                sprfzk sprfzk3 = this;
                sprfzk3.spr_u2588__u2031_();
                if (sprfzk3.spr_u2022_ == 0) {
                    return -1;
                }
                return this.spr_u2022_;
            }
            try {
                sprfzk sprfzk4 = this;
                sprfzk4.spr_u2542__uFE3C_(n, false);
                if (sprfzk4.spr_u2018_ != null) {
                    sprfzk sprfzk5 = this;
                    this.spr_u2022_ = sprfzk5.spr_u2018_.spr_u257E__uFEFF__u2014_(sprfzk5.spr_u201D_, 0, n, this.spr_u201C_, 0);
                    continue;
                }
                if (this.spr_u2021_ != null) {
                    sprfzk sprfzk6 = this;
                    this.spr_u2022_ = sprfzk6.spr_u2021_.spr_u257E__uFEFF__u2014_(sprfzk6.spr_u201D_, 0, n, this.spr_u201C_, 0);
                    continue;
                }
                this.spr_u00B6_.spr_u257E__uFEFF__u2014_(this.spr_u201D_, 0, n, this.spr_u201C_, 0);
                this.spr_u2022_ = n;
            }
            catch (Exception exception) {
                throw new sprwzk(sprosc.spr_u2156__u201C_((String)"&X\u0011E\u0011\n\u0013X\fI\u0006Y\u0010C\rMCY\u0017X\u0006K\u000e\n"), (Throwable)exception);
            }
        }
        return this.spr_u2022_;
    }

   private /* synthetic */ void spr_u2588__u2031_() throws IOException {
        try {
            this.spr_u00AE_ = true;
            this.spr_u2542__uFE3C_(0, true);
            if (this.spr_u2018_ != null) {
                this.spr_u2022_ = this.spr_u2018_.spr_u257E_(this.spr_u201C_, 0);
                return;
            }
            if (this.spr_u2021_ != null) {
                this.spr_u2022_ = this.spr_u2021_.spr_u257E_(this.spr_u201C_, 0);
                return;
            }
            this.spr_u2022_ = 0;
            return;
        }
        catch (sprull sprull2) {
            throw new sprdbl(sprxhj.spr_u2156__u201C_((String)"7=\u0000 \u0000o\u0014&\u001c.\u001e&\u0001&\u001c(R,\u001b?\u001a*\u0000"), (Throwable)sprull2);
        }
        catch (Exception exception) {
            throw new IOException(new StringBuilder().insert(0, sprosc.spr_u2156__u201C_((String)"&X\u0011E\u0011\n\u0005C\rK\u000fC\u0010C\rMCI\nZ\u000bO\u0011\n")).append(exception).toString());
        }
    }


   private /* synthetic */ void spr_u2542__uFE3C_(int arg0, boolean arg1) {
      int size = arg0;
      if (arg1) {
         if (this.spr_u2018_ != null) {
            size = this.spr_u2018_.spr_u2584__uFEFF__u2014_(arg0);
         } else if (this.spr_u2021_ != null) {
            size = this.spr_u2021_.spr_u2584__uFEFF__u2014_(arg0);
         }
      } else if (this.spr_u2018_ != null) {
         size = this.spr_u2018_.spr_u2538__uFEFF__u2014_(arg0);
      } else if (this.spr_u2021_ != null) {
         size = this.spr_u2021_.spr_u2538__uFEFF__u2014_(arg0);
      }
      if (this.spr_u201C_ == null || this.spr_u201C_.length < size) {
         this.spr_u201C_ = new byte[size];
      }
   }
}
