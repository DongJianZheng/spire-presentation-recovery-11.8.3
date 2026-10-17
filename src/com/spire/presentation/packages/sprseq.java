package com.spire.presentation.packages;

import java.util.List;
import java.util.Map;

public class sprseq extends Exception {
   public int spr_u203C_ = 0;
   public String spr_u201D_;
   public Map<String, List<String>> spr_u2031_ = null;

   public sprseq(int i, String s, Map<String, List<String>> map, String s1) {
      this(i, s);
      this.spr_u2031_ = map;
      this.spr_u201D_ = s1;
   }

   public sprseq(Throwable throwable) {
      super(throwable);
      this.spr_u201D_ = null;
   }

   public sprseq(String s, Throwable throwable, int i, Map<String, List<String>> map) {
      this(s, throwable, i, map, null);
   }

   public sprseq(String s) {
      super(s);
      this.spr_u201D_ = null;
   }

   public sprseq(String s, int i, Map<String, List<String>> map, String s1) {
      this(s, (Throwable)null, i, map, s1);
   }

   public sprseq(int i, Map<String, List<String>> map, String s) {
      this((String)null, (Throwable)null, i, map, s);
   }

   public sprseq() {
      this.spr_u201D_ = null;
   }

   public String spr_u21C6__u2530_/* $VF was: spr⇆┰ */() {
      return this.spr_u201D_;
   }

   public sprseq(int i, String s) {
      super(s);
      this.spr_u201D_ = null;
      this.spr_u203C_ = i;
   }

   public int spr_u2539__u2531_/* $VF was: spr┹┱ */() {
      return this.spr_u203C_;
   }

   public Map<String, List<String>> spr_u251B__u2534_/* $VF was: spr┛┴ */() {
      return this.spr_u2031_;
   }

   public sprseq(String s, Throwable throwable, int i, Map<String, List<String>> map, String s1) {
      super(s, throwable);
      this.spr_u201D_ = null;
      this.spr_u203C_ = i;
      this.spr_u2031_ = map;
      this.spr_u201D_ = s1;
   }
}
