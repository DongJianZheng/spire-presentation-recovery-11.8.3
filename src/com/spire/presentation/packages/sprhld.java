package com.spire.presentation.packages;


import com.spire.presentation.packages.spreid;
import com.spire.presentation.packages.sprewl;
import com.spire.presentation.packages.sprff;
import com.spire.presentation.packages.sprfi;
import com.spire.presentation.packages.sprjkd;
import com.spire.presentation.packages.sprjvm;
import com.spire.presentation.packages.sprmo;
import com.spire.presentation.packages.sprnjd;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprpj;
import com.spire.presentation.packages.sprpjd;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.sprtsa;
import com.spire.presentation.packages.sprvcd;
import com.spire.presentation.packages.sprxfd;
import com.spire.presentation.packages.sprznd;
import com.spire.presentation.packages.sprzra;
public class sprhld implements sprpj {
   private byte[] spr_u2023_;
   private byte[] spr_u2013_;
   private byte[] spr_uFEFF__u2014_;
   private byte[] spr_u00AC_;
   private static final int spr_uFE3B_ = 16;
   private sprfi spr_u203B_;
   private byte[] spr_u00A7_;
   private int spr_u2046_;
   private byte[] spr_u2122_;
   private byte[] spr_u2021_;
   private boolean spr_u2022_;
   private long spr_u00AE_;
   private byte[] spr_u00A9_;
   private long spr_u2019_;
   private int spr_u00B6_;
   private sprmo spr_u201C_;
   private long spr_u2018_;
   private int spr_u2020_;
   private byte[] spr_u2026_;
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private sprff spr_u2031_;

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprjkd {
      this.spr_u00A7_[this.spr_u2046_] = (byte)i;
      if (++this.spr_u2046_ == this.spr_u00A7_.length) {
         this.spr_u2153__uFE3C_/* $VF was: spr⅓︼ */(abyte, j);
         return 16;
      } else {
         return 0;
      }
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) throws IllegalArgumentException {
      this.spr_u2022_ = (boolean)i;
      this.spr_u203C_ = null;
      sprnld sprnld;
      boolean flag3;
      if (sprt instanceof sprxfd) {
         sprxfd sprxfd = (sprxfd)sprt;
         this.spr_u2026_ = sprxfd.spr_u2587__u2013_/* $VF was: spr▇– */();
         this.spr_u2122_ = sprxfd.spr_u232C__uFE3C_/* $VF was: spr⌬︼ */();
         int j;
         if ((j = sprxfd.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()) < 32 || j > 128 || j % 8 != 0) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprewl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u0003c\fy\u0004qMc\fy\u0018pMs\u0002gMX,VMf\u0004o\b/M"))
                  .append(j)
                  .toString()
            );
         }

         this.spr_u00B6_ = j / 8;
         sprnld = sprxfd.spr_u2447_/* $VF was: spr⑇ */();
         flag3 = (boolean)i;
      } else {
         if (!(sprt instanceof sprnjd)) {
            throw new IllegalArgumentException(
               sprjvm.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\bT\u0007N\u000fFFR\u0007P\u0007O\u0003V\u0003P\u0015\u0002\u0016C\u0015Q\u0003FFV\t\u0002!a+")
            );
         }

         sprnjd sprnjdx;
         sprnjd sprnjdx__local69_17 = sprnjdx = (sprnjd)sprt;
         this.spr_u2026_ = sprnjdx__local69_17.spr_u252A_/* $VF was: spr┪ */();
         this.spr_u2122_ = null;
         this.spr_u00B6_ = 16;
         sprnld = (sprnld)sprnjdx__local69_17.spr_u25D1_/* $VF was: spr◑ */();
         flag3 = (boolean)i;
      }

      int k = flag3 ? 16 : 16 + this.spr_u00B6_;
      byte[] abyte3 = new byte[k];
      boolean flag5 = true;
      this.spr_u00A7_ = abyte3;
      if (this.spr_u2026_ != null && this.spr_u2026_.length >= 1) {
         sprhld sprhldx;
         if (sprnld != null) {
            this.spr_u2031_.spr_u2510_/* $VF was: spr┐ */(true, sprnld);
            abyte3 = new byte[16];
            flag5 = true;
            this.spr_u00A9_ = abyte3;
            this.spr_u2031_.spr_u2543_/* $VF was: spr╃ */(this.spr_u00A9_, 0, this.spr_u00A9_, 0);
            sprhldx = this;
            this.spr_u201C_.spr_u252F__uFEFF__u2014_/* $VF was: spr┯﻿— */(this.spr_u00A9_);
            this.spr_u203B_ = null;
         } else {
            if (this.spr_u00A9_ == null) {
               throw new IllegalArgumentException(
                  sprjvm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "-G\u001f\u0002\u000bW\u0015VF@\u0003\u0002\u0015R\u0003A\u000fD\u000fG\u0002\u0002\u000fLFK\bK\u0012K\u0007NFK\bK\u0012"
                  )
               );
            }

            sprhldx = this;
         }

         byte[] abyte2 = new byte[16];
         boolean flag4 = true;
         sprhldx.spr_u2023_ = abyte2;
         sprhld sprhldx__local107_17;
         if (this.spr_u2026_.length == 12) {
            System.arraycopy(this.spr_u2026_, 0, this.spr_u2023_, 0, this.spr_u2026_.length);
            sprhldx__local107_17 = this;
            this.spr_u2023_[15] = 1;
         } else {
            this.spr_u2508__uFE3C_/* $VF was: spr┈︼ */(this.spr_u2023_, this.spr_u2026_, this.spr_u2026_.length);
            byte[] abyte1 = new byte[16];
            boolean flag = true;
            byte[] abyte = abyte1;
            sprtsa.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u2026_.length * 8L, abyte, 8);
            sprhldx__local107_17 = this;
            this.spr_u2581__uFE3C_/* $VF was: spr▁︼ */(this.spr_u2023_, abyte);
         }

         abyte2 = new byte[16];
         flag4 = true;
         sprhldx__local107_17.spr_uFEFF__u2014_ = abyte2;
         byte[] abyte6 = new byte[16];
         boolean flag6 = true;
         this.spr_u00AC_ = abyte6;
         byte[] abyte5 = new byte[16];
         boolean flag2 = true;
         this.spr_u2021_ = abyte5;
         byte[] abyte4 = new byte[16];
         boolean flag1 = true;
         this.spr_u2013_ = abyte4;
         this.spr_u2020_ = 0;
         this.spr_u2019_ = 0L;
         this.spr_u2018_ = 0L;
         this.spr_u201D_ = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2023_);
         this.spr_u2046_ = 0;
         this.spr_u00AE_ = 0L;
         if (this.spr_u2122_ != null) {
            this.spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(this.spr_u2122_, 0, this.spr_u2122_.length);
         }
      } else {
         throw new IllegalArgumentException(sprewl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\;5\u0000`\u001eaMw\b5\faMy\bt\u001eaM$Mw\u0014a\b"));
      }
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprjkd {
      if (abyte.length < i + j) {
         throw new sprjkd(sprewl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u0003e\u0018aMw\u0018s\u000bp\u001f5\u0019z\u00025\u001e}\u0002g\u0019"));
      }

      byte b0 = 0;

      int l;
      for (int i1 = l = 0; i1 < j; i1 = ++l) {
         this.spr_u00A7_[this.spr_u2046_] = abyte[i + l];
         if (++this.spr_u2046_ == this.spr_u00A7_.length) {
            byte b1 = b0;
            b0 += 16;
            this.spr_u2153__uFE3C_/* $VF was: spr⅓︼ */(abyte1, k + b1);
         }
      }

      return b0;
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      int j = i + this.spr_u2046_;
      if (this.spr_u2022_) {
         return j + this.spr_u00B6_;
      } else {
         return j < this.spr_u00B6_ ? 0 : j - this.spr_u00B6_;
      }
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws IllegalStateException, sprpjd {
      if (this.spr_u00AE_ == 0L) {
         this.spr_u2584__uFE3C_/* $VF was: spr▄︼ */();
      }

      int j = this.spr_u2046_;
      if (!this.spr_u2022_) {
         if (j < this.spr_u00B6_) {
            throw new sprpjd(sprjvm.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u0007V\u0007\u0002\u0012M\t\u0002\u0015J\tP\u0012"));
         }

         j -= this.spr_u00B6_;
      }

      if (j > 0) {
         if (abyte.length < i + j) {
            throw new spreid(sprewl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"`\u0019e\u0018aMw\u0018s\u000bp\u001f5\u0019z\u00025\u001e}\u0002g\u0019"));
         }

         this.spr_u25A9__uFE3C_/* $VF was: spr▩︼ */(this.spr_u00A7_, 0, j, abyte, i);
      }

      this.spr_u2019_ = this.spr_u2019_ + this.spr_u2020_;
      if (this.spr_u2019_ > this.spr_u2018_) {
         if (this.spr_u2020_ > 0) {
            this.spr_u25A0__uFE3C_/* $VF was: spr■︼ */(this.spr_u00AC_, this.spr_u2013_, 0, this.spr_u2020_);
         }

         if (this.spr_u2018_ > 0L) {
            spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u00AC_, this.spr_u2021_);
         }

         long k = this.spr_u00AE_ * 8L + 127L >>> 7;
         byte[] abyte9 = new byte[16];
         boolean flag1 = true;
         byte[] abyte2 = abyte9;
         if (this.spr_u203B_ == null) {
            this.spr_u203B_ = new sprvcd();
            this.spr_u203B_.spr_u252F__uFEFF__u2014_/* $VF was: spr┯﻿— */(this.spr_u00A9_);
         }

         this.spr_u203B_.spr_u2013__uFEFF__u2014_/* $VF was: spr–﻿— */(k, abyte2);
         spr_u25A0__uFE3B_/* $VF was: spr■︻ */(this.spr_u00AC_, abyte2);
         spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_uFEFF__u2014_, this.spr_u00AC_);
      }

      byte[] abyte8 = new byte[16];
      boolean flag = true;
      byte[] abyte4 = abyte8;
      sprtsa.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u2019_ * 8L, abyte4, 0);
      sprtsa.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u00AE_ * 8L, abyte4, 8);
      this.spr_u2581__uFE3C_/* $VF was: spr▁︼ */(this.spr_uFEFF__u2014_, abyte4);
      byte[] abyte5 = new byte[16];
      boolean flag2 = true;
      byte[] abyte1 = abyte5;
      this.spr_u2031_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2023_, 0, abyte1, 0);
      spr_u25D1__u2046_/* $VF was: spr◑⁆ */(abyte1, this.spr_uFEFF__u2014_);
      int l = j;
      byte[] abyte7 = new byte[this.spr_u00B6_];
      boolean flag3 = true;
      this.spr_u203C_ = abyte7;
      System.arraycopy(abyte1, 0, this.spr_u203C_, 0, this.spr_u00B6_);
      sprhld sprhld;
      if (this.spr_u2022_) {
         if (abyte.length < i + j + this.spr_u00B6_) {
            throw new spreid(sprjvm.spr_u2156__u201C_/* $VF was: spr⅖“ */(")W\u0012R\u0013VF@\u0013D\u0000G\u0014\u0002\u0012M\t\u0002\u0015J\tP\u0012"));
         }

         sprhld = this;
         System.arraycopy(this.spr_u203C_, 0, abyte, i + this.spr_u2046_, this.spr_u00B6_);
         l += this.spr_u00B6_;
      } else {
         byte[] abyte6 = new byte[this.spr_u00B6_];
         flag2 = true;
         byte[] abyte3 = abyte6;
         System.arraycopy(this.spr_u00A7_, j, abyte3, 0, this.spr_u00B6_);
         if (!sprzra.spr_u233C__u2021_/* $VF was: spr⌼‡ */(this.spr_u203C_, abyte3)) {
            throw new sprpjd(sprewl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000t\u000e5\u000e}\bv\u00065\u0004{MR.XMs\f|\u0001p\t"));
         }

         sprhld = this;
      }

      sprhld.spr_uFEFF__u2014__u06E9_/* $VF was: spr﻿—۩ */(false);
      return l;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_uFEFF__u2014__u06E9_/* $VF was: spr﻿—۩ */(true);
   }

   @Override
   public sprff spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u2031_.spr_u2589_/* $VF was: spr▉ */()).append(sprjvm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r!a+")).toString();
   }

   @Override
   public void spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(byte[] abyte, int i, int j) {
      int k;
      for (int l = k = 0; l < j; l = ++k) {
         this.spr_u2013_[this.spr_u2020_] = abyte[i + k];
         if (++this.spr_u2020_ == 16) {
            this.spr_u2581__uFE3C_/* $VF was: spr▁︼ */(this.spr_u00AC_, this.spr_u2013_);
            this.spr_u2020_ = 0;
            this.spr_u2019_ += 16L;
         }
      }
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      int j = i + this.spr_u2046_;
      if (!this.spr_u2022_) {
         if (j < this.spr_u00B6_) {
            return 0;
         }

         j -= this.spr_u00B6_;
      }

      return j - j % 16;
   }

   @Override
   public void spr_u2555_/* $VF was: spr╕ */(byte i) {
      this.spr_u2013_[this.spr_u2020_] = (byte)i;
      if (++this.spr_u2020_ == 16) {
         this.spr_u2581__uFE3C_/* $VF was: spr▁︼ */(this.spr_u00AC_, this.spr_u2013_);
         this.spr_u2020_ = 0;
         this.spr_u2019_ += 16L;
      }
   }

   public sprhld(sprff sprff, sprmo sprmo) {
      if (sprff.spr_u257C_/* $VF was: spr╼ */() != 16) {
         throw new IllegalArgumentException(
            sprjvm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "A\u000fR\u000eG\u0014\u0002\u0014G\u0017W\u000fP\u0003FFU\u000fV\u000e\u0002\u0007\u0002\u0004N\tA\r\u0002\u0015K\u001cGFM\u0000\u0002W\u0014H"
            )
         );
      }

      if (sprmo == null) {
         sprmo = new sprznd();
      }

      this.spr_u2031_ = sprff;
      this.spr_u201C_ = sprmo;
   }

   public sprhld(sprff sprff) {
      this(sprff, null);
   }

   private void spr_uFEFF__u2014__u06E9_(boolean arg0) {
      this.spr_u2031_.spr_u2504_();
      byte[] var10020 = new byte[16];
      boolean var10022 = true;
      this.spr_uFEFF__u2014_ = var10020;
      byte[] var10018 = new byte[16];
      boolean var4 = true;
      this.spr_u00AC_ = var10018;
      byte[] var10016 = new byte[16];
      boolean var3 = true;
      this.spr_u2021_ = var10016;
      byte[] var10014 = new byte[16];
      boolean var2 = true;
      this.spr_u2013_ = var10014;
      this.spr_u2020_ = 0;
      this.spr_u2019_ = 0L;
      this.spr_u2018_ = 0L;
      this.spr_u201D_ = sprzra.spr_u2592__u201D_(this.spr_u2023_);
      this.spr_u2046_ = 0;
      this.spr_u00AE_ = 0L;
      if (this.spr_u00A7_ != null) {
         sprzra.spr_u21C7__u2021_(this.spr_u00A7_, (byte)0);
      }

      if (arg0) {
         this.spr_u203C_ = null;
      }

      if (this.spr_u2122_ != null) {
         this.spr_u233B__uFEFF__u2014_(this.spr_u2122_, 0, this.spr_u2122_.length);
      }

   }

   private static void spr_u25D1__u2046_(byte[] arg0, byte[] arg1) {
      int var2;
      for(int var10000 = var2 = 15; var10000 >= 0; var10000 = var2) {
         int var10001 = var2;
         byte var10002 = (byte)(arg0[var2] ^ arg1[var2]);
         --var2;
         arg0[var10001] = var10002;
      }

   }

   private void spr_u2581__uFE3C_(byte[] arg0, byte[] arg1) {
      spr_u25D1__u2046_(arg0, arg1);
      this.spr_u201C_.spr_u2020__uFEFF__u2014_(arg0);
   }

   private /* synthetic */ void spr_u2153__uFE3C_(byte[] arg0, int arg1) {
        if (arg0.length < arg1 + 16) {
            throw new spreid(sprewl.spr_u2156__u201C_((String)"\"`\u0019e\u0018aMw\u0018s\u000bp\u001f5\u0019z\u00025\u001e}\u0002g\u0019"));
        }
        if (this.spr_u00AE_ == 0L) {
            this.spr_u2584__uFE3C_();
        }
        sprhld sprhld2 = this;
        sprhld2.spr_u2120__uFE3C_(sprhld2.spr_u00A7_, arg0, arg1);
        if (sprhld2.spr_u2022_) {
            this.spr_u2046_ = 0;
            return;
        }
        sprhld sprhld3 = this;
        System.arraycopy(this.spr_u00A7_, 16, sprhld3.spr_u00A7_, 0, this.spr_u00B6_);
        this.spr_u2046_ = sprhld3.spr_u00B6_;
    }

   private /* synthetic */ void spr_u2584__uFE3C_() {
        if (this.spr_u2019_ > 0L) {
            sprhld sprhld2 = this;
            System.arraycopy(this.spr_u00AC_, 0, sprhld2.spr_u2021_, 0, 16);
            this.spr_u2018_ = sprhld2.spr_u2019_;
        }
        if (this.spr_u2020_ > 0) {
            sprhld sprhld3 = this;
            sprhld sprhld4 = this;
            sprhld3.spr_u25A0__uFE3C_(sprhld3.spr_u2021_, sprhld4.spr_u2013_, 0, this.spr_u2020_);
            sprhld4.spr_u2018_ += (long)this.spr_u2020_;
        }
        if (this.spr_u2018_ > 0L) {
            System.arraycopy(this.spr_u2021_, 0, this.spr_uFEFF__u2014_, 0, 16);
        }
    }

   private void spr_u25A0__uFE3C_(byte[] arg0, byte[] arg1, int arg2, int arg3) {
      com.spire.presentation.packages.sprhld.spr_u00AC__u06E9_((byte[])(arg0), (byte[])(arg1), (int)(arg2), (int)(arg3));
      com.spire.presentation.packages.sprmo recoveredValue1 = this.spr_u201C_;
      ((com.spire.presentation.packages.sprmo)(recoveredValue1)).spr_u2020__uFEFF__u2014_((byte[])(arg0));
      return;
   }

   private void spr_u2120__uFE3C_(byte[] arg0, byte[] arg1, int arg2) {
      byte[] recoveredValue0 = this.spr_u253D__uFE3C_();
      byte[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprhld.spr_u25D1__u2046_((byte[])(recoveredValue1), (byte[])(arg0));
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(0), (java.lang.Object)(arg1), (int)(arg2), (int)(16));
      byte[] recoveredValue2 = this.spr_uFEFF__u2014_;
      boolean recoveredValue3 = this.spr_u2022_;
      if ((recoveredValue3 ? 1 : 0) == 0) {
         this.spr_u2581__uFE3C_((byte[])(recoveredValue2), (byte[])(arg0));
         long recoveredValue4 = this.spr_u00AE_;
         long recoveredValue5 = (recoveredValue4 + 16L);
         this.spr_u00AE_ = recoveredValue5;
         return;
      } else {
         this.spr_u2581__uFE3C_((byte[])(recoveredValue2), (byte[])(recoveredValue1));
         long recoveredValue6 = this.spr_u00AE_;
         long recoveredValue7 = (recoveredValue6 + 16L);
         this.spr_u00AE_ = recoveredValue7;
         return;
      }
   }

   private void spr_u25A9__uFE3C_(byte[] arg0, int arg1, int arg2, byte[] arg3, int arg4) {
      byte[] recoveredValue0 = this.spr_u253D__uFE3C_();
      byte[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprhld.spr_u00AC__u06E9_((byte[])(recoveredValue1), (byte[])(arg0), (int)(arg1), (int)(arg2));
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(0), (java.lang.Object)(arg3), (int)(arg4), (int)(arg2));
      byte[] recoveredValue2 = this.spr_uFEFF__u2014_;
      boolean recoveredValue3 = this.spr_u2022_;
      if ((recoveredValue3 ? 1 : 0) == 0) {
         this.spr_u25A0__uFE3C_((byte[])(recoveredValue2), (byte[])(arg0), (int)(0), (int)(arg2));
         long recoveredValue4 = this.spr_u00AE_;
         long recoveredValue5 = (long)(arg2);
         long recoveredValue6 = (recoveredValue4 + recoveredValue5);
         this.spr_u00AE_ = recoveredValue6;
         return;
      } else {
         this.spr_u25A0__uFE3C_((byte[])(recoveredValue2), (byte[])(recoveredValue1), (int)(0), (int)(arg2));
         long recoveredValue7 = this.spr_u00AE_;
         long recoveredValue8 = (long)(arg2);
         long recoveredValue9 = (recoveredValue7 + recoveredValue8);
         this.spr_u00AE_ = recoveredValue9;
         return;
      }
   }

   private byte[] spr_u253D__uFE3C_() {
      int recoveredValue0 = 15;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(15);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 < 12) {
            byte[] recoveredValue4 = new byte[16];
            byte[] recoveredValue5 = recoveredValue4;
            com.spire.presentation.packages.sprff recoveredValue6 = ((com.spire.presentation.packages.sprhld)(this)).spr_u2031_;
            byte[] recoveredValue7 = ((com.spire.presentation.packages.sprhld)(this)).spr_u201D_;
            int recoveredValue8 = ((com.spire.presentation.packages.sprff)(recoveredValue6)).spr_u2543_((byte[])(recoveredValue7), (int)(0), (byte[])(recoveredValue5), (int)(0));
            return (byte[])(recoveredValue4);
         } else {
            byte[] recoveredValue9 = ((com.spire.presentation.packages.sprhld)(this)).spr_u201D_;
            byte recoveredValue10 = recoveredValue9[recoveredValue1];
            int recoveredValue11 = (recoveredValue10 + 1);
            int recoveredValue12 = (recoveredValue11 & 255);
            byte recoveredValue13 = (byte)(recoveredValue12);
            byte recoveredValue14 = recoveredValue13;
            byte[] recoveredValue15 = ((com.spire.presentation.packages.sprhld)(this)).spr_u201D_;
            recoveredValue15[recoveredValue1] = recoveredValue14;
            if (recoveredValue14 == 0) {
               int recoveredValue16 = recoveredValue1 + (-1);
               int recoveredValue17 = (int)(recoveredValue16);
               int recoveredValue18 = (int)(recoveredValue16);
               recoveredValue1 = recoveredValue17;
               recoveredValue2 = recoveredValue18;
               continue looprecoveredValue3;
            } else {
               byte[] recoveredValue19 = new byte[16];
               byte[] recoveredValue20 = recoveredValue19;
               com.spire.presentation.packages.sprff recoveredValue21 = ((com.spire.presentation.packages.sprhld)(this)).spr_u2031_;
               byte[] recoveredValue22 = ((com.spire.presentation.packages.sprhld)(this)).spr_u201D_;
               int recoveredValue23 = ((com.spire.presentation.packages.sprff)(recoveredValue21)).spr_u2543_((byte[])(recoveredValue22), (int)(0), (byte[])(recoveredValue20), (int)(0));
               return (byte[])(recoveredValue19);
            }
         }
      }
   }

   private static void spr_u00AC__u06E9_(byte[] arg0, byte[] arg1, int arg2, int arg3) {
      int recoveredValue0 = (int)(arg3);
      int recoveredValue1 = (int)(arg3);
      looprecoveredValue2: while (true) {
         int recoveredValue3 = recoveredValue0 + (-1);
         if (recoveredValue1 <= 0) {
            return;
         } else {
            byte recoveredValue4 = arg0[recoveredValue3];
            int recoveredValue5 = (arg2 + recoveredValue3);
            byte recoveredValue6 = arg1[recoveredValue5];
            int recoveredValue7 = (recoveredValue4 ^ recoveredValue6);
            byte recoveredValue8 = (byte)(recoveredValue7);
            arg0[recoveredValue3] = recoveredValue8;
            int recoveredValue9 = (int)(recoveredValue3);
            int recoveredValue10 = (int)(recoveredValue3);
            recoveredValue0 = recoveredValue9;
            recoveredValue1 = recoveredValue10;
            continue looprecoveredValue2;
         }
      }
   }

   private void spr_u2508__uFE3C_(byte[] arg0, byte[] arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg2) {
            return;
         } else {
            int recoveredValue4 = (arg2 - recoveredValue1);
            int recoveredValue5 = java.lang.Math.min((int)(recoveredValue4), (int)(16));
            int recoveredValue6 = recoveredValue5;
            int recoveredValue7 = recoveredValue1 + (16);
            this.spr_u25A0__uFE3C_((byte[])(arg0), (byte[])(arg1), (int)(recoveredValue1), (int)(recoveredValue6));
            int recoveredValue8 = (int)(recoveredValue7);
            int recoveredValue9 = (int)(recoveredValue7);
            recoveredValue1 = recoveredValue8;
            recoveredValue2 = recoveredValue9;
            continue looprecoveredValue3;
         }
      }
   }

   private static void spr_u25A0__uFE3B_(byte[] arg0, byte[] arg1) {
      byte[] recoveredValue0 = com.spire.presentation.packages.sprzra.spr_u2592__u201D_((byte[])(arg0));
      byte[] recoveredValue1 = recoveredValue0;
      byte[] recoveredValue2 = new byte[16];
      byte[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= 16) {
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue3), (int)(0), (java.lang.Object)(arg0), (int)(0), (int)(16));
            return;
         } else {
            byte recoveredValue8 = arg1[recoveredValue5];
            byte recoveredValue9 = recoveredValue8;
            int recoveredValue10 = 7;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(7);
            looprecoveredValue13: while (true) {
               if (recoveredValue12 < 0) {
                  int recoveredValue14 = recoveredValue5 + (1);
                  int recoveredValue15 = (int)(recoveredValue14);
                  int recoveredValue16 = (int)(recoveredValue14);
                  recoveredValue5 = recoveredValue15;
                  recoveredValue6 = recoveredValue16;
                  continue looprecoveredValue7;
               } else {
                  int recoveredValue17 = (1 << recoveredValue11);
                  int recoveredValue18 = (recoveredValue9 & recoveredValue17);
                  if (recoveredValue18 == 0) {
                     byte recoveredValue19 = recoveredValue1[15];
                     int recoveredValue20 = (recoveredValue19 & 1);
                     if (recoveredValue20 == 0) {
                        int recoveredValue21 = 0;
                        com.spire.presentation.packages.sprhld.spr_u3027__uFE3B_((byte[])(recoveredValue1));
                        if (recoveredValue21 == 0) {
                           int recoveredValue22 = recoveredValue11 + (-1);
                           int recoveredValue23 = (int)(recoveredValue22);
                           int recoveredValue24 = (int)(recoveredValue22);
                           recoveredValue11 = recoveredValue23;
                           recoveredValue12 = recoveredValue24;
                           continue looprecoveredValue13;
                        } else {
                           byte recoveredValue25 = recoveredValue1[0];
                           int recoveredValue26 = (recoveredValue25 ^ -31);
                           byte recoveredValue27 = (byte)(recoveredValue26);
                           recoveredValue1[0] = recoveredValue27;
                           int recoveredValue28 = recoveredValue11 + (-1);
                           int recoveredValue29 = (int)(recoveredValue28);
                           int recoveredValue30 = (int)(recoveredValue28);
                           recoveredValue11 = recoveredValue29;
                           recoveredValue12 = recoveredValue30;
                           continue looprecoveredValue13;
                        }
                     } else {
                        int recoveredValue31 = 1;
                        com.spire.presentation.packages.sprhld.spr_u3027__uFE3B_((byte[])(recoveredValue1));
                        if (recoveredValue31 == 0) {
                           int recoveredValue32 = recoveredValue11 + (-1);
                           int recoveredValue33 = (int)(recoveredValue32);
                           int recoveredValue34 = (int)(recoveredValue32);
                           recoveredValue11 = recoveredValue33;
                           recoveredValue12 = recoveredValue34;
                           continue looprecoveredValue13;
                        } else {
                           byte recoveredValue35 = recoveredValue1[0];
                           int recoveredValue36 = (recoveredValue35 ^ -31);
                           byte recoveredValue37 = (byte)(recoveredValue36);
                           recoveredValue1[0] = recoveredValue37;
                           int recoveredValue38 = recoveredValue11 + (-1);
                           int recoveredValue39 = (int)(recoveredValue38);
                           int recoveredValue40 = (int)(recoveredValue38);
                           recoveredValue11 = recoveredValue39;
                           recoveredValue12 = recoveredValue40;
                           continue looprecoveredValue13;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprhld.spr_u25D1__u2046_((byte[])(recoveredValue3), (byte[])(recoveredValue1));
                     byte recoveredValue41 = recoveredValue1[15];
                     int recoveredValue42 = (recoveredValue41 & 1);
                     if (recoveredValue42 == 0) {
                        int recoveredValue43 = 0;
                        com.spire.presentation.packages.sprhld.spr_u3027__uFE3B_((byte[])(recoveredValue1));
                        if (recoveredValue43 == 0) {
                           int recoveredValue44 = recoveredValue11 + (-1);
                           int recoveredValue45 = (int)(recoveredValue44);
                           int recoveredValue46 = (int)(recoveredValue44);
                           recoveredValue11 = recoveredValue45;
                           recoveredValue12 = recoveredValue46;
                           continue looprecoveredValue13;
                        } else {
                           byte recoveredValue47 = recoveredValue1[0];
                           int recoveredValue48 = (recoveredValue47 ^ -31);
                           byte recoveredValue49 = (byte)(recoveredValue48);
                           recoveredValue1[0] = recoveredValue49;
                           int recoveredValue50 = recoveredValue11 + (-1);
                           int recoveredValue51 = (int)(recoveredValue50);
                           int recoveredValue52 = (int)(recoveredValue50);
                           recoveredValue11 = recoveredValue51;
                           recoveredValue12 = recoveredValue52;
                           continue looprecoveredValue13;
                        }
                     } else {
                        int recoveredValue53 = 1;
                        com.spire.presentation.packages.sprhld.spr_u3027__uFE3B_((byte[])(recoveredValue1));
                        if (recoveredValue53 == 0) {
                           int recoveredValue54 = recoveredValue11 + (-1);
                           int recoveredValue55 = (int)(recoveredValue54);
                           int recoveredValue56 = (int)(recoveredValue54);
                           recoveredValue11 = recoveredValue55;
                           recoveredValue12 = recoveredValue56;
                           continue looprecoveredValue13;
                        } else {
                           byte recoveredValue57 = recoveredValue1[0];
                           int recoveredValue58 = (recoveredValue57 ^ -31);
                           byte recoveredValue59 = (byte)(recoveredValue58);
                           recoveredValue1[0] = recoveredValue59;
                           int recoveredValue60 = recoveredValue11 + (-1);
                           int recoveredValue61 = (int)(recoveredValue60);
                           int recoveredValue62 = (int)(recoveredValue60);
                           recoveredValue11 = recoveredValue61;
                           recoveredValue12 = recoveredValue62;
                           continue looprecoveredValue13;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static void spr_u3027__uFE3B_(byte[] arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      byte[] recoveredValue4 = (byte[])(arg0);
      looprecoveredValue5: while (true) {
         byte recoveredValue6 = recoveredValue4[recoveredValue2];
         int recoveredValue7 = (recoveredValue6 & 255);
         int recoveredValue8 = recoveredValue7;
         int recoveredValue9 = (recoveredValue8 >>> 1);
         int recoveredValue10 = (recoveredValue9 | recoveredValue3);
         byte recoveredValue11 = (byte)(recoveredValue10);
         int recoveredValue12 = recoveredValue2 + (1);
         arg0[recoveredValue2] = recoveredValue11;
         if (recoveredValue12 != 16) {
            int recoveredValue13 = (recoveredValue8 & 1);
            int recoveredValue14 = (recoveredValue13 << 7);
            int recoveredValue15 = recoveredValue14;
            int recoveredValue16 = (int)(recoveredValue12);
            int recoveredValue17 = (int)(recoveredValue15);
            byte[] recoveredValue18 = (byte[])(arg0);
            recoveredValue2 = recoveredValue16;
            recoveredValue3 = recoveredValue17;
            recoveredValue4 = recoveredValue18;
            continue looprecoveredValue5;
         } else {
            return;
         }
      }
   }
}
