package com.spire.presentation.packages;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.SimpleTimeZone;

public class sprrnm {
   private byte[] spr_u2031_;

   public sprrnm(Date date, Locale locale) {
      SimpleDateFormat simpledateformat = new SimpleDateFormat(sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fB+v\u0002_AaA"), locale);
      simpledateformat.setTimeZone(new SimpleTimeZone(0, sprwlo.spr_u2156__u201C_/* $VF was: spr⅖“ */("<")));
      this.spr_u2031_ = this.spr_u2521__u21C6_/* $VF was: spr┡⇆ */(simpledateformat.format(date));
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprrnm)) {
         return false;
      }

      sprrnm sprrnm = (sprrnm)object;
      return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, sprrnm.spr_u2031_);
   }

   @Override
   public String toString() {
      char[] achar1 = new char[this.spr_u2031_.length];
      char c0 = '\u0001';
      char[] achar = achar1;

      int i;
      for (int j = i = 0; j != achar.length; j = i) {
         int k = i;
         c0 = (char)((this.spr_u2031_[i] & 255) + 48);
         i++;
         achar[k] = c0;
      }

      return new String(achar);
   }

   public sprrnm(Date date) {
      SimpleDateFormat simpledateformat = new SimpleDateFormat(sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fB+v\u0002_AaA"));
      simpledateformat.setTimeZone(new SimpleTimeZone(0, sprwlo.spr_u2156__u201C_/* $VF was: spr⅖“ */("<")));
      this.spr_u2031_ = this.spr_u2521__u21C6_/* $VF was: spr┡⇆ */(simpledateformat.format(date));
   }

   public byte[] spr_u2122__u00AE_/* $VF was: spr™® */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }

   public Date spr_u2557__u2031_/* $VF was: spr╗‱ */() throws ParseException {
      SimpleDateFormat simpledateformat = new SimpleDateFormat(sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u001fB\u001fv+_\u0002"));
      return simpledateformat.parse(sprwlo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010V") + this.toString());
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 3 << 1;
      int k1 = 3 << 3;
      int l1 = 3 << 3 ^ 1;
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

   public sprrnm(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
   }

   public sprrnm(String s) {
      this.spr_u2031_ = this.spr_u2521__u21C6_/* $VF was: spr┡⇆ */(s);
   }

   private byte[] spr_u2521__u21C6_(String arg0) {
      char[] var2 = arg0.toCharArray();
      byte[] var10000 = new byte[6];
      byte var10002 = 1;
      byte[] var3 = var10000;

      int var4;
      for(int var5 = var4 = 0; var5 != 6; var5 = var4) {
         int var10001 = var4;
         var10002 = (byte)(var2[var4] - 48);
         ++var4;
         var3[var10001] = var10002;
      }

      return var3;
   }
}
