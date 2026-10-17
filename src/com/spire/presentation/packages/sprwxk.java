package com.spire.presentation.packages;


import com.spire.presentation.packages.spraq;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprquy;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprtza;
import com.spire.presentation.packages.sprwjl;
public class sprwxk implements spraq {
   private int spr_uFE3C_;
   private int spr_u2023_;
   private int spr_u2013_;
   private int spr_uFEFF__u2014_;
   private int spr_u00AC_;
   private int spr_uFE3B_;
   private int spr_u203B_;
   private int spr_u00A7_;
   private int spr_u2046_;
   private static final int spr_u2122_ = 16;
   private int spr_u2021_;
   private final byte[] spr_u2022_;
   private int spr_u00AE_;
   private final sprmr spr_u00A9_;
   private int spr_u2019_;
   private final byte[] spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u00A9_ == null
         ? sprquy.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u001aT\f\tF\b@")
         : new StringBuilder().insert(0, sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u007f:ig#f%{")).append(this.spr_u00A9_.spr_u2589_/* $VF was: spr▉ */()).toString();
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprddl, IllegalStateException {
      if (i + 16 > abyte.length) {
         throw new sprwjl(sprquy.spr_u2156__u201C_/* $VF was: spr⅖“ */(":M\u0001H\u0000LUZ\u0000^\u0013]\u0007\u0018\u001cKUL\u001aWUK\u001dW\u0007L["));
      }

      if (this.spr_u2020_ > 0) {
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }

      this.spr_u00A7_ = this.spr_u00A7_ + (this.spr_u2013_ >>> 26);
      this.spr_u2013_ &= 67108863;
      this.spr_u201D_ = this.spr_u201D_ + (this.spr_u00A7_ >>> 26);
      this.spr_u00A7_ &= 67108863;
      this.spr_u203B_ = this.spr_u203B_ + (this.spr_u201D_ >>> 26);
      this.spr_u201D_ &= 67108863;
      this.spr_u2019_ = this.spr_u2019_ + (this.spr_u203B_ >>> 26);
      this.spr_u203B_ &= 67108863;
      this.spr_u2013_ = this.spr_u2013_ + (this.spr_u2019_ >>> 26) * 5;
      this.spr_u2019_ &= 67108863;
      this.spr_u00A7_ = this.spr_u00A7_ + (this.spr_u2013_ >>> 26);
      this.spr_u2013_ &= 67108863;
      int j;
      int k1 = (j = this.spr_u2013_ + 5) >>> 26;
      j &= 67108863;
      int k;
      k1 = (k = this.spr_u00A7_ + k1) >>> 26;
      k &= 67108863;
      int l;
      k1 = (l = this.spr_u201D_ + k1) >>> 26;
      l &= 67108863;
      int i1;
      k1 = (i1 = this.spr_u203B_ + k1) >>> 26;
      i1 &= 67108863;
      int j1;
      int i3;
      int l1 = ~(i3 = ((j1 = this.spr_u2019_ + k1 - 67108864) >>> 31) - 1);
      this.spr_u2013_ = this.spr_u2013_ & l1 | j & i3;
      this.spr_u00A7_ = this.spr_u00A7_ & l1 | k & i3;
      this.spr_u201D_ = this.spr_u201D_ & l1 | l & i3;
      this.spr_u203B_ = this.spr_u203B_ & l1 | i1 & i3;
      this.spr_u2019_ = this.spr_u2019_ & l1 | j1 & i3;
      long i2 = ((this.spr_u2013_ | this.spr_u00A7_ << 26) & 4294967295L) + (4294967295L & this.spr_u2021_);
      long j2 = ((this.spr_u00A7_ >>> 6 | this.spr_u201D_ << 20) & 4294967295L) + (4294967295L & this.spr_u2031_);
      long k2 = ((this.spr_u201D_ >>> 12 | this.spr_u203B_ << 14) & 4294967295L) + (4294967295L & this.spr_uFEFF__u2014_);
      long l2 = ((this.spr_u203B_ >>> 18 | this.spr_u2019_ << 8) & 4294967295L) + (4294967295L & this.spr_u2046_);
      sprpxe.spr_u2581__u201D_/* $VF was: spr▁” */((int)i2, abyte, i);
      long j3;
      sprpxe.spr_u2581__u201D_/* $VF was: spr▁” */((int)(j3 = j2 + (i2 >>> 32)), abyte, i + 4);
      long k3;
      sprpxe.spr_u2581__u201D_/* $VF was: spr▁” */((int)(k3 = k2 + (j3 >>> 32)), abyte, i + 8);
      long l3;
      sprpxe.spr_u2581__u201D_/* $VF was: spr▁” */((int)(l3 = l2 + (k3 >>> 32)), abyte, i + 12);
      this.spr_u2504_/* $VF was: spr┄ */();
      return 16;
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return 16;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) throws IllegalStateException {
      this.spr_u00B6_[0] = (byte)i;
      this.spr_u2449_/* $VF was: spr⑉ */(this.spr_u00B6_, 0, 1);
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) throws sprddl, IllegalStateException {
      int k = 0;

      for (int i1 = j; i1 > k; i1 = j) {
         if (this.spr_u2020_ == 16) {
            this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
            this.spr_u2020_ = 0;
         }

         int l = Math.min(j - k, 16 - this.spr_u2020_);
         System.arraycopy(abyte, k + i, this.spr_u2022_, this.spr_u2020_, l);
         k += l;
         this.spr_u2020_ += l;
      }
   }

   public sprwxk(sprmr sprmr) {
      byte[] abyte1 = new byte[1];
      boolean flag1 = true;
      this.spr_u00B6_ = abyte1;
      byte[] abyte = new byte[16];
      boolean flag = true;
      this.spr_u2022_ = abyte;
      this.spr_u2020_ = 0;
      if (sprmr.spr_u257C_/* $VF was: spr╼ */() != 16) {
         throw new IllegalArgumentException(sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u007f:ig#f%vb3a#y$u%070g\"n04y\"04|9s=05y&x3bx"));
      }

      this.spr_u00A9_ = sprmr;
   }

   @Override
   public void spr_u2547__u2013_/* $VF was: spr╇– */(sprbj sprbj) throws IllegalArgumentException {
      byte[] abyte = null;
      if (this.spr_u00A9_ != null) {
         if (!(sprbj instanceof sprkpk)) {
            throw new IllegalArgumentException(
               sprquy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "h\u001aT\f\tF\b@\u0018\u0007]\u0004M\u001cJ\u0010KUY\u001b\u0018<nUO\u001d]\u001b\u0018\u0000K\u0010\\UO\u001cL\u001d\u0018\u0014\u0018\u0017T\u001a[\u001e\u0018\u0016Q\u0005P\u0010J["
               )
            );
         }

         sprkpk sprkpkx;
         sprkpk sprkpkx__local148_17 = sprkpkx = (sprkpk)sprbj;
         abyte = sprkpkx__local148_17.spr_u252A_/* $VF was: spr┪ */();
         sprbj = sprkpkx__local148_17.spr_u25D1_/* $VF was: spr◑ */();
      }

      if (!(sprbj instanceof sprtpk)) {
         throw new IllegalArgumentException(sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("@9|/!e c0$u'e?b3cvqv{3ix"));
      }

      sprtpk sprtpk = (sprtpk)sprbj;
      this.spr_u06E9__uFE3C_/* $VF was: spr۩︼ */(sprtpk.spr_u2447_/* $VF was: spr⑇ */(), abyte);
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2020_ = 0;
      this.spr_u2013_ = this.spr_u00A7_ = this.spr_u201D_ = this.spr_u203B_ = this.spr_u2019_ = 0;
   }

   public sprwxk() {
      byte[] abyte1 = new byte[1];
      boolean flag1 = true;
      this.spr_u00B6_ = abyte1;
      byte[] abyte = new byte[16];
      boolean flag = true;
      this.spr_u2022_ = abyte;
      this.spr_u2020_ = 0;
      this.spr_u00A9_ = null;
   }

   private /* synthetic */ void spr_u2588__uFE3C_() {
        if (this.spr_u2020_ < 16) {
            int n;
            sprwxk sprwxk2 = this;
            this.spr_u2022_[sprwxk2.spr_u2020_] = 1;
            int n2 = n = sprwxk2.spr_u2020_ + 1;
            while (n2 < 16) {
                this.spr_u2022_[n++] = 0;
                n2 = n;
            }
        }
        long l = 0xFFFFFFFFL & (long)sprpxe.spr_u2503__u201D_((byte[])this.spr_u2022_, (int)0);
        long l2 = 0xFFFFFFFFL & (long)sprpxe.spr_u2503__u201D_((byte[])this.spr_u2022_, (int)4);
        long l3 = 0xFFFFFFFFL & (long)sprpxe.spr_u2503__u201D_((byte[])this.spr_u2022_, (int)8);
        long l4 = 0xFFFFFFFFL & (long)sprpxe.spr_u2503__u201D_((byte[])this.spr_u2022_, (int)12);
        sprwxk sprwxk3 = this;
        sprwxk3.spr_u2013_ = (int)((long)sprwxk3.spr_u2013_ + (l & 0x3FFFFFFL));
        sprwxk3.spr_u00A7_ = (int)((long)sprwxk3.spr_u00A7_ + ((l2 << 32 | l) >>> 26 & 0x3FFFFFFL));
        sprwxk3.spr_u201D_ = (int)((long)sprwxk3.spr_u201D_ + ((l3 << 32 | l2) >>> 20 & 0x3FFFFFFL));
        sprwxk3.spr_u203B_ = (int)((long)sprwxk3.spr_u203B_ + ((l4 << 32 | l3) >>> 14 & 0x3FFFFFFL));
        sprwxk3.spr_u2019_ = (int)((long)sprwxk3.spr_u2019_ + (l4 >>> 8));
        if (sprwxk3.spr_u2020_ == 16) {
            this.spr_u2019_ += 0x1000000;
        }
        sprwxk sprwxk4 = this;
        sprwxk sprwxk5 = this;
        sprwxk sprwxk6 = this;
        sprwxk sprwxk7 = this;
        sprwxk sprwxk8 = this;
        sprwxk sprwxk9 = this;
        long l5 = sprwxk.spr_u2530__uFE3C_(sprwxk4.spr_u2013_, sprwxk5.spr_uFE3B_) + sprwxk.spr_u2530__uFE3C_(sprwxk6.spr_u00A7_, sprwxk6.spr_u2018_) + sprwxk.spr_u2530__uFE3C_(sprwxk7.spr_u201D_, sprwxk7.spr_u203C_) + sprwxk.spr_u2530__uFE3C_(sprwxk8.spr_u203B_, sprwxk8.spr_u201C_) + sprwxk.spr_u2530__uFE3C_(sprwxk9.spr_u2019_, sprwxk9.spr_u00AE_);
        sprwxk sprwxk10 = this;
        sprwxk sprwxk11 = this;
        sprwxk sprwxk12 = this;
        sprwxk sprwxk13 = this;
        long l6 = sprwxk.spr_u2530__uFE3C_(sprwxk4.spr_u2013_, this.spr_uFE3C_) + sprwxk.spr_u2530__uFE3C_(sprwxk10.spr_u00A7_, sprwxk10.spr_uFE3B_) + sprwxk.spr_u2530__uFE3C_(sprwxk11.spr_u201D_, sprwxk11.spr_u2018_) + sprwxk.spr_u2530__uFE3C_(sprwxk12.spr_u203B_, sprwxk12.spr_u203C_) + sprwxk.spr_u2530__uFE3C_(sprwxk13.spr_u2019_, sprwxk13.spr_u201C_);
        sprwxk sprwxk14 = this;
        sprwxk sprwxk15 = this;
        sprwxk sprwxk16 = this;
        sprwxk sprwxk17 = this;
        long l7 = sprwxk.spr_u2530__uFE3C_(sprwxk5.spr_u2013_, this.spr_u2026_) + sprwxk.spr_u2530__uFE3C_(sprwxk14.spr_u00A7_, sprwxk14.spr_uFE3C_) + sprwxk.spr_u2530__uFE3C_(sprwxk15.spr_u201D_, sprwxk15.spr_uFE3B_) + sprwxk.spr_u2530__uFE3C_(sprwxk16.spr_u203B_, sprwxk16.spr_u2018_) + sprwxk.spr_u2530__uFE3C_(sprwxk17.spr_u2019_, sprwxk17.spr_u203C_);
        sprwxk sprwxk18 = this;
        sprwxk sprwxk19 = this;
        sprwxk sprwxk20 = this;
        sprwxk sprwxk21 = this;
        long l8 = sprwxk.spr_u2530__uFE3C_(sprwxk4.spr_u2013_, this.spr_u2023_) + sprwxk.spr_u2530__uFE3C_(sprwxk18.spr_u00A7_, sprwxk18.spr_u2026_) + sprwxk.spr_u2530__uFE3C_(sprwxk19.spr_u201D_, sprwxk19.spr_uFE3C_) + sprwxk.spr_u2530__uFE3C_(sprwxk20.spr_u203B_, sprwxk20.spr_uFE3B_) + sprwxk.spr_u2530__uFE3C_(sprwxk21.spr_u2019_, sprwxk21.spr_u2018_);
        sprwxk sprwxk22 = this;
        sprwxk sprwxk23 = this;
        sprwxk sprwxk24 = this;
        sprwxk sprwxk25 = this;
        long l9 = sprwxk.spr_u2530__uFE3C_(sprwxk4.spr_u2013_, this.spr_u00AC_) + sprwxk.spr_u2530__uFE3C_(sprwxk22.spr_u00A7_, sprwxk22.spr_u2023_) + sprwxk.spr_u2530__uFE3C_(sprwxk23.spr_u201D_, sprwxk23.spr_u2026_) + sprwxk.spr_u2530__uFE3C_(sprwxk24.spr_u203B_, sprwxk24.spr_uFE3C_) + sprwxk.spr_u2530__uFE3C_(sprwxk25.spr_u2019_, sprwxk25.spr_uFE3B_);
        sprwxk4.spr_u2013_ = (int)l5 & 0x3FFFFFF;
        sprwxk4.spr_u00A7_ = (int)(l6 += l5 >>> 26) & 0x3FFFFFF;
        sprwxk4.spr_u201D_ = (int)(l7 += l6 >>> 26) & 0x3FFFFFF;
        sprwxk4.spr_u203B_ = (int)(l8 += l7 >>> 26) & 0x3FFFFFF;
        sprwxk4.spr_u2019_ = (int)(l9 += l8 >>> 26) & 0x3FFFFFF;
        sprwxk4.spr_u2013_ += (int)(l9 >>> 26) * 5;
        sprwxk4.spr_u00A7_ += this.spr_u2013_ >>> 26;
        sprwxk4.spr_u2013_ &= 0x3FFFFFF;
    }

   private static final /* synthetic */ long spr_u2530__uFE3C_(int arg0, int arg1) {
        return ((long)arg0 & 0xFFFFFFFFL) * (long)arg1;
    }

   private void spr_u06E9__uFE3C_(byte[] arg0, byte[] arg1) {
      int recoveredValue0 = arg0.length;
      if (!(recoveredValue0 == 32)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtza.spr_u2156__u201C_((java.lang.String)(("@9|/!e c0=u/0;e%dvr30d%`04y\"cx"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprmr recoveredValue5 = ((com.spire.presentation.packages.sprwxk)(this)).spr_u00A9_;
      if (recoveredValue5 == null) {
         int recoveredValue6 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(arg0), (int)(0));
         int recoveredValue7 = recoveredValue6;
         int recoveredValue8 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(arg0), (int)(4));
         int recoveredValue9 = recoveredValue8;
         int recoveredValue10 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(arg0), (int)(8));
         int recoveredValue11 = recoveredValue10;
         int recoveredValue12 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(arg0), (int)(12));
         int recoveredValue13 = recoveredValue12;
         int recoveredValue14 = (recoveredValue7 & 67108863);
         ((com.spire.presentation.packages.sprwxk)(this)).spr_uFE3B_ = recoveredValue14;
         int recoveredValue15 = (recoveredValue7 >>> 26);
         int recoveredValue16 = (recoveredValue9 << 6);
         int recoveredValue17 = (recoveredValue15 | recoveredValue16);
         int recoveredValue18 = (recoveredValue17 & 67108611);
         ((com.spire.presentation.packages.sprwxk)(this)).spr_uFE3C_ = recoveredValue18;
         int recoveredValue19 = (recoveredValue9 >>> 20);
         int recoveredValue20 = (recoveredValue11 << 12);
         int recoveredValue21 = (recoveredValue19 | recoveredValue20);
         int recoveredValue22 = (recoveredValue21 & 67092735);
         ((com.spire.presentation.packages.sprwxk)(this)).spr_u2026_ = recoveredValue22;
         int recoveredValue23 = (recoveredValue11 >>> 14);
         int recoveredValue24 = (recoveredValue13 << 18);
         int recoveredValue25 = (recoveredValue23 | recoveredValue24);
         int recoveredValue26 = (recoveredValue25 & 66076671);
         ((com.spire.presentation.packages.sprwxk)(this)).spr_u2023_ = recoveredValue26;
         int recoveredValue27 = (recoveredValue13 >>> 8);
         int recoveredValue28 = (recoveredValue27 & 1048575);
         ((com.spire.presentation.packages.sprwxk)(this)).spr_u00AC_ = recoveredValue28;
         int recoveredValue29 = ((com.spire.presentation.packages.sprwxk)(this)).spr_uFE3C_;
         int recoveredValue30 = (recoveredValue29 * 5);
         ((com.spire.presentation.packages.sprwxk)(this)).spr_u00AE_ = recoveredValue30;
         int recoveredValue31 = ((com.spire.presentation.packages.sprwxk)(this)).spr_u2026_;
         int recoveredValue32 = (recoveredValue31 * 5);
         ((com.spire.presentation.packages.sprwxk)(this)).spr_u201C_ = recoveredValue32;
         int recoveredValue33 = ((com.spire.presentation.packages.sprwxk)(this)).spr_u2023_;
         int recoveredValue34 = (recoveredValue33 * 5);
         ((com.spire.presentation.packages.sprwxk)(this)).spr_u203C_ = recoveredValue34;
         int recoveredValue35 = ((com.spire.presentation.packages.sprwxk)(this)).spr_u00AC_;
         int recoveredValue36 = (recoveredValue35 * 5);
         ((com.spire.presentation.packages.sprwxk)(this)).spr_u2018_ = recoveredValue36;
         com.spire.presentation.packages.sprmr recoveredValue37 = ((com.spire.presentation.packages.sprwxk)(this)).spr_u00A9_;
         if (recoveredValue37 != null) {
            byte[] recoveredValue38 = new byte[16];
            byte[] recoveredValue39 = recoveredValue38;
            int recoveredValue40 = 0;
            com.spire.presentation.packages.sprmr recoveredValue41 = ((com.spire.presentation.packages.sprwxk)(this)).spr_u00A9_;
            com.spire.presentation.packages.sprtpk recoveredValue43 = new com.spire.presentation.packages.sprtpk((byte[])(arg0), (int)(16), (int)(16));
            ((com.spire.presentation.packages.sprmr)(recoveredValue41)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue43));
            com.spire.presentation.packages.sprmr recoveredValue44 = ((com.spire.presentation.packages.sprwxk)(this)).spr_u00A9_;
            int recoveredValue45 = ((com.spire.presentation.packages.sprmr)(recoveredValue44)).spr_u2543_((byte[])(arg1), (int)(0), (byte[])(recoveredValue39), (int)(0));
            int recoveredValue46 = (recoveredValue40 + 0);
            int recoveredValue47 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(recoveredValue39), (int)(recoveredValue46));
            ((com.spire.presentation.packages.sprwxk)(this)).spr_u2021_ = recoveredValue47;
            int recoveredValue48 = (recoveredValue40 + 4);
            int recoveredValue49 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(recoveredValue39), (int)(recoveredValue48));
            ((com.spire.presentation.packages.sprwxk)(this)).spr_u2031_ = recoveredValue49;
            int recoveredValue50 = (recoveredValue40 + 8);
            int recoveredValue51 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(recoveredValue39), (int)(recoveredValue50));
            ((com.spire.presentation.packages.sprwxk)(this)).spr_uFEFF__u2014_ = recoveredValue51;
            int recoveredValue52 = (recoveredValue40 + 12);
            int recoveredValue53 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(recoveredValue39), (int)(recoveredValue52));
            ((com.spire.presentation.packages.sprwxk)(this)).spr_u2046_ = recoveredValue53;
            return;
         } else {
            byte[] recoveredValue54 = arg0;
            int recoveredValue55 = 16;
            int recoveredValue56 = (recoveredValue55 + 0);
            int recoveredValue57 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(recoveredValue54), (int)(recoveredValue56));
            ((com.spire.presentation.packages.sprwxk)(this)).spr_u2021_ = recoveredValue57;
            int recoveredValue58 = (recoveredValue55 + 4);
            int recoveredValue59 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(recoveredValue54), (int)(recoveredValue58));
            ((com.spire.presentation.packages.sprwxk)(this)).spr_u2031_ = recoveredValue59;
            int recoveredValue60 = (recoveredValue55 + 8);
            int recoveredValue61 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(recoveredValue54), (int)(recoveredValue60));
            ((com.spire.presentation.packages.sprwxk)(this)).spr_uFEFF__u2014_ = recoveredValue61;
            int recoveredValue62 = (recoveredValue55 + 12);
            int recoveredValue63 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(recoveredValue54), (int)(recoveredValue62));
            ((com.spire.presentation.packages.sprwxk)(this)).spr_u2046_ = recoveredValue63;
            return;
         }
      } else {
         if (arg1 == null) {
            java.lang.IllegalArgumentException recoveredValue67 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprquy.spr_u2156__u201C_((java.lang.String)(("%W\u0019AD\u000bE\rUJ\u0010I\u0000Q\u0007]\u0006\u0018\u0014\u0018D\nM\u0018\u0017Q\u0001\u0018<n["))))));
            throw recoveredValue67;
         } else {
            int recoveredValue68 = arg1.length;
            if (!(recoveredValue68 == 16)) {
               java.lang.IllegalArgumentException recoveredValue72 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprquy.spr_u2156__u201C_((java.lang.String)(("%W\u0019AD\u000bE\rUJ\u0010I\u0000Q\u0007]\u0006\u0018\u0014\u0018D\nM\u0018\u0017Q\u0001\u0018<n["))))));
               throw recoveredValue72;
            }
            int recoveredValue73 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(arg0), (int)(0));
            int recoveredValue74 = recoveredValue73;
            int recoveredValue75 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(arg0), (int)(4));
            int recoveredValue76 = recoveredValue75;
            int recoveredValue77 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(arg0), (int)(8));
            int recoveredValue78 = recoveredValue77;
            int recoveredValue79 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(arg0), (int)(12));
            int recoveredValue80 = recoveredValue79;
            int recoveredValue81 = (recoveredValue74 & 67108863);
            ((com.spire.presentation.packages.sprwxk)(this)).spr_uFE3B_ = recoveredValue81;
            int recoveredValue82 = (recoveredValue74 >>> 26);
            int recoveredValue83 = (recoveredValue76 << 6);
            int recoveredValue84 = (recoveredValue82 | recoveredValue83);
            int recoveredValue85 = (recoveredValue84 & 67108611);
            ((com.spire.presentation.packages.sprwxk)(this)).spr_uFE3C_ = recoveredValue85;
            int recoveredValue86 = (recoveredValue76 >>> 20);
            int recoveredValue87 = (recoveredValue78 << 12);
            int recoveredValue88 = (recoveredValue86 | recoveredValue87);
            int recoveredValue89 = (recoveredValue88 & 67092735);
            ((com.spire.presentation.packages.sprwxk)(this)).spr_u2026_ = recoveredValue89;
            int recoveredValue90 = (recoveredValue78 >>> 14);
            int recoveredValue91 = (recoveredValue80 << 18);
            int recoveredValue92 = (recoveredValue90 | recoveredValue91);
            int recoveredValue93 = (recoveredValue92 & 66076671);
            ((com.spire.presentation.packages.sprwxk)(this)).spr_u2023_ = recoveredValue93;
            int recoveredValue94 = (recoveredValue80 >>> 8);
            int recoveredValue95 = (recoveredValue94 & 1048575);
            ((com.spire.presentation.packages.sprwxk)(this)).spr_u00AC_ = recoveredValue95;
            int recoveredValue96 = ((com.spire.presentation.packages.sprwxk)(this)).spr_uFE3C_;
            int recoveredValue97 = (recoveredValue96 * 5);
            ((com.spire.presentation.packages.sprwxk)(this)).spr_u00AE_ = recoveredValue97;
            int recoveredValue98 = ((com.spire.presentation.packages.sprwxk)(this)).spr_u2026_;
            int recoveredValue99 = (recoveredValue98 * 5);
            ((com.spire.presentation.packages.sprwxk)(this)).spr_u201C_ = recoveredValue99;
            int recoveredValue100 = ((com.spire.presentation.packages.sprwxk)(this)).spr_u2023_;
            int recoveredValue101 = (recoveredValue100 * 5);
            ((com.spire.presentation.packages.sprwxk)(this)).spr_u203C_ = recoveredValue101;
            int recoveredValue102 = ((com.spire.presentation.packages.sprwxk)(this)).spr_u00AC_;
            int recoveredValue103 = (recoveredValue102 * 5);
            ((com.spire.presentation.packages.sprwxk)(this)).spr_u2018_ = recoveredValue103;
            com.spire.presentation.packages.sprmr recoveredValue104 = ((com.spire.presentation.packages.sprwxk)(this)).spr_u00A9_;
            if (recoveredValue104 != null) {
               byte[] recoveredValue105 = new byte[16];
               byte[] recoveredValue106 = recoveredValue105;
               int recoveredValue107 = 0;
               com.spire.presentation.packages.sprmr recoveredValue108 = ((com.spire.presentation.packages.sprwxk)(this)).spr_u00A9_;
               com.spire.presentation.packages.sprtpk recoveredValue110 = new com.spire.presentation.packages.sprtpk((byte[])(arg0), (int)(16), (int)(16));
               ((com.spire.presentation.packages.sprmr)(recoveredValue108)).spr_u25A8__uFEFF__u2014_((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprbj)(recoveredValue110));
               com.spire.presentation.packages.sprmr recoveredValue111 = ((com.spire.presentation.packages.sprwxk)(this)).spr_u00A9_;
               int recoveredValue112 = ((com.spire.presentation.packages.sprmr)(recoveredValue111)).spr_u2543_((byte[])(arg1), (int)(0), (byte[])(recoveredValue106), (int)(0));
               int recoveredValue113 = (recoveredValue107 + 0);
               int recoveredValue114 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(recoveredValue106), (int)(recoveredValue113));
               ((com.spire.presentation.packages.sprwxk)(this)).spr_u2021_ = recoveredValue114;
               int recoveredValue115 = (recoveredValue107 + 4);
               int recoveredValue116 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(recoveredValue106), (int)(recoveredValue115));
               ((com.spire.presentation.packages.sprwxk)(this)).spr_u2031_ = recoveredValue116;
               int recoveredValue117 = (recoveredValue107 + 8);
               int recoveredValue118 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(recoveredValue106), (int)(recoveredValue117));
               ((com.spire.presentation.packages.sprwxk)(this)).spr_uFEFF__u2014_ = recoveredValue118;
               int recoveredValue119 = (recoveredValue107 + 12);
               int recoveredValue120 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(recoveredValue106), (int)(recoveredValue119));
               ((com.spire.presentation.packages.sprwxk)(this)).spr_u2046_ = recoveredValue120;
               return;
            } else {
               byte[] recoveredValue121 = arg0;
               int recoveredValue122 = 16;
               int recoveredValue123 = (recoveredValue122 + 0);
               int recoveredValue124 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(recoveredValue121), (int)(recoveredValue123));
               ((com.spire.presentation.packages.sprwxk)(this)).spr_u2021_ = recoveredValue124;
               int recoveredValue125 = (recoveredValue122 + 4);
               int recoveredValue126 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(recoveredValue121), (int)(recoveredValue125));
               ((com.spire.presentation.packages.sprwxk)(this)).spr_u2031_ = recoveredValue126;
               int recoveredValue127 = (recoveredValue122 + 8);
               int recoveredValue128 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(recoveredValue121), (int)(recoveredValue127));
               ((com.spire.presentation.packages.sprwxk)(this)).spr_uFEFF__u2014_ = recoveredValue128;
               int recoveredValue129 = (recoveredValue122 + 12);
               int recoveredValue130 = com.spire.presentation.packages.sprpxe.spr_u2503__u201D_((byte[])(recoveredValue121), (int)(recoveredValue129));
               ((com.spire.presentation.packages.sprwxk)(this)).spr_u2046_ = recoveredValue130;
               return;
            }
         }
      }
   }
}
