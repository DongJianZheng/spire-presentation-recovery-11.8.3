package com.spire.presentation.packages;

import com.spire.presentation.pdf.security.PdfSecurity;

@sprtea
public final class sprnbo {
   public static final byte spr_u2020_ = 3;
   public static final int spr_u2026_ = 4;
   public static final byte spr_u203C_ = 2;
   public static final byte spr_u201D_ = 0;
   public static final byte spr_u2031_ = 1;

   public static byte spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"%\u000e\u0013\u0012").equals(s)) {
         return 0;
      } else if (sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u000b.=2").equals(s)) {
         return 1;
      } else if (PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */("2>\t\u0003VA").equals(s)) {
         return 2;
      } else if (sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u001e'#xa").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(
            PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u0019\f\u0019\b\u0000\tW#\u0016\u0013\u00163\u000e\u0017\u0012G\u0019\u0006\u001a\u0002Y")
         );
      }
   }

   public static byte[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      byte[] abyte = new byte[4];
      boolean flag = true;
      abyte[0] = 0;
      abyte[1] = 1;
      abyte[2] = 2;
      abyte[3] = 3;
      return abyte;
   }

   public static String spr_uFE34__u2503_/* $VF was: spr︴┃ */(byte i) {
      if (0 == i) {
         return sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\u000b.=2");
      } else if (1 == i) {
         return PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */("$%\u000e\u0013\u0012");
      } else if (2 == i) {
         return sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\u001e'#xa");
      } else {
         return 3 == i ? PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */("4>\t\u0003VA") : sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002'<'8>9i\u0013(#(\u00030',w?6%\",y");
      }
   }

   public static String spr_u2020__u2503_/* $VF was: spr†┃ */(byte i) {
      if (0 == i) {
         return PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"%\u000e\u0013\u0012");
      } else if (1 == i) {
         return sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u000b.=2");
      } else if (2 == i) {
         return PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */("2>\t\u0003VA");
      } else {
         return 3 == i
            ? sprjyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u001e'#xa")
            : PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\t\u001c\t\u0018\u0010\u0019G3\u0006\u0003\u0006#\u001e\u0007\u0002W\u0011\u0016\u000b\u0002\u0002Y");
      }
   }
}
