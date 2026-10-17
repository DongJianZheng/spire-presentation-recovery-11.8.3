package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.PlaceholderEx;
import com.spire.presentation.PlaceholderType;
import com.spire.presentation.Shape;
import com.spire.presentation.TextParagraphProperties;
import java.util.Iterator;

public class sprfica {
   private spralq spr_u2020_;
   private sprwvn spr_u2026_;
   private spralq spr_u203C_ = new spralq();
   public sprsyba spr_u201D_;
   public sprsyba spr_u2031_;

   public void spr_u322D__u20DF__u2155_/* $VF was: spr㈭⃟⅕ */(TextParagraphProperties textparagraphproperties) {
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u253B__u3027_/* $VF was: spr┻〧 */(textparagraphproperties);
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l1 = (2 ^ 5) << 4 ^ 3;
      int i2 = 5 << 3 ^ 2 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int j1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int k1 = 2;
      int l = j1;
      int i = l1;

      while (l >= 0) {
         int i1 = j;
         char c0 = s.charAt(j);
         j--;
         achar[i1] = (char)(c0 ^ i);
         if (j < 0) {
            break;
         }

         k1 = j--;
         achar[k1] = (char)(s.charAt(k1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public void spr_u2583__u2155_/* $VF was: spr▃⅕ */(TextParagraphProperties textparagraphproperties) {
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u253B__u3027_/* $VF was: spr┻〧 */(textparagraphproperties);
      }

      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u253B__u3027_/* $VF was: spr┻〧 */(textparagraphproperties);
      }
   }

   public sprfica(ActiveSlide activeslide) {
      this.spr_u2020_ = new spralq();
      this.spr_u2026_ = new sprwvn();
      this.spr_u2155__u2156_/* $VF was: spr⅕⅖ */(activeslide);
   }

   public Shape spr_u250D__u2156_/* $VF was: spr┍⅖ */(PlaceholderEx placeholderex) {
      return (Shape)this.spr_u203C_.get(placeholderex.getIndex());
   }

   public sprfica(ActiveSlide activeslide, sprgoca sprgoca) {
      this.spr_u2020_ = new spralq();
      this.spr_u2026_ = new sprwvn();
   }

   public void spr_u2155__u2156_/* $VF was: spr⅕⅖ */(ActiveSlide activeslide) {
      this.spr_u203C_.clear();
      this.spr_u2020_.clear();
      Iterator iterator = activeslide.spr_u2556__u322D__u20DF_/* $VF was: spr╖㈭⃟ */().iterator();

      while (iterator.hasNext()) {
         Shape a;
         PlaceholderEx ax;
         if ((ax = (a = (Shape)iterator.next()).getPlaceholder()) != null) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2026_, ax);
            if ((ax.getIndex() & 4294967295L) != 4294967295L && !this.spr_u203C_.containsKey(ax.getIndex())) {
               sprxbca axx;
               if (a instanceof sprenr && (axx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(((sprenr)a).getTextFrame(), sprxbca.class)) != null) {
                  axx.spr_u222D_.spr_u2019_ = new sprcjca(this);
                  this.spr_u2031_ = new sprssca(this, axx);
               }

               this.spr_u203C_.put(ax.getIndex(), a);
            }

            if (!this.spr_u2020_.containsKey(ax.getType())) {
               this.spr_u2020_.put(ax.getType(), a);
            }
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Shape spr_u253E__u2156_/* $VF was: spr┾⅖ */(PlaceholderEx placeholderex, PlaceholderEx placeholderex1) {
      PlaceholderType placeholdertype = placeholderex.getType();
      sprfica sprfica;
      switch (sprrmca.spr_u2031_[placeholdertype.ordinal()]) {
         case 1:
         case 2:

            placeholdertype = PlaceholderType.TITLE;
            sprfica = this;
            break;
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
            placeholdertype = PlaceholderType.BODY;
            sprfica = this;
            break;
         case 12:
         case 13:
         case 14:
         case 15:
         case 16:
         default:
            sprfica = this;
      }

      return (Shape)sprfica.spr_u2020_.get(placeholdertype);
   }

   public void spr_u232E__u2156_/* $VF was: spr⌮⅖ */(Shape shape) {
      if (shape.getPlaceholder() != null && shape.getSlide().spr_u2031_ == this) {
         sprxbca a;
         if (shape instanceof sprenr && (a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(((sprenr)shape).getTextFrame(), sprxbca.class)) != null) {
            a.spr_u222D_.spr_u2019_ = new sprhlca(this);
            this.spr_u2031_ = new sprysca(this, a);
         }

         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2026_, shape.getPlaceholder());
      }
   }

   public void spr_u2122__u2155_/* $VF was: spr™⅕ */(Shape shape) {
      if (shape.getPlaceholder() != null && shape.getSlide().spr_u2031_ == this) {
         sprxbca a;
         if (shape instanceof sprenr && (a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(((sprenr)shape).getTextFrame(), sprxbca.class)) != null) {
            a.spr_u222D_.spr_u2019_ = new sprjnca(this);
            this.spr_u2031_ = new sprnkca(this, a);
         }

         this.spr_u2026_.remove(shape.getPlaceholder());
      }
   }
}
