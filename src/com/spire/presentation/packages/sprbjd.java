package com.spire.presentation.packages;


import com.spire.presentation.packages.sprazo;
import com.spire.presentation.packages.sprff;
import com.spire.presentation.packages.sprjkd;
import com.spire.presentation.packages.sprnjd;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.sprtsa;
import com.spire.presentation.packages.spruc;
import com.spire.presentation.packages.sprvld;
import com.spire.presentation.packages.sprzkaa;
public class sprbjd implements spruc {
   private int spr_uFE3C_;
   private int spr_u2023_;
   private int spr_u2013_;
   private int spr_uFEFF__u2014_;
   private int spr_u00AC_;
   private int spr_uFE3B_;
   private int spr_u203B_;
   private int spr_u00A7_;
   private static final int spr_u2046_ = 16;
   private int spr_u2122_;
   private final sprff spr_u2021_;
   private int spr_u2022_;
   private final byte[] spr_u00AE_;
   private int spr_u00A9_;
   private int spr_u2019_;
   private int spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2018_;
   private final byte[] spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u2021_ == null
         ? sprazo.spr_u2156__u201C_/* $VF was: spr⅖“ */("DOxY%\u0013$\u0015")
         : new StringBuilder().insert(0, sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010g,qq;p=m")).append(this.spr_u2021_.spr_u2589_/* $VF was: spr▉ */()).toString();
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return 16;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2122_ = 0;
      this.spr_u203B_ = this.spr_u2022_ = this.spr_uFEFF__u2014_ = this.spr_u00A9_ = this.spr_uFE3C_ = 0;
   }

   @Override
   public void spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt sprt) throws IllegalArgumentException {
      byte[] abyte = null;
      if (this.spr_u2021_ != null) {
         if (!(sprt instanceof sprnjd)) {
            throw new IllegalArgumentException(sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("X/d99s8u(2m1})z%{`i.(\t^`\u007f(m.(5{%l`\u007f)|((!(\"d/k+(#a0`%zn"));
         }

         sprnjd sprnjdx;
         sprnjd sprnjdx__local55_17 = sprnjdx = (sprnjd)sprt;
         abyte = sprnjdx__local55_17.spr_u252A_/* $VF was: spr┪ */();
         sprt = sprnjdx__local55_17.spr_u25D1_/* $VF was: spr◑ */();
      }

      if (!(sprt instanceof sprnld)) {
         throw new IllegalArgumentException(sprazo.spr_u2156__u201C_/* $VF was: spr⅖“ */("DOxY%\u0013$\u00154RqQaIfEg\u0000u\u0000\u007fEm\u000e"));
      }

      sprnld sprnld = (sprnld)sprt;
      this.spr_u06E9__uFE3C_/* $VF was: spr۩︼ */(sprnld.spr_u2447_/* $VF was: spr⑇ */(), abyte);
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   public sprbjd() {
      byte[] abyte1 = new byte[1];
      boolean flag1 = true;
      this.spr_u00AE_ = abyte1;
      byte[] abyte = new byte[16];
      boolean flag = true;
      this.spr_u2020_ = abyte;
      this.spr_u2122_ = 0;
      this.spr_u2021_ = null;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprjkd, IllegalStateException {
      if (i + 16 > abyte.length) {
         throw new sprjkd(sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f}4x5|`j5n&m2(){`|/g`{(g2|n"));
      }

      if (this.spr_u2122_ > 0) {
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }

      int j1 = this.spr_u203B_ >>> 26;
      this.spr_u203B_ &= 67108863;
      this.spr_u2022_ += j1;
      j1 = this.spr_u2022_ >>> 26;
      this.spr_u2022_ &= 67108863;
      this.spr_uFEFF__u2014_ += j1;
      j1 = this.spr_uFEFF__u2014_ >>> 26;
      this.spr_uFEFF__u2014_ &= 67108863;
      this.spr_u00A9_ += j1;
      j1 = this.spr_u00A9_ >>> 26;
      this.spr_u00A9_ &= 67108863;
      this.spr_uFE3C_ += j1;
      j1 = this.spr_uFE3C_ >>> 26;
      this.spr_uFE3C_ &= 67108863;
      this.spr_u203B_ += j1 * 5;
      int k1;
      j1 = (k1 = this.spr_u203B_ + 5) >>> 26;
      k1 &= 67108863;
      int l1;
      j1 = (l1 = this.spr_u2022_ + j1) >>> 26;
      l1 &= 67108863;
      int i2;
      j1 = (i2 = this.spr_uFEFF__u2014_ + j1) >>> 26;
      i2 &= 67108863;
      int j2;
      j1 = (j2 = this.spr_u00A9_ + j1) >>> 26;
      j2 &= 67108863;
      int k2;
      int l3;
      int l2 = ~(l3 = ((k2 = this.spr_uFE3C_ + j1 - 67108864) >>> 31) - 1);
      this.spr_u203B_ = this.spr_u203B_ & l2 | k1 & l3;
      this.spr_u2022_ = this.spr_u2022_ & l2 | l1 & l3;
      this.spr_uFEFF__u2014_ = this.spr_uFEFF__u2014_ & l2 | i2 & l3;
      this.spr_u00A9_ = this.spr_u00A9_ & l2 | j2 & l3;
      this.spr_uFE3C_ = this.spr_uFE3C_ & l2 | k2 & l3;
      long j = ((this.spr_u203B_ | this.spr_u2022_ << 26) & 4294967295L) + (4294967295L & this.spr_u00AC_);
      long k = ((this.spr_u2022_ >>> 6 | this.spr_uFEFF__u2014_ << 20) & 4294967295L) + (4294967295L & this.spr_u2023_);
      long l = ((this.spr_uFEFF__u2014_ >>> 12 | this.spr_u00A9_ << 14) & 4294967295L) + (4294967295L & this.spr_u201C_);
      long i1 = ((this.spr_u00A9_ >>> 18 | this.spr_uFE3C_ << 8) & 4294967295L) + (4294967295L & this.spr_u2018_);
      sprtsa.spr_u2581__u201D_/* $VF was: spr▁” */((int)j, abyte, i);
      long i3;
      sprtsa.spr_u2581__u201D_/* $VF was: spr▁” */((int)(i3 = k + (j >>> 32)), abyte, i + 4);
      long j3;
      sprtsa.spr_u2581__u201D_/* $VF was: spr▁” */((int)(j3 = l + (i3 >>> 32)), abyte, i + 8);
      long k3;
      sprtsa.spr_u2581__u201D_/* $VF was: spr▁” */((int)(k3 = i1 + (j3 >>> 32)), abyte, i + 12);
      this.spr_u2504_/* $VF was: spr┄ */();
      return 16;
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) throws sprjkd, IllegalStateException {
      int k = 0;

      for (int i1 = j; i1 > k; i1 = j) {
         if (this.spr_u2122_ == 16) {
            this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
            this.spr_u2122_ = 0;
         }

         int l = Math.min(j - k, 16 - this.spr_u2122_);
         System.arraycopy(abyte, k + i, this.spr_u2020_, this.spr_u2122_, l);
         k += l;
         this.spr_u2122_ += l;
      }
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) throws IllegalStateException {
      this.spr_u00AE_[0] = (byte)i;
      this.spr_u2449_/* $VF was: spr⑉ */(this.spr_u00AE_, 0, 1);
   }

   public sprbjd(sprff sprff) {
      byte[] abyte1 = new byte[1];
      boolean flag1 = true;
      this.spr_u00AE_ = abyte1;
      byte[] abyte = new byte[16];
      boolean flag = true;
      this.spr_u2020_ = abyte;
      this.spr_u2122_ = 0;
      if (sprff.spr_u257C_/* $VF was: spr╼ */() != 16) {
         throw new IllegalArgumentException(sprazo.spr_u2156__u201C_/* $VF was: spr⅖“ */("p{Lm\u0011'\u0010!\u0000fEeU}RqS4A4\u0011&\u00184B}T4BxOwK4C}P|Ef\u000e"));
      }

      this.spr_u2021_ = sprff;
   }

   private /* synthetic */ void spr_u2588__uFE3C_() {
        if (this.spr_u2122_ < 16) {
            int n;
            sprbjd sprbjd2 = this;
            this.spr_u2020_[sprbjd2.spr_u2122_] = 1;
            int n2 = n = sprbjd2.spr_u2122_ + 1;
            while (n2 < 16) {
                this.spr_u2020_[n++] = 0;
                n2 = n;
            }
        }
        long l = 0xFFFFFFFFL & (long)sprtsa.spr_u2503__u201D_((byte[])this.spr_u2020_, (int)0);
        long l2 = 0xFFFFFFFFL & (long)sprtsa.spr_u2503__u201D_((byte[])this.spr_u2020_, (int)4);
        long l3 = 0xFFFFFFFFL & (long)sprtsa.spr_u2503__u201D_((byte[])this.spr_u2020_, (int)8);
        long l4 = 0xFFFFFFFFL & (long)sprtsa.spr_u2503__u201D_((byte[])this.spr_u2020_, (int)12);
        sprbjd sprbjd3 = this;
        sprbjd3.spr_u203B_ = (int)((long)sprbjd3.spr_u203B_ + (l & 0x3FFFFFFL));
        sprbjd3.spr_u2022_ = (int)((long)sprbjd3.spr_u2022_ + ((l2 << 32 | l) >>> 26 & 0x3FFFFFFL));
        sprbjd3.spr_uFEFF__u2014_ = (int)((long)sprbjd3.spr_uFEFF__u2014_ + ((l3 << 32 | l2) >>> 20 & 0x3FFFFFFL));
        sprbjd3.spr_u00A9_ = (int)((long)sprbjd3.spr_u00A9_ + ((l4 << 32 | l3) >>> 14 & 0x3FFFFFFL));
        sprbjd3.spr_uFE3C_ = (int)((long)sprbjd3.spr_uFE3C_ + (l4 >>> 8));
        if (sprbjd3.spr_u2122_ == 16) {
            this.spr_uFE3C_ += 0x1000000;
        }
        sprbjd sprbjd4 = this;
        sprbjd sprbjd5 = this;
        sprbjd sprbjd6 = this;
        sprbjd sprbjd7 = this;
        sprbjd sprbjd8 = this;
        sprbjd sprbjd9 = this;
        long l5 = sprbjd.spr_u2530__uFE3C_(sprbjd4.spr_u203B_, sprbjd5.spr_u2019_) + sprbjd.spr_u2530__uFE3C_(sprbjd6.spr_u2022_, sprbjd6.spr_u2013_) + sprbjd.spr_u2530__uFE3C_(sprbjd7.spr_uFEFF__u2014_, sprbjd7.spr_u201D_) + sprbjd.spr_u2530__uFE3C_(sprbjd8.spr_u00A9_, sprbjd8.spr_u00A7_) + sprbjd.spr_u2530__uFE3C_(sprbjd9.spr_uFE3C_, sprbjd9.spr_u2031_);
        sprbjd sprbjd10 = this;
        sprbjd sprbjd11 = this;
        sprbjd sprbjd12 = this;
        sprbjd sprbjd13 = this;
        long l6 = sprbjd.spr_u2530__uFE3C_(sprbjd4.spr_u203B_, this.spr_u203C_) + sprbjd.spr_u2530__uFE3C_(sprbjd10.spr_u2022_, sprbjd10.spr_u2019_) + sprbjd.spr_u2530__uFE3C_(sprbjd11.spr_uFEFF__u2014_, sprbjd11.spr_u2013_) + sprbjd.spr_u2530__uFE3C_(sprbjd12.spr_u00A9_, sprbjd12.spr_u201D_) + sprbjd.spr_u2530__uFE3C_(sprbjd13.spr_uFE3C_, sprbjd13.spr_u00A7_);
        sprbjd sprbjd14 = this;
        sprbjd sprbjd15 = this;
        sprbjd sprbjd16 = this;
        sprbjd sprbjd17 = this;
        long l7 = sprbjd.spr_u2530__uFE3C_(sprbjd5.spr_u203B_, this.spr_u00B6_) + sprbjd.spr_u2530__uFE3C_(sprbjd14.spr_u2022_, sprbjd14.spr_u203C_) + sprbjd.spr_u2530__uFE3C_(sprbjd15.spr_uFEFF__u2014_, sprbjd15.spr_u2019_) + sprbjd.spr_u2530__uFE3C_(sprbjd16.spr_u00A9_, sprbjd16.spr_u2013_) + sprbjd.spr_u2530__uFE3C_(sprbjd17.spr_uFE3C_, sprbjd17.spr_u201D_);
        sprbjd sprbjd18 = this;
        sprbjd sprbjd19 = this;
        sprbjd sprbjd20 = this;
        sprbjd sprbjd21 = this;
        long l8 = sprbjd.spr_u2530__uFE3C_(sprbjd4.spr_u203B_, this.spr_u2026_) + sprbjd.spr_u2530__uFE3C_(sprbjd18.spr_u2022_, sprbjd18.spr_u00B6_) + sprbjd.spr_u2530__uFE3C_(sprbjd19.spr_uFEFF__u2014_, sprbjd19.spr_u203C_) + sprbjd.spr_u2530__uFE3C_(sprbjd20.spr_u00A9_, sprbjd20.spr_u2019_) + sprbjd.spr_u2530__uFE3C_(sprbjd21.spr_uFE3C_, sprbjd21.spr_u2013_);
        sprbjd sprbjd22 = this;
        sprbjd sprbjd23 = this;
        sprbjd sprbjd24 = this;
        sprbjd sprbjd25 = this;
        long l9 = sprbjd.spr_u2530__uFE3C_(sprbjd4.spr_u203B_, this.spr_uFE3B_) + sprbjd.spr_u2530__uFE3C_(sprbjd22.spr_u2022_, sprbjd22.spr_u2026_) + sprbjd.spr_u2530__uFE3C_(sprbjd23.spr_uFEFF__u2014_, sprbjd23.spr_u00B6_) + sprbjd.spr_u2530__uFE3C_(sprbjd24.spr_u00A9_, sprbjd24.spr_u203C_) + sprbjd.spr_u2530__uFE3C_(sprbjd25.spr_uFE3C_, sprbjd25.spr_u2019_);
        sprbjd4.spr_u203B_ = (int)l5 & 0x3FFFFFF;
        long l10 = l5 >>> 26;
        sprbjd4.spr_u2022_ = (int)(l6 += l10) & 0x3FFFFFF;
        l10 = l6 >>> 26 & 0xFFFFFFFFFFFFFFFFL;
        sprbjd4.spr_uFEFF__u2014_ = (int)(l7 += l10) & 0x3FFFFFF;
        l10 = l7 >>> 26 & 0xFFFFFFFFFFFFFFFFL;
        sprbjd4.spr_u00A9_ = (int)(l8 += l10) & 0x3FFFFFF;
        l10 = l8 >>> 26;
        sprbjd4.spr_uFE3C_ = (int)(l9 += l10) & 0x3FFFFFF;
        l10 = l9 >>> 26;
        sprbjd4.spr_u203B_ = (int)((long)sprbjd4.spr_u203B_ + l10 * 5L);
    }

   private static final /* synthetic */ long spr_u2530__uFE3C_(int arg0, int arg1) {
        return (long)arg0 * (long)arg1;
    }

   private void spr_u06E9__uFE3C_(byte[] arg0, byte[] arg1) {
      com.spire.presentation.packages.sprff recoveredValue0 = ((com.spire.presentation.packages.sprbjd)(this)).spr_u2021_;
      if (recoveredValue0 == null) {
         com.spire.presentation.packages.sprvld.spr_u2521__uFE3C_((byte[])(arg0));
         int recoveredValue1 = com.spire.presentation.packages.sprtsa.spr_u2503__u201D_((byte[])(arg0), (int)(16));
         int recoveredValue2 = recoveredValue1;
         int recoveredValue3 = com.spire.presentation.packages.sprtsa.spr_u2503__u201D_((byte[])(arg0), (int)(20));
         int recoveredValue4 = recoveredValue3;
         int recoveredValue5 = com.spire.presentation.packages.sprtsa.spr_u2503__u201D_((byte[])(arg0), (int)(24));
         int recoveredValue6 = recoveredValue5;
         int recoveredValue7 = com.spire.presentation.packages.sprtsa.spr_u2503__u201D_((byte[])(arg0), (int)(28));
         int recoveredValue8 = recoveredValue7;
         int recoveredValue9 = (recoveredValue2 & 67108863);
         ((com.spire.presentation.packages.sprbjd)(this)).spr_u2019_ = recoveredValue9;
         int recoveredValue10 = (recoveredValue2 >>> 26);
         int recoveredValue11 = recoveredValue10;
         int recoveredValue12 = (recoveredValue4 << 6);
         int recoveredValue13 = (recoveredValue10 | recoveredValue12);
         int recoveredValue14 = recoveredValue13;
         int recoveredValue15 = (recoveredValue13 & 67108611);
         ((com.spire.presentation.packages.sprbjd)(this)).spr_u203C_ = recoveredValue15;
         int recoveredValue16 = (recoveredValue4 >>> 20);
         int recoveredValue17 = recoveredValue16;
         int recoveredValue18 = (recoveredValue6 << 12);
         int recoveredValue19 = (recoveredValue16 | recoveredValue18);
         int recoveredValue20 = recoveredValue19;
         int recoveredValue21 = (recoveredValue19 & 67092735);
         ((com.spire.presentation.packages.sprbjd)(this)).spr_u00B6_ = recoveredValue21;
         int recoveredValue22 = (recoveredValue6 >>> 14);
         int recoveredValue23 = recoveredValue22;
         int recoveredValue24 = (recoveredValue8 << 18);
         int recoveredValue25 = (recoveredValue22 | recoveredValue24);
         int recoveredValue26 = recoveredValue25;
         int recoveredValue27 = (recoveredValue25 & 66076671);
         ((com.spire.presentation.packages.sprbjd)(this)).spr_u2026_ = recoveredValue27;
         int recoveredValue28 = (recoveredValue8 >>> 8);
         int recoveredValue29 = recoveredValue28;
         int recoveredValue30 = (recoveredValue28 & 1048575);
         ((com.spire.presentation.packages.sprbjd)(this)).spr_uFE3B_ = recoveredValue30;
         int recoveredValue31 = ((com.spire.presentation.packages.sprbjd)(this)).spr_u203C_;
         int recoveredValue32 = (recoveredValue31 * 5);
         ((com.spire.presentation.packages.sprbjd)(this)).spr_u2031_ = recoveredValue32;
         int recoveredValue33 = ((com.spire.presentation.packages.sprbjd)(this)).spr_u00B6_;
         int recoveredValue34 = (recoveredValue33 * 5);
         ((com.spire.presentation.packages.sprbjd)(this)).spr_u00A7_ = recoveredValue34;
         int recoveredValue35 = ((com.spire.presentation.packages.sprbjd)(this)).spr_u2026_;
         int recoveredValue36 = (recoveredValue35 * 5);
         ((com.spire.presentation.packages.sprbjd)(this)).spr_u201D_ = recoveredValue36;
         int recoveredValue37 = ((com.spire.presentation.packages.sprbjd)(this)).spr_uFE3B_;
         int recoveredValue38 = (recoveredValue37 * 5);
         ((com.spire.presentation.packages.sprbjd)(this)).spr_u2013_ = recoveredValue38;
         com.spire.presentation.packages.sprff recoveredValue39 = ((com.spire.presentation.packages.sprbjd)(this)).spr_u2021_;
         if (recoveredValue39 != null) {
            byte[] recoveredValue40 = new byte[16];
            byte[] recoveredValue41 = recoveredValue40;
            com.spire.presentation.packages.sprff recoveredValue42 = ((com.spire.presentation.packages.sprbjd)(this)).spr_u2021_;
            com.spire.presentation.packages.sprnld recoveredValue44 = new com.spire.presentation.packages.sprnld((byte[])(arg0), (int)(0), (int)(16));
            ((com.spire.presentation.packages.sprff)(recoveredValue42)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue44));
            com.spire.presentation.packages.sprff recoveredValue45 = ((com.spire.presentation.packages.sprbjd)(this)).spr_u2021_;
            int recoveredValue46 = ((com.spire.presentation.packages.sprff)(recoveredValue45)).spr_u2543_((byte[])(arg1), (int)(0), (byte[])(recoveredValue41), (int)(0));
            int recoveredValue47 = com.spire.presentation.packages.sprtsa.spr_u2503__u201D_((byte[])(recoveredValue41), (int)(0));
            ((com.spire.presentation.packages.sprbjd)(this)).spr_u00AC_ = recoveredValue47;
            int recoveredValue48 = com.spire.presentation.packages.sprtsa.spr_u2503__u201D_((byte[])(recoveredValue41), (int)(4));
            ((com.spire.presentation.packages.sprbjd)(this)).spr_u2023_ = recoveredValue48;
            int recoveredValue49 = com.spire.presentation.packages.sprtsa.spr_u2503__u201D_((byte[])(recoveredValue41), (int)(8));
            ((com.spire.presentation.packages.sprbjd)(this)).spr_u201C_ = recoveredValue49;
            int recoveredValue50 = com.spire.presentation.packages.sprtsa.spr_u2503__u201D_((byte[])(recoveredValue41), (int)(12));
            ((com.spire.presentation.packages.sprbjd)(this)).spr_u2018_ = recoveredValue50;
            return;
         } else {
            byte[] recoveredValue51 = arg0;
            int recoveredValue52 = com.spire.presentation.packages.sprtsa.spr_u2503__u201D_((byte[])(recoveredValue51), (int)(0));
            ((com.spire.presentation.packages.sprbjd)(this)).spr_u00AC_ = recoveredValue52;
            int recoveredValue53 = com.spire.presentation.packages.sprtsa.spr_u2503__u201D_((byte[])(recoveredValue51), (int)(4));
            ((com.spire.presentation.packages.sprbjd)(this)).spr_u2023_ = recoveredValue53;
            int recoveredValue54 = com.spire.presentation.packages.sprtsa.spr_u2503__u201D_((byte[])(recoveredValue51), (int)(8));
            ((com.spire.presentation.packages.sprbjd)(this)).spr_u201C_ = recoveredValue54;
            int recoveredValue55 = com.spire.presentation.packages.sprtsa.spr_u2503__u201D_((byte[])(recoveredValue51), (int)(12));
            ((com.spire.presentation.packages.sprbjd)(this)).spr_u2018_ = recoveredValue55;
            return;
         }
      } else {
         if (arg1 == null) {
            java.lang.IllegalArgumentException recoveredValue59 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprazo.spr_u2156__u201C_((java.lang.String)(("p{Lm\u0011'\u0010!\u0000fEeU}RqS4A4\u0011&\u00184B}T4iB\u000e"))))));
            throw recoveredValue59;
         } else {
            int recoveredValue60 = arg1.length;
            if (!(recoveredValue60 == 16)) {
               java.lang.IllegalArgumentException recoveredValue64 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprazo.spr_u2156__u201C_((java.lang.String)(("p{Lm\u0011'\u0010!\u0000fEeU}RqS4A4\u0011&\u00184B}T4iB\u000e"))))));
               throw recoveredValue64;
            }
            com.spire.presentation.packages.sprvld.spr_u2521__uFE3C_((byte[])(arg0));
            int recoveredValue65 = com.spire.presentation.packages.sprtsa.spr_u2503__u201D_((byte[])(arg0), (int)(16));
            int recoveredValue66 = recoveredValue65;
            int recoveredValue67 = com.spire.presentation.packages.sprtsa.spr_u2503__u201D_((byte[])(arg0), (int)(20));
            int recoveredValue68 = recoveredValue67;
            int recoveredValue69 = com.spire.presentation.packages.sprtsa.spr_u2503__u201D_((byte[])(arg0), (int)(24));
            int recoveredValue70 = recoveredValue69;
            int recoveredValue71 = com.spire.presentation.packages.sprtsa.spr_u2503__u201D_((byte[])(arg0), (int)(28));
            int recoveredValue72 = recoveredValue71;
            int recoveredValue73 = (recoveredValue66 & 67108863);
            ((com.spire.presentation.packages.sprbjd)(this)).spr_u2019_ = recoveredValue73;
            int recoveredValue74 = (recoveredValue66 >>> 26);
            int recoveredValue75 = recoveredValue74;
            int recoveredValue76 = (recoveredValue68 << 6);
            int recoveredValue77 = (recoveredValue74 | recoveredValue76);
            int recoveredValue78 = recoveredValue77;
            int recoveredValue79 = (recoveredValue77 & 67108611);
            ((com.spire.presentation.packages.sprbjd)(this)).spr_u203C_ = recoveredValue79;
            int recoveredValue80 = (recoveredValue68 >>> 20);
            int recoveredValue81 = recoveredValue80;
            int recoveredValue82 = (recoveredValue70 << 12);
            int recoveredValue83 = (recoveredValue80 | recoveredValue82);
            int recoveredValue84 = recoveredValue83;
            int recoveredValue85 = (recoveredValue83 & 67092735);
            ((com.spire.presentation.packages.sprbjd)(this)).spr_u00B6_ = recoveredValue85;
            int recoveredValue86 = (recoveredValue70 >>> 14);
            int recoveredValue87 = recoveredValue86;
            int recoveredValue88 = (recoveredValue72 << 18);
            int recoveredValue89 = (recoveredValue86 | recoveredValue88);
            int recoveredValue90 = recoveredValue89;
            int recoveredValue91 = (recoveredValue89 & 66076671);
            ((com.spire.presentation.packages.sprbjd)(this)).spr_u2026_ = recoveredValue91;
            int recoveredValue92 = (recoveredValue72 >>> 8);
            int recoveredValue93 = recoveredValue92;
            int recoveredValue94 = (recoveredValue92 & 1048575);
            ((com.spire.presentation.packages.sprbjd)(this)).spr_uFE3B_ = recoveredValue94;
            int recoveredValue95 = ((com.spire.presentation.packages.sprbjd)(this)).spr_u203C_;
            int recoveredValue96 = (recoveredValue95 * 5);
            ((com.spire.presentation.packages.sprbjd)(this)).spr_u2031_ = recoveredValue96;
            int recoveredValue97 = ((com.spire.presentation.packages.sprbjd)(this)).spr_u00B6_;
            int recoveredValue98 = (recoveredValue97 * 5);
            ((com.spire.presentation.packages.sprbjd)(this)).spr_u00A7_ = recoveredValue98;
            int recoveredValue99 = ((com.spire.presentation.packages.sprbjd)(this)).spr_u2026_;
            int recoveredValue100 = (recoveredValue99 * 5);
            ((com.spire.presentation.packages.sprbjd)(this)).spr_u201D_ = recoveredValue100;
            int recoveredValue101 = ((com.spire.presentation.packages.sprbjd)(this)).spr_uFE3B_;
            int recoveredValue102 = (recoveredValue101 * 5);
            ((com.spire.presentation.packages.sprbjd)(this)).spr_u2013_ = recoveredValue102;
            com.spire.presentation.packages.sprff recoveredValue103 = ((com.spire.presentation.packages.sprbjd)(this)).spr_u2021_;
            if (recoveredValue103 != null) {
               byte[] recoveredValue104 = new byte[16];
               byte[] recoveredValue105 = recoveredValue104;
               com.spire.presentation.packages.sprff recoveredValue106 = ((com.spire.presentation.packages.sprbjd)(this)).spr_u2021_;
               com.spire.presentation.packages.sprnld recoveredValue108 = new com.spire.presentation.packages.sprnld((byte[])(arg0), (int)(0), (int)(16));
               ((com.spire.presentation.packages.sprff)(recoveredValue106)).spr_u2510_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprt)(recoveredValue108));
               com.spire.presentation.packages.sprff recoveredValue109 = ((com.spire.presentation.packages.sprbjd)(this)).spr_u2021_;
               int recoveredValue110 = ((com.spire.presentation.packages.sprff)(recoveredValue109)).spr_u2543_((byte[])(arg1), (int)(0), (byte[])(recoveredValue105), (int)(0));
               int recoveredValue111 = com.spire.presentation.packages.sprtsa.spr_u2503__u201D_((byte[])(recoveredValue105), (int)(0));
               ((com.spire.presentation.packages.sprbjd)(this)).spr_u00AC_ = recoveredValue111;
               int recoveredValue112 = com.spire.presentation.packages.sprtsa.spr_u2503__u201D_((byte[])(recoveredValue105), (int)(4));
               ((com.spire.presentation.packages.sprbjd)(this)).spr_u2023_ = recoveredValue112;
               int recoveredValue113 = com.spire.presentation.packages.sprtsa.spr_u2503__u201D_((byte[])(recoveredValue105), (int)(8));
               ((com.spire.presentation.packages.sprbjd)(this)).spr_u201C_ = recoveredValue113;
               int recoveredValue114 = com.spire.presentation.packages.sprtsa.spr_u2503__u201D_((byte[])(recoveredValue105), (int)(12));
               ((com.spire.presentation.packages.sprbjd)(this)).spr_u2018_ = recoveredValue114;
               return;
            } else {
               byte[] recoveredValue115 = arg0;
               int recoveredValue116 = com.spire.presentation.packages.sprtsa.spr_u2503__u201D_((byte[])(recoveredValue115), (int)(0));
               ((com.spire.presentation.packages.sprbjd)(this)).spr_u00AC_ = recoveredValue116;
               int recoveredValue117 = com.spire.presentation.packages.sprtsa.spr_u2503__u201D_((byte[])(recoveredValue115), (int)(4));
               ((com.spire.presentation.packages.sprbjd)(this)).spr_u2023_ = recoveredValue117;
               int recoveredValue118 = com.spire.presentation.packages.sprtsa.spr_u2503__u201D_((byte[])(recoveredValue115), (int)(8));
               ((com.spire.presentation.packages.sprbjd)(this)).spr_u201C_ = recoveredValue118;
               int recoveredValue119 = com.spire.presentation.packages.sprtsa.spr_u2503__u201D_((byte[])(recoveredValue115), (int)(12));
               ((com.spire.presentation.packages.sprbjd)(this)).spr_u2018_ = recoveredValue119;
               return;
            }
         }
      }
   }
}
