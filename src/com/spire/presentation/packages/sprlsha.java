package com.spire.presentation.packages;

@sprrsa
public final class sprlsha extends sprquha {
   private char spr_u2026_;
   private int spr_u203C_ = -1;
   private char spr_u201D_;
   private char spr_u2031_;

   public sprlsha(String s, char i, int j) {
      super(s);
      this.spr_u2031_ = (char)i;
      this.spr_u203C_ = j;
   }

   public sprlsha(String s, Throwable throwable) {
      super(s, throwable);
   }

   public int spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      return this.spr_u203C_;
   }

   public char spr_u2582__u222B__uFEFF__u2014_/* $VF was: spr▂∫﻿— */() {
      return this.spr_u2031_;
   }

   public sprlsha() {
      super("Value does not fall within the expected range.");
   }

   public char spr_u258E__u21C6__uFEFF__u2014_/* $VF was: spr▎⇆﻿— */() {
      return this.spr_u2026_;
   }

   public boolean spr_u2578__u222B__uFEFF__u2014_/* $VF was: spr╸∫﻿— */() {
      return this.spr_u201D_ != 0;
   }

   public sprlsha(String s) {
      super(s);
   }

   public sprlsha(String s, char i, char j, int k) {
      super(s);
      this.spr_u201D_ = (char)i;
      this.spr_u2026_ = (char)j;
      this.spr_u203C_ = k;
   }

   public char spr_u2515__u222B__uFEFF__u2014_/* $VF was: spr┕∫﻿— */() {
      return this.spr_u201D_;
   }
}
