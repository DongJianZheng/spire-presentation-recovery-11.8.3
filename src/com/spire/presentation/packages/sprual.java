package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprfdl;
import com.spire.presentation.packages.sprlrk;
import com.spire.presentation.packages.sprmik;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sprsph;
import com.spire.presentation.packages.sprtgka;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprybl;
public class sprual implements sprmr {
   private static final int spr_u2020_ = -1640531527;
   private int spr_u2026_ = 12;
   private boolean spr_u203C_;
   private static final int spr_u201D_ = -1209970333;
   private int[] spr_u2031_ = null;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprsph.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\u000bAeGz");
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) {
      return this.spr_u203C_ ? this.spr_u2501__uFE3C_/* $VF was: spr━︼ */(abyte, i, abyte1, j) : this.spr_u2103__uFE3C_/* $VF was: spr℃︼ */(abyte, i, abyte1, j);
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      byte[] abyte;
      sprual sprual;
      if (sprbj instanceof sprmik) {
         sprmik sprmikx;
         sprmik sprmikx__local30_17 = sprmikx = (sprmik)sprbj;
         sprual = this;
         this.spr_u2026_ = sprmikx__local30_17.spr_u2021__uFE3B_/* $VF was: spr‡︻ */();
         this.spr_u2501__u2022_/* $VF was: spr━• */(abyte = sprmikx__local30_17.spr_u2447_/* $VF was: spr⑇ */());
      } else {
         if (!(sprbj instanceof sprtpk)) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprtgka.spr_u2156__u201C_/* $VF was: spr⅖“ */("ujjepmx$leneqahan$leowy`<ps$NG)7.$ujup<)<"))
                  .append(sprbj.getClass().getName())
                  .toString()
            );
         }

         sprtpk sprtpk;
         abyte = (sprtpk = (sprtpk)sprbj).spr_u2447_/* $VF was: spr⑇ */();
         sprual = this;
         this.spr_u2501__u2022_/* $VF was: spr━• */(abyte);
      }

      sprual.spr_u203C_ = (boolean)i;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(new sprfdl(this.spr_u2589_/* $VF was: spr▉ */(), abyte.length * 8, sprbj, sprlrk.spr_u251C__u2446_/* $VF was: spr├⑆ */((boolean)i)));
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 8;
   }

   private /* synthetic */ void spr_u2501__u2022_(byte[] arg0) {
        int n;
        int n2;
        int[] nArray = new int[(arg0.length + 3) / 4];
        int n3 = n2 = 0;
        while (n3 != arg0.length) {
            int n4 = n2 / 4;
            int n5 = nArray[n4] + ((arg0[n2] & 0xFF) << 8 * (n2 % 4));
            nArray[n4] = n5;
            n3 = ++n2;
        }
        this.spr_u2031_ = new int[2 * (this.spr_u2026_ + 1)];
        this.spr_u2031_[0] = -1209970333;
        int n6 = n2 = 1;
        while (n6 < this.spr_u2031_.length) {
            sprual sprual2 = this;
            int n7 = n2++;
            sprual2.spr_u2031_[n7] = sprual2.spr_u2031_[n7 - 1] + -1640531527;
            n6 = n2;
        }
        n2 = nArray.length > this.spr_u2031_.length ? 3 * nArray.length : 3 * this.spr_u2031_.length;
        int n8 = 0;
        int n9 = 0;
        int n10 = 0;
        int n11 = 0;
        int n12 = n = 0;
        while (n12 < n2) {
            sprual sprual3 = this;
            int n13 = n10;
            int n14 = sprual3.spr_u00AE__u2021_(sprual3.spr_u2031_[n13] + n8 + n9, 3);
            this.spr_u2031_[n13] = n14;
            n8 = n14;
            n9 = nArray[n11] = this.spr_u00AE__u2021_(nArray[n11] + n8 + n9, n8 + n9);
            n10 = (n10 + 1) % this.spr_u2031_.length;
            n11 = (n11 + 1) % nArray.length;
            n12 = ++n;
        }
    }


private /* synthetic */ int spr_u2103__uFE3C_(byte[] byArray, int n, byte[] byArray2, int n2) {
        int n3;
        sprual sprual2 = this;
        int n4 = sprual2.spr_u2153__uFE3B_((byte[])byArray, (int)n);
        int n5 = sprual2.spr_u2153__uFE3B_(byArray, (int)(n + 4));
        int n6 = n3 = sprual2.spr_u2026_;
        while (n6 >= 1) {
            sprual sprual3 = this;
            n5 = sprual3.spr_u2550__u201D_(n5 - sprual3.spr_u2031_[2 * n3 + 1], n4) ^ n4;
            int n7 = sprual3.spr_u2550__u201D_(n4 - this.spr_u2031_[2 * n3], n5);
            n4 = n7 ^ n5;
            n6 = --n3;
        }
        sprual sprual4 = this;
        sprual4.spr_uFE34__uFE3C_(n4 - sprual4.spr_u2031_[0], (byte[])byArray2, (int)n2);
        this.spr_uFE34__uFE3C_(n5 - this.spr_u2031_[1], (byte[])byArray2, (int)(n2 + 4));
        return 8;
    }

private /* synthetic */ int spr_u2501__uFE3C_(byte[] byArray, int n, byte[] byArray2, int n2) {
        int n3;
        sprual sprual2 = this;
        int n4 = this.spr_u2153__uFE3B_(byArray, n) + sprual2.spr_u2031_[0];
        int n5 = sprual2.spr_u2153__uFE3B_(byArray, (int)(n + 4)) + this.spr_u2031_[1];
        int n6 = n3 = 1;
        while (n6 <= this.spr_u2026_) {
            sprual sprual3 = this;
            n4 = this.spr_u00AE__u2021_(n4 ^ n5, n5) + sprual3.spr_u2031_[2 * n3];
            int n7 = 2 * n3 + 1;
            n5 = sprual3.spr_u00AE__u2021_(n5 ^ n4, n4) + this.spr_u2031_[n7];
            n6 = ++n3;
        }
        this.spr_uFE34__uFE3C_(n4, (byte[])byArray2, (int)n2);
        this.spr_uFE34__uFE3C_(n5, (byte[])byArray2, (int)(n2 + 4));
        return 8;
    }



    private /* synthetic */ int spr_u2550__u201D_(int arg0, int arg1) {
        return arg0 >>> (arg1 & 0x1F) | arg0 << 32 - (arg1 & 0x1F);
    }


    private /* synthetic */ int spr_u00AE__u2021_(int arg0, int arg1) {
        return arg0 << (arg1 & 0x1F) | arg0 >>> 32 - (arg1 & 0x1F);
    }


    private /* synthetic */ int spr_u2153__uFE3B_(byte[] arg0, int arg1) {
        return arg0[arg1] & 0xFF | (arg0[arg1 + 1] & 0xFF) << 8 | (arg0[arg1 + 2] & 0xFF) << 16 | (arg0[arg1 + 3] & 0xFF) << 24;
    }

    private /* synthetic */ void spr_uFE34__uFE3C_(int n, byte[] byArray, int n2) {
        byArray[n2] = (byte)n;
        byArray[n2 + 1] = (byte)(n >> 8);
        byArray[n2 + 2] = (byte)(n >> 16);
        byArray[n2 + 3] = (byte)(n >> 24);
    }
}
