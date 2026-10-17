package com.spire.presentation.packages;

import java.io.IOException;

public class sprlwe extends sprvva implements sprx {
   private byte[] spr_u2031_;

   public sprlwe(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   @Override
   public String spr_u2327_/* $VF was: spr⌧ */() {
      return sprywa.spr_u25D1__u2019_/* $VF was: spr◑’ */(this.spr_u2031_);
   }

   public static boolean spr_u322B__u20E1__u21C6_/* $VF was: spr㈫⃡⇆ */(String s) {
      int i;
      for (int j = i = s.length() - 1; j >= 0; j = --i) {
         char c0;
         if ((c0 = s.charAt(i)) > 127) {
            return false;
         }

         if (('0' > c0 || c0 > '9') && c0 != ' ') {
            return false;
         }
      }

      return true;
   }

   public sprlwe(String s, boolean i) {
      if (i && !spr_u322B__u20E1__u21C6_/* $VF was: spr㈫⃡⇆ */(s)) {
         throw new IllegalArgumentException(sprcgp.spr_u2156__u201C_/* $VF was: spr⅖“ */(",?-\"1,\u007f(0%+*6%,k6'3.8*3k<#>9>(+.-8"));
      }

      this.spr_u2031_ = sprywa.spr_u215D__u201D_/* $VF was: spr⅝” */(s);
   }

   public sprlwe(String s) {
      this(s, false);
   }

   @Override
   public int spr_u201D__u2021_/* $VF was: spr”‡ */() {
      return 1 + sprcme.spr_u252C__u222B_/* $VF was: spr┬∫ */(this.spr_u2031_.length) + this.spr_u2031_.length;
   }

   public byte[] spr_u222D__u21C6_/* $VF was: spr∭⇆ */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   @Override
   public String toString() {
      return this.spr_u2327_/* $VF was: spr⌧ */();
   }

   public static sprlwe spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      sprvva sprvva = spryte.spr_u2514__u2022_/* $VF was: spr└• */();
      return !i && !(sprvva instanceof sprlwe)
         ? new sprlwe(sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva).spr_u222D__u21C6_/* $VF was: spr∭⇆ */())
         : spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva);
   }

   @Override
   public int hashCode() {
      return sprzra.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
   }

   public static sprlwe spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprlwe) {
         return (sprlwe)object;
      }

      if (object instanceof byte[]) {
         try {
            return (sprlwe)spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
         } catch (Exception exception) {
            throw new IllegalArgumentException(
               new StringBuilder().insert(0, sprzna.spr_u2156__u201C_/* $VF was: spr⅖“ */("lejdmbgl)n{yfy)bg+nn}Bgx}jghl1)")).append(exception.toString()).toString()
            );
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprcgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"3':,>'\u007f$=!:(+k6%\u007f,:?\u0016%,?>%<.ek"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public boolean spr_u2502__u2021_/* $VF was: spr│‡ */(sprvva sprvva) {
      if (!(sprvva instanceof sprlwe)) {
         return false;
      }

      sprlwe sprlwe = (sprlwe)sprvva;
      return sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, sprlwe.spr_u2031_);
   }

   @Override
   public boolean spr_u252F__u201D_/* $VF was: spr┯” */() {
      return false;
   }

   @Override
   public void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException {
      sprope.spr_u2506__u222B_/* $VF was: spr┆∫ */(18, this.spr_u2031_);
   }
}
