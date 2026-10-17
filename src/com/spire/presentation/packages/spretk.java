package com.spire.presentation.packages;

public class spretk extends sprsrk implements sprdy {
   private sprmr spr_u00B6_ = null;
   private byte[] spr_u201C_;
   private int spr_u2018_;
   private byte[] spr_u2020_;
   private byte[] spr_u2026_;
   private byte[] spr_u203C_;
   private boolean spr_u201D_;
   private int spr_u2031_;

   public static sprdy spr_u2103__u2446_/* $VF was: spr℃⑆ */(sprmr sprmr, int i) {
      return new spretk(sprmr, i);
   }

   public byte[] spr_u2550__uFE3B_/* $VF was: spr═︻ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2020_);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder()
         .insert(0, this.spr_u00B6_.spr_u2589_/* $VF was: spr▉ */())
         .append(sprznj.spr_u2156__u201C_/* $VF was: spr⅖“ */("7N^O"))
         .append(this.spr_u2018_ * 8)
         .toString();
   }

   public int spr_u2103__uFE3C_/* $VF was: spr℃︼ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprddl, IllegalStateException {
      this.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, this.spr_u2018_, abyte1, j);
      return this.spr_u2018_;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2018_;
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprddl, IllegalStateException {
      this.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, this.spr_u2018_, abyte1, j);
      return this.spr_u2018_;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) throws IllegalArgumentException {
      this.spr_u201D_ = (boolean)i;
      if (sprbj instanceof sprkpk) {
         sprkpk sprkpk;
         byte[] abyte;
         if ((abyte = (sprkpk = (sprkpk)sprbj).spr_u252A_/* $VF was: spr┪ */()).length < this.spr_u201C_.length) {
            System.arraycopy(abyte, 0, this.spr_u201C_, this.spr_u201C_.length - abyte.length, abyte.length);

            int j;
            for (int k = j = 0; k < this.spr_u201C_.length - abyte.length; k = j) {
               this.spr_u201C_[j++] = 0;
            }
         } else {
            System.arraycopy(abyte, 0, this.spr_u201C_, 0, this.spr_u201C_.length);
         }

         this.spr_u2504_/* $VF was: spr┄ */();
         if (sprkpk.spr_u25D1_/* $VF was: spr◑ */() != null) {
            this.spr_u00B6_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprkpk.spr_u25D1_/* $VF was: spr◑ */());
            return;
         }
      } else {
         this.spr_u2504_/* $VF was: spr┄ */();
         if (sprbj != null) {
            this.spr_u00B6_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
         }
      }
   }

   public int spr_u2501__uFE3C_/* $VF was: spr━︼ */(byte[] abyte, int i, byte[] abyte1, int j) throws sprddl, IllegalStateException {
      this.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, this.spr_u2018_, abyte1, j);
      return this.spr_u2018_;
   }

   @Override
   public byte spr_u00A7__u06E9_/* $VF was: spr§۩ */(byte i) throws sprddl, IllegalStateException {
      return this.spr_u201D_ ? this.spr_u2155__uFE3B_/* $VF was: spr⅕︻ */((byte)i) : this.spr_u2109__uFE3B_/* $VF was: spr℉︻ */((byte)i);
   }

   public spretk(sprmr sprmr, int i) {
      super(sprmr);
      if (i <= sprmr.spr_u257C_/* $VF was: spr╼ */() * 8 && i >= 8 && i % 8 == 0) {
         this.spr_u00B6_ = sprmr;
         this.spr_u2018_ = i / 8;
         byte[] abyte3 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
         boolean flag3 = true;
         this.spr_u201C_ = abyte3;
         byte[] abyte2 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
         boolean flag2 = true;
         this.spr_u2020_ = abyte2;
         byte[] abyte1 = new byte[sprmr.spr_u257C_/* $VF was: spr╼ */()];
         boolean flag1 = true;
         this.spr_u203C_ = abyte1;
         byte[] abyte = new byte[this.spr_u2018_];
         boolean flag = true;
         this.spr_u2026_ = abyte;
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprklg.spr_u2156__u201C_/* $VF was: spr⅖“ */("QzP"))
               .append(i)
               .append(sprznj.spr_u2156__u201C_/* $VF was: spr⅖“ */("8cwy8~m}hbjy}i"))
               .toString()
         );
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      System.arraycopy(this.spr_u201C_, 0, this.spr_u2020_, 0, this.spr_u201C_.length);
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u2026_, (byte)0);
      this.spr_u2031_ = 0;
      this.spr_u00B6_.spr_u2504_/* $VF was: spr┄ */();
   }

   private byte spr_u2109__uFE3B_(byte arg0) {
      int recoveredValue0 = this.spr_u2031_;
      if (recoveredValue0 != 0) {
         byte[] recoveredValue1 = this.spr_u2026_;
         int recoveredValue2 = this.spr_u2031_;
         recoveredValue1[recoveredValue2] = arg0;
         byte[] recoveredValue3 = this.spr_u203C_;
         int recoveredValue4 = this.spr_u2031_;
         int recoveredValue5 = (recoveredValue4 + 1);
         this.spr_u2031_ = recoveredValue5;
         byte recoveredValue6 = recoveredValue3[recoveredValue4];
         int recoveredValue7 = (recoveredValue6 ^ arg0);
         byte recoveredValue8 = (byte)(recoveredValue7);
         byte recoveredValue9 = recoveredValue8;
         int recoveredValue10 = this.spr_u2031_;
         int recoveredValue11 = this.spr_u2018_;
         if (recoveredValue10 != recoveredValue11) {
            return (byte)(recoveredValue9);
         } else {
            this.spr_u2031_ = 0;
            byte[] recoveredValue12 = this.spr_u2020_;
            int recoveredValue13 = this.spr_u2018_;
            byte[] recoveredValue14 = this.spr_u2020_;
            byte[] recoveredValue15 = this.spr_u2020_;
            int recoveredValue16 = recoveredValue15.length;
            int recoveredValue17 = this.spr_u2018_;
            int recoveredValue18 = (recoveredValue16 - recoveredValue17);
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue12), (int)(recoveredValue13), (java.lang.Object)(recoveredValue14), (int)(0), (int)(recoveredValue18));
            byte[] recoveredValue19 = this.spr_u2026_;
            byte[] recoveredValue20 = this.spr_u2020_;
            byte[] recoveredValue21 = this.spr_u2020_;
            int recoveredValue22 = recoveredValue21.length;
            int recoveredValue23 = this.spr_u2018_;
            int recoveredValue24 = (recoveredValue22 - recoveredValue23);
            int recoveredValue25 = this.spr_u2018_;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue19), (int)(0), (java.lang.Object)(recoveredValue20), (int)(recoveredValue24), (int)(recoveredValue25));
            return (byte)(recoveredValue9);
         }
      } else {
         com.spire.presentation.packages.sprmr recoveredValue26 = this.spr_u00B6_;
         byte[] recoveredValue27 = this.spr_u2020_;
         byte[] recoveredValue28 = this.spr_u203C_;
         int recoveredValue29 = ((com.spire.presentation.packages.sprmr)(recoveredValue26)).spr_u2543_((byte[])(recoveredValue27), (int)(0), (byte[])(recoveredValue28), (int)(0));
         byte[] recoveredValue30 = this.spr_u2026_;
         int recoveredValue31 = this.spr_u2031_;
         recoveredValue30[recoveredValue31] = arg0;
         byte[] recoveredValue32 = this.spr_u203C_;
         int recoveredValue33 = this.spr_u2031_;
         int recoveredValue34 = (recoveredValue33 + 1);
         this.spr_u2031_ = recoveredValue34;
         byte recoveredValue35 = recoveredValue32[recoveredValue33];
         int recoveredValue36 = (recoveredValue35 ^ arg0);
         byte recoveredValue37 = (byte)(recoveredValue36);
         byte recoveredValue38 = recoveredValue37;
         int recoveredValue39 = this.spr_u2031_;
         int recoveredValue40 = this.spr_u2018_;
         if (recoveredValue39 != recoveredValue40) {
            return (byte)(recoveredValue38);
         } else {
            this.spr_u2031_ = 0;
            byte[] recoveredValue41 = this.spr_u2020_;
            int recoveredValue42 = this.spr_u2018_;
            byte[] recoveredValue43 = this.spr_u2020_;
            byte[] recoveredValue44 = this.spr_u2020_;
            int recoveredValue45 = recoveredValue44.length;
            int recoveredValue46 = this.spr_u2018_;
            int recoveredValue47 = (recoveredValue45 - recoveredValue46);
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue41), (int)(recoveredValue42), (java.lang.Object)(recoveredValue43), (int)(0), (int)(recoveredValue47));
            byte[] recoveredValue48 = this.spr_u2026_;
            byte[] recoveredValue49 = this.spr_u2020_;
            byte[] recoveredValue50 = this.spr_u2020_;
            int recoveredValue51 = recoveredValue50.length;
            int recoveredValue52 = this.spr_u2018_;
            int recoveredValue53 = (recoveredValue51 - recoveredValue52);
            int recoveredValue54 = this.spr_u2018_;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue48), (int)(0), (java.lang.Object)(recoveredValue49), (int)(recoveredValue53), (int)(recoveredValue54));
            return (byte)(recoveredValue38);
         }
      }
   }

   private byte spr_u2155__uFE3B_(byte arg0) {
      int recoveredValue0 = this.spr_u2031_;
      if (recoveredValue0 != 0) {
         byte[] recoveredValue1 = this.spr_u203C_;
         int recoveredValue2 = this.spr_u2031_;
         byte recoveredValue3 = recoveredValue1[recoveredValue2];
         int recoveredValue4 = (recoveredValue3 ^ arg0);
         byte recoveredValue5 = (byte)(recoveredValue4);
         byte recoveredValue6 = recoveredValue5;
         byte[] recoveredValue7 = this.spr_u2026_;
         int recoveredValue8 = this.spr_u2031_;
         int recoveredValue9 = (recoveredValue8 + 1);
         this.spr_u2031_ = recoveredValue9;
         recoveredValue7[recoveredValue8] = recoveredValue6;
         int recoveredValue10 = this.spr_u2031_;
         int recoveredValue11 = this.spr_u2018_;
         if (recoveredValue10 != recoveredValue11) {
            return (byte)(recoveredValue6);
         } else {
            this.spr_u2031_ = 0;
            byte[] recoveredValue12 = this.spr_u2020_;
            int recoveredValue13 = this.spr_u2018_;
            byte[] recoveredValue14 = this.spr_u2020_;
            byte[] recoveredValue15 = this.spr_u2020_;
            int recoveredValue16 = recoveredValue15.length;
            int recoveredValue17 = this.spr_u2018_;
            int recoveredValue18 = (recoveredValue16 - recoveredValue17);
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue12), (int)(recoveredValue13), (java.lang.Object)(recoveredValue14), (int)(0), (int)(recoveredValue18));
            byte[] recoveredValue19 = this.spr_u2026_;
            byte[] recoveredValue20 = this.spr_u2020_;
            byte[] recoveredValue21 = this.spr_u2020_;
            int recoveredValue22 = recoveredValue21.length;
            int recoveredValue23 = this.spr_u2018_;
            int recoveredValue24 = (recoveredValue22 - recoveredValue23);
            int recoveredValue25 = this.spr_u2018_;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue19), (int)(0), (java.lang.Object)(recoveredValue20), (int)(recoveredValue24), (int)(recoveredValue25));
            return (byte)(recoveredValue6);
         }
      } else {
         com.spire.presentation.packages.sprmr recoveredValue26 = this.spr_u00B6_;
         byte[] recoveredValue27 = this.spr_u2020_;
         byte[] recoveredValue28 = this.spr_u203C_;
         int recoveredValue29 = ((com.spire.presentation.packages.sprmr)(recoveredValue26)).spr_u2543_((byte[])(recoveredValue27), (int)(0), (byte[])(recoveredValue28), (int)(0));
         byte[] recoveredValue30 = this.spr_u203C_;
         int recoveredValue31 = this.spr_u2031_;
         byte recoveredValue32 = recoveredValue30[recoveredValue31];
         int recoveredValue33 = (recoveredValue32 ^ arg0);
         byte recoveredValue34 = (byte)(recoveredValue33);
         byte recoveredValue35 = recoveredValue34;
         byte[] recoveredValue36 = this.spr_u2026_;
         int recoveredValue37 = this.spr_u2031_;
         int recoveredValue38 = (recoveredValue37 + 1);
         this.spr_u2031_ = recoveredValue38;
         recoveredValue36[recoveredValue37] = recoveredValue35;
         int recoveredValue39 = this.spr_u2031_;
         int recoveredValue40 = this.spr_u2018_;
         if (recoveredValue39 != recoveredValue40) {
            return (byte)(recoveredValue35);
         } else {
            this.spr_u2031_ = 0;
            byte[] recoveredValue41 = this.spr_u2020_;
            int recoveredValue42 = this.spr_u2018_;
            byte[] recoveredValue43 = this.spr_u2020_;
            byte[] recoveredValue44 = this.spr_u2020_;
            int recoveredValue45 = recoveredValue44.length;
            int recoveredValue46 = this.spr_u2018_;
            int recoveredValue47 = (recoveredValue45 - recoveredValue46);
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue41), (int)(recoveredValue42), (java.lang.Object)(recoveredValue43), (int)(0), (int)(recoveredValue47));
            byte[] recoveredValue48 = this.spr_u2026_;
            byte[] recoveredValue49 = this.spr_u2020_;
            byte[] recoveredValue50 = this.spr_u2020_;
            int recoveredValue51 = recoveredValue50.length;
            int recoveredValue52 = this.spr_u2018_;
            int recoveredValue53 = (recoveredValue51 - recoveredValue52);
            int recoveredValue54 = this.spr_u2018_;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue48), (int)(0), (java.lang.Object)(recoveredValue49), (int)(recoveredValue53), (int)(recoveredValue54));
            return (byte)(recoveredValue35);
         }
      }
   }
}
