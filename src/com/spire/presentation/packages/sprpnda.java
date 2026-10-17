package com.spire.presentation.packages;

public abstract class sprpnda {
   private int spr_u203C_;
   private static byte[] spr_u201D_;
   private int spr_u2031_;

   public void spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja(sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\\|Jn^j"));
      }

      if (abyte.length < 12) {
         String s1 = sprtkh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "$R\u0007R\u0004N\u0004\u001b\u0004^\u001aH\b\\\f\u001b\u0005^\u0007\\\u001dSIR\u001a\u001bX\tIY\u0010O\fHG"
         );
         throw new sprawja(sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\\|Jn^j"), spresca.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte.length), s1);
      }

      if (!this.spr_u3181__u215C_/* $VF was: sprㆁ⅜ */(abyte)) {
         String s2 = sprtkh.spr_u2156__u201C_/* $VF was: spr⅖“ */("r\u0007M\bW\u0000_Io\u0010K\f@YFIV\fH\u001aZ\u000e^G");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = this.spr_u2031_;
         String s = String.format(s2, aobject);
         throw new sprquha(s, sprzgn.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\\|Jn^j"));
      }
   }

   static {
      byte[] abyte = new byte[8];
      boolean flag = true;
      abyte[0] = 78;
      abyte[1] = 84;
      abyte[2] = 76;
      abyte[3] = 77;
      abyte[4] = 83;
      abyte[5] = 83;
      abyte[6] = 80;
      abyte[7] = 0;
      spr_u201D_ = abyte;
   }

   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2031_;
   }

   public sprpnda(int i) {
      this.spr_u2031_ = i;
   }

   public abstract byte[] spr_u00A7__u00AC_/* $VF was: spr§¬ */();

   public void spr_u2247__u2507_/* $VF was: spr≇┇ */(int i) {
      this.spr_u203C_ = i;
   }

   public int spr_u2528__u21C7_/* $VF was: spr┨⇇ */() {
      return this.spr_u203C_;
   }

   public byte[] spr_u257B__u215C_/* $VF was: spr╻⅜ */(int i) {
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(spr_u201D_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, 8);
      abyte[8] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(this.spr_u2031_, 9);
      abyte[9] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(this.spr_u2031_ >> 8, 9);
      abyte[10] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(this.spr_u2031_ >> 16, 9);
      abyte[11] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(this.spr_u2031_ >> 24, 9);
      return abyte;
   }

   public boolean spr_u3181__u215C_/* $VF was: sprㆁ⅜ */(byte[] abyte) {
      int i;
      for (int j = i = 0; j < spr_u201D_.length; j = ++i) {
         if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[i], 6) != spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spr_u201D_[i], 6)) {
            return false;
         }
      }

      return spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(abyte, 8), 10) == this.spr_u2031_;
   }
}
