package com.spire.presentation.packages;

public enum sprszaa {
   spr_u201C_("Title", 0),
   spr_u2018_(sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("Dtbb"), 1),
   spr_u00B6_("Notes", 2),
   spr_u2022_(sprqed.spr_u2156__u201C_/* $VF was: spr⅖“ */("$@\u001ep?\\\u000fK"), 3),
   spr_u203C_(sprqed.spr_u2156__u201C_/* $VF was: spr⅖“ */("`\u001eG\u000f]"), 4),
   spr_u00AE_(sprqed.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u000fA\u001eJ\u0018p(@\u000eV"), 5),
   spr_u2026_(sprqed.spr_u2156__u201C_/* $VF was: spr⅖“ */(")J\u0004[\u000f]5{\u0003[\u0006J"), 6),
   spr_u00A9_(sprqed.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u000bC\fp(@\u000eV"), 7),
   spr_u2019_(sprqed.spr_u2156__u201C_/* $VF was: spr⅖“ */(";Z\u000b]\u001eJ\u0018p(@\u000eV"), 8);

   private String spr_u2020_;
   private int spr_u2031_;

   sprszaa(String name, int value) { this.spr_u2020_ = name; this.spr_u2031_ = value; }

   public int spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2020_;
   }

   static {
      sprszaa[] asprszaa = new sprszaa[9];
      boolean flag = true;
      asprszaa[0] = spr_u201C_;
      asprszaa[1] = spr_u2018_;
      asprszaa[2] = spr_u00B6_;
      asprszaa[3] = spr_u2022_;
      asprszaa[4] = spr_u203C_;
      asprszaa[5] = spr_u00AE_;
      asprszaa[6] = spr_u2026_;
      asprszaa[7] = spr_u00A9_;
      asprszaa[8] = spr_u2019_;
   }

   public static sprszaa spr_u00B6__u322D__u20DF_/* $VF was: spr¶㈭⃟ */(long i) {
      sprszaa[] asprszaa = values();

      int a;
      for (int k = a = 0; k < asprszaa.length; k = ++a) {
         if (i == asprszaa[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprszaa[a];
         }
      }

      throw new sprdmia(sprged.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ht&sgmc;rsoh&hriouaZjrauk~ho"));
   }
}
