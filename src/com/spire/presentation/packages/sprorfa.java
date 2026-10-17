package com.spire.presentation.packages;

public class sprorfa {
   private final long spr_u2020_;
   private final byte[] spr_u2026_;
   private long spr_u203C_;
   private final spreen spr_u201D_;
   private int spr_u2031_;

   public sprhtfa spr_u21C6__u201C__uFEFF__u2014_/* $VF was: spr⇆“﻿— */() {
      byte b0 = 0;
      String s = null;
      this.spr_u2031_ = 0;
      int i;
      if ((i = (int)sprrgga.spr_u25A6__u2042__uFEFF__u2014_/* $VF was: spr▦⁂﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_).spr_u2547__u2449__uFEFF__u2014_/* $VF was: spr╇⑉﻿— */(), this.spr_u2020_ - this.spr_u203C_))
         > 0) {
         this.spr_u201D_.spr_u2509__u2502_/* $VF was: spr┉│ */(this.spr_u203C_, 0);
         int j = this.spr_u201D_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(this.spr_u2026_, 0, i);
         if (j > 0) {
            this.spr_u203C_ += j;
            this.spr_u2031_ = j;
         } else {
            String[] astring = new String[3];
            boolean flag = true;
            astring[0] = sprirca.spr_u2156__u201C_/* $VF was: spr⅖“ */("!A\fN\rTBR\u0007A\u0006\u0000");
            astring[1] = sprmija.spr_u2243_/* $VF was: spr≃ */(i);
            astring[2] = sprtiha.spr_u2156__u201C_/* $VF was: spr⅖“ */("&V\u007f@cG&Rt[k\u0014u@tQgY(");
            s = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
            b0 = 2;
         }
      } else if (i == 0) {
         b0 = 1;
         s = sprirca.spr_u2156__u201C_/* $VF was: spr⅖“ */("6H\u0007R\u0007\u0000\u000bSBN\r\u0000\u000fO\u0010EBD\u0003T\u0003\u0000\u0016OBR\u0007A\u0006\u000e");
      }

      sprhtfa sprhtfa = new sprhtfa();
      sprhtfa.spr_u201D_ = s;
      sprhtfa.spr_u2031_ = b0;
      sprhtfa.spr_u2026_ = this.spr_u2026_;
      sprhtfa.spr_u203C_ = this.spr_u2031_;
      return sprhtfa;
   }

   public sprorfa(spreen spreen, long i, long j) {
      if (spreen == null) {
         throw new sprkyja("stream");
      }

      if (j < 0L) {
         throw new sprawja(
            sprtiha.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u007f@cGE[sZr"),
            sprirca.spr_u2156__u201C_/* $VF was: spr⅖“ */("/U\u0011TBB\u0007\u0000\u0012O\u0011I\u0016I\u0014EBN\u0017M\u0000E\u0010\u000e")
         );
      }

      this.spr_u201D_ = spreen;
      this.spr_u203C_ = i;
      sprorfa sprorfa;
      if (j == 0L) {
         sprorfa = this;
         byte[] abyte = new byte[0];
         boolean flag = true;
         this.spr_u2026_ = abyte;
      } else {
         sprorfa = this;
         this.spr_u2026_ = sprgvfa.spr_u2588__u2019__uFEFF__u2014_/* $VF was: spr█’﻿— */(j);
      }

      this.spr_u2020_ = this.spr_u203C_ + j;
   }
}
