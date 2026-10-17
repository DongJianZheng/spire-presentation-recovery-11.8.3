package com.spire.presentation.packages;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class sprmqf implements sprxl {
   private sprmqf(int value, String name) {
      this.spr_u203C_ = value;
      this.spr_u201D_ = name;
   }

   private final int spr_u203C_;
   private final String spr_u201D_;
   private static final Map<String, sprmqf> spr_u2031_;

   @Override
   public int spr_u232B__u2013_/* $VF was: spr⌫– */() {
      return this.spr_u203C_;
   }

   @Override
   public String toString() {
      return this.spr_u201D_;
   }

   static {
      HashMap hashmap;
      (hashmap = new HashMap())
         .put(spr_u203B__u2242_/* $VF was: spr※≂ */("SHA-256", 32, 16, 67, 10), new sprmqf(1, sprzcf.spr_u2156__u201C_/* $VF was: spr⅖“ */("k,`2l2{ \u0001>\u0002QlS\u0006W")));
      hashmap.put(
         spr_u203B__u2242_/* $VF was: spr※≂ */("SHA-256", 32, 16, 67, 16),
         new sprmqf(2, sprywe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001\u001e\n\u0000\u0006\u0000\u0011\u0012k\fhe\u0006ale"))
      );
      hashmap.put(spr_u203B__u2242_/* $VF was: spr※≂ */("SHA-256", 32, 16, 67, 20), new sprmqf(3, sprzcf.spr_u2156__u201C_/* $VF was: spr⅖“ */("k,`2l2{ \u0001>\u0001QlS\u0006W")));
      hashmap.put(
         spr_u203B__u2242_/* $VF was: spr※≂ */("SHA-512", 64, 16, 131, 10),
         new sprmqf(4, sprywe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001\u001e\n\u0000\u0006\u0000\u0011\u0012k\fhc\u0006fha"))
      );
      hashmap.put(spr_u203B__u2242_/* $VF was: spr※≂ */("SHA-512", 64, 16, 131, 16), new sprmqf(5, sprzcf.spr_u2156__u201C_/* $VF was: spr⅖“ */("k,`2l2{ \u0001>\u0002WlT\u0002S")));
      hashmap.put(
         spr_u203B__u2242_/* $VF was: spr※≂ */("SHA-512", 64, 16, 131, 20),
         new sprmqf(6, sprywe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001\u001e\n\u0000\u0006\u0000\u0011\u0012k\fkc\u0006fha"))
      );
      hashmap.put(spr_u203B__u2242_/* $VF was: spr※≂ */("SHAKE128", 32, 16, 67, 10), new sprmqf(7, sprzcf.spr_u2156__u201C_/* $VF was: spr⅖“ */("9~2`>`)r*v>\u0002QlS\u0006W")));
      hashmap.put(
         spr_u203B__u2242_/* $VF was: spr※≂ */("SHAKE128", 32, 16, 67, 16),
         new sprmqf(8, sprywe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u0014\u0000\n\f\n\u001b\u0018\u0018\u001c\fhe\u0006ale"))
      );
      hashmap.put(spr_u203B__u2242_/* $VF was: spr※≂ */("SHAKE128", 32, 16, 67, 20), new sprmqf(9, sprzcf.spr_u2156__u201C_/* $VF was: spr⅖“ */("9~2`>`)r*v>\u0001QlS\u0006W")));
      hashmap.put(
         spr_u203B__u2242_/* $VF was: spr※≂ */("SHAKE256", 64, 16, 131, 10),
         new sprmqf(10, sprywe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u0014\u0000\n\f\n\u001b\u0018\u0018\u001c\fhc\u0006fha"))
      );
      hashmap.put(spr_u203B__u2242_/* $VF was: spr※≂ */("SHAKE256", 64, 16, 131, 16), new sprmqf(11, sprzcf.spr_u2156__u201C_/* $VF was: spr⅖“ */("9~2`>`)r*v>\u0002WlT\u0002S")));
      hashmap.put(
         spr_u203B__u2242_/* $VF was: spr※≂ */("SHAKE256", 64, 16, 131, 20),
         new sprmqf(12, sprywe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u0014\u0000\n\f\n\u001b\u0018\u0018\u001c\fkc\u0006fha"))
      );
      spr_u2031_ = Collections.unmodifiableMap(hashmap);
   }

   public static sprmqf spr_u2542__u222F_/* $VF was: spr╂∯ */(String s, int i, int j, int k, int l) {
      if (s == null) {
         throw new NullPointerException(sprywe.spr_u2156__u201C_/* $VF was: spr⅖“ */("2546!0'1>\u0017246ynds7&5?"));
      } else {
         return spr_u2031_.get(spr_u203B__u2242_/* $VF was: spr※≂ */(s, i, j, k, l));
      }
   }

   private static String spr_u203B__u2242_(String arg0, int arg1, int arg2, int arg3, int arg4) {
      if (arg0 == null) {
         throw new NullPointerException(sprzcf.spr_u2156__u201C_("\u0000_\u0006\\\u0013Z\u0015[\f}\u0000^\u0004\u0013\\\u000eA]\u0014_\r"));
      } else {
         return (new StringBuilder()).insert(0, arg0).append("-").append(arg1).append("-").append(arg2).append("-").append(arg3).append("-").append(arg4).toString();
      }
   }
}
