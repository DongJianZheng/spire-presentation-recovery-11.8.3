package com.spire.presentation.packages;

public class sprnuf {
   private final byte[] spr_u2020_;
   private final sprgf spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private final byte[] spr_u2031_;

   public byte[] spr_u251D__u224B_/* $VF was: spr┝≋ */(byte[] abyte, int i) {
      if (abyte.length - i < this.spr_u2026_.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()) {
         throw new IllegalArgumentException(
            sprttc.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\t8\u000f/\u001cj\u0004/\u0006-\u001c\"H#\u001bj\u0004/\u001b9H>\u0000+\u0006j\f#\u000f/\u001b>H9\u00010\rd")
         );
      }

      this.spr_u2026_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2031_, 0, this.spr_u2031_.length);
      this.spr_u2026_.spr_u244A_/* $VF was: spr⑊ */((byte)(this.spr_u201D_ >>> 24));
      this.spr_u2026_.spr_u244A_/* $VF was: spr⑊ */((byte)(this.spr_u201D_ >>> 16));
      this.spr_u2026_.spr_u244A_/* $VF was: spr⑊ */((byte)(this.spr_u201D_ >>> 8));
      this.spr_u2026_.spr_u244A_/* $VF was: spr⑊ */((byte)this.spr_u201D_);
      this.spr_u2026_.spr_u244A_/* $VF was: spr⑊ */((byte)(this.spr_u203C_ >>> 8));
      this.spr_u2026_.spr_u244A_/* $VF was: spr⑊ */((byte)this.spr_u203C_);
      this.spr_u2026_.spr_u244A_/* $VF was: spr⑊ */((byte)-1);
      this.spr_u2026_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2020_, 0, this.spr_u2020_.length);
      this.spr_u2026_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
      return abyte;
   }

   public sprnuf(byte[] abyte, byte[] abyte1, sprgf sprgf) {
      this.spr_u2031_ = abyte;
      this.spr_u2020_ = abyte1;
      this.spr_u2026_ = sprgf;
   }

   public void spr_u2539__u224B_/* $VF was: spr┹≋ */(byte[] abyte, boolean i) {
      this.spr_u2156__u2243_/* $VF was: spr⅖≃ */(abyte, (boolean)i, 0);
   }

   public byte[] spr_u2120__u2243_/* $VF was: spr℠≃ */() {
      return this.spr_u2031_;
   }

   public void spr_u2582__u224B_/* $VF was: spr▂≋ */(int i) {
      this.spr_u203C_ = i;
   }

   public int spr_u215B__uFE3B_/* $VF was: spr⅛︻ */() {
      return this.spr_u203C_;
   }

   public byte[] spr_u2590__u224B_/* $VF was: spr▐≋ */() {
      return this.spr_u2020_;
   }

   public void spr_u2156__u2243_/* $VF was: spr⅖≃ */(byte[] abyte, boolean i, int j) {
      this.spr_u251D__u224B_/* $VF was: spr┝≋ */(abyte, j);
      if (i) {
         this.spr_u203C_++;
      }
   }

   public int spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u201D_;
   }

   public void spr_u2247__u224B_/* $VF was: spr≇≋ */(int i) {
      this.spr_u201D_ = i;
   }
}
