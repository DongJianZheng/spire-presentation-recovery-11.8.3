package com.spire.presentation.packages;


import com.spire.presentation.packages.sprau;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprfs;
import com.spire.presentation.packages.sprfvo;
import com.spire.presentation.packages.sprhrk;
import com.spire.presentation.packages.sprhw;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprqry;
import com.spire.presentation.packages.sprrzk;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprtxk;
import com.spire.presentation.packages.sprull;
import com.spire.presentation.packages.sprutk;
import com.spire.presentation.packages.sprwjl;
public class sprgqk implements sprhw {
   private long spr_u2042_;
   private int spr_u2030_;
   private byte[] spr_uFE3C_;
   private byte[] spr_u2023_;
   private long spr_u2013_;
   private sprfs spr_uFEFF__u2014_;
   private byte[] spr_u00AC_;
   private long spr_uFE3B_;
   private boolean spr_u203B_;
   private sprau spr_u00A7_;
   private byte[] spr_u2046_;
   private byte[] spr_u2122_;
   private sprmr spr_u2021_;
   private byte[] spr_u2022_;
   private int spr_u00AE_;
   private byte[] spr_u00A9_;
   private byte[] spr_u2019_;
   private byte[] spr_u00B6_;
   private static final int spr_u201C_ = 16;
   private int spr_u2018_;
   private byte[] spr_u2020_;
   private int spr_u2026_;
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private boolean spr_u2031_;

   public static sprhw spr_u222C__u2447_/* $VF was: spr∬⑇ */(sprmr sprmr, sprau sprau) {
      return new sprgqk(sprmr, sprau);
   }

   @Override
   public void spr_u2555_/* $VF was: spr╕ */(byte i) {
      this.spr_u2102__u2446_/* $VF was: sprℂ⑆ */();
      this.spr_u00A9_[this.spr_u2018_] = (byte)i;
      if (++this.spr_u2018_ == 16) {
         this.spr_u2581__uFE3C_/* $VF was: spr▁︼ */(this.spr_uFE3C_, this.spr_u00A9_);
         this.spr_u2018_ = 0;
         this.spr_u2042_ += 16L;
      }
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      if (this.spr_u00B6_ == null) {
         byte[] abyte = new byte[this.spr_u2026_];
         boolean flag = true;
         return abyte;
      } else {
         return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u00B6_);
      }
   }

   @Override
   public sprmr spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u2021_;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws IllegalStateException, sprull {
      this.spr_u2102__u2446_/* $VF was: sprℂ⑆ */();
      if (this.spr_u2013_ == 0L) {
         this.spr_u2584__uFE3C_/* $VF was: spr▄︼ */();
      }

      int j = this.spr_u2030_;
      if (this.spr_u203B_) {
         if (abyte.length - i < j + this.spr_u2026_) {
            throw new sprwjl(sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("]PfUgQ2GgCt@`\u0005fJ}\u0005aM}Wf"));
         }
      } else {
         if (j < this.spr_u2026_) {
            throw new sprull(sprfvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018L\bL\\Y\u0013B\\^\u0014B\u000eY"));
         }

         j -= this.spr_u2026_;
         if (abyte.length - i < j) {
            throw new sprwjl(sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("]PfUgQ2GgCt@`\u0005fJ}\u0005aM}Wf"));
         }
      }

      if (j > 0) {
         this.spr_u2594__u2446_/* $VF was: spr▔⑆ */(this.spr_u2122_, 0, j, abyte, i);
      }

      this.spr_u2042_ = this.spr_u2042_ + this.spr_u2018_;
      if (this.spr_u2042_ > this.spr_uFE3B_) {
         if (this.spr_u2018_ > 0) {
            this.spr_u25A0__uFE3C_/* $VF was: spr■︼ */(this.spr_uFE3C_, this.spr_u00A9_, 0, this.spr_u2018_);
         }

         if (this.spr_uFE3B_ > 0L) {
            sprrzk.spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_uFE3C_, this.spr_u2046_);
         }

         long k = this.spr_u2013_ * 8L + 127L >>> 7;
         byte[] abyte9 = new byte[16];
         boolean flag1 = true;
         byte[] abyte2 = abyte9;
         if (this.spr_uFEFF__u2014_ == null) {
            this.spr_uFEFF__u2014_ = new sprutk();
            this.spr_uFEFF__u2014_.spr_u252F__uFEFF__u2014_/* $VF was: spr┯﻿— */(this.spr_u00AC_);
         }

         this.spr_uFEFF__u2014_.spr_u2013__uFEFF__u2014_/* $VF was: spr–﻿— */(k, abyte2);
         sprrzk.spr_u25A0__uFE3B_/* $VF was: spr■︻ */(this.spr_uFE3C_, abyte2);
         sprrzk.spr_u25D1__u2046_/* $VF was: spr◑⁆ */(this.spr_u203C_, this.spr_uFE3C_);
      }

      byte[] abyte8 = new byte[16];
      boolean flag = true;
      byte[] abyte4 = abyte8;
      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u2042_ * 8L, abyte4, 0);
      sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u2013_ * 8L, abyte4, 8);
      this.spr_u2581__uFE3C_/* $VF was: spr▁︼ */(this.spr_u203C_, abyte4);
      byte[] abyte5 = new byte[16];
      boolean flag2 = true;
      byte[] abyte1 = abyte5;
      this.spr_u2021_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201D_, 0, abyte1, 0);
      sprrzk.spr_u25D1__u2046_/* $VF was: spr◑⁆ */(abyte1, this.spr_u203C_);
      int l = j;
      byte[] abyte7 = new byte[this.spr_u2026_];
      boolean flag3 = true;
      this.spr_u00B6_ = abyte7;
      System.arraycopy(abyte1, 0, this.spr_u00B6_, 0, this.spr_u2026_);
      sprgqk sprgqk;
      if (this.spr_u203B_) {
         System.arraycopy(this.spr_u00B6_, 0, abyte, i + this.spr_u2030_, this.spr_u2026_);
         sprgqk = this;
         l += this.spr_u2026_;
      } else {
         byte[] abyte6 = new byte[this.spr_u2026_];
         flag2 = true;
         byte[] abyte3 = abyte6;
         System.arraycopy(this.spr_u2122_, j, abyte3, 0, this.spr_u2026_);
         if (!sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(this.spr_u00B6_, abyte3)) {
            throw new sprull(sprfvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u001dN\\N\u0014H\u001fF\\D\u0012\r;n1\r\u001aL\u0015A\u0019I"));
         }

         sprgqk = this;
      }

      sprgqk.spr_uFEFF__u2014__u06E9_/* $VF was: spr﻿—۩ */(false);
      return l;
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      int j = i + this.spr_u2030_;
      if (this.spr_u203B_) {
         return j + this.spr_u2026_;
      } else {
         return j < this.spr_u2026_ ? 0 : j - this.spr_u2026_;
      }
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprddl {
      this.spr_u2102__u2446_/* $VF was: sprℂ⑆ */();
      this.spr_u2122_[this.spr_u2030_] = (byte)i;
      if (++this.spr_u2030_ == this.spr_u2122_.length) {
         if (this.spr_u203B_) {
            this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(this.spr_u2122_, 0, abyte, j);
            this.spr_u2030_ = 0;
         } else {
            this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(this.spr_u2122_, 0, abyte, j);
            System.arraycopy(this.spr_u2122_, 16, this.spr_u2122_, 0, this.spr_u2026_);
            this.spr_u2030_ = this.spr_u2026_;
         }

         return 16;
      } else {
         return 0;
      }
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprddl {
      this.spr_u2102__u2446_/* $VF was: sprℂ⑆ */();
      if (abyte.length - i < j) {
         throw new sprddl(sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("l|UgQ2GgCt@`\u0005fJ}\u0005aM}Wf"));
      }

      int l = 0;
      if (this.spr_u203B_) {
         if (this.spr_u2030_ > 0) {
            int k1 = 16 - this.spr_u2030_;
            if (j < k1) {
               System.arraycopy(abyte, i, this.spr_u2122_, this.spr_u2030_, j);
               this.spr_u2030_ += j;
               return 0;
            }

            System.arraycopy(abyte, i, this.spr_u2122_, this.spr_u2030_, k1);
            this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(this.spr_u2122_, 0, abyte1, k);
            i += k1;
            j -= k1;
            l = 16;
         }

         int l1 = i + j - 16;

         for (int j2 = i; j2 <= l1; j2 = i) {
            int l2 = i;
            i += 16;
            this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(abyte, l2, abyte1, k + l);
            l += 16;
         }

         this.spr_u2030_ = 16 + l1 - i;
         System.arraycopy(abyte, i, this.spr_u2122_, 0, this.spr_u2030_);
         return l;
      } else {
         int i1 = this.spr_u2122_.length - this.spr_u2030_;
         if (j < i1) {
            System.arraycopy(abyte, i, this.spr_u2122_, this.spr_u2030_, j);
            this.spr_u2030_ += j;
            return 0;
         }

         if (this.spr_u2030_ >= 16) {
            this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(this.spr_u2122_, 0, abyte1, k);
            byte[] abyte2 = this.spr_u2122_;
            byte[] abyte3 = this.spr_u2122_;
            int i3 = this.spr_u2030_ -= 16;
            i1 += 16;
            System.arraycopy(abyte2, 16, abyte3, 0, i3);
            l = 16;
            if (j < i1) {
               System.arraycopy(abyte, i, this.spr_u2122_, this.spr_u2030_, j);
               this.spr_u2030_ += j;
               return l;
            }
         }

         int j1 = i + j - this.spr_u2122_.length;
         i1 = 16 - this.spr_u2030_;
         System.arraycopy(abyte, i, this.spr_u2122_, this.spr_u2030_, i1);
         this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(this.spr_u2122_, 0, abyte1, k + l);
         l += 16;
         i += i1;

         for (int i2 = i; i2 <= j1; i2 = i) {
            int k2 = i;
            i += 16;
            this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(abyte, k2, abyte1, k + l);
            l += 16;
         }

         this.spr_u2030_ = this.spr_u2122_.length + j1 - i;
         System.arraycopy(abyte, i, this.spr_u2122_, 0, this.spr_u2030_);
         return l;
      }
   }

   public sprgqk(sprmr sprmr, sprau sprau) {
      if (sprmr.spr_u257C_/* $VF was: spr╼ */() != 16) {
         throw new IllegalArgumentException(
            sprfvo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001fD\fE\u0019_\\_\u0019\\\tD\u000eH\u0018\r\u000bD\bE\\L\\O\u0010B\u001fF\\^\u0015W\u0019\r\u0013K\\\u001cJ\u0003"
            )
         );
      }

      if (sprau == null) {
         sprau = new sprhrk();
      }

      this.spr_u2021_ = sprmr;
      this.spr_u00A7_ = sprau;
   }

   @Override
   public void spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(byte[] abyte, int i, int j) {
      this.spr_u2102__u2446_/* $VF was: sprℂ⑆ */();
      if (this.spr_u2018_ > 0) {
         int k = 16 - this.spr_u2018_;
         if (j < k) {
            System.arraycopy(abyte, i, this.spr_u00A9_, this.spr_u2018_, j);
            this.spr_u2018_ += j;
            return;
         }

         System.arraycopy(abyte, i, this.spr_u00A9_, this.spr_u2018_, k);
         this.spr_u2581__uFE3C_/* $VF was: spr▁︼ */(this.spr_uFE3C_, this.spr_u00A9_);
         this.spr_u2042_ += 16L;
         i += k;
         j -= k;
      }

      int l = i + j - 16;

      for (int i1 = i; i1 <= l; i1 = i) {
         this.spr_u2557__u2447_/* $VF was: spr╗⑇ */(this.spr_uFE3C_, abyte, i);
         i += 16;
         this.spr_u2042_ += 16L;
      }

      this.spr_u2018_ = 16 + l - i;
      System.arraycopy(abyte, i, this.spr_u00A9_, 0, this.spr_u2018_);
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      this.spr_u203B_ = (boolean)i;
      this.spr_u00B6_ = null;
      this.spr_u2031_ = true;
      byte[] abyte = null;
      sprtpk sprtpk;
      boolean flag3;
      if (sprbj instanceof sprtxk) {
         sprtxk sprtxk;
         abyte = (sprtxk = (sprtxk)sprbj).spr_u2587__u2013_/* $VF was: spr▇– */();
         this.spr_u2019_ = sprtxk.spr_u232C__uFE3C_/* $VF was: spr⌬︼ */();
         int j;
         if ((j = sprtxk.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()) < 32 || j > 128 || j % 8 != 0) {
            throw new IllegalArgumentException(
               new StringBuilder().insert(0, sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("l|SsI{A2SsIg@2C}W2hSf2V{_w\u001f2")).append(j).toString()
            );
         }

         this.spr_u2026_ = j / 8;
         sprtpk = sprtxk.spr_u2447_/* $VF was: spr⑇ */();
         flag3 = (boolean)i;
      } else {
         if (!(sprbj instanceof sprkpk)) {
            throw new IllegalArgumentException(
               sprfvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015C\nL\u0010D\u0018\r\fL\u000eL\u0011H\bH\u000e^\\]\u001d^\u000fH\u0018\r\bB\\j?`")
            );
         }

         sprkpk sprkpkx;
         sprkpk sprkpkx__local335_17 = sprkpkx = (sprkpk)sprbj;
         abyte = sprkpkx__local335_17.spr_u252A_/* $VF was: spr┪ */();
         this.spr_u2019_ = null;
         this.spr_u2026_ = 16;
         sprtpk = (sprtpk)sprkpkx__local335_17.spr_u25D1_/* $VF was: spr◑ */();
         flag3 = (boolean)i;
      }

      int k = flag3 ? 16 : 16 + this.spr_u2026_;
      byte[] abyte4 = new byte[k];
      boolean flag5 = true;
      this.spr_u2122_ = abyte4;
      if (abyte != null && abyte.length >= 1) {
         if (i && this.spr_u2023_ != null && sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2023_, abyte)) {
            if (sprtpk == null) {
               throw new IllegalArgumentException(
                  sprfvo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "N\u001dC\u0012B\b\r\u000eH\t^\u0019\r\u0012B\u0012N\u0019\r\u001aB\u000e\r;n1\r\u0019C\u001f_\u0005]\bD\u0013C"
                  )
               );
            }

            if (this.spr_u2022_ != null && sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2022_, sprtpk.spr_u2447_/* $VF was: spr⑇ */())) {
               throw new IllegalArgumentException(sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("qD|K}Q2WwPa@2K}Kq@2C}W2bQh2@|F`\\bQ{J|"));
            }
         }

         this.spr_u2023_ = abyte;
         if (sprtpk != null) {
            this.spr_u2022_ = sprtpk.spr_u2447_/* $VF was: spr⑇ */();
         }

         sprgqk sprgqkx;
         if (sprtpk != null) {
            this.spr_u2021_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprtpk);
            abyte4 = new byte[16];
            flag5 = true;
            this.spr_u00AC_ = abyte4;
            this.spr_u2021_.spr_u2543_/* $VF was: spr╃ */(this.spr_u00AC_, 0, this.spr_u00AC_, 0);
            sprgqkx = this;
            this.spr_u00A7_.spr_u252F__uFEFF__u2014_/* $VF was: spr┯﻿— */(this.spr_u00AC_);
            this.spr_uFEFF__u2014_ = null;
         } else {
            if (this.spr_u00AC_ == null) {
               throw new IllegalArgumentException(
                  sprfvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0019T\\@\t^\b\r\u001eH\\^\fH\u001fD\u001aD\u0019I\\D\u0012\r\u0015C\u0015Y\u0015L\u0010\r\u0015C\u0015Y")
               );
            }

            sprgqkx = this;
         }

         byte[] abyte3 = new byte[16];
         boolean flag4 = true;
         sprgqkx.spr_u201D_ = abyte3;
         sprgqk sprgqkx__local390_17;
         if (this.spr_u2023_.length == 12) {
            System.arraycopy(this.spr_u2023_, 0, this.spr_u201D_, 0, this.spr_u2023_.length);
            sprgqkx__local390_17 = this;
            this.spr_u201D_[15] = 1;
         } else {
            this.spr_u2508__uFE3C_/* $VF was: spr┈︼ */(this.spr_u201D_, this.spr_u2023_, this.spr_u2023_.length);
            byte[] abyte2 = new byte[16];
            boolean flag = true;
            byte[] abyte1 = abyte2;
            sprpxe.spr_u232B__u201D_/* $VF was: spr⌫” */(this.spr_u2023_.length * 8L, abyte1, 8);
            sprgqkx__local390_17 = this;
            this.spr_u2581__uFE3C_/* $VF was: spr▁︼ */(this.spr_u201D_, abyte1);
         }

         abyte3 = new byte[16];
         flag4 = true;
         sprgqkx__local390_17.spr_u203C_ = abyte3;
         byte[] abyte7 = new byte[16];
         boolean flag6 = true;
         this.spr_uFE3C_ = abyte7;
         byte[] abyte6 = new byte[16];
         boolean flag2 = true;
         this.spr_u2046_ = abyte6;
         byte[] abyte5 = new byte[16];
         boolean flag1 = true;
         this.spr_u00A9_ = abyte5;
         this.spr_u2018_ = 0;
         this.spr_u2042_ = 0L;
         this.spr_uFE3B_ = 0L;
         this.spr_u2020_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
         this.spr_u00AE_ = -2;
         this.spr_u2030_ = 0;
         this.spr_u2013_ = 0L;
         if (this.spr_u2019_ != null) {
            this.spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(this.spr_u2019_, 0, this.spr_u2019_.length);
         }
      } else {
         throw new IllegalArgumentException(sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("lD\u0005\u007fPaQ2Gw\u0005sQ2IwDaQ2\u00142GkQw"));
      }
   }

   public static sprhw spr_u253E__u2447_/* $VF was: spr┾⑇ */(sprmr sprmr) {
      return new sprgqk(sprmr);
   }

   public sprgqk(sprmr sprmr) {
      this(sprmr, null);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u2021_.spr_u2589_/* $VF was: spr▉ */()).append(sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nUf_")).toString();
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      int j = i + this.spr_u2030_;
      if (!this.spr_u203B_) {
         if (j < this.spr_u2026_) {
            return 0;
         }

         j -= this.spr_u2026_;
      }

      return j - j % 16;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_uFEFF__u2014__u06E9_/* $VF was: spr﻿—۩ */(true);
   }

   private void spr_uFEFF__u2014__u06E9_(boolean arg0) {
      this.spr_u2021_.spr_u2504_();
      byte[] var10022 = new byte[16];
      boolean var10024 = true;
      this.spr_u203C_ = var10022;
      byte[] var10020 = new byte[16];
      boolean var4 = true;
      this.spr_uFE3C_ = var10020;
      byte[] var10018 = new byte[16];
      boolean var3 = true;
      this.spr_u2046_ = var10018;
      byte[] var10016 = new byte[16];
      boolean var2 = true;
      this.spr_u00A9_ = var10016;
      this.spr_u2018_ = 0;
      this.spr_u2042_ = 0L;
      this.spr_uFE3B_ = 0L;
      this.spr_u2020_ = sproze.spr_u2592__u201D_(this.spr_u201D_);
      this.spr_u00AE_ = -2;
      this.spr_u2030_ = 0;
      this.spr_u2013_ = 0L;
      if (this.spr_u2122_ != null) {
         sproze.spr_u21C7__u2021_(this.spr_u2122_, (byte)0);
      }

      if (arg0) {
         this.spr_u00B6_ = null;
      }

      if (this.spr_u203B_) {
         this.spr_u2031_ = false;
      } else {
         if (this.spr_u2019_ != null) {
            this.spr_u233B__uFEFF__u2014_(this.spr_u2019_, 0, this.spr_u2019_.length);
         }

      }
   }

   private void spr_u2102__u2446_() {
      if (!this.spr_u2031_) {
         if (this.spr_u203B_) {
            throw new IllegalStateException(sprqry.spr_u2156__u201C_("bQh2F{Uz@`\u0005qD|K}Q2Gw\u0005`@gVwA2C}W2@|F`\\bQ{J|"));
         } else {
            throw new IllegalStateException(sprfvo.spr_u2156__u201C_(";n1\r\u001fD\fE\u0019_\\C\u0019H\u0018^\\Y\u0013\r\u001eH\\D\u0012D\bD\u001dA\u0015^\u0019I"));
         }
      }
   }

   private void spr_u2581__uFE3C_(byte[] arg0, byte[] arg1) {
      sprrzk.spr_u25D1__u2046_(arg0, arg1);
      this.spr_u00A7_.spr_u2020__uFEFF__u2014_(arg0);
   }

   private void spr_u2103__uFE3C_(byte[] arg0, int arg1, byte[] arg2, int arg3) {
      if (arg2.length - arg3 < 16) {
         throw new sprwjl(sprqry.spr_u2156__u201C_("]PfUgQ2GgCt@`\u0005fJ}\u0005aM}Wf"));
      } else {
         if (this.spr_u2013_ == 0L) {
            this.spr_u2584__uFE3C_();
         }

         byte[] var10000 = new byte[16];
         boolean var10002 = true;
         byte[] var5 = var10000;
         this.spr_u25A7__u2446_(var5);
         this.spr_u2557__u2447_(this.spr_u203C_, arg0, arg1);
         sprrzk.spr_u2555__u2447_(var10000, 0, arg0, arg1, arg2, arg3);
         this.spr_u2013_ += 16L;
      }
   }

   private void spr_u2501__uFE3C_(byte[] arg0, int arg1, byte[] arg2, int arg3) {
      if (arg2.length - arg3 < 16) {
         throw new sprwjl(sprfvo.spr_u2156__u201C_("b\tY\fX\b\r\u001eX\u001aK\u0019_\\Y\u0013B\\^\u0014B\u000eY"));
      } else {
         if (this.spr_u2013_ == 0L) {
            this.spr_u2584__uFE3C_();
         }

         byte[] var10000 = new byte[16];
         boolean var10002 = true;
         byte[] var5 = var10000;
         this.spr_u25A7__u2446_(var5);
         sprrzk.spr_u2018__u2449_(var5, arg0, arg1);
         this.spr_u2581__uFE3C_(this.spr_u203C_, var5);
         System.arraycopy(var10000, 0, arg2, arg3, 16);
         this.spr_u2013_ += 16L;
      }
   }

   private void spr_u2584__uFE3C_() {
      if (this.spr_u2042_ > 0L) {
         System.arraycopy(this.spr_uFE3C_, 0, this.spr_u2046_, 0, 16);
         this.spr_uFE3B_ = this.spr_u2042_;
      }

      if (this.spr_u2018_ > 0) {
         this.spr_u25A0__uFE3C_(this.spr_u2046_, this.spr_u00A9_, 0, this.spr_u2018_);
         this.spr_uFE3B_ += (long)this.spr_u2018_;
      }

      if (this.spr_uFE3B_ > 0L) {
         System.arraycopy(this.spr_u2046_, 0, this.spr_u203C_, 0, 16);
      }

   }


   private void spr_u25A0__uFE3C_(byte[] arg0, byte[] arg1, int arg2, int arg3) {
      com.spire.presentation.packages.sprrzk.spr_u00AC__u06E9_((byte[])(arg0), (byte[])(arg1), (int)(arg2), (int)(arg3));
      com.spire.presentation.packages.sprau recoveredValue1 = this.spr_u00A7_;
      ((com.spire.presentation.packages.sprau)(recoveredValue1)).spr_u2020__uFEFF__u2014_((byte[])(arg0));
      return;
   }

   private void spr_u2557__u2447_(byte[] arg0, byte[] arg1, int arg2) {
      com.spire.presentation.packages.sprrzk.spr_u2018__u2449_((byte[])(arg0), (byte[])(arg1), (int)(arg2));
      com.spire.presentation.packages.sprau recoveredValue1 = this.spr_u00A7_;
      ((com.spire.presentation.packages.sprau)(recoveredValue1)).spr_u2020__uFEFF__u2014_((byte[])(arg0));
      return;
   }

   private void spr_u25A7__u2446_(byte[] arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprgqk)(this)).spr_u00AE_;
      if (!(recoveredValue0 != 0)) {
         java.lang.IllegalStateException recoveredValue4 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprfvo.spr_u2156__u201C_((java.lang.String)(("=Y\bH\u0011]\b\r\bB\\]\u000eB\u001fH\u000f^\\Y\u0013B\\@\u001dC\u0005\r\u001eA\u0013N\u0017^"))))));
         throw recoveredValue4;
      }
      int recoveredValue5 = ((com.spire.presentation.packages.sprgqk)(this)).spr_u00AE_;
      int recoveredValue6 = (recoveredValue5 - 1);
      ((com.spire.presentation.packages.sprgqk)(this)).spr_u00AE_ = recoveredValue6;
      int recoveredValue7 = 1;
      byte[] recoveredValue8 = ((com.spire.presentation.packages.sprgqk)(this)).spr_u2020_;
      byte recoveredValue9 = recoveredValue8[15];
      int recoveredValue10 = (recoveredValue9 & 255);
      int recoveredValue11 = (1 + recoveredValue10);
      int recoveredValue12 = recoveredValue11;
      byte[] recoveredValue13 = ((com.spire.presentation.packages.sprgqk)(this)).spr_u2020_;
      byte recoveredValue14 = (byte)(recoveredValue12);
      recoveredValue13[15] = recoveredValue14;
      int recoveredValue15 = (recoveredValue12 >>> 8);
      int recoveredValue16 = recoveredValue15;
      byte[] recoveredValue17 = ((com.spire.presentation.packages.sprgqk)(this)).spr_u2020_;
      byte recoveredValue18 = recoveredValue17[14];
      int recoveredValue19 = (recoveredValue18 & 255);
      int recoveredValue20 = (recoveredValue15 + recoveredValue19);
      int recoveredValue21 = recoveredValue20;
      byte[] recoveredValue22 = ((com.spire.presentation.packages.sprgqk)(this)).spr_u2020_;
      byte recoveredValue23 = (byte)(recoveredValue21);
      recoveredValue22[14] = recoveredValue23;
      int recoveredValue24 = (recoveredValue21 >>> 8);
      int recoveredValue25 = recoveredValue24;
      byte[] recoveredValue26 = ((com.spire.presentation.packages.sprgqk)(this)).spr_u2020_;
      byte recoveredValue27 = recoveredValue26[13];
      int recoveredValue28 = (recoveredValue27 & 255);
      int recoveredValue29 = (recoveredValue24 + recoveredValue28);
      int recoveredValue30 = recoveredValue29;
      byte[] recoveredValue31 = ((com.spire.presentation.packages.sprgqk)(this)).spr_u2020_;
      byte recoveredValue32 = (byte)(recoveredValue30);
      recoveredValue31[13] = recoveredValue32;
      int recoveredValue33 = (recoveredValue30 >>> 8);
      int recoveredValue34 = recoveredValue33;
      byte[] recoveredValue35 = ((com.spire.presentation.packages.sprgqk)(this)).spr_u2020_;
      byte recoveredValue36 = recoveredValue35[12];
      int recoveredValue37 = (recoveredValue36 & 255);
      int recoveredValue38 = (recoveredValue33 + recoveredValue37);
      int recoveredValue39 = recoveredValue38;
      byte[] recoveredValue40 = ((com.spire.presentation.packages.sprgqk)(this)).spr_u2020_;
      byte recoveredValue41 = (byte)(recoveredValue39);
      recoveredValue40[12] = recoveredValue41;
      com.spire.presentation.packages.sprmr recoveredValue42 = ((com.spire.presentation.packages.sprgqk)(this)).spr_u2021_;
      byte[] recoveredValue43 = ((com.spire.presentation.packages.sprgqk)(this)).spr_u2020_;
      int recoveredValue44 = ((com.spire.presentation.packages.sprmr)(recoveredValue42)).spr_u2543_((byte[])(recoveredValue43), (int)(0), (byte[])(arg0), (int)(0));
      return;
   }

   private void spr_u2594__u2446_(byte[] arg0, int arg1, int arg2, byte[] arg3, int arg4) {
      byte[] recoveredValue0 = new byte[16];
      byte[] recoveredValue1 = recoveredValue0;
      this.spr_u25A7__u2446_((byte[])(recoveredValue1));
      boolean recoveredValue2 = this.spr_u203B_;
      if ((recoveredValue2 ? 1 : 0) == 0) {
         byte[] recoveredValue3 = this.spr_u203C_;
         this.spr_u25A0__uFE3C_((byte[])(recoveredValue3), (byte[])(arg0), (int)(arg1), (int)(arg2));
         com.spire.presentation.packages.sprrzk.spr_u203B__u2449_((byte[])(arg0), (int)(arg1), (byte[])(recoveredValue1), (int)(0), (int)(arg2));
         java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(arg1), (java.lang.Object)(arg3), (int)(arg4), (int)(arg2));
         long recoveredValue4 = this.spr_u2013_;
         long recoveredValue5 = (long)(arg2);
         long recoveredValue6 = (recoveredValue4 + recoveredValue5);
         this.spr_u2013_ = recoveredValue6;
         return;
      } else {
         com.spire.presentation.packages.sprrzk.spr_u203B__u2449_((byte[])(arg0), (int)(arg1), (byte[])(recoveredValue1), (int)(0), (int)(arg2));
         byte[] recoveredValue7 = this.spr_u203C_;
         this.spr_u25A0__uFE3C_((byte[])(recoveredValue7), (byte[])(arg0), (int)(arg1), (int)(arg2));
         java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(arg1), (java.lang.Object)(arg3), (int)(arg4), (int)(arg2));
         long recoveredValue8 = this.spr_u2013_;
         long recoveredValue9 = (long)(arg2);
         long recoveredValue10 = (recoveredValue8 + recoveredValue9);
         this.spr_u2013_ = recoveredValue10;
         return;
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
}
