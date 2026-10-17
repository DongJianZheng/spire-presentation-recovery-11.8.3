package com.spire.presentation.packages;


import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprhel;
import com.spire.presentation.packages.spriil;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sprljaa;
import com.spire.presentation.packages.sproel;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprrgl;
import com.spire.presentation.packages.sprud;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprybl;
import com.spire.presentation.packages.spryky;
public class sprcjl implements sprud, sprgf {
   private final spriil spr_u2022_;
   private final sproel spr_u00AE_;
   private int spr_u00A9_;
   private int spr_u2019_;
   private static final byte[] spr_u00B6_ = sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(sprljaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("3U\u0011U\u000fX\u0006X+U\u0010\\"));
   private final int spr_u201C_;
   private final int spr_u2018_;
   private final byte[] spr_u2020_;
   private final byte[] spr_u2026_;
   private final sproel spr_u203C_;
   private final int spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder()
         .insert(0, spryky.spr_u2156__u201C_/* $VF was: spr⅖“ */("-3\u000f3\u0011>\u0018>53\u000e:"))
         .append(this.spr_u203C_.spr_u2589_/* $VF was: spr▉ */().substring(6))
         .toString();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
      sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u2026_);
      byte[] abyte = sprrgl.spr_u25CF__u2449_/* $VF was: spr●⑉ */(this.spr_u2018_);
      this.spr_u203C_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      this.spr_u00A9_ = this.spr_u2019_ = 0;
      this.spr_u2031_ = true;
   }

   public sprcjl(int i, byte[] abyte, int j, int k, spriil spriil) {
      this.spr_u203C_ = new sproel(i, spr_u00B6_, abyte);
      byte[] abyte3 = new byte[0];
      boolean flag2 = true;
      byte[] abyte4 = new byte[0];
      boolean flag3 = true;
      this.spr_u00AE_ = new sproel(i, abyte3, abyte4);
      this.spr_u201D_ = i;
      this.spr_u2018_ = j;
      this.spr_u201C_ = (k + 7) / 8;
      byte[] abyte2 = new byte[j];
      boolean flag1 = true;
      this.spr_u2026_ = abyte2;
      byte[] abyte1 = new byte[i * 2 / 8];
      boolean flag = true;
      this.spr_u2020_ = abyte1;
      this.spr_u2022_ = spriil;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprhel.spr_u2546__u2449_/* $VF was: spr╆⑉ */(this, i, spriil));
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   public sprcjl(int i, byte[] abyte, int j, int k) {
      this(i, abyte, j, k, spriil.spr_u2020_);
   }

   public sprcjl(sprcjl sprcjl) {
      this.spr_u203C_ = new sproel(sprcjl.spr_u203C_);
      this.spr_u00AE_ = new sproel(sprcjl.spr_u00AE_);
      this.spr_u201D_ = sprcjl.spr_u201D_;
      this.spr_u2018_ = sprcjl.spr_u2018_;
      this.spr_u201C_ = sprcjl.spr_u201C_;
      this.spr_u2026_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(sprcjl.spr_u2026_);
      this.spr_u2020_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(sprcjl.spr_u2020_);
      this.spr_u2022_ = sprcjl.spr_u2022_;
      this.spr_u2031_ = sprcjl.spr_u2031_;
      this.spr_u2019_ = sprcjl.spr_u2019_;
      this.spr_u00A9_ = sprcjl.spr_u00A9_;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprhel.spr_u2546__u2449_/* $VF was: spr╆⑉ */(this, this.spr_u201D_, this.spr_u2022_));
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws sprddl, IllegalStateException {
      if (this.spr_u2031_) {
         this.spr_u2511__u244A_/* $VF was: spr┑⑊ */(this.spr_u201C_);
      }

      int j = this.spr_u203C_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte, i, this.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */());
      this.spr_u2504_/* $VF was: spr┄ */();
      return j;
   }

   public sprcjl(int i, byte[] abyte, int j) {
      this(i, abyte, j, i * 2, spriil.spr_u2020_);
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return this.spr_u201C_;
   }

   @Override
   public int spr_u2511__u2013_/* $VF was: spr┑– */(byte[] abyte, int i, int j) {
      if (this.spr_u2031_) {
         this.spr_u2511__u244A_/* $VF was: spr┑⑊ */(0);
      }

      return this.spr_u203C_.spr_u2511__u2013_/* $VF was: spr┑– */(abyte, i, j);
   }

   @Override
   public int spr_u2543__u2013_/* $VF was: spr╃– */(byte[] abyte, int i, int j) {
      if (this.spr_u2031_) {
         this.spr_u2511__u244A_/* $VF was: spr┑⑊ */(this.spr_u201C_);
      }

      int k = this.spr_u203C_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte, i, j);
      this.spr_u2504_/* $VF was: spr┄ */();
      return k;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) throws IllegalStateException {
      this.spr_u2026_[this.spr_u00A9_++] = (byte)i;
      if (this.spr_u00A9_ == this.spr_u2026_.length) {
         this.spr_u2500__u2449_/* $VF was: spr─⑉ */();
      }
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) throws sprddl, IllegalStateException {
      j = Math.max(0, j);
      int k = 0;
      if (this.spr_u00A9_ != 0) {
         for (int j1 = k; j1 < j && this.spr_u00A9_ != this.spr_u2026_.length; j1 = k) {
            byte[] abyte1 = this.spr_u2026_;
            int k1 = this.spr_u00A9_++;
            int i2 = i + k;
            k++;
            abyte1[k1] = abyte[i2];
         }

         if (this.spr_u00A9_ == this.spr_u2026_.length) {
            this.spr_u2500__u2449_/* $VF was: spr─⑉ */();
         }
      }

      if (k < j) {
         for (int l = j; l - k >= this.spr_u2018_; l = j) {
            this.spr_u232C__u2449_/* $VF was: spr⌬⑉ */(abyte, i + k, this.spr_u2018_);
            k += this.spr_u2018_;
         }
      }

      for (int i1 = k; i1 < j; i1 = k) {
         int l1 = i + k;
         k++;
         this.spr_u244A_/* $VF was: spr⑊ */(abyte[l1]);
      }
   }

   @Override
   public int spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */() {
      return this.spr_u203C_.spr_u258D__uFEFF__u2014_/* $VF was: spr▍﻿— */();
   }

   private void spr_u2511__u244A_(int arg0) {
      if (this.spr_u00A9_ != 0) {
         this.spr_u2500__u2449_();
      }

      byte[] var2 = sprrgl.spr_u2535__u244A_((long)this.spr_u2019_);
      byte[] var3 = sprrgl.spr_u2535__u244A_((long)(arg0 * 8));
      this.spr_u203C_.spr_u2449_(var2, 0, var2.length);
      this.spr_u203C_.spr_u2449_(var3, 0, var3.length);
      this.spr_u2031_ = false;
   }

   private void spr_u2500__u2449_() {
      this.spr_u232C__u2449_(this.spr_u2026_, 0, this.spr_u00A9_);
      this.spr_u00A9_ = 0;
   }

   private /* synthetic */ void spr_u232C__u2449_(byte[] arg0, int arg1, int arg2) {
        sprcjl sprcjl2 = this;
        sprcjl2.spr_u00AE_.spr_u2449_(arg0, arg1, arg2);
        sprcjl2.spr_u00AE_.spr_u2543__u2013_(this.spr_u2020_, 0, this.spr_u2020_.length);
        sprcjl sprcjl3 = this;
        sprcjl3.spr_u203C_.spr_u2449_(sprcjl3.spr_u2020_, 0, this.spr_u2020_.length);
        ++this.spr_u2019_;
    }
}
