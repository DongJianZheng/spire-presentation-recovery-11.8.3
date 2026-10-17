package com.spire.presentation.packages;

public class sprnsx {
   public static final String spr_u2019_ = "http://schemas.openxmlformats.org/markup-compatibility/2006";
   public static final String spr_u00B6_ = "http://schemas.microsoft.com/office/powerpoint/2010/main";
   public static char[] spr_u201C_;
   public static final String spr_u2018_ = "http://schemas.microsoft.com/office/2006/activeX";
   public static sprwvn spr_u2020_ = new sprwvn();
   public static char[] spr_u2026_ = "http://schemas.microsoft.com/office/powerpoint/2010/main".toCharArray();
   public static final String spr_u203C_ = "http://www.w3.org/XML/1998/namespace";
   public static final String spr_u201D_ = "http://schemas.microsoft.com/office/powerpoint/2007/7/12/main";
   public static final String spr_u2031_ = "http://schemas.microsoft.com/office/powerpoint/2012/main";

   public sprnsx() {
      spr_u2020_.add("http://schemas.openxmlformats.org/officeDocument/2006/relationships");
      spr_u2020_.add("http://schemas.openxmlformats.org/presentationml/2006/main");
      spr_u2020_.add("http://schemas.openxmlformats.org/drawingml/2006/main");
      spr_u2020_.add("http://schemas.microsoft.com/office/2006/activeX");
      spr_u2020_.add("http://schemas.microsoft.com/office/powerpoint/2010/main");
      spr_u2020_.add("http://schemas.microsoft.com/office/powerpoint/2012/main");
   }

   static {
      String s = sprppy.spr_u2156__u201C_/* $VF was: spr⅖“ */("%!h5k*?!h58{~ix{%!h5?*u8f<8{u+`*`+s<'");
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = "http://www.w3.org/XML/1998/namespace";
      spr_u201C_ = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject).toCharArray();
   }
}
