package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcmd;
import com.spire.presentation.packages.spreid;
import com.spire.presentation.packages.sprff;
import com.spire.presentation.packages.sprjkd;
import com.spire.presentation.packages.sprmky;
import com.spire.presentation.packages.sprnjd;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprpj;
import com.spire.presentation.packages.sprpjd;
import com.spire.presentation.packages.sprqfd;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.spruc;
import com.spire.presentation.packages.sprvsz;
import com.spire.presentation.packages.sprxfd;
import com.spire.presentation.packages.sprzra;
public class sprsld implements sprpj {
   private byte[] spr_u2046_;
   private static final byte spr_u2122_ = 1;
   private byte[] spr_u2021_;
   private static final byte spr_u2022_ = 2;
   private int spr_u00AE_;
   private boolean spr_u00A9_;
   private int spr_u2019_;
   private static final byte spr_u00B6_ = 0;
   private byte[] spr_u201C_;
   private byte[] spr_u2018_;
   private sprcmd spr_u2020_;
   private int spr_u2026_;
   private boolean spr_u203C_;
   private byte[] spr_u201D_;
   private spruc spr_u2031_;

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      int j = i + this.spr_u00AE_;
      if (this.spr_u00A9_) {
         return j + this.spr_u2026_;
      } else {
         return j < this.spr_u2026_ ? 0 : j - this.spr_u2026_;
      }
   }

   public sprsld(sprff sprff) {
      this.spr_u2019_ = sprff.spr_u257C_/* $VF was: spr╼ */();
      this.spr_u2031_ = new sprqfd(sprff);
      byte[] abyte2 = new byte[this.spr_u2019_];
      boolean flag2 = true;
      this.spr_u2018_ = abyte2;
      byte[] abyte1 = new byte[this.spr_u2031_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag1 = true;
      this.spr_u201C_ = abyte1;
      byte[] abyte = new byte[this.spr_u2031_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag = true;
      this.spr_u2021_ = abyte;
      this.spr_u2020_ = new sprcmd(sprff);
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      byte[] abyte1 = new byte[this.spr_u2026_];
      boolean flag = true;
      byte[] abyte = abyte1;
      System.arraycopy(this.spr_u2018_, 0, abyte, 0, this.spr_u2026_);
      return abyte;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) throws IllegalArgumentException {
      this.spr_u00A9_ = (boolean)i;
      byte[] abyte;
      sprt sprtx;
      sprsld sprsld;
      if (sprt instanceof sprxfd) {
         sprxfd sprxfd;
         abyte = (sprxfd = (sprxfd)sprt).spr_u2587__u2013_/* $VF was: spr▇– */();
         this.spr_u2046_ = sprxfd.spr_u232C__uFE3C_/* $VF was: spr⌬︼ */();
         this.spr_u2026_ = sprxfd.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() / 8;
         sprtx = sprxfd.spr_u2447_/* $VF was: spr⑇ */();
         sprsld = this;
      } else {
         if (!(sprt instanceof sprnjd)) {
            throw new IllegalArgumentException(sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ca\\nFfN/ZnXnGj^jX|\n\u007fK|YjN/^`\nJkW"));
         }

         sprnjd sprnjdx;
         sprnjd sprnjdx__local73_17 = sprnjdx = (sprnjd)sprt;
         abyte = sprnjdx__local73_17.spr_u252A_/* $VF was: spr┪ */();
         this.spr_u2046_ = null;
         this.spr_u2026_ = this.spr_u2031_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() / 2;
         sprtx = sprnjdx__local73_17.spr_u25D1_/* $VF was: spr◑ */();
         sprsld = this;
      }

      byte[] abyte2 = new byte[i ? this.spr_u2019_ : this.spr_u2019_ + this.spr_u2026_];
      boolean flag = true;
      sprsld.spr_u201D_ = abyte2;
      byte[] abyte3 = new byte[this.spr_u2019_];
      boolean flag1 = true;
      byte[] abyte1 = abyte3;
      this.spr_u2031_.spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprtx);
      abyte1[this.spr_u2019_ - 1] = 0;
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, this.spr_u2019_);
      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(this.spr_u2021_, 0);
      boolean flag2 = true;
      this.spr_u2020_.spr_u2510_/* $VF was: spr┐ */(true, new sprnjd(null, this.spr_u2021_));
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprjkd {
      this.spr_u2584__uFE3C_/* $VF was: spr▄︼ */();
      return this.spr_u25A6__uFE3C_/* $VF was: spr▦︼ */((byte)i, abyte, j);
   }

   @Override
   public void spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(byte[] abyte, int i, int j) {
      if (this.spr_u203C_) {
         throw new IllegalStateException(
            sprmky.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "z9\u007fX_\u0019O\u0019\u001b\u001bZ\u0016U\u0017OXY\u001d\u001b\u0019_\u001c^\u001c\u001b\u0019]\f^\n\u001b\u001dU\u001bI\u0001K\fR\u0017UW_\u001dX\nB\bO\u0011T\u0016\u001b\bI\u0017X\u001dH\u000bR\u0016\\XS\u0019HXY\u001d\\\rUV"
            )
         );
      }

      this.spr_u2031_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public void spr_u2555_/* $VF was: spr╕ */(byte i) {
      if (this.spr_u203C_) {
         throw new IllegalStateException(
            sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("kNn/Nn^n\nlKaD`^/Hj\nnNkOk\nnL{O}\njDlXvZ{C`D NjI}C\u007f^fEa\n\u007fX`IjY|CaM/BnY/HjMzD!")
         );
      }

      this.spr_u2031_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2020_.spr_u257C_/* $VF was: spr╼ */();
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder()
         .insert(0, this.spr_u2020_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u2589_/* $VF was: spr▉ */())
         .append(sprmky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014=z "))
         .toString();
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      int j = i + this.spr_u00AE_;
      if (!this.spr_u00A9_) {
         if (j < this.spr_u2026_) {
            return 0;
         }

         j -= this.spr_u2026_;
      }

      return j - j % this.spr_u2019_;
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprjkd {
      this.spr_u2584__uFE3C_/* $VF was: spr▄︼ */();
      if (abyte.length < i + j) {
         throw new sprjkd(sprmky.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u0016K\rOXY\r]\u001e^\n\u001b\fT\u0017\u001b\u000bS\u0017I\f"));
      }

      int l = 0;

      int i1;
      for (int j1 = i1 = 0; j1 != j; j1 = i1) {
         byte b0 = abyte[i + i1];
         int k1 = k + l;
         i1++;
         l += this.spr_u25A6__uFE3C_/* $VF was: spr▦︼ */(b0, abyte1, k1);
      }

      return l;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_uFEFF__u2014__u06E9_/* $VF was: spr﻿—۩ */(true);
   }

   @Override
   public int spr_u257E_(byte[] arg0, int arg1) throws java.lang.IllegalStateException, com.spire.presentation.packages.sprpjd {
      this.spr_u2584__uFE3C_();
      int recoveredValue0 = ((com.spire.presentation.packages.sprsld)(this)).spr_u00AE_;
      int recoveredValue1 = recoveredValue0;
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sprsld)(this)).spr_u201D_;
      int recoveredValue3 = recoveredValue2.length;
      byte[] recoveredValue4 = new byte[recoveredValue3];
      byte[] recoveredValue5 = recoveredValue4;
      ((com.spire.presentation.packages.sprsld)(this)).spr_u00AE_ = 0;
      boolean recoveredValue6 = ((com.spire.presentation.packages.sprsld)(this)).spr_u00A9_;
      if (!((recoveredValue6 ? 1 : 0) == 0)) {
         int recoveredValue7 = arg0.length;
         int recoveredValue8 = (arg1 + recoveredValue1);
         int recoveredValue9 = ((com.spire.presentation.packages.sprsld)(this)).spr_u2026_;
         int recoveredValue10 = (recoveredValue8 + recoveredValue9);
         if (!(recoveredValue7 >= recoveredValue10)) {
            com.spire.presentation.packages.spreid recoveredValue14 = new com.spire.presentation.packages.spreid((java.lang.String)((com.spire.presentation.packages.sprvsz.spr_u2156__u201C_((java.lang.String)(("@_{Zz^/HzLiO}\n{E`\n|B`X{"))))));
            throw recoveredValue14;
         }
         com.spire.presentation.packages.sprcmd recoveredValue15 = ((com.spire.presentation.packages.sprsld)(this)).spr_u2020_;
         byte[] recoveredValue16 = ((com.spire.presentation.packages.sprsld)(this)).spr_u201D_;
         int recoveredValue17 = ((com.spire.presentation.packages.sprcmd)(recoveredValue15)).spr_u2543_((byte[])(recoveredValue16), (int)(0), (byte[])(recoveredValue5), (int)(0));
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue5), (int)(0), (java.lang.Object)(arg0), (int)(arg1), (int)(recoveredValue1));
         com.spire.presentation.packages.spruc recoveredValue18 = ((com.spire.presentation.packages.sprsld)(this)).spr_u2031_;
         ((com.spire.presentation.packages.spruc)(recoveredValue18)).spr_u2449_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue1));
         this.spr_u2541__uFE3C_();
         byte[] recoveredValue19 = ((com.spire.presentation.packages.sprsld)(this)).spr_u2018_;
         int recoveredValue20 = (arg1 + recoveredValue1);
         int recoveredValue21 = ((com.spire.presentation.packages.sprsld)(this)).spr_u2026_;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue19), (int)(0), (java.lang.Object)(arg0), (int)(recoveredValue20), (int)(recoveredValue21));
         this.spr_uFEFF__u2014__u06E9_((boolean)(((0 & 1) != 0)));
         int recoveredValue22 = ((com.spire.presentation.packages.sprsld)(this)).spr_u2026_;
         int recoveredValue23 = (recoveredValue1 + recoveredValue22);
         return (int)(recoveredValue23);
      }
      int recoveredValue24 = arg0.length;
      int recoveredValue25 = (arg1 + recoveredValue1);
      int recoveredValue26 = ((com.spire.presentation.packages.sprsld)(this)).spr_u2026_;
      int recoveredValue27 = (recoveredValue25 - recoveredValue26);
      if (!(recoveredValue24 >= recoveredValue27)) {
         com.spire.presentation.packages.spreid recoveredValue31 = new com.spire.presentation.packages.spreid((java.lang.String)((com.spire.presentation.packages.sprmky.spr_u2156__u201C_((java.lang.String)(("7N\fK\rOXY\r]\u001e^\n\u001b\fT\u0017\u001b\u000bS\u0017I\f"))))));
         throw recoveredValue31;
      }
      int recoveredValue32 = ((com.spire.presentation.packages.sprsld)(this)).spr_u2026_;
      if (!(recoveredValue1 >= recoveredValue32)) {
         com.spire.presentation.packages.sprpjd recoveredValue36 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprvsz.spr_u2156__u201C_((java.lang.String)(("Nn^n\n{E`\n|B`X{"))))));
         throw recoveredValue36;
      }
      int recoveredValue37 = ((com.spire.presentation.packages.sprsld)(this)).spr_u2026_;
      if (recoveredValue1 <= recoveredValue37) {
         this.spr_u2541__uFE3C_();
         byte[] recoveredValue38 = ((com.spire.presentation.packages.sprsld)(this)).spr_u201D_;
         int recoveredValue39 = ((com.spire.presentation.packages.sprsld)(this)).spr_u2026_;
         int recoveredValue40 = (recoveredValue1 - recoveredValue39);
         boolean recoveredValue41 = this.spr_u2527__uFE3C_((byte[])(recoveredValue38), (int)(recoveredValue40));
         if (!((recoveredValue41 ? 1 : 0) != 0)) {
            com.spire.presentation.packages.sprpjd recoveredValue45 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprmky.spr_u2156__u201C_((java.lang.String)(("\u0015Z\u001b\u001b\u001bS\u001dX\u0013\u001b\u0011UX~9cX]\u0019R\u0014^\u001c"))))));
            throw recoveredValue45;
         }
         this.spr_uFEFF__u2014__u06E9_((boolean)(((0 & 1) != 0)));
         int recoveredValue46 = ((com.spire.presentation.packages.sprsld)(this)).spr_u2026_;
         int recoveredValue47 = (recoveredValue1 - recoveredValue46);
         return (int)(recoveredValue47);
      } else {
         com.spire.presentation.packages.spruc recoveredValue48 = ((com.spire.presentation.packages.sprsld)(this)).spr_u2031_;
         byte[] recoveredValue49 = ((com.spire.presentation.packages.sprsld)(this)).spr_u201D_;
         int recoveredValue50 = ((com.spire.presentation.packages.sprsld)(this)).spr_u2026_;
         int recoveredValue51 = (recoveredValue1 - recoveredValue50);
         ((com.spire.presentation.packages.spruc)(recoveredValue48)).spr_u2449_((byte[])(recoveredValue49), (int)(0), (int)(recoveredValue51));
         com.spire.presentation.packages.sprcmd recoveredValue52 = ((com.spire.presentation.packages.sprsld)(this)).spr_u2020_;
         byte[] recoveredValue53 = ((com.spire.presentation.packages.sprsld)(this)).spr_u201D_;
         int recoveredValue54 = ((com.spire.presentation.packages.sprcmd)(recoveredValue52)).spr_u2543_((byte[])(recoveredValue53), (int)(0), (byte[])(recoveredValue5), (int)(0));
         int recoveredValue55 = ((com.spire.presentation.packages.sprsld)(this)).spr_u2026_;
         int recoveredValue56 = (recoveredValue1 - recoveredValue55);
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue5), (int)(0), (java.lang.Object)(arg0), (int)(arg1), (int)(recoveredValue56));
         this.spr_u2541__uFE3C_();
         byte[] recoveredValue57 = ((com.spire.presentation.packages.sprsld)(this)).spr_u201D_;
         int recoveredValue58 = ((com.spire.presentation.packages.sprsld)(this)).spr_u2026_;
         int recoveredValue59 = (recoveredValue1 - recoveredValue58);
         boolean recoveredValue60 = this.spr_u2527__uFE3C_((byte[])(recoveredValue57), (int)(recoveredValue59));
         if (!((recoveredValue60 ? 1 : 0) != 0)) {
            com.spire.presentation.packages.sprpjd recoveredValue64 = new com.spire.presentation.packages.sprpjd((java.lang.String)((com.spire.presentation.packages.sprmky.spr_u2156__u201C_((java.lang.String)(("\u0015Z\u001b\u001b\u001bS\u001dX\u0013\u001b\u0011UX~9cX]\u0019R\u0014^\u001c"))))));
            throw recoveredValue64;
         }
         this.spr_uFEFF__u2014__u06E9_((boolean)(((0 & 1) != 0)));
         int recoveredValue65 = ((com.spire.presentation.packages.sprsld)(this)).spr_u2026_;
         int recoveredValue66 = (recoveredValue1 - recoveredValue65);
         return (int)(recoveredValue66);
      }
   }

   @Override
   public sprff spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u2020_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */();
   }

   private void spr_uFEFF__u2014__u06E9_(boolean arg0) {
      this.spr_u2020_.spr_u2504_();
      this.spr_u2031_.spr_u2504_();
      this.spr_u00AE_ = 0;
      sprzra.spr_u21C7__u2021_(this.spr_u201D_, (byte)0);
      if (arg0) {
         sprzra.spr_u21C7__u2021_(this.spr_u2018_, (byte)0);
      }

      byte[] var10002 = new byte[this.spr_u2019_];
      boolean var10004 = true;
      byte[] var2 = var10002;
      var10002[this.spr_u2019_ - 1] = 1;
      this.spr_u2031_.spr_u2449_(var2, 0, this.spr_u2019_);
      this.spr_u203C_ = false;
      if (this.spr_u2046_ != null) {
         this.spr_u233B__uFEFF__u2014_(this.spr_u2046_, 0, this.spr_u2046_.length);
      }

   }

   private void spr_u2584__uFE3C_() {
      if (!this.spr_u203C_) {
         this.spr_u203C_ = true;
         this.spr_u2031_.spr_u257E_(this.spr_u201C_, 0);
         byte[] var10001 = new byte[this.spr_u2019_];
         boolean var10003 = true;
         byte[] var1 = var10001;
         var10001[this.spr_u2019_ - 1] = 2;
         this.spr_u2031_.spr_u2449_(var1, 0, this.spr_u2019_);
      }
   }

   private /* synthetic */ int spr_u25A6__uFE3C_(byte arg0, byte[] arg1, int arg2) {
        this.spr_u201D_[this.spr_u00AE_++] = arg0;
        sprsld sprsld2 = this;
        if (sprsld2.spr_u00AE_ == sprsld2.spr_u201D_.length) {
            int n;
            sprsld sprsld3;
            if (arg1.length < arg2 + this.spr_u2019_) {
                throw new spreid(sprvsz.spr_u2156__u201C_((String)"ez^\u007f_{\nm_iLjX/C|\n{E`\n|B`X{"));
            }
            if (this.spr_u00A9_) {
                sprsld sprsld4 = this;
                sprsld sprsld5 = this;
                sprsld3 = sprsld5;
                n = sprsld4.spr_u2020_.spr_u2543_(sprsld5.spr_u201D_, 0, arg1, arg2);
                sprsld4.spr_u2031_.spr_u2449_(arg1, arg2, this.spr_u2019_);
            } else {
                sprsld sprsld6 = this;
                sprsld3 = sprsld6;
                sprsld sprsld7 = this;
                sprsld6.spr_u2031_.spr_u2449_(sprsld7.spr_u201D_, 0, this.spr_u2019_);
                n = sprsld7.spr_u2020_.spr_u2543_(this.spr_u201D_, 0, arg1, arg2);
            }
            sprsld3.spr_u00AE_ = 0;
            if (!this.spr_u00A9_) {
                sprsld sprsld8 = this;
                System.arraycopy(sprsld8.spr_u201D_, this.spr_u2019_, this.spr_u201D_, 0, this.spr_u2026_);
                this.spr_u00AE_ = sprsld8.spr_u2026_;
            }
            return n;
        }
        return 0;
    }

   private /* synthetic */ void spr_u2541__uFE3C_() {
        sprsld sprsld2 = this;
        byte[] byArray = new byte[sprsld2.spr_u2019_];
        sprsld2.spr_u2031_.spr_u257E_(byArray, 0);
        int n = 0;
        int n2 = n;
        while (n2 < this.spr_u2018_.length) {
            sprsld sprsld3 = this;
            int n3 = n;
            byte by = (byte)(sprsld3.spr_u2021_[n] ^ this.spr_u201C_[n3] ^ byArray[n]);
            sprsld3.spr_u2018_[n3] = by;
            n2 = ++n;
        }
    }

   private boolean spr_u2527__uFE3C_(byte[] arg0, int arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = ((com.spire.presentation.packages.sprsld)(this)).spr_u2026_;
         if (recoveredValue4 >= recoveredValue6) {
            if (recoveredValue2 != 0) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         } else {
            byte[] recoveredValue7 = ((com.spire.presentation.packages.sprsld)(this)).spr_u2018_;
            byte recoveredValue8 = recoveredValue7[recoveredValue3];
            int recoveredValue9 = (arg1 + recoveredValue3);
            byte recoveredValue10 = arg0[recoveredValue9];
            int recoveredValue11 = recoveredValue3 + (1);
            int recoveredValue12 = (recoveredValue8 ^ recoveredValue10);
            int recoveredValue13 = (recoveredValue2 | recoveredValue12);
            int recoveredValue14 = recoveredValue13;
            int recoveredValue15 = (int)(recoveredValue14);
            int recoveredValue16 = (int)(recoveredValue11);
            int recoveredValue17 = (int)(recoveredValue11);
            recoveredValue2 = recoveredValue15;
            recoveredValue3 = recoveredValue16;
            recoveredValue4 = recoveredValue17;
            continue looprecoveredValue5;
         }
      }
   }
}
