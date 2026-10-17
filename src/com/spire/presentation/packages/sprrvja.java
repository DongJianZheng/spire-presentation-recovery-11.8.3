package com.spire.presentation.packages;

@sprrsa
public class sprrvja<TKey, TValue> extends spryhea implements sprmba<TKey> {
   public static final boolean spr_u201D_ = !sprtyo.class.desiredAssertionStatus();

   private sprwyja<TKey, TValue> spr_u203C_ = new sprwyja<>();
   private static final sprusca spr_u2031_;

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "Version";
      astring[1] = sprdjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eC0\\<^8^");
      astring[2] = sprnraa.spr_u2156__u201C_/* $VF was: spr⅖“ */("v?M6m7D;");
      astring[3] = sprdjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("g8U\u000bM1Y8|<E/_");
      spr_u2031_ = new sprusca(astring);
   }

      public static boolean spr_u2541__u2447__uFEFF__u2014_(com.spire.presentation.packages.sprrvja arg0, com.spire.presentation.packages.sprrvja arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprrvja)(arg0)).equals((java.lang.Object)(arg1));
      return recoveredValue0;
   }


   public sprrvja(sprtyo<TKey, TValue> sprtyo) {
      sprtyo.spr_u222B__u2525_/* $VF was: spr∫┥ */().spr_u2582__u2446__uFEFF__u2014_/* $VF was: spr▂⑆﻿— */(this.spr_u203C_);
   }

   public sprrvja spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sprrvja sprrvja = new sprrvja();
      this.spr_u25A4__u2446__uFEFF__u2014_/* $VF was: spr▤⑆﻿— */(sprrvja);
      return sprrvja;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void remove() {
      throw new sprmmia();
   }

   @Override
   public TKey next() {
      return this.spr_u203C_.spr_u2026_.spr_u2447_/* $VF was: spr⑇ */();
   }

   @Override
   public boolean equals(Object object) {
      if (!spr_u201D_ && object == null) {
         throw new AssertionError();
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(null, object)) {
         return false;
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this, object)) {
         return true;
      } else {
         return !(object instanceof sprrvja) ? false : this.spr_u2517__u2447__uFEFF__u2014_/* $VF was: spr┗⑇﻿— */((sprrvja)object);
      }
   }

   @Override
   public int hashCode() {
      return this.spr_u203C_ != null ? this.spr_u203C_.hashCode() : 0;
   }

   public sprrvja() {
   }

   @Override
   public void dispose() {
      this.spr_u203C_.dispose();
   }

   public void spr_u25A4__u2446__uFEFF__u2014_/* $VF was: spr▤⑆﻿— */(sprrvja sprrvja) {
      this.spr_u203C_.spr_u2582__u2446__uFEFF__u2014_/* $VF was: spr▂⑆﻿— */(sprrvja.spr_u203C_);
   }

   @Override
   public boolean hasNext() {
      return this.spr_u203C_.hasNext();
   }

   @Override
   public Object clone() {
      return this.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   private boolean spr_u2517__u2447__uFEFF__u2014_(com.spire.presentation.packages.sprrvja arg0) {
      com.spire.presentation.packages.sprwyja recoveredValue0 = arg0.spr_u203C_;
      com.spire.presentation.packages.sprwyja recoveredValue1 = this.spr_u203C_;
      boolean recoveredValue2 = com.spire.presentation.packages.sprriia.spr_u2533__u2019_((java.lang.Object)(recoveredValue0), (java.lang.Object)(recoveredValue1));
      return recoveredValue2;
   }

   public void spr_uFEFF__u2014__u252F_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprrvja recoveredValue0 = (com.spire.presentation.packages.sprrvja)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprrvja)(this)).spr_u25A4__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprrvja)(recoveredValue0));
      return;
   }

}
