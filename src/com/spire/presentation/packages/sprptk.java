package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprkpk;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprraja;
import com.spire.presentation.packages.sprxad;
import com.spire.presentation.packages.spryrk;
public class sprptk implements sprmr {
   private byte[] spr_u201C_;
   private byte[] spr_u2018_;
   private sprmr spr_u2020_;
   private int spr_u2026_;
   private boolean spr_u203C_;
   private boolean spr_u201D_ = false;
   private int spr_u2031_;

   public sprptk(sprmr sprmr) {
      this.spr_u2031_ = sprmr.spr_u257C_/* $VF was: spr╼ */();
      this.spr_u2020_ = sprmr;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprddl, IllegalStateException {
      return this.spr_u203C_ ? this.spr_u251E__u2447_/* $VF was: spr┞⑇ */(abyte, i, abyte1, j) : this.spr_u2586__u2447_/* $VF was: spr▆⑇ */(abyte, i, abyte1, j);
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      this.spr_u203C_ = (boolean)i;
      if (sprbj instanceof sprkpk) {
         sprkpk sprkpk;
         byte[] abyte;
         if ((abyte = (sprkpk = (sprkpk)sprbj).spr_u252A_/* $VF was: spr┪ */()).length < this.spr_u2031_) {
            throw new IllegalArgumentException(sprraja.spr_u2156__u201C_/* $VF was: spr⅖“ */("~0\\0C4Z4\\qCqC$]%\u000e3B>M:}8T4\u000em\u0013qC"));
         }

         this.spr_u2026_ = abyte.length;
         this.spr_u2023__u2449_/* $VF was: spr‣⑉ */();
         this.spr_u201C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
         System.arraycopy(this.spr_u201C_, 0, this.spr_u2018_, 0, this.spr_u201C_.length);
         if (sprkpk.spr_u25D1_/* $VF was: spr◑ */() != null) {
            this.spr_u2020_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprkpk.spr_u25D1_/* $VF was: spr◑ */());
         }
      } else {
         this.spr_u00B6__u2447_/* $VF was: spr¶⑇ */();
         this.spr_u2023__u2449_/* $VF was: spr‣⑉ */();
         System.arraycopy(this.spr_u201C_, 0, this.spr_u2018_, 0, this.spr_u201C_.length);
         if (sprbj != null) {
            this.spr_u2020_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprbj);
         }
      }

      this.spr_u201D_ = true;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u2020_.spr_u2589_/* $VF was: spr▉ */()).append(sprxad.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u0014;\u0014")).toString();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      if (this.spr_u201D_) {
         System.arraycopy(this.spr_u201C_, 0, this.spr_u2018_, 0, this.spr_u201C_.length);
         this.spr_u2020_.spr_u2504_/* $VF was: spr┄ */();
      }
   }

   private /* synthetic */ void spr_u2023__u2449_() {
        sprptk sprptk2 = this;
        sprptk2.spr_u2018_ = new byte[sprptk2.spr_u2026_];
        sprptk2.spr_u201C_ = new byte[sprptk2.spr_u2026_];
    }

   private void spr_u00B6__u2447_() {
      int recoveredValue0 = this.spr_u2031_;
      this.spr_u2026_ = recoveredValue0;
      return;
   }

   private int spr_u2586__u2447_(byte[] arg0, int arg1, byte[] arg2, int arg3) {
      byte[] recoveredValue0 = this.spr_u2018_;
      int recoveredValue1 = this.spr_u2031_;
      byte[] recoveredValue2 = com.spire.presentation.packages.spryrk.spr_u252F__u2447_((byte[])(recoveredValue0), (int)(recoveredValue1));
      byte[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = this.spr_u2031_;
      byte[] recoveredValue5 = com.spire.presentation.packages.spryrk.spr_u2120__u2447_((byte[])(arg0), (int)(recoveredValue4), (int)(arg1));
      byte[] recoveredValue6 = recoveredValue5;
      int recoveredValue7 = recoveredValue5.length;
      byte[] recoveredValue8 = new byte[recoveredValue7];
      byte[] recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprmr recoveredValue10 = this.spr_u2020_;
      int recoveredValue11 = ((com.spire.presentation.packages.sprmr)(recoveredValue10)).spr_u2543_((byte[])(recoveredValue6), (int)(0), (byte[])(recoveredValue9), (int)(0));
      byte[] recoveredValue12 = com.spire.presentation.packages.spryrk.spr_u252E__u2447_((byte[])(recoveredValue9), (byte[])(recoveredValue3));
      byte[] recoveredValue13 = recoveredValue12;
      int recoveredValue14 = recoveredValue13.length;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue13), (int)(0), (java.lang.Object)(arg2), (int)(arg3), (int)(recoveredValue14));
      int recoveredValue15 = arg2.length;
      int recoveredValue16 = recoveredValue13.length;
      int recoveredValue17 = (arg3 + recoveredValue16);
      if (recoveredValue15 <= recoveredValue17) {
         int recoveredValue18 = recoveredValue13.length;
         return (int)(recoveredValue18);
      } else {
         this.spr_u2583__u2447_((byte[])(recoveredValue6));
         int recoveredValue19 = recoveredValue13.length;
         return (int)(recoveredValue19);
      }
   }

   private int spr_u251E__u2447_(byte[] arg0, int arg1, byte[] arg2, int arg3) {
      byte[] recoveredValue0 = this.spr_u2018_;
      int recoveredValue1 = this.spr_u2031_;
      byte[] recoveredValue2 = com.spire.presentation.packages.spryrk.spr_u252F__u2447_((byte[])(recoveredValue0), (int)(recoveredValue1));
      byte[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = this.spr_u2031_;
      byte[] recoveredValue5 = com.spire.presentation.packages.spryrk.spr_u2120__u2447_((byte[])(arg0), (int)(recoveredValue4), (int)(arg1));
      byte[] recoveredValue6 = com.spire.presentation.packages.spryrk.spr_u252E__u2447_((byte[])(recoveredValue5), (byte[])(recoveredValue3));
      byte[] recoveredValue7 = recoveredValue6;
      int recoveredValue8 = recoveredValue6.length;
      byte[] recoveredValue9 = new byte[recoveredValue8];
      byte[] recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.sprmr recoveredValue11 = this.spr_u2020_;
      int recoveredValue12 = ((com.spire.presentation.packages.sprmr)(recoveredValue11)).spr_u2543_((byte[])(recoveredValue7), (int)(0), (byte[])(recoveredValue10), (int)(0));
      int recoveredValue13 = recoveredValue10.length;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue9), (int)(0), (java.lang.Object)(arg2), (int)(arg3), (int)(recoveredValue13));
      int recoveredValue14 = arg2.length;
      int recoveredValue15 = recoveredValue7.length;
      int recoveredValue16 = (arg3 + recoveredValue15);
      if (recoveredValue14 <= recoveredValue16) {
         int recoveredValue17 = recoveredValue10.length;
         return (int)(recoveredValue17);
      } else {
         this.spr_u2583__u2447_((byte[])(recoveredValue10));
         int recoveredValue18 = recoveredValue10.length;
         return (int)(recoveredValue18);
      }
   }

   private void spr_u2583__u2447_(byte[] arg0) {
      byte[] recoveredValue0 = this.spr_u2018_;
      int recoveredValue1 = this.spr_u2026_;
      int recoveredValue2 = this.spr_u2031_;
      int recoveredValue3 = (recoveredValue1 - recoveredValue2);
      byte[] recoveredValue4 = com.spire.presentation.packages.spryrk.spr_u2030__u2449_((byte[])(recoveredValue0), (int)(recoveredValue3));
      byte[] recoveredValue5 = recoveredValue4;
      byte[] recoveredValue6 = this.spr_u2018_;
      int recoveredValue7 = recoveredValue5.length;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue4), (int)(0), (java.lang.Object)(recoveredValue6), (int)(0), (int)(recoveredValue7));
      byte[] recoveredValue8 = this.spr_u2018_;
      int recoveredValue9 = recoveredValue5.length;
      int recoveredValue10 = this.spr_u2026_;
      int recoveredValue11 = recoveredValue5.length;
      int recoveredValue12 = (recoveredValue10 - recoveredValue11);
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue8), (int)(recoveredValue9), (int)(recoveredValue12));
      return;
   }
}
