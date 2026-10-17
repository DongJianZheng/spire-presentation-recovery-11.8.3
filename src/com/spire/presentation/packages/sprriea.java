package com.spire.presentation.packages;

import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;

public class sprriea extends FilterInputStream {
   public static final int spr_u2242_ = 65504;
   public static final int spr_u21C7_ = 65483;
   public static final int spr_u21AE_ = 65520;
   public static final int spr_u2247_ = 65488;
   public static final int spr_u222D_ = 65493;
   public static final int spr_u21A1_ = 65505;
   public static final int spr_u2328_ = 65472;
   public static final int spr_u232E_ = 65518;
   public static final int spr_u222B_ = 65522;
   public static final int spr_u21C6_ = 65533;
   public static final int spr_u06E9_ = 65528;
   public static final int spr_u233A_ = 65475;
   public static final int spr_u222C_ = 65498;
   public static final int spr_u2326_ = 65474;
   private final HashSet<Integer> spr_u2243_;
   public static final int spr_u2327_ = 65525;
   public static final int spr_u232B_ = 65477;
   public static final int spr_u2339_ = 65506;
   public static final int spr_u21A0_ = 65473;
   public static final int spr_u233B_ = 65478;
   private boolean spr_u224C_;
   private boolean spr_u232D_;
   public static final int spr_u222E_ = 65527;
   private int spr_u232C_;
   public static final int spr_u224B_ = 65481;
   public static final int spr_uFE34_ = 65492;
   public static final int spr_u2042_ = 65491;
   private long spr_u2030_;
   public static final int spr_uFE3C_ = 65524;
   public static final int spr_u2023_ = 65485;
   public static final int spr_u2013_ = 65490;
   public static final int spr_uFEFF__u2014_ = 65482;
   public static final int spr_u00AC_ = -1;
   public static final int spr_uFE3B_ = 65487;
   private final HashSet<Integer> spr_u203B_;
   public static final int spr_u00A7_ = 65486;
   public static final int spr_u2046_ = 65496;
   public static final int spr_u2122_ = 65531;
   private sprrgea spr_u2021_;
   public static final int spr_u2022_ = 65523;
   public static final int spr_u00AE_ = 65526;
   public static final int spr_u00A9_ = 65521;
   public static final int spr_u2019_ = 65489;
   public static final int spr_u00B6_ = 65494;
   public static final int spr_u201C_ = 65281;
   public static final int spr_u2018_ = 65532;
   public static final int spr_u2020_ = 65495;
   public static final int spr_u2026_ = 65497;
   public static final int spr_u203C_ = 65530;
   public static final int spr_u201D_ = 65479;
   public static final int spr_u2031_ = 65529;

   public sprrgea spr_u244A__u00A9__uFEFF__u2014_/* $VF was: spr⑊©﻿— */() throws IOException {
      if (!this.spr_u2021_.spr_u2327__u00AC__uFEFF__u2014_/* $VF was: spr⌧¬﻿— */()) {
         this.spr_u224C_ = false;

         do {
            long i;
            if ((i = this.in.skip(this.spr_u2021_.spr_u2031_ - this.spr_u2030_ + this.spr_u2021_.spr_u203C_)) == -1L) {
               this.spr_u2021_ = new sprrgea(0, this.spr_u2030_, -1);
               return null;
            }

            this.spr_u2030_ += i;
         } while (this.spr_u2030_ < this.spr_u2021_.spr_u2031_ + this.spr_u2021_.spr_u203C_);

         if (this.spr_u203B_.contains(this.spr_u2021_.spr_u201D_)) {
            this.spr_u2021_ = new sprrgea(0, this.spr_u2030_, -1);
            return this.spr_u2021_;
         }
      }

      while (!this.spr_u224C_) {
         int j;
         do {
            int l;
            if (this.spr_u232D_) {
               l = j = 255;
               this.spr_u232D_ = false;
            } else {
               l = j = this.spr_u201D__u00AC__uFEFF__u2014_/* $VF was: spr”¬﻿— */();
            }

            if (l == -1) {
               return null;
            }
         } while (j != 255);

         this.spr_u224C_ = true;
         if ((j = this.spr_u201D__u00AC__uFEFF__u2014_/* $VF was: spr”¬﻿— */()) == -1) {
            return null;
         }

         if (j == 0) {
            this.spr_u224C_ = false;
         } else if (j == 255) {
            this.spr_u232D_ = true;
            this.spr_u224C_ = false;
         } else {
            this.spr_u232C_ = 0xFF00 | j;
         }
      }

      this.spr_u224C_ = false;
      sprriea sprriea;
      if (this.spr_u2243_.contains(this.spr_u232C_)) {
         this.spr_u2021_ = new sprrgea(0xFF00 | this.spr_u232C_, this.spr_u2030_, -1);
         sprriea = this;
      } else {
         int k;
         if ((k = this.spr_u201D__u00AC__uFEFF__u2014_/* $VF was: spr”¬﻿— */() << 8 | this.spr_u201D__u00AC__uFEFF__u2014_/* $VF was: spr”¬﻿— */()) < 2) {
            throw new IOException(
               new StringBuilder()
                  .insert(0, sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("LoOoOGv\\rzr[cHk\t`FsGb\toEjLaHj\tuLaDcGr\tjLhNrA&"))
                  .append(k)
                  .append(sprrpja.spr_u2156__u201C_/* $VF was: spr⅖“ */("U$\u00131\u00107U(\u00147\u001e \u0007e"))
                  .append(Integer.toHexString(this.spr_u232C_))
                  .append(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("&Hr\tiO`Zc]&"))
                  .append(this.spr_u2030_)
                  .append(".")
                  .toString()
            );
         }

         sprriea = this;
         this.spr_u2021_ = new sprrgea(0xFF00 | this.spr_u232C_, this.spr_u2030_, k - 2);
      }

      return sprriea.spr_u2021_;
   }

   @Override
   public synchronized void mark(int i) {
   }

   @Override
   public int read() throws IOException {
      if (this.spr_u224C_) {
         return -1;
      }

      int i;
      sprriea sprriea;
      if (this.spr_u232D_) {
         sprriea = this;
         this.spr_u232D_ = false;
         i = 255;
      } else {
         sprriea = this;
         i = this.spr_u201D__u00AC__uFEFF__u2014_/* $VF was: spr”¬﻿— */();
      }

      if (sprriea.spr_u2021_.spr_u2327__u00AC__uFEFF__u2014_/* $VF was: spr⌧¬﻿— */() && i == 255) {
         if ((i = this.spr_u201D__u00AC__uFEFF__u2014_/* $VF was: spr”¬﻿— */()) == 0) {
            return 255;
         } else if (i == 255) {
            this.spr_u232D_ = true;
            return 255;
         } else {
            this.spr_u224C_ = true;
            this.spr_u232C_ = 0xFF00 | i;
            return -1;
         }
      } else {
         return i;
      }
   }

   @Override
   public long skip(long i) throws IOException {
      if (this.spr_u224C_) {
         return -1L;
      }

      long j = 0L;
      if (this.spr_u2021_.spr_u2327__u00AC__uFEFF__u2014_/* $VF was: spr⌧¬﻿— */()) {
         for (long l = j; l < i; l = ++j) {
            if (this.read() == -1) {
               return j;
            }
         }
      } else {
         long k;
         if ((k = this.spr_u2021_.spr_u2031_ - this.spr_u2030_ + this.spr_u2021_.spr_u203C_) < i) {
            i = (int)k;
         }

         if ((j = this.in.skip(i)) != -1L) {
            this.spr_u2030_ += j;
         }
      }

      return j;
   }

   public sprriea(InputStream inputstream) {
      super(inputstream);
      int j = 65488;
      this.spr_u2243_ = new HashSet<>();
      this.spr_u203B_ = new HashSet<>();
      this.spr_u232C_ = -1;
      this.spr_u2030_ = 0L;
      this.spr_u232D_ = false;

      for (int i = 65488; j <= 65495; j = i) {
         this.spr_u2243_.add(i++);
      }

      this.spr_u2243_.add(65496);
      this.spr_u2243_.add(65497);
      this.spr_u2243_.add(65281);
      this.spr_u2243_.add(65520);
      this.spr_u2243_.add(65521);
      this.spr_u2243_.add(65522);
      this.spr_u2243_.add(65523);
      this.spr_u2243_.add(65524);
      this.spr_u2243_.add(65525);
      this.spr_u2243_.add(65526);
      this.spr_u2243_.add(65527);
      this.spr_u2243_.add(65528);
      this.spr_u2243_.add(65529);
      this.spr_u2243_.add(65530);
      this.spr_u2243_.add(65531);
      this.spr_u2243_.add(65532);
      this.spr_u2243_.add(65533);
      this.spr_u2243_.add(65535);
      this.spr_u203B_.add(65498);
      this.spr_u2021_ = new sprrgea(-1, 0L, -1);
   }

   public long spr_u2328__u00AC__uFEFF__u2014_/* $VF was: spr⌨¬﻿— */() {
      return this.spr_u2030_;
   }

   @Override
   public synchronized void reset() throws IOException {
      throw new IOException(sprrpja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u00106\u00101U+\u001a1U6\u00005\u0005*\u00071\u0010!"));
   }

   public sprrgea spr_u251B__u00AC__uFEFF__u2014_/* $VF was: spr┛¬﻿— */() throws IOException {
      return this.spr_u2021_;
   }

   public sprriea(File file1) throws IOException {
      this(new BufferedInputStream(new FileInputStream(file1)));
   }

   public final void spr_u25CF__u00AC__uFEFF__u2014_/* $VF was: spr●¬﻿— */(long i) throws IOException {
      long j = 0L;
      long k = 0L;
      long l = j;

      while (l < i && (k = (int)this.in.skip(i - j)) > 0L) {
         l = j += k;
      }

      this.spr_u2030_ += j;
      if (j < i) {
         throw new EOFException();
      }
   }

   @Override
   public boolean markSupported() {
      return false;
   }

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      if (this.spr_u224C_) {
         return -1;
      }

      int k = 0;
      if (this.spr_u2021_.spr_u2327__u00AC__uFEFF__u2014_/* $VF was: spr⌧¬﻿— */()) {
         for (int j1 = k; j1 < j; j1 = k) {
            int l;
            if ((l = this.read()) == -1) {
               if (k == 0) {
                  return -1;
               }
               break;
            }

            int k1 = i + k;
            byte b0 = (byte)l;
            k++;
            abyte[k1] = b0;
         }
      } else {
         long i1;
         if ((i1 = this.spr_u2021_.spr_u2031_ - this.spr_u2030_ + this.spr_u2021_.spr_u203C_) <= 0L) {
            return -1;
         }

         if (i1 < j) {
            j = (int)i1;
         }

         if ((k = this.in.read(abyte, i, j)) != -1) {
            this.spr_u2030_ += k;
         }
      }

      return k;
   }

   private int spr_u201D__u00AC__uFEFF__u2014_() throws IOException {
      int var1;
      if ((var1 = this.in.read()) != -1) {
         ++this.spr_u2030_;
      }

      return var1;
   }
}
