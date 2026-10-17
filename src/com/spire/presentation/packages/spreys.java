package com.spire.presentation.packages;

public abstract class spreys extends sprywq {
   public sprysga spr_u203B_;
   public static final String spr_u00A7_ = "urn:schemas-microsoft-com:vml";
   public static final String spr_u2046_ = "http://schemas.microsoft.com/office/2006/activeX";
   public static final String spr_u2122_ = "http://schemas.microsoft.com/office/powerpoint/2010/main";
   public boolean spr_u2021_ = false;
   public static final String spr_u2022_ = "http://schemas.microsoft.com/office/powerpoint/2007/7/12/main";
   public static final String spr_u00AE_ = "http://schemas.openxmlformats.org/markup-compatibility/2006";
   public static final String spr_u00A9_ = "http://schemas.microsoft.com/office/powerpoint/2012/main";
   public boolean spr_u2019_ = false;
   public static final String spr_u00B6_ = "http://schemas.openxmlformats.org/drawingml/2006/main";
   public static final String spr_u201C_ = "http://schemas.openxmlformats.org/officeDocument/2006/extended-properties";
   public static final String spr_u2018_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
   public static final String spr_u2020_ = "http://schemas.openxmlformats.org/presentationml/2006/main";
   public boolean spr_u2026_ = false;
   public static sprtyo spr_u203C_ = new sprtyo();
   public static sprtyo spr_u201D_ = new sprtyo();
   private static String[] spr_u2031_;

   static {
      String[] astring = new String[18];
      boolean flag = true;
      astring[0] = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
      astring[1] = "r";
      astring[2] = "http://schemas.openxmlformats.org/presentationml/2006/main";
      astring[3] = "p";
      astring[4] = "http://schemas.microsoft.com/office/2006/activeX";
      astring[5] = sprqwg.spr_u2156__u201C_/* $VF was: spr⅖“ */("}/");
      astring[6] = "http://schemas.openxmlformats.org/drawingml/2006/main";
      astring[7] = "a";
      astring[8] = "http://schemas.microsoft.com/office/powerpoint/2010/main";
      astring[9] = "p14";
      astring[10] = "urn:schemas-microsoft-com:vml";
      astring[11] = "v";
      astring[12] = "http://schemas.openxmlformats.org/markup-compatibility/2006";
      astring[13] = sprzcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\u0001");
      astring[14] = "http://schemas.openxmlformats.org/officeDocument/2006/extended-properties";
      astring[15] = "";
      astring[16] = "http://schemas.microsoft.com/office/powerpoint/2012/main";
      astring[17] = "p15";
      spr_u2031_ = astring;

      byte a;
      for (byte b1 = a = 0; b1 < spr_u2031_.length; b1 = a) {
         spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(spr_u2031_[a], spr_u2031_[a + 1]);
         String s = spr_u2031_[a + 1];
         byte b2 = a;
         a += 2;
         spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, spr_u2031_[b2]);
      }
   }

   @Override
   public sprqwq createElement(String s, String s1, String s2) {
      sprwps a;
      return (a = new sprwps(s, s1, s2, this)) != null ? a : new sprwps(s, s1, s2, this);
   }

   public sprwps spr_u252F__u253B_/* $VF was: spr┯┻ */() {
      return (sprwps)super.spr_u252F__u253B_/* $VF was: spr┯┻ */();
   }
}
