package com.spire.presentation.packages;

public class spretia {
   private byte[] spr_u2031_;

   public int spr_u2515__u2519_/* $VF was: spr┕┙ */() {
      return spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2031_[0], 6) + (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2031_[1], 6) << 8);
   }

   @Override
   public int hashCode() {
      int i = 0;

      int j;
      for (int k = j = 0; k < sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_).spr_u2031__u2013_/* $VF was: spr‱– */(); k = j) {
         i += spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2031_[j], 6) + j++;
      }

      return i;
   }

   public byte spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return this.spr_u2031_[i];
   }

   public spretia(int i) {
      this(i, 32);
   }

   public void spr_u2527__u224C__uFEFF__u2014_/* $VF was: spr┧≌﻿— */(int i, byte j) {
      this.spr_u2031_[i] = (byte)j;
   }

   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_).spr_u2031__u2013_/* $VF was: spr‱– */();
   }

   @Override
   public boolean equals(Object object) {
      spretia spretia;
      if ((spretia = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, spretia.class)) != null
         && sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(spretia.spr_u2031_).spr_u2031__u2013_/* $VF was: spr‱– */()
            == sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_).spr_u2031__u2013_/* $VF was: spr‱– */()) {
         byte[] abyte = spretia.spr_u2031_;

         int i;
         for (int j = i = 0; j < sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_).spr_u2031__u2013_/* $VF was: spr‱– */(); j = ++i) {
            if (spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[i], 6) != spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2031_[i], 6)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public String toString() {
      String s = sprleja.spr_u322F__u20E0__u232D__uFEFF__u2014_/* $VF was: spr㈯⃠⌭﻿— */(sprgria.class, spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2031_[0], 6));
      int i = sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_).spr_u2031__u2013_/* $VF was: spr‱– */();
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = s;
      astring[1] = ":";
      astring[2] = sprmija.spr_u2243_/* $VF was: spr≃ */(i);
      astring[3] = sprfica.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\b");
      String s1 = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);

      int j;
      for (int l = j = 2; l < i; l = ++j) {
         int k = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2031_[j], 6);
         astring = new String[2];
         flag = true;
         astring[0] = s1;
         astring[1] = sprmija.spr_u2243_/* $VF was: spr≃ */(k);
         s1 = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
         if (j < i - 1) {
            astring = new String[2];
            flag = true;
            astring[0] = s1;
            astring[1] = ",";
            s1 = sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
         }
      }

      astring = new String[2];
      flag = true;
      astring[0] = s1;
      astring[1] = "}";
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   public spretia(int i, int j) {
      if (j < 2) {
         throw new sprawja(spruqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002c\u000boQc\u0002*\u0005e\u001e*\u0002g\u0010f\u001d"));
      }

      byte[] abyte = new byte[j];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u2031_[0] = (byte)i;
      this.spr_u2031_[1] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(i >> 8, 9);
   }
}
