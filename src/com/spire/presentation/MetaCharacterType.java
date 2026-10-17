package com.spire.presentation;

import com.spire.presentation.packages.sprzkaa;

public enum MetaCharacterType {
   SLIDE_NUMER(sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013d)l%W\u000e}-m2"), 0),
   DATE_TIME(sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004i4m\u001f\\)e%"), 1),
   GENERIC_DATE_TIME(sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007m.m2a#W\u0004i4m\u001f\\)e%"), 2),
   FOOTER(sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("N/g4m2"), 3),
   HEADER(sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("@%i$m2"), 4),
   RTF_FORMAT_DATE_TIME(sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z4n\u001fN/z-i4W\u0004i4m\u001f\\)e%"), 5);

   private String spr_u201D_;
   private int spr_u2031_;

   MetaCharacterType(String name, int value) { this.spr_u201D_ = name; this.spr_u2031_ = value; }

   public String getName() {
      return this.spr_u201D_;
   }

   public int getValue() {
      return this.spr_u2031_;
   }

   static {
      MetaCharacterType[] ametacharactertype = new MetaCharacterType[6];
      boolean flag = true;
      ametacharactertype[0] = SLIDE_NUMER;
      ametacharactertype[1] = DATE_TIME;
      ametacharactertype[2] = GENERIC_DATE_TIME;
      ametacharactertype[3] = FOOTER;
      ametacharactertype[4] = HEADER;
      ametacharactertype[5] = RTF_FORMAT_DATE_TIME;
   }
}
