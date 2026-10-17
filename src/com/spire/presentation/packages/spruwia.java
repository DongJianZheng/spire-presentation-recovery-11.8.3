package com.spire.presentation.packages;

public class spruwia {
   private int spr_u2020_;
   private boolean spr_u2026_;
   private int spr_u203C_;
   private String spr_u201D_;
   private byte[] spr_u2031_;

   public byte[] spr_u2157__uFE3B_/* $VF was: spr⅗︻ */() {
      return this.spr_u2031_;
   }

   public String spr_u322E__u20DE__u251F_/* $VF was: spr㈮⃞┟ */() {
      return this.spr_u201D_;
   }

   public int spr_u257B__u00A7_/* $VF was: spr╻§ */() {
      return this.spr_u2020_;
   }

   public spruwia(String s, int i, int j, boolean k) {
      if (s == null) {
         throw new sprkyja(sprjbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("L0F<Z8^1"));
      }

      this.spr_u3004__u2243__uFEFF__u2014_/* $VF was: spr〄≃﻿— */(null);
      this.spr_u2153__u00A7_/* $VF was: spr⅓§ */(i);
      this.spr_u2510__u2512_/* $VF was: spr┐┒ */(j);
      this.spr_u2541__u224C__uFEFF__u2014_/* $VF was: spr╁≌﻿— */((boolean)k);
      this.spr_u2547__u201D__uFEFF__u2014_/* $VF was: spr╇”﻿— */(s);
   }

   public spruwia(byte[] abyte) {
      this(abyte, 0, abyte != null ? sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte).spr_u2031__u2013_/* $VF was: spr‱– */() : 0);
   }

   public boolean spr_u222B__u224C__uFEFF__u2014_/* $VF was: spr∫≌﻿— */() {
      return this.spr_u2026_;
   }

   public spruwia(String s) {
      this(s, 0, 0, false);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u203C_;
   }

   public spruwia(byte[] abyte, int i, int j) {
      this(abyte, i, j, false);
   }

   public spruwia(String s, int i, int j) {
      this(s, i, j, false);
   }

   public spruwia(byte[] abyte, int i, int j, boolean k) {
      if (abyte == null) {
         throw new sprkyja(sprsno.spr_u2156__u201C_/* $VF was: spr⅖“ */("HGLTO@"));
      }

      int l = sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte).spr_u2031__u2013_/* $VF was: spr‱– */();
      if (i >= 0 && i < l) {
         if (j >= 0 && i + j < l) {
            this.spr_u3004__u2243__uFEFF__u2014_/* $VF was: spr〄≃﻿— */(abyte);
            this.spr_u2153__u00A7_/* $VF was: spr⅓§ */(i);
            this.spr_u2510__u2512_/* $VF was: spr┐┒ */(j);
            this.spr_u2541__u224C__uFEFF__u2014_/* $VF was: spr╁≌﻿— */((boolean)k);
            this.spr_u2547__u201D__uFEFF__u2014_/* $VF was: spr╇”﻿— */(null);
         } else {
            throw new sprawja("count");
         }
      } else {
         throw new sprawja("offset");
      }
   }

   private void spr_u3004__u2243__uFEFF__u2014_(byte[] arg0) {
      this.spr_u2031_ = arg0;
   }

   private void spr_u2153__u00A7_(int arg0) {
      this.spr_u2020_ = arg0;
   }

   private void spr_u2510__u2512_(int arg0) {
      this.spr_u203C_ = arg0;
   }

   private void spr_u2541__u224C__uFEFF__u2014_(boolean arg0) {
      this.spr_u2026_ = (boolean)arg0;
   }

   private void spr_u2547__u201D__uFEFF__u2014_(String arg0) {
      this.spr_u201D_ = arg0;
   }
}
