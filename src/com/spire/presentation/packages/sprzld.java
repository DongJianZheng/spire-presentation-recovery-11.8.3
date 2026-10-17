package com.spire.presentation.packages;


import com.spire.presentation.packages.sprff;
import com.spire.presentation.packages.sprko;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprpjz;
import com.spire.presentation.packages.sprrfd;
import com.spire.presentation.packages.sprrj;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.sprtsa;
import com.spire.presentation.packages.sprugd;
import com.spire.presentation.packages.sprvnd;
import com.spire.presentation.packages.sprzra;
public class sprzld implements sprko, sprrj {
   private long spr_uFEFF__u2014_;
   private byte[] spr_u00AC_;
   private byte[] spr_uFE3B_;
   private byte[][] spr_u203B_;
   private sprff spr_u00A7_;
   public short[] spr_u2046_;
   public byte[] spr_u2122_;
   private byte[] spr_u2021_;
   public byte[] spr_u2022_;
   private byte[] spr_u00AE_;
   private byte[] spr_u00A9_;
   public byte[] spr_u2019_;
   private byte[] spr_u00B6_;
   private static final int spr_u201C_ = 32;
   public byte[] spr_u2018_;
   private byte[] spr_u2020_;
   public byte[] spr_u2026_;
   private int spr_u203C_;
   private static final byte[] spr_u201D_;
   public short[] spr_u2031_;

   @Override
   public int spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */() {
      return 32;
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return 32;
   }

   public void spr_u2327__u21A1_/* $VF was: spr⌧↡ */(byte[] abyte, int i) {
      int l3 = 0;
      System.arraycopy(abyte, i, this.spr_uFE3B_, 0, 32);
      System.arraycopy(this.spr_u00AC_, 0, this.spr_u2122_, 0, 32);
      System.arraycopy(this.spr_uFE3B_, 0, this.spr_u2019_, 0, 32);

      for (int j = 0; l3 < 32; l3 = j) {
         byte b5 = this.spr_u2122_[j];
         int i4 = j;
         b5 = (byte)(b5 ^ this.spr_u2019_[j]);
         j++;
         this.spr_u2018_[i4] = b5;
      }

      this.spr_u2026__u06E9_/* $VF was: spr…۩ */(this.spr_u2534__u06E9_/* $VF was: spr┴۩ */(this.spr_u2018_), this.spr_u2026_, 0, this.spr_u00AC_, 0);

      int l;
      for (int i1 = l = 1; i1 < 4; i1 = l) {
         byte[] abyte1 = this.spr_u2510__u21A1_/* $VF was: spr┐↡ */(this.spr_u2122_);

         int k;
         for (int j1 = k = 0; j1 < 32; j1 = k) {
            byte b0 = abyte1[k];
            byte[] abyte2 = this.spr_u203B_[l];
            int l2 = k;
            byte b1 = (byte)(b0 ^ abyte2[k]);
            k++;
            this.spr_u2122_[l2] = b1;
         }

         this.spr_u2019_ = this.spr_u2510__u21A1_/* $VF was: spr┐↡ */(this.spr_u2510__u21A1_/* $VF was: spr┐↡ */(this.spr_u2019_));

         for (int k1 = k = 0; k1 < 32; k1 = k) {
            byte b2 = this.spr_u2122_[k];
            int i3 = k;
            b2 = (byte)(b2 ^ this.spr_u2019_[k]);
            k++;
            this.spr_u2018_[i3] = b2;
         }

         this.spr_u2026__u06E9_/* $VF was: spr…۩ */(this.spr_u2534__u06E9_/* $VF was: spr┴۩ */(this.spr_u2018_), this.spr_u2026_, l * 8, this.spr_u00AC_, l++ * 8);
      }

      for (int l1 = l = 0; l1 < 12; l1 = l) {
         l++;
         this.spr_u2247__u06E9_/* $VF was: spr≇۩ */(this.spr_u2026_);
      }

      for (int i2 = l = 0; i2 < 32; i2 = l) {
         byte b3 = this.spr_u2026_[l];
         int j3 = l;
         b3 = (byte)(b3 ^ this.spr_uFE3B_[l]);
         l++;
         this.spr_u2026_[j3] = b3;
      }

      this.spr_u2247__u06E9_/* $VF was: spr≇۩ */(this.spr_u2026_);

      for (int j2 = l = 0; j2 < 32; j2 = l) {
         byte b4 = this.spr_u00AC_[l];
         int k3 = l;
         b4 = (byte)(b4 ^ this.spr_u2026_[l]);
         l++;
         this.spr_u2026_[k3] = b4;
      }

      for (int k2 = l = 0; k2 < 61; k2 = l) {
         l++;
         this.spr_u2247__u06E9_/* $VF was: spr≇۩ */(this.spr_u2026_);
      }

      System.arraycopy(this.spr_u2026_, 0, this.spr_u00AC_, 0, this.spr_u00AC_.length);
   }

   @Override
   public sprrj spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprzld(this);
   }

   static {
      byte[] abyte = new byte[32];
      boolean flag = true;
      abyte[0] = 0;
      abyte[1] = -1;
      abyte[2] = 0;
      abyte[3] = -1;
      abyte[4] = 0;
      abyte[5] = -1;
      abyte[6] = 0;
      abyte[7] = -1;
      abyte[8] = -1;
      abyte[9] = 0;
      abyte[10] = -1;
      abyte[11] = 0;
      abyte[12] = -1;
      abyte[13] = 0;
      abyte[14] = -1;
      abyte[15] = 0;
      abyte[16] = 0;
      abyte[17] = -1;
      abyte[18] = -1;
      abyte[19] = 0;
      abyte[20] = -1;
      abyte[21] = 0;
      abyte[22] = 0;
      abyte[23] = -1;
      abyte[24] = -1;
      abyte[25] = 0;
      abyte[26] = 0;
      abyte[27] = 0;
      abyte[28] = -1;
      abyte[29] = -1;
      abyte[30] = 0;
      abyte[31] = -1;
      spr_u201D_ = abyte;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprpjz.spr_u2156__u201C_/* $VF was: spr⅖“ */("?y+bK\u0002I\u0007");
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      this.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
      System.arraycopy(this.spr_u00AC_, 0, abyte, i, this.spr_u00AC_.length);
      this.spr_u2504_/* $VF was: spr┄ */();
      return 32;
   }

   @Override
   public void spr_u2579_/* $VF was: spr╹ */(sprrj sprrj) {
      sprzld sprzldx;
      sprzld sprzldx__local168_14 = sprzldx = (sprzld)sprrj;
      this.spr_u2020_ = sprzldx__local168_14.spr_u2020_;
      boolean flag = true;
      this.spr_u00A7_.spr_u2510_/* $VF was: spr┐ */(true, new sprrfd(null, this.spr_u2020_));
      this.spr_u2504_/* $VF was: spr┄ */();
      System.arraycopy(sprzldx__local168_14.spr_u00AC_, 0, this.spr_u00AC_, 0, sprzldx__local168_14.spr_u00AC_.length);
      System.arraycopy(sprzldx__local168_14.spr_u00AE_, 0, this.spr_u00AE_, 0, sprzldx__local168_14.spr_u00AE_.length);
      System.arraycopy(sprzldx__local168_14.spr_uFE3B_, 0, this.spr_uFE3B_, 0, sprzldx__local168_14.spr_uFE3B_.length);
      System.arraycopy(sprzldx__local168_14.spr_u00A9_, 0, this.spr_u00A9_, 0, sprzldx__local168_14.spr_u00A9_.length);
      System.arraycopy(sprzldx__local168_14.spr_u203B_[1], 0, this.spr_u203B_[1], 0, sprzldx__local168_14.spr_u203B_[1].length);
      System.arraycopy(sprzldx__local168_14.spr_u203B_[2], 0, this.spr_u203B_[2], 0, sprzldx__local168_14.spr_u203B_[2].length);
      System.arraycopy(sprzldx__local168_14.spr_u203B_[3], 0, this.spr_u203B_[3], 0, sprzldx__local168_14.spr_u203B_[3].length);
      System.arraycopy(sprzldx__local168_14.spr_u00B6_, 0, this.spr_u00B6_, 0, sprzldx__local168_14.spr_u00B6_.length);
      this.spr_u203C_ = sprzldx__local168_14.spr_u203C_;
      this.spr_uFEFF__u2014_ = sprzldx__local168_14.spr_uFEFF__u2014_;
   }

   public sprzld() {
      byte[] abyte4 = new byte[32];
      boolean flag9 = true;
      this.spr_u00AC_ = abyte4;
      byte[] abyte3 = new byte[32];
      boolean flag3 = true;
      this.spr_u00AE_ = abyte3;
      byte[] abyte2 = new byte[32];
      boolean flag1 = true;
      this.spr_uFE3B_ = abyte2;
      byte[] abyte1 = new byte[32];
      boolean flag = true;
      this.spr_u00A9_ = abyte1;
      this.spr_u203B_ = new byte[4][32];
      byte[] abyte7 = new byte[32];
      boolean flag11 = true;
      this.spr_u00B6_ = abyte7;
      this.spr_u00A7_ = new sprugd();
      byte[] abyte6 = new byte[32];
      boolean flag10 = true;
      this.spr_u2021_ = abyte6;
      byte[] abyte5 = new byte[8];
      boolean flag8 = true;
      this.spr_u2022_ = abyte5;
      short[] ashort1 = new short[16];
      boolean flag7 = true;
      this.spr_u2031_ = ashort1;
      short[] ashort = new short[16];
      boolean flag6 = true;
      this.spr_u2046_ = ashort;
      byte[] abyte = new byte[32];
      boolean flag5 = true;
      this.spr_u2026_ = abyte;
      abyte4 = new byte[32];
      flag9 = true;
      this.spr_u2122_ = abyte4;
      abyte3 = new byte[32];
      boolean flag4 = true;
      this.spr_u2019_ = abyte3;
      abyte2 = new byte[32];
      boolean flag2 = true;
      this.spr_u2018_ = abyte2;
      this.spr_u2020_ = sprugd.spr_u233E__u21A1_/* $VF was: spr⌾↡ */(sprvnd.spr_u2156__u201C_/* $VF was: spr⅖“ */("yG|"));
      this.spr_u00A7_.spr_u2510_/* $VF was: spr┐ */(true, new sprrfd(null, this.spr_u2020_));
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      sprzld sprzld = this;

      while (sprzld.spr_u203C_ != 0 && j > 0) {
         sprzld = this;
         this.spr_u244A_/* $VF was: spr⑊ */(abyte[i++]);
         j--;
      }

      for (int k = j; k > this.spr_u00B6_.length; k = j) {
         System.arraycopy(abyte, i, this.spr_u00B6_, 0, this.spr_u00B6_.length);
         this.spr_u201C__u21A1_/* $VF was: spr“↡ */(this.spr_u00B6_);
         this.spr_u2327__u21A1_/* $VF was: spr⌧↡ */(this.spr_u00B6_, 0);
         i += this.spr_u00B6_.length;
         j -= this.spr_u00B6_.length;
         this.spr_uFEFF__u2014_ = this.spr_uFEFF__u2014_ + this.spr_u00B6_.length;
      }

      for (int l = j; l > 0; l = --j) {
         this.spr_u244A_/* $VF was: spr⑊ */(abyte[i++]);
      }
   }

   public sprzld(byte[] abyte) {
      byte[] abyte5 = new byte[32];
      boolean flag9 = true;
      this.spr_u00AC_ = abyte5;
      byte[] abyte4 = new byte[32];
      boolean flag3 = true;
      this.spr_u00AE_ = abyte4;
      byte[] abyte3 = new byte[32];
      boolean flag1 = true;
      this.spr_uFE3B_ = abyte3;
      byte[] abyte2 = new byte[32];
      boolean flag = true;
      this.spr_u00A9_ = abyte2;
      this.spr_u203B_ = new byte[4][32];
      byte[] abyte8 = new byte[32];
      boolean flag11 = true;
      this.spr_u00B6_ = abyte8;
      this.spr_u00A7_ = new sprugd();
      byte[] abyte7 = new byte[32];
      boolean flag10 = true;
      this.spr_u2021_ = abyte7;
      byte[] abyte6 = new byte[8];
      boolean flag8 = true;
      this.spr_u2022_ = abyte6;
      short[] ashort1 = new short[16];
      boolean flag7 = true;
      this.spr_u2031_ = ashort1;
      short[] ashort = new short[16];
      boolean flag6 = true;
      this.spr_u2046_ = ashort;
      byte[] abyte1 = new byte[32];
      boolean flag5 = true;
      this.spr_u2026_ = abyte1;
      abyte5 = new byte[32];
      flag9 = true;
      this.spr_u2122_ = abyte5;
      abyte4 = new byte[32];
      boolean flag4 = true;
      this.spr_u2019_ = abyte4;
      abyte3 = new byte[32];
      boolean flag2 = true;
      this.spr_u2018_ = abyte3;
      this.spr_u2020_ = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      this.spr_u00A7_.spr_u2510_/* $VF was: spr┐ */(true, new sprrfd(null, this.spr_u2020_));
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int i2 = 0;
      this.spr_uFEFF__u2014_ = 0L;
      this.spr_u203C_ = 0;

      for (int i = 0; i2 < this.spr_u00AC_.length; i2 = i) {
         this.spr_u00AC_[i++] = 0;
      }

      int j;
      for (int k = j = 0; k < this.spr_u00AE_.length; k = j) {
         this.spr_u00AE_[j++] = 0;
      }

      for (int l = j = 0; l < this.spr_uFE3B_.length; l = j) {
         this.spr_uFE3B_[j++] = 0;
      }

      for (int i1 = j = 0; i1 < this.spr_u203B_[1].length; i1 = j) {
         this.spr_u203B_[1][j++] = 0;
      }

      for (int j1 = j = 0; j1 < this.spr_u203B_[3].length; j1 = j) {
         this.spr_u203B_[3][j++] = 0;
      }

      for (int k1 = j = 0; k1 < this.spr_u00A9_.length; k1 = j) {
         this.spr_u00A9_[j++] = 0;
      }

      for (int l1 = j = 0; l1 < this.spr_u00B6_.length; l1 = j) {
         this.spr_u00B6_[j++] = 0;
      }

      System.arraycopy(spr_u201D_, 0, this.spr_u203B_[2], 0, spr_u201D_.length);
   }

   public sprzld(sprzld sprzld) {
      byte[] abyte3 = new byte[32];
      boolean flag9 = true;
      this.spr_u00AC_ = abyte3;
      byte[] abyte2 = new byte[32];
      boolean flag4 = true;
      this.spr_u00AE_ = abyte2;
      byte[] abyte1 = new byte[32];
      boolean flag2 = true;
      this.spr_uFE3B_ = abyte1;
      byte[] abyte = new byte[32];
      boolean flag = true;
      this.spr_u00A9_ = abyte;
      this.spr_u203B_ = new byte[4][32];
      byte[] abyte6 = new byte[32];
      boolean flag11 = true;
      this.spr_u00B6_ = abyte6;
      this.spr_u00A7_ = new sprugd();
      byte[] abyte5 = new byte[32];
      boolean flag10 = true;
      this.spr_u2021_ = abyte5;
      byte[] abyte4 = new byte[8];
      boolean flag8 = true;
      this.spr_u2022_ = abyte4;
      short[] ashort1 = new short[16];
      boolean flag7 = true;
      this.spr_u2031_ = ashort1;
      short[] ashort = new short[16];
      boolean flag6 = true;
      this.spr_u2046_ = ashort;
      abyte3 = new byte[32];
      flag9 = true;
      this.spr_u2026_ = abyte3;
      abyte2 = new byte[32];
      boolean flag5 = true;
      this.spr_u2122_ = abyte2;
      abyte1 = new byte[32];
      boolean flag3 = true;
      this.spr_u2019_ = abyte1;
      abyte = new byte[32];
      boolean flag1 = true;
      this.spr_u2018_ = abyte;
      this.spr_u2579_/* $VF was: spr╹ */(sprzld);
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u00B6_[this.spr_u203C_++] = (byte)i;
      if (this.spr_u203C_ == this.spr_u00B6_.length) {
         this.spr_u201C__u21A1_/* $VF was: spr“↡ */(this.spr_u00B6_);
         this.spr_u2327__u21A1_/* $VF was: spr⌧↡ */(this.spr_u00B6_, 0);
         this.spr_u203C_ = 0;
      }

      this.spr_uFEFF__u2014_++;
   }

   private void spr_u2247__u06E9_(byte[] arg0) {
      this.spr_u233A__u21A1_(arg0, this.spr_u2031_);
      this.spr_u2046_[15] = (short)(this.spr_u2031_[0] ^ this.spr_u2031_[1] ^ this.spr_u2031_[2] ^ this.spr_u2031_[3] ^ this.spr_u2031_[12] ^ this.spr_u2031_[15]);
      System.arraycopy(this.spr_u2031_, 1, this.spr_u2046_, 0, 15);
      this.spr_u2584__u06E9_(this.spr_u2046_, arg0);
   }

   private /* synthetic */ byte[] spr_u2534__u06E9_(byte[] arg0) {
        int n;
        int n2 = n = 0;
        while (n2 < 8) {
            sprzld sprzld2 = this;
            sprzld2.spr_u2021_[4 * n] = arg0[n];
            sprzld2.spr_u2021_[1 + 4 * n] = arg0[8 + n];
            sprzld2.spr_u2021_[2 + 4 * n] = arg0[16 + n];
            int n3 = 3 + 4 * n;
            byte by = arg0[24 + n];
            sprzld2.spr_u2021_[n3] = by;
            n2 = ++n;
        }
        return this.spr_u2021_;
    }

   private /* synthetic */ byte[] spr_u2510__u21A1_(byte[] arg0) {
        int n;
        int n2 = n = 0;
        while (n2 < 8) {
            int n3 = n;
            byte by = (byte)(arg0[n] ^ arg0[n3 + 8]);
            this.spr_u2022_[n3] = by;
            n2 = ++n;
        }
        System.arraycopy(arg0, 8, arg0, 0, 24);
        System.arraycopy(this.spr_u2022_, 0, arg0, 24, 8);
        return arg0;
    }

   private /* synthetic */ void spr_u201C__u21A1_(byte[] arg0) {
        int n;
        int n2 = 0;
        int n3 = n = 0;
        while (n3 != this.spr_u00A9_.length) {
            sprzld sprzld2 = this;
            int n4 = (sprzld2.spr_u00A9_[n] & 0xFF) + (arg0[n] & 0xFF) + n2;
            sprzld2.spr_u00A9_[n] = (byte)n4;
            n2 = n4 >>> 8;
            n3 = ++n;
        }
    }

   private /* synthetic */ void spr_u2026__u06E9_(byte[] arg0, byte[] arg1, int arg2, byte[] arg3, int arg4) {
        sprzld sprzld2 = this;
        sprzld2.spr_u00A7_.spr_u2510_(true, (sprt)new sprnld(arg0));
        sprzld2.spr_u00A7_.spr_u2543_(arg3, arg4, arg1, arg2);
    }


private /* synthetic */ void spr_u233A__u21A1_(byte[] arg0, short[] arg1) {
        int n;
        int n2 = n = 0;
        while (n2 < arg0.length / 2) {
            int n3 = n;
            short s = (short)(arg0[n * 2 + 1] << 8 & 0xFF00 | arg0[n3 * 2] & 0xFF);
            arg1[n3] = s;
            n2 = ++n;
        }
    }

private /* synthetic */ void spr_u2547__uFE34_() {
        sprzld sprzld2 = this;
        sprzld sprzld3 = sprzld2;
        sprtsa.spr_u233E__u2021_(this.spr_uFEFF__u2014_ * 8L, sprzld2.spr_u00AE_, 0);
        while (sprzld3.spr_u203C_ != 0) {
            sprzld sprzld4 = this;
            sprzld3 = sprzld4;
            sprzld4.spr_u244A_((byte)0);
        }
        sprzld sprzld5 = this;
        sprzld5.spr_u2327__u21A1_(sprzld5.spr_u00AE_, 0);
        sprzld5.spr_u2327__u21A1_(sprzld5.spr_u00A9_, 0);
    }

private /* synthetic */ void spr_u2584__u06E9_(short[] arg0, byte[] arg1) {
        int n;
        int n2 = n = 0;
        while (n2 < arg1.length / 2) {
            arg1[n * 2 + 1] = (byte)(arg0[n] >> 8);
            int n3 = n * 2;
            byte by = (byte)arg0[n];
            arg1[n3] = by;
            n2 = ++n;
        }
    }
}
