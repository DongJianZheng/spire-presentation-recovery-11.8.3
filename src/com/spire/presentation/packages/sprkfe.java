package com.spire.presentation.packages;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.SimpleTimeZone;

public class sprkfe {
   private byte[] spr_u2031_;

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

   public byte[] spr_u2122__u00AE_/* $VF was: spr™® */() {
      return this.spr_u2031_;
   }

   public sprkfe(Date date, Locale locale) {
      SimpleDateFormat simpledateformat = new SimpleDateFormat(sprhql.spr_u2156__u201C_/* $VF was: spr⅖“ */("^|jHCa\u0000_\u0000"), locale);
      simpledateformat.setTimeZone(new SimpleTimeZone(0, sprpgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d")));
      this.spr_u2031_ = this.spr_u2521__u21C6_/* $VF was: spr┡⇆ */(simpledateformat.format(date));
   }

   @Override
   public int hashCode() {
      return sprzra.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
   }

   public sprkfe(String s) {
      this.spr_u2031_ = this.spr_u2521__u21C6_/* $VF was: spr┡⇆ */(s);
   }

   public sprkfe(Date date) {
      SimpleDateFormat simpledateformat = new SimpleDateFormat(sprhql.spr_u2156__u201C_/* $VF was: spr⅖“ */("^|jHCa\u0000_\u0000"));
      simpledateformat.setTimeZone(new SimpleTimeZone(0, sprpgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d")));
      this.spr_u2031_ = this.spr_u2521__u21C6_/* $VF was: spr┡⇆ */(simpledateformat.format(date));
   }

   public sprkfe(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprkfe)) {
         return false;
      }

      sprkfe sprkfe = (sprkfe)object;
      return sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, sprkfe.spr_u2031_);
   }

   public Date spr_u2557__u2031_/* $VF was: spr╗‱ */() throws ParseException {
      SimpleDateFormat simpledateformat = new SimpleDateFormat(sprhql.spr_u2156__u201C_/* $VF was: spr⅖“ */("|^|^HjaC"));
      return simpledateformat.parse(sprpgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000w") + this.toString());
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
