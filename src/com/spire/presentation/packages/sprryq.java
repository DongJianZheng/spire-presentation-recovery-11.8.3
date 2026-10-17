package com.spire.presentation.packages;

public enum sprryq {
   spr_u2031_(sprxwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("KvA\\{~wv{|"), (byte)-1),
   spr_u00B6_(sprxwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Pwp}"), (byte)0),
   spr_u2019_(sprmro.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u001dG\u0019"), (byte)1),
   spr_u201C_(sprmro.spr_u2156__u201C_/* $VF was: spr⅖“ */("/A\u0011"), (byte)2),
   spr_u203C_(sprmro.spr_u2156__u201C_/* $VF was: spr⅖“ */(".Q\fX\u001dW\u0019"), (byte)3),
   spr_u2020_(sprmro.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\tX\b]\fX\u0005"), (byte)4);

   private byte spr_u2026_;
   private String spr_u201D_;

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   static {
      sprryq[] asprryq = new sprryq[6];
      boolean flag = true;
      asprryq[0] = spr_u2031_;
      asprryq[1] = spr_u00B6_;
      asprryq[2] = spr_u2019_;
      asprryq[3] = spr_u201C_;
      asprryq[4] = spr_u203C_;
      asprryq[5] = spr_u2020_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2026_;
   }

   public static sprryq spr_u2502__u253A_/* $VF was: spr│┺ */(long i) {
      sprryq[] asprryq = values();

      int a;
      for (int k = a = 0; k < asprryq.length; k = ++a) {
         if (i == asprryq[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprryq[a];
         }
      }

      throw new sprdmia(sprxwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Pw>p\u007fn{8jpwk>kjjwvyYrqyvs}pl"));
   }

   private sprryq(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u2026_ = (byte)value;
   }
}
