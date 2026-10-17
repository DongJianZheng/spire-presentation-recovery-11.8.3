package com.spire.presentation.packages;


import com.spire.presentation.packages.sprjgga;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprrwha;
import com.spire.presentation.packages.sprszca;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;

public class sprblha extends sprszca {
   @Override
   public Object clone() throws CloneNotSupportedException {
      sprblha sprblha = new sprblha(this.spr_u2031_);
      sprblha.spr_u203C_ = this.spr_u203C_;
      sprblha.spr_u2042_ = this.spr_u2042_;
      sprblha.spr_u2327_ = this.spr_u2327_;
      sprblha.spr_u2018_ = this.spr_u2018_;
      return sprblha;
   }

   @Override
   public int spr_u2018__u215C_/* $VF was: spr‘⅜ */(char[] achar, int i, int j) {
      CharBuffer charbuffer = CharBuffer.wrap(achar, i, j);
      return this.spr_u232D__u21C7__uFEFF__u2014_/* $VF was: spr⌭⇇﻿— */(sprszca.spr_u2243__u215C_/* $VF was: spr≃⅜ */(this).encode(charbuffer)).length;
   }

   public sprblha(int i) {
      this(sprrwha.valueOf(i));
   }

   @Override
   public int spr_u2157__u215B_/* $VF was: spr⅗⅛ */(byte[] abyte, int i, int j, char[] achar, int k) {
      CharBuffer charbuffer = CharBuffer.wrap(achar, k, achar.length - k);
      return this.spr_u233C__u21C6__uFEFF__u2014_/* $VF was: spr⌼⇆﻿— */(abyte, i, j, charbuffer);
   }

   @Override
   public int spr_u2555__u215C_/* $VF was: spr╕⅜ */(char[] achar, int i, int j, byte[] abyte, int k) {
      CharBuffer charbuffer = CharBuffer.wrap(achar, i, j);
      ByteBuffer bytebuffer = sprszca.spr_u2243__u215C_/* $VF was: spr≃⅜ */(this).encode(charbuffer);
      return bytebuffer.get(abyte, k, bytebuffer.remaining()).limit();
   }

   public sprblha(sprrwha sprrwha) {
      super(sprrwha.spr_u2533__u2506_/* $VF was: spr┳┆ */());
      if (sprrwha == null) {
         throw new sprkyja("data");
      }

      this.spr_uFE34_ = (this.spr_u2031_ = sprrwha).spr_u215A__u215B_/* $VF was: spr⅚⅛ */();
      this.spr_u203C_ = sprrwha.spr_u2533__u2506_/* $VF was: spr┳┆ */();
      this.spr_u2042_ = sprrwha.spr_u253E__u215C_/* $VF was: spr┾⅜ */();
      this.spr_u00A7_ = sprrwha.spr_u252F__u215B_/* $VF was: spr┯⅛ */();
      this.spr_u224B_ = sprrwha.spr_u2525__u215C_/* $VF was: spr┥⅜ */();
      this.spr_uFE3C_ = this.spr_u2031_.spr_u2528__u215C_/* $VF was: spr┨⅜ */();
      this.spr_u232B_ = this.spr_u2031_.spr_u2580__u215B_/* $VF was: spr▀⅛ */();
      this.spr_uFEFF__u2014_ = this.spr_u2031_.spr_u2530__u215B_/* $VF was: spr┰⅛ */();
      this.spr_u2030_ = this.spr_u2031_.spr_u251E__u215C_/* $VF was: spr┞⅜ */();
      this.spr_u2327_ = this.spr_u2031_.spr_u224C__u215C_/* $VF was: spr≌⅜ */();
   }

   @Override
   public int spr_u2509__u2019_/* $VF was: spr┉’ */(byte[] abyte, int i, int j) {
      sprjgga.spr_u2327__u203B__uFEFF__u2014_/* $VF was: spr⌧※﻿— */(abyte, i, j);
      if (j == 0) {
         return 0;
      }

      CharBuffer charbuffer = CharBuffer.allocate(j);
      this.spr_u233C__u21C6__uFEFF__u2014_/* $VF was: spr⌼⇆﻿— */(abyte, i, j, charbuffer);
      char[] achar1 = new char[charbuffer.limit()];
      boolean flag = true;
      char[] achar = achar1;
      charbuffer.get(achar1);
      return achar.length;
   }

   private /* synthetic */ int spr_u233C__u21C6__uFEFF__u2014_(byte[] arg0, int arg1, int arg2, CharBuffer arg3) {
        ByteBuffer byteBuffer = ByteBuffer.wrap(arg0, arg1, arg2);
        CharsetDecoder charsetDecoder = this.spr_u2121__u215B_();
        charsetDecoder.reset();
        CoderResult coderResult = charsetDecoder.decode(byteBuffer, arg3, true);
        arg3.flip();
        return byteBuffer.position() - arg1;
    }

   private byte[] spr_u232D__u21C7__uFEFF__u2014_(java.nio.ByteBuffer arg0) {
      byte[] recoveredValue0 = ((java.nio.ByteBuffer)(arg0)).array();
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.nio.ByteBuffer)(arg0)).remaining();
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = recoveredValue1.length;
      if (recoveredValue2 != recoveredValue4) {
         byte[] recoveredValue5 = new byte[recoveredValue3];
         byte[] recoveredValue6 = recoveredValue5;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(0), (java.lang.Object)(recoveredValue6), (int)(0), (int)(recoveredValue3));
         return (byte[])(recoveredValue6);
      } else {
         return (byte[])(recoveredValue1);
      }
   }
}
