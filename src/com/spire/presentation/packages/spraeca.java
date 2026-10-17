package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import java.util.Iterator;
import java.util.AbstractMap.SimpleEntry;

public final class spraeca {
   private float spr_u00AE_;
   private int spr_u00A9_;
   private sprybba spr_u2019_;
   private float spr_u00B6_;
   private boolean spr_u201C_;
   private boolean spr_u2018_;
   private spralq spr_u2020_ = new spralq();
   private sprdtz spr_u2026_;
   private ActiveSlide spr_u203C_;
   private sprmia spr_u201D_;
   private boolean spr_u2031_;

   public float spr_u2120__u2153_/* $VF was: spr℠⅓ */() {
      return this.spr_u00B6_;
   }

   public void spr_u2551__u2153_/* $VF was: spr║⅓ */(boolean i) {
      this.spr_u201C_ = (boolean)i;
   }

   public void spr_u3004__u2507_/* $VF was: spr〄┇ */(int i) {
      this.spr_u00A9_ = i;
   }

   public sprybba spr_u250C__u2153_/* $VF was: spr┌⅓ */() {
      return this.spr_u2019_;
   }

   public spruzaa spr_uFE3C__u2154_/* $VF was: spr︼⅔ */(String s) {
      return (spruzaa)this.spr_u2020_.get(s);
   }

   public sprdtz spr_u2510__u25A1_/* $VF was: spr┐□ */() {
      return this.spr_u2026_;
   }

   public int spr_u2022__u2508_/* $VF was: spr•┈ */() {
      return this.spr_u00A9_;
   }

   public ActiveSlide spr_u3004__u2153_/* $VF was: spr〄⅓ */() {
      return this.spr_u203C_;
   }

   public void spr_u215D__u2153_/* $VF was: spr⅝⅓ */(sprybba sprybba) {
      this.spr_u2019_ = sprybba;
   }

   public sprmia spr_u2519__u25A1_/* $VF was: spr┙□ */() {
      return this.spr_u201D_;
   }

   public void spr_u253B__u2153_/* $VF was: spr┻⅓ */(float f) {
      this.spr_u00B6_ = f;
   }

   public String spr_u222F__u2154_/* $VF was: spr∯⅔ */(sprgmja sprgmja) {
      Iterator iterator = this.spr_u2020_.entrySet().iterator();

      while (iterator.hasNext()) {
         SimpleEntry a;
         if (((spruzaa)(a = (SimpleEntry)iterator.next()).getValue()).spr_u2121__u322E__u20DE_/* $VF was: spr℡㈮⃞ */() == sprgmja) {
            return (String)a.getKey();
         }
      }

      return null;
   }

   public spraeca(ActiveSlide activeslide, spralq spralq, sprjhca sprjhca, sprdtz sprdtz) {
      this.spr_u201C_ = false;
      this.spr_u00AE_ = Float.POSITIVE_INFINITY;
      this.spr_u00A9_ = 85;
      this.spr_u00B6_ = Float.POSITIVE_INFINITY;
      this.spr_u203C_ = activeslide;
      this.spr_u2020_ = spralq;
      this.spr_u201C_ = sprjhca.spr_u2018_;
      this.spr_u201D_ = sprjhca.spr_u2026_;
      this.spr_u00AE_ = sprjhca.spr_u2020_;
      this.spr_u2031_ = sprjhca.spr_u201C_;
      this.spr_u00A9_ = sprjhca.spr_u00B6_;
      this.spr_u00B6_ = sprjhca.spr_u203C_;
      this.spr_u2026_ = sprdtz;
      this.spr_u2018_ = sprjhca.spr_u201D_;
   }

   public void spr_u3020__u2153_/* $VF was: spr〠⅓ */(String s, spruzaa spruzaa) {
      this.spr_u2020_.put(s, spruzaa);
   }

   public boolean spr_u215A__u2153_/* $VF was: spr⅚⅓ */() {
      return this.spr_u201C_;
   }

   public spraeca(ActiveSlide activeslide, spralq spralq, sprjhca sprjhca) {
      this.spr_u201C_ = false;
      this.spr_u00AE_ = Float.POSITIVE_INFINITY;
      this.spr_u00A9_ = 85;
      this.spr_u00B6_ = Float.POSITIVE_INFINITY;
      this.spr_u203C_ = activeslide;
      this.spr_u2020_ = spralq;
      this.spr_u201C_ = sprjhca.spr_u2018_;
      this.spr_u201D_ = sprjhca.spr_u2026_;
      this.spr_u00AE_ = sprjhca.spr_u2020_;
      this.spr_u2031_ = sprjhca.spr_u201C_;
      this.spr_u00A9_ = sprjhca.spr_u00B6_ & 255;
      this.spr_u00B6_ = sprjhca.spr_u203C_;
      this.spr_u2018_ = sprjhca.spr_u201D_;
   }

   public boolean spr_u322C__u20DD__u2153_/* $VF was: spr㈬⃝⅓ */() {
      return this.spr_u2018_;
   }

   public float spr_u2529__u2153_/* $VF was: spr┩⅓ */() {
      return this.spr_u00AE_;
   }

   public boolean spr_u222D__u2154_/* $VF was: spr∭⅔ */() {
      return this.spr_u2031_;
   }
}
