package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sproqo;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpsk;
import com.spire.presentation.packages.sprtpia;
import com.spire.presentation.packages.sprtxk;
import com.spire.presentation.packages.sprull;
import com.spire.presentation.packages.sprwjl;
import com.spire.presentation.packages.sprzu;
public class spravk implements sprzu {
   private byte[] spr_uFE3B_;
   private byte[] spr_u203B_;
   private static final int spr_u00A7_ = 512;
   private boolean spr_u2046_;
   private int spr_u2122_;
   private sprmr spr_u2021_;
   private byte[] spr_u2022_;
   private sprpsk spr_u00AE_;
   private byte[] spr_u00A9_;
   private byte[] spr_u2019_;
   private byte[] spr_u00B6_;
   private byte[] spr_u201C_;
   private static final int spr_u2018_ = 8;
   private int spr_u2020_;
   private byte[] spr_u2026_;
   private static final int spr_u203C_ = 64;
   private sprpsk spr_u201D_ = new sprpsk();
   private static final int spr_u2031_ = 4;

   public spravk(sprmr sprmr, int i) {
      this.spr_u00AE_ = new sprpsk();
      this.spr_u2122_ = 4;
      this.spr_u2021_ = sprmr;
      this.spr_u2020_ = sprmr.spr_u257C_/* $VF was: spr╼ */();
      byte[] abyte7 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag7 = true;
      this.spr_u2019_ = abyte7;
      byte[] abyte6 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag6 = true;
      this.spr_u201C_ = abyte6;
      byte[] abyte5 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag5 = true;
      this.spr_u00A9_ = abyte5;
      byte[] abyte4 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag4 = true;
      this.spr_u2026_ = abyte4;
      byte[] abyte3 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag3 = true;
      this.spr_u2022_ = abyte3;
      byte[] abyte2 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag2 = true;
      this.spr_u00B6_ = abyte2;
      byte[] abyte1 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag1 = true;
      this.spr_uFE3B_ = abyte1;
      byte[] abyte = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u203B_ = abyte;
      this.spr_u201D__u2447_/* $VF was: spr”⑇ */(i);
   }

   public spravk(sprmr sprmr) {
      this(sprmr, 4);
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u00A9_);
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      return i;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      sprbj sprbjx;
      spravk spravk;
      if (sprbj instanceof sprtxk) {
         sprtxk sprtxk;
         if ((sprtxk = (sprtxk)sprbj).spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() > 512
            || sprtxk.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() < 64
            || sprtxk.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() % 8 != 0) {
            throw new IllegalArgumentException(sprtpia.spr_u2156__u201C_/* $VF was: spr⅖“ */("OQp^jVb\u001fk^e\u001fuV|Z&LvZeV`Vc["));
         }

         spravk = this;
         this.spr_u2019_ = sprtxk.spr_u2587__u2013_/* $VF was: spr▇– */();
         this.spr_u2020_ = sprtxk.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() / 8;
         this.spr_u201C_ = sprtxk.spr_u232C__uFE3C_/* $VF was: spr⌬︼ */();
         sprbjx = sprtxk.spr_u2447_/* $VF was: spr⑇ */();
      } else {
         if (!(sprbj instanceof sprkpk)) {
            throw new IllegalArgumentException(sproqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("AY~Vd^l\u0017xVzVeR|RzD(DxRk^n^mS"));
         }

         this.spr_u2019_ = ((sprkpk)sprbj).spr_u252A_/* $VF was: spr┪ */();
         this.spr_u2020_ = this.spr_u2021_.spr_u257C_/* $VF was: spr╼ */();
         this.spr_u201C_ = null;
         sprbjx = ((sprkpk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
         spravk = this;
      }

      byte[] abyte = new byte[this.spr_u2020_];
      boolean flag = true;
      spravk.spr_u00A9_ = abyte;
      this.spr_u2046_ = (boolean)i;
      this.spr_u2021_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbjx);
      this.spr_u203B_[0] = 1;
      if (this.spr_u201C_ != null) {
         this.spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(this.spr_u201C_, 0, this.spr_u201C_.length);
      }
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprddl, IllegalStateException {
      if (abyte.length < i + j) {
         throw new sprddl(sproqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("aYxB|\u0017jBnQmE(CgX(D`XzC"));
      }

      this.spr_u00AE_.write(abyte, i, j);
      return 0;
   }

   @Override
   public void spr_u2555_/* $VF was: spr╕ */(byte i) {
      this.spr_u201D_.write(i);
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprddl, IllegalStateException {
      this.spr_u00AE_.write(i);
      return 0;
   }

   public int spr_u232B__uFE3C_/* $VF was: spr⌫︼ */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws IllegalStateException, sprull {
      if (abyte.length - i < j) {
         throw new sprddl(sprtpia.spr_u2156__u201C_/* $VF was: spr⅖“ */("oQvJr\u001fdJ`YcM&KiP&LnPtK"));
      }

      if (abyte1.length - k < j) {
         throw new sprwjl(sproqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("X}CxB|\u0017jBnQmE(CgX(D`XzC"));
      }

      spravk spravk;
      label104: {
         if (this.spr_u201D_.size() > 0) {
            if (this.spr_u2046_) {
               spravk = this;
               this.spr_u2594__u2447_/* $VF was: spr▔⑇ */(this.spr_u201D_.spr_u2157__uFE3B_/* $VF was: spr⅗︻ */(), 0, this.spr_u201D_.size(), this.spr_u00AE_.size());
               break label104;
            }

            this.spr_u2594__u2447_/* $VF was: spr▔⑇ */(this.spr_u201D_.spr_u2157__uFE3B_/* $VF was: spr⅗︻ */(), 0, this.spr_u201D_.size(), this.spr_u00AE_.size() - this.spr_u2020_);
         }

         spravk = this;
      }

      if (spravk.spr_u2046_) {
         if (j % this.spr_u2021_.spr_u257C_/* $VF was: spr╼ */() != 0) {
            throw new sprddl(sprtpia.spr_u2156__u201C_/* $VF was: spr⅖“ */("v^tKo^j\u001fdSi\\mL&QiK&LsOvPtKc["));
         }

         this.spr_u25A8__u2446_/* $VF was: spr▨⑆ */(abyte, i, j);
         this.spr_u2021_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2019_, 0, this.spr_uFE3B_, 0);
         int j1 = j;

         for (int l2 = j1; l2 > 0; l2 = j1) {
            this.spr_u203C__u2449_/* $VF was: spr‼⑉ */(abyte, i, j, abyte1, k);
            j1 -= this.spr_u2021_.spr_u257C_/* $VF was: spr╼ */();
            i += this.spr_u2021_.spr_u257C_/* $VF was: spr╼ */();
            k += this.spr_u2021_.spr_u257C_/* $VF was: spr╼ */();
         }

         int k1;
         for (int i3 = k1 = 0; i3 < this.spr_u203B_.length; i3 = k1) {
            int i4 = k1;
            byte b2 = (byte)(this.spr_uFE3B_[k1] + this.spr_u203B_[k1]);
            k1++;
            this.spr_uFE3B_[i4] = b2;
         }

         this.spr_u2021_.spr_u2543_/* $VF was: spr╃ */(this.spr_uFE3B_, 0, this.spr_u00B6_, 0);
         k1 = 0;

         for (int j3 = k1; j3 < this.spr_u2020_; j3 = k1) {
            int j4 = k + k1;
            byte b3 = (byte)(this.spr_u00B6_[k1] ^ this.spr_u2026_[k1]);
            k1++;
            abyte1[j4] = b3;
         }

         System.arraycopy(this.spr_u2026_, 0, this.spr_u00A9_, 0, this.spr_u2020_);
         this.spr_u2504_/* $VF was: spr┄ */();
         return j + this.spr_u2020_;
      } else {
         if ((j - this.spr_u2020_) % this.spr_u2021_.spr_u257C_/* $VF was: spr╼ */() != 0) {
            throw new sprddl(sproqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("xVzCaVd\u0017j[gTcD(YgC(D}GxXzCmS"));
         }

         this.spr_u2021_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2019_, 0, this.spr_uFE3B_, 0);
         int l = j / this.spr_u2021_.spr_u257C_/* $VF was: spr╼ */();
         int i1 = 0;

         for (int l1 = i1; l1 < l; l1 = i1) {
            this.spr_u203C__u2449_/* $VF was: spr‼⑉ */(abyte, i, j, abyte1, k);
            i += this.spr_u2021_.spr_u257C_/* $VF was: spr╼ */();
            i1++;
            k += this.spr_u2021_.spr_u257C_/* $VF was: spr╼ */();
         }

         if (j > i) {
            for (int i2 = i1 = 0; i2 < this.spr_u203B_.length; i2 = i1) {
               int k4 = i1;
               byte b4 = (byte)(this.spr_uFE3B_[i1] + this.spr_u203B_[i1]);
               i1++;
               this.spr_uFE3B_[k4] = b4;
            }

            this.spr_u2021_.spr_u2543_/* $VF was: spr╃ */(this.spr_uFE3B_, 0, this.spr_u00B6_, 0);
            i1 = 0;

            for (int j2 = i1; j2 < this.spr_u2020_; j2 = i1) {
               int k3 = k + i1;
               byte b0 = (byte)(this.spr_u00B6_[i1] ^ abyte[i + i1]);
               i1++;
               abyte1[k3] = b0;
            }

            k += this.spr_u2020_;
         }

         for (int k2 = i1 = 0; k2 < this.spr_u203B_.length; k2 = i1) {
            int l3 = i1;
            byte b1 = (byte)(this.spr_uFE3B_[i1] + this.spr_u203B_[i1]);
            i1++;
            this.spr_uFE3B_[l3] = b1;
         }

         this.spr_u2021_.spr_u2543_/* $VF was: spr╃ */(this.spr_uFE3B_, 0, this.spr_u00B6_, 0);
         System.arraycopy(abyte1, k - this.spr_u2020_, this.spr_u00B6_, 0, this.spr_u2020_);
         this.spr_u25A8__u2446_/* $VF was: spr▨⑆ */(abyte1, 0, k - this.spr_u2020_);
         System.arraycopy(this.spr_u2026_, 0, this.spr_u00A9_, 0, this.spr_u2020_);
         byte[] abyte3 = new byte[this.spr_u2020_];
         boolean flag = true;
         byte[] abyte2 = abyte3;
         System.arraycopy(this.spr_u00B6_, 0, abyte2, 0, this.spr_u2020_);
         if (!sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(this.spr_u00A9_, abyte2)) {
            throw new sprull(sprtpia.spr_u2156__u201C_/* $VF was: spr⅖“ */("k^e\u001feWc\\m\u001f`^oSc["));
         }

         this.spr_u2504_/* $VF was: spr┄ */();
         return j - this.spr_u2020_;
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u2022_, (byte)0);
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u00B6_, (byte)0);
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u203B_, (byte)0);
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u2026_, (byte)0);
      this.spr_u203B_[0] = 1;
      this.spr_u00AE_.reset();
      this.spr_u201D_.reset();
      if (this.spr_u201C_ != null) {
         this.spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(this.spr_u201C_, 0, this.spr_u201C_.length);
      }
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u2021_.spr_u2589_/* $VF was: spr▉ */()).append(sproqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018CtKz")).toString();
   }

   @Override
   public void spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(byte[] abyte, int i, int j) {
      this.spr_u201D_.write(abyte, i, j);
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      return i + this.spr_u2020_;
   }

   @Override
   public sprmr spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u2021_;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws IllegalStateException, sprull {
      int j = this.spr_u232B__uFE3C_/* $VF was: spr⌫︼ */(this.spr_u00AE_.spr_u2157__uFE3B_/* $VF was: spr⅗︻ */(), 0, this.spr_u00AE_.size(), abyte, i);
      this.spr_u2504_/* $VF was: spr┄ */();
      return j;
   }

   private void spr_u2594__u2447_(byte[] arg0, int arg1, int arg2, int arg3) {
      int recoveredValue0 = (arg2 - arg1);
      com.spire.presentation.packages.sprmr recoveredValue1 = ((com.spire.presentation.packages.spravk)(this)).spr_u2021_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprmr)(recoveredValue1)).spr_u257C_();
      if (!(recoveredValue0 >= recoveredValue2)) {
         java.lang.IllegalArgumentException recoveredValue6 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sproqo.spr_u2156__u201C_((java.lang.String)(("V}C`cmO|\u0017jBnQmE(CgX(D`XzC"))))));
         throw recoveredValue6;
      }
      com.spire.presentation.packages.sprmr recoveredValue7 = ((com.spire.presentation.packages.spravk)(this)).spr_u2021_;
      int recoveredValue8 = ((com.spire.presentation.packages.sprmr)(recoveredValue7)).spr_u257C_();
      int recoveredValue9 = (arg2 % recoveredValue8);
      if (!(recoveredValue9 == 0)) {
         java.lang.IllegalArgumentException recoveredValue13 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtpia.spr_u2156__u201C_((java.lang.String)(("Og[bVhX&QiK&LsOvPtKc["))))));
         throw recoveredValue13;
      }
      byte[] recoveredValue14 = ((com.spire.presentation.packages.spravk)(this)).spr_u2019_;
      byte[] recoveredValue15 = ((com.spire.presentation.packages.spravk)(this)).spr_u2022_;
      byte[] recoveredValue16 = ((com.spire.presentation.packages.spravk)(this)).spr_u2019_;
      int recoveredValue17 = recoveredValue16.length;
      int recoveredValue18 = ((com.spire.presentation.packages.spravk)(this)).spr_u2122_;
      int recoveredValue19 = (recoveredValue17 - recoveredValue18);
      int recoveredValue20 = (recoveredValue19 - 1);
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue14), (int)(0), (java.lang.Object)(recoveredValue15), (int)(0), (int)(recoveredValue20));
      byte[] recoveredValue21 = ((com.spire.presentation.packages.spravk)(this)).spr_u00B6_;
      this.spr_u25CD__u2446_((int)(arg3), (byte[])(recoveredValue21), (int)(0));
      byte[] recoveredValue22 = ((com.spire.presentation.packages.spravk)(this)).spr_u00B6_;
      byte[] recoveredValue23 = ((com.spire.presentation.packages.spravk)(this)).spr_u2022_;
      byte[] recoveredValue24 = ((com.spire.presentation.packages.spravk)(this)).spr_u2019_;
      int recoveredValue25 = recoveredValue24.length;
      int recoveredValue26 = ((com.spire.presentation.packages.spravk)(this)).spr_u2122_;
      int recoveredValue27 = (recoveredValue25 - recoveredValue26);
      int recoveredValue28 = (recoveredValue27 - 1);
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue22), (int)(0), (java.lang.Object)(recoveredValue23), (int)(recoveredValue28), (int)(4));
      byte[] recoveredValue29 = ((com.spire.presentation.packages.spravk)(this)).spr_u2022_;
      byte[] recoveredValue30 = ((com.spire.presentation.packages.spravk)(this)).spr_u2022_;
      int recoveredValue31 = recoveredValue30.length;
      int recoveredValue32 = (recoveredValue31 - 1);
      int recoveredValue33 = ((com.spire.presentation.packages.spravk)(this)).spr_u2020_;
      byte recoveredValue34 = this.spr_u21A0__u2449_((boolean)(((1 & 1) != 0)), (int)(recoveredValue33));
      recoveredValue29[recoveredValue32] = recoveredValue34;
      com.spire.presentation.packages.sprmr recoveredValue35 = ((com.spire.presentation.packages.spravk)(this)).spr_u2021_;
      byte[] recoveredValue36 = ((com.spire.presentation.packages.spravk)(this)).spr_u2022_;
      byte[] recoveredValue37 = ((com.spire.presentation.packages.spravk)(this)).spr_u2026_;
      int recoveredValue38 = ((com.spire.presentation.packages.sprmr)(recoveredValue35)).spr_u2543_((byte[])(recoveredValue36), (int)(0), (byte[])(recoveredValue37), (int)(0));
      byte[] recoveredValue39 = ((com.spire.presentation.packages.spravk)(this)).spr_u00B6_;
      this.spr_u25CD__u2446_((int)(arg2), (byte[])(recoveredValue39), (int)(0));
      com.spire.presentation.packages.sprmr recoveredValue40 = ((com.spire.presentation.packages.spravk)(this)).spr_u2021_;
      int recoveredValue41 = ((com.spire.presentation.packages.sprmr)(recoveredValue40)).spr_u257C_();
      int recoveredValue42 = ((com.spire.presentation.packages.spravk)(this)).spr_u2122_;
      int recoveredValue43 = (recoveredValue41 - recoveredValue42);
      if (arg2 > recoveredValue43) {
         int recoveredValue44 = 0;
         int recoveredValue45 = (int)(recoveredValue44);
         int recoveredValue46 = (int)(0);
         looprecoveredValue47: while (true) {
            com.spire.presentation.packages.sprmr recoveredValue48 = ((com.spire.presentation.packages.spravk)(this)).spr_u2021_;
            int recoveredValue49 = ((com.spire.presentation.packages.sprmr)(recoveredValue48)).spr_u257C_();
            if (recoveredValue46 >= recoveredValue49) {
               com.spire.presentation.packages.sprmr recoveredValue50 = ((com.spire.presentation.packages.spravk)(this)).spr_u2021_;
               byte[] recoveredValue51 = ((com.spire.presentation.packages.spravk)(this)).spr_u2026_;
               byte[] recoveredValue52 = ((com.spire.presentation.packages.spravk)(this)).spr_u2026_;
               int recoveredValue53 = ((com.spire.presentation.packages.sprmr)(recoveredValue50)).spr_u2543_((byte[])(recoveredValue51), (int)(0), (byte[])(recoveredValue52), (int)(0));
               int recoveredValue54 = arg2;
               int recoveredValue55 = (int)(arg1);
               int recoveredValue56 = (int)(recoveredValue54);
               int recoveredValue57 = (int)(recoveredValue54);
               looprecoveredValue58: while (true) {
                  if (recoveredValue57 == 0) {
                     return;
                  } else {
                     int recoveredValue59 = 0;
                     int recoveredValue60 = (int)(recoveredValue59);
                     int recoveredValue61 = (int)(0);
                     looprecoveredValue62: while (true) {
                        com.spire.presentation.packages.sprmr recoveredValue63 = ((com.spire.presentation.packages.spravk)(this)).spr_u2021_;
                        int recoveredValue64 = ((com.spire.presentation.packages.sprmr)(recoveredValue63)).spr_u257C_();
                        if (recoveredValue61 >= recoveredValue64) {
                           com.spire.presentation.packages.sprmr recoveredValue65 = ((com.spire.presentation.packages.spravk)(this)).spr_u2021_;
                           byte[] recoveredValue66 = ((com.spire.presentation.packages.spravk)(this)).spr_u2026_;
                           byte[] recoveredValue67 = ((com.spire.presentation.packages.spravk)(this)).spr_u2026_;
                           int recoveredValue68 = ((com.spire.presentation.packages.sprmr)(recoveredValue65)).spr_u2543_((byte[])(recoveredValue66), (int)(0), (byte[])(recoveredValue67), (int)(0));
                           com.spire.presentation.packages.sprmr recoveredValue69 = ((com.spire.presentation.packages.spravk)(this)).spr_u2021_;
                           int recoveredValue70 = ((com.spire.presentation.packages.sprmr)(recoveredValue69)).spr_u257C_();
                           int recoveredValue71 = (recoveredValue55 + recoveredValue70);
                           int recoveredValue72 = recoveredValue71;
                           com.spire.presentation.packages.sprmr recoveredValue73 = ((com.spire.presentation.packages.spravk)(this)).spr_u2021_;
                           int recoveredValue74 = ((com.spire.presentation.packages.sprmr)(recoveredValue73)).spr_u257C_();
                           int recoveredValue75 = (recoveredValue56 - recoveredValue74);
                           int recoveredValue76 = recoveredValue75;
                           int recoveredValue77 = (int)(recoveredValue72);
                           int recoveredValue78 = (int)(recoveredValue76);
                           int recoveredValue79 = (int)(recoveredValue76);
                           recoveredValue55 = recoveredValue77;
                           recoveredValue56 = recoveredValue78;
                           recoveredValue57 = recoveredValue79;
                           continue looprecoveredValue58;
                        } else {
                           byte[] recoveredValue80 = ((com.spire.presentation.packages.spravk)(this)).spr_u2026_;
                           byte recoveredValue81 = recoveredValue80[recoveredValue60];
                           int recoveredValue82 = (recoveredValue60 + recoveredValue55);
                           byte recoveredValue83 = arg0[recoveredValue82];
                           int recoveredValue84 = (recoveredValue81 ^ recoveredValue83);
                           byte recoveredValue85 = (byte)(recoveredValue84);
                           int recoveredValue86 = recoveredValue60 + (1);
                           recoveredValue80[recoveredValue60] = recoveredValue85;
                           int recoveredValue87 = (int)(recoveredValue86);
                           int recoveredValue88 = (int)(recoveredValue86);
                           recoveredValue60 = recoveredValue87;
                           recoveredValue61 = recoveredValue88;
                           continue looprecoveredValue62;
                        }
                     }
                  }
               }
            } else {
               byte[] recoveredValue89 = ((com.spire.presentation.packages.spravk)(this)).spr_u2026_;
               byte recoveredValue90 = recoveredValue89[recoveredValue45];
               byte[] recoveredValue91 = ((com.spire.presentation.packages.spravk)(this)).spr_u00B6_;
               byte recoveredValue92 = recoveredValue91[recoveredValue45];
               int recoveredValue93 = (recoveredValue90 ^ recoveredValue92);
               byte recoveredValue94 = (byte)(recoveredValue93);
               int recoveredValue95 = recoveredValue45 + (1);
               recoveredValue89[recoveredValue45] = recoveredValue94;
               int recoveredValue96 = (int)(recoveredValue95);
               int recoveredValue97 = (int)(recoveredValue95);
               recoveredValue45 = recoveredValue96;
               recoveredValue46 = recoveredValue97;
               continue looprecoveredValue47;
            }
         }
      } else {
         int recoveredValue98 = 0;
         int recoveredValue99 = (int)(recoveredValue98);
         int recoveredValue100 = (int)(0);
         looprecoveredValue101: while (true) {
            if (recoveredValue100 >= arg2) {
               int recoveredValue102 = 0;
               int recoveredValue103 = (int)(recoveredValue102);
               int recoveredValue104 = (int)(0);
               looprecoveredValue105: while (true) {
                  com.spire.presentation.packages.sprmr recoveredValue106 = ((com.spire.presentation.packages.spravk)(this)).spr_u2021_;
                  int recoveredValue107 = ((com.spire.presentation.packages.sprmr)(recoveredValue106)).spr_u257C_();
                  if (recoveredValue104 >= recoveredValue107) {
                     com.spire.presentation.packages.sprmr recoveredValue108 = ((com.spire.presentation.packages.spravk)(this)).spr_u2021_;
                     byte[] recoveredValue109 = ((com.spire.presentation.packages.spravk)(this)).spr_u2026_;
                     byte[] recoveredValue110 = ((com.spire.presentation.packages.spravk)(this)).spr_u2026_;
                     int recoveredValue111 = ((com.spire.presentation.packages.sprmr)(recoveredValue108)).spr_u2543_((byte[])(recoveredValue109), (int)(0), (byte[])(recoveredValue110), (int)(0));
                     return;
                  } else {
                     byte[] recoveredValue112 = ((com.spire.presentation.packages.spravk)(this)).spr_u2026_;
                     byte recoveredValue113 = recoveredValue112[recoveredValue103];
                     byte[] recoveredValue114 = ((com.spire.presentation.packages.spravk)(this)).spr_u00B6_;
                     byte recoveredValue115 = recoveredValue114[recoveredValue103];
                     int recoveredValue116 = (recoveredValue113 ^ recoveredValue115);
                     byte recoveredValue117 = (byte)(recoveredValue116);
                     int recoveredValue118 = recoveredValue103 + (1);
                     recoveredValue112[recoveredValue103] = recoveredValue117;
                     int recoveredValue119 = (int)(recoveredValue118);
                     int recoveredValue120 = (int)(recoveredValue118);
                     recoveredValue103 = recoveredValue119;
                     recoveredValue104 = recoveredValue120;
                     continue looprecoveredValue105;
                  }
               }
            } else {
               byte[] recoveredValue121 = ((com.spire.presentation.packages.spravk)(this)).spr_u00B6_;
               int recoveredValue122 = ((com.spire.presentation.packages.spravk)(this)).spr_u2122_;
               int recoveredValue123 = (recoveredValue99 + recoveredValue122);
               byte recoveredValue124 = recoveredValue121[recoveredValue123];
               int recoveredValue125 = (arg1 + recoveredValue99);
               byte recoveredValue126 = arg0[recoveredValue125];
               int recoveredValue127 = (recoveredValue124 ^ recoveredValue126);
               byte recoveredValue128 = (byte)(recoveredValue127);
               int recoveredValue129 = recoveredValue99 + (1);
               recoveredValue121[recoveredValue123] = recoveredValue128;
               int recoveredValue130 = (int)(recoveredValue129);
               int recoveredValue131 = (int)(recoveredValue129);
               recoveredValue99 = recoveredValue130;
               recoveredValue100 = recoveredValue131;
               continue looprecoveredValue101;
            }
         }
      }
   }

   private /* synthetic */ void spr_u25A8__u2446_(byte[] arg0, int arg1, int arg2) {
        int n;
        int n2 = n = arg2;
        while (n2 > 0) {
            int n3;
            int n4 = n3 = 0;
            while (n4 < this.spr_u2021_.spr_u257C_()) {
                int n5 = n3;
                byte by = (byte)(this.spr_u2026_[n5] ^ arg0[arg1 + n3]);
                this.spr_u2026_[n5] = by;
                n4 = ++n3;
            }
            spravk spravk2 = this;
            spravk2.spr_u2021_.spr_u2543_(spravk2.spr_u2026_, 0, this.spr_u2026_, 0);
            arg1 += this.spr_u2021_.spr_u257C_();
            n2 = n -= this.spr_u2021_.spr_u257C_();
        }
    }

   private /* synthetic */ void spr_u203C__u2449_(byte[] arg0, int arg1, int arg2, byte[] arg3, int arg4) {
        int n;
        int n2 = n = 0;
        while (n2 < this.spr_u203B_.length) {
            int n3 = n;
            byte by = (byte)(this.spr_uFE3B_[n3] + this.spr_u203B_[n]);
            this.spr_uFE3B_[n3] = by;
            n2 = ++n;
        }
        spravk spravk2 = this;
        spravk2.spr_u2021_.spr_u2543_(spravk2.spr_uFE3B_, 0, this.spr_u00B6_, 0);
        n = 0;
        int n4 = n;
        while (n4 < this.spr_u2021_.spr_u257C_()) {
            int n5 = arg4 + n;
            byte by = (byte)(this.spr_u00B6_[n] ^ arg0[arg1 + n]);
            arg3[n5] = by;
            n4 = ++n;
        }
    }

   private void spr_u25CD__u2446_(int arg0, byte[] arg1, int arg2) {
      int recoveredValue0 = (arg2 + 3);
      int recoveredValue1 = (arg0 >> 24);
      byte recoveredValue2 = (byte)(recoveredValue1);
      arg1[recoveredValue0] = recoveredValue2;
      int recoveredValue4 = (arg2 + 2);
      int recoveredValue5 = (arg0 >> 16);
      byte recoveredValue6 = (byte)(recoveredValue5);
      arg1[recoveredValue4] = recoveredValue6;
      int recoveredValue8 = (arg2 + 1);
      int recoveredValue9 = (arg0 >> 8);
      byte recoveredValue10 = (byte)(recoveredValue9);
      arg1[recoveredValue8] = recoveredValue10;
      byte recoveredValue12 = (byte)(arg0);
      arg1[arg2] = recoveredValue12;
      return;
   }

   private void spr_u201D__u2447_(int arg0) {
      if (arg0 == 4) {
         ((com.spire.presentation.packages.spravk)(this)).spr_u2122_ = arg0;
         return;
      } else {
         if (arg0 == 6) {
            ((com.spire.presentation.packages.spravk)(this)).spr_u2122_ = arg0;
            return;
         } else {
            if (!(arg0 != 8)) {
               ((com.spire.presentation.packages.spravk)(this)).spr_u2122_ = arg0;
               return;
            }
            java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtpia.spr_u2156__u201C_((java.lang.String)(("H]&\u0002&\u000b&Vu\u001ftZePkRcQbZb\u001fdF&{UkS\b0\r2\u001fdJr\u001fe^h\u001fdZ&\\n^hXc[&Ki\u001fiQjF&\t&Pt\u001f>\u001foQ&KnVu\u001foRvScRcQr^rViQ"))))));
            throw recoveredValue3;
         }
      }
   }

   private byte spr_u21A0__u2449_(boolean arg0, int arg1) {
      java.lang.StringBuffer recoveredValue1 = new java.lang.StringBuffer();
      java.lang.StringBuffer recoveredValue2 = recoveredValue1;
      if ((arg0 ? 1 : 0) == 0) {
         java.lang.String recoveredValue3 = "0";
         java.lang.StringBuffer recoveredValue4 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.String)(recoveredValue3));
         switch (arg1) {
            case 8: {
            java.lang.StringBuffer recoveredValue5 = (java.lang.StringBuffer)(recoveredValue2);
            looprecoveredValue6: while (true) {
               if (0 != 0) {
                  java.lang.StringBuffer recoveredValue7 = (java.lang.StringBuffer)(recoveredValue5);
                  recoveredValue5 = recoveredValue7;
                  continue looprecoveredValue6;
               } else {
                  java.lang.String recoveredValue8 = "\u00079\u0007";
                  java.lang.String recoveredValue9 = com.spire.presentation.packages.sproqo.spr_u2156__u201C_((java.lang.String)(recoveredValue8));
                  java.lang.StringBuffer recoveredValue10 = ((java.lang.StringBuffer)(recoveredValue5)).append((java.lang.String)(recoveredValue9));
                  int recoveredValue11 = ((com.spire.presentation.packages.spravk)(this)).spr_u2122_;
                  int recoveredValue12 = (recoveredValue11 - 1);
                  java.lang.String recoveredValue13 = java.lang.Integer.toBinaryString((int)(recoveredValue12));
                  java.lang.String recoveredValue14 = recoveredValue13;
                  java.lang.String recoveredValue15 = (java.lang.String)(recoveredValue14);
                  java.lang.String recoveredValue16 = (java.lang.String)(recoveredValue13);
                  looprecoveredValue17: while (true) {
                     int recoveredValue18 = ((java.lang.String)(recoveredValue16)).length();
                     if (recoveredValue18 >= 4) {
                        java.lang.StringBuffer recoveredValue19 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.String)(recoveredValue15));
                        java.lang.String recoveredValue20 = ((java.lang.StringBuffer)(recoveredValue2)).toString();
                        int recoveredValue21 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue20), (int)(2));
                        byte recoveredValue22 = (byte)(recoveredValue21);
                        return (byte)(recoveredValue22);
                     } else {
                        java.lang.StringBuffer recoveredValue24 = new java.lang.StringBuffer((java.lang.String)(recoveredValue15));
                        java.lang.String recoveredValue25 = "0";
                        java.lang.StringBuffer recoveredValue26 = ((java.lang.StringBuffer)(recoveredValue24)).insert((int)(0), (java.lang.String)(recoveredValue25));
                        java.lang.String recoveredValue27 = ((java.lang.StringBuffer)(recoveredValue26)).toString();
                        java.lang.String recoveredValue28 = recoveredValue27;
                        java.lang.String recoveredValue29 = (java.lang.String)(recoveredValue28);
                        java.lang.String recoveredValue30 = (java.lang.String)(recoveredValue27);
                        recoveredValue15 = recoveredValue29;
                        recoveredValue16 = recoveredValue30;
                        continue looprecoveredValue17;
                     }
                  }
               }
            }
            }
            case 16: {
            java.lang.String recoveredValue31 = "\u000f7\u000e";
            java.lang.String recoveredValue32 = com.spire.presentation.packages.sprtpia.spr_u2156__u201C_((java.lang.String)(recoveredValue31));
            java.lang.StringBuffer recoveredValue33 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.String)(recoveredValue32));
            int recoveredValue34 = ((com.spire.presentation.packages.spravk)(this)).spr_u2122_;
            int recoveredValue35 = (recoveredValue34 - 1);
            java.lang.String recoveredValue36 = java.lang.Integer.toBinaryString((int)(recoveredValue35));
            java.lang.String recoveredValue37 = recoveredValue36;
            java.lang.String recoveredValue38 = (java.lang.String)(recoveredValue37);
            java.lang.String recoveredValue39 = (java.lang.String)(recoveredValue36);
            looprecoveredValue40: while (true) {
               int recoveredValue41 = ((java.lang.String)(recoveredValue39)).length();
               if (recoveredValue41 >= 4) {
                  java.lang.StringBuffer recoveredValue42 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.String)(recoveredValue38));
                  java.lang.String recoveredValue43 = ((java.lang.StringBuffer)(recoveredValue2)).toString();
                  int recoveredValue44 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue43), (int)(2));
                  byte recoveredValue45 = (byte)(recoveredValue44);
                  return (byte)(recoveredValue45);
               } else {
                  java.lang.StringBuffer recoveredValue47 = new java.lang.StringBuffer((java.lang.String)(recoveredValue38));
                  java.lang.String recoveredValue48 = "0";
                  java.lang.StringBuffer recoveredValue49 = ((java.lang.StringBuffer)(recoveredValue47)).insert((int)(0), (java.lang.String)(recoveredValue48));
                  java.lang.String recoveredValue50 = ((java.lang.StringBuffer)(recoveredValue49)).toString();
                  java.lang.String recoveredValue51 = recoveredValue50;
                  java.lang.String recoveredValue52 = (java.lang.String)(recoveredValue51);
                  java.lang.String recoveredValue53 = (java.lang.String)(recoveredValue50);
                  recoveredValue38 = recoveredValue52;
                  recoveredValue39 = recoveredValue53;
                  continue looprecoveredValue40;
               }
            }
            }
            case 32: {
            java.lang.String recoveredValue54 = "\u00068\u0007";
            java.lang.String recoveredValue55 = com.spire.presentation.packages.sproqo.spr_u2156__u201C_((java.lang.String)(recoveredValue54));
            java.lang.StringBuffer recoveredValue56 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.String)(recoveredValue55));
            int recoveredValue57 = ((com.spire.presentation.packages.spravk)(this)).spr_u2122_;
            int recoveredValue58 = (recoveredValue57 - 1);
            java.lang.String recoveredValue59 = java.lang.Integer.toBinaryString((int)(recoveredValue58));
            java.lang.String recoveredValue60 = recoveredValue59;
            java.lang.String recoveredValue61 = (java.lang.String)(recoveredValue60);
            java.lang.String recoveredValue62 = (java.lang.String)(recoveredValue59);
            looprecoveredValue63: while (true) {
               int recoveredValue64 = ((java.lang.String)(recoveredValue62)).length();
               if (recoveredValue64 >= 4) {
                  java.lang.StringBuffer recoveredValue65 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.String)(recoveredValue61));
                  java.lang.String recoveredValue66 = ((java.lang.StringBuffer)(recoveredValue2)).toString();
                  int recoveredValue67 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue66), (int)(2));
                  byte recoveredValue68 = (byte)(recoveredValue67);
                  return (byte)(recoveredValue68);
               } else {
                  java.lang.StringBuffer recoveredValue70 = new java.lang.StringBuffer((java.lang.String)(recoveredValue61));
                  java.lang.String recoveredValue71 = "0";
                  java.lang.StringBuffer recoveredValue72 = ((java.lang.StringBuffer)(recoveredValue70)).insert((int)(0), (java.lang.String)(recoveredValue71));
                  java.lang.String recoveredValue73 = ((java.lang.StringBuffer)(recoveredValue72)).toString();
                  java.lang.String recoveredValue74 = recoveredValue73;
                  java.lang.String recoveredValue75 = (java.lang.String)(recoveredValue74);
                  java.lang.String recoveredValue76 = (java.lang.String)(recoveredValue73);
                  recoveredValue61 = recoveredValue75;
                  recoveredValue62 = recoveredValue76;
                  continue looprecoveredValue63;
               }
            }
            }
            case 48: {
            java.lang.String recoveredValue77 = "\u000e6\u000e";
            java.lang.String recoveredValue78 = com.spire.presentation.packages.sprtpia.spr_u2156__u201C_((java.lang.String)(recoveredValue77));
            java.lang.StringBuffer recoveredValue79 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.String)(recoveredValue78));
            int recoveredValue80 = ((com.spire.presentation.packages.spravk)(this)).spr_u2122_;
            int recoveredValue81 = (recoveredValue80 - 1);
            java.lang.String recoveredValue82 = java.lang.Integer.toBinaryString((int)(recoveredValue81));
            java.lang.String recoveredValue83 = recoveredValue82;
            java.lang.String recoveredValue84 = (java.lang.String)(recoveredValue83);
            java.lang.String recoveredValue85 = (java.lang.String)(recoveredValue82);
            looprecoveredValue86: while (true) {
               int recoveredValue87 = ((java.lang.String)(recoveredValue85)).length();
               if (recoveredValue87 >= 4) {
                  java.lang.StringBuffer recoveredValue88 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.String)(recoveredValue84));
                  java.lang.String recoveredValue89 = ((java.lang.StringBuffer)(recoveredValue2)).toString();
                  int recoveredValue90 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue89), (int)(2));
                  byte recoveredValue91 = (byte)(recoveredValue90);
                  return (byte)(recoveredValue91);
               } else {
                  java.lang.StringBuffer recoveredValue93 = new java.lang.StringBuffer((java.lang.String)(recoveredValue84));
                  java.lang.String recoveredValue94 = "0";
                  java.lang.StringBuffer recoveredValue95 = ((java.lang.StringBuffer)(recoveredValue93)).insert((int)(0), (java.lang.String)(recoveredValue94));
                  java.lang.String recoveredValue96 = ((java.lang.StringBuffer)(recoveredValue95)).toString();
                  java.lang.String recoveredValue97 = recoveredValue96;
                  java.lang.String recoveredValue98 = (java.lang.String)(recoveredValue97);
                  java.lang.String recoveredValue99 = (java.lang.String)(recoveredValue96);
                  recoveredValue84 = recoveredValue98;
                  recoveredValue85 = recoveredValue99;
                  continue looprecoveredValue86;
               }
            }
            }
            case 64: {
            java.lang.String recoveredValue100 = "\u00069\u0007";
            java.lang.String recoveredValue101 = com.spire.presentation.packages.sproqo.spr_u2156__u201C_((java.lang.String)(recoveredValue100));
            java.lang.StringBuffer recoveredValue102 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.String)(recoveredValue101));
            int recoveredValue103 = ((com.spire.presentation.packages.spravk)(this)).spr_u2122_;
            int recoveredValue104 = (recoveredValue103 - 1);
            java.lang.String recoveredValue105 = java.lang.Integer.toBinaryString((int)(recoveredValue104));
            java.lang.String recoveredValue106 = recoveredValue105;
            java.lang.String recoveredValue107 = (java.lang.String)(recoveredValue106);
            java.lang.String recoveredValue108 = (java.lang.String)(recoveredValue105);
            looprecoveredValue109: while (true) {
               int recoveredValue110 = ((java.lang.String)(recoveredValue108)).length();
               if (recoveredValue110 >= 4) {
                  java.lang.StringBuffer recoveredValue111 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.String)(recoveredValue107));
                  java.lang.String recoveredValue112 = ((java.lang.StringBuffer)(recoveredValue2)).toString();
                  int recoveredValue113 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue112), (int)(2));
                  byte recoveredValue114 = (byte)(recoveredValue113);
                  return (byte)(recoveredValue114);
               } else {
                  java.lang.StringBuffer recoveredValue116 = new java.lang.StringBuffer((java.lang.String)(recoveredValue107));
                  java.lang.String recoveredValue117 = "0";
                  java.lang.StringBuffer recoveredValue118 = ((java.lang.StringBuffer)(recoveredValue116)).insert((int)(0), (java.lang.String)(recoveredValue117));
                  java.lang.String recoveredValue119 = ((java.lang.StringBuffer)(recoveredValue118)).toString();
                  java.lang.String recoveredValue120 = recoveredValue119;
                  java.lang.String recoveredValue121 = (java.lang.String)(recoveredValue120);
                  java.lang.String recoveredValue122 = (java.lang.String)(recoveredValue119);
                  recoveredValue107 = recoveredValue121;
                  recoveredValue108 = recoveredValue122;
                  continue looprecoveredValue109;
               }
            }
            }
            default: {
            int recoveredValue123 = ((com.spire.presentation.packages.spravk)(this)).spr_u2122_;
            int recoveredValue124 = (recoveredValue123 - 1);
            java.lang.String recoveredValue125 = java.lang.Integer.toBinaryString((int)(recoveredValue124));
            java.lang.String recoveredValue126 = recoveredValue125;
            java.lang.String recoveredValue127 = (java.lang.String)(recoveredValue126);
            java.lang.String recoveredValue128 = (java.lang.String)(recoveredValue125);
            looprecoveredValue129: while (true) {
               int recoveredValue130 = ((java.lang.String)(recoveredValue128)).length();
               if (recoveredValue130 >= 4) {
                  java.lang.StringBuffer recoveredValue131 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.String)(recoveredValue127));
                  java.lang.String recoveredValue132 = ((java.lang.StringBuffer)(recoveredValue2)).toString();
                  int recoveredValue133 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue132), (int)(2));
                  byte recoveredValue134 = (byte)(recoveredValue133);
                  return (byte)(recoveredValue134);
               } else {
                  java.lang.StringBuffer recoveredValue136 = new java.lang.StringBuffer((java.lang.String)(recoveredValue127));
                  java.lang.String recoveredValue137 = "0";
                  java.lang.StringBuffer recoveredValue138 = ((java.lang.StringBuffer)(recoveredValue136)).insert((int)(0), (java.lang.String)(recoveredValue137));
                  java.lang.String recoveredValue139 = ((java.lang.StringBuffer)(recoveredValue138)).toString();
                  java.lang.String recoveredValue140 = recoveredValue139;
                  java.lang.String recoveredValue141 = (java.lang.String)(recoveredValue140);
                  java.lang.String recoveredValue142 = (java.lang.String)(recoveredValue139);
                  recoveredValue127 = recoveredValue141;
                  recoveredValue128 = recoveredValue142;
                  continue looprecoveredValue129;
               }
            }
            }
         }
      } else {
         java.lang.String recoveredValue143 = "1";
         java.lang.StringBuffer recoveredValue144 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.String)(recoveredValue143));
         switch (arg1) {
            case 8: {
            java.lang.StringBuffer recoveredValue145 = (java.lang.StringBuffer)(recoveredValue2);
            looprecoveredValue146: while (true) {
               if (0 != 0) {
                  java.lang.StringBuffer recoveredValue147 = (java.lang.StringBuffer)(recoveredValue145);
                  recoveredValue145 = recoveredValue147;
                  continue looprecoveredValue146;
               } else {
                  java.lang.String recoveredValue148 = "\u00079\u0007";
                  java.lang.String recoveredValue149 = com.spire.presentation.packages.sproqo.spr_u2156__u201C_((java.lang.String)(recoveredValue148));
                  java.lang.StringBuffer recoveredValue150 = ((java.lang.StringBuffer)(recoveredValue145)).append((java.lang.String)(recoveredValue149));
                  int recoveredValue151 = ((com.spire.presentation.packages.spravk)(this)).spr_u2122_;
                  int recoveredValue152 = (recoveredValue151 - 1);
                  java.lang.String recoveredValue153 = java.lang.Integer.toBinaryString((int)(recoveredValue152));
                  java.lang.String recoveredValue154 = recoveredValue153;
                  java.lang.String recoveredValue155 = (java.lang.String)(recoveredValue154);
                  java.lang.String recoveredValue156 = (java.lang.String)(recoveredValue153);
                  looprecoveredValue157: while (true) {
                     int recoveredValue158 = ((java.lang.String)(recoveredValue156)).length();
                     if (recoveredValue158 >= 4) {
                        java.lang.StringBuffer recoveredValue159 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.String)(recoveredValue155));
                        java.lang.String recoveredValue160 = ((java.lang.StringBuffer)(recoveredValue2)).toString();
                        int recoveredValue161 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue160), (int)(2));
                        byte recoveredValue162 = (byte)(recoveredValue161);
                        return (byte)(recoveredValue162);
                     } else {
                        java.lang.StringBuffer recoveredValue164 = new java.lang.StringBuffer((java.lang.String)(recoveredValue155));
                        java.lang.String recoveredValue165 = "0";
                        java.lang.StringBuffer recoveredValue166 = ((java.lang.StringBuffer)(recoveredValue164)).insert((int)(0), (java.lang.String)(recoveredValue165));
                        java.lang.String recoveredValue167 = ((java.lang.StringBuffer)(recoveredValue166)).toString();
                        java.lang.String recoveredValue168 = recoveredValue167;
                        java.lang.String recoveredValue169 = (java.lang.String)(recoveredValue168);
                        java.lang.String recoveredValue170 = (java.lang.String)(recoveredValue167);
                        recoveredValue155 = recoveredValue169;
                        recoveredValue156 = recoveredValue170;
                        continue looprecoveredValue157;
                     }
                  }
               }
            }
            }
            case 16: {
            java.lang.String recoveredValue171 = "\u000f7\u000e";
            java.lang.String recoveredValue172 = com.spire.presentation.packages.sprtpia.spr_u2156__u201C_((java.lang.String)(recoveredValue171));
            java.lang.StringBuffer recoveredValue173 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.String)(recoveredValue172));
            int recoveredValue174 = ((com.spire.presentation.packages.spravk)(this)).spr_u2122_;
            int recoveredValue175 = (recoveredValue174 - 1);
            java.lang.String recoveredValue176 = java.lang.Integer.toBinaryString((int)(recoveredValue175));
            java.lang.String recoveredValue177 = recoveredValue176;
            java.lang.String recoveredValue178 = (java.lang.String)(recoveredValue177);
            java.lang.String recoveredValue179 = (java.lang.String)(recoveredValue176);
            looprecoveredValue180: while (true) {
               int recoveredValue181 = ((java.lang.String)(recoveredValue179)).length();
               if (recoveredValue181 >= 4) {
                  java.lang.StringBuffer recoveredValue182 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.String)(recoveredValue178));
                  java.lang.String recoveredValue183 = ((java.lang.StringBuffer)(recoveredValue2)).toString();
                  int recoveredValue184 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue183), (int)(2));
                  byte recoveredValue185 = (byte)(recoveredValue184);
                  return (byte)(recoveredValue185);
               } else {
                  java.lang.StringBuffer recoveredValue187 = new java.lang.StringBuffer((java.lang.String)(recoveredValue178));
                  java.lang.String recoveredValue188 = "0";
                  java.lang.StringBuffer recoveredValue189 = ((java.lang.StringBuffer)(recoveredValue187)).insert((int)(0), (java.lang.String)(recoveredValue188));
                  java.lang.String recoveredValue190 = ((java.lang.StringBuffer)(recoveredValue189)).toString();
                  java.lang.String recoveredValue191 = recoveredValue190;
                  java.lang.String recoveredValue192 = (java.lang.String)(recoveredValue191);
                  java.lang.String recoveredValue193 = (java.lang.String)(recoveredValue190);
                  recoveredValue178 = recoveredValue192;
                  recoveredValue179 = recoveredValue193;
                  continue looprecoveredValue180;
               }
            }
            }
            case 32: {
            java.lang.String recoveredValue194 = "\u00068\u0007";
            java.lang.String recoveredValue195 = com.spire.presentation.packages.sproqo.spr_u2156__u201C_((java.lang.String)(recoveredValue194));
            java.lang.StringBuffer recoveredValue196 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.String)(recoveredValue195));
            int recoveredValue197 = ((com.spire.presentation.packages.spravk)(this)).spr_u2122_;
            int recoveredValue198 = (recoveredValue197 - 1);
            java.lang.String recoveredValue199 = java.lang.Integer.toBinaryString((int)(recoveredValue198));
            java.lang.String recoveredValue200 = recoveredValue199;
            java.lang.String recoveredValue201 = (java.lang.String)(recoveredValue200);
            java.lang.String recoveredValue202 = (java.lang.String)(recoveredValue199);
            looprecoveredValue203: while (true) {
               int recoveredValue204 = ((java.lang.String)(recoveredValue202)).length();
               if (recoveredValue204 >= 4) {
                  java.lang.StringBuffer recoveredValue205 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.String)(recoveredValue201));
                  java.lang.String recoveredValue206 = ((java.lang.StringBuffer)(recoveredValue2)).toString();
                  int recoveredValue207 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue206), (int)(2));
                  byte recoveredValue208 = (byte)(recoveredValue207);
                  return (byte)(recoveredValue208);
               } else {
                  java.lang.StringBuffer recoveredValue210 = new java.lang.StringBuffer((java.lang.String)(recoveredValue201));
                  java.lang.String recoveredValue211 = "0";
                  java.lang.StringBuffer recoveredValue212 = ((java.lang.StringBuffer)(recoveredValue210)).insert((int)(0), (java.lang.String)(recoveredValue211));
                  java.lang.String recoveredValue213 = ((java.lang.StringBuffer)(recoveredValue212)).toString();
                  java.lang.String recoveredValue214 = recoveredValue213;
                  java.lang.String recoveredValue215 = (java.lang.String)(recoveredValue214);
                  java.lang.String recoveredValue216 = (java.lang.String)(recoveredValue213);
                  recoveredValue201 = recoveredValue215;
                  recoveredValue202 = recoveredValue216;
                  continue looprecoveredValue203;
               }
            }
            }
            case 48: {
            java.lang.String recoveredValue217 = "\u000e6\u000e";
            java.lang.String recoveredValue218 = com.spire.presentation.packages.sprtpia.spr_u2156__u201C_((java.lang.String)(recoveredValue217));
            java.lang.StringBuffer recoveredValue219 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.String)(recoveredValue218));
            int recoveredValue220 = ((com.spire.presentation.packages.spravk)(this)).spr_u2122_;
            int recoveredValue221 = (recoveredValue220 - 1);
            java.lang.String recoveredValue222 = java.lang.Integer.toBinaryString((int)(recoveredValue221));
            java.lang.String recoveredValue223 = recoveredValue222;
            java.lang.String recoveredValue224 = (java.lang.String)(recoveredValue223);
            java.lang.String recoveredValue225 = (java.lang.String)(recoveredValue222);
            looprecoveredValue226: while (true) {
               int recoveredValue227 = ((java.lang.String)(recoveredValue225)).length();
               if (recoveredValue227 >= 4) {
                  java.lang.StringBuffer recoveredValue228 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.String)(recoveredValue224));
                  java.lang.String recoveredValue229 = ((java.lang.StringBuffer)(recoveredValue2)).toString();
                  int recoveredValue230 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue229), (int)(2));
                  byte recoveredValue231 = (byte)(recoveredValue230);
                  return (byte)(recoveredValue231);
               } else {
                  java.lang.StringBuffer recoveredValue233 = new java.lang.StringBuffer((java.lang.String)(recoveredValue224));
                  java.lang.String recoveredValue234 = "0";
                  java.lang.StringBuffer recoveredValue235 = ((java.lang.StringBuffer)(recoveredValue233)).insert((int)(0), (java.lang.String)(recoveredValue234));
                  java.lang.String recoveredValue236 = ((java.lang.StringBuffer)(recoveredValue235)).toString();
                  java.lang.String recoveredValue237 = recoveredValue236;
                  java.lang.String recoveredValue238 = (java.lang.String)(recoveredValue237);
                  java.lang.String recoveredValue239 = (java.lang.String)(recoveredValue236);
                  recoveredValue224 = recoveredValue238;
                  recoveredValue225 = recoveredValue239;
                  continue looprecoveredValue226;
               }
            }
            }
            case 64: {
            java.lang.String recoveredValue240 = "\u00069\u0007";
            java.lang.String recoveredValue241 = com.spire.presentation.packages.sproqo.spr_u2156__u201C_((java.lang.String)(recoveredValue240));
            java.lang.StringBuffer recoveredValue242 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.String)(recoveredValue241));
            int recoveredValue243 = ((com.spire.presentation.packages.spravk)(this)).spr_u2122_;
            int recoveredValue244 = (recoveredValue243 - 1);
            java.lang.String recoveredValue245 = java.lang.Integer.toBinaryString((int)(recoveredValue244));
            java.lang.String recoveredValue246 = recoveredValue245;
            java.lang.String recoveredValue247 = (java.lang.String)(recoveredValue246);
            java.lang.String recoveredValue248 = (java.lang.String)(recoveredValue245);
            looprecoveredValue249: while (true) {
               int recoveredValue250 = ((java.lang.String)(recoveredValue248)).length();
               if (recoveredValue250 >= 4) {
                  java.lang.StringBuffer recoveredValue251 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.String)(recoveredValue247));
                  java.lang.String recoveredValue252 = ((java.lang.StringBuffer)(recoveredValue2)).toString();
                  int recoveredValue253 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue252), (int)(2));
                  byte recoveredValue254 = (byte)(recoveredValue253);
                  return (byte)(recoveredValue254);
               } else {
                  java.lang.StringBuffer recoveredValue256 = new java.lang.StringBuffer((java.lang.String)(recoveredValue247));
                  java.lang.String recoveredValue257 = "0";
                  java.lang.StringBuffer recoveredValue258 = ((java.lang.StringBuffer)(recoveredValue256)).insert((int)(0), (java.lang.String)(recoveredValue257));
                  java.lang.String recoveredValue259 = ((java.lang.StringBuffer)(recoveredValue258)).toString();
                  java.lang.String recoveredValue260 = recoveredValue259;
                  java.lang.String recoveredValue261 = (java.lang.String)(recoveredValue260);
                  java.lang.String recoveredValue262 = (java.lang.String)(recoveredValue259);
                  recoveredValue247 = recoveredValue261;
                  recoveredValue248 = recoveredValue262;
                  continue looprecoveredValue249;
               }
            }
            }
            default: {
            int recoveredValue263 = ((com.spire.presentation.packages.spravk)(this)).spr_u2122_;
            int recoveredValue264 = (recoveredValue263 - 1);
            java.lang.String recoveredValue265 = java.lang.Integer.toBinaryString((int)(recoveredValue264));
            java.lang.String recoveredValue266 = recoveredValue265;
            java.lang.String recoveredValue267 = (java.lang.String)(recoveredValue266);
            java.lang.String recoveredValue268 = (java.lang.String)(recoveredValue265);
            looprecoveredValue269: while (true) {
               int recoveredValue270 = ((java.lang.String)(recoveredValue268)).length();
               if (recoveredValue270 >= 4) {
                  java.lang.StringBuffer recoveredValue271 = ((java.lang.StringBuffer)(recoveredValue2)).append((java.lang.String)(recoveredValue267));
                  java.lang.String recoveredValue272 = ((java.lang.StringBuffer)(recoveredValue2)).toString();
                  int recoveredValue273 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue272), (int)(2));
                  byte recoveredValue274 = (byte)(recoveredValue273);
                  return (byte)(recoveredValue274);
               } else {
                  java.lang.StringBuffer recoveredValue276 = new java.lang.StringBuffer((java.lang.String)(recoveredValue267));
                  java.lang.String recoveredValue277 = "0";
                  java.lang.StringBuffer recoveredValue278 = ((java.lang.StringBuffer)(recoveredValue276)).insert((int)(0), (java.lang.String)(recoveredValue277));
                  java.lang.String recoveredValue279 = ((java.lang.StringBuffer)(recoveredValue278)).toString();
                  java.lang.String recoveredValue280 = recoveredValue279;
                  java.lang.String recoveredValue281 = (java.lang.String)(recoveredValue280);
                  java.lang.String recoveredValue282 = (java.lang.String)(recoveredValue279);
                  recoveredValue267 = recoveredValue281;
                  recoveredValue268 = recoveredValue282;
                  continue looprecoveredValue269;
               }
            }
            }
         }
      }
   }
}
