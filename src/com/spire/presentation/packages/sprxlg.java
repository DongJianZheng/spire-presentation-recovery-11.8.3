package com.spire.presentation.packages;

import java.io.UnsupportedEncodingException;
import java.util.Locale;
import java.util.TimeZone;

public class sprxlg extends sproog {
   public static final String spr_u00B6_ = "details";
   public static final String spr_u201C_ = "summary";

   public String spr_u258D__u2022_/* $VF was: spr▍• */(Locale locale, TimeZone timezone) throws sprhig {
      return this.spr_u2159__u2031_/* $VF was: spr⅙‱ */("summary", locale, timezone);
   }

   public sprxlg(String s, String s1, String s2) throws NullPointerException, UnsupportedEncodingException {
      super(s, s1, s2);
   }

   public sprxlg(String s, String s1, String s2, Object[] aobject) throws NullPointerException, UnsupportedEncodingException {
      super(s, s1, s2, aobject);
   }

   public String spr_u258E__u2031_/* $VF was: spr▎‱ */(Locale locale, TimeZone timezone) throws sprhig {
      return this.spr_u2159__u2031_/* $VF was: spr⅙‱ */("details", locale, timezone);
   }

   public sprxlg(String s, String s1, Object[] aobject) throws NullPointerException {
      super(s, s1, aobject);
   }

   public sprxlg(String s, String s1) throws NullPointerException {
      super(s, s1);
   }

   public String spr_u2518__u2022_/* $VF was: spr┘• */(Locale locale) throws sprhig {
      return this.spr_u2159__u2031_/* $VF was: spr⅙‱ */("summary", locale, TimeZone.getDefault());
   }

   public String spr_u2541__u2022_/* $VF was: spr╁• */(Locale locale) throws sprhig {
      return this.spr_u2159__u2031_/* $VF was: spr⅙‱ */("details", locale, TimeZone.getDefault());
   }
}
