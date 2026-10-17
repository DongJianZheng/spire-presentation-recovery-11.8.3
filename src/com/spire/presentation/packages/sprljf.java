package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Map;

public class sprljf {
   private static Map<String, sprlem> spr_u201D_ = new HashMap<>();
   private static Map<sprlem, String> spr_u2031_ = new HashMap<>();

   public static sprgf spr_u2121__u222F_/* $VF was: spr℡∯ */(sprlem sprlem) {
      if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u233B_)) {
         return new sprohl();
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u2013_)) {
         return new sprocl();
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_u2026_)) {
         return new sprnil(128);
      } else if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprwr.spr_uFE34_)) {
         return new sprnil(256);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprrdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("~%y.h$l%b1n/+/b,n8\u007fkD\u0002Oq+")).append(sprlem).toString()
         );
      }
   }

   static {
      spr_u201D_.put("SHA-256", sprwr.spr_u233B_);
      spr_u201D_.put("SHA-512", sprwr.spr_u2013_);
      spr_u201D_.put("SHAKE128", sprwr.spr_u2026_);
      spr_u201D_.put("SHAKE256", sprwr.spr_uFE34_);
      spr_u2031_.put(sprwr.spr_u233B_, "SHA-256");
      spr_u2031_.put(sprwr.spr_u2013_, "SHA-512");
      spr_u2031_.put(sprwr.spr_u2026_, "SHAKE128");
      spr_u2031_.put(sprwr.spr_uFE34_, "SHAKE256");
   }

   public static int spr_u2122__u2242_/* $VF was: spr™≂ */(sprgf sprgf) {
      return sprgf instanceof sprud ? sprgf.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() * 2 : sprgf.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
   }

   public static String spr_u2524__u222F_/* $VF was: spr┤∯ */(sprlem sprlem) {
      String s;
      if ((s = spr_u2031_.get(sprlem)) != null) {
         return s;
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprqjba.spr_u2156__u201C_/* $VF was: spr⅖“ */("P=W6F<B=L)@7\u00057L4@ QsJ:Ai\u0005")).append(sprlem).toString()
         );
      }
   }

   public static sprlem spr_u00A9__u2242_/* $VF was: spr©≂ */(String s) {
      sprlem sprlem;
      if ((sprlem = spr_u201D_.get(s)) != null) {
         return sprlem;
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprrdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(">e9n(d,e\"q.oko\"l.x?+%j&nq+")).append(s).toString()
         );
      }
   }
}
