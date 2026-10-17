package com.spire.presentation;

import com.spire.presentation.drawing.ExtensionList;
import com.spire.presentation.packages.sprgtja;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprsuja;
import java.util.Date;

public final class Comment extends PptObject {
   public String spr_u00AC_;
   public String spr_uFE3B_;
   public sprhfr spr_u203B_;
   public int spr_u00A7_;
   public sprhfr spr_u2046_;
   private sprsuja spr_u2122_;
   public String spr_u2021_;
   private String spr_u2022_;
   public sprhfr spr_u00AE_;
   public int spr_u00A9_;
   private sprgtja spr_u2019_;
   public boolean spr_u00B6_ = false;
   private ISlide spr_u201C_;
   private ICommentAuthor spr_u2018_;
   public String spr_u2020_;
   public sprhfr spr_u2026_;
   public int spr_u203C_;
   public ITextFrameProperties spr_u201D_;
   public ExtensionList spr_u2031_;

   public String getText() {
      return this.spr_u00B6_ && this.spr_u201D_ != null ? this.spr_u201D_.getText() : this.spr_u2022_;
   }

   public sprgtja spr_u2121__u2157_/* $VF was: spr℡⅗ */() {
      return this.spr_u2019_;
   }

   public void setAuthorName(String s) {
      this.spr_u2018_.setName(s);
   }

   public void setLeft(float f) {
      this.spr_u2122_.spr_u25A0__u253F_/* $VF was: spr■┿ */(f);
   }

   public void setDateTime(Date date) {
      this.spr_u2019_ = sprgtja.spr_u2021__u2444__uFEFF__u2014_/* $VF was: spr‡⑄﻿— */(date);
   }

   public String getAuthorInitials() {
      return this.spr_u2018_.getInitials();
   }

   public ISlide getSlide() {
      return this.spr_u201C_;
   }

   public void spr_u2525__u2588_/* $VF was: spr┥█ */(sprgtja sprgtja) {
      this.spr_u2019_ = sprgtja;
   }

   public float getTop() {
      return this.spr_u2122_.spr_u3181_();
   }

   public void spr_u252B__u2157_/* $VF was: spr┫⅗ */(sprsuja sprsuja) {
      this.spr_u2122_ = sprsuja;
   }

   public Date getDateTime() {
      return sprgtja.spr_u2503__u2440__uFEFF__u2014_/* $VF was: spr┃⑀﻿— */(this.spr_u2019_);
   }

   public void setText(String s) throws DocumentEditException {
      if (this.spr_u00B6_ && this.spr_u201D_ != null) {
         this.spr_u201D_.setText(s);
      }

      this.spr_u2022_ = s;
   }

   public sprsuja spr_u25A6_/* $VF was: spr▦ */() {
      return this.spr_u2122_;
   }

   public Comment(ICommentAuthor icommentauthor, String s, ISlide islide, sprsuja sprsuja, sprgtja sprgtja) {
      this.spr_u00A7_ = -1;
      this.spr_u2031_ = new ExtensionList();
      this.spr_u203C_ = -1;
      this.spr_u00A9_ = -1;
      this.spr_u2018_ = icommentauthor;
      this.spr_u2022_ = s;
      this.spr_u201C_ = islide;
      this.spr_u2122_ = sprsuja;
      this.spr_u2019_ = sprgtja;
   }

   public float getLeft() {
      return this.spr_u2122_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
   }

   public void setTop(float f) {
      this.spr_u2122_.spr_u2514__u253F_/* $VF was: spr└┿ */(f);
   }

   public String getAuthorName() {
      return this.spr_u2018_.getName();
   }

   public void setAuthorInitials(String s) {
      this.spr_u2018_.setInitials(s);
   }

   public ICommentAuthor spr_u2555__u2509_/* $VF was: spr╕┉ */() {
      return this.spr_u2018_;
   }

   public Comment(String s, ICommentAuthor icommentauthor, ITextFrameProperties itextframeproperties, ISlide islide, sprgtja sprgtja, String s1, String s2) {
      this.spr_u00A7_ = -1;
      this.spr_u2031_ = new ExtensionList();
      this.spr_u203C_ = -1;
      this.spr_u00A9_ = -1;
      this.spr_u00B6_ = true;
      this.spr_u00AC_ = s;
      this.spr_u2018_ = icommentauthor;
      this.spr_u201D_ = itextframeproperties;
      this.spr_u201C_ = islide;
      this.spr_u2019_ = sprgtja;
      this.spr_u2021_ = s1;
      this.spr_uFE3B_ = s2;
   }
}
