package com.spire.presentation.packages;

import com.spire.presentation.pdf.security.PdfSecurity;

public class spraoy extends sprrys {
   private sprppaa spr_u203C_;
   public static final int spr_u201D_ = 1035;

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) throws Exception {
      sprpdja sprpdja = new sprpdja(abyte);
      sprfgja a;
      (a = new sprfgja(sprpdja)).spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(i, 1);
      this.spr_u203C_.spr_u00A9__u251B_/* $VF was: spr©┛ */(a);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) throws Exception {
      sprpdja sprpdja = new sprpdja(abyte, i, j, false);
      sprujo a = new sprujo(sprpdja);
      a.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(0L, 1);
      int ax = sprpkja.spr_u215F__u233E__uFEFF__u2014_/* $VF was: spr⅟⌾﻿— */(a.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() + j);
      this.spr_u203C_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprlzaa.spr_u2554__u25A4_/* $VF was: spr╔▤ */(this.spr_u2019_, a), sprppaa.class);
      if (this.spr_u203C_ == null) {
         throw new Exception(
            PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "!\u001e\u0015\u0004\u0013W\"\u0004\u0004\u001f\u0002\u0005G\u0005\u0002\u0014\b\u0005\u0003W\u000e\u0004G\u0019\b\u0003G3\u0000\u0010$\u0018\t\u0003\u0006\u001e\t\u0012\u0015Y"
            )
         );
      }

      if (a.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() < ax) {
         throw new Exception(
            sprssy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "3D\fT\u0002T\u000fOCf3r\u0011W\u0014_\rQ$D\fC\u0013\u0016\u0000Y\rB\u0002_\rEC[\fD\u0006\u0016'Q\u0004u\fX\u0017W\nX\u0006DCD\u0006U\fD\u0007EM"
            )
         );
      }
   }

   public spraoy(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 1035;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return this.spr_u203C_.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public sprppaa spr_u2030__u2590_/* $VF was: spr‰▐ */() {
      return this.spr_u203C_;
   }

   public spraoy() {
      this.spr_u2026_ = 1035;
   }
}
