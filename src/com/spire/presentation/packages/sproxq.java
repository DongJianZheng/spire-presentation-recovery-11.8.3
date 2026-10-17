package com.spire.presentation.packages;

public enum sproxq {
   spr_u2020_(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\",("), (byte)-1),
   spr_u2031_(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007#6?##!("), (byte)0),
   spr_u201D_(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00075+9"), (byte)1),
   spr_u203C_(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007 2%#>+>"), (byte)2),
   spr_u2018_(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012,6%"), (byte)3),
   spr_u201C_(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014(0/"), (byte)4),
   spr_u2026_(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f(&$#\u0012\u0001,.!"), (byte)5);

   private String spr_u00A9_;
   private byte spr_u2019_;

   static {
      sproxq[] asproxq = new sproxq[7];
      boolean flag = true;
      asproxq[0] = spr_u2020_;
      asproxq[1] = spr_u2031_;
      asproxq[2] = spr_u201D_;
      asproxq[3] = spr_u203C_;
      asproxq[4] = spr_u2018_;
      asproxq[5] = spr_u201C_;
      asproxq[6] = spr_u2026_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u00A9_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2019_;
   }

   public static sproxq spr_u257A__u2539_/* $VF was: spr╺┹ */(long i) {
      sproxq[] asproxq = values();

      int a;
      for (int k = a = 0; k < asproxq.length; k = ++a) {
         if (i == asproxq[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asproxq[a];
         }
      }

      throw new sprdmia(sprywh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tugr&l\":3r.igi3h.t [+s t*\u007f)n"));
   }

   private sproxq(String name, byte value) {
      this.spr_u00A9_ = name;
      this.spr_u2019_ = (byte)value;
   }
}
