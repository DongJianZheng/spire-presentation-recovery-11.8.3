package com.spire.presentation.packages;


import com.spire.presentation.packages.spraze;
import com.spire.presentation.packages.sprbcf;
import com.spire.presentation.packages.sprbgk;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprgdf;
import com.spire.presentation.packages.sprgf;
import com.spire.presentation.packages.sprgm;
import com.spire.presentation.packages.sprhaf;
import com.spire.presentation.packages.sprixe;
import com.spire.presentation.packages.sprnye;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprqqo;
import com.spire.presentation.packages.sprxef;
import com.spire.presentation.packages.sprxxy;
import com.spire.presentation.packages.sprybl;
import com.spire.presentation.packages.spryf;
import com.spire.presentation.packages.spryxe;
import java.security.SecureRandom;

public class sprlye implements sprgm {
   private int spr_u2046_;
   private int[] spr_u2122_;
   private byte[][][] spr_u2021_;
   private spryf spr_u2022_;
   private spraze spr_u00AE_;
   private sprgf spr_u00A9_;
   private sprixe spr_u2019_;
   private sprnye spr_u00B6_;
   private SecureRandom spr_u201C_;
   private sprgdf spr_u2018_ = new sprgdf();
   private int spr_u2020_;
   public sprxef spr_u2026_;
   private sprgf spr_u203C_;
   private byte[] spr_u201D_;
   private byte[][] spr_u2031_;

   public sprlye(spryf spryf) {
      this.spr_u2022_ = spryf;
      this.spr_u00A9_ = spryf.spr_u2500_/* $VF was: spr─ */();
      this.spr_u203C_ = this.spr_u00A9_;
      this.spr_u2020_ = this.spr_u00A9_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      this.spr_u00AE_ = new spraze(this.spr_u00A9_);
   }

   @Override
   public boolean spr_u2506_/* $VF was: spr┆ */(byte[] abyte, byte[] abyte1) {
      boolean flag = false;
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
      byte[] abyte2 = abyte;
      int j = 0;

      int l;
      for (int i2 = l = this.spr_u2046_ - 1; i2 >= 0; i2 = --l) {
         sprhaf sprhaf = new sprhaf(this.spr_u2022_.spr_u2500_/* $VF was: spr─ */(), this.spr_u00B6_.spr_u3027__u2042_/* $VF was: spr〧⁂ */()[l]);
         int i = sprhaf.spr_u253E__u203B_/* $VF was: spr┾※ */();
         abyte = abyte2;
         int k = this.spr_u2018_.spr_u25A5__u2042_/* $VF was: spr▥⁂ */(abyte1, j);
         byte[] abyte9 = new byte[i];
         j += 4;
         boolean flag2 = true;
         byte[] abyte3 = abyte9;
         System.arraycopy(abyte1, j, abyte3, 0, i);
         j += i;
         byte[] abyte4;
         if ((abyte4 = sprhaf.spr_u2538__u2042_/* $VF was: spr┸⁂ */(abyte, abyte3)) == null) {
            System.err.println(sprxxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u0002OvL#~:u5<\u001dy/<?ovr#p:<?rv[\u001bO\u0005O?{8}\"i$yxj3n?z/"));
            return false;
         }

         byte[][] abyte5 = new byte[this.spr_u00B6_.spr_u250F__u2042_/* $VF was: spr┏⁂ */()[l]][this.spr_u2020_];

         int i1;
         for (int k1 = i1 = 0; k1 < abyte5.length; k1 = i1) {
            System.arraycopy(abyte1, j, abyte5[i1], 0, this.spr_u2020_);
            i1++;
            j += this.spr_u2020_;
         }

         byte[] abyte7 = new byte[this.spr_u2020_];
         boolean flag1 = true;
         abyte2 = abyte4;
         i1 = (i1 = 1 << abyte5.length) + k;

         int j1;
         for (int l1 = j1 = 0; l1 < abyte5.length; l1 = j1) {
            byte[] abyte8 = new byte[this.spr_u2020_ << 1];
            flag1 = true;
            byte[] abyte6 = abyte8;
            sprlye sprlye;
            if (i1 % 2 == 0) {
               sprlye = this;
               System.arraycopy(abyte2, 0, abyte6, 0, this.spr_u2020_);
               System.arraycopy(abyte5[j1], 0, abyte6, this.spr_u2020_, this.spr_u2020_);
               i1 /= 2;
            } else {
               System.arraycopy(abyte5[j1], 0, abyte6, 0, this.spr_u2020_);
               System.arraycopy(abyte2, 0, abyte6, this.spr_u2020_, abyte2.length);
               i1 = (i1 - 1) / 2;
               sprlye = this;
            }

            sprlye.spr_u00A9_.spr_u2449_/* $VF was: spr⑉ */(abyte6, 0, abyte6.length);
            abyte9 = new byte[this.spr_u00A9_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
            flag2 = true;
            abyte2 = abyte9;
            j1++;
            this.spr_u00A9_.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
         }
      }

      if (sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_, abyte2)) {
         flag = true;
      }

      return flag;
   }

   @Override
   public byte[] spr_u2476_/* $VF was: spr⑶ */(byte[] abyte) {
      byte[] abyte9 = new byte[this.spr_u2020_];
      boolean flag1 = true;
      byte[] abyte1 = this.spr_u2019_.spr_u2030__u203B_/* $VF was: spr‰※ */(abyte);
      byte[] abyte2 = this.spr_u2018_.spr_u2556__u2042_/* $VF was: spr╖⁂ */(this.spr_u2021_[this.spr_u2046_ - 1]);
      byte[] abyte3;
      byte[] abyte8 = new byte[(abyte3 = this.spr_u2018_.spr_u222D__u203B_/* $VF was: spr∭※ */(this.spr_u2122_[this.spr_u2046_ - 1])).length + abyte1.length + abyte2.length];
      boolean flag = true;
      byte[] abyte4 = abyte8;
      System.arraycopy(abyte3, 0, abyte4, 0, abyte3.length);
      System.arraycopy(abyte1, 0, abyte4, abyte3.length, abyte1.length);
      System.arraycopy(abyte2, 0, abyte4, abyte3.length + abyte1.length, abyte2.length);
      abyte8 = new byte[0];
      flag = true;
      byte[] abyte5 = abyte8;

      int i;
      for (int j = i = this.spr_u2046_ - 1 - 1; j >= 0; j = i) {
         abyte2 = this.spr_u2018_.spr_u2556__u2042_/* $VF was: spr╖⁂ */(this.spr_u2021_[i]);
         abyte3 = this.spr_u2018_.spr_u222D__u203B_/* $VF was: spr∭※ */(this.spr_u2122_[i]);
         abyte8 = new byte[abyte5.length];
         flag = true;
         byte[] abyte6 = abyte8;
         System.arraycopy(abyte5, 0, abyte6, 0, abyte5.length);
         abyte8 = new byte[abyte6.length + abyte3.length + this.spr_u2031_[i].length + abyte2.length];
         flag = true;
         abyte5 = abyte8;
         System.arraycopy(abyte6, 0, abyte5, 0, abyte6.length);
         System.arraycopy(abyte3, 0, abyte5, abyte6.length, abyte3.length);
         System.arraycopy(this.spr_u2031_[i], 0, abyte5, abyte6.length + abyte3.length, this.spr_u2031_[i].length);
         int k = abyte6.length + abyte3.length + this.spr_u2031_[i].length;
         i--;
         System.arraycopy(abyte2, 0, abyte5, k, abyte2.length);
      }

      abyte8 = new byte[abyte4.length + abyte5.length];
      flag = true;
      byte[] abyte7 = abyte8;
      System.arraycopy(abyte4, 0, abyte7, 0, abyte4.length);
      System.arraycopy(abyte5, 0, abyte7, abyte4.length, abyte5.length);
      return abyte7;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (i) {
         if (sprbj instanceof sprbgk) {
            sprbgk sprbgkx;
            sprbgk sprbgkx__local152_20 = sprbgkx = (sprbgk)sprbj;
            this.spr_u201C_ = sprbgkx__local152_20.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
            this.spr_u2026_ = (sprbcf)sprbgkx__local152_20.spr_u25D1_/* $VF was: spr◑ */();
            this.spr_u322C__u20DD__u2042_/* $VF was: spr㈬⃝⁂ */();
         } else {
            this.spr_u201C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
            this.spr_u2026_ = (sprbcf)sprbj;
            this.spr_u322C__u20DD__u2042_/* $VF was: spr㈬⃝⁂ */();
         }
      } else {
         this.spr_u2026_ = (spryxe)sprbj;
         this.spr_u2547__u203B_/* $VF was: spr╇※ */();
      }
   }

   private /* synthetic */ void spr_u322C__u20DD__u2042_() {
        int n;
        int n2;
        sprlye sprlye2 = this;
        sprlye2.spr_u00A9_.spr_u2504_();
        sprbcf sprbcf2 = (sprbcf)sprlye2.spr_u2026_;
        if (sprbcf2.spr_u224C__u203B_()) {
            throw new IllegalStateException(sprxxy.spr_u2156__u201C_((String)"L$u }\"yvw3ev}:n3}2evi%y2"));
        }
        if (sprbcf2.spr_u2533__u203B_(0) >= sprbcf2.spr_u21C7__u203B_(0)) {
            throw new IllegalStateException(sprqqo.spr_u2156__u201C_((String)"\u007f)\u0011+^4TfB/V(P2D4T5\u0011%P(\u0011$TfV#_#C'E#U"));
        }
        sprlye sprlye3 = this;
        this.spr_u00B6_ = sprbcf2.spr_u25D1_();
        this.spr_u2046_ = this.spr_u00B6_.spr_u2020__u2042_();
        byte[] byArray = sprbcf2.spr_u2243__u203B_()[this.spr_u2046_ - 1];
        byte[] byArray2 = new byte[sprlye3.spr_u2020_];
        byte[] byArray3 = new byte[this.spr_u2020_];
        System.arraycopy(byArray, 0, byArray3, 0, this.spr_u2020_);
        byArray2 = sprlye3.spr_u00AE_.spr_u250A__u203B_(byArray3);
        sprlye sprlye4 = this;
        sprlye3.spr_u2019_ = new sprixe(byArray2, this.spr_u2022_.spr_u2500_(), this.spr_u00B6_.spr_u3027__u2042_()[this.spr_u2046_ - 1]);
        byte[][][] byArray4 = sprbcf2.spr_u2513__u203B_();
        sprlye3.spr_u2021_ = new byte[sprlye3.spr_u2046_][][];
        int n3 = n2 = 0;
        while (n3 < this.spr_u2046_) {
            int n4 = n2;
            this.spr_u2021_[n4] = new byte[byArray4[n4].length][this.spr_u2020_];
            int n5 = n = 0;
            while (n5 < byArray4[n2].length) {
                System.arraycopy(byArray4[n2][n], 0, this.spr_u2021_[n2][++n], 0, this.spr_u2020_);
                n5 = n;
            }
            n3 = ++n2;
        }
        sprlye sprlye5 = this;
        sprlye5.spr_u2122_ = new int[sprlye5.spr_u2046_];
        System.arraycopy(sprbcf2.spr_u250D__uFEFF__u2014_(), 0, this.spr_u2122_, 0, this.spr_u2046_);
        this.spr_u2031_ = new byte[sprlye5.spr_u2046_ - 1][];
        int n6 = n = 0;
        while (n6 < this.spr_u2046_ - 1) {
            byte[] byArray5 = sprbcf2.spr_u2507__u203B_(n);
            this.spr_u2031_[n] = new byte[byArray5.length];
            System.arraycopy(byArray5, 0, this.spr_u2031_[++n], 0, byArray5.length);
            n6 = n;
        }
        sprbcf2.spr_u2524__u2042_();
    }

   private void spr_u2547__u203B_() {
      com.spire.presentation.packages.sprgf recoveredValue0 = this.spr_u00A9_;
      ((com.spire.presentation.packages.sprgf)(recoveredValue0)).spr_u2504_();
      com.spire.presentation.packages.sprxef recoveredValue2 = this.spr_u2026_;
      com.spire.presentation.packages.spryxe recoveredValue3 = (com.spire.presentation.packages.spryxe)(recoveredValue2);
      com.spire.presentation.packages.spryxe recoveredValue4 = recoveredValue3;
      byte[] recoveredValue5 = ((com.spire.presentation.packages.spryxe)(recoveredValue4)).spr_u2157_();
      this.spr_u201D_ = recoveredValue5;
      com.spire.presentation.packages.sprnye recoveredValue7 = ((com.spire.presentation.packages.spryxe)(recoveredValue4)).spr_u25D1_();
      this.spr_u00B6_ = recoveredValue7;
      com.spire.presentation.packages.sprnye recoveredValue9 = this.spr_u00B6_;
      int recoveredValue10 = ((com.spire.presentation.packages.sprnye)(recoveredValue9)).spr_u2020__u2042_();
      this.spr_u2046_ = recoveredValue10;
      return;
   }
}
