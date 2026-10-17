package com.spire.presentation.packages;

@sprtea
public class sprlrn extends sprtnn implements Cloneable {
   private sprwbp[] spr_u2026_;
   private sprsuja spr_u203C_;
   private sprxln spr_u201D_;
   private sprwbp spr_u2031_;

   public void spr_u2557__u250A_/* $VF was: spr╗┊ */(sprwbp sprwbp) {
      this.spr_u2031_ = sprwbp;
   }

   public void spr_u215B__u250A_/* $VF was: spr⅛┊ */(sprwbp[] asprwbp) {
      this.spr_u2026_ = asprwbp;
   }

   public sprlrn(sprxln sprxln, sprsuja sprsuja) {
      super(4);
      this.spr_u201D_ = sprxln;
      this.spr_u203C_ = sprsuja;
      this.spr_u252A__u250A_/* $VF was: spr┪┊ */(4);
   }

   public boolean spr_u2516__u250B_/* $VF was: spr┖┋ */() {
      sprgeja sprgeja;
      return this.spr_u233C__u224B_/* $VF was: spr⌼≋ */() != null && this.spr_u233C__u224B_/* $VF was: spr⌼≋ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() != 0
         ? !spryxp.spr_u2541__u2523_/* $VF was: spr╁┣ */((sprgeja = new sprepn().spr_u322F__u20E0__u2508_/* $VF was: spr㈯⃠┈ */(this.spr_u233C__u224B_/* $VF was: spr⌼≋ */())).spr_u222B__u00AC_/* $VF was: spr∫¬ */())
            && !spryxp.spr_u2541__u2523_/* $VF was: spr╁┣ */(sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */())
         : true;
   }

   public sprsuja spr_u2539__u250A_/* $VF was: spr┹┊ */() {
      return this.spr_u203C_;
   }

   public void spr_u2547__u250A_/* $VF was: spr╇┊ */(sprxln sprxln) {
      this.spr_u201D_ = sprxln;
   }

   @Override
   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   @Override
   public void spr_u2328__u250A_/* $VF was: spr⌨┊ */(sprtt sprtt) {
      int i;
      for (int j = i = 0; j < this.spr_u2026_.length; j = i) {
         sprwbp[] asprwbp = this.spr_u2026_;
         int k = i;
         sprwbp sprwbp = sprtt.spr_u2502__u00AC_/* $VF was: spr│¬ */(this.spr_u2026_[i]);
         i++;
         asprwbp[k] = sprwbp;
      }

      this.spr_u2031_ = sprtt.spr_u2502__u00AC_/* $VF was: spr│¬ */(this.spr_u2031_);
      super.spr_u2328__u250A_/* $VF was: spr⌨┊ */(sprtt);
   }

   public sprwbp spr_u246B__u250B_/* $VF was: spr⑫┋ */() {
      return this.spr_u2031_;
   }

   public sprxln spr_u233C__u224B_/* $VF was: spr⌼≋ */() {
      return this.spr_u201D_;
   }

   public sprwbp[] spr_u2518__u250B_/* $VF was: spr┘┋ */() {
      return this.spr_u2026_;
   }

   @Override
   public sprpln spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprlrn sprlrn = (sprlrn)this.spr_u201C__u2503_/* $VF was: spr“┃ */();
      sprlrn.spr_u201D_ = this.spr_u201D_.spr_u2583__u2509_/* $VF was: spr▃┉ */();
      return sprlrn;
   }

   public void spr_u253A__u250A_/* $VF was: spr┺┊ */(sprsuja sprsuja) {
      this.spr_u203C_ = sprsuja;
   }
}
