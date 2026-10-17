package com.spire.presentation.packages;


import com.spire.presentation.packages.spraed;
import com.spire.presentation.packages.sprbhb;
import com.spire.presentation.packages.sprebda;
import com.spire.presentation.packages.sprihb;
import com.spire.presentation.packages.sprkeb;
import com.spire.presentation.packages.sprl;
import com.spire.presentation.packages.sprlc;
import com.spire.presentation.packages.sprmbb;
import com.spire.presentation.packages.sprqbb;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.spru;
import com.spire.presentation.packages.spruab;
import com.spire.presentation.packages.spryxa;
import com.spire.presentation.packages.sprzgb;
import com.spire.presentation.packages.sprzra;
import java.security.SecureRandom;

public class sprsab implements spru {
   private int spr_u2046_;
   private sprlc spr_u2122_;
   private sprbhb spr_u2021_;
   private sprmbb spr_u2022_;
   public sprkeb spr_u00AE_;
   private byte[] spr_u00A9_;
   private sprlc spr_u2019_;
   private byte[][][] spr_u00B6_;
   private sprl spr_u201C_;
   private spruab spr_u2018_;
   private byte[][] spr_u2020_;
   private int spr_u2026_;
   private SecureRandom spr_u203C_;
   private sprqbb spr_u201D_ = new sprqbb();
   private int[] spr_u2031_;

   public sprsab(sprl sprl) {
      this.spr_u201C_ = sprl;
      this.spr_u2122_ = sprl.spr_u2500_/* $VF was: spr─ */();
      this.spr_u2019_ = this.spr_u2122_;
      this.spr_u2046_ = this.spr_u2122_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      this.spr_u2018_ = new spruab(this.spr_u2122_);
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      if (i) {
         if (sprt instanceof spraed) {
            spraed spraedx;
            spraed spraedx__local35_20 = spraedx = (spraed)sprt;
            this.spr_u203C_ = spraedx__local35_20.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
            this.spr_u00AE_ = (sprihb)spraedx__local35_20.spr_u25D1_/* $VF was: spr◑ */();
            this.spr_u322C__u20DD__u2042_/* $VF was: spr㈬⃝⁂ */();
         } else {
            this.spr_u203C_ = new SecureRandom();
            this.spr_u00AE_ = (sprihb)sprt;
            this.spr_u322C__u20DD__u2042_/* $VF was: spr㈬⃝⁂ */();
         }
      } else {
         this.spr_u00AE_ = (spryxa)sprt;
         this.spr_u2547__u203B_/* $VF was: spr╇※ */();
      }
   }

   @Override
   public boolean spr_u2506_/* $VF was: spr┆ */(byte[] abyte, byte[] abyte1) {
      boolean flag = false;
      this.spr_u2019_.spr_u2504_/* $VF was: spr┄ */();
      byte[] abyte2 = abyte;
      int j = 0;

      int l;
      for (int i2 = l = this.spr_u2026_ - 1; i2 >= 0; i2 = --l) {
         sprzgb sprzgb = new sprzgb(this.spr_u201C_.spr_u2500_/* $VF was: spr─ */(), this.spr_u2021_.spr_u3027__u2042_/* $VF was: spr〧⁂ */()[l]);
         int i = sprzgb.spr_u253E__u203B_/* $VF was: spr┾※ */();
         abyte = abyte2;
         int k = this.spr_u201D_.spr_u25A5__u2042_/* $VF was: spr▥⁂ */(abyte1, j);
         byte[] abyte9 = new byte[i];
         j += 4;
         boolean flag2 = true;
         byte[] abyte3 = abyte9;
         System.arraycopy(abyte1, j, abyte3, 0, i);
         j += i;
         byte[] abyte4;
         if ((abyte4 = sprzgb.spr_u2538__u2042_/* $VF was: spr┸⁂ */(abyte, abyte3)) == null) {
            System.err
               .println(
                  spruab.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "<] )#|\u0011e\u001ajSB\u0016pS`\u0000)\u001d|\u001feS`\u001d)4D Z `\u0014g\u0012}\u0006{\u0016'\u0005l\u0001`\u0015p"
                  )
               );
            return false;
         }

         byte[][] abyte5 = new byte[this.spr_u2021_.spr_u250F__u2042_/* $VF was: spr┏⁂ */()[l]][this.spr_u2046_];

         int i1;
         for (int k1 = i1 = 0; k1 < abyte5.length; k1 = i1) {
            System.arraycopy(abyte1, j, abyte5[i1], 0, this.spr_u2046_);
            i1++;
            j += this.spr_u2046_;
         }

         byte[] abyte7 = new byte[this.spr_u2046_];
         boolean flag1 = true;
         abyte2 = abyte4;
         i1 = (i1 = 1 << abyte5.length) + k;

         int j1;
         for (int l1 = j1 = 0; l1 < abyte5.length; l1 = j1) {
            byte[] abyte8 = new byte[this.spr_u2046_ << 1];
            flag1 = true;
            byte[] abyte6 = abyte8;
            sprsab sprsab;
            if (i1 % 2 == 0) {
               sprsab = this;
               System.arraycopy(abyte2, 0, abyte6, 0, this.spr_u2046_);
               System.arraycopy(abyte5[j1], 0, abyte6, this.spr_u2046_, this.spr_u2046_);
               i1 /= 2;
            } else {
               System.arraycopy(abyte5[j1], 0, abyte6, 0, this.spr_u2046_);
               System.arraycopy(abyte2, 0, abyte6, this.spr_u2046_, abyte2.length);
               i1 = (i1 - 1) / 2;
               sprsab = this;
            }

            sprsab.spr_u2122_.spr_u2449_/* $VF was: spr⑉ */(abyte6, 0, abyte6.length);
            abyte9 = new byte[this.spr_u2122_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
            flag2 = true;
            abyte2 = abyte9;
            j1++;
            this.spr_u2122_.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
         }
      }

      if (sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u00A9_, abyte2)) {
         flag = true;
      }

      return flag;
   }

   @Override
   public byte[] spr_u2476_/* $VF was: spr⑶ */(byte[] abyte) {
      byte[] abyte9 = new byte[this.spr_u2046_];
      boolean flag1 = true;
      byte[] abyte1 = this.spr_u2022_.spr_u2030__u203B_/* $VF was: spr‰※ */(abyte);
      byte[] abyte2 = this.spr_u201D_.spr_u2556__u2042_/* $VF was: spr╖⁂ */(this.spr_u00B6_[this.spr_u2026_ - 1]);
      byte[] abyte3;
      byte[] abyte8 = new byte[(abyte3 = this.spr_u201D_.spr_u222D__u203B_/* $VF was: spr∭※ */(this.spr_u2031_[this.spr_u2026_ - 1])).length + abyte1.length + abyte2.length];
      boolean flag = true;
      byte[] abyte4 = abyte8;
      System.arraycopy(abyte3, 0, abyte4, 0, abyte3.length);
      System.arraycopy(abyte1, 0, abyte4, abyte3.length, abyte1.length);
      System.arraycopy(abyte2, 0, abyte4, abyte3.length + abyte1.length, abyte2.length);
      abyte8 = new byte[0];
      flag = true;
      byte[] abyte5 = abyte8;

      int i;
      for (int j = i = this.spr_u2026_ - 1 - 1; j >= 0; j = i) {
         abyte2 = this.spr_u201D_.spr_u2556__u2042_/* $VF was: spr╖⁂ */(this.spr_u00B6_[i]);
         abyte3 = this.spr_u201D_.spr_u222D__u203B_/* $VF was: spr∭※ */(this.spr_u2031_[i]);
         abyte8 = new byte[abyte5.length];
         flag = true;
         byte[] abyte6 = abyte8;
         System.arraycopy(abyte5, 0, abyte6, 0, abyte5.length);
         abyte8 = new byte[abyte6.length + abyte3.length + this.spr_u2020_[i].length + abyte2.length];
         flag = true;
         abyte5 = abyte8;
         System.arraycopy(abyte6, 0, abyte5, 0, abyte6.length);
         System.arraycopy(abyte3, 0, abyte5, abyte6.length, abyte3.length);
         System.arraycopy(this.spr_u2020_[i], 0, abyte5, abyte6.length + abyte3.length, this.spr_u2020_[i].length);
         int k = abyte6.length + abyte3.length + this.spr_u2020_[i].length;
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

   private /* synthetic */ void spr_u322C__u20DD__u2042_() {
        int n;
        int n2;
        sprsab sprsab2 = this;
        sprsab2.spr_u2122_.spr_u2504_();
        sprihb sprihb2 = (sprihb)sprsab2.spr_u00AE_;
        if (sprihb2.spr_u224C__u203B_()) {
            throw new IllegalStateException(spruab.spr_u2156__u201C_((String)"#{\u001a\u007f\u0012}\u0016)\u0018l\n)\u0012e\u0001l\u0012m\n)\u0006z\u0016m"));
        }
        if (sprihb2.spr_u2533__u203B_(0) >= sprihb2.spr_u21C7__u203B_(0)) {
            throw new IllegalStateException(sprebda.spr_u2156__u201C_((String)">uPw\u001fh\u0015:\u0003s\u0017t\u0011n\u0005h\u0015iPy\u0011tPx\u0015:\u0017\u007f\u001e\u007f\u0002{\u0004\u007f\u0014"));
        }
        sprsab sprsab3 = this;
        this.spr_u2021_ = sprihb2.spr_u25D1_();
        this.spr_u2026_ = this.spr_u2021_.spr_u2020__u2042_();
        byte[] byArray = sprihb2.spr_u2243__u203B_()[this.spr_u2026_ - 1];
        byte[] byArray2 = new byte[sprsab3.spr_u2046_];
        byte[] byArray3 = new byte[this.spr_u2046_];
        System.arraycopy(byArray, 0, byArray3, 0, this.spr_u2046_);
        byArray2 = sprsab3.spr_u2018_.spr_u250A__u203B_(byArray3);
        sprsab sprsab4 = this;
        sprsab3.spr_u2022_ = new sprmbb(byArray2, this.spr_u201C_.spr_u2500_(), this.spr_u2021_.spr_u3027__u2042_()[this.spr_u2026_ - 1]);
        byte[][][] byArray4 = sprihb2.spr_u2513__u203B_();
        sprsab3.spr_u00B6_ = new byte[sprsab3.spr_u2026_][][];
        int n3 = n2 = 0;
        while (n3 < this.spr_u2026_) {
            int n4 = n2;
            this.spr_u00B6_[n4] = new byte[byArray4[n4].length][this.spr_u2046_];
            int n5 = n = 0;
            while (n5 < byArray4[n2].length) {
                System.arraycopy(byArray4[n2][n], 0, this.spr_u00B6_[n2][++n], 0, this.spr_u2046_);
                n5 = n;
            }
            n3 = ++n2;
        }
        sprsab sprsab5 = this;
        sprsab5.spr_u2031_ = new int[sprsab5.spr_u2026_];
        System.arraycopy(sprihb2.spr_u250D__uFEFF__u2014_(), 0, this.spr_u2031_, 0, this.spr_u2026_);
        this.spr_u2020_ = new byte[sprsab5.spr_u2026_ - 1][];
        int n6 = n = 0;
        while (n6 < this.spr_u2026_ - 1) {
            byte[] byArray5 = sprihb2.spr_u2507__u203B_(n);
            this.spr_u2020_[n] = new byte[byArray5.length];
            System.arraycopy(byArray5, 0, this.spr_u2020_[++n], 0, byArray5.length);
            n6 = n;
        }
        sprihb2.spr_u2524__u2042_();
    }

   private void spr_u2547__u203B_() {
      com.spire.presentation.packages.sprlc recoveredValue0 = this.spr_u2122_;
      ((com.spire.presentation.packages.sprlc)(recoveredValue0)).spr_u2504_();
      com.spire.presentation.packages.sprkeb recoveredValue2 = this.spr_u00AE_;
      com.spire.presentation.packages.spryxa recoveredValue3 = (com.spire.presentation.packages.spryxa)(recoveredValue2);
      com.spire.presentation.packages.spryxa recoveredValue4 = recoveredValue3;
      byte[] recoveredValue5 = ((com.spire.presentation.packages.spryxa)(recoveredValue4)).spr_u2157_();
      this.spr_u00A9_ = recoveredValue5;
      com.spire.presentation.packages.sprbhb recoveredValue7 = ((com.spire.presentation.packages.spryxa)(recoveredValue4)).spr_u25D1_();
      this.spr_u2021_ = recoveredValue7;
      com.spire.presentation.packages.sprbhb recoveredValue9 = this.spr_u2021_;
      int recoveredValue10 = ((com.spire.presentation.packages.sprbhb)(recoveredValue9)).spr_u2020__u2042_();
      this.spr_u2026_ = recoveredValue10;
      return;
   }
}
