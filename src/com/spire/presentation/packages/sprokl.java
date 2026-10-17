package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprfdl;
import com.spire.presentation.packages.spriml;
import com.spire.presentation.packages.spriw;
import com.spire.presentation.packages.sprkdl;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sprlrk;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpxe;
import com.spire.presentation.packages.sprsun;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprtwe;
import com.spire.presentation.packages.sprtxk;
import com.spire.presentation.packages.spruip;
import com.spire.presentation.packages.sprull;
import com.spire.presentation.packages.sprwjl;
import com.spire.presentation.packages.sprxcl;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprybl;
public class sprokl implements spriw {
   private byte[] spr_uFE3C_;
   private final String spr_u2023_;
   private long spr_u2013_;
   private long spr_uFEFF__u2014_;
   private final int spr_u00AC_;
   private sprxcl spr_uFE3B_ = sprxcl.spr_u203C_;
   private long spr_u203B_;
   private long spr_u00A7_;
   private long spr_u2046_;
   private final int spr_u2122_;
   private int spr_u2021_ = 0;
   private final sprkdl spr_u2022_;
   private final long spr_u00AE_;
   private long spr_u00A9_;
   private final int spr_u2019_;
   private long spr_u00B6_;
   private long spr_u201C_;
   private final int spr_u2018_;
   private long spr_u2020_;
   private final byte[] spr_u2026_;
   private byte[] spr_u203C_;
   private final int spr_u201D_;
   private long spr_u2031_;

   public int spr_u3180__u2449_/* $VF was: sprㆀ⑉ */() {
      return this.spr_u00AC_;
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprddl {
      if (i + j > abyte.length) {
         throw new sprddl(spruip.spr_u2156__u201C_/* $VF was: spr⅖“ */("WkNpJ%\\pXc[w\u001eqQj\u001evVjLq"));
      }

      boolean flag = this.spr_u2046__u2447_/* $VF was: spr⁆⑇ */();
      int l = 0;
      if (flag) {
         if (this.spr_u2021_ > 0) {
            int i1 = this.spr_u201D_ - this.spr_u2021_;
            if (j < i1) {
               System.arraycopy(abyte, i, this.spr_u2026_, this.spr_u2021_, j);
               this.spr_u2021_ += j;
               return 0;
            }

            System.arraycopy(abyte, i, this.spr_u2026_, this.spr_u2021_, i1);
            i += i1;
            j -= i1;
            this.spr_u21C7__u244A_/* $VF was: spr⇇⑊ */(this.spr_u2026_, 0, abyte1, k);
            l = this.spr_u201D_;
         }

         for (int l1 = j; l1 >= this.spr_u201D_; l1 = j) {
            this.spr_u21C7__u244A_/* $VF was: spr⇇⑊ */(abyte, i, abyte1, k + l);
            i += this.spr_u201D_;
            j -= this.spr_u201D_;
            l += this.spr_u201D_;
         }
      } else {
         int j1 = this.spr_u2018_ - this.spr_u2021_;
         if (j < j1) {
            System.arraycopy(abyte, i, this.spr_u2026_, this.spr_u2021_, j);
            this.spr_u2021_ += j;
            return 0;
         }

         while (this.spr_u2021_ >= this.spr_u201D_) {
            this.spr_u2555__u2449_/* $VF was: spr╕⑉ */(this.spr_u2026_, 0, abyte1, k + l);
            this.spr_u2021_ = this.spr_u2021_ - this.spr_u201D_;
            System.arraycopy(this.spr_u2026_, this.spr_u201D_, this.spr_u2026_, 0, this.spr_u2021_);
            l += this.spr_u201D_;
            j1 += this.spr_u201D_;
            if (j < j1) {
               System.arraycopy(abyte, i, this.spr_u2026_, this.spr_u2021_, j);
               this.spr_u2021_ += j;
               return l;
            }
         }

         j1 = this.spr_u201D_ - this.spr_u2021_;
         System.arraycopy(abyte, i, this.spr_u2026_, this.spr_u2021_, j1);
         i += j1;
         j -= j1;
         this.spr_u2555__u2449_/* $VF was: spr╕⑉ */(this.spr_u2026_, 0, abyte1, k + l);
         l += this.spr_u201D_;

         for (int k1 = j; k1 >= this.spr_u2018_; k1 = j) {
            this.spr_u2555__u2449_/* $VF was: spr╕⑉ */(abyte, i, abyte1, k + l);
            i += this.spr_u201D_;
            j -= this.spr_u201D_;
            l += this.spr_u201D_;
         }
      }

      System.arraycopy(abyte, i, this.spr_u2026_, 0, j);
      this.spr_u2021_ = j;
      return l;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprokl(sprkdl sprkdl) {
      this.spr_u2022_ = sprkdl;
      sprokl sprokl;
      switch (spriml.spr_u2031_[sprkdl.ordinal()]) {
         case 1:
            sprokl = this;


            this.spr_u2122_ = 20;
            this.spr_u00AC_ = 16;
            this.spr_u201D_ = 8;
            this.spr_u00AE_ = -6899501409222262784L;
            this.spr_u2023_ = "Ascon-80pq AEAD";
            break;
         case 2:
            sprokl = this;
            this.spr_u00AC_ = this.spr_u2122_ = 16;
            this.spr_u201D_ = 16;
            this.spr_u00AE_ = -9187330011336540160L;
            this.spr_u2023_ = "Ascon-128a AEAD";
            break;
         case 3:
            sprokl = this;
            this.spr_u00AC_ = this.spr_u2122_ = 16;
            this.spr_u201D_ = 8;
            this.spr_u00AE_ = -9205344418435956736L;
            this.spr_u2023_ = "Ascon-128 AEAD";
            break;
         default:
            throw new IllegalArgumentException(
               sprsun.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u00136\f9\u00161\u001ex\n9\b9\u0017=\u000e=\bx\t=\u000e,\u00136\u001dx\u001c7\bx;\u000b9\u00174x;\u001d;\u001c"
               )
            );
      }

      this.spr_u2019_ = this.spr_u201D_ == 8 ? 6 : 8;
      this.spr_u2018_ = this.spr_u201D_ + this.spr_u00AC_;
      byte[] abyte = new byte[this.spr_u2018_];
      boolean flag = true;
      this.spr_u2026_ = abyte;
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprddl {
      byte[] abyte1 = new byte[1];
      boolean flag = true;
      abyte1[0] = (byte)i;
      return this.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte1, 0, 1, abyte, j);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      int j = Math.max(0, i);
      switch (spriml.spr_u201D_[this.spr_uFE3B_.ordinal()]) {
         case 1:
         case 3:

            return Math.max(0, j - this.spr_u00AC_);
         case 2:
         case 4:
         default:
            return j + this.spr_u00AC_;
         case 5:
         case 7:
            return j + this.spr_u2021_ + this.spr_u00AC_;
         case 6:
         case 8:
            return Math.max(0, j + this.spr_u2021_ - this.spr_u00AC_);
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      int j = Math.max(0, i);
      int k;
      switch (spriml.spr_u201D_[this.spr_uFE3B_.ordinal()]) {
         case 1:
         case 3:

            k = j = Math.max(0, j - this.spr_u00AC_);
            break;
         case 2:
         case 4:
         default:
            k = j;
            break;
         case 5:
         case 7:
            k = j += this.spr_u2021_;
            break;
         case 6:
         case 8:
            k = j = Math.max(0, j + this.spr_u2021_ - this.spr_u00AC_);
      }

      return k - j % this.spr_u201D_;
   }

   @Override
   public void spr_u233B__uFEFF__u2014_/* $VF was: spr⌻﻿— */(byte[] abyte, int i, int j) {
      if (i + j > abyte.length) {
         throw new sprddl(sprsun.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00136\n-\u000ex\u0018-\u001c>\u001f*Z,\u00157Z+\u00127\b,"));
      }

      if (j > 0) {
         this.spr_u25D1__u2446_/* $VF was: spr◑⑆ */();
         if (this.spr_u2021_ > 0) {
            int k = this.spr_u201D_ - this.spr_u2021_;
            if (j < k) {
               System.arraycopy(abyte, i, this.spr_u2026_, this.spr_u2021_, j);
               this.spr_u2021_ += j;
               return;
            }

            System.arraycopy(abyte, i, this.spr_u2026_, this.spr_u2021_, k);
            i += k;
            j -= k;
            this.spr_u2440__u244A_/* $VF was: spr⑀⑊ */(this.spr_u2026_, 0);
         }

         for (int l = j; l >= this.spr_u201D_; l = j -= this.spr_u201D_) {
            this.spr_u2440__u244A_/* $VF was: spr⑀⑊ */(abyte, i);
            i += this.spr_u201D_;
         }

         System.arraycopy(abyte, i, this.spr_u2026_, 0, j);
         this.spr_u2021_ = j;
      }
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      sprtpk sprtpkx;
      byte[] abyte;
      sprtpk sprtpkx__local244_14;
      if (sprbj instanceof sprtxk) {
         sprtxk sprtxkx;
         sprtxk sprtxkx__local247_17 = sprtxkx = (sprtxk)sprbj;
         sprtpkx__local244_14 = sprtxkx__local247_17.spr_u2447_/* $VF was: spr⑇ */();
         abyte = sprtxkx__local247_17.spr_u2587__u2013_/* $VF was: spr▇– */();
         this.spr_uFE3C_ = sprtxkx__local247_17.spr_u232C__uFE3C_/* $VF was: spr⌬︼ */();
         int j;
         if ((j = sprtxkx__local247_17.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()) != this.spr_u00AC_ * 8) {
            throw new IllegalArgumentException(
               new StringBuilder().insert(0, spruip.spr_u2156__u201C_/* $VF was: spr⅖“ */("wkHdRlZ%HdRp[%XjL%sD}%MlD`\u0004%")).append(j).toString()
            );
         }

         sprtpkx__local244_14 = sprtpkx__local244_14;
      } else {
         if (!(sprbj instanceof sprkpk)) {
            throw new IllegalArgumentException(
               sprsun.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00136\f9\u00161\u001ex\n9\b9\u0017=\u000e=\b+Z(\u001b+\t=\u001ex\u000e7Z\u0019\t;\u00156")
            );
         }

         sprkpk sprkpk;
         sprtpkx__local244_14 = (sprtpk)(sprkpk = (sprkpk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
         abyte = sprkpk.spr_u252A_/* $VF was: spr┪ */();
         sprtpkx__local244_14 = sprtpkx__local244_14;
         this.spr_uFE3C_ = null;
      }

      if (sprtpkx__local244_14 == null) {
         throw new IllegalArgumentException(spruip.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fv]jP%wkWq\u001eu_w_h[q[wM%SpMq\u001elPfRpZ`\u001ed\u001en[|"));
      }

      if (abyte == null || abyte.length != this.spr_u00AC_) {
         throw new IllegalArgumentException(
            this.spr_u2022_
               + sprsun.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z*\u001f)\u000f1\b=\tx\u001f \u001b;\u000e4\u0003x")
               + this.spr_u00AC_
               + spruip.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001egGq[v\u001ejX%wS")
         );
      }

      byte[] abyte1;
      if ((abyte1 = sprtpkx__local244_14.spr_u2447_/* $VF was: spr⑇ */()).length != this.spr_u2122_) {
         throw new IllegalArgumentException(
            this.spr_u2022_ + sprsun.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u0011=\u0003x\u0017-\t,Z:\u001fx") + this.spr_u2122_ + spruip.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\\|J`M%RjPb")
         );
      }

      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(new sprfdl(this.spr_u2589_/* $VF was: spr▉ */(), 128, sprbj, sprlrk.spr_u251C__u2446_/* $VF was: spr├⑆ */((boolean)i)));
      this.spr_u2046_ = sprpxe.spr_u251B__u2021_/* $VF was: spr┛‡ */(abyte, 0);
      this.spr_u00A7_ = sprpxe.spr_u251B__u2021_/* $VF was: spr┛‡ */(abyte, 8);
      sprokl sprokl;
      if (this.spr_u2122_ == 16) {
         sprokl = this;
         this.spr_u2031_ = sprpxe.spr_u251B__u2021_/* $VF was: spr┛‡ */(abyte1, 0);
         this.spr_u203B_ = sprpxe.spr_u251B__u2021_/* $VF was: spr┛‡ */(abyte1, 8);
      } else {
         if (this.spr_u2122_ != 20) {
            throw new IllegalStateException();
         }

         sprokl = this;
         this.spr_uFEFF__u2014_ = sprpxe.spr_u246B__u201D_/* $VF was: spr⑫” */(abyte1, 0);
         this.spr_u2031_ = sprpxe.spr_u251B__u2021_/* $VF was: spr┛‡ */(abyte1, 4);
         this.spr_u203B_ = sprpxe.spr_u251B__u2021_/* $VF was: spr┛‡ */(abyte1, 12);
      }

      sprokl.spr_uFE3B_ = i ? sprxcl.spr_u00A9_ : sprxcl.spr_u201C_;
      this.spr_uFEFF__u2014__u06E9_/* $VF was: spr﻿—۩ */(true);
   }

   @Override
   public void spr_u2555_/* $VF was: spr╕ */(byte i) {
      this.spr_u25D1__u2446_/* $VF was: spr◑⑆ */();
      this.spr_u2026_[this.spr_u2021_] = (byte)i;
      if (++this.spr_u2021_ == this.spr_u201D_) {
         this.spr_u2440__u244A_/* $VF was: spr⑀⑊ */(this.spr_u2026_, 0);
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_uFEFF__u2014__u06E9_/* $VF was: spr﻿—۩ */(true);
   }

   @Override
   public int spr_u257E_(byte[] arg0, int arg1) throws java.lang.IllegalStateException, com.spire.presentation.packages.sprull, com.spire.presentation.packages.sprddl {
      boolean recoveredValue0 = this.spr_u2046__u2447_();
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         int recoveredValue1 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2021_;
         int recoveredValue2 = ((com.spire.presentation.packages.sprokl)(this)).spr_u00AC_;
         int recoveredValue3 = (recoveredValue1 + recoveredValue2);
         int recoveredValue4 = recoveredValue3;
         int recoveredValue5 = (arg1 + recoveredValue4);
         int recoveredValue6 = arg0.length;
         if (!(recoveredValue5 <= recoveredValue6)) {
            com.spire.presentation.packages.sprwjl recoveredValue10 = new com.spire.presentation.packages.sprwjl((java.lang.String)((com.spire.presentation.packages.sprsun.spr_u2156__u201C_((java.lang.String)(("7\u000f,\n-\u000ex\u0018-\u001c>\u001f*Z,\u00157Z+\u00127\b,"))))));
            throw recoveredValue10;
         }
         byte[] recoveredValue11 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2026_;
         int recoveredValue12 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2021_;
         this.spr_u232C__u244A_((byte[])(recoveredValue11), (int)(0), (int)(recoveredValue12), (byte[])(arg0), (int)(arg1));
         int recoveredValue13 = ((com.spire.presentation.packages.sprokl)(this)).spr_u00AC_;
         byte[] recoveredValue14 = new byte[recoveredValue13];
         ((com.spire.presentation.packages.sprokl)(this)).spr_u203C_ = recoveredValue14;
         long recoveredValue15 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2013_;
         byte[] recoveredValue16 = ((com.spire.presentation.packages.sprokl)(this)).spr_u203C_;
         com.spire.presentation.packages.sprpxe.spr_u232B__u201D_((long)(recoveredValue15), (byte[])(recoveredValue16), (int)(0));
         long recoveredValue17 = ((com.spire.presentation.packages.sprokl)(this)).spr_u201C_;
         byte[] recoveredValue18 = ((com.spire.presentation.packages.sprokl)(this)).spr_u203C_;
         com.spire.presentation.packages.sprpxe.spr_u232B__u201D_((long)(recoveredValue17), (byte[])(recoveredValue18), (int)(8));
         byte[] recoveredValue19 = ((com.spire.presentation.packages.sprokl)(this)).spr_u203C_;
         int recoveredValue20 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2021_;
         int recoveredValue21 = (arg1 + recoveredValue20);
         int recoveredValue22 = ((com.spire.presentation.packages.sprokl)(this)).spr_u00AC_;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue19), (int)(0), (java.lang.Object)(arg0), (int)(recoveredValue21), (int)(recoveredValue22));
         this.spr_uFEFF__u2014__u06E9_((boolean)(((0 & 1) != 0)));
         return (int)(recoveredValue4);
      }
      int recoveredValue23 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2021_;
      int recoveredValue24 = ((com.spire.presentation.packages.sprokl)(this)).spr_u00AC_;
      if (!(recoveredValue23 >= recoveredValue24)) {
         com.spire.presentation.packages.sprull recoveredValue28 = new com.spire.presentation.packages.sprull((java.lang.String)((com.spire.presentation.packages.spruip.spr_u2156__u201C_((java.lang.String)(("ZdJd\u001eqQj\u001evVjLq"))))));
         throw recoveredValue28;
      }
      int recoveredValue29 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2021_;
      int recoveredValue30 = ((com.spire.presentation.packages.sprokl)(this)).spr_u00AC_;
      int recoveredValue31 = (recoveredValue29 - recoveredValue30);
      ((com.spire.presentation.packages.sprokl)(this)).spr_u2021_ = recoveredValue31;
      int recoveredValue32 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2021_;
      int recoveredValue33 = recoveredValue32;
      int recoveredValue34 = (arg1 + recoveredValue33);
      int recoveredValue35 = arg0.length;
      if (!(recoveredValue34 <= recoveredValue35)) {
         com.spire.presentation.packages.sprwjl recoveredValue39 = new com.spire.presentation.packages.sprwjl((java.lang.String)((com.spire.presentation.packages.sprsun.spr_u2156__u201C_((java.lang.String)(("7\u000f,\n-\u000ex\u0018-\u001c>\u001f*Z,\u00157Z+\u00127\b,"))))));
         throw recoveredValue39;
      }
      byte[] recoveredValue40 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2026_;
      int recoveredValue41 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2021_;
      this.spr_u2447__u2449_((byte[])(recoveredValue40), (int)(0), (int)(recoveredValue41), (byte[])(arg0), (int)(arg1));
      long recoveredValue42 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2013_;
      byte[] recoveredValue43 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2026_;
      int recoveredValue44 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2021_;
      long recoveredValue45 = com.spire.presentation.packages.sprpxe.spr_u251B__u2021_((byte[])(recoveredValue43), (int)(recoveredValue44));
      long recoveredValue46 = (recoveredValue42 ^ recoveredValue45);
      ((com.spire.presentation.packages.sprokl)(this)).spr_u2013_ = recoveredValue46;
      long recoveredValue47 = ((com.spire.presentation.packages.sprokl)(this)).spr_u201C_;
      byte[] recoveredValue48 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2026_;
      int recoveredValue49 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2021_;
      int recoveredValue50 = (recoveredValue49 + 8);
      long recoveredValue51 = com.spire.presentation.packages.sprpxe.spr_u251B__u2021_((byte[])(recoveredValue48), (int)(recoveredValue50));
      long recoveredValue52 = (recoveredValue47 ^ recoveredValue51);
      ((com.spire.presentation.packages.sprokl)(this)).spr_u201C_ = recoveredValue52;
      long recoveredValue53 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2013_;
      long recoveredValue54 = ((com.spire.presentation.packages.sprokl)(this)).spr_u201C_;
      long recoveredValue55 = (recoveredValue53 | recoveredValue54);
      int recoveredValue56 = (recoveredValue55 > 0L ? 1 : recoveredValue55 == 0L ? 0 : -1);
      if (!(recoveredValue56 == 0)) {
         com.spire.presentation.packages.sprull recoveredValue69 = new com.spire.presentation.packages.sprull((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spruip.spr_u2156__u201C_((java.lang.String)(("h_f\u001efV`]n\u001elP%"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprokl)(this)).spr_u2589_())))))).append((java.lang.String)((com.spire.presentation.packages.sprsun.spr_u2156__u201C_((java.lang.String)(("x\u001c9\u00134\u001f<"))))))))).toString())));
         throw recoveredValue69;
      }
      this.spr_uFEFF__u2014__u06E9_((boolean)(((1 & 1) != 0)));
      return (int)(recoveredValue33);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u2023_;
   }

   public int spr_u25A0__u2449_/* $VF was: spr■⑉ */() {
      return this.spr_u2122_;
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u203C_;
   }

   public String spr_u2020__u244A_/* $VF was: spr†⑊ */() {
      return sprsun.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fiTj");
   }

   private void spr_uFEFF__u2014__u06E9_(boolean arg0) {
      if (arg0) {
         this.spr_u203C_ = null;
      }

      sproze.spr_u2579__uFE3C_(this.spr_u2026_);
      this.spr_u2021_ = 0;
      sprokl var10000;
      switch (spriml.spr_u201D_[this.spr_uFE3B_.ordinal()]) {
         case 1:
         case 2:
            var10000 = this;
            break;
         case 3:
         case 6:
         case 8:
            var10000 = this;


            this.spr_uFE3B_ = sprxcl.spr_u201C_;
            break;
         case 4:
         case 5:
         case 7:
            this.spr_uFE3B_ = sprxcl.spr_u2026_;
            return;
         default:
            throw new IllegalStateException((new StringBuilder()).insert(0, this.spr_u2589_()).append(spruip.spr_u2156__u201C_("\u001ek[`Zv\u001eqQ%\\`\u001elPlJl_iW\u007f[a")).toString());
      }

      var10000.spr_u2579__u2449_();
      if (this.spr_uFE3C_ != null) {
         this.spr_u233B__uFEFF__u2014_(this.spr_uFE3C_, 0, this.spr_uFE3C_.length);
      }

   }

   private void spr_u2555__u2449_(byte[] arg0, int arg1, byte[] arg2, int arg3) {
      if (arg3 + this.spr_u201D_ > arg2.length) {
         throw new sprwjl(sprsun.spr_u2156__u201C_("7\u000f,\n-\u000ex\u0018-\u001c>\u001f*Z,\u00157Z+\u00127\b,"));
      } else {
         long var5;
         long var10001 = var5 = sprpxe.spr_u251B__u2021_(arg0, arg1);
         sprpxe.spr_u232B__u201D_(this.spr_u2020_ ^ var5, arg2, arg3);
         this.spr_u2020_ = var10001;
         if (this.spr_u201D_ == 16) {
            long var7;
            var10001 = var7 = sprpxe.spr_u251B__u2021_(arg0, arg1 + 8);
            sprpxe.spr_u232B__u201D_(this.spr_u00B6_ ^ var7, arg2, arg3 + 8);
            this.spr_u00B6_ = var10001;
         }

         this.spr_u2521__u2449_(this.spr_u2019_);
      }
   }

   private void spr_u2440__u244A_(byte[] arg0, int arg1) {
      this.spr_u2020_ ^= sprpxe.spr_u251B__u2021_(arg0, arg1);
      if (this.spr_u201D_ == 16) {
         this.spr_u00B6_ ^= sprpxe.spr_u251B__u2021_(arg0, 8 + arg1);
      }

      this.spr_u2521__u2449_(this.spr_u2019_);
   }

   private /* synthetic */ boolean spr_u2046__u2447_() {
        switch (spriml.spr_u201D_[this.spr_uFE3B_.ordinal()]) {
            case 1: 
            case 3: {
                this.spr_u250D__u244A_(sprxcl.spr_u2031_);
                return false;
            }
            case 2: 
            case 4: {
                this.spr_u250D__u244A_(sprxcl.spr_u2018_);
                return true;
            }
            case 6: {
                return false;
            }
            case 7: {
                return true;
            }
            case 5: {
                throw new IllegalStateException(new StringBuilder().insert(0, this.spr_u2589_()).append(spruip.spr_u2156__u201C_((String)"\u001ef_kPjJ%\\`\u001ew[pM`Z%XjL%[k]wGuJlQk")).toString());
            }
        }
        throw new IllegalStateException(new StringBuilder().insert(0, this.spr_u2589_()).append(sprsun.spr_u2156__u201C_((String)"Z6\u001f=\u001e+Z,\u0015x\u0018=Z1\u00141\u000e1\u001b4\u0013\"\u001f<")).toString());
    }

   private /* synthetic */ void spr_u21C7__u244A_(byte[] arg0, int arg1, byte[] arg2, int arg3) {
        if (arg3 + this.spr_u201D_ > arg2.length) {
            throw new sprwjl(spruip.spr_u2156__u201C_((String)"jKqNpJ%\\pXc[w\u001eqQj\u001evVjLq"));
        }
        sprokl sprokl2 = this;
        sprokl2.spr_u2020_ ^= sprpxe.spr_u251B__u2021_((byte[])arg0, (int)arg1);
        sprpxe.spr_u232B__u201D_((long)sprokl2.spr_u2020_, (byte[])arg2, (int)arg3);
        if (sprokl2.spr_u201D_ == 16) {
            sprokl sprokl3 = this;
            sprokl3.spr_u00B6_ ^= sprpxe.spr_u251B__u2021_((byte[])arg0, (int)(arg1 + 8));
            sprpxe.spr_u232B__u201D_((long)sprokl3.spr_u00B6_, (byte[])arg2, (int)(arg3 + 8));
        }
        sprokl sprokl4 = this;
        sprokl4.spr_u2521__u2449_(sprokl4.spr_u2019_);
    }

   private /* synthetic */ void spr_u25D1__u2446_() {
        switch (spriml.spr_u201D_[this.spr_uFE3B_.ordinal()]) {
            case 1: {
                this.spr_uFE3B_ = sprxcl.spr_u2019_;
                return;
            }
            case 2: {
                this.spr_uFE3B_ = sprxcl.spr_u00B6_;
                return;
            }
            case 3: 
            case 4: {
                return;
            }
            case 5: {
                throw new IllegalStateException(new StringBuilder().insert(0, this.spr_u2589_()).append(sprsun.spr_u2156__u201C_((String)"Z;\u001b6\u00147\u000ex\u0018=Z*\u001f-\t=\u001ex\u001c7\bx\u001f6\u0019*\u0003(\u000e1\u00156")).toString());
            }
        }
        throw new IllegalStateException(new StringBuilder().insert(0, this.spr_u2589_()).append(spruip.spr_u2156__u201C_((String)"\u001ek[`Zv\u001eqQ%\\`\u001elPlJl_iW\u007f[a")).toString());
    }

   private /* synthetic */ void spr_u2521__u2449_(int arg0) {
        if (arg0 >= 8) {
            if (arg0 == 12) {
                sprokl sprokl2 = this;
                sprokl sprokl3 = this;
                sprokl3.spr_u2517__u2449_(240L);
                sprokl3.spr_u2517__u2449_(225L);
                sprokl2.spr_u2517__u2449_(210L);
                sprokl2.spr_u2517__u2449_(195L);
            }
            this.spr_u2517__u2449_(180L);
            this.spr_u2517__u2449_(165L);
        }
        sprokl sprokl4 = this;
        sprokl sprokl5 = this;
        this.spr_u2517__u2449_(150L);
        sprokl5.spr_u2517__u2449_(135L);
        sprokl5.spr_u2517__u2449_(120L);
        sprokl4.spr_u2517__u2449_(105L);
        sprokl4.spr_u2517__u2449_(90L);
        this.spr_u2517__u2449_(75L);
    }

   private /* synthetic */ void spr_u2517__u2449_(long arg0) {
        sprokl sprokl2 = this;
        long l = sprokl2.spr_u2020_ ^ this.spr_u00B6_ ^ this.spr_u00A9_ ^ this.spr_u2013_ ^ arg0 ^ this.spr_u00B6_ & (this.spr_u2020_ ^ this.spr_u00A9_ ^ this.spr_u201C_ ^ arg0);
        sprokl sprokl3 = this;
        long l2 = sprokl2.spr_u2020_ ^ sprokl3.spr_u00A9_ ^ this.spr_u2013_ ^ this.spr_u201C_ ^ arg0 ^ (this.spr_u00B6_ ^ this.spr_u00A9_ ^ arg0) & (this.spr_u00B6_ ^ this.spr_u2013_);
        long l3 = sprokl3.spr_u00B6_ ^ this.spr_u00A9_ ^ this.spr_u201C_ ^ arg0 ^ this.spr_u2013_ & this.spr_u201C_;
        long l4 = sprokl2.spr_u2020_ ^ this.spr_u00B6_ ^ this.spr_u00A9_ ^ arg0 ^ (this.spr_u2020_ ^ 0xFFFFFFFFFFFFFFFFL) & (this.spr_u2013_ ^ this.spr_u201C_);
        long l5 = sprokl2.spr_u00B6_ ^ this.spr_u2013_ ^ this.spr_u201C_ ^ (this.spr_u2020_ ^ this.spr_u201C_) & this.spr_u00B6_;
        long l6 = l;
        sprokl2.spr_u2020_ = l6 ^ sprtwe.spr_u233B__u222C_((long)l6, (int)19) ^ sprtwe.spr_u233B__u222C_((long)l, (int)28);
        long l7 = l2;
        sprokl2.spr_u00B6_ = l7 ^ sprtwe.spr_u233B__u222C_((long)l7, (int)39) ^ sprtwe.spr_u233B__u222C_((long)l2, (int)61);
        long l8 = l3;
        sprokl2.spr_u00A9_ = l8 ^ sprtwe.spr_u233B__u222C_((long)l8, (int)1) ^ sprtwe.spr_u233B__u222C_((long)l3, (int)6) ^ 0xFFFFFFFFFFFFFFFFL;
        long l9 = l4;
        sprokl2.spr_u2013_ = l9 ^ sprtwe.spr_u233B__u222C_((long)l9, (int)10) ^ sprtwe.spr_u233B__u222C_((long)l4, (int)17);
        long l10 = l5;
        sprokl2.spr_u201C_ = l10 ^ sprtwe.spr_u233B__u222C_((long)l10, (int)7) ^ sprtwe.spr_u233B__u222C_((long)l5, (int)41);
    }

   private /* synthetic */ void spr_u250D__u244A_(sprxcl arg0) {
        switch (spriml.spr_u201D_[this.spr_uFE3B_.ordinal()]) {
            case 3: 
            case 4: {
                sprokl sprokl2;
                sprokl sprokl3 = this;
                sprokl3.spr_u2026_[sprokl3.spr_u2021_] = -128;
                if (sprokl3.spr_u2021_ >= 8) {
                    sprokl sprokl4 = this;
                    sprokl2 = sprokl4;
                    sprokl4.spr_u2020_ ^= sprpxe.spr_u251B__u2021_((byte[])this.spr_u2026_, (int)0);
                    sprokl4.spr_u00B6_ ^= sprpxe.spr_u251B__u2021_((byte[])this.spr_u2026_, (int)8) & -1L << 56 - (this.spr_u2021_ - 8 << 3);
                } else {
                    sprokl sprokl5 = this;
                    sprokl2 = sprokl5;
                    sprokl5.spr_u2020_ ^= sprpxe.spr_u251B__u2021_((byte[])this.spr_u2026_, (int)0) & -1L << 56 - (this.spr_u2021_ << 3);
                }
                sprokl2.spr_u2521__u2449_(this.spr_u2019_);
                sprokl sprokl6 = this;
                break;
            }
            default: {
                sprokl sprokl6 = this;
            }
        }
        this.spr_u201C_ ^= 1L;
        sprokl sprokl7 = this;
        sprokl7.spr_u2021_ = 0;
        sprokl7.spr_uFE3B_ = arg0;
    }

   private void spr_u2579__u2449_() {
      long recoveredValue0 = this.spr_u00AE_;
      this.spr_u2020_ = recoveredValue0;
      int recoveredValue1 = this.spr_u2122_;
      if (recoveredValue1 != 20) {
         long recoveredValue2 = this.spr_u2031_;
         this.spr_u00B6_ = recoveredValue2;
         long recoveredValue3 = this.spr_u203B_;
         this.spr_u00A9_ = recoveredValue3;
         long recoveredValue4 = this.spr_u2046_;
         this.spr_u2013_ = recoveredValue4;
         long recoveredValue5 = this.spr_u00A7_;
         this.spr_u201C_ = recoveredValue5;
         this.spr_u2521__u2449_((int)(12));
         int recoveredValue6 = this.spr_u2122_;
         if (recoveredValue6 != 20) {
            long recoveredValue7 = this.spr_u2013_;
            long recoveredValue8 = this.spr_u2031_;
            long recoveredValue9 = (recoveredValue7 ^ recoveredValue8);
            this.spr_u2013_ = recoveredValue9;
            long recoveredValue10 = this.spr_u201C_;
            long recoveredValue11 = this.spr_u203B_;
            long recoveredValue12 = (recoveredValue10 ^ recoveredValue11);
            this.spr_u201C_ = recoveredValue12;
            return;
         } else {
            long recoveredValue13 = this.spr_u00A9_;
            long recoveredValue14 = this.spr_uFEFF__u2014_;
            long recoveredValue15 = (recoveredValue13 ^ recoveredValue14);
            this.spr_u00A9_ = recoveredValue15;
            long recoveredValue16 = this.spr_u2013_;
            long recoveredValue17 = this.spr_u2031_;
            long recoveredValue18 = (recoveredValue16 ^ recoveredValue17);
            this.spr_u2013_ = recoveredValue18;
            long recoveredValue19 = this.spr_u201C_;
            long recoveredValue20 = this.spr_u203B_;
            long recoveredValue21 = (recoveredValue19 ^ recoveredValue20);
            this.spr_u201C_ = recoveredValue21;
            return;
         }
      } else {
         long recoveredValue22 = this.spr_u2020_;
         long recoveredValue23 = this.spr_uFEFF__u2014_;
         long recoveredValue24 = (recoveredValue22 ^ recoveredValue23);
         this.spr_u2020_ = recoveredValue24;
         long recoveredValue25 = this.spr_u2031_;
         this.spr_u00B6_ = recoveredValue25;
         long recoveredValue26 = this.spr_u203B_;
         this.spr_u00A9_ = recoveredValue26;
         long recoveredValue27 = this.spr_u2046_;
         this.spr_u2013_ = recoveredValue27;
         long recoveredValue28 = this.spr_u00A7_;
         this.spr_u201C_ = recoveredValue28;
         this.spr_u2521__u2449_((int)(12));
         int recoveredValue29 = this.spr_u2122_;
         if (recoveredValue29 != 20) {
            long recoveredValue30 = this.spr_u2013_;
            long recoveredValue31 = this.spr_u2031_;
            long recoveredValue32 = (recoveredValue30 ^ recoveredValue31);
            this.spr_u2013_ = recoveredValue32;
            long recoveredValue33 = this.spr_u201C_;
            long recoveredValue34 = this.spr_u203B_;
            long recoveredValue35 = (recoveredValue33 ^ recoveredValue34);
            this.spr_u201C_ = recoveredValue35;
            return;
         } else {
            long recoveredValue36 = this.spr_u00A9_;
            long recoveredValue37 = this.spr_uFEFF__u2014_;
            long recoveredValue38 = (recoveredValue36 ^ recoveredValue37);
            this.spr_u00A9_ = recoveredValue38;
            long recoveredValue39 = this.spr_u2013_;
            long recoveredValue40 = this.spr_u2031_;
            long recoveredValue41 = (recoveredValue39 ^ recoveredValue40);
            this.spr_u2013_ = recoveredValue41;
            long recoveredValue42 = this.spr_u201C_;
            long recoveredValue43 = this.spr_u203B_;
            long recoveredValue44 = (recoveredValue42 ^ recoveredValue43);
            this.spr_u201C_ = recoveredValue44;
            return;
         }
      }
   }

   private void spr_u232C__u244A_(byte[] arg0, int arg1, int arg2, byte[] arg3, int arg4) {
      if (arg2 < 8) {
         long recoveredValue0 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2020_;
         long recoveredValue1 = this.spr_u215E__u2449_((int)(arg2));
         long recoveredValue2 = (recoveredValue0 ^ recoveredValue1);
         ((com.spire.presentation.packages.sprokl)(this)).spr_u2020_ = recoveredValue2;
         if (arg2 == 0) {
            com.spire.presentation.packages.sprxcl recoveredValue3 = com.spire.presentation.packages.sprxcl.spr_u2026_;
            this.spr_u2515__u2449_((com.spire.presentation.packages.sprxcl)(recoveredValue3));
            return;
         } else {
            long recoveredValue4 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2020_;
            long recoveredValue5 = com.spire.presentation.packages.sprpxe.spr_u25CF__u222C_((byte[])(arg0), (int)(arg1), (int)(arg2));
            long recoveredValue6 = (recoveredValue4 ^ recoveredValue5);
            ((com.spire.presentation.packages.sprokl)(this)).spr_u2020_ = recoveredValue6;
            long recoveredValue7 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2020_;
            com.spire.presentation.packages.sprpxe.spr_u2476__u222C_((long)(recoveredValue7), (byte[])(arg3), (int)(arg4), (int)(arg2));
            com.spire.presentation.packages.sprxcl recoveredValue8 = com.spire.presentation.packages.sprxcl.spr_u2026_;
            this.spr_u2515__u2449_((com.spire.presentation.packages.sprxcl)(recoveredValue8));
            return;
         }
      } else {
         long recoveredValue9 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2020_;
         long recoveredValue10 = com.spire.presentation.packages.sprpxe.spr_u251B__u2021_((byte[])(arg0), (int)(arg1));
         long recoveredValue11 = (recoveredValue9 ^ recoveredValue10);
         ((com.spire.presentation.packages.sprokl)(this)).spr_u2020_ = recoveredValue11;
         long recoveredValue12 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2020_;
         int recoveredValue13 = arg1 + (8);
         int recoveredValue14 = arg2 + (-8);
         com.spire.presentation.packages.sprpxe.spr_u232B__u201D_((long)(recoveredValue12), (byte[])(arg3), (int)(arg4));
         int recoveredValue15 = arg4 + (8);
         long recoveredValue16 = ((com.spire.presentation.packages.sprokl)(this)).spr_u00B6_;
         long recoveredValue17 = this.spr_u215E__u2449_((int)(recoveredValue14));
         long recoveredValue18 = (recoveredValue16 ^ recoveredValue17);
         ((com.spire.presentation.packages.sprokl)(this)).spr_u00B6_ = recoveredValue18;
         if (recoveredValue14 == 0) {
            com.spire.presentation.packages.sprxcl recoveredValue19 = com.spire.presentation.packages.sprxcl.spr_u2026_;
            this.spr_u2515__u2449_((com.spire.presentation.packages.sprxcl)(recoveredValue19));
            return;
         } else {
            long recoveredValue20 = ((com.spire.presentation.packages.sprokl)(this)).spr_u00B6_;
            long recoveredValue21 = com.spire.presentation.packages.sprpxe.spr_u25CF__u222C_((byte[])(arg0), (int)(recoveredValue13), (int)(recoveredValue14));
            long recoveredValue22 = (recoveredValue20 ^ recoveredValue21);
            ((com.spire.presentation.packages.sprokl)(this)).spr_u00B6_ = recoveredValue22;
            long recoveredValue23 = ((com.spire.presentation.packages.sprokl)(this)).spr_u00B6_;
            com.spire.presentation.packages.sprpxe.spr_u2476__u222C_((long)(recoveredValue23), (byte[])(arg3), (int)(recoveredValue15), (int)(recoveredValue14));
            com.spire.presentation.packages.sprxcl recoveredValue24 = com.spire.presentation.packages.sprxcl.spr_u2026_;
            this.spr_u2515__u2449_((com.spire.presentation.packages.sprxcl)(recoveredValue24));
            return;
         }
      }
   }

   private void spr_u2447__u2449_(byte[] arg0, int arg1, int arg2, byte[] arg3, int arg4) {
      if (arg2 < 8) {
         long recoveredValue0 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2020_;
         long recoveredValue1 = this.spr_u215E__u2449_((int)(arg2));
         long recoveredValue2 = (recoveredValue0 ^ recoveredValue1);
         ((com.spire.presentation.packages.sprokl)(this)).spr_u2020_ = recoveredValue2;
         if (arg2 == 0) {
            com.spire.presentation.packages.sprxcl recoveredValue3 = com.spire.presentation.packages.sprxcl.spr_u201D_;
            this.spr_u2515__u2449_((com.spire.presentation.packages.sprxcl)(recoveredValue3));
            return;
         } else {
            long recoveredValue4 = com.spire.presentation.packages.sprpxe.spr_u25CF__u222C_((byte[])(arg0), (int)(arg1), (int)(arg2));
            long recoveredValue5 = recoveredValue4;
            long recoveredValue6 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2020_;
            long recoveredValue7 = (recoveredValue6 ^ recoveredValue5);
            ((com.spire.presentation.packages.sprokl)(this)).spr_u2020_ = recoveredValue7;
            long recoveredValue8 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2020_;
            com.spire.presentation.packages.sprpxe.spr_u2476__u222C_((long)(recoveredValue8), (byte[])(arg3), (int)(arg4), (int)(arg2));
            long recoveredValue9 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2020_;
            int recoveredValue10 = (arg2 << 3);
            long recoveredValue11 = (-1L >>> recoveredValue10);
            long recoveredValue12 = (recoveredValue9 & recoveredValue11);
            ((com.spire.presentation.packages.sprokl)(this)).spr_u2020_ = recoveredValue12;
            long recoveredValue13 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2020_;
            long recoveredValue14 = (recoveredValue13 ^ recoveredValue5);
            ((com.spire.presentation.packages.sprokl)(this)).spr_u2020_ = recoveredValue14;
            com.spire.presentation.packages.sprxcl recoveredValue15 = com.spire.presentation.packages.sprxcl.spr_u201D_;
            this.spr_u2515__u2449_((com.spire.presentation.packages.sprxcl)(recoveredValue15));
            return;
         }
      } else {
         long recoveredValue16 = com.spire.presentation.packages.sprpxe.spr_u251B__u2021_((byte[])(arg0), (int)(arg1));
         long recoveredValue17 = recoveredValue16;
         long recoveredValue18 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2020_;
         long recoveredValue19 = (recoveredValue18 ^ recoveredValue17);
         ((com.spire.presentation.packages.sprokl)(this)).spr_u2020_ = recoveredValue19;
         long recoveredValue20 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2020_;
         int recoveredValue21 = arg1 + (8);
         int recoveredValue22 = arg2 + (-8);
         com.spire.presentation.packages.sprpxe.spr_u232B__u201D_((long)(recoveredValue20), (byte[])(arg3), (int)(arg4));
         ((com.spire.presentation.packages.sprokl)(this)).spr_u2020_ = recoveredValue16;
         int recoveredValue23 = arg4 + (8);
         long recoveredValue24 = ((com.spire.presentation.packages.sprokl)(this)).spr_u00B6_;
         long recoveredValue25 = this.spr_u215E__u2449_((int)(recoveredValue22));
         long recoveredValue26 = (recoveredValue24 ^ recoveredValue25);
         ((com.spire.presentation.packages.sprokl)(this)).spr_u00B6_ = recoveredValue26;
         if (recoveredValue22 == 0) {
            com.spire.presentation.packages.sprxcl recoveredValue27 = com.spire.presentation.packages.sprxcl.spr_u201D_;
            this.spr_u2515__u2449_((com.spire.presentation.packages.sprxcl)(recoveredValue27));
            return;
         } else {
            long recoveredValue28 = com.spire.presentation.packages.sprpxe.spr_u25CF__u222C_((byte[])(arg0), (int)(recoveredValue21), (int)(recoveredValue22));
            long recoveredValue29 = recoveredValue28;
            long recoveredValue30 = ((com.spire.presentation.packages.sprokl)(this)).spr_u00B6_;
            long recoveredValue31 = (recoveredValue30 ^ recoveredValue29);
            ((com.spire.presentation.packages.sprokl)(this)).spr_u00B6_ = recoveredValue31;
            long recoveredValue32 = ((com.spire.presentation.packages.sprokl)(this)).spr_u00B6_;
            com.spire.presentation.packages.sprpxe.spr_u2476__u222C_((long)(recoveredValue32), (byte[])(arg3), (int)(recoveredValue23), (int)(recoveredValue22));
            long recoveredValue33 = ((com.spire.presentation.packages.sprokl)(this)).spr_u00B6_;
            int recoveredValue34 = (recoveredValue22 << 3);
            long recoveredValue35 = (-1L >>> recoveredValue34);
            long recoveredValue36 = (recoveredValue33 & recoveredValue35);
            ((com.spire.presentation.packages.sprokl)(this)).spr_u00B6_ = recoveredValue36;
            long recoveredValue37 = ((com.spire.presentation.packages.sprokl)(this)).spr_u00B6_;
            long recoveredValue38 = (recoveredValue37 ^ recoveredValue29);
            ((com.spire.presentation.packages.sprokl)(this)).spr_u00B6_ = recoveredValue38;
            com.spire.presentation.packages.sprxcl recoveredValue39 = com.spire.presentation.packages.sprxcl.spr_u201D_;
            this.spr_u2515__u2449_((com.spire.presentation.packages.sprxcl)(recoveredValue39));
            return;
         }
      }
   }

   private long spr_u215E__u2449_(int arg0) {
      int recoveredValue0 = (arg0 << 3);
      int recoveredValue1 = (56 - recoveredValue0);
      long recoveredValue2 = (128L << recoveredValue1);
      return (long)(recoveredValue2);
   }

   private void spr_u2515__u2449_(com.spire.presentation.packages.sprxcl arg0) {
      int[] recoveredValue0 = com.spire.presentation.packages.spriml.spr_u2031_;
      com.spire.presentation.packages.sprkdl recoveredValue1 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2022_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprkdl)(recoveredValue1)).ordinal();
      int recoveredValue3 = recoveredValue0[recoveredValue2];
      switch (recoveredValue3) {
         case 1: {
         com.spire.presentation.packages.sprokl recoveredValue4 = (com.spire.presentation.packages.sprokl)(this);
         looprecoveredValue5: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprokl recoveredValue6 = (com.spire.presentation.packages.sprokl)(recoveredValue4);
               recoveredValue4 = recoveredValue6;
               continue looprecoveredValue5;
            } else {
               long recoveredValue7 = ((com.spire.presentation.packages.sprokl)(recoveredValue4)).spr_u00B6_;
               long recoveredValue8 = ((com.spire.presentation.packages.sprokl)(this)).spr_uFEFF__u2014_;
               long recoveredValue9 = (recoveredValue8 << 32);
               long recoveredValue10 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2031_;
               long recoveredValue11 = (recoveredValue10 >> 32);
               long recoveredValue12 = (recoveredValue9 | recoveredValue11);
               long recoveredValue13 = (recoveredValue7 ^ recoveredValue12);
               ((com.spire.presentation.packages.sprokl)(recoveredValue4)).spr_u00B6_ = recoveredValue13;
               long recoveredValue14 = ((com.spire.presentation.packages.sprokl)(recoveredValue4)).spr_u00A9_;
               long recoveredValue15 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2031_;
               long recoveredValue16 = (recoveredValue15 << 32);
               long recoveredValue17 = ((com.spire.presentation.packages.sprokl)(this)).spr_u203B_;
               long recoveredValue18 = (recoveredValue17 >> 32);
               long recoveredValue19 = (recoveredValue16 | recoveredValue18);
               long recoveredValue20 = (recoveredValue14 ^ recoveredValue19);
               ((com.spire.presentation.packages.sprokl)(recoveredValue4)).spr_u00A9_ = recoveredValue20;
               long recoveredValue21 = ((com.spire.presentation.packages.sprokl)(recoveredValue4)).spr_u2013_;
               long recoveredValue22 = ((com.spire.presentation.packages.sprokl)(this)).spr_u203B_;
               long recoveredValue23 = (recoveredValue22 << 32);
               long recoveredValue24 = (recoveredValue21 ^ recoveredValue23);
               ((com.spire.presentation.packages.sprokl)(recoveredValue4)).spr_u2013_ = recoveredValue24;
               recoveredValue4.spr_u2521__u2449_((int)(12));
               long recoveredValue25 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2013_;
               long recoveredValue26 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2031_;
               long recoveredValue27 = (recoveredValue25 ^ recoveredValue26);
               ((com.spire.presentation.packages.sprokl)(this)).spr_u2013_ = recoveredValue27;
               long recoveredValue28 = ((com.spire.presentation.packages.sprokl)(this)).spr_u201C_;
               long recoveredValue29 = ((com.spire.presentation.packages.sprokl)(this)).spr_u203B_;
               long recoveredValue30 = (recoveredValue28 ^ recoveredValue29);
               ((com.spire.presentation.packages.sprokl)(this)).spr_u201C_ = recoveredValue30;
               ((com.spire.presentation.packages.sprokl)(this)).spr_uFE3B_ = arg0;
               return;
            }
         }
         }
         case 2: {
         long recoveredValue31 = ((com.spire.presentation.packages.sprokl)(this)).spr_u00A9_;
         long recoveredValue32 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2031_;
         long recoveredValue33 = (recoveredValue31 ^ recoveredValue32);
         ((com.spire.presentation.packages.sprokl)(this)).spr_u00A9_ = recoveredValue33;
         long recoveredValue34 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2013_;
         long recoveredValue35 = ((com.spire.presentation.packages.sprokl)(this)).spr_u203B_;
         long recoveredValue36 = (recoveredValue34 ^ recoveredValue35);
         ((com.spire.presentation.packages.sprokl)(this)).spr_u2013_ = recoveredValue36;
         this.spr_u2521__u2449_((int)(12));
         long recoveredValue37 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2013_;
         long recoveredValue38 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2031_;
         long recoveredValue39 = (recoveredValue37 ^ recoveredValue38);
         ((com.spire.presentation.packages.sprokl)(this)).spr_u2013_ = recoveredValue39;
         long recoveredValue40 = ((com.spire.presentation.packages.sprokl)(this)).spr_u201C_;
         long recoveredValue41 = ((com.spire.presentation.packages.sprokl)(this)).spr_u203B_;
         long recoveredValue42 = (recoveredValue40 ^ recoveredValue41);
         ((com.spire.presentation.packages.sprokl)(this)).spr_u201C_ = recoveredValue42;
         ((com.spire.presentation.packages.sprokl)(this)).spr_uFE3B_ = arg0;
         return;
         }
         case 3: {
         long recoveredValue43 = ((com.spire.presentation.packages.sprokl)(this)).spr_u00B6_;
         long recoveredValue44 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2031_;
         long recoveredValue45 = (recoveredValue43 ^ recoveredValue44);
         ((com.spire.presentation.packages.sprokl)(this)).spr_u00B6_ = recoveredValue45;
         long recoveredValue46 = ((com.spire.presentation.packages.sprokl)(this)).spr_u00A9_;
         long recoveredValue47 = ((com.spire.presentation.packages.sprokl)(this)).spr_u203B_;
         long recoveredValue48 = (recoveredValue46 ^ recoveredValue47);
         ((com.spire.presentation.packages.sprokl)(this)).spr_u00A9_ = recoveredValue48;
         this.spr_u2521__u2449_((int)(12));
         long recoveredValue49 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2013_;
         long recoveredValue50 = ((com.spire.presentation.packages.sprokl)(this)).spr_u2031_;
         long recoveredValue51 = (recoveredValue49 ^ recoveredValue50);
         ((com.spire.presentation.packages.sprokl)(this)).spr_u2013_ = recoveredValue51;
         long recoveredValue52 = ((com.spire.presentation.packages.sprokl)(this)).spr_u201C_;
         long recoveredValue53 = ((com.spire.presentation.packages.sprokl)(this)).spr_u203B_;
         long recoveredValue54 = (recoveredValue52 ^ recoveredValue53);
         ((com.spire.presentation.packages.sprokl)(this)).spr_u201C_ = recoveredValue54;
         ((com.spire.presentation.packages.sprokl)(this)).spr_uFE3B_ = arg0;
         return;
         }
         default: {
         java.lang.IllegalStateException recoveredValue56 = new java.lang.IllegalStateException();
         throw recoveredValue56;
         }
      }
   }
}
