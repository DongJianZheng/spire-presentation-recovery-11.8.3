package com.spire.presentation.packages;

public enum sprqfz {
   spr_u201C_("Title", (byte)0),
   spr_u2022_("Outline", (byte)1),
   spr_u201D_(sprqpb.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\u0007~\u0006u\u0006p\u0017"), (byte)2),
   spr_u2026_("Text", (byte)3),
   spr_u2122_(sprqpja.spr_u2156__u201C_/* $VF was: spr⅖“ */("0T\u0016V\u001fO\u0014"), (byte)4),
   spr_u00AE_(sprqpja.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u0015L\u0012E\u0003"), (byte)5),
   spr_u00A9_(sprqpja.spr_u2156__u201C_/* $VF was: spr⅖“ */("4N\u0016T\u0003"), (byte)6),
   spr_u2018_("Table", (byte)7),
   spr_u2021_(sprqpb.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u0000{\u0011t\u0013n\u0006"), (byte)8),
   spr_u2031_(sprqpb.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u0013{\u0017"), (byte)9),
   spr_u2020_("Notes", (byte)10),
   spr_u2046_(sprqpja.spr_u2156__u201C_/* $VF was: spr⅖“ */("?G\u0019B\u0018S\u0003"), (byte)11);

   private byte spr_u2019_;
   private String spr_u00B6_;

   static {
      sprqfz[] asprqfz = new sprqfz[12];
      boolean flag = true;
      asprqfz[0] = spr_u201C_;
      asprqfz[1] = spr_u2022_;
      asprqfz[2] = spr_u201D_;
      asprqfz[3] = spr_u2026_;
      asprqfz[4] = spr_u2122_;
      asprqfz[5] = spr_u00AE_;
      asprqfz[6] = spr_u00A9_;
      asprqfz[7] = spr_u2018_;
      asprqfz[8] = spr_u2021_;
      asprqfz[9] = spr_u2031_;
      asprqfz[10] = spr_u2020_;
      asprqfz[11] = spr_u2046_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2019_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u00B6_;
   }

   private sprqfz(String name, byte value) {
      this.spr_u00B6_ = name;
      this.spr_u2019_ = (byte)value;
   }
}
