package com.spire.presentation.collections;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.ParagraphEx;
import com.spire.presentation.PortionEx;
import com.spire.presentation.packages.sprgtb;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprylp;
import java.util.Iterator;

public class TextRangeList {
   public ParagraphEx spr_u201D_;
   public sprwvn spr_u2031_ = new sprwvn();

   public void insert(int i, PortionEx portionex) throws DocumentEditException {
      if (portionex.spr_u201D_ != null) {
         throw new DocumentEditException(
            sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u001bm]wZj\u0014p\u001fq\u000e#\u001bo\bf\u001bg\u0003#\u000fp\u001fgZW\u001f{\u000eQ\u001bm\u001df")
         );
      }

      portionex.spr_u201D_ = this.spr_u201D_;
      this.spr_u2031_.add(i, portionex);
      this.spr_u00B6__u3020_/* $VF was: spr¶〠 */(portionex);
   }

   public PortionEx get(int i) {
      return (PortionEx)this.spr_u2031_.get(i);
   }

   public int getCount() {
      return this.spr_u2031_.size();
   }

   public void clear() {
      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((PortionEx)a.next()).spr_u201D_ = null;
      }

      this.spr_u2031_.clear();
      this.spr_u00B6__u3020_/* $VF was: spr¶〠 */(null);
   }

   public void removeAt(int i) {
      this.get(i).spr_u201D_ = null;
      this.spr_u2031_.remove(i);
      this.spr_u00B6__u3020_/* $VF was: spr¶〠 */(null);
   }

   public int append(PortionEx portionex) throws DocumentEditException {
      if (portionex.spr_u201D_ != null) {
         throw new DocumentEditException(
            sprylp.spr_u2156__u201C_/* $VF was: spr⅖“ */("-h\u0000.\u001a)\u000fm\n)\u000fe\u001cl\u000fm\u0017)\u001bz\u000bmN]\u000bq\u001a[\u000fg\tl")
         );
      }

      portionex.spr_u201D_ = this.spr_u201D_;
      int a = sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, portionex);
      this.spr_u00B6__u3020_/* $VF was: spr¶〠 */(portionex);
      return a;
   }

   private void spr_u00B6__u3020_(PortionEx port) {
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u2556__u2156_(port);
      }

   }
}
