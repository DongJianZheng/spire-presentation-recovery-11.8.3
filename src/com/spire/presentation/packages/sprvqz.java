package com.spire.presentation.packages;

public class sprvqz {
   private spralq spr_u203C_;
   private int spr_u201D_ = 0;
   public String[] spr_u2031_;

   public boolean spr_u2440__u2516_/* $VF was: spr⑀┖ */(String s) {
      return this.spr_u203C_.containsKey(s);
   }

   public sprvqz(int i, String... astring) {
      this(i, false, astring);
   }

   public sprvqz(int i, boolean j, String... astring) {
      this.spr_u201D_ = i;
      this.spr_u2031_ = astring;
      this.spr_u203C_ = j
         ? new spralq(astring.length, sprjzja.spr_u25A6__u2446__uFEFF__u2014_/* $VF was: spr▦⑆﻿— */(), sprvgka.spr_u25A6__u2446__uFEFF__u2014_/* $VF was: spr▦⑆﻿— */())
         : new spralq(astring.length);

      int a;
      for (int l = a = 0; l < astring.length; l = a) {
         this.spr_u203C_.put(astring[a], a++ + i);
      }
   }

   public int spr_u224B__u2339_/* $VF was: spr≋⌹ */() {
      return this.spr_u201D_;
   }

   public int spr_u251A_/* $VF was: spr┚ */(String s) {
      return this.spr_u203C_.get(s) == null ? 0 : (Integer)this.spr_u203C_.get(s);
   }

   public sprvqz(String... astring) {
      this(0, astring);
   }

   public int spr_u2503__u2339_/* $VF was: spr┃⌹ */() {
      return this.spr_u201D_ + this.spr_u2031_.length - 1;
   }

   public String spr_u2534_/* $VF was: spr┴ */(int i) {
      try {
         return this.spr_u2031_[i - this.spr_u201D_];
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }
}
