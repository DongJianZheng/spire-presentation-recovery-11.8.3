package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class sprhrp implements sprsia, sprhla, Cloneable {
   private static final byte[] spr_u2026_;
   public static final int spr_u203C_ = 65533;
   public sprdwp spr_u201D_;
   public long spr_u2031_;

   @Override
   public int spr_u2102__u00AC_/* $VF was: sprℂ¬ */(byte[] abyte) {
      return this.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, abyte.length);
   }

   public sprhrp spr_u251A__u00AE_/* $VF was: spr┚® */(int i) {
      if (i < 128) {
         this.spr_u2592__u00A9_/* $VF was: spr▒© */(i);
         return this;
      }

      if (i < 2048) {
         this.spr_u2592__u00A9_/* $VF was: spr▒© */(i >> 6 | 192);
         this.spr_u2592__u00A9_/* $VF was: spr▒© */(i & 63 | 128);
         return this;
      }

      if (i < 65536) {
         if (i >= 55296 && i <= 57343) {
            throw new IllegalArgumentException(
               new StringBuilder().insert(0, sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("y+I=\\ O1I!\f&C!Ie\\*E+X\u007f\f")).append(Integer.toHexString(i)).toString()
            );
         }

         this.spr_u2592__u00A9_/* $VF was: spr▒© */(i >> 12 | 224);
         this.spr_u2592__u00A9_/* $VF was: spr▒© */(i >> 6 & 63 | 128);
         this.spr_u2592__u00A9_/* $VF was: spr▒© */(i & 63 | 128);
         return this;
      } else if (i <= 1114111) {
         this.spr_u2592__u00A9_/* $VF was: spr▒© */(i >> 18 | 240);
         this.spr_u2592__u00A9_/* $VF was: spr▒© */(i >> 12 & 63 | 128);
         this.spr_u2592__u00A9_/* $VF was: spr▒© */(i >> 6 & 63 | 128);
         this.spr_u2592__u00A9_/* $VF was: spr▒© */(i & 63 | 128);
         return this;
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000606&#;0*6:s=<:6~#1:0'ds")).append(Integer.toHexString(i)).toString()
         );
      }
   }

   public sprhrp spr_u258F__u2536_/* $VF was: spr▏┶ */(sprhrp sprhrp, long i, long j) {
      if (sprhrp == null) {
         throw new IllegalArgumentException(sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("C0Xe\u0011x\f+Y)@"));
      }

      sprdtp.spr_u232D__u252B_/* $VF was: spr⌭┫ */(this.spr_u2031_, i, j);
      if (j == 0L) {
         return this;
      }

      sprhrp.spr_u2031_ += j;
      sprdwp sprdwpx = this.spr_u201D_;

      for (long l = i; l >= sprdwpx.spr_u201C_ - sprdwpx.spr_u2020_; l = i) {
         i -= sprdwpx.spr_u201C_ - sprdwpx.spr_u2020_;
         sprdwpx = sprdwpx.spr_u2018_;
      }

      for (long k = j; k > 0L; k = j) {
         sprdwp sprdwpx__local80_17 = new sprdwp(sprdwpx);
         sprdwpx__local80_17.spr_u2020_ = (int)(sprdwpx__local80_17.spr_u2020_ + i);
         sprdwpx__local80_17.spr_u201C_ = Math.min(sprdwpx__local80_17.spr_u2020_ + (int)j, sprdwpx__local80_17.spr_u201C_);
         if (sprhrp.spr_u201D_ == null) {
            sprhrp.spr_u201D_ = sprdwpx__local80_17.spr_u2018_ = sprdwpx__local80_17.spr_u00B6_ = sprdwpx__local80_17;
            k = j;
         } else {
            sprhrp.spr_u201D_.spr_u00B6_.spr_u257C__u252B_/* $VF was: spr╼┫ */(sprdwpx__local80_17);
            k = j;
         }

         j = k - (sprdwpx__local80_17.spr_u201C_ - sprdwpx__local80_17.spr_u2020_);
         i = 0L;
         sprdwpx__local80_17 = sprdwpx__local80_17.spr_u2018_;
      }

      return this;
   }

   @Override
   public String spr_u252D__u00A9_/* $VF was: spr┭© */() {
      try {
         return this.spr_u2555__u00AC_/* $VF was: spr╕¬ */(this.spr_u2031_, sprdtp.spr_u2031_);
      } catch (EOFException eofexception) {
         throw new AssertionError(eofexception);
      }
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      try {
         this.spr_u21A1__uFEFF__u2014_/* $VF was: spr↡﻿— */(this.spr_u2031_);
      } catch (EOFException eofexception) {
         throw new AssertionError(eofexception);
      }
   }

   @Override
   public String spr_u2156__u00AC_/* $VF was: spr⅖¬ */() throws EOFException {
      long i;
      if ((i = this.spr_u253A__u00AE_/* $VF was: spr┺® */((byte)10)) == -1L) {
         return this.spr_u2031_ != 0L ? this.spr_u253A__u00A9_/* $VF was: spr┺© */(this.spr_u2031_) : null;
      } else {
         return this.spr_u201C__u2535_/* $VF was: spr“┵ */(i);
      }
   }

   public sprhrp spr_u2546__u00AE_/* $VF was: spr╆® */(String s, int i, int j) {
      if (s == null) {
         throw new IllegalArgumentException(sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("-',:04~ncs0&2?"));
      }

      if (i < 0) {
         throw new IllegalAccessError(
            new StringBuilder().insert(0, sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("'I\"E+e+H Te\u0010e\u001c\u007f\f")).append(i).toString()
         );
      }

      if (j < i) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("607\u0017=:6&sbs<69:0\u001a07;+ds"))
               .append(j)
               .append(sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fy\f"))
               .append(i)
               .toString()
         );
      }

      if (j > s.length()) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */(";=:\u001a07;+~m~ *!7=9}2604*;ds"))
               .append(j)
               .append(sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f{\f"))
               .append(s.length())
               .toString()
         );
      }

      int k = i;

      label76:
      while (true) {
         for (int l1 = k; l1 < j; l1 = k) {
            char c0;
            if ((c0 = s.charAt(k)) < 128) {
               sprdwp sprdwpx;
               sprdwp sprdwpx__local167_23 = sprdwpx = this.spr_u222C__u2536_/* $VF was: spr∬┶ */(1);
               byte[] abyte = sprdwpx__local167_23.spr_u2026_;
               int i1 = sprdwpx__local167_23.spr_u201C_ - k;
               int j1 = Math.min(j, 2048 - i1);
               int i2 = i1 + k;
               byte b0 = (byte)c0;
               k++;
               abyte[i2] = b0;
               l1 = k;

               while (true) {
                  if (l1 >= j1) {
                     l1 = k;
                     break;
                  }

                  if ((c0 = s.charAt(k)) >= 128) {
                     l1 = k;
                     break;
                  }

                  i2 = i1 + k;
                  b0 = (byte)c0;
                  k++;
                  abyte[i2] = b0;
                  l1 = k;
               }

               int k1 = l1 + i1 - sprdwpx__local167_23.spr_u201C_;
               sprdwpx__local167_23.spr_u201C_ += k1;
               this.spr_u2031_ += k1;
               continue label76;
            }

            if (c0 < 2048) {
               this.spr_u2592__u00A9_/* $VF was: spr▒© */(c0 >> 6 | 192);
               int j2 = c0 & '?';
               k++;
               this.spr_u2592__u00A9_/* $VF was: spr▒© */(j2 | 128);
               continue label76;
            }

            if (c0 < '\ud800' || c0 > '\udfff') {
               this.spr_u2592__u00A9_/* $VF was: spr▒© */(c0 >> '\f' | 224);
               this.spr_u2592__u00A9_/* $VF was: spr▒© */(c0 >> 6 & 63 | 128);
               int k2 = c0 & '?';
               k++;
               this.spr_u2592__u00A9_/* $VF was: spr▒© */(k2 | 128);
               continue label76;
            }

            char c1 = k + 1 < j ? s.charAt(k + 1) : '\u0000';
            if (c0 <= '\udbff' && c1 >= '\udc00' && c1 <= '\udfff') {
               int l = 65536 + ((c0 & -55297) << 10 | c1 & -56321);
               this.spr_u2592__u00A9_/* $VF was: spr▒© */(l >> 18 | 240);
               this.spr_u2592__u00A9_/* $VF was: spr▒© */(l >> 12 & 63 | 128);
               this.spr_u2592__u00A9_/* $VF was: spr▒© */(l >> 6 & 63 | 128);
               int l2 = l & 63;
               k += 2;
               this.spr_u2592__u00A9_/* $VF was: spr▒© */(l2 | 128);
               continue label76;
            }

            k++;
            this.spr_u2592__u00A9_/* $VF was: spr▒© */(63);
         }

         return this;
      }
   }

   public sprhrp spr_u2023__u00AE_/* $VF was: spr‣® */(int i) {
      return this.spr_u2536__u00AE_/* $VF was: spr┶® */(sprdtp.spr_u2528__u252B_/* $VF was: spr┨┫ */(i));
   }

   @Override
   public long spr_u2532__u00A9_/* $VF was: spr┲© */() {
      if (this.spr_u2031_ == 0L) {
         throw new IllegalStateException(sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */(" 7);scn~c"));
      }

      long i = 0L;
      int j = 0;
      boolean flag = false;

      int i2;
      boolean continueFlag;
      do {
         sprdwp sprdwp = this.spr_u201D_;
         byte[] abyte = this.spr_u201D_.spr_u2026_;
         int k = this.spr_u201D_.spr_u2020_;
         int l = this.spr_u201D_.spr_u201C_;
         i2 = k;

         while (true) {
            if (i2 >= l) {
               i2 = k;
               break;
            }

            int i1;
            byte b0;
            long k1;
            if ((b0 = abyte[k]) >= 48 && b0 <= 57) {
               i1 = b0 - 48;
               k1 = i;
            } else if (b0 >= 97 && b0 <= 102) {
               i1 = b0 - 97 + 10;
               k1 = i;
            } else {
               if (b0 < 65 || b0 > 70) {
                  if (j == 0) {
                     throw new NumberFormatException(
                        new StringBuilder()
                           .insert(0, sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("i=\\ O1I!\f)I$H,B\"\f\u001e\u001ch\u0015$\u0001#mhj\u0018\f&D$^$O1I7\f'Y1\f2M6\fuT"))
                           .append(Integer.toHexString(b0))
                           .toString()
                     );
                  }

                  flag = true;
                  i2 = k;
                  break;
               }

               i1 = b0 - 65 + 10;
               k1 = i;
            }

            if ((k1 & -1152921504606846976L) != 0L) {
               sprhrp sprhrp = new sprhrp().spr_u2242__u00AE_/* $VF was: spr≂® */(i).spr_u2592__u00A9_/* $VF was: spr▒© */(b0);
               throw new NumberFormatException(
                  new StringBuilder()
                     .insert(0, sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010&31;!~'1<~??!96ds"))
                     .append(sprhrp.spr_u252D__u00A9_/* $VF was: spr┭© */())
                     .toString()
               );
            }

            long j1;
            long l1 = j1 = i << 4;
            k++;
            i = l1 | i1;
            j++;
            i2 = k;
         }

         if (i2 == l) {
            continueFlag = flag;
            this.spr_u201D_ = sprdwp.spr_u2153__u2506_/* $VF was: spr⅓┆ */();
            sprgvp.spr_u258A__u252B_/* $VF was: spr▊┫ */(sprdwp);
         } else {
            sprdwp.spr_u2020_ = k;
            continueFlag = flag;
         }
      } while (!continueFlag && this.spr_u201D_ != null);

      this.spr_u2031_ -= j;
      return i;
   }

   @Override
   public void spr_u21A1__uFEFF__u2014_/* $VF was: spr↡﻿— */(long i) throws EOFException {
      while (i > 0L) {
         if (this.spr_u201D_ == null) {
            throw new EOFException();
         }

         int j = (int)Math.min(i, this.spr_u201D_.spr_u201C_ - this.spr_u201D_.spr_u2020_);
         this.spr_u2031_ -= j;
         i -= j;
         this.spr_u201D_.spr_u2020_ += j;
         if (this.spr_u201D_.spr_u2020_ == this.spr_u201D_.spr_u201C_) {
            sprdwp sprdwp = this.spr_u201D_;
            this.spr_u201D_ = this.spr_u201D_.spr_u2153__u2506_/* $VF was: spr⅓┆ */();
            sprgvp.spr_u258A__u252B_/* $VF was: spr▊┫ */(sprdwp);
         }
      }
   }

   @Override
   public String spr_u253A__u00A9_/* $VF was: spr┺© */(long i) throws EOFException {
      return this.spr_u2555__u00AC_/* $VF was: spr╕¬ */(i, sprdtp.spr_u2031_);
   }

   @Override
   public byte spr_u2501__u00A9_/* $VF was: spr━© */() {
      if (this.spr_u2031_ == 0L) {
         throw new IllegalStateException(sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("_,V \fx\u0011e\u001c"));
      } else {
         sprdwp sprdwp = this.spr_u201D_;
         int i = this.spr_u201D_.spr_u2020_;
         int j = this.spr_u201D_.spr_u201C_;
         byte b0 = this.spr_u201D_.spr_u2026_[i];
         i++;
         this.spr_u2031_--;
         if (i == j) {
            this.spr_u201D_ = sprdwp.spr_u2153__u2506_/* $VF was: spr⅓┆ */();
            sprgvp.spr_u258A__u252B_/* $VF was: spr▊┫ */(sprdwp);
            return b0;
         } else {
            sprdwp.spr_u2020_ = i;
            return b0;
         }
      }
   }

   @Override
   public InputStream spr_u2512__u00AE_/* $VF was: spr┒® */() {
      return new sprhxp(this);
   }

   @Override
   public boolean spr_u2518__u00AC_/* $VF was: spr┘¬ */(long i) {
      return this.spr_u2031_ >= i;
   }

   public sprvrp spr_u2541__u2536_/* $VF was: spr╁┶ */() {
      if (this.spr_u2031_ > 2147483647L) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("-:$6~m~\u001a0';4;!p\u001e\u001f\u000b\u0001\u0005\u001f\u001f\u000b\u0016ds"))
               .append(this.spr_u2031_)
               .toString()
         );
      } else {
         return this.spr_u3181__u252B_/* $VF was: sprㆁ┫ */((int)this.spr_u2031_);
      }
   }

   @Override
   public long spr_u250F__u00AE_/* $VF was: spr┏® */() {
      if (this.spr_u2031_ == 0L) {
         throw new IllegalStateException(sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("_,V \fx\u0011e\u001c"));
      }

      long i = 0L;
      int j = 0;
      boolean flag = false;
      boolean flag1 = false;
      long k = -922337203685477580L;
      long l = -7L;

      while (true) {
         sprdwp sprdwp = this.spr_u201D_;
         byte[] abyte = this.spr_u201D_.spr_u2026_;
         int i1 = this.spr_u201D_.spr_u2020_;
         int j1 = this.spr_u201D_.spr_u201C_;
         int i2 = i1;

         while (true) {
            label74: {
               if (i2 < j1) {
                  byte b0;
                  if ((b0 = abyte[i1]) >= 48 && b0 <= 57) {
                     int k1 = 48 - b0;
                     if (i < k || i == k && k1 < l) {
                        sprhrp sprhrp = new sprhrp().spr_u2541__u00AE_/* $VF was: spr╁® */(i).spr_u2592__u00A9_/* $VF was: spr▒© */(b0);
                        if (!flag) {
                           sprhrp.spr_u2501__u00A9_/* $VF was: spr━© */();
                        }

                        throw new NumberFormatException(
                           new StringBuilder()
                              .insert(0, sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010&31;!~'1<~??!96ds"))
                              .append(sprhrp.spr_u252D__u00A9_/* $VF was: spr┭© */())
                              .toString()
                        );
                     }

                     long l1;
                     i = (l1 = i * 10L) + k1;
                     break label74;
                  }

                  if (b0 == 45 && j == 0) {
                     flag = true;
                     l--;
                     break label74;
                  }

                  if (j == 0) {
                     throw new NumberFormatException(
                        new StringBuilder()
                           .insert(0, sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000T5I&X He@ M!E+Kewu\u0001|qeC7\fb\u0001b\f&D$^$O1I7\f'Y1\f2M6\fuT"))
                           .append(Integer.toHexString(b0))
                           .toString()
                     );
                  }

                  flag1 = true;
                  i2 = i1;
               } else {
                  i2 = i1;
               }

               boolean flag2;
               if (i2 == j1) {
                  flag2 = flag1;
                  this.spr_u201D_ = sprdwp.spr_u2153__u2506_/* $VF was: spr⅓┆ */();
                  sprgvp.spr_u258A__u252B_/* $VF was: spr▊┫ */(sprdwp);
               } else {
                  sprdwp.spr_u2020_ = i1;
                  flag2 = flag1;
               }

               if (!flag2 && this.spr_u201D_ != null) {
                  break;
               }

               this.spr_u2031_ -= j;
               if (flag) {
                  return i;
               }

               return -i;
            }

            i2 = ++i1;
            j++;
         }
      }
   }

   public sprhrp spr_u2242__u00AE_/* $VF was: spr≂® */(long i) {
      if (i == 0L) {
         return this.spr_u2592__u00A9_/* $VF was: spr▒© */(48);
      }

      int j = Long.numberOfTrailingZeros(Long.highestOneBit(i)) / 4 + 1;
      sprdwp sprdwpx;
      sprdwp sprdwpx__local497_14 = sprdwpx = this.spr_u222C__u2536_/* $VF was: spr∬┶ */(j);
      byte[] abyte = sprdwpx__local497_14.spr_u2026_;
      int k = sprdwpx__local497_14.spr_u201C_ + j - 1;
      int l = sprdwpx__local497_14.spr_u201C_;

      for (int i1 = k; i1 >= l; i1 = k) {
         abyte[k] = spr_u2026_[(int)(i & 15L)];
         k--;
         i >>>= 4;
      }

      sprdwpx__local497_14.spr_u201C_ += j;
      this.spr_u2031_ += j;
      return this;
   }

   static {
      byte[] abyte = new byte[16];
      boolean flag = true;
      abyte[0] = 48;
      abyte[1] = 49;
      abyte[2] = 50;
      abyte[3] = 51;
      abyte[4] = 52;
      abyte[5] = 53;
      abyte[6] = 54;
      abyte[7] = 55;
      abyte[8] = 56;
      abyte[9] = 57;
      abyte[10] = 97;
      abyte[11] = 98;
      abyte[12] = 99;
      abyte[13] = 100;
      abyte[14] = 101;
      abyte[15] = 102;
      spr_u2026_ = abyte;
   }

   public String spr_u201C__u2535_/* $VF was: spr“┵ */(long i) throws EOFException {
      if (i > 0L && this.spr_u258E__u252B_/* $VF was: spr▎┫ */(i - 1L) == 13) {
         String s1 = this.spr_u253A__u00A9_/* $VF was: spr┺© */(i - 1L);
         this.spr_u21A1__uFEFF__u2014_/* $VF was: spr↡﻿— */(2L);
         return s1;
      } else {
         String s = this.spr_u253A__u00A9_/* $VF was: spr┺© */(i);
         this.spr_u21A1__uFEFF__u2014_/* $VF was: spr↡﻿— */(1L);
         return s;
      }
   }

   public sprhrp spr_u2046__u00AE_/* $VF was: spr⁆® */(long i) {
      return this.spr_u2542__u00AE_/* $VF was: spr╂® */(sprdtp.spr_u2553__u2523_/* $VF was: spr╓┣ */(i));
   }

   public sprhrp spr_u2122__u2042_/* $VF was: spr™⁂ */() {
      sprhrp sprhrp = new sprhrp();
      if (this.spr_u2031_ == 0L) {
         return sprhrp;
      }

      sprhrp.spr_u201D_ = new sprdwp(this.spr_u201D_);
      sprhrp.spr_u201D_.spr_u2018_ = sprhrp.spr_u201D_.spr_u00B6_ = sprhrp.spr_u201D_;

      sprdwp sprdwpx;
      for (sprdwp sprdwpx__local561_19 = sprdwpx = this.spr_u201D_.spr_u2018_; sprdwpx__local561_19 != this.spr_u201D_; sprdwpx__local561_19 = sprdwpx__local561_19) {
         sprhrp.spr_u201D_.spr_u00B6_.spr_u257C__u252B_/* $VF was: spr╼┫ */(new sprdwp(sprdwpx__local561_19));
         sprdwpx__local561_19 = sprdwpx__local561_19.spr_u2018_;
      }

      sprhrp.spr_u2031_ = this.spr_u2031_;
      return sprhrp;
   }

   @Override
   public int hashCode() {
      sprdwp sprdwp = this.spr_u201D_;
      if (this.spr_u201D_ == null) {
         return 0;
      }

      int i = 1;

      do {
         int j = sprdwp.spr_u2020_;
         int k = sprdwp.spr_u201C_;

         for (int l = j; l < k; l = j) {
            i = 31 * i + sprdwp.spr_u2026_[j++];
         }
      } while ((sprdwp = sprdwp.spr_u2018_) != this.spr_u201D_);

      return i;
   }

   public sprhrp spr_u00AE__u00AE_/* $VF was: spr®® */(sprvrp sprvrp) {
      if (sprvrp == null) {
         throw new IllegalArgumentException(sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("<**6\r',:04~ncs0&2?"));
      }

      sprvrp.spr_u2519__u2536_/* $VF was: spr┙┶ */(this);
      return this;
   }

   public sprdwp spr_u222C__u2536_/* $VF was: spr∬┶ */(int i) {
      if (i < 1 || i > 2048) {
         throw new IllegalArgumentException();
      }

      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = sprgvp.spr_u252F__u2536_/* $VF was: spr┯┶ */();
         return this.spr_u201D_.spr_u2018_ = this.spr_u201D_.spr_u00B6_ = this.spr_u201D_;
      }

      sprdwp sprdwp = this.spr_u201D_.spr_u00B6_;
      if (this.spr_u201D_.spr_u00B6_.spr_u201C_ + i > 2048 || !sprdwp.spr_u2031_) {
         sprdwp = sprdwp.spr_u257C__u252B_/* $VF was: spr╼┫ */(sprgvp.spr_u252F__u2536_/* $VF was: spr┯┶ */());
      }

      return sprdwp;
   }

   @Override
   public spratp spr_u2527__u00A9_/* $VF was: spr┧© */() {
      return spratp.spr_u201D_;
   }

   public sprhrp spr_u250D__u00AE_/* $VF was: spr┍® */(String s) {
      return this.spr_u2546__u00AE_/* $VF was: spr╆® */(s, 0, s.length());
   }

   @Override
   public long spr_u257B__u00A9_/* $VF was: spr╻© */() {
      if (this.spr_u2031_ < 8L) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("6E?Ie\u0010e\u0014\u007f\f")).append(this.spr_u2031_).toString()
         );
      } else {
         sprdwp sprdwp = this.spr_u201D_;
         int i = this.spr_u201D_.spr_u2020_;
         int j = this.spr_u201D_.spr_u201C_;
         if (this.spr_u201D_.spr_u201C_ - i < 8) {
            return (this.spr_u2519__u00AC_/* $VF was: spr┙¬ */() & 4294967295L) << 32 | this.spr_u2519__u00AC_/* $VF was: spr┙¬ */() & 4294967295L;
         } else {
            byte[] abyte = sprdwp.spr_u2026_;
            long l = abyte[i];
            i++;
            l = (l & 255L) << 56;
            long i1 = abyte[i];
            i++;
            l |= (i1 & 255L) << 48;
            i1 = abyte[i];
            i++;
            l |= (i1 & 255L) << 40;
            i1 = abyte[i];
            i++;
            l |= (i1 & 255L) << 32;
            i1 = abyte[i];
            i++;
            l |= (i1 & 255L) << 24;
            i1 = abyte[i];
            i++;
            l |= (i1 & 255L) << 16;
            i1 = abyte[i];
            i++;
            l |= (i1 & 255L) << 8;
            i1 = abyte[i];
            i++;
            long k = l | i1 & 255L;
            this.spr_u2031_ -= 8L;
            if (i == j) {
               this.spr_u201D_ = sprdwp.spr_u2153__u2506_/* $VF was: spr⅓┆ */();
               sprgvp.spr_u258A__u252B_/* $VF was: spr▊┫ */(sprdwp);
               return k;
            } else {
               sprdwp.spr_u2020_ = i;
               return k;
            }
         }
      }
   }

   @Override
   public sprvrp spr_u232E__u00A9_/* $VF was: spr⌮© */(long i) throws EOFException {
      return new sprvrp(this.spr_u2529__u00A9_/* $VF was: spr┩© */(i));
   }

   @Override
   public sprhla spr_u25A8__u00AE_/* $VF was: spr▨® */() {
      return this;
   }

   @Override
   public sprhrp spr_u2476__u00AC_/* $VF was: spr⑶¬ */() {
      return this;
   }

   public sprhrp spr_u2542__u00AE_/* $VF was: spr╂® */(long i) {
      sprdwp sprdwp = this.spr_u222C__u2536_/* $VF was: spr∬┶ */(8);
      byte[] abyte = sprdwp.spr_u2026_;
      int j = sprdwp.spr_u201C_;
      int i4 = j;
      long j4 = i >>> 56;
      j++;
      abyte[i4] = (byte)(j4 & 255L);
      int l3 = j;
      long i2 = i >>> 48;
      j++;
      abyte[l3] = (byte)(i2 & 255L);
      int k3 = j;
      long l1 = i >>> 40;
      j++;
      abyte[k3] = (byte)(l1 & 255L);
      int j3 = j;
      long k1 = i >>> 32;
      j++;
      abyte[j3] = (byte)(k1 & 255L);
      int i3 = j;
      long j1 = i >>> 24;
      j++;
      abyte[i3] = (byte)(j1 & 255L);
      int l2 = j;
      long i1 = i >>> 16;
      j++;
      abyte[l2] = (byte)(i1 & 255L);
      int k2 = j;
      long l = i >>> 8;
      j++;
      abyte[k2] = (byte)(l & 255L);
      int j2 = j;
      long k = i & 255L;
      j++;
      abyte[j2] = (byte)k;
      sprdwp.spr_u201C_ = j;
      this.spr_u2031_ += 8L;
      return this;
   }

   @Override
   public int spr_u233C__u00A9_/* $VF was: spr⌼© */() throws EOFException {
      if (this.spr_u2031_ == 0L) {
         throw new EOFException();
      }

      byte b0;
      int i;
      byte b1;
      int j;
      sprhrp sprhrp;
      if (((b0 = this.spr_u258E__u252B_/* $VF was: spr▎┫ */(0L)) & 128) == 0) {
         i = b0 & 127;
         b1 = 1;
         j = 0;
         sprhrp = this;
      } else if ((b0 & 224) == 192) {
         i = b0 & 31;
         b1 = 2;
         j = 128;
         sprhrp = this;
      } else if ((b0 & 240) == 224) {
         i = b0 & 15;
         b1 = 3;
         j = 2048;
         sprhrp = this;
      } else {
         if ((b0 & 248) != 240) {
            this.spr_u21A1__uFEFF__u2014_/* $VF was: spr↡﻿— */(1L);
            return 65533;
         }

         i = b0 & 7;
         b1 = 4;
         j = 65536;
         sprhrp = this;
      }

      if (sprhrp.spr_u2031_ < b1) {
         throw new EOFException(
            new StringBuilder()
               .insert(0, sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */(" 7);sbs"))
               .append(b1)
               .append(": ")
               .append(this.spr_u2031_)
               .append(sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u00041Ce^ M!\f&C!Ie\\*E+Xe\\7I#E=I!\fuT"))
               .append(Integer.toHexString(b0))
               .append(")")
               .toString()
         );
      }

      int k;
      for (int i1 = k = 1; i1 < b1; i1 = ++k) {
         byte b2;
         if (((b2 = this.spr_u258E__u252B_/* $VF was: spr▎┫ */(k)) & 192) != 128) {
            this.spr_u21A1__uFEFF__u2014_/* $VF was: spr↡﻿— */(k);
            return 65533;
         }

         int l;
         i = (l = i << 6) | b2 & 63;
      }

      this.spr_u21A1__uFEFF__u2014_/* $VF was: spr↡﻿— */(b1);
      if (i > 1114111) {
         return 65533;
      } else if (i >= 55296 && i <= 57343) {
         return 65533;
      } else {
         return i < j ? 65533 : i;
      }
   }

   @Override
   public byte[] spr_u2021__u00AE_/* $VF was: spr‡® */() {
      try {
         return this.spr_u2529__u00A9_/* $VF was: spr┩© */(this.spr_u2031_);
      } catch (EOFException eofexception) {
         throw new AssertionError(eofexception);
      }
   }

   public byte spr_u258E__u252B_/* $VF was: spr▎┫ */(long i) {
      sprdtp.spr_u232D__u252B_/* $VF was: spr⌭┫ */(this.spr_u2031_, i, 1L);
      sprdwp sprdwpx;
      sprdwp sprdwpx__local820_14 = sprdwpx = this.spr_u201D_;

      while (true) {
         int j = sprdwpx__local820_14.spr_u201C_ - sprdwpx__local820_14.spr_u2020_;
         if (i < j) {
            return sprdwpx__local820_14.spr_u2026_[sprdwpx__local820_14.spr_u2020_ + (int)i];
         }

         i -= j;
         sprdwpx__local820_14 = sprdwpx__local820_14 = sprdwpx__local820_14.spr_u2018_;
      }
   }

   public sprhrp spr_u215C__u2020_/* $VF was: spr⅜† */(OutputStream outputstream) throws IOException {
      return this.spr_u2030__u2536_/* $VF was: spr‰┶ */(outputstream, this.spr_u2031_);
   }

   @Override
   public void spr_u2590__u00AC_/* $VF was: spr▐¬ */(long i) throws EOFException {
      if (this.spr_u2031_ < i) {
         throw new EOFException();
      }
   }

   @Override
   public void close() {
   }

   @Override
   public String spr_u252B__u00A9_/* $VF was: spr┫© */() throws EOFException {
      long i;
      if ((i = this.spr_u253A__u00AE_/* $VF was: spr┺® */((byte)10)) == -1L) {
         sprhrp sprhrp = new sprhrp();
         this.spr_u258F__u2536_/* $VF was: spr▏┶ */(sprhrp, 0L, Math.min(32L, this.spr_u2031_));
         throw new EOFException(
            new StringBuilder()
               .insert(0, sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f0s0<*s8<+=:i~ 7);n"))
               .append(this.spr_u2339_/* $VF was: spr⌹ */())
               .append(sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f&C+X B1\u0011"))
               .append(sprhrp.spr_u2554__u00AC_/* $VF was: spr╔¬ */().spr_u215C__u2536_/* $VF was: spr⅜┶ */())
               .append(sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("}p}"))
               .toString()
         );
      } else {
         return this.spr_u201C__u2535_/* $VF was: spr“┵ */(i);
      }
   }

   public sprhrp spr_u2030__u2536_/* $VF was: spr‰┶ */(OutputStream outputstream, long i) throws IOException {
      if (outputstream == null) {
         throw new IllegalArgumentException(sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("C0Xe\u0011x\f+Y)@"));
      }

      sprdtp.spr_u232D__u252B_/* $VF was: spr⌭┫ */(this.spr_u2031_, 0L, i);
      sprdwp sprdwpx = this.spr_u201D_;

      while (i > 0L) {
         int j = (int)Math.min(i, sprdwpx.spr_u201C_ - sprdwpx.spr_u2020_);
         outputstream.write(sprdwpx.spr_u2026_, sprdwpx.spr_u2020_, j);
         sprdwpx.spr_u2020_ += j;
         this.spr_u2031_ -= j;
         i -= j;
         if (sprdwpx.spr_u2020_ == sprdwpx.spr_u201C_) {
            sprdwp sprdwpx__local883_20 = sprdwpx;
            this.spr_u201D_ = sprdwpx__local883_20 = sprdwpx__local883_20.spr_u2153__u2506_/* $VF was: spr⅓┆ */();
            sprgvp.spr_u258A__u252B_/* $VF was: spr▊┫ */(sprdwpx__local883_20);
         }
      }

      return this;
   }

   @Override
   public sprhla spr_u2510__u00AE_/* $VF was: spr┐® */(sprrca sprrca, long i) throws IOException {
      long k = i;

      while (k > 0L) {
         long j;
         if ((j = sprrca.spr_u251F__u00A9_/* $VF was: spr┟© */(this, i)) == -1L) {
            throw new EOFException();
         }

         k = i -= j;
      }

      return this;
   }

   public sprhrp spr_u2536__u2536_/* $VF was: spr┶┶ */(InputStream inputstream) throws IOException {
      this.spr_u2555__u2536_/* $VF was: spr╕┶ */(inputstream, Long.MAX_VALUE, true);
      return this;
   }

   public sprhrp spr_u2592__u00A9_/* $VF was: spr▒© */(int i) {
      sprdwp sprdwp;
      (sprdwp = this.spr_u222C__u2536_/* $VF was: spr∬┶ */(1)).spr_u2026_[sprdwp.spr_u201C_++] = (byte)i;
      this.spr_u2031_++;
      return this;
   }

   public sprhrp spr_u2440__u2536_/* $VF was: spr⑀┶ */(OutputStream outputstream) throws IOException {
      return this.spr_u250D__u2536_/* $VF was: spr┍┶ */(outputstream, 0L, this.spr_u2031_);
   }

   public sprhrp spr_u2022__u00AE_/* $VF was: spr•® */(int i) {
      sprdwp sprdwp = this.spr_u222C__u2536_/* $VF was: spr∬┶ */(2);
      byte[] abyte = sprdwp.spr_u2026_;
      int j = sprdwp.spr_u201C_;
      int l = j;
      int i1 = i >>> 8;
      j++;
      abyte[l] = (byte)(i1 & 0xFF);
      int k = j;
      l = i & 0xFF;
      j++;
      abyte[k] = (byte)l;
      sprdwp.spr_u201C_ = j;
      this.spr_u2031_ += 2L;
      return this;
   }

   @Override
   public long spr_u2440__u00A9_/* $VF was: spr⑀© */() {
      return sprdtp.spr_u2553__u2523_/* $VF was: spr╓┣ */(this.spr_u257B__u00A9_/* $VF was: spr╻© */());
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (!(object instanceof sprhrp)) {
         return false;
      }

      sprhrp sprhrp = (sprhrp)object;
      if (this.spr_u2031_ != sprhrp.spr_u2031_) {
         return false;
      }

      if (this.spr_u2031_ == 0L) {
         return true;
      }

      sprdwp sprdwpx = this.spr_u201D_;
      sprdwp sprdwpx__local966_14 = sprhrp.spr_u201D_;
      int i = sprdwpx__local966_14.spr_u2020_;
      int j = sprhrp.spr_u201D_.spr_u2020_;
      long k;
      long k1 = k = 0L;

      while (k1 < this.spr_u2031_) {
         long l = Math.min(sprdwpx__local966_14.spr_u201C_ - i, sprdwpx__local966_14.spr_u201C_ - j);

         int i1;
         for (int j1 = i1 = 0; j1 < l; j1 = ++i1) {
            byte b0 = sprdwpx__local966_14.spr_u2026_[i];
            i++;
            byte b1 = sprdwpx__local966_14.spr_u2026_[j];
            j++;
            if (b0 != b1) {
               return false;
            }
         }

         if (i == sprdwpx__local966_14.spr_u201C_) {
            i = (sprdwpx__local966_14 = sprdwpx__local966_14.spr_u2018_).spr_u2020_;
         }

         if (j == sprdwpx__local966_14.spr_u201C_) {
            j = (sprdwpx__local966_14 = sprdwpx__local966_14.spr_u2018_).spr_u2020_;
         }

         k1 = k += l;
      }

      return true;
   }

   public sprhrp spr_u250D__u2536_/* $VF was: spr┍┶ */(OutputStream outputstream, long i, long j) throws IOException {
      if (outputstream == null) {
         throw new IllegalArgumentException(sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("<+'~ncs0&2?"));
      }

      sprdtp.spr_u232D__u252B_/* $VF was: spr⌭┫ */(this.spr_u2031_, i, j);
      if (j == 0L) {
         return this;
      }

      sprdwp sprdwp = this.spr_u201D_;

      for (long j1 = i; j1 >= sprdwp.spr_u201C_ - sprdwp.spr_u2020_; j1 = i) {
         i -= sprdwp.spr_u201C_ - sprdwp.spr_u2020_;
         sprdwp = sprdwp.spr_u2018_;
      }

      for (long i1 = j; i1 > 0L; i1 = j) {
         int k = (int)(sprdwp.spr_u2020_ + i);
         int l = (int)Math.min(sprdwp.spr_u201C_ - k, j);
         outputstream.write(sprdwp.spr_u2026_, k, l);
         j -= l;
         i = 0L;
         sprdwp = sprdwp.spr_u2018_;
      }

      return this;
   }

   @Override
   public long spr_u257C__u00AE_/* $VF was: spr╼® */(sprwda sprwda) throws IOException {
      long i = this.spr_u2031_;
      if (this.spr_u2031_ > 0L) {
         sprwda.spr_u00A7__u2122_/* $VF was: spr§™ */(this, i);
      }

      return i;
   }

   public sprhrp spr_u2042__u00AE_/* $VF was: spr⁂® */(String s, Charset charset) {
      return this.spr_u201D__u2122_/* $VF was: spr”™ */(s, 0, s.length(), charset);
   }

   @Override
   public void spr_u00A7__u2122_/* $VF was: spr§™ */(sprhrp sprhrp, long i) {
      if (sprhrp == null) {
         throw new IllegalArgumentException(sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("6C0^&Ie\u0011x\f+Y)@"));
      }

      if (sprhrp == this) {
         throw new IllegalArgumentException(sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("-<+!=6~ncs*;7 "));
      }

      sprdtp.spr_u232D__u252B_/* $VF was: spr⌭┫ */(sprhrp.spr_u2031_, 0L, i);
      long k = i;

      while (k > 0L) {
         if (i < sprhrp.spr_u201D_.spr_u201C_ - sprhrp.spr_u201D_.spr_u2020_) {
            sprdwp sprdwpxx = this.spr_u201D_ != null ? this.spr_u201D_.spr_u00B6_ : null;
            if (sprdwpxx != null && sprdwpxx.spr_u2031_ && i + sprdwpxx.spr_u201C_ - (sprdwpxx.spr_u201D_ ? 0 : sprdwpxx.spr_u2020_) <= 2048L) {
               sprhrp.spr_u201D_.spr_u2585__u252B_/* $VF was: spr▅┫ */(sprdwpxx, (int)i);
               sprhrp.spr_u2031_ -= i;
               this.spr_u2031_ += i;
               return;
            }

            sprhrp.spr_u201D_ = sprhrp.spr_u201D_.spr_u2018__u2536_/* $VF was: spr‘┶ */((int)i);
         }

         sprdwp sprdwp = sprhrp.spr_u201D_;
         long j = sprhrp.spr_u201D_.spr_u201C_ - sprdwp.spr_u2020_;
         sprhrp.spr_u201D_ = sprdwp.spr_u2153__u2506_/* $VF was: spr⅓┆ */();
         sprhrp sprhrpx;
         if (this.spr_u201D_ == null) {
            this.spr_u201D_ = sprdwp;
            this.spr_u201D_.spr_u2018_ = this.spr_u201D_.spr_u00B6_ = this.spr_u201D_;
            sprhrpx = sprhrp;
         } else {
            sprdwp sprdwpx = this.spr_u201D_.spr_u00B6_;
            sprdwpx = this.spr_u201D_.spr_u00B6_.spr_u257C__u252B_/* $VF was: spr╼┫ */(sprdwp);
            sprhrpx = sprhrp;
            sprdwpx.spr_u322B__u20E1__u252B_/* $VF was: spr㈫⃡┫ */();
         }

         sprhrpx.spr_u2031_ -= j;
         this.spr_u2031_ += j;
         k = i -= j;
      }
   }

   @Override
   public boolean spr_u2550__u00A9_/* $VF was: spr═© */() {
      return this.spr_u2031_ == 0L;
   }

   public sprhrp spr_u25A1__u00A9_/* $VF was: spr□© */(byte[] abyte) {
      if (abyte == null) {
         throw new IllegalArgumentException(sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("-<+!=6~ncs0&2?"));
      } else {
         return this.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
      }
   }

   public sprhrp spr_u2500__u00AE_/* $VF was: spr─® */() {
      return this;
   }

   @Override
   public long spr_u2587__u00AC_/* $VF was: spr▇¬ */(byte i, long j) {
      if (j < 0L) {
         throw new IllegalArgumentException(sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("J7C(e+H Te\u0010e\u001c"));
      }

      sprdwp sprdwp = this.spr_u201D_;
      if (this.spr_u201D_ == null) {
         return -1L;
      }

      long k = 0L;

      do {
         int l = sprdwp.spr_u201C_ - sprdwp.spr_u2020_;
         long k1;
         if (j >= l) {
            j -= l;
            k1 = k;
         } else {
            byte[] abyte = sprdwp.spr_u2026_;
            int i1 = (int)(sprdwp.spr_u2020_ + j);
            int j1 = sprdwp.spr_u201C_;

            for (int l1 = i1; l1 < j1; l1 = ++i1) {
               if (abyte[i1] == i) {
                  return k + i1 - sprdwp.spr_u2020_;
               }
            }

            j = 0L;
            k1 = k;
         }

         k = k1 + l;
      } while ((sprdwp = sprdwp.spr_u2018_) != this.spr_u201D_);

      return -1L;
   }

   @Override
   public long spr_u25A0__u00A9_/* $VF was: spr■© */(sprvrp sprvrp, long i) throws IOException {
      if (sprvrp.spr_u2339_/* $VF was: spr⌹ */() == 0) {
         throw new IllegalArgumentException(sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("<**6-s7 ~63#**"));
      }

      for (sprhrp sprhrp = this; (i = sprhrp.spr_u2587__u00AC_/* $VF was: spr▇¬ */(sprvrp.spr_u2583__u224C_/* $VF was: spr▃≌ */(0), i)) != -1L; sprhrp = this) {
         if (this.spr_u2523__u2536_/* $VF was: spr┣┶ */(i, sprvrp)) {
            return i;
         }

         i++;
      }

      return -1L;
   }

   @Override
   public long spr_u2533__u00A9_/* $VF was: spr┳© */(sprvrp sprvrp) throws IOException {
      return this.spr_u25A0__u00A9_/* $VF was: spr■© */(sprvrp, 0L);
   }

   public sprhrp spr_u2536__u00AE_/* $VF was: spr┶® */(int i) {
      sprdwp sprdwp = this.spr_u222C__u2536_/* $VF was: spr∬┶ */(4);
      byte[] abyte = sprdwp.spr_u2026_;
      int j = sprdwp.spr_u201C_;
      int j1 = j;
      int k1 = i >>> 24;
      j++;
      abyte[j1] = (byte)(k1 & 0xFF);
      int i1 = j;
      j1 = i >>> 16;
      j++;
      abyte[i1] = (byte)(j1 & 0xFF);
      int l = j;
      i1 = i >>> 8;
      j++;
      abyte[l] = (byte)(i1 & 0xFF);
      int k = j;
      l = i & 0xFF;
      j++;
      abyte[k] = (byte)l;
      sprdwp.spr_u201C_ = j;
      this.spr_u2031_ += 4L;
      return this;
   }

   @Override
   public short spr_u2592__u00AE_/* $VF was: spr▒® */() {
      if (this.spr_u2031_ < 2L) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("6E?Ie\u0010e\u001e\u007f\f")).append(this.spr_u2031_).toString()
         );
      }

      sprdwp sprdwp = this.spr_u201D_;
      int i = this.spr_u201D_.spr_u2020_;
      int j = this.spr_u201D_.spr_u201C_;
      if (this.spr_u201D_.spr_u201C_ - i < 2) {
         return (short)((this.spr_u2501__u00A9_/* $VF was: spr━© */() & 255) << 8 | this.spr_u2501__u00A9_/* $VF was: spr━© */() & 0xFF);
      }

      byte[] abyte = sprdwp.spr_u2026_;
      int i1 = abyte[i] & 255;
      i++;
      i1 <<= 8;
      int j1 = abyte[i] & 255;
      i++;
      int k = i1 | j1;
      this.spr_u2031_ -= 2L;
      int l;
      if (i == j) {
         l = k;
         this.spr_u201D_ = sprdwp.spr_u2153__u2506_/* $VF was: spr⅓┆ */();
         sprgvp.spr_u258A__u252B_/* $VF was: spr▊┫ */(sprdwp);
      } else {
         sprdwp.spr_u2020_ = i;
         l = k;
      }

      return (short)l;
   }

   @Override
   public int spr_u2519__u00AC_/* $VF was: spr┙¬ */() {
      if (this.spr_u2031_ < 4L) {
         throw new IllegalStateException(new StringBuilder().insert(0, sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("-:$6~o~gds")).append(this.spr_u2031_).toString());
      } else {
         sprdwp sprdwp = this.spr_u201D_;
         int i = this.spr_u201D_.spr_u2020_;
         int j = this.spr_u201D_.spr_u201C_;
         if (this.spr_u201D_.spr_u201C_ - i < 4) {
            return (this.spr_u2501__u00A9_/* $VF was: spr━© */() & 0xFF) << 24
               | (this.spr_u2501__u00A9_/* $VF was: spr━© */() & 0xFF) << 16
               | (this.spr_u2501__u00A9_/* $VF was: spr━© */() & 0xFF) << 8
               | this.spr_u2501__u00A9_/* $VF was: spr━© */() & 0xFF;
         } else {
            byte[] abyte = sprdwp.spr_u2026_;
            int l = abyte[i] & 255;
            i++;
            l <<= 24;
            int i1 = abyte[i] & 255;
            i++;
            l |= i1 << 16;
            i1 = abyte[i] & 255;
            i++;
            l |= i1 << 8;
            i1 = abyte[i] & 255;
            i++;
            int k = l | i1;
            this.spr_u2031_ -= 4L;
            if (i == j) {
               this.spr_u201D_ = sprdwp.spr_u2153__u2506_/* $VF was: spr⅓┆ */();
               sprgvp.spr_u258A__u252B_/* $VF was: spr▊┫ */(sprdwp);
               return k;
            } else {
               sprdwp.spr_u2020_ = i;
               return k;
            }
         }
      }
   }

   public long spr_u3028__u252B_/* $VF was: spr〨┫ */() {
      long i = this.spr_u2031_;
      if (this.spr_u2031_ == 0L) {
         return 0L;
      }

      sprdwp sprdwp = this.spr_u201D_.spr_u00B6_;
      if (this.spr_u201D_.spr_u00B6_.spr_u201C_ < 2048 && sprdwp.spr_u2031_) {
         i -= sprdwp.spr_u201C_ - sprdwp.spr_u2020_;
      }

      return i;
   }

   public long spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_;
   }

   @Override
   public String spr_u25A4__u00AC_/* $VF was: spr▤¬ */(Charset charset) {
      try {
         return this.spr_u2555__u00AC_/* $VF was: spr╕¬ */(this.spr_u2031_, charset);
      } catch (EOFException eofexception) {
         throw new AssertionError(eofexception);
      }
   }

   @Override
   public long spr_u251F__u00A9_/* $VF was: spr┟© */(sprhrp sprhrp, long i) {
      if (sprhrp == null) {
         throw new IllegalArgumentException(sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("6E+Ge\u0011x\f+Y)@"));
      }

      if (i < 0L) {
         throw new IllegalArgumentException(new StringBuilder().insert(0, sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("1'';\u00101&0'~o~cds")).append(i).toString());
      }

      if (this.spr_u2031_ == 0L) {
         return -1L;
      }

      if (i > this.spr_u2031_) {
         i = this.spr_u2031_;
      }

      sprhrp.spr_u00A7__u2122_/* $VF was: spr§™ */(this, i);
      return i;
   }

   public boolean spr_u2523__u2536_/* $VF was: spr┣┶ */(long i, sprvrp sprvrp) {
      int j = sprvrp.spr_u2339_/* $VF was: spr⌹ */();
      if (this.spr_u2031_ - i < j) {
         return false;
      }

      int k;
      for (int l = k = 0; l < j; l = ++k) {
         if (this.spr_u258E__u252B_/* $VF was: spr▎┫ */(i + k) != sprvrp.spr_u2583__u224C_/* $VF was: spr▃≌ */(k)) {
            return false;
         }
      }

      return true;
   }

   @Override
   public short spr_u2503__u00A9_/* $VF was: spr┃© */() {
      return sprdtp.spr_u258D__u2536_/* $VF was: spr▍┶ */(this.spr_u2592__u00AE_/* $VF was: spr▒® */());
   }

   @Override
   public void spr_u224C__u00A9_/* $VF was: spr≌© */(sprhrp sprhrp, long i) throws EOFException {
      if (this.spr_u2031_ < i) {
         sprhrp.spr_u00A7__u2122_/* $VF was: spr§™ */(this, this.spr_u2031_);
         throw new EOFException();
      }

      sprhrp.spr_u00A7__u2122_/* $VF was: spr§™ */(this, i);
   }

   public sprhrp spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new IllegalArgumentException(sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("6C0^&Ie\u0011x\f+Y)@"));
      }

      sprdtp.spr_u232D__u252B_/* $VF was: spr⌭┫ */(abyte.length, i, j);
      int k = i + j;

      for (int i1 = i; i1 < k; i1 = i) {
         sprdwp sprdwp = this.spr_u222C__u2536_/* $VF was: spr∬┶ */(1);
         int l = Math.min(k - i, 2048 - sprdwp.spr_u201C_);
         System.arraycopy(abyte, i, sprdwp.spr_u2026_, sprdwp.spr_u201C_, l);
         i += l;
         sprdwp.spr_u201C_ += l;
      }

      this.spr_u2031_ += j;
      return this;
   }

   @Override
   public long spr_u2158__u00AC_/* $VF was: spr⅘¬ */(sprvrp sprvrp, long i) {
      if (i < 0L) {
         throw new IllegalArgumentException(sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("5,<3\u001a07;+~o~c"));
      }

      sprdwp sprdwp = this.spr_u201D_;
      if (this.spr_u201D_ == null) {
         return -1L;
      }

      long j = 0L;
      byte[] abyte = sprvrp.spr_u21C7_/* $VF was: spr⇇ */();

      do {
         int k = sprdwp.spr_u201C_ - sprdwp.spr_u2020_;
         long i2;
         if (i >= k) {
            i -= k;
            i2 = j;
         } else {
            byte[] abyte1 = sprdwp.spr_u2026_;
            long l = sprdwp.spr_u2020_ + i;
            long i1 = sprdwp.spr_u201C_;

            for (long j2 = l; j2 < i1; j2 = ++l) {
               byte b0 = abyte1[(int)l];
               byte[] abyte2 = abyte;
               int j1 = abyte.length;

               int k1;
               for (int l1 = k1 = 0; l1 < j1; l1 = ++k1) {
                  byte b1 = abyte2[k1];
                  if (b0 == b1) {
                     return j + l - sprdwp.spr_u2020_;
                  }
               }
            }

            i = 0L;
            i2 = j;
         }

         j = i2 + k;
      } while ((sprdwp = sprdwp.spr_u2018_) != this.spr_u201D_);

      return -1L;
   }

   @Override
   public sprvrp spr_u2554__u00AC_/* $VF was: spr╔¬ */() {
      return new sprvrp(this.spr_u2021__u00AE_/* $VF was: spr‡® */());
   }

   @Override
   public long spr_u2579__u00AE_/* $VF was: spr╹® */(sprrca sprrca) throws IOException {
      if (sprrca == null) {
         throw new IllegalArgumentException(sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("6C0^&Ie\u0011x\f+Y)@"));
      }

      long i = 0L;

      long j;
      for (sprrca sprrcax = sprrca; (j = sprrcax.spr_u251F__u00A9_/* $VF was: spr┟© */(this, 2048L)) != -1L; sprrcax = sprrca) {
         i += j;
      }

      return i;
   }

   public sprhrp spr_u2511__u00AE_/* $VF was: spr┑® */(int i) {
      return this.spr_u2022__u00AE_/* $VF was: spr•® */(sprdtp.spr_u258D__u2536_/* $VF was: spr▍┶ */((short)i));
   }

   @Override
   public long spr_u253A__u00AE_/* $VF was: spr┺® */(byte i) {
      return this.spr_u2587__u00AC_/* $VF was: spr▇¬ */((byte)i, 0L);
   }

   public sprhrp spr_u201D__u2122_/* $VF was: spr”™ */(String s, int i, int j, Charset charset) {
      if (s == null) {
         throw new IllegalArgumentException(sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("-',:04~ncs0&2?"));
      }

      if (i < 0) {
         throw new IllegalAccessError(
            new StringBuilder().insert(0, sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("'I\"E+e+H Te\u0010e\u001c\u007f\f")).append(i).toString()
         );
      }

      if (j < i) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("607\u0017=:6&sbs<69:0\u001a07;+ds"))
               .append(j)
               .append(sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fy\f"))
               .append(i)
               .toString()
         );
      }

      if (j > s.length()) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */(";=:\u001a07;+~m~ *!7=9}2604*;ds"))
               .append(j)
               .append(sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f{\f"))
               .append(s.length())
               .toString()
         );
      }

      if (charset == null) {
         throw new IllegalArgumentException(sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("062, ;'~ncs0&2?"));
      }

      if (charset.equals(sprdtp.spr_u2031_)) {
         return this.spr_u250D__u00AE_/* $VF was: spr┍® */(s);
      }

      byte[] abyte = s.substring(i, j).getBytes(charset);
      return this.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
   }

   @Override
   public void flush() {
   }

   public List<Integer> spr_u2019__u2536_/* $VF was: spr’┶ */() {
      if (this.spr_u201D_ == null) {
         return Collections.emptyList();
      }

      ArrayList arraylist;
      (arraylist = new ArrayList()).add(this.spr_u201D_.spr_u201C_ - this.spr_u201D_.spr_u2020_);
      sprdwp sprdwpx = this.spr_u201D_.spr_u2018_;

      for (sprdwp sprdwpx__local1507_19 = sprdwpx; sprdwpx__local1507_19 != this.spr_u201D_; sprdwpx__local1507_19 = sprdwpx__local1507_19) {
         arraylist.add(sprdwpx__local1507_19.spr_u201C_ - sprdwpx__local1507_19.spr_u2020_);
         sprdwpx__local1507_19 = sprdwpx__local1507_19.spr_u2018_;
      }

      return arraylist;
   }

   @Override
   public OutputStream spr_u2520__u00AE_/* $VF was: spr┠® */() {
      return new sprdrp(this);
   }

   @Override
   public long spr_u3027__u00AE_/* $VF was: spr〧® */(sprvrp sprvrp) {
      return this.spr_u2158__u00AC_/* $VF was: spr⅘¬ */(sprvrp, 0L);
   }

   public sprhrp spr_u2541__u00AE_/* $VF was: spr╁® */(long i) {
      if (i == 0L) {
         return this.spr_u2592__u00A9_/* $VF was: spr▒© */(48);
      }

      boolean flag = false;
      if (i < 0L) {
         if ((i = -i) < 0L) {
            return this.spr_u250D__u00AE_/* $VF was: spr┍® */(sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u0015w\u001ev\u001fr\u001eu\u001fs\u0014p\u0018r\u001bp\u0014u\u0014"));
         }

         flag = true;
      }

      int j = i < 100000000L
         ? (i < 10000L ? (i < 100L ? (i < 10L ? 1 : 2) : (i < 1000L ? 3 : 4)) : (i < 1000000L ? (i < 100000L ? 5 : 6) : (i < 10000000L ? 7 : 8)))
         : (
            i < 1000000000000L
               ? (i < 10000000000L ? (i < 1000000000L ? 9 : 10) : (i < 100000000000L ? 11 : 12))
               : (
                  i < 1000000000000000L
                     ? (i < 10000000000000L ? 13 : (i < 100000000000000L ? 14 : 15))
                     : (i < 100000000000000000L ? (i < 10000000000000000L ? 16 : 17) : (i < 1000000000000000000L ? 18 : 19))
               )
         );
      if (flag) {
         j++;
      }

      sprdwp sprdwpx;
      sprdwp sprdwpx__local1555_14 = sprdwpx = this.spr_u222C__u2536_/* $VF was: spr∬┶ */(j);
      byte[] abyte = sprdwpx__local1555_14.spr_u2026_;
      int k = sprdwpx__local1555_14.spr_u201C_ + j;

      for (long i1 = i; i1 != 0L; i1 = i /= 10L) {
         long j1 = i % 10L;
         k--;
         int l = (int)j1;
         abyte[k] = spr_u2026_[l];
      }

      if (flag) {
         abyte[--k] = 45;
      }

      sprdwpx__local1555_14.spr_u201C_ += j;
      this.spr_u2031_ += j;
      return this;
   }

   @Override
   public String spr_u2555__u00AC_/* $VF was: spr╕¬ */(long i, Charset charset) throws EOFException {
      sprdtp.spr_u232D__u252B_/* $VF was: spr⌭┫ */(this.spr_u2031_, 0L, i);
      if (charset == null) {
         throw new IllegalArgumentException(sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("062, ;'~ncs0&2?"));
      }

      if (i > 2147483647L) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("N<X o*Y+Xe\u0012ee+X K ^ka\u0004t\u001az\u0004`\u0010i\u007f\f"))
               .append(i)
               .toString()
         );
      }

      if (i == 0L) {
         return "";
      }

      sprdwp sprdwp = this.spr_u201D_;
      if (this.spr_u201D_.spr_u2020_ + i > sprdwp.spr_u201C_) {
         return new String(this.spr_u2529__u00A9_/* $VF was: spr┩© */(i), charset);
      }

      String s = new String(sprdwp.spr_u2026_, sprdwp.spr_u2020_, (int)i, charset);
      sprdwp.spr_u2020_ = (int)(sprdwp.spr_u2020_ + i);
      this.spr_u2031_ -= i;
      if (sprdwp.spr_u2020_ == sprdwp.spr_u201C_) {
         this.spr_u201D_ = sprdwp.spr_u2153__u2506_/* $VF was: spr⅓┆ */();
         sprgvp.spr_u258A__u252B_/* $VF was: spr▊┫ */(sprdwp);
      }

      return s;
   }

   public sprvrp spr_u3181__u252B_/* $VF was: sprㆁ┫ */(int i) {
      return i == 0 ? sprvrp.spr_u203C_ : new sprvnp(this, i);
   }

   @Override
   public byte[] spr_u2529__u00A9_/* $VF was: spr┩© */(long i) throws EOFException {
      sprdtp.spr_u232D__u252B_/* $VF was: spr⌭┫ */(this.spr_u2031_, 0L, i);
      if (i > 2147483647L) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("1'';\u00101&0'~m~\u001a0';4;!p\u001e\u001f\u000b\u0001\u0005\u001f\u001f\u000b\u0016ds"))
               .append(i)
               .toString()
         );
      }

      byte[] abyte1 = new byte[(int)i];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u21A0__u00A9_/* $VF was: spr↠© */(abyte);
      return abyte;
   }

   @Override
   public void spr_u21A0__u00A9_/* $VF was: spr↠© */(byte[] abyte) throws EOFException {
      int i;
      int k = i = 0;

      while (k < abyte.length) {
         int j;
         if ((j = this.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, abyte.length - i)) == -1) {
            throw new EOFException();
         }

         k = i += j;
      }
   }

   @Override
   public String toString() {
      if (this.spr_u2031_ == 0L) {
         return sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007Y#J ^\u001e_,V \u0011uq");
      }

      if (this.spr_u2031_ <= 16L) {
         sprvrp sprvrp = this.spr_u2122__u2042_/* $VF was: spr™⁂ */().spr_u2554__u00AC_/* $VF was: spr╔¬ */();
         String s1 = sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011+586,\b-:$6cv-s:2*2cv-\u000e");
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = this.spr_u2031_;
         aobject[1] = sprvrp.spr_u215C__u2536_/* $VF was: spr⅜┶ */();
         return String.format(s1, aobject);
      }

      try {
         MessageDigest messagedigest;
         (messagedigest = MessageDigest.getInstance("MD5")).update(this.spr_u201D_.spr_u2026_, this.spr_u201D_.spr_u2020_, this.spr_u201D_.spr_u201C_ - this.spr_u201D_.spr_u2020_);

         sprdwp sprdwpx;
         for (sprdwp sprdwpx__local1670_22 = sprdwpx = this.spr_u201D_.spr_u2018_; sprdwpx__local1670_22 != this.spr_u201D_; sprdwpx__local1670_22 = sprdwpx__local1670_22 = sprdwpx__local1670_22.spr_u2018_) {
            messagedigest.update(sprdwpx__local1670_22.spr_u2026_, sprdwpx__local1670_22.spr_u2020_, sprdwpx__local1670_22.spr_u201C_ - sprdwpx__local1670_22.spr_u2020_);
         }

         String s = sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007Y#J ^\u001e_,V \u0011`_eA!\u0019x\t6q");
         Object[] aobject1 = new Object[2];
         boolean flag1 = true;
         aobject1[0] = this.spr_u2031_;
         aobject1[1] = sprvrp.spr_u2022__u2536_/* $VF was: spr•┶ */(messagedigest.digest()).spr_u215C__u2536_/* $VF was: spr⅜┶ */();
         return String.format(s, aobject1);
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new AssertionError();
      }
   }

   @Override
   public int spr_u2525__u00A9_/* $VF was: spr┥© */() {
      return sprdtp.spr_u2528__u252B_/* $VF was: spr┨┫ */(this.spr_u2519__u00AC_/* $VF was: spr┙¬ */());
   }

   public sprhrp spr_u2584__u252B_/* $VF was: spr▄┫ */(InputStream inputstream, long i) throws IOException {
      if (i < 0L) {
         throw new IllegalArgumentException(new StringBuilder().insert(0, sprwdj.spr_u2156__u201C_/* $VF was: spr⅖“ */("1'';\u00101&0'~o~cds")).append(i).toString());
      }

      this.spr_u2555__u2536_/* $VF was: spr╕┶ */(inputstream, i, false);
      return this;
   }

   @Override
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) {
      sprdtp.spr_u232D__u252B_/* $VF was: spr⌭┫ */(abyte.length, i, j);
      sprdwp sprdwp = this.spr_u201D_;
      if (this.spr_u201D_ == null) {
         return -1;
      }

      int k = Math.min(j, sprdwp.spr_u201C_ - sprdwp.spr_u2020_);
      System.arraycopy(sprdwp.spr_u2026_, sprdwp.spr_u2020_, abyte, i, k);
      sprdwp.spr_u2020_ += k;
      this.spr_u2031_ -= k;
      if (sprdwp.spr_u2020_ == sprdwp.spr_u201C_) {
         this.spr_u201D_ = sprdwp.spr_u2153__u2506_/* $VF was: spr⅓┆ */();
         sprgvp.spr_u258A__u252B_/* $VF was: spr▊┫ */(sprdwp);
      }

      return k;
   }

   private void spr_u2555__u2536_(InputStream arg0, long arg1, boolean arg2) throws IOException {
      if (arg0 == null) {
         throw new IllegalArgumentException(sprshha.spr_u2156__u201C_(",Be\u0011x\f+Y)@"));
      } else {
         int var7;
         for(long var10000 = arg1; var10000 > 0L || arg2; var10000 = arg1 -= (long)var7) {
            sprdwp var5 = this.spr_u222C__u2536_(1);
            int var6 = (int)Math.min(arg1, (long)(2048 - var5.spr_u201C_));
            if ((var7 = arg0.read(var5.spr_u2026_, var5.spr_u201C_, var6)) == -1) {
               if (arg2) {
                  return;
               }

               throw new EOFException();
            }

            var5.spr_u201C_ += var7;
            this.spr_u2031_ += (long)var7;
         }

      }
   }

   public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
      com.spire.presentation.packages.sprhrp recoveredValue0 = ((com.spire.presentation.packages.sprhrp)(this)).spr_u2122__u2042_();
      return (java.lang.Object)(recoveredValue0);
   }

}
