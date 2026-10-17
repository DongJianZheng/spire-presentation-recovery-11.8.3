package com.spire.presentation.packages;

import java.util.Map;

public class sprbhq {
   @sprdla(spr_u2522__u00AE_ = "options")
   private Map<String, String> spr_u201D_;
   @sprdla(spr_u2522__u00AE_ = "prompts")
   private Map<String, String> spr_u2031_ = null;

   public Map<String, String> spr_u253E__u2508_/* $VF was: spr┾┈ */() {
      return this.spr_u201D_;
   }

   public sprbhq(Map<String, String> map, Map<String, String> map1) {
      this.spr_u201D_ = null;
      this.spr_u2031_ = map;
      this.spr_u201D_ = map1;
   }

   public void spr_u258C__u2532_/* $VF was: spr▌┲ */(Map<String, String> map) {
      this.spr_u2031_ = map;
   }

   public boolean spr_u222D__u2532_/* $VF was: spr∭┲ */(sprbhq sprbhq) {
      return sprbhq == null
         ? false
         : super.equals(sprbhq)
            && (
               this.spr_u257A__u2532_/* $VF was: spr╺┲ */() == sprbhq.spr_u257A__u2532_/* $VF was: spr╺┲ */()
                  || this.spr_u257A__u2532_/* $VF was: spr╺┲ */() != null && this.spr_u257A__u2532_/* $VF was: spr╺┲ */().equals(sprbhq.spr_u257A__u2532_/* $VF was: spr╺┲ */())
            )
            && super.equals(sprbhq)
            && (
               this.spr_u253E__u2508_/* $VF was: spr┾┈ */() == sprbhq.spr_u253E__u2508_/* $VF was: spr┾┈ */()
                  || this.spr_u253E__u2508_/* $VF was: spr┾┈ */() != null && this.spr_u253E__u2508_/* $VF was: spr┾┈ */().equals(sprbhq.spr_u253E__u2508_/* $VF was: spr┾┈ */())
            );
   }

   public Map<String, String> spr_u257A__u2532_/* $VF was: spr╺┲ */() {
      return this.spr_u2031_;
   }

   @Override
   public int hashCode() {
      int i = super.hashCode();
      if (this.spr_u257A__u2532_/* $VF was: spr╺┲ */() != null) {
         i = i * 59 + this.spr_u257A__u2532_/* $VF was: spr╺┲ */().hashCode();
      }

      if (this.spr_u253E__u2508_/* $VF was: spr┾┈ */() != null) {
         i = i * 59 + this.spr_u253E__u2508_/* $VF was: spr┾┈ */().hashCode();
      }

      return i;
   }

   public String spr_u215C__u2532_/* $VF was: spr⅜┲ */() {
      return new sprrzp().spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(this);
   }

   public sprbhq spr_u257D__u2532_/* $VF was: spr╽┲ */(Map<String, String> map) {
      this.spr_u2031_ = map;
      return this;
   }

   public sprbhq spr_u201D__u2531_/* $VF was: spr”┱ */(Map<String, String> map) {
      this.spr_u201D_ = map;
      return this;
   }

   public void spr_u322E__u20DE__u2533_/* $VF was: spr㈮⃞┳ */(Map<String, String> map) {
      this.spr_u201D_ = map;
   }

   @Override
   public String toString() {
      StringBuilder stringbuilder;
      (stringbuilder = new StringBuilder()).append(sprkto.spr_u2156__u201C_/* $VF was: spr⅖“ */("&;$$6w\u001724\" $1\u0013$#$w>]"));
      stringbuilder.append("    ").append(this.spr_u21A1__u2531_/* $VF was: spr↡┱ */(super.toString())).append("\n");
      stringbuilder.append(sprzhn.spr_u2156__u201C_/* $VF was: spr⅖“ */("eReR5\u0000*\u001f5\u00066He")).append(this.spr_u21A1__u2531_/* $VF was: spr↡┱ */(this.spr_u2031_)).append("\n");
      stringbuilder.append(sprkto.spr_u2156__u201C_/* $VF was: spr⅖“ */("wewe85#,8+$\u007fw")).append(this.spr_u21A1__u2531_/* $VF was: spr↡┱ */(this.spr_u201D_)).append("\n");
      stringbuilder.append("}");
      return stringbuilder.toString();
   }

   @Override
   public boolean equals(Object object) {
      return this.spr_u222D__u2532_/* $VF was: spr∭┲ */((sprbhq)object);
   }

   private String spr_u21A1__u2531_(Object arg0) {
      return arg0 == null ? "null" : arg0.toString().replace("\n", sprzhn.spr_u2156__u201C_("OReRe"));
   }
}
