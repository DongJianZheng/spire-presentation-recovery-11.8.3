package com.spire.presentation.packages;

public class sprtil implements sprpl {
   private int spr_u2042_;
   private byte[] spr_u2030_;
   private long spr_uFE3C_;
   private byte[] spr_u2023_;
   private int spr_u2013_;
   private int spr_uFEFF__u2014_;
   private static final byte[][] spr_u00AC_;
   private int spr_uFE3B_;
   private int spr_u203B_;
   private byte[] spr_u00A7_;
   private final spriil spr_u2046_;
   private int spr_u2122_ = 32;
   private int spr_u2021_;
   private int[] spr_u2022_;
   private int spr_u00AE_;
   private int spr_u00A9_;
   private boolean spr_u2019_;
   private static final int spr_u00B6_ = 64;
   private static final int[] spr_u201C_;
   private int spr_u2018_;
   private int[] spr_u2020_;
   private byte[] spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private static final int spr_u2031_ = 10;

   public sprtil(sprtil sprtil) {
      this.spr_uFE3B_ = 0;
      this.spr_u2023_ = null;
      this.spr_u2026_ = null;
      this.spr_u2030_ = null;
      this.spr_u2021_ = 1;
      this.spr_u203C_ = 1;
      this.spr_u2018_ = 0;
      this.spr_uFE3C_ = 0L;
      this.spr_u00AE_ = 0;
      this.spr_uFEFF__u2014_ = 0;
      this.spr_u2019_ = false;
      this.spr_u00A7_ = null;
      this.spr_u201D_ = 0;
      int[] aint = new int[16];
      boolean flag = true;
      this.spr_u2020_ = aint;
      this.spr_u2022_ = null;
      this.spr_u2013_ = 0;
      this.spr_u00A9_ = 0;
      this.spr_u2042_ = 0;
      this.spr_u203B_ = 0;
      this.spr_u201D_ = sprtil.spr_u201D_;
      this.spr_u00A7_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(sprtil.spr_u00A7_);
      this.spr_uFE3B_ = sprtil.spr_uFE3B_;
      this.spr_u2030_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(sprtil.spr_u2030_);
      this.spr_u2122_ = sprtil.spr_u2122_;
      this.spr_u2020_ = sproze.spr_u2247__u2021_/* $VF was: spr≇‡ */(sprtil.spr_u2020_);
      this.spr_u2022_ = sproze.spr_u2247__u2021_/* $VF was: spr≇‡ */(sprtil.spr_u2022_);
      this.spr_u2013_ = sprtil.spr_u2013_;
      this.spr_u00A9_ = sprtil.spr_u00A9_;
      this.spr_u2042_ = sprtil.spr_u2042_;
      this.spr_u2023_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(sprtil.spr_u2023_);
      this.spr_u2026_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(sprtil.spr_u2026_);
      this.spr_u2021_ = sprtil.spr_u2021_;
      this.spr_u203C_ = sprtil.spr_u203C_;
      this.spr_u2018_ = sprtil.spr_u2018_;
      this.spr_uFE3C_ = sprtil.spr_uFE3C_;
      this.spr_u00AE_ = sprtil.spr_u00AE_;
      this.spr_uFEFF__u2014_ = sprtil.spr_uFEFF__u2014_;
      this.spr_u2046_ = sprtil.spr_u2046_;
   }

   public sprtil(int i, spriil spriil) {
      this.spr_uFE3B_ = 0;
      this.spr_u2023_ = null;
      this.spr_u2026_ = null;
      this.spr_u2030_ = null;
      this.spr_u2021_ = 1;
      this.spr_u203C_ = 1;
      this.spr_u2018_ = 0;
      this.spr_uFE3C_ = 0L;
      this.spr_u00AE_ = 0;
      this.spr_uFEFF__u2014_ = 0;
      this.spr_u2019_ = false;
      this.spr_u00A7_ = null;
      this.spr_u201D_ = 0;
      int[] aint = new int[16];
      boolean flag = true;
      this.spr_u2020_ = aint;
      this.spr_u2022_ = null;
      this.spr_u2013_ = 0;
      this.spr_u00A9_ = 0;
      this.spr_u2042_ = 0;
      this.spr_u203B_ = 0;
      if (i >= 8 && i <= 256 && i % 8 == 0) {
         this.spr_u2122_ = i / 8;
         this.spr_u2046_ = spriil;
         sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprhel.spr_u2546__u2449_/* $VF was: spr╆⑉ */(this, i, spriil));
         this.spr_u222F__u246B_/* $VF was: spr∯⑫ */(null, null, null);
      } else {
         throw new IllegalArgumentException(
            sprksy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "l#o$k]]OJ\u0006I\n]\u001b\u000e\rG\u001b\u000e\u0003K\u0001I\u001bFOC\u001a]\u001b\u000e\rKOOOC\u001aB\u001bG\u001fB\n\u000e\u0000HO\u0016OO\u0001JO@\u0000ZOI\u001dK\u000eZ\n\\OZ\u0007O\u0001\u000e]\u001bY"
            )
         );
      }
   }

   public sprtil(int i, int j, long k) {
      this(i, j, k, spriil.spr_u2020_);
   }

   public void spr_u2503__u2447_/* $VF was: spr┃⑇ */() {
      if (this.spr_u2030_ != null) {
         sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u2030_, (byte)0);
         sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u00A7_, (byte)0);
      }
   }

   public sprtil() {
      this(256, spriil.spr_u2020_);
   }

   public sprtil(int i) {
      this(i, spriil.spr_u2020_);
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      if (64 - this.spr_u201D_ == 0) {
         this.spr_u2013_ += 64;
         if (this.spr_u2013_ == 0) {
            this.spr_u00A9_++;
         }

         this.spr_u257F__u244A_/* $VF was: spr╿⑊ */(this.spr_u00A7_, 0);
         sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u00A7_, (byte)0);
         this.spr_u00A7_[0] = (byte)i;
         this.spr_u201D_ = 1;
      } else {
         this.spr_u00A7_[this.spr_u201D_] = (byte)i;
         this.spr_u201D_++;
      }
   }

   public sprtil(byte[] abyte, int i, byte[] abyte1, byte[] abyte2, spriil spriil) {
      this.spr_uFE3B_ = 0;
      this.spr_u2023_ = null;
      this.spr_u2026_ = null;
      this.spr_u2030_ = null;
      this.spr_u2021_ = 1;
      this.spr_u203C_ = 1;
      this.spr_u2018_ = 0;
      this.spr_uFE3C_ = 0L;
      this.spr_u00AE_ = 0;
      this.spr_uFEFF__u2014_ = 0;
      this.spr_u2019_ = false;
      this.spr_u00A7_ = null;
      this.spr_u201D_ = 0;
      int[] aint = new int[16];
      boolean flag = true;
      this.spr_u2020_ = aint;
      this.spr_u2022_ = null;
      this.spr_u2013_ = 0;
      this.spr_u00A9_ = 0;
      this.spr_u2042_ = 0;
      this.spr_u203B_ = 0;
      if (i >= 1 && i <= 32) {
         this.spr_u2122_ = i;
         this.spr_u2046_ = spriil;
         sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprhel.spr_u2546__u2449_/* $VF was: spr╆⑉ */(this, i * 8, spriil));
         this.spr_u222F__u246B_/* $VF was: spr∯⑫ */(abyte1, abyte2, abyte);
      } else {
         throw new IllegalArgumentException(
            sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("qENJTB\\\u000b\\B_NK_\u0018G]E__P\u000b\u0010Y]ZMBJN\\\u0011\u0018\u001a\u0018\u0006\u0018\u0018\n\u0002")
         );
      }
   }

   public sprtil(byte[] abyte, int i, byte[] abyte1, byte[] abyte2) {
      this(abyte, i, abyte1, abyte2, spriil.spr_u2020_);
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      if (i > abyte.length - this.spr_u2122_) {
         throw new sprwjl(sprksy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000[\u001b^\u001aZOL\u001aH\tK\u001d\u000e\u001bA\u0000\u000e\u001cF\u0000\\\u001b"));
      }

      this.spr_u2042_ = -1;
      if (this.spr_u2019_) {
         this.spr_u203B_ = -1;
      }

      this.spr_u2013_ = this.spr_u2013_ + this.spr_u201D_;
      if (this.spr_u2013_ < 0 && this.spr_u201D_ > -this.spr_u2013_) {
         this.spr_u00A9_++;
      }

      this.spr_u257F__u244A_/* $VF was: spr╿⑊ */(this.spr_u00A7_, 0);
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u00A7_, (byte)0);
      sproze.spr_u322F__u20E0__u201D_/* $VF was: spr㈯⃠” */(this.spr_u2020_, 0);
      int j = this.spr_u2122_ >>> 2;
      int k = this.spr_u2122_ & 3;
      sprpxe.spr_u258C__u222C_/* $VF was: spr▌∬ */(this.spr_u2022_, 0, j, abyte, i);
      if (k > 0) {
         byte[] abyte2 = new byte[4];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         sprpxe.spr_u2581__u201D_/* $VF was: spr▁” */(this.spr_u2022_[j], abyte1, 0);
         System.arraycopy(abyte1, 0, abyte, i + this.spr_u2122_ - k, k);
      }

      sproze.spr_u322F__u20E0__u201D_/* $VF was: spr㈯⃠” */(this.spr_u2022_, 0);
      this.spr_u2504_/* $VF was: spr┄ */();
      return this.spr_u2122_;
   }

   public sprtil(byte[] abyte, spriil spriil) {
      this.spr_uFE3B_ = 0;
      this.spr_u2023_ = null;
      this.spr_u2026_ = null;
      this.spr_u2030_ = null;
      this.spr_u2021_ = 1;
      this.spr_u203C_ = 1;
      this.spr_u2018_ = 0;
      this.spr_uFE3C_ = 0L;
      this.spr_u00AE_ = 0;
      this.spr_uFEFF__u2014_ = 0;
      this.spr_u2019_ = false;
      this.spr_u00A7_ = null;
      this.spr_u201D_ = 0;
      int[] aint = new int[16];
      boolean flag = true;
      this.spr_u2020_ = aint;
      this.spr_u2022_ = null;
      this.spr_u2013_ = 0;
      this.spr_u00A9_ = 0;
      this.spr_u2042_ = 0;
      this.spr_u203B_ = 0;
      this.spr_u2046_ = spriil;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprhel.spr_u2546__u2449_/* $VF was: spr╆⑉ */(this, abyte.length * 8, spriil));
      this.spr_u222F__u246B_/* $VF was: spr∯⑫ */(null, null, abyte);
   }

   public sprtil(byte[] abyte) {
      this(abyte, spriil.spr_u2020_);
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return this.spr_u2122_;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprksy.spr_u2156__u201C_/* $VF was: spr⅖“ */("-b.e*\u001c\u001c");
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2042_ = this.spr_u201D_ = 0;
      this.spr_u203B_ = 0;
      this.spr_u2013_ = 0;
      this.spr_u00A9_ = 0;
      this.spr_u2019_ = false;
      this.spr_u2022_ = null;
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u00A7_, (byte)0);
      if (this.spr_u2030_ != null) {
         System.arraycopy(this.spr_u2030_, 0, this.spr_u00A7_, 0, this.spr_u2030_.length);
         this.spr_u201D_ = 64;
      }

      this.spr_u222F__u246B_/* $VF was: spr∯⑫ */(this.spr_u2023_, this.spr_u2026_, this.spr_u2030_);
   }

   static {
      int[] aint = new int[8];
      boolean flag = true;
      aint[0] = 1779033703;
      aint[1] = -1150833019;
      aint[2] = 1013904242;
      aint[3] = -1521486534;
      aint[4] = 1359893119;
      aint[5] = -1694144372;
      aint[6] = 528734635;
      aint[7] = 1541459225;
      spr_u201C_ = aint;
      byte[][] abyte = new byte[10][];
      flag = true;
      byte[] abyte1 = new byte[16];
      boolean flag1 = true;
      abyte1[0] = 0;
      abyte1[1] = 1;
      abyte1[2] = 2;
      abyte1[3] = 3;
      abyte1[4] = 4;
      abyte1[5] = 5;
      abyte1[6] = 6;
      abyte1[7] = 7;
      abyte1[8] = 8;
      abyte1[9] = 9;
      abyte1[10] = 10;
      abyte1[11] = 11;
      abyte1[12] = 12;
      abyte1[13] = 13;
      abyte1[14] = 14;
      abyte1[15] = 15;
      abyte[0] = abyte1;
      byte[] abyte2 = new byte[16];
      flag1 = true;
      abyte2[0] = 14;
      abyte2[1] = 10;
      abyte2[2] = 4;
      abyte2[3] = 8;
      abyte2[4] = 9;
      abyte2[5] = 15;
      abyte2[6] = 13;
      abyte2[7] = 6;
      abyte2[8] = 1;
      abyte2[9] = 12;
      abyte2[10] = 0;
      abyte2[11] = 2;
      abyte2[12] = 11;
      abyte2[13] = 7;
      abyte2[14] = 5;
      abyte2[15] = 3;
      abyte[1] = abyte2;
      byte[] abyte3 = new byte[16];
      flag1 = true;
      abyte3[0] = 11;
      abyte3[1] = 8;
      abyte3[2] = 12;
      abyte3[3] = 0;
      abyte3[4] = 5;
      abyte3[5] = 2;
      abyte3[6] = 15;
      abyte3[7] = 13;
      abyte3[8] = 10;
      abyte3[9] = 14;
      abyte3[10] = 3;
      abyte3[11] = 6;
      abyte3[12] = 7;
      abyte3[13] = 1;
      abyte3[14] = 9;
      abyte3[15] = 4;
      abyte[2] = abyte3;
      byte[] abyte4 = new byte[16];
      flag1 = true;
      abyte4[0] = 7;
      abyte4[1] = 9;
      abyte4[2] = 3;
      abyte4[3] = 1;
      abyte4[4] = 13;
      abyte4[5] = 12;
      abyte4[6] = 11;
      abyte4[7] = 14;
      abyte4[8] = 2;
      abyte4[9] = 6;
      abyte4[10] = 5;
      abyte4[11] = 10;
      abyte4[12] = 4;
      abyte4[13] = 0;
      abyte4[14] = 15;
      abyte4[15] = 8;
      abyte[3] = abyte4;
      byte[] abyte5 = new byte[16];
      flag1 = true;
      abyte5[0] = 9;
      abyte5[1] = 0;
      abyte5[2] = 5;
      abyte5[3] = 7;
      abyte5[4] = 2;
      abyte5[5] = 4;
      abyte5[6] = 10;
      abyte5[7] = 15;
      abyte5[8] = 14;
      abyte5[9] = 1;
      abyte5[10] = 11;
      abyte5[11] = 12;
      abyte5[12] = 6;
      abyte5[13] = 8;
      abyte5[14] = 3;
      abyte5[15] = 13;
      abyte[4] = abyte5;
      byte[] abyte6 = new byte[16];
      flag1 = true;
      abyte6[0] = 2;
      abyte6[1] = 12;
      abyte6[2] = 6;
      abyte6[3] = 10;
      abyte6[4] = 0;
      abyte6[5] = 11;
      abyte6[6] = 8;
      abyte6[7] = 3;
      abyte6[8] = 4;
      abyte6[9] = 13;
      abyte6[10] = 7;
      abyte6[11] = 5;
      abyte6[12] = 15;
      abyte6[13] = 14;
      abyte6[14] = 1;
      abyte6[15] = 9;
      abyte[5] = abyte6;
      byte[] abyte7 = new byte[16];
      flag1 = true;
      abyte7[0] = 12;
      abyte7[1] = 5;
      abyte7[2] = 1;
      abyte7[3] = 15;
      abyte7[4] = 14;
      abyte7[5] = 13;
      abyte7[6] = 4;
      abyte7[7] = 10;
      abyte7[8] = 0;
      abyte7[9] = 7;
      abyte7[10] = 6;
      abyte7[11] = 3;
      abyte7[12] = 9;
      abyte7[13] = 2;
      abyte7[14] = 8;
      abyte7[15] = 11;
      abyte[6] = abyte7;
      byte[] abyte8 = new byte[16];
      flag1 = true;
      abyte8[0] = 13;
      abyte8[1] = 11;
      abyte8[2] = 7;
      abyte8[3] = 14;
      abyte8[4] = 12;
      abyte8[5] = 1;
      abyte8[6] = 3;
      abyte8[7] = 9;
      abyte8[8] = 5;
      abyte8[9] = 0;
      abyte8[10] = 15;
      abyte8[11] = 4;
      abyte8[12] = 8;
      abyte8[13] = 6;
      abyte8[14] = 2;
      abyte8[15] = 10;
      abyte[7] = abyte8;
      byte[] abyte9 = new byte[16];
      flag1 = true;
      abyte9[0] = 6;
      abyte9[1] = 15;
      abyte9[2] = 14;
      abyte9[3] = 9;
      abyte9[4] = 11;
      abyte9[5] = 3;
      abyte9[6] = 0;
      abyte9[7] = 8;
      abyte9[8] = 12;
      abyte9[9] = 2;
      abyte9[10] = 13;
      abyte9[11] = 7;
      abyte9[12] = 1;
      abyte9[13] = 4;
      abyte9[14] = 10;
      abyte9[15] = 5;
      abyte[8] = abyte9;
      byte[] abyte10 = new byte[16];
      flag1 = true;
      abyte10[0] = 10;
      abyte10[1] = 2;
      abyte10[2] = 8;
      abyte10[3] = 4;
      abyte10[4] = 7;
      abyte10[5] = 6;
      abyte10[6] = 1;
      abyte10[7] = 5;
      abyte10[8] = 15;
      abyte10[9] = 11;
      abyte10[10] = 9;
      abyte10[11] = 14;
      abyte10[12] = 3;
      abyte10[13] = 12;
      abyte10[14] = 13;
      abyte10[15] = 0;
      abyte[9] = abyte10;
      spr_u00AC_ = abyte;
   }

   public sprtil(int i, byte[] abyte, byte[] abyte1, byte[] abyte2, long j, spriil spriil) {
      this.spr_uFE3B_ = 0;
      this.spr_u2023_ = null;
      this.spr_u2026_ = null;
      this.spr_u2030_ = null;
      this.spr_u2021_ = 1;
      this.spr_u203C_ = 1;
      this.spr_u2018_ = 0;
      this.spr_uFE3C_ = 0L;
      this.spr_u00AE_ = 0;
      this.spr_uFEFF__u2014_ = 0;
      this.spr_u2019_ = false;
      this.spr_u00A7_ = null;
      this.spr_u201D_ = 0;
      int[] aint = new int[16];
      boolean flag = true;
      this.spr_u2020_ = aint;
      this.spr_u2022_ = null;
      this.spr_u2013_ = 0;
      this.spr_u00A9_ = 0;
      this.spr_u2042_ = 0;
      this.spr_u203B_ = 0;
      this.spr_u2122_ = i;
      this.spr_uFE3C_ = j;
      this.spr_u2046_ = spriil;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprhel.spr_u2546__u2449_/* $VF was: spr╆⑉ */(this, i * 8, spriil));
      this.spr_u222F__u246B_/* $VF was: spr∯⑫ */(abyte1, abyte2, abyte);
   }

   public void spr_u250F__u246B_/* $VF was: spr┏⑫ */() {
      if (this.spr_u2023_ != null) {
         sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u2023_, (byte)0);
      }
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (abyte != null && j != 0) {
         int k = 0;
         int k1;
         if (this.spr_u201D_ != 0) {
            if ((k = 64 - this.spr_u201D_) >= j) {
               System.arraycopy(abyte, i, this.spr_u00A7_, this.spr_u201D_, j);
               this.spr_u201D_ += j;
               return;
            }

            System.arraycopy(abyte, i, this.spr_u00A7_, this.spr_u201D_, k);
            this.spr_u2013_ += 64;
            if (this.spr_u2013_ == 0) {
               this.spr_u00A9_++;
            }

            this.spr_u257F__u244A_/* $VF was: spr╿⑊ */(this.spr_u00A7_, 0);
            this.spr_u201D_ = 0;
            sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u00A7_, (byte)0);
            k1 = i;
         } else {
            k1 = i;
         }

         int i1 = k1 + j - 64;

         int l;
         for (int j1 = l = i + k; j1 < i1; j1 = l) {
            this.spr_u2013_ += 64;
            if (this.spr_u2013_ == 0) {
               this.spr_u00A9_++;
            }

            int l1 = l;
            l += 64;
            this.spr_u257F__u244A_/* $VF was: spr╿⑊ */(abyte, l1);
         }

         System.arraycopy(abyte, l, this.spr_u00A7_, 0, i + j - l);
         this.spr_u201D_ += i + j - l;
      }
   }

   public void spr_u2546__u246B_/* $VF was: spr╆⑫ */() {
      this.spr_u2019_ = true;
   }

   public sprtil(int i, int j, long k, spriil spriil) {
      this.spr_uFE3B_ = 0;
      this.spr_u2023_ = null;
      this.spr_u2026_ = null;
      this.spr_u2030_ = null;
      this.spr_u2021_ = 1;
      this.spr_u203C_ = 1;
      this.spr_u2018_ = 0;
      this.spr_uFE3C_ = 0L;
      this.spr_u00AE_ = 0;
      this.spr_uFEFF__u2014_ = 0;
      this.spr_u2019_ = false;
      this.spr_u00A7_ = null;
      this.spr_u201D_ = 0;
      int[] aint = new int[16];
      boolean flag = true;
      this.spr_u2020_ = aint;
      this.spr_u2022_ = null;
      this.spr_u2013_ = 0;
      this.spr_u00A9_ = 0;
      this.spr_u2042_ = 0;
      this.spr_u203B_ = 0;
      this.spr_u2122_ = i;
      this.spr_uFE3C_ = k;
      this.spr_u2021_ = 0;
      this.spr_u203C_ = 0;
      this.spr_u2018_ = j;
      this.spr_uFEFF__u2014_ = j;
      this.spr_u00AE_ = 0;
      this.spr_u2046_ = spriil;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprhel.spr_u2546__u2449_/* $VF was: spr╆⑉ */(this, i * 8, spriil));
      this.spr_u222F__u246B_/* $VF was: spr∯⑫ */(null, null, null);
   }

   @Override
   public int spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */() {
      return 64;
   }

   public sprtil(byte[] abyte, byte[] abyte1) {
      this.spr_uFE3B_ = 0;
      this.spr_u2023_ = null;
      this.spr_u2026_ = null;
      this.spr_u2030_ = null;
      this.spr_u2021_ = 1;
      this.spr_u203C_ = 1;
      this.spr_u2018_ = 0;
      this.spr_uFE3C_ = 0L;
      this.spr_u00AE_ = 0;
      this.spr_uFEFF__u2014_ = 0;
      this.spr_u2019_ = false;
      this.spr_u00A7_ = null;
      this.spr_u201D_ = 0;
      int[] aint = new int[16];
      boolean flag1 = true;
      this.spr_u2020_ = aint;
      this.spr_u2022_ = null;
      this.spr_u2013_ = 0;
      this.spr_u00A9_ = 0;
      this.spr_u2042_ = 0;
      this.spr_u203B_ = 0;
      this.spr_u2046_ = spriil.spr_u2020_;
      this.spr_u2122_ = abyte1[0];
      this.spr_uFE3B_ = abyte1[1];
      this.spr_u2021_ = abyte1[2];
      this.spr_u203C_ = abyte1[3];
      this.spr_u2018_ = sprpxe.spr_u2503__u201D_/* $VF was: spr┃” */(abyte1, 4);
      this.spr_uFE3C_ = this.spr_uFE3C_ | sprpxe.spr_u2503__u201D_/* $VF was: spr┃” */(abyte1, 8);
      this.spr_u00AE_ = abyte1[14];
      this.spr_uFEFF__u2014_ = abyte1[15];
      byte[] abyte4 = new byte[8];
      boolean flag = true;
      byte[] abyte2 = abyte4;
      abyte4 = new byte[8];
      flag = true;
      byte[] abyte3 = abyte4;
      System.arraycopy(abyte1, 16, abyte2, 0, 8);
      System.arraycopy(abyte1, 24, abyte3, 0, 8);
      this.spr_u222F__u246B_/* $VF was: spr∯⑫ */(abyte2, abyte3, abyte);
   }

   private void spr_u222F__u246B_(byte[] arg0, byte[] arg1, byte[] arg2) {
      byte[] var10002 = new byte[64];
      boolean var10004 = true;
      this.spr_u00A7_ = var10002;
      if (arg2 != null && arg2.length > 0) {
         this.spr_uFE3B_ = arg2.length;
         if (this.spr_uFE3B_ > 32) {
            throw new IllegalArgumentException(sprrkaa.spr_u2156__u201C_("`]RK\u000b\u0006\u000b\u000b\u0019\u0018IA_]X\u0018JJN\u0018EW_\u0018XM[HDJ_]O"));
         }

         byte[] var10005 = new byte[this.spr_uFE3B_];
         boolean var10007 = true;
         this.spr_u2030_ = var10005;
         System.arraycopy(arg2, 0, this.spr_u2030_, 0, this.spr_uFE3B_);
         System.arraycopy(arg2, 0, this.spr_u00A7_, 0, this.spr_uFE3B_);
         this.spr_u201D_ = 64;
      }

      if (this.spr_u2022_ == null) {
         int[] var10010 = new int[8];
         boolean var10012 = true;
         this.spr_u2022_ = var10010;
         this.spr_u2022_[0] = spr_u201C_[0] ^ (this.spr_u2122_ | this.spr_uFE3B_ << 8 | this.spr_u2021_ << 16 | this.spr_u203C_ << 24);
         this.spr_u2022_[1] = spr_u201C_[1] ^ this.spr_u2018_;
         int var4 = (int)(this.spr_uFE3C_ >> 32);
         int var5 = (int)this.spr_uFE3C_;
         this.spr_u2022_[2] = spr_u201C_[2] ^ var5;
         this.spr_u2022_[3] = spr_u201C_[3] ^ (var4 | this.spr_u00AE_ << 16 | this.spr_uFEFF__u2014_ << 24);
         this.spr_u2022_[4] = spr_u201C_[4];
         this.spr_u2022_[5] = spr_u201C_[5];
         if (arg0 != null) {
            if (arg0.length != 8) {
               throw new IllegalArgumentException(sprksy.spr_u2156__u201C_("<O\u0003ZOB\n@\bZ\u0007\u000e\u0002[\u001cZOL\n\u000e\nV\u000eM\u001bB\u0016\u000eW\u000e\rW\u001bK\u001c"));
            }

            byte[] var10001 = new byte[8];
            boolean var10003 = true;
            this.spr_u2023_ = var10001;
            System.arraycopy(arg0, 0, this.spr_u2023_, 0, arg0.length);
            int[] var7 = this.spr_u2022_;
            var7[4] ^= sprpxe.spr_u2503__u201D_(arg0, 0);
            int[] var10000 = this.spr_u2022_;
            var10000[5] ^= sprpxe.spr_u2503__u201D_(arg0, 4);
         }

         this.spr_u2022_[6] = spr_u201C_[6];
         this.spr_u2022_[7] = spr_u201C_[7];
         if (arg1 != null) {
            if (arg1.length != 8) {
               throw new IllegalArgumentException(sprrkaa.spr_u2156__u201C_("hNJXWEYGQQY_QDV\u000bTNVLLC\u0018FMXL\u000bZN\u0018N@J[_TR\u0018\u0013\u0018IA_]X"));
            }

            byte[] var8 = new byte[8];
            boolean var10 = true;
            this.spr_u2026_ = var8;
            System.arraycopy(arg1, 0, this.spr_u2026_, 0, arg1.length);
            int[] var9 = this.spr_u2022_;
            var9[6] ^= sprpxe.spr_u2503__u201D_(arg1, 0);
            int[] var6 = this.spr_u2022_;
            var6[7] ^= sprpxe.spr_u2503__u201D_(arg1, 4);
         }
      }

   }

   private void spr_u257F__u244A_(byte[] arg0, int arg1) {
      this.spr_u257C__u246B_();
      int[] var10000 = new int[16];
      int var10002 = 1;
      int[] var3 = var10000;
      int var6 = 0;
      sprpxe.spr_uFE34__u2021_(arg0, arg1, var3);

      for(int var4 = 0; var6 < 10; var6 = var4) {
         this.spr_u258A__u246B_(var3[spr_u00AC_[var4][0]], var3[spr_u00AC_[var4][1]], 0, 4, 8, 12);
         this.spr_u258A__u246B_(var3[spr_u00AC_[var4][2]], var3[spr_u00AC_[var4][3]], 1, 5, 9, 13);
         this.spr_u258A__u246B_(var3[spr_u00AC_[var4][4]], var3[spr_u00AC_[var4][5]], 2, 6, 10, 14);
         this.spr_u258A__u246B_(var3[spr_u00AC_[var4][6]], var3[spr_u00AC_[var4][7]], 3, 7, 11, 15);
         this.spr_u258A__u246B_(var3[spr_u00AC_[var4][8]], var3[spr_u00AC_[var4][9]], 0, 5, 10, 15);
         this.spr_u258A__u246B_(var3[spr_u00AC_[var4][10]], var3[spr_u00AC_[var4][11]], 1, 6, 11, 12);
         this.spr_u258A__u246B_(var3[spr_u00AC_[var4][12]], var3[spr_u00AC_[var4][13]], 2, 7, 8, 13);
         int var10001 = var3[spr_u00AC_[var4][14]];
         var10002 = var3[spr_u00AC_[var4][15]];
         ++var4;
         this.spr_u258A__u246B_(var10001, var10002, 3, 4, 9, 14);
      }

      int var5;
      for(int var7 = var5 = 0; var7 < this.spr_u2022_.length; var7 = var5) {
         var10002 = this.spr_u2022_[var5];
         int var8 = var5;
         var10002 = var10002 ^ this.spr_u2020_[var5] ^ this.spr_u2020_[var5 + 8];
         ++var5;
         this.spr_u2022_[var8] = var10002;
      }

   }

   private void spr_u258A__u246B_(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
      this.spr_u2020_[arg2] = this.spr_u2020_[arg2] + this.spr_u2020_[arg3] + arg0;
      this.spr_u2020_[arg5] = spruaf.spr_u2550__u201D_(this.spr_u2020_[arg5] ^ this.spr_u2020_[arg2], 16);
      this.spr_u2020_[arg4] += this.spr_u2020_[arg5];
      this.spr_u2020_[arg3] = spruaf.spr_u2550__u201D_(this.spr_u2020_[arg3] ^ this.spr_u2020_[arg4], 12);
      this.spr_u2020_[arg2] = this.spr_u2020_[arg2] + this.spr_u2020_[arg3] + arg1;
      this.spr_u2020_[arg5] = spruaf.spr_u2550__u201D_(this.spr_u2020_[arg5] ^ this.spr_u2020_[arg2], 8);
      this.spr_u2020_[arg4] += this.spr_u2020_[arg5];
      this.spr_u2020_[arg3] = spruaf.spr_u2550__u201D_(this.spr_u2020_[arg3] ^ this.spr_u2020_[arg4], 7);
   }

   private void spr_u257C__u246B_() {
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprtil)(this)).spr_u2022_;
      int[] recoveredValue1 = ((com.spire.presentation.packages.sprtil)(this)).spr_u2020_;
      int[] recoveredValue2 = ((com.spire.presentation.packages.sprtil)(this)).spr_u2022_;
      int recoveredValue3 = recoveredValue2.length;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue0), (int)(0), (java.lang.Object)(recoveredValue1), (int)(0), (int)(recoveredValue3));
      int[] recoveredValue4 = com.spire.presentation.packages.sprtil.spr_u201C_;
      int[] recoveredValue5 = ((com.spire.presentation.packages.sprtil)(this)).spr_u2020_;
      int[] recoveredValue6 = ((com.spire.presentation.packages.sprtil)(this)).spr_u2022_;
      int recoveredValue7 = recoveredValue6.length;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue4), (int)(0), (java.lang.Object)(recoveredValue5), (int)(recoveredValue7), (int)(4));
      int[] recoveredValue8 = ((com.spire.presentation.packages.sprtil)(this)).spr_u2020_;
      int recoveredValue9 = ((com.spire.presentation.packages.sprtil)(this)).spr_u2013_;
      int[] recoveredValue10 = com.spire.presentation.packages.sprtil.spr_u201C_;
      int recoveredValue11 = recoveredValue10[4];
      int recoveredValue12 = (recoveredValue9 ^ recoveredValue11);
      recoveredValue8[12] = recoveredValue12;
      int[] recoveredValue13 = ((com.spire.presentation.packages.sprtil)(this)).spr_u2020_;
      int recoveredValue14 = ((com.spire.presentation.packages.sprtil)(this)).spr_u00A9_;
      int[] recoveredValue15 = com.spire.presentation.packages.sprtil.spr_u201C_;
      int recoveredValue16 = recoveredValue15[5];
      int recoveredValue17 = (recoveredValue14 ^ recoveredValue16);
      recoveredValue13[13] = recoveredValue17;
      int[] recoveredValue18 = ((com.spire.presentation.packages.sprtil)(this)).spr_u2020_;
      int recoveredValue19 = ((com.spire.presentation.packages.sprtil)(this)).spr_u2042_;
      int[] recoveredValue20 = com.spire.presentation.packages.sprtil.spr_u201C_;
      int recoveredValue21 = recoveredValue20[6];
      int recoveredValue22 = (recoveredValue19 ^ recoveredValue21);
      recoveredValue18[14] = recoveredValue22;
      int[] recoveredValue23 = ((com.spire.presentation.packages.sprtil)(this)).spr_u2020_;
      int recoveredValue24 = ((com.spire.presentation.packages.sprtil)(this)).spr_u203B_;
      int[] recoveredValue25 = com.spire.presentation.packages.sprtil.spr_u201C_;
      int recoveredValue26 = recoveredValue25[7];
      int recoveredValue27 = (recoveredValue24 ^ recoveredValue26);
      recoveredValue23[15] = recoveredValue27;
      return;
   }
}
