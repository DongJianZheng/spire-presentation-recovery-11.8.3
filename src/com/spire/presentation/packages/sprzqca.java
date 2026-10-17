package com.spire.presentation.packages;

public final class sprzqca {
   public byte[] spr_u2046_;
   public int spr_u2122_;
   public sprixca spr_u2021_;
   public long spr_u2022_;
   public long spr_u00AE_;
   public int spr_u00A9_;
   public String spr_u2019_;
   public int spr_u00B6_;
   public sprgwca spr_u201C_;
   public int spr_u2018_ = 6;
   public int spr_u2020_;
   public int spr_u2026_;
   public byte[] spr_u203C_;
   public int spr_u201D_ = 15;
   public long spr_u2031_;

   public int spr_u258B__u2503_/* $VF was: spr▋┃ */(int i, int j, boolean k) {
      this.spr_u2018_ = i;
      this.spr_u201D_ = j;
      return this.spr_u2522__u2159_/* $VF was: spr┢⅙ */((boolean)k);
   }

   public int spr_u2538__u2503_/* $VF was: spr┸┃ */(int i, boolean j) {
      this.spr_u201D_ = i;
      if (this.spr_u2021_ != null) {
         throw new sprurca(
            sprgoha.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "w\u000e[AC\u0000WA@\u000eZAM\u0000B\r\u000e(@\bZ\bO\rG\u001bK(@\u0007B\u0000Z\u0004\u0006H\u000e\u0000H\u0015K\u0013\u000e\u0002O\rB\b@\u0006\u000e(@\bZ\bO\rG\u001bK%K\u0007B\u0000Z\u0004\u0006H\u0000"
            )
         );
      }

      this.spr_u201C_ = new sprgwca((boolean)j);
      return this.spr_u201C_.spr_uFE34__u2159_/* $VF was: spr︴⅙ */(this, i);
   }

   public int spr_u2504__u2503_/* $VF was: spr┄┃ */() {
      return (int)(this.spr_u2031_ & 4294967295L);
   }

   public sprzqca(int i) {
      this.spr_u00A9_ = 0;
      if (i == 0) {
         if (this.spr_u2582__u2503_/* $VF was: spr▂┃ */() != 0) {
            throw new sprurca(sprqbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\tc\u0006b\u001c-\u0001c\u0001y\u0001l\u0004d\u0012hHk\u0007\u007fHi\rk\u0004l\u001chF"));
         }
      } else {
         if (i != 1) {
            throw new sprurca(sprqbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("!c\u001el\u0004d\f-2a\u0001o;y\u001ah\t`.a\t{\u0007\u007fF"));
         }

         if (this.spr_u2530__u2503_/* $VF was: spr┰┃ */() != 0) {
            throw new sprurca(
               sprgoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"O\u000f@\u000eZAG\u000fG\u0015G\u0000B\bT\u0004\u000e\u0007A\u0013\u000e\b@\u0007B\u0000Z\u0004\u0000")
            );
         }
      }
   }

   public int spr_u2582__u2503_/* $VF was: spr▂┃ */() {
      return this.spr_u2522__u2159_/* $VF was: spr┢⅙ */(true);
   }

   public int spr_u222B__u2504_/* $VF was: spr∫┄ */() {
      if (this.spr_u2021_ == null) {
         throw new sprurca(sprgoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u000e\u000e%K\u0007B\u0000Z\u0004\u000e2Z\u0000Z\u0004\u000f"));
      }

      this.spr_u2021_ = null;
      return 0;
   }

   public int spr_u2505__u2503_/* $VF was: spr┅┃ */(int i) {
      this.spr_u201D_ = i;
      return this.spr_u2538__u2503_/* $VF was: spr┸┃ */(i, true);
   }

   public void spr_u2516__u2503_/* $VF was: spr┖┃ */() {
      if (this.spr_u2021_ == null) {
         throw new sprurca(sprqbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("&bHI\rk\u0004l\u001chH^\u001cl\u001chI"));
      }

      this.spr_u2021_.spr_u2504_/* $VF was: spr┄ */();
   }

   public int spr_u215F__u2503_/* $VF was: spr⅟┃ */(int i) {
      this.spr_u2018_ = i;
      return this.spr_u2522__u2159_/* $VF was: spr┢⅙ */(true);
   }

   public int spr_u2538__u2158_/* $VF was: spr┸⅘ */(byte[] abyte, int i, int j) {
      int k = this.spr_u2020_;
      if (this.spr_u2020_ > j) {
         k = j;
      }

      if (k == 0) {
         return 0;
      }

      this.spr_u2020_ -= k;
      if (this.spr_u2021_.spr_u2587__u2505_/* $VF was: spr▇┅ */()) {
         this.spr_u2031_ = sprqvca.spr_u222C__u2505_/* $VF was: spr∬┅ */(this.spr_u2031_, this.spr_u203C_, this.spr_u2122_, k);
      }

      System.arraycopy(this.spr_u203C_, this.spr_u2122_, abyte, i, k);
      this.spr_u2122_ += k;
      this.spr_u2022_ += k;
      return k;
   }

   public int spr_u2588__u2503_/* $VF was: spr█┃ */(int i) {
      if (this.spr_u2021_ == null) {
         throw new sprurca(sprgoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u000e\u000e%K\u0007B\u0000Z\u0004\u000e2Z\u0000Z\u0004\u000f"));
      } else {
         return this.spr_u2021_.spr_u2588__u2503_/* $VF was: spr█┃ */(i);
      }
   }

   public int spr_u251A__u2503_/* $VF was: spr┚┃ */(int i, boolean j) {
      this.spr_u2018_ = i;
      return this.spr_u2522__u2159_/* $VF was: spr┢⅙ */((boolean)j);
   }

   public int spr_u215C__u2503_/* $VF was: spr⅜┃ */(boolean i) {
      return this.spr_u2538__u2503_/* $VF was: spr┸┃ */(this.spr_u201D_, (boolean)i);
   }

   public sprzqca() {
      this.spr_u00A9_ = 0;
   }

   public int spr_u244A__u2503_/* $VF was: spr⑊┃ */(byte[] abyte) {
      if (this.spr_u201C_ != null) {
         return this.spr_u201C_.spr_u244A__u2503_/* $VF was: spr⑊┃ */(abyte);
      } else if (this.spr_u2021_ != null) {
         return this.spr_u2021_.spr_u244A__u2503_/* $VF was: spr⑊┃ */(abyte);
      } else {
         throw new sprurca(sprqbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u0007-!c\u000ea\ty\r-\u0007\u007fHI\rk\u0004l\u001chH~\u001cl\u001chI"));
      }
   }

   public void spr_u2550__u2159_/* $VF was: spr═⅙ */() {
      int i = this.spr_u2021_.spr_u2508_;
      if (this.spr_u2021_.spr_u2508_ > this.spr_u00B6_) {
         i = this.spr_u00B6_;
      }

      if (i != 0) {
         if (this.spr_u2021_.spr_u2447_.length > this.spr_u2021_.spr_u224B_
            && this.spr_u2046_.length > this.spr_u2026_
            && this.spr_u2021_.spr_u2447_.length >= this.spr_u2021_.spr_u224B_ + i
            && this.spr_u2046_.length >= this.spr_u2026_ + i) {
            System.arraycopy(this.spr_u2021_.spr_u2447_, this.spr_u2021_.spr_u224B_, this.spr_u2046_, this.spr_u2026_, i);
            this.spr_u2026_ += i;
            this.spr_u2021_.spr_u224B_ += i;
            this.spr_u00AE_ += i;
            this.spr_u00B6_ -= i;
            this.spr_u2021_.spr_u2508_ -= i;
            if (this.spr_u2021_.spr_u2508_ == 0) {
               this.spr_u2021_.spr_u224B_ = 0;
            }
         } else {
            String s = sprgoha.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "g\u000fX\u0000B\bJA}\u0015O\u0015KO\u000eI^\u0004@\u0005G\u000fIOb\u0004@\u0006Z\t\u0013\u001a\u001e\u001c\u0002A^\u0004@\u0005G\u000fI\"A\u0014@\u0015\u0013\u001a\u001f\u001c\u0007"
            );
            Object[] aobject = new Object[2];
            boolean flag = true;
            aobject[0] = this.spr_u2021_.spr_u2447_.length;
            aobject[1] = this.spr_u2021_.spr_u2508_;
            throw new sprurca(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }
      }
   }

   public int spr_u2522__u2503_/* $VF was: spr┢┃ */(int i, int j) {
      this.spr_u2018_ = i;
      this.spr_u201D_ = j;
      return this.spr_u2522__u2159_/* $VF was: spr┢⅙ */(true);
   }

   public int spr_u2526__u2504_/* $VF was: spr┦┄ */() {
      if (this.spr_u201C_ == null) {
         throw new sprurca(sprgoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u000e\u000e(@\u0007B\u0000Z\u0004\u000e2Z\u0000Z\u0004\u000f"));
      }

      int i = this.spr_u201C_.spr_u2502__u00AE_/* $VF was: spr│® */();
      this.spr_u201C_ = null;
      return i;
   }

   public int spr_u2545__u2503_/* $VF was: spr╅┃ */(int i, int j) {
      if (this.spr_u2021_ == null) {
         throw new sprurca(sprqbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("&bHI\rk\u0004l\u001chH^\u001cl\u001chI"));
      } else {
         return this.spr_u2021_.spr_u222E__u2505_/* $VF was: spr∮┅ */(i, j);
      }
   }

   public int spr_u2530__u2503_/* $VF was: spr┰┃ */() {
      return this.spr_u2505__u2503_/* $VF was: spr┅┃ */(this.spr_u201D_);
   }

   public int spr_u2583__u2503_/* $VF was: spr▃┃ */() {
      if (this.spr_u201C_ == null) {
         throw new sprurca(sprgoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u000e\u000e(@\u0007B\u0000Z\u0004\u000e2Z\u0000Z\u0004\u000f"));
      } else {
         return this.spr_u201C_.spr_u00AC__u2505_/* $VF was: spr¬┅ */();
      }
   }

   public int spr_u322C__u20DD__u2503_/* $VF was: spr㈬⃝┃ */(int i) {
      if (this.spr_u201C_ == null) {
         throw new sprurca(sprqbb.spr_u2156__u201C_/* $VF was: spr⅖“ */("&bHD\u0006k\u0004l\u001chH^\u001cl\u001chI"));
      } else {
         return this.spr_u201C_.spr_u322C__u20DD__u2503_/* $VF was: spr㈬⃝┃ */(i);
      }
   }

   private int spr_u2522__u2159_(boolean arg0) {
      if (this.spr_u201C_ != null) {
         throw new sprurca(sprqbb.spr_u2156__u201C_("1b\u001d-\u0005l\u0011-\u0006b\u001c-\u000bl\u0004aHD\u0006d\u001cd\ta\u0001w\rI\rk\u0004l\u001ch@$Hl\u000ey\r\u007fHn\ta\u0004d\u0006jHD\u0006d\u001cd\ta\u0001w\rD\u0006k\u0004l\u001ch@$F"));
      } else {
         this.spr_u2021_ = new sprixca();
         this.spr_u2021_.spr_u2595__u2505_((boolean)arg0);
         return this.spr_u2021_.spr_u2555__u2159_(this, this.spr_u2018_, this.spr_u201D_, this.spr_u00A9_);
      }
   }
}
