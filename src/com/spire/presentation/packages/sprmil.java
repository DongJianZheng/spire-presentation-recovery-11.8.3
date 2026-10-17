package com.spire.presentation.packages;


import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprhel;
import com.spire.presentation.packages.sprhx;
import com.spire.presentation.packages.spriil;
import com.spire.presentation.packages.sprikl;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprtco;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprybl;
public class sprmil extends sprikl {
   private static final int spr_u00AC_ = 16;
   private static final int spr_uFE3B_ = 19;
   private int spr_u203B_;
   private static final int spr_u00A7_ = 3;
   private int spr_u2046_;
   private int spr_u2122_;
   private static final int spr_u2021_ = 9;
   private int[] spr_u2022_;
   private static final int spr_u00AE_ = 11;
   private static final int spr_u00A9_ = 5;
   private int spr_u2019_;
   private static final int spr_u00B6_ = 3;
   private static final int spr_u201C_ = 9;
   private static final int spr_u2018_ = 15;
   private static final int spr_u2020_ = 11;
   private static final int spr_u2026_ = 7;
   private int spr_u203C_;
   private static final int spr_u201D_ = 13;
   private static final int spr_u2031_ = 3;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int j = 0;
      super.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u203C_ = 1732584193;
      this.spr_u203B_ = -271733879;
      this.spr_u2019_ = -1732584194;
      this.spr_u2122_ = 271733878;
      this.spr_u2046_ = 0;

      for (int i = 0; j != this.spr_u2022_.length; j = i) {
         this.spr_u2022_[i++] = 0;
      }
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprtco.spr_u2156__u201C_/* $VF was: spr⅖“ */("6KO");
   }

   @Override
   public sprhx spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */() {
      return new sprmil(this);
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      this.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
      sprpxe.spr_u2581__u201D_/* $VF was: spr▁” */(this.spr_u203C_, abyte, i);
      sprpxe.spr_u2581__u201D_/* $VF was: spr▁” */(this.spr_u203B_, abyte, i + 4);
      sprpxe.spr_u2581__u201D_/* $VF was: spr▁” */(this.spr_u2019_, abyte, i + 8);
      sprpxe.spr_u2581__u201D_/* $VF was: spr▁” */(this.spr_u2122_, abyte, i + 12);
      this.spr_u2504_/* $VF was: spr┄ */();
      return 16;
   }

   @Override
   public void spr_u2588__u06E9_/* $VF was: spr█۩ */(byte[] abyte, int i) {
      this.spr_u2022_[this.spr_u2046_++] = sprpxe.spr_u2503__u201D_/* $VF was: spr┃” */(abyte, i);
      if (this.spr_u2046_ == 16) {
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }
   }

   @Override
   public void spr_u2588__uFE3C_/* $VF was: spr█︼ */() {
      int i = this.spr_u203C_;
      int j = this.spr_u203B_;
      int k = this.spr_u2019_;
      int l = this.spr_u2122_;
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(j, k, l) + this.spr_u2022_[0], 3);
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(i, j, k) + this.spr_u2022_[1], 7);
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(l, i, j) + this.spr_u2022_[2], 11);
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(k, l, i) + this.spr_u2022_[3], 19);
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(j, k, l) + this.spr_u2022_[4], 3);
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(i, j, k) + this.spr_u2022_[5], 7);
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(l, i, j) + this.spr_u2022_[6], 11);
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(k, l, i) + this.spr_u2022_[7], 19);
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(j, k, l) + this.spr_u2022_[8], 3);
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(i, j, k) + this.spr_u2022_[9], 7);
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(l, i, j) + this.spr_u2022_[10], 11);
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(k, l, i) + this.spr_u2022_[11], 19);
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(j, k, l) + this.spr_u2022_[12], 3);
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(i, j, k) + this.spr_u2022_[13], 7);
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(l, i, j) + this.spr_u2022_[14], 11);
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u244A__u06E9_/* $VF was: spr⑊۩ */(k, l, i) + this.spr_u2022_[15], 19);
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(j, k, l) + this.spr_u2022_[0] + 1518500249, 3);
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(i, j, k) + this.spr_u2022_[4] + 1518500249, 5);
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(l, i, j) + this.spr_u2022_[8] + 1518500249, 9);
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(k, l, i) + this.spr_u2022_[12] + 1518500249, 13);
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(j, k, l) + this.spr_u2022_[1] + 1518500249, 3);
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(i, j, k) + this.spr_u2022_[5] + 1518500249, 5);
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(l, i, j) + this.spr_u2022_[9] + 1518500249, 9);
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(k, l, i) + this.spr_u2022_[13] + 1518500249, 13);
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(j, k, l) + this.spr_u2022_[2] + 1518500249, 3);
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(i, j, k) + this.spr_u2022_[6] + 1518500249, 5);
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(l, i, j) + this.spr_u2022_[10] + 1518500249, 9);
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(k, l, i) + this.spr_u2022_[14] + 1518500249, 13);
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(j, k, l) + this.spr_u2022_[3] + 1518500249, 3);
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(i, j, k) + this.spr_u2022_[7] + 1518500249, 5);
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(l, i, j) + this.spr_u2022_[11] + 1518500249, 9);
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u2440__u21A1_/* $VF was: spr⑀↡ */(k, l, i) + this.spr_u2022_[15] + 1518500249, 13);
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(j, k, l) + this.spr_u2022_[0] + 1859775393, 3);
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(i, j, k) + this.spr_u2022_[8] + 1859775393, 9);
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(l, i, j) + this.spr_u2022_[4] + 1859775393, 11);
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(k, l, i) + this.spr_u2022_[12] + 1859775393, 15);
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(j, k, l) + this.spr_u2022_[2] + 1859775393, 3);
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(i, j, k) + this.spr_u2022_[10] + 1859775393, 9);
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(l, i, j) + this.spr_u2022_[6] + 1859775393, 11);
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(k, l, i) + this.spr_u2022_[14] + 1859775393, 15);
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(j, k, l) + this.spr_u2022_[1] + 1859775393, 3);
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(i, j, k) + this.spr_u2022_[9] + 1859775393, 9);
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(l, i, j) + this.spr_u2022_[5] + 1859775393, 11);
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(k, l, i) + this.spr_u2022_[13] + 1859775393, 15);
      i = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(i + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(j, k, l) + this.spr_u2022_[3] + 1859775393, 3);
      l = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(l + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(i, j, k) + this.spr_u2022_[11] + 1859775393, 9);
      k = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(k + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(l, i, j) + this.spr_u2022_[7] + 1859775393, 11);
      j = this.spr_u00AE__u2021_/* $VF was: spr®‡ */(j + this.spr_u233E__u06E9_/* $VF was: spr⌾۩ */(k, l, i) + this.spr_u2022_[15] + 1859775393, 15);
      this.spr_u203C_ += i;
      this.spr_u203B_ += j;
      this.spr_u2019_ += k;
      this.spr_u2122_ += l;
      this.spr_u2046_ = 0;

      int i1;
      for (int j1 = i1 = 0; j1 != this.spr_u2022_.length; j1 = i1) {
         this.spr_u2022_[i1++] = 0;
      }
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      return 16;
   }

   @Override
   public void spr_u224C__u00AC_/* $VF was: spr≌¬ */(sprhx sprhx) {
      sprmil sprmil = (sprmil)sprhx;
      this.spr_u25A8__u2449_/* $VF was: spr▨⑉ */(sprmil);
   }

   

   

   @Override
   public com.spire.presentation.packages.sprxq spr_u2013__u244A_() {
      com.spire.presentation.packages.spriil recoveredValue0 = ((com.spire.presentation.packages.sprikl)(this)).spr_u2020_;
      com.spire.presentation.packages.sprxq recoveredValue1 = com.spire.presentation.packages.sprhel.spr_u06E9__u244A_((com.spire.presentation.packages.sprgf)(this), (com.spire.presentation.packages.spriil)(recoveredValue0));
      return (com.spire.presentation.packages.sprxq)(recoveredValue1);
   }

   

   @Override
   public void spr_u233C__u06E9_/* $VF was: spr⌼۩ */(long i) {
      if (this.spr_u2046_ > 14) {
         this.spr_u2588__uFE3C_/* $VF was: spr█︼ */();
      }

      this.spr_u2022_[14] = (int)(i & -1L);
      this.spr_u2022_[15] = (int)(i >>> 32);
   }

   
       private /* synthetic */ int spr_u244A__u06E9_(int arg0, int arg1, int arg2) {
           return arg0 & arg1 | ~arg0 & arg2;
       }

   
       private /* synthetic */ int spr_u2440__u21A1_(int arg0, int arg1, int arg2) {
           return arg0 & arg1 | arg0 & arg2 | arg1 & arg2;
       }

   
       private /* synthetic */ int spr_u233E__u06E9_(int arg0, int arg1, int arg2) {
           return arg0 ^ arg1 ^ arg2;
       }

   
       private /* synthetic */ int spr_u00AE__u2021_(int arg0, int arg1) {
           return arg0 << arg1 | arg0 >>> 32 - arg1;
       }

   private /* synthetic */ void spr_u25A8__u2449_(sprmil arg0) {
        sprmil sprmil2 = arg0;
        sprmil sprmil3 = this;
        sprmil sprmil4 = arg0;
        super.spr_u250A__u2449_((sprikl)arg0);
        this.spr_u203C_ = sprmil4.spr_u203C_;
        sprmil3.spr_u203B_ = sprmil4.spr_u203B_;
        sprmil3.spr_u2019_ = arg0.spr_u2019_;
        this.spr_u2122_ = sprmil2.spr_u2122_;
        System.arraycopy(sprmil2.spr_u2022_, 0, this.spr_u2022_, 0, arg0.spr_u2022_.length);
        this.spr_u2046_ = arg0.spr_u2046_;
    }


   public sprmil() {
      com.spire.presentation.packages.spriil recoveredValue0 = com.spire.presentation.packages.spriil.spr_u2020_;
      this((com.spire.presentation.packages.spriil)(recoveredValue0));
      return;
   }

   public sprmil(com.spire.presentation.packages.sprmil arg0) {
      com.spire.presentation.packages.spriil recoveredValue0 = ((com.spire.presentation.packages.sprikl)(arg0)).spr_u2020_;
      super((com.spire.presentation.packages.spriil)(recoveredValue0));
      int[] recoveredValue1 = new int[16];
      this.spr_u2022_ = recoveredValue1;
      com.spire.presentation.packages.spriil recoveredValue2 = ((com.spire.presentation.packages.sprikl)(this)).spr_u2020_;
      com.spire.presentation.packages.sprxq recoveredValue3 = com.spire.presentation.packages.sprhel.spr_u2546__u2449_((com.spire.presentation.packages.sprgf)(this), (int)(64), (com.spire.presentation.packages.spriil)(recoveredValue2));
      com.spire.presentation.packages.sprybl.spr_u322C__u20DD__u246B_((com.spire.presentation.packages.sprxq)(recoveredValue3));
      this.spr_u25A8__u2449_((com.spire.presentation.packages.sprmil)(arg0));
      return;
   }

   public sprmil(com.spire.presentation.packages.spriil arg0) {
      super((com.spire.presentation.packages.spriil)(arg0));
      int[] recoveredValue0 = new int[16];
      this.spr_u2022_ = recoveredValue0;
      com.spire.presentation.packages.sprxq recoveredValue1 = com.spire.presentation.packages.sprhel.spr_u2546__u2449_((com.spire.presentation.packages.sprgf)(this), (int)(64), (com.spire.presentation.packages.spriil)(arg0));
      com.spire.presentation.packages.sprybl.spr_u322C__u20DD__u246B_((com.spire.presentation.packages.sprxq)(recoveredValue1));
      ((com.spire.presentation.packages.sprmil)(this)).spr_u2504_();
      return;
   }
}
