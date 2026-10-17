package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

public final class sprsqp implements sprsia {
   public final sprhrp spr_u203C_;
   public final sprrca spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public short spr_u2592__u00AE_/* $VF was: spr▒® */() throws IOException {
      this.spr_u2590__u00AC_/* $VF was: spr▐¬ */(2L);
      return this.spr_u203C_.spr_u2592__u00AE_/* $VF was: spr▒® */();
   }

   public sprsqp(sprrca sprrca) {
      this(sprrca, new sprhrp());
   }

   @Override
   public long spr_u250F__u00AE_/* $VF was: spr┏® */() throws IOException {
      sprsqp sprsqp = this;
      this.spr_u2590__u00AC_/* $VF was: spr▐¬ */(1L);

      for (int i = 0; sprsqp.spr_u2518__u00AC_/* $VF was: spr┘¬ */(i + 1); sprsqp = this) {
         byte b0;
         if (((b0 = this.spr_u203C_.spr_u258E__u252B_/* $VF was: spr▎┫ */(i)) < 48 || b0 > 57) && (i != 0 || b0 != 45)) {
            if (i == 0) {
               String s = spraqe.spr_u2156__u201C_/* $VF was: spr⅖“ */("mqXlK}Mm\beMhL`Fn\bR\u0018$\u0011T\bfZ)\u000f$\u000f)KaI{Ij\\lZ)J|\\)_h[)\r*P");
               Object[] aobject = new Object[1];
               boolean flag = true;
               aobject[0] = b0;
               throw new NumberFormatException(String.format(s, aobject));
            }
            break;
         }

         i++;
      }

      return this.spr_u203C_.spr_u250F__u00AE_/* $VF was: spr┏® */();
   }

   @Override
   public String spr_u2555__u00AC_/* $VF was: spr╕¬ */(long i, Charset charset) throws IOException {
      this.spr_u2590__u00AC_/* $VF was: spr▐¬ */(i);
      if (charset == null) {
         throw new IllegalArgumentException(sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("z3x)j>m{$f95l7u"));
      } else {
         return this.spr_u203C_.spr_u2555__u00AC_/* $VF was: spr╕¬ */(i, charset);
      }
   }

   @Override
   public long spr_u2533__u00A9_/* $VF was: spr┳© */(sprvrp sprvrp) throws IOException {
      return this.spr_u25A0__u00A9_/* $VF was: spr■© */(sprvrp, 0L);
   }

   @Override
   public byte[] spr_u2021__u00AE_/* $VF was: spr‡® */() throws IOException {
      this.spr_u203C_.spr_u2579__u00AE_/* $VF was: spr╹® */(this.spr_u201D_);
      return this.spr_u203C_.spr_u2021__u00AE_/* $VF was: spr‡® */();
   }

   @Override
   public int spr_u233C__u00A9_/* $VF was: spr⌼© */() throws IOException {
      this.spr_u2590__u00AC_/* $VF was: spr▐¬ */(1L);
      byte b0;
      sprsqp sprsqp;
      if (((b0 = this.spr_u203C_.spr_u258E__u252B_/* $VF was: spr▎┫ */(0L)) & 224) == 192) {
         sprsqp = this;
         this.spr_u2590__u00AC_/* $VF was: spr▐¬ */(2L);
      } else if ((b0 & 240) == 224) {
         sprsqp = this;
         this.spr_u2590__u00AC_/* $VF was: spr▐¬ */(3L);
      } else {
         if ((b0 & 248) == 240) {
            this.spr_u2590__u00AC_/* $VF was: spr▐¬ */(4L);
         }

         sprsqp = this;
      }

      return sprsqp.spr_u203C_.spr_u233C__u00A9_/* $VF was: spr⌼© */();
   }

   @Override
   public String spr_u252B__u00A9_/* $VF was: spr┫© */() throws IOException {
      long i;
      if ((i = this.spr_u253A__u00AE_/* $VF was: spr┺® */((byte)10)) == -1L) {
         sprhrp sprhrp = new sprhrp();
         this.spr_u203C_.spr_u258F__u2536_/* $VF was: spr▏┶ */(sprhrp, 0L, Math.min(32L, this.spr_u203C_.spr_u2339_/* $VF was: spr⌹ */()));
         throw new EOFException(
            new StringBuilder()
               .insert(0, spraqe.spr_u2156__u201C_/* $VF was: spr⅖“ */("tg\bgG}\boG|Fm\u0012)[`Rl\u0015"))
               .append(this.spr_u203C_.spr_u2339_/* $VF was: spr⌹ */())
               .append(sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("98v5m>w/$"))
               .append(sprhrp.spr_u2554__u00AC_/* $VF was: spr╔¬ */().spr_u215C__u2536_/* $VF was: spr⅜┶ */())
               .append(spraqe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006'\u0006"))
               .toString()
         );
      } else {
         return this.spr_u203C_.spr_u201C__u2535_/* $VF was: spr“┵ */(i);
      }
   }

   @Override
   public spratp spr_u2527__u00A9_/* $VF was: spr┧© */() {
      return this.spr_u201D_.spr_u2527__u00A9_/* $VF was: spr┧© */();
   }

   @Override
   public long spr_u251F__u00A9_/* $VF was: spr┟© */(sprhrp sprhrp, long i) throws IOException {
      if (sprhrp == null) {
         throw new IllegalArgumentException(sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("(p5r{$f95l7u"));
      }

      if (i < 0L) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, spraqe.spr_u2156__u201C_/* $VF was: spr⅖“ */("Jp\\lkf]g\\)\u0014)\u00183\b")).append(i).toString()
         );
      }

      if (this.spr_u2031_) {
         throw new IllegalStateException(sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("8u4j>}"));
      }

      if (this.spr_u203C_.spr_u2031_ == 0L && this.spr_u201D_.spr_u251F__u00A9_/* $VF was: spr┟© */(this.spr_u203C_, 2048L) == -1L) {
         return -1L;
      }

      long j = Math.min(i, this.spr_u203C_.spr_u2031_);
      return this.spr_u203C_.spr_u251F__u00A9_/* $VF was: spr┟© */(sprhrp, j);
   }

   @Override
   public void close() throws IOException {
      if (!this.spr_u2031_) {
         this.spr_u2031_ = true;
         this.spr_u201D_.close();
         this.spr_u203C_.spr_u222D_/* $VF was: spr∭ */();
      }
   }

   @Override
   public byte spr_u2501__u00A9_/* $VF was: spr━© */() throws IOException {
      this.spr_u2590__u00AC_/* $VF was: spr▐¬ */(1L);
      return this.spr_u203C_.spr_u2501__u00A9_/* $VF was: spr━© */();
   }

   @Override
   public void spr_u224C__u00A9_/* $VF was: spr≌© */(sprhrp sprhrp, long i) throws IOException {
      try {
         this.spr_u2590__u00AC_/* $VF was: spr▐¬ */(i);
      } catch (EOFException eofexception) {
         sprhrp.spr_u2579__u00AE_/* $VF was: spr╹® */(this.spr_u203C_);
         throw eofexception;
      }

      this.spr_u203C_.spr_u224C__u00A9_/* $VF was: spr≌© */(sprhrp, i);
   }

   @Override
   public short spr_u2503__u00A9_/* $VF was: spr┃© */() throws IOException {
      this.spr_u2590__u00AC_/* $VF was: spr▐¬ */(2L);
      return this.spr_u203C_.spr_u2503__u00A9_/* $VF was: spr┃© */();
   }

   @Override
   public boolean spr_u2550__u00A9_/* $VF was: spr═© */() throws IOException {
      if (this.spr_u2031_) {
         throw new IllegalStateException(spraqe.spr_u2156__u201C_/* $VF was: spr⅖“ */("jDf[lL"));
      } else {
         return this.spr_u203C_.spr_u2550__u00A9_/* $VF was: spr═© */() && this.spr_u201D_.spr_u251F__u00A9_/* $VF was: spr┟© */(this.spr_u203C_, 2048L) == -1L;
      }
   }

   @Override
   public boolean spr_u2518__u00AC_/* $VF was: spr┘¬ */(long i) throws IOException {
      if (i < 0L) {
         throw new IllegalArgumentException(new StringBuilder().insert(0, sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\"m>Z4l5m{%{)a9")).append(i).toString());
      }

      if (this.spr_u2031_) {
         throw new IllegalStateException(spraqe.spr_u2156__u201C_/* $VF was: spr⅖“ */("jDf[lL"));
      }

      while (this.spr_u203C_.spr_u2031_ < i) {
         if (this.spr_u201D_.spr_u251F__u00A9_/* $VF was: spr┟© */(this.spr_u203C_, 2048L) == -1L) {
            return false;
         }
      }

      return true;
   }

   @Override
   public long spr_u2158__u00AC_/* $VF was: spr⅘¬ */(sprvrp sprvrp, long i) throws IOException {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("8u4j>}"));
      }

      while (i >= this.spr_u203C_.spr_u2031_) {
         if (this.spr_u201D_.spr_u251F__u00A9_/* $VF was: spr┟© */(this.spr_u203C_, 2048L) == -1L) {
            return -1L;
         }
      }

      long j;
      while ((j = this.spr_u203C_.spr_u2158__u00AC_/* $VF was: spr⅘¬ */(sprvrp, i)) == -1L) {
         i = this.spr_u203C_.spr_u2031_;
         if (this.spr_u201D_.spr_u251F__u00A9_/* $VF was: spr┟© */(this.spr_u203C_, 2048L) == -1L) {
            return -1L;
         }
      }

      return j;
   }

   @Override
   public long spr_u257B__u00A9_/* $VF was: spr╻© */() throws IOException {
      this.spr_u2590__u00AC_/* $VF was: spr▐¬ */(8L);
      return this.spr_u203C_.spr_u257B__u00A9_/* $VF was: spr╻© */();
   }

   @Override
   public long spr_u25A0__u00A9_/* $VF was: spr■© */(sprvrp sprvrp, long i) throws IOException {
      if (sprvrp.spr_u2339_/* $VF was: spr⌹ */() == 0) {
         throw new IllegalArgumentException(spraqe.spr_u2156__u201C_/* $VF was: spr⅖“ */("kQ}Mz\b`[)MdX}Q"));
      }

      for (sprsqp sprsqp = this; (i = sprsqp.spr_u2587__u00AC_/* $VF was: spr▇¬ */(sprvrp.spr_u2583__u224C_/* $VF was: spr▃≌ */(0), i)) != -1L; sprsqp = this) {
         if (this.spr_u2523__u2536_/* $VF was: spr┣┶ */(i, sprvrp)) {
            return i;
         }

         i++;
      }

      return -1L;
   }

   @Override
   public void spr_u21A1__uFEFF__u2014_/* $VF was: spr↡﻿— */(long i) throws IOException {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("8u4j>}"));
      }

      long k = i;

      while (k > 0L) {
         if (this.spr_u203C_.spr_u2031_ == 0L && this.spr_u201D_.spr_u251F__u00A9_/* $VF was: spr┟© */(this.spr_u203C_, 2048L) == -1L) {
            throw new EOFException();
         }

         long j = Math.min(i, this.spr_u203C_.spr_u2339_/* $VF was: spr⌹ */());
         this.spr_u203C_.spr_u21A1__uFEFF__u2014_/* $VF was: spr↡﻿— */(j);
         k = i -= j;
      }
   }

   @Override
   public sprhrp spr_u2476__u00AC_/* $VF was: spr⑶¬ */() {
      return this.spr_u203C_;
   }

   @Override
   public int spr_u2525__u00A9_/* $VF was: spr┥© */() throws IOException {
      this.spr_u2590__u00AC_/* $VF was: spr▐¬ */(4L);
      return this.spr_u203C_.spr_u2525__u00A9_/* $VF was: spr┥© */();
   }

   @Override
   public String toString() {
      return new StringBuilder().insert(0, spraqe.spr_u2156__u201C_/* $VF was: spr⅖“ */("J|NoM{\u0000")).append(this.spr_u201D_).append(")").toString();
   }

   @Override
   public sprvrp spr_u232E__u00A9_/* $VF was: spr⌮© */(long i) throws IOException {
      this.spr_u2590__u00AC_/* $VF was: spr▐¬ */(i);
      return this.spr_u203C_.spr_u232E__u00A9_/* $VF was: spr⌮© */(i);
   }

   @Override
   public long spr_u2532__u00A9_/* $VF was: spr┲© */() throws IOException {
      sprsqp sprsqp = this;
      this.spr_u2590__u00AC_/* $VF was: spr▐¬ */(1L);

      for (int i = 0; sprsqp.spr_u2518__u00AC_/* $VF was: spr┘¬ */(i + 1); sprsqp = this) {
         byte b0;
         if (((b0 = this.spr_u203C_.spr_u258E__u252B_/* $VF was: spr▎┫ */(i)) < 48 || b0 > 57) && (b0 < 97 || b0 > 102) && (b0 < 65 || b0 > 70)) {
            if (i == 0) {
               String s = sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ea+|8m>}{u>x?p5~{Bk4bxv\u007f\u001a4\u001dD{z3x)x8m>k{{.m{n:j{<xa");
               Object[] aobject = new Object[1];
               boolean flag = true;
               aobject[0] = b0;
               throw new NumberFormatException(String.format(s, aobject));
            }
            break;
         }

         i++;
      }

      return this.spr_u203C_.spr_u2532__u00A9_/* $VF was: spr┲© */();
   }

   @Override
   public int spr_u2102__u00AC_/* $VF was: sprℂ¬ */(byte[] abyte) throws IOException {
      return this.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, abyte.length);
   }

   @Override
   public sprvrp spr_u2554__u00AC_/* $VF was: spr╔¬ */() throws IOException {
      this.spr_u203C_.spr_u2579__u00AE_/* $VF was: spr╹® */(this.spr_u201D_);
      return this.spr_u203C_.spr_u2554__u00AC_/* $VF was: spr╔¬ */();
   }

   @Override
   public long spr_u2440__u00A9_/* $VF was: spr⑀© */() throws IOException {
      this.spr_u2590__u00AC_/* $VF was: spr▐¬ */(8L);
      return this.spr_u203C_.spr_u2440__u00A9_/* $VF was: spr⑀© */();
   }

   @Override
   public String spr_u252D__u00A9_/* $VF was: spr┭© */() throws IOException {
      this.spr_u203C_.spr_u2579__u00AE_/* $VF was: spr╹® */(this.spr_u201D_);
      return this.spr_u203C_.spr_u252D__u00A9_/* $VF was: spr┭© */();
   }

   @Override
   public long spr_u253A__u00AE_/* $VF was: spr┺® */(byte i) throws IOException {
      return this.spr_u2587__u00AC_/* $VF was: spr▇¬ */((byte)i, 0L);
   }

   @Override
   public String spr_u253A__u00A9_/* $VF was: spr┺© */(long i) throws IOException {
      this.spr_u2590__u00AC_/* $VF was: spr▐¬ */(i);
      return this.spr_u203C_.spr_u253A__u00A9_/* $VF was: spr┺© */(i);
   }

   @Override
   public void spr_u2590__u00AC_/* $VF was: spr▐¬ */(long i) throws IOException {
      if (!this.spr_u2518__u00AC_/* $VF was: spr┘¬ */(i)) {
         throw new EOFException();
      }
   }

   @Override
   public int spr_u2519__u00AC_/* $VF was: spr┙¬ */() throws IOException {
      this.spr_u2590__u00AC_/* $VF was: spr▐¬ */(4L);
      return this.spr_u203C_.spr_u2519__u00AC_/* $VF was: spr┙¬ */();
   }

   @Override
   public InputStream spr_u2512__u00AE_/* $VF was: spr┒® */() {
      return new sprtsp(this);
   }

   @Override
   public long spr_u257C__u00AE_/* $VF was: spr╼® */(sprwda sprwda) throws IOException {
      if (sprwda == null) {
         throw new IllegalArgumentException(spraqe.spr_u2156__u201C_/* $VF was: spr⅖“ */("zAgC)\u00154\bg]eD"));
      }

      long i = 0L;

      while (this.spr_u201D_.spr_u251F__u00A9_/* $VF was: spr┟© */(this.spr_u203C_, 2048L) != -1L) {
         long j;
         if ((j = this.spr_u203C_.spr_u3028__u252B_/* $VF was: spr〨┫ */()) > 0L) {
            i += j;
            sprwda.spr_u00A7__u2122_/* $VF was: spr§™ */(this.spr_u203C_, j);
         }
      }

      if (this.spr_u203C_.spr_u2339_/* $VF was: spr⌹ */() > 0L) {
         i += this.spr_u203C_.spr_u2339_/* $VF was: spr⌹ */();
         sprwda.spr_u00A7__u2122_/* $VF was: spr§™ */(this.spr_u203C_, this.spr_u203C_.spr_u2339_/* $VF was: spr⌹ */());
      }

      return i;
   }

   @Override
   public String spr_u2156__u00AC_/* $VF was: spr⅖¬ */() throws IOException {
      long i;
      if ((i = this.spr_u253A__u00AE_/* $VF was: spr┺® */((byte)10)) == -1L) {
         return this.spr_u203C_.spr_u2031_ != 0L ? this.spr_u253A__u00A9_/* $VF was: spr┺© */(this.spr_u203C_.spr_u2031_) : null;
      } else {
         return this.spr_u203C_.spr_u201C__u2535_/* $VF was: spr“┵ */(i);
      }
   }

   @Override
   public String spr_u25A4__u00AC_/* $VF was: spr▤¬ */(Charset charset) throws IOException {
      if (charset == null) {
         throw new IllegalArgumentException(sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("z3x)j>m{$f95l7u"));
      }

      this.spr_u203C_.spr_u2579__u00AE_/* $VF was: spr╹® */(this.spr_u201D_);
      return this.spr_u203C_.spr_u25A4__u00AC_/* $VF was: spr▤¬ */(charset);
   }

   public sprsqp(sprrca sprrca, sprhrp sprhrp) {
      if (sprrca == null) {
         throw new IllegalArgumentException(spraqe.spr_u2156__u201C_/* $VF was: spr⅖“ */("zG|ZjM)\u00154\bg]eD"));
      }

      this.spr_u203C_ = sprhrp;
      this.spr_u201D_ = sprrca;
   }

   @Override
   public void spr_u21A0__u00A9_/* $VF was: spr↠© */(byte[] abyte) throws IOException {
      try {
         this.spr_u2590__u00AC_/* $VF was: spr▐¬ */(abyte.length);
      } catch (EOFException eofexception) {
         int i = 0;

         for (sprsqp sprsqp = this; sprsqp.spr_u203C_.spr_u2031_ > 0L; sprsqp = this) {
            int j;
            if ((j = this.spr_u203C_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, (int)this.spr_u203C_.spr_u2031_)) == -1) {
               throw new AssertionError();
            }

            i += j;
         }

         throw eofexception;
      }

      this.spr_u203C_.spr_u21A0__u00A9_/* $VF was: spr↠© */(abyte);
   }

   @Override
   public long spr_u2587__u00AC_/* $VF was: spr▇¬ */(byte i, long j) throws IOException {
      if (this.spr_u2031_) {
         throw new IllegalStateException(sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("8u4j>}"));
      }

      while (j >= this.spr_u203C_.spr_u2031_) {
         if (this.spr_u201D_.spr_u251F__u00A9_/* $VF was: spr┟© */(this.spr_u203C_, 2048L) == -1L) {
            return -1L;
         }
      }

      long k;
      while ((k = this.spr_u203C_.spr_u2587__u00AC_/* $VF was: spr▇¬ */((byte)i, j)) == -1L) {
         j = this.spr_u203C_.spr_u2031_;
         if (this.spr_u201D_.spr_u251F__u00A9_/* $VF was: spr┟© */(this.spr_u203C_, 2048L) == -1L) {
            return -1L;
         }
      }

      return k;
   }

   @Override
   public long spr_u3027__u00AE_/* $VF was: spr〧® */(sprvrp sprvrp) throws IOException {
      return this.spr_u2158__u00AC_/* $VF was: spr⅘¬ */(sprvrp, 0L);
   }

   @Override
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws IOException {
      sprdtp.spr_u232D__u252B_/* $VF was: spr⌭┫ */(abyte.length, i, j);
      if (this.spr_u203C_.spr_u2031_ == 0L && this.spr_u201D_.spr_u251F__u00A9_/* $VF was: spr┟© */(this.spr_u203C_, 2048L) == -1L) {
         return -1;
      }

      int k = (int)Math.min(j, this.spr_u203C_.spr_u2031_);
      return this.spr_u203C_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, k);
   }

   @Override
   public byte[] spr_u2529__u00A9_/* $VF was: spr┩© */(long i) throws IOException {
      this.spr_u2590__u00AC_/* $VF was: spr▐¬ */(i);
      return this.spr_u203C_.spr_u2529__u00A9_/* $VF was: spr┩© */(i);
   }

   public static boolean spr_u257E__u2536_(sprsqp arg0) {
      return arg0.spr_u2031_;
   }

   private boolean spr_u2523__u2536_(long arg0, com.spire.presentation.packages.sprvrp arg1) throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.sprvrp)(arg1)).spr_u2339_();
      long recoveredValue1 = (long)(recoveredValue0);
      long recoveredValue2 = (arg0 + recoveredValue1);
      boolean recoveredValue3 = ((com.spire.presentation.packages.sprsqp)(this)).spr_u2518__u00AC_((long)(recoveredValue2));
      if ((recoveredValue3 ? 1 : 0) == 0) {
         return ((0 & 1) != 0);
      } else {
         com.spire.presentation.packages.sprhrp recoveredValue4 = this.spr_u203C_;
         boolean recoveredValue5 = ((com.spire.presentation.packages.sprhrp)(recoveredValue4)).spr_u2523__u2536_((long)(arg0), (com.spire.presentation.packages.sprvrp)(arg1));
         if ((recoveredValue5 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }
}
