package com.spire.presentation.packages;

public class sprmfz implements sprkq, Cloneable {
   public int spr_u2021_;
   public short spr_u2022_;
   public short spr_u00AE_;
   public sprmqja spr_u00A9_;
   public boolean spr_u2019_;
   public long spr_u00B6_ = 0L;
   public short spr_u201C_;
   public long spr_u2018_;
   public int spr_u2020_ = 0;
   public short spr_u2026_;
   public short spr_u203C_;
   public short spr_u201D_;
   public boolean spr_u2031_;

   public sprmfz() {
      this.spr_u2019_ = true;
      this.spr_u2022_ = -1;
      this.spr_u201D_ = -1;
      this.spr_u203C_ = -1;
      this.spr_u00AE_ = -101;
      this.spr_u201C_ = -1;
      this.spr_u2026_ = -1;
      this.spr_u00A9_ = sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */();
      this.spr_u2021_ = 3;
      this.spr_u2031_ = true;
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }
}
