package com.spire.presentation.packages;

public enum spriwq {
   spr_u2018_(sprvzca.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u0016?<\u0005\u001e\t\u0016\u0005\u001c"), (byte)-1),
   spr_u2020_(sprvzca.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\u0017\u000e\u001d"), (byte)0),
   spr_u2026_(sprvzca.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u0013\t\b?,\t\u0015\u0005\u001c"), (byte)1);

   private String spr_u203C_;
   private byte spr_u201D_;

   static {
      spriwq[] aspriwq = new spriwq[3];
      boolean flag = true;
      aspriwq[0] = spr_u2018_;
      aspriwq[1] = spr_u2020_;
      aspriwq[2] = spr_u2026_;
   }

   public static spriwq spr_u3180__u2539_/* $VF was: sprㆀ┹ */(long i) {
      spriwq[] aspriwq = values();

      int a;
      for (int k = a = 0; k < aspriwq.length; k = ++a) {
         if (i == aspriwq[a].spr_u2540_/* $VF was: spr╀ */()) {
            return aspriwq[a];
         }
      }

      throw new sprdmia(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("nk\u0000lArE$TlIw\u0000wYiBkLkG}t}Pa"));
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }

   private spriwq(String name, byte value) {
      this.spr_u203C_ = name;
      this.spr_u201D_ = (byte)value;
   }
}
