package com.spire.presentation.packages;

@sprtea
public abstract class sprxpo {
   public int spr_u201C_;
   public int spr_u2018_;
   public int spr_u2020_;
   public int spr_u2026_;
   private byte spr_u203C_ = -128;
   public int spr_u201D_;
   public int spr_u2031_;

   public byte spr_u2530__u251B_/* $VF was: spr┰┛ */() {
      return this.spr_u203C_;
   }

   public sprvkja spr_u00AC__u251C_/* $VF was: spr¬├ */(sprvkja sprvkja) {
      spr_u2590__u251B_/* $VF was: spr▐┛ */(sprvkja.spr_u2582__u2517_/* $VF was: spr▂┗ */());
      sprbnja sprbnjax;
      byte[] abyte2 = new byte[(sprbnjax = this.spr_u222F__u251B_/* $VF was: spr∯┛ */(sprvkja)).spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * sprbnjax.spr_u25D1__u251B_/* $VF was: spr◑┛ */()];
      boolean flag = true;
      byte[] abyte = abyte2;
      sprtlia.spr_u2506__u222F__uFEFF__u2014_/* $VF was: spr┆∯﻿— */(sprbnjax.spr_u233A__u251C_/* $VF was: spr⌺├ */(), abyte, 0, abyte.length);
      sprvkja sprvkjax;
      (sprvkjax = new sprvkja(sprvkja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprvkja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), 196865))
         .spr_u215F__u2517_/* $VF was: spr⅟┗ */(sprvkja.spr_u2026__u2513_/* $VF was: spr…┓ */(), sprvkja.spr_u2544__u250F_/* $VF was: spr╄┏ */());
      sprbnja sprbnjax__local27_15 = sprvkjax.spr_u2515__u233C__uFEFF__u2014_/* $VF was: spr┕⌼﻿— */(new sprpeja(0, 0, this.spr_u201D_, this.spr_u201C_), 2, sprvkjax.spr_u2582__u2517_/* $VF was: spr▂┗ */());
      sprxpo sprxpo = this;
      byte[] abyte3 = new byte[this.spr_u201C_ * sprbnjax__local27_15.spr_u25D1__u251B_/* $VF was: spr◑┛ */()];
      boolean flag1 = true;
      byte[] abyte1 = abyte3;
      sprlqo sprlqo = new sprlqo(abyte1);
      int i = 0;
      int j = this.spr_u2031_ - this.spr_u201D_;

      for (this.spr_u2026_ = 0; sprxpo.spr_u2026_ < this.spr_u201C_; this.spr_u2026_++) {
         sprxpo = this;
         sprlqo.spr_u2447__u224C_/* $VF was: spr⑇≌ */(this.spr_u2026_ * sprbnjax__local27_15.spr_u25D1__u251B_/* $VF was: spr◑┛ */());

         for (this.spr_u2018_ = 0; sprxpo.spr_u2018_ < this.spr_u201D_; this.spr_u2018_++) {
            sprxpo = this;
            this.spr_u2586__u251B_/* $VF was: spr▆┛ */(abyte, sprlqo, i);
            i++;
         }

         i += j;
         sprxpo = this;
      }

      spr_u2447__u251B_/* $VF was: spr⑇┛ */(sprvkja, sprbnjax__local27_15, sprvkjax, sprbnjax__local27_15, abyte1);
      return sprvkjax;
   }

   public void spr_u2538__u251B_/* $VF was: spr┸┛ */(byte i) {
      this.spr_u203C_ = (byte)i;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 2 ^ 5;
      int l1 = 4 << 4 ^ 1;
      int i2 = 4 << 4 ^ 2 << 2 ^ 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public abstract void spr_u2326__u251B_/* $VF was: spr⌦┛ */(int i, byte[] abyte, int j);

   private static void spr_u2447__u251B_(com.spire.presentation.packages.sprvkja arg0, com.spire.presentation.packages.sprbnja arg1, com.spire.presentation.packages.sprvkja arg2, com.spire.presentation.packages.sprbnja arg3, byte[] arg4) {
      ((com.spire.presentation.packages.sprvkja)(arg0)).spr_u2326__u2120_((com.spire.presentation.packages.sprbnja)(arg1));
      com.spire.presentation.packages.sprrgja recoveredValue1 = ((com.spire.presentation.packages.sprbnja)(arg3)).spr_u233A__u251C_();
      int recoveredValue2 = arg4.length;
      com.spire.presentation.packages.sprtlia.spr_u2508__u222F__uFEFF__u2014_((byte[])(arg4), (int)(0), (com.spire.presentation.packages.sprrgja)(recoveredValue1), (int)(recoveredValue2));
      ((com.spire.presentation.packages.sprvkja)(arg2)).spr_u2326__u2120_((com.spire.presentation.packages.sprbnja)(arg3));
      return;
   }

   private void spr_u2586__u251B_(byte[] arg0, com.spire.presentation.packages.sprlqo arg1, int arg2) {
      byte recoveredValue0 = arg0[arg2];
      int recoveredValue1 = (recoveredValue0 & 255);
      int recoveredValue2 = recoveredValue1;
      byte recoveredValue3 = this.spr_u203C_;
      int recoveredValue4 = (recoveredValue3 & 255);
      if (recoveredValue1 < recoveredValue4) {
         arg0[arg2] = (byte)0;
         int recoveredValue5 = recoveredValue2;
         byte recoveredValue6 = arg0[arg2];
         int recoveredValue7 = (recoveredValue6 & 255);
         if (recoveredValue7 != 255) {
            ((com.spire.presentation.packages.sprlqo)(arg1)).spr_u222C__u2516_();
            ((com.spire.presentation.packages.sprxpo)(this)).spr_u2326__u251B_((int)(recoveredValue5), (byte[])(arg0), (int)(arg2));
            return;
         } else {
            ((com.spire.presentation.packages.sprlqo)(arg1)).spr_u252D__u2516_();
            ((com.spire.presentation.packages.sprlqo)(arg1)).spr_u222C__u2516_();
            ((com.spire.presentation.packages.sprxpo)(this)).spr_u2326__u251B_((int)(recoveredValue5), (byte[])(arg0), (int)(arg2));
            return;
         }
      } else {
         arg0[arg2] = (byte)-1;
         int recoveredValue8 = (recoveredValue2 - 255);
         int recoveredValue9 = recoveredValue8;
         byte recoveredValue10 = arg0[arg2];
         int recoveredValue11 = (recoveredValue10 & 255);
         if (recoveredValue11 != 255) {
            ((com.spire.presentation.packages.sprlqo)(arg1)).spr_u222C__u2516_();
            ((com.spire.presentation.packages.sprxpo)(this)).spr_u2326__u251B_((int)(recoveredValue9), (byte[])(arg0), (int)(arg2));
            return;
         } else {
            ((com.spire.presentation.packages.sprlqo)(arg1)).spr_u252D__u2516_();
            ((com.spire.presentation.packages.sprlqo)(arg1)).spr_u222C__u2516_();
            ((com.spire.presentation.packages.sprxpo)(this)).spr_u2326__u251B_((int)(recoveredValue9), (byte[])(arg0), (int)(arg2));
            return;
         }
      }
   }

   private static void spr_u2590__u251B_(int arg0) {
      if (!(arg0 != 198659)) {
         return;
      }
      java.lang.IllegalStateException recoveredValue3 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprcxp.spr_u2156__u201C_((java.lang.String)(("hiNrMwRuIbY'MnEbQ'[hOj\\s"))))));
      throw recoveredValue3;
   }

   private com.spire.presentation.packages.sprbnja spr_u222F__u251B_(com.spire.presentation.packages.sprvkja arg0) {
      com.spire.presentation.packages.sprpeja recoveredValue3 = new com.spire.presentation.packages.sprpeja((int)(0), (int)(0), (int)((((com.spire.presentation.packages.sprvkja)(arg0)).spr_u222B__u00AC_())), (int)((((com.spire.presentation.packages.sprvkja)(arg0)).spr_u2525__uFEFF__u2014_())));
      int recoveredValue4 = ((com.spire.presentation.packages.sprvkja)(arg0)).spr_u2582__u2517_();
      com.spire.presentation.packages.sprbnja recoveredValue5 = ((com.spire.presentation.packages.sprvkja)(arg0)).spr_u2515__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprpeja)(recoveredValue3), (int)(1), (int)(recoveredValue4));
      com.spire.presentation.packages.sprbnja recoveredValue6 = recoveredValue5;
      int recoveredValue7 = ((com.spire.presentation.packages.sprbnja)(recoveredValue6)).spr_u222B__u00AC_();
      this.spr_u201D_ = recoveredValue7;
      int recoveredValue8 = ((com.spire.presentation.packages.sprbnja)(recoveredValue6)).spr_u2525__uFEFF__u2014_();
      this.spr_u201C_ = recoveredValue8;
      int recoveredValue9 = ((com.spire.presentation.packages.sprbnja)(recoveredValue6)).spr_u25D1__u251B_();
      this.spr_u2031_ = recoveredValue9;
      int recoveredValue10 = ((com.spire.presentation.packages.sprvkja)(arg0)).spr_u2582__u2517_();
      int recoveredValue11 = com.spire.presentation.packages.sprvkja.spr_u2581__u00AC__uFEFF__u2014_((int)(recoveredValue10));
      int recoveredValue12 = (recoveredValue11 / 8);
      this.spr_u2020_ = recoveredValue12;
      return (com.spire.presentation.packages.sprbnja)(recoveredValue5);
   }
}
