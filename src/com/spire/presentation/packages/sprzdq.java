package com.spire.presentation.packages;

import java.util.Map;

public class sprzdq {
   @sprdla(spr_u2522__u00AE_ = "response")
   private Map<String, Object> spr_u203C_;
   @sprdla(spr_u2522__u00AE_ = "Prompts")
   private Map<String, String> spr_u201D_;
   @sprdla(spr_u2522__u00AE_ = "options")
   private Map<String, String> spr_u2031_;

   public void spr_u322E__u20DE__u2533_/* $VF was: spr㈮⃞┳ */(Map<String, String> map) {
      this.spr_u2031_ = map;
   }

   public sprzdq() {
   }

   public boolean spr_u2586__u2532_/* $VF was: spr▆┲ */() {
      String s;
      return this.spr_u203C_ != null && this.spr_u203C_.containsKey("error") ? (s = this.spr_u203C_.get("error").toString()) == null || s.isEmpty() : true;
   }

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, sprlcd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001\u0019 \f<\u0012 \u0019\u0017\u001d'\u001d(\f!\u0013>\f'\u000fn"))
         .append(this.spr_u201D_)
         .append(sprimz.spr_u2156__u201C_/* $VF was: spr⅖“ */("*:ijrsitu'"))
         .append(this.spr_u2031_)
         .append(sprlcd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\\!\u0019 \f<\u0012 \u0019n"))
         .append(this.spr_u203C_)
         .append('}')
         .toString();
   }

   public Map<String, String> spr_u253E__u2508_/* $VF was: spr┾┈ */() {
      return this.spr_u2031_;
   }

   public boolean spr_u2587__u2532_/* $VF was: spr▇┲ */(sprzdq sprzdq) {
      return sprzdq == null
         ? false
         : super.equals(sprzdq)
            && (
               this.spr_u257A__u2532_/* $VF was: spr╺┲ */() == sprzdq.spr_u257A__u2532_/* $VF was: spr╺┲ */()
                  || this.spr_u257A__u2532_/* $VF was: spr╺┲ */() != null && this.spr_u257A__u2532_/* $VF was: spr╺┲ */().equals(sprzdq.spr_u257A__u2532_/* $VF was: spr╺┲ */())
            )
            && super.equals(sprzdq)
            && (
               this.spr_u253E__u2508_/* $VF was: spr┾┈ */() == sprzdq.spr_u253E__u2508_/* $VF was: spr┾┈ */()
                  || this.spr_u253E__u2508_/* $VF was: spr┾┈ */() != null && this.spr_u253E__u2508_/* $VF was: spr┾┈ */().equals(sprzdq.spr_u253E__u2508_/* $VF was: spr┾┈ */())
            )
            && super.equals(sprzdq)
            && (
               this.spr_u2502__uFE34_/* $VF was: spr│︴ */() == sprzdq.spr_u2502__uFE34_/* $VF was: spr│︴ */()
                  || this.spr_u2502__uFE34_/* $VF was: spr│︴ */() != null && this.spr_u2502__uFE34_/* $VF was: spr│︴ */().equals(sprzdq.spr_u2502__uFE34_/* $VF was: spr│︴ */())
            );
   }

   public String spr_u2525__u2021_/* $VF was: spr┥‡ */() {
      String s;
      return this.spr_u203C_ != null && this.spr_u203C_.containsKey("error") && (s = this.spr_u203C_.get("error").toString()) != null && !s.isEmpty() ? s : "";
   }

   @Override
   public boolean equals(Object object) {
      return this.spr_u2587__u2532_/* $VF was: spr▇┲ */((sprzdq)object);
   }

   public void spr_u258C__u2532_/* $VF was: spr▌┲ */(Map<String, String> map) {
      this.spr_u201D_ = map;
   }

   public Map<String, Object> spr_u2502__uFE34_/* $VF was: spr│︴ */() {
      return this.spr_u203C_;
   }

   public String spr_u224C__u222B_/* $VF was: spr≌∫ */() {
      String s;
      return this.spr_u203C_ != null
            && this.spr_u203C_.containsKey(sprimz.spr_u2156__u201C_/* $VF was: spr⅖“ */("eub\u007f"))
            && (s = this.spr_u203C_.get(sprlcd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f<\u00186")).toString()) != null
            && !s.isEmpty()
         ? s
         : "";
   }

   public String spr_u215C__u2532_/* $VF was: spr⅜┲ */() {
      return new sprrzp().spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(this);
   }

   public sprzdq(Map<String, String> map, Map<String, String> map1, Map<String, Object> map2) {
      this.spr_u201D_ = map;
      this.spr_u2031_ = map1;
      this.spr_u203C_ = map2;
   }

   public void spr_u21AE__u2531_/* $VF was: spr↮┱ */(Map<String, Object> map) {
      this.spr_u203C_ = map;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3 ^ 2;
      int k1 = 3 << 3 ^ 3;
      int l1 = 4 << 3 ^ 2;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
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

      if (this.spr_u2502__uFE34_/* $VF was: spr│︴ */() != null) {
         i = i * 59 + this.spr_u2502__uFE34_/* $VF was: spr│︴ */().hashCode();
      }

      return i;
   }

   public Map<String, String> spr_u257A__u2532_/* $VF was: spr╺┲ */() {
      return this.spr_u201D_;
   }

   public String spr_u2339__u2532_/* $VF was: spr⌹┲ */() {
      String s;
      return this.spr_u203C_ != null
            && this.spr_u203C_.containsKey(sprimz.spr_u2156__u201C_/* $VF was: spr⅖“ */("gtumch"))
            && (s = this.spr_u203C_.get(sprlcd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d=\u000f$\u0019!")).toString()) != null
            && !s.isEmpty()
         ? s
         : "";
   }
}
