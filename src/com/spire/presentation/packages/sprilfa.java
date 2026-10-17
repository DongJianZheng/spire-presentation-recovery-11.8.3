package com.spire.presentation.packages;

public final class sprilfa implements Cloneable {
   public int[] spr_u203C_;
   public int spr_u201D_;
   public int spr_u2031_;

   private sprilfa(int flags, int value, sprwufa firstFlag, sprzmfa secondFlag, int[] values) {
      this.spr_u2031_ = flags;
      if (firstFlag != null) {
         this.spr_u2031_ |= firstFlag.spr_u25A1__u201C_/* $VF was: spr□“ */();
      }
      if (secondFlag != null) {
         this.spr_u2031_ |= secondFlag.spr_u25A1__u201C_/* $VF was: spr□“ */();
      }
      this.spr_u201D_ = value;
      this.spr_u203C_ = values;
   }

   public static sprilfa spr_u2518__u2020__uFEFF__u2014_/* $VF was: spr┘†﻿— */(int i, sprwufa sprwufa, sprzmfa sprzmfa) {
      return new sprilfa(0, i, sprwufa, sprzmfa, null);
   }

   public static sprilfa spr_u215D__u2021__uFEFF__u2014_/* $VF was: spr⅝‡﻿— */(int i, sprsqfa sprsqfa, sprwufa sprwufa, sprzmfa sprzmfa) {
      if (sprsqfa == null) {
         throw new IllegalArgumentException(sprwzq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u0004-\r\r\u0011'\t;E=\u00040B*E<\u0000~\u000b+\t2"));
      } else {
         return new sprilfa(sprsqfa.spr_u25A1__u201C_/* $VF was: spr□“ */(), i, sprwufa, sprzmfa, null);
      }
   }

   public static sprilfa spr_u3028__u2021__uFEFF__u2014_/* $VF was: spr〨‡﻿— */(int i, int[] aint, sprwufa sprwufa, sprzmfa sprzmfa) {
      if (aint == null) {
         throw new IllegalArgumentException(sprjjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("*0=9\u000f#<07q-0 v:q,4n?;=\""));
      } else if (aint.length == 0) {
         throw new IllegalArgumentException(sprwzq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001?\u00166$,\u0017?\u001c~\u0006?\u000by\u0011~\u0007;E;\b.\u0011'"));
      } else {
         return new sprilfa(7, i, sprwufa, sprzmfa, aint);
      }
   }
}
