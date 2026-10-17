package com.spire.presentation.packages;

public enum sproer {
   spr_u00A9_(spruin.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\nv\u0000"), (byte)-1),
   spr_u2031_(spruin.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u000bG'}\u0002q\u000b"), (byte)0),
   spr_u2022_(spruin.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u000bG v\u0001"), (byte)1),
   spr_u2020_(spruin.spr_u2156__u201C_/* $VF was: spr⅖“ */("'}\u0002q\u000b"), (byte)2),
   spr_u2018_("End", (byte)3),
   spr_u201D_(sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e|\u001eQ-{\"y"), (byte)4),
   spr_u2046_(sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("]/M\u0005}4p-w\u001eQ-{\"y"), (byte)5),
   spr_u2019_(sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("]/M\f}4a$M\u000ed$`"), (byte)6),
   spr_u2021_(sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e|\u001e_.g2w\u001e]4f"), (byte)7),
   spr_u203C_(sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("]/M\u000fw9f"), (byte)8),
   spr_u2026_(sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("]/M\u0011`$d"), (byte)9),
   spr_u00B6_(sprdab.spr_u2156__u201C_/* $VF was: spr⅖“ */("]/M\u0012f.b\u001eS4v(}"), (byte)10);

   private byte spr_u00AE_;
   private String spr_u201C_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201C_;
   }

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u201C_ = s;
   }

   static {
      sproer[] asproer = new sproer[12];
      boolean flag = true;
      asproer[0] = spr_u00A9_;
      asproer[1] = spr_u2031_;
      asproer[2] = spr_u2022_;
      asproer[3] = spr_u2020_;
      asproer[4] = spr_u2018_;
      asproer[5] = spr_u201D_;
      asproer[6] = spr_u2046_;
      asproer[7] = spr_u2019_;
      asproer[8] = spr_u2021_;
      asproer[9] = spr_u203C_;
      asproer[10] = spr_u2026_;
      asproer[11] = spr_u00B6_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u00AE_;
   }

   public static sproer spr_u2551__u2538_/* $VF was: spr║┸ */(int i) {
      sproer[] asproer = values();

      int a;
      for (int k = a = 0; k < asproer.length; k = ++a) {
         if (i == asproer[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asproer[a];
         }
      }

      return spr_u2031_;
   }

   public void spr_u201C__u2539_/* $VF was: spr“┹ */(byte i) {
      this.spr_u00AE_ = (byte)i;
   }

   private sproer(String name, byte value) {
      this.spr_u201C_ = name;
      this.spr_u00AE_ = (byte)value;
   }
}
