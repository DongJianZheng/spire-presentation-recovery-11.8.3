package com.spire.presentation.packages;

import java.io.IOException;
import java.io.Reader;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class sprawg extends sprqwg {
   public static final String spr_uFE3B_ = "DSA PRIVATE KEY";
   public static final String spr_u203B_ = "ATTRIBUTE CERTIFICATE";
   public static final String spr_u00A7_ = "X509 CERTIFICATE";
   public static final String spr_u2046_ = "CERTIFICATE REQUEST";
   public static final String spr_u2122_ = "PRIVATE KEY";
   public static final String spr_u2021_ = "TRUSTED CERTIFICATE";
   public static final String spr_u2022_ = "EC PARAMETERS";
   public static final String spr_u00AE_ = "ENCRYPTED PRIVATE KEY";
   public static final String spr_u00A9_ = "NEW CERTIFICATE REQUEST";
   public static final String spr_u2019_ = "PKCS7";
   public static final String spr_u00B6_ = "X509 CRL";
   public static final String spr_u201C_ = "CERTIFICATE";
   public static final String spr_u2018_ = "CMS";
   public static final String spr_u2020_ = "EC PRIVATE KEY";
   public static final String spr_u2026_ = "RSA PRIVATE KEY";
   public static final String spr_u203C_ = "RSA PUBLIC KEY";
   public final Map spr_u201D_ = new HashMap();
   public static final String spr_u2031_ = "PUBLIC KEY";

   public Object spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */() throws IOException {
      sprcle sprcle;
      if ((sprcle = this.spr_u06E9__u203B_/* $VF was: spr۩※ */()) != null) {
         String s = sprcle.spr_u2583_/* $VF was: spr▃ */();
         Object object;
         if ((object = this.spr_u201D_.get(s)) != null) {
            return ((sprkh)object).spr_u250B__u2013_/* $VF was: spr┋– */(sprcle);
         } else {
            throw new IOException(new StringBuilder().insert(0, sprugg.spr_u2156__u201C_/* $VF was: spr⅖“ */("ikn`\u007fj{kuvya<j~oyfh?<")).append(s).toString());
         }
      } else {
         return null;
      }
   }

   public sprawg(Reader reader) {
      super(reader);
      this.spr_u201D_.put("CERTIFICATE REQUEST", new sprxah(null));
      this.spr_u201D_.put("NEW CERTIFICATE REQUEST", new sprxah(null));
      this.spr_u201D_.put("CERTIFICATE", new sprfsg(null));
      this.spr_u201D_.put("TRUSTED CERTIFICATE", new sprhkg(null));
      this.spr_u201D_.put("X509 CERTIFICATE", new sprfsg(null));
      this.spr_u201D_.put("X509 CRL", new sprsvg(null));
      this.spr_u201D_.put("PKCS7", new sprowg(null));
      this.spr_u201D_.put("CMS", new sprowg(null));
      this.spr_u201D_.put("ATTRIBUTE CERTIFICATE", new sprfwg(null));
      this.spr_u201D_.put("EC PARAMETERS", new sprxvg(null));
      this.spr_u201D_.put("PUBLIC KEY", new spruwg());
      this.spr_u201D_.put("RSA PUBLIC KEY", new sprzqg());
      this.spr_u201D_.put("RSA PRIVATE KEY", new sprfyg(new sprixg(null)));
      this.spr_u201D_.put("DSA PRIVATE KEY", new sprfyg(new sprkvg(null)));
      this.spr_u201D_.put("EC PRIVATE KEY", new sprfyg(new sprxrg(null)));
      this.spr_u201D_.put("ENCRYPTED PRIVATE KEY", new sprswg());
      this.spr_u201D_.put("PRIVATE KEY", new spretg());
   }

   public Set<String> spr_u2109__u2326_/* $VF was: spr℉⌦ */() {
      return Collections.unmodifiableSet(this.spr_u201D_.keySet());
   }
}
