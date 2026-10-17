package com.spire.presentation;

public class AudioCD {
   public int spr_u2026_;
   public int spr_u203C_;
   public int spr_u201D_;
   public int spr_u2031_;

   public int getStartTrack() {
      return this.spr_u2031_;
   }

   public void setStartTime(int i) {
      this.spr_u203C_ = i;
   }

   public void setEndTime(int i) {
      this.spr_u2026_ = i;
   }

   public void setStartTrack(int i) {
      this.spr_u2031_ = i;
   }

   public int getEndTrack() {
      return this.spr_u201D_;
   }

   public int getEndTime() {
      return this.spr_u2026_;
   }

   public void setEndTrack(int i) {
      this.spr_u201D_ = i;
   }

   public int getStartTime() {
      return this.spr_u203C_;
   }
}
