package com.spire.presentation.packages;

public final class sprlnfa {
   public static final sprlnfa spr_u203B_ = new sprlnfa(10);
   public static final sprlnfa spr_u00A7_ = new sprlnfa(4);
   public static final sprlnfa spr_u2046_ = new sprlnfa(2);
   public static final sprlnfa spr_u2122_ = new sprlnfa(1);
   public static final sprlnfa spr_u2021_ = new sprlnfa(14);
   public static final sprlnfa spr_u2022_ = new sprlnfa(9);
   private int spr_u00AE_;
   public static final sprlnfa spr_u00A9_ = new sprlnfa(8);
   public static final sprlnfa spr_u2019_ = new sprlnfa(6);
   public static final sprlnfa spr_u00B6_ = new sprlnfa(16);
   public static final sprlnfa spr_u201C_ = new sprlnfa(12);
   public static final sprlnfa spr_u2018_ = new sprlnfa(5);
   public static final sprlnfa spr_u2020_ = new sprlnfa(7);
   public static final sprlnfa spr_u2026_ = new sprlnfa(13);
   public static final sprlnfa spr_u203C_ = new sprlnfa(11);
   public static final sprlnfa spr_u201D_ = new sprlnfa(15);
   public static final sprlnfa spr_u2031_ = new sprlnfa(3);

   private sprlnfa(int value) {
      this.spr_u00AE_ = value;
   }

   @Override
   public boolean equals(Object object) {
      return !(object instanceof sprlnfa) ? false : this.spr_u00AE_ == ((sprlnfa)object).spr_u00AE_;
   }

   public int spr_u25A1__u201C_/* $VF was: spr□“ */() {
      return this.spr_u00AE_;
   }

   @Override
   public int hashCode() {
      return this.spr_u00AE_;
   }
}
