package com.spire.presentation.packages;


import com.spire.presentation.packages.spraq;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprcma;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sprnwk;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprswk;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprtxk;
import com.spire.presentation.packages.sprull;
import com.spire.presentation.packages.sprvly;
import com.spire.presentation.packages.sprwjl;
import com.spire.presentation.packages.sprzu;
public class sproqk implements sprzu {
   private spraq spr_u2046_;
   private byte[] spr_u2122_;
   private byte[] spr_u2021_;
   private sprswk spr_u2022_;
   private static final byte spr_u00AE_ = 2;
   private static final byte spr_u00A9_ = 0;
   private byte[] spr_u2019_;
   private boolean spr_u00B6_;
   private boolean spr_u201C_;
   private int spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private byte[] spr_u203C_;
   private static final byte spr_u201D_ = 1;
   private byte[] spr_u2031_;

   public sproqk(sprmr sprmr) {
      this.spr_u2026_ = sprmr.spr_u257C_/* $VF was: spr╼ */();
      this.spr_u2046_ = new sprnwk(sprmr);
      byte[] abyte2 = new byte[this.spr_u2026_];
      boolean flag2 = true;
      this.spr_u2021_ = abyte2;
      byte[] abyte1 = new byte[this.spr_u2046_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag1 = true;
      this.spr_u2019_ = abyte1;
      byte[] abyte = new byte[this.spr_u2046_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u2022_ = new sprswk(sprmr);
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      byte[] abyte1 = new byte[this.spr_u2020_];
      boolean flag = true;
      byte[] abyte = abyte1;
      System.arraycopy(this.spr_u2021_, 0, abyte, 0, this.spr_u2020_);
      return abyte;
   }

   @Override
   public sprmr spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u2022_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */();
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder()
         .insert(0, this.spr_u2022_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u2589_/* $VF was: spr▉ */())
         .append(sprcma.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u0002;\u001f"))
         .toString();
   }

   @Override
   public void spr_u2555_/* $VF was: spr╕ */(byte i) {
      if (this.spr_u00B6_) {
         throw new IllegalStateException(
            sprvly.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u0003_b\u007f#o#;!z,u-oby';#\u007f&~&;#}6~0;'u!i;k6r-um\u007f'x0b2o+t,;2i-x'h1r,|bs#hby'|7ul")
         );
      }

      this.spr_u2046_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprddl {
      this.spr_u2584__uFE3C_/* $VF was: spr▄︼ */();
      return this.spr_u25A6__uFE3C_/* $VF was: spr▦︼ */((byte)i, abyte, j);
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      int j = i + this.spr_u2018_;
      if (!this.spr_u201C_) {
         if (j < this.spr_u2020_) {
            return 0;
         }

         j -= this.spr_u2020_;
      }

      return j - j % this.spr_u2026_;
   }

   @Override
   public void spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(byte[] abyte, int i, int j) {
      if (this.spr_u00B6_) {
         throw new IllegalStateException(
            sprcma.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ";\u0006>g\u001e&\u000e&Z$\u001b)\u0014(\u000eg\u0018\"Z&\u001e#\u001f#Z&\u001c3\u001f5Z\"\u0014$\b>\n3\u0013(\u0014h\u001e\"\u00195\u00037\u000e.\u0015)Z7\b(\u0019\"\t4\u0013)\u001dg\u0012&\tg\u0018\"\u001d2\u0014i"
            )
         );
      }

      this.spr_u2046_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      int j = i + this.spr_u2018_;
      if (this.spr_u201C_) {
         return j + this.spr_u2020_;
      } else {
         return j < this.spr_u2020_ ? 0 : j - this.spr_u2020_;
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_uFEFF__u2014__u06E9_/* $VF was: spr﻿—۩ */(true);
   }

   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2022_.spr_u257C_/* $VF was: spr╼ */();
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      this.spr_u201C_ = (boolean)i;
      byte[] abyte;
      sprbj sprbjx;
      sproqk sproqk;
      if (sprbj instanceof sprtxk) {
         sprtxk sprtxk;
         abyte = (sprtxk = (sprtxk)sprbj).spr_u2587__u2013_/* $VF was: spr▇– */();
         this.spr_u203C_ = sprtxk.spr_u232C__uFE3C_/* $VF was: spr⌬︼ */();
         this.spr_u2020_ = sprtxk.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() / 8;
         sprbjx = sprtxk.spr_u2447_/* $VF was: spr⑇ */();
         sproqk = this;
      } else {
         if (!(sprbj instanceof sprkpk)) {
            throw new IllegalArgumentException(
               sprcma.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013)\f&\u0016.\u001eg\n&\b&\u0017\"\u000e\"\b4Z7\u001b4\t\"\u001eg\u000e(Z\u0002;\u001f")
            );
         }

         sprkpk sprkpkx;
         sprkpk sprkpkx__local141_17 = sprkpkx = (sprkpk)sprbj;
         abyte = sprkpkx__local141_17.spr_u252A_/* $VF was: spr┪ */();
         this.spr_u203C_ = null;
         this.spr_u2020_ = this.spr_u2046_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() / 2;
         sprbjx = sprkpkx__local141_17.spr_u25D1_/* $VF was: spr◑ */();
         sproqk = this;
      }

      byte[] abyte2 = new byte[i ? this.spr_u2026_ : this.spr_u2026_ + this.spr_u2020_];
      boolean flag = true;
      sproqk.spr_u2122_ = abyte2;
      byte[] abyte3 = new byte[this.spr_u2026_];
      boolean flag1 = true;
      byte[] abyte1 = abyte3;
      this.spr_u2046_.spr_u2547__u2013_/* $VF was: spr╇– */(sprbjx);
      abyte1[this.spr_u2026_ - 1] = 0;
      this.spr_u2046_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, this.spr_u2026_);
      this.spr_u2046_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      this.spr_u2046_.spr_u257E_/* $VF was: spr╾ */(this.spr_u2031_, 0);
      boolean flag2 = true;
      this.spr_u2022_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, new sprkpk(sprbjx, this.spr_u2031_));
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprddl {
      this.spr_u2584__uFE3C_/* $VF was: spr▄︼ */();
      if (abyte.length < i + j) {
         throw new sprddl(sprvly.spr_u2156__u201C_/* $VF was: spr⅖“ */("R,k7oby7}$~0;6t-;1s-i6"));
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
   public int spr_u257E_(byte[] arg0, int arg1) throws java.lang.IllegalStateException, com.spire.presentation.packages.sprull {
      this.spr_u2584__uFE3C_();
      int recoveredValue0 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2018_;
      int recoveredValue1 = recoveredValue0;
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2122_;
      int recoveredValue3 = recoveredValue2.length;
      byte[] recoveredValue4 = new byte[recoveredValue3];
      byte[] recoveredValue5 = recoveredValue4;
      ((com.spire.presentation.packages.sproqk)(this)).spr_u2018_ = 0;
      boolean recoveredValue6 = ((com.spire.presentation.packages.sproqk)(this)).spr_u201C_;
      if (!((recoveredValue6 ? 1 : 0) == 0)) {
         int recoveredValue7 = arg0.length;
         int recoveredValue8 = (arg1 + recoveredValue1);
         int recoveredValue9 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2020_;
         int recoveredValue10 = (recoveredValue8 + recoveredValue9);
         if (!(recoveredValue7 >= recoveredValue10)) {
            com.spire.presentation.packages.sprwjl recoveredValue14 = new com.spire.presentation.packages.sprwjl((java.lang.String)((com.spire.presentation.packages.sprcma.spr_u2156__u201C_((java.lang.String)(("\b\u000f3\n2\u000eg\u00182\u001c!\u001f5Z3\u0015(Z4\u0012(\b3"))))));
            throw recoveredValue14;
         }
         com.spire.presentation.packages.sprswk recoveredValue15 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2022_;
         byte[] recoveredValue16 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2122_;
         int recoveredValue17 = ((com.spire.presentation.packages.sprswk)(recoveredValue15)).spr_u2543_((byte[])(recoveredValue16), (int)(0), (byte[])(recoveredValue5), (int)(0));
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue5), (int)(0), (java.lang.Object)(arg0), (int)(arg1), (int)(recoveredValue1));
         com.spire.presentation.packages.spraq recoveredValue18 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2046_;
         ((com.spire.presentation.packages.spraq)(recoveredValue18)).spr_u2449_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue1));
         this.spr_u2541__uFE3C_();
         byte[] recoveredValue19 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2021_;
         int recoveredValue20 = (arg1 + recoveredValue1);
         int recoveredValue21 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2020_;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue19), (int)(0), (java.lang.Object)(arg0), (int)(recoveredValue20), (int)(recoveredValue21));
         this.spr_uFEFF__u2014__u06E9_((boolean)(((0 & 1) != 0)));
         int recoveredValue22 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2020_;
         int recoveredValue23 = (recoveredValue1 + recoveredValue22);
         return (int)(recoveredValue23);
      }
      int recoveredValue24 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2020_;
      if (!(recoveredValue1 >= recoveredValue24)) {
         com.spire.presentation.packages.sprull recoveredValue28 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprvly.spr_u2156__u201C_((java.lang.String)(("\u007f#o#;6t-;1s-i6"))))));
         throw recoveredValue28;
      }
      int recoveredValue29 = arg0.length;
      int recoveredValue30 = (arg1 + recoveredValue1);
      int recoveredValue31 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2020_;
      int recoveredValue32 = (recoveredValue30 - recoveredValue31);
      if (!(recoveredValue29 >= recoveredValue32)) {
         com.spire.presentation.packages.sprwjl recoveredValue36 = new com.spire.presentation.packages.sprwjl((java.lang.String)((com.spire.presentation.packages.sprcma.spr_u2156__u201C_((java.lang.String)(("\b\u000f3\n2\u000eg\u00182\u001c!\u001f5Z3\u0015(Z4\u0012(\b3"))))));
         throw recoveredValue36;
      }
      int recoveredValue37 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2020_;
      if (recoveredValue1 <= recoveredValue37) {
         this.spr_u2541__uFE3C_();
         byte[] recoveredValue38 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2122_;
         int recoveredValue39 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2020_;
         int recoveredValue40 = (recoveredValue1 - recoveredValue39);
         boolean recoveredValue41 = this.spr_u2527__uFE3C_((byte[])(recoveredValue38), (int)(recoveredValue40));
         if (!((recoveredValue41 ? 1 : 0) != 0)) {
            com.spire.presentation.packages.sprull recoveredValue45 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprvly.spr_u2156__u201C_((java.lang.String)(("/z!;!s'x);+ub^\u0003Cb}#r.~&"))))));
            throw recoveredValue45;
         }
         this.spr_uFEFF__u2014__u06E9_((boolean)(((0 & 1) != 0)));
         int recoveredValue46 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2020_;
         int recoveredValue47 = (recoveredValue1 - recoveredValue46);
         return (int)(recoveredValue47);
      } else {
         com.spire.presentation.packages.spraq recoveredValue48 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2046_;
         byte[] recoveredValue49 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2122_;
         int recoveredValue50 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2020_;
         int recoveredValue51 = (recoveredValue1 - recoveredValue50);
         ((com.spire.presentation.packages.spraq)(recoveredValue48)).spr_u2449_((byte[])(recoveredValue49), (int)(0), (int)(recoveredValue51));
         com.spire.presentation.packages.sprswk recoveredValue52 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2022_;
         byte[] recoveredValue53 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2122_;
         int recoveredValue54 = ((com.spire.presentation.packages.sprswk)(recoveredValue52)).spr_u2543_((byte[])(recoveredValue53), (int)(0), (byte[])(recoveredValue5), (int)(0));
         int recoveredValue55 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2020_;
         int recoveredValue56 = (recoveredValue1 - recoveredValue55);
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue5), (int)(0), (java.lang.Object)(arg0), (int)(arg1), (int)(recoveredValue56));
         this.spr_u2541__uFE3C_();
         byte[] recoveredValue57 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2122_;
         int recoveredValue58 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2020_;
         int recoveredValue59 = (recoveredValue1 - recoveredValue58);
         boolean recoveredValue60 = this.spr_u2527__uFE3C_((byte[])(recoveredValue57), (int)(recoveredValue59));
         if (!((recoveredValue60 ? 1 : 0) != 0)) {
            com.spire.presentation.packages.sprull recoveredValue64 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.sprvly.spr_u2156__u201C_((java.lang.String)(("/z!;!s'x);+ub^\u0003Cb}#r.~&"))))));
            throw recoveredValue64;
         }
         this.spr_uFEFF__u2014__u06E9_((boolean)(((0 & 1) != 0)));
         int recoveredValue65 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2020_;
         int recoveredValue66 = (recoveredValue1 - recoveredValue65);
         return (int)(recoveredValue66);
      }
   }

   private void spr_uFEFF__u2014__u06E9_(boolean arg0) {
      this.spr_u2022_.spr_u2504_();
      this.spr_u2046_.spr_u2504_();
      this.spr_u2018_ = 0;
      sproze.spr_u21C7__u2021_(this.spr_u2122_, (byte)0);
      if (arg0) {
         sproze.spr_u21C7__u2021_(this.spr_u2021_, (byte)0);
      }

      byte[] var10002 = new byte[this.spr_u2026_];
      boolean var10004 = true;
      byte[] var2 = var10002;
      var10002[this.spr_u2026_ - 1] = 1;
      this.spr_u2046_.spr_u2449_(var2, 0, this.spr_u2026_);
      this.spr_u00B6_ = false;
      if (this.spr_u203C_ != null) {
         this.spr_u233B__uFEFF__u2014_(this.spr_u203C_, 0, this.spr_u203C_.length);
      }

   }

   private void spr_u2584__uFE3C_() {
      if (!this.spr_u00B6_) {
         this.spr_u00B6_ = true;
         this.spr_u2046_.spr_u257E_(this.spr_u2019_, 0);
         byte[] var10001 = new byte[this.spr_u2026_];
         boolean var10003 = true;
         byte[] var1 = var10001;
         var10001[this.spr_u2026_ - 1] = 2;
         this.spr_u2046_.spr_u2449_(var1, 0, this.spr_u2026_);
      }
   }

   private /* synthetic */ int spr_u25A6__uFE3C_(byte arg0, byte[] arg1, int arg2) {
        this.spr_u2122_[this.spr_u2018_++] = arg0;
        sproqk sproqk2 = this;
        if (sproqk2.spr_u2018_ == sproqk2.spr_u2122_.length) {
            int n;
            sproqk sproqk3;
            if (arg1.length < arg2 + this.spr_u2026_) {
                throw new sprwjl(sprvly.spr_u2156__u201C_((String)"T7o2n6; n$}'ibr1;6t-;1s-i6"));
            }
            if (this.spr_u201C_) {
                sproqk sproqk4 = this;
                sproqk sproqk5 = this;
                sproqk3 = sproqk5;
                n = sproqk4.spr_u2022_.spr_u2543_(sproqk5.spr_u2122_, 0, arg1, arg2);
                sproqk4.spr_u2046_.spr_u2449_(arg1, arg2, this.spr_u2026_);
            } else {
                sproqk sproqk6 = this;
                sproqk3 = sproqk6;
                sproqk sproqk7 = this;
                sproqk6.spr_u2046_.spr_u2449_(sproqk7.spr_u2122_, 0, this.spr_u2026_);
                n = sproqk7.spr_u2022_.spr_u2543_(this.spr_u2122_, 0, arg1, arg2);
            }
            sproqk3.spr_u2018_ = 0;
            if (!this.spr_u201C_) {
                sproqk sproqk8 = this;
                System.arraycopy(sproqk8.spr_u2122_, this.spr_u2026_, this.spr_u2122_, 0, this.spr_u2020_);
                this.spr_u2018_ = sproqk8.spr_u2020_;
            }
            return n;
        }
        return 0;
    }

   private /* synthetic */ void spr_u2541__uFE3C_() {
        sproqk sproqk2 = this;
        byte[] byArray = new byte[sproqk2.spr_u2026_];
        sproqk2.spr_u2046_.spr_u257E_(byArray, 0);
        int n = 0;
        int n2 = n;
        while (n2 < this.spr_u2021_.length) {
            sproqk sproqk3 = this;
            int n3 = n;
            byte by = (byte)(sproqk3.spr_u2031_[n] ^ this.spr_u2019_[n3] ^ byArray[n]);
            sproqk3.spr_u2021_[n3] = by;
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
         int recoveredValue6 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2020_;
         if (recoveredValue4 >= recoveredValue6) {
            if (recoveredValue2 != 0) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         } else {
            byte[] recoveredValue7 = ((com.spire.presentation.packages.sproqk)(this)).spr_u2021_;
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
