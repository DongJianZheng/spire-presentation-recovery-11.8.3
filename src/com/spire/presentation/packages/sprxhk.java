package com.spire.presentation.packages;

import java.io.UnsupportedEncodingException;
import java.util.Locale;
import java.util.TimeZone;

public class sprxhk extends sprrik {
   public static final String spr_u2020_ = "title";

   public sprxhk(String s, String s1, String s2, Object[] aobject) throws NullPointerException, UnsupportedEncodingException {
      super(s, s1, s2, aobject);
   }

   public sprxhk(String s, String s1) throws NullPointerException {
      super(s, s1);
   }

   public sprxhk(String s, String s1, String s2) throws NullPointerException, UnsupportedEncodingException {
      super(s, s1, s2);
   }

   public String spr_u252C__u2022_/* $VF was: spr┬• */(Locale locale, TimeZone timezone) throws sprljk {
      return this.spr_u2159__u2031_/* $VF was: spr⅙‱ */("title", locale, timezone);
   }

   public String spr_u2541__u2031_/* $VF was: spr╁‱ */(Locale locale) throws sprljk {
      return this.spr_u2159__u2031_/* $VF was: spr⅙‱ */("title", locale, TimeZone.getDefault());
   }

   public sprxhk(String s, String s1, Object[] aobject) throws NullPointerException {
      super(s, s1, aobject);
   }
}
