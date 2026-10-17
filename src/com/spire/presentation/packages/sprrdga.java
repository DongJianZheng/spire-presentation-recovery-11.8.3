package com.spire.presentation.packages;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;

public class sprrdga extends CharsetEncoder {
   private static final float spr_u00AE_ = 1.5F;
   private final boolean spr_u00A9_;
   private static final float spr_u2019_ = 5.0F;
   private final byte spr_u00B6_;
   private int spr_u201C_;
   public static boolean spr_u2018_;
   private final sprddga spr_u2020_;
   private final byte spr_u2026_;
   private final sprgbga spr_u203C_;
   private int spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public CoderResult encodeLoop(CharBuffer charbuffer, ByteBuffer bytebuffer) {
      while (charbuffer.hasRemaining()) {
         if (bytebuffer.remaining() < 4) {
            return CoderResult.OVERFLOW;
         }

         char c0 = charbuffer.get();
         if (this.spr_u2020_.spr_u257F__u2042__uFEFF__u2014_/* $VF was: spr╿⁂﻿— */(c0)) {
            this.spr_uFE3C__u2042__uFEFF__u2014_/* $VF was: spr︼⁂﻿— */(bytebuffer, c0);
            bytebuffer.put((byte)c0);
         } else if (!this.spr_u2031_ && c0 == this.spr_u2026_) {
            bytebuffer.put(this.spr_u2026_);
            bytebuffer.put(this.spr_u00B6_);
         } else {
            this.spr_u25A2__u2042__uFEFF__u2014_/* $VF was: spr▢⁂﻿— */(c0, bytebuffer);
         }
      }

      return this.spr_u2031_ && spr_u2018_ && bytebuffer.limit() != 5.0F * charbuffer.limit() ? CoderResult.OVERFLOW : CoderResult.UNDERFLOW;
   }

   public sprrdga(sprddga sprddga, sprgbga sprgbga, boolean i) {
      super(sprddga, 1.5F, 5.0F);
      this.spr_u2020_ = sprddga;
      this.spr_u203C_ = sprgbga;
      this.spr_u00A9_ = (boolean)i;
      this.spr_u2026_ = sprddga.spr_u2539__u2042__uFEFF__u2014_/* $VF was: spr┹⁂﻿— */();
      this.spr_u00B6_ = sprddga.spr_u2447__u2042__uFEFF__u2014_/* $VF was: spr⑇⁂﻿— */();
   }

   @Override
   public void implReset() {
      this.spr_u2031_ = ((0 & 1) != 0);
      this.spr_u201D_ = 0;
      this.spr_u201C_ = 0;
      return;
   }

   @Override
   public CoderResult implFlush(ByteBuffer bytebuffer) {
      if (this.spr_u2031_) {
         if (bytebuffer.remaining() < 2) {
            return CoderResult.OVERFLOW;
         }

         if (this.spr_u201C_ != 0) {
            bytebuffer.put(this.spr_u203C_.spr_u2588__u252A_/* $VF was: spr█┪ */(this.spr_u201D_));
         }

         bytebuffer.put(this.spr_u00B6_);
      }

      return CoderResult.UNDERFLOW;
   }

   static {
      String s = System.getProperty(sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("6J*JrX,N?B:B?J(B3Er]9Y/B3E"));
      String s1 = System.getProperty(sprudz.spr_u2156__u201C_/* $VF was: spr⅖“ */("MlQl\t{J#QhIiH\u007f"));
      spr_u2018_ = "1.4".equals(s) || "1.5".equals(s);
      spr_u2018_ = spr_u2018_ & sprabl.spr_u2156__u201C_/* $VF was: spr⅖“ */("x)E|f5H.D/R/_9F/\u000b\u0015E?\u0005").equals(s1);
   }

   private void spr_uFE3C__u2042__uFEFF__u2014_(java.nio.ByteBuffer arg0, char arg1) {
      boolean recoveredValue0 = this.spr_u2031_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         int recoveredValue1 = this.spr_u201C_;
         if (recoveredValue1 == 0) {
            com.spire.presentation.packages.sprgbga recoveredValue2 = this.spr_u203C_;
            boolean recoveredValue3 = ((com.spire.presentation.packages.sprgbga)(recoveredValue2)).spr_u2534__u2529_((char)(arg1));
            if ((recoveredValue3 ? 1 : 0) != 0) {
               byte recoveredValue4 = this.spr_u00B6_;
               java.nio.ByteBuffer recoveredValue5 = ((java.nio.ByteBuffer)(arg0)).put((byte)(recoveredValue4));
               this.spr_u2031_ = ((0 & 1) != 0);
               this.spr_u201D_ = 0;
               this.spr_u201C_ = 0;
               return;
            } else {
               byte recoveredValue6 = this.spr_u00B6_;
               if (arg1 == recoveredValue6) {
                  byte recoveredValue7 = this.spr_u00B6_;
                  java.nio.ByteBuffer recoveredValue8 = ((java.nio.ByteBuffer)(arg0)).put((byte)(recoveredValue7));
                  this.spr_u2031_ = ((0 & 1) != 0);
                  this.spr_u201D_ = 0;
                  this.spr_u201C_ = 0;
                  return;
               } else {
                  boolean recoveredValue9 = this.spr_u00A9_;
                  if ((recoveredValue9 ? 1 : 0) == 0) {
                     this.spr_u2031_ = ((0 & 1) != 0);
                     this.spr_u201D_ = 0;
                     this.spr_u201C_ = 0;
                     return;
                  } else {
                     byte recoveredValue10 = this.spr_u00B6_;
                     java.nio.ByteBuffer recoveredValue11 = ((java.nio.ByteBuffer)(arg0)).put((byte)(recoveredValue10));
                     this.spr_u2031_ = ((0 & 1) != 0);
                     this.spr_u201D_ = 0;
                     this.spr_u201C_ = 0;
                     return;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprgbga recoveredValue12 = this.spr_u203C_;
            int recoveredValue13 = this.spr_u201D_;
            byte recoveredValue14 = ((com.spire.presentation.packages.sprgbga)(recoveredValue12)).spr_u2588__u252A_((int)(recoveredValue13));
            java.nio.ByteBuffer recoveredValue15 = ((java.nio.ByteBuffer)(arg0)).put((byte)(recoveredValue14));
            com.spire.presentation.packages.sprgbga recoveredValue16 = this.spr_u203C_;
            boolean recoveredValue17 = ((com.spire.presentation.packages.sprgbga)(recoveredValue16)).spr_u2534__u2529_((char)(arg1));
            if ((recoveredValue17 ? 1 : 0) != 0) {
               byte recoveredValue18 = this.spr_u00B6_;
               java.nio.ByteBuffer recoveredValue19 = ((java.nio.ByteBuffer)(arg0)).put((byte)(recoveredValue18));
               this.spr_u2031_ = ((0 & 1) != 0);
               this.spr_u201D_ = 0;
               this.spr_u201C_ = 0;
               return;
            } else {
               byte recoveredValue20 = this.spr_u00B6_;
               if (arg1 == recoveredValue20) {
                  byte recoveredValue21 = this.spr_u00B6_;
                  java.nio.ByteBuffer recoveredValue22 = ((java.nio.ByteBuffer)(arg0)).put((byte)(recoveredValue21));
                  this.spr_u2031_ = ((0 & 1) != 0);
                  this.spr_u201D_ = 0;
                  this.spr_u201C_ = 0;
                  return;
               } else {
                  boolean recoveredValue23 = this.spr_u00A9_;
                  if ((recoveredValue23 ? 1 : 0) == 0) {
                     this.spr_u2031_ = ((0 & 1) != 0);
                     this.spr_u201D_ = 0;
                     this.spr_u201C_ = 0;
                     return;
                  } else {
                     byte recoveredValue24 = this.spr_u00B6_;
                     java.nio.ByteBuffer recoveredValue25 = ((java.nio.ByteBuffer)(arg0)).put((byte)(recoveredValue24));
                     this.spr_u2031_ = ((0 & 1) != 0);
                     this.spr_u201D_ = 0;
                     this.spr_u201C_ = 0;
                     return;
                  }
               }
            }
         }
      } else {
         return;
      }
   }

   private void spr_u25A2__u2042__uFEFF__u2014_(char arg0, java.nio.ByteBuffer arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprrdga)(this)).spr_u2031_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         ((com.spire.presentation.packages.sprrdga)(this)).spr_u2031_ = ((1 & 1) != 0);
         int recoveredValue1 = ((com.spire.presentation.packages.sprrdga)(this)).spr_u201C_;
         int recoveredValue2 = (recoveredValue1 + 16);
         ((com.spire.presentation.packages.sprrdga)(this)).spr_u201C_ = recoveredValue2;
         com.spire.presentation.packages.sprrdga recoveredValue3 = (com.spire.presentation.packages.sprrdga)(this);
         looprecoveredValue4: while (true) {
            int recoveredValue5 = ((com.spire.presentation.packages.sprrdga)(recoveredValue3)).spr_u201C_;
            if (recoveredValue5 < 6) {
               int recoveredValue6 = ((com.spire.presentation.packages.sprrdga)(this)).spr_u201C_;
               int recoveredValue7 = (6 - recoveredValue6);
               int recoveredValue8 = (arg0 << recoveredValue7);
               int recoveredValue9 = (recoveredValue8 & 63);
               ((com.spire.presentation.packages.sprrdga)(this)).spr_u201D_ = recoveredValue9;
               return;
            } else {
               int recoveredValue10 = ((com.spire.presentation.packages.sprrdga)(this)).spr_u201C_;
               int recoveredValue11 = (recoveredValue10 - 6);
               ((com.spire.presentation.packages.sprrdga)(this)).spr_u201C_ = recoveredValue11;
               int recoveredValue12 = ((com.spire.presentation.packages.sprrdga)(this)).spr_u201D_;
               int recoveredValue13 = ((com.spire.presentation.packages.sprrdga)(this)).spr_u201C_;
               int recoveredValue14 = (arg0 >> recoveredValue13);
               int recoveredValue15 = (recoveredValue12 + recoveredValue14);
               ((com.spire.presentation.packages.sprrdga)(this)).spr_u201D_ = recoveredValue15;
               int recoveredValue16 = ((com.spire.presentation.packages.sprrdga)(this)).spr_u201D_;
               int recoveredValue17 = (recoveredValue16 & 63);
               ((com.spire.presentation.packages.sprrdga)(this)).spr_u201D_ = recoveredValue17;
               com.spire.presentation.packages.sprgbga recoveredValue18 = ((com.spire.presentation.packages.sprrdga)(this)).spr_u203C_;
               int recoveredValue19 = ((com.spire.presentation.packages.sprrdga)(this)).spr_u201D_;
               byte recoveredValue20 = ((com.spire.presentation.packages.sprgbga)(recoveredValue18)).spr_u2588__u252A_((int)(recoveredValue19));
               java.nio.ByteBuffer recoveredValue21 = ((java.nio.ByteBuffer)(arg1)).put((byte)(recoveredValue20));
               ((com.spire.presentation.packages.sprrdga)(this)).spr_u201D_ = 0;
               com.spire.presentation.packages.sprrdga recoveredValue22 = (com.spire.presentation.packages.sprrdga)(this);
               recoveredValue3 = recoveredValue22;
               continue looprecoveredValue4;
            }
         }
      } else {
         byte recoveredValue23 = ((com.spire.presentation.packages.sprrdga)(this)).spr_u2026_;
         java.nio.ByteBuffer recoveredValue24 = ((java.nio.ByteBuffer)(arg1)).put((byte)(recoveredValue23));
         ((com.spire.presentation.packages.sprrdga)(this)).spr_u2031_ = ((1 & 1) != 0);
         int recoveredValue25 = ((com.spire.presentation.packages.sprrdga)(this)).spr_u201C_;
         int recoveredValue26 = (recoveredValue25 + 16);
         ((com.spire.presentation.packages.sprrdga)(this)).spr_u201C_ = recoveredValue26;
         com.spire.presentation.packages.sprrdga recoveredValue27 = (com.spire.presentation.packages.sprrdga)(this);
         looprecoveredValue28: while (true) {
            int recoveredValue29 = ((com.spire.presentation.packages.sprrdga)(recoveredValue27)).spr_u201C_;
            if (recoveredValue29 < 6) {
               int recoveredValue30 = ((com.spire.presentation.packages.sprrdga)(this)).spr_u201C_;
               int recoveredValue31 = (6 - recoveredValue30);
               int recoveredValue32 = (arg0 << recoveredValue31);
               int recoveredValue33 = (recoveredValue32 & 63);
               ((com.spire.presentation.packages.sprrdga)(this)).spr_u201D_ = recoveredValue33;
               return;
            } else {
               int recoveredValue34 = ((com.spire.presentation.packages.sprrdga)(this)).spr_u201C_;
               int recoveredValue35 = (recoveredValue34 - 6);
               ((com.spire.presentation.packages.sprrdga)(this)).spr_u201C_ = recoveredValue35;
               int recoveredValue36 = ((com.spire.presentation.packages.sprrdga)(this)).spr_u201D_;
               int recoveredValue37 = ((com.spire.presentation.packages.sprrdga)(this)).spr_u201C_;
               int recoveredValue38 = (arg0 >> recoveredValue37);
               int recoveredValue39 = (recoveredValue36 + recoveredValue38);
               ((com.spire.presentation.packages.sprrdga)(this)).spr_u201D_ = recoveredValue39;
               int recoveredValue40 = ((com.spire.presentation.packages.sprrdga)(this)).spr_u201D_;
               int recoveredValue41 = (recoveredValue40 & 63);
               ((com.spire.presentation.packages.sprrdga)(this)).spr_u201D_ = recoveredValue41;
               com.spire.presentation.packages.sprgbga recoveredValue42 = ((com.spire.presentation.packages.sprrdga)(this)).spr_u203C_;
               int recoveredValue43 = ((com.spire.presentation.packages.sprrdga)(this)).spr_u201D_;
               byte recoveredValue44 = ((com.spire.presentation.packages.sprgbga)(recoveredValue42)).spr_u2588__u252A_((int)(recoveredValue43));
               java.nio.ByteBuffer recoveredValue45 = ((java.nio.ByteBuffer)(arg1)).put((byte)(recoveredValue44));
               ((com.spire.presentation.packages.sprrdga)(this)).spr_u201D_ = 0;
               com.spire.presentation.packages.sprrdga recoveredValue46 = (com.spire.presentation.packages.sprrdga)(this);
               recoveredValue27 = recoveredValue46;
               continue looprecoveredValue28;
            }
         }
      }
   }
}
