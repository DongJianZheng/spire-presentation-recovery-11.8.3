package com.spire.presentation.packages;

public class spritba {
   private String spr_u00AE_;
   public boolean spr_u00A9_ = false;
   public boolean spr_u2019_;
   private String spr_u00B6_;
   public boolean spr_u201C_;
   private sprvrx spr_u2018_;
   public int spr_u2020_;
   public boolean spr_u2026_ = false;
   private int spr_u203C_;
   public boolean spr_u201D_;
   private sprpeja spr_u2031_;

   public void spr_u25D0__u3004_/* $VF was: spr◐〄 */(sprpeja sprpeja) {
      this.spr_u2031_ = sprpeja;
   }

   public int spr_u2544__u00B6_/* $VF was: spr╄¶ */() {
      return this.spr_u203C_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u00B6_;
   }

   public String spr_u2022__u2506_/* $VF was: spr•┆ */() {
      return this.spr_u00AE_;
   }

   public spritba(int i, String s, sprpeja sprpeja) {
      this.spr_u201C_ = true;
      this.spr_u201D_ = false;
      this.spr_u203C_ = i;
      this.spr_u00B6_ = this.spr_u00AE_ = s;
      this.spr_u2031_ = sprpeja;
      this.spr_u250A__u3004_/* $VF was: spr┊〄 */();
   }

   public sprvrx spr_u3027__u2243_/* $VF was: spr〧≃ */() {
      if (this.spr_u2018_ == null) {
         this.spr_u2018_ = new sprvrx();
      }

      return this.spr_u2018_;
   }

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u00B6_ = s;
   }

   public void spr_u203B__u00B6_/* $VF was: spr※¶ */(int i) {
      this.spr_u203C_ = i;
   }

   public void spr_u2544__u2592_/* $VF was: spr╄▒ */(String s) {
      this.spr_u00AE_ = s;
   }

   public sprpeja spr_u233B__u3004_/* $VF was: spr⌻〄 */() {
      return this.spr_u2031_;
   }

   public void spr_u250A__u3004_/* $VF was: spr┊〄 */() {
      if (this.spr_u2018_ == null) {
         this.spr_u2018_ = new sprvrx();
      }

      int a;
      for (int j = a = 0; j <= this.spr_u2031_.spr_u2518__u250A_/* $VF was: spr┘┊ */(); j = a) {
         sprppba sprppba = new sprppba(a + 1, new StringBuilder().insert(0, "ser").append(Integer.toString(a)).toString());
         a++;
         this.spr_u2018_.add(sprppba);
      }
   }
}
