package com.spire.presentation.packages;

public class sprnpy extends sprxpy {
   public void spr_u258F__u258A_/* $VF was: spr▏▊ */(boolean i) {
      this.spr_u215E__u258A_/* $VF was: spr⅞▊ */(1048576, (boolean)i);
   }

   public sprnpy(long i) {
      super(191, i);
   }

   public boolean spr_u251B__u258A_/* $VF was: spr┛▊ */() {
      return this.spr_u2046__u2046_/* $VF was: spr⁆⁆ */(16);
   }

   public void spr_u253B__u258A_/* $VF was: spr┻▊ */(boolean i) {
      this.spr_u215E__u258A_/* $VF was: spr⅞▊ */(8, (boolean)i);
   }

   public void spr_u2517__u258A_/* $VF was: spr┗▊ */(boolean i) {
      this.spr_u258F__u258A_/* $VF was: spr▏▊ */(true);
      this.spr_u2508__u258A_/* $VF was: spr┈▊ */((boolean)i);
   }

   @Override
   public boolean spr_u257B__u258A_/* $VF was: spr╻▊ */(sprxpy sprxpy) {
      if (this.getClass() != sprxpy.getClass()) {
         return false;
      }

      sprnpy sprnpy = (sprnpy)sprxpy;
      return this.spr_u2583__u258A_/* $VF was: spr▃▊ */() == sprnpy.spr_u2583__u258A_/* $VF was: spr▃▊ */()
         && this.spr_u252B__u258A_/* $VF was: spr┫▊ */() == sprnpy.spr_u252B__u258A_/* $VF was: spr┫▊ */()
         && this.spr_u2153__u2589_/* $VF was: spr⅓▉ */() == sprnpy.spr_u2153__u2589_/* $VF was: spr⅓▉ */();
   }

   public boolean spr_u21C7__u258A_/* $VF was: spr⇇▊ */() {
      return this.spr_u2046__u2046_/* $VF was: spr⁆⁆ */(131072);
   }

   public sprnpy() {
      super(191, 0L);
   }

   public void spr_u2593__u2589_/* $VF was: spr▓▉ */(boolean i) {
      this.spr_u215E__u258A_/* $VF was: spr⅞▊ */(131072, (boolean)i);
   }

   public boolean spr_u252B__u258A_/* $VF was: spr┫▊ */() {
      return this.spr_u2243__u258A_/* $VF was: spr≃▊ */() && this.spr_u2518__u258A_/* $VF was: spr┘▊ */();
   }

   public void spr_u2030__u258B_/* $VF was: spr‰▋ */(boolean i) {
      this.spr_u215E__u258A_/* $VF was: spr⅞▊ */(524288, (boolean)i);
   }

   public boolean spr_u2518__u258A_/* $VF was: spr┘▊ */() {
      return this.spr_u2046__u2046_/* $VF was: spr⁆⁆ */(8);
   }

   public boolean spr_u2583__u258A_/* $VF was: spr▃▊ */() {
      return !this.spr_u215A__u258A_/* $VF was: spr⅚▊ */() || this.spr_u251B__u258A_/* $VF was: spr┛▊ */();
   }

   public void spr_u254B__u258A_/* $VF was: spr╋▊ */(boolean i) {
      this.spr_u215E__u258A_/* $VF was: spr⅞▊ */(2, (boolean)i);
   }

   public void spr_uFEFF__u2014__u258B_/* $VF was: spr﻿—▋ */(boolean i) {
      this.spr_u2593__u2589_/* $VF was: spr▓▉ */(true);
      this.spr_u254B__u258A_/* $VF was: spr╋▊ */((boolean)i);
   }

   public void spr_u2508__u258A_/* $VF was: spr┈▊ */(boolean i) {
      this.spr_u215E__u258A_/* $VF was: spr⅞▊ */(16, (boolean)i);
   }

   public boolean spr_u2243__u258A_/* $VF was: spr≃▊ */() {
      return this.spr_u2046__u2046_/* $VF was: spr⁆⁆ */(524288);
   }

   public void spr_u258C__u258A_/* $VF was: spr▌▊ */(boolean i) {
      this.spr_u2030__u258B_/* $VF was: spr‰▋ */(true);
      this.spr_u253B__u258A_/* $VF was: spr┻▊ */((boolean)i);
   }

   public boolean spr_u322E__u20DE__u2589_/* $VF was: spr㈮⃞▉ */() {
      return this.spr_u2046__u2046_/* $VF was: spr⁆⁆ */(2);
   }

   public boolean spr_u2153__u2589_/* $VF was: spr⅓▉ */() {
      return this.spr_u21C7__u258A_/* $VF was: spr⇇▊ */() && this.spr_u322E__u20DE__u2589_/* $VF was: spr㈮⃞▉ */();
   }

   public boolean spr_u215A__u258A_/* $VF was: spr⅚▊ */() {
      return this.spr_u2046__u2046_/* $VF was: spr⁆⁆ */(1048576);
   }

   private boolean spr_u2046__u2046_(int bit) {
      return (this.spr_u2540_() & 4294967295L & (long)bit & 4294967295L) != 0L;
   }

   private void spr_u215E__u258A_(int bit, boolean value) {
      this.spr_u215F__u2557_(value ? this.spr_u2540_() & 4294967295L | (long)bit & 4294967295L : this.spr_u2540_() & 4294967295L & ~((long)bit & 4294967295L));
   }
}
