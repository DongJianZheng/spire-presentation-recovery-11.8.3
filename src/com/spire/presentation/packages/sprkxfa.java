package com.spire.presentation.packages;


import com.spire.presentation.packages.sprddga;
import com.spire.presentation.packages.sprgbga;
import java.nio.charset.Charset;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;

public class sprkxfa extends CharsetDecoder {
   private final boolean spr_u2019_;
   private int spr_u00B6_;
   private final byte spr_u201C_;
   private int spr_u2018_;
   private final byte spr_u2020_;
   private boolean spr_u2026_;
   private boolean spr_u203C_;
   private boolean spr_u201D_;
   private final sprgbga spr_u2031_;

   @Override
   public CoderResult decodeLoop(ByteBuffer bytebuffer, CharBuffer charbuffer) {
      label58:
      while (true) {
         for (ByteBuffer bytebuffer1 = bytebuffer; bytebuffer1.hasRemaining(); bytebuffer1 = bytebuffer) {
            byte b0 = bytebuffer.get();
            if (this.spr_u201D_) {
               sprkxfa sprkxfa;
               if (b0 == this.spr_u2020_) {
                  if (this.spr_u2544__u2042__uFEFF__u2014_/* $VF was: spr╄⁂﻿— */()) {
                     return this.spr_u232B__u2042__uFEFF__u2014_/* $VF was: spr⌫⁂﻿— */(bytebuffer);
                  }

                  sprkxfa sprkxfax;
                  if (this.spr_u203C_) {
                     if (!charbuffer.hasRemaining()) {
                        return this.spr_u2586__u2042__uFEFF__u2014_/* $VF was: spr▆⁂﻿— */(bytebuffer);
                     }

                     charbuffer.put((char)this.spr_u201C_);
                     sprkxfax = this;
                  } else {
                     sprkxfax = this;
                     this.spr_u2026_ = true;
                  }

                  sprkxfax.spr_u2121__u2042__uFEFF__u2014_/* $VF was: spr℡⁂﻿— */();
                  sprkxfa = this;
               } else {
                  if (!charbuffer.hasRemaining()) {
                     return this.spr_u2586__u2042__uFEFF__u2014_/* $VF was: spr▆⁂﻿— */(bytebuffer);
                  }

                  CoderResult coderresult;
                  if ((coderresult = this.spr_u25A1__u2042__uFEFF__u2014_/* $VF was: spr□⁂﻿— */(bytebuffer, charbuffer, b0)) != null) {
                     return coderresult;
                  }

                  sprkxfa = this;
               }

               sprkxfa.spr_u203C_ = false;
               continue label58;
            }

            if (b0 != this.spr_u201C_) {
               if (!charbuffer.hasRemaining()) {
                  return this.spr_u2586__u2042__uFEFF__u2014_/* $VF was: spr▆⁂﻿— */(bytebuffer);
               }

               charbuffer.put((char)b0);
               this.spr_u2026_ = false;
               continue label58;
            }

            this.spr_u201D_ = true;
            if (this.spr_u2026_ && this.spr_u2019_) {
               return this.spr_u232B__u2042__uFEFF__u2014_/* $VF was: spr⌫⁂﻿— */(bytebuffer);
            }

            this.spr_u203C_ = true;
         }

         return CoderResult.UNDERFLOW;
      }
   }

   public sprkxfa(sprddga sprddga, sprgbga sprgbga, boolean i) {
      super(sprddga, 0.6F, 1.0F);
      this.spr_u2031_ = sprgbga;
      this.spr_u2019_ = (boolean)i;
      this.spr_u201C_ = sprddga.spr_u2539__u2042__uFEFF__u2014_/* $VF was: spr┹⁂﻿— */();
      this.spr_u2020_ = sprddga.spr_u2447__u2042__uFEFF__u2014_/* $VF was: spr⑇⁂﻿— */();
   }

   @Override
   public void implReset() {
      this.spr_u2121__u2042__uFEFF__u2014_/* $VF was: spr℡⁂﻿— */();
      this.spr_u2026_ = false;
   }

   @Override
   public CoderResult implFlush(CharBuffer charbuffer) {
      return (!this.spr_u201D_ || !this.spr_u2019_) && !this.spr_u2544__u2042__uFEFF__u2014_/* $VF was: spr╄⁂﻿— */() ? CoderResult.UNDERFLOW : CoderResult.malformedForLength(1);
   }

   private CoderResult spr_u2586__u2042__uFEFF__u2014_(ByteBuffer arg0) {
      arg0.position(arg0.position() - 1);
      return CoderResult.OVERFLOW;
   }

   private /* synthetic */ boolean spr_u2544__u2042__uFEFF__u2014_() {
        return this.spr_u00B6_ != 0 || this.spr_u2018_ >= 6;
    }

   private /* synthetic */ CoderResult spr_u232B__u2042__uFEFF__u2014_(ByteBuffer arg0) {
        ByteBuffer byteBuffer = arg0;
        byteBuffer.position(byteBuffer.position() - 1);
        return CoderResult.malformedForLength(1);
    }

   private void spr_u2121__u2042__uFEFF__u2014_() {
      this.spr_u201D_ = false;
      this.spr_u2018_ = 0;
      this.spr_u00B6_ = 0;
      return;
   }

   private java.nio.charset.CoderResult spr_u25A1__u2042__uFEFF__u2014_(java.nio.ByteBuffer arg0, java.nio.CharBuffer arg1, byte arg2) {
      java.lang.Object recoveredValue0 = null;
      com.spire.presentation.packages.sprgbga recoveredValue1 = this.spr_u2031_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprgbga)(recoveredValue1)).spr_u06E9__u203B__uFEFF__u2014_((byte)(arg2));
      int recoveredValue3 = recoveredValue2;
      if (recoveredValue2 < 0) {
         boolean recoveredValue4 = this.spr_u2019_;
         if ((recoveredValue4 ? 1 : 0) == 0) {
            char recoveredValue5 = (char)(arg2);
            java.nio.CharBuffer recoveredValue6 = ((java.nio.CharBuffer)(arg1)).put((char)(recoveredValue5));
            boolean recoveredValue7 = this.spr_u2544__u2042__uFEFF__u2014_();
            if ((recoveredValue7 ? 1 : 0) == 0) {
               this.spr_u2121__u2042__uFEFF__u2014_();
               return (java.nio.charset.CoderResult)(recoveredValue0);
            } else {
               java.nio.charset.CoderResult recoveredValue8 = this.spr_u232B__u2042__uFEFF__u2014_((java.nio.ByteBuffer)(arg0));
               java.nio.charset.CoderResult recoveredValue9 = recoveredValue8;
               this.spr_u2121__u2042__uFEFF__u2014_();
               return (java.nio.charset.CoderResult)(recoveredValue9);
            }
         } else {
            java.nio.charset.CoderResult recoveredValue10 = this.spr_u232B__u2042__uFEFF__u2014_((java.nio.ByteBuffer)(arg0));
            return (java.nio.charset.CoderResult)(recoveredValue10);
         }
      } else {
         int recoveredValue11 = this.spr_u2018_;
         int recoveredValue12 = (recoveredValue11 + 6);
         this.spr_u2018_ = recoveredValue12;
         int recoveredValue13 = this.spr_u2018_;
         if (recoveredValue13 >= 16) {
            int recoveredValue14 = this.spr_u2018_;
            int recoveredValue15 = (recoveredValue14 - 16);
            this.spr_u2018_ = recoveredValue15;
            int recoveredValue16 = this.spr_u00B6_;
            int recoveredValue17 = this.spr_u2018_;
            int recoveredValue18 = (recoveredValue3 >> recoveredValue17);
            int recoveredValue19 = (recoveredValue16 + recoveredValue18);
            this.spr_u00B6_ = recoveredValue19;
            int recoveredValue20 = this.spr_u00B6_;
            char recoveredValue21 = (char)(recoveredValue20);
            java.nio.CharBuffer recoveredValue22 = ((java.nio.CharBuffer)(arg1)).put((char)(recoveredValue21));
            int recoveredValue23 = this.spr_u2018_;
            int recoveredValue24 = (16 - recoveredValue23);
            int recoveredValue25 = (recoveredValue3 << recoveredValue24);
            int recoveredValue26 = (recoveredValue25 & 65535);
            this.spr_u00B6_ = recoveredValue26;
            return (java.nio.charset.CoderResult)(recoveredValue0);
         } else {
            int recoveredValue27 = this.spr_u00B6_;
            int recoveredValue28 = this.spr_u2018_;
            int recoveredValue29 = (16 - recoveredValue28);
            int recoveredValue30 = (recoveredValue3 << recoveredValue29);
            int recoveredValue31 = (recoveredValue27 + recoveredValue30);
            this.spr_u00B6_ = recoveredValue31;
            return (java.nio.charset.CoderResult)(recoveredValue0);
         }
      }
   }
}
