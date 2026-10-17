package com.spire.presentation.packages;

public class sprbnd implements spruc {
   private int spr_u00B6_;
   private sprnld spr_u201C_;
   private byte[] spr_u2018_;
   private sprnld spr_u2020_;
   private sprmf spr_u2026_;
   private sprff spr_u203C_;
   private byte[] spr_u201D_;
   private int spr_u2031_;

   public sprbnd(sprff sprff, int i) {
      this(sprff, i, null);
   }

   @Override
   public void spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt sprt) {
      this.spr_u2504_/* $VF was: spr┄ */();
      if (!(sprt instanceof sprnld) && !(sprt instanceof sprnjd)) {
         throw new IllegalArgumentException(
            sprmuea.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "f\u0002d\u0002{\u00106\u000ec\u0010bCt\u00066\u0002xC\u007f\re\u0017w\ru\u00066\fpC]\u0006o3w\u0011w\u000es\u0017s\u00116\fdCF\u0002d\u0002{\u0006b\u0006d\u0010A\nb\u000b_5"
            )
         );
      }

      sprnld sprnldx;
      sprnld sprnldx__local29_14;
      byte[] abyte;
      sprt sprtx;
      if ((abyte = (sprt instanceof sprnld ? (sprnldx__local29_14 = (sprnld)sprt) : (sprnld)((sprnjd)sprt).spr_u25D1_/* $VF was: spr◑ */()).spr_u2447_/* $VF was: spr⑇ */()).length
         == 16) {
         sprnldx__local29_14 = new sprnld(abyte, 0, 8);
         sprtx = sprt;
         this.spr_u2020_ = new sprnld(abyte, 8, 8);
         this.spr_u201C_ = sprnldx__local29_14;
      } else {
         if (abyte.length != 24) {
            throw new IllegalArgumentException(sprple.spr_u2156__u201C_/* $VF was: spr⅖“ */("NI|\fhYvX%N`\f`EqD`^%\u001d4\u001e%Cw\f4\u001a=\fgEq\fiCkK"));
         }

         sprnldx__local29_14 = new sprnld(abyte, 0, 8);
         sprtx = sprt;
         this.spr_u2020_ = new sprnld(abyte, 8, 8);
         this.spr_u201C_ = new sprnld(abyte, 16, 8);
      }

      if (sprtx instanceof sprnjd) {
         this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */(true, new sprnjd(sprnldx__local29_14, ((sprnjd)sprt).spr_u252A_/* $VF was: spr┪ */()));
      } else {
         this.spr_u203C_.spr_u2510_/* $VF was: spr┐ */(true, sprnldx__local29_14);
      }
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u00B6_;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      int j = this.spr_u203C_.spr_u257C_/* $VF was: spr╼ */();
      if (this.spr_u2026_ == null) {
         for (sprbnd sprbnd = this; sprbnd.spr_u2031_ < j; this.spr_u2031_++) {
            sprbnd = this;
            this.spr_u201D_[this.spr_u2031_] = 0;
         }
      } else {
         if (this.spr_u2031_ == j) {
            this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201D_, 0, this.spr_u2018_, 0);
            this.spr_u2031_ = 0;
         }

         this.spr_u2026_.spr_u253B__uFEFF__u2014_/* $VF was: spr┻﻿— */(this.spr_u201D_, this.spr_u2031_);
      }

      this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201D_, 0, this.spr_u2018_, 0);
      sprbfd sprbfd = new sprbfd();
      sprbfd.spr_u2510_/* $VF was: spr┐ */(false, this.spr_u2020_);
      sprbfd.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, this.spr_u2018_, 0);
      sprbfd.spr_u2510_/* $VF was: spr┐ */(true, this.spr_u201C_);
      sprbfd.spr_u2543_/* $VF was: spr╃ */(this.spr_u2018_, 0, this.spr_u2018_, 0);
      System.arraycopy(this.spr_u2018_, 0, abyte, i, this.spr_u00B6_);
      this.spr_u2504_/* $VF was: spr┄ */();
      return this.spr_u00B6_;
   }

   public sprbnd(sprff sprff, sprmf sprmf) {
      this(sprff, sprff.spr_u257C_/* $VF was: spr╼ */() * 8, sprmf);
   }

   public sprbnd(sprff sprff, int i, sprmf sprmf) {
      if (i % 8 != 0) {
         throw new IllegalArgumentException(sprmuea.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\"UCe\nl\u00066\u000ec\u0010bCt\u00066\u000ec\u000fb\nf\u000fsCy\u00056["));
      }

      if (!(sprff instanceof sprbfd)) {
         throw new IllegalArgumentException(sprple.spr_u2156__u201C_/* $VF was: spr⅖“ */("fEuD`^%Ap_q\fgI%Ek_qMkO`\fjJ%h@\u007f@BbEkI"));
      }

      this.spr_u203C_ = new sprgnd(sprff);
      this.spr_u2026_ = sprmf;
      this.spr_u00B6_ = i / 8;
      byte[] abyte1 = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag1 = true;
      this.spr_u2018_ = abyte1;
      byte[] abyte = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      this.spr_u2031_ = 0;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprmuea.spr_u2156__u201C_/* $VF was: spr⅖“ */("*E,/T/TW\u000fqP");
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int i;
      for (int j = i = 0; j < this.spr_u201D_.length; j = i) {
         this.spr_u201D_[i++] = 0;
      }

      this.spr_u2031_ = 0;
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
   }

   public sprbnd(sprff sprff) {
      this(sprff, sprff.spr_u257C_/* $VF was: spr╼ */() * 8, null);
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (j < 0) {
         throw new IllegalArgumentException(sprple.spr_u2156__u201C_/* $VF was: spr⅖“ */("odB\"X%DdZ`\fd\fkIbMqEsI%Ek\\pX%@`BbXm\r"));
      }

      int k = this.spr_u203C_.spr_u257C_/* $VF was: spr╼ */();
      int l = 0;
      int i1 = k - this.spr_u2031_;
      if (j > i1) {
         System.arraycopy(abyte, i, this.spr_u201D_, this.spr_u2031_, i1);
         l += this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201D_, 0, this.spr_u2018_, 0);
         this.spr_u2031_ = 0;
         j -= i1;
         i += i1;

         for (int j1 = j; j1 > k; j1 = j) {
            l += this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(abyte, i, this.spr_u2018_, 0);
            j -= k;
            i += k;
         }
      }

      System.arraycopy(abyte, i, this.spr_u201D_, this.spr_u2031_, j);
      this.spr_u2031_ += j;
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      if (this.spr_u2031_ == this.spr_u201D_.length) {
         this.spr_u203C_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201D_, 0, this.spr_u2018_, 0);
         this.spr_u2031_ = 0;
      }

      this.spr_u201D_[this.spr_u2031_++] = (byte)i;
   }
}
