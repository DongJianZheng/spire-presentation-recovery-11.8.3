package com.spire.presentation.packages;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class sprlpf {
   private final int spr_u2019_;
   private final int spr_u00B6_;
   private final sprlem spr_u201C_;
   private static final Map<Integer, sprlpf> spr_u2018_;
   private final String spr_u2020_;
   private final sprirf spr_u2026_;
   private final int spr_u203C_;
   private final sprxl spr_u201D_;
   private final int spr_u2031_;

   static {
      HashMap hashmap;
      (hashmap = new HashMap()).put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(1), new sprlpf(10, sprwr.spr_u233B_));
      hashmap.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(2), new sprlpf(16, sprwr.spr_u233B_));
      hashmap.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(3), new sprlpf(20, sprwr.spr_u233B_));
      hashmap.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(4), new sprlpf(10, sprwr.spr_u2013_));
      hashmap.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(5), new sprlpf(16, sprwr.spr_u2013_));
      hashmap.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(6), new sprlpf(20, sprwr.spr_u2013_));
      hashmap.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(7), new sprlpf(10, sprwr.spr_u2026_));
      hashmap.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(8), new sprlpf(16, sprwr.spr_u2026_));
      hashmap.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(9), new sprlpf(20, sprwr.spr_u2026_));
      hashmap.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(10), new sprlpf(10, sprwr.spr_uFE34_));
      hashmap.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(11), new sprlpf(16, sprwr.spr_uFE34_));
      hashmap.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(12), new sprlpf(20, sprwr.spr_uFE34_));
      spr_u2018_ = Collections.unmodifiableMap(hashmap);
   }

   public sprlpf(int i, sprgf sprgf) {
      this(i, sprljf.spr_u00A9__u2242_/* $VF was: spr©≂ */(sprgf.spr_u2589_/* $VF was: spr▉ */()));
   }

   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2019_;
   }

   public int spr_u2522__u2046_/* $VF was: spr┢⁆ */() {
      return this.spr_u00B6_;
   }

   public String spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */() {
      return this.spr_u2020_;
   }

   public spraof spr_u21AE__u2242_/* $VF was: spr↮≂ */() {
      return new spraof(this.spr_u2026_);
   }

   public int spr_u251A__u222F_/* $VF was: spr┚∯ */() {
      return this.spr_u2026_.spr_u251A__u222F_/* $VF was: spr┚∯ */();
   }

   public sprxl spr_u232B__u2013_/* $VF was: spr⌫– */() {
      return this.spr_u201D_;
   }

   public sprlpf(int i, sprlem sprlem) {
      if (i < 2) {
         throw new IllegalArgumentException(sprvub.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u000e8\f9\u001fq\u0006$\u0018%K3\u000eqUlKc"));
      }

      if (sprlem == null) {
         throw new NullPointerException(sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(");*7>&mopr#'!>"));
      }

      this.spr_u2019_ = i;
      this.spr_u00B6_ = this.spr_u253F__u222F_/* $VF was: spr┿∯ */();
      this.spr_u2020_ = sprljf.spr_u2524__u222F_/* $VF was: spr┤∯ */(sprlem);
      this.spr_u201C_ = sprlem;
      this.spr_u2026_ = new sprirf(sprlem);
      this.spr_u2031_ = this.spr_u2026_.spr_u3027__u222E_/* $VF was: spr〧∮ */();
      this.spr_u203C_ = this.spr_u2026_.spr_u3027__u2042_/* $VF was: spr〧⁂ */();
      this.spr_u201D_ = sprmqf.spr_u2542__u222F_/* $VF was: spr╂∯ */(this.spr_u2020_, this.spr_u2031_, this.spr_u203C_, this.spr_u2026_.spr_u251A__u222F_/* $VF was: spr┚∯ */(), i);
   }

   public sprlem spr_u00A7__u222F_/* $VF was: spr§∯ */() {
      return this.spr_u201C_;
   }

   public int spr_u3027__u2042_/* $VF was: spr〧⁂ */() {
      return this.spr_u203C_;
   }

   public int spr_u3027__u222E_/* $VF was: spr〧∮ */() {
      return this.spr_u2031_;
   }

   public static sprlpf spr_u215F__u222E_/* $VF was: spr⅟∮ */(int i) {
      return spr_u2018_.get(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(i));
   }

   private int spr_u253F__u222F_() {
      int recoveredValue0 = 2;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(2);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprlpf)(this)).spr_u2019_;
         if (recoveredValue2 > recoveredValue4) {
            java.lang.IllegalStateException recoveredValue8 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprvub.spr_u2156__u201C_((java.lang.String)(("\u00189\u0004$\u00075K?\u000e'\u000e#K9\n!\u001b4\u0005\u007fE\u007f"))))));
            throw recoveredValue8;
         } else {
            int recoveredValue9 = ((com.spire.presentation.packages.sprlpf)(this)).spr_u2019_;
            int recoveredValue10 = (recoveredValue9 - recoveredValue1);
            int recoveredValue11 = (recoveredValue10 % 2);
            if (!(recoveredValue11 != 0)) {
               return (int)(recoveredValue1);
            }
            int recoveredValue12 = recoveredValue1 + (1);
            int recoveredValue13 = (int)(recoveredValue12);
            int recoveredValue14 = (int)(recoveredValue12);
            recoveredValue1 = recoveredValue13;
            recoveredValue2 = recoveredValue14;
            continue looprecoveredValue3;
         }
      }
   }
}
