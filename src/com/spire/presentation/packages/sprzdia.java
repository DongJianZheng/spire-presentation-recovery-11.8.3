package com.spire.presentation.packages;

public final class sprzdia {
   public int spr_u2020_;
   public String spr_u2026_;
   public int spr_u203C_;
   public String spr_u201D_;
   private int spr_u2031_;

   public sprzdia(int i, String s) {
      this(i, null, null);
   }

   public sprzdia() {
      this(1);
   }

   public sprzdia(int i, String s, String s1) {
      this.spr_u2020_ = i;
      this.spr_u2026_ = s;
      this.spr_u201D_ = s1;
      this.spr_u203C_ = -1;
   }

   public int spr_u2528__u21C7_/* $VF was: spr┨⇇ */() {
      return this.spr_u2031_;
   }

   public sprzdia(int i) {
      this(i, null);
   }

   public void spr_u2247__u2507_/* $VF was: spr≇┇ */(int i) {
      this.spr_u2031_ = i;
   }
}
