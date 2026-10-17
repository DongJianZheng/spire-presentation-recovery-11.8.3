package com.spire.presentation.packages;

public class sprnjy extends sprrys {
   public static final int spr_u201D_ = 1036;
   private sprmzaa spr_u2031_;

   public sprnjy(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   @Override
   public void spr_u232B__u2543_/* $VF was: spr⌫╃ */(sprsaa sprsaa) {
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u232B__u2543_/* $VF was: spr⌫╃ */(sprsaa);
      }

      super.spr_u232B__u2543_/* $VF was: spr⌫╃ */(sprsaa);
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 1036;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) throws Exception {
      sprpdja sprpdja = new sprpdja(abyte);
      sprfgja a;
      (a = new sprfgja(sprpdja)).spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(i, 1);
      this.spr_u2031_.spr_u00A9__u251B_/* $VF was: spr©┛ */(a);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public sprmzaa spr_u2030__u2590_/* $VF was: spr‰▐ */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return this.spr_u2031_.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) throws Exception {
      sprpdja sprpdja = new sprpdja(abyte, i, j, false);
      sprujo a = new sprujo(sprpdja);
      a.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(0L, 1);
      int ax = sprpkja.spr_u215F__u233E__uFEFF__u2014_/* $VF was: spr⅟⌾﻿— */(a.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() + j);
      this.spr_u2031_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprlzaa.spr_u2554__u25A4_/* $VF was: spr╔▤ */(this.spr_u2019_, a), sprmzaa.class);
      if (this.spr_u2031_ == null) {
         throw new Exception(sprqdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("sZG@A\u0013p@V[PA\u0015APPZAQ\u0013\\@\u0015]ZG\u0015wRpZ]AR\\]PA\u001b"));
      }

      if (a.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() < ax) {
         throw new Exception(
            sprhgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "M\u0002r\u0012|\u0012q\t= M4o\u0011j\u0019s\u0017=\u0013r\u001ei\u0011t\u001enPp\u001fo\u0015=4z3r\u001ei\u0011t\u001ex\u0002=\u0002x\u0013r\u0002y\u00033"
            )
         );
      }
   }

   public sprnjy() {
      this.spr_u2026_ = 1036;
   }
}
