package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;
import java.util.HashMap;
import java.util.Map;

public class sprncf implements AlgorithmParameterSpec {
      private sprncf(sprivf parameters) {
      this.spr_u2031_ = sprkoe.spr_u2543__u201D_(parameters.spr_u232D__uFEFF__u2014_());
   }

   private static Map spr_u00B6_ = new HashMap();
   public static final sprncf spr_u201C_ = new sprncf(sprivf.spr_u2020_);
   public static final sprncf spr_u2018_ = new sprncf(sprivf.spr_uFE3B_);
   public static final sprncf spr_u2020_ = new sprncf(sprivf.spr_u201C_);
   public static final sprncf spr_u2026_ = new sprncf(sprivf.spr_u00AE_);
   public static final sprncf spr_u203C_ = new sprncf(sprivf.spr_u2018_);
   public static final sprncf spr_u201D_ = new sprncf(sprivf.spr_u00A9_);
   private final String spr_u2031_;

   static {
      spr_u00B6_.put(sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017T\f[\u0007Z\u0012\u0018\f\\\f\u0018\u0006Y\u0004F\u0016\\\u0006"), spr_u2020_);
      spr_u00B6_.put(sprmfka.spr_u2156__u201C_/* $VF was: spr⅖“ */("HTS[XZM\u0018S\\S\u0018Y\\HVOX@PT\\N][Y"), spr_u2026_);
      spr_u00B6_.put(sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0004\\\u000bW\nBH\\\f\\HV\nX\u0015G\u0000F\u0016P\u0001"), spr_u201D_);
      spr_u00B6_.put(sprmfka.spr_u2156__u201C_/* $VF was: spr⅖“ */("G[\\TWUB\u0017C\u0017VVTIFSV"), spr_u2018_);
      spr_u00B6_.put(sprtua.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0004\\\u000bW\nBHCHV\fG\u0006@\bO\u0000[\fA\rT\t"), spr_u203C_);
      spr_u00B6_.put(sprmfka.spr_u2156__u201C_/* $VF was: spr⅖“ */("HTS[XZM\u0018L\u0018YZWEHPIF_Q"), spr_u201C_);
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   public static sprncf spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      return (sprncf)spr_u00B6_.get(sprkoe.spr_u2578__u201D_/* $VF was: spr╸” */(s));
   }
}
