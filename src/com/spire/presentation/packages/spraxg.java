package com.spire.presentation.packages;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class spraxg {
   private final int spr_u201D_;
   private final byte[] spr_u2031_;

   @Override
   public String toString() {
      return this.spr_u201D_ + ":" + this.spr_u2031_;
   }

   public byte[] spr_u2447_/* $VF was: spr⑇ */() {
      byte[] abyte1 = new byte[this.spr_u2031_.length];
      boolean flag = true;
      byte[] abyte = abyte1;
      System.arraycopy(this.spr_u2031_, 0, abyte, 0, this.spr_u2031_.length);
      return abyte;
   }

   public int spr_u250F_/* $VF was: spr┏ */() {
      return this.spr_u201D_;
   }

   public static spraxg spr_u3028__u232C_/* $VF was: spr〨⌬ */(String s) {
      Matcher matcher;
      if (!(matcher = Pattern.compile(
               sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u0003G$\u0012s\u0010\"\ne\u000b\u0004\u0013r\u001a\u001e\u000e\u0019BrE\u0002\bv")
            )
            .matcher(s))
         .matches()) {
         throw new IllegalArgumentException(
            sprugg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Lwssuaya<doful<`rfsauk{%xjyv<ksq<h}q\u007fm<`duyfh`x%zjnh}q<9}i{j1kih\"? my}1ny|\"")
         );
      }

      String s1 = matcher.group(1);
      String s2 = matcher.group(2);
      return new spraxg(Integer.parseInt(s1), sprfqe.spr_u250A__u201D_/* $VF was: spr┊” */(s2));
   }

   public spraxg(int i, byte[] abyte) {
      this.spr_u201D_ = i;
      this.spr_u2031_ = abyte;
   }
}
