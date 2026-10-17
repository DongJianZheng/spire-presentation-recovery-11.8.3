package com.spire.presentation.packages;

public enum sprytaa {
   spr_u201D_(sproci.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\ra\u0007"), (byte)0),
   spr_u2031_(sproci.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u000ba\u0005c\u0007"), (byte)1),
   spr_u2020_(sproci.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\rz\u0000c\u0007"), (byte)2);

   private byte spr_u2018_;
   private String spr_u203C_;

   public static sprytaa spr_u2541__u25A2_/* $VF was: spr╁▢ */(long i) {
      sprytaa[] asprytaa = values();

      int a;
      for (int k = a = 0; k < asprytaa.length; k = ++a) {
         if (i == asprytaa[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprytaa[a];
         }
      }

      throw new sprdmia(sproci.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\r/\nn\u0014jB{\nf\u0011/\u0011{\u0010f\fh#c\u000bh\fb\u0007a\u0016"));
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }

   static {
      sprytaa[] asprytaa = new sprytaa[3];
      boolean flag = true;
      asprytaa[0] = spr_u201D_;
      asprytaa[1] = spr_u2031_;
      asprytaa[2] = spr_u2020_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2018_;
   }

   private sprytaa(String name, byte value) {
      this.spr_u203C_ = name;
      this.spr_u2018_ = (byte)value;
   }
}
