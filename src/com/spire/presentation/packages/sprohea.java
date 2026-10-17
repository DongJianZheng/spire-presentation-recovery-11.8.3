package com.spire.presentation.packages;

import java.util.Arrays;
import java.util.List;

public final class sprohea {
   public final String spr_u2018_;
   public final String spr_u2020_;
   public static final List<String> spr_u2026_;
   public final String spr_u203C_;
   public final String spr_u201D_;
   public final String spr_u2031_;

   public sprohea(String s, String s1, String s2, String s3, String s4) {
      this.spr_u2018_ = s;
      this.spr_u201D_ = sprdhea.spr_u2042__u2121_/* $VF was: spr⁂℡ */(s1, "value");
      this.spr_u2020_ = s2;
      this.spr_u2031_ = s3;
      boolean flag;
      String s5;
      if (s4 != null && !spr_u2026_.contains(s4)) {
         flag = false;
         s5 = s4;
      } else {
         flag = true;
         s5 = s4;
      }

      String s6 = sprgbo.spr_u2156__u201C_/* $VF was: spr⅖“ */("ljRjVsW$ZkTtKaJwPkW>\u0019!J$\u0011aAt\\gMa]>\u0019!J-");
      Object[] aobject = new Object[2];
      boolean flag1 = true;
      aobject[0] = s4;
      aobject[1] = spr_u2026_;
      this.spr_u203C_ = sprdhea.spr_u2031__u2121_/* $VF was: spr‱℡ */(flag, s5, String.format(s6, aobject));
   }

   static {
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = "none";
      astring[1] = sprwzq.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u001f)");
      astring[2] = sprgbo.spr_u2156__u201C_/* $VF was: spr⅖“ */("~Pt");
      astring[3] = sprwzq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007$\f.");
      astring[4] = "other";
      spr_u2026_ = Arrays.asList(astring);
   }

   public sprohea(String s, String s1) {
      this(s, s1, null, null, null);
   }
}
