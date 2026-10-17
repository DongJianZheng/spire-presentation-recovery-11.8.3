package com.spire.presentation.packages;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class spretf implements sprxl {
   private final String spr_u203C_;
   private final int spr_u201D_;
   private static final Map<String, spretf> spr_u2031_;

   public static spretf spr_u232D__u222F_/* $VF was: spr⌭∯ */(String s, int i, int j, int k) {
      if (s == null) {
         throw new NullPointerException(sprdxba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\\\n_\u001fY\u0019X\u0000~\f]\b\u0010P\rM^\u0018\\\u0001"));
      } else {
         return spr_u2031_.get(spr_u2513__u222F_/* $VF was: spr┓∯ */(s, i, j, k));
      }
   }

   static {
      HashMap hashmap;
      (hashmap = new HashMap())
         .put(spr_u2513__u222F_/* $VF was: spr┓∯ */("SHA-256", 32, 16, 67), new spretf(16777217, sprilaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(",=/!+-(::@V@ND$%JD")));
      hashmap.put(
         spr_u2513__u222F_/* $VF was: spr┓∯ */("SHA-512", 64, 16, 131), new spretf(33554434, sprdxba.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\"d>`2c%q_\u001dX\u0001_o:\u0001["))
      );
      hashmap.put(spr_u2513__u222F_/* $VF was: spr┓∯ */("SHAKE128", 32, 16, 67), new spretf(50331651, sprilaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(",=/!+-(::9>CIJ$%JD")));
      hashmap.put(spr_u2513__u222F_/* $VF was: spr┓∯ */("SHAKE256", 64, 16, 131), new spretf(67108868, sprdxba.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\"d>`2c%q&u_\u0005[o:\u0001[")));
      spr_u2031_ = Collections.unmodifiableMap(hashmap);
   }

   @Override
   public int spr_u232B__u2013_/* $VF was: spr⌫– */() {
      return this.spr_u201D_;
   }

   @Override
   public String toString() {
      return this.spr_u203C_;
   }

   private static String spr_u2513__u222F_(String arg0, int arg1, int arg2, int arg3) {
      if (arg0 == null) {
         throw new NullPointerException(sprilaa.spr_u2156__u201C_("\u0013\u0017\u0015\u0014\u0000\u0012\u0006\u0013\u001f5\u0013\u0016\u0017[OFR\u0015\u0007\u0017\u001e"));
      } else {
         return (new StringBuilder()).insert(0, arg0).append("-").append(arg1).append("-").append(arg2).append("-").append(arg3).toString();
      }
   }

   private spretf(int value, String name) {
      this.spr_u201D_ = value;
      this.spr_u203C_ = name;
   }
}
