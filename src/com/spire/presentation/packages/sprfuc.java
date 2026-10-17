package com.spire.presentation.packages;


import com.spire.presentation.packages.sprlc;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprrfz;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.spruc;
import com.spire.presentation.packages.sprzra;
public class sprfuc implements spruc {
   private sprlc spr_u201C_;
   private static final byte spr_u2018_ = 92;
   private static final byte spr_u2020_ = 54;
   private byte[] spr_u2026_;
   public static final byte[] spr_u203C_ = spr_u2580__uFE34_/* $VF was: spr▀︴ */((byte)54, 48);
   private int spr_u201D_;
   public static final byte[] spr_u2031_ = spr_u2580__uFE34_/* $VF was: spr▀︴ */((byte)92, 48);

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u201C_.spr_u244A_/* $VF was: spr⑊ */((byte)i);
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      byte[] abyte2 = new byte[this.spr_u201C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u201C_.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
      this.spr_u201C_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2026_, 0, this.spr_u2026_.length);
      this.spr_u201C_.spr_u2449_/* $VF was: spr⑉ */(spr_u2031_, 0, this.spr_u201D_);
      this.spr_u201C_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      int j = this.spr_u201C_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
      this.spr_u2504_/* $VF was: spr┄ */();
      return j;
   }

   public sprlc spr_u253E__uFE3B_/* $VF was: spr┾︻ */() {
      return this.spr_u201C_;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, this.spr_u201C_.spr_u2589_/* $VF was: spr▉ */()).append(sprrfz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00171k.\u000b/y!")).toString();
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u201C_.spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
   }

   @Override
   public int spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() {
      return this.spr_u201C_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
   }

   public sprfuc(sprlc sprlc) {
      this.spr_u201C_ = sprlc;
      if (sprlc.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() == 20) {
         this.spr_u201D_ = 40;
      } else {
         this.spr_u201D_ = 48;
      }
   }

   @Override
   public void spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprt sprt) {
      this.spr_u2026_ = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(((sprnld)sprt).spr_u2447_/* $VF was: spr⑇ */());
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201C_.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201C_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2026_, 0, this.spr_u2026_.length);
      this.spr_u201C_.spr_u2449_/* $VF was: spr⑉ */(spr_u203C_, 0, this.spr_u201D_);
   }

   private static /* synthetic */ byte[] spr_u2580__uFE34_(byte arg0, int arg1) {
        byte[] byArray = new byte[arg1];
        sprzra.spr_u21C7__u2021_((byte[])byArray, (byte)arg0);
        return byArray;
    }
}
