package com.spire.presentation.packages;

import javax.crypto.interfaces.PBEKey;
import javax.crypto.spec.PBEKeySpec;

public class sprmpb implements PBEKey {
   public int spr_u2019_;
   public boolean spr_u00B6_ = false;
   public sprtzd spr_u201C_;
   public sprt spr_u2018_;
   public String spr_u2020_;
   public int spr_u2026_;
   public int spr_u203C_;
   public PBEKeySpec spr_u201D_;
   public int spr_u2031_;

   public sprt spr_u2544__u2022_/* $VF was: spr╄• */() {
      return this.spr_u2018_;
   }

   public int spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u203C_;
   }

   @Override
   public int getIterationCount() {
      return this.spr_u201D_.getIterationCount();
   }

   public int spr_u251B__u2022_/* $VF was: spr┛• */() {
      return this.spr_u2026_;
   }

   public boolean spr_u2440__u2022_/* $VF was: spr⑀• */() {
      return this.spr_u00B6_;
   }

   public sprmpb(String s, sprtzd sprtzd, int i, int j, int k, int l, PBEKeySpec pbekeyspec, sprt sprt) {
      this.spr_u2020_ = s;
      this.spr_u201C_ = sprtzd;
      this.spr_u2031_ = i;
      this.spr_u203C_ = j;
      this.spr_u2026_ = k;
      this.spr_u2019_ = l;
      this.spr_u201D_ = pbekeyspec;
      this.spr_u2018_ = sprt;
   }

   public sprtzd spr_u203C__u201C_/* $VF was: spr‼“ */() {
      return this.spr_u201C_;
   }

   public void spr_u250C__u203B_/* $VF was: spr┌※ */(boolean i) {
      this.spr_u00B6_ = (boolean)i;
   }

   @Override
   public String getFormat() {
      return sprttl.spr_u2156__u201C_/* $VF was: spr⅖“ */("URP");
   }

   @Override
   public char[] getPassword() {
      return this.spr_u201D_.getPassword();
   }

   @Override
   public byte[] getSalt() {
      return this.spr_u201D_.getSalt();
   }

   @Override
   public String getAlgorithm() {
      return this.spr_u2020_;
   }

   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2031_;
   }

   @Override
   public byte[] getEncoded() {
      if (this.spr_u2018_ != null) {
         sprnld sprnld;
         return (this.spr_u2018_ instanceof sprnjd ? (sprnld)((sprnjd)this.spr_u2018_).spr_u25D1_/* $VF was: spr◑ */() : (sprnld = (sprnld)this.spr_u2018_)).spr_u2447_/* $VF was: spr⑇ */();
      } else if (this.spr_u2031_ == 2) {
         return sprxsb.spr_u2042__u2030_/* $VF was: spr⁂‰ */(this.spr_u201D_.getPassword());
      } else {
         return this.spr_u2031_ == 5 ? sprxsb.spr_uFEFF__u2014__u2031_/* $VF was: spr﻿—‱ */(this.spr_u201D_.getPassword()) : sprxsb.spr_u2444__u2031_/* $VF was: spr⑄‱ */(this.spr_u201D_.getPassword());
      }
   }

   public int spr_u215C__u2031_/* $VF was: spr⅜‱ */() {
      return this.spr_u2019_;
   }
}
