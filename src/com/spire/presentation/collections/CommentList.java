package com.spire.presentation.collections;

import com.spire.presentation.Comment;
import com.spire.presentation.ISlide;
import com.spire.presentation.Presentation;
import com.spire.presentation.packages.sprdcka;
import com.spire.presentation.packages.sprdpz;
import com.spire.presentation.packages.sprdwaa;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprgtja;
import com.spire.presentation.packages.sprjkca;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprlpb;
import com.spire.presentation.packages.sprnwba;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.sprvrba;
import com.spire.presentation.packages.sprwvn;
import java.util.ArrayList;

public class CommentList {
   private boolean spr_u203C_ = false;
   public sprwvn spr_u201D_;
   private sprjkca spr_u2031_;

   public Comment insertComment(ISlide islide, int i, String s, float f, float f1) throws sprdwaa {
      this.spr_u203C_ = true;
      Comment comment = this.spr_u2327__u3020_/* $VF was: spr⌧〠 */(
         s, spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(islide, sprnwba.class), new sprsuja(f, f1), sprgtja.spr_u250E__u2523_/* $VF was: spr┎┣ */()
      );
      this.spr_u2157__u3020_/* $VF was: spr⅗〠 */(i, comment);
      return comment;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ (2 ^ 5) << 1;
      int l1 = 4 << 4 ^ 2 ^ 5;
      int i2 = (3 ^ 5) << 4 ^ 1 << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public void removeAt(int i) {
      Comment a;
      spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((a = this.get(i)).getSlide(), sprnwba.class).spr_u00A7_.remove(a);
      this.spr_u201D_.remove(i);
   }

   public int getCount() {
      return this.spr_u201D_.size();
   }

   public Comment[] toArray() {
      return (Comment[])sprovja.spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(this.spr_u201D_), Comment.class);
   }

   public void spr_u2543__u3020_/* $VF was: spr╃〠 */(int i, String s, sprnwba sprnwba, sprsuja sprsuja, sprgtja sprgtja) throws sprdwaa {
      this.spr_u203C_ = true;
      this.spr_u2157__u3020_/* $VF was: spr⅗〠 */(i, this.spr_u2327__u3020_/* $VF was: spr⌧〠 */(s, sprnwba, sprsuja, sprgtja));
   }

   public void remove(Comment comment) {
      int a;
      if ((a = this.spr_u201D_.indexOf(comment)) >= 0) {
         this.removeAt(a);
      }
   }

   public int spr_u21C6__u3020_/* $VF was: spr⇆〠 */(String s, sprnwba sprnwba, sprsuja sprsuja, sprgtja sprgtja) throws sprdwaa {
      Comment a;
      (a = this.spr_u2327__u3020_/* $VF was: spr⌧〠 */(s, sprnwba, sprsuja, sprgtja)).spr_u00A7_ = ++this.spr_u2031_.spr_u00B6_;
      return this.spr_u2501__u3020_/* $VF was: spr━〠 */(a);
   }

   public Comment appendComment(ISlide islide, String s, float f, float f1) throws sprdwaa {
      Comment a;
      (a = this.spr_u2327__u3020_/* $VF was: spr⌧〠 */(s, spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(islide, sprnwba.class), new sprsuja(f, f1), sprgtja.spr_u250E__u2523_/* $VF was: spr┎┣ */()))
         .spr_u00A7_ = ++this.spr_u2031_.spr_u00B6_;
      this.spr_u2501__u3020_/* $VF was: spr━〠 */(a);
      return a;
   }

   public int spr_u2501__u3020_/* $VF was: spr━〠 */(Comment comment) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, comment);
   }

   public Comment get(int i) {
      return (Comment)this.spr_u201D_.get(i);
   }

   public void spr_u232C__u2540_/* $VF was: spr⌬╀ */(sprdpz sprdpz) {
      if (this.spr_u203C_) {
         int a;
         for (int j = a = 0; j < this.spr_u201D_.size(); j = a) {
            ((Comment)this.spr_u201D_.get(a)).spr_u00A7_ = a++ + 1;
         }

         this.spr_u2031_.spr_u00B6_ = this.spr_u201D_.size();
         this.spr_u203C_ = false;
      }
   }

   public Comment[] toArray(int i, int j) {
      if (i < 0) {
         throw new IllegalArgumentException(sprdcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("v(T(K,R,TiH(K,\u001ciU=G;R\u0000H-C1"));
      }

      if (j >= 0 && i + j <= this.getCount()) {
         Comment[] acomment1 = new Comment[j];
         boolean flag = true;
         Comment[] acomment = acomment1;

         int a;
         for (int l = a = 0; l < j; l = a) {
            int i1 = a;
            Comment comment = (Comment)this.spr_u201D_.get(a + i);
            a++;
            acomment[i1] = comment;
         }

         return acomment;
      } else {
         throw new IllegalArgumentException(
            sprlpb.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\u001b\b\u001b\u0017\u001f\u000e\u001f\bZ\u0014\u001b\u0017\u001f@Z\u0019\u0015\u000f\u0014\u000e")
         );
      }
   }

   public void spr_u2157__u3020_/* $VF was: spr⅗〠 */(int i, Comment comment) {
      this.spr_u201D_.add(i, comment);
   }

   public void spr_u2476__u3020_/* $VF was: spr⑶〠 */() {
      this.spr_u201D_.sort(sprvrba.spr_u2031_);
   }

   public Presentation getPresentation() {
      return new Presentation(this.spr_u2031_.spr_u2031_);
   }

   public CommentList(sprjkca sprjkca) {
      this.spr_u2031_ = sprjkca;
      this.spr_u201D_ = new sprwvn();
   }

   public Comment spr_u2327__u3020_/* $VF was: spr⌧〠 */(String s, sprnwba sprnwba, sprsuja sprsuja, sprgtja sprgtja) throws sprdwaa {
      if (sprnwba == null) {
         throw new sprkyja(
            sprdcka.spr_u2156__u201C_/* $VF was: spr⅖“ */(":J B,"),
            sprlpb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\u0016\u0013\u001e\u001fZ\u0019\u001b\u0014]\u000eZ\u0018\u001fZ\u0014\u000f\u0016\u0016T")
         );
      }

      if (sprnwba.spr_u222F__u2026_/* $VF was: spr∯… */() != this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */()) {
         throw new sprdwaa(sprdcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("b @/C;C'E,\u00069T,U,H=G=O&Hg"));
      }

      Comment comment = new Comment(this.spr_u2031_, s, sprnwba, sprsuja, sprgtja);
      sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(sprnwba.spr_u00A7_, comment);
      return comment;
   }
}
